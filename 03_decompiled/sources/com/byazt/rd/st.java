package com.byazt.rd;

import android.net.Uri;
import android.text.TextUtils;
import com.alipay.sdk.util.f;
import com.byazt.ds.eb;
import com.byazt.ds.k;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1975, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {
    public String dm;
    public String eb;
    public Map<String, Object> ix;
    public String k;
    public com.byazt.we.st l;
    public Map<String, Object> lg;
    public int m;
    public k mi;
    public k re;
    public JSONObject st;
    public com.byazt.ds.ix v;

    public st(com.byazt.we.st stVar, JSONObject jSONObject, Map<String, Object> map) {
        this.m = 1;
        this.l = stVar;
        this.st = jSONObject;
        this.ix = map;
    }

    private void dm() {
        if (this.m != 2) {
            com.byazt.we.st stVar = this.l;
            if (stVar == null) {
                return;
            } else {
                this.dm = stVar.ix();
            }
        }
        if (!TextUtils.isEmpty(this.dm)) {
            this.k = Uri.parse(this.dm).getHost();
        }
        if (!TextUtils.isEmpty(this.k)) {
            String str = this.k.split("/")[0];
            this.k = str;
            int indexOf = str.indexOf(":");
            if (indexOf == -1) {
                indexOf = this.k.length();
            }
            this.k = this.k.substring(0, indexOf);
        }
        ix(this.dm);
    }

    public k eb() {
        return this.re;
    }

    public Map<String, Object> ix() {
        return this.lg;
    }

    public String k() {
        return this.eb;
    }

    public JSONObject l() {
        return this.st;
    }

    public com.byazt.we.st mi() {
        return this.l;
    }

    public void re() {
        dm();
        com.byazt.ds.ix ixVar = this.v;
        if (ixVar != null) {
            ixVar.st();
        } else {
            com.byazt.qa.st.st().st(this.k, this, new com.byazt.ds.st() { // from class: com.byazt.rd.st.1
            });
        }
    }

    public Map<String, Object> st() {
        return this.ix;
    }

    private void ix(String str) {
        JSONObject st = com.byazt.hz.ix.st(str);
        if (st == null) {
            return;
        }
        Iterator<String> keys = st.keys();
        this.lg = new HashMap();
        while (keys.hasNext()) {
            String next = keys.next();
            if (!TextUtils.isEmpty(next)) {
                Object opt = st.opt(next);
                if (opt instanceof String) {
                    opt = st((String) opt, this.st);
                }
                this.lg.put(next, opt);
            }
        }
    }

    public void st(String str) {
        this.eb = str;
    }

    public void st(k kVar) {
        if (kVar instanceof ix) {
            this.re = kVar;
        } else {
            this.mi = kVar;
        }
    }

    public st(StringBuilder sb, JSONObject jSONObject, Map<String, Object> map) {
        this.m = 1;
        if (sb != null) {
            this.dm = sb.toString();
        }
        this.m = 2;
        this.st = jSONObject;
        this.ix = map;
    }

    private static Object st(String str, JSONObject jSONObject) {
        if (TextUtils.isEmpty(str) || jSONObject == null) {
            return str;
        }
        try {
            return (str.startsWith("${") && str.endsWith(f.d)) ? com.byazt.fb.st.st(str.substring(2, str.length() - 1)).st(jSONObject) : str;
        } catch (Throwable unused) {
            return str;
        }
    }

    public void st(com.byazt.ds.ix ixVar) {
        this.v = ixVar;
    }

    public void ix(Map<String, Object> map) {
        eb ix;
        eb ix2;
        k kVar = this.re;
        if (kVar != null && (ix2 = kVar.ix()) != null) {
            ix2.ix(this, this.ix);
        }
        k kVar2 = this.mi;
        if (kVar2 == null || (ix = kVar2.ix()) == null) {
            return;
        }
        ix.ix(this, map);
    }

    public void st(Map<String, Object> map) {
        eb ix;
        eb ix2;
        k kVar = this.re;
        if (kVar != null && (ix2 = kVar.ix()) != null) {
            ix2.st(this, map);
        }
        k kVar2 = this.mi;
        if (kVar2 == null || (ix = kVar2.ix()) == null) {
            return;
        }
        ix.st(this, map);
    }
}
