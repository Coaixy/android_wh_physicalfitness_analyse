package com.byazt.xb;

import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.byazt.ax.sl;
import com.byazt.hd.i;
import com.byazt.ipt.TTBaseVideoActivity;
import com.byazt.iv.tp;
import com.byazt.ka.TTRatingBar;
import com.byazt.ka.TTRoundRectImageView;
import com.byazt.tmb.mp;
import com.byazt.tmb.zw;
import com.hihonor.adsdk.base.c;
import java.util.concurrent.atomic.AtomicBoolean;

@com.byazt.od.st(st = {0, 1, 223, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l extends ix {
    public int ax;
    public TTRoundRectImageView e;
    public final AtomicBoolean ek;
    public TextView f;
    public TTRatingBar g;
    public FrameLayout i;
    public TextView iy;
    public FrameLayout jf;
    public TextView q;

    public l(TTBaseVideoActivity tTBaseVideoActivity, zw zwVar, boolean z) {
        super(tTBaseVideoActivity, zwVar, z);
        this.ax = 0;
        this.ek = new AtomicBoolean(false);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:0|1|(1:3)|4|(2:5|6)|(2:10|(7:12|13|14|15|(1:18)|19|(1:21)(4:23|(2:25|(1:(1:28)(1:(1:30))))(2:36|(2:38|(2:46|(1:(1:51)(1:(1:53))))(1:(1:43)(1:(1:45)))))|(1:34)|35)))|58|13|14|15|(1:18)|19|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0040, code lost:
    
        r0 = false;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0046 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x004e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.lang.String dm() {
        /*
            r7 = this;
            com.byazt.ipt.TTBaseVideoActivity r0 = r7.ix
            java.lang.String r0 = com.byazt.iv.uh.st(r0)
            if (r0 != 0) goto La
            java.lang.String r0 = ""
        La:
            r1 = 1
            r2 = 0
            java.util.Locale r3 = java.util.Locale.CHINESE     // Catch: java.lang.Throwable -> L3f
            java.lang.String r3 = r3.getLanguage()     // Catch: java.lang.Throwable -> L3f
            boolean r3 = r0.equals(r3)     // Catch: java.lang.Throwable -> L3f
            if (r3 != 0) goto L33
            java.util.Locale r3 = java.util.Locale.CHINA     // Catch: java.lang.Throwable -> L3f
            java.lang.String r3 = r3.getLanguage()     // Catch: java.lang.Throwable -> L3f
            boolean r3 = r0.equals(r3)     // Catch: java.lang.Throwable -> L3f
            if (r3 != 0) goto L33
            java.util.Locale r3 = java.util.Locale.TRADITIONAL_CHINESE     // Catch: java.lang.Throwable -> L3f
            java.lang.String r3 = r3.getLanguage()     // Catch: java.lang.Throwable -> L3f
            boolean r3 = r0.equals(r3)     // Catch: java.lang.Throwable -> L3f
            if (r3 == 0) goto L31
            goto L33
        L31:
            r3 = r2
            goto L34
        L33:
            r3 = r1
        L34:
            java.util.Locale r4 = java.util.Locale.ENGLISH     // Catch: java.lang.Throwable -> L40
            java.lang.String r4 = r4.getLanguage()     // Catch: java.lang.Throwable -> L40
            boolean r0 = r0.equals(r4)     // Catch: java.lang.Throwable -> L40
            goto L41
        L3f:
            r3 = r1
        L40:
            r0 = r2
        L41:
            java.lang.String r4 = "下载"
            if (r3 == 0) goto L46
            goto L4a
        L46:
            if (r0 == 0) goto L4a
            java.lang.String r4 = "Install"
        L4a:
            com.byazt.tmb.zw r5 = r7.l
            if (r5 != 0) goto L4f
            return r4
        L4f:
            java.lang.String r5 = r5.vf()
            boolean r5 = android.text.TextUtils.isEmpty(r5)
            if (r5 == 0) goto L6c
            com.byazt.tmb.zw r1 = r7.l
            int r1 = r1.hb()
            r2 = 4
            if (r1 == r2) goto La9
            if (r3 == 0) goto L67
            java.lang.String r4 = "查看"
            goto La9
        L67:
            if (r0 == 0) goto La9
            java.lang.String r4 = "View"
            goto La9
        L6c:
            com.byazt.tmb.zw r4 = r7.l
            java.lang.String r4 = r4.vf()
            if (r4 == 0) goto La9
            boolean r5 = com.byazt.iv.uh.lg(r4)
            if (r5 == 0) goto L8f
            int r5 = r4.length()
            r6 = 2
            if (r5 <= r6) goto L8f
            if (r3 == 0) goto L88
            java.lang.String r4 = r7.st(r1)
            goto La9
        L88:
            if (r0 == 0) goto La9
            java.lang.String r4 = r7.st(r2)
            goto La9
        L8f:
            boolean r5 = com.byazt.iv.uh.lg(r4)
            if (r5 != 0) goto La9
            int r5 = r4.length()
            r6 = 7
            if (r5 <= r6) goto La9
            if (r3 == 0) goto La3
            java.lang.String r4 = r7.st(r1)
            goto La9
        La3:
            if (r0 == 0) goto La9
            java.lang.String r4 = r7.st(r2)
        La9:
            if (r0 == 0) goto Lc8
            boolean r0 = com.byazt.iv.uh.lg(r4)
            if (r0 != 0) goto Lc8
            android.widget.TextView r0 = r7.q
            android.view.ViewGroup$LayoutParams r0 = r0.getLayoutParams()
            android.widget.LinearLayout$LayoutParams r0 = (android.widget.LinearLayout.LayoutParams) r0
            com.byazt.ipt.TTBaseVideoActivity r1 = r7.ix
            r2 = 1082130432(0x40800000, float:4.0)
            int r1 = com.byazt.iv.tp.l(r1, r2)
            r0.bottomMargin = r1
            android.widget.TextView r1 = r7.q
            r1.setLayoutParams(r0)
        Lc8:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.xb.l.dm():java.lang.String");
    }

    private void eb() {
        TextView textView = this.q;
        if (textView != null) {
            textView.setText(this.l.n() == 3 ? dm() : ix());
        }
    }

    private void k() {
        String valueOf;
        if (this.f == null) {
            return;
        }
        int re = this.l.iv() != null ? this.l.iv().re() : 6870;
        if (re > 10000) {
            valueOf = (re / 10000) + "万";
        } else {
            valueOf = String.valueOf(re);
        }
        this.f.setText(String.format("%1$s个评分", valueOf));
    }

    private void l() {
        if (this.e != null) {
            mp nx = this.l.nx();
            if (nx == null || TextUtils.isEmpty(nx.st())) {
                i.st((Context) this.ix, "tt_ad_logo_small", (ImageView) this.e);
            } else {
                com.byazt.va.ix.st(nx).to(this.e);
            }
        }
        if (this.iy != null) {
            if (this.k != 1 || this.l.iv() == null || TextUtils.isEmpty(this.l.iv().l())) {
                this.iy.setText(this.l.af());
            } else {
                this.iy.setText(this.l.iv().l());
            }
        }
    }

    private void mi() {
        if (this.l.n() == 3) {
            int[] iArr = {Color.parseColor("#0070FF")};
            int l = tp.l(this.ix, 17.0f);
            int parseColor = Color.parseColor("#80000000");
            sl.st((LinearLayout) this.ix.findViewById(2114387898), new sl.st().st(iArr[0]).ix(parseColor).st(iArr).l(l).k(0).eb(tp.l(this.ix, 3.0f)));
        }
    }

    private void re() {
        if (this.k == 1) {
            TextView textView = this.iy;
            if (textView != null) {
                textView.setMaxWidth(tp.l(this.ix, 153.0f));
            }
        } else {
            TextView textView2 = this.iy;
            if (textView2 != null) {
                textView2.setMaxWidth(tp.l(this.ix, 404.0f));
            }
        }
        if (this.re) {
            return;
        }
        tp.st((View) this.dm, 0);
    }

    public String ix() {
        zw zwVar = this.l;
        return zwVar == null ? "立即下载" : TextUtils.isEmpty(zwVar.vf()) ? this.l.hb() != 4 ? "查看详情" : "立即下载" : this.l.vf();
    }

    @Override // com.byazt.xb.ix
    public void st() {
        FrameLayout frameLayout;
        super.st();
        this.dm = (RelativeLayout) this.ix.findViewById(2114387649);
        this.e = (TTRoundRectImageView) this.ix.findViewById(2114387793);
        this.iy = (TextView) this.ix.findViewById(2114387875);
        this.f = (TextView) this.ix.findViewById(2114387630);
        this.q = (TextView) this.ix.findViewById(2114387830);
        TTRatingBar tTRatingBar = (TTRatingBar) this.ix.findViewById(2114387609);
        this.g = tTRatingBar;
        if (tTRatingBar != null) {
            tTRatingBar.setStarEmptyNum(1);
            this.g.setStarFillNum(4);
            this.g.setStarImageWidth(tp.l(this.ix, 15.0f));
            this.g.setStarImageHeight(tp.l(this.ix, 14.0f));
            this.g.setStarImagePadding(tp.l(this.ix, 4.0f));
            this.g.st();
        }
        this.m = (TextView) this.ix.findViewById(2114387658);
        this.lg = (FrameLayout) this.ix.findViewById(2114387642);
        this.jf = (FrameLayout) this.ix.findViewById(2114387964);
        this.i = (FrameLayout) this.ix.findViewById(2114387925);
        tp.st(this.m, this.l);
        try {
            if (this.k == 2 && this.l.n() == 1 && (this.q.getLayoutParams() instanceof RelativeLayout.LayoutParams)) {
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.q.getLayoutParams();
                layoutParams.height = tp.l(this.ix, 55.0f);
                layoutParams.topMargin = tp.l(this.ix, 20.0f);
                this.q.setLayoutParams(layoutParams);
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.dm.getLayoutParams();
                layoutParams2.bottomMargin = tp.l(this.ix, 12.0f);
                this.dm.setLayoutParams(layoutParams2);
            }
        } catch (Throwable unused) {
        }
        if (this.l.n() == 1 && (frameLayout = this.lg) != null && (frameLayout.getLayoutParams() instanceof RelativeLayout.LayoutParams)) {
            RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) this.lg.getLayoutParams();
            int k = tp.k((Context) this.ix);
            layoutParams3.width = k;
            int i = (k * 9) / 16;
            layoutParams3.height = i;
            this.lg.setLayoutParams(layoutParams3);
            this.ax = (tp.eb((Context) this.ix) - i) / 2;
        }
        l();
        k();
        eb();
        re();
        mi();
        v();
    }

    @Override // com.byazt.xb.ix
    public void ix(int i) {
        int i2;
        if (this.dm == null || (i2 = this.t) == -1 || i != i2 || this.ek.getAndSet(true)) {
            return;
        }
        tp.st((View) this.dm, 0);
        Keyframe ofFloat = Keyframe.ofFloat(0.0f, 0.0f);
        Keyframe ofFloat2 = Keyframe.ofFloat(0.65f, 1.0f);
        Keyframe ofFloat3 = Keyframe.ofFloat(0.765f, 0.9f);
        Keyframe ofFloat4 = Keyframe.ofFloat(0.88f, 1.0f);
        Keyframe ofFloat5 = Keyframe.ofFloat(0.95f, 0.95f);
        Keyframe ofFloat6 = Keyframe.ofFloat(1.0f, 1.0f);
        ObjectAnimator ofPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(this.dm, PropertyValuesHolder.ofKeyframe("scaleX", ofFloat, ofFloat2, ofFloat3, ofFloat4, ofFloat5, ofFloat6), PropertyValuesHolder.ofKeyframe("scaleY", ofFloat, ofFloat2, ofFloat3, ofFloat4, ofFloat5, ofFloat6));
        ofPropertyValuesHolder.setDuration(1000L);
        ofPropertyValuesHolder.start();
    }

    private String st(boolean z) {
        zw zwVar = this.l;
        if (zwVar == null) {
            return null;
        }
        return z ? zwVar.hb() == 4 ? c.g1.hnadsa : "查看" : zwVar.hb() == 4 ? "Install" : "View";
    }

    @Override // com.byazt.xb.ix
    public void st(com.byazt.rv.ix ixVar, com.byazt.rv.ix ixVar2) {
        if (this.l == null) {
            return;
        }
        tp.st((View) this.q, (View.OnClickListener) ixVar, (String) null);
        tp.st((View) this.q, (View.OnTouchListener) ixVar, (String) null);
        st((View.OnTouchListener) ixVar2);
        st((View.OnClickListener) ixVar2);
        if (this.l.n() == 1) {
            FrameLayout frameLayout = this.jf;
            if (frameLayout != null) {
                tp.st((View) frameLayout, 0);
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.jf.getLayoutParams();
                layoutParams.height = this.ax;
                this.jf.setLayoutParams(layoutParams);
            }
            FrameLayout frameLayout2 = this.i;
            if (frameLayout2 != null) {
                tp.st((View) frameLayout2, 0);
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.i.getLayoutParams();
                layoutParams2.height = this.ax;
                this.i.setLayoutParams(layoutParams2);
            }
        }
    }

    private void st(View.OnTouchListener onTouchListener) {
        tp.st(this.dm, onTouchListener, "TTBaseVideoActivity#mRlDownloadBar");
        tp.st(this.iy, onTouchListener, "TTBaseVideoActivity#mTvAppName");
        tp.st(this.e, onTouchListener, "TTBaseVideoActivity#mIvIcon");
        tp.st(this.f, onTouchListener, "TTBaseVideoActivity#mTvCommentVertical");
        tp.st(this.g, onTouchListener, "TTBaseVideoActivity#mRbScore");
        tp.st(this.lg, onTouchListener, "TTBaseVideoActivity#mVideoNativeFrame");
        tp.st(this.jf, onTouchListener, "TTBaseVideoActivity#mClickUpperNonContentArea");
        tp.st(this.i, onTouchListener, "TTBaseVideoActivity#mClickLowerNonContentArea");
    }

    private void st(View.OnClickListener onClickListener) {
        tp.st(this.dm, onClickListener, "TTBaseVideoActivity#mRlDownloadBar");
        tp.st(this.iy, onClickListener, "TTBaseVideoActivity#mTvAppName");
        tp.st(this.e, onClickListener, "TTBaseVideoActivity#mIvIcon");
        tp.st(this.f, onClickListener, "TTBaseVideoActivity#mTvCommentVertical");
        tp.st(this.g, onClickListener, "TTBaseVideoActivity#mRbScore");
        tp.st(this.lg, onClickListener, "TTBaseVideoActivity#mVideoNativeFrame");
        tp.st(this.jf, onClickListener, "TTBaseVideoActivity#mClickUpperNonContentArea");
        tp.st(this.i, onClickListener, "TTBaseVideoActivity#mClickLowerNonContentArea");
    }
}
