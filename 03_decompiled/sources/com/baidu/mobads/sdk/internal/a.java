package com.baidu.mobads.sdk.internal;

import android.text.TextUtils;
import com.huawei.hms.framework.common.BundleUtil;
import com.tencent.open.SocialConstants;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public static final String f3502a = "none";
    public static final String b = "text";
    public static final String c = "static_image";
    public static final String d = "gif";
    public static final String e = "rich_media";
    public static final String f = "html";
    public static final String g = "hybrid";
    public static final String h = "video";
    public static final String i = "live";
    private static final long j = 1750000;
    private String A;
    private String B;
    private String C;
    private String D;
    private String E;
    private String F;
    private String G;
    private int H;
    private String I;
    private int J;
    private int K;
    private int L;
    private int M;
    private int N;
    private int O;
    private String P;
    private List<String> R;
    private JSONObject S;
    private long T;
    private long U;
    private String V;
    private String W;
    private String X;
    private String Y;
    private String Z;
    private String aa;
    private String ab;
    private JSONObject ac;
    private int ad;
    private int ae;
    private int af;
    private List<String> ag;
    private String ai;
    private String aj;
    private JSONObject an;
    private JSONObject ao;
    private String k;
    private String l;
    private String m;
    private String n;
    private int o;
    private int p;
    private String q;
    private long r;
    private int s;
    private String u;
    private String v;
    private String w;
    private String x;
    private String y;
    private String z;
    private int t = 1;
    private String Q = "none";
    private int ah = 0;
    private int ak = 0;
    private int al = 0;
    private int am = 0;

    public static boolean a(int i2) {
        return (i2 < 28 || 31 == i2 || 32 == i2 || 38 == i2 || 39 == i2 || 40 == i2 || 42 < i2) ? false : true;
    }

    public String A() {
        return !TextUtils.isEmpty(this.v) ? this.v : this.u;
    }

    public String B() {
        return this.w;
    }

    public String C() {
        return this.x;
    }

    public String D() {
        return this.D;
    }

    public String E() {
        return this.C;
    }

    public String F() {
        return this.E;
    }

    public String G() {
        return this.F;
    }

    public String H() {
        return this.G;
    }

    public long I() {
        return this.U;
    }

    public List<String> J() {
        return this.R;
    }

    public String K() {
        return this.V;
    }

    public JSONObject L() {
        return this.S;
    }

    public String M() {
        return this.Y;
    }

    public String N() {
        return this.Z;
    }

    public String O() {
        return this.aa;
    }

    public String P() {
        String str = this.ab;
        return (str == null || str.length() <= 4) ? this.ab : "";
    }

    public int Q() {
        return this.af;
    }

    public List<String> R() {
        return this.ag;
    }

    public JSONObject S() {
        return this.ac;
    }

    public int T() {
        return this.ad;
    }

    public int U() {
        return this.ae;
    }

    public int V() {
        return this.ah;
    }

    public JSONObject W() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("uniqueId", this.V);
            jSONObject.put("tit", this.k);
            jSONObject.put(SocialConstants.PARAM_APP_DESC, this.l);
            jSONObject.put("pk", this.y);
            jSONObject.put("appname", this.q);
            jSONObject.put(SocialConstants.PARAM_ACT, this.H);
            return jSONObject;
        } catch (Throwable unused) {
            return null;
        }
    }

    public String X() {
        return this.ai;
    }

    public String Y() {
        if (TextUtils.isEmpty(this.aj)) {
            return "";
        }
        try {
            long parseLong = Long.parseLong(this.aj);
            int length = this.aj.length();
            return (parseLong <= 100000 || length <= 5) ? "" : this.aj.substring(length - 4, length);
        } catch (Throwable th) {
            az.b(th);
            return "";
        }
    }

    public int Z() {
        if (this.ak > 0) {
            return this.al;
        }
        return 0;
    }

    public int aa() {
        return this.am;
    }

    public String b() {
        return this.l;
    }

    public String c() {
        return this.m;
    }

    public String d() {
        return this.n;
    }

    public int e() {
        return this.o;
    }

    public int f() {
        return this.p;
    }

    public String g() {
        return this.q;
    }

    public String h() {
        return this.W;
    }

    public String i() {
        return this.X;
    }

    public long j() {
        return this.r;
    }

    public int k() {
        return this.s;
    }

    public int l() {
        return this.t;
    }

    public String m() {
        return this.y;
    }

    public String n() {
        return this.z;
    }

    public String o() {
        return this.A;
    }

    public String p() {
        return this.B;
    }

    public int q() {
        return this.H;
    }

    public String r() {
        return this.I;
    }

    public int s() {
        return this.J;
    }

    public int t() {
        return this.K;
    }

    public int u() {
        return this.L;
    }

    public int v() {
        return this.M;
    }

    public int w() {
        return this.N;
    }

    public int x() {
        return this.O;
    }

    public String y() {
        return this.Q;
    }

    public long z() {
        return this.T;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x014f A[Catch: all -> 0x00b9, JSONException -> 0x00bc, TryCatch #4 {JSONException -> 0x00bc, all -> 0x00b9, blocks: (B:5:0x007e, B:8:0x0090, B:10:0x00a1, B:11:0x00bf, B:13:0x00cb, B:15:0x00d6, B:17:0x00dc, B:18:0x00de, B:20:0x00e4, B:22:0x00ea, B:24:0x00f2, B:28:0x00fb, B:30:0x0105, B:32:0x0122, B:36:0x0128, B:37:0x012e, B:39:0x0136, B:41:0x013c, B:43:0x0146, B:45:0x014f, B:47:0x015d, B:49:0x0164, B:50:0x016c, B:52:0x0172), top: B:4:0x007e }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.baidu.mobads.sdk.internal.a a(org.json.JSONObject r17) {
        /*
            Method dump skipped, instructions count: 919
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.mobads.sdk.internal.a.a(org.json.JSONObject):com.baidu.mobads.sdk.internal.a");
    }

    public String a(String str) {
        if (this.an == null) {
            return null;
        }
        JSONObject jSONObject = this.ao;
        JSONObject optJSONObject = jSONObject != null ? jSONObject.optJSONObject("apo") : null;
        String optString = this.an.optString(str);
        if (TextUtils.isEmpty(optString)) {
            return null;
        }
        if (TextUtils.equals(optString, "fallback") && optJSONObject != null) {
            return optJSONObject.optString("fallback");
        }
        if (TextUtils.equals(optString, "page") && optJSONObject != null) {
            return optJSONObject.optString("page");
        }
        JSONObject jSONObject2 = this.ao;
        if (jSONObject2 != null) {
            return jSONObject2.optString(optString);
        }
        return null;
    }

    public static List<a> a(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        if (jSONArray != null) {
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                try {
                    arrayList.add(a(jSONArray.getJSONObject(i2)));
                } catch (JSONException e2) {
                    e2.printStackTrace();
                }
            }
        }
        return arrayList;
    }

    private static int a(JSONObject jSONObject, int i2, int i3) {
        String[] split;
        int i4 = 0;
        if (jSONObject != null) {
            try {
                JSONObject optJSONObject = jSONObject.optJSONObject("st_op");
                if (optJSONObject != null) {
                    String optString = optJSONObject.optString("tp_id");
                    if (!TextUtils.isEmpty(optString) && optString.startsWith("opt_style_") && (split = optString.substring(10).split(BundleUtil.UNDERLINE_TAG)) != null && split.length > 0) {
                        i4 = Integer.parseInt(split[0]);
                    }
                }
            } catch (Throwable th) {
                bv.a().d(th.getMessage());
            }
        }
        if (a(i4)) {
            i2 = i4;
        } else if (!a(i2)) {
            i2 = i3;
        }
        if (i2 == 42) {
            return 41;
        }
        return i2;
    }

    public String a() {
        return this.k;
    }
}
