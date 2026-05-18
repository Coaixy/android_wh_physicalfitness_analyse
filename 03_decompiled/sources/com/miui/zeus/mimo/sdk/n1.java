package com.miui.zeus.mimo.sdk;

import com.miui.zeus.mimo.sdk.ad.nativead.NativeAdUIController;
import com.miui.zeus.mimo.sdk.view.AdImpressMonitor;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class n1 implements AdImpressMonitor.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ NativeAdUIController f6807a;

    public n1(NativeAdUIController nativeAdUIController) {
        this.f6807a = nativeAdUIController;
    }

    @Override // com.miui.zeus.mimo.sdk.view.AdImpressMonitor.a
    public void onAdShow() {
        NativeAdUIController.a(this.f6807a);
    }
}
