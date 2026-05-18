package com.miui.zeus.mimo.sdk;

import android.content.DialogInterface;
import com.miui.zeus.mimo.sdk.video.MimoMediaView;
import com.miui.zeus.mimo.sdk.view.MimoVideoTipsView;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class j2 implements DialogInterface.OnDismissListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f2 f6760a;

    public j2(f2 f2Var) {
        this.f6760a = f2Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        MimoMediaView mimoMediaView;
        c7 c7Var = this.f6760a.n;
        boolean z = false;
        boolean z2 = c7Var != null && c7Var.isShowing();
        MimoVideoTipsView mimoVideoTipsView = this.f6760a.d;
        if (mimoVideoTipsView != null && mimoVideoTipsView.getVisibility() == 0) {
            z = true;
        }
        if (z2 || z || (mimoMediaView = this.f6760a.b) == null) {
            return;
        }
        mimoMediaView.c();
    }
}
