package com.amap.api.col.p0003nsl;

import android.content.Context;
import com.amap.api.navi.AMapNaviRestrictAreaInfoListener;
import com.autonavi.amap.navicore.RestrictAreaInfoObserver;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class gq implements RestrictAreaInfoObserver {

    /* renamed from: a, reason: collision with root package name */
    private Context f2673a;
    private AMapNaviRestrictAreaInfoListener b;

    public gq(Context context, AMapNaviRestrictAreaInfoListener aMapNaviRestrictAreaInfoListener) {
        this.f2673a = context;
        this.b = aMapNaviRestrictAreaInfoListener;
    }

    @Override // com.autonavi.amap.navicore.RestrictAreaInfoObserver
    public final void onRestrictAreaInfoResult(final boolean z, final String str, final String str2) {
        if (str == null || str2 == null) {
            return;
        }
        gy.a().post(new Runnable() { // from class: com.amap.api.col.3nsl.gq.1
            @Override // java.lang.Runnable
            public final void run() {
                if (gq.this.b != null) {
                    gq.this.b.onRestrictAreaInfoResult(z, str, str2);
                }
            }
        });
    }
}
