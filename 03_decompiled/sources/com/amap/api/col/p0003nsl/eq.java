package com.amap.api.col.p0003nsl;

import com.amap.api.maps.interfaces.IGlOverlayLayer;
import com.amap.api.maps.model.BaseOverlay;
import java.lang.ref.WeakReference;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class eq extends BaseOverlay {

    /* renamed from: a, reason: collision with root package name */
    private ep f2583a;
    private WeakReference<IGlOverlayLayer> b;

    public eq(IGlOverlayLayer iGlOverlayLayer, ep epVar, String str) {
        super(str);
        this.b = new WeakReference<>(iGlOverlayLayer);
        this.f2583a = epVar;
    }
}
