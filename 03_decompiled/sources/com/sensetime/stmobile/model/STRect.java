package com.sensetime.stmobile.model;

import android.graphics.Rect;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class STRect {
    private int bottom;
    private int left;
    private int right;

    /* renamed from: top, reason: collision with root package name */
    private int f9839top;

    public STRect(int i, int i2, int i3, int i4) {
        this.left = i;
        this.f9839top = i2;
        this.right = i3;
        this.bottom = i4;
    }

    public Rect convertToRect() {
        Rect rect = new Rect();
        rect.left = this.left;
        rect.top = this.f9839top;
        rect.right = this.right;
        rect.bottom = this.bottom;
        return rect;
    }
}
