package com.miui.zeus.safe.sdk.config;

import com.miui.zeus.safe.sdk.c;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class RootConfig {
    public boolean isRooted() {
        if (c.h == null) {
            synchronized (c.class) {
                try {
                    if (c.h == null) {
                        c.h = new c();
                    }
                } finally {
                }
            }
        }
        return c.h.f7009a;
    }
}
