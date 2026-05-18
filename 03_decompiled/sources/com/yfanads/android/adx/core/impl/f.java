package com.yfanads.android.adx.core.impl;

import com.yfanads.android.adx.core.model.AdxNativeAd;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class f implements com.yfanads.android.adx.download.dialog.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f12479a;
    public final /* synthetic */ NativeAdImpl b;

    public f(NativeAdImpl nativeAdImpl, String str) {
        this.b = nativeAdImpl;
        this.f12479a = str;
    }

    @Override // com.yfanads.android.adx.download.dialog.a
    public final void a(int i, int i2) {
    }

    @Override // com.yfanads.android.adx.download.dialog.a
    public final void a(boolean z) {
    }

    @Override // com.yfanads.android.adx.download.dialog.a
    public final void a() {
        this.b.reportAdInfo(4, null);
        this.b.reportAdInfo(5, null);
        com.yfanads.android.adx.utils.b.c(this.f12479a);
        AdxNativeAd.AdInteractionListener adInteractionListener = this.b.f12472a;
        if (adInteractionListener != null) {
            adInteractionListener.onDownloadTipsDismiss();
        }
    }
}
