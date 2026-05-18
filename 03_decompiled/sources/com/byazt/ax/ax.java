package com.byazt.ax;

import android.annotation.SuppressLint;
import android.view.MotionEvent;
import android.view.View;
import com.byazt.hv.jf;
import com.byazt.iv.tp;
import com.tencent.smtt.sdk.TbsListener;

@com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.DEXOAT_EXCEPTION, TbsListener.ErrorCode.DEXOAT_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class ax {
    public float eb;
    public float k;
    public int mi;
    public int re;
    public final st st;
    public boolean v;
    public boolean ix = false;
    public boolean l = false;
    public boolean dm = true;
    public boolean lg = false;
    public final View.OnTouchListener m = new View.OnTouchListener() { // from class: com.byazt.ax.ax.1
        @Override // android.view.View.OnTouchListener
        @SuppressLint({"ClickableViewAccessibility"})
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (ax.this.st.ek()) {
                return ax.this.ix || !ax.this.l;
            }
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            int action = motionEvent.getAction();
            if (action == 0) {
                ax axVar = ax.this;
                axVar.v = axVar.st(motionEvent);
                ax.this.k = x;
                ax.this.eb = y;
                ax.this.re = (int) x;
                ax.this.mi = (int) y;
                ax.this.dm = true;
                if (ax.this.st != null && ax.this.l && !ax.this.ix) {
                    ax.this.st.st(view, true);
                }
            } else if (action == 1) {
                if (Math.abs(x - ax.this.re) > 20.0f || Math.abs(y - ax.this.mi) > 20.0f) {
                    ax.this.dm = false;
                }
                if (!ax.this.ix) {
                    ax.this.dm = true;
                }
                ax.this.lg = false;
                ax.this.k = 0.0f;
                ax.this.eb = 0.0f;
                ax.this.re = 0;
                if (ax.this.st != null) {
                    ax.this.st.st(view, ax.this.dm);
                }
                ax.this.v = false;
            } else if (action != 2) {
                if (action == 3) {
                    ax.this.v = false;
                }
            } else if (ax.this.ix && !ax.this.v) {
                float f = x - ax.this.k;
                float f2 = y - ax.this.eb;
                float abs = Math.abs(f);
                float abs2 = Math.abs(f2);
                if (!ax.this.lg) {
                    if (abs <= 20.0f && abs2 <= 20.0f) {
                        return true;
                    }
                    ax.this.lg = true;
                }
                if (ax.this.st != null) {
                    ax.this.st.ax();
                }
                ax.this.k = x;
                ax.this.eb = y;
            }
            return ax.this.ix || !ax.this.l;
        }
    };

    public interface st {
        void ax();

        boolean ek();

        void st(View view, boolean z);
    }

    public ax(st stVar) {
        this.st = stVar;
    }

    public void st(View view) {
        if (view != null) {
            view.setOnTouchListener(this.m);
        }
    }

    public void st(boolean z) {
        this.l = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean st(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() != 0) {
            return false;
        }
        int k = tp.k(jf.getContext().getApplicationContext());
        int eb = tp.eb(jf.getContext().getApplicationContext());
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        float f = k;
        if (rawX <= f * 0.01f || rawX >= f * 0.99f) {
            return true;
        }
        float f2 = eb;
        return rawY <= 0.01f * f2 || rawY >= f2 * 0.99f;
    }
}
