package com.miui.zeus.mimo.sdk;

import com.google.common.base.Ascii;
import com.miui.zeus.mimo.sdk.ad.template.TemplateUIController;
import com.miui.zeus.mimo.sdk.bean.MimoAdInfo;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class i3 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MimoAdInfo f6737a;
    public final /* synthetic */ TemplateUIController b;

    public i3(TemplateUIController templateUIController, MimoAdInfo mimoAdInfo) {
        this.b = templateUIController;
        this.f6737a = mimoAdInfo;
    }

    @Override // java.lang.Runnable
    public void run() {
        m.a(ijiami_1011.s.s.s.d(new byte[]{96, 83, 84, 70, 89, 2, Ascii.NAK, 0, 103, 121, 116, 9, 90, 66, 75, 89, 89, 15, 4, Ascii.ETB}, "46965c"), ijiami_1011.s.s.s.d(new byte[]{66, 68, 81, 87, 17, 81, 32, 1}, "7456e4"));
        TemplateUIController templateUIController = this.b;
        templateUIController.b = this.f6737a;
        templateUIController.a();
    }
}
