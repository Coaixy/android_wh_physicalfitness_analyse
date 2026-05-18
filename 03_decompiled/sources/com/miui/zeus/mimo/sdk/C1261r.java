package com.miui.zeus.mimo.sdk;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;

/* renamed from: com.miui.zeus.mimo.sdk.r, reason: case insensitive filesystem */
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class C1261r {
    public static final String c = ijiami_1011.s.s.s.d(new byte[]{17}, "c51a21");

    /* renamed from: a, reason: collision with root package name */
    public final Context f6848a;
    public p b;

    public C1261r(Context context) {
        this.f6848a = context;
    }

    public void a(String str, n nVar) {
        m.a(c, ijiami_1011.s.s.s.d(new byte[]{SignedBytes.MAX_POWER_OF_TWO, 3, 4, 91, 68, Ascii.SYN, 4, Ascii.ETB, Byte.MAX_VALUE, 81, 69, 13, 87, Ascii.DC2, 49, 87, 84, 7, 8, 19, 87, 66}, "2fc27b"));
        if (this.b != null) {
            return;
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(ijiami_1011.s.s.s.d(new byte[]{6, 14, 88, Ascii.SYN, 79, 15, 0, 10, 95, 89, Ascii.EM, 11, 4, 19, 94, 93, 67, 72, 37, 42, 101, 126, 123, 41, 36, 37, 106, 113, 121, 53, 53, 36, 126, 124, 104, 52, 32, 50, 96, 116, 99}, "ea587f"));
        p pVar = new p(str);
        this.b = pVar;
        pVar.f6827a = nVar;
        if (Build.VERSION.SDK_INT >= 33) {
            this.f6848a.registerReceiver(pVar, intentFilter, 2);
        } else {
            this.f6848a.registerReceiver(pVar, intentFilter);
        }
    }

    public void a() {
        try {
            if (this.b != null) {
                m.a(c, ijiami_1011.s.s.s.d(new byte[]{17, 93, 101, 87, 95, 81, Ascii.DC2, 17, 87, 66, 122, 7, Ascii.SYN, 88, 82, 70, 106, 93, 2, 0, 91, 70, 82, Ascii.DC4}, "d37288"));
                p pVar = this.b;
                pVar.f6827a = null;
                this.f6848a.unregisterReceiver(pVar);
                this.b = null;
            }
        } catch (Exception e) {
            m.b(c, ijiami_1011.s.s.s.d(new byte[]{Ascii.ETB, 88, 98, 83, 80, 95, Ascii.DC2, 17, 87, 66, 122, 7, 16, 93, 85, 66, 101, 83, 2, 0, 91, 70, 82, Ascii.DC4}, "b60676"), e);
        }
    }
}
