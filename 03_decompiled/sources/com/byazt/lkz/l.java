package com.byazt.lkz;

import android.text.TextUtils;
import com.byazt.pw.BaseConstants;
import com.byazt.yyx.sl;
import com.huawei.openalliance.ad.constant.ai;
import com.huawei.openalliance.ad.constant.x;
import com.tencent.smtt.sdk.TbsListener;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, ai.w, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l {
    public final boolean ax;
    public final JSONObject dm;
    public final JSONObject e;
    public final long eb;
    public final String ek;
    public final String ix;
    public final boolean k;
    public final String l;
    public final JSONObject lg;
    public final List<String> m;
    public final long mi;
    public final String re;
    public final Object sl;
    public String st;
    public final String t;
    public final int v;

    @com.byazt.od.st(st = {0, 1, ai.w, TbsListener.ErrorCode.INCR_UPDATE_FAIL})
    public static class st {
        public String ax;
        public JSONObject dm;
        public String e;
        public long eb;
        public String ix;
        public JSONObject iy;
        public String l;
        public JSONObject lg;
        public Map<String, Object> m;
        public long mi;
        public String re;
        public int sl;
        public String st;
        public Object t;
        public List<String> v;
        public boolean k = false;
        public boolean ek = false;

        public st ix(String str) {
            this.l = str;
            return this;
        }

        public st k(String str) {
            this.ax = str;
            return this;
        }

        public st l(String str) {
            this.re = str;
            return this;
        }

        public st st(boolean z) {
            this.ek = z;
            return this;
        }

        public st ix(long j) {
            this.mi = j;
            return this;
        }

        public st st(String str) {
            this.ix = str;
            return this;
        }

        public st ix(boolean z) {
            this.k = z;
            return this;
        }

        public st st(long j) {
            this.eb = j;
            return this;
        }

        public st ix(JSONObject jSONObject) {
            this.lg = jSONObject;
            return this;
        }

        public st st(JSONObject jSONObject) {
            this.dm = jSONObject;
            return this;
        }

        public st st(List<String> list) {
            this.v = list;
            return this;
        }

        public st st(int i) {
            this.sl = i;
            return this;
        }

        public st st(Object obj) {
            this.t = obj;
            return this;
        }

        public l st() {
            if (TextUtils.isEmpty(this.st)) {
                this.st = BaseConstants.CATEGORY_UMENG;
            }
            JSONObject jSONObject = new JSONObject();
            if (this.dm == null) {
                this.dm = new JSONObject();
            }
            try {
                Map<String, Object> map = this.m;
                if (map != null && !map.isEmpty()) {
                    for (Map.Entry<String, Object> entry : this.m.entrySet()) {
                        if (!this.dm.has(entry.getKey())) {
                            this.dm.putOpt(entry.getKey(), entry.getValue());
                        }
                    }
                }
                if (this.ek) {
                    this.e = this.l;
                    JSONObject jSONObject2 = new JSONObject();
                    this.iy = jSONObject2;
                    if (this.k) {
                        jSONObject2.put(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, this.dm.toString());
                    } else {
                        Iterator<String> keys = this.dm.keys();
                        while (keys.hasNext()) {
                            String next = keys.next();
                            this.iy.put(next, this.dm.get(next));
                        }
                    }
                    this.iy.put(x.cy, this.st);
                    this.iy.put("tag", this.ix);
                    this.iy.put("value", this.eb);
                    this.iy.put("ext_value", this.mi);
                    if (!TextUtils.isEmpty(this.ax)) {
                        this.iy.put("refer", this.ax);
                    }
                    JSONObject jSONObject3 = this.lg;
                    if (jSONObject3 != null) {
                        this.iy = com.byazt.lfu.ix.st(jSONObject3, this.iy);
                    }
                    if (this.k) {
                        if (!this.iy.has("log_extra") && !TextUtils.isEmpty(this.re)) {
                            this.iy.put("log_extra", this.re);
                        }
                        this.iy.put(BaseConstants.EVENT_LABEL_IS_AD_EVENT, "1");
                    }
                }
                if (this.k) {
                    jSONObject.put(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, this.dm.toString());
                    if (!jSONObject.has("log_extra") && !TextUtils.isEmpty(this.re)) {
                        jSONObject.put("log_extra", this.re);
                    }
                    jSONObject.put(BaseConstants.EVENT_LABEL_IS_AD_EVENT, "1");
                } else {
                    jSONObject.put(BaseConstants.EVENT_LABEL_EXTRA, this.dm);
                }
                if (!TextUtils.isEmpty(this.ax)) {
                    jSONObject.putOpt("refer", this.ax);
                }
                JSONObject jSONObject4 = this.lg;
                if (jSONObject4 != null) {
                    jSONObject = com.byazt.lfu.ix.st(jSONObject4, jSONObject);
                }
                this.dm = jSONObject;
            } catch (Exception e) {
                sl.g().st(e, "DownloadEventModel build");
            }
            return new l(this);
        }
    }

    public l(st stVar) {
        this.st = stVar.st;
        this.ix = stVar.ix;
        this.l = stVar.l;
        this.k = stVar.k;
        this.eb = stVar.eb;
        this.re = stVar.re;
        this.mi = stVar.mi;
        this.dm = stVar.dm;
        this.lg = stVar.lg;
        this.m = stVar.v;
        this.v = stVar.sl;
        this.sl = stVar.t;
        this.ax = stVar.ek;
        this.ek = stVar.e;
        this.e = stVar.iy;
        this.t = stVar.ax;
    }

    public String ax() {
        return this.ek;
    }

    public JSONObject dm() {
        return this.dm;
    }

    public long eb() {
        return this.eb;
    }

    public JSONObject ek() {
        return this.e;
    }

    public String ix() {
        return this.ix;
    }

    public boolean k() {
        return this.k;
    }

    public String l() {
        return this.l;
    }

    public JSONObject lg() {
        return this.lg;
    }

    public List<String> m() {
        return this.m;
    }

    public long mi() {
        return this.mi;
    }

    public String re() {
        return this.re;
    }

    public Object sl() {
        return this.sl;
    }

    public String st() {
        return this.st;
    }

    public boolean t() {
        return this.ax;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("category: ");
        sb.append(this.st);
        sb.append("\ttag: ");
        sb.append(this.ix);
        sb.append("\tlabel: ");
        sb.append(this.l);
        sb.append("\nisAd: ");
        sb.append(this.k);
        sb.append("\tadId: ");
        sb.append(this.eb);
        sb.append("\tlogExtra: ");
        sb.append(this.re);
        sb.append("\textValue: ");
        sb.append(this.mi);
        sb.append("\nextJson: ");
        sb.append(this.dm);
        sb.append("\nparamsJson: ");
        sb.append(this.lg);
        sb.append("\nclickTrackUrl: ");
        List<String> list = this.m;
        sb.append(list != null ? list.toString() : "");
        sb.append("\teventSource: ");
        sb.append(this.v);
        sb.append("\textraObject: ");
        Object obj = this.sl;
        sb.append(obj != null ? obj.toString() : "");
        sb.append("\nisV3: ");
        sb.append(this.ax);
        sb.append("\tV3EventName: ");
        sb.append(this.ek);
        sb.append("\tV3EventParams: ");
        JSONObject jSONObject = this.e;
        sb.append(jSONObject != null ? jSONObject.toString() : "");
        return sb.toString();
    }

    public int v() {
        return this.v;
    }
}
