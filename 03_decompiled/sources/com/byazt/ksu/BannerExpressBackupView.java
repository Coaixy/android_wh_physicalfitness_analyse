package com.byazt.ksu;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.autonavi.amap.mapcore.tools.GlMapUtil;
import com.byazt.aji.BackupView;
import com.byazt.aji.NativeExpressView;
import com.byazt.aji.f;
import com.byazt.hd.i;
import com.byazt.hv.dm;
import com.byazt.iv.tp;
import com.byazt.iv.uh;
import com.byazt.jm.eb;
import com.byazt.ka.TTRatingBar;
import com.byazt.tmb.ez;
import com.byazt.tmb.x;
import com.byazt.tmb.zw;
import com.byazt.zg.UpieImageView;
import java.util.Locale;

@com.byazt.od.st(st = {0, 1, 24, 467})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class BannerExpressBackupView extends BackupView {
    public static f[] t = {new f(1, 6.4f, 640, 100), new f(3, 1.2f, 600, 500)};
    public View ax;
    public com.byazt.sv.l e;
    public NativeExpressView ek;
    public f f;
    public TextView g;
    public int iy;
    public ImageView jf;
    public TextView q;

    public BannerExpressBackupView(Context context) {
        super(context);
        this.iy = 1;
        this.st = context;
    }

    private void ix() {
        float l = (this.mi * 1.0f) / tp.l(this.st, 50.0f);
        float f = this.mi * 1.0f;
        int i = this.re;
        if (f / i > 0.21875f) {
            l = (i * 1.0f) / tp.l(this.st, 320.0f);
        }
        View zw = eb.zw(this.st);
        this.ax = zw;
        addView(zw);
        this.jf = (ImageView) this.ax.findViewById(2114387854);
        ImageView imageView = (ImageView) this.ax.findViewById(2114387931);
        this.q = (TextView) this.ax.findViewById(2114387940);
        TextView textView = (TextView) this.ax.findViewById(2114387794);
        TTRatingBar tTRatingBar = (TTRatingBar) this.ax.findViewById(2114387891);
        TextView textView2 = (TextView) this.ax.findViewById(2114387633);
        this.q.setTextSize(2, tp.ix(this.st, r5.getTextSize()) * l);
        textView.setTextSize(2, tp.ix(this.st, textView.getTextSize()) * l);
        textView2.setTextSize(2, tp.ix(this.st, textView2.getTextSize()) * l);
        TextView textView3 = (TextView) this.ax.findViewById(2114387658);
        this.jf.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.ksu.BannerExpressBackupView.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                BannerExpressBackupView.this.eb();
            }
        });
        tp.st(textView3, this.ix, 27, 11);
        com.byazt.va.ix.st(this.ix.nx()).to(imageView);
        this.q.setText(getTitle());
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = (int) (tp.l(this.st, 45.0f) * l);
            layoutParams.height = (int) (tp.l(this.st, 45.0f) * l);
        }
        if (!TextUtils.isEmpty(this.ix.vf())) {
            textView2.setText(this.ix.vf());
        }
        int eb = this.ix.iv() != null ? this.ix.iv().eb() : 4;
        textView.setText(String.format(Locale.getDefault(), "%.1f", Float.valueOf(eb)));
        tTRatingBar.setStarEmptyNum(1);
        tTRatingBar.setStarFillNum(eb);
        tTRatingBar.setStarImageWidth(tp.l(this.st, 15.0f) * l);
        tTRatingBar.setStarImageHeight(tp.l(this.st, 14.0f) * l);
        tTRatingBar.setStarImagePadding(tp.l(this.st, 4.0f));
        tTRatingBar.st();
        st((View) this, true);
        st((View) textView2, true);
    }

    private void k() {
        int i = this.f.st;
        if (i == 2 || i == 3) {
            TextView textView = this.q;
            if (textView != null) {
                textView.setTextColor(-1);
            }
            TextView textView2 = this.g;
            if (textView2 != null) {
                textView2.setTextColor(-1);
            }
        } else {
            TextView textView3 = this.q;
            if (textView3 != null) {
                textView3.setTextColor(-1);
            }
        }
        if (this.jf != null) {
            i.st(getContext(), "tt_dislike_icon_night", this.jf);
        }
    }

    private void l(int i) {
        if (i == 1) {
            k();
            this.ax.setBackgroundColor(0);
        } else {
            l();
            this.ax.setBackgroundColor(-1);
        }
    }

    @Override // com.byazt.aji.BackupView, com.byazt.sr.st
    public void b_(int i) {
        super.b_(i);
        l(i);
    }

    @Override // com.byazt.aji.BackupView
    public void st(View view, int i, x xVar) {
        if (this.ek != null) {
            if (i == 1 || i == 2) {
                View findViewById = this.ax.findViewById(2114387854);
                if (i == 1) {
                    this.ek.getClickListener().ix(findViewById);
                } else {
                    this.ek.getClickCreativeListener().ix(findViewById);
                }
            }
            this.ek.st(view, i, xVar, -1);
        }
    }

    private void l() {
        int i = this.f.st;
        if (i != 2 && i != 3) {
            TextView textView = this.q;
            if (textView != null) {
                textView.setTextColor(Color.parseColor("#FF333333"));
            }
            if (this.jf != null) {
                i.st(getContext(), "tt_dislike_icon", this.jf);
                return;
            }
            return;
        }
        TextView textView2 = this.q;
        if (textView2 != null) {
            textView2.setTextColor(Color.parseColor("#FFAEAEAE"));
        }
        TextView textView3 = this.g;
        if (textView3 != null) {
            textView3.setTextColor(Color.parseColor("#3E3E3E"));
        }
        if (this.jf != null) {
            this.jf.setImageDrawable(eb.rt(this.st));
        }
    }

    public void st(zw zwVar, NativeExpressView nativeExpressView, com.byazt.sv.l lVar) {
        setBackgroundColor(-1);
        this.ix = zwVar;
        this.ek = nativeExpressView;
        this.e = lVar;
        this.eb = "banner_ad";
        nativeExpressView.addView(this, new ViewGroup.LayoutParams(-2, -2));
        int sl = uh.sl(this.ix);
        this.dm = sl;
        ix(sl);
        st();
        l(dm.iy().ja());
    }

    private void st() {
        this.f = st(this.ek.getExpectExpressWidth(), this.ek.getExpectExpressHeight());
        if (this.ek.getExpectExpressWidth() > 0 && this.ek.getExpectExpressHeight() > 0) {
            this.re = tp.l(this.st, this.ek.getExpectExpressWidth());
            this.mi = tp.l(this.st, this.ek.getExpectExpressHeight());
        } else {
            int k = tp.k(this.st);
            this.re = k;
            this.mi = Float.valueOf(k / this.f.l).intValue();
        }
        int i = this.re;
        if (i > 0 && i > tp.k(this.st)) {
            this.re = tp.k(this.st);
            this.mi = Float.valueOf(this.mi * (tp.k(this.st) / this.re)).intValue();
        }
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
        f fVar = this.f;
        int i2 = fVar.st;
        if (i2 != 1 && i2 == 3) {
            st(fVar);
        } else {
            ix();
        }
    }

    private void st(ImageView imageView) {
        com.byazt.va.ix.st(this.ix.r().get(0)).to(imageView);
        if (com.byazt.agh.st.k(this.ix)) {
            UpieImageView upieImageView = new UpieImageView(imageView.getContext(), com.byazt.agh.st.lg(this.ix), com.byazt.swv.st.st(this.ix), com.byazt.agh.st.m(this.ix));
            upieImageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            com.byazt.agh.st.st(imageView, upieImageView);
        }
    }

    private void st(f fVar) {
        float l = (this.mi * 1.0f) / tp.l(this.st, 250.0f);
        View gu = eb.gu(this.st);
        this.ax = gu;
        addView(gu);
        FrameLayout frameLayout = (FrameLayout) this.ax.findViewById(2114387772);
        this.jf = (ImageView) this.ax.findViewById(2114387854);
        ImageView imageView = (ImageView) this.ax.findViewById(2114387936);
        ImageView imageView2 = (ImageView) this.ax.findViewById(2114387931);
        this.q = (TextView) this.ax.findViewById(2114387940);
        this.g = (TextView) this.ax.findViewById(2114387920);
        TextView textView = (TextView) this.ax.findViewById(2114387927);
        TextView textView2 = (TextView) this.ax.findViewById(2114387633);
        tp.st((TextView) this.ax.findViewById(2114387658), this.ix);
        LinearLayout linearLayout = (LinearLayout) this.ax.findViewById(2114387871);
        ViewGroup.LayoutParams layoutParams = imageView2.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = (int) (tp.l(this.st, 45.0f) * l);
            layoutParams.height = (int) (tp.l(this.st, 45.0f) * l);
        }
        this.q.setTextSize(2, tp.ix(this.st, r8.getTextSize()) * l);
        this.g.setTextSize(2, tp.ix(this.st, r8.getTextSize()) * l);
        textView.setTextSize(2, tp.ix(this.st, textView.getTextSize()) * l);
        textView2.setTextSize(2, tp.ix(this.st, textView2.getTextSize()) * l);
        try {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) linearLayout.getLayoutParams();
            float f = l - 1.0f;
            if (f > 0.0f) {
                layoutParams2.topMargin = tp.l(this.st, f * 8.0f);
            }
            ((RelativeLayout.LayoutParams) textView2.getLayoutParams()).setMargins(0, (int) (tp.l(this.st, 16.0f) * l), 0, 0);
        } catch (Throwable unused) {
        }
        this.jf.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.ksu.BannerExpressBackupView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                BannerExpressBackupView.this.eb();
            }
        });
        int l2 = tp.l(this.st, 15.0f);
        tp.st(this.jf, l2, l2, l2, l2);
        if (ez.ek(this.ix) != null) {
            View st = st(this.ek);
            if (st != null) {
                int i = (this.re * 406) / 600;
                FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(i, (i * 9) / 16);
                int i2 = fVar.ix;
                if (i2 == 1) {
                    int i3 = (this.re * 406) / 600;
                    layoutParams3 = new FrameLayout.LayoutParams(i3, (i3 * 9) / 16);
                } else if (i2 == 2) {
                    layoutParams3 = new FrameLayout.LayoutParams(-1, -1);
                } else if (i2 == 3) {
                    int i4 = (this.mi * 188) / 260;
                    layoutParams3 = new FrameLayout.LayoutParams((i4 * 16) / 9, i4);
                } else if (i2 == 4) {
                    int i5 = (this.re * GlMapUtil.DEVICE_DISPLAY_DPI_XHIGH) / 690;
                    layoutParams3 = new FrameLayout.LayoutParams(i5, (i5 * 9) / 16);
                }
                layoutParams3.gravity = 17;
                frameLayout.addView(st, 0, layoutParams3);
                tp.st((View) imageView, 8);
            } else {
                st(imageView);
                tp.st((View) imageView, 0);
            }
        } else {
            st(imageView);
            tp.st((View) imageView, 0);
        }
        com.byazt.va.ix.st(this.ix.nx()).to(imageView2);
        textView.setText(getNameOrSource());
        this.q.setText(String.format(Locale.getDefault(), "%s提供的广告", getNameOrSource()));
        this.g.setText(getDescription());
        if (!TextUtils.isEmpty(this.ix.vf())) {
            textView2.setText(this.ix.vf());
        }
        st((View) this, true);
        st((View) textView2, true);
        st(frameLayout);
    }

    private f st(int i, int i2) {
        try {
            return ((double) i2) >= Math.floor((((double) i) * 300.0d) / 600.0d) ? t[1] : t[0];
        } catch (Throwable unused) {
            return t[0];
        }
    }
}
