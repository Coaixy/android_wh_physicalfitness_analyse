package com.miui.zeus.mimo.sdk;

import android.view.View;
import com.miui.zeus.mimo.sdk.click.ClickAreaType;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class k0 implements z7 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j0 f6772a;

    public k0(j0 j0Var) {
        this.f6772a = j0Var;
    }

    @Override // com.miui.zeus.mimo.sdk.z7
    public void onClick(View view, ClickAreaType clickAreaType) {
        j0 j0Var = this.f6772a;
        b8 b8Var = j0Var.l;
        if (b8Var != null) {
            j0Var.m = b8Var.getExtShakeInfo();
            this.f6772a.removeShakeView();
        }
        z7 z7Var = this.f6772a.j;
        if (z7Var != null) {
            z7Var.onClick(view, clickAreaType);
        }
    }
}
