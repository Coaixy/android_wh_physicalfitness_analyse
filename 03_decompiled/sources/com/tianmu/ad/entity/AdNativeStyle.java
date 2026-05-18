package com.tianmu.ad.entity;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class AdNativeStyle {

    /* renamed from: a, reason: collision with root package name */
    private int f10320a;
    private int b;
    private int c;
    private int d;
    private int e;
    private int f;

    public AdNativeStyle(int i) {
        this.f10320a = i;
        this.b = i;
        this.c = i;
        this.d = i;
    }

    public int getContainerPaddingBottom() {
        return this.d;
    }

    public int getContainerPaddingLeft() {
        return this.f10320a;
    }

    public int getContainerPaddingRight() {
        return this.c;
    }

    public int getContainerPaddingTop() {
        return this.b;
    }

    public int getDescSize() {
        return this.f;
    }

    public int getTitleSize() {
        return this.e;
    }

    public void setDescSize(int i) {
        this.f = i;
    }

    public void setTitleSize(int i) {
        this.e = i;
    }

    public AdNativeStyle(int i, int i2, int i3, int i4) {
        this.f10320a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }
}
