package com.amap.api.col.p0003nsl;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.RemoteException;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import com.amap.api.col.p0003nsl.eg;
import com.amap.api.maps.MapsInitializer;
import com.amap.api.maps.interfaces.IGlOverlayLayer;
import com.amap.api.maps.model.BasePointOverlay;
import com.amap.api.maps.model.CameraPosition;
import com.amap.api.maps.model.LatLng;
import com.amap.api.maps.model.Marker;
import com.autonavi.amap.mapcore.IPoint;
import com.autonavi.base.ae.gmap.GLMapState;
import com.autonavi.base.ae.gmap.listener.AMapWidgetListener;
import com.autonavi.base.amap.api.mapcore.BaseOverlayImp;
import com.autonavi.base.amap.api.mapcore.IAMapDelegate;
import com.autonavi.base.amap.api.mapcore.IGLSurfaceView;
import com.autonavi.base.amap.mapcore.FPoint;
import com.autonavi.base.amap.mapcore.MapConfig;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class ei extends ViewGroup implements ej {

    /* renamed from: a, reason: collision with root package name */
    ek f2567a;
    aw b;
    private IAMapDelegate c;
    private IGlOverlayLayer d;
    private Context e;
    private em f;
    private eh g;
    private ef h;
    private el i;
    private ee j;
    private eg k;
    private en l;
    private View m;
    private BasePointOverlay n;
    private Drawable o;
    private boolean p;
    private View q;
    private boolean r;
    private boolean s;
    private boolean t;

    public static class a extends ViewGroup.LayoutParams {

        /* renamed from: a, reason: collision with root package name */
        public FPoint f2573a;
        public boolean b;
        public int c;
        public int d;
        public int e;

        public a(FPoint fPoint, int i) {
            this(-2, -2, ((PointF) fPoint).x, ((PointF) fPoint).y, 0, 0, i);
        }

        public a(int i, int i2, float f, float f2, int i3, int i4, int i5) {
            super(i, i2);
            FPoint fPoint = new FPoint();
            this.f2573a = fPoint;
            this.b = false;
            ((PointF) fPoint).x = f;
            ((PointF) fPoint).y = f2;
            this.c = i3;
            this.d = i4;
            this.e = i5;
        }
    }

    public ei(Context context, IAMapDelegate iAMapDelegate, IGlOverlayLayer iGlOverlayLayer) {
        super(context);
        this.o = null;
        int i = 1;
        this.p = true;
        this.s = true;
        this.t = true;
        try {
            this.d = iGlOverlayLayer;
            this.c = iAMapDelegate;
            this.e = context;
            this.f2567a = new ek();
            this.j = new ee(context);
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
            if (this.c.getGLMapView() != null) {
                addView(this.c.getGLMapView(), 0, layoutParams);
            } else {
                i = 0;
            }
            addView(this.j, i, layoutParams);
            if (this.s) {
                return;
            }
            a(context);
        } catch (Throwable th) {
            th.printStackTrace();
            dy.a(th);
        }
    }

    public static /* synthetic */ View f(ei eiVar) {
        eiVar.m = null;
        return null;
    }

    private void k() {
        el elVar = this.i;
        if (elVar == null) {
            this.f2567a.a(this, new Object[0]);
        } else {
            if (elVar == null || elVar.getVisibility() != 0) {
                return;
            }
            this.i.postInvalidate();
        }
    }

    private void l() {
        en enVar = this.l;
        if (enVar != null) {
            enVar.a();
        }
        el elVar = this.i;
        if (elVar != null) {
            elVar.a();
        }
        em emVar = this.f;
        if (emVar != null) {
            emVar.a();
        }
        eh ehVar = this.g;
        if (ehVar != null) {
            ehVar.a();
        }
        ef efVar = this.h;
        if (efVar != null) {
            efVar.a();
        }
        eg egVar = this.k;
        if (egVar != null) {
            egVar.a();
        }
    }

    @Override // com.amap.api.col.p0003nsl.ej
    public final void g(Boolean bool) {
        em emVar = this.f;
        if (emVar == null) {
            this.f2567a.a(this, bool);
            return;
        }
        if (emVar != null && bool.booleanValue()) {
            this.f.a(true);
            return;
        }
        em emVar2 = this.f;
        if (emVar2 != null) {
            emVar2.a(false);
        }
    }

    @Override // com.amap.api.col.p0003nsl.ej
    public final void h() {
        ef efVar = this.h;
        if (efVar == null) {
            this.f2567a.a(this, new Object[0]);
        } else {
            efVar.b();
        }
    }

    @Override // com.autonavi.base.amap.api.mapcore.infowindow.IInfoWindowAction
    public final void hideInfoWindow() {
        try {
            IAMapDelegate iAMapDelegate = this.c;
            if (iAMapDelegate == null || iAMapDelegate.getMainHandler() == null) {
                return;
            }
            this.c.getMainHandler().post(new Runnable() { // from class: com.amap.api.col.3nsl.ei.2
                @Override // java.lang.Runnable
                public final void run() {
                    if (ei.this.m != null) {
                        ei.this.m.clearFocus();
                        ei eiVar = ei.this;
                        eiVar.removeView(eiVar.m);
                        dy.a(ei.this.m.getBackground());
                        dy.a(ei.this.o);
                        ei.f(ei.this);
                    }
                }
            });
            BasePointOverlay basePointOverlay = this.n;
            if (basePointOverlay != null) {
                this.d.getNativeProperties(basePointOverlay.getId(), "setInfoWindowShown", new Object[]{Boolean.FALSE});
            }
            this.n = null;
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.amap.api.col.p0003nsl.ej
    public final void i(Boolean bool) {
        eg egVar = this.k;
        if (egVar == null) {
            this.f2567a.a(this, bool);
        } else {
            egVar.a(bool.booleanValue());
        }
    }

    @Override // com.autonavi.base.amap.api.mapcore.infowindow.IInfoWindowAction
    public final boolean isInfoWindowShown() {
        return false;
    }

    @Override // com.amap.api.col.p0003nsl.ej
    public final View j() {
        return this;
    }

    @Override // com.autonavi.base.amap.api.mapcore.infowindow.IInfoWindowAction
    public final boolean onInfoWindowTap(MotionEvent motionEvent) {
        return (this.m == null || this.n == null || !dy.a(new Rect(this.m.getLeft(), this.m.getTop(), this.m.getRight(), this.m.getBottom()), (int) motionEvent.getX(), (int) motionEvent.getY())) ? false : true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        try {
            int childCount = getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = getChildAt(i5);
                if (childAt != null) {
                    if (childAt.getLayoutParams() instanceof a) {
                        a(childAt, (a) childAt.getLayoutParams());
                    } else {
                        a(childAt, childAt.getLayoutParams());
                    }
                }
            }
            em emVar = this.f;
            if (emVar != null) {
                emVar.c();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.autonavi.base.amap.api.mapcore.infowindow.IInfoWindowAction
    public final void redrawInfoWindow() {
        try {
            BasePointOverlay basePointOverlay = this.n;
            if (basePointOverlay == null || !this.d.checkInBounds(basePointOverlay.getId())) {
                View view = this.m;
                if (view == null || view.getVisibility() != 0) {
                    return;
                }
                this.m.setVisibility(8);
                return;
            }
            if (this.p) {
                FPoint obtain = FPoint.obtain();
                this.d.getMarkerInfoWindowOffset(this.n.getId(), obtain);
                int i = (int) ((PointF) obtain).x;
                int i2 = (int) (((PointF) obtain).y + 2.0f);
                obtain.recycle();
                View a2 = a(this.n);
                if (a2 == null) {
                    View view2 = this.m;
                    if (view2 == null || view2.getVisibility() != 0) {
                        return;
                    }
                    hideInfoWindow();
                    return;
                }
                FPoint obtain2 = FPoint.obtain();
                this.d.getOverlayScreenPos(this.n.getId(), obtain2);
                a(a2, (int) ((PointF) obtain2).x, (int) ((PointF) obtain2).y, i, i2);
                View view3 = this.m;
                if (view3 != null) {
                    a aVar = (a) view3.getLayoutParams();
                    if (aVar != null) {
                        aVar.f2573a = FPoint.obtain(((PointF) obtain2).x, ((PointF) obtain2).y);
                        aVar.c = i;
                        aVar.d = i2;
                    }
                    onLayout(false, 0, 0, 0, 0);
                    if (this.b.a()) {
                        this.b.a(this.n.getTitle(), this.n.getSnippet());
                    }
                    if (this.m.getVisibility() == 8) {
                        this.m.setVisibility(0);
                    }
                }
                obtain2.recycle();
            }
        } catch (Throwable th) {
            nv.c(th, "MapOverlayViewGroup", "redrawInfoWindow");
            dy.a(th);
        }
    }

    @Override // com.autonavi.base.amap.api.mapcore.infowindow.IInfoWindowAction
    public final void setInfoWindowAdapterManager(aw awVar) {
        this.b = awVar;
    }

    @Override // com.autonavi.base.amap.api.mapcore.infowindow.IInfoWindowAction
    public final void showInfoWindow(BasePointOverlay basePointOverlay) {
        if (basePointOverlay == null) {
            return;
        }
        try {
            aw awVar = this.b;
            if (!(awVar != null && awVar.a() && basePointOverlay.getTitle() == null && basePointOverlay.getSnippet() == null) && basePointOverlay.isInfoWindowEnable()) {
                BasePointOverlay basePointOverlay2 = this.n;
                if (basePointOverlay2 != null && !basePointOverlay2.getId().equals(basePointOverlay.getId())) {
                    hideInfoWindow();
                }
                if (this.b != null) {
                    this.n = basePointOverlay;
                    this.r = true;
                    this.d.getNativeProperties(basePointOverlay.getId(), "setInfoWindowShown", new Object[]{Boolean.TRUE});
                }
            }
        } catch (Throwable unused) {
        }
    }

    private void a(Context context) {
        em emVar = new em(context);
        this.f = emVar;
        emVar.c(this.t);
        this.i = new el(context, this.c);
        this.k = new eg(context);
        this.l = new en(context, this.c);
        this.g = new eh(context, this.c);
        this.h = new ef(context, this.c);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        addView(this.f, layoutParams);
        addView(this.i, layoutParams);
        addView(this.k, new ViewGroup.LayoutParams(-2, -2));
        addView(this.l, new a(new FPoint(0.0f, 0.0f), 83));
        addView(this.g, new a(FPoint.obtain(0.0f, 0.0f), 83));
        addView(this.h, new a(FPoint.obtain(0.0f, 0.0f), 51));
        this.h.setVisibility(8);
        this.c.setMapWidgetListener(new AMapWidgetListener() { // from class: com.amap.api.col.3nsl.ei.1
            @Override // com.autonavi.base.ae.gmap.listener.AMapWidgetListener
            public final void invalidateCompassView() {
                if (ei.this.h == null) {
                    return;
                }
                ei.this.h.post(new Runnable() { // from class: com.amap.api.col.3nsl.ei.1.2
                    @Override // java.lang.Runnable
                    public final void run() {
                        ei.this.h.b();
                    }
                });
            }

            @Override // com.autonavi.base.ae.gmap.listener.AMapWidgetListener
            public final void invalidateScaleView() {
                if (ei.this.i == null) {
                    return;
                }
                ei.this.i.post(new Runnable() { // from class: com.amap.api.col.3nsl.ei.1.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        ei.this.i.b();
                    }
                });
            }

            @Override // com.autonavi.base.ae.gmap.listener.AMapWidgetListener
            public final void invalidateZoomController(final float f) {
                if (ei.this.l == null) {
                    return;
                }
                ei.this.l.post(new Runnable() { // from class: com.amap.api.col.3nsl.ei.1.3
                    @Override // java.lang.Runnable
                    public final void run() {
                        ei.this.l.a(f);
                    }
                });
            }

            @Override // com.autonavi.base.ae.gmap.listener.AMapWidgetListener
            public final void setFrontViewVisibility(boolean z) {
            }
        });
        try {
            if (this.c.getUiSettings().isMyLocationButtonEnabled()) {
                return;
            }
            this.g.setVisibility(8);
        } catch (Throwable th) {
            nv.c(th, "AMapDelegateImpGLSurfaceView", "locationView gone");
            th.printStackTrace();
        }
    }

    @Override // com.amap.api.col.p0003nsl.ej
    public final void b(Boolean bool) {
        en enVar = this.l;
        if (enVar == null) {
            this.f2567a.a(this, bool);
        } else {
            enVar.a(bool.booleanValue());
        }
    }

    @Override // com.amap.api.col.p0003nsl.ej
    public final void c(Boolean bool) {
        if (this.g == null) {
            this.f2567a.a(this, bool);
        } else if (bool.booleanValue()) {
            this.g.setVisibility(0);
        } else {
            this.g.setVisibility(8);
        }
    }

    @Override // com.amap.api.col.p0003nsl.ej
    public final void d(Boolean bool) {
        ef efVar = this.h;
        if (efVar == null) {
            this.f2567a.a(this, bool);
        } else {
            efVar.a(bool.booleanValue());
        }
    }

    @Override // com.amap.api.col.p0003nsl.ej
    public final void e(Boolean bool) {
        el elVar = this.i;
        if (elVar == null) {
            this.f2567a.a(this, bool);
        } else {
            elVar.a(bool.booleanValue());
        }
    }

    @Override // com.amap.api.col.p0003nsl.ej
    public final void f(Boolean bool) {
        em emVar = this.f;
        if (emVar == null) {
            this.f2567a.a(this, bool);
        } else {
            emVar.setVisibility(bool.booleanValue() ? 0 : 8);
        }
    }

    @Override // com.amap.api.col.p0003nsl.ej
    public final void h(Boolean bool) {
        eh ehVar = this.g;
        if (ehVar == null) {
            this.f2567a.a(this, bool);
        } else {
            ehVar.a(bool.booleanValue());
        }
    }

    @Override // com.amap.api.col.p0003nsl.ej
    public final void i() {
        Context context;
        if (!this.s || (context = this.e) == null) {
            return;
        }
        a(context);
        ek ekVar = this.f2567a;
        if (ekVar != null) {
            ekVar.a();
        }
    }

    @Override // com.amap.api.col.p0003nsl.ej
    public final void b(Integer num) {
        em emVar = this.f;
        if (emVar == null) {
            this.f2567a.a(this, num);
        } else if (emVar != null) {
            emVar.a(num.intValue());
            this.f.postInvalidate();
            k();
        }
    }

    @Override // com.amap.api.col.p0003nsl.ej
    public final void d(Integer num) {
        em emVar = this.f;
        if (emVar == null) {
            this.f2567a.a(this, num);
        } else if (emVar != null) {
            emVar.c(num.intValue());
            k();
        }
    }

    @Override // com.amap.api.col.p0003nsl.ej
    public final eg e() {
        return this.k;
    }

    @Override // com.amap.api.col.p0003nsl.ej
    public final em f() {
        return this.f;
    }

    @Override // com.amap.api.col.p0003nsl.ej
    public final void c(Integer num) {
        em emVar = this.f;
        if (emVar == null) {
            this.f2567a.a(this, num);
        } else if (emVar != null) {
            emVar.b(num.intValue());
            k();
        }
    }

    @Override // com.amap.api.col.p0003nsl.ej
    public final void g() {
        hideInfoWindow();
        dy.a(this.o);
        l();
        removeAllViews();
        this.q = null;
    }

    @Override // com.amap.api.col.p0003nsl.ej
    public final ee d() {
        return this.j;
    }

    @Override // com.amap.api.col.p0003nsl.ej
    public final boolean b() {
        em emVar = this.f;
        if (emVar != null) {
            return emVar.d();
        }
        return false;
    }

    @Override // com.autonavi.base.amap.api.mapcore.infowindow.IInfoWindowAction
    public final void showInfoWindow(BaseOverlayImp baseOverlayImp) {
        if (baseOverlayImp == null) {
            return;
        }
        try {
            aw awVar = this.b;
            if (!(awVar != null && awVar.a() && baseOverlayImp.getTitle() == null && baseOverlayImp.getSnippet() == null) && baseOverlayImp.isInfoWindowEnable()) {
                BasePointOverlay basePointOverlay = this.n;
                if (basePointOverlay != null && !basePointOverlay.getId().equals(baseOverlayImp.getId())) {
                    hideInfoWindow();
                }
                if (this.b != null) {
                    baseOverlayImp.setInfoWindowShown(true);
                    this.r = true;
                }
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.amap.api.col.p0003nsl.ej
    public final void c() {
        em emVar = this.f;
        if (emVar == null) {
            this.f2567a.a(this, new Object[0]);
        } else if (emVar != null) {
            emVar.c();
        }
    }

    @Override // com.amap.api.col.p0003nsl.ej
    public final void a(Boolean bool) {
        eg egVar = this.k;
        if (egVar == null) {
            this.f2567a.a(this, bool);
        } else if (egVar != null && bool.booleanValue() && this.c.canShowIndoorSwitch()) {
            this.k.a(true);
        }
    }

    @Override // com.amap.api.col.p0003nsl.ej
    public final void a(String str, Boolean bool, Integer num) {
        if (this.f == null) {
            this.f2567a.a(this, str, bool, num);
            return;
        }
        if (num.intValue() == 2) {
            this.f.b(bool.booleanValue());
        } else {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            this.f.a(str, num.intValue());
            this.f.d(bool.booleanValue());
        }
    }

    @Override // com.amap.api.col.p0003nsl.ej
    public final void a(Float f) {
        en enVar = this.l;
        if (enVar == null) {
            this.f2567a.a(this, f);
        } else if (enVar != null) {
            enVar.a(f.floatValue());
        }
    }

    @Override // com.amap.api.col.p0003nsl.ej
    public final void a(Integer num) {
        en enVar = this.l;
        if (enVar == null) {
            this.f2567a.a(this, num);
        } else if (enVar != null) {
            enVar.a(num.intValue());
        }
    }

    @Override // com.amap.api.col.p0003nsl.ej
    public final float a(int i) {
        if (this.f == null) {
            return 0.0f;
        }
        k();
        return this.f.d(i);
    }

    @Override // com.amap.api.col.p0003nsl.ej
    public final void a(Integer num, Float f) {
        em emVar = this.f;
        if (emVar == null) {
            this.f2567a.a(this, num, f);
        } else if (emVar != null) {
            emVar.a(num.intValue(), f.floatValue());
            k();
        }
    }

    @Override // com.amap.api.col.p0003nsl.ej
    public final Point a() {
        em emVar = this.f;
        if (emVar == null) {
            return null;
        }
        return emVar.b();
    }

    @Override // com.amap.api.col.p0003nsl.ej
    public final void a(CameraPosition cameraPosition) {
        if (this.f == null) {
            this.f2567a.a(this, cameraPosition);
            return;
        }
        if (this.c.getUiSettings().isLogoEnable()) {
            if (MapsInitializer.isLoadWorldGridMap() && cameraPosition.zoom >= 6.0f) {
                LatLng latLng = cameraPosition.target;
                if (!dr.a(latLng.latitude, latLng.longitude)) {
                    this.f.setVisibility(8);
                    return;
                }
            }
            if (this.c.getMaskLayerType() == -1) {
                this.f.setVisibility(0);
            }
        }
    }

    @Override // com.amap.api.col.p0003nsl.ej
    public final void a(boolean z) {
        em emVar = this.f;
        if (emVar != null) {
            emVar.c(z);
        }
        this.t = z;
    }

    private void a(View view, ViewGroup.LayoutParams layoutParams) {
        int[] iArr = new int[2];
        a(view, layoutParams.width, layoutParams.height, iArr);
        if (view instanceof eg) {
            a(view, iArr[0], iArr[1], 20, (this.c.getWaterMarkerPositon().y - 80) - iArr[1], 51);
        } else {
            a(view, iArr[0], iArr[1], 0, 0, 51);
        }
    }

    private void a(View view, a aVar) {
        int[] iArr = new int[2];
        a(view, ((ViewGroup.LayoutParams) aVar).width, ((ViewGroup.LayoutParams) aVar).height, iArr);
        if (view instanceof en) {
            a(view, iArr[0], iArr[1], getWidth() - iArr[0], getHeight(), aVar.e);
            return;
        }
        if (view instanceof eh) {
            a(view, iArr[0], iArr[1], getWidth() - iArr[0], iArr[1], aVar.e);
            return;
        }
        if (view instanceof ef) {
            a(view, iArr[0], iArr[1], 0, 0, aVar.e);
            return;
        }
        if (aVar.f2573a != null) {
            IPoint obtain = IPoint.obtain();
            MapConfig mapConfig = this.c.getMapConfig();
            GLMapState mapProjection = this.c.getMapProjection();
            if (mapConfig != null && mapProjection != null) {
                FPoint fPoint = aVar.f2573a;
                ((Point) obtain).x = (int) ((PointF) fPoint).x;
                ((Point) obtain).y = (int) ((PointF) fPoint).y;
            }
            int i = ((Point) obtain).x + aVar.c;
            ((Point) obtain).x = i;
            int i2 = ((Point) obtain).y + aVar.d;
            ((Point) obtain).y = i2;
            a(view, iArr[0], iArr[1], i, i2, aVar.e);
            obtain.recycle();
        }
    }

    private View a(BasePointOverlay basePointOverlay) throws RemoteException {
        View view;
        View view2;
        View view3 = null;
        if (basePointOverlay instanceof Marker) {
            try {
                if (this.o == null) {
                    this.o = dn.a(this.e, "infowindow_bg.9.png");
                }
            } catch (Throwable th) {
                nv.c(th, "MapOverlayViewGroup", "showInfoWindow decodeDrawableFromAsset");
                th.printStackTrace();
            }
            try {
                if (this.r) {
                    view = this.b.a(basePointOverlay);
                    if (view == null) {
                        try {
                            view = this.b.b(basePointOverlay);
                        } catch (Throwable th2) {
                            th = th2;
                            view3 = view;
                            nv.c(th, "MapOverlayViewGroup", "getInfoWindow or getInfoContents");
                            th.printStackTrace();
                            return view3;
                        }
                    }
                    this.q = view;
                    this.r = false;
                } else {
                    view = this.q;
                }
                if (view != null) {
                    view3 = view;
                } else {
                    if (!this.b.a()) {
                        return null;
                    }
                    view3 = this.b.a(basePointOverlay);
                }
                if (view3 != null && view3.getBackground() == null) {
                    view3.setBackground(this.o);
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } else {
            try {
                if (this.o == null) {
                    this.o = dn.a(this.e, "infowindow_bg.9.png");
                }
            } catch (Throwable th4) {
                nv.c(th4, "MapOverlayViewGroup", "showInfoWindow decodeDrawableFromAsset");
                th4.printStackTrace();
            }
            try {
                if (this.r) {
                    view2 = this.b.a(basePointOverlay);
                    if (view2 == null) {
                        try {
                            view2 = this.b.b(basePointOverlay);
                        } catch (Throwable th5) {
                            th = th5;
                            view3 = view2;
                            nv.c(th, "MapOverlayViewGroup", "getInfoWindow or getInfoContents");
                            th.printStackTrace();
                            return view3;
                        }
                    }
                    this.q = view2;
                    this.r = false;
                } else {
                    view2 = this.q;
                }
                if (view2 != null) {
                    view3 = view2;
                } else {
                    if (!this.b.a()) {
                        return null;
                    }
                    view3 = this.b.a(basePointOverlay);
                }
                if (view3.getBackground() == null) {
                    view3.setBackground(this.o);
                }
                return view3;
            } catch (Throwable th6) {
                th = th6;
            }
        }
        return view3;
    }

    private void a(View view, int i, int i2, int i3, int i4) throws RemoteException {
        int i5;
        int i6;
        if (view == null) {
            return;
        }
        View view2 = this.m;
        if (view2 != null) {
            if (view == view2) {
                return;
            }
            view2.clearFocus();
            removeView(this.m);
        }
        this.m = view;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        this.m.setDrawingCacheEnabled(true);
        this.m.setDrawingCacheQuality(0);
        if (layoutParams != null) {
            int i7 = layoutParams.width;
            i6 = layoutParams.height;
            i5 = i7;
        } else {
            i5 = -2;
            i6 = -2;
        }
        addView(this.m, new a(i5, i6, i, i2, i3, i4, 81));
    }

    private void a(View view, int i, int i2, int[] iArr) {
        View view2;
        if ((view instanceof ListView) && (view2 = (View) view.getParent()) != null) {
            iArr[0] = view2.getWidth();
            iArr[1] = view2.getHeight();
        }
        if (i <= 0 || i2 <= 0) {
            view.measure(0, 0);
        }
        if (i == -2) {
            iArr[0] = view.getMeasuredWidth();
        } else if (i == -1) {
            iArr[0] = getMeasuredWidth();
        } else {
            iArr[0] = i;
        }
        if (i2 == -2) {
            iArr[1] = view.getMeasuredHeight();
        } else if (i2 == -1) {
            iArr[1] = getMeasuredHeight();
        } else {
            iArr[1] = i2;
        }
    }

    private void a(View view, int i, int i2, int i3, int i4, int i5) {
        int i6;
        int i7 = i5 & 7;
        int i8 = i5 & 112;
        if (i7 == 5) {
            i3 -= i;
        } else if (i7 == 1) {
            i3 -= i / 2;
        }
        if (i8 == 80) {
            i4 -= i2;
        } else {
            if (i8 == 17) {
                i6 = i2 / 2;
            } else if (i8 == 16) {
                i4 /= 2;
                i6 = i2 / 2;
            }
            i4 -= i6;
        }
        view.layout(i3, i4, i3 + i, i4 + i2);
        if (view instanceof IGLSurfaceView) {
            this.c.changeSize(i, i2);
        }
    }

    @Override // com.amap.api.col.p0003nsl.ej
    public final void a(Canvas canvas) {
        Bitmap drawingCache;
        View view = this.m;
        if (view == null || this.n == null || (drawingCache = view.getDrawingCache(true)) == null) {
            return;
        }
        canvas.drawBitmap(drawingCache, this.m.getLeft(), this.m.getTop(), new Paint());
    }

    @Override // com.amap.api.col.p0003nsl.ej
    public final void a(eg.a aVar) {
        eg egVar = this.k;
        if (egVar == null) {
            this.f2567a.a(this, aVar);
        } else {
            egVar.a(aVar);
        }
    }
}
