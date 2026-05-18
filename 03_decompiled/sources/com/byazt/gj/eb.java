package com.byazt.gj;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.byazt.ya.LottieAnimationView;
import com.byazt.ya.jf;
import com.byazt.ya.lg;
import com.tencent.smtt.sdk.TbsListener;

@com.byazt.od.st(st = {0, 1, 28, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class eb extends mi {
    public float dm;
    public float lg;
    public VideoFrame m;
    public lg.st.C0314st sl;
    public LottieAnimationView v;

    public eb(com.byazt.ya.dm dmVar, dm dmVar2, Context context, lg.st.C0314st c0314st) {
        super(dmVar, dmVar2);
        this.dm = -1.0f;
        this.lg = -1.0f;
        this.sl = c0314st;
        if (((mi) this).mi == null || dmVar == null) {
            return;
        }
        LottieAnimationView ix = dmVar.ix();
        this.v = ix;
        if (ix == null) {
            return;
        }
        float st = com.byazt.fn.lg.st();
        this.dm = (int) (((mi) this).mi.st() * st);
        this.lg = (int) (((mi) this).mi.ix() * st);
        jf st2 = dmVar.st();
        View st3 = st2 != null ? st2.st("videoview:", null) : null;
        if (st3 instanceof TextureView) {
            this.m = new VideoFrame(context, (TextureView) st3, c0314st);
        }
        this.v.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.byazt.gj.eb.1
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view) {
                if (eb.this.v == view) {
                    eb.this.ax();
                }
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View view) {
            }
        });
        ax();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ax() {
        VideoFrame videoFrame = this.m;
        if (videoFrame != null) {
            ViewParent parent = videoFrame.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.m);
            }
            ViewParent parent2 = this.v.getParent();
            if (parent2 instanceof ViewGroup) {
                this.m.setTranslationX(2.1474836E9f);
                ((ViewGroup) parent2).addView(this.m);
            }
        }
    }

    private static void st(View view, int i, int i2) {
        view.layout(0, 0, i, i2);
        view.measure(View.MeasureSpec.makeMeasureSpec(i, 1073741824), View.MeasureSpec.makeMeasureSpec(i2, 1073741824));
        view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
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
        this.m.draw(canvas);
        canvas.restore();
    }
}
