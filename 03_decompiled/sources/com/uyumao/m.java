package com.uyumao;

import android.content.SharedPreferences;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class m {

    /* renamed from: a, reason: collision with root package name */
    public static volatile m f11591a;
    public final SharedPreferences b = e.a().getSharedPreferences("um_social_azx", 0);

    public static m a() {
        if (f11591a == null) {
            synchronized (m.class) {
                try {
                    if (f11591a == null) {
                        f11591a = new m();
                    }
                } finally {
                }
            }
        }
        return f11591a;
    }
}
