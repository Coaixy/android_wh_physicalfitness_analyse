package com.byazt.fv;

import com.huawei.openalliance.ad.constant.bf;
import com.tencent.smtt.sdk.TbsListener;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 418, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class l {
    public boolean dm;
    public boolean eb;
    public int ix;
    public int k;
    public int l;
    public String lg;
    public int m;
    public JSONArray mi;
    public boolean re;
    public String st;
    public boolean v;

    @com.byazt.od.st(st = {0, 1, 418, TbsListener.ErrorCode.INCR_UPDATE_FAIL})
    public static class st {
        public int dm;
        public JSONArray eb;
        public int ix;
        public boolean k;
        public int l;
        public boolean lg;
        public com.byazt.nd.st m;
        public int mi;
        public boolean re;
        public String st;

        public st ix(int i) {
            this.l = i;
            return this;
        }

        public st k(int i) {
            this.dm = i;
            return this;
        }

        public st l(int i) {
            this.mi = i;
            return this;
        }

        public l st() {
            return new l(this.st, this.ix, this.l, this.dm, this.k, this.eb, this.re, this.m, this.mi, this.lg);
        }

        public st ix(boolean z) {
            this.re = z;
            return this;
        }

        public st l(boolean z) {
            this.lg = z;
            return this;
        }

        public st st(String str) {
            this.st = str;
            return this;
        }

        public st st(int i) {
            this.ix = i;
            return this;
        }

        public st st(boolean z) {
            this.k = z;
            return this;
        }

        public st st(Set<Integer> set) {
            this.eb = new JSONArray((Collection) set);
            return this;
        }

        public st st(com.byazt.nd.st stVar) {
            this.m = stVar;
            return this;
        }
    }

    public Map<Integer, Boolean> dm() {
        HashMap hashMap = new HashMap();
        for (int i = 0; i < this.mi.length(); i++) {
            try {
                hashMap.put((Integer) this.mi.get(i), Boolean.TRUE);
            } catch (Exception unused) {
            }
        }
        return hashMap;
    }

    public boolean eb() {
        return this.dm;
    }

    public int ix() {
        return this.ix;
    }

    public boolean k() {
        return this.eb;
    }

    public int l() {
        return this.l;
    }

    public JSONObject lg() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("meta_md5", this.st);
            jSONObject.put("consume_time", this.ix);
            jSONObject.put("reduce_time", this.l);
            jSONObject.put("is_video_completed", this.eb);
            jSONObject.put("is_user_interacted", this.re);
            jSONObject.put("reward_verify_array", this.mi);
            jSONObject.put(bf.j, this.dm);
            jSONObject.put("play_again_string", this.lg);
            jSONObject.put("carousel_type", this.m);
            jSONObject.put("eternal_global_time", this.k);
            jSONObject.put("first_ad_is_video", this.v);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public int m() {
        return this.k;
    }

    public int mi() {
        return this.m;
    }

    public String re() {
        return this.lg;
    }

    public String st() {
        return this.st;
    }

    public boolean v() {
        return this.v;
    }

    private l(String str, int i, int i2, int i3, boolean z, JSONArray jSONArray, boolean z2, com.byazt.nd.st stVar, int i4, boolean z3) {
        this.st = str;
        this.ix = i;
        this.l = i2;
        this.k = i3;
        this.eb = z;
        this.mi = jSONArray;
        this.dm = z2;
        this.lg = stVar.dm();
        this.m = i4;
        this.v = z3;
    }

    public l(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.st = jSONObject.optString("meta_md5");
            this.ix = jSONObject.optInt("consume_time");
            this.l = jSONObject.optInt("reduce_time");
            this.eb = jSONObject.optBoolean("is_video_completed");
            this.mi = jSONObject.optJSONArray("reward_verify_array");
            this.dm = jSONObject.optBoolean(bf.j);
            this.lg = jSONObject.optString("play_again_string");
            this.m = jSONObject.optInt("carousel_type");
            this.k = jSONObject.optInt("eternal_global_time");
            this.v = jSONObject.optBoolean("first_ad_is_video");
        } catch (Exception unused) {
        }
    }
}
