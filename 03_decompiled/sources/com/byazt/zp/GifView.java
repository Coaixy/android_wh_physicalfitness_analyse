package com.byazt.zp;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ImageDecoder;
import android.graphics.Movie;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.SystemClock;
import android.view.View;
import android.widget.ImageView;
import com.byazt.hd.ax;
import com.byazt.hd.i;
import com.byazt.hd.mi;
import com.byazt.id.lg;
import com.byazt.qh.eb;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import defpackage.oO00o00;
import defpackage.oO00o000;
import java.io.File;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED, 1198})
@SuppressLint({"AppCompatCustomView"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class GifView extends ImageView {
    public boolean ax;
    public float dm;
    public AnimatedImageDrawable eb;
    public boolean ek;
    public Movie ix;
    public int k;
    public long l;
    public float lg;
    public float m;
    public boolean mi;
    public boolean re;
    public int sl;
    public int st;
    public volatile boolean t;
    public int v;

    public interface st {
        void st(Drawable drawable);
    }

    public GifView(Context context) {
        super(context);
        this.re = Build.VERSION.SDK_INT >= 28;
        this.mi = false;
        this.ax = true;
        this.ek = true;
        st();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0046, code lost:
    
        if (r2 == null) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.graphics.ImageDecoder.Source ix(byte[] r6) {
        /*
            r5 = this;
            r0 = 0
            com.byazt.cb.st r1 = com.byazt.cb.st.st()     // Catch: java.lang.Throwable -> L16
            com.byazt.cb.l r1 = r1.l()     // Catch: java.lang.Throwable -> L16
            boolean r1 = r1.sl()     // Catch: java.lang.Throwable -> L16
            android.content.Context r2 = r5.getContext()     // Catch: java.lang.Throwable -> L16
            if (r1 == 0) goto L19
            java.lang.String r1 = "GIF_AD_CACHE/"
            goto L1b
        L16:
            r6 = move-exception
            r2 = r0
            goto L3f
        L19:
            java.lang.String r1 = "/GIF_CACHE/"
        L1b:
            java.lang.String r3 = "TT_GIF_FILE"
            java.io.File r1 = st(r2, r1, r3)     // Catch: java.lang.Throwable -> L16
            java.io.FileOutputStream r2 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L16
            r2.<init>(r1)     // Catch: java.lang.Throwable -> L16
            int r3 = r6.length     // Catch: java.lang.Throwable -> L39
            r4 = 0
            r2.write(r6, r4, r3)     // Catch: java.lang.Throwable -> L39
            int r6 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Throwable -> L39
            r3 = 28
            if (r6 < r3) goto L3b
            android.graphics.ImageDecoder$Source r6 = defpackage.lt1.OooO00o(r1)     // Catch: java.lang.Throwable -> L39
            r2.close()     // Catch: java.lang.Throwable -> L38
        L38:
            return r6
        L39:
            r6 = move-exception
            goto L3f
        L3b:
            r2.close()     // Catch: java.lang.Throwable -> L49
            goto L49
        L3f:
            java.lang.String r1 = "GifView"
            java.lang.String r3 = "GifView  getSourceByFile fail : "
            com.byazt.hd.ax.l(r1, r3, r6)     // Catch: java.lang.Throwable -> L4a
            if (r2 == 0) goto L49
            goto L3b
        L49:
            return r0
        L4a:
            r6 = move-exception
            if (r2 == 0) goto L50
            r2.close()     // Catch: java.lang.Throwable -> L50
        L50:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.zp.GifView.ix(byte[]):android.graphics.ImageDecoder$Source");
    }

    private void k() {
        if (this.ix == null) {
            return;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        if (this.l == 0) {
            this.l = uptimeMillis;
        }
        int duration = this.ix.duration();
        if (duration == 0) {
            duration = 1000;
        }
        if (this.ek || Math.abs(duration - this.k) >= 60) {
            this.k = (int) ((uptimeMillis - this.l) % duration);
        } else {
            this.k = duration;
            this.t = true;
        }
    }

    private void l() {
        if (this.ix == null || this.re || !this.ax) {
            return;
        }
        postInvalidateOnAnimation();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDrawable(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        setImageDrawable(drawable);
        if (Build.VERSION.SDK_INT >= 28 && oO00o000.OooO00o(drawable)) {
            AnimatedImageDrawable OooO00o = oO00o00.OooO00o(drawable);
            this.eb = OooO00o;
            if (!this.t) {
                OooO00o.start();
            }
            if (!this.ek) {
                OooO00o.setRepeatCount(0);
            }
        }
        l();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        if (this.ix == null || this.re) {
            super.onDraw(canvas);
            return;
        }
        try {
            if (this.t) {
                st(canvas);
                return;
            }
            k();
            st(canvas);
            l();
        } catch (Throwable th) {
            ax.l("GifView", "onDraw->Throwable->", th);
        }
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.ix != null && !this.re) {
            this.dm = (getWidth() - this.v) / 2.0f;
            this.lg = (getHeight() - this.sl) / 2.0f;
        }
        this.ax = getVisibility() == 0;
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i, int i2) {
        Movie movie;
        int size;
        int size2;
        super.onMeasure(i, i2);
        if (this.re || (movie = this.ix) == null) {
            return;
        }
        int width = movie.width();
        int height = this.ix.height();
        float max = 1.0f / Math.max((View.MeasureSpec.getMode(i) == 0 || width <= (size2 = View.MeasureSpec.getSize(i))) ? 1.0f : width / size2, (View.MeasureSpec.getMode(i2) == 0 || height <= (size = View.MeasureSpec.getSize(i2))) ? 1.0f : height / size);
        this.m = max;
        int i3 = (int) (width * max);
        this.v = i3;
        int i4 = (int) (height * max);
        this.sl = i4;
        setMeasuredDimension(i3, i4);
    }

    @Override // android.view.View
    @SuppressLint({"NewApi"})
    public void onScreenStateChanged(int i) {
        super.onScreenStateChanged(i);
        if (this.ix != null) {
            this.ax = i == 1;
            l();
        }
    }

    @Override // android.view.View
    @SuppressLint({"NewApi"})
    public void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        if (this.ix != null) {
            this.ax = i == 0;
            l();
        }
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        if (this.ix != null) {
            this.ax = i == 0;
            l();
        }
    }

    public void setRepeatConfig(boolean z) {
        AnimatedImageDrawable animatedImageDrawable;
        this.ek = z;
        if (z) {
            return;
        }
        try {
            if (Build.VERSION.SDK_INT < 28 || (animatedImageDrawable = this.eb) == null) {
                return;
            }
            animatedImageDrawable.setRepeatCount(0);
        } catch (Exception e) {
            ax.l("GifView", "setRepeatConfig error", e);
        }
    }

    public void st() {
        if (this.re) {
            return;
        }
        setLayerType(1, null);
    }

    public void st(int i, boolean z) {
        this.t = z;
        this.st = i;
        if (i == -1) {
            return;
        }
        if (!this.re) {
            this.ix = st(i);
        } else {
            st(i, new st() { // from class: com.byazt.zp.GifView.1
                @Override // com.byazt.zp.GifView.st
                public void st(final Drawable drawable) {
                    GifView.this.post(new Runnable() { // from class: com.byazt.zp.GifView.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            GifView.this.setDrawable(drawable);
                        }
                    });
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ImageDecoder.Source ix(int i) {
        ImageDecoder.Source createSource;
        if (Build.VERSION.SDK_INT < 28) {
            return null;
        }
        createSource = ImageDecoder.createSource(i.st(getContext()), i);
        return createSource;
    }

    public void st(byte[] bArr, boolean z) {
        this.t = z;
        if (bArr == null) {
            return;
        }
        if (!this.re) {
            this.ix = st(bArr);
        } else {
            st(bArr, new st() { // from class: com.byazt.zp.GifView.2
                @Override // com.byazt.zp.GifView.st
                public void st(final Drawable drawable) {
                    GifView.this.post(new Runnable() { // from class: com.byazt.zp.GifView.2.1
                        @Override // java.lang.Runnable
                        public void run() {
                            GifView.this.setDrawable(drawable);
                        }
                    });
                }
            });
        }
    }

    public void ix() {
        boolean isRunning;
        if (this.ix == null || !this.t) {
            return;
        }
        this.t = false;
        if (!this.re) {
            this.l = SystemClock.uptimeMillis() - this.k;
            invalidate();
            return;
        }
        AnimatedImageDrawable animatedImageDrawable = this.eb;
        if (animatedImageDrawable != null) {
            isRunning = animatedImageDrawable.isRunning();
            if (isRunning) {
                return;
            }
            this.eb.start();
        }
    }

    private Movie st(int i) {
        try {
            return Movie.decodeStream(i.st(getContext()).openRawResource(i));
        } catch (Throwable unused) {
            return null;
        }
    }

    private Movie st(byte[] bArr) {
        try {
            return Movie.decodeByteArray(bArr, 0, bArr.length);
        } catch (Throwable unused) {
            return null;
        }
    }

    private void st(final int i, final st stVar) {
        if (i == -1) {
            return;
        }
        eb.st(new lg("createGifApi28WithByteArrayBySafely") { // from class: com.byazt.zp.GifView.3
            @Override // java.lang.Runnable
            public void run() {
                st stVar2 = stVar;
                if (stVar2 != null) {
                    GifView gifView = GifView.this;
                    stVar2.st(gifView.st(gifView.ix(i)));
                }
            }
        }, 5);
    }

    private void st(final byte[] bArr, final st stVar) {
        if (bArr == null) {
            return;
        }
        eb.st(new lg("createGifApi28WithByteArrayBySafely") { // from class: com.byazt.zp.GifView.4
            @Override // java.lang.Runnable
            public void run() {
                st stVar2 = stVar;
                if (stVar2 != null) {
                    GifView gifView = GifView.this;
                    stVar2.st(gifView.st(gifView.ix(bArr)));
                }
            }
        }, 5);
    }

    public static File st(Context context, String str, String str2) {
        int v = com.byazt.cb.st.st().l().v();
        boolean sl = com.byazt.cb.st.st().l().sl();
        if (v == 1) {
            ax.k("splashLoadAd", "视频存储使用内部存储");
            return mi.ix(context, sl, str, str2);
        }
        ax.k("splashLoadAd", "视频存储使用外存储");
        return mi.st(context, sl, str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Drawable st(ImageDecoder.Source source) {
        Drawable decodeDrawable;
        try {
            if (Build.VERSION.SDK_INT < 28) {
                return null;
            }
            decodeDrawable = ImageDecoder.decodeDrawable(source);
            return decodeDrawable;
        } catch (Throwable unused) {
            return null;
        }
    }

    private void st(Canvas canvas) {
        Movie movie = this.ix;
        if (movie == null) {
            return;
        }
        movie.setTime(this.k);
        float f = this.m;
        if (f == 0.0f) {
            canvas.scale(1.0f, 1.0f);
            this.ix.draw(canvas, 0.0f, 0.0f);
        } else {
            canvas.scale(f, f);
            Movie movie2 = this.ix;
            float f2 = this.dm;
            float f3 = this.m;
            movie2.draw(canvas, f2 / f3, this.lg / f3);
        }
        canvas.restore();
    }
}
