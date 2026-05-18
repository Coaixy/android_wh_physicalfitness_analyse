package com.amap.api.col.p0003nsl;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.location.Location;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.amap.api.maps.model.LatLng;
import com.autonavi.base.amap.api.mapcore.IAMapDelegate;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class eh extends LinearLayout {

    /* renamed from: a, reason: collision with root package name */
    Bitmap f2565a;
    Bitmap b;
    Bitmap c;
    Bitmap d;
    Bitmap e;
    Bitmap f;
    ImageView g;
    IAMapDelegate h;
    boolean i;

    @SuppressLint({"ClickableViewAccessibility"})
    public eh(Context context, IAMapDelegate iAMapDelegate) {
        super(context);
        this.i = false;
        this.h = iAMapDelegate;
        try {
            Bitmap a2 = dy.a(context, "location_selected.png");
            this.d = a2;
            this.f2565a = dy.a(a2, x.f3154a);
            Bitmap a3 = dy.a(context, "location_pressed.png");
            this.e = a3;
            this.b = dy.a(a3, x.f3154a);
            Bitmap a4 = dy.a(context, "location_unselected.png");
            this.f = a4;
            this.c = dy.a(a4, x.f3154a);
            ImageView imageView = new ImageView(context);
            this.g = imageView;
            imageView.setImageBitmap(this.f2565a);
            this.g.setClickable(true);
            this.g.setPadding(0, 20, 20, 0);
            this.g.setOnTouchListener(new View.OnTouchListener() { // from class: com.amap.api.col.3nsl.eh.1
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    if (!eh.this.i) {
                        return false;
                    }
                    if (motionEvent.getAction() == 0) {
                        eh ehVar = eh.this;
                        ehVar.g.setImageBitmap(ehVar.b);
                    } else if (motionEvent.getAction() == 1) {
                        try {
                            eh ehVar2 = eh.this;
                            ehVar2.g.setImageBitmap(ehVar2.f2565a);
                            eh.this.h.setMyLocationEnabled(true);
                            Location myLocation = eh.this.h.getMyLocation();
                            if (myLocation == null) {
                                return false;
                            }
                            LatLng latLng = new LatLng(myLocation.getLatitude(), myLocation.getLongitude());
                            eh.this.h.showMyLocationOverlay(myLocation);
                            IAMapDelegate iAMapDelegate2 = eh.this.h;
                            iAMapDelegate2.moveCamera(am.a(latLng, iAMapDelegate2.getZoomLevel()));
                        } catch (Throwable th) {
                            nv.c(th, "LocationView", "onTouch");
                            th.printStackTrace();
                        }
                    }
                    return false;
                }
            });
            addView(this.g);
        } catch (Throwable th) {
            nv.c(th, "LocationView", "create");
            th.printStackTrace();
        }
    }

    public final void a() {
        try {
            removeAllViews();
            Bitmap bitmap = this.f2565a;
            if (bitmap != null) {
                dy.a(bitmap);
            }
            Bitmap bitmap2 = this.b;
            if (bitmap2 != null) {
                dy.a(bitmap2);
            }
            if (this.b != null) {
                dy.a(this.c);
            }
            this.f2565a = null;
            this.b = null;
            this.c = null;
            Bitmap bitmap3 = this.d;
            if (bitmap3 != null) {
                dy.a(bitmap3);
                this.d = null;
            }
            Bitmap bitmap4 = this.e;
            if (bitmap4 != null) {
                dy.a(bitmap4);
                this.e = null;
            }
            Bitmap bitmap5 = this.f;
            if (bitmap5 != null) {
                dy.a(bitmap5);
                this.f = null;
            }
        } catch (Throwable th) {
            nv.c(th, "LocationView", "destroy");
            th.printStackTrace();
        }
    }

    public final void a(boolean z) {
        this.i = z;
        try {
            if (z) {
                this.g.setImageBitmap(this.f2565a);
            } else {
                this.g.setImageBitmap(this.c);
            }
            this.g.invalidate();
        } catch (Throwable th) {
            nv.c(th, "LocationView", "showSelect");
            th.printStackTrace();
        }
    }
}
