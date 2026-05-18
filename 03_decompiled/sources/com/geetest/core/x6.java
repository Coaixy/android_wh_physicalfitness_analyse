package com.geetest.core;

import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class x6 {
    public static volatile x6 b;

    /* renamed from: a, reason: collision with root package name */
    public final ThreadPoolExecutor f4393a = new ThreadPoolExecutor(15, 15, 0, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), w6.a());

    public x6() {
        Executors.newScheduledThreadPool(5, w6.a());
        Executors.newSingleThreadExecutor(w6.a());
    }
}
