package com.miui.zeus.mimo.sdk;

import android.view.View;
import com.miui.zeus.mimo.sdk.click.ClickAreaType;
import com.miui.zeus.mimo.sdk.click.ClickEventType;
import com.miui.zeus.mimo.sdk.video.MimoMediaView;
import com.miui.zeus.mimo.sdk.view.MimoVideoTipsView;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class g2 implements MimoVideoTipsView.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f2 f6718a;

    public g2(f2 f2Var) {
        this.f6718a = f2Var;
    }

    @Override // com.miui.zeus.mimo.sdk.view.MimoVideoTipsView.d
    public void a(View view, ClickAreaType clickAreaType) {
        if (this.f6718a.f.a(clickAreaType) == ClickEventType.CLICK_AUTO_DOWNLOAD) {
            f2 f2Var = this.f6718a;
            f2Var.p.a(view, f2Var.f, false, null);
        }
        this.f6718a.onClick(view, clickAreaType);
    }

    @Override // com.miui.zeus.mimo.sdk.view.MimoVideoTipsView.d
    public void a() {
        MimoMediaView mimoMediaView = this.f6718a.b;
        if (mimoMediaView != null) {
            mimoMediaView.c();
        }
        this.f6718a.e();
    }
}
