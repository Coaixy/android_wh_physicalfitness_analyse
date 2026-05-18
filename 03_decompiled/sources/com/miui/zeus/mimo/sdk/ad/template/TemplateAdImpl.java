package com.miui.zeus.mimo.sdk.ad.template;

import android.os.Handler;
import android.view.ViewGroup;
import com.miui.zeus.mimo.sdk.ADParams;
import com.miui.zeus.mimo.sdk.TemplateAd;
import com.miui.zeus.mimo.sdk.base.BaseAdImpl;
import com.miui.zeus.mimo.sdk.bean.MimoAdInfo;
import com.miui.zeus.mimo.sdk.d3;
import com.miui.zeus.mimo.sdk.h4;
import com.miui.zeus.mimo.sdk.utils.error.MimoAdError;
import com.miui.zeus.mimo.sdk.v6;
import ijiami_1011.NCall;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class TemplateAdImpl extends BaseAdImpl implements d3 {
    public static final String w = null;
    public TemplateAd.TemplateAdInteractionListener l;
    public TemplateAd.TemplateAdLoadListener m;
    public TemplateUIController n;
    public ViewGroup o;
    public int p;
    public long q;
    public int r;
    public boolean s = true;
    public Handler t;
    public a u;
    public long v;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NCall.IV(new Object[]{111, this});
        }
    }

    static {
        NCall.IV(new Object[]{61});
    }

    @Override // com.miui.zeus.mimo.sdk.base.BaseAdImpl
    public void a(long j) {
        NCall.IV(new Object[]{62, this, Long.valueOf(j)});
    }

    @Override // com.miui.zeus.mimo.sdk.base.BaseAdImpl
    public int b(MimoAdInfo mimoAdInfo) {
        return NCall.II(new Object[]{68, this, mimoAdInfo});
    }

    @Override // com.miui.zeus.mimo.sdk.base.BaseAdImpl
    public boolean c() {
        return NCall.IZ(new Object[]{71, this});
    }

    @Override // com.miui.zeus.mimo.sdk.base.BaseAdImpl
    public boolean d() {
        return NCall.IZ(new Object[]{73, this});
    }

    @Override // com.miui.zeus.mimo.sdk.base.BaseAdImpl
    public void f() {
        NCall.IV(new Object[]{74, this});
    }

    @Override // com.miui.zeus.mimo.sdk.base.BaseAdImpl
    public void g() {
        NCall.IV(new Object[]{75, this});
    }

    @Override // com.miui.zeus.mimo.sdk.base.BaseAdImpl
    public void h() {
        NCall.IV(new Object[]{76, this});
    }

    @Override // com.miui.zeus.mimo.sdk.TemplateAd.TemplateAdInteractionListener
    public void onAdClick() {
        NCall.IV(new Object[]{77, this});
    }

    @Override // com.miui.zeus.mimo.sdk.TemplateAd.TemplateAdInteractionListener
    public void onAdDismissed() {
        NCall.IV(new Object[]{78, this});
    }

    @Override // com.miui.zeus.mimo.sdk.TemplateAd.TemplateAdInteractionListener
    public void onAdRenderFailed(int i, String str) {
        NCall.IV(new Object[]{79, this, Integer.valueOf(i), str});
    }

    @Override // com.miui.zeus.mimo.sdk.TemplateAd.TemplateAdInteractionListener
    public void onAdShow() {
        NCall.IV(new Object[]{80, this});
    }

    public void a(ViewGroup viewGroup, TemplateAd.TemplateAdInteractionListener templateAdInteractionListener) {
        NCall.IV(new Object[]{63, this, viewGroup, templateAdInteractionListener});
    }

    @Override // com.miui.zeus.mimo.sdk.base.BaseAdImpl
    public void b() {
        NCall.IV(new Object[]{69, this});
    }

    public final boolean c(MimoAdInfo mimoAdInfo) {
        return NCall.IZ(new Object[]{72, this, mimoAdInfo});
    }

    public void a(ADParams aDParams, TemplateAd.TemplateAdLoadListener templateAdLoadListener) {
        NCall.IV(new Object[]{64, this, aDParams, templateAdLoadListener});
    }

    @Override // com.miui.zeus.mimo.sdk.base.BaseAdImpl
    public void b(v6 v6Var) {
        NCall.IV(new Object[]{70, this, v6Var});
    }

    @Override // com.miui.zeus.mimo.sdk.base.BaseAdImpl
    public void a(MimoAdInfo mimoAdInfo) {
        NCall.IV(new Object[]{65, this, mimoAdInfo});
    }

    public void a(MimoAdError mimoAdError, h4 h4Var) {
        NCall.IV(new Object[]{66, this, mimoAdError, h4Var});
    }

    @Override // com.miui.zeus.mimo.sdk.base.BaseAdImpl
    public void a(boolean z) {
        NCall.IV(new Object[]{67, this, Boolean.valueOf(z)});
    }
}
