package com.yfanads.android.adx.components.model;

import android.view.ViewGroup;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yfanads.android.adx.interact.a;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public ViewGroup f12462a;
    public final int b;
    public final com.yfanads.android.adx.service.a c;
    public final boolean d;
    public final float e;
    public final boolean f;
    public a.InterfaceC1180a g;
    public com.yfanads.android.adx.components.base.b h;

    public a(ViewGroup viewGroup, int i, com.yfanads.android.adx.service.a aVar, boolean z, float f, boolean z2, a.InterfaceC1180a interfaceC1180a) {
        this.f12462a = viewGroup;
        this.b = i;
        this.c = aVar;
        this.d = z;
        this.e = f;
        this.g = interfaceC1180a;
        this.f = z2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        ViewGroup viewGroup = this.f12462a;
        String str = com.igexin.push.core.b.m;
        sb.append(viewGroup != null ? Integer.valueOf(viewGroup.hashCode()) : com.igexin.push.core.b.m);
        sb.append("|t_");
        sb.append(this.c);
        sb.append("|sd_");
        sb.append(this.d);
        sb.append("|at_");
        sb.append(this.b);
        sb.append("|vp_");
        sb.append(this.e);
        sb.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
        if (this.f12462a != null) {
            str = "lister";
        }
        sb.append(str);
        return sb.toString();
    }
}
