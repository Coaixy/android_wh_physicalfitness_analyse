package com.kwad.components.core.innerEc.live.widget;

import android.view.View;
import android.view.ViewGroup;
import com.kwad.sdk.utils.ab;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class p {
    public static void b(ViewGroup viewGroup, View view) {
        try {
            Object i = ab.i(ab.a("com.kwad.yoga.YogaNodeJNIFinalizer", viewGroup.getClass().getClassLoader()));
            ab.callMethodOrThrow(i, "setFlexGrow", Float.valueOf(1.0f));
            ab.callMethodOrThrow(i, "setFlexShrink", Float.valueOf(1.0f));
            ab.callMethodOrThrow(viewGroup, "addView", view, i);
        } catch (Exception e) {
            com.kwad.sdk.core.d.c.printStackTraceOnly(e);
        }
    }
}
