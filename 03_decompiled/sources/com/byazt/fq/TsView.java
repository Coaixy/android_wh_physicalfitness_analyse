package com.byazt.fq;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.byazt.aji.NativeExpressView;
import com.byazt.bs.TTCountdownViewForBtn;
import com.byazt.bs.TTCountdownViewForCircle;
import com.byazt.hd.ax;
import com.byazt.hd.f;
import com.byazt.hd.i;
import com.byazt.hv.jf;
import com.byazt.iv.tp;
import com.byazt.tmb.o;
import com.byazt.tmb.tf;
import com.byazt.tmb.zw;

@com.byazt.od.st(st = {0, 1, 268, 871})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class TsView extends FrameLayout {
    public boolean ax;
    public String dm;
    public TextView eb;
    public FrameLayout ek;
    public com.byazt.bs.k ix;
    public FrameLayout k;
    public ImageView l;
    public TextView lg;
    public FrameLayout m;
    public NativeExpressView mi;
    public SplashClickBar re;
    public boolean sl;
    public final Context st;
    public st t;
    public zw v;

    public interface st {
        void lg();

        void m();

        void st(boolean z);
    }

    public TsView(Context context, String str, zw zwVar) {
        super(context);
        this.sl = false;
        this.ax = false;
        this.st = context;
        this.dm = str;
        this.v = zwVar;
        l();
    }

    private boolean eb() {
        zw zwVar = this.v;
        return zwVar != null && zwVar.br() == 2;
    }

    private View getCountDownLayout() {
        com.byazt.bs.k kVar = this.ix;
        if (kVar == null) {
            return null;
        }
        return kVar.getView();
    }

    private boolean ix(zw zwVar) {
        o gn;
        return (zwVar == null || zwVar.hb() != 4 || zwVar.yx() == null || (gn = zwVar.gn()) == null || gn.st() == 0) ? false : true;
    }

    private boolean k() {
        return getHeight() < tp.ix(jf.getContext())[1];
    }

    private void l() {
        setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        try {
            View st2 = st(this.st);
            if (st2 == null) {
                return;
            }
            addView(st2);
            SplashClickBar splashClickBar = new SplashClickBar(getContext(), this.v);
            this.re = splashClickBar;
            addView(splashClickBar);
        } catch (Throwable unused) {
        }
    }

    private void setComplianceBarLayout(zw zwVar) {
        o gn;
        if (this.lg == null || !ix(zwVar) || (gn = zwVar.gn()) == null) {
            return;
        }
        int st2 = gn.st();
        int ix = gn.ix();
        int l = gn.l();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.leftMargin = tp.l(jf.getContext(), 25.0f);
        layoutParams.rightMargin = tp.l(jf.getContext(), 25.0f);
        this.lg.setPadding(20, 20, 20, 20);
        this.lg.setHighlightColor(0);
        if (st2 == 2) {
            layoutParams.gravity = 80;
            if (k()) {
                layoutParams.bottomMargin = tp.l(jf.getContext(), l);
            } else {
                layoutParams.bottomMargin = tp.l(jf.getContext(), ix);
            }
        } else {
            layoutParams.gravity = 48;
            if (k()) {
                layoutParams.topMargin = tp.l(jf.getContext(), l);
            } else {
                layoutParams.topMargin = tp.l(jf.getContext(), ix);
            }
        }
        this.m.setLayoutParams(layoutParams);
    }

    private View st(Context context) {
        if (context == null) {
            return null;
        }
        Resources resources = context.getResources();
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setId(2114387582);
        this.k = new FrameLayout(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        this.k.setId(2114387581);
        this.k.setLayoutParams(layoutParams);
        frameLayout.addView(this.k);
        FrameLayout frameLayout2 = new FrameLayout(getContext());
        this.ek = frameLayout2;
        frameLayout.addView(frameLayout2);
        this.l = new ImageView(context);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) TypedValue.applyDimension(1, 30.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 30.0f, resources.getDisplayMetrics()));
        layoutParams2.gravity = 8388659;
        layoutParams2.topMargin = tp.l(this.st, 16.0f);
        layoutParams2.leftMargin = tp.l(this.st, 16.0f);
        this.l.setId(2114387580);
        this.l.setLayoutParams(layoutParams2);
        i.st(this.st, "tt_splash_mute", this.l);
        tp.st((View) this.l, 8);
        frameLayout.addView(this.l);
        this.ix = st(frameLayout, context);
        this.eb = new TextView(context);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2);
        this.eb.setId(2114387578);
        this.eb.setGravity(17);
        layoutParams3.gravity = 8388691;
        layoutParams3.bottomMargin = tp.l(this.st, 40.0f);
        layoutParams3.leftMargin = tp.l(this.st, 20.0f);
        i.st(this.st, "tt_ad_logo_new", this.eb);
        this.eb.setLayoutParams(layoutParams3);
        frameLayout.addView(this.eb);
        return frameLayout;
    }

    public com.byazt.bs.k getCountDownView() {
        return this.ix;
    }

    public View getDislikeView() {
        return getCountDownLayout();
    }

    public FrameLayout getEasyPlayableLayout() {
        return this.ek;
    }

    public NativeExpressView getNativeExpressView() {
        return this.mi;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (!eb() && !this.ax) {
            tp.st(this, getCountDownLayout());
            tp.st(this, this.l);
        }
        st stVar = this.t;
        if (stVar != null) {
            stVar.lg();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        st stVar = this.t;
        if (stVar != null) {
            stVar.m();
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.sl) {
            return;
        }
        SplashClickBar splashClickBar = this.re;
        if (splashClickBar != null) {
            splashClickBar.setBtnLayout(!k());
        }
        this.sl = true;
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        st stVar = this.t;
        if (stVar != null) {
            stVar.st(z);
        }
    }

    public void setAdlogoViewVisibility(int i) {
        tp.st((View) this.eb, i);
    }

    public void setAttachedToWindowListener(st stVar) {
        this.t = stVar;
    }

    public void setComplianceBarVisibility(int i) {
        if (i == 8) {
            tp.st((View) this.re, i);
        }
    }

    public void setCountDownTime(int i) {
        com.byazt.bs.k kVar = this.ix;
        if (kVar != null) {
            kVar.setCountDownTime(i);
        }
    }

    public void setCountDownViewPosition(zw zwVar) {
        com.byazt.bs.k kVar = this.ix;
        if (kVar == null || kVar.getView() == null || zwVar == null) {
            return;
        }
        View view = this.ix.getView();
        tf ed = zwVar.ed();
        if (ed == null) {
            return;
        }
        int st2 = ed.st();
        int l = tp.l(this.st, ed.ix());
        int l2 = tp.l(this.st, ed.l());
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        if (layoutParams == null) {
            return;
        }
        if (st2 == 1) {
            layoutParams.gravity = 8388659;
            layoutParams.leftMargin = l;
            layoutParams.topMargin = l2;
        } else if (st2 == 3) {
            layoutParams.gravity = 8388691;
            layoutParams.leftMargin = l;
            layoutParams.bottomMargin = l2;
        } else if (st2 != 4) {
            layoutParams.gravity = 8388661;
            layoutParams.rightMargin = l;
            layoutParams.topMargin = l2;
        } else {
            layoutParams.gravity = 8388693;
            layoutParams.rightMargin = l;
            layoutParams.bottomMargin = l2;
        }
        view.setLayoutParams(layoutParams);
    }

    public void setExpressView(NativeExpressView nativeExpressView) {
        if (nativeExpressView == null) {
            return;
        }
        this.mi = nativeExpressView;
        if (nativeExpressView.getParent() != null) {
            ((ViewGroup) this.mi.getParent()).removeView(this.mi);
        }
        this.k.addView(this.mi);
        setExpressViewVisibility(0);
    }

    public void setExpressViewVisibility(int i) {
        tp.st((View) this.k, i);
    }

    public void setIsShowSuccess(boolean z) {
        this.ax = z;
    }

    @Override // android.view.View
    public final void setOnClickListener(View.OnClickListener onClickListener) {
        f.st("不允许在Splash广告中注册OnClickListener");
    }

    public final void setOnClickListenerInternal(View.OnClickListener onClickListener) {
        super.setOnClickListener(onClickListener);
    }

    @Override // android.view.View
    public final void setOnTouchListener(View.OnTouchListener onTouchListener) {
        f.st("不允许在Splash广告中注册OnTouchListener");
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public final void setOnTouchListenerInternal(View.OnTouchListener onTouchListener) {
        super.setOnTouchListener(onTouchListener);
    }

    public void setSkipIconVisibility(int i) {
        tp.st(getCountDownLayout(), i);
    }

    public final void setSkipListener(View.OnClickListener onClickListener) {
        com.byazt.bs.k kVar = this.ix;
        if (kVar == null || kVar.getView() == null) {
            return;
        }
        this.ix.getView().setOnClickListener(onClickListener);
    }

    public void setSlideUpTouchListener(View.OnTouchListener onTouchListener) {
        setOnTouchListenerInternal(onTouchListener);
    }

    public void setVideoViewVisibility(int i) {
        tp.st((View) this.l, i);
    }

    public void setVideoVoiceVisibility(int i) {
        tp.st((View) this.l, i);
    }

    public final void setVoiceViewImageDrawable(Drawable drawable) {
        ImageView imageView = this.l;
        if (imageView != null) {
            imageView.setImageDrawable(drawable);
        }
    }

    public final void setVoiceViewListener(View.OnClickListener onClickListener) {
        ImageView imageView = this.l;
        if (imageView != null) {
            imageView.setOnClickListener(onClickListener);
        }
    }

    public void ix() {
        TextView textView = this.eb;
        if (textView != null) {
            textView.setVisibility(8);
        }
        com.byazt.bs.k kVar = this.ix;
        if (kVar == null || kVar.getView() == null) {
            return;
        }
        this.ix.st(true);
        this.ix.getView().setVisibility(8);
    }

    public void st(zw zwVar) {
        SplashClickBar splashClickBar = this.re;
        if (splashClickBar == null) {
            return;
        }
        try {
            splashClickBar.st(zwVar);
            tp.st(this.eb, zwVar);
        } catch (Throwable th) {
            ax.st(th);
        }
    }

    public void st(int i, com.byazt.rv.st stVar) {
        SplashClickBar splashClickBar = this.re;
        if (splashClickBar != null) {
            splashClickBar.st(stVar);
        }
        if (i == 1) {
            stVar.st(this);
            setOnClickListenerInternal(stVar);
            setOnTouchListenerInternal(stVar);
        }
    }

    public void st() {
        TextView textView = this.eb;
        if (textView != null) {
            i.st(this.st, "tt_ad_logo_backup", textView);
        }
    }

    public com.byazt.bs.k st(FrameLayout frameLayout, Context context) {
        com.byazt.bs.k tTCountdownViewForBtn;
        FrameLayout.LayoutParams layoutParams;
        Resources resources = context.getResources();
        zw zwVar = this.v;
        tf ed = zwVar == null ? null : zwVar.ed();
        if ((ed == null ? 1 : ed.k()) == 1) {
            tTCountdownViewForBtn = new TTCountdownViewForCircle(context);
            layoutParams = new FrameLayout.LayoutParams((int) TypedValue.applyDimension(1, 40.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 40.0f, resources.getDisplayMetrics()));
        } else {
            tTCountdownViewForBtn = new TTCountdownViewForBtn(context);
            layoutParams = new FrameLayout.LayoutParams((int) TypedValue.applyDimension(1, 76.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 26.0f, resources.getDisplayMetrics()));
        }
        if (tTCountdownViewForBtn.getView() != null) {
            tTCountdownViewForBtn.getView().setId(2114387579);
            layoutParams.gravity = 8388661;
            layoutParams.topMargin = tp.l(this.st, 16.0f);
            layoutParams.rightMargin = tp.l(this.st, 16.0f);
            tTCountdownViewForBtn.getView().setLayoutParams(layoutParams);
            frameLayout.addView(tTCountdownViewForBtn.getView());
        }
        return tTCountdownViewForBtn;
    }
}
