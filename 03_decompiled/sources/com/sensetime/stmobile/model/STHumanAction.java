package com.sensetime.stmobile.model;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class STHumanAction {
    public float backGroundScore;
    public int bodyCount;
    public STMobileBodyInfo[] bodys;
    public int faceCount;
    public STMobileFaceInfo[] faces;
    public STImage hair;
    public float hairScore;
    public int handCount;
    public STMobileHandInfo[] hands;
    public STImage image;
    public STImage multisegment;
    public float multisegmentScore;

    public static native STHumanAction humanActionMirror(int i, STHumanAction sTHumanAction);

    public static native STHumanAction humanActionResize(float f, STHumanAction sTHumanAction);

    public static native STHumanAction humanActionRotate(int i, int i2, int i3, boolean z, STHumanAction sTHumanAction);

    public STMobileFaceInfo[] getFaceInfos() {
        if (this.faceCount == 0) {
            return null;
        }
        return this.faces;
    }

    public STImage getHair() {
        return this.hair;
    }

    public STMobileHandInfo[] getHandInfos() {
        if (this.handCount == 0) {
            return null;
        }
        return this.hands;
    }

    public STImage getImage() {
        return this.image;
    }

    public STMobile106[] getMobileFaces() {
        int i = this.faceCount;
        if (i == 0) {
            return null;
        }
        STMobile106[] sTMobile106Arr = new STMobile106[i];
        for (int i2 = 0; i2 < this.faceCount; i2++) {
            sTMobile106Arr[i2] = this.faces[i2].face106;
        }
        return sTMobile106Arr;
    }

    public STImage getMultisegment() {
        return this.multisegment;
    }

    public boolean replaceMobile106(STMobile106[] sTMobile106Arr) {
        if (sTMobile106Arr == null || sTMobile106Arr.length == 0 || this.faces == null || this.faceCount != sTMobile106Arr.length) {
            return false;
        }
        for (int i = 0; i < sTMobile106Arr.length; i++) {
            this.faces[i].face106 = sTMobile106Arr[i];
        }
        return true;
    }
}
