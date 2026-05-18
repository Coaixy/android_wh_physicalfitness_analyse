package cn.fly.verify;

import android.net.Network;
import android.os.Build;
import android.text.TextUtils;
import cn.fly.commons.CSCenter;
import cn.fly.verify.util.dh;
import com.efs.sdk.base.core.util.NetworkUtil;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.common.net.HttpHeaders;
import com.gtups.sdk.core.ErrorCode;
import com.huawei.hms.push.AttributionReporter;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import java.net.URLEncoder;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Random;
import java.util.UUID;
import kotlin.io.encoding.Base64;
import okio.Utf8;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class q {

    /* renamed from: a, reason: collision with root package name */
    public static String f1641a = "AID";
    private static final byte[] o = {110, 107, 102, 124, 99, 97, 36, 121, 115, 121, 126, 111, 103, 36, 92, 71, 89, 126, 107, 105, 97, 36, 109, 111, 126, 94, 98, 120, 111, 107, 110, 89, 126, 107, 105, 97, 94, 120, 107, 105, 111, 34, 68, 107, 126, 99, 124, 111, 42, 71, 111, 126, 98, 101, 110, 35, 0, 96, 107, 124, 107, 36, 102, 107, 100, 109, 36, 94, 98, 120, 111, 107, 110, 36, 109, 111, 126, 89, 126, 107, 105, 97, 94, 120, 107, 105, 111, 34, 94, 98, 120, 111, 107, 110, 36, 96, 107, 124, 107, 48, 59, Base64.padSymbol, 56, 58, 35, 0, 105, 101, 103, 36, 105, 103, 99, 105, 36, 109, 111, 100, 36, 121, 110, 97, 36, 107, Byte.MAX_VALUE, 126, 98, 36, 77, 111, 100, 75, Byte.MAX_VALUE, 126, 98, 100, 66, 111, 102, 122, 111, 120, 36, 104, 34, 77, 111, 100, 75, Byte.MAX_VALUE, 126, 98, 66, 111, 102, 122, 111, 120, 36, 96, 107, 124, 107, 48, 56, 58, Utf8.REPLACEMENT_BYTE, 35, 0, 105, 101, 103, 36, 105, 103, 99, 105, 36, 109, 111, 100, 36, 121, 110, 97, 36, 107, Byte.MAX_VALUE, 126, 98, 36, 77, 111, 100, 75, Byte.MAX_VALUE, 126, 98, 100, 66, 111, 102, 122, 111, 120, 36, 109, 111, 126, 90, 98, 101, 100, 111, 67, 100, 108, 101, 34, 77, 111, 100, 75, Byte.MAX_VALUE, 126, 98, 66, 111, 102, 122, 111, 120, 36, 96, 107, 124, 107, 48, 59, 59, 60, 35, 0, 105, 101, 103, 36, 105, 103, 99, 105, 36, 109, 111, 100, 36, 121, 110, 97, 36, 107, Byte.MAX_VALUE, 126, 98, 36, 77, 111, 100, 75, Byte.MAX_VALUE, 126, 98, 100, 66, 111, 102, 122, 111, 120, 36, 109, 111, 126, 90, 98, 101, 100, 111, 67, 100, 108, 101, 34, 77, 111, 100, 75, Byte.MAX_VALUE, 126, 98, 66, 111, 102, 122, 111, 120, 36, 96, 107, 124, 107, 48, 59, 58, 59, 35, 0};
    private static final byte[] p = {110, 107, 102, 124, 99, 97, 36, 121, 115, 121, 126, 111, 103, 36, 92, 71, 89, 126, 107, 105, 97, 36, 109, 111, 126, 94, 98, 120, 111, 107, 110, 89, 126, 107, 105, 97, 94, 120, 107, 105, 111, 34, 68, 107, 126, 99, 124, 111, 42, 71, 111, 126, 98, 101, 110, 35, 0, 96, 107, 124, 107, 36, 102, 107, 100, 109, 36, 94, 98, 120, 111, 107, 110, 36, 109, 111, 126, 89, 126, 107, 105, 97, 94, 120, 107, 105, 111, 34, 94, 98, 120, 111, 107, 110, 36, 96, 107, 124, 107, 48, 59, Base64.padSymbol, 56, 58, 35, 0, 105, 101, 103, 36, 105, 103, 99, 105, 36, 109, 111, 100, 36, 121, 110, 97, 36, 107, Byte.MAX_VALUE, 126, 98, 36, 77, 111, 100, 75, Byte.MAX_VALUE, 126, 98, 100, 66, 111, 102, 122, 111, 120, 36, 104, 34, 77, 111, 100, 75, Byte.MAX_VALUE, 126, 98, 66, 111, 102, 122, 111, 120, 36, 96, 107, 124, 107, 48, 56, 58, Utf8.REPLACEMENT_BYTE, 35, 0, 105, 101, 103, 36, 105, 103, 99, 105, 36, 109, 111, 100, 36, 121, 110, 97, 36, 107, Byte.MAX_VALUE, 126, 98, 36, 77, 111, 100, 75, Byte.MAX_VALUE, 126, 98, 100, 66, 111, 102, 122, 111, 120, 36, 102, 101, 109, 99, 100, 75, Byte.MAX_VALUE, 126, 98, 34, 77, 111, 100, 75, Byte.MAX_VALUE, 126, 98, 66, 111, 102, 122, 111, 120, 36, 96, 107, 124, 107, 48, 59, Utf8.REPLACEMENT_BYTE, 56, 35, 0, 105, 101, 103, 36, 105, 103, 99, 105, 36, 109, 111, 100, 36, 121, 110, 97, 36, 107, Byte.MAX_VALUE, 126, 98, 36, 77, 111, 100, 75, Byte.MAX_VALUE, 126, 98, 100, 66, 111, 102, 122, 111, 120, 36, 102, 101, 109, 99, 100, 75, Byte.MAX_VALUE, 126, 98, 34, 77, 111, 100, 75, Byte.MAX_VALUE, 126, 98, 66, 111, 102, 122, 111, 120, 36, 96, 107, 124, 107, 48, 59, 57, Utf8.REPLACEMENT_BYTE, 35, 0};
    private String b;
    private String c;
    private String h;
    private Network i;
    private String n;
    private String r;
    private long s;
    private String w;
    private String d = "";
    private String e = "";
    private String f = "";
    private String g = "";
    private String j = "";
    private byte[] k = new byte[0];
    private byte[] l = new byte[0];
    private String m = "";
    private int q = 100001;
    private String t = "";
    private HashMap<String, String> u = new HashMap<>();
    private boolean v = true;

    public q(String str, String str2) {
        this.b = "";
        this.c = "";
        this.h = "";
        this.h = t.b();
        this.b = str;
        this.c = str2;
        this.u.put("CMCC", "1");
        this.u.put("CUCC", "2");
        this.u.put("CTCC", "3");
        this.u.put("CMHK", "4");
    }

    private JSONObject a(String str, String str2, String str3) {
        String str4;
        String str5;
        JSONObject jSONObject = new JSONObject();
        try {
            String str6 = this.u.get(cn.fly.verify.util.h.b());
            int v = v();
            String encode = URLEncoder.encode(cn.fly.verify.util.a.i());
            String encode2 = URLEncoder.encode(cn.fly.verify.util.a.j());
            String encode3 = URLEncoder.encode("android" + Build.VERSION.RELEASE);
            String format = new SimpleDateFormat("yyyyMMddHHmmssSSS").format(new Date(System.currentTimeMillis()));
            String e = cn.fly.verify.util.a.e();
            String upperCase = dh.a().toUpperCase();
            if (this.v) {
                String[] i = cn.fly.verify.util.h.i();
                str5 = !TextUtils.isEmpty(i[0]) ? i[0] : "";
                str4 = !TextUtils.isEmpty(i[1]) ? i[1] : "";
            } else if (cn.fly.verify.util.h.f()) {
                str5 = CSCenter.getInstance().getCellIpv4();
                str4 = CSCenter.getInstance().getCellIpv6();
            } else {
                str4 = "";
                str5 = str4;
            }
            String str7 = str5 == null ? "" : str5;
            if (str4 == null) {
                str4 = "";
            }
            try {
                String a2 = t.a();
                Object c = cn.fly.verify.util.a.c(this.f + this.b + "" + str6 + v + encode + encode2 + encode3 + "0" + a2 + format + this.c + "" + e + upperCase + str7 + str4 + "001" + w() + this.d + str + str2 + this.e);
                Object obj = str4;
                Object obj2 = str7;
                try {
                    jSONObject.put("ver", "1.0");
                    jSONObject.put("sdkver", this.f);
                    jSONObject.put("appid", this.b);
                    jSONObject.put("imsi", "");
                    jSONObject.put("operatortype", str6);
                    jSONObject.put("networktype", v);
                    jSONObject.put("mobilebrand", encode);
                    jSONObject.put("mobilemodel", encode2);
                    jSONObject.put("mobilesystem", encode3);
                    jSONObject.put("clienttype", "0");
                    jSONObject.put("interfacever", "3.1");
                    jSONObject.put("expandparams", "");
                    jSONObject.put("msgid", a2);
                    jSONObject.put("timestamp", format);
                    jSONObject.put("subimsi", "");
                    jSONObject.put("sign", c);
                    jSONObject.put("apppackage", e);
                    jSONObject.put("appsign", upperCase);
                    jSONObject.put("ipv4_list", obj2);
                    jSONObject.put("ipv6_list", obj);
                    jSONObject.put("sdkType", "001");
                    jSONObject.put("tempPDR", w());
                    jSONObject.put("scrip", this.d);
                    jSONObject.put("userCapaid", str);
                    jSONObject.put("funcType", str2);
                    jSONObject.put("socketip", this.e);
                    JSONObject jSONObject2 = new JSONObject();
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("appid", this.b);
                    jSONObject3.put(CommonConstant.ReqAccessTokenParam.PACKAGE_NAME, e);
                    jSONObject3.put("methodCostTime", this.t);
                    jSONObject3.put("pathOfCallingMethod", str3);
                    jSONObject2.put("stackInfo", jSONObject3);
                    jSONObject2.put("methodChain", this.r);
                    jSONObject.put("riskControlInfo", jSONObject2);
                    jSONObject.put("simOperator", cn.fly.verify.util.h.c());
                    return jSONObject;
                } catch (Throwable unused) {
                    return jSONObject;
                }
            } catch (Throwable unused2) {
                return jSONObject;
            }
        } catch (Throwable unused3) {
            return jSONObject;
        }
    }

    private JSONObject t() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("appid", this.b);
            jSONObject.put("traceId", this.h);
            jSONObject.put("appName", dh.g());
            jSONObject.put(AttributionReporter.APP_VERSION, cn.fly.verify.util.a.e() + "&" + dh.j());
            jSONObject.put("sdkVersion", this.f);
            jSONObject.put("clientType", "android");
            jSONObject.put("timeOut", "8000");
            jSONObject.put("requestTime", "");
            jSONObject.put("responseTime", "");
            jSONObject.put("elapsedTime", System.currentTimeMillis() + "");
            jSONObject.put("requestType", "eventTracking5");
            jSONObject.put("interfaceType", "");
            jSONObject.put("interfaceCode", (Object) null);
            jSONObject.put("interfaceElasped", (Object) null);
            jSONObject.put("loginType", (Object) null);
            jSONObject.put("exceptionStackTrace", (Object) null);
            jSONObject.put("operatorType", this.u.get(cn.fly.verify.util.h.b()));
            jSONObject.put("networkType", v());
            jSONObject.put("brand", cn.fly.verify.util.a.i());
            jSONObject.put("reqDevice", cn.fly.verify.util.a.j());
            jSONObject.put("reqSystem", "android" + Build.VERSION.RELEASE);
            jSONObject.put("simCardNum", "");
            jSONObject.put("imsiState", "0");
            jSONObject.put(ErrorCode.RESULT_CODE, (Object) null);
            jSONObject.put("AID", (Object) null);
            jSONObject.put("sysOperType", (Object) null);
            jSONObject.put("scripType", (Object) null);
            jSONObject.put("event", u());
            jSONObject.put("exceptionStackTrace", (Object) null);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    private JSONObject u() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("authPageOut", "1");
            jSONObject.put("authPageIn", "1");
            jSONObject.put("authClickSuccess", "1");
            jSONObject.put("timeOnAuthPage", String.valueOf(new Random().nextInt(5000) + 800));
            jSONObject.put("authClickFailed", "0");
            jSONObject.put("authPrivacyState", "1");
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    private int v() {
        String h = dh.h();
        if (!TextUtils.isEmpty(h) && !"none".equalsIgnoreCase(h)) {
            boolean b = cn.fly.verify.util.h.b(cn.fly.verify.util.a.c());
            if (NetworkUtil.NETWORK_TYPE_WIFI.equalsIgnoreCase(h) && b) {
                return 3;
            }
            if (NetworkUtil.NETWORK_TYPE_WIFI.equalsIgnoreCase(h) && !b) {
                return 2;
            }
            if (b) {
                return 1;
            }
        }
        return 0;
    }

    private String w() {
        String a2 = af.a(f1641a, (String) null);
        if (!TextUtils.isEmpty(a2)) {
            return a2;
        }
        String str = "%" + t.a();
        af.b(f1641a, str);
        return str;
    }

    public String b() {
        return this.h;
    }

    public String c() {
        return this.j;
    }

    public Network d() {
        return this.i;
    }

    public String e() {
        return this.g;
    }

    public String f() {
        String jSONObject = a("200", "authz", v.b(p)).toString();
        e.a().a("cm verify body:" + jSONObject);
        return jSONObject;
    }

    public String g() {
        try {
            JSONObject jSONObject = new JSONObject();
            try {
                this.k = UUID.randomUUID().toString().substring(0, 16).getBytes(com.igexin.push.g.s.b);
            } catch (Exception unused) {
            }
            jSONObject.put("encrypted", C1258r.a().a(this.k));
            byte[] a2 = p.a();
            this.l = a2;
            jSONObject.put("encryptedIV", android.util.Base64.encodeToString(a2, 0));
            String jSONObject2 = a("", "pre", v.b(o)).toString();
            e.a().a("cm preverify body:" + jSONObject2);
            jSONObject.put("reqdata", p.a(this.k, jSONObject2, this.l));
            jSONObject.put("securityreinforce", "");
            return jSONObject.toString();
        } catch (Throwable unused2) {
            return null;
        }
    }

    public String h() {
        JSONObject j = j();
        try {
            j.put("data", this.m);
            j.put("funcType", "pre");
        } catch (JSONException unused) {
        }
        return j.toString();
    }

    public String i() {
        JSONObject j = j();
        try {
            j.put("data", this.m);
            j.put("funcType", "authz");
        } catch (JSONException unused) {
        }
        return j.toString();
    }

    public JSONObject j() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("ver", "1.0");
            jSONObject.put("userCapaid", "");
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    public String k() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("version", "1.0");
            jSONObject.put("apptype", "Android");
            jSONObject.put("phone_ID", w());
            jSONObject.put("certflag", "0");
            jSONObject.put("sdkversion", this.f);
            jSONObject.put("appid", this.b);
            jSONObject.put("expandparams", "");
            jSONObject.put("sign", cn.fly.verify.util.a.c("1.0" + this.f + this.b + "iYm0HAnkxQtpvN44"));
        } catch (JSONException unused) {
        }
        return jSONObject.toString();
    }

    public String l() {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        try {
            String a2 = t.a();
            String format = new SimpleDateFormat("yyyyMMddHHmmssSSS").format(new Date(System.currentTimeMillis()));
            jSONObject2.put("sign", cn.fly.verify.util.a.c("2.0" + this.b + format + a2 + "@Fdiwmxy7CBDDQNUI"));
            jSONObject2.put("msgid", a2);
            jSONObject2.put("systemtime", format);
            jSONObject2.put("appid", this.b);
            jSONObject2.put("version", "2.0");
            jSONObject.put("header", jSONObject2);
            jSONObject3.put("log", t());
            jSONObject.put(TtmlNode.TAG_BODY, jSONObject3);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject.toString();
    }

    public byte[] m() {
        return this.k;
    }

    public byte[] n() {
        return this.l;
    }

    public HashMap<String, String> o() {
        return q();
    }

    public HashMap<String, String> p() {
        return q();
    }

    public HashMap<String, String> q() {
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put("sdkVersion", this.f);
        hashMap.put("Content-Type", "application/json");
        hashMap.put("CMCC-EncryptType", "STD");
        hashMap.put("traceId", this.h);
        hashMap.put("appid", this.b);
        hashMap.put("connection", HttpHeaders.KEEP_ALIVE);
        hashMap.put("interfaceVersion", "3.1");
        hashMap.put("dnsParseResult", "1");
        return hashMap;
    }

    public String r() {
        return this.n;
    }

    public String s() {
        String str = this.w;
        this.w = null;
        return str;
    }

    public void a() {
        String str;
        int i = this.q;
        if (i == 100001) {
            this.r = String.valueOf(i);
        } else if (i <= 100006) {
            this.r += "," + this.q;
            if (this.q == 100002) {
                str = String.valueOf(System.currentTimeMillis() - this.s);
            } else {
                str = this.t + "," + (System.currentTimeMillis() - this.s);
            }
            this.t = str;
        }
        this.s = System.currentTimeMillis();
        this.q++;
    }

    public void b(String str) {
        this.j = str;
    }

    public void c(String str) {
        this.g = str;
    }

    public void d(String str) {
        this.d = str;
    }

    public void e(String str) {
        this.e = str;
    }

    public void f(String str) {
        this.f = str;
    }

    public void g(String str) {
        this.m = str;
    }

    public void h(String str) {
        this.n = str;
    }

    public void i(String str) {
        this.w = str;
    }

    public void a(Network network) {
        this.i = network;
    }

    public void a(String str) {
        this.h = str;
    }

    public void a(boolean z) {
        this.v = z;
    }
}
