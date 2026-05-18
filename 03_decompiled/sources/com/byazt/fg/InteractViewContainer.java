package com.byazt.fg;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.byazt.jw.DynamicBaseWidget;
import com.byazt.zp.CircleLongPressView;
import com.byazt.zp.ClickSlideUpShakeView;
import com.byazt.zp.RippleView;
import com.byazt.zp.ShakeAnimationView;
import com.byazt.zp.WriggleGuideAnimationView;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.cdo.oaps.ad.wrapper.BaseWrapper;
import com.tencent.connect.common.Constants;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_OUTLET_DROPCOUNT_ONCE, 2184})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class InteractViewContainer extends FrameLayout implements dm {
    public View.OnTouchListener dm;
    public mi eb;
    public DynamicBaseWidget ix;
    public View k;
    public com.byazt.ft.mi l;
    public int lg;
    public boolean m;
    public RippleView mi;
    public String re;
    public com.byazt.ty.t sl;
    public Context st;
    public com.byazt.ft.m v;

    public InteractViewContainer(Context context, DynamicBaseWidget dynamicBaseWidget, com.byazt.ft.mi miVar) {
        super(context);
        this.st = context;
        this.ix = dynamicBaseWidget;
        this.l = miVar;
        mi();
    }

    private boolean dm() {
        return (this.l.s() || TextUtils.equals("9", this.re) || TextUtils.equals("16", this.re) || TextUtils.equals("17", this.re) || TextUtils.equals("18", this.re) || TextUtils.equals(BaseWrapper.ENTER_ID_SYSTEM_HELPER, this.re) || TextUtils.equals("29", this.re) || TextUtils.equals("10", this.re)) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lg() {
        if (this.dm != null) {
            setOnClickListener((View.OnClickListener) this.ix.getDynamicClickListener());
            performClick();
            if (this.l.vu()) {
                return;
            }
            setVisibility(8);
        }
    }

    private void mi() {
        setBackgroundColor(0);
        setClipChildren(false);
        setClipToPadding(false);
        this.re = this.l.tp();
        this.lg = this.l.rt();
        this.m = this.l.s();
        mi st = lg.st(this.st, this.ix, this.l, this.v, this.sl);
        this.eb = st;
        if (st != null) {
            this.k = st.l();
            if (this.l.zw()) {
                setBackgroundColor(Color.parseColor("#50000000"));
            }
            if (TextUtils.equals(this.re, "6")) {
                if (!this.l.sp() || TextUtils.isEmpty(this.l.px())) {
                    this.mi = new RippleView(this.st, Color.parseColor("#99000000"));
                } else {
                    this.mi = new RippleView(this.st, com.byazt.ft.mi.st(this.l.px()));
                }
                FrameLayout frameLayout = new FrameLayout(this.st);
                frameLayout.addView(this.mi, new FrameLayout.LayoutParams(-1, -1));
                frameLayout.setClipChildren(true);
                addView(frameLayout, new FrameLayout.LayoutParams(-1, -1));
                post(new Runnable() { // from class: com.byazt.fg.InteractViewContainer.1
                    @Override // java.lang.Runnable
                    public void run() {
                        InteractViewContainer.this.mi.ix();
                    }
                });
            }
            if (st(this.re) && com.byazt.xf.k.st()) {
                int parseColor = Color.parseColor("#99000000");
                if (this.l.sp() && !TextUtils.isEmpty(this.l.px())) {
                    try {
                        parseColor = com.byazt.ft.mi.st(this.l.px());
                    } catch (Exception unused) {
                    }
                }
                View view = new View(this.st);
                view.setBackgroundColor(parseColor);
                addView(view, new FrameLayout.LayoutParams(-1, -1));
            }
            addView(this.eb.l());
            st(this.eb.l());
            setVisibility(0);
        }
    }

    public void eb() {
        if (this.k != null && TextUtils.equals(this.re, "2")) {
            View view = this.k;
            if (view instanceof CircleLongPressView) {
                ((CircleLongPressView) view).l();
            }
        }
    }

    public void k() {
        mi miVar = this.eb;
        if (miVar != null) {
            miVar.ix();
        }
    }

    public void l() {
        mi miVar = this.eb;
        if (miVar != null) {
            miVar.st();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        try {
            mi miVar = this.eb;
            if (miVar != null) {
                miVar.ix();
            }
        } catch (Exception e) {
            com.byazt.hd.ax.l(e.getMessage());
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.dm instanceof com.byazt.tx.l) {
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    public void re() {
        if (this.k != null && TextUtils.equals(this.re, "2")) {
            View view = this.k;
            if (view instanceof CircleLongPressView) {
                ((CircleLongPressView) view).k();
            }
        }
    }

    private boolean st(String str) {
        return TextUtils.equals(str, Constants.VIA_REPORT_TYPE_CHAT_AIO) || TextUtils.equals(str, "23") || TextUtils.equals(str, Constants.VIA_REPORT_TYPE_CHAT_AUDIO) || TextUtils.equals(str, "22") || TextUtils.equals(str, "1");
    }

    @Override // com.byazt.fg.dm
    public void ix() {
        if (dm()) {
            setOnClickListener((View.OnClickListener) this.ix.getDynamicClickListener());
            performClick();
            if (this.l.vu()) {
                return;
            }
            setVisibility(8);
        }
    }

    public InteractViewContainer(Context context, DynamicBaseWidget dynamicBaseWidget, com.byazt.ft.mi miVar, com.byazt.ft.m mVar, com.byazt.ty.t tVar) {
        super(context);
        this.st = context;
        this.ix = dynamicBaseWidget;
        this.l = miVar;
        this.v = mVar;
        this.sl = tVar;
        mi();
    }

    private void st(ViewGroup viewGroup) {
        if (this.k == null) {
            return;
        }
        String str = this.re;
        str.hashCode();
        switch (str) {
            case "0":
                this.dm = new com.byazt.tx.eb(this, this.lg, this.sl.ab());
                setBackgroundColor(Color.parseColor("#80000000"));
                break;
            case "1":
            case "6":
                if (!this.l.sp() || TextUtils.isEmpty(this.l.px())) {
                    setBackgroundColor(Color.parseColor("#80000000"));
                }
                this.dm = new com.byazt.tx.re(this);
                break;
            case "2":
            case "7":
                setBackgroundColor(Color.parseColor("#80000000"));
                this.dm = new com.byazt.tx.ix(this, this);
                break;
            case "5":
                if (this.l.sp() && !TextUtils.isEmpty(this.l.px())) {
                    setBackgroundColor(com.byazt.ft.mi.st(this.l.px()));
                } else {
                    setBackgroundColor(Color.parseColor("#80000000"));
                }
                this.dm = new com.byazt.tx.l(this);
                this.k.setTag(2);
                break;
            case "8":
            case "11":
                this.ix.setClipChildren(false);
                this.ix.setClipChildren(false);
                ViewGroup viewGroup2 = (ViewGroup) this.ix.getParent();
                if (viewGroup2 != null) {
                    viewGroup2.setClipChildren(false);
                    viewGroup2.setClipToPadding(false);
                }
                this.dm = new com.byazt.tx.re(this);
                break;
            case "9":
            case "17":
                this.k.setTag(2);
                break;
            case "10":
                this.dm = new com.byazt.tx.k(this, this.lg, this.m);
                break;
            case "12":
                this.dm = new com.byazt.tx.l(this);
                this.k.setTag(2);
                break;
            case "13":
            case "24":
                if (this.re.equals(Constants.VIA_REPORT_TYPE_CHAT_AIO) && com.byazt.xf.k.st()) {
                    this.ix.setClipChildren(false);
                    this.dm = new com.byazt.tx.re(this);
                    break;
                } else {
                    this.dm = new com.byazt.tx.eb(this, this.lg, this.sl.ab());
                    break;
                }
                break;
            case "14":
                this.dm = new com.byazt.tx.ix(this, this);
                break;
            case "16":
                View view = this.k;
                if (view != null && (view instanceof ShakeAnimationView) && ((ShakeAnimationView) view).getShakeLayout() != null) {
                    ((ShakeAnimationView) this.k).getShakeLayout().setTag(2);
                }
                this.k.setTag(2);
                break;
            case "18":
                View view2 = this.k;
                if (view2 != null && (view2 instanceof WriggleGuideAnimationView) && ((WriggleGuideAnimationView) view2).getWriggleLayout() != null) {
                    ((WriggleGuideAnimationView) this.k).getWriggleLayout().setTag(2);
                }
                this.k.setTag(2);
                break;
            case "20":
                this.dm = new com.byazt.tx.st(this, this.lg, viewGroup);
                break;
            case "22":
                if (com.byazt.xf.k.st()) {
                    this.dm = new com.byazt.tx.dm(this, this.m);
                    break;
                } else {
                    this.dm = new com.byazt.tx.mi(this, this.lg, viewGroup);
                    break;
                }
            case "23":
                if (com.byazt.xf.k.st()) {
                    this.dm = new com.byazt.tx.re(this);
                    break;
                }
                break;
            case "25":
                if (com.byazt.xf.k.st()) {
                    this.dm = new com.byazt.tx.dm(this, this.m);
                    break;
                }
                break;
            case "29":
                View view3 = this.k;
                if (view3 != null && (view3 instanceof ClickSlideUpShakeView) && ((ClickSlideUpShakeView) view3).getShakeView() != null) {
                    ((ClickSlideUpShakeView) this.k).getShakeView().setTag(2);
                }
                this.dm = new com.byazt.tx.eb(this, this.lg, this.sl.ab());
                break;
        }
        View.OnTouchListener onTouchListener = this.dm;
        if (onTouchListener != null) {
            setOnTouchListener(onTouchListener);
        }
        if (dm()) {
            this.k.setTag(2);
            setOnClickListener((View.OnClickListener) this.ix.getDynamicClickListener());
        }
    }

    @Override // com.byazt.fg.dm
    public void st() {
        if (TextUtils.equals(this.re, "6")) {
            RippleView rippleView = this.mi;
            if (rippleView != null) {
                rippleView.l();
                postDelayed(new Runnable() { // from class: com.byazt.fg.InteractViewContainer.2
                    @Override // java.lang.Runnable
                    public void run() {
                        InteractViewContainer.this.lg();
                    }
                }, 300L);
                return;
            }
            return;
        }
        if (TextUtils.equals(this.re, BaseWrapper.ENTER_ID_SYSTEM_HELPER)) {
            postDelayed(new Runnable() { // from class: com.byazt.fg.InteractViewContainer.3
                @Override // java.lang.Runnable
                public void run() {
                    InteractViewContainer.this.lg();
                }
            }, 400L);
        } else {
            lg();
        }
    }
}
