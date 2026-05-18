package com.byazt.lib;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.byazt.brl.lg;
import com.byazt.hd.ax;
import com.byazt.pvb.e;
import com.byazt.pvb.f;
import com.umeng.analytics.pro.bm;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 950, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class re implements lg.st {
    public e eb;
    public int ix;
    public Context k;
    public f l;
    public Handler mi = new lg(Looper.getMainLooper(), this);
    public com.byazt.lr.l re;
    public boolean st;

    public re(Context context, e eVar, com.byazt.lr.l lVar) {
        this.k = context;
        this.eb = eVar;
        this.re = lVar;
    }

    public void st(f fVar) {
        this.l = fVar;
    }

    public void st() {
        e eVar = this.eb;
        if (eVar == null) {
            return;
        }
        JSONObject l = eVar.l();
        try {
            this.ix = Integer.parseInt(com.byazt.zt.ix.st(l.optString(bm.aY, "8000"), this.re.m()));
            this.st = l.optBoolean("repeat");
            this.mi.sendEmptyMessageDelayed(1001, this.ix);
        } catch (NumberFormatException e) {
            ax.st(e);
        }
    }

    @Override // com.byazt.brl.lg.st
    public void st(Message message) {
        if (message.what != 1001) {
            return;
        }
        f fVar = this.l;
        if (fVar != null) {
            e eVar = this.eb;
            com.byazt.lr.l lVar = this.re;
            fVar.st(eVar, lVar, lVar);
        }
        if (this.st) {
            this.mi.sendEmptyMessageDelayed(1001, this.ix);
        } else {
            this.mi.removeMessages(1001);
        }
    }
}
