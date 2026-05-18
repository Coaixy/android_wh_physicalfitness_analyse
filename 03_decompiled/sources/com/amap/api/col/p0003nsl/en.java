package com.amap.api.col.p0003nsl;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.RemoteException;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.amap.api.col.p0003nsl.ei;
import com.autonavi.base.amap.api.mapcore.IAMapDelegate;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
final class en extends LinearLayout {

    /* renamed from: a, reason: collision with root package name */
    private Bitmap f2579a;
    private Bitmap b;
    private Bitmap c;
    private Bitmap d;
    private Bitmap e;
    private Bitmap f;
    private Bitmap g;
    private Bitmap h;
    private Bitmap i;
    private Bitmap j;
    private Bitmap k;
    private Bitmap l;
    private ImageView m;
    private ImageView n;
    private IAMapDelegate o;

    public en(Context context, IAMapDelegate iAMapDelegate) {
        super(context);
        this.o = iAMapDelegate;
        try {
            Bitmap a2 = dy.a(context, "zoomin_selected.png");
            this.g = a2;
            this.f2579a = dy.a(a2, x.f3154a);
            Bitmap a3 = dy.a(context, "zoomin_unselected.png");
            this.h = a3;
            this.b = dy.a(a3, x.f3154a);
            Bitmap a4 = dy.a(context, "zoomout_selected.png");
            this.i = a4;
            this.c = dy.a(a4, x.f3154a);
            Bitmap a5 = dy.a(context, "zoomout_unselected.png");
            this.j = a5;
            this.d = dy.a(a5, x.f3154a);
            Bitmap a6 = dy.a(context, "zoomin_pressed.png");
            this.k = a6;
            this.e = dy.a(a6, x.f3154a);
            Bitmap a7 = dy.a(context, "zoomout_pressed.png");
            this.l = a7;
            this.f = dy.a(a7, x.f3154a);
            ImageView imageView = new ImageView(context);
            this.m = imageView;
            imageView.setImageBitmap(this.f2579a);
            this.m.setClickable(true);
            ImageView imageView2 = new ImageView(context);
            this.n = imageView2;
            imageView2.setImageBitmap(this.c);
            this.n.setClickable(true);
            this.m.setOnTouchListener(new View.OnTouchListener() { // from class: com.amap.api.col.3nsl.en.1
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    try {
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                    if (en.this.o.getZoomLevel() < en.this.o.getMaxZoomLevel() && en.this.o.isMaploaded()) {
                        if (motionEvent.getAction() == 0) {
                            en.this.m.setImageBitmap(en.this.e);
                        } else if (motionEvent.getAction() == 1) {
                            en.this.m.setImageBitmap(en.this.f2579a);
                            try {
                                en.this.o.animateCamera(am.a());
                            } catch (RemoteException e) {
                                nv.c(e, "ZoomControllerView", "zoomin ontouch");
                                e.printStackTrace();
                            }
                        }
                        return false;
                    }
                    return false;
                }
            });
            this.n.setOnTouchListener(new View.OnTouchListener() { // from class: com.amap.api.col.3nsl.en.2
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    try {
                    } catch (Throwable th) {
                        nv.c(th, "ZoomControllerView", "zoomout ontouch");
                        th.printStackTrace();
                    }
                    if (en.this.o.getZoomLevel() > en.this.o.getMinZoomLevel() && en.this.o.isMaploaded()) {
                        if (motionEvent.getAction() == 0) {
                            en.this.n.setImageBitmap(en.this.f);
                        } else if (motionEvent.getAction() == 1) {
                            en.this.n.setImageBitmap(en.this.c);
                            en.this.o.animateCamera(am.b());
                        }
                        return false;
                    }
                    return false;
                }
            });
            this.m.setPadding(0, 0, 20, -2);
            this.n.setPadding(0, 0, 20, 20);
            setOrientation(1);
            addView(this.m);
            addView(this.n);
        } catch (Throwable th) {
            nv.c(th, "ZoomControllerView", "create");
            th.printStackTrace();
        }
    }

    public final void a() {
        try {
            removeAllViews();
            dy.a(this.f2579a);
            dy.a(this.b);
            dy.a(this.c);
            dy.a(this.d);
            dy.a(this.e);
            dy.a(this.f);
            this.f2579a = null;
            this.b = null;
            this.c = null;
            this.d = null;
            this.e = null;
            this.f = null;
            Bitmap bitmap = this.g;
            if (bitmap != null) {
                dy.a(bitmap);
                this.g = null;
            }
            Bitmap bitmap2 = this.h;
            if (bitmap2 != null) {
                dy.a(bitmap2);
                this.h = null;
            }
            Bitmap bitmap3 = this.i;
            if (bitmap3 != null) {
                dy.a(bitmap3);
                this.i = null;
            }
            Bitmap bitmap4 = this.j;
            if (bitmap4 != null) {
                dy.a(bitmap4);
                this.g = null;
            }
            Bitmap bitmap5 = this.k;
            if (bitmap5 != null) {
                dy.a(bitmap5);
                this.k = null;
            }
            Bitmap bitmap6 = this.l;
            if (bitmap6 != null) {
                dy.a(bitmap6);
                this.l = null;
            }
            this.m = null;
            this.n = null;
        } catch (Throwable th) {
            nv.c(th, "ZoomControllerView", "destory");
            th.printStackTrace();
        }
    }

    public final void a(float f) {
        try {
            if (f < this.o.getMaxZoomLevel() && f > this.o.getMinZoomLevel()) {
                this.m.setImageBitmap(this.f2579a);
                this.n.setImageBitmap(this.c);
            } else if (f == this.o.getMinZoomLevel()) {
                this.n.setImageBitmap(this.d);
                this.m.setImageBitmap(this.f2579a);
            } else if (f == this.o.getMaxZoomLevel()) {
                this.m.setImageBitmap(this.b);
                this.n.setImageBitmap(this.c);
            }
        } catch (Throwable th) {
            nv.c(th, "ZoomControllerView", "setZoomBitmap");
            th.printStackTrace();
        }
    }

    public final void a(int i) {
        try {
            ei.a aVar = (ei.a) getLayoutParams();
            if (i == 1) {
                aVar.e = 16;
            } else if (i == 2) {
                aVar.e = 80;
            }
            setLayoutParams(aVar);
        } catch (Throwable th) {
            nv.c(th, "ZoomControllerView", "setZoomPosition");
            th.printStackTrace();
        }
    }

    public final void a(boolean z) {
        if (z) {
            setVisibility(0);
        } else {
            setVisibility(8);
        }
    }
}
