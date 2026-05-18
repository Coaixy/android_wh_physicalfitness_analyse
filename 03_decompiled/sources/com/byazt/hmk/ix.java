package com.byazt.hmk;

import android.content.Context;
import android.text.TextUtils;
import com.byazt.hd.ax;
import com.byazt.hd.re;
import com.byazt.hv.dm;
import com.byazt.hv.jf;
import com.byazt.iv.i;
import com.byazt.iv.v;
import com.hihonor.adsdk.base.g.j.e.a;
import com.umeng.analytics.pro.bm;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 977, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class ix {
    public static String st;

    private static String eb() {
        if (TextUtils.isEmpty(st)) {
            String dm = v.dm();
            if (!TextUtils.isEmpty(dm)) {
                st = re.ix(dm);
            }
        }
        return st;
    }

    public static void ix(Context context, JSONObject jSONObject) {
        try {
            jSONObject.put("imei", v.dm());
        } catch (JSONException e) {
            ax.st(e);
        }
    }

    public static void k(Context context, JSONObject jSONObject) {
        try {
            JSONArray st2 = i.st(context);
            if (st2 != null) {
                jSONObject.put("app_list", st2);
            }
        } catch (JSONException e) {
            ax.st(e);
        }
    }

    public static void l(Context context, JSONObject jSONObject) {
        try {
            jSONObject.put("udid", v.dm());
            jSONObject.put(bm.A, v.sl());
        } catch (Exception e) {
            ax.st(e);
        }
    }

    public static void st(Context context, JSONObject jSONObject) {
        try {
            com.byazt.fz.l e = v.e();
            float f = 0.0f;
            float latitude = e == null ? 0.0f : e.getLatitude();
            if (e != null) {
                f = e.getLongitude();
            }
            jSONObject.put("latitude", latitude);
            jSONObject.put("longitude", f);
        } catch (JSONException e2) {
            ax.st(e2);
        }
    }

    public static void ix() {
        v.e();
    }

    public static String k() {
        return "";
    }

    public static void l() {
        com.byazt.kl.l.st().ix();
    }

    public static void st(com.byazt.cy.k kVar, List<String> list) {
        if (kVar.st()) {
            list.add("android.permission.ACCESS_COARSE_LOCATION");
            list.add("android.permission.ACCESS_FINE_LOCATION");
        }
    }

    public static void st(JSONObject jSONObject, int i) {
        if (v.e() != null) {
            try {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("latitude", r5.getLatitude());
                jSONObject2.put("longitude", r5.getLongitude());
                jSONObject.put(a.H0, jSONObject2);
            } catch (Exception unused) {
            }
        }
    }

    public static String st() {
        if (dm.iy().f().k()) {
            return v.lg();
        }
        return null;
    }

    public static boolean st(String str) {
        return i.st(str);
    }

    public static void st(Context context) {
        if ((jf.ix().aq() & 8) != 0) {
            return;
        }
        st.st(context);
    }
}
