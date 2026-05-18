package com.byazt.yt;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.byazt.hd.i;
import com.byazt.ipt.TTBaseVideoActivity;
import com.byazt.iv.tp;
import com.byazt.ka.TTRatingBar;
import com.byazt.ka.TTRoundRectImageView;
import com.byazt.tmb.mp;
import com.byazt.tmb.zw;

@com.byazt.od.st(st = {0, 1, 66, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {
    public final TTBaseVideoActivity dm;
    public TextView eb;
    public TTRoundRectImageView ix;
    public TTRatingBar k;
    public TextView l;
    public zw lg;
    public int m;
    public TextView mi;
    public TextView re;
    public LinearLayout st;
    public boolean v;

    public st(TTBaseVideoActivity tTBaseVideoActivity) {
        this.dm = tTBaseVideoActivity;
    }

    private void eb() {
        this.st = (LinearLayout) this.dm.findViewById(2114387739);
        this.ix = (TTRoundRectImageView) this.dm.findViewById(2114387773);
        this.l = (TextView) this.dm.findViewById(2114387645);
        this.k = (TTRatingBar) this.dm.findViewById(2114387779);
        this.eb = (TextView) this.dm.findViewById(2114387782);
        this.re = (TextView) this.dm.findViewById(2114387864);
        this.mi = (TextView) this.dm.findViewById(2114387709);
        TTRatingBar tTRatingBar = this.k;
        if (tTRatingBar != null) {
            tTRatingBar.setStarEmptyNum(1);
            this.k.setStarFillNum(4);
            this.k.setStarImageWidth(tp.l(this.dm, 16.0f));
            this.k.setStarImageHeight(tp.l(this.dm, 16.0f));
            this.k.setStarImagePadding(tp.l(this.dm, 4.0f));
            this.k.st();
        }
    }

    private void re() {
        TTRoundRectImageView tTRoundRectImageView;
        if (this.m == 1 && (tTRoundRectImageView = this.ix) != null) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) tTRoundRectImageView.getLayoutParams();
            layoutParams.setMargins(0, tp.l(this.dm, 50.0f), 0, 0);
            this.ix.setLayoutParams(layoutParams);
        }
    }

    public void ix() {
        String valueOf;
        if (this.ix != null) {
            mp nx = this.lg.nx();
            if (nx == null || TextUtils.isEmpty(nx.st())) {
                i.st((Context) this.dm, "tt_ad_logo_small", (ImageView) this.ix);
            } else {
                com.byazt.va.ix.st(nx).to(this.ix);
            }
        }
        if (this.l != null) {
            if (this.lg.iv() == null || TextUtils.isEmpty(this.lg.iv().l())) {
                this.l.setText(this.lg.af());
            } else {
                this.l.setText(this.lg.iv().l());
            }
        }
        if (this.eb != null) {
            int re = this.lg.iv() != null ? this.lg.iv().re() : 6870;
            String st = i.st(this.dm, "tt_comment_num_backup");
            if (re > 10000) {
                valueOf = (re / 10000) + "万";
            } else {
                valueOf = String.valueOf(re);
            }
            this.eb.setText(String.format(st, valueOf));
        }
        TextView textView = this.mi;
        if (textView != null) {
            tp.st(textView, this.lg);
        }
    }

    public String k() {
        zw zwVar = this.lg;
        return zwVar == null ? "立即下载" : TextUtils.isEmpty(zwVar.vf()) ? this.lg.hb() != 4 ? "查看详情" : "立即下载" : this.lg.vf();
    }

    public void l() {
        tp.st((View) this.st, 8);
    }

    public void st(zw zwVar) {
        if (this.v) {
            return;
        }
        this.v = true;
        this.lg = zwVar;
        this.m = zwVar.br();
        eb();
        ix();
        st(k());
        re();
    }

    public void st(com.byazt.rv.ix ixVar) {
        tp.st(this.st, new View.OnClickListener() { // from class: com.byazt.yt.st.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
            }
        }, "TTBaseVideoActivity#mLLEndCardBackup");
        TextView textView = this.re;
        if (textView != null) {
            textView.setOnClickListener(ixVar);
            this.re.setOnTouchListener(ixVar);
        }
    }

    public void st() {
        tp.st((View) this.st, 0);
        zw zwVar = this.lg;
        if (zwVar == null || zwVar.po() == 100.0f) {
            return;
        }
        tp.st((View) this.k, 8);
        tp.st((View) this.eb, 8);
    }

    public void st(String str) {
        TextView textView;
        if (TextUtils.isEmpty(str) || (textView = this.re) == null) {
            return;
        }
        textView.setText(str);
    }
}
