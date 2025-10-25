package com.Subscription.Manager.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.Subscription.Manager.entity.Subscription;
import com.Subscription.Manager.service.SubscriptionService;
import com.Subscription.Manager.service.UserService;

@Controller
@RequestMapping("/subscriptions")
public class SubscriptionController {

    @Autowired
    private SubscriptionService subscriptionService;

    @Autowired
    private UserService userService;

    // Show all subscriptions
    @GetMapping
    public String getAllSubscriptions(Model model) {
        model.addAttribute("subscriptions", subscriptionService.getAllSubscriptions());
        return "subscriptions/list";  // Thymeleaf page: src/main/resources/templates/subscriptions/list.html
    }

    // Show form to add new subscription
    @GetMapping("/new")
    public String createSubscriptionForm(Model model) {
        model.addAttribute("subscription", new Subscription());
        model.addAttribute("users", userService.getAllUsers());
        return "subscriptions/form";  // Thymeleaf page: src/main/resources/templates/subscriptions/form.html
    }

    // Save new subscription
    @PostMapping
    public String createSubscription(@ModelAttribute Subscription subscription) {
        subscriptionService.createSubscription(subscription);
        return "redirect:/subscriptions";
    }

    // Show form to edit subscription
    @GetMapping("/edit/{id}")
    public String editSubscriptionForm(@PathVariable Long id, Model model) {
        model.addAttribute("subscription", subscriptionService.getSubscriptionById(id).orElseThrow());
        model.addAttribute("users", userService.getAllUsers());
        return "subscriptions/form";
    }

    // Update subscription
    @PostMapping("/update/{id}")
    public String updateSubscription(@PathVariable Long id, @ModelAttribute Subscription subscription) {
        subscriptionService.updateSubscription(id, subscription);
        return "redirect:/subscriptions";
    }

    // Delete subscription
    @GetMapping("/delete/{id}")
    public String deleteSubscription(@PathVariable Long id) {
        subscriptionService.deleteSubscription(id);
        return "redirect:/subscriptions";
    }
}
