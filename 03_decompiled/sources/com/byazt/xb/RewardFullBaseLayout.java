package com.byazt.xb;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.byazt.hd.i;
import com.byazt.iv.tp;
import com.byazt.ka.TTProgressBar;

@com.byazt.od.st(st = {0, 1, 223, 1195})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class RewardFullBaseLayout extends FrameLayout {
    public int ax;
    public FrameLayout dm;
    public int e;
    public st eb;
    public int ek;
    public TTProgressBar ix;
    public int iy;
    public long k;
    public float l;
    public FrameLayout lg;
    public FrameLayout m;
    public FrameLayout mi;
    public FrameLayout re;
    public FrameLayout sl;
    public TTProgressBar st;
    public FrameLayout t;
    public FrameLayout v;

    public interface st {
        void st();
    }

    public RewardFullBaseLayout(Context context) {
        super(context);
    }

    private FrameLayout eb() {
        FrameLayout frameLayout = new FrameLayout(getContext());
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        return frameLayout;
    }

    private FrameLayout ix() {
        this.t = eb();
        FrameLayout eb = eb();
        this.sl = eb;
        this.t.addView(eb);
        FrameLayout eb2 = eb();
        this.mi = eb2;
        eb2.setVisibility(8);
        this.sl.addView(this.mi);
        FrameLayout eb3 = eb();
        this.dm = eb3;
        eb3.setVisibility(8);
        this.sl.addView(this.dm);
        this.v = eb();
        return this.t;
    }

    private FrameLayout k() {
        FrameLayout eb = eb();
        this.m = eb;
        return eb;
    }

    private FrameLayout l() {
        FrameLayout eb = eb();
        this.lg = eb;
        return eb;
    }

    public FrameLayout getEasyPlayableContainer() {
        return this.v;
    }

    public FrameLayout getEndCardFrameContainer() {
        return this.lg;
    }

    public FrameLayout getExpressFrameContainer() {
        return this.dm;
    }

    public FrameLayout getSceneFrame() {
        return this.sl;
    }

    public FrameLayout getSceneFrameContainer() {
        return this.t;
    }

    public FrameLayout getTopFrameContainer() {
        return this.m;
    }

    public FrameLayout getWidgetFrameContainer() {
        return this.mi;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.eb == null) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.l = motionEvent.getY();
            this.k = System.currentTimeMillis();
        } else if (action == 1) {
            float y = motionEvent.getY();
            float f = this.l;
            if (y < f && Math.abs(y - f) > tp.l(getContext(), 30.0f)) {
                this.eb.st();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    public void st(com.byazt.zrg.st stVar) {
        FrameLayout eb = eb();
        this.re = eb;
        eb.setPadding(this.ax, this.ek, this.e, this.iy);
        this.re.setClipChildren(false);
        this.re.addView(ix());
        this.re.addView(l());
        this.re.addView(k());
        addView(this.re);
        this.mi.addView(stVar.lg());
        this.lg.addView(stVar.m());
        this.m.addView(stVar.v());
    }

    public void st(int i) {
        if (this.st == null) {
            this.st = new TTProgressBar(getContext());
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(120, 120);
            layoutParams.gravity = 17;
            this.st.setLayoutParams(layoutParams);
            try {
                this.st.setIndeterminateDrawable(i.l(getContext(), "tt_video_loading_progress_bar"));
            } catch (Throwable unused) {
            }
            addView(this.st);
        }
        this.st.setVisibility(i);
    }

    public void st(int i, TTProgressBar tTProgressBar) {
        TTProgressBar tTProgressBar2 = this.ix;
        if (tTProgressBar2 != null) {
            tTProgressBar2.setVisibility(8);
            removeView(this.ix);
        }
        if (tTProgressBar == null) {
            return;
        }
        this.ix = tTProgressBar;
        addView(tTProgressBar);
        this.ix.setVisibility(i);
    }

    public void st(st stVar) {
        this.eb = stVar;
    }

    public void st() {
        this.eb = null;
    }

    public void st(int i, int i2, int i3, int i4) {
        this.ax = i;
        this.ek = i2;
        this.e = i3;
        this.iy = i4;
    }
}
