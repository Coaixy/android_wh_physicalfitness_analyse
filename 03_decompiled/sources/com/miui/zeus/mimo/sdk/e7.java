package com.miui.zeus.mimo.sdk;

import android.view.View;
import android.widget.ImageView;
import com.miui.zeus.mimo.sdk.view.MimoGiftBoxView;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class e7 implements View.OnClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z7 f6692a;
    public final /* synthetic */ ImageView b;
    public final /* synthetic */ MimoGiftBoxView c;

    public e7(MimoGiftBoxView mimoGiftBoxView, z7 z7Var, ImageView imageView) {
        this.c = mimoGiftBoxView;
        this.f6692a = z7Var;
        this.b = imageView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        this.f6692a.onClick(this.b, this.c.getClickAreaType());
    }
}
