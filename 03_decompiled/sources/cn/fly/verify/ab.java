package cn.fly.verify;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import cn.fly.verify.util.dh;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.tencent.connect.common.Constants;
import com.umeng.analytics.pro.aw;
import com.umeng.analytics.pro.bm;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import java.util.TimeZone;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class ab {

    /* renamed from: a, reason: collision with root package name */
    public static boolean f1583a;
    private static int b;

    public static int a() {
        int i = b;
        b = 0;
        return i;
    }

    private String b(Context context, String str) throws Throwable {
        return ae.b(str, ae.b(context), ae.b().getBytes(), false);
    }

    private String a(Context context, String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            String valueOf = String.valueOf(System.currentTimeMillis());
            jSONObject2.put("key", str);
            jSONObject2.put(com.alipay.sdk.packet.e.j, "1.0");
            jSONObject2.put("auth", af.a("auth", ""));
            jSONObject2.put("sdk_version", "1.0.4");
            jSONObject2.put("timestamp", valueOf);
            jSONObject2.put(bm.M, TimeZone.getDefault().getDisplayName(false, 0));
            JSONObject jSONObject3 = new JSONObject();
            int i = 1;
            jSONObject3.put("os", 1);
            jSONObject3.put("os_version", cn.fly.verify.util.a.g());
            jSONObject3.put("model", cn.fly.verify.util.a.j());
            jSONObject3.put("manufacturer", cn.fly.verify.util.a.h());
            jSONObject3.put(bm.ai, ae.d(context));
            jSONObject3.put(com.hihonor.adsdk.base.g.j.e.a.e, ae.f(context));
            jSONObject3.put(com.hihonor.adsdk.base.g.j.e.a.f, ae.g(context));
            jSONObject3.put("device_id", ae.a(context));
            jSONObject3.put("imei", "");
            jSONObject3.put(SocializeProtocolConstants.PROTOCOL_KEY_ANDROID_ID, "");
            if (af.a("config_oa", false)) {
                jSONObject3.put(com.hihonor.adsdk.base.g.j.e.a.hnadsw, dh.k());
            }
            jSONObject2.put(com.alipay.sdk.packet.e.n, jSONObject3);
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("connect_type", 2);
            jSONObject4.put(bm.P, 1);
            jSONObject2.put("network", jSONObject4);
            e.a().a("JsCmcc init jSONObject: " + jSONObject2.toString());
            af.b("security_key", ae.b());
            jSONObject.put("info", ae.a(jSONObject2.toString(), ae.b(context), ae.b().getBytes(), true));
            jSONObject.put("timestamp", valueOf);
            jSONObject.put(Constants.PARAM_PLATFORM, 1);
            jSONObject.put("encrypt", "2");
            String a2 = af.a("pkvl", "");
            if (!TextUtils.isEmpty(a2)) {
                String[] split = TextUtils.split(a2, ":");
                if (split.length > 1) {
                    i = Integer.parseInt(split[0]);
                }
            }
            jSONObject.put("pkv", i);
            jSONObject2.put("pkcr", af.a("pkresult", (String) null));
            jSONObject.put("sdk_version", "1.0.4");
            jSONObject.put("config_version", af.a("config_version", 2));
            jSONObject.put("app_version", dh.j());
            jSONObject.put("sign", ae.a(valueOf + "&1&1.0.4", str));
            e.a().a("JsCmcc init jSONObject4: " + jSONObject.toString());
        } catch (Throwable th) {
            e.a().a(th);
        }
        return jSONObject.toString();
    }

    private void b(Context context, String str, d dVar) {
        String str2;
        try {
            JSONObject jSONObject = new JSONObject(str);
            int optInt = jSONObject.optInt("code", -1);
            String optString = jSONObject.optString("msg", "无错误信息返回");
            if (optInt == 0) {
                String optString2 = jSONObject.optString(TtmlNode.TAG_BODY);
                if (TextUtils.isEmpty(optString2)) {
                    e.a().a("JsCmcc init body is empty");
                    if (dVar == null) {
                        return;
                    } else {
                        str2 = "body empty";
                    }
                } else {
                    String b2 = b(context, optString2);
                    e.a().a("JsCmcc, init decode: " + b2);
                    if (!TextUtils.isEmpty(b2)) {
                        JSONObject jSONObject2 = new JSONObject(b2);
                        af.b("config_version", jSONObject2.optInt("configVersion", 2));
                        af.b("config_oa", jSONObject2.optBoolean("configOa", false));
                        af.b("auth", jSONObject2.optString("auth", ""));
                        String optString3 = jSONObject2.optString("status", "2");
                        af.b("uaid_switch", jSONObject2.optString("uas", "1"));
                        if ("2".equals(optString3)) {
                            String optString4 = jSONObject2.optString("cm1", "");
                            if (!TextUtils.isEmpty(optString4)) {
                                af.b("cm1", optString4);
                                af.b("config_info_last_update_time", System.currentTimeMillis());
                                if (dVar != null) {
                                    dVar.a("js_init_success", optString4);
                                }
                            } else if (dVar != null) {
                                dVar.a("js_init_failure", "cm1 empty");
                            }
                            String optString5 = jSONObject2.optString("sw", "");
                            if (!TextUtils.isEmpty(optString5)) {
                                af.b("maatru", new JSONObject(optString5).optString("maatru"));
                            }
                            af.b("pkcs", jSONObject2.optString("pkcs", "7"));
                            String optString6 = jSONObject2.optString("pkvl");
                            if (!TextUtils.isEmpty(optString6)) {
                                af.b("pkvl", new String(Base64.decode(optString6, 0)));
                            }
                            af.b("config_info_exp", jSONObject2.optInt(aw.b, 10));
                            ae.c(context);
                            return;
                        }
                        if (dVar == null) {
                            return;
                        } else {
                            str2 = "status not 2";
                        }
                    } else if (dVar == null) {
                        return;
                    } else {
                        str2 = "decode empty";
                    }
                }
            } else {
                if (dVar == null) {
                    return;
                }
                str2 = optInt + ":" + optString;
            }
            dVar.a("js_init_failure", str2);
        } catch (Throwable th) {
            e.a().a(th);
            if (dVar != null) {
                dVar.a("js_init_failure", aj.a(th));
            }
        }
    }

    public void a(Context context, String str, d dVar) {
        f1583a = true;
        b++;
        boolean z = System.currentTimeMillis() > af.a("config_info_last_update_time", 0L) + (((long) (af.a("config_info_exp", 10) * 60)) * 1000);
        if (z) {
            String a2 = a(context, str);
            e.a().a("JsCmcc init body: " + a2);
            if (dVar != null) {
                try {
                    dVar.b("js_init_start");
                } catch (Throwable th) {
                    e.a().a(th);
                    if (dVar != null) {
                        dVar.a("js_init_failure", aj.a(th));
                    }
                    f1583a = false;
                    return;
                }
            }
            String a3 = new ad().a(null, "https://api.ccidcall.cn/uaid/v2/auth/precheck/config", null, a2);
            e.a().a("JsCmcc init response: " + a3);
            if (TextUtils.isEmpty(a3)) {
                if (dVar != null) {
                    dVar.a("js_init_failure", "response empty");
                }
                f1583a = false;
                return;
            }
            b(context, a3, dVar);
        } else if (!z && dVar != null) {
            dVar.b("js_init_cache");
        }
        if (dVar != null) {
            dVar.d();
        }
        f1583a = false;
    }
}
