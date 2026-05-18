package com.miui.zeus.mimo.sdk;

import android.view.View;
import com.miui.zeus.mimo.sdk.click.ClickAreaType;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class l2 implements View.OnClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r2 f6785a;

    public l2(r2 r2Var) {
        this.f6785a = r2Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        this.f6785a.onClick(view, ClickAreaType.TYPE_END_PICTURE);
    }
}
