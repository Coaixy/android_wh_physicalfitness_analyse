package com.amap.api.col.p0003nsl;

import android.content.Context;
import android.view.View;
import android.widget.Toast;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class gb {

    /* renamed from: a, reason: collision with root package name */
    private static Toast f2635a;
    private static View b;

    private static void a(Context context) {
        if (f2635a == null) {
            f2635a = new Toast(context);
        }
        if (b == null) {
            b = Toast.makeText(context, "", 0).getView();
        }
        f2635a.setView(b);
    }

    public static void b(Context context, CharSequence charSequence) {
        if (context != null) {
            c(context.getApplicationContext(), charSequence);
        }
    }

    private static void c(Context context, CharSequence charSequence) {
        try {
            a(context);
            f2635a.setText(charSequence);
            f2635a.setDuration(0);
            f2635a.setGravity(17, 0, 0);
            f2635a.show();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static void a(Context context, CharSequence charSequence) {
        if (context != null) {
            c(context.getApplicationContext(), charSequence);
        }
    }
}
