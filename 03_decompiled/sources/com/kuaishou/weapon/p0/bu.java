package com.kuaishou.weapon.p0;

import android.content.Context;
import android.text.TextUtils;
import com.kuaishou.weapon.p0.jni.Engine;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class bu {
    private static final byte[] d = new byte[0];

    /* renamed from: a, reason: collision with root package name */
    private Context f6354a;
    private boolean b;
    private int c;

    public bu(Context context, int i, boolean z) {
        this.f6354a = context;
        this.b = z;
        this.c = i;
    }

    public JSONObject a() {
        try {
            JSONObject jSONObject = new JSONObject();
            h a2 = h.a(this.f6354a, "re_po_rt");
            boolean e = a2.e("a1_p_s_p_s");
            boolean e2 = a2.e("a1_p_s_p_s_c_b");
            jSONObject.put("11006", e ? 1 : 0);
            jSONObject.put("11029", e2 ? 1 : 0);
            if (a2.b(dd.au, 1) == 1 && (e || e2)) {
                String a3 = bf.a(this.f6354a);
                if (!TextUtils.isEmpty(a3) && !a3.startsWith("RISK")) {
                    jSONObject.put("01001", f.a(a3));
                }
                String c = bf.c(this.f6354a);
                if (!TextUtils.isEmpty(c) && !c.startsWith("RISK")) {
                    jSONObject.put("01003", c);
                }
                String b = bf.b(this.f6354a, 0);
                if (!TextUtils.isEmpty(b) && !b.startsWith("RISK")) {
                    jSONObject.put("01019", b);
                }
                String b2 = bf.b(this.f6354a, 1);
                if (!TextUtils.isEmpty(b2) && !b2.startsWith("RISK")) {
                    jSONObject.put("01004", f.a(b2));
                }
            }
            int b3 = a2.b(dd.at, 1);
            if (b3 == 1 && (e || e2)) {
                String f = bf.f(this.f6354a);
                if (!TextUtils.isEmpty(f) && !f.startsWith("RISK")) {
                    jSONObject.put("01013", f);
                }
            }
            if (a2.b(dd.av, 1) == 1 && (e || e2)) {
                String d2 = bf.d(this.f6354a);
                if (!TextUtils.isEmpty(d2) && !d2.startsWith("RISK")) {
                    jSONObject.put("01007", d2);
                }
            }
            if (a2.b(dd.aw, 1) == 1 && (e || e2)) {
                jSONObject.put("01011", bf.e(this.f6354a));
            }
            if (e || e2) {
                String h = bf.h();
                if (!TextUtils.isEmpty(h) && !h.startsWith("RISK")) {
                    jSONObject.put("07005", h);
                } else if (h == null) {
                    jSONObject.put("07005", "");
                } else {
                    jSONObject.put("07005", h);
                }
                jSONObject.put("07006", bf.g());
            }
            if (a2.b(dd.ay, 1) == 1 && (e || e2)) {
                String p = bf.p(this.f6354a);
                if (!TextUtils.isEmpty(p) && !p.startsWith("RISK")) {
                    jSONObject.put("01016", p);
                }
            }
            if (e || e2) {
                try {
                    double b4 = bf.b();
                    if (b4 > 0.0d) {
                        StringBuilder sb = new StringBuilder();
                        sb.append(b4);
                        jSONObject.put("09002", sb.toString());
                    }
                    double c2 = bf.c();
                    if (c2 > 0.0d) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(c2);
                        jSONObject.put("09003", sb2.toString());
                    }
                } catch (Exception unused) {
                }
            }
            jSONObject.put("11013", Integer.parseInt(bv.a(this.f6354a.getApplicationContext()), 2));
            jSONObject.put("11012", bv.b(this.f6354a));
            try {
                jSONObject.put("11202", bf.b(com.kwad.sdk.e.b.QO().QE()));
                jSONObject.put("11204", bf.b(com.kwad.sdk.e.b.QO().QK()));
                jSONObject.put("11205", bf.b(com.kwad.sdk.e.b.QO().getDeviceId()));
                jSONObject.put("11206", bf.b(com.kwad.sdk.e.b.QO().getIccId()));
                jSONObject.put("11207", bf.b(com.kwad.sdk.e.b.QO().getIMEI()));
                jSONObject.put("11208", bf.b(com.kwad.sdk.e.b.QO().QF()));
                jSONObject.put("11209", bf.b(com.kwad.sdk.e.b.QO().QG()));
                jSONObject.put("11210", bf.b(com.kwad.sdk.e.b.QO().QH()));
                jSONObject.put("11211", bf.b(com.kwad.sdk.e.b.QO().getIp()));
                jSONObject.put("11212", bf.b(com.kwad.sdk.e.b.QO().getLocation()));
                jSONObject.put("11213", bf.b(com.kwad.sdk.e.b.QO().getOaid()));
                jSONObject.put("11214", bf.b(com.kwad.sdk.e.b.QO().getMac()));
                jSONObject.put("11215", bf.b(com.kwad.sdk.e.b.QO().QJ()));
                jSONObject.put("11216", bf.b(com.kwad.sdk.e.b.QO().QI()));
                jSONObject.put("11301", bf.c(com.kwad.sdk.e.b.QO().QN()));
                jSONObject.put("11302", bf.c(com.kwad.sdk.e.b.QO().getSdkVersion()));
                jSONObject.put("11303", bf.c(com.kwad.sdk.e.b.QO().getAppId()));
                jSONObject.put("11104", com.kwad.sdk.e.b.QO().QK());
                jSONObject.put("11105", com.kwad.sdk.e.b.QO().getDeviceId());
                jSONObject.put("11106", com.kwad.sdk.e.b.QO().getIccId());
                jSONObject.put("11107", com.kwad.sdk.e.b.QO().getIMEI());
                jSONObject.put("11108", com.kwad.sdk.e.b.QO().QF());
                jSONObject.put("11109", com.kwad.sdk.e.b.QO().QG());
                jSONObject.put("11110", com.kwad.sdk.e.b.QO().QH());
                jSONObject.put("11111", com.kwad.sdk.e.b.QO().getIp());
                jSONObject.put("11112", com.kwad.sdk.e.b.QO().getLocation());
                jSONObject.put("11113", com.kwad.sdk.e.b.QO().getOaid());
                jSONObject.put("11114", com.kwad.sdk.e.b.QO().getMac());
                jSONObject.put("11115", com.kwad.sdk.e.b.QO().QJ());
                jSONObject.put("11116", com.kwad.sdk.e.b.QO().QI());
            } catch (Throwable unused2) {
            }
            String w = bf.w(this.f6354a);
            if (!TextUtils.isEmpty(w)) {
                jSONObject.put("01026", w);
            }
            if (b3 == 1) {
                try {
                    Object a4 = ai.a(this.f6354a);
                    if (a4 != null) {
                        jSONObject.put("11015", a4);
                    }
                    if (Engine.loadSuccess) {
                        cc ccVar = new cc(this.f6354a);
                        jSONObject.put("02001", ccVar.a("02001") != null ? ccVar.a("02001") : bj.a());
                        jSONObject.put("02002", ccVar.a("02002") != null ? ccVar.a("02002") : bj.b());
                        jSONObject.put("02003", ccVar.a("02003") != null ? ccVar.a("02003") : bj.c());
                        jSONObject.put("02007", ccVar.a("02007") != null ? ccVar.a("02007") : bj.g());
                        jSONObject.put("02006", ccVar.a("02006") != null ? ccVar.a("02006") : bj.f());
                        jSONObject.put("02004", ccVar.a("02004") != null ? ccVar.a("02004") : bj.d());
                        jSONObject.put("02005", ccVar.a("02005") != null ? ccVar.a("02005") : bj.e());
                        jSONObject.put("02018", ccVar.a("02018") != null ? ccVar.a("02018") : bj.s());
                        jSONObject.put("02013", ccVar.a("02013") != null ? ccVar.a("02013") : bj.m());
                        jSONObject.put("02016", ccVar.a("02016") != null ? ccVar.a("02016") : bj.q());
                    } else {
                        jSONObject.put("02001", bj.a());
                        jSONObject.put("02002", bj.b());
                        jSONObject.put("02003", bj.c());
                        jSONObject.put("02004", bj.d());
                        jSONObject.put("02005", bj.e());
                        jSONObject.put("02006", bj.f());
                        jSONObject.put("02007", bj.g());
                        jSONObject.put("02018", bj.s());
                        jSONObject.put("02013", bj.m());
                        jSONObject.put("02016", bj.q());
                    }
                    jSONObject.put("02021", bj.d(this.f6354a));
                    jSONObject.put("02022", bj.c(this.f6354a));
                    jSONObject.put("02044", bj.t());
                    jSONObject.put("11009", bq.a(this.f6354a.getApplicationContext()));
                    if (Engine.loadSuccess) {
                        bx bxVar = new bx(this.f6354a);
                        jSONObject.put("04001", bxVar.a("04001") != null ? bxVar.a("04001") : "");
                        jSONObject.put("04002", bxVar.a("04002") != null ? bxVar.a("04002") : "");
                        jSONObject.put("04003", bxVar.a("04003") != null ? bxVar.a("04003") : "");
                        jSONObject.put("04004", bxVar.a("04004") != null ? bxVar.a("04004") : "");
                    } else {
                        try {
                            bh b5 = bi.b();
                            jSONObject.put("04001", bi.a());
                            jSONObject.put("04002", b5.b());
                            jSONObject.put("04003", b5.c());
                            jSONObject.put("04004", b5.a());
                        } catch (Exception unused3) {
                        }
                    }
                } catch (Throwable unused4) {
                    return null;
                }
            }
            if (this.b) {
                jSONObject.put("20004", 1);
            }
            jSONObject.put("11017", jSONObject.toString().length());
            jSONObject.put("20000", this.c);
            jSONObject.put("11028", WeaponHI.sKSSdkver);
            return jSONObject;
        } catch (Throwable unused5) {
            return null;
        }
    }

    public String a(String str) {
        try {
            synchronized (d) {
                try {
                    JSONObject a2 = new ck(str, ci.j).a(this.f6354a);
                    if (a2 == null) {
                        return null;
                    }
                    JSONObject a3 = a();
                    if (a3 == null) {
                        return null;
                    }
                    a2.put("module_section", a3);
                    return a2.toString();
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable unused) {
            return null;
        }
    }
}
