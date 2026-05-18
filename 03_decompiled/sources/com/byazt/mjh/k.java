package com.byazt.mjh;

import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import com.byazt.dn.t;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.umeng.analytics.pro.f;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

@com.byazt.od.st(st = {0, 1, 1139, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class k extends ix {
    public AtomicInteger ax;
    public AtomicBoolean e;
    public int ek;
    public String f;
    public int iy;
    public t q;
    public float sl;
    public int t;
    public float v;

    public k(Context context) {
        super(context);
        this.t = 0;
        this.ax = new AtomicInteger(Integer.MAX_VALUE);
        this.ek = Integer.MAX_VALUE;
        this.e = new AtomicBoolean(true);
        this.iy = 0;
        this.f = f.R;
    }

    @Override // com.byazt.mjh.ix
    public boolean st(Object... objArr) {
        if (objArr == null || objArr.length <= 0) {
            return false;
        }
        Map<String, String> map = this.eb;
        if (map != null) {
            this.f = TextUtils.isEmpty(map.get(HiAnalyticsConstant.HaKey.BI_KEY_DIRECTION)) ? "all" : this.eb.get(HiAnalyticsConstant.HaKey.BI_KEY_DIRECTION);
            this.t = com.byazt.brl.l.st(this.eb.get("distance"), 0);
            if (this.ax.get() == Integer.MAX_VALUE) {
                this.ax.set(com.byazt.brl.l.st(this.eb.get("frequency"), Integer.MAX_VALUE));
            }
            if (this.ek == Integer.MAX_VALUE) {
                this.ek = com.byazt.brl.l.st(this.eb.get("effectiveDuration"), Integer.MAX_VALUE);
            }
            this.iy = com.byazt.brl.l.st(this.eb.get("inView"), 0);
            this.e.get();
        }
        MotionEvent motionEvent = (MotionEvent) objArr[0];
        st();
        t tVar = this.q;
        return tVar != null ? tVar.st(this.ix, motionEvent, this.st, this, this.f, this.t, this.ax, this.iy, this.e.get()) : st(this.ix, motionEvent);
    }

    private void st() {
        if (this.ek == Integer.MAX_VALUE || this.ix == null || System.currentTimeMillis() - this.ix.p() < this.ek) {
            return;
        }
        this.e.set(false);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private boolean st(com.byazt.lr.l lVar, MotionEvent motionEvent) {
        char c;
        int action = motionEvent.getAction();
        if (action == 0) {
            this.v = motionEvent.getX();
            this.sl = motionEvent.getY();
        } else if (action == 1 || action == 3) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            if (this.t == 0 && this.st != null) {
                return st(lVar, x, y);
            }
            int ix = com.byazt.brl.dm.ix(this.m, x - this.v);
            int ix2 = com.byazt.brl.dm.ix(this.m, y - this.sl);
            String str = this.f;
            switch (str.hashCode()) {
                case 3739:
                    if (str.equals(f.R)) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                case 96673:
                    if (str.equals("all")) {
                        c = 4;
                        break;
                    }
                    c = 65535;
                    break;
                case 3089570:
                    if (str.equals("down")) {
                        c = 1;
                        break;
                    }
                    c = 65535;
                    break;
                case 3317767:
                    if (str.equals(TtmlNode.LEFT)) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                case 108511772:
                    if (str.equals("right")) {
                        c = 3;
                        break;
                    }
                    c = 65535;
                    break;
                default:
                    c = 65535;
                    break;
            }
            if (c == 0) {
                ix = -ix2;
            } else if (c == 1) {
                ix = ix2;
            } else if (c == 2) {
                ix = -ix;
            } else if (c != 3) {
                ix = (int) Math.abs(Math.sqrt(Math.pow(ix, 2.0d) + Math.pow(ix2, 2.0d)));
            }
            if (ix < this.t) {
                return false;
            }
            if (this.st != null) {
                this.v = 0.0f;
                this.sl = 0.0f;
                return st(lVar, x, y);
            }
        }
        return true;
    }

    private boolean st(com.byazt.lr.l lVar, float f, float f2) {
        if (this.ax.get() <= 0 || !this.e.get()) {
            return false;
        }
        if (this.iy == 1 && !st(lVar.lg(), f, f2)) {
            return false;
        }
        this.st.st(lVar, this.re, this.l.ix());
        if (this.ax.get() != Integer.MAX_VALUE) {
            this.ax.decrementAndGet();
        }
        return true;
    }

    private boolean st(View view, float f, float f2) {
        return f >= 0.0f && f < ((float) view.getWidth()) && f2 >= 0.0f && f2 < ((float) view.getHeight());
    }

    public void st(t tVar) {
        this.q = tVar;
    }
}
