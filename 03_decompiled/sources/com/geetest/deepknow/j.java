package com.geetest.deepknow;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class j {

    /* renamed from: a, reason: collision with root package name */
    private static volatile j f4416a;
    private static volatile ExecutorService b;

    public static j a() {
        if (f4416a == null) {
            synchronized (j.class) {
                try {
                    if (f4416a == null) {
                        f4416a = new j();
                        b = Executors.newFixedThreadPool(5);
                        Executors.newScheduledThreadPool(3);
                    }
                } finally {
                }
            }
        }
        return f4416a;
    }

    public void a(Runnable runnable) {
        if (runnable != null) {
            try {
                b.execute(runnable);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
