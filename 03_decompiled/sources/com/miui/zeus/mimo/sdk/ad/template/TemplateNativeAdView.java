package com.miui.zeus.mimo.sdk.ad.template;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.google.common.base.Ascii;
import com.miui.zeus.mimo.sdk.ad.template.TemplateUIController;
import com.miui.zeus.mimo.sdk.base.BaseAdView;
import com.miui.zeus.mimo.sdk.bean.MimoAdInfo;
import com.miui.zeus.mimo.sdk.c3;
import ijiami_1011.NCall;
import ijiami_1011.s.s.s;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class TemplateNativeAdView extends BaseAdView implements c3 {
    private final String TAG;
    private TemplateUIController.a mAdListener;

    public class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Throwable f6627a;

        public a(Throwable th) {
            this.f6627a = th;
        }

        @Override // java.lang.Runnable
        public void run() {
            NCall.IV(new Object[]{121, this});
        }
    }

    public TemplateNativeAdView(Context context) {
        super(context);
        this.TAG = s.d(new byte[]{102, 81, 8, 65, 14, 2, Ascii.NAK, 0, 124, 81, 67, 15, 68, 81, 55, 84, 15, 12, Ascii.NAK, 0, 115, 84, 97, 15, 87, 67}, "24e1bc");
    }

    @Override // com.miui.zeus.mimo.sdk.c3
    public int getRequestMinHeight() {
        return NCall.II(new Object[]{92, this});
    }

    @Override // com.miui.zeus.mimo.sdk.c3
    public int getRequestMinWidth() {
        return NCall.II(new Object[]{93, this});
    }

    @Override // com.miui.zeus.mimo.sdk.c3
    public View getRootAdView() {
        return (View) NCall.IL(new Object[]{94, this});
    }

    @Override // com.miui.zeus.mimo.sdk.common.CommonEventImpl, com.miui.zeus.mimo.sdk.r3
    public void onClickCloseView() {
        NCall.IV(new Object[]{95, this});
    }

    @Override // com.miui.zeus.mimo.sdk.common.CommonEventImpl, com.miui.zeus.mimo.sdk.r3
    public void onClicked() {
        NCall.IV(new Object[]{96, this});
    }

    @Override // com.miui.zeus.mimo.sdk.common.CommonEventImpl
    public void onViewCreateFailed(Throwable th) {
        NCall.IV(new Object[]{97, this, th});
    }

    @Override // com.miui.zeus.mimo.sdk.common.CommonEventImpl
    public void onViewCreateSuccess() {
        NCall.IV(new Object[]{98, this});
    }

    @Override // com.miui.zeus.mimo.sdk.c3
    public void setAdInfo(Activity activity, MimoAdInfo mimoAdInfo) {
        NCall.IV(new Object[]{99, this, activity, mimoAdInfo});
    }

    @Override // com.miui.zeus.mimo.sdk.c3
    public void setTemplateUIControllerAdListener(TemplateUIController.a aVar) {
        NCall.IV(new Object[]{100, this, aVar});
    }
}
