package com.sensetime.stmobile.model;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class STMobileFaceInfo {
    public STMobileEarInfo earInfo;
    public STPoint[] extraFacePoints;
    public int extraFacePointsCount;
    public STPoint[] eyeballCenter;
    public int eyeballCenterPointsCount;
    public STPoint[] eyeballContour;
    public int eyeballContourPointsCount;
    public STMobile106 face106;
    public long faceAction;
    public STMobileForeheadInfo foreheadInfo;
    public STPoint3f[] gazeDirection;
    public float[] gazeScore;
    public float leftEyeballScore;
    public float rightEyeballScore;
    public STPoint[] tonguePoints;
    public int tonguePointsCount;
    public float[] tonguePointsScore;

    public STMobileEarInfo getEarInfo() {
        return this.earInfo;
    }

    public STPoint[] getExtraFacePoints() {
        return this.extraFacePoints;
    }

    public int getExtraFacePointsCount() {
        return this.extraFacePointsCount;
    }

    public STPoint[] getEyeballCenter() {
        return this.eyeballCenter;
    }

    public int getEyeballCenterPointsCount() {
        return this.eyeballCenterPointsCount;
    }

    public STPoint[] getEyeballContour() {
        return this.eyeballContour;
    }

    public int getEyeballContourPointsCount() {
        return this.eyeballContourPointsCount;
    }

    public STMobile106 getFace() {
        return this.face106;
    }

    public long getFaceAction() {
        return this.faceAction;
    }

    public STMobileForeheadInfo getForeheadInfo() {
        return this.foreheadInfo;
    }

    public STPoint3f[] getGazeDirection() {
        return this.gazeDirection;
    }

    public float[] getGazeScore() {
        return this.gazeScore;
    }

    public STPoint[] getTonguePoints() {
        return this.tonguePoints;
    }

    public float[] getTonguePointsScore() {
        return this.tonguePointsScore;
    }

    public void setEarInfo(STMobileEarInfo sTMobileEarInfo) {
        this.earInfo = sTMobileEarInfo;
    }

    public void setFace(STMobile106 sTMobile106) {
        this.face106 = sTMobile106;
    }

    public void setFaceAction(int i) {
        this.faceAction = i;
    }

    public void setForeheadInfo(STMobileForeheadInfo sTMobileForeheadInfo) {
        this.foreheadInfo = sTMobileForeheadInfo;
    }
}
