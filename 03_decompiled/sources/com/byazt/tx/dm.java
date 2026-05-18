package com.byazt.tx;

import android.view.MotionEvent;
import android.view.View;
import com.tencent.smtt.sdk.TbsListener;

@com.byazt.od.st(st = {0, 1, 148, TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class dm implements View.OnTouchListener {
    public float eb;
    public final boolean ix;
    public float k;
    public final int l = 10;
    public float mi;
    public float re;
    public final com.byazt.fg.dm st;

    public dm(com.byazt.fg.dm dmVar, boolean z) {
        this.st = dmVar;
        this.ix = z;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        com.byazt.fg.dm dmVar;
        com.byazt.fg.dm dmVar2;
        int action = motionEvent.getAction();
        if (action == 0) {
            this.k = motionEvent.getX();
            this.eb = motionEvent.getY();
            new StringBuilder(", mStartY: ").append(this.eb);
        } else if (action == 1) {
            this.re = motionEvent.getX();
            this.mi = motionEvent.getY();
            new StringBuilder(", mEndY: ").append(this.mi);
            if (this.ix || (dmVar2 = this.st) == null) {
                float f = this.re - this.k;
                float f2 = this.mi - this.eb;
                if (com.byazt.qh.dm.ix(com.byazt.xf.k.getContext(), Math.abs((float) Math.sqrt((f * f) + (f2 * f2)))) > 10.0f && (dmVar = this.st) != null) {
                    dmVar.st();
                }
            } else {
                dmVar2.st();
            }
        }
        return true;
    }
}
