package com.byazt.li;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import com.byazt.li.RecyclerView;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_MASK_STREAM_OPEN_TIME, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class re extends RecyclerView.q {
    public PointF l;
    public final float re;
    public final LinearInterpolator st = new LinearInterpolator();
    public final DecelerateInterpolator ix = new DecelerateInterpolator();
    public int k = 0;
    public int eb = 0;

    public re(Context context) {
        this.re = st(context.getResources().getDisplayMetrics());
    }

    private int ix(int i, int i2) {
        int i3 = i - i2;
        if (i * i3 <= 0) {
            return 0;
        }
        return i3;
    }

    public int l() {
        PointF pointF = this.l;
        if (pointF == null) {
            return 0;
        }
        float f = pointF.y;
        if (f != 0.0f) {
            return f > 0.0f ? 1 : -1;
        }
        return 0;
    }

    @Override // com.byazt.li.RecyclerView.q
    public void st(View view, RecyclerView.g gVar, RecyclerView.q.st stVar) {
        int ix = ix(view, ix());
        int st = st(view, l());
        int st2 = st((int) Math.sqrt((ix * ix) + (st * st)));
        if (st2 > 0) {
            stVar.update(-ix, -st, st2, this.ix);
        }
    }

    public int ix(int i) {
        return (int) Math.ceil(Math.abs(i) * this.re);
    }

    public int ix() {
        PointF pointF = this.l;
        if (pointF == null) {
            return 0;
        }
        float f = pointF.x;
        if (f != 0.0f) {
            return f > 0.0f ? 1 : -1;
        }
        return 0;
    }

    public int ix(View view, int i) {
        RecyclerView.lg k = k();
        if (k == null || !k.l()) {
            return 0;
        }
        RecyclerView.m mVar = (RecyclerView.m) view.getLayoutParams();
        return st(k.mi(view) - ((ViewGroup.MarginLayoutParams) mVar).leftMargin, k.lg(view) + ((ViewGroup.MarginLayoutParams) mVar).rightMargin, k.x(), k.i() - k.dw(), i);
    }

    @Override // com.byazt.li.RecyclerView.q
    public void st(int i, int i2, RecyclerView.g gVar, RecyclerView.q.st stVar) {
        if (lg() == 0) {
            eb();
            return;
        }
        this.k = ix(this.k, i);
        int ix = ix(this.eb, i2);
        this.eb = ix;
        if (this.k == 0 && ix == 0) {
            st(stVar);
        }
    }

    @Override // com.byazt.li.RecyclerView.q
    public void st() {
        this.eb = 0;
        this.k = 0;
        this.l = null;
    }

    public float st(DisplayMetrics displayMetrics) {
        return 25.0f / displayMetrics.densityDpi;
    }

    public int st(int i) {
        return (int) Math.ceil(ix(i) / 0.3356d);
    }

    public void st(RecyclerView.q.st stVar) {
        PointF k = k(dm());
        if (k != null && (k.x != 0.0f || k.y != 0.0f)) {
            st(k);
            this.l = k;
            this.k = (int) (k.x * 10000.0f);
            this.eb = (int) (k.y * 10000.0f);
            stVar.update((int) (this.k * 1.2f), (int) (this.eb * 1.2f), (int) (ix(10000) * 1.2f), this.st);
            return;
        }
        stVar.st(dm());
        eb();
    }

    public int st(int i, int i2, int i3, int i4, int i5) {
        if (i5 == -1) {
            return i3 - i;
        }
        if (i5 != 0) {
            if (i5 == 1) {
                return i4 - i2;
            }
            throw new IllegalArgumentException("snap preference should be one of the constants defined in SmoothScroller, starting with SNAP_");
        }
        int i6 = i3 - i;
        if (i6 > 0) {
            return i6;
        }
        int i7 = i4 - i2;
        if (i7 < 0) {
            return i7;
        }
        return 0;
    }

    public int st(View view, int i) {
        RecyclerView.lg k = k();
        if (k == null || !k.k()) {
            return 0;
        }
        RecyclerView.m mVar = (RecyclerView.m) view.getLayoutParams();
        return st(k.dm(view) - ((ViewGroup.MarginLayoutParams) mVar).topMargin, k.m(view) + ((ViewGroup.MarginLayoutParams) mVar).bottomMargin, k.c(), k.p() - k.gi(), i);
    }
}
