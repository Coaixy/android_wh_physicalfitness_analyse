package com.byazt.ac;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.byazt.gnl.k;
import com.byazt.hd.ax;
import com.byazt.iv.tp;
import com.byazt.nf.v;
import com.byazt.o.re;
import com.byazt.r.l;
import com.byazt.sq.NativeVideoTsView;
import com.byazt.tmb.ez;
import com.byazt.tmb.zw;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_AVPTS_DIFF_LIST, 969})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class NativeVideoView extends NativeVideoTsView implements l.st {
    public boolean i;
    public st ix;
    public k jf;
    public int st;

    public NativeVideoView(Context context) {
        super(context);
        l lVar = this.eb;
        if (lVar != null) {
            lVar.st(true);
        }
        this.g.set(true);
        setNeedNativeVideoPlayBtnVisible(false);
        setEnableBlur(true);
    }

    @Override // com.byazt.sq.NativeVideoTsView
    public void B_() {
        super.B_();
    }

    @Override // com.byazt.sq.NativeVideoTsView, com.byazt.sq.k.st
    public void C_() {
        tp.st((View) this.m, 8);
        super.C_();
    }

    public void M_() {
        st stVar = this.ix;
        if (stVar != null) {
            stVar.dm();
            tp.st((View) this.m, 8);
        }
    }

    public void dm() {
        st stVar = this.ix;
        if (stVar != null) {
            stVar.re();
        }
    }

    @Override // com.byazt.sq.NativeVideoTsView
    public void eb() {
        super.eb();
        tp.st((View) this.m, 0);
    }

    @Override // com.byazt.sq.NativeVideoTsView, com.byazt.r.l.st
    public void ix(long j, int i) {
        super.ix(j, i);
        tp.st((View) this.m, 0);
    }

    @Override // com.byazt.sq.NativeVideoTsView
    public void k() {
        l lVar = this.eb;
        if (lVar == null) {
            B_();
        } else if ((lVar instanceof com.byazt.sq.k) && !iy()) {
            ((com.byazt.sq.k) this.eb).zw();
        }
        if (this.eb == null || !this.g.get()) {
            return;
        }
        this.g.set(false);
        mi();
        if (!ek()) {
            if (this.eb.g()) {
                tp.st((View) this.m, 0);
                return;
            }
            ax.st("NativeVideoAdView", "attachTask.......mRlImgCover.....VISIBLE");
            sl();
            tp.st((View) this.m, 0);
            return;
        }
        tp.st((View) this.m, 0);
        ImageView imageView = this.sl;
        if (imageView != null) {
            tp.st((View) imageView, 8);
        }
        if (ez.ek(this.k) == null) {
            ax.k("NativeVideoAdView", "attachTask materialMeta.getVideo() is null !!");
            return;
        }
        re st = ez.st(4, this.k);
        st.setCid(this.k.yj());
        st.setWidth(this.re.getWidth());
        st.setHeight(this.re.getHeight());
        st.setLogExtra(this.k.oe());
        this.k.nh(this.st);
        st.setPlayerType(this.st);
        st.setAudio(v.st(this.k));
        st.setCurrent(this.eb.v());
        st.setQuiet(this.eb.q());
        ((com.byazt.sq.k) this.eb).k(this.st);
        ((com.byazt.sq.k) this.eb).ix(this.k);
        st(st);
        this.eb.l(false);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        k kVar = this.jf;
        if (kVar == null) {
            super.onMeasure(i, i2);
        } else {
            int[] st = kVar.st(i, i2);
            super.onMeasure(st[0], st[1]);
        }
    }

    @Override // com.byazt.sq.NativeVideoTsView, android.view.View
    public void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        if (!this.i && i == 8) {
            eb();
        }
    }

    public void setExtraMap(Map<String, Object> map) {
        l lVar = this.eb;
        if (lVar != null) {
            lVar.ix(map);
        }
    }

    @Override // com.byazt.sq.NativeVideoTsView
    public void setIsAutoPlay(boolean z) {
        super.setIsAutoPlay(z);
        tp.st((View) this.m, 0);
    }

    public void setLp(boolean z) {
        this.i = z;
    }

    public void setPlayerType(int i) {
        this.st = i;
    }

    @Override // com.byazt.sq.NativeVideoTsView
    public l st(Context context, ViewGroup viewGroup, zw zwVar, String str, boolean z, boolean z2, boolean z3) {
        st stVar = new st(context, viewGroup, zwVar, str, z, z2, z3);
        this.ix = stVar;
        return stVar;
    }

    public void st(boolean z, boolean z2) {
        sl();
        tp.st((View) this.m, 0);
        tp.st((View) this.t, z ? 0 : 8);
        tp.st((View) this.v, z2 ? 0 : 8);
    }

    @Override // com.byazt.sq.NativeVideoTsView
    public boolean st(long j, boolean z, boolean z2) {
        this.re.setVisibility(0);
        if (this.eb == null) {
            this.eb = new com.byazt.sq.k(getContext(), this.mi, this.k, this.ek, false, false);
        }
        if (t() || this.lg) {
            st(this.l, 25, ez.ix(this.k));
        }
        return false;
    }

    public void st(k kVar) {
        this.jf = kVar;
    }
}
