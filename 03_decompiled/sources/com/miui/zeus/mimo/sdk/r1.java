package com.miui.zeus.mimo.sdk;

import android.view.View;
import com.miui.zeus.mimo.sdk.ad.nativead.NativeAdUIController;
import com.miui.zeus.mimo.sdk.ad.nativead.view.NativeAdView;
import com.miui.zeus.mimo.sdk.bean.MimoAdInfo;
import com.miui.zeus.mimo.sdk.common.ViewEventHelper;
import com.miui.zeus.mimo.sdk.track.info.AdEvent;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class r1 implements View.OnClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ NativeAdUIController f6851a;

    public r1(NativeAdUIController nativeAdUIController) {
        this.f6851a = nativeAdUIController;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NativeAdUIController nativeAdUIController = this.f6851a;
        x5 x5Var = new x5(view, nativeAdUIController.f6565a, nativeAdUIController.v, nativeAdUIController.w, new View[]{nativeAdUIController.u}, ((NativeAdView) nativeAdUIController.f6565a).getViewEventInfo(), true, true);
        AdEvent adEvent = AdEvent.CLOSE;
        f6 a2 = f6.a(null, x5Var.f6987a, null);
        MimoAdInfo mimoAdInfo = nativeAdUIController.d;
        ViewEventHelper viewEventHelper = nativeAdUIController.l;
        b.a(adEvent, mimoAdInfo, viewEventHelper != null ? viewEventHelper.f6667a : null, a2);
        NativeAdUIController.b bVar = nativeAdUIController.f;
        if (bVar != null) {
            bVar.onAdClosed();
        }
        nativeAdUIController.a();
    }
}
