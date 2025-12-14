package com.hub.controller;


import com.hub.dao.PlanDao;
import com.hub.dao.SubscriptionDao;
import com.hub.pojo.Plan;
import com.hub.pojo.Role;
import com.hub.pojo.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/plans")
public class PlanController {

    @Autowired private PlanDao planDao;
    @Autowired private SubscriptionDao subscriptionDao;

    @GetMapping
    public String list(Model model) {
        List<Plan> plans = planDao.findAll();
        model.addAttribute("plans", plans);
        return "landing";
    }

    @GetMapping("/{id}")
    public String details(@PathVariable Long id,
                          @SessionAttribute(value = "user", required = false) User user,
                          Model model) {
        Plan p = planDao.findById(id);
        if (p == null) { model.addAttribute("error", "Plan not found"); return "plan"; }
        boolean subscribed = user != null && subscriptionDao.isSubscribed(user.getId(), id);
        model.addAttribute("plan", p);
        model.addAttribute("preview", !subscribed);
        return "plan";
    }

    // Trainer dashboard views
    @GetMapping("/dashboard")
    public String dashboard(@SessionAttribute(value="user", required=false) User user, Model model) {
        if (user == null || user.getRole() != Role.TRAINER) return "redirect:/login";
        List<Plan> mine = planDao.findByTrainer(user.getId());
        model.addAttribute("plans", mine);
        return "trainer-dashboard";
    }

    @PostMapping
    public String create(@SessionAttribute(value="user", required=false) User user,
                         @ModelAttribute Plan plan) {
        if (user == null || user.getRole() != Role.TRAINER) return "redirect:/login";
        plan.setTrainerId(user.getId());
        planDao.create(plan);
        return "redirect:/plans/dashboard";
    }

    @PostMapping("/{id}/update")
    public String update(@PathVariable Long id,
                         @SessionAttribute(value="user", required=false) User user,
                         @ModelAttribute Plan plan) {
        if (user == null || user.getRole() != Role.TRAINER) return "redirect:/login";
        plan.setId(id);
        plan.setTrainerId(user.getId());
        planDao.update(plan);
        return "redirect:/plans/dashboard";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id,
                         @SessionAttribute(value="user", required=false) User user) {
        if (user == null || user.getRole() != Role.TRAINER) return "redirect:/login";
        planDao.delete(id, user.getId());
        return "redirect:/plans/dashboard";
    }
}