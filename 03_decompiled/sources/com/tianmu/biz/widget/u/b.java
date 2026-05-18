package com.tianmu.biz.widget.u;

import android.widget.ImageView;
import com.tianmu.biz.utils.h1;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    private double f10489a;
    private double b;
    private ImageView c;

    public b(double d, double d2) {
        this.f10489a = d;
        this.b = d2;
    }

    public ImageView a() {
        return this.c;
    }

    public double b() {
        return this.f10489a;
    }

    public double c() {
        return this.b;
    }

    public void d() {
        h1.a(this.c);
    }

    public void a(ImageView imageView) {
        this.c = imageView;
    }
}
