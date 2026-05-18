package com.kuaishou.weapon.p0;

import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import android.provider.Settings;
import android.text.TextUtils;
import com.kuaishou.weapon.p0.jni.A;
import com.kuaishou.weapon.p0.jni.Engine;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class cl {

    /* renamed from: a, reason: collision with root package name */
    private Context f6373a;
    private int b;

    public cl(Context context, int i) {
        this.f6373a = context;
        this.b = i;
    }

    public JSONObject a() {
        long j;
        h hVar;
        boolean z;
        boolean z2;
        String str;
        String str2;
        cl clVar;
        try {
            long currentTimeMillis = System.currentTimeMillis();
            JSONObject jSONObject = new JSONObject();
            h a2 = h.a(this.f6373a, "re_po_rt");
            boolean e = a2.e("a1_p_s_p_s");
            boolean e2 = a2.e("a1_p_s_p_s_c_b");
            if (a2.b(dd.aO, 1) == 1 && (e || e2)) {
                String a3 = bf.a(this.f6373a);
                if (!TextUtils.isEmpty(a3) && !a3.startsWith("RISK")) {
                    jSONObject.put("01001", a3);
                }
                String c = bf.c(this.f6373a);
                if (!TextUtils.isEmpty(c) && !c.startsWith("RISK")) {
                    jSONObject.put("01003", c);
                }
                String b = bf.b(this.f6373a, 0);
                if (!TextUtils.isEmpty(b) && !b.startsWith("RISK")) {
                    jSONObject.put("01019", b);
                }
                String b2 = bf.b(this.f6373a, 1);
                if (!TextUtils.isEmpty(b2) && !b2.startsWith("RISK")) {
                    jSONObject.put("01004", b2);
                }
                String d = bf.d(this.f6373a);
                if (!TextUtils.isEmpty(d) && !d.startsWith("RISK")) {
                    jSONObject.put("01007", d);
                }
            }
            if (a2.b(dd.aP, 0) == 1 && (e || e2)) {
                be beVar = new be();
                if (a2.b(dd.bc, 1) == 1) {
                    jSONObject.put("10020", beVar.f(this.f6373a));
                }
            }
            if (a2.b(dd.aQ, 1) == 1 && (e || e2)) {
                jSONObject.put("01011", bf.e(this.f6373a));
            }
            if (a2.b(dd.aR, 1) == 1 && (e || e2)) {
                String p = bf.p(this.f6373a);
                if (!TextUtils.isEmpty(p) && !p.startsWith("RISK")) {
                    jSONObject.put("01016", p);
                }
            }
            if (a2.b(dd.aF, 1) == 1) {
                if (e || e2) {
                    String f = bf.f(this.f6373a);
                    if (!TextUtils.isEmpty(f) && !f.startsWith("RISK")) {
                        jSONObject.put("01013", f);
                    }
                    jSONObject.put("02042", bf.u(this.f6373a));
                }
                j = currentTimeMillis;
                str = "RISK";
                z2 = e2;
                z = e;
                try {
                    if (Engine.loadSuccess) {
                        try {
                            jSONObject.put("02019", bj.b(this.f6373a));
                            jSONObject.put("02021", bj.d(this.f6373a));
                            jSONObject.put("02022", bj.c(this.f6373a));
                            jSONObject.put("02030", bj.f(this.f6373a));
                            cc ccVar = new cc(this.f6373a);
                            jSONObject.put("01014", ccVar.a("01014") != null ? ccVar.a("01014") : "");
                            jSONObject.put("02001", ccVar.a("02001") != null ? ccVar.a("02001") : bj.a());
                            jSONObject.put("02002", ccVar.a("02002") != null ? ccVar.a("02002") : bj.b());
                            jSONObject.put("02003", ccVar.a("02003") != null ? ccVar.a("02003") : bj.c());
                            jSONObject.put("02004", ccVar.a("02004") != null ? ccVar.a("02004") : bj.d());
                            jSONObject.put("02005", ccVar.a("02005") != null ? ccVar.a("02005") : bj.e());
                            jSONObject.put("02006", ccVar.a("02006") != null ? ccVar.a("02006") : bj.f());
                            jSONObject.put("02007", ccVar.a("02007") != null ? ccVar.a("02007") : bj.g());
                            jSONObject.put("02008", ccVar.a("02008") != null ? ccVar.a("02008") : bj.h());
                            jSONObject.put("02009", ccVar.a("02009") != null ? ccVar.a("02009") : bj.i());
                            jSONObject.put("02010", ccVar.a("02010") != null ? ccVar.a("02010") : bj.j());
                            jSONObject.put("02011", ccVar.a("02011") != null ? ccVar.a("02011") : bj.k());
                            jSONObject.put("02012", ccVar.a("02012") != null ? ccVar.a("02012") : bj.l());
                            jSONObject.put("02013", ccVar.a("02013") != null ? ccVar.a("02013") : bj.m());
                            jSONObject.put("02014", ccVar.a("02014") != null ? ccVar.a("02014") : bj.n());
                            jSONObject.put("02015", ccVar.a("02015") != null ? ccVar.a("02015") : bj.p());
                            jSONObject.put("02016", ccVar.a("02016") != null ? ccVar.a("02016") : bj.q());
                            jSONObject.put("02017", ccVar.a("02017") != null ? ccVar.a("02017") : Integer.valueOf(bj.r()));
                            jSONObject.put("02018", ccVar.a("02018") != null ? ccVar.a("02018") : bj.s());
                            jSONObject.put("02020", ccVar.a("02020") != null ? ccVar.a("02020") : bj.u());
                            jSONObject.put("02023", ccVar.a("02023") != null ? ccVar.a("02023") : "");
                            jSONObject.put("02031", ccVar.a("02031") != null ? ccVar.a("02031") : bj.y());
                            jSONObject.put("02032", ccVar.a("02032") != null ? ccVar.a("02032") : bj.o());
                            jSONObject.put("02033", ccVar.a("02033") != null ? ccVar.a("02033") : bj.x());
                            jSONObject.put("02034", ccVar.a("02034") != null ? ccVar.a("02034") : bj.z());
                            jSONObject.put("02035", ccVar.a("02035") != null ? ccVar.a("02035") : bj.A());
                            jSONObject.put("02036", ccVar.a("02036") != null ? ccVar.a("02036") : "");
                            jSONObject.put("02037", ccVar.a("02037") != null ? ccVar.a("02037") : bj.w());
                            jSONObject.put("02038", ccVar.a("02038") != null ? ccVar.a("02038") : bj.v());
                            jSONObject.put("02045", ccVar.a("02045") != null ? ccVar.a("02045") : bj.B());
                        } catch (Exception unused) {
                        }
                        clVar = this;
                    } else {
                        jSONObject.put("02001", bj.a());
                        jSONObject.put("02002", bj.b());
                        jSONObject.put("02003", bj.c());
                        jSONObject.put("02004", bj.d());
                        jSONObject.put("02005", bj.e());
                        jSONObject.put("02006", bj.f());
                        jSONObject.put("02007", bj.g());
                        jSONObject.put("02008", bj.h());
                        jSONObject.put("02009", bj.i());
                        jSONObject.put("02010", bj.j());
                        jSONObject.put("02011", bj.k());
                        jSONObject.put("02012", bj.l());
                        jSONObject.put("02013", bj.m());
                        jSONObject.put("02014", bj.n());
                        jSONObject.put("02015", bj.p());
                        jSONObject.put("02016", bj.q());
                        jSONObject.put("02017", bj.r());
                        jSONObject.put("02018", bj.s());
                        clVar = this;
                        try {
                            jSONObject.put("02019", bj.b(clVar.f6373a));
                            jSONObject.put("02020", bj.u());
                            jSONObject.put("02021", bj.d(clVar.f6373a));
                            jSONObject.put("02022", bj.c(clVar.f6373a));
                            jSONObject.put("02030", bj.f(clVar.f6373a));
                            jSONObject.put("02031", bj.y());
                            jSONObject.put("02032", bj.o());
                            jSONObject.put("02033", bj.x());
                            jSONObject.put("02034", bj.z());
                            jSONObject.put("02035", bj.A());
                            jSONObject.put("02037", bj.w());
                            jSONObject.put("02038", bj.v());
                            jSONObject.put("02045", bj.B());
                        } catch (Throwable unused2) {
                            return null;
                        }
                    }
                    str2 = "";
                    jSONObject.put("02067", clVar.f6373a.getApplicationContext().getPackageResourcePath().replace("/data/app/", str2).replace("/base.apk", str2));
                    jSONObject.put("02039", bf.i());
                    jSONObject.put("02040", bf.j());
                    jSONObject.put("02041", bf.t(clVar.f6373a));
                    jSONObject.put("02044", bj.t());
                    jSONObject.put("02046", bj.C());
                    String a4 = bf.a("persist.service.adb.enable");
                    if (!TextUtils.isEmpty(a4)) {
                        jSONObject.put("03058", a4);
                    }
                    String a5 = bf.a("sys.resettype");
                    if (!TextUtils.isEmpty(a5)) {
                        jSONObject.put("03057", a5);
                    }
                    String a6 = bf.a("ro.boot.bootreason");
                    if (!TextUtils.isEmpty(a6)) {
                        jSONObject.put("03056", a6);
                    }
                    String a7 = bf.a("ro.runtime.firstboot");
                    if (!TextUtils.isEmpty(a7)) {
                        jSONObject.put("03055", a7);
                    }
                    String a8 = bf.a("init.svc.atcmdserver");
                    if (!TextUtils.isEmpty(a8)) {
                        jSONObject.put("03054", a8);
                    }
                    String a9 = bf.a("ro.build.date.utc");
                    if (!TextUtils.isEmpty(a9)) {
                        jSONObject.put("03061", a9);
                    }
                    String a10 = bf.a("ro.bootimage.build.date.utc");
                    if (!TextUtils.isEmpty(a10)) {
                        jSONObject.put("03062", a10);
                    }
                    String a11 = bf.a("ro.build.date.YmdHM");
                    if (!TextUtils.isEmpty(a11)) {
                        jSONObject.put("03063", a11);
                    }
                    String a12 = bf.a("dhcp.ipv6.wlan0.dns1");
                    if (!TextUtils.isEmpty(a12)) {
                        jSONObject.put("03067", a12);
                    }
                    String a13 = bf.a("dhcp.ipv6.wlan0.dns2");
                    if (!TextUtils.isEmpty(a13)) {
                        jSONObject.put("03068", a13);
                    }
                    String a14 = bf.a("dhcp.wlan0.dns1");
                    if (!TextUtils.isEmpty(a14)) {
                        jSONObject.put("03069", a14);
                    }
                    String a15 = bf.a("dhcp.wlan0.dns2");
                    if (!TextUtils.isEmpty(a15)) {
                        jSONObject.put("03070", a15);
                    }
                    String a16 = bf.a("net.change");
                    if (!TextUtils.isEmpty(a16)) {
                        jSONObject.put("03071", a16);
                    }
                    String a17 = bf.a("net.dns1");
                    if (!TextUtils.isEmpty(a17)) {
                        jSONObject.put("03072", a17);
                    }
                    String a18 = bf.a("net.dns2");
                    if (!TextUtils.isEmpty(a18)) {
                        jSONObject.put("03073", a18);
                    }
                    hVar = a2;
                    long a19 = hVar.a(dd.d, -1L);
                    if (a19 != -1) {
                        jSONObject.put("03074", a19 + System.currentTimeMillis());
                    }
                    try {
                        jSONObject.put("03064", Settings.System.getInt(clVar.f6373a.getContentResolver(), "screen_brightness_mode"));
                        jSONObject.put("03065", Settings.System.getInt(clVar.f6373a.getContentResolver(), "accelerometer_rotation"));
                    } catch (Throwable unused3) {
                    }
                    jSONObject.put("03081", bj.L());
                    jSONObject.put("03052", bj.i(clVar.f6373a));
                    jSONObject.put("03050", bj.h(clVar.f6373a));
                    jSONObject.put("03049", bj.g(clVar.f6373a));
                    jSONObject.put("02027", bj.H());
                    jSONObject.put("02028", bj.D());
                    jSONObject.put("02029", bj.E());
                    jSONObject.put("02057", bj.F());
                    jSONObject.put("02058", bj.G());
                } catch (Throwable unused4) {
                    return null;
                }
            } else {
                j = currentTimeMillis;
                hVar = a2;
                z = e;
                z2 = e2;
                str = "RISK";
                str2 = "";
                clVar = this;
            }
            if (hVar.b(dd.aG, 1) == 1) {
                jSONObject.put("03001", bm.a());
                jSONObject.put("03002", bm.b());
                jSONObject.put("03001", bm.a());
                jSONObject.put("03043", SystemClock.elapsedRealtime());
                jSONObject.put("03044", SystemClock.uptimeMillis());
                jSONObject.put("03045", System.currentTimeMillis() - SystemClock.elapsedRealtime());
                bw bwVar = new bw(clVar.f6373a);
                if (Engine.loadSuccess) {
                    jSONObject.put("03004", bwVar.a("03004") != null ? bwVar.a("03004") : str2);
                    jSONObject.put("03036", bwVar.b("03036") != null ? bwVar.b("03036") : str2);
                    jSONObject.put("03039", bwVar.a("03039") != null ? bwVar.a("03039") : str2);
                    jSONObject.put("03040", bwVar.a("03040") != null ? bwVar.a("03040") : str2);
                    jSONObject.put("03041", bwVar.a("03041") != null ? bwVar.a("03041") : str2);
                    jSONObject.put("03042", bwVar.a("03042") != null ? bwVar.a("03042") : str2);
                    jSONObject.put("03079", bwVar.a("03079") != null ? bwVar.a("03079") : null);
                    jSONObject.put("03080", bwVar.a("03080") != null ? bwVar.a("03080") : null);
                }
                jSONObject.put("03007", bt.a(clVar.f6373a));
                jSONObject.put("03008", bt.c(clVar.f6373a));
                jSONObject.put("03011", am.b(clVar.f6373a));
                jSONObject.put("03012", am.b());
                jSONObject.put("03014", bf.g(clVar.f6373a));
                jSONObject.put("03034", bf.h(clVar.f6373a));
                jSONObject.put("03020", bt.b(clVar.f6373a));
                jSONObject.put("03037", bj.I());
                jSONObject.put("03038", bj.J());
                jSONObject.put("03077", bj.K());
                try {
                    be beVar2 = new be();
                    jSONObject.put("03006", beVar2.a(clVar.f6373a));
                    jSONObject.put("03010", beVar2.b(clVar.f6373a));
                    jSONObject.put("03033", beVar2.c(clVar.f6373a));
                    jSONObject.put("03021", beVar2.e(clVar.f6373a));
                    jSONObject.put("03030", be.d(clVar.f6373a));
                    jSONObject.put("10031", beVar2.a());
                } catch (Exception unused5) {
                }
            }
            if (hVar.b(dd.aU, 0) == 1) {
                jSONObject.put("03019", bf.k(clVar.f6373a));
                String m = bf.m(clVar.f6373a);
                if (!TextUtils.isEmpty(m)) {
                    jSONObject.put("03047", m);
                }
            }
            if (hVar.b(dd.aV, 1) == 1) {
                jSONObject.put("02059", bk.a(clVar.f6373a));
                jSONObject.put("02060", bk.a());
                jSONObject.put("02062", bk.c());
                if (Engine.loadSuccess) {
                    by byVar = new by(clVar.f6373a);
                    jSONObject.put("08001", byVar.a("08001") != null ? byVar.a("08001") : str2);
                }
                JSONObject d2 = bk.d();
                if (d2 != null && d2.length() > 0) {
                    jSONObject.put("10050", d2);
                }
            }
            hVar.b(dd.aT, 1);
            if (hVar.b(dd.aH, 1) == 1) {
                if (Engine.loadSuccess) {
                    bx bxVar = new bx(clVar.f6373a);
                    jSONObject.put("04001", bxVar.a("04001") != null ? bxVar.a("04001") : str2);
                    jSONObject.put("04002", bxVar.a("04002") != null ? bxVar.a("04002") : str2);
                    jSONObject.put("04003", bxVar.a("04003") != null ? bxVar.a("04003") : str2);
                    jSONObject.put("04004", bxVar.a("04004") != null ? bxVar.a("04004") : str2);
                } else {
                    try {
                        bh b3 = bi.b();
                        jSONObject.put("04001", bi.a());
                        jSONObject.put("04002", b3.b());
                        jSONObject.put("04003", b3.c());
                        jSONObject.put("04004", b3.a());
                    } catch (Exception unused6) {
                    }
                }
            }
            if (hVar.b(dd.aK, 0) == 1 && (z || z2)) {
                Object f2 = bf.f();
                if (f2 != null) {
                    jSONObject.put("06014", f2);
                }
                if (Engine.loadSuccess) {
                    cd cdVar = new cd(clVar.f6373a);
                    jSONObject.put("06015", cdVar.b("06015") != null ? cdVar.b("06015") : str2);
                }
            }
            if (z || z2) {
                String h = bf.h();
                if (!TextUtils.isEmpty(h) && !h.startsWith(str)) {
                    jSONObject.put("07005", h);
                } else if (h == null) {
                    jSONObject.put("07005", str2);
                } else {
                    jSONObject.put("07005", h);
                }
            }
            if (hVar.b(dd.aI, 0) == 1 && (z || z2)) {
                if (Engine.loadSuccess) {
                    jSONObject.put("07007", new ca(clVar.f6373a).a("07007"));
                }
                JSONArray a20 = bp.a(clVar.f6373a);
                if (a20 != null && a20.length() > 0) {
                    jSONObject.put("03035", a20);
                }
            }
            if (z || z2) {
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
                    jSONObject.put("09001", bf.d());
                } catch (Exception unused7) {
                }
            }
            hVar.b(dd.aM, 0);
            if (hVar.b(dd.aJ, 1) == 1 && Engine.loadSuccess) {
                String a21 = new cb(clVar.f6373a).a("05001");
                try {
                    if (!TextUtils.isEmpty(a21) && a21.length() > 10) {
                        jSONObject.put("05001", new JSONArray(a21));
                    }
                } catch (Exception unused8) {
                }
            }
            if (Engine.loadSuccess) {
                bz bzVar = new bz(clVar.f6373a);
                jSONObject.put("13001", bzVar.a("13001") != null ? bzVar.a("13001") : str2);
            }
            jSONObject.put("11000", Engine.loadSuccess ? 1 : 0);
            jSONObject.put("11002", Engine.soVersion);
            jSONObject.put("11003", bg.v);
            jSONObject.put("11004", Engine.loadSoCount);
            jSONObject.put("11006", z ? 1 : 0);
            jSONObject.put("11029", z2 ? 1 : 0);
            jSONObject.put("11008", hVar.b(dd.g, bo.e));
            jSONObject.put("11009", bq.a(clVar.f6373a.getApplicationContext()));
            try {
                String w = bf.w(clVar.f6373a);
                if (!TextUtils.isEmpty(w)) {
                    jSONObject.put("01026", w);
                }
                if (hVar.b(dd.aL, 1) == 1) {
                    String QE = com.kwad.sdk.e.b.QO().QE();
                    if (!TextUtils.isEmpty(QE)) {
                        jSONObject.put("11102", QE);
                    }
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
                }
            } catch (Throwable unused9) {
            }
            try {
                jSONObject.put("02078", A.getE("W_S_V"));
                jSONObject.put("02079", A.getE("W_S_S_V"));
                jSONObject.put("02069", Build.VERSION.SECURITY_PATCH);
                String string = Settings.Global.getString(clVar.f6373a.getContentResolver(), "Phenotype_boot_count");
                if (!TextUtils.isEmpty(string)) {
                    jSONObject.put("03085", string);
                }
                String string2 = Settings.Global.getString(clVar.f6373a.getContentResolver(), "boot_count");
                if (!TextUtils.isEmpty(string2)) {
                    jSONObject.put("03086", string2);
                }
                String string3 = Settings.System.getString(clVar.f6373a.getContentResolver(), "power_on_times");
                if (!TextUtils.isEmpty(string3)) {
                    jSONObject.put("03091", string3);
                }
                String string4 = Settings.System.getString(clVar.f6373a.getContentResolver(), "first_boot_flag");
                if (!TextUtils.isEmpty(string4)) {
                    jSONObject.put("03104", string4);
                }
            } catch (Throwable unused10) {
            }
            jSONObject.put("11007", System.currentTimeMillis() - j);
            jSONObject.put("11017", jSONObject.toString().length());
            return jSONObject;
        } catch (Throwable unused11) {
            return null;
        }
    }

    public String a(String str) {
        JSONObject a2;
        try {
            JSONObject a3 = new ck(str, ci.j).a(this.f6373a);
            if (a3 == null || (a2 = a()) == null) {
                return null;
            }
            a3.put("module_section", a2);
            return a3.toString();
        } catch (Throwable unused) {
            return null;
        }
    }
}
