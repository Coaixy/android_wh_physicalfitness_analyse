package com.tianmu.ad.bean;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class Image {

    /* renamed from: a, reason: collision with root package name */
    private String f10317a;
    private int b;
    private int c;

    public Image(String str, int i, int i2) {
        this.f10317a = str;
        this.b = i;
        this.c = i2;
    }

    public int getHeight() {
        return this.c;
    }

    public String getUrl() {
        return this.f10317a;
    }

    public int getWidth() {
        return this.b;
    }
}
