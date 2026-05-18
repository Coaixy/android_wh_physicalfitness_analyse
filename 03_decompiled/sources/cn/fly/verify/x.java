package cn.fly.verify;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.Network;
import android.text.TextUtils;
import android.webkit.WebSettings;
import cn.fly.verify.common.exception.VerifyException;
import cn.fly.verify.util.dh;
import com.google.common.net.HttpHeaders;
import com.tianmu.http.constant.HttpConstant;
import com.umeng.analytics.pro.aw;
import java.io.ByteArrayOutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.net.UnknownHostException;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class x {

    /* renamed from: a, reason: collision with root package name */
    private HashMap<String, Object> f1655a;
    private HashMap<String, Object> b;
    private int c;
    private d d;
    private boolean e;

    public x(HashMap<String, Object> hashMap, HashMap<String, Object> hashMap2, boolean z) {
        this.f1655a = hashMap;
        this.b = hashMap2;
        this.e = z;
    }

    private String b(Context context) {
        String str;
        try {
            str = WebSettings.getDefaultUserAgent(context);
        } catch (Exception unused) {
            str = null;
        }
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if (charAt <= 31 || charAt >= 127) {
                sb.append(String.format("\\u%04x", Integer.valueOf(charAt)));
            } else {
                sb.append(charAt);
            }
        }
        return sb.toString();
    }

    public x a(d dVar) {
        this.d = dVar;
        return this;
    }

    private HashMap<String, Object> b(Network network, String str, HttpURLConnection httpURLConnection) throws Throwable {
        String message;
        HashMap<String, Object> hashMap = new HashMap<>();
        int responseCode = httpURLConnection != null ? httpURLConnection.getResponseCode() : -1;
        if (responseCode == 200) {
            message = a(httpURLConnection, "UTF-8");
            hashMap.put("code", 0);
        } else if (responseCode == 301 || responseCode == 302) {
            String headerField = httpURLConnection.getHeaderField("Location");
            String headerField2 = httpURLConnection.getHeaderField(HttpHeaders.SET_COOKIE);
            String path = httpURLConnection.getURL().getPath();
            if (!TextUtils.isEmpty(headerField)) {
                HttpURLConnection a2 = a(network, headerField);
                if (TextUtils.isEmpty(headerField2)) {
                    a2.setRequestProperty(HttpHeaders.COOKIE, "");
                } else {
                    "/ctcnet/gctcmc.do".equals(path);
                    a2.setRequestProperty(HttpHeaders.COOKIE, headerField2);
                }
                return a(network, "GET", a2);
            }
            Throwable th = new Throwable("CU_NO_REDIRECT_ADDRESS_CODE");
            hashMap.put("code", 1);
            message = th.getMessage();
        } else {
            Throwable th2 = new Throwable("CU_SERVER_RESPONSE_CODE");
            hashMap.put("code", 1);
            message = responseCode + ":" + th2.getMessage();
        }
        hashMap.put("res", message);
        return hashMap;
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x000e A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String a(android.content.Context r2) {
        /*
            r1 = this;
            if (r2 == 0) goto L7
            java.lang.String r2 = r1.b(r2)     // Catch: java.lang.Throwable -> L7
            goto L8
        L7:
            r2 = 0
        L8:
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 == 0) goto L10
            java.lang.String r2 = "Mozilla/5.0 (Linux; U; Android %s) AppleWebKit/533.1 (KHTML, like Gecko) Version/4.0 %sSafari/533.1"
        L10:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.fly.verify.x.a(android.content.Context):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x0028 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String a(java.net.HttpURLConnection r5, java.lang.String r6) {
        /*
            r4 = this;
            r0 = 0
            if (r5 == 0) goto L25
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L25
            r1.<init>()     // Catch: java.lang.Throwable -> L25
            java.io.InputStream r5 = r5.getInputStream()     // Catch: java.lang.Throwable -> L26
            java.io.BufferedReader r2 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L26
            java.io.InputStreamReader r3 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L26
            r3.<init>(r5, r6)     // Catch: java.lang.Throwable -> L26
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L26
        L16:
            java.lang.String r5 = r2.readLine()     // Catch: java.lang.Throwable -> L26
            if (r5 == 0) goto L26
            r1.append(r5)     // Catch: java.lang.Throwable -> L26
            r5 = 10
            r1.append(r5)     // Catch: java.lang.Throwable -> L26
            goto L16
        L25:
            r1 = r0
        L26:
            if (r1 != 0) goto L29
            return r0
        L29:
            java.lang.String r5 = r1.toString()
            java.lang.String r5 = r5.trim()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.fly.verify.x.a(java.net.HttpURLConnection, java.lang.String):java.lang.String");
    }

    @SuppressLint({"DefaultLocale"})
    public HttpURLConnection a(Network network, String str) throws Throwable {
        if (TextUtils.isEmpty(str)) {
            throw new Throwable("CU_HTTP_URL_EMPTY");
        }
        URL url = new URL(str);
        String h = dh.h();
        URLConnection uRLConnection = network != null ? (HttpURLConnection) network.openConnection(url) : null;
        if (uRLConnection == null) {
            uRLConnection = url.openConnection();
        } else if (h.equalsIgnoreCase("WIFI")) {
            h = "2";
        }
        if (uRLConnection == null) {
            throw new Throwable("CU_HTTP_CHANNEL_OPEN_FAILED");
        }
        HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnection;
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setConnectTimeout(30000);
        httpURLConnection.setReadTimeout(30000);
        httpURLConnection.setInstanceFollowRedirects(false);
        httpURLConnection.setRequestProperty("user-agent", a(cn.fly.verify.util.a.c()));
        httpURLConnection.setRequestProperty("netType", String.valueOf(h));
        httpURLConnection.setRequestProperty("os", "android");
        HashMap<String, Object> hashMap = this.b;
        if (hashMap != null && !hashMap.isEmpty()) {
            for (Map.Entry<String, Object> entry : this.b.entrySet()) {
                httpURLConnection.setRequestProperty(entry.getKey(), (String) entry.getValue());
            }
        }
        return httpURLConnection;
    }

    private HashMap<String, Object> a(Network network, String str, HttpURLConnection httpURLConnection) throws Throwable {
        new HashMap();
        if (httpURLConnection != null) {
            httpURLConnection.setRequestProperty("Content-Type", HttpConstant.DEFAULT_CONTENT_TYPE);
            httpURLConnection.setRequestProperty("Charset", "UTF-8");
            httpURLConnection.setRequestProperty("connection", "keep-alive");
            if ("POST".equals(str) && this.f1655a != null) {
                httpURLConnection.setRequestMethod(str);
                httpURLConnection.connect();
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                byteArrayOutputStream.write(y.a(this.f1655a).getBytes(com.igexin.push.g.s.b));
                httpURLConnection.getOutputStream().write(byteArrayOutputStream.toByteArray());
            }
        }
        return b(network, str, httpURLConnection);
    }

    public void a(Network network, String str, cn.fly.verify.common.callback.b bVar, String str2) {
        int i;
        VerifyException verifyException;
        d dVar;
        try {
            if (this.c > 0 && (dVar = this.d) != null) {
                dVar.b("backup_url");
            }
            HttpURLConnection a2 = a(network, str);
            if (ag.c && this.c == 0) {
                throw new UnknownHostException();
            }
            HashMap<String, Object> a3 = a(network, "POST", a2);
            int intValue = (a3 == null || !a3.containsKey("code")) ? -1 : ((Integer) a3.get("code")).intValue();
            String str3 = (a3 == null || !a3.containsKey("res")) ? null : (String) a3.get("res");
            if (intValue != 0 || str3 == null) {
                verifyException = new VerifyException(302002, str3);
            } else {
                try {
                    int optInt = new JSONObject(str3).optInt("code");
                    if (optInt != 0) {
                        bVar.onFailure(new VerifyException(optInt, str3));
                        return;
                    }
                    try {
                        JSONObject jSONObject = new JSONObject(y.a(new JSONObject(str3).optString("obj"), str2));
                        String optString = jSONObject.optString("accessCode");
                        String optString2 = jSONObject.optString("fakeMobile");
                        long optLong = jSONObject.optLong(aw.b);
                        HashMap hashMap = new HashMap();
                        hashMap.put("optoken", optString);
                        hashMap.put("expired", Long.valueOf(optLong));
                        hashMap.put("phone", optString2);
                        bVar.onSuccess(hashMap);
                        return;
                    } catch (Throwable th) {
                        bVar.onFailure(new VerifyException(302001, cn.fly.verify.util.h.b(th)));
                        return;
                    }
                } catch (Throwable th2) {
                    verifyException = new VerifyException(302003, cn.fly.verify.util.h.b(th2));
                }
            }
            bVar.onFailure(verifyException);
        } catch (Throwable th3) {
            e.a().a(th3);
            if (!(th3 instanceof UnknownHostException) || (i = this.c) >= 1 || !this.e) {
                bVar.onFailure(new VerifyException(302002, cn.fly.verify.util.h.b(th3)));
            } else {
                this.c = i + 1;
                a(network, "https://msv6.wosms.cn/dro/netm/v1.0/qc", bVar, str2);
            }
        }
    }
}
