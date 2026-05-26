package guvi.com.example.product_catalog.controller;

import guvi.com.example.product_catalog.model.Feedback;
import guvi.com.example.product_catalog.repository.FeedbackRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class FeedbackController {
    private final FeedbackRepository feedbackRepository;

    public FeedbackController(FeedbackRepository feedbackRepository) {
        this.feedbackRepository = feedbackRepository;
    }

    // Step 2: GET /feedback displays the HTML form
    @GetMapping("/feedback")
    public String showFeedbackForm(Model model) {
        model.addAttribute("feedbackObj", new Feedback());
        return "feedback-form";
    }

    // Step 5 & 7: POST /saveFeedback handles form submission and displays feedback saved!
    @PostMapping("/saveFeedback")
    public String saveFeedback(@ModelAttribute("feedbackObj") Feedback feedback, Model model) {
        feedbackRepository.save(feedback);
        model.addAttribute("message", "feedback saved!");
        return "feedback-success";
    }
}