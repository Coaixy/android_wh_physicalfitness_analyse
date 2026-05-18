package com.uyumao;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class l {

    /* renamed from: a, reason: collision with root package name */
    public static l f11590a;
    public ExecutorService b;

    public static l a() {
        if (f11590a == null) {
            synchronized (l.class) {
                try {
                    if (f11590a == null) {
                        f11590a = new l();
                    }
                } finally {
                }
            }
        }
        return f11590a;
    }

    public ExecutorService b() {
        if (this.b == null) {
            synchronized (l.class) {
                try {
                    if (this.b == null) {
                        this.b = Executors.newSingleThreadExecutor();
                    }
                } finally {
                }
            }
        }
        return this.b;
    }
}
