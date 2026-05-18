package com.zx.a.I8b7;

import android.annotation.SuppressLint;
import android.net.ConnectivityManager;
import android.net.Network;
import android.text.TextUtils;
import com.amap.api.services.district.DistrictSearchQuery;
import com.google.android.exoplayer2.audio.AacUtil;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.gtups.sdk.core.ErrorCode;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import com.zx.module.annotation.Java2C;
import com.zx.module.base.Callback;
import java.io.BufferedWriter;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Timer;
import java.util.TimerTask;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class a4 {

    /* renamed from: a, reason: collision with root package name */
    public final String[] f12605a = f();
    public final String[] b = d();
    public final String[] c = c();

    @SuppressLint({"NewApi"})
    public class a extends ConnectivityManager.NetworkCallback {

        /* renamed from: a, reason: collision with root package name */
        public ConnectivityManager f12606a;
        public Callback b;
        public TimerTask d;
        public JSONObject e;
        public int f;
        public final AtomicBoolean g = new AtomicBoolean(false);
        public Timer c = new Timer();

        /* renamed from: com.zx.a.I8b7.a4$a$a, reason: collision with other inner class name */
        public class C1218a extends TimerTask {
            public C1218a(a4 a4Var) {
            }

            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                try {
                    a aVar = a.this;
                    Callback callback = aVar.b;
                    if (callback != null) {
                        callback.callback(a4.this.a("wifi 情况下切换数据网络超时, 检查是否打开数据网络!", 1));
                    }
                } catch (JSONException e) {
                    c3.a(e);
                }
            }
        }

        public a(JSONObject jSONObject, ConnectivityManager connectivityManager, Callback callback, int i) {
            this.e = jSONObject;
            this.f = i;
            this.f12606a = connectivityManager;
            this.b = callback;
            C1218a c1218a = new C1218a(a4.this);
            this.d = c1218a;
            this.c.schedule(c1218a, 7000L);
        }

        @Java2C.Method2C
        private native void a(Network network, String str);

        public final b a(Network network) throws Throwable {
            HttpURLConnection httpURLConnection = (HttpURLConnection) network.openConnection(new URL(a4.this.b[0]));
            httpURLConnection.setConnectTimeout(AacUtil.AAC_HE_V2_MAX_RATE_BYTES_PER_SECOND);
            httpURLConnection.setReadTimeout(AacUtil.AAC_HE_V2_MAX_RATE_BYTES_PER_SECOND);
            httpURLConnection.setRequestMethod("POST");
            httpURLConnection.connect();
            JSONObject a2 = a4.this.a();
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(httpURLConnection.getOutputStream(), "UTF-8"));
            bufferedWriter.write(a2.toString());
            bufferedWriter.close();
            JSONObject jSONObject = new JSONObject(c2.a(e1.b("text/json; charset=utf-8"), httpURLConnection.getContentLength(), httpURLConnection.getResponseCode() == 200 ? httpURLConnection.getInputStream() : httpURLConnection.getErrorStream()).b()).getJSONObject(TtmlNode.TAG_BODY);
            String string = jSONObject.getString(ErrorCode.RESULT_CODE);
            jSONObject.getString("resultDesc");
            httpURLConnection.disconnect();
            if (!"103000".equals(string)) {
                return new b(false, a4.this.a(jSONObject.toString(), "cmcc"));
            }
            String string2 = jSONObject.getString("token");
            a4.this.a(this.e, this.b, this.f, "cmcc", string2, null);
            return new b(true, string2);
        }

        public final b b(Network network) throws Throwable {
            HttpURLConnection httpURLConnection = (HttpURLConnection) network.openConnection(new URL(a4.this.c[0]));
            httpURLConnection.setConnectTimeout(AacUtil.AAC_HE_V2_MAX_RATE_BYTES_PER_SECOND);
            httpURLConnection.setReadTimeout(AacUtil.AAC_HE_V2_MAX_RATE_BYTES_PER_SECOND);
            httpURLConnection.setRequestProperty("Content-type", "application/x-www-form-urlencoded; charset=UTF-8");
            httpURLConnection.setRequestProperty("Charset", "UTF-8");
            httpURLConnection.setRequestMethod("POST");
            httpURLConnection.connect();
            String substring = UUID.randomUUID().toString().replaceAll("-", "").substring(0, 16);
            String a2 = a4.this.a(substring);
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(httpURLConnection.getOutputStream(), "UTF-8"));
            bufferedWriter.write(a2);
            bufferedWriter.close();
            JSONObject jSONObject = new JSONObject(c2.a(e1.b(""), httpURLConnection.getContentLength(), httpURLConnection.getResponseCode() == 200 ? httpURLConnection.getInputStream() : httpURLConnection.getErrorStream()).b());
            httpURLConnection.disconnect();
            jSONObject.getString("msg");
            int i = jSONObject.getInt("result");
            String optString = jSONObject.optString("data");
            if (i != 0 || TextUtils.isEmpty(optString)) {
                return new b(false, a4.this.a(jSONObject.toString(), SocializeProtocolConstants.PROTOCOL_KEY_COMMENT_TEXT));
            }
            String b = a4.this.b(substring, optString);
            a4.this.a(this.e, this.b, this.f, SocializeProtocolConstants.PROTOCOL_KEY_COMMENT_TEXT, b, null);
            return new b(true, b);
        }

        public final b c(Network network) throws Throwable {
            a4 a4Var = a4.this;
            String b = a4Var.b(a4Var.f12605a[0]);
            c3.a("unicomUAIDNisportalUrl: " + b);
            HttpURLConnection httpURLConnection = (HttpURLConnection) network.openConnection(new URL(b));
            httpURLConnection.setConnectTimeout(AacUtil.AAC_HE_V2_MAX_RATE_BYTES_PER_SECOND);
            httpURLConnection.setReadTimeout(AacUtil.AAC_HE_V2_MAX_RATE_BYTES_PER_SECOND);
            httpURLConnection.connect();
            JSONObject jSONObject = new JSONObject(c2.a(e1.b("text/json; charset=utf-8"), httpURLConnection.getContentLength(), httpURLConnection.getResponseCode() == 200 ? httpURLConnection.getInputStream() : httpURLConnection.getErrorStream()).b());
            String optString = jSONObject.optString("authurl");
            if (TextUtils.isEmpty(optString)) {
                return new b(false, a4.this.a(jSONObject.toString(), "unicom"));
            }
            String b2 = a4.this.b(optString);
            c3.a("unicomUAIDAuthUrl: " + b2);
            HttpURLConnection httpURLConnection2 = (HttpURLConnection) network.openConnection(new URL(b2));
            httpURLConnection2.setConnectTimeout(AacUtil.AAC_HE_V2_MAX_RATE_BYTES_PER_SECOND);
            httpURLConnection2.setReadTimeout(AacUtil.AAC_HE_V2_MAX_RATE_BYTES_PER_SECOND);
            httpURLConnection2.connect();
            JSONObject jSONObject2 = new JSONObject(c2.a(e1.b("text/json; charset=utf-8"), httpURLConnection2.getContentLength(), httpURLConnection2.getResponseCode() == 200 ? httpURLConnection2.getInputStream() : httpURLConnection2.getErrorStream()).b());
            String optString2 = jSONObject2.optString("code");
            if (TextUtils.isEmpty(optString2)) {
                return new b(false, a4.this.a(jSONObject2.toString(), "unicom"));
            }
            c3.a("unicomUAID code: " + optString2);
            a(network, optString2);
            httpURLConnection.disconnect();
            httpURLConnection2.disconnect();
            a4.this.a(this.e, this.b, this.f, "unicom", optString2, jSONObject2.optString(DistrictSearchQuery.KEYWORDS_PROVINCE, null));
            return new b(true, optString2);
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(Network network) {
            super.onAvailable(network);
            try {
                if (this.g.getAndSet(true)) {
                    return;
                }
                c3.a("zx 网络切换: 使用移动网络访问");
                this.d.cancel();
                this.c.cancel();
                JSONArray jSONArray = new JSONArray();
                b a2 = a(network);
                if (!a2.f12608a) {
                    jSONArray.put(a2.b);
                    b c = c(network);
                    if (!c.f12608a) {
                        jSONArray.put(c.b);
                        b b = b(network);
                        if (!b.f12608a) {
                            jSONArray.put(b.b);
                            this.b.callback(a4.this.a(jSONArray.toString(), 1));
                        }
                    }
                }
                this.f12606a.unregisterNetworkCallback(this);
            } catch (Throwable th) {
                c3.a(th);
                Callback callback = this.b;
                if (callback != null) {
                    try {
                        callback.callback(a4.this.a(th.getMessage(), 1));
                        this.f12606a.unregisterNetworkCallback(this);
                    } catch (JSONException e) {
                        c3.a(e);
                    }
                }
            }
        }
    }

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        public boolean f12608a;
        public String b;

        public b(boolean z, String str) {
            this.f12608a = z;
            this.b = str;
        }
    }

    public static final class c {

        /* renamed from: a, reason: collision with root package name */
        public static final a4 f12609a = new a4();
    }

    @Java2C.Method2C
    private native b a(JSONObject jSONObject, Callback callback, int i) throws Throwable;

    /* JADX INFO: Access modifiers changed from: private */
    @Java2C.Method2C
    public native String a(String str) throws Exception;

    /* JADX INFO: Access modifiers changed from: private */
    @Java2C.Method2C
    public native JSONObject a() throws JSONException;

    @Java2C.Method2C
    private native b b(JSONObject jSONObject, Callback callback, int i) throws Throwable;

    /* JADX INFO: Access modifiers changed from: private */
    @Java2C.Method2C
    public native String b(String str);

    /* JADX INFO: Access modifiers changed from: private */
    @Java2C.Method2C
    public native String b(String str, String str2) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidAlgorithmParameterException, InvalidKeyException, BadPaddingException, IllegalBlockSizeException, JSONException;

    @Java2C.Method2C
    private final native String[] b();

    @Java2C.Method2C
    private native void c(JSONObject jSONObject, Callback callback, int i) throws Throwable;

    @Java2C.Method2C
    private final native String[] c();

    @Java2C.Method2C
    private native b d(JSONObject jSONObject, Callback callback, int i) throws Throwable;

    @Java2C.Method2C
    private final native String[] d();

    @Java2C.Method2C
    private native String e();

    @Java2C.Method2C
    private final native String[] f();

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0069, code lost:
    
        if ((r3.isWifiEnabled() && (r4 == null ? 0 : r4.getIpAddress()) != 0) != false) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void e(org.json.JSONObject r10, com.zx.module.base.Callback r11, int r12) throws java.lang.Throwable {
        /*
            r9 = this;
            android.content.Context r0 = com.zx.a.I8b7.x3.f12732a
            java.lang.String r1 = "android.permission.ACCESS_WIFI_STATE"
            r2 = 0
            boolean r0 = com.zx.a.I8b7.j4.a(r0, r1, r2)
            android.content.Context r1 = com.zx.a.I8b7.x3.f12732a
            java.lang.String r3 = "android.permission.CHANGE_NETWORK_STATE"
            boolean r1 = com.zx.a.I8b7.j4.a(r1, r3, r2)
            if (r0 == 0) goto Laf
            if (r1 == 0) goto Laf
            android.content.Context r0 = com.zx.a.I8b7.x3.f12732a
            java.lang.String r1 = "getUAID:forceSendRequestByMobileData with cb"
            com.zx.a.I8b7.c3.a(r1)
            r1 = 1
            java.lang.String r3 = "phone"
            java.lang.Object r3 = r0.getSystemService(r3)     // Catch: java.lang.Exception -> L3b
            android.telephony.TelephonyManager r3 = (android.telephony.TelephonyManager) r3     // Catch: java.lang.Exception -> L3b
            java.lang.Class r4 = r3.getClass()     // Catch: java.lang.Exception -> L3b
            java.lang.String r5 = "getDataEnabled"
            r6 = 0
            java.lang.reflect.Method r4 = r4.getDeclaredMethod(r5, r6)     // Catch: java.lang.Exception -> L3b
            java.lang.Object r3 = r4.invoke(r3, r6)     // Catch: java.lang.Exception -> L3b
            java.lang.Boolean r3 = (java.lang.Boolean) r3     // Catch: java.lang.Exception -> L3b
            boolean r3 = r3.booleanValue()     // Catch: java.lang.Exception -> L3b
            goto L3c
        L3b:
            r3 = r1
        L3c:
            if (r3 == 0) goto La0
            java.lang.String r3 = "wifi"
            java.lang.Object r4 = r0.getSystemService(r3)
            android.net.wifi.WifiManager r4 = (android.net.wifi.WifiManager) r4
            boolean r4 = r4.isWifiEnabled()
            if (r4 == 0) goto L6c
            java.lang.Object r3 = r0.getSystemService(r3)
            android.net.wifi.WifiManager r3 = (android.net.wifi.WifiManager) r3
            android.net.wifi.WifiInfo r4 = r3.getConnectionInfo()
            if (r4 != 0) goto L5a
            r4 = r2
            goto L5e
        L5a:
            int r4 = r4.getIpAddress()
        L5e:
            boolean r3 = r3.isWifiEnabled()
            if (r3 == 0) goto L68
            if (r4 == 0) goto L68
            r3 = r1
            goto L69
        L68:
            r3 = r2
        L69:
            if (r3 == 0) goto L6c
            goto L6d
        L6c:
            r1 = r2
        L6d:
            if (r1 == 0) goto L97
            java.lang.String r1 = "connectivity"
            java.lang.Object r0 = r0.getSystemService(r1)
            android.net.ConnectivityManager r0 = (android.net.ConnectivityManager) r0
            android.net.NetworkRequest$Builder r1 = new android.net.NetworkRequest$Builder
            r1.<init>()
            r3 = 12
            r1.addCapability(r3)
            r1.addTransportType(r2)
            android.net.NetworkRequest r1 = r1.build()
            com.zx.a.I8b7.a4$a r2 = new com.zx.a.I8b7.a4$a
            r3 = r2
            r4 = r9
            r5 = r10
            r6 = r0
            r7 = r11
            r8 = r12
            r3.<init>(r5, r6, r7, r8)
            r0.requestNetwork(r1, r2)
            goto Lb7
        L97:
            java.lang.String r0 = "zx 网络切换: 直接可以使用移动网络访问"
            com.zx.a.I8b7.c3.a(r0)
            r9.c(r10, r11, r12)
            goto Lb7
        La0:
            java.lang.String r10 = "zx 网络切换: 移动网络不可用，提示请打开移动网络"
            com.zx.a.I8b7.c3.a(r10)
            java.lang.String r10 = r9.a(r10, r1)
            com.zx.a.I8b7.m$a r11 = (com.zx.a.I8b7.m.a) r11
            r11.callback(r10)
            goto Lb7
        Laf:
            java.lang.String r0 = "开始执行getUAID333"
            com.zx.a.I8b7.c3.a(r0)
            r9.c(r10, r11, r12)
        Lb7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zx.a.I8b7.a4.e(org.json.JSONObject, com.zx.module.base.Callback, int):void");
    }

    public final void a(JSONObject jSONObject, Callback callback, int i, String str, String str2, String str3) throws Throwable {
        if (i == 0) {
            try {
                callback.callback(a(e2.b(jSONObject, str, str2, str3), 0));
                return;
            } catch (Throwable th) {
                String message = th.getMessage();
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("msg", message);
                jSONObject2.put("code", 10011);
                callback.callback(jSONObject2.toString());
                return;
            }
        }
        if (i != 1) {
            if (i != 2) {
                return;
            }
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("code", str2);
            jSONObject3.put("type", str);
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("data", jSONObject3);
            jSONObject4.put("code", 0);
            callback.callback(jSONObject4.toString());
            return;
        }
        String string = jSONObject.getString("callerId");
        JSONObject jSONObject5 = new JSONObject();
        jSONObject5.put("data", w.d(string + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + x3.g + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + x3.a(x3.h) + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + str + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + str2, b()[0]));
        jSONObject5.put("code", 0);
        callback.callback(jSONObject5.toString());
    }

    public final String a(String str, int i) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("data", str);
        jSONObject.put("code", i);
        return jSONObject.toString();
    }

    public final String a(String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("msg", str);
        jSONObject.put("code", 10010);
        jSONObject.put("isp", str2);
        return jSONObject.toString();
    }
}
