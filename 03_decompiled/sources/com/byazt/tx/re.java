package com.byazt.tx;

import android.view.MotionEvent;
import android.view.View;

@com.byazt.od.st(st = {0, 1, 148, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class re implements View.OnTouchListener {
    public static int l = 10;
    public com.byazt.fg.dm eb;
    public float ix;
    public boolean k;
    public float st;

    public re(com.byazt.fg.dm dmVar) {
        this.eb = dmVar;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.st = motionEvent.getX();
            this.ix = motionEvent.getY();
        } else if (action != 1) {
            if (action == 2) {
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                if (Math.abs(x - this.st) >= l || Math.abs(y - this.ix) >= l) {
                    this.k = true;
                }
            } else if (action == 3) {
                this.k = false;
            }
        } else {
            if (this.k) {
                this.k = false;
                return false;
            }
            float x2 = motionEvent.getX();
            float y2 = motionEvent.getY();
            if (Math.abs(x2 - this.st) >= l || Math.abs(y2 - this.ix) >= l) {
                this.k = false;
            } else {
                com.byazt.fg.dm dmVar = this.eb;
                if (dmVar != null) {
                    dmVar.st();
                }
            }
        }
        return true;
    }
}
