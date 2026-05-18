package com.opos.mobad.template.cmn.baseview;

import android.view.MotionEvent;
import android.view.View;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class h {
    private View b;

    /* renamed from: a, reason: collision with root package name */
    private boolean f8824a = false;
    private Runnable c = new Runnable() { // from class: com.opos.mobad.template.cmn.baseview.h.1
        @Override // java.lang.Runnable
        public void run() {
            h.this.b();
        }
    };

    public h(View view) {
        this.b = null;
        this.b = view;
    }

    private void c() {
        this.b.removeCallbacks(this.c);
        this.b.postDelayed(this.c, 200L);
    }

    public boolean a() {
        com.opos.cmn.an.f.a.b("InterceptViewTool", "checkClickEnable mIsPhysicalClick:" + this.f8824a);
        boolean z = this.f8824a;
        this.b.removeCallbacks(this.c);
        b();
        return z;
    }

    public void b() {
        this.f8824a = false;
    }

    public boolean a(MotionEvent motionEvent) {
        StringBuilder sb = new StringBuilder();
        sb.append("checkTouchEvent:");
        sb.append(motionEvent != null ? Integer.valueOf(motionEvent.getSource()) : com.igexin.push.core.b.m);
        sb.append(";");
        com.opos.cmn.an.f.a.b("InterceptViewTool", sb.toString());
        this.f8824a = com.opos.mobad.template.k.a.a(motionEvent);
        c();
        com.opos.cmn.an.f.a.b("InterceptViewTool", "checkTouchEvent isPhysicalClick:" + this.f8824a);
        return this.f8824a;
    }
}
