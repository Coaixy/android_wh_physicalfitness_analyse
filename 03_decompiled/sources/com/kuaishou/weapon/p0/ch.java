package com.kuaishou.weapon.p0;

import android.content.Context;
import android.text.TextUtils;
import com.cdo.oaps.ad.wrapper.BaseWrapper;
import com.huawei.hms.ads.gh;
import com.kuaishou.weapon.p0.jni.Engine;
import com.tencent.connect.common.Constants;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class ch {

    /* renamed from: a, reason: collision with root package name */
    private Context f6369a;

    public ch(Context context) {
        this.f6369a = context;
    }

    public JSONObject a() {
        int i;
        try {
            JSONObject jSONObject = new JSONObject();
            h a2 = h.a(this.f6369a, "re_po_rt");
            boolean e = a2.e("a1_p_s_p_s");
            boolean e2 = a2.e("a1_p_s_p_s_c_b");
            if (a2.b(dd.G, 1) != 1) {
                return null;
            }
            long currentTimeMillis = System.currentTimeMillis();
            if (a2.b(dd.K, 0) == 1 && Engine.loadSuccess) {
                ap apVar = new ap(this.f6369a);
                jSONObject.put("0", apVar.b("0"));
                jSONObject.put("1", apVar.b("1"));
                jSONObject.put("2", apVar.b("2"));
                jSONObject.put("4", apVar.b("4"));
                jSONObject.put("5", apVar.b("5"));
                jSONObject.put("6", apVar.b("6"));
                jSONObject.put("7", apVar.b("7"));
                jSONObject.put("8", apVar.b("8"));
                jSONObject.put("9", apVar.b("9"));
                jSONObject.put("10", apVar.b("10"));
                jSONObject.put("11", apVar.b("11"));
                jSONObject.put("12", apVar.b("12"));
                jSONObject.put("13", apVar.b("13"));
                jSONObject.put("14", apVar.b("14"));
                jSONObject.put("15", apVar.b("15"));
                jSONObject.put("16", apVar.b("16"));
                jSONObject.put("17", apVar.b("17"));
                jSONObject.put("18", apVar.b("18"));
                jSONObject.put("19", apVar.b("19"));
                jSONObject.put(BaseWrapper.ENTER_ID_SYSTEM_HELPER, apVar.b(BaseWrapper.ENTER_ID_SYSTEM_HELPER));
                jSONObject.put("21", apVar.b("21"));
                jSONObject.put("22", apVar.b("22"));
                jSONObject.put("23", apVar.b("23"));
                jSONObject.put(Constants.VIA_REPORT_TYPE_CHAT_AIO, apVar.b(Constants.VIA_REPORT_TYPE_CHAT_AIO));
                jSONObject.put(Constants.VIA_REPORT_TYPE_CHAT_AUDIO, apVar.b(Constants.VIA_REPORT_TYPE_CHAT_AUDIO));
                jSONObject.put(Constants.VIA_REPORT_TYPE_CHAT_VIDEO, apVar.b(Constants.VIA_REPORT_TYPE_CHAT_VIDEO));
                jSONObject.put("27", apVar.b("27"));
                jSONObject.put(Constants.VIA_ACT_TYPE_TWENTY_EIGHT, apVar.b(Constants.VIA_ACT_TYPE_TWENTY_EIGHT));
                jSONObject.put("29", apVar.b("29"));
                jSONObject.put(BaseWrapper.ENTER_ID_TOOLKIT, apVar.b(BaseWrapper.ENTER_ID_TOOLKIT));
                jSONObject.put(BaseWrapper.ENTER_ID_OAPS_DEMO, apVar.b(BaseWrapper.ENTER_ID_OAPS_DEMO));
                jSONObject.put("32", apVar.b("32"));
                jSONObject.put(BaseWrapper.ENTER_ID_OAPS_ROAMING, apVar.b(BaseWrapper.ENTER_ID_OAPS_ROAMING));
                jSONObject.put(BaseWrapper.ENTER_ID_OAPS_ASSISTANT_SCREEN, apVar.b(BaseWrapper.ENTER_ID_OAPS_ASSISTANT_SCREEN));
                jSONObject.put(BaseWrapper.ENTER_ID_OAPS_SPEECH_ASSIST, apVar.b(BaseWrapper.ENTER_ID_OAPS_SPEECH_ASSIST));
                jSONObject.put(BaseWrapper.ENTER_ID_OAPS_FLOWMARKET, apVar.b(BaseWrapper.ENTER_ID_OAPS_FLOWMARKET));
                jSONObject.put(BaseWrapper.ENTER_ID_OAPS_GAMESPACE, apVar.b(BaseWrapper.ENTER_ID_OAPS_GAMESPACE));
                jSONObject.put(BaseWrapper.ENTER_ID_OAPS_SYS_CRASH, apVar.b(BaseWrapper.ENTER_ID_OAPS_SYS_CRASH));
                jSONObject.put(BaseWrapper.ENTER_ID_OAPS_SCANNER, apVar.b(BaseWrapper.ENTER_ID_OAPS_SCANNER));
                jSONObject.put(BaseWrapper.ENTER_ID_OAPS_PHONEMANAGER, apVar.b(BaseWrapper.ENTER_ID_OAPS_PHONEMANAGER));
                jSONObject.put("41", apVar.b("41"));
                jSONObject.put("42", apVar.b("42"));
                jSONObject.put(BaseWrapper.ENTER_ID_OAPS_CLOUD, apVar.a(BaseWrapper.ENTER_ID_OAPS_CLOUD));
                jSONObject.put(BaseWrapper.ENTER_ID_OAPS_SECUREPAY, apVar.a(BaseWrapper.ENTER_ID_OAPS_SECUREPAY));
                jSONObject.put("101", apVar.b("101"));
                jSONObject.put("102", apVar.b("102"));
                jSONObject.put("105", apVar.b("105"));
                jSONObject.put("106", apVar.b("106"));
            }
            if (a2.b(dd.J, 1) == 1 && Engine.loadSuccess) {
                at atVar = new at(this.f6369a);
                jSONObject.put(BaseWrapper.ENTER_ID_OAPS_RECENTS, atVar.d(BaseWrapper.ENTER_ID_OAPS_RECENTS));
                if (atVar.a()) {
                    i = 1;
                    jSONObject.put("93", 1);
                } else {
                    i = 1;
                }
                if (atVar.b()) {
                    jSONObject.put("94", i);
                }
                jSONObject.put(BaseWrapper.ENTER_ID_OAPS_HEYTAPMULTIAPP, atVar.d(BaseWrapper.ENTER_ID_OAPS_HEYTAPMULTIAPP));
                jSONObject.put(com.huawei.openalliance.ad.beans.inner.a.Code, atVar.a(com.huawei.openalliance.ad.beans.inner.a.Code));
                jSONObject.put("51", atVar.b("51"));
                jSONObject.put("52", atVar.a(this.f6369a, "52", 0));
                jSONObject.put("55", atVar.c("55"));
                jSONObject.put("66", atVar.a("66"));
                jSONObject.put("67", dg.d());
                jSONObject.put("78", atVar.a("78"));
                jSONObject.put("79", atVar.a("79"));
                ay ayVar = new ay(this.f6369a, 200);
                jSONObject.put(gh.Code, ayVar.a(gh.Code));
                jSONObject.put("71", ayVar.a("71"));
                jSONObject.put("72", ayVar.a("72"));
                jSONObject.put("73", ayVar.a("73"));
                jSONObject.put("74", ayVar.a("74"));
            }
            if (a2.b(dd.M, 1) == 1) {
                aw awVar = new aw(this.f6369a);
                jSONObject.put("53", awVar.a(this.f6369a, "53", 1));
                jSONObject.put("56", awVar.a("56"));
                jSONObject.put("57", awVar.a("57"));
                jSONObject.put("64", dg.a());
            }
            if (a2.b(dd.N, 1) == 1) {
                cq cqVar = new cq();
                jSONObject.put("98", cqVar.a());
                jSONObject.put("107", cqVar.b());
                String d = am.d();
                if (!TextUtils.isEmpty(d)) {
                    jSONObject.put("77", d);
                }
                jSONObject.put("104", am.c());
                jSONObject.put("109", dj.e(this.f6369a));
                aj ajVar = new aj(this.f6369a);
                jSONObject.put("82", ajVar.h());
                String i2 = ajVar.i();
                if (!TextUtils.isEmpty(i2)) {
                    jSONObject.put("83", i2);
                }
                String j = ajVar.j();
                if (!TextUtils.isEmpty(j)) {
                    jSONObject.put("84", j);
                }
                String k = ajVar.k();
                if (!TextUtils.isEmpty(k)) {
                    jSONObject.put("86", k);
                }
            }
            if (a2.b(dd.L, 1) == 1) {
                au auVar = new au(this.f6369a);
                jSONObject.put("95", auVar.b("95"));
                jSONObject.put("96", auVar.a() ? 1 : 0);
                jSONObject.put("97", dg.e());
                try {
                    jSONObject.put("11301", bf.c(com.kwad.sdk.e.b.QO().QN()));
                    jSONObject.put("11302", bf.c(com.kwad.sdk.e.b.QO().getSdkVersion()));
                    jSONObject.put("11303", bf.c(com.kwad.sdk.e.b.QO().getAppId()));
                } catch (Throwable unused) {
                }
            }
            jSONObject.put("11006", e ? 1 : 0);
            jSONObject.put("11029", e2 ? 1 : 0);
            jSONObject.put("11002", Engine.soVersion);
            jSONObject.put("11007", System.currentTimeMillis() - currentTimeMillis);
            jSONObject.put("11017", jSONObject.toString().length());
            return jSONObject;
        } catch (Throwable unused2) {
            return null;
        }
    }

    public String a(String str) {
        JSONObject a2;
        try {
            JSONObject a3 = new ck(str, ci.j).a(this.f6369a);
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
