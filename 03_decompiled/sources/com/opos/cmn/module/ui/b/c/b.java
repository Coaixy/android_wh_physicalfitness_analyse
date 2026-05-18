package com.opos.cmn.module.ui.b.c;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    protected Context f7532a;
    protected com.opos.cmn.module.ui.b.b.a b;
    protected RelativeLayout c;
    protected ImageView d;

    public b(Context context) {
        this.f7532a = context;
        f();
        b();
        g();
    }

    private void f() {
        RelativeLayout relativeLayout = new RelativeLayout(this.f7532a);
        this.c = relativeLayout;
        relativeLayout.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        a();
    }

    private void g() {
        this.b = new com.opos.cmn.module.ui.b.b.b(this.d);
    }

    public abstract void a();

    public abstract void b();

    public View c() {
        return this.c;
    }

    public void d() {
        this.b.a();
    }

    public void e() {
        this.b.b();
    }
}
