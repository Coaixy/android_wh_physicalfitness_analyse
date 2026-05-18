package com.byazt.tx;

import android.view.MotionEvent;
import android.view.View;

@com.byazt.od.st(st = {0, 1, 148, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class k implements View.OnTouchListener {
    public boolean dm;
    public boolean eb = true;
    public float ix;
    public float k;
    public float l;
    public com.byazt.fg.dm lg;
    public int m;
    public float mi;
    public float re;
    public float st;
    public boolean v;

    public k(com.byazt.fg.dm dmVar, int i, boolean z) {
        this.lg = dmVar;
        this.m = i;
        this.v = z;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        com.byazt.fg.dm dmVar;
        com.byazt.fg.dm dmVar2;
        com.byazt.fg.dm dmVar3;
        int action = motionEvent.getAction();
        if (action == 0) {
            this.st = motionEvent.getX();
            this.ix = motionEvent.getY();
            this.re = motionEvent.getY();
            this.eb = true;
        } else if (action != 1) {
            if (action == 2) {
                float y = motionEvent.getY();
                this.mi = y;
                if (Math.abs(y - this.re) > 10.0f) {
                    this.dm = true;
                }
                this.k = motionEvent.getX();
                this.l = motionEvent.getY();
                if (Math.abs(this.k - this.st) > 8.0f || Math.abs(this.l - this.ix) > 8.0f) {
                    this.eb = false;
                }
            }
        } else {
            if (!this.dm && !this.eb) {
                return false;
            }
            if (this.v || (dmVar3 = this.lg) == null) {
                int ix = com.byazt.qh.dm.ix(com.byazt.xf.k.getContext(), Math.abs(this.mi - this.re));
                if (this.mi - this.re < 0.0f && ix > this.m && (dmVar2 = this.lg) != null) {
                    dmVar2.st();
                } else if (this.eb && (dmVar = this.lg) != null) {
                    dmVar.st();
                }
            } else {
                dmVar3.st();
            }
        }
        return true;
    }
}
