package com.heytap.msp.mobad.api;

import com.opos.mobad.g.e;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private static volatile e f4850a;

    private a() {
    }

    public static e a() {
        if (f4850a == null) {
            synchronized (a.class) {
                try {
                    if (f4850a == null) {
                        f4850a = new e();
                    }
                } finally {
                }
            }
        }
        return f4850a;
    }
}
