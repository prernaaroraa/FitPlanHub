package com.hub.controller;

import com.hub.dao.SubscriptionDao;
import com.hub.pojo.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/subscriptions")
public class SubscriptionController {

    @Autowired private SubscriptionDao subscriptionDao;

    @PostMapping("/purchase/{planId}")
    public String purchase(@PathVariable Long planId,
                           @SessionAttribute(value="user", required=false) User user) {
        if (user == null) return "redirect:/login";
        subscriptionDao.subscribe(user.getId(), planId);
        return "redirect:/plans/" + planId;
    }
}