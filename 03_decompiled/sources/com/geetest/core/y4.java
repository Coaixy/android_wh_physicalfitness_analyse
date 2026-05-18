package com.geetest.core;

import java.util.concurrent.CountDownLatch;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class y4 implements a5 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String[] f4396a;
    public final /* synthetic */ CountDownLatch b;

    public y4(String[] strArr, CountDownLatch countDownLatch) {
        this.f4396a = strArr;
        this.b = countDownLatch;
    }

    public void a(String str) {
        this.f4396a[0] = str;
        this.b.countDown();
    }
}
