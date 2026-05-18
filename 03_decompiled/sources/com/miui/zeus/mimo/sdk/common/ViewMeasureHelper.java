package com.miui.zeus.mimo.sdk.common;

import android.view.View;
import android.view.ViewTreeObserver;
import com.miui.zeus.mimo.sdk.h6;
import com.miui.zeus.mimo.sdk.j6;
import ijiami_1011.NCall;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class ViewMeasureHelper {

    /* renamed from: a, reason: collision with root package name */
    public j6 f6668a;
    public Runnable b;

    public class a implements ViewTreeObserver.OnGlobalLayoutListener {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ View f6669a;
        public final /* synthetic */ View b;
        public final /* synthetic */ View[] c;
        public final /* synthetic */ boolean d;
        public final /* synthetic */ boolean e;

        public a(View view, View view2, View[] viewArr, boolean z, boolean z2) {
            this.f6669a = view;
            this.b = view2;
            this.c = viewArr;
            this.d = z;
            this.e = z2;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            NCall.IV(new Object[]{411, this});
        }
    }

    public ViewMeasureHelper(View view, View view2, View view3, View[] viewArr, boolean z, boolean z2, boolean z3) {
        if (view == null) {
            return;
        }
        if (z3) {
            view.getViewTreeObserver().addOnGlobalLayoutListener(new a(view, view3, viewArr, z, z2));
        } else {
            a(view, view2, view3, viewArr, z, z2);
        }
    }

    public final h6 a(View view) {
        return (h6) NCall.IL(new Object[]{416, this, view});
    }

    public void a(Runnable runnable) {
        NCall.IV(new Object[]{417, this, runnable});
    }

    public final boolean a(View view, View view2, View view3, View[] viewArr, boolean z, boolean z2) {
        return NCall.IZ(new Object[]{418, this, view, view2, view3, viewArr, Boolean.valueOf(z), Boolean.valueOf(z2)});
    }
}
