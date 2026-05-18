package com.zjwh.map.gaode;

import android.os.Bundle;
import com.amap.api.maps.MapView;
import com.amap.api.maps.TextureMapView;
import com.zjwh.sw.map.interfaces.IMapControl;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class GaoDeBaseControl {
    protected IMapControl mMapControl;
    MapView mMapView;
    TextureMapView mTextureMapView;

    public GaoDeBaseControl(MapView mapView) {
        this.mMapView = mapView;
        this.mMapControl = new GaoDeMapControl(mapView);
    }

    public void onCreate(int i, Bundle bundle) {
        IMapControl iMapControl = this.mMapControl;
        if (iMapControl != null) {
            iMapControl.onCreate(i, bundle);
        }
    }

    public void onDestroy() {
        IMapControl iMapControl = this.mMapControl;
        if (iMapControl != null) {
            iMapControl.onDestroy();
            this.mMapControl = null;
        }
    }

    public void onPause() {
        IMapControl iMapControl = this.mMapControl;
        if (iMapControl != null) {
            iMapControl.onPause();
        }
    }

    public void onResume() {
        IMapControl iMapControl = this.mMapControl;
        if (iMapControl != null) {
            iMapControl.onResume();
        }
    }

    public void onSaveInstanceState(Bundle bundle) {
        IMapControl iMapControl = this.mMapControl;
        if (iMapControl != null) {
            iMapControl.onSaveInstanceState(bundle);
        }
    }

    public GaoDeBaseControl(TextureMapView textureMapView) {
        this.mTextureMapView = textureMapView;
        this.mMapControl = new GaoDeMapControl(textureMapView);
    }
}
