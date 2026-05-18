package com.amap.api.col.p0003nsl;

import com.amap.api.maps.TextureMapView;
import com.autonavi.amap.navicore.eyrie.AMapNaviCoreEyrieManager;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class hu {

    /* renamed from: a, reason: collision with root package name */
    private static hu f2738a;
    private boolean c = false;
    private gk b = new gk();

    private hu() {
    }

    public static synchronized hu a() {
        hu huVar;
        synchronized (hu.class) {
            try {
                if (f2738a == null) {
                    f2738a = new hu();
                }
                huVar = f2738a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return huVar;
    }

    public final void a(AMapNaviCoreEyrieManager aMapNaviCoreEyrieManager) {
        if (this.c) {
            return;
        }
        aMapNaviCoreEyrieManager.bindEyrieGlobalObserver(this.b);
        this.c = true;
    }

    public final void a(TextureMapView textureMapView) {
        gk gkVar = this.b;
        if (gkVar != null) {
            gkVar.a(textureMapView);
        }
    }
}
