package com.byazt.bq;

import android.os.Build;
import com.byazt.eb.k;
import com.byazt.hv.dm;
import com.byazt.hv.jf;
import com.byazt.lja.ix;
import com.byazt.lja.l;
import com.huawei.openalliance.ad.constant.br;
import com.xiaomi.mipush.sdk.MiPushClient;
import org.json.JSONArray;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1272, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class st {
    public static st st = new st();
    public volatile int ix = -1;
    public volatile long l = 0;
    public volatile long k = 0;

    private st() {
    }

    public static st st() {
        return st;
    }

    public boolean eb() {
        return this.ix == 0 || this.ix == 3;
    }

    public long ix() {
        return this.l;
    }

    public void k() {
        JSONObject co = jf.ix().co();
        if (co == null) {
            this.ix = 1;
        }
        if (st(co)) {
            new l().st(co, this.ix);
        } else if (ix(co)) {
            new ix().st(co, this.ix);
        } else {
            this.ix = 1;
        }
    }

    public long l() {
        return this.k;
    }

    public int re() {
        if (!dm.iy().eb()) {
            return 0;
        }
        if (this.ix == -1) {
            int g = k.st().g();
            if (g != -1) {
                this.ix = g;
            } else if (jf.ix().co() == null) {
                this.ix = 1;
            } else {
                this.ix = 2;
            }
        }
        return this.ix;
    }

    public boolean ix(JSONObject jSONObject) {
        JSONArray optJSONArray;
        if (jSONObject != null && (optJSONArray = jSONObject.optJSONArray(br.f.L)) != null && optJSONArray.length() != 0) {
            for (int i = 0; i < optJSONArray.length(); i++) {
                if (st(optJSONArray.optString(i))) {
                    return true;
                }
            }
        }
        return false;
    }

    public void st(long j, long j2) {
        this.l = j;
        this.k = j2;
    }

    public boolean st(String str) {
        String str2 = Build.MANUFACTURER;
        String str3 = Build.BRAND;
        if (str2 != null && str3 != null) {
            return str2.equalsIgnoreCase(str) || str3.equalsIgnoreCase(str);
        }
        if (str2 != null) {
            return str2.equalsIgnoreCase(str);
        }
        if (str3 != null) {
            return str3.equalsIgnoreCase(str);
        }
        return false;
    }

    public void st(int i) {
        if (this.ix != i) {
            k.st().re(i);
        }
        this.ix = i;
    }

    public boolean st(JSONObject jSONObject) {
        JSONArray optJSONArray;
        if (jSONObject != null && (optJSONArray = jSONObject.optJSONArray(MiPushClient.COMMAND_REGISTER)) != null && optJSONArray.length() != 0) {
            for (int i = 0; i < optJSONArray.length(); i++) {
                if (st(optJSONArray.optString(i))) {
                    return true;
                }
            }
        }
        return false;
    }
}
