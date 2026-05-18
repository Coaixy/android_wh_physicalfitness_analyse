package com.byazt.mjh;

import android.content.Context;
import android.text.TextUtils;
import com.byazt.dn.m;
import com.byazt.dn.re;
import com.byazt.dn.v;
import java.util.Map;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1139, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class ix {
    public String dm;
    public Map<String, String> eb;
    public com.byazt.lr.l ix;
    public re.st k;
    public com.byazt.dn.re l;
    public String lg;
    public Context m;
    public String mi;
    public String re;
    public v st;

    @com.byazt.od.st(st = {0, 1, 1139, 29})
    public static class st {
        public static ix st(Context context, com.byazt.lr.l lVar, JSONObject jSONObject, JSONObject jSONObject2) {
            com.byazt.dn.re st;
            re.st st2;
            if (lVar == null || jSONObject == null || (st = com.byazt.dn.re.st(jSONObject, jSONObject2)) == null || (st2 = st.st()) == null) {
                return null;
            }
            String st3 = st2.st();
            if (TextUtils.equals(st3, "custom")) {
                l lVar2 = new l(context);
                lVar2.st(lVar);
                lVar2.st(st);
                lVar2.re();
                return lVar2;
            }
            com.byazt.dn.mi st4 = (TextUtils.isEmpty(st3) || TextUtils.equals(st3, "global")) ? m.st(st2.ix()) : m.st(st2.eb());
            if (st4 == null) {
                return null;
            }
            ix st5 = st4.st(context);
            st5.st(lVar);
            st5.st(st);
            st5.re();
            return st5;
        }
    }

    public ix(Context context) {
        this.m = context;
    }

    public String dm() {
        return this.dm;
    }

    public com.byazt.dn.re lg() {
        return this.l;
    }

    public String mi() {
        return this.re;
    }

    public void re() {
        this.k = this.l.st();
        com.byazt.dn.re reVar = this.l;
        if (reVar == null) {
            return;
        }
        re.st st2 = reVar.st();
        this.k = st2;
        if (st2 == null) {
            return;
        }
        this.eb = st2.l();
        this.re = this.k.ix();
        this.mi = this.k.st();
        this.dm = this.k.k();
        this.lg = this.k.eb();
    }

    public void st(com.byazt.lr.l lVar) {
        this.ix = lVar;
    }

    public abstract boolean st(Object... objArr);

    public void st(com.byazt.dn.re reVar) {
        this.l = reVar;
    }

    public void st(v vVar) {
        this.st = vVar;
    }
}
