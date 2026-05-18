package com.obs.services.model;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class RouteRule {
    private RouteRuleCondition condition;
    private Redirect redirect;

    public RouteRuleCondition getCondition() {
        return this.condition;
    }

    public Redirect getRedirect() {
        return this.redirect;
    }

    public void setCondition(RouteRuleCondition routeRuleCondition) {
        this.condition = routeRuleCondition;
    }

    public void setRedirect(Redirect redirect) {
        this.redirect = redirect;
    }

    public String toString() {
        return "RouteRule [condition=" + this.condition + ", redirect=" + this.redirect + "]";
    }
}
