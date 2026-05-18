package com.zjwh.android_wh_physicalfitness.entity;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class SignInIndexInfoBean {
    private long currentTime;
    private SignInBean signin;

    public long getCurrentTime() {
        return this.currentTime;
    }

    public SignInBean getSignin() {
        return this.signin;
    }

    public void setCurrentTime(long currentTime) {
        this.currentTime = currentTime;
    }

    public void setSignin(SignInBean signin) {
        this.signin = signin;
    }

    public String toString() {
        return "SignInIndexInfoBean{currentTime=" + this.currentTime + ", signin=" + this.signin + '}';
    }
}
