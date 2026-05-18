package com.byazt.rf;

import android.text.TextUtils;
import com.byazt.lx.ax;
import com.byazt.lx.sl;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@com.byazt.od.st(st = {0, 1, 734, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class k {
    public Object ix;
    public sl l;
    public Map<String, Object> st;
    public String k = null;
    public final Map<String, String> eb = new HashMap();
    public String re = null;
    public boolean mi = false;

    public k(sl slVar) {
        this.l = slVar;
        ix(UUID.randomUUID().toString());
    }

    public void eb(Map<String, Object> map) {
        this.st = map;
    }

    public void ix(String str, String str2) {
        this.eb.put(str, str2);
    }

    public void k(Map<String, String> map) {
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                this.eb.put(entry.getKey(), entry.getValue());
            }
        }
    }

    public Map<String, Object> l() {
        return this.st;
    }

    public abstract com.byazt.kf.ix st();

    public void st(String str) {
        this.re = str;
    }

    public void ix(String str) {
        this.k = str;
    }

    public void st(ax.st stVar) {
        if (stVar != null && this.eb.size() > 0) {
            for (Map.Entry<String, String> entry : this.eb.entrySet()) {
                String key = entry.getKey();
                if (!TextUtils.isEmpty(key)) {
                    String value = entry.getValue();
                    if (value == null) {
                        value = "";
                    }
                    stVar.ix(key, value);
                }
            }
        }
    }

    public String ix() {
        return this.k;
    }

    public Object k() {
        return this.ix;
    }

    public void st(boolean z) {
        this.mi = z;
    }
}
