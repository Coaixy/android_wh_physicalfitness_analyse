package com.byazt.lv;

import com.heytap.mcssdk.constant.a;
import com.igexin.push.config.c;
import com.tencent.smtt.sdk.TbsListener;
import com.umeng.analytics.pro.bm;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 982, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class eb {
    public static eb st;
    public boolean ix = false;
    public long l = c.g;
    public long k = a.g;
    public long eb = 3;
    public long re = 30;
    public long mi = 15;

    private eb() {
    }

    public static eb st() {
        if (st == null) {
            synchronized (eb.class) {
                try {
                    if (st == null) {
                        st = new eb();
                    }
                } finally {
                }
            }
        }
        return st;
    }

    public long eb() {
        return this.eb;
    }

    public boolean ix() {
        return this.ix;
    }

    public long k() {
        return this.l;
    }

    public long l() {
        return this.k;
    }

    public long mi() {
        return this.mi;
    }

    public long re() {
        return this.re;
    }

    public synchronized void st(JSONObject jSONObject) {
        if (jSONObject != null) {
            if (!jSONObject.toString().isEmpty()) {
                this.ix = jSONObject.optBoolean("sensorenable", false);
                this.l = jSONObject.optLong(bm.aY, c.g);
                this.k = jSONObject.optLong("expireduation", a.g);
                this.eb = jSONObject.optLong("showinterval", 3L);
                this.re = jSONObject.optLong("azimuth_unit", 30L);
                this.mi = jSONObject.optLong("angle_unit", 15L);
            }
        }
    }
}
