package com.byazt.vu;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.DrawFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.byazt.ahw.lg;
import com.byazt.hd.ax;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

@com.byazt.od.st(st = {0, 1, 208, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class l<Decoder extends lg<?, ?>> extends Drawable implements ix, lg.st {
    public static final String st = "l";
    public final Handler dm;
    public final Matrix eb;
    public final Paint ix;
    public final DrawFilter k;
    public final Decoder l;
    public final Runnable lg;
    public boolean m;
    public Bitmap mi;
    public final Set<Object> re;
    public boolean sl;
    public final Set<WeakReference<Drawable.Callback>> v;

    public l(com.byazt.bos.ix ixVar) {
        Paint paint = new Paint();
        this.ix = paint;
        this.k = new PaintFlagsDrawFilter(0, 3);
        this.eb = new Matrix();
        this.re = new HashSet();
        this.dm = new Handler(Looper.getMainLooper()) { // from class: com.byazt.vu.l.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                int i = message.what;
                if (i == 1) {
                    Iterator it = new ArrayList(l.this.re).iterator();
                    while (it.hasNext()) {
                        it.next();
                    }
                } else {
                    if (i != 2) {
                        return;
                    }
                    Iterator it2 = new ArrayList(l.this.re).iterator();
                    while (it2.hasNext()) {
                        it2.next();
                    }
                }
            }
        };
        this.lg = new Runnable() { // from class: com.byazt.vu.l.2
            @Override // java.lang.Runnable
            public void run() {
                l.this.invalidateSelf();
            }
        };
        this.m = true;
        this.v = new HashSet();
        this.sl = false;
        paint.setAntiAlias(true);
        this.l = ix(ixVar, this);
    }

    private void eb() {
        ArrayList arrayList = new ArrayList();
        Drawable.Callback callback = getCallback();
        boolean z = false;
        for (WeakReference weakReference : new HashSet(this.v)) {
            Drawable.Callback callback2 = (Drawable.Callback) weakReference.get();
            if (callback2 == null) {
                arrayList.add(weakReference);
            } else if (callback2 == callback) {
                z = true;
            } else {
                callback2.invalidateDrawable(this);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            this.v.remove((WeakReference) it.next());
        }
        if (z) {
            return;
        }
        this.v.add(new WeakReference<>(callback));
    }

    private void k() {
        this.l.ix(this);
        if (this.m) {
            this.l.lg();
        } else {
            this.l.eb();
        }
    }

    private void l() {
        this.l.st(this);
        if (this.m) {
            this.l.dm();
        } else {
            if (this.l.m()) {
                return;
            }
            this.l.dm();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Bitmap bitmap = this.mi;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        canvas.setDrawFilter(this.k);
        canvas.drawBitmap(this.mi, this.eb, this.ix);
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.Callback getCallback() {
        return super.getCallback();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        if (this.sl) {
            return -1;
        }
        try {
            return this.l.re().height();
        } catch (Exception unused) {
            return 0;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        if (this.sl) {
            return -1;
        }
        try {
            return this.l.re().width();
        } catch (Exception unused) {
            return 0;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        super.invalidateSelf();
        Iterator it = new HashSet(this.v).iterator();
        while (it.hasNext()) {
            Drawable.Callback callback = (Drawable.Callback) ((WeakReference) it.next()).get();
            if (callback != null && callback != getCallback()) {
                callback.invalidateDrawable(this);
            }
        }
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.l.m();
    }

    public abstract Decoder ix(com.byazt.bos.ix ixVar, lg.st stVar);

    @Override // com.byazt.ahw.lg.st
    public void ix(ByteBuffer byteBuffer) {
        if (isRunning()) {
            Bitmap bitmap = this.mi;
            if (bitmap == null || bitmap.isRecycled()) {
                this.mi = Bitmap.createBitmap(this.l.re().width() / this.l.sl(), this.l.re().height() / this.l.sl(), Bitmap.Config.ARGB_4444);
            }
            byteBuffer.rewind();
            if (byteBuffer.remaining() < this.mi.getByteCount()) {
                ax.k(st, "onRender:Buffer not large enough for pixels");
            } else {
                this.mi.copyPixelsFromBuffer(byteBuffer);
                this.dm.post(this.lg);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.ix.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setBounds(int i, int i2, int i3, int i4) {
        super.setBounds(i, i2, i3, i4);
        boolean ix = this.l.ix(getBounds().width(), getBounds().height());
        this.eb.setScale(((getBounds().width() * 1.0f) * this.l.sl()) / this.l.re().width(), ((getBounds().height() * 1.0f) * this.l.sl()) / this.l.re().height());
        if (ix) {
            this.mi = Bitmap.createBitmap(this.l.re().width() / this.l.sl(), this.l.re().height() / this.l.sl(), Bitmap.Config.ARGB_4444);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.ix.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        eb();
        if (this.m) {
            if (z) {
                if (!isRunning()) {
                    l();
                }
            } else if (isRunning()) {
                k();
            }
        }
        return super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        if (this.l.m()) {
            this.l.lg();
        }
        this.l.v();
        l();
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        k();
    }

    @Override // com.byazt.ahw.lg.st
    public void st() {
        Message.obtain(this.dm, 1).sendToTarget();
    }

    @Override // com.byazt.ahw.lg.st
    public void ix() {
        Message.obtain(this.dm, 2).sendToTarget();
    }
}
