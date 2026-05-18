package com.tianmu.ad.bean;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class Video {

    /* renamed from: a, reason: collision with root package name */
    private String f10319a;
    private int b;
    private int c;
    private int d;
    private int e;

    public Video(String str, int i, int i2, int i3, int i4) {
        this.f10319a = str;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
    }

    public int getDuration() {
        return this.b;
    }

    public int getForceDuration() {
        return this.c;
    }

    public int getHeight() {
        return this.e;
    }

    public String getUrl() {
        return this.f10319a;
    }

    public int getWidth() {
        return this.d;
    }
}
