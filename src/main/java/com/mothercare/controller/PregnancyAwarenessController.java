
package com.mothercare.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import com.mothercare.entity.PregnancyAwarenessTranslation;
import com.mothercare.service.PregnancyAwarenessService;

@Controller
@RequestMapping("/pregnancy-awareness")
public class PregnancyAwarenessController {

    private final PregnancyAwarenessService awarenessService;

    public PregnancyAwarenessController(
            PregnancyAwarenessService awarenessService) {

        this.awarenessService = awarenessService;
    }

    // Awareness article cards
    @GetMapping
    public String showAwarenessArticles(Model model) {

        List<PregnancyAwarenessTranslation> articles =
                awarenessService.getArticles();

        model.addAttribute("articles", articles);

        model.addAttribute(
                "contentPage",
                "../pregnancy-awareness/awareness-list-content.jsp");

        return "common/layout";
    }

    // Full article details
    @GetMapping("/{contentId}")
    public String showArticleDetails(
            @PathVariable Long contentId,
            Model model) {

        PregnancyAwarenessTranslation article =
                awarenessService.getArticleDetails(contentId);

        model.addAttribute("article", article);

        model.addAttribute(
                "contentPage",
                "../pregnancy-awareness/awareness-detail-content.jsp");

        return "common/layout";
    }
}
