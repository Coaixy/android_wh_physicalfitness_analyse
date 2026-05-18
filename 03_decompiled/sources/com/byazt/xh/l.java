package com.byazt.xh;

import android.app.Activity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import com.byazt.hd.ax;
import com.byazt.hv.dm;
import com.byazt.hv.jf;
import com.byazt.iv.tp;
import com.byazt.iv.x;
import com.byazt.pvb.g;
import com.byazt.tmb.lg;
import com.byazt.tmb.zw;
import com.byazt.zc.k;
import com.byazt.zc.mi;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1276, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l extends st implements g {
    public float dm;
    public float lg;
    public float m;
    public float mi;
    public boolean re;
    public com.byazt.lr.l sl;
    public long v;

    public l(Activity activity, ViewGroup viewGroup, mi miVar, zw zwVar, String str, int i, com.byazt.wy.st stVar) {
        super(activity, viewGroup, miVar, zwVar, str, i, stVar);
    }

    private int eb() {
        return (int) ((x.eb(this.st) * this.st.fk()) / 100.0d);
    }

    private void re() {
        Animation animation;
        com.byazt.lr.l lVar = this.sl;
        if (lVar != null) {
            lVar.ix(8);
            View lg = this.sl.lg();
            if (lg == null || (animation = lg.getAnimation()) == null) {
                return;
            }
            animation.cancel();
        }
    }

    @Override // com.byazt.xh.st
    public void k() {
        super.k();
        re();
    }

    @Override // com.byazt.xh.st
    public void st(JSONObject jSONObject) {
        this.ix.st((g) this);
        try {
            jSONObject.put("isPlayable", "true");
            jSONObject.put("remainTime", eb());
        } catch (Exception e) {
            ax.st(e);
        }
    }

    @Override // com.byazt.xh.st
    public void st(com.byazt.lr.l<View> lVar) {
        this.sl = lVar.k("fl_count_down");
    }

    private void st(MotionEvent motionEvent) {
        if (!this.re) {
            int dm = tp.dm(jf.getContext());
            k.st("click", this.st, new lg.st().re(this.mi).eb(this.dm).k(this.lg).l(this.m).ix(this.v).st(motionEvent.getEventTime()).l(motionEvent.getToolType(0)).k(motionEvent.getDeviceId()).eb(this.eb).ix(dm.iy().l() ? 1 : 2).st(dm).st(tp.re(jf.getContext())).ix(tp.mi(jf.getContext())).st(), this.k, true, null, -1, false, false);
        }
        this.re = true;
    }

    @Override // com.byazt.pvb.g
    public void st(com.byazt.lr.l lVar, MotionEvent motionEvent) {
        if (motionEvent == null || this.re) {
            return;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.v = motionEvent.getDownTime();
            this.mi = motionEvent.getRawX();
            this.dm = motionEvent.getRawY();
            re();
            return;
        }
        if (action != 1) {
            return;
        }
        this.lg = motionEvent.getRawX();
        this.m = motionEvent.getRawY();
        st(motionEvent);
    }
}
