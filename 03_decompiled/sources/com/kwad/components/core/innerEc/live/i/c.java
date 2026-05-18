package com.kwad.components.core.innerEc.live.i;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.kwad.sdk.utils.ai;
import com.kwad.sdk.utils.bd;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class c {
    private static final CharSequence Xl = "navigationBarBackground";
    public static final Float Xm = Float.valueOf(263.0f);
    public static final Float Xn = Float.valueOf(201.5f);
    private static int Xo = ai.Vr();
    private static int Xp;
    private static int Xq;

    public static boolean a(Context context, Window window, int[] iArr) {
        if (bd.VT()) {
            return com.kwad.sdk.c.a.a.bB(context).y > 0;
        }
        ViewGroup viewGroup = (ViewGroup) window.getDecorView();
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt != null && childAt.getId() != -1) {
                if (TextUtils.equals(Xl, context.getResources().getResourceEntryName(childAt.getId())) && childAt.getVisibility() == 0) {
                    iArr[0] = childAt.getHeight();
                    return true;
                }
            }
        }
        return false;
    }

    public static void aS(int i) {
        if (i == Xo) {
            return;
        }
        Xo = i;
        ai.fM(i);
    }

    public static int ax(Context context) {
        return com.kwad.sdk.c.a.a.a(context, 20.0f);
    }

    public static int ay(Context context) {
        if (Xq == 0) {
            Xq = com.kwad.sdk.c.a.a.bB(context).y;
            int identifier = context.getResources().getIdentifier("navigation_bar_height", "dimen", "android");
            if (identifier > 0) {
                Xq = context.getResources().getDimensionPixelSize(identifier);
            }
        }
        return Xq;
    }

    public static int b(Context context, boolean z) {
        if (Xp == 0) {
            Xp = com.kwad.sdk.c.a.a.bD(context).y;
        }
        return Xp;
    }

    public static int c(Context context, boolean z) {
        return com.kwad.sdk.c.a.a.a(context, Xm.floatValue());
    }

    public static int sJ() {
        return Xo;
    }
}
