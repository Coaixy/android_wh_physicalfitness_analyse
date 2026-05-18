package com.miui.zeus.mimo.sdk;

import android.view.View;
import com.miui.zeus.mimo.sdk.click.ClickAreaType;
import com.miui.zeus.mimo.sdk.click.ClickEventType;
import com.miui.zeus.mimo.sdk.view.MimoVideoTipsView;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class b1 implements MimoVideoTipsView.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a1 f6630a;

    public b1(a1 a1Var) {
        this.f6630a = a1Var;
    }

    @Override // com.miui.zeus.mimo.sdk.view.MimoVideoTipsView.d
    public void a(View view, ClickAreaType clickAreaType) {
        if (this.f6630a.d.a(clickAreaType) == ClickEventType.CLICK_AUTO_DOWNLOAD) {
            a1 a1Var = this.f6630a;
            a1Var.r.a(view, a1Var.d, false, null);
        }
        this.f6630a.onClick(view, clickAreaType);
    }

    @Override // com.miui.zeus.mimo.sdk.view.MimoVideoTipsView.d
    public void a() {
        this.f6630a.b.c();
        this.f6630a.q.setVisibility(0);
    }
}
