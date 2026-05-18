package com.geetest.core;

import java.util.UUID;
import java.util.concurrent.ThreadFactory;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class w6 {

    /* renamed from: a, reason: collision with root package name */
    public static volatile ThreadFactory f4390a;

    public class a implements ThreadFactory {
        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable);
            thread.setName("OneLogin" + UUID.randomUUID().toString().substring(0, 3));
            if (v6.f4385a == null) {
                synchronized (v6.class) {
                    try {
                        if (v6.f4385a == null) {
                            v6.f4385a = new u6();
                        }
                    } finally {
                    }
                }
            }
            thread.setUncaughtExceptionHandler(v6.f4385a);
            return thread;
        }
    }

    public static ThreadFactory a() {
        if (f4390a == null) {
            synchronized (w6.class) {
                try {
                    if (f4390a == null) {
                        f4390a = new a();
                    }
                } finally {
                }
            }
        }
        return f4390a;
    }
}
