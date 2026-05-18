package com.baidu.mobads.sdk.internal;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    private static volatile c f3560a;

    public interface a {

        /* renamed from: a, reason: collision with root package name */
        public static final String f3561a = "remote_adserv";
        public static final String b = "remote_novel";
    }

    private c() {
    }

    public static c a() {
        if (f3560a == null) {
            synchronized (c.class) {
                try {
                    if (f3560a == null) {
                        f3560a = new c();
                    }
                } finally {
                }
            }
        }
        return f3560a;
    }

    public as a(String str) {
        return new as(str);
    }
}
