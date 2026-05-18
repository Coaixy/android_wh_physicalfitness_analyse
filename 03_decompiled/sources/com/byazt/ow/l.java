package com.byazt.ow;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import com.byazt.iv.tp;

@com.byazt.od.st(st = {0, 1, 1012, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l implements View.OnTouchListener {
    public int eb;
    public float ix;
    public st k;
    public boolean l;
    public Context re;
    public float st;

    public interface st {
        void ix();

        void st();
    }

    public l(Context context, st stVar, int i) {
        this.re = context;
        this.eb = i;
        this.k = stVar;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.st = motionEvent.getY();
        } else if (action != 1) {
            if (action == 2) {
                float y = motionEvent.getY();
                this.ix = y;
                if (Math.abs(y - this.st) > 10.0f) {
                    this.l = true;
                }
            }
        } else {
            if (!this.l) {
                st stVar = this.k;
                if (stVar != null) {
                    stVar.ix();
                }
                return true;
            }
            int k = tp.k(this.re, Math.abs(this.ix - this.st));
            if (this.ix - this.st >= 0.0f || k <= this.eb) {
                st stVar2 = this.k;
                if (stVar2 != null) {
                    stVar2.ix();
                }
            } else {
                st stVar3 = this.k;
                if (stVar3 != null) {
                    stVar3.st();
                }
            }
        }
        return true;
    }
}
