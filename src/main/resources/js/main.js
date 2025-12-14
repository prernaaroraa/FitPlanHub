// main.js – FitPlanHub frontend logic
// Loaded globally in JSP pages via <script src="/resources/js/main.js"></script>

// Run once DOM is ready
document.addEventListener("DOMContentLoaded", () => {
    initAlerts();
    initDeleteConfirm();
    initFollowButtons();
    initSubscribeButtons();
});

// -----------------------------
// Alert auto-dismiss
// -----------------------------
function initAlerts() {
    const alerts = document.querySelectorAll(".alert");
    alerts.forEach(alert => {
        setTimeout(() => {
            alert.style.display = "none";
        }, 4000); // hide after 4s
    });
}

// -----------------------------
// Confirm before deleting a plan
// -----------------------------
function initDeleteConfirm() {
    const deleteForms = document.querySelectorAll("form.delete-form");
    deleteForms.forEach(form => {
        form.addEventListener("submit", e => {
            if (!confirm("Are you sure you want to delete this plan?")) {
                e.preventDefault();
            }
        });
    });
}

// -----------------------------
// Follow / Unfollow trainer
// -----------------------------
function initFollowButtons() {
    const followBtns = document.querySelectorAll(".follow-btn");
    followBtns.forEach(btn => {
        btn.addEventListener("click", async () => {
            const trainerId = btn.dataset.trainerId;
            const action = btn.dataset.action; // "follow" or "unfollow"

            try {
                const res = await fetch(`/follow/${trainerId}/toggle`, {
                    method: "POST"
                });
                if (res.ok) {
                    // Toggle button text
                    btn.textContent = (action === "follow") ? "Unfollow" : "Follow";
                    btn.dataset.action = (action === "follow") ? "unfollow" : "follow";
                } else {
                    alert("Failed to update follow status");
                }
            } catch (err) {
                console.error(err);
                alert("Error contacting server");
            }
        });
    });
}

// -----------------------------
// Subscribe to a plan
// -----------------------------
function initSubscribeButtons() {
    const subBtns = document.querySelectorAll(".subscribe-btn");
    subBtns.forEach(btn => {
        btn.addEventListener("click", async () => {
            const planId = btn.dataset.planId;

            try {
                const res = await fetch(`/subscriptions/purchase/${planId}`, {
                    method: "POST"
                });
                if (res.ok) {
                    alert("Subscribed successfully!");
                    // Optionally reload page to show full plan access
                    window.location.reload();
                } else {
                    alert("Subscription failed");
                }
            } catch (err) {
                console.error(err);
                alert("Error contacting server");
            }
        });
    });
}

// -----------------------------
// Form validation helper
// -----------------------------
function validateForm(formId) {
    const form = document.getElementById(formId);
    if (!form) return true;

    let valid = true;
    form.querySelectorAll("input[required], textarea[required]").forEach(el => {
        if (!el.value.trim()) {
            el.classList.add("error");
            valid = false;
        } else {
            el.classList.remove("error");
        }
    });

    if (!valid) {
        alert("Please fill all required fields");
    }
    return valid;
}