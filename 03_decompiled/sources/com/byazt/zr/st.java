package com.byazt.zr;

import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.util.SparseArray;
import com.byazt.hd.ax;
import com.byazt.iv.uh;
import com.byazt.tmb.i;
import com.byazt.tmb.iy;
import com.byazt.tmb.zw;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import java.util.Iterator;
import java.util.Map;
import java.util.function.Function;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 118, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class st implements k {
    public volatile String ix;
    public JSONObject l;
    public volatile Function<SparseArray<Object>, Object> st = null;

    public void a_(String str) {
    }

    public long ix(zw zwVar) {
        if (zwVar == null) {
            return 0L;
        }
        String ld = zwVar.ld();
        if (TextUtils.isEmpty(ld)) {
            ld = st(zwVar.ps());
        }
        try {
            return Long.parseLong(ld);
        } catch (Exception unused) {
            return 0L;
        }
    }

    @Override // com.byazt.zr.k
    public void k(zw zwVar) {
    }

    @Override // com.byazt.zr.k
    public long l() {
        return -1L;
    }

    @Override // com.byazt.zr.k
    public void st() {
    }

    public abstract boolean x_();

    public boolean a_(zw zwVar) {
        if (zwVar == null) {
            return false;
        }
        return st(zwVar.ld(), zwVar.tj());
    }

    public int l(zw zwVar) {
        iy ps;
        if (1 != com.byazt.qd.ix.st().eb()) {
            return 2;
        }
        if (!com.byazt.ie.st.st(zwVar)) {
            return 3;
        }
        if (zwVar != null && uh.gi() && (ps = zwVar.ps()) != null) {
            String ix = ps.ix();
            if (!TextUtils.isEmpty(ix)) {
                Uri parse = Uri.parse(ix);
                Intent intent = new Intent(CommonConstant.ACTION.HWID_SCHEME_URL);
                intent.setData(parse);
                return uh.ix(intent, true) ? 0 : 4;
            }
        }
        return 0;
    }

    @Override // com.byazt.zr.k
    public void st(String str, zw zwVar, long j) {
    }

    @Override // com.byazt.zr.k
    public void st(Function<SparseArray<Object>, Object> function) {
        if (function == null) {
            return;
        }
        this.st = function;
    }

    @Override // com.byazt.zr.k
    public boolean st(String str, int i) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            if (Long.parseLong(str) <= 0) {
                return false;
            }
            switch (i) {
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    public String st(iy iyVar) {
        Map<String, String> st;
        if (iyVar == null) {
            return null;
        }
        String ix = iyVar.ix();
        if (TextUtils.isEmpty(ix)) {
            return null;
        }
        if ((ix.startsWith("snssdk2329") || ix.startsWith("snssdk1128")) && (st = com.byazt.iv.zw.st(ix)) != null) {
            return st.get("room_id");
        }
        return null;
    }

    public String st(zw zwVar, String str, Map map) {
        if (map == null) {
            return str;
        }
        try {
            String str2 = (String) map.get("dpa_tag");
            if (TextUtils.isEmpty(str2)) {
                return str;
            }
            String eb = i.eb(zwVar, str2);
            if (TextUtils.isEmpty(eb)) {
                return str;
            }
            JSONObject jSONObject = new JSONObject(str);
            JSONObject jSONObject2 = new JSONObject(eb);
            Iterator<String> keys = jSONObject2.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                jSONObject.putOpt(next, jSONObject2.opt(next));
            }
            return jSONObject.toString();
        } catch (Exception e) {
            ax.ix("TTLiveSDkBridge", e);
            com.byazt.vl.ax.st().st("getEcomLiveParams", e);
            return str;
        }
    }

    public void st(zw zwVar, String str, int i, int i2, int i3) {
        com.byazt.zc.k.st(zwVar, str, i, i2, i3, x_());
    }

    public boolean st(zw zwVar, int i) {
        return zwVar.tj() == 7 || i == 103;
    }
}
