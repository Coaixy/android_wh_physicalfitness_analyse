package com.miui.zeus.mimo.sdk;

import android.view.View;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import java.math.BigDecimal;
import java.util.ArrayList;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class x5 {

    /* renamed from: a, reason: collision with root package name */
    public e6 f6987a;

    public x5(View view, View view2, View view3, View view4, View[] viewArr, i6 i6Var, boolean z, boolean z2) {
        e6 e6Var;
        String valueOf;
        h6 a2;
        if (view2 != null) {
            int width = view2.getWidth();
            int height = view2.getHeight();
            if (width <= 0 || height <= 0) {
                return;
            }
            e6 e6Var2 = new e6();
            this.f6987a = e6Var2;
            e6Var2.a(ijiami_1011.s.s.s.d(new byte[]{6, 88, 89, 82, 91, 100, 8, 0, 69, 121, 89, 0, 10}, "e40102"), a(view));
            this.f6987a.a(ijiami_1011.s.s.s.d(new byte[]{85, 84, 88, Ascii.ETB, 85, 52, 8, 0, 69, 121, 89, 0, 89}, "687d0b"), a(view3));
            this.f6987a.a(ijiami_1011.s.s.s.d(new byte[]{7, 10, 8, 76, 89, 90, 15, 0, SignedBytes.MAX_POWER_OF_TWO, 102, 94, 3, 19, 44, 8, 94, 87}, "def883"), a(view2));
            this.f6987a.a(ijiami_1011.s.s.s.d(new byte[]{94, 84, 81, 81, 92, 110, 8, 0, 69, 121, 89, 0, 93}, "253408"), a(view4));
            if (viewArr != null && viewArr.length > 0) {
                ArrayList arrayList = new ArrayList();
                for (View view5 : viewArr) {
                    if (view5 != null && (a2 = a(view5)) != null) {
                        arrayList.add(a2);
                    }
                }
                this.f6987a.f6691a = arrayList;
            }
            if (i6Var != null) {
                e6 e6Var3 = this.f6987a;
                e6Var3.c = i6Var.g + i6Var.f6741a;
                e6Var3.d = i6Var.h + i6Var.b;
            }
            float a3 = (z || z2) ? b.a(view2, true) : 0.0f;
            if (z) {
                this.f6987a.e = b.b(a3, 2);
            }
            if (z2) {
                if (new BigDecimal(a3).compareTo(new BigDecimal(1.0d)) < 0) {
                    e6Var = this.f6987a;
                    valueOf = String.valueOf(true);
                } else {
                    e6Var = this.f6987a;
                    valueOf = String.valueOf(false);
                }
                e6Var.f = valueOf;
            }
        }
    }

    public final h6 a(View view) {
        if (view == null) {
            return null;
        }
        h6 h6Var = new h6();
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        h6Var.c = iArr[0];
        h6Var.d = iArr[1];
        h6Var.f6731a = view.getWidth();
        h6Var.b = view.getHeight();
        h6Var.e = b.b(b.a(view, true), 2);
        h6Var.f = String.valueOf(b.b(view));
        return h6Var;
    }
}
