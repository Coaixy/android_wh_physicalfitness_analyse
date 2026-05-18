package com.miui.zeus.mimo.sdk;

import android.view.View;
import com.miui.zeus.mimo.sdk.click.ClickAreaType;
import com.miui.zeus.mimo.sdk.view.MimoVideoTipsView;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class h7 implements z7 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z7 f6732a;
    public final /* synthetic */ MimoVideoTipsView b;

    public h7(MimoVideoTipsView mimoVideoTipsView, z7 z7Var) {
        this.b = mimoVideoTipsView;
        this.f6732a = z7Var;
    }

    @Override // com.miui.zeus.mimo.sdk.z7
    public void onClick(View view, ClickAreaType clickAreaType) {
        this.b.a();
        z7 z7Var = this.f6732a;
        if (z7Var != null) {
            z7Var.onClick(view, clickAreaType);
        }
    }
}
