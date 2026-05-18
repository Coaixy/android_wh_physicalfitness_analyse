package com.amap.api.offlineservice;

import android.view.View;
import android.widget.RelativeLayout;
import com.amap.api.maps.offlinemap.OfflineMapActivity;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    protected OfflineMapActivity f3277a = null;

    public abstract void a(View view);

    public final void a(OfflineMapActivity offlineMapActivity) {
        this.f3277a = offlineMapActivity;
    }

    public abstract void b();

    public boolean c() {
        return true;
    }

    public abstract RelativeLayout d();

    public abstract void e();

    public final void a() {
        this.f3277a.showScr();
    }

    public final int a(float f) {
        return this.f3277a != null ? (int) ((f * (r0.getResources().getDisplayMetrics().densityDpi / 160.0f)) + 0.5f) : (int) f;
    }
}
