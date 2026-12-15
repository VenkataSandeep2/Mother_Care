
package com.mothercare.controller;

import java.security.Principal;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.mothercare.dto.PregnancyWeekProgress;
import com.mothercare.entity.PregnancyCareWeek;
import com.mothercare.entity.PregnancyFoodSchedule;
import com.mothercare.entity.PregnancyProfile;
import com.mothercare.entity.PregnancySymptomLog;
import com.mothercare.entity.User;
import com.mothercare.repository.PregnancyProfileRepository;
import com.mothercare.repository.UserRepository;
import com.mothercare.service.PregnancyCareService;
import com.mothercare.service.PregnancyWeekCalculatorService;
import com.mothercare.entity.PregnancyFoodSelection;
import com.mothercare.service.PregnancyFoodSelectionService;

@Controller
public class PregnancyCareController {

    private final UserRepository userRepository;
    private final PregnancyProfileRepository profileRepository;
    private final PregnancyCareService pregnancyCareService;
    private final PregnancyWeekCalculatorService weekCalculator;
    private final PregnancyFoodSelectionService foodSelectionService;
    


    // 1. DEFAULT PREGNANCY CARE PAGE
    
    public PregnancyCareController(UserRepository userRepository, PregnancyProfileRepository profileRepository,
			PregnancyCareService pregnancyCareService, PregnancyWeekCalculatorService weekCalculator,
			PregnancyFoodSelectionService foodSelectionService) {
		super();
		this.userRepository = userRepository;
		this.profileRepository = profileRepository;
		this.pregnancyCareService = pregnancyCareService;
		this.weekCalculator = weekCalculator;
		this.foodSelectionService = foodSelectionService;
	}

	@GetMapping("/pregnancy-care")
    public String showPregnancyCare(Model model, Principal principal) 
    {

		
        User user = getLoggedInUser(principal);

        List<PregnancyProfile> profiles = profileRepository.findByUserAndPregnancyStatus(user, "ACTIVE");
        
        if (profiles.isEmpty()) 
        {

            return "redirect:/pregnancy-profile";
        }

        PregnancyProfile activeProfile = profiles.isEmpty() ? null : profiles.get(0);

        PregnancyWeekProgress progress = null;
        int currentWeek = 1;

        if (activeProfile != null) 
        {
            try {
                progress = weekCalculator.calculateProgress(activeProfile);

                currentWeek = Math.min(40,Math.max(1, progress.getPregnancyWeek() + 1));

            } catch (IllegalArgumentException | IllegalStateException ex) 
            {

                model.addAttribute("calculationError", ex.getMessage());
            }
        }

        return prepareCarePage(model, activeProfile, progress, currentWeek, null);
    }

    // 2. SELECT A PREGNANCY WEEK
    @GetMapping("/pregnancy-care/week/{weekNumber}")
    public String showPregnancyWeek(@PathVariable Integer weekNumber,Model model,Principal principal) {

        validateWeekNumber(weekNumber);

        User user = getLoggedInUser(principal);

        List<PregnancyProfile> profiles = profileRepository.findByUserAndPregnancyStatus(user, "ACTIVE");
        
        if (profiles.isEmpty()) {

            return "redirect:/pregnancy-profile";
        }
        

        PregnancyProfile activeProfile =profiles.isEmpty() ? null : profiles.get(0);

        PregnancyWeekProgress progress = calculateProgress(activeProfile, model);

        return prepareCarePage(model, activeProfile, progress, weekNumber, null);
    }

    // 3. SELECT A DAY AND GET FOOD SCHEDULE

    @GetMapping("/pregnancy-care/week/{weekNumber}/day/{dayOfWeek}")
    public String showDailyFoodSchedule(@PathVariable Integer weekNumber,@PathVariable String dayOfWeek, Model model,Principal principal) {

        validateWeekNumber(weekNumber);

        User user = getLoggedInUser(principal);

        List<PregnancyProfile> profiles =profileRepository.findByUserAndPregnancyStatus(user, "ACTIVE");
        if (profiles.isEmpty()) {

            return "redirect:/pregnancy-profile";
        }
        PregnancyProfile activeProfile =profiles.isEmpty() ? null : profiles.get(0);

        PregnancyWeekProgress progress = calculateProgress(activeProfile, model);

        try {
            PregnancyFoodSchedule foodSchedule = pregnancyCareService.getFoodSchedule(weekNumber, dayOfWeek);

            model.addAttribute("foodSchedule", foodSchedule);
            model.addAttribute("mealTypes", List.of(
                    "BREAKFAST",
                    "FRUITS",
                    "LUNCH",
                    "EVENING_SNACK",
                    "DINNER"
            ));
            model.addAttribute("selectedDay", dayOfWeek);

            if (foodSchedule == null) {
                model.addAttribute("foodScheduleMessage", "Food schedule for this day has not been published yet.");
            }

        } catch (IllegalArgumentException ex) 
        {

            throw new ResponseStatusException(HttpStatus.NOT_FOUND, ex.getMessage());
        }

        return prepareCarePage(model, activeProfile, progress, weekNumber, dayOfWeek);
    }

    // 4. SAVE PREGNANCY SYMPTOM

    @PostMapping("/pregnancy-care/symptoms")
    public String saveSymptom(
				            @RequestParam String symptomName,
				            @RequestParam String severity,
				            @RequestParam(required = false) String notes,
				            @RequestParam
				            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
				            LocalDate experiencedOn,
				            Principal principal,
				            RedirectAttributes redirectAttributes) 
    {

        User user = getLoggedInUser(principal);
        List<PregnancyProfile> profiles =profileRepository.findByUserAndPregnancyStatus(user, "ACTIVE");

        if (profiles.isEmpty()) 
        {

            redirectAttributes.addFlashAttribute("errorMessage","Please create your pregnancy profile first.");

            return "redirect:/pregnancy-profile";
        }

        try {

            pregnancyCareService.saveSymptom(
							                    profiles.get(0),
							                    symptomName,
							                    severity,
							                    notes,
							                    experiencedOn 
            								);

            redirectAttributes.addFlashAttribute("successMessage","Your symptom has been recorded successfully.");

        } catch (IllegalArgumentException ex) 
        {

            redirectAttributes.addFlashAttribute("errorMessage", ex.getMessage());
        }

        return "redirect:/pregnancy-care";
    }

    // 5. PREPARE PAGE DATA
    private String prepareCarePage(
						            Model model,
						            PregnancyProfile profile,
						            PregnancyWeekProgress progress,
						            int selectedWeek,
						            String selectedDay) 
    {

        PregnancyCareWeek weekContent =pregnancyCareService.getWeekContent(selectedWeek);

        List<PregnancyCareWeek> publishedWeeks = pregnancyCareService.getPublishedWeeks();
        model.addAttribute("publishedWeeks", publishedWeeks);

        List<PregnancySymptomLog> symptomLogs = profile == null ? List.of() : pregnancyCareService.getSymptomHistory(profile);

        model.addAttribute("hasPregnancyProfile", profile != null);

        model.addAttribute("pregnancyProgress", progress);

        model.addAttribute(
                "currentWeekNumber",
                progress == null
                        ? null
                        : Math.min(
                                40,
                                Math.max(1, progress.getPregnancyWeek() + 1)
                        )
        );

        model.addAttribute("selectedWeek", selectedWeek);
        model.addAttribute("selectedDay", selectedDay);
        model.addAttribute("weekContent", weekContent);
        model.addAttribute("publishedWeeks", publishedWeeks);
        model.addAttribute("symptomLogs", symptomLogs);

     // ==========================================
     // SELECTED FOOD PLAN AND WEEKLY PROGRESS
     // ==========================================

     model.addAttribute(
         "foodTrackingDays",
         PregnancyFoodSelectionService.DAYS
     );

     model.addAttribute("dailyFoodSelections", List.of());

     model.addAttribute("weeklyFoodSelections", List.of());

     model.addAttribute("weeklyFoodPercentage", 0);

     model.addAttribute("dailyFoodPercentage", 0);

     model.addAttribute("weeklyCompletedFoods", 0L);

     model.addAttribute("weeklyDayProgress", Map.of());

     model.addAttribute("savedFoodIds", Map.of());
     model.addAttribute("weeklyDates", Map.of());

     model.addAttribute("foodCompletionDates", Map.of());
     if (profile != null) {

         Long pregnancyId = profile.getPregnancyId();

         List<PregnancyFoodSelection> weeklySelections =
             foodSelectionService.getWeeklySelections(
                 pregnancyId,
                 selectedWeek
             );

         List<PregnancyFoodSelection> dailySelections =
             foodSelectionService.getDailySelections(
                 pregnancyId,
                 selectedWeek,
                 selectedDay
             );

         long completedFoods = weeklySelections.stream()
             .filter(PregnancyFoodSelection::isCompleted)
             .count();

         Map<String, Long> savedFoodIds =
             new java.util.HashMap<>();

         for (PregnancyFoodSelection selection : dailySelections) {

             savedFoodIds.put(
                 selection.getMealType(),
                 selection.getFoodItemId()
             );
         }

         model.addAttribute(
             "savedFoodIds",
             savedFoodIds
         );

         model.addAttribute(
             "dailyFoodSelections",
             dailySelections
         );

         model.addAttribute(
             "weeklyFoodSelections",
             weeklySelections
         );

         model.addAttribute(
             "weeklyCompletedFoods",
             completedFoods
         );
         
      // ==========================================
      // WEEKLY SCHEDULED DATES
      // ==========================================

      model.addAttribute(
          "weeklyDates",
          foodSelectionService.getWeeklyDates(
              profile.getLmpDate(),
              selectedWeek
          )
      );

      // ==========================================
      // FOOD COMPLETION DATES
      // ==========================================

      model.addAttribute(
          "foodCompletionDates",
          foodSelectionService.getCompletionDates(
              weeklySelections
          )
      );

         model.addAttribute(
             "weeklyFoodPercentage",
             foodSelectionService.getWeeklyPercentage(
                 pregnancyId,
                 selectedWeek)
         );

         model.addAttribute(
             "dailyFoodPercentage",
             foodSelectionService.getDailyPercentage(
                 pregnancyId,
                 selectedWeek,
                 selectedDay)
         );

         model.addAttribute(
             "weeklyDayProgress",
             foodSelectionService.getWeeklyDayProgress(
                 pregnancyId,
                 selectedWeek)
         );
     }

  // ==========================================
  // SELECTED FOOD PLAN AND WEEKLY PROGRESS
  // ==========================================

  model.addAttribute(
      "foodTrackingDays",
      PregnancyFoodSelectionService.DAYS
  );

  model.addAttribute("dailyFoodSelections", List.of());

  model.addAttribute("weeklyFoodSelections", List.of());

  model.addAttribute("weeklyFoodPercentage", 0);

  model.addAttribute("dailyFoodPercentage", 0);

  model.addAttribute("weeklyCompletedFoods", 0L);

  model.addAttribute("weeklyDayProgress", Map.of());

  model.addAttribute("savedFoodIds", Map.of());

  if (profile != null) {

      Long pregnancyId = profile.getPregnancyId();

      List<PregnancyFoodSelection> weeklySelections =
          foodSelectionService.getWeeklySelections(
              pregnancyId,
              selectedWeek
          );

      List<PregnancyFoodSelection> dailySelections =
          foodSelectionService.getDailySelections(
              pregnancyId,
              selectedWeek,
              selectedDay
          );

      long completedFoods = weeklySelections.stream()
          .filter(PregnancyFoodSelection::isCompleted)
          .count();

      Map<String, Long> savedFoodIds =
          new java.util.HashMap<>();

      for (PregnancyFoodSelection selection : dailySelections) {

          savedFoodIds.put(
              selection.getMealType(),
              selection.getFoodItemId()
          );
      }

      model.addAttribute(
          "savedFoodIds",
          savedFoodIds
      );

      model.addAttribute(
          "dailyFoodSelections",
          dailySelections
      );

      model.addAttribute(
          "weeklyFoodSelections",
          weeklySelections
      );

      model.addAttribute(
          "weeklyCompletedFoods",
          completedFoods
      );

      model.addAttribute(
          "weeklyFoodPercentage",
          foodSelectionService.getWeeklyPercentage(
              pregnancyId,
              selectedWeek)
      );

      model.addAttribute(
          "dailyFoodPercentage",
          foodSelectionService.getDailyPercentage(
              pregnancyId,
              selectedWeek,
              selectedDay)
      );

      model.addAttribute(
          "weeklyDayProgress",
          foodSelectionService.getWeeklyDayProgress(
              pregnancyId,
              selectedWeek)
      );
  }

        

        model.addAttribute("activeMenu", "pregnancy");
        model.addAttribute("pageTitle", "MotherCare - Pregnancy Care");

        model.addAttribute("contentPage","/WEB-INF/views/pregnancy-care/pregnancy-care-content.jsp");

        return "common/layout";
    }
    

@PostMapping("/pregnancy-care/food-selection/save")
public String saveFoodSelection(

        @RequestParam("weekNumber")
        Integer weekNumber,

        @RequestParam("dayOfWeek")
        String dayOfWeek,

        @RequestParam("BREAKFAST")
        Long breakfast,

        @RequestParam("FRUITS")
        Long fruits,

        @RequestParam("LUNCH")
        Long lunch,

        @RequestParam("EVENING_SNACK")
        Long eveningSnack,

        @RequestParam("DINNER")
        Long dinner,

        Principal principal,

        RedirectAttributes redirectAttributes) {

    validateWeekNumber(weekNumber);

    if (!PregnancyFoodSelectionService.DAYS.contains(dayOfWeek)) {

        throw new ResponseStatusException(
            HttpStatus.BAD_REQUEST, "Invalid day.");
    }

    User user = getLoggedInUser(principal);

    List<PregnancyProfile> profiles =
        profileRepository.findByUserAndPregnancyStatus(
            user, "ACTIVE");

    if (profiles.size() != 1) {

        redirectAttributes.addFlashAttribute(
            "errorMessage",
            "Exactly one active pregnancy profile is required.");

        return "redirect:/pregnancy-profile";
    }

    Map<String, Long> selectedFoods = Map.of(

        "BREAKFAST", breakfast,

        "FRUITS", fruits,

        "LUNCH", lunch,

        "EVENING_SNACK", eveningSnack,

        "DINNER", dinner
    );

    try {

        foodSelectionService.saveSelectedFoods(
            profiles.get(0),
            weekNumber,
            dayOfWeek,
            selectedFoods
        );

        redirectAttributes.addFlashAttribute(
            "foodSuccessMessage",
            "Your selected foods have been saved successfully.");

    } catch (IllegalArgumentException ex) {

        redirectAttributes.addFlashAttribute(
            "foodErrorMessage",
            ex.getMessage());
    }

    return "redirect:/pregnancy-care/week/"
            + weekNumber
            + "/day/"
            + dayOfWeek
            + "#selected-food-plan";
}


@PostMapping("/pregnancy-care/food-selection/complete")
public String updateFoodCompletion(

        @RequestParam("selectionId")
        Long selectionId,

        @RequestParam("weekNumber")
        Integer weekNumber,

        @RequestParam("dayOfWeek")
        String dayOfWeek,

        @RequestParam("completed")
        boolean completed,

        Principal principal,

        RedirectAttributes redirectAttributes) {

    validateWeekNumber(weekNumber);

    if (!PregnancyFoodSelectionService.DAYS.contains(dayOfWeek)) {

        throw new ResponseStatusException(
            HttpStatus.BAD_REQUEST, "Invalid day.");
    }

    User user = getLoggedInUser(principal);

    List<PregnancyProfile> profiles =
        profileRepository.findByUserAndPregnancyStatus(
            user, "ACTIVE");

    if (profiles.size() != 1) {

        redirectAttributes.addFlashAttribute(
            "errorMessage",
            "Exactly one active pregnancy profile is required.");

        return "redirect:/pregnancy-profile";
    }

    try {

        foodSelectionService.updateCompletion(
            profiles.get(0),
            selectionId,
            weekNumber,
            dayOfWeek,
            completed
        );

        redirectAttributes.addFlashAttribute(
            "foodSuccessMessage",
            "Food completion status updated.");

    } catch (IllegalArgumentException ex) {

        redirectAttributes.addFlashAttribute(
            "foodErrorMessage",
            ex.getMessage());
    }

    return "redirect:/pregnancy-care/week/"
            + weekNumber
            + "/day/"
            + dayOfWeek
            + "#selected-food-plan";
}


    // 6. CALCULATE CURRENT PREGNANCY PROGRESS
    private PregnancyWeekProgress calculateProgress(PregnancyProfile profile,Model model) 
    {

        if (profile == null) {
            return null;
        }

        try {
            return weekCalculator.calculateProgress(profile);

        } catch (IllegalArgumentException | IllegalStateException ex) 
        {
            model.addAttribute("calculationError", ex.getMessage());
            return null;
        }
    }
  // 7. VALIDATE WEEK NUMBER
    private void validateWeekNumber(Integer weekNumber) {

        if (weekNumber == null || weekNumber < 1 ||weekNumber > 40) 
        {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,"Pregnancy week not found." );
        }
    }

    // 8. GET LOGGED-IN USER
    private User getLoggedInUser(Principal principal) 
    {

        if (principal == null) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED);
        }
        return userRepository
                .findByMobileNumber(principal.getName())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"Logged-in user not found."
                        )
                );
    }
}
