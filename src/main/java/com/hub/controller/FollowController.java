package com.hub.controller;

import com.hub.dao.FollowDao;
import com.hub.dao.PlanDao;
import com.hub.dao.SubscriptionDao;
import com.hub.pojo.Plan;
import com.hub.pojo.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/follow")
public class FollowController {

    @Autowired private FollowDao followDao;

    @PostMapping("/{trainerId}/toggle")
    public String toggle(@PathVariable Long trainerId,
                         @SessionAttribute(value="user", required=false) User user) {
        if (user == null) return "redirect:/login";
        List<Long> followed = followDao.findFollowedTrainerIds(user.getId());
        if (followed.contains(trainerId)) followDao.unfollow(user.getId(), trainerId);
        else followDao.follow(user.getId(), trainerId);
        return "redirect:/trainer-profile?id=" + trainerId;
    }
}

@Controller
@RequestMapping("/feed")
class FeedController {

    @Autowired private FollowDao followDao;
    @Autowired private PlanDao planDao;
    @Autowired private SubscriptionDao subscriptionDao;

    @GetMapping
    public String feed(@SessionAttribute(value="user", required=false) User user, Model model) {
        if (user == null) return "redirect:/login";
        List<Long> ids = followDao.findFollowedTrainerIds(user.getId());
        List<Plan> plans = planDao.findByTrainerIds(ids);
        Set<Long> purchased = subscriptionDao.findPurchasedPlans(user.getId()).stream()
                .map(Plan::getId).collect(Collectors.toSet());
        model.addAttribute("plans", plans);
        model.addAttribute("purchased", purchased);
        return "feed";
    }
}