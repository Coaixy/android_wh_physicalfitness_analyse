package com.miui.zeus.mimo.sdk;

import android.view.View;
import com.miui.zeus.mimo.sdk.view.component.ImageICP;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class a8 implements View.OnClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z7 f6548a;
    public final /* synthetic */ ImageICP b;

    public a8(ImageICP imageICP, z7 z7Var) {
        this.b = imageICP;
        this.f6548a = z7Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        this.f6548a.onClick(view, this.b.getClickAreaType());
    }
}
