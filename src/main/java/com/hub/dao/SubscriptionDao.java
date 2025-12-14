package com.hub.dao;

import com.hub.pojo.Plan;
import com.hub.pojo.Subscription;
import java.util.List;
public interface SubscriptionDao {
    boolean isSubscribed(Long userId, Long planId);
    Long subscribe(Long userId, Long planId);
    List<Plan> findPurchasedPlans(Long userId);
}
