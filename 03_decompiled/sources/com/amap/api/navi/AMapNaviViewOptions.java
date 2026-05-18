package com.amap.api.navi;

import android.graphics.Bitmap;
import android.graphics.Rect;
import com.amap.api.navi.enums.MapStyle;
import com.amap.api.navi.model.RouteOverlayOptions;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class AMapNaviViewOptions {
    public static final int HUD_MIRROR_SHOW = 2;
    public static final int HUD_NORMAL_SHOW = 1;
    private Bitmap carBitmap;
    private Bitmap defaultOverBitmap;
    private Bitmap defaultTrafficBitmap;
    private Bitmap endBitmap;
    private Bitmap fourCornersBitmap;
    private Rect landscape;
    private Rect mEyrieCrossLandscape;
    private Rect mEyrieCrossVertical;
    private String mapStylePath;
    private Bitmap monitorBitmap;
    private Bitmap pressedOverBitmap;
    private Bitmap pressedTrafficBitmap;
    private Bitmap startBitmap;
    private Rect vertical;
    private Bitmap wayBitmap;
    private int leaderLineColor = -1;
    private double mapCenterX = 0.0d;
    private double mapCenterY = 0.0d;
    private long lockMapDelayed = 7000;
    private int mLockZoom = 18;
    private int mLockTilt = 35;
    private RouteOverlayOptions mRouteOverlayOptions = new RouteOverlayOptions();
    private boolean autoDrawRoute = true;
    private boolean isModelCrossDisplayShow = true;
    private boolean isRealCrossDisplayShow = true;
    private boolean isLaneInfoShow = true;
    private boolean isCompassEnabled = true;
    private boolean isTrafficBarEnabled = true;
    private boolean isTrafficLayerEnabled = true;
    private boolean isRouteListButtonShow = true;
    private boolean isNaviArrowVisible = true;
    private boolean isScreenAlwaysBright = true;
    private boolean isTrafficInfoUpdateEnabled = true;
    private boolean isCameraInfoUpdateEnabled = true;
    private boolean isSettingMenuEnabled = false;
    private boolean isTrafficLine = true;
    private boolean isLayoutVisible = true;
    private boolean isAutoChangeZoom = false;
    private boolean isSensorEnable = true;
    private boolean isCameraBubbleShow = true;
    private boolean isAutoLockCar = false;
    private boolean isAutoDisplayOverview = false;
    private boolean afterRouteAutoGray = false;
    private boolean isDrawBackUpOverlay = true;
    private boolean isSecondAction = false;
    private boolean isNaviNight = false;
    private boolean isAutoNaviViewNightMode = false;
    private MapStyle mMapStyle = MapStyle.DAY;
    private boolean mIsEyrieCrossShow = true;
    private boolean mIsEagleMapShow = false;
    private boolean mIsShowCameraDistance = false;
    private boolean mIsOverSpeedPulseEffective = false;

    /* renamed from: com.amap.api.navi.AMapNaviViewOptions$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f3246a;

        static {
            int[] iArr = new int[MapStyle.values().length];
            f3246a = iArr;
            try {
                iArr[MapStyle.DAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3246a[MapStyle.NIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f3246a[MapStyle.AUTO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f3246a[MapStyle.CUSTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public Bitmap getCarBitmap() {
        return this.carBitmap;
    }

    public String getCustomMapStylePath() {
        return this.mapStylePath;
    }

    public Bitmap getDefaultOverBitmap() {
        return this.defaultOverBitmap;
    }

    public Bitmap getDefaultTrafficBitmap() {
        return this.defaultTrafficBitmap;
    }

    public Bitmap getEndMarker() {
        return this.endBitmap;
    }

    public Rect getEyrieCrossLandscape() {
        return this.mEyrieCrossLandscape;
    }

    public Rect getEyrieCrossVertical() {
        return this.mEyrieCrossVertical;
    }

    public Bitmap getFourCornersBitmap() {
        return this.fourCornersBitmap;
    }

    public Rect getLandscapeCross() {
        return this.landscape;
    }

    public int getLeaderLineColor() {
        return this.leaderLineColor;
    }

    public long getLockMapDelayed() {
        return this.lockMapDelayed;
    }

    public double getMapCenter_X() {
        return this.mapCenterX;
    }

    public double getMapCenter_Y() {
        return this.mapCenterY;
    }

    public Bitmap getMonitorMarker() {
        return this.monitorBitmap;
    }

    public Bitmap getPressedOverBitmap() {
        return this.pressedOverBitmap;
    }

    public Bitmap getPressedTrafficBitmap() {
        return this.pressedTrafficBitmap;
    }

    public RouteOverlayOptions getRouteOverlayOptions() {
        return this.mRouteOverlayOptions;
    }

    public Bitmap getStartMarker() {
        return this.startBitmap;
    }

    public int getTilt() {
        return this.mLockTilt;
    }

    public Rect getVerticalCross() {
        return this.vertical;
    }

    public Bitmap getWayMarker() {
        return this.wayBitmap;
    }

    public int getZoom() {
        return this.mLockZoom;
    }

    public boolean isAfterRouteAutoGray() {
        return this.afterRouteAutoGray;
    }

    public boolean isAutoChangeZoom() {
        return this.isAutoChangeZoom;
    }

    public boolean isAutoDisplayOverview() {
        return this.isAutoDisplayOverview;
    }

    public boolean isAutoDrawRoute() {
        return this.autoDrawRoute;
    }

    public boolean isAutoLockCar() {
        return this.isAutoLockCar;
    }

    public boolean isAutoNaviViewNightMode() {
        return this.isAutoNaviViewNightMode;
    }

    public boolean isCameraBubbleShow() {
        return this.isCameraBubbleShow;
    }

    public boolean isCameraInfoUpdateEnabled() {
        return this.isCameraInfoUpdateEnabled;
    }

    public boolean isCompassEnabled() {
        return this.isCompassEnabled;
    }

    public boolean isDrawBackUpOverlay() {
        return this.isDrawBackUpOverlay;
    }

    public boolean isEagleMapVisible() {
        return this.mIsEagleMapShow;
    }

    public boolean isEyrieCrossDisplay() {
        return this.mIsEyrieCrossShow;
    }

    public boolean isLaneInfoShow() {
        return this.isLaneInfoShow;
    }

    public boolean isLayoutVisible() {
        return this.isLayoutVisible;
    }

    public boolean isLeaderLineEnabled() {
        return this.leaderLineColor != -1;
    }

    public boolean isModelCrossDisplayShow() {
        return this.isModelCrossDisplayShow;
    }

    public boolean isNaviArrowVisible() {
        return this.isNaviArrowVisible;
    }

    public boolean isNaviNight() {
        return this.isNaviNight;
    }

    public boolean isRealCrossDisplayShow() {
        return this.isRealCrossDisplayShow;
    }

    public boolean isRouteListButtonShow() {
        return this.isRouteListButtonShow;
    }

    public boolean isScreenAlwaysBright() {
        return this.isScreenAlwaysBright;
    }

    public boolean isSecondActionVisible() {
        return this.isSecondAction;
    }

    public boolean isSensorEnable() {
        return this.isSensorEnable;
    }

    public boolean isSettingMenuEnabled() {
        return this.isSettingMenuEnabled;
    }

    public boolean isShowCameraDistance() {
        return this.mIsShowCameraDistance;
    }

    public boolean isTrafficBarEnabled() {
        return this.isTrafficBarEnabled;
    }

    public boolean isTrafficInfoUpdateEnabled() {
        return this.isTrafficInfoUpdateEnabled;
    }

    public boolean isTrafficLayerEnabled() {
        return this.isTrafficLayerEnabled;
    }

    public boolean isTrafficLine() {
        return this.isTrafficLine;
    }

    public boolean isWidgetOverSpeedPulseEffective() {
        return this.mIsOverSpeedPulseEffective;
    }

    public void setAfterRouteAutoGray(boolean z) {
        this.afterRouteAutoGray = z;
    }

    public void setAutoChangeZoom(boolean z) {
        this.isAutoChangeZoom = z;
    }

    public void setAutoDisplayOverview(boolean z) {
        this.isAutoDisplayOverview = z;
    }

    public void setAutoDrawRoute(boolean z) {
        this.autoDrawRoute = z;
    }

    public void setAutoLockCar(boolean z) {
        this.isAutoLockCar = z;
    }

    public void setAutoNaviViewNightMode(boolean z) {
        this.isAutoNaviViewNightMode = z;
    }

    public void setCameraBubbleShow(boolean z) {
        this.isCameraBubbleShow = z;
    }

    public void setCameraInfoUpdateEnabled(boolean z) {
        this.isCameraInfoUpdateEnabled = z;
    }

    public void setCarBitmap(Bitmap bitmap) {
        this.carBitmap = bitmap;
    }

    public void setCompassEnabled(Boolean bool) {
        this.isCompassEnabled = bool.booleanValue();
    }

    public void setCrossLocation(Rect rect, Rect rect2) {
        if (rect != null) {
            this.landscape = rect;
        }
        if (rect2 != null) {
            this.vertical = rect2;
        }
    }

    public void setCustomMapStylePath(String str) {
        this.mapStylePath = str;
    }

    public void setDrawBackUpOverlay(boolean z) {
        this.isDrawBackUpOverlay = z;
    }

    public void setEagleMapVisible(boolean z) {
        this.mIsEagleMapShow = z;
    }

    public void setEndPointBitmap(Bitmap bitmap) {
        this.endBitmap = bitmap;
    }

    public void setEyrieCrossDisplay(boolean z) {
        this.mIsEyrieCrossShow = z;
    }

    public void setEyrieCrossLocation(Rect rect, Rect rect2) {
        this.mEyrieCrossLandscape = rect;
        this.mEyrieCrossVertical = rect2;
    }

    public void setFourCornersBitmap(Bitmap bitmap) {
        this.fourCornersBitmap = bitmap;
    }

    public void setLaneInfoShow(boolean z) {
        this.isLaneInfoShow = z;
    }

    public void setLayoutVisible(boolean z) {
        this.isLayoutVisible = z;
    }

    public void setLeaderLineEnabled(int i) {
        this.leaderLineColor = i;
    }

    public void setLockMapDelayed(long j) {
        this.lockMapDelayed = j;
    }

    public void setMapStyle(MapStyle mapStyle, String str) {
        int i = AnonymousClass1.f3246a[mapStyle.ordinal()];
        if (i == 1) {
            this.mMapStyle = MapStyle.DAY;
            setNaviNight(false);
            setAutoNaviViewNightMode(false);
            return;
        }
        if (i == 2) {
            this.mMapStyle = MapStyle.NIGHT;
            setNaviNight(true);
            setAutoNaviViewNightMode(false);
        } else if (i == 3) {
            this.mMapStyle = MapStyle.AUTO;
            setNaviNight(false);
            setAutoNaviViewNightMode(true);
        } else {
            if (i != 4) {
                return;
            }
            this.mMapStyle = MapStyle.CUSTOM;
            setNaviNight(false);
            setAutoNaviViewNightMode(false);
            setCustomMapStylePath(str);
        }
    }

    public void setModeCrossDisplayShow(boolean z) {
        this.isModelCrossDisplayShow = z;
    }

    public void setMonitorCameraBitmap(Bitmap bitmap) {
        this.monitorBitmap = bitmap;
    }

    public void setNaviArrowVisible(boolean z) {
        this.isNaviArrowVisible = z;
    }

    public void setNaviNight(boolean z) {
        this.isNaviNight = z;
        this.mapStylePath = "";
    }

    public void setOverBitmap(Bitmap bitmap, Bitmap bitmap2) {
        this.defaultOverBitmap = bitmap;
        this.pressedOverBitmap = bitmap2;
    }

    public void setPointToCenter(double d, double d2) {
        this.mapCenterX = d;
        this.mapCenterY = d2;
    }

    public void setRealCrossDisplayShow(boolean z) {
        this.isRealCrossDisplayShow = z;
    }

    public void setRouteListButtonShow(boolean z) {
        this.isRouteListButtonShow = z;
    }

    public void setRouteOverlayOptions(RouteOverlayOptions routeOverlayOptions) {
        if (routeOverlayOptions == null) {
            return;
        }
        this.mRouteOverlayOptions = routeOverlayOptions;
    }

    public void setScreenAlwaysBright(boolean z) {
        this.isScreenAlwaysBright = z;
    }

    public void setSecondActionVisible(boolean z) {
        this.isSecondAction = z;
    }

    public void setSensorEnable(boolean z) {
        this.isSensorEnable = z;
    }

    public void setSettingMenuEnabled(Boolean bool) {
        this.isSettingMenuEnabled = bool.booleanValue();
    }

    public void setShowCameraDistance(boolean z) {
        this.mIsShowCameraDistance = z;
    }

    public void setStartPointBitmap(Bitmap bitmap) {
        this.startBitmap = bitmap;
    }

    public void setTilt(int i) {
        if (i < 0) {
            i = 0;
        } else if (i > 60) {
            i = 60;
        }
        this.mLockTilt = i;
    }

    public void setTrafficBarEnabled(Boolean bool) {
        this.isTrafficBarEnabled = bool.booleanValue();
    }

    public void setTrafficBitmap(Bitmap bitmap, Bitmap bitmap2) {
        this.defaultTrafficBitmap = bitmap;
        this.pressedTrafficBitmap = bitmap2;
    }

    public void setTrafficInfoUpdateEnabled(boolean z) {
        this.isTrafficInfoUpdateEnabled = z;
    }

    public void setTrafficLayerEnabled(Boolean bool) {
        this.isTrafficLayerEnabled = bool.booleanValue();
    }

    public void setTrafficLine(boolean z) {
        this.isTrafficLine = z;
    }

    public void setWayPointBitmap(Bitmap bitmap) {
        this.wayBitmap = bitmap;
    }

    public void setWidgetOverSpeedPulseEffective(boolean z) {
        this.mIsOverSpeedPulseEffective = z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0008, code lost:
    
        if (r2 > 18) goto L4;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setZoom(int r2) {
        /*
            r1 = this;
            r0 = 14
            if (r2 >= r0) goto L6
        L4:
            r2 = r0
            goto Lb
        L6:
            r0 = 18
            if (r2 <= r0) goto Lb
            goto L4
        Lb:
            r1.mLockZoom = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.navi.AMapNaviViewOptions.setZoom(int):void");
    }
}
