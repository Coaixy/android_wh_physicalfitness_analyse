package com.geetest.core;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.ConnectivityManager;
import android.net.Network;
import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import com.geetest.core.GeeGuard;
import com.geetest.core.GeeGuardConfiguration;
import com.geetest.core.q6;
import com.huawei.hms.framework.common.ContainerUtils;
import com.kwad.components.offline.api.IOfflineCompo;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Method;
import java.math.BigInteger;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.ProtocolException;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.net.ssl.HttpsURLConnection;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    public static b5 f4278a;

    public static String a(int i) {
        return i != 64 ? i != 128 ? i != 192 ? "UNIVERSAL" : "PRIVATE" : "CONTEXT" : "APPLICATION";
    }

    public static List<Boolean> b(m4 m4Var, h4 h4Var) {
        e4 e4Var = (e4) m4Var.d.get(h4Var);
        ArrayList arrayList = new ArrayList();
        Iterator<h4> it = e4Var.d.iterator();
        while (it.hasNext()) {
            r4 r4Var = ((q4) it.next()).e;
            if (r4Var == r4.FALSE) {
                arrayList.add(Boolean.FALSE);
            } else {
                if (r4Var != r4.TRUE) {
                    throw new RuntimeException("Map contains more than booleans: " + m4Var);
                }
                arrayList.add(Boolean.TRUE);
            }
        }
        return arrayList;
    }

    public static byte[] c(m4 m4Var, h4 h4Var) {
        byte[] bArr = ((f4) m4Var.d.get(h4Var)).d;
        if (bArr == null) {
            return null;
        }
        return bArr;
    }

    public static Date d(m4 m4Var, h4 h4Var) {
        return new Date(((o4) m4Var.d.get(h4Var)).c.longValue());
    }

    public static int e(m4 m4Var, h4 h4Var) {
        return ((o4) m4Var.d.get(h4Var)).c.intValue();
    }

    public static Set<Integer> f(m4 m4Var, h4 h4Var) {
        e4 e4Var = (e4) m4Var.d.get(h4Var);
        HashSet hashSet = new HashSet();
        Iterator<h4> it = e4Var.d.iterator();
        while (it.hasNext()) {
            hashSet.add(Integer.valueOf(((o4) it.next()).c.intValue()));
        }
        return hashSet;
    }

    public static long g(m4 m4Var, h4 h4Var) {
        return ((o4) m4Var.d.get(h4Var)).c.longValue();
    }

    public static String h(m4 m4Var, h4 h4Var) {
        return new String(c(m4Var, h4Var), StandardCharsets.UTF_8);
    }

    public static StringBuffer a(Map<String, String> map) {
        StringBuffer stringBuffer = new StringBuffer();
        try {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                stringBuffer.append(entry.getKey());
                stringBuffer.append(ContainerUtils.KEY_VALUE_DELIMITER);
                stringBuffer.append(entry.getValue());
                stringBuffer.append("&");
            }
            stringBuffer.deleteCharAt(stringBuffer.length() - 1);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return stringBuffer;
    }

    public static int c(u uVar) throws CertificateParsingException {
        if (uVar instanceof e0) {
            return a(((e0) uVar).j());
        }
        if (uVar instanceof w) {
            w wVar = (w) uVar;
            wVar.getClass();
            return a(new BigInteger(wVar.f4386a));
        }
        throw new CertificateParsingException("Integer value expected, " + uVar.getClass().getName() + " found.");
    }

    public static Long e(u uVar) throws CertificateParsingException {
        if (uVar instanceof e0) {
            BigInteger j = ((e0) uVar).j();
            if (j.compareTo(BigInteger.valueOf(Long.MAX_VALUE)) <= 0 && j.compareTo(BigInteger.ZERO) >= 0) {
                return Long.valueOf(j.longValue());
            }
            throw new CertificateParsingException("INTEGER out of bounds");
        }
        throw new CertificateParsingException("Integer value expected, " + uVar.getClass().getName() + " found.");
    }

    public static Set<Integer> d(u uVar) throws CertificateParsingException {
        if (uVar instanceof v0) {
            HashSet hashSet = new HashSet();
            v0 v0Var = (v0) uVar;
            v0Var.getClass();
            t0 t0Var = new t0(v0Var);
            while (t0Var.hasMoreElements()) {
                hashSet.add(Integer.valueOf(c((e0) t0Var.nextElement())));
            }
            return hashSet;
        }
        throw new CertificateParsingException("Expected set, found " + uVar.getClass().getName());
    }

    public static boolean a(Object obj, Object obj2) {
        return obj == obj2 || !(obj == null || obj2 == null || !obj.equals(obj2));
    }

    public static String f(u uVar) throws CertificateParsingException, UnsupportedEncodingException {
        if (uVar instanceof k0) {
            return new String(((k0) uVar).f4331a, StandardCharsets.UTF_8);
        }
        throw new CertificateParsingException("Expected octet string, found " + uVar.getClass().getName());
    }

    public static boolean a(Context context) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        try {
            Method declaredMethod = Class.forName(connectivityManager.getClass().getName()).getDeclaredMethod("getMobileDataEnabled", null);
            declaredMethod.setAccessible(true);
            return ((Boolean) declaredMethod.invoke(connectivityManager, null)).booleanValue();
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:78:0x01a8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.geetest.core.b5 b(android.content.Context r5) {
        /*
            Method dump skipped, instructions count: 444
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geetest.core.c.b(android.content.Context):com.geetest.core.b5");
    }

    public static int c(byte[] bArr) {
        if (bArr == null) {
            return 0;
        }
        int length = bArr.length;
        int i = length + 1;
        while (true) {
            length--;
            if (length < 0) {
                return i;
            }
            i = (i * 257) ^ bArr[length];
        }
    }

    public static int a(Object obj) {
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public static HttpURLConnection a(String str, Network network, StringBuffer stringBuffer) throws Exception {
        URL url;
        HttpURLConnection httpURLConnection;
        HttpsURLConnection httpsURLConnection;
        try {
            url = new URL(str);
        } catch (Exception unused) {
            url = null;
        }
        if (url == null) {
            stringBuffer.append("Error: Parse URL fail");
            return null;
        }
        q6 q6Var = q6.a.f4364a;
        String host = url.getHost();
        if (!q6Var.f4363a.contains(host)) {
            q6Var.f4363a.add(host);
        }
        try {
            if (!"https".equals(url.getProtocol().toLowerCase())) {
                if (network != null) {
                    httpURLConnection = (HttpURLConnection) network.openConnection(url);
                } else {
                    httpURLConnection = (HttpURLConnection) url.openConnection();
                }
                return httpURLConnection;
            }
            if (network != null) {
                httpsURLConnection = (HttpsURLConnection) network.openConnection(url);
            } else {
                httpsURLConnection = (HttpsURLConnection) url.openConnection();
            }
            HttpsURLConnection httpsURLConnection2 = httpsURLConnection;
            httpsURLConnection2.setHostnameVerifier(new r6());
            return httpsURLConnection2;
        } catch (Exception e) {
            stringBuffer.append("Url: ");
            stringBuffer.append(str);
            stringBuffer.append(", Error: ");
            stringBuffer.append(e.toString());
            return null;
        }
    }

    public static void a(final String str, SharedPreferences sharedPreferences) {
        if (TextUtils.isEmpty(str) || sharedPreferences == null) {
            return;
        }
        d dVar = new d() { // from class: zi1
            @Override // com.geetest.core.d
            public final void a(SharedPreferences.Editor editor) {
                editor.putString("gt_ggwid_obj", str);
            }
        };
        SharedPreferences.Editor edit = sharedPreferences.edit();
        dVar.a(edit);
        edit.apply();
        String string = sharedPreferences.getString("gt_ggwid_obj", null);
        if (string == null) {
            d dVar2 = new d() { // from class: dj1
                @Override // com.geetest.core.d
                public final void a(SharedPreferences.Editor editor) {
                    editor.putString("gt_ggwid_obj", str);
                }
            };
            SharedPreferences.Editor edit2 = sharedPreferences.edit();
            dVar2.a(edit2);
            edit2.apply();
            return;
        }
        if (string.equals(str)) {
            return;
        }
        d dVar3 = new d() { // from class: gj1
            @Override // com.geetest.core.d
            public final void a(SharedPreferences.Editor editor) {
                editor.putString("gt_ggwid_obj", str);
            }
        };
        SharedPreferences.Editor edit3 = sharedPreferences.edit();
        dVar3.a(edit3);
        edit3.apply();
    }

    public static GeeGuardReceipt a(Context context, String str, String str2) {
        if (context == null || str == null) {
            return null;
        }
        String data = Core.getData(context.getApplicationContext(), new GeeGuardConfiguration.Builder().setAppId(str).addSignature(str2).build());
        String string = context.getSharedPreferences("gt_core", 0).getString("gt_gid3", null);
        GeeGuardReceipt geeGuardReceipt = new GeeGuardReceipt();
        geeGuardReceipt.geeToken = data;
        geeGuardReceipt.geeID = string;
        geeGuardReceipt.appID = str;
        if (string != null && !string.isEmpty()) {
            String[] split = string.split("-");
            if (split.length == 4) {
                geeGuardReceipt.geeIDTimestamp = split[1];
            }
        }
        return geeGuardReceipt;
    }

    public static Boolean a(m4 m4Var, h4 h4Var) {
        r4 r4Var = ((q4) m4Var.d.get(h4Var)).e;
        r4 r4Var2 = r4.TRUE;
        if (r4Var != r4Var2 && r4Var != r4.FALSE) {
            throw new RuntimeException("Only expecting boolean values for " + h4Var);
        }
        return Boolean.valueOf(r4Var == r4Var2);
    }

    public static int a(List<X509Certificate> list) throws GeneralSecurityException {
        X509Certificate x509Certificate = list.get(list.size() - 1);
        int size = list.size() - 1;
        X509Certificate x509Certificate2 = x509Certificate;
        while (size >= 0) {
            X509Certificate x509Certificate3 = list.get(size);
            x509Certificate3.checkValidity();
            x509Certificate3.verify(x509Certificate2.getPublicKey());
            size--;
            x509Certificate2 = x509Certificate3;
        }
        byte[] encoded = x509Certificate.getPublicKey().getEncoded();
        if (Arrays.equals(encoded, Base64.decode("MIICIjANBgkqhkiG9w0BAQEFAAOCAg8AMIICCgKCAgEAr7bHgiuxpwHsK7Qui8xUFmOr75gvMsd/dTEDDJdSSxtf6An7xyqpRR90PL2abxM1dEqlXnf2tqw1Ne4Xwl5jlRfdnJLmN0pTy/4lj4/7tv0Sk3iiKkypnEUtR6WfMgH0QZfKHM1+di+y9TFRtv6y//0rb+T+W8a9nsNL/ggjnar86461qO0rOs2cXjp3kOG1FEJ5MVmFmBGtnrKpa73XpXyTqRxB/M0n1n/W9nGqC4FSYa04T6N5RIZGBN2z2MT5IKGbFlbC8UrW0DxW7AYImQQcHtGl/m00QLVWutHQoVJYnFPlXTcHYvASLu+RhhsbDmxMgJJ0mcDpvsC4PjvB+TxywElgS70vE0XmLD+OJtvsBslHZvPBKCOdT0MS+tgSOIfga+z1Z1g7+DVagf7quvmag8jfPioyKvxnK/EgsTUVi2ghzq8wm27ud/mIM7AY2qEORR8Go3TVB4HzWQgpZrt3i5MIlCaY504LzSRiigHCzAPlHws+W0rB5N+er5/2pJKnfBSDiCiFAVtCLOZ7gLiMm0jhO2B6tUXHI/+MRPjy02i59lINMRRev56GKtcd9qO/0kUJWdZTdA2XoS82ixPvZtXQpUpuL12ab+9EaDK8Z4RHJYYfCT3Q5vNAXaiWQ+8PTWm2QgBR/bkwSWc+NpUFgNPN9PvQi8WEg5UmAGMCAwEAAQ==", 0))) {
            return 2;
        }
        return Arrays.equals(encoded, Base64.decode("MFkwEwYHKoZIzj0CAQYIKoZIzj0DAQcDQgAE7l1ex+HA220Dpn7mthvsTWpdamguD/9/SQ59dx9EIm29sa/6FsvHrcV30lacqrewLVQBXT5DKyqO107sSHVBpA==", 0)) ? 1 : 0;
    }

    public static String a(String str, String str2) {
        String str3;
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            str3 = (String) cls.getMethod(com.acse.ottn.p3.f, String.class, String.class).invoke(cls, str, str2);
        } catch (Exception e) {
            e.toString();
            str3 = null;
        }
        return str3 == null ? "" : str3;
    }

    public static byte[] b(u uVar) throws CertificateParsingException {
        if (uVar != null && (uVar instanceof c2)) {
            return ((k0) uVar).f4331a;
        }
        throw new CertificateParsingException("Expected DEROctetString");
    }

    public static void a(HttpURLConnection httpURLConnection, boolean z, Map<String, String> map, int i) throws Exception {
        if (!z) {
            httpURLConnection.setRequestMethod("GET");
            httpURLConnection.setDoInput(true);
            httpURLConnection.setDoOutput(false);
        } else {
            httpURLConnection.setRequestMethod("POST");
            httpURLConnection.setDoInput(true);
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setUseCaches(false);
        }
        httpURLConnection.setConnectTimeout(i);
        httpURLConnection.setReadTimeout(i);
        if (map == null || map.size() <= 0) {
            return;
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
        }
    }

    public static u b(byte[] bArr) throws CertificateParsingException {
        try {
            d0 d0Var = new d0(bArr);
            try {
                o0 a2 = d0Var.a();
                d0Var.close();
                return a2;
            } finally {
            }
        } catch (IOException e) {
            throw new CertificateParsingException("Failed to parse Encodable", e);
        }
    }

    public static Pair<Boolean, String> b(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            try {
                byte[] bArr = new byte[4096];
                while (true) {
                    int read = inputStream.read(bArr);
                    if (read == -1) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr, 0, read);
                }
                Pair<Boolean, String> pair = new Pair<>(Boolean.TRUE, byteArrayOutputStream.toString());
                try {
                    byteArrayOutputStream.close();
                } catch (IOException e) {
                    a.a(String.valueOf(-13), e);
                }
                try {
                    inputStream.close();
                } catch (IOException e2) {
                    a.a(String.valueOf(-13), e2);
                }
                return pair;
            } catch (Throwable th) {
                try {
                    byteArrayOutputStream.close();
                } catch (IOException e3) {
                    a.a(String.valueOf(-13), e3);
                }
                if (inputStream != null) {
                    try {
                        inputStream.close();
                        throw th;
                    } catch (IOException e4) {
                        a.a(String.valueOf(-13), e4);
                        throw th;
                    }
                }
                throw th;
            }
        } catch (IOException e5) {
            a.a(String.valueOf(-13), e5);
            Pair<Boolean, String> pair2 = new Pair<>(Boolean.FALSE, e5.toString());
            try {
                byteArrayOutputStream.close();
            } catch (IOException e6) {
                a.a(String.valueOf(-13), e6);
            }
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e7) {
                    a.a(String.valueOf(-13), e7);
                }
            }
            return pair2;
        } catch (Exception e8) {
            a.a(String.valueOf(-14), e8);
            Pair<Boolean, String> pair3 = new Pair<>(Boolean.FALSE, e8.toString());
            try {
                byteArrayOutputStream.close();
            } catch (IOException e9) {
                a.a(String.valueOf(-13), e9);
            }
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e10) {
                    a.a(String.valueOf(-13), e10);
                }
            }
            return pair3;
        }
    }

    public static Pair<Integer, String> a(f fVar, int i) {
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(fVar.b).openConnection();
            httpURLConnection.setConnectTimeout(i > 0 ? i : 5000);
            if (i <= 0) {
                i = 3000;
            }
            httpURLConnection.setReadTimeout(i);
            httpURLConnection.setRequestMethod("POST");
            httpURLConnection.setDoInput(true);
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setUseCaches(false);
            if (fVar.f4297a.size() > 0) {
                for (Map.Entry<String, String> entry : fVar.f4297a.entrySet()) {
                    httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
                }
            }
            if (!TextUtils.isEmpty(fVar.c)) {
                OutputStream outputStream = httpURLConnection.getOutputStream();
                outputStream.write(fVar.c.getBytes(StandardCharsets.UTF_8));
                outputStream.flush();
                outputStream.close();
            }
            int responseCode = httpURLConnection.getResponseCode();
            Pair<Boolean, String> b = b(httpURLConnection.getInputStream());
            if (((Boolean) b.first).booleanValue()) {
                return new Pair<>(Integer.valueOf(responseCode), (String) b.second);
            }
            return new Pair<>(Integer.valueOf(-responseCode), (String) b.second);
        } catch (MalformedURLException e) {
            a.a(String.valueOf(-11), e);
            return new Pair<>(-11, e.toString());
        } catch (ProtocolException e2) {
            a.a(String.valueOf(-12), e2);
            return new Pair<>(-12, e2.toString());
        } catch (IOException e3) {
            a.a(String.valueOf(-13), e3);
            return new Pair<>(-13, e3.toString());
        } catch (Exception e4) {
            a.a(String.valueOf(-14), e4);
            return new Pair<>(-14, e4.toString());
        }
    }

    public static boolean a() {
        if (!Build.MANUFACTURER.equalsIgnoreCase("HUAWEI")) {
            String str = Build.BRAND;
            if (!str.equalsIgnoreCase("HUAWEI") && !str.equalsIgnoreCase("HONOR")) {
                return false;
            }
        }
        return true;
    }

    public static String a(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[1024];
        while (true) {
            try {
                int read = inputStream.read(bArr);
                if (read != -1) {
                    byteArrayOutputStream.write(bArr, 0, read);
                } else {
                    inputStream.close();
                    String str = new String(byteArrayOutputStream.toByteArray());
                    byteArrayOutputStream.close();
                    return str;
                }
            } catch (IOException unused) {
                return null;
            }
        }
    }

    public static r0 a(d0 d0Var) throws IOException, CertificateParsingException {
        o0 a2 = d0Var.a();
        if (a2 instanceof k0) {
            d0 d0Var2 = new d0(((k0) a2).f4331a);
            try {
                o0 a3 = d0Var2.a();
                if (a3 instanceof r0) {
                    r0 r0Var = (r0) a3;
                    d0Var2.close();
                    return r0Var;
                }
                throw new CertificateParsingException("Expected sequence, found " + a3.getClass().getName());
            } catch (Throwable th) {
                try {
                    d0Var2.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        throw new CertificateParsingException("Expected octet stream, found " + a2.getClass().getName());
    }

    public static Date a(o0 o0Var) throws CertificateParsingException {
        return new Date(e(o0Var).longValue());
    }

    public static boolean a(u uVar) throws CertificateParsingException {
        if (uVar instanceof t) {
            t tVar = (t) uVar;
            if (tVar.b(t.c)) {
                return true;
            }
            if (tVar.b(t.b)) {
                return false;
            }
            throw new CertificateParsingException("DER-encoded boolean values must contain either 0x00 or 0xFF");
        }
        throw new CertificateParsingException("Expected boolean, found " + uVar.getClass().getName());
    }

    public static String a(int i, int i2) {
        if (i == 64) {
            return "[APPLICATION " + i2 + "]";
        }
        if (i == 128) {
            return "[CONTEXT " + i2 + "]";
        }
        if (i != 192) {
            return "[UNIVERSAL " + i2 + "]";
        }
        return "[PRIVATE " + i2 + "]";
    }

    public static int a(BigInteger bigInteger) throws CertificateParsingException {
        if (bigInteger.compareTo(BigInteger.valueOf(2147483647L)) <= 0 && bigInteger.compareTo(BigInteger.ZERO) >= 0) {
            return bigInteger.intValue();
        }
        throw new CertificateParsingException("INTEGER out of bounds");
    }

    public static y0 a(y0 y0Var) {
        if (y0Var.b == 128) {
            return y0Var;
        }
        throw new IllegalStateException("Expected " + a(128) + " tag but found " + a(y0Var.b));
    }

    public static void a(Context context, String str, String str2, int i, String str3, GeeGuard.CallbackHandler callbackHandler) {
        Integer valueOf = Integer.valueOf(IOfflineCompo.Priority.HIGHEST);
        if (context == null) {
            a.a("Context is null", new IllegalArgumentException("Context is null"));
            if (callbackHandler != null) {
                callbackHandler.onCompletion(valueOf, null);
                return;
            }
            return;
        }
        if (str == null) {
            a.a("Empty App ID", new IllegalArgumentException("Empty App ID"));
            if (callbackHandler != null) {
                callbackHandler.onCompletion(valueOf, null);
                return;
            }
            return;
        }
        GeeGuardReceipt a2 = a(context, str, str2);
        if (a2 == null) {
            if (callbackHandler != null) {
                callbackHandler.onCompletion(valueOf, null);
                return;
            }
            return;
        }
        f fVar = new f();
        fVar.f4297a.put("API-Version", "1");
        fVar.f4297a.put("AppID", str);
        fVar.f4297a.put("GeeID", a2.geeID);
        fVar.f4297a.put("Client-Type", "1");
        fVar.c = a2.geeToken;
        fVar.b = str3;
        Pair<Integer, String> a3 = a(fVar, i);
        if (((Integer) a3.first).intValue() != 200) {
            if (callbackHandler != null) {
                callbackHandler.onCompletion(-300, a2);
                return;
            }
            return;
        }
        a2.originalResponse = (String) a3.second;
        try {
            JSONObject jSONObject = new JSONObject((String) a3.second);
            if (jSONObject.getInt("code") == 0) {
                a2.respondedGeeToken = jSONObject.getJSONObject("data").getString("gee_token");
                if (callbackHandler != null) {
                    callbackHandler.onCompletion(200, a2);
                }
            } else if (callbackHandler != null) {
                callbackHandler.onCompletion(-501, a2);
            }
        } catch (JSONException e) {
            a.a(String.valueOf(-15), e);
            if (callbackHandler != null) {
                callbackHandler.onCompletion(-500, a2);
            }
        }
    }

    public static byte[] a(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        return (byte[]) bArr.clone();
    }

    public static byte[] a(byte[] bArr, byte b) {
        int length = bArr.length;
        byte[] bArr2 = new byte[length + 1];
        System.arraycopy(bArr, 0, bArr2, 1, length);
        bArr2[0] = b;
        return bArr2;
    }
}
