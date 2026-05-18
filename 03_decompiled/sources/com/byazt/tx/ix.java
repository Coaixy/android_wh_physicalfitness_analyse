package com.byazt.tx;

import android.view.MotionEvent;
import android.view.View;
import com.byazt.fg.InteractViewContainer;

@com.byazt.od.st(st = {0, 1, 148, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix implements View.OnTouchListener {
    public InteractViewContainer eb;
    public float ix;
    public boolean k;
    public long l;
    public com.byazt.fg.dm re;
    public float st;

    public ix(InteractViewContainer interactViewContainer, com.byazt.fg.dm dmVar) {
        this.eb = interactViewContainer;
        this.re = dmVar;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.l = System.currentTimeMillis();
            this.st = motionEvent.getX();
            this.ix = motionEvent.getY();
            this.eb.eb();
        } else if (action != 1) {
            if (action == 2) {
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                if (Math.abs(x - this.st) >= com.byazt.qh.dm.st(com.byazt.xf.k.getContext(), 10.0f) || Math.abs(y - this.ix) >= com.byazt.qh.dm.st(com.byazt.xf.k.getContext(), 10.0f)) {
                    this.k = true;
                    this.eb.re();
                }
            }
        } else {
            if (this.k) {
                return false;
            }
            if (System.currentTimeMillis() - this.l >= 1500) {
                com.byazt.fg.dm dmVar = this.re;
                if (dmVar != null) {
                    dmVar.st();
                }
            }
            this.eb.re();
        }
        return true;
    }
}
