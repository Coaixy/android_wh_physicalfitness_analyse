package com.byazt.lib;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.MotionEvent;
import com.byazt.brl.dm;
import com.byazt.pvb.e;
import com.byazt.pvb.f;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.tencent.smtt.sdk.TbsListener;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

@com.byazt.od.st(st = {0, 1, 950, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class eb {
    public boolean ax;
    public st e;
    public boolean ek;
    public e lg;
    public e m;
    public Context sl;
    public boolean t;
    public String v;
    public int st = 0;
    public int ix = Integer.MAX_VALUE;
    public int l = Integer.MAX_VALUE;
    public AtomicBoolean k = new AtomicBoolean(true);
    public float eb = Float.MIN_VALUE;
    public float re = Float.MIN_VALUE;
    public Map<Integer, Float> mi = new HashMap();
    public Map<Integer, Float> dm = new HashMap();

    public eb(Context context, e eVar, boolean z, boolean z2, boolean z3) {
        this.sl = context;
        this.lg = eVar;
        this.t = z;
        this.ax = z2;
        this.ek = z3;
        l();
    }

    private void l() {
        if (this.ax) {
            this.e = new st();
        }
        e eVar = this.lg;
        if (eVar == null) {
            return;
        }
        this.st = eVar.l().optInt("slideThreshold");
        this.v = this.lg.l().optString("slideDirection");
        this.ix = this.lg.l().optInt("frequency", Integer.MAX_VALUE);
        this.l = this.lg.l().optInt("effectiveDuration", Integer.MAX_VALUE);
        this.k.get();
    }

    public void ix() {
        this.eb = Float.MIN_VALUE;
        this.re = Float.MIN_VALUE;
        this.mi.clear();
        this.dm.clear();
    }

    public void st() {
        if (this.l == Integer.MAX_VALUE) {
            return;
        }
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.byazt.lib.eb.1
            @Override // java.lang.Runnable
            public void run() {
                eb.this.k.set(false);
            }
        }, this.l);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0019, code lost:
    
        if (r12 != 6) goto L63;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean ix(com.byazt.pvb.f r9, com.byazt.lr.l r10, android.view.MotionEvent r11, boolean r12) {
        /*
            Method dump skipped, instructions count: 355
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.lib.eb.ix(com.byazt.pvb.f, com.byazt.lr.l, android.view.MotionEvent, boolean):boolean");
    }

    private void st(int i) {
        this.mi.remove(Integer.valueOf(i));
        this.dm.remove(Integer.valueOf(i));
    }

    public boolean st(f fVar, com.byazt.lr.l lVar, MotionEvent motionEvent, boolean z) {
        st stVar = this.e;
        if (stVar != null) {
            if (stVar.st(motionEvent)) {
                return false;
            }
            this.e.st(lVar, motionEvent);
        }
        if (this.ek) {
            return ix(fVar, lVar, motionEvent, z);
        }
        return l(fVar, lVar, motionEvent, z);
    }

    private boolean l(f fVar, com.byazt.lr.l lVar, MotionEvent motionEvent, boolean z) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 3) {
                    if (this.eb == Float.MIN_VALUE || this.re == Float.MIN_VALUE) {
                        return false;
                    }
                }
            }
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            if (this.t && Math.abs(x - this.eb) <= 10.0f && Math.abs(y - this.re) <= 10.0f && fVar != null) {
                ix();
                fVar.st(this.m, lVar, lVar);
                return true;
            }
            if (this.st == 0 && fVar != null) {
                ix();
                st(fVar, this.lg, lVar);
                return true;
            }
            int ix = dm.ix(this.sl, x - this.eb);
            int ix2 = dm.ix(this.sl, y - this.re);
            if (TextUtils.equals(this.v, com.umeng.analytics.pro.f.R)) {
                ix = -ix2;
            } else if (TextUtils.equals(this.v, "down")) {
                ix = ix2;
            } else if (TextUtils.equals(this.v, TtmlNode.LEFT)) {
                ix = -ix;
            } else if (!TextUtils.equals(this.v, "right")) {
                ix = (int) Math.abs(Math.sqrt(Math.pow(ix, 2.0d) + Math.pow(ix2, 2.0d)));
            }
            if (ix < this.st) {
                ix();
                st(lVar);
                return false;
            }
            if (fVar != null) {
                ix();
                st(fVar, this.lg, lVar);
                return true;
            }
            ix();
        } else {
            this.eb = motionEvent.getX();
            this.re = motionEvent.getY();
        }
        return true;
    }

    private void st(com.byazt.lr.l lVar) {
        st stVar = this.e;
        if (stVar != null) {
            stVar.st(lVar);
        }
    }

    private void st(f fVar, e eVar, com.byazt.lr.l lVar) {
        if (this.ix <= 0) {
            st(lVar);
            return;
        }
        if (!this.k.get()) {
            st(lVar);
            return;
        }
        fVar.st(eVar, lVar, lVar);
        int i = this.ix;
        if (i != Integer.MAX_VALUE) {
            this.ix = i - 1;
        }
    }

    public eb(Context context, e eVar, e eVar2, boolean z, boolean z2, boolean z3) {
        this.sl = context;
        this.lg = eVar;
        this.m = eVar2;
        this.t = z;
        this.ax = z2;
        this.ek = z3;
        l();
    }
}
