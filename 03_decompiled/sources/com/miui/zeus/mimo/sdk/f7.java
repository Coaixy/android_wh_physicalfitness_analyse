package com.miui.zeus.mimo.sdk;

import android.view.View;
import com.miui.zeus.mimo.sdk.view.MimoGiftBoxView;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class f7 implements View.OnClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z7 f6713a;
    public final /* synthetic */ MimoGiftBoxView b;

    public f7(MimoGiftBoxView mimoGiftBoxView, z7 z7Var) {
        this.b = mimoGiftBoxView;
        this.f6713a = z7Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        z7 z7Var = this.f6713a;
        MimoGiftBoxView mimoGiftBoxView = this.b;
        z7Var.onClick(mimoGiftBoxView.b, mimoGiftBoxView.getClickAreaType());
    }
}
