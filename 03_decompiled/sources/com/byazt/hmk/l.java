package com.byazt.hmk;

import android.text.TextUtils;
import com.byazt.hd.ax;
import com.byazt.hv.dm;
import com.byazt.hv.z;
import com.tencent.smtt.sdk.TbsListener;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 977, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class l {
    public String ix;
    public volatile String k;
    public String l;
    public String st;

    @com.byazt.od.st(st = {0, 1, 977, TbsListener.ErrorCode.INCR_UPDATE_FAIL})
    public static class st {
        public static l st = new l();
    }

    private String m() {
        Map<String, Object> v = v();
        if (v == null) {
            return null;
        }
        Object obj = v.get("od");
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    private boolean sl() {
        String i = dm.iy().i();
        if (TextUtils.isEmpty(i)) {
            return false;
        }
        i.hashCode();
        switch (i) {
        }
        return false;
    }

    public static l st() {
        return st.st;
    }

    private Map<String, Object> v() {
        com.byazt.cy.k f;
        JSONObject l;
        if (z.k < 6408 || (f = dm.iy().f()) == null) {
            return null;
        }
        Map<String, Object> ek = f.ek();
        return ((ek == null || ek.isEmpty()) && dm.iy().rt() && ax.l() && (l = com.byazt.fx.st.l("compliance.json")) != null) ? st(l) : ek;
    }

    public boolean dm() {
        Map<String, Object> v = v();
        if (v != null) {
            Object obj = v.get("mcod");
            if (obj instanceof String) {
                String str = (String) obj;
                this.l = str;
                return !TextUtils.equals(str, "0");
            }
        }
        return true;
    }

    public void eb() {
        if (sl()) {
            String m = m();
            if (TextUtils.equals(m, this.ix)) {
                return;
            }
            com.byazt.qd.ix.st().st("setOaidEnabled", st(m));
            this.ix = m;
        }
    }

    public String ix() {
        Map<String, Object> v;
        try {
            v = v();
        } catch (Exception e) {
            ax.st(e);
        }
        if (v == null) {
            l(null);
            return null;
        }
        Object obj = v.get("motion_info");
        if (obj instanceof String) {
            if (TextUtils.equals("0", (String) obj)) {
                l("0");
                return "0";
            }
            l("1");
            return "1";
        }
        l(null);
        return null;
    }

    public String k() {
        Map<String, Object> v = v();
        if (v == null) {
            return null;
        }
        Object obj = v.get("blt");
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    public boolean l() {
        if (!TextUtils.isEmpty(this.k)) {
            return !TextUtils.equals("0", this.k);
        }
        Map<String, Object> v = v();
        if (v != null) {
            Object obj = v.get("uip");
            if (obj instanceof String) {
                String str = (String) obj;
                this.k = str;
                return !TextUtils.equals("0", str);
            }
        }
        this.k = "1";
        return true;
    }

    public boolean lg() {
        return ix(k());
    }

    public boolean mi() {
        if (sl()) {
            return st(m());
        }
        return true;
    }

    public boolean re() {
        return !TextUtils.equals(ix(), "0");
    }

    private l() {
    }

    public static HashMap<String, Object> st(JSONObject jSONObject) {
        HashMap<String, Object> hashMap = new HashMap<>();
        if (jSONObject == null) {
            return null;
        }
        try {
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                hashMap.put(next, jSONObject.get(next));
            }
        } catch (Exception unused) {
        }
        return hashMap;
    }

    private boolean st(String str) {
        return !TextUtils.equals(str, "0");
    }

    private void l(String str) {
        if (!TextUtils.equals(this.st, str)) {
            com.byazt.qd.ix.st().st("setSensorEnable", !TextUtils.equals(str, "0"));
        }
        this.st = str;
    }

    private boolean ix(String str) {
        return !TextUtils.equals(str, "0");
    }
}
