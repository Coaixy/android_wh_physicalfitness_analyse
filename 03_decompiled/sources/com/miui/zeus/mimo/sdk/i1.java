package com.miui.zeus.mimo.sdk;

import android.view.View;
import com.miui.zeus.mimo.sdk.ad.nativead.NativeAdUIController;
import com.miui.zeus.mimo.sdk.click.ClickAreaType;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class i1 implements z7 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ NativeAdUIController f6735a;

    public i1(NativeAdUIController nativeAdUIController) {
        this.f6735a = nativeAdUIController;
    }

    @Override // com.miui.zeus.mimo.sdk.z7
    public void onClick(View view, ClickAreaType clickAreaType) {
        this.f6735a.a(view, clickAreaType);
    }
}
