package com.zjwh.map.gaode;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import com.amap.api.maps.AMap;
import com.amap.api.maps.AMapUtils;
import com.amap.api.maps.CameraUpdate;
import com.amap.api.maps.CameraUpdateFactory;
import com.amap.api.maps.MapView;
import com.amap.api.maps.TextureMapView;
import com.amap.api.maps.UiSettings;
import com.amap.api.maps.model.BitmapDescriptor;
import com.amap.api.maps.model.BitmapDescriptorFactory;
import com.amap.api.maps.model.CircleOptions;
import com.amap.api.maps.model.LatLng;
import com.amap.api.maps.model.Marker;
import com.amap.api.maps.model.MarkerOptions;
import com.amap.api.maps.model.MyLocationStyle;
import com.amap.api.maps.model.PolygonOptions;
import com.amap.api.maps.model.PolylineOptions;
import com.zjwh.android_wh_physicalfitness.config.Constant;
import com.zjwh.sw.map.LocationUtils;
import com.zjwh.sw.map.TypeErrorException;
import com.zjwh.sw.map.entity.SWLatLng;
import com.zjwh.sw.map.interfaces.IMapControl;
import com.zjwh.sw.map.interfaces.listener.IMapClickListener;
import com.zjwh.sw.map.interfaces.listener.IMapSnapshotCallback;
import com.zjwh.sw.map.interfaces.listener.IPopViewCallback;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class GaoDeMapControl implements IMapControl {
    private static final int MAP_CURRENT_ZOOM = -1;
    static final int MAP_TYPE_CHEAT = 1;
    static final int MAP_TYPE_DUE_CREATE = 3;
    static final int MAP_TYPE_NORMAL = 0;
    static final int MAP_TYPE_RUN = 2;
    static final int MAP_TYPE_RUNNING = 5;
    static final int MAP_TYPE_RUN_START = 4;
    private AMap mGaoDeMap;
    private IMapClickListener mMapClickListener;
    private IMapSnapshotCallback mMapSnapshotCallback;
    private MapView mMapView;
    private IPopViewCallback mPopViewCallback;
    TextureMapView mTextureMapView;

    public GaoDeMapControl(MapView mapView) {
        this.mMapView = mapView;
    }

    private int dip2Px(float f) {
        View view = this.mMapView;
        if (view == null) {
            view = this.mTextureMapView;
        }
        return (int) ((f * view.getContext().getResources().getDisplayMetrics().density) + 0.5f);
    }

    private CameraUpdate getCenterLl(List<SWLatLng> list) {
        double d = 0.0d;
        double d2 = 0.0d;
        double d3 = 0.0d;
        boolean z = true;
        double d4 = 0.0d;
        for (SWLatLng sWLatLng : list) {
            View view = this.mMapView;
            if (view == null) {
                view = this.mTextureMapView;
            }
            GaoDeUtils.initLatLng(sWLatLng, view.getContext());
            double gLat = sWLatLng.getGLat();
            double gLon = sWLatLng.getGLon();
            if (gLat > 0.0d) {
                if (z) {
                    z = false;
                    d2 = gLat;
                    d3 = gLon;
                }
                if (gLat > d4) {
                    d4 = gLat;
                }
                if (gLon > d) {
                    d = gLon;
                }
                if (gLat < d2) {
                    d2 = gLat;
                }
                if (gLon < d3) {
                    d3 = gLon;
                }
            }
        }
        return CameraUpdateFactory.newLatLngZoom(new LatLng((d4 + d2) / 2.0d, (d + d3) / 2.0d), getZoom(d4, d, d2, d3));
    }

    private float getZoom(double d, double d2, double d3, double d4) {
        int[] iArr = {50, 100, 200, 500, 1000, 2000, 5000, 10000, 20000, 25000, 50000, 100000, Constant.SportModule, Constant.MineModule, 1000000};
        double calculateLineDistance = AMapUtils.calculateLineDistance(new LatLng(d, d2), new LatLng(d3, d4));
        for (int i = 0; i < 15; i++) {
            if (iArr[i] - calculateLineDistance > 0.0d) {
                return 20 - i;
            }
        }
        return 17.0f;
    }

    private Bitmap mergeBitmap(Bitmap bitmap, Bitmap bitmap2, boolean z) {
        if (bitmap == null || bitmap.isRecycled() || bitmap2 == null || bitmap2.isRecycled()) {
            return null;
        }
        Bitmap createBitmap = Bitmap.createBitmap(z ? Math.max(bitmap.getWidth(), bitmap2.getWidth()) : Math.min(bitmap.getWidth(), bitmap2.getWidth()), bitmap.getHeight(), bitmap.getConfig());
        Canvas canvas = new Canvas(createBitmap);
        Rect rect = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
        Rect rect2 = new Rect(0, 0, bitmap2.getWidth(), bitmap2.getHeight());
        Rect rect3 = new Rect(dip2Px(20.0f), dip2Px(35.0f), bitmap2.getWidth() + dip2Px(20.0f), bitmap2.getHeight() + dip2Px(35.0f));
        canvas.drawBitmap(bitmap, rect, rect, (Paint) null);
        canvas.drawBitmap(bitmap2, rect2, rect3, (Paint) null);
        return createBitmap;
    }

    private Bitmap mergeBitmap1(Bitmap bitmap, Bitmap bitmap2) {
        if (bitmap == null || bitmap.isRecycled() || bitmap2 == null || bitmap2.isRecycled()) {
            return null;
        }
        int width = bitmap2.getWidth();
        float f = width;
        int i = (int) (f / 0.6522f);
        Bitmap createBitmap = Bitmap.createBitmap(width, i, bitmap2.getConfig());
        Canvas canvas = new Canvas(createBitmap);
        int height = i > bitmap2.getHeight() ? i - bitmap2.getHeight() : bitmap2.getHeight() - i;
        int dip2Px = dip2Px(20.0f);
        Rect rect = new Rect(0, height, bitmap2.getWidth(), bitmap2.getHeight());
        Rect rect2 = new Rect(0, 0, bitmap2.getWidth(), i);
        Rect rect3 = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
        Rect rect4 = new Rect((createBitmap.getWidth() - bitmap.getWidth()) / 2, (createBitmap.getHeight() - bitmap.getHeight()) - dip2Px, createBitmap.getWidth() - ((createBitmap.getWidth() - bitmap.getWidth()) / 2), createBitmap.getHeight() - dip2Px);
        canvas.drawBitmap(bitmap2, rect, rect2, (Paint) null);
        canvas.drawBitmap(bitmap, rect3, rect4, (Paint) null);
        Bitmap createBitmap2 = Bitmap.createBitmap(width, i, bitmap2.getConfig());
        Canvas canvas2 = new Canvas(createBitmap2);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(createBitmap, tileMode, tileMode);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setShader(bitmapShader);
        float dip2Px2 = dip2Px(5.0f);
        canvas2.drawRoundRect(new RectF(0.0f, 0.0f, f, i), dip2Px2, dip2Px2, paint);
        createBitmap.recycle();
        return createBitmap2;
    }

    private Bitmap mergeBitmapWithSpacingAndBackground(Bitmap bitmap, Bitmap bitmap2, Bitmap bitmap3, int i, int i2, int i3) {
        if (bitmap == null || bitmap.isRecycled() || bitmap2 == null || bitmap2.isRecycled() || bitmap3 == null || bitmap3.isRecycled()) {
            return null;
        }
        int max = Math.max(Math.max(bitmap.getWidth(), bitmap2.getWidth()), bitmap3.getWidth()) + dip2Px(i2) + dip2Px(i3);
        int height = bitmap.getHeight() + bitmap2.getHeight() + bitmap3.getHeight() + (dip2Px(i) * 2) + dip2Px(10.0f) + dip2Px(30.0f);
        Bitmap createBitmap = Bitmap.createBitmap(max, height, bitmap2.getConfig());
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint();
        paint.setColor(Color.parseColor("#FFFFFF"));
        canvas.drawRect(0.0f, 0.0f, max, height, paint);
        Paint paint2 = new Paint(1);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint2.setShader(new BitmapShader(bitmap, tileMode, tileMode));
        canvas.drawRoundRect(new RectF(dip2Px(r6), dip2Px(10.0f), dip2Px(r6) + bitmap.getWidth(), dip2Px(10.0f) + bitmap.getHeight()), dip2Px(10.0f), dip2Px(10.0f), paint2);
        canvas.drawBitmap(bitmap2, dip2Px(r6), dip2Px(10.0f) + bitmap.getHeight() + dip2Px(r8), (Paint) null);
        canvas.drawBitmap(bitmap3, (max - bitmap3.getWidth()) / 2, dip2Px(10.0f) + bitmap.getHeight() + (dip2Px(r8) * 2) + bitmap2.getHeight(), (Paint) null);
        return createBitmap;
    }

    @Override // com.zjwh.sw.map.interfaces.IMapControl
    public Object addMarker(Object obj) throws TypeErrorException {
        if (obj instanceof MarkerOptions) {
            return this.mGaoDeMap.addMarker((MarkerOptions) obj);
        }
        if (obj instanceof PolylineOptions) {
            return this.mGaoDeMap.addPolyline((PolylineOptions) obj);
        }
        if (obj instanceof CircleOptions) {
            return this.mGaoDeMap.addCircle((CircleOptions) obj);
        }
        if (obj instanceof PolygonOptions) {
            return this.mGaoDeMap.addPolygon((PolygonOptions) obj);
        }
        throw new TypeErrorException("请使用高德覆盖物类型数据！");
    }

    @Override // com.zjwh.sw.map.interfaces.IMapControl
    public void addMarkers(List<?> list) throws TypeErrorException {
        if (!MarkerOptions.class.isInstance(list.iterator().next())) {
            throw new TypeErrorException("请使用高德覆盖物类型数据！");
        }
        this.mGaoDeMap.addMarkers((ArrayList) list, true);
    }

    @Override // com.zjwh.sw.map.interfaces.IMapControl
    public void changeMapTouch(boolean z) {
        this.mGaoDeMap.getUiSettings().setAllGesturesEnabled(z);
    }

    @Override // com.zjwh.sw.map.interfaces.IMapControl
    public void clearMarker() {
        this.mGaoDeMap.clear();
    }

    @Override // com.zjwh.sw.map.interfaces.IMapControl
    public void mergeSnapshot(final Bitmap bitmap) {
        this.mGaoDeMap.getMapScreenShot(new AMap.OnMapScreenShotListener() { // from class: com.zjwh.map.gaode.GaoDeMapControl.4
            @Override // com.amap.api.maps.AMap.OnMapScreenShotListener
            public void onMapScreenShot(Bitmap bitmap2, int i) {
            }

            @Override // com.amap.api.maps.AMap.OnMapScreenShotListener
            public void onMapScreenShot(Bitmap bitmap2) {
                Bitmap bitmap3 = bitmap;
                if (bitmap3 != null) {
                    bitmap3.recycle();
                }
                if (GaoDeMapControl.this.mMapSnapshotCallback != null) {
                    GaoDeMapControl.this.mMapSnapshotCallback.onSnapshot(bitmap2);
                }
            }
        });
    }

    @Override // com.zjwh.sw.map.interfaces.IMapControl
    public void onCreate(int i, Bundle bundle) {
        MapView mapView = this.mMapView;
        if (mapView != null) {
            mapView.onCreate(bundle);
            this.mGaoDeMap = this.mMapView.getMap();
        }
        TextureMapView textureMapView = this.mTextureMapView;
        if (textureMapView != null) {
            textureMapView.onCreate(bundle);
            this.mGaoDeMap = this.mTextureMapView.getMap();
        }
        this.mGaoDeMap.getUiSettings().setZoomControlsEnabled(false);
        View view = this.mMapView;
        if (view == null) {
            view = this.mTextureMapView;
        }
        SWLatLng lastLocation = LocationUtils.getLastLocation(view.getContext());
        if (lastLocation == null || lastLocation.getGLat() <= 1.0d || lastLocation.getGLat() <= 1.0d) {
            this.mGaoDeMap.moveCamera(CameraUpdateFactory.zoomTo(17.0f));
        } else {
            this.mGaoDeMap.moveCamera(CameraUpdateFactory.newLatLngZoom(new LatLng(lastLocation.getGLat(), lastLocation.getGLon()), 17.0f));
        }
        this.mGaoDeMap.setOnMarkerClickListener(new AMap.OnMarkerClickListener() { // from class: com.zjwh.map.gaode.GaoDeMapControl.1
            @Override // com.amap.api.maps.AMap.OnMarkerClickListener
            public boolean onMarkerClick(Marker marker) {
                if (marker != null && marker.getZIndex() == 0.0d) {
                    return true;
                }
                if (marker != null && ((marker.getPeriod() != 0 || !TextUtils.isEmpty(marker.getTitle())) && GaoDeMapControl.this.mPopViewCallback != null)) {
                    final View createInfoView = GaoDeMapControl.this.mPopViewCallback.createInfoView(marker.getPeriod(), marker.getTitle());
                    if (createInfoView == null) {
                        return true;
                    }
                    GaoDeMapControl.this.mGaoDeMap.setInfoWindowAdapter(new AMap.ImageInfoWindowAdapter() { // from class: com.zjwh.map.gaode.GaoDeMapControl.1.1
                        @Override // com.amap.api.maps.AMap.InfoWindowAdapter
                        public View getInfoContents(Marker marker2) {
                            return null;
                        }

                        @Override // com.amap.api.maps.AMap.InfoWindowAdapter
                        public View getInfoWindow(Marker marker2) {
                            return createInfoView;
                        }

                        @Override // com.amap.api.maps.AMap.ImageInfoWindowAdapter
                        public long getInfoWindowUpdateTime() {
                            return 0L;
                        }
                    });
                    marker.showInfoWindow();
                }
                if (GaoDeMapControl.this.mMapClickListener == null) {
                    return false;
                }
                GaoDeMapControl.this.mMapClickListener.onMarkerClick(marker);
                return false;
            }
        });
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    this.mGaoDeMap.setMyLocationEnabled(false);
                    this.mGaoDeMap.setOnMapTouchListener(new AMap.OnMapTouchListener() { // from class: com.zjwh.map.gaode.GaoDeMapControl.2
                        @Override // com.amap.api.maps.AMap.OnMapTouchListener
                        public void onTouch(MotionEvent motionEvent) {
                            if (motionEvent.getActionMasked() != 0 || GaoDeMapControl.this.mMapClickListener == null) {
                                return;
                            }
                            GaoDeMapControl.this.mMapClickListener.onMapClick();
                        }
                    });
                    AMap aMap = this.mGaoDeMap;
                    aMap.setMaxZoomLevel(aMap.getMaxZoomLevel() - 1.0f);
                    AMap aMap2 = this.mGaoDeMap;
                    aMap2.setMinZoomLevel(aMap2.getMinZoomLevel());
                    this.mGaoDeMap.setMyLocationStyle(new MyLocationStyle().myLocationIcon(BitmapDescriptorFactory.fromResource(R.drawable.navi_arrow)).strokeColor(Color.argb(0, 0, 0, 0)).radiusFillColor(Color.argb(0, 0, 0, 0)));
                } else if (i != 4) {
                    if (i == 5) {
                        this.mGaoDeMap.setMyLocationEnabled(true);
                        AMap aMap3 = this.mGaoDeMap;
                        aMap3.setMaxZoomLevel(aMap3.getMaxZoomLevel() - 1.0f);
                        AMap aMap4 = this.mGaoDeMap;
                        aMap4.setMinZoomLevel(aMap4.getMinZoomLevel());
                        this.mGaoDeMap.setMyLocationStyle(new MyLocationStyle().myLocationIcon(BitmapDescriptorFactory.fromResource(R.drawable.navi_arrow)).strokeColor(Color.argb(0, 0, 0, 0)).radiusFillColor(Color.argb(0, 0, 0, 0)));
                    }
                    AMap aMap5 = this.mGaoDeMap;
                    aMap5.setMaxZoomLevel(aMap5.getMaxZoomLevel() - 1.0f);
                    AMap aMap6 = this.mGaoDeMap;
                    aMap6.setMinZoomLevel(aMap6.getMinZoomLevel());
                }
            }
            this.mGaoDeMap.setMyLocationEnabled(true);
            AMap aMap7 = this.mGaoDeMap;
            aMap7.setMaxZoomLevel(aMap7.getMaxZoomLevel() - 1.0f);
            AMap aMap8 = this.mGaoDeMap;
            aMap8.setMinZoomLevel(aMap8.getMinZoomLevel());
            this.mGaoDeMap.setMyLocationStyle(new MyLocationStyle().myLocationIcon(BitmapDescriptorFactory.fromResource(R.drawable.navi_arrow)).strokeColor(Color.argb(0, 0, 0, 0)).radiusFillColor(Color.argb(0, 0, 0, 0)));
        } else {
            this.mGaoDeMap.setMyLocationEnabled(true);
            AMap aMap9 = this.mGaoDeMap;
            aMap9.setMaxZoomLevel(aMap9.getMaxZoomLevel() - 1.0f);
            this.mGaoDeMap.setMinZoomLevel(16.0f);
            BitmapDescriptor fromResource = BitmapDescriptorFactory.fromResource(R.drawable.cheat_report_self_icon);
            UiSettings uiSettings = this.mGaoDeMap.getUiSettings();
            uiSettings.setScaleControlsEnabled(false);
            uiSettings.setScrollGesturesEnabled(false);
            uiSettings.setRotateGesturesEnabled(false);
            uiSettings.setAllGesturesEnabled(false);
            this.mGaoDeMap.setMyLocationStyle(new MyLocationStyle().myLocationIcon(fromResource).strokeColor(Color.argb(0, 0, 0, 0)).radiusFillColor(Color.argb(0, 0, 0, 0)));
        }
        AMap aMap10 = this.mGaoDeMap;
        MapStyleManager mapStyleManager = new MapStyleManager();
        View view2 = this.mMapView;
        if (view2 == null) {
            view2 = this.mTextureMapView;
        }
        aMap10.setCustomMapStyle(mapStyleManager.getStyleOptions(view2.getContext()));
    }

    @Override // com.zjwh.sw.map.interfaces.IMapControl
    public void onDestroy() {
        MapView mapView = this.mMapView;
        if (mapView != null) {
            mapView.onDestroy();
            this.mMapView = null;
        }
        TextureMapView textureMapView = this.mTextureMapView;
        if (textureMapView != null) {
            textureMapView.onDestroy();
            this.mTextureMapView = null;
        }
        this.mGaoDeMap.setOnMapClickListener(null);
        this.mGaoDeMap.setMyLocationEnabled(false);
        this.mPopViewCallback = null;
        this.mMapClickListener = null;
    }

    @Override // com.zjwh.sw.map.interfaces.IMapControl
    public void onPause() {
        MapView mapView = this.mMapView;
        if (mapView != null) {
            mapView.onPause();
        }
        TextureMapView textureMapView = this.mTextureMapView;
        if (textureMapView != null) {
            textureMapView.onResume();
        }
    }

    @Override // com.zjwh.sw.map.interfaces.IMapControl
    public void onResume() {
        MapView mapView = this.mMapView;
        if (mapView != null) {
            mapView.onResume();
        }
        TextureMapView textureMapView = this.mTextureMapView;
        if (textureMapView != null) {
            textureMapView.onResume();
        }
    }

    @Override // com.zjwh.sw.map.interfaces.IMapControl
    public void onSaveInstanceState(Bundle bundle) {
        MapView mapView = this.mMapView;
        if (mapView != null) {
            mapView.onSaveInstanceState(bundle);
        }
        TextureMapView textureMapView = this.mTextureMapView;
        if (textureMapView != null) {
            textureMapView.onSaveInstanceState(bundle);
        }
    }

    @Override // com.zjwh.sw.map.interfaces.IMapControl
    public void resetMyLocation(double d, double d2, float f) {
        if (f == -1.0f) {
            f = this.mGaoDeMap.getCameraPosition().zoom;
        }
        this.mGaoDeMap.moveCamera(CameraUpdateFactory.newLatLngZoom(new LatLng(d, d2), f));
    }

    @Override // com.zjwh.sw.map.interfaces.IMapControl
    public void setMapCenter(List<SWLatLng> list) {
        this.mGaoDeMap.moveCamera(getCenterLl(list));
    }

    @Override // com.zjwh.sw.map.interfaces.IMapControl
    public void setMapClickListener(IMapClickListener iMapClickListener) {
        this.mMapClickListener = iMapClickListener;
    }

    @Override // com.zjwh.sw.map.interfaces.IMapControl
    public void setMapSnapshotCallback(IMapSnapshotCallback iMapSnapshotCallback) {
        this.mMapSnapshotCallback = iMapSnapshotCallback;
    }

    @Override // com.zjwh.sw.map.interfaces.IMapControl
    public void setMyLocation(double d, double d2, float f) {
    }

    @Override // com.zjwh.sw.map.interfaces.IMapControl
    public void setPopViewCallback(IPopViewCallback iPopViewCallback) {
        this.mPopViewCallback = iPopViewCallback;
    }

    @Override // com.zjwh.sw.map.interfaces.IMapControl
    public void showMapPop(Object obj) {
        final View createInfoView;
        if (obj instanceof Marker) {
            Marker marker = (Marker) obj;
            int period = marker.getPeriod();
            String title = marker.getTitle();
            if ((period == 0 && (TextUtils.isEmpty(title) || this.mPopViewCallback == null)) || (createInfoView = this.mPopViewCallback.createInfoView(period, title)) == null) {
                return;
            }
            this.mGaoDeMap.setInfoWindowAdapter(new AMap.ImageInfoWindowAdapter() { // from class: com.zjwh.map.gaode.GaoDeMapControl.3
                @Override // com.amap.api.maps.AMap.InfoWindowAdapter
                public View getInfoContents(Marker marker2) {
                    return null;
                }

                @Override // com.amap.api.maps.AMap.InfoWindowAdapter
                public View getInfoWindow(Marker marker2) {
                    return createInfoView;
                }

                @Override // com.amap.api.maps.AMap.ImageInfoWindowAdapter
                public long getInfoWindowUpdateTime() {
                    return 0L;
                }
            });
            marker.showInfoWindow();
        }
    }

    @Override // com.zjwh.sw.map.interfaces.IMapControl
    public void zoomTo(float f) {
        float f2 = this.mGaoDeMap.getCameraPosition().zoom;
        MapLogKt.loge("zoomTo() called with: zoom = [" + f + "] curZoom = [" + f2 + "]");
        if (f2 == f) {
            return;
        }
        MapLogKt.loge("zoomTo() called");
        this.mGaoDeMap.moveCamera(CameraUpdateFactory.zoomTo(f));
    }

    public GaoDeMapControl(TextureMapView textureMapView) {
        this.mTextureMapView = textureMapView;
    }
}
