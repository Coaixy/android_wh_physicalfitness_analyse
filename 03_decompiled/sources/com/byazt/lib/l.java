package com.byazt.lib;

import android.content.Context;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import com.byazt.pvb.e;
import com.byazt.pvb.f;

@com.byazt.od.st(st = {0, 1, 950, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l {
    public boolean eb;
    public float ix;
    public Context k;
    public e l;
    public final int re;
    public float st;

    public l(Context context, e eVar) {
        this.k = context;
        this.l = eVar;
        this.re = ViewConfiguration.get(context).getScaledTouchSlop();
    }

    public boolean st(f fVar, com.byazt.lr.l lVar, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.st = motionEvent.getX();
            this.ix = motionEvent.getY();
        } else if (action != 1) {
            if (action == 2) {
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                if (Math.abs(x - this.st) >= this.re || Math.abs(y - this.ix) >= this.re) {
                    this.eb = true;
                }
            } else if (action == 3) {
                this.eb = false;
            }
        } else {
            if (this.eb) {
                this.eb = false;
                return false;
            }
            float x2 = motionEvent.getX();
            float y2 = motionEvent.getY();
            if (Math.abs(x2 - this.st) >= this.re || Math.abs(y2 - this.ix) >= this.re) {
                this.eb = false;
            } else if (fVar != null) {
                fVar.st(this.l, lVar, lVar);
                return true;
            }
        }
        return true;
    }
}
