package com.byazt.rv;

import android.content.Context;
import android.view.View;
import android.view.ViewConfiguration;
import com.byazt.hv.jf;
import com.byazt.kl.lg;
import com.byazt.tmb.m;
import com.byazt.tmb.x;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;

@com.byazt.od.st(st = {0, 1, 725, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class k implements View.OnClickListener, View.OnTouchListener {
    public static long eb = 0;
    public static float ix = 0.0f;
    public static float k = 0.0f;
    public static float l = 0.0f;
    public static int lg = 8;
    public static float st;
    public final Context re;
    public m mi = new m();
    public final com.byazt.hmp.k dm = new com.byazt.hmp.k();

    @com.byazt.od.st(st = {0, 1, 725, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_SAVED_HOST_TIME})
    public static class st {
        public double ix;
        public long k;
        public double l;
        public int st;

        public st(int i, double d, double d2, long j) {
            this.st = i;
            this.ix = d;
            this.l = d2;
            this.k = j;
        }
    }

    static {
        try {
            if (ViewConfiguration.get(jf.getContext()) != null) {
                lg = ViewConfiguration.get(jf.getContext()).getScaledTouchSlop();
            }
        } catch (Exception unused) {
        }
    }

    public k(Context context) {
        if (context == null) {
            this.re = jf.getContext();
        } else {
            this.re = context;
        }
    }

    public void eb(int i) {
    }

    public void k() {
    }

    public void l() {
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (lg.st()) {
            st(view, this.mi);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x00d6, code lost:
    
        if (com.byazt.rv.k.ix <= r0) goto L61;
     */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouch(final android.view.View r12, android.view.MotionEvent r13) {
        /*
            Method dump skipped, instructions count: 542
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.rv.k.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }

    public abstract void st(View view, m mVar);

    public void st(x xVar) {
    }

    public <T extends com.byazt.hmp.st> T st(Class<T> cls) {
        return (T) this.dm.st(cls);
    }
}
