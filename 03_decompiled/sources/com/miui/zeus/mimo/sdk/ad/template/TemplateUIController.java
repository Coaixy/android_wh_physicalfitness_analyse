package com.miui.zeus.mimo.sdk.ad.template;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.ViewGroup;
import com.hihonor.adsdk.base.mediation.comm.adevent.AdEventType;
import com.miui.zeus.mimo.sdk.bean.MimoAdInfo;
import com.miui.zeus.mimo.sdk.c3;
import com.miui.zeus.mimo.sdk.d3;
import com.miui.zeus.mimo.sdk.h4;
import com.miui.zeus.mimo.sdk.m3;
import com.miui.zeus.mimo.sdk.utils.error.MimoAdError;
import com.miui.zeus.mimo.sdk.view.AdImpressMonitor;
import ijiami_1011.NCall;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class TemplateUIController {

    /* renamed from: a, reason: collision with root package name */
    public ViewGroup f6628a;
    public MimoAdInfo b;
    public String c;
    public String d;
    public Context e;
    public c3 f;
    public m3 g;
    public d3 h;
    public final Handler i;
    public AdImpressMonitor j;
    public boolean k = true;

    public interface a {
    }

    public TemplateUIController() {
        Handler handler = new Handler(Looper.getMainLooper());
        this.i = handler;
        this.j = new AdImpressMonitor(handler);
    }

    public final void a() {
        NCall.IV(new Object[]{117, this});
    }

    public void b() {
        NCall.IV(new Object[]{Integer.valueOf(AdEventType.AD_MINI_APP), this});
    }

    public final void a(MimoAdError mimoAdError, h4 h4Var) {
        NCall.IV(new Object[]{118, this, mimoAdError, h4Var});
    }
}
