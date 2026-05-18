package com.opos.mobad.template.cmn;

import android.content.Context;
import android.view.animation.Interpolator;
import android.widget.Scroller;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class ah extends Scroller {

    /* renamed from: a, reason: collision with root package name */
    private int f8815a;

    public ah(Context context, Interpolator interpolator) {
        super(context, interpolator);
        this.f8815a = 1000;
    }

    public void a(int i) {
        this.f8815a = i;
    }

    @Override // android.widget.Scroller
    public void startScroll(int i, int i2, int i3, int i4) {
        super.startScroll(i, i2, i3, i4, this.f8815a);
    }

    @Override // android.widget.Scroller
    public void startScroll(int i, int i2, int i3, int i4, int i5) {
        super.startScroll(i, i2, i3, i4, this.f8815a);
    }
}
