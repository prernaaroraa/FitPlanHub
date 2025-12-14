package com.hub.pojo;
import java.sql.Timestamp;

public class Subscription {
    private Long id;
    private Long userId;
    private Long planId;
    private Timestamp subscribedAt;

    public Subscription() {}

    public Subscription(Long id, Long userId, Long planId, Timestamp subscribedAt) {
        this.id = id;
        this.userId = userId;
        this.planId = planId;
        this.subscribedAt = subscribedAt;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public Long getPlanId() { return planId; }
    public void setPlanId(Long planId) { this.planId = planId; }

    public Timestamp getSubscribedAt() { return subscribedAt; }
    public void setSubscribedAt(Timestamp subscribedAt) { this.subscribedAt = subscribedAt; }

    @Override
    public String toString() {
        return "Subscription{id=" + id + ", userId=" + userId + ", planId=" + planId + ", subscribedAt=" + subscribedAt + "}";
    }
}
