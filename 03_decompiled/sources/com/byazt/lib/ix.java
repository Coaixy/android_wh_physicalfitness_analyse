package com.byazt.lib;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.byazt.brl.lg;
import com.byazt.hd.ax;
import com.byazt.pvb.e;
import com.byazt.pvb.f;
import com.byazt.pvb.t;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 950, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix implements lg.st {
    public com.byazt.lr.l eb;
    public f ix;
    public e k;
    public Context l;
    public Handler re = new lg(Looper.getMainLooper(), this);
    public int st;

    public ix(Context context, e eVar, com.byazt.lr.l lVar) {
        this.l = context;
        this.k = eVar;
        this.eb = lVar;
    }

    public void st(f fVar) {
        this.ix = fVar;
    }

    public void st() {
        e eVar = this.k;
        if (eVar == null) {
            return;
        }
        try {
            int parseInt = Integer.parseInt(com.byazt.zt.ix.st(eVar.l().optString("delay"), this.eb.m()));
            this.st = parseInt;
            this.re.sendEmptyMessageDelayed(1001, parseInt);
        } catch (NumberFormatException e) {
            ax.st(e);
        }
    }

    @Override // com.byazt.brl.lg.st
    public void st(Message message) {
        if (message.what != 1001) {
            return;
        }
        JSONObject l = this.k.l();
        if (TextUtils.equals(l.optString("type"), "onAnimation")) {
            String optString = l.optString("nodeId");
            com.byazt.lr.l lVar = this.eb;
            com.byazt.lr.l k = lVar.ix(lVar).k(optString);
            new t(k.lg(), com.byazt.pvb.st.st(l.optJSONObject("animatorSet"), k)).st();
        } else {
            f fVar = this.ix;
            if (fVar != null) {
                e eVar = this.k;
                com.byazt.lr.l lVar2 = this.eb;
                fVar.st(eVar, lVar2, lVar2);
            }
        }
        this.re.removeMessages(1001);
    }
}
