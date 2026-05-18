package com.life.humanaction.staisport.utils;

import android.graphics.PointF;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class STLine {
    PointF endPoint;
    public float endPointVisiable;
    public boolean isDiscoloration;
    PointF startPoint;
    public float startPointVisiable;

    public STLine(PointF pointF, PointF pointF2, float f, float f2) {
        this.startPoint = pointF;
        this.endPoint = pointF2;
        this.startPointVisiable = f;
        this.endPointVisiable = f2;
    }

    public PointF getEndPoint() {
        return this.endPoint;
    }

    public PointF getStartPoint() {
        return this.startPoint;
    }

    public boolean isDiscoloration() {
        return this.isDiscoloration;
    }

    public STLine(PointF pointF, PointF pointF2, float f, float f2, boolean z) {
        this.startPoint = pointF;
        this.endPoint = pointF2;
        this.startPointVisiable = f;
        this.endPointVisiable = f2;
        this.isDiscoloration = z;
    }
}
