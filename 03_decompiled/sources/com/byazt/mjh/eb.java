package com.byazt.mjh;

import android.content.Context;
import android.view.MotionEvent;
import com.byazt.dn.ax;
import com.byazt.dn.v;
import com.tencent.smtt.sdk.TbsListener;

@com.byazt.od.st(st = {0, 1, 1139, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class eb extends ix {
    public ax ax;
    public float sl;
    public boolean t;
    public float v;

    public eb(Context context) {
        super(context);
    }

    @Override // com.byazt.mjh.ix
    public boolean st(Object... objArr) {
        if (objArr == null || objArr.length <= 0) {
            return false;
        }
        MotionEvent motionEvent = (MotionEvent) objArr[0];
        ax axVar = this.ax;
        return axVar != null ? axVar.st(this.ix, motionEvent, this.st, this) : st(this.ix, motionEvent);
    }

    public boolean st(com.byazt.lr.l lVar, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    float rawX = motionEvent.getRawX();
                    float rawY = motionEvent.getRawY();
                    if (Math.abs(rawX - this.v) >= 15.0f || Math.abs(rawY - this.sl) >= 15.0f) {
                        this.t = true;
                    }
                } else if (action == 3) {
                    this.t = false;
                }
            }
            if (this.t) {
                this.t = false;
                this.v = 0.0f;
                this.sl = 0.0f;
                return false;
            }
            float rawX2 = motionEvent.getRawX();
            float rawY2 = motionEvent.getRawY();
            if (Math.abs(rawX2 - this.v) < 15.0f && Math.abs(rawY2 - this.sl) < 15.0f) {
                v vVar = this.st;
                if (vVar != null) {
                    vVar.st(lVar, this.re, this.l.ix());
                    this.v = 0.0f;
                    this.sl = 0.0f;
                    return true;
                }
            } else {
                this.t = false;
                return false;
            }
        } else {
            this.v = motionEvent.getRawX();
            this.sl = motionEvent.getRawY();
        }
        return true;
    }

    public void st(ax axVar) {
        this.ax = axVar;
    }
}
