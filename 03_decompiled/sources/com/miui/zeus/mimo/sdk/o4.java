package com.miui.zeus.mimo.sdk;

import android.content.Context;
import com.google.common.base.Ascii;
import java.io.File;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class o4 extends b5 {
    public static volatile o4 f;

    public o4(y4 y4Var, v4 v4Var) {
        super(y4Var, v4Var);
    }

    public static o4 a() {
        if (f == null) {
            a(p8.f6839a);
        }
        return f;
    }

    public static void a(Context context) {
        a5 a5Var;
        if (f == null) {
            synchronized (o4.class) {
                if (f == null) {
                    String a2 = b.a(context, ijiami_1011.s.s.s.d(new byte[]{8, 94, 85, 13, 102, 66, 4, Ascii.SYN}, "e78b90"));
                    String str = a5.c;
                    try {
                        a5Var = new a5();
                        a5Var.b = p4.a(new File(a2), 1, 1, 524288000L);
                    } catch (Exception unused) {
                        a5Var = null;
                    }
                    f = new o4(a5Var, new x4());
                }
            }
        }
    }
}
