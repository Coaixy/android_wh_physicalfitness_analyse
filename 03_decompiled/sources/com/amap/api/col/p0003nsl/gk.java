package com.amap.api.col.p0003nsl;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.amap.api.maps.TextureMapView;
import com.autonavi.amap.navicore.eyrie.AMapEyrieDestoryObserver;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class gk implements AMapEyrieDestoryObserver {

    /* renamed from: a, reason: collision with root package name */
    private Map<Integer, TextureMapView> f2656a;
    private Handler b = new Handler(Looper.getMainLooper()) { // from class: com.amap.api.col.3nsl.gk.1
        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            TextureMapView textureMapView;
            int i = message.what;
            if (gk.this.f2656a == null || !gk.this.f2656a.containsKey(Integer.valueOf(i)) || (textureMapView = (TextureMapView) gk.this.f2656a.remove(Integer.valueOf(i))) == null) {
                return;
            }
            textureMapView.onDestroy();
        }
    };

    @Override // com.autonavi.amap.navicore.eyrie.AMapEyrieDestoryObserver
    public final void onDestroyMapView(int i) {
        this.b.sendEmptyMessage(i);
    }

    public final void a(TextureMapView textureMapView) {
        if (textureMapView == null || textureMapView.getMap() == null) {
            return;
        }
        int nativeMapEngineID = textureMapView.getMap().getNativeMapEngineID();
        if (this.f2656a == null) {
            this.f2656a = new HashMap();
        }
        if (this.f2656a.containsKey(Integer.valueOf(nativeMapEngineID))) {
            return;
        }
        this.f2656a.put(Integer.valueOf(nativeMapEngineID), textureMapView);
    }
}
