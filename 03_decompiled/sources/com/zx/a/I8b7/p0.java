package com.zx.a.I8b7;

import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import com.google.android.exoplayer2.audio.AacUtil;
import com.huawei.hms.push.AttributionReporter;
import com.igexin.sdk.PushConsts;
import com.zx.a.I8b7.m1;
import com.zx.a.I8b7.w2;
import com.zx.module.annotation.Java2C;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.KeyManagementException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.HashMap;
import java.util.Locale;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class p0 {

    /* renamed from: a, reason: collision with root package name */
    public static z2 f12688a;
    public static final String[] b;

    static {
        g();
        b = h();
    }

    public static void a(HttpURLConnection httpURLConnection) throws CertificateException, IOException, KeyStoreException, NoSuchAlgorithmException, KeyManagementException {
        httpURLConnection.setDoInput(true);
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setInstanceFollowRedirects(true);
        httpURLConnection.setUseCaches(false);
        httpURLConnection.setConnectTimeout(AacUtil.AAC_HE_V2_MAX_RATE_BYTES_PER_SECOND);
        httpURLConnection.setReadTimeout(AacUtil.AAC_HE_V2_MAX_RATE_BYTES_PER_SECOND);
        if (httpURLConnection instanceof HttpsURLConnection) {
            HttpsURLConnection httpsURLConnection = (HttpsURLConnection) httpURLConnection;
            httpsURLConnection.setSSLSocketFactory(c());
            httpsURLConnection.setHostnameVerifier(y2.f12737a);
        }
    }

    public static HashMap<String, String> b(String str) {
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put("UDID-LID", x3.a(x3.h));
        String str2 = x3.i;
        if (str2 == null) {
            str2 = "";
        }
        hashMap.put("UDID-ZID", str2);
        try {
            String jSONObject = a().toString();
            Charset charset = StandardCharsets.UTF_8;
            String str3 = new String(Base64.encode(jSONObject.getBytes(charset), 2), charset);
            c3.a("ZXID 请求 header 中的 appInfo: " + str3);
            hashMap.put("UDID-APP-INFO", str3);
            String str4 = new String(Base64.encode(e().toString().getBytes(charset), 2), charset);
            c3.a("ZXID 请求 header 中的 sdkInfoBase: " + str4);
            hashMap.put("UDID-SDK-INFO-BASE", str4);
        } catch (Exception e) {
            StringBuilder a2 = q3.a("ZXID 请求 header 创建异常: ");
            a2.append(e.getMessage());
            c3.b(a2.toString());
        }
        hashMap.put("UDID-PROTOCOL", "v3.0.0");
        hashMap.put("UDID-KEY", str);
        return hashMap;
    }

    public static SSLSocketFactory c() throws CertificateException, IOException, KeyStoreException, NoSuchAlgorithmException, KeyManagementException {
        X509Certificate f = f();
        if (f == null) {
            throw new CertificateException("getCurEnvCA is null");
        }
        KeyStore keyStore = KeyStore.getInstance(KeyStore.getDefaultType());
        keyStore.load(null, null);
        keyStore.setCertificateEntry(com.igexin.push.core.b.ab, f);
        TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
        trustManagerFactory.init(keyStore);
        SSLContext sSLContext = SSLContext.getInstance("TLS");
        if (Build.VERSION.SDK_INT <= 26) {
            sSLContext.init(null, new TrustManager[]{new o0()}, null);
        } else {
            sSLContext.init(null, trustManagerFactory.getTrustManagers(), null);
        }
        return sSLContext.getSocketFactory();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static JSONObject d() {
        int i;
        JSONObject e = e();
        try {
            h4 h4Var = w2.a.f12724a.f12723a;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("debug", j4.k() ? 1 : 0);
            jSONObject.put(AttributionReporter.SYSTEM_PERMISSION, h4Var.h());
            jSONObject.put("enable", h4Var.f());
            jSONObject.put("showPermissionDialog", h4Var.e());
            e.put("userSettings", jSONObject);
            m1 m1Var = m1.a.f12680a;
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("pts", m1Var.f12679a);
                jSONObject2.put(PushConsts.KEY_SERVICE_PIT, m1Var.b);
                jSONObject2.put("rc", m1Var.c);
            } catch (Exception e2) {
                c3.a(e2);
            }
            e.put("processInfo", jSONObject2);
            try {
                i = f2.b(x3.f12732a).getBoolean("ZX_IS_PRIVACY");
            } catch (PackageManager.NameNotFoundException e3) {
                c3.a(e3);
                i = 0;
            }
            e.put("privacy", i);
            e.put("appIds", f2.a());
        } catch (JSONException e4) {
            StringBuilder a2 = q3.a("ZXID 构建SDKInfo异常:");
            a2.append(e4.getMessage());
            c3.b(a2.toString());
        }
        return e;
    }

    public static JSONObject e() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("version", x3.b);
            jSONObject.put("configVersion", x3.q);
            if (TextUtils.equals("core-d", x3.c)) {
                jSONObject.put("versiond", x3.d);
            }
            jSONObject.put("channelId", x3.e);
            jSONObject.put("arch", Build.CPU_ABI);
        } catch (JSONException e) {
            StringBuilder a2 = q3.a("ZXID 构建SDKInfoBase异常:");
            a2.append(e.getMessage());
            c3.b(a2.toString());
        }
        return jSONObject;
    }

    public static X509Certificate f() throws CertificateException {
        return (X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(a(b[0]).getBytes()));
    }

    @Java2C.Method2C
    private static native String[] g();

    @Java2C.Method2C
    private static native String[] h();

    public static String a(String str) {
        StringBuffer stringBuffer = new StringBuffer();
        a(stringBuffer);
        stringBuffer.append("BE");
        stringBuffer.append("GIN ");
        stringBuffer.append("CE");
        stringBuffer.append("RT");
        stringBuffer.append("IFIC");
        stringBuffer.append("ATE");
        a(stringBuffer);
        stringBuffer.append("\n");
        StringBuilder sb = new StringBuilder();
        try {
            Charset charset = StandardCharsets.UTF_8;
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(str.getBytes(charset)), charset));
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                if (!readLine.trim().equals("")) {
                    sb.append(readLine.substring(0, readLine.length() - 5));
                }
            }
        } catch (Exception e) {
            c3.a(e);
        }
        stringBuffer.append(sb.toString());
        stringBuffer.append("\n");
        a(stringBuffer);
        stringBuffer.append("EN");
        stringBuffer.append("D ");
        stringBuffer.append("CE");
        stringBuffer.append("RTI");
        stringBuffer.append("FIC");
        stringBuffer.append("ATE");
        a(stringBuffer);
        stringBuffer.append("\n");
        return stringBuffer.toString();
    }

    public static JSONObject b() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("os", "Android");
            jSONObject.put("isp", j4.c(x3.f12732a));
            jSONObject.put("brand", Build.MANUFACTURER.toUpperCase());
            jSONObject.put("applicationId", x3.g);
            jSONObject.put("country", Locale.getDefault().getCountry());
            jSONObject.put("language", Locale.getDefault().getLanguage());
            jSONObject.put("model", Build.MODEL);
            jSONObject.put("arch", j4.c());
            String str = "";
            try {
                str = System.getProperty("os.version");
            } catch (Throwable unused) {
            }
            jSONObject.put("linuxV", str);
            jSONObject.put("androidVersion", j4.a("59"));
        } catch (JSONException e) {
            StringBuilder a2 = q3.a("ZXID 构建deviceInfo异常:");
            a2.append(e.getMessage());
            c3.b(a2.toString());
        }
        return jSONObject;
    }

    public static void a(StringBuffer stringBuffer) {
        for (int i = 0; i < 5; i++) {
            stringBuffer.append("-");
        }
    }

    public static JSONObject a() throws JSONException {
        String str;
        Exception e;
        Signature[] a2;
        MessageDigest messageDigest;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("appPkg", x3.g);
        String str2 = "error!";
        try {
            a2 = g.a(x3.g);
        } catch (Exception e2) {
            str = "error!";
            e = e2;
        }
        if (a2 != null) {
            str = "error!";
            for (Signature signature : a2) {
                try {
                    byte[] byteArray = signature.toByteArray();
                    try {
                        messageDigest = MessageDigest.getInstance("MD5");
                    } catch (NoSuchAlgorithmException e3) {
                        c3.a(e3);
                    }
                    if (messageDigest != null) {
                        byte[] digest = messageDigest.digest(byteArray);
                        StringBuilder sb = new StringBuilder();
                        for (byte b2 : digest) {
                            sb.append(Integer.toHexString((b2 & 255) | 256).substring(1, 3));
                        }
                        str = sb.toString();
                    }
                    str = "error!";
                } catch (Exception e4) {
                    e = e4;
                    c3.a(e);
                    str2 = str;
                    jSONObject.put("appSign", str2);
                    jSONObject.put("appId", x3.f);
                    return jSONObject;
                }
            }
            str2 = str;
            jSONObject.put("appSign", str2);
            jSONObject.put("appId", x3.f);
            return jSONObject;
        }
        jSONObject.put("appSign", str2);
        jSONObject.put("appId", x3.f);
        return jSONObject;
    }
}
