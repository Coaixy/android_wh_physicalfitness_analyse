package com.amap.api.navi.model;

import com.autonavi.ae.guide.NaviCameraInfo;
import com.autonavi.ae.route.RouteCamera;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class AMapNaviCameraInfo {
    private int averageSpeed;
    private int cameraDistance;
    private int cameraSpeed;
    private int cameraType;
    private int intervalLength;
    private int intervalRemainDistance;
    private double latitude;
    private double longitude;
    private int reasonableSpeedInRemainDist;
    private int[] speed;

    public AMapNaviCameraInfo() {
        this.speed = new int[1];
    }

    public int getAverageSpeed() {
        return this.averageSpeed;
    }

    public int getCameraDistance() {
        return this.cameraDistance;
    }

    public int getCameraSpeed() {
        return this.cameraSpeed;
    }

    public int getCameraType() {
        return this.cameraType;
    }

    public int getDistance() {
        return this.intervalLength;
    }

    public int getIntervalRemainDistance() {
        return this.intervalRemainDistance;
    }

    public int getReasonableSpeedInRemainDist() {
        return this.reasonableSpeedInRemainDist;
    }

    public int[] getSpeed() {
        return this.speed;
    }

    public double getX() {
        return this.longitude;
    }

    public double getY() {
        return this.latitude;
    }

    public void setAverageSpeed(int i) {
        this.averageSpeed = i;
    }

    public void setDistance(int i) {
        this.intervalLength = i;
    }

    public void setIntervalRemainDistance(int i) {
        this.intervalRemainDistance = i;
    }

    public void setReasonableSpeedInRemainDist(int i) {
        this.reasonableSpeedInRemainDist = i;
    }

    public void setSpeed(int[] iArr) {
        this.speed = iArr;
    }

    public void update(NaviCameraInfo naviCameraInfo) {
        try {
            this.longitude = naviCameraInfo.lon;
            this.latitude = naviCameraInfo.lat;
            int i = naviCameraInfo.distance;
            if (i == -1) {
                i = 0;
            }
            this.cameraDistance = i;
            this.cameraType = naviCameraInfo.type;
            int i2 = naviCameraInfo.speed;
            if (i2 == -1) {
                i2 = 0;
            }
            this.cameraSpeed = i2;
            int i3 = naviCameraInfo.intervalLength;
            if (i3 == -1) {
                i3 = 0;
            }
            this.intervalLength = i3;
            int i4 = naviCameraInfo.intervalAverageSpeed;
            if (i4 == -1) {
                i4 = 0;
            }
            this.averageSpeed = i4;
            int i5 = naviCameraInfo.intervalReasonableSpeedInRemainDist;
            if (i5 == -1) {
                i5 = 0;
            }
            this.reasonableSpeedInRemainDist = i5;
            int i6 = naviCameraInfo.intervalRemainDistance;
            if (i6 == -1) {
                i6 = 0;
            }
            this.intervalRemainDistance = i6;
            this.speed[0] = i2;
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public AMapNaviCameraInfo(NaviCameraInfo naviCameraInfo) {
        this.speed = new int[1];
        try {
            this.longitude = naviCameraInfo.lon;
            this.latitude = naviCameraInfo.lat;
            this.cameraType = naviCameraInfo.type;
            this.cameraSpeed = naviCameraInfo.speed;
            this.cameraDistance = naviCameraInfo.distance;
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public AMapNaviCameraInfo(RouteCamera routeCamera) {
        this.speed = new int[1];
        try {
            this.longitude = routeCamera.longitude;
            this.latitude = routeCamera.latitude;
            this.cameraType = routeCamera.cameraType;
            this.cameraSpeed = routeCamera.cameraSpeed;
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
