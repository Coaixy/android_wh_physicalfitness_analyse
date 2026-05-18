package com.huawei.hms.ads;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import android.view.Gravity;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Queue;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class dy extends Drawable implements Animatable, Drawable.Callback {
    private static final int B = 2;
    private static final int C = 119;
    private static final String Code = "GifDrawable";
    private static final int D = 2;
    private static final int F = 5;
    private static final int I = 640;
    private static final int L = 4;
    private static final String S = "render_frame";
    private static final int V = 0;
    private static final int Z = 960;
    private Paint f;
    private String i;
    private int l;
    private int m;
    private dx o;
    private Context p;
    private dz r;
    private boolean s;
    private com.huawei.openalliance.ad.utils.w t;
    private ea v;
    private a w;

    /* renamed from: a, reason: collision with root package name */
    private final String f5339a = S + hashCode();
    private Canvas b = new Canvas();
    private Rect c = new Rect();
    private Rect d = new Rect();
    private Rect e = new Rect();
    private boolean g = false;
    private int h = 0;
    private Queue<dz> j = new ConcurrentLinkedQueue();
    private Queue<Bitmap> k = new ConcurrentLinkedQueue();
    private boolean n = false;
    private long q = 0;
    private final WeakHashMap<Drawable.Callback, Void> u = new WeakHashMap<>();

    public interface a {
        void Code(Bitmap bitmap);
    }

    public dy(Context context, String str) {
        this.p = context.getApplicationContext();
        this.i = str;
        com.huawei.openalliance.ad.utils.w wVar = new com.huawei.openalliance.ad.utils.w("gif-thread");
        this.t = wVar;
        wVar.Code();
        setCallback(this);
    }

    private InputStream B(String str) {
        String e;
        StringBuilder sb;
        try {
            return this.p.getResources().openRawResource(Integer.parseInt(str.substring(com.huawei.openalliance.ad.constant.cf.RES.toString().length())));
        } catch (Resources.NotFoundException e2) {
            e = e2;
            e = e();
            sb = new StringBuilder();
            sb.append("loadFile ");
            sb.append(e.getClass().getSimpleName());
            fh.I(e, sb.toString());
            return null;
        } catch (NumberFormatException e3) {
            e = e3;
            e = e();
            sb = new StringBuilder();
            sb.append("loadFile ");
            sb.append(e.getClass().getSimpleName());
            fh.I(e, sb.toString());
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x003e, code lost:
    
        if (r8 > 640) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0046, code lost:
    
        r1 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0047, code lost:
    
        r2 = (int) (((r1 * r0) * 1.0f) / r8);
        com.huawei.hms.ads.fh.V(e(), "reduce image size to w: %d, h: %d src w: %d, h: %d", java.lang.Integer.valueOf(r1), java.lang.Integer.valueOf(r2), java.lang.Integer.valueOf(r8), java.lang.Integer.valueOf(r0));
        r0 = android.graphics.Bitmap.createBitmap(r1, r2, android.graphics.Bitmap.Config.RGB_565);
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0043, code lost:
    
        if (r8 > com.huawei.hms.ads.dy.Z) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.graphics.Bitmap Code(android.graphics.Bitmap r7, boolean r8) {
        /*
            r6 = this;
            boolean r0 = com.huawei.hms.ads.fh.Code()
            if (r0 == 0) goto L1d
            java.lang.String r0 = r6.e()
            java.util.Queue<android.graphics.Bitmap> r1 = r6.k
            int r1 = r1.size()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            java.lang.String r2 = "image pool size: %d"
            com.huawei.hms.ads.fh.Code(r0, r2, r1)
        L1d:
            java.util.Queue<android.graphics.Bitmap> r0 = r6.k
            java.lang.Object r0 = r0.poll()
            android.graphics.Bitmap r0 = (android.graphics.Bitmap) r0
            if (r0 != 0) goto L7e
            java.lang.String r0 = r6.e()
            java.lang.String r1 = "cache bitmap null"
            com.huawei.hms.ads.fh.V(r0, r1)
            if (r8 == 0) goto L74
            int r8 = r7.getWidth()
            int r0 = r7.getHeight()
            if (r8 >= r0) goto L41
            r1 = 640(0x280, float:8.97E-43)
            if (r8 <= r1) goto L46
            goto L47
        L41:
            r1 = 960(0x3c0, float:1.345E-42)
            if (r8 <= r1) goto L46
            goto L47
        L46:
            r1 = r8
        L47:
            int r2 = r1 * r0
            float r2 = (float) r2
            r3 = 1065353216(0x3f800000, float:1.0)
            float r2 = r2 * r3
            float r3 = (float) r8
            float r2 = r2 / r3
            int r2 = (int) r2
            java.lang.String r3 = r6.e()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r1)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r2)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object[] r8 = new java.lang.Object[]{r4, r5, r8, r0}
            java.lang.String r0 = "reduce image size to w: %d, h: %d src w: %d, h: %d"
            com.huawei.hms.ads.fh.V(r3, r0, r8)
            android.graphics.Bitmap$Config r8 = android.graphics.Bitmap.Config.RGB_565
            android.graphics.Bitmap r0 = android.graphics.Bitmap.createBitmap(r1, r2, r8)
            goto L7e
        L74:
            android.graphics.Bitmap$Config r8 = r7.getConfig()
            r0 = 1
            android.graphics.Bitmap r7 = r7.copy(r8, r0)
            return r7
        L7e:
            r6.Code(r7, r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.ads.dy.Code(android.graphics.Bitmap, boolean):android.graphics.Bitmap");
    }

    public static /* synthetic */ int D(dy dyVar) {
        int i = dyVar.l;
        dyVar.l = i + 1;
        return i;
    }

    private Paint Z() {
        if (this.f == null) {
            this.f = new Paint(2);
        }
        return this.f;
    }

    private void b() {
        com.huawei.openalliance.ad.utils.bj.Code(new Runnable() { // from class: com.huawei.hms.ads.dy.6
            @Override // java.lang.Runnable
            public void run() {
                if (dy.this.v != null) {
                    dy.this.v.Code();
                }
            }
        });
    }

    private void c() {
        this.k.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        fh.V(e(), "on play end");
        c();
        com.huawei.openalliance.ad.utils.bj.Code(new Runnable() { // from class: com.huawei.hms.ads.dy.8
            @Override // java.lang.Runnable
            public void run() {
                if (dy.this.v != null) {
                    dy.this.v.I();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String e() {
        return "GifDrawable_" + hashCode();
    }

    public int I() {
        int size = (this.k.size() + this.j.size()) * getIntrinsicWidth() * getIntrinsicHeight() * 4;
        if (size > 0) {
            return size;
        }
        return 1;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        dz dzVar = this.r;
        if (dzVar == null || dzVar.V == null) {
            return;
        }
        if (fh.Code()) {
            fh.Code(e(), "draw frame: %d", Integer.valueOf(this.r.Code));
        }
        if (this.s) {
            Gravity.apply(119, getIntrinsicWidth(), getIntrinsicHeight(), getBounds(), this.c);
            this.s = false;
        }
        canvas.drawBitmap(this.r.V, (Rect) null, this.c, Z());
    }

    public void finalize() {
        super.finalize();
        this.t.V();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        dz dzVar = this.r;
        return dzVar != null ? dzVar.V.getHeight() : super.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        dz dzVar = this.r;
        return dzVar != null ? dzVar.V.getWidth() : super.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        for (Drawable.Callback callback : this.u.keySet()) {
            if (callback != null) {
                callback.invalidateDrawable(drawable);
            }
        }
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.g;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.s = true;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        for (Drawable.Callback callback : this.u.keySet()) {
            if (callback != null) {
                callback.scheduleDrawable(drawable, runnable, j);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        Z().setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        Z().setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        fh.V(e(), "setVisible " + z);
        if (!z) {
            stop();
        } else if (!this.g) {
            start();
        }
        return super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        fh.V(e(), "start");
        this.g = true;
        Code();
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        fh.V(e(), "stop");
        this.g = false;
        V();
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        for (Drawable.Callback callback : this.u.keySet()) {
            if (callback != null) {
                callback.unscheduleDrawable(drawable, runnable);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void B() {
        fh.V(e(), "replay " + com.huawei.openalliance.ad.utils.bl.Code(this.i));
        Code(this.i);
    }

    private InputStream C(String str) {
        try {
            return this.p.getAssets().open(str.substring(com.huawei.openalliance.ad.constant.cf.ASSET.toString().length()));
        } catch (IOException e) {
            fh.I(e(), "loadFile " + e.getClass().getSimpleName());
            return null;
        }
    }

    private void D() {
        com.huawei.openalliance.ad.utils.bj.Code(new Runnable() { // from class: com.huawei.hms.ads.dy.3
            @Override // java.lang.Runnable
            public void run() {
                if (dy.this.v != null) {
                    dy.this.v.V();
                }
                dy.this.V();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized boolean F() {
        return this.n;
    }

    private InputStream I(String str) {
        try {
            return this.p.getContentResolver().openInputStream(Uri.parse(str));
        } catch (FileNotFoundException e) {
            fh.I(e(), "oPIs " + e.getClass().getSimpleName());
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void L() {
        final dx dxVar;
        if (F() || (dxVar = this.o) == null || dxVar.I()) {
            return;
        }
        this.t.Code(new Runnable() { // from class: com.huawei.hms.ads.dy.4
            @Override // java.lang.Runnable
            public void run() {
                fh.V(dy.this.e(), "fetch next");
                long currentTimeMillis = System.currentTimeMillis();
                dz Code2 = dxVar.Code();
                long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
                fh.Code(dy.this.e(), "frame fetch - decoding duration: %d gif: %s", Long.valueOf(currentTimeMillis2), Code2);
                dy dyVar = dy.this;
                if (Code2 == null) {
                    dz dzVar = (dz) dyVar.j.poll();
                    if (dzVar != null) {
                        dy.this.Code(dzVar);
                        return;
                    }
                    long currentTimeMillis3 = System.currentTimeMillis() - dy.this.q;
                    if (currentTimeMillis3 < dy.this.m) {
                        try {
                            Thread.sleep(dy.this.m - currentTimeMillis3);
                        } catch (InterruptedException unused) {
                            fh.Code(dy.this.e(), "InterruptedException");
                        }
                    }
                    dy.this.a();
                    return;
                }
                boolean Code3 = dyVar.Code(Code2, currentTimeMillis2);
                fh.Code(dy.this.e(), "need reduce size: %s", Boolean.valueOf(Code3));
                dz Code4 = Code2.Code();
                Code4.V = dy.this.Code(Code2.V, Code3);
                if (!dy.this.j.offer(Code4)) {
                    fh.I(dy.this.e(), "fail to add frame to cache");
                }
                int i = Code4.I;
                if (currentTimeMillis2 <= i) {
                    fh.V(dy.this.e(), "send to render directly");
                } else {
                    int i2 = (int) ((currentTimeMillis2 * 1.0d) / i);
                    if (i2 > 5) {
                        i2 = 5;
                    }
                    fh.Code(dy.this.e(), "preferred cached frame num: %d", Integer.valueOf(i2));
                    if (dy.this.j.size() < i2) {
                        dy.this.L();
                        return;
                    }
                }
                dy dyVar2 = dy.this;
                dyVar2.Code((dz) dyVar2.j.poll());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void S() {
        dx dxVar = this.o;
        if (dxVar != null) {
            dxVar.V();
            this.o = null;
        }
    }

    private InputStream Z(String str) {
        try {
            return new FileInputStream(new File(str));
        } catch (FileNotFoundException e) {
            fh.I(e(), "loadFile " + e.getClass().getSimpleName());
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        com.huawei.openalliance.ad.utils.bj.Code(new Runnable() { // from class: com.huawei.hms.ads.dy.5
            @Override // java.lang.Runnable
            public void run() {
                dy.D(dy.this);
                if (dy.this.h == 0 || dy.this.l < dy.this.h) {
                    dy.this.B();
                } else {
                    dy.this.V();
                    dy.this.d();
                }
            }
        });
    }

    private void C() {
        Code(false);
        this.l = 0;
        this.j.clear();
    }

    public void Code() {
        if (TextUtils.isEmpty(this.i)) {
            return;
        }
        fh.V(e(), "play " + com.huawei.openalliance.ad.utils.bl.Code(this.i));
        V();
        C();
        Code(this.i);
    }

    public void V() {
        fh.V(e(), "stop play " + com.huawei.openalliance.ad.utils.bl.Code(this.i));
        com.huawei.openalliance.ad.utils.bj.Code(this.f5339a);
        Code(true);
        this.j.clear();
        this.t.Code(new Runnable() { // from class: com.huawei.hms.ads.dy.1
            @Override // java.lang.Runnable
            public void run() {
                dy.this.S();
            }
        });
    }

    private void I(dz dzVar) {
        if (dzVar == null || this.k.size() >= 2) {
            fh.V(e(), "drop frame");
        } else {
            if (this.k.contains(dzVar.V) || this.k.offer(dzVar.V)) {
                return;
            }
            fh.I(e(), "fail to release frame to pool");
        }
    }

    private void V(dz dzVar) {
        a aVar;
        I(this.r);
        this.r = dzVar;
        if (dzVar != null && (aVar = this.w) != null) {
            aVar.Code(dzVar.V);
        }
        this.m = dzVar.I;
        com.huawei.openalliance.ad.utils.bj.Code(new Runnable() { // from class: com.huawei.hms.ads.dy.7
            @Override // java.lang.Runnable
            public void run() {
                if (dy.this.F()) {
                    dy.this.r = null;
                } else {
                    dy.this.invalidateSelf();
                    dy.this.L();
                }
            }
        }, this.f5339a, 0L);
        this.q = System.currentTimeMillis();
    }

    public void Code(int i) {
        this.h = i;
    }

    private void Code(Bitmap bitmap, Bitmap bitmap2) {
        if (bitmap2 != null) {
            this.b.setBitmap(bitmap2);
            this.b.drawColor(0, PorterDuff.Mode.CLEAR);
            this.d.set(0, 0, bitmap.getWidth(), bitmap.getHeight());
            this.e.set(0, 0, bitmap2.getWidth(), bitmap2.getHeight());
            this.b.drawBitmap(bitmap, this.d, this.e, (Paint) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void V(String str) {
        S();
        if (TextUtils.isEmpty(str)) {
            return;
        }
        InputStream C2 = str.startsWith(com.huawei.openalliance.ad.constant.cf.ASSET.toString()) ? C(str) : str.startsWith(com.huawei.openalliance.ad.constant.cf.RES.toString()) ? B(str) : str.startsWith(com.huawei.openalliance.ad.constant.cf.CONTENT.toString()) ? I(str) : Z(str);
        if (C2 != null) {
            try {
                this.o = new dx(C2, 100);
                L();
            } catch (Exception unused) {
                fh.I(e(), "exception in creating gif decoder");
                D();
            }
        }
    }

    public void Code(Drawable.Callback callback) {
        this.u.put(callback, null);
        setCallback(this);
    }

    public void Code(a aVar) {
        this.w = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Code(dz dzVar) {
        if (dzVar == null) {
            fh.V(e(), "invalid frame.");
            return;
        }
        fh.V(e(), "onFrameDecoded index: %d isstop: %s", Integer.valueOf(dzVar.Code), Boolean.valueOf(F()));
        if (F()) {
            return;
        }
        long currentTimeMillis = System.currentTimeMillis() - this.q;
        if (fh.Code()) {
            fh.Code(e(), "onFrameDecoded decodeInterval: %d currentFrameDuration: %d", Long.valueOf(currentTimeMillis), Integer.valueOf(this.m));
        }
        if (dzVar.Code == 1) {
            b();
        } else {
            int i = this.m;
            if (currentTimeMillis < i) {
                try {
                    Thread.sleep(i - currentTimeMillis);
                } catch (InterruptedException unused) {
                    fh.Code(e(), "sleep InterruptedException");
                }
            }
        }
        V(dzVar);
    }

    public void Code(ea eaVar) {
        this.v = eaVar;
    }

    private void Code(final String str) {
        this.t.Code(new Runnable() { // from class: com.huawei.hms.ads.dy.2
            @Override // java.lang.Runnable
            public void run() {
                dy.this.V(str);
            }
        });
    }

    private synchronized void Code(boolean z) {
        this.n = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean Code(dz dzVar, long j) {
        int i;
        long width = dzVar.V.getWidth() * dzVar.V.getHeight() * (dzVar.V.getConfig() == Bitmap.Config.RGB_565 ? 2 : 4);
        int i2 = dzVar.I;
        if (j > i2) {
            i = (int) Math.ceil((j * 1.0d) / i2);
            if (i > 5) {
                i = 5;
            }
        } else {
            i = 1;
        }
        long max = width * Math.max(i, this.j.size());
        long V2 = com.huawei.openalliance.ad.utils.z.V();
        if (fh.Code()) {
            fh.Code(e(), "max frame mem: %d unused memory: %d", Long.valueOf(max), Long.valueOf(V2));
        }
        return max >= V2;
    }
}
