package com.miui.zeus.mimo.sdk;

import android.view.View;
import com.miui.zeus.mimo.sdk.click.ClickAreaType;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class q0 implements View.OnClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r0 f6842a;

    public q0(r0 r0Var) {
        this.f6842a = r0Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        this.f6842a.onClick(view, ClickAreaType.TYPE_OTHER);
    }
}
