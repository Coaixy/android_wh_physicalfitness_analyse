package com.byazt.ys;

import android.content.Context;
import android.content.Intent;

@com.byazt.od.st(st = {0, 1, 999, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class k {

    public interface st {
    }

    public static void st(Context context, Intent intent, st stVar) {
        if (context == null || intent == null) {
            return;
        }
        try {
            context.startActivity(intent);
        } catch (Throwable unused) {
        }
    }
}
