package com.byazt.tx;

import android.view.MotionEvent;
import android.view.View;

@com.byazt.od.st(st = {0, 1, 148, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l implements View.OnTouchListener {
    public boolean dm;
    public boolean eb;
    public float ix;
    public float k;
    public float l;
    public boolean lg;
    public int mi;
    public com.byazt.fg.dm re;
    public float st;

    public l(com.byazt.fg.dm dmVar) {
        this(dmVar, 5);
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        com.byazt.fg.dm dmVar;
        com.byazt.fg.dm dmVar2;
        com.byazt.fg.dm dmVar3;
        if (this.lg) {
            return true;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.st = motionEvent.getX();
            this.ix = motionEvent.getY();
        } else if (action != 1) {
            if (action == 2) {
                this.k = motionEvent.getX();
                this.l = motionEvent.getY();
                if (Math.abs(this.k - this.st) > 10.0f) {
                    this.eb = true;
                }
                if (Math.abs(this.k - this.st) > 8.0f || Math.abs(this.l - this.ix) > 8.0f) {
                    this.dm = false;
                }
                int ix = com.byazt.qh.dm.ix(com.byazt.xf.k.getContext(), Math.abs(this.k - this.st));
                if (this.k > this.st && ix > this.mi && (dmVar3 = this.re) != null) {
                    dmVar3.st();
                    this.lg = true;
                }
            }
        } else {
            if (!this.eb && !this.dm) {
                return false;
            }
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            int ix2 = com.byazt.qh.dm.ix(com.byazt.xf.k.getContext(), Math.abs(this.k - this.st));
            if (this.k > this.st && ix2 > this.mi && (dmVar2 = this.re) != null) {
                dmVar2.st();
                this.lg = true;
            }
            float abs = Math.abs(x - this.st);
            float abs2 = Math.abs(y - this.ix);
            if ((abs < 8.0f || abs2 < 8.0f) && (dmVar = this.re) != null) {
                dmVar.ix();
                this.lg = true;
            }
        }
        return true;
    }

    public l(com.byazt.fg.dm dmVar, int i) {
        this.mi = 5;
        this.dm = true;
        this.re = dmVar;
        if (i > 0) {
            this.mi = i;
        }
    }
}
