package com.amap.api.navi.model;

import android.graphics.Bitmap;
import android.graphics.Rect;
import com.autonavi.ae.maps.CoreRouteDashedLineColor;
import com.autonavi.ae.maps.CoreRoutePassLineColor;
import com.autonavi.ae.maps.CoreRouteTrafficStatusColor;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class RouteOverlayOptions {
    private CoreRouteDashedLineColor mDashedLineColor;
    private CoreRoutePassLineColor mPassedRouteColor;
    private Rect rect;
    private Bitmap smoothTraffic = null;
    private Bitmap unknownTraffic = null;
    private Bitmap slowTraffic = null;
    private Bitmap jamTraffic = null;
    private Bitmap veryJamTraffic = null;
    private Bitmap arrowOnRoute = null;
    private Bitmap normalRoute = null;
    private Bitmap passRoute = null;
    private Bitmap fairWayRes = null;
    private Bitmap passFairWayRes = null;
    private int arrowSideColor = -15505201;
    private int arrowColor = -1;
    private boolean isTurnArrow3D = true;
    private boolean isShowCameOnRoute = true;
    private float mLineWidth = 0.0f;
    private List<CoreRouteTrafficStatusColor> mRouteStatusColor = new ArrayList();

    public int getArrowColor() {
        return this.arrowColor;
    }

    public Bitmap getArrowOnTrafficRoute() {
        return this.arrowOnRoute;
    }

    public int getArrowSideColor() {
        return this.arrowSideColor;
    }

    public CoreRouteDashedLineColor getDashedLineColor() {
        return this.mDashedLineColor;
    }

    public Bitmap getFairWayRes() {
        return this.fairWayRes;
    }

    public Bitmap getJamTraffic() {
        return this.jamTraffic;
    }

    public float getLineWidth() {
        return this.mLineWidth;
    }

    public Bitmap getNormalRoute() {
        return this.normalRoute;
    }

    public Bitmap getPassFairWayRes() {
        return this.passFairWayRes;
    }

    public Bitmap getPassRoute() {
        return this.passRoute;
    }

    public Rect getRect() {
        return this.rect;
    }

    public CoreRoutePassLineColor getRouteGreyColor() {
        return this.mPassedRouteColor;
    }

    public List<CoreRouteTrafficStatusColor> getRouteStatusColor() {
        return this.mRouteStatusColor;
    }

    public Bitmap getSlowTraffic() {
        return this.slowTraffic;
    }

    public Bitmap getSmoothTraffic() {
        return this.smoothTraffic;
    }

    public Bitmap getUnknownTraffic() {
        return this.unknownTraffic;
    }

    public Bitmap getVeryJamTraffic() {
        return this.veryJamTraffic;
    }

    public boolean isShowCameOnRoute() {
        return this.isShowCameOnRoute;
    }

    public boolean isTurnArrowIs3D() {
        return this.isTurnArrow3D;
    }

    public void setArrowColor(int i) {
        this.arrowColor = i;
    }

    public void setArrowOnTrafficRoute(Bitmap bitmap) {
        this.arrowOnRoute = bitmap;
    }

    public void setArrowSideColor(int i) {
        this.arrowSideColor = i;
    }

    public void setDashedLineColor(CoreRouteDashedLineColor coreRouteDashedLineColor) {
        this.mDashedLineColor = coreRouteDashedLineColor;
    }

    public void setFairWayRes(Bitmap bitmap) {
        this.fairWayRes = bitmap;
    }

    public void setJamTraffic(Bitmap bitmap) {
        this.jamTraffic = bitmap;
    }

    public void setLineWidth(float f) {
        this.mLineWidth = f;
    }

    public void setNormalRoute(Bitmap bitmap) {
        this.normalRoute = bitmap;
    }

    public void setOnRouteCameShow(boolean z) {
        this.isShowCameOnRoute = z;
    }

    public void setPassFairRoute(Bitmap bitmap) {
        this.passFairWayRes = bitmap;
    }

    public void setPassRoute(Bitmap bitmap) {
        this.passRoute = bitmap;
    }

    public void setRect(Rect rect) {
        this.rect = rect;
    }

    public void setRouteGreyColor(CoreRoutePassLineColor coreRoutePassLineColor) {
        this.mPassedRouteColor = coreRoutePassLineColor;
    }

    public void setRouteStatusColor(List<CoreRouteTrafficStatusColor> list) {
        this.mRouteStatusColor.clear();
        this.mRouteStatusColor.addAll(list);
    }

    public void setSlowTraffic(Bitmap bitmap) {
        this.slowTraffic = bitmap;
    }

    public void setSmoothTraffic(Bitmap bitmap) {
        this.smoothTraffic = bitmap;
    }

    public void setTurnArrowIs3D(boolean z) {
        this.isTurnArrow3D = z;
    }

    public void setUnknownTraffic(Bitmap bitmap) {
        this.unknownTraffic = bitmap;
    }

    public void setVeryJamTraffic(Bitmap bitmap) {
        this.veryJamTraffic = bitmap;
    }
}
