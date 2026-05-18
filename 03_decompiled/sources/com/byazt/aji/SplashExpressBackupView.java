package com.byazt.aji;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.byazt.iv.tp;
import com.byazt.r.l;
import com.byazt.sq.NativeVideoTsView;
import com.byazt.tmb.ez;
import com.byazt.tmb.mp;
import com.byazt.tmb.zw;
import com.byazt.zg.UpieImageView;
import com.byazt.zp.GifView;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_DECODER_DROP_FRAME, 2109})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class SplashExpressBackupView extends BackupView implements l.InterfaceC0262l {
    public View ax;
    public TextView e;
    public GifView ek;
    public FrameLayout f;
    public NativeVideoTsView g;
    public Button iy;
    public l.InterfaceC0262l jf;
    public com.byazt.tp.ix q;
    public NativeExpressView t;

    public SplashExpressBackupView(Context context) {
        super(context);
        this.st = context;
        this.eb = "splash_ad";
    }

    private void ax() {
        View st = st(this.st);
        if (st == null) {
            return;
        }
        addView(st);
    }

    private boolean dm() {
        zw zwVar = this.ix;
        return zwVar != null && zwVar.br() == 2;
    }

    private void lg() {
        ax();
        this.ek.setVisibility(0);
        this.f.setVisibility(8);
        ViewGroup.LayoutParams layoutParams = this.ek.getLayoutParams();
        layoutParams.height = tp.l(this.st, 291.0f);
        this.ek.setLayoutParams(layoutParams);
        st(this.ek, this.ix, this.q);
        this.e.setText(this.ix.gc());
        if (this.ix.u() != null) {
            tp.st((View) this.iy, 8);
        } else {
            tp.st((View) this.iy, 0);
            this.iy.setText(this.ix.vf());
            st((View) this.iy, true);
        }
        setExpressBackupListener(this.ax);
    }

    private void m() {
        ax();
        this.ek.setVisibility(0);
        this.f.setVisibility(8);
        st(this.ek, this.ix, this.q);
        this.e.setText(this.ix.gc());
        if (this.ix.u() != null) {
            tp.st((View) this.iy, 8);
        } else {
            tp.st((View) this.iy, 0);
            this.iy.setText(this.ix.vf());
            st((View) this.iy, true);
        }
        setExpressBackupListener(this.ax);
    }

    private boolean mi() {
        NativeExpressView nativeExpressView = this.t;
        if (nativeExpressView instanceof NativeExpressVideoView) {
            return false;
        }
        boolean z = nativeExpressView instanceof NativeExpressView;
        return true;
    }

    private void re() {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(this.re, this.mi);
        }
        layoutParams.width = this.re;
        layoutParams.height = this.mi;
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            ((FrameLayout.LayoutParams) layoutParams).gravity = 17;
        }
        setLayoutParams(layoutParams);
        st(this.ix.lx(), this.ix);
    }

    private void setExpressBackupListener(View view) {
        zw zwVar = this.ix;
        if (zwVar == null || zwVar.gh() != 1) {
            return;
        }
        st(view, true);
    }

    private void sl() {
        NativeVideoTsView nativeVideoTsView = (NativeVideoTsView) st(this.t);
        this.g = nativeVideoTsView;
        nativeVideoTsView.setVideoAdInteractionListener(this);
        NativeVideoTsView nativeVideoTsView2 = this.g;
        if (nativeVideoTsView2 == null) {
            return;
        }
        addView(nativeVideoTsView2);
        setExpressBackupListener(this);
    }

    private void t() {
        GifView gifView = new GifView(this.st);
        gifView.setScaleType(ImageView.ScaleType.FIT_XY);
        st(gifView, this.ix, this.q);
        addView(gifView, new ViewGroup.LayoutParams(-1, -1));
        setExpressBackupListener(this);
    }

    private void v() {
        ax();
        this.ek.setVisibility(8);
        this.f.setVisibility(0);
        if (ez.ek(this.ix) != null) {
            NativeVideoTsView nativeVideoTsView = (NativeVideoTsView) st(this.t);
            this.g = nativeVideoTsView;
            nativeVideoTsView.setVideoAdInteractionListener(this);
            if (this.g == null) {
                return;
            }
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            layoutParams.gravity = 17;
            this.f.addView(this.g, layoutParams);
        }
        this.e.setText(this.ix.gc());
        if (this.ix.u() != null) {
            tp.st((View) this.iy, 8);
        } else {
            tp.st((View) this.iy, 0);
            this.iy.setText(this.ix.vf());
            st((View) this.iy, true);
        }
        setExpressBackupListener(this.ax);
    }

    public com.byazt.r.l getVideoController() {
        NativeVideoTsView nativeVideoTsView = this.g;
        if (nativeVideoTsView == null) {
            return null;
        }
        return nativeVideoTsView.getNativeVideoController();
    }

    @Override // com.byazt.r.l.InterfaceC0262l
    public void q_() {
    }

    @Override // com.byazt.r.l.InterfaceC0262l
    public void r_() {
    }

    @Override // com.byazt.r.l.InterfaceC0262l
    public void s_() {
    }

    public void setVideoAdListener(l.InterfaceC0262l interfaceC0262l) {
        this.jf = interfaceC0262l;
    }

    @Override // com.byazt.r.l.InterfaceC0262l
    public void st(long j, long j2) {
    }

    @Override // com.byazt.r.l.InterfaceC0262l
    public void t_() {
        l.InterfaceC0262l interfaceC0262l = this.jf;
        if (interfaceC0262l != null) {
            interfaceC0262l.t_();
        }
    }

    @Override // com.byazt.aji.BackupView
    public void st(View view, int i, com.byazt.tmb.x xVar) {
        NativeExpressView nativeExpressView = this.t;
        if (nativeExpressView != null) {
            nativeExpressView.st(view, i, xVar, -1);
        }
    }

    public void st(com.byazt.tp.ix ixVar, zw zwVar, NativeExpressView nativeExpressView) {
        this.ix = zwVar;
        this.t = nativeExpressView;
        this.re = tp.l(this.st, nativeExpressView.getExpectExpressWidth());
        this.mi = tp.l(this.st, this.t.getExpectExpressWidth());
        this.q = ixVar;
        re();
        this.t.addView(this, new ViewGroup.LayoutParams(-1, -1));
    }

    private void st(int i, zw zwVar) {
        if (!mi()) {
            if (i != 5) {
                sl();
                return;
            } else {
                v();
                return;
            }
        }
        if (i != 2) {
            if (i != 3) {
                if (i != 4) {
                    if (i != 5) {
                        t();
                        return;
                    }
                }
            }
            if (dm()) {
                t();
                return;
            } else {
                m();
                return;
            }
        }
        lg();
    }

    private View st(Context context) {
        if (context == null) {
            return null;
        }
        Resources resources = context.getResources();
        LinearLayout linearLayout = new LinearLayout(context);
        ViewGroup.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(layoutParams);
        com.byazt.hd.i.st(context, "tt_splash_ad_backup_bg", linearLayout);
        TextView textView = new TextView(context);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.topMargin = tp.l(context, 79.0f);
        textView.setLayoutParams(layoutParams2);
        textView.setText(com.byazt.hd.i.st(context, "tt_splash_backup_ad_title"));
        textView.setGravity(17);
        textView.setTextSize(2, 30.0f);
        textView.setTypeface(Typeface.defaultFromStyle(1));
        textView.setTextColor(Color.parseColor("#895434"));
        linearLayout.addView(textView);
        TextView textView2 = new TextView(context);
        this.e = textView2;
        textView2.setId(2114387471);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams((int) TypedValue.applyDimension(1, 218.0f, resources.getDisplayMetrics()), -2);
        layoutParams3.topMargin = tp.l(context, 31.0f);
        layoutParams3.gravity = 1;
        this.e.setLayoutParams(layoutParams3);
        this.e.setGravity(1);
        this.e.setTextSize(2, 15.0f);
        this.e.setTextColor(Color.parseColor("#895434"));
        this.e.setSingleLine(false);
        linearLayout.addView(this.e);
        GifView gifView = new GifView(context);
        this.ek = gifView;
        gifView.setId(2114387470);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, (int) TypedValue.applyDimension(1, 219.0f, resources.getDisplayMetrics()));
        layoutParams4.topMargin = tp.l(context, 29.0f);
        layoutParams4.setMarginStart(tp.l(context, 15.0f));
        layoutParams4.setMarginEnd(tp.l(context, 15.0f));
        layoutParams4.gravity = 1;
        this.ek.setLayoutParams(layoutParams4);
        this.ek.setScaleType(ImageView.ScaleType.FIT_XY);
        linearLayout.addView(this.ek);
        FrameLayout frameLayout = new FrameLayout(context);
        this.f = frameLayout;
        frameLayout.setId(2114387469);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, (int) TypedValue.applyDimension(1, 185.0f, resources.getDisplayMetrics()));
        layoutParams5.setMarginStart(tp.l(context, 15.0f));
        layoutParams5.setMarginEnd(tp.l(context, 15.0f));
        this.f.setLayoutParams(layoutParams5);
        this.f.setVisibility(8);
        linearLayout.addView(this.f);
        Button button = new Button(context);
        this.iy = button;
        button.setId(2114387468);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams((int) TypedValue.applyDimension(1, 145.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 43.0f, resources.getDisplayMetrics()));
        layoutParams6.topMargin = tp.l(context, 37.0f);
        layoutParams6.gravity = 1;
        this.iy.setLayoutParams(layoutParams6);
        this.iy.setText(com.byazt.hd.i.st(context, "tt_splash_backup_ad_btn"));
        this.iy.setTextColor(Color.parseColor("#ffffff"));
        this.iy.setTypeface(Typeface.defaultFromStyle(1));
        com.byazt.hd.i.st(context, "tt_splash_ad_backup_btn_bg", this.iy);
        linearLayout.addView(this.iy);
        return linearLayout;
    }

    private void st(GifView gifView) {
        mp mpVar = this.ix.r().get(0);
        if (mpVar != null) {
            com.byazt.va.ix.st(mpVar).to(gifView);
        }
        if (com.byazt.agh.st.k(this.ix)) {
            UpieImageView upieImageView = new UpieImageView(gifView.getContext(), com.byazt.agh.st.lg(this.ix), com.byazt.swv.st.st(this.ix), com.byazt.agh.st.m(this.ix));
            upieImageView.setScaleType(ImageView.ScaleType.FIT_XY);
            com.byazt.agh.st.st(gifView, upieImageView);
        }
    }

    public void st(byte[] bArr, GifView gifView) {
        if (bArr == null || gifView == null) {
            return;
        }
        gifView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        gifView.st(bArr, false);
    }

    public void st(Drawable drawable, GifView gifView) {
        if (drawable == null || gifView == null) {
            return;
        }
        gifView.setImageDrawable(drawable);
    }

    public void st(GifView gifView, zw zwVar, com.byazt.tp.ix ixVar) {
        Drawable st;
        if (ixVar == null) {
            st(gifView);
            return;
        }
        if (ixVar.eb()) {
            st(ixVar.l(), gifView);
            return;
        }
        if (zwVar.r() == null || zwVar.r().get(0) == null) {
            return;
        }
        if (ixVar.st() != null) {
            st = new BitmapDrawable(ixVar.st());
        } else {
            st = com.byazt.iv.g.st(ixVar.l(), zwVar.r().get(0).ix());
        }
        st(st, gifView);
        if (com.byazt.agh.st.k(this.ix)) {
            UpieImageView upieImageView = new UpieImageView(gifView.getContext(), com.byazt.agh.st.lg(this.ix), com.byazt.swv.st.st(this.ix), com.byazt.agh.st.m(this.ix));
            upieImageView.setScaleType(ImageView.ScaleType.FIT_XY);
            com.byazt.agh.st.st(gifView, upieImageView);
        }
    }

    @Override // com.byazt.aji.BackupView
    public void st(View view, boolean z) {
        zw zwVar = this.ix;
        if (zwVar == null || zwVar.u() == null || this.ix.u().st() != 1) {
            return;
        }
        super.st(view, z);
    }
}
