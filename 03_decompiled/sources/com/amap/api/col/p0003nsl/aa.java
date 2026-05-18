package com.amap.api.col.p0003nsl;

import android.content.Context;
import android.graphics.Point;
import android.graphics.PointF;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.GestureDetector;
import android.view.MotionEvent;
import com.amap.api.col.p0003nsl.aq;
import com.amap.api.col.p0003nsl.ar;
import com.amap.api.col.p0003nsl.at;
import com.amap.api.col.p0003nsl.au;
import com.amap.api.maps.model.AMapGestureListener;
import com.autonavi.base.ae.gmap.gesture.EAMapPlatformGestureInfo;
import com.autonavi.base.amap.api.mapcore.IAMapDelegate;
import com.autonavi.base.amap.mapcore.message.HoverGestureMapMessage;
import com.autonavi.base.amap.mapcore.message.MoveGestureMapMessage;
import com.autonavi.base.amap.mapcore.message.RotateGestureMapMessage;
import com.autonavi.base.amap.mapcore.message.ScaleGestureMapMessage;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class aa {

    /* renamed from: a, reason: collision with root package name */
    IAMapDelegate f2448a;
    Context b;
    GestureDetector c;
    public AMapGestureListener d;
    private at e;
    private ar f;
    private aq g;
    private au h;
    private int r;
    private int s;
    private boolean i = false;
    private int j = 0;
    private int k = 0;
    private int l = 0;
    private int m = 0;
    private int n = 0;
    private boolean o = false;
    private boolean p = false;
    private boolean q = true;
    private Handler t = new Handler(Looper.getMainLooper());

    public aa(IAMapDelegate iAMapDelegate) {
        byte b2 = 0;
        this.b = iAMapDelegate.getContext();
        this.f2448a = iAMapDelegate;
        a aVar = new a(this, b2);
        GestureDetector gestureDetector = new GestureDetector(this.b, aVar, this.t);
        this.c = gestureDetector;
        gestureDetector.setOnDoubleTapListener(aVar);
        this.e = new at(this.b, new d(this, b2));
        this.f = new ar(this.b, new c(this, b2));
        this.g = new aq(this.b, new b(this, b2));
        this.h = new au(this.b, new e(this, b2));
    }

    public static /* synthetic */ int g(aa aaVar) {
        int i = aaVar.k;
        aaVar.k = i + 1;
        return i;
    }

    public static /* synthetic */ int h(aa aaVar) {
        int i = aaVar.l;
        aaVar.l = i + 1;
        return i;
    }

    public static /* synthetic */ int l(aa aaVar) {
        int i = aaVar.j;
        aaVar.j = i + 1;
        return i;
    }

    public static /* synthetic */ int m(aa aaVar) {
        int i = aaVar.m;
        aaVar.m = i + 1;
        return i;
    }

    public static /* synthetic */ boolean n(aa aaVar) {
        aaVar.q = true;
        return true;
    }

    public class b implements aq.a {
        private EAMapPlatformGestureInfo b;

        private b() {
            this.b = new EAMapPlatformGestureInfo();
        }

        @Override // com.amap.api.col.3nsl.aq.a
        public final boolean a(aq aqVar) {
            EAMapPlatformGestureInfo eAMapPlatformGestureInfo = this.b;
            eAMapPlatformGestureInfo.mGestureState = 2;
            eAMapPlatformGestureInfo.mGestureType = 6;
            eAMapPlatformGestureInfo.mLocation = new float[]{aqVar.c().getX(), aqVar.c().getY()};
            try {
                if (!aa.this.f2448a.getUiSettings().isTiltGesturesEnabled()) {
                    return true;
                }
                int engineIDWithGestureInfo = aa.this.f2448a.getEngineIDWithGestureInfo(this.b);
                if (aa.this.f2448a.isLockMapCameraDegree(engineIDWithGestureInfo) || aa.this.l > 3) {
                    return false;
                }
                float f = aqVar.d().x;
                float f2 = aqVar.d().y;
                if (!aa.this.i) {
                    PointF a2 = aqVar.a(0);
                    PointF a3 = aqVar.a(1);
                    float f3 = a2.y;
                    if (((f3 > 10.0f && a3.y > 10.0f) || (f3 < -10.0f && a3.y < -10.0f)) && Math.abs(f2) > 10.0f && Math.abs(f) < 10.0f) {
                        aa.this.i = true;
                    }
                }
                if (aa.this.i) {
                    aa.this.i = true;
                    float f4 = f2 / 6.0f;
                    if (Math.abs(f4) > 1.0f) {
                        aa.this.f2448a.addGestureMapMessage(engineIDWithGestureInfo, HoverGestureMapMessage.obtain(101, f4));
                        aa.m(aa.this);
                    }
                }
                return true;
            } catch (Throwable th) {
                nv.c(th, "GLMapGestrureDetector", "onHove");
                th.printStackTrace();
                return true;
            }
        }

        @Override // com.amap.api.col.3nsl.aq.a
        public final boolean b(aq aqVar) {
            EAMapPlatformGestureInfo eAMapPlatformGestureInfo = this.b;
            eAMapPlatformGestureInfo.mGestureState = 1;
            eAMapPlatformGestureInfo.mGestureType = 6;
            eAMapPlatformGestureInfo.mLocation = new float[]{aqVar.c().getX(), aqVar.c().getY()};
            try {
                if (!aa.this.f2448a.getUiSettings().isTiltGesturesEnabled()) {
                    return true;
                }
                int engineIDWithGestureInfo = aa.this.f2448a.getEngineIDWithGestureInfo(this.b);
                if (aa.this.f2448a.isLockMapCameraDegree(engineIDWithGestureInfo)) {
                    return false;
                }
                IAMapDelegate iAMapDelegate = aa.this.f2448a;
                iAMapDelegate.addGestureMapMessage(engineIDWithGestureInfo, HoverGestureMapMessage.obtain(100, iAMapDelegate.getCameraDegree(engineIDWithGestureInfo)));
                return true;
            } catch (Throwable th) {
                nv.c(th, "GLMapGestrureDetector", "onHoveBegin");
                th.printStackTrace();
                return true;
            }
        }

        @Override // com.amap.api.col.3nsl.aq.a
        public final void c(aq aqVar) {
            EAMapPlatformGestureInfo eAMapPlatformGestureInfo = this.b;
            eAMapPlatformGestureInfo.mGestureState = 3;
            eAMapPlatformGestureInfo.mGestureType = 6;
            eAMapPlatformGestureInfo.mLocation = new float[]{aqVar.c().getX(), aqVar.c().getY()};
            try {
                if (aa.this.f2448a.getUiSettings().isTiltGesturesEnabled()) {
                    int engineIDWithGestureInfo = aa.this.f2448a.getEngineIDWithGestureInfo(this.b);
                    if (aa.this.f2448a.isLockMapCameraDegree(engineIDWithGestureInfo)) {
                        return;
                    }
                    if (aa.this.f2448a.getCameraDegree(engineIDWithGestureInfo) >= 0.0f && aa.this.m > 0) {
                        aa.this.f2448a.setGestureStatus(engineIDWithGestureInfo, 7);
                    }
                    aa.this.i = false;
                    IAMapDelegate iAMapDelegate = aa.this.f2448a;
                    iAMapDelegate.addGestureMapMessage(engineIDWithGestureInfo, HoverGestureMapMessage.obtain(102, iAMapDelegate.getCameraDegree(engineIDWithGestureInfo)));
                }
            } catch (Throwable th) {
                nv.c(th, "GLMapGestrureDetector", "onHoveEnd");
                th.printStackTrace();
            }
        }

        public /* synthetic */ b(aa aaVar, byte b) {
            this();
        }
    }

    public class c implements ar.a {
        private EAMapPlatformGestureInfo b;

        private c() {
            this.b = new EAMapPlatformGestureInfo();
        }

        @Override // com.amap.api.col.3nsl.ar.a
        public final boolean a(ar arVar) {
            if (aa.this.i) {
                return true;
            }
            try {
                if (aa.this.f2448a.getUiSettings().isScrollGesturesEnabled()) {
                    if (!aa.this.p) {
                        EAMapPlatformGestureInfo eAMapPlatformGestureInfo = this.b;
                        eAMapPlatformGestureInfo.mGestureState = 2;
                        eAMapPlatformGestureInfo.mGestureType = 3;
                        eAMapPlatformGestureInfo.mLocation = new float[]{arVar.c().getX(), arVar.c().getY()};
                        int engineIDWithGestureInfo = aa.this.f2448a.getEngineIDWithGestureInfo(this.b);
                        PointF d = arVar.d();
                        float f = aa.this.j == 0 ? 4.0f : 1.0f;
                        if (Math.abs(d.x) <= f && Math.abs(d.y) <= f) {
                            return false;
                        }
                        if (aa.this.j == 0) {
                            aa.this.f2448a.getGLMapEngine().clearAnimations(engineIDWithGestureInfo, false);
                        }
                        aa.this.f2448a.addGestureMapMessage(engineIDWithGestureInfo, MoveGestureMapMessage.obtain(101, d.x, d.y, arVar.c().getX(), arVar.c().getY()));
                        aa.l(aa.this);
                        return true;
                    }
                }
                return true;
            } catch (Throwable th) {
                nv.c(th, "GLMapGestrureDetector", "onMove");
                th.printStackTrace();
                return true;
            }
        }

        @Override // com.amap.api.col.3nsl.ar.a
        public final boolean b(ar arVar) {
            try {
                if (!aa.this.f2448a.getUiSettings().isScrollGesturesEnabled()) {
                    return true;
                }
                EAMapPlatformGestureInfo eAMapPlatformGestureInfo = this.b;
                eAMapPlatformGestureInfo.mGestureState = 1;
                eAMapPlatformGestureInfo.mGestureType = 3;
                eAMapPlatformGestureInfo.mLocation = new float[]{arVar.c().getX(), arVar.c().getY()};
                aa.this.f2448a.addGestureMapMessage(aa.this.f2448a.getEngineIDWithGestureInfo(this.b), MoveGestureMapMessage.obtain(100, 0.0f, 0.0f, arVar.c().getX(), arVar.c().getY()));
                return true;
            } catch (Throwable th) {
                nv.c(th, "GLMapGestrureDetector", "onMoveBegin");
                th.printStackTrace();
                return true;
            }
        }

        @Override // com.amap.api.col.3nsl.ar.a
        public final void c(ar arVar) {
            try {
                if (aa.this.f2448a.getUiSettings().isScrollGesturesEnabled()) {
                    EAMapPlatformGestureInfo eAMapPlatformGestureInfo = this.b;
                    eAMapPlatformGestureInfo.mGestureState = 3;
                    eAMapPlatformGestureInfo.mGestureType = 3;
                    eAMapPlatformGestureInfo.mLocation = new float[]{arVar.c().getX(), arVar.c().getY()};
                    int engineIDWithGestureInfo = aa.this.f2448a.getEngineIDWithGestureInfo(this.b);
                    if (aa.this.j > 0) {
                        aa.this.f2448a.setGestureStatus(engineIDWithGestureInfo, 5);
                    }
                    aa.this.f2448a.addGestureMapMessage(engineIDWithGestureInfo, MoveGestureMapMessage.obtain(102, 0.0f, 0.0f, arVar.c().getX(), arVar.c().getY()));
                }
            } catch (Throwable th) {
                nv.c(th, "GLMapGestrureDetector", "onMoveEnd");
                th.printStackTrace();
            }
        }

        public /* synthetic */ c(aa aaVar, byte b) {
            this();
        }
    }

    public class e extends au.b {

        /* renamed from: a, reason: collision with root package name */
        EAMapPlatformGestureInfo f2453a;

        private e() {
            this.f2453a = new EAMapPlatformGestureInfo();
        }

        @Override // com.amap.api.col.3nsl.au.b, com.amap.api.col.3nsl.au.a
        public final void a(au auVar) {
            try {
                if (aa.this.f2448a.getUiSettings().isZoomGesturesEnabled() && Math.abs(auVar.d()) <= 10.0f && Math.abs(auVar.e()) <= 10.0f && auVar.b() < 200) {
                    aa.n(aa.this);
                    EAMapPlatformGestureInfo eAMapPlatformGestureInfo = this.f2453a;
                    eAMapPlatformGestureInfo.mGestureState = 2;
                    eAMapPlatformGestureInfo.mGestureType = 2;
                    eAMapPlatformGestureInfo.mLocation = new float[]{auVar.c().getX(), auVar.c().getY()};
                    int engineIDWithGestureInfo = aa.this.f2448a.getEngineIDWithGestureInfo(this.f2453a);
                    aa.this.f2448a.setGestureStatus(engineIDWithGestureInfo, 4);
                    aa.this.f2448a.zoomOut(engineIDWithGestureInfo);
                }
            } catch (Throwable th) {
                nv.c(th, "GLMapGestrureDetector", "onZoomOut");
                th.printStackTrace();
            }
        }

        public /* synthetic */ e(aa aaVar, byte b) {
            this();
        }
    }

    public final int c() {
        return this.s;
    }

    public final void a(AMapGestureListener aMapGestureListener) {
        this.d = aMapGestureListener;
    }

    public final int b() {
        return this.r;
    }

    public final void a() {
        this.j = 0;
        this.l = 0;
        this.k = 0;
        this.m = 0;
        this.n = 0;
    }

    public class a implements GestureDetector.OnDoubleTapListener, GestureDetector.OnGestureListener {

        /* renamed from: a, reason: collision with root package name */
        float f2449a;
        long b;
        private int d;
        private EAMapPlatformGestureInfo e;

        private a() {
            this.d = 0;
            this.f2449a = 0.0f;
            this.e = new EAMapPlatformGestureInfo();
            this.b = 0L;
        }

        @Override // android.view.GestureDetector.OnDoubleTapListener
        public final boolean onDoubleTap(MotionEvent motionEvent) {
            aa.this.c.setIsLongpressEnabled(false);
            this.d = motionEvent.getPointerCount();
            AMapGestureListener aMapGestureListener = aa.this.d;
            if (aMapGestureListener != null) {
                aMapGestureListener.onDoubleTap(motionEvent.getX(), motionEvent.getY());
            }
            return false;
        }

        @Override // android.view.GestureDetector.OnDoubleTapListener
        public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
            if (this.d < motionEvent.getPointerCount()) {
                this.d = motionEvent.getPointerCount();
            }
            int action = motionEvent.getAction() & 255;
            if (this.d != 1) {
                return false;
            }
            try {
                if (!aa.this.f2448a.getUiSettings().isZoomGesturesEnabled()) {
                    aa.this.c.setIsLongpressEnabled(true);
                    return false;
                }
            } catch (Throwable th) {
                nv.c(th, "GLMapGestrureDetector", "onDoubleTapEvent");
                th.printStackTrace();
            }
            if (action == 0) {
                EAMapPlatformGestureInfo eAMapPlatformGestureInfo = this.e;
                eAMapPlatformGestureInfo.mGestureState = 1;
                eAMapPlatformGestureInfo.mGestureType = 9;
                eAMapPlatformGestureInfo.mLocation = new float[]{motionEvent.getX(), motionEvent.getY()};
                int engineIDWithGestureInfo = aa.this.f2448a.getEngineIDWithGestureInfo(this.e);
                this.f2449a = motionEvent.getY();
                aa.this.f2448a.addGestureMapMessage(engineIDWithGestureInfo, ScaleGestureMapMessage.obtain(100, 1.0f, 0, 0));
                this.b = SystemClock.uptimeMillis();
            } else if (action == 2) {
                aa.this.o = true;
                float y = this.f2449a - motionEvent.getY();
                if (Math.abs(y) >= 20.0f) {
                    EAMapPlatformGestureInfo eAMapPlatformGestureInfo2 = this.e;
                    eAMapPlatformGestureInfo2.mGestureState = 2;
                    eAMapPlatformGestureInfo2.mGestureType = 9;
                    eAMapPlatformGestureInfo2.mLocation = new float[]{motionEvent.getX(), motionEvent.getY()};
                    aa.this.f2448a.addGestureMapMessage(aa.this.f2448a.getEngineIDWithGestureInfo(this.e), ScaleGestureMapMessage.obtain(101, (y * 4.0f) / aa.this.f2448a.getMapHeight(), 0, 0));
                    this.f2449a = motionEvent.getY();
                }
            } else {
                EAMapPlatformGestureInfo eAMapPlatformGestureInfo3 = this.e;
                eAMapPlatformGestureInfo3.mGestureState = 3;
                eAMapPlatformGestureInfo3.mGestureType = 9;
                eAMapPlatformGestureInfo3.mLocation = new float[]{motionEvent.getX(), motionEvent.getY()};
                int engineIDWithGestureInfo2 = aa.this.f2448a.getEngineIDWithGestureInfo(this.e);
                aa.this.c.setIsLongpressEnabled(true);
                aa.this.f2448a.addGestureMapMessage(engineIDWithGestureInfo2, ScaleGestureMapMessage.obtain(102, 1.0f, 0, 0));
                if (action == 1) {
                    aa.this.f2448a.setGestureStatus(engineIDWithGestureInfo2, 3);
                    long uptimeMillis = SystemClock.uptimeMillis() - this.b;
                    if (!aa.this.o || uptimeMillis < 200) {
                        return aa.this.f2448a.onDoubleTap(engineIDWithGestureInfo2, motionEvent);
                    }
                    aa.this.o = false;
                } else {
                    aa.this.o = false;
                }
            }
            return true;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public final boolean onDown(MotionEvent motionEvent) {
            aa.this.o = false;
            return true;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            AMapGestureListener aMapGestureListener = aa.this.d;
            if (aMapGestureListener != null) {
                aMapGestureListener.onFling(f, f2);
            }
            try {
                if (aa.this.f2448a.getUiSettings().isScrollGesturesEnabled() && aa.this.m <= 0 && aa.this.k <= 0 && aa.this.l == 0 && !aa.this.q) {
                    EAMapPlatformGestureInfo eAMapPlatformGestureInfo = this.e;
                    eAMapPlatformGestureInfo.mGestureState = 3;
                    eAMapPlatformGestureInfo.mGestureType = 3;
                    eAMapPlatformGestureInfo.mLocation = new float[]{motionEvent2.getX(), motionEvent2.getY()};
                    int engineIDWithGestureInfo = aa.this.f2448a.getEngineIDWithGestureInfo(this.e);
                    aa.this.f2448a.onFling();
                    aa.this.f2448a.getGLMapEngine().startMapSlidAnim(engineIDWithGestureInfo, new Point((int) motionEvent2.getX(), (int) motionEvent2.getY()), f, f2);
                }
                return true;
            } catch (Throwable th) {
                nv.c(th, "GLMapGestrureDetector", "onFling");
                th.printStackTrace();
                return true;
            }
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public final void onLongPress(MotionEvent motionEvent) {
            if (aa.this.n == 1) {
                EAMapPlatformGestureInfo eAMapPlatformGestureInfo = this.e;
                eAMapPlatformGestureInfo.mGestureState = 3;
                eAMapPlatformGestureInfo.mGestureType = 7;
                eAMapPlatformGestureInfo.mLocation = new float[]{motionEvent.getX(), motionEvent.getY()};
                aa.this.f2448a.onLongPress(aa.this.f2448a.getEngineIDWithGestureInfo(this.e), motionEvent);
                AMapGestureListener aMapGestureListener = aa.this.d;
                if (aMapGestureListener != null) {
                    aMapGestureListener.onLongPress(motionEvent.getX(), motionEvent.getY());
                }
            }
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            AMapGestureListener aMapGestureListener = aa.this.d;
            if (aMapGestureListener == null) {
                return false;
            }
            aMapGestureListener.onScroll(f, f2);
            return false;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public final void onShowPress(MotionEvent motionEvent) {
            try {
                EAMapPlatformGestureInfo eAMapPlatformGestureInfo = this.e;
                eAMapPlatformGestureInfo.mGestureState = 3;
                eAMapPlatformGestureInfo.mGestureType = 7;
                eAMapPlatformGestureInfo.mLocation = new float[]{motionEvent.getX(), motionEvent.getY()};
                aa.this.f2448a.getGLMapEngine().clearAnimations(aa.this.f2448a.getEngineIDWithGestureInfo(this.e), false);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }

        @Override // android.view.GestureDetector.OnDoubleTapListener
        public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
            if (aa.this.n != 1) {
                return false;
            }
            EAMapPlatformGestureInfo eAMapPlatformGestureInfo = this.e;
            eAMapPlatformGestureInfo.mGestureState = 3;
            eAMapPlatformGestureInfo.mGestureType = 8;
            eAMapPlatformGestureInfo.mLocation = new float[]{motionEvent.getX(), motionEvent.getY()};
            int engineIDWithGestureInfo = aa.this.f2448a.getEngineIDWithGestureInfo(this.e);
            AMapGestureListener aMapGestureListener = aa.this.d;
            if (aMapGestureListener != null) {
                try {
                    aMapGestureListener.onSingleTap(motionEvent.getX(), motionEvent.getY());
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
            return aa.this.f2448a.onSingleTapConfirmed(engineIDWithGestureInfo, motionEvent);
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public final boolean onSingleTapUp(MotionEvent motionEvent) {
            return false;
        }

        public /* synthetic */ a(aa aaVar, byte b) {
            this();
        }
    }

    public final void a(int i, int i2) {
        this.r = i;
        this.s = i2;
        at atVar = this.e;
        if (atVar != null) {
            atVar.a(i, i2);
        }
        ar arVar = this.f;
        if (arVar != null) {
            arVar.a(i, i2);
        }
        aq aqVar = this.g;
        if (aqVar != null) {
            aqVar.a(i, i2);
        }
        au auVar = this.h;
        if (auVar != null) {
            auVar.a(i, i2);
        }
    }

    public class d extends at.a {
        private boolean b;
        private boolean c;
        private boolean d;
        private Point e;
        private float[] f;
        private float g;
        private float[] h;
        private float i;
        private EAMapPlatformGestureInfo j;

        private d() {
            this.b = false;
            this.c = false;
            this.d = false;
            this.e = new Point();
            this.f = new float[10];
            this.g = 0.0f;
            this.h = new float[10];
            this.i = 0.0f;
            this.j = new EAMapPlatformGestureInfo();
        }

        @Override // com.amap.api.col.3nsl.at.a
        public final boolean a(at atVar) {
            float j;
            EAMapPlatformGestureInfo eAMapPlatformGestureInfo = this.j;
            eAMapPlatformGestureInfo.mGestureState = 2;
            eAMapPlatformGestureInfo.mGestureType = 4;
            boolean z = false;
            boolean z2 = true;
            eAMapPlatformGestureInfo.mLocation = new float[]{atVar.a().getX(), atVar.a().getY()};
            int engineIDWithGestureInfo = aa.this.f2448a.getEngineIDWithGestureInfo(this.j);
            float h = atVar.h();
            float i = atVar.i();
            int b = (int) atVar.b();
            int c = (int) atVar.c();
            float abs = Math.abs(b - this.e.x);
            float abs2 = Math.abs(c - this.e.y);
            Point point = this.e;
            point.x = b;
            point.y = c;
            float log = (float) Math.log(h);
            if (aa.this.k <= 0 && Math.abs(log) > 0.2f) {
                this.d = true;
            }
            try {
                if (aa.this.f2448a.getUiSettings().isZoomGesturesEnabled()) {
                    if (!this.b && 0.06f < Math.abs(log)) {
                        this.b = true;
                    }
                    if (this.b) {
                        if (0.01f < Math.abs(log)) {
                            if (abs > 2.0f || abs2 > 2.0f) {
                                try {
                                    if (Math.abs(log) < 0.02f) {
                                        z = true;
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    z = true;
                                    nv.c(th, "GLMapGestrureDetector", "onScaleRotate");
                                    th.printStackTrace();
                                    if (aa.this.f2448a.getUiSettings().isRotateGesturesEnabled()) {
                                        j = atVar.j();
                                        if (!this.c) {
                                            this.c = true;
                                        }
                                        if (this.c) {
                                            float f = j / i;
                                            this.i = f;
                                            this.h[aa.this.l % 10] = Math.abs(f);
                                            aa.h(aa.this);
                                            aa.this.f2448a.addGestureMapMessage(engineIDWithGestureInfo, RotateGestureMapMessage.obtain(101, j, b, c));
                                            try {
                                                aa.this.f2448a.setGestureStatus(engineIDWithGestureInfo, 6);
                                                return true;
                                            } catch (Throwable th2) {
                                                th = th2;
                                                nv.c(th, "GLMapGestrureDetector", "onScaleRotate");
                                                th.printStackTrace();
                                                return z2;
                                            }
                                        }
                                    }
                                    return z;
                                }
                            }
                            if (i > 0.0f) {
                                float f2 = log / i;
                                this.g = f2;
                                this.f[aa.this.k % 10] = Math.abs(f2);
                                aa.g(aa.this);
                                aa.this.f2448a.addGestureMapMessage(engineIDWithGestureInfo, ScaleGestureMapMessage.obtain(101, log, b, c));
                                if (log > 0.0f) {
                                    aa.this.f2448a.setGestureStatus(engineIDWithGestureInfo, 1);
                                } else {
                                    aa.this.f2448a.setGestureStatus(engineIDWithGestureInfo, 2);
                                }
                            }
                            z = true;
                        }
                    }
                }
            } catch (Throwable th3) {
                th = th3;
            }
            try {
                if (aa.this.f2448a.getUiSettings().isRotateGesturesEnabled() && !aa.this.f2448a.isLockMapAngle(engineIDWithGestureInfo) && !this.d) {
                    j = atVar.j();
                    if (!this.c && Math.abs(j) >= 4.0f) {
                        this.c = true;
                    }
                    if (this.c && 1.0f < Math.abs(j) && ((abs <= 4.0f && abs2 <= 4.0f) || Math.abs(j) >= 2.0f)) {
                        float f3 = j / i;
                        this.i = f3;
                        this.h[aa.this.l % 10] = Math.abs(f3);
                        aa.h(aa.this);
                        aa.this.f2448a.addGestureMapMessage(engineIDWithGestureInfo, RotateGestureMapMessage.obtain(101, j, b, c));
                        aa.this.f2448a.setGestureStatus(engineIDWithGestureInfo, 6);
                        return true;
                    }
                }
                return z;
            } catch (Throwable th4) {
                th = th4;
                z2 = z;
            }
        }

        @Override // com.amap.api.col.3nsl.at.a
        public final boolean b(at atVar) {
            EAMapPlatformGestureInfo eAMapPlatformGestureInfo = this.j;
            eAMapPlatformGestureInfo.mGestureState = 1;
            eAMapPlatformGestureInfo.mGestureType = 4;
            eAMapPlatformGestureInfo.mLocation = new float[]{atVar.a().getX(), atVar.a().getY()};
            int engineIDWithGestureInfo = aa.this.f2448a.getEngineIDWithGestureInfo(this.j);
            int b = (int) atVar.b();
            int c = (int) atVar.c();
            this.d = false;
            Point point = this.e;
            point.x = b;
            point.y = c;
            this.b = false;
            this.c = false;
            aa.this.f2448a.addGestureMapMessage(engineIDWithGestureInfo, ScaleGestureMapMessage.obtain(100, 1.0f, b, c));
            try {
                if (aa.this.f2448a.getUiSettings().isRotateGesturesEnabled() && !aa.this.f2448a.isLockMapAngle(engineIDWithGestureInfo)) {
                    IAMapDelegate iAMapDelegate = aa.this.f2448a;
                    iAMapDelegate.addGestureMapMessage(engineIDWithGestureInfo, RotateGestureMapMessage.obtain(100, iAMapDelegate.getMapAngle(engineIDWithGestureInfo), b, c));
                }
            } catch (Throwable th) {
                nv.c(th, "GLMapGestrureDetector", "onScaleRotateBegin");
                th.printStackTrace();
            }
            return true;
        }

        @Override // com.amap.api.col.3nsl.at.a
        public final void c(at atVar) {
            float f;
            float f2;
            float f3;
            EAMapPlatformGestureInfo eAMapPlatformGestureInfo = this.j;
            eAMapPlatformGestureInfo.mGestureState = 3;
            eAMapPlatformGestureInfo.mGestureType = 4;
            eAMapPlatformGestureInfo.mLocation = new float[]{atVar.a().getX(), atVar.a().getY()};
            int engineIDWithGestureInfo = aa.this.f2448a.getEngineIDWithGestureInfo(this.j);
            this.d = false;
            aa.this.f2448a.addGestureMapMessage(engineIDWithGestureInfo, ScaleGestureMapMessage.obtain(102, 1.0f, 0, 0));
            if (aa.this.k > 0) {
                int i = aa.this.k > 10 ? 10 : aa.this.k;
                float f4 = 0.0f;
                for (int i2 = 0; i2 < 10; i2++) {
                    float[] fArr = this.f;
                    f4 += fArr[i2];
                    fArr[i2] = 0.0f;
                }
                float f5 = f4 / i;
                if (0.004f <= f5) {
                    float f6 = f5 * 300.0f;
                    if (f6 >= 1.5f) {
                        f6 = 1.5f;
                    }
                    if (this.g < 0.0f) {
                        f6 = -f6;
                    }
                    f3 = aa.this.f2448a.getPreciseLevel(engineIDWithGestureInfo) + f6;
                } else {
                    f3 = -9999.0f;
                }
                this.g = 0.0f;
                f = f3;
            } else {
                f = -9999.0f;
            }
            if (aa.this.f2448a.isLockMapAngle(engineIDWithGestureInfo)) {
                f2 = -9999.0f;
            } else {
                try {
                    if (aa.this.f2448a.getUiSettings().isRotateGesturesEnabled()) {
                        IAMapDelegate iAMapDelegate = aa.this.f2448a;
                        iAMapDelegate.addGestureMapMessage(engineIDWithGestureInfo, RotateGestureMapMessage.obtain(102, iAMapDelegate.getMapAngle(engineIDWithGestureInfo), 0, 0));
                    }
                } catch (Throwable th) {
                    nv.c(th, "GLMapGestrureDetector", "onScaleRotateEnd");
                    th.printStackTrace();
                }
                if (aa.this.l > 0) {
                    aa.this.f2448a.setGestureStatus(engineIDWithGestureInfo, 6);
                    int i3 = aa.this.l > 10 ? 10 : aa.this.l;
                    float f7 = 0.0f;
                    for (int i4 = 0; i4 < 10; i4++) {
                        float[] fArr2 = this.h;
                        f7 += fArr2[i4];
                        fArr2[i4] = 0.0f;
                    }
                    float f8 = f7 / i3;
                    if (0.1f <= f8) {
                        float f9 = f8 * 200.0f;
                        int mapAngle = ((int) aa.this.f2448a.getMapAngle(engineIDWithGestureInfo)) % 360;
                        if (f9 >= 60.0f) {
                            f9 = 60.0f;
                        }
                        if (this.i < 0.0f) {
                            f9 = -f9;
                        }
                        f2 = ((int) (mapAngle + f9)) % 360;
                        this.g = 0.0f;
                    }
                }
                f2 = -9999.0f;
                this.g = 0.0f;
            }
            if (f == -9999.0f && f2 == -9999.0f) {
                return;
            }
            aa.this.f2448a.getGLMapEngine().startPivotZoomRotateAnim(engineIDWithGestureInfo, this.e, f, (int) f2, 500);
        }

        public /* synthetic */ d(aa aaVar, byte b) {
            this();
        }
    }

    public final boolean a(MotionEvent motionEvent) {
        if (this.n < motionEvent.getPointerCount()) {
            this.n = motionEvent.getPointerCount();
        }
        if ((motionEvent.getAction() & 255) == 0) {
            this.p = false;
            this.q = false;
        }
        if (motionEvent.getAction() == 6 && motionEvent.getPointerCount() > 0) {
            this.p = true;
        }
        if (this.o && this.n >= 2) {
            this.o = false;
        }
        try {
            int[] iArr = {0, 0};
            IAMapDelegate iAMapDelegate = this.f2448a;
            if (iAMapDelegate != null && iAMapDelegate.getGLMapView() != null) {
                this.f2448a.getGLMapView().getLocationOnScreen(iArr);
            }
            if (this.d != null) {
                if (motionEvent.getAction() == 0) {
                    this.d.onDown(motionEvent.getX(), motionEvent.getY());
                } else if (motionEvent.getAction() == 1) {
                    this.d.onUp(motionEvent.getX(), motionEvent.getY());
                }
            }
            this.c.onTouchEvent(motionEvent);
            this.g.b(motionEvent, iArr[0], iArr[1]);
            if (!this.i || this.m <= 0) {
                this.h.b(motionEvent, iArr[0], iArr[1]);
                if (!this.o) {
                    this.e.a(motionEvent);
                    this.f.b(motionEvent, iArr[0], iArr[1]);
                }
            }
            return true;
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }
}
