package com.byazt.xb;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.DownloadListener;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.byazt.hd.i;
import com.byazt.hv.jf;
import com.byazt.ipt.TTBaseVideoActivity;
import com.byazt.iv.tp;
import com.byazt.iv.uh;
import com.byazt.kl.v;
import com.byazt.tmb.mp;
import com.byazt.tmb.zw;
import com.byazt.zg.UpieImageView;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 223, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix {
    public RelativeLayout dm;
    public final float eb;
    public final TTBaseVideoActivity ix;
    public final int k;
    public final zw l;
    public FrameLayout lg;
    public TextView m;
    public ViewGroup mi;
    public final boolean re;
    public TextView sl;
    public final String st;
    public int t = 3;
    public RelativeLayout v;

    public ix(TTBaseVideoActivity tTBaseVideoActivity, zw zwVar, boolean z) {
        this.ix = tTBaseVideoActivity;
        this.l = zwVar;
        this.k = zwVar.br();
        this.eb = zwVar.po();
        this.re = z;
        this.st = z ? "rewarded_video" : "fullscreen_interstitial_ad";
    }

    public String ax() {
        return uh.g(this.l);
    }

    public void e() {
        zw zwVar = this.l;
        String ht = zwVar != null ? zwVar.ht() : null;
        if (this.m == null || !TextUtils.isEmpty(ht)) {
            return;
        }
        i.st(this.ix, "tt_ad_logo_backup", this.m);
    }

    public void eb(int i) {
        tp.st((View) this.m, i);
    }

    public String ek() {
        return uh.jf(this.l);
    }

    public void ix(int i) {
    }

    public void k(int i) {
    }

    public void l(int i) {
    }

    public void m() {
    }

    public void re(int i) {
        tp.st((View) this.dm, i);
    }

    public FrameLayout sl() {
        return this.lg;
    }

    public void st(DownloadListener downloadListener) {
    }

    public RelativeLayout t() {
        return this.dm;
    }

    public void v() {
        if (this.re) {
            int vz = this.l.vz();
            this.t = vz;
            if (vz == -200) {
                v ix = jf.ix();
                StringBuilder sb = new StringBuilder();
                sb.append(uh.sl(this.l));
                this.t = ix.v(sb.toString());
            }
            if (this.t == -1) {
                tp.st((View) this.dm, 0);
            }
        }
    }

    public void l(boolean z) {
        this.ix.y().getWidgetFrameContainer().setVisibility(z ? 0 : 8);
    }

    public void st(com.byazt.rv.ix ixVar, com.byazt.rv.ix ixVar2) {
    }

    public void st() {
        ViewGroup viewGroup = (ViewGroup) this.ix.findViewById(2114387959);
        this.mi = viewGroup;
        if (viewGroup != null) {
            viewGroup.setBackgroundColor(-16777216);
        }
        com.byazt.ox.dm.st(this.mi);
    }

    public void st(ImageView imageView, UpieImageView upieImageView) {
        List<mp> r = this.l.r();
        if (r == null || r.size() <= 0) {
            return;
        }
        com.byazt.va.ix.st(r.get(0)).to(imageView);
        if (com.byazt.agh.st.k(this.l)) {
            com.byazt.agh.st.st(imageView, upieImageView);
        }
    }
}
