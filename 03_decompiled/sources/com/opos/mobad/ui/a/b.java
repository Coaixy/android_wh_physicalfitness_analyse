package com.opos.mobad.ui.a;

import android.content.Context;
import android.widget.RelativeLayout;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    protected Context f9598a;
    protected e b;
    protected RelativeLayout c;
    protected RelativeLayout d;

    public b(Context context, e eVar) {
        this.f9598a = context;
        this.b = eVar;
        d();
    }

    private void d() {
        this.c = new RelativeLayout(this.f9598a);
        a();
        this.d = new RelativeLayout(this.f9598a);
        b();
        c();
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(13);
        this.c.addView(this.d, layoutParams);
    }

    public abstract void a();

    public abstract void b();

    public abstract void c();
}
