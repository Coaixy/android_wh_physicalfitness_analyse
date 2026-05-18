package com.byazt.xb;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.byazt.hd.i;
import com.byazt.ipt.TTBaseVideoActivity;
import com.byazt.iv.tp;
import com.byazt.ka.RatioImageView;
import com.byazt.ka.TTRatingBar;
import com.byazt.ka.TTRoundRectImageView;
import com.byazt.tmb.mp;
import com.byazt.tmb.zw;
import com.byazt.zg.UpieImageView;

@com.byazt.od.st(st = {0, 1, 223, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class re extends ix {
    public RatioImageView ax;
    public TextView e;
    public TTRoundRectImageView ek;
    public TextView f;
    public TextView g;
    public TextView iy;
    public UpieImageView jf;
    public TTRatingBar q;

    public re(TTBaseVideoActivity tTBaseVideoActivity, zw zwVar, boolean z) {
        super(tTBaseVideoActivity, zwVar, z);
    }

    private void ix() {
        mp nx;
        tp.st((TextView) this.ix.findViewById(2114387658), this.l);
        if (this.ax != null) {
            int lx = this.l.lx();
            if (lx == 3) {
                this.ax.setRatio(1.91f);
            } else if (lx != 33) {
                this.ax.setRatio(0.56f);
            } else {
                this.ax.setRatio(1.0f);
            }
            st(this.ax, this.jf);
        }
        if (this.ek != null && (nx = this.l.nx()) != null) {
            com.byazt.va.ix.st(nx).to(this.ek);
        }
        TextView textView = this.e;
        if (textView != null) {
            textView.setText(ax());
        }
        TextView textView2 = this.iy;
        if (textView2 != null) {
            textView2.setText(ek());
        }
        l();
        k();
    }

    private void k() {
        String valueOf;
        if (this.f == null) {
            return;
        }
        int re = this.l.iv() != null ? this.l.iv().re() : 6870;
        String st = i.st(this.ix, "tt_comment_num_backup");
        if (re > 10000) {
            valueOf = (re / 10000) + "万";
        } else {
            valueOf = String.valueOf(re);
        }
        this.f.setText(String.format(st, valueOf));
    }

    private void l() {
        TTRatingBar tTRatingBar = this.q;
        if (tTRatingBar == null) {
            return;
        }
        tTRatingBar.setStarEmptyNum(1);
        this.q.setStarFillNum(4);
        this.q.setStarImageWidth(tp.l(this.ix, 16.0f));
        this.q.setStarImageHeight(tp.l(this.ix, 16.0f));
        this.q.setStarImagePadding(tp.l(this.ix, 4.0f));
        this.q.st();
    }

    @Override // com.byazt.xb.ix
    public void st() {
        super.st();
        this.lg = (FrameLayout) this.mi.findViewById(2114387642);
        this.ax = (RatioImageView) this.mi.findViewById(2114387766);
        this.ek = (TTRoundRectImageView) this.mi.findViewById(2114387722);
        this.e = (TextView) this.mi.findViewById(2114387702);
        this.iy = (TextView) this.mi.findViewById(2114387934);
        this.f = (TextView) this.mi.findViewById(2114387789);
        this.g = (TextView) this.mi.findViewById(2114387962);
        this.q = (TTRatingBar) this.mi.findViewById(2114387787);
        if (com.byazt.agh.st.k(this.l)) {
            UpieImageView upieImageView = new UpieImageView(this.ax.getContext(), com.byazt.agh.st.lg(this.l), com.byazt.swv.st.st(this.l), com.byazt.agh.st.m(this.l));
            this.jf = upieImageView;
            upieImageView.setScaleType(ImageView.ScaleType.FIT_XY);
        }
        ix();
    }

    @Override // com.byazt.xb.ix
    public void st(com.byazt.rv.ix ixVar, com.byazt.rv.ix ixVar2) {
        st(this.g, ixVar, ixVar);
        st(this.ax, ixVar2, ixVar2);
        st(this.ek, ixVar2, ixVar2);
        st(this.e, ixVar2, ixVar2);
        st(this.iy, ixVar2, ixVar2);
        st(this.f, ixVar2, ixVar2);
        st(this.q, ixVar2, ixVar2);
        st(this.jf, ixVar2, ixVar2);
    }

    public void st(View view, com.byazt.rv.ix ixVar, View.OnTouchListener onTouchListener) {
        if (view == null || this.ix == null) {
            return;
        }
        view.setOnTouchListener(onTouchListener);
        view.setOnClickListener(ixVar);
    }
}
