package com.amap.api.maps;

import android.graphics.Point;
import com.amap.api.col.p0003nsl.am;
import com.amap.api.maps.model.CameraPosition;
import com.amap.api.maps.model.LatLng;
import com.amap.api.maps.model.LatLngBounds;
import com.autonavi.amap.mapcore.IPoint;
import com.autonavi.amap.mapcore.VirtualEarthProjection;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class CameraUpdateFactory {
    private static final String CLASSNAME = "CameraUpdateFactory";

    public static CameraUpdate changeBearing(float f) {
        return new CameraUpdate(am.d(f % 360.0f));
    }

    public static CameraUpdate changeBearingGeoCenter(float f, IPoint iPoint) {
        return iPoint == null ? new CameraUpdate(am.c()) : new CameraUpdate(am.b(f % 360.0f, new Point(((Point) iPoint).x, ((Point) iPoint).y)));
    }

    public static CameraUpdate changeLatLng(LatLng latLng) {
        return latLng == null ? new CameraUpdate(am.c()) : new CameraUpdate(am.a(VirtualEarthProjection.latLongToPixels(latLng.latitude, latLng.longitude, 20)));
    }

    public static CameraUpdate changeTilt(float f) {
        return new CameraUpdate(am.c(f));
    }

    public static CameraUpdate newCameraPosition(CameraPosition cameraPosition) {
        return cameraPosition == null ? new CameraUpdate(am.c()) : new CameraUpdate(am.a(cameraPosition));
    }

    public static CameraUpdate newLatLng(LatLng latLng) {
        return latLng == null ? new CameraUpdate(am.c()) : new CameraUpdate(am.a(latLng));
    }

    public static CameraUpdate newLatLngBounds(LatLngBounds latLngBounds, int i) {
        return latLngBounds == null ? new CameraUpdate(am.c()) : new CameraUpdate(am.a(latLngBounds, i));
    }

    public static CameraUpdate newLatLngBoundsRect(LatLngBounds latLngBounds, int i, int i2, int i3, int i4) {
        return latLngBounds == null ? new CameraUpdate(am.c()) : new CameraUpdate(am.a(latLngBounds, i, i2, i3, i4));
    }

    public static CameraUpdate newLatLngZoom(LatLng latLng, float f) {
        return latLng == null ? new CameraUpdate(am.c()) : new CameraUpdate(am.a(latLng, f));
    }

    public static CameraUpdate scrollBy(float f, float f2) {
        return new CameraUpdate(am.a(f, f2));
    }

    public static CameraUpdate zoomBy(float f) {
        return new CameraUpdate(am.b(f));
    }

    public static CameraUpdate zoomIn() {
        return new CameraUpdate(am.a());
    }

    public static CameraUpdate zoomOut() {
        return new CameraUpdate(am.b());
    }

    public static CameraUpdate zoomTo(float f) {
        return new CameraUpdate(am.a(f));
    }

    public static CameraUpdate zoomBy(float f, Point point) {
        return new CameraUpdate(am.a(f, point));
    }

    public static CameraUpdate newLatLngBounds(LatLngBounds latLngBounds, int i, int i2, int i3) {
        if (latLngBounds == null) {
            return new CameraUpdate(am.c());
        }
        return new CameraUpdate(am.a(latLngBounds, i, i2, i3));
    }
}
