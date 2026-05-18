package com.byazt.gj;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ImageDecoder;
import android.graphics.Matrix;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import com.byazt.fn.ix;
import com.byazt.ya.LottieAnimationView;
import com.byazt.ya.g;
import defpackage.oO00o00;
import defpackage.oO00o000;
import java.io.File;
import java.io.IOException;

@com.byazt.od.st(st = {0, 1, 28, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class st extends mi {
    public final Runnable ax;
    public float dm;
    public float lg;
    public ImageView m;
    public LottieAnimationView sl;
    public final Handler t;
    public Drawable v;

    public st(com.byazt.ya.dm dmVar, dm dmVar2, Context context) {
        super(dmVar, dmVar2);
        this.dm = -1.0f;
        this.lg = -1.0f;
        this.t = new Handler(Looper.getMainLooper());
        this.ax = new Runnable() { // from class: com.byazt.gj.st.5
            @Override // java.lang.Runnable
            public void run() {
                if (st.this.sl != null && st.this.sl.eb()) {
                    st.this.sl.invalidate();
                }
                st.this.t.postDelayed(st.this.ax, 40L);
            }
        };
        if (((mi) this).mi == null || dmVar == null) {
            return;
        }
        LottieAnimationView ix = dmVar.ix();
        this.sl = ix;
        if (ix == null) {
            return;
        }
        float st = com.byazt.fn.lg.st();
        this.dm = (int) (((mi) this).mi.st() * st);
        this.lg = (int) (((mi) this).mi.ix() * st);
        g c = dmVar.c();
        String st2 = c != null ? c.st(((mi) this).mi.t()) : null;
        if (TextUtils.isEmpty(st2)) {
            return;
        }
        ImageView imageView = new ImageView(context);
        this.m = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        this.m.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.byazt.gj.st.1
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view) {
                if (st.this.m == view) {
                    st.this.e();
                }
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View view) {
                if (st.this.m == view) {
                    st.this.ax();
                    if (Build.VERSION.SDK_INT < 28 || !oO00o000.OooO00o(st.this.v)) {
                        return;
                    }
                    oO00o00.OooO00o(st.this.v).stop();
                }
            }
        });
        this.sl.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.byazt.gj.st.2
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view) {
                if (st.this.sl == view) {
                    if (st.this.ix()) {
                        st.this.sl.removeOnAttachStateChangeListener(this);
                    } else {
                        st.this.st(new Runnable() { // from class: com.byazt.gj.st.2.1
                            @Override // java.lang.Runnable
                            public void run() {
                                st.this.iy();
                            }
                        });
                    }
                }
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View view) {
                if (st.this.sl == view) {
                    st.this.st(new Runnable() { // from class: com.byazt.gj.st.2.2
                        @Override // java.lang.Runnable
                        public void run() {
                            ViewParent parent = st.this.m.getParent();
                            if (parent instanceof ViewGroup) {
                                ((ViewGroup) parent).removeView(st.this.m);
                            }
                        }
                    });
                }
            }
        });
        st(st2, context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ax() {
        this.t.removeCallbacksAndMessages(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        boolean isRunning;
        if (Build.VERSION.SDK_INT < 28 || !oO00o000.OooO00o(this.v)) {
            return;
        }
        isRunning = oO00o00.OooO00o(this.v).isRunning();
        if (isRunning) {
            return;
        }
        oO00o00.OooO00o(this.v).setRepeatCount(-1);
        oO00o00.OooO00o(this.v).start();
        ek();
    }

    private void ek() {
        ax();
        if (this.sl != null) {
            this.t.postDelayed(this.ax, 40L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void iy() {
        if (this.v != null) {
            ViewParent parent = this.m.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.m);
            }
            ViewParent parent2 = this.sl.getParent();
            if (parent2 instanceof ViewGroup) {
                this.m.setTranslationX(2.1474836E9f);
                this.m.setImageDrawable(this.v);
                ((ViewGroup) parent2).addView(this.m);
            }
        }
    }

    @Override // com.byazt.gj.mi, com.byazt.gj.l
    public void ix(Canvas canvas, Matrix matrix, int i) {
        if (this.dm <= 0.0f || this.m == null) {
            return;
        }
        canvas.save();
        canvas.concat(matrix);
        st(i);
        float dm = dm();
        st(this.m, (int) this.dm, (int) this.lg);
        this.m.setAlpha(dm);
        canvas.clipRect(0.0f, 0.0f, this.dm, this.lg);
        this.m.draw(canvas);
        canvas.restore();
    }

    private void st(String str, Context context) {
        File file = new File(com.byazt.fn.ix.st(context), com.byazt.hd.re.ix(str));
        if (file.exists()) {
            st(file);
        } else {
            com.byazt.fn.ix.st(str, context, new ix.st<File>() { // from class: com.byazt.gj.st.3
                @Override // com.byazt.fn.ix.st
                public void st(File file2) {
                    st.this.st(file2);
                }

                @Override // com.byazt.fn.ix.st
                public void st(int i, String str2) {
                    com.byazt.hd.ax.st("TMe", "--==--- webp: " + i + ", " + str2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(File file) {
        ImageDecoder.Source createSource;
        Drawable decodeDrawable;
        if (Build.VERSION.SDK_INT >= 28) {
            try {
                if (oO00o000.OooO00o(this.v)) {
                    oO00o00.OooO00o(this.v).stop();
                }
                createSource = ImageDecoder.createSource(file);
                decodeDrawable = ImageDecoder.decodeDrawable(createSource);
                this.v = decodeDrawable;
                this.t.post(new Runnable() { // from class: com.byazt.gj.st.4
                    @Override // java.lang.Runnable
                    public void run() {
                        st.this.iy();
                    }
                });
            } catch (IOException e) {
                com.byazt.hd.ax.st(e);
            }
        }
    }

    private static void st(View view, int i, int i2) {
        view.layout(0, 0, i, i2);
        view.measure(View.MeasureSpec.makeMeasureSpec(i, 1073741824), View.MeasureSpec.makeMeasureSpec(i2, 1073741824));
        view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
    }
}
