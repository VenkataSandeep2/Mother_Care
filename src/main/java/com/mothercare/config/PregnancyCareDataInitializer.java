
package com.mothercare.config;

import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.mothercare.entity.PregnancyCareWeek;
import com.mothercare.entity.PregnancyFoodItem;
import com.mothercare.entity.PregnancyFoodSchedule;
import com.mothercare.repository.PregnancyCareWeekRepository;
import com.mothercare.repository.PregnancyFoodScheduleRepository;

@Component
public class PregnancyCareDataInitializer implements CommandLineRunner {

    private final PregnancyCareWeekRepository weekRepository;
    private final PregnancyFoodScheduleRepository scheduleRepository;
    
    @Value("${mothercare.food.refresh:false}")
    private boolean refreshFoodMenus;
    
    private static final List<String> DAYS = List.of(
        "Monday", "Tuesday", "Wednesday", "Thursday",
        "Friday", "Saturday", "Sunday"
    );

    private static final String[] MEAL_TYPES = {
        "BREAKFAST", "FRUITS", "LUNCH",
        "EVENING_SNACK", "DINNER"
    };

    private static final String[] MEAL_TIMES = {
        "08:00 AM", "10:30 AM", "01:00 PM",
        "04:30 PM", "08:00 PM"
    };

    // Illustrative meal options for the seven days.
    private static final String[][] DAILY_MENUS = 
    {
    	// 7 days × 5 meals: [Breakfast, Mid-Morning Fruit, Lunch, Evening Snack, Dinner]
    	// Enhanced for pregnancy: added iron, folate, calcium, protein, omega-3, fibre-rich items
    	    {
    	        "Idli with sambar OR Dosa / Moong dal cheela",
    	        "Apple  / Pomegranate",
    	        "Rice with dal and cooked vegetables + 1 cup spinach (iron + folate)",
    	        "Roasted chana + handful of almonds (protein + calcium)",
    	        "Chapati with vegetable curry + small bowl of curd (calcium)"
    	    },
    	    // Day 2
    	    {
    	        "Vegetable dosa / Ragi dosa (calcium + iron)",
    	        "Orange / Sweet lime (vitamin C → boosts iron absorption)",
    	        "Rice with spinach dal + 1 boiled egg or paneer (protein)",
    	        "Plain curd and fruit / Buttermilk",
    	        "Chapati with cooked beans + 1 glass milk (calcium + protein)"
    	    },
    	    // Day 3
    	    {
    	        "Oats porridge with milk and dates (iron + fibre + calcium)",
    	        "Guava / Amla (vitamin C)",
    	        "Rice with vegetable sambar + 1 tbsp sesame seeds (calcium)",
    	        "Roasted makhana + walnuts (omega-3)",
    	        "Vegetable khichdi with ghee + curd"
    	    },
    	    // Day 4
    	    {
    	        "Upma with vegetables / Poha with peanuts",
    	        "Banana / Custard apple (potassium + folate)",
    	        "Rice with dal and carrot curry + 1 bowl of palak (folate + iron)",
    	        "Boiled corn / Sprouts chaat (protein)",
    	        "Chapati with cooked spinach + paneer (iron + calcium)"
    	    },
    	    // Day 5
    	    {
    	        "Pesarattu with chutney (Dosa) / Idli",
    	        "Papaya (ripe) / Avocado (folate, healthy fat)",
    	        "Rice with dal and beans + 1 glass buttermilk",
    	        "Unsalted nuts + 2 dates (iron, omega-3)",
    	        "Vegetable pulao with curd + 1 boiled egg (optional)"
    	    },
    	    // Day 6
    	    {
    	        "Vegetable poha / Ragi porridge (calcium)",
    	        "Pear / Kiwi (fibre, vitamin C)",
    	        "Rice with cooked mixed vegetables + 1 piece fish (omega-3, DHA) OR paneer",
    	        "Roasted gram + til chikki (protein + calcium)",
    	        "Chapati with dal + small bowl of curd"
    	    },
    	    // Day 7
    	    {
    	        "Ragi dosa / Multigrain paratha (iron + calcium)",
    	        "Seasonal fruit / Berries (antioxidants)",
    	        "Rice with sambar and vegetables + 1 boiled egg",
    	        "Yogurt with fruits / Lassi",
    	        "Soft vegetable khichdi + ghee + 1 glass milk"
    	    }
    	};
    
 // ============================================================
 // FOODS TO AVOID DURING PREGNANCY — for safety in your app
 // ============================================================
 String[] foodsToAvoidPregnancy = {
     // --- High-risk / raw / undercooked ---
     "Raw or undercooked eggs (risk: Salmonella)",
     "Raw or undercooked meat, poultry, fish",
     "Raw seafood — sushi, oysters, shellfish",
     "Unpasteurized milk and cheese (Feta, Brie, Camembert, blue cheese) — Listeria risk",
     "Unpasteurized fruit juices and raw sprouts (alfalfa, mung)",
     "Deli meats / cold cuts unless heated until steaming",
     "Pre-cut refrigerated fruits and salads (if stored long)",

     // --- High-mercury fish (harmful to baby's brain) ---
     "Shark, Swordfish, King Mackerel, Tilefish, Marlin",
     "Large tuna — limit to very small amounts or avoid",

     // --- Caffeine & stimulants ---
     "Coffee, strong tea, energy drinks (limit caffeine < 200 mg/day)",
     "Chocolate in excess (caffeine + sugar)",
     "Alcohol — completely avoid",
     "Excess green tea / herbal teas (some unsafe: licorice root, sage, etc.)",

     // --- Raw / risky traditional items ---
     "Papaya (unripe / raw papaya — contains latex, may trigger contractions)",
     "Pineapple in large amounts (bromelain — controversial, avoid excess)",
     "Raw or half-boiled eggs (e.g., in mayonnaise)",
     "Sprouted raw seeds / unpasteurized honey for infants (not mother, but note)",
     "Excess ajinomoto / MSG and artificial sweeteners (saccharin)",

     // --- High-salt / high-sugar / junk ---
     "Deep-fried street food (hygiene + trans fat)",
     "Excess salty pickles and papads (risk of swelling/BP)",
     "Sugary sodas and packaged juices",
     "Trans-fat items — bakery items, margarine, vanaspati",
     "Excess spicy food (may cause acidity/heartburn)",

     // --- Specific caution items ---
     "Excess vitamin A supplements / liver (teratogenic in high dose)",
     "Raw fenugreek (methi) seeds in large amounts",
     "Excess asafoetida (hing) and strong herbs",
     "Unwashed raw vegetables and fruits (wash thoroughly)",
     "Leftover food kept > 2 hours outside fridge"
 };

    public PregnancyCareDataInitializer(
            PregnancyCareWeekRepository weekRepository,
            PregnancyFoodScheduleRepository scheduleRepository) {

        this.weekRepository = weekRepository;
        this.scheduleRepository = scheduleRepository;
    }

    @Override
    @Transactional
    public void run(String... args) {

        for (int weekNumber = 1; weekNumber <= 40; weekNumber++) {

            PregnancyCareWeek week = createOrUpdateWeek(weekNumber);

            for (int dayIndex = 0; dayIndex < DAYS.size(); dayIndex++) {

                createDaySchedule(week, dayIndex);
            }
        }
    }

    private PregnancyCareWeek createOrUpdateWeek(int weekNumber) {

        PregnancyCareWeek week = weekRepository
                .findByWeekNumber(weekNumber)
                .orElseGet(PregnancyCareWeek::new);

        boolean isNew = week.getWeekId() == null;

        int trimester = getTrimester(weekNumber);

        week.setWeekNumber(weekNumber);
        week.setTrimester(trimester);

        if (isBlank(week.getBabyDevelopment())) {
            week.setBabyDevelopment(
                "Pregnancy development information for Week "
                + weekNumber
                + " should be reviewed and added by the content administrator."
            );
        }

        if (isBlank(week.getMotherChanges())) {
            week.setMotherChanges(
                "Mother's body changes can vary. Discuss individual concerns "
                + "with your healthcare professional."
            );
        }

        if (isBlank(week.getCareGuidance())) {
            week.setCareGuidance(
                "Attend recommended antenatal appointments and follow "
                + "your healthcare professional's advice."
            );
        }

        if (isBlank(week.getRecommendedFoods())) {
            week.setRecommendedFoods(
                "Choose a varied, balanced diet with safely prepared foods."
            );
        }

        if (isBlank(week.getRecommendedFruits())) {
            week.setRecommendedFruits(getFruits(trimester));
        }

        if (isBlank(week.getRecommendedVegetables())) {
            week.setRecommendedVegetables(getVegetables(trimester));
        }

        if (isBlank(week.getKeyNutrients())) {
            week.setKeyNutrients(getNutrients(trimester));
        }

        if (isBlank(week.getFoodsToAvoid())) {
            week.setFoodsToAvoid(
                "Avoid alcohol; raw or undercooked meat, fish and eggs; "
                + "unpasteurized milk products; and high-mercury fish. "
                + "Wash fruits and vegetables thoroughly."
            );
        }

        if (isBlank(week.getWarningSigns())) {
            week.setWarningSigns(
                "Contact your healthcare professional about concerning "
                + "or unusual symptoms. Seek urgent care for severe or sudden symptoms."
            );
        }

        // Publish only newly created starter records.
        // Existing publication settings are preserved.
        if (isNew) {
            week.setPublished(true);
        }

        return weekRepository.save(week);
    }

//    private void createDaySchedule(PregnancyCareWeek week,int dayIndex) 
//    {
//
//        int weekNumber = week.getWeekNumber();
//        String day = DAYS.get(dayIndex);
//
//        if (scheduleRepository.existsByPregnancyCareWeek_WeekNumberAndDayOfWeek(
//                weekNumber, day)) {
//            return;
//        }
//
//        PregnancyFoodSchedule schedule = new PregnancyFoodSchedule();
//
//        schedule.setPregnancyCareWeek(week);
//        schedule.setDayOfWeek(day);
//        schedule.setDayDescription(
//            "Illustrative balanced meal suggestions for "
//            + day + ", Week " + weekNumber + "."
//        );
//
//        for (int mealIndex = 0; mealIndex < MEAL_TYPES.length; mealIndex++) {
//
//            PregnancyFoodItem item = new PregnancyFoodItem();
//
//            item.setMealType(MEAL_TYPES[mealIndex]);
//            item.setMealTime(MEAL_TIMES[mealIndex]);
//            item.setFoodName(DAILY_MENUS[dayIndex][mealIndex]);
//
//            item.setFoodDescription(
//                "Example meal suggestion. Choose suitable portions "
//                + "and prepare food safely."
//            );
//
//            item.setNutritionalBenefit(
//                "Part of a varied diet. Individual nutritional needs "
//                + "should be discussed with a healthcare professional."
//            );
//
//            item.setDisplayOrder(mealIndex + 1);
//            item.setActive(true);
//
//            schedule.addFoodItem(item);
//        }
//
//        // Food items are saved through the schedule's cascade setting.
//        scheduleRepository.save(schedule);
//    }
//
    

private void createDaySchedule(
        PregnancyCareWeek week,
        int dayIndex) {

    int weekNumber = week.getWeekNumber();

    String day = DAYS.get(dayIndex);

    // Retrieve the existing day schedule.

    PregnancyFoodSchedule schedule = scheduleRepository 
    									.findByPregnancyCareWeek_WeekNumberAndDayOfWeek(weekNumber, day)
    									.orElseGet(() -> {

                    PregnancyFoodSchedule newSchedule = new PregnancyFoodSchedule();

                    newSchedule.setPregnancyCareWeek(week);

                    newSchedule.setDayOfWeek(day);

                    newSchedule.setDayDescription( "Illustrative balanced meal suggestions for " + day + ", Week " + weekNumber + ".");

                    return newSchedule;
                });

    // Process Breakfast, Fruits, Lunch,
    // Evening Snacks and Dinner.

    for (int mealIndex = 0;
            mealIndex < MEAL_TYPES.length;
            mealIndex++) {

        String mealType = MEAL_TYPES[mealIndex];

        String mealTime = MEAL_TIMES[mealIndex];

        // Find existing active food options.

        List<PregnancyFoodItem> oldItems =
                schedule.getFoodItems()
                    .stream()
                    .filter(item ->
                        mealType.equals(item.getMealType()))
                    .filter(item ->
                        Boolean.TRUE.equals(item.getActive()))
                    .toList();

        // Preserve existing complete menus
        // when developer refresh is disabled.

        long distinctNames = oldItems.stream()
                .map(PregnancyFoodItem::getFoodName)
                .map(String::trim)
                .map(name -> name.toLowerCase(
                        java.util.Locale.ROOT))
                .distinct()
                .count();

        if (!refreshFoodMenus
                && oldItems.size() == 3
                && distinctNames == 3) {

            continue;
        }

        // Get three new options.

        List<String> options =
                PregnancyFoodMenuCatalog.getOptions(
                        weekNumber,
                        dayIndex,
                        mealType);

        // Avoid creating duplicate records.

        List<String> existingNames = oldItems.stream()
                .map(PregnancyFoodItem::getFoodName)
                .toList();

        if (existingNames.equals(options)) {
            continue;
        }

        // Deactivate old food records.

        for (PregnancyFoodItem oldItem : oldItems) {

            oldItem.setActive(false);
        }

        // Create three separate food options.

        for (int optionIndex = 0;
                optionIndex < options.size();
                optionIndex++) {

            PregnancyFoodItem item =
                    new PregnancyFoodItem();

            item.setMealType(mealType);

            item.setMealTime(mealTime);

            item.setFoodName(
                    options.get(optionIndex));

            item.setFoodDescription(
                    "Choose suitable portions and prepare safely.");

            item.setNutritionalBenefit(
                    "Part of a varied and balanced diet.");

            item.setDisplayOrder(
                    mealIndex * 3 + optionIndex + 1);

            item.setActive(true);

            schedule.addFoodItem(item);
        }
    }

    // Save all food items using JPA.

    scheduleRepository.save(schedule);
}

    private int getTrimester(int weekNumber) {

        if (weekNumber <= 12) {
            return 1;
        }

        if (weekNumber <= 27) {
            return 2;
        }

        return 3;
    }

    private String getFruits(int trimester) {

        if (trimester == 1) {
            return "Apple, orange, guava, banana and seasonal fruits";
        }

        if (trimester == 2) {
            return "Orange, guava, apple, pear and seasonal fruits";
        }

        return "Apple, orange, banana, pear and seasonal fruits";
    }

    private String getVegetables(int trimester) {

        if (trimester == 1) {
            return "Spinach, carrot, beans, pumpkin and broccoli";
        }

        if (trimester == 2) {
            return "Spinach, beetroot, carrot, beans and broccoli";
        }

        return "Carrot, spinach, beans, pumpkin and other cooked vegetables";
    }

    private String getNutrients(int trimester) {

        if (trimester == 1) {
            return "Folate, iron, protein, calcium and vitamin B12";
        }

        if (trimester == 2) {
            return "Iron, calcium, protein, vitamin D and folate";
        }

        return "Iron, calcium, protein, vitamin D and fibre";
    }

    private boolean isBlank(String value) {
        return value == null || value.isBlank();
    }
}
