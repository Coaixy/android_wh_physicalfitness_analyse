package com.flyjingfish.android_aop_annotation.utils;

import com.flyjingfish.android_aop_annotation.AndroidAopJoinPoint;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class JoinPointLock {
    private volatile AndroidAopJoinPoint joinPoint;

    public AndroidAopJoinPoint getJoinPoint() {
        return this.joinPoint;
    }

    public void setJoinPoint(AndroidAopJoinPoint androidAopJoinPoint) {
        this.joinPoint = androidAopJoinPoint;
    }
}
