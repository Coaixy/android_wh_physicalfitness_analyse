package com.miui.zeus.mimo.sdk;

import android.app.Application;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class q5 implements n5 {
    @Override // com.miui.zeus.mimo.sdk.n5
    public void a(Application application) {
        if (e4.b == null) {
            synchronized (e4.class) {
                try {
                    if (e4.b == null) {
                        e4.b = new e4();
                    }
                } finally {
                }
            }
        }
        e4 e4Var = e4.b;
        e4Var.getClass();
        Thread.setDefaultUncaughtExceptionHandler(e4Var);
    }
}
