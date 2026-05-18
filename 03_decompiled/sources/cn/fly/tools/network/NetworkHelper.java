package cn.fly.tools.network;

import cn.fly.commons.C1257r;
import cn.fly.commons.j;
import cn.fly.commons.o;
import cn.fly.commons.q;
import cn.fly.tools.FlyLog;
import cn.fly.tools.proguard.EverythingKeeper;
import cn.fly.tools.proguard.PublicMemberKeeper;
import cn.fly.tools.utils.DH;
import cn.fly.tools.utils.Data;
import cn.fly.tools.utils.HashonHelper;
import cn.fly.tools.utils.ReflectHelper;
import com.google.common.net.HttpHeaders;
import com.igexin.push.g.s;
import com.obs.services.internal.utils.Mimetypes;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.NoRouteToHostException;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.URLConnection;
import java.net.UnknownHostException;
import java.nio.charset.Charset;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.util.HashMap;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import kotlin.text.Typography;
import org.apache.http.conn.ssl.SSLSocketFactory;
import org.apache.http.conn.ssl.X509HostnameVerifier;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class NetworkHelper implements EverythingKeeper {
    private static final String CONTENT_TYPE_FORM = o.a("033djjgZdi8cdi[didk,el4eihkfgfgfghkefdkdjdfhkdgdjSgfec,dkdcQf0dc");
    private static final String CONTENT_TYPE_JSON = "application/json";
    public static int connectionTimeout = 0;
    private static boolean followRedirects = true;
    public static int readTimout;
    public boolean instanceFollowRedirects = followRedirects;

    public static class NetworkTimeOut implements PublicMemberKeeper {
        public int connectionTimeout;
        public int readTimout;
    }

    public static class a implements InvocationHandler {

        /* renamed from: a, reason: collision with root package name */
        private Object f1481a;
        private String b;

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            String name = method.getName();
            if (!name.equals("checkClientTrusted")) {
                if (name.equals("checkServerTrusted")) {
                    Object[] objArr2 = (Object[]) objArr[0];
                    String str = (String) objArr[1];
                    if (objArr2 == null) {
                        throw new IllegalArgumentException("there were no certificates.");
                    }
                    if (objArr2.length == 0) {
                        throw new IllegalArgumentException("certificates is empty.");
                    }
                    if (this.f1481a == null) {
                        throw new CertificateException("there were one more certificates but no trust manager found.");
                    }
                    for (Object obj2 : objArr2) {
                        Method declaredMethod = obj2.getClass().getDeclaredMethod("checkValidity", null);
                        declaredMethod.setAccessible(true);
                        declaredMethod.invoke(obj2, null);
                    }
                    if (DH.SyncMtd.getOSVersionIntForFly() >= 17) {
                        Object newInstance = Class.forName("android.net.http.X509TrustManagerExtensions").getConstructor(Class.forName(o.a("030:hgEdIdd5d%eidlAefiMdlfifi,g@dlgghifhhjfcdjdgfi?i_hcHdedZejTfPdj"))).newInstance(this.f1481a);
                        Method declaredMethod2 = newInstance.getClass().getDeclaredMethod("checkServerTrusted", Array.newInstance(Class.forName(o.a("034FhgHdHddTd'dlfi:fc:dgdjdiRi!ecdlEcf=djZi+dlgghifhhjed(fXdj0i,diefdiQcdif")), 0).getClass(), String.class, String.class);
                        declaredMethod2.setAccessible(true);
                        declaredMethod2.invoke(newInstance, objArr2, str, this.b);
                    } else {
                        Method declaredMethod3 = this.f1481a.getClass().getDeclaredMethod("checkServerTrusted", Array.newInstance(Class.forName(o.a("0340hg_dTdd4d<dlfiUfc5dgdjdi)iPecdl2cf5dj6i9dlgghifhhjed,fBdj1i,diefdiLcdif")), 0).getClass(), String.class);
                        declaredMethod3.setAccessible(true);
                        declaredMethod3.invoke(this.f1481a, objArr2, str);
                    }
                } else {
                    if (name.equals(o.a("018UejYfi+fd1ccfjif^dceefifidg=fKdjfi"))) {
                        return Array.newInstance(Class.forName(o.a("034Thg*d=dd^d5dlfi;fcYdgdjdiRi3ecdl]cfQdjSiZdlgghifhhjed fGdj_iIdiefdi:cdif")), 0);
                    }
                    if (name.equals(o.a("008hdGfi7h'eddkdc8f"))) {
                        return Integer.valueOf(hashCode());
                    }
                    if (name.equals("toString")) {
                        return toString();
                    }
                }
            }
            return null;
        }

        private a(String str) {
            try {
                this.b = str;
                Method declaredMethod = Class.forName(o.a("033-hg d6ddQd^eidl;efi?dlfifiSgEdlfcdjdgfiOi_hc@dedPej[f=djgcCdciYdkdjec")).getDeclaredMethod(o.a("0114ej[fi_ee!e<fiXidecf"), String.class);
                declaredMethod.setAccessible(true);
                Object invoke = declaredMethod.invoke(null, o.a("004[gghifhhj"));
                Method method = invoke.getClass().getMethod(o.a("004FdiVe^di5i"), Class.forName(o.a("0221hg:dJdd>dJdlfi2fcKdgdjdi2iLecdlic[fJecel0iWdkdj@f")));
                method.setAccessible(true);
                method.invoke(invoke, null);
                Method method2 = invoke.getClass().getMethod(o.a("016HejRfiVfcdjdgfiIiYhcIded^ej_f<djfi"), null);
                method2.setAccessible(true);
                Object[] objArr = (Object[]) method2.invoke(invoke, null);
                if (objArr == null || objArr.length == 0) {
                    throw new NoSuchAlgorithmException("no trust manager found.");
                }
                this.f1481a = objArr[0];
            } catch (Exception e) {
                FlyLog.getInstance().d("failed to initialize the standard trust manager: " + e.getMessage(), new Object[0]);
                this.f1481a = null;
            }
        }
    }

    public static Object getTrustManager(String str) throws Throwable {
        Class<?> cls = Class.forName(o.a("030Fhg3d?dd8dPeidlPefi?dlfifi4g5dlgghifhhjfcdjdgfiIiZhcPded@ej9f3dj"));
        return Proxy.newProxyInstance(ClassLoader.getSystemClassLoader(), new Class[]{cls}, new a(str));
    }

    private String handleResponse(HttpURLConnection httpURLConnection, int i, HttpResponseCallback httpResponseCallback, long j) throws Throwable {
        try {
            if (i != 200 && i >= 300) {
                String readStream = readStream(httpURLConnection.getErrorStream());
                HashMap hashMap = new HashMap();
                hashMap.put(o.a("005fNdjdjdkdj"), readStream);
                hashMap.put(o.a("006(fi*idi@dgfi"), Integer.valueOf(i));
                throw new Throwable(HashonHelper.fromHashMap(hashMap));
            }
            if (httpResponseCallback == null) {
                String readStream2 = readStream(httpURLConnection.getInputStream());
                httpURLConnection.disconnect();
                return readStream2;
            }
            httpResponseCallback.onResponse(new HttpConnectionImpl23(httpURLConnection));
            FlyLog.getInstance().i("use time: " + (System.currentTimeMillis() - j));
            httpURLConnection.disconnect();
            return null;
        } catch (Throwable th) {
            httpURLConnection.disconnect();
            throw th;
        }
    }

    public static boolean isRedirects(HttpURLConnection httpURLConnection) {
        try {
            if (httpURLConnection.getResponseCode() != 301 && httpURLConnection.getResponseCode() != 302 && httpURLConnection.getResponseCode() != 304 && httpURLConnection.getResponseCode() != 307) {
                if (httpURLConnection.getResponseCode() != 308) {
                    return false;
                }
            }
            return true;
        } catch (Throwable th) {
            FlyLog.getInstance().d(th);
            return false;
        }
    }

    private String postRequest(String str, HashMap<String, Object> hashMap, HashMap<String, String> hashMap2, NetworkTimeOut networkTimeOut, String str2, HttpResponseCallback httpResponseCallback) throws Throwable {
        OutputStream outputStream;
        try {
            long currentTimeMillis = System.currentTimeMillis();
            FlyLog.getInstance().d("postRequest: " + str + "\nhd: " + hashMap2, new Object[0]);
            HttpURLConnection connection = getConnection(str, networkTimeOut);
            connection.setDoOutput(true);
            connection.setRequestProperty(o.a("010WeddkVeefciXdidk-e"), HttpHeaders.KEEP_ALIVE);
            connection.setRequestProperty("Content-Type", str2);
            if (hashMap2 != null) {
                for (Map.Entry<String, String> entry : hashMap2.entrySet()) {
                    connection.setRequestProperty(entry.getKey(), entry.getValue());
                }
            }
            StringPart stringPart = new StringPart();
            if (hashMap != null) {
                if ("application/json".equals(str2)) {
                    stringPart.append(HashonHelper.fromHashMap(hashMap));
                } else {
                    stringPart.append(requestParamsToUrl(hashMap));
                }
            }
            if ("application/json".equals(str2)) {
                connection.setChunkedStreamingMode(0);
            } else if (CONTENT_TYPE_FORM.equals(str2)) {
                connection.setFixedLengthStreamingMode((int) stringPart.length());
            }
            connection.setInstanceFollowRedirects(this.instanceFollowRedirects);
            connection.connect();
            InputStream inputStream = null;
            try {
                outputStream = connection.getOutputStream();
                try {
                    inputStream = stringPart.toInputStream();
                    transferData(inputStream, outputStream);
                    C1257r.a(inputStream, outputStream);
                    return handleResponse(connection, connection.getResponseCode(), httpResponseCallback, currentTimeMillis);
                } catch (Throwable th) {
                    th = th;
                    C1257r.a(inputStream, outputStream);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                outputStream = null;
            }
        } catch (Throwable th3) {
            handleNetworkError(th3);
            throw th3;
        }
    }

    private String readStream(InputStream inputStream) throws Throwable {
        InputStreamReader inputStreamReader;
        StringBuilder sb = new StringBuilder();
        BufferedReader bufferedReader = null;
        try {
            inputStreamReader = new InputStreamReader(inputStream, "UTF-8");
            try {
                BufferedReader bufferedReader2 = new BufferedReader(inputStreamReader);
                while (true) {
                    try {
                        String readLine = bufferedReader2.readLine();
                        if (readLine == null) {
                            C1257r.a(bufferedReader2, inputStreamReader);
                            return sb.toString();
                        }
                        if (sb.length() > 0) {
                            sb.append('\n');
                        }
                        sb.append(readLine);
                    } catch (Throwable th) {
                        th = th;
                        bufferedReader = bufferedReader2;
                        C1257r.a(bufferedReader, inputStreamReader);
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
            inputStreamReader = null;
        }
    }

    private void transferData(InputStream inputStream, OutputStream outputStream) throws Throwable {
        byte[] bArr = new byte[65536];
        while (true) {
            int read = inputStream.read(bArr);
            if (read <= 0) {
                outputStream.flush();
                return;
            }
            outputStream.write(bArr, 0, read);
        }
    }

    public void download(String str, final OutputStream outputStream, NetworkTimeOut networkTimeOut) throws Throwable {
        final byte[] bArr = new byte[1024];
        rawGet(str, new RawNetworkCallback() { // from class: cn.fly.tools.network.NetworkHelper.1
            @Override // cn.fly.tools.network.RawNetworkCallback
            public void onResponse(InputStream inputStream) throws Throwable {
                int read = inputStream.read(bArr);
                while (read != -1) {
                    outputStream.write(bArr, 0, read);
                    read = inputStream.read(bArr);
                }
            }
        }, networkTimeOut);
        outputStream.flush();
    }

    public HttpURLConnection getConnection(String str, NetworkTimeOut networkTimeOut) throws Throwable {
        Object obj;
        boolean z;
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        String a2 = o.a("0121dfHfih>dkdcfcdkeh)fe(fi");
        try {
            obj = ReflectHelper.getInstanceField(httpURLConnection, a2);
        } catch (Throwable unused) {
            obj = null;
        }
        if (obj == null) {
            a2 = "PERMITTED_USER_METHODS";
            try {
                obj = ReflectHelper.getStaticField("HttpURLConnection", "PERMITTED_USER_METHODS");
            } catch (Throwable unused2) {
            }
            z = true;
        } else {
            z = false;
        }
        if (obj != null) {
            String[] strArr = (String[]) obj;
            String[] strArr2 = new String[strArr.length + 1];
            System.arraycopy(strArr, 0, strArr2, 0, strArr.length);
            strArr2[strArr.length] = o.a("005]glfdfcedfk");
            if (z) {
                ReflectHelper.setStaticField("HttpURLConnection", a2, strArr2);
            } else {
                ReflectHelper.setInstanceField(httpURLConnection, a2, strArr2);
            }
        }
        System.setProperty("http.keepAlive", "false");
        if (httpURLConnection instanceof HttpsURLConnection) {
            X509HostnameVerifier x509HostnameVerifier = SSLSocketFactory.STRICT_HOSTNAME_VERIFIER;
            HttpsURLConnection httpsURLConnection = (HttpsURLConnection) httpURLConnection;
            SSLContext sSLContext = SSLContext.getInstance(o.a("003Afcfeel"));
            TrustManager[] trustManagerArr = new TrustManager[0];
            try {
                trustManagerArr = new TrustManager[]{(TrustManager) getTrustManager(httpsURLConnection.getURL().getHost())};
            } catch (Throwable th) {
                FlyLog.getInstance().e(th);
            }
            sSLContext.init(null, trustManagerArr, new SecureRandom());
            httpsURLConnection.setSSLSocketFactory(sSLContext.getSocketFactory());
            httpsURLConnection.setHostnameVerifier(x509HostnameVerifier);
        }
        int i = networkTimeOut == null ? connectionTimeout : networkTimeOut.connectionTimeout;
        if (i > 0) {
            httpURLConnection.setConnectTimeout(i);
        }
        int i2 = networkTimeOut == null ? readTimout : networkTimeOut.readTimout;
        if (i2 > 0) {
            httpURLConnection.setReadTimeout(i2);
        }
        return httpURLConnection;
    }

    public void handleNetworkError(Throwable th) {
        if ((th instanceof UnknownHostException) || (th instanceof NoRouteToHostException) || (th instanceof SocketTimeoutException) || (th instanceof ConnectException)) {
            j.a().d();
        }
    }

    public String httpGet(String str, HashMap<String, Object> hashMap, HashMap<String, String> hashMap2) throws Throwable {
        NetworkTimeOut networkTimeOut = new NetworkTimeOut();
        networkTimeOut.readTimout = 30000;
        networkTimeOut.connectionTimeout = 10000;
        return httpGetNew(str, hashMap, hashMap2, networkTimeOut);
    }

    public String httpGetNew(String str, HashMap<String, Object> hashMap, HashMap<String, String> hashMap2, NetworkTimeOut networkTimeOut) throws Throwable {
        InputStreamReader inputStreamReader;
        InputStreamReader inputStreamReader2;
        BufferedReader bufferedReader;
        try {
            FlyLog.getInstance().d(String.format("hgt: %s", str) + "\n" + String.format("hd: %s", hashMap2), new Object[0]);
            long currentTimeMillis = System.currentTimeMillis();
            if (hashMap != null) {
                String requestParamsToUrl = requestParamsToUrl(hashMap);
                if (requestParamsToUrl.length() > 0) {
                    str = str + "?" + requestParamsToUrl;
                }
            }
            HttpURLConnection connection = getConnection(str, networkTimeOut);
            setHeader(connection, hashMap2);
            connection.setInstanceFollowRedirects(this.instanceFollowRedirects);
            connection.connect();
            int responseCode = connection.getResponseCode();
            BufferedReader bufferedReader2 = null;
            if (responseCode == 200) {
                StringBuilder sb = new StringBuilder();
                try {
                    inputStreamReader2 = new InputStreamReader(connection.getInputStream(), Charset.forName(s.b));
                    try {
                        bufferedReader = new BufferedReader(inputStreamReader2);
                    } catch (Throwable th) {
                        th = th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    inputStreamReader2 = null;
                }
                try {
                    for (String readLine = bufferedReader.readLine(); readLine != null; readLine = bufferedReader.readLine()) {
                        if (sb.length() > 0) {
                            sb.append('\n');
                        }
                        sb.append(readLine);
                    }
                    C1257r.a(bufferedReader, inputStreamReader2);
                    connection.disconnect();
                    String sb2 = sb.toString();
                    FlyLog.getInstance().d("use time: " + (System.currentTimeMillis() - currentTimeMillis), new Object[0]);
                    return sb2;
                } catch (Throwable th3) {
                    th = th3;
                    bufferedReader2 = bufferedReader;
                    C1257r.a(bufferedReader2, inputStreamReader2);
                    throw th;
                }
            }
            StringBuilder sb3 = new StringBuilder();
            try {
                inputStreamReader = new InputStreamReader(connection.getErrorStream(), Charset.forName(s.b));
                try {
                    BufferedReader bufferedReader3 = new BufferedReader(inputStreamReader);
                    try {
                        for (String readLine2 = bufferedReader3.readLine(); readLine2 != null; readLine2 = bufferedReader3.readLine()) {
                            if (sb3.length() > 0) {
                                sb3.append('\n');
                            }
                            sb3.append(readLine2);
                        }
                        C1257r.a(bufferedReader3, inputStreamReader);
                        connection.disconnect();
                        HashMap hashMap3 = new HashMap();
                        hashMap3.put(o.a("005fPdjdjdkdj"), sb3.toString());
                        hashMap3.put(o.a("006.fiBidi)dgfi"), Integer.valueOf(responseCode));
                        throw new Throwable(HashonHelper.fromHashMap(hashMap3));
                    } catch (Throwable th4) {
                        th = th4;
                        bufferedReader2 = bufferedReader3;
                        C1257r.a(bufferedReader2, inputStreamReader);
                        throw th;
                    }
                } catch (Throwable th5) {
                    th = th5;
                }
            } catch (Throwable th6) {
                th = th6;
                inputStreamReader = null;
            }
        } catch (Throwable th7) {
            handleNetworkError(th7);
            throw th7;
        }
    }

    public String httpPostNew(String str, HashMap<String, Object> hashMap, HashMap<String, String> hashMap2, NetworkTimeOut networkTimeOut) throws Throwable {
        return postRequest(str, hashMap, hashMap2, networkTimeOut, CONTENT_TYPE_FORM, null);
    }

    /* JADX WARN: Finally extract failed */
    public void httpPostWithBytes(String str, byte[] bArr, HashMap<String, String> hashMap, int i, HttpResponseCallback httpResponseCallback, NetworkTimeOut networkTimeOut) throws Throwable {
        ByteArrayInputStream byteArrayInputStream;
        OutputStream outputStream;
        ByteArrayOutputStream byteArrayOutputStream;
        DataOutputStream dataOutputStream;
        try {
            long currentTimeMillis = System.currentTimeMillis();
            FlyLog.getInstance().d("hpt: " + str, new Object[0]);
            HttpURLConnection connection = getConnection(str, networkTimeOut);
            connection.setDoOutput(true);
            if (i >= 0) {
                connection.setChunkedStreamingMode(0);
            }
            setHeader(connection, hashMap);
            connection.setRequestProperty(o.a("010>eddkKeefciOdidk0e"), HttpHeaders.KEEP_ALIVE);
            connection.setRequestProperty("Content-Type", Mimetypes.MIMETYPE_OCTET_STREAM);
            connection.setInstanceFollowRedirects(this.instanceFollowRedirects);
            connection.connect();
            try {
                outputStream = connection.getOutputStream();
                try {
                    String a2 = q.a();
                    if (a2 == null) {
                        a2 = "";
                    }
                    byte[] bytes = a2.getBytes(s.b);
                    byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        dataOutputStream = new DataOutputStream(byteArrayOutputStream);
                        try {
                            dataOutputStream.writeInt(bytes.length);
                            dataOutputStream.write(bytes);
                            dataOutputStream.write(bArr);
                            dataOutputStream.flush();
                            byteArrayInputStream = new ByteArrayInputStream(byteArrayOutputStream.toByteArray());
                        } catch (Throwable th) {
                            th = th;
                            byteArrayInputStream = null;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        byteArrayInputStream = null;
                        dataOutputStream = null;
                        connection.disconnect();
                        C1257r.a(byteArrayInputStream, outputStream, dataOutputStream, byteArrayOutputStream);
                        FlyLog.getInstance().d("use time: " + (System.currentTimeMillis() - currentTimeMillis), new Object[0]);
                        throw th;
                    }
                    try {
                        transferData(byteArrayInputStream, outputStream);
                        if (httpResponseCallback != null) {
                            try {
                                httpResponseCallback.onResponse(new HttpConnectionImpl23(connection));
                                connection.disconnect();
                            } finally {
                            }
                        } else {
                            connection.disconnect();
                        }
                        connection.disconnect();
                        C1257r.a(byteArrayInputStream, outputStream, dataOutputStream, byteArrayOutputStream);
                        FlyLog.getInstance().d("use time: " + (System.currentTimeMillis() - currentTimeMillis), new Object[0]);
                    } catch (Throwable th3) {
                        th = th3;
                        connection.disconnect();
                        C1257r.a(byteArrayInputStream, outputStream, dataOutputStream, byteArrayOutputStream);
                        FlyLog.getInstance().d("use time: " + (System.currentTimeMillis() - currentTimeMillis), new Object[0]);
                        throw th;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    byteArrayInputStream = null;
                    byteArrayOutputStream = null;
                    dataOutputStream = null;
                    connection.disconnect();
                    C1257r.a(byteArrayInputStream, outputStream, dataOutputStream, byteArrayOutputStream);
                    FlyLog.getInstance().d("use time: " + (System.currentTimeMillis() - currentTimeMillis), new Object[0]);
                    throw th;
                }
            } catch (Throwable th5) {
                th = th5;
                byteArrayInputStream = null;
                outputStream = null;
            }
        } catch (Throwable th6) {
            handleNetworkError(th6);
            throw th6;
        }
    }

    public String jsonPost(String str, HashMap<String, Object> hashMap, HashMap<String, String> hashMap2, NetworkTimeOut networkTimeOut) throws Throwable {
        final HashMap hashMap3 = new HashMap();
        postRequest(str, hashMap, hashMap2, networkTimeOut, "application/json", new HttpResponseCallback() { // from class: cn.fly.tools.network.NetworkHelper.2
            @Override // cn.fly.tools.network.HttpResponseCallback
            public void onResponse(HttpConnection httpConnection) throws Throwable {
                InputStreamReader inputStreamReader;
                BufferedReader bufferedReader;
                InputStreamReader inputStreamReader2;
                int responseCode = httpConnection.getResponseCode();
                StringBuilder sb = new StringBuilder();
                BufferedReader bufferedReader2 = null;
                if (responseCode == 200 || responseCode == 201) {
                    try {
                        inputStreamReader = new InputStreamReader(httpConnection.getInputStream(), Charset.forName(s.b));
                        try {
                            bufferedReader = new BufferedReader(inputStreamReader);
                        } catch (Throwable th) {
                            th = th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        inputStreamReader = null;
                    }
                    try {
                        for (String readLine = bufferedReader.readLine(); readLine != null; readLine = bufferedReader.readLine()) {
                            if (sb.length() > 0) {
                                sb.append('\n');
                            }
                            sb.append(readLine);
                        }
                        C1257r.a(bufferedReader, inputStreamReader);
                        hashMap3.put(o.a("003(djEf7fi"), sb.toString());
                        return;
                    } catch (Throwable th3) {
                        th = th3;
                        bufferedReader2 = bufferedReader;
                        C1257r.a(bufferedReader2, inputStreamReader);
                        throw th;
                    }
                }
                try {
                    inputStreamReader2 = new InputStreamReader(httpConnection.getErrorStream(), Charset.forName(s.b));
                    try {
                        BufferedReader bufferedReader3 = new BufferedReader(inputStreamReader2);
                        try {
                            for (String readLine2 = bufferedReader3.readLine(); readLine2 != null; readLine2 = bufferedReader3.readLine()) {
                                if (sb.length() > 0) {
                                    sb.append('\n');
                                }
                                sb.append(readLine2);
                            }
                            C1257r.a(bufferedReader3, inputStreamReader2);
                            HashMap hashMap4 = new HashMap();
                            hashMap4.put(o.a("005f(djdjdkdj"), sb.toString());
                            hashMap4.put(o.a("0063fiZidi7dgfi"), Integer.valueOf(responseCode));
                            new HashonHelper();
                            throw new Throwable(HashonHelper.fromHashMap(hashMap4));
                        } catch (Throwable th4) {
                            th = th4;
                            bufferedReader2 = bufferedReader3;
                            C1257r.a(bufferedReader2, inputStreamReader2);
                            throw th;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                    }
                } catch (Throwable th6) {
                    th = th6;
                    inputStreamReader2 = null;
                }
            }
        });
        if (hashMap3.containsKey(o.a("003LdjFfBfi"))) {
            return (String) hashMap3.get(o.a("003XdjMfZfi"));
        }
        return null;
    }

    public void rawGet(String str, RawNetworkCallback rawNetworkCallback, NetworkTimeOut networkTimeOut) throws Throwable {
        rawGet(str, new HashMap<>(), rawNetworkCallback, networkTimeOut);
    }

    public void rawPost(String str, HashMap<String, String> hashMap, HTTPPart hTTPPart, int i, HttpResponseCallback httpResponseCallback, NetworkTimeOut networkTimeOut) throws Throwable {
        OutputStream outputStream;
        try {
            long currentTimeMillis = System.currentTimeMillis();
            FlyLog.getInstance().d("hptr: " + str, new Object[0]);
            HttpURLConnection connection = getConnection(str, networkTimeOut);
            connection.setDoOutput(true);
            if (i >= 0) {
                connection.setChunkedStreamingMode(0);
            }
            setHeader(connection, hashMap);
            connection.setInstanceFollowRedirects(this.instanceFollowRedirects);
            connection.connect();
            InputStream inputStream = null;
            try {
                outputStream = connection.getOutputStream();
                try {
                    inputStream = hTTPPart.toInputStream();
                    byte[] bArr = new byte[65536];
                    for (int read = inputStream.read(bArr); read > 0; read = inputStream.read(bArr)) {
                        outputStream.write(bArr, 0, read);
                    }
                    outputStream.flush();
                    C1257r.a(inputStream, outputStream);
                    if (httpResponseCallback != null) {
                        try {
                            httpResponseCallback.onResponse(new HttpConnectionImpl23(connection));
                            connection.disconnect();
                        } finally {
                        }
                    }
                    FlyLog.getInstance().d("use time: " + (System.currentTimeMillis() - currentTimeMillis), new Object[0]);
                } catch (Throwable th) {
                    th = th;
                    C1257r.a(inputStream, outputStream);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                outputStream = null;
            }
        } finally {
            handleNetworkError(th);
        }
    }

    public String requestParamsToUrl(HashMap<String, Object> hashMap) throws Throwable {
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, Object> entry : hashMap.entrySet()) {
            String urlEncode = Data.urlEncode(entry.getKey(), s.b);
            String urlEncode2 = entry.getValue() == null ? "" : Data.urlEncode(String.valueOf(entry.getValue()), s.b);
            if (sb.length() > 0) {
                sb.append(Typography.amp);
            }
            sb.append(urlEncode);
            sb.append('=');
            sb.append(urlEncode2);
        }
        return sb.toString();
    }

    public void setHeader(URLConnection uRLConnection, HashMap<String, String> hashMap) {
        if (hashMap == null || hashMap.isEmpty()) {
            return;
        }
        for (Map.Entry<String, String> entry : hashMap.entrySet()) {
            uRLConnection.setRequestProperty(entry.getKey(), entry.getValue());
        }
    }

    public void rawGet(String str, HashMap<String, String> hashMap, RawNetworkCallback rawNetworkCallback, NetworkTimeOut networkTimeOut) throws Throwable {
        InputStreamReader inputStreamReader;
        try {
            long currentTimeMillis = System.currentTimeMillis();
            FlyLog.getInstance().d("rawGet: " + str, new Object[0]);
            HttpURLConnection connection = getConnection(str, networkTimeOut);
            setHeader(connection, hashMap);
            connection.setInstanceFollowRedirects(this.instanceFollowRedirects);
            connection.connect();
            int responseCode = connection.getResponseCode();
            if (responseCode == 200) {
                if (rawNetworkCallback != null) {
                    InputStream inputStream = connection.getInputStream();
                    try {
                        rawNetworkCallback.onResponse(inputStream);
                        C1257r.a(inputStream);
                        connection.disconnect();
                    } finally {
                    }
                } else {
                    connection.disconnect();
                }
                FlyLog.getInstance().d("use time: " + (System.currentTimeMillis() - currentTimeMillis), new Object[0]);
                return;
            }
            if (isRedirects(connection)) {
                rawGet(connection.getHeaderField(o.a("008,fedkPcdiDdidk5e")), new HashMap<>(), rawNetworkCallback, networkTimeOut);
                return;
            }
            StringBuilder sb = new StringBuilder();
            BufferedReader bufferedReader = null;
            try {
                inputStreamReader = new InputStreamReader(connection.getErrorStream(), Charset.forName(s.b));
                try {
                    BufferedReader bufferedReader2 = new BufferedReader(inputStreamReader);
                    try {
                        for (String readLine = bufferedReader2.readLine(); readLine != null; readLine = bufferedReader2.readLine()) {
                            if (sb.length() > 0) {
                                sb.append('\n');
                            }
                            sb.append(readLine);
                        }
                        C1257r.a(bufferedReader2, inputStreamReader);
                        connection.disconnect();
                        HashMap hashMap2 = new HashMap();
                        hashMap2.put(o.a("005fDdjdjdkdj"), sb.toString());
                        hashMap2.put(o.a("006]fi(idiPdgfi"), Integer.valueOf(responseCode));
                        throw new Throwable(HashonHelper.fromHashMap(hashMap2));
                    } catch (Throwable th) {
                        th = th;
                        bufferedReader = bufferedReader2;
                        C1257r.a(bufferedReader, inputStreamReader);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                th = th3;
                inputStreamReader = null;
            }
        } catch (Throwable th4) {
            handleNetworkError(th4);
            throw th4;
        }
    }

    public void jsonPost(String str, HashMap<String, Object> hashMap, HashMap<String, String> hashMap2, NetworkTimeOut networkTimeOut, HttpResponseCallback httpResponseCallback) throws Throwable {
        postRequest(str, hashMap, hashMap2, networkTimeOut, "application/json", httpResponseCallback);
    }

    public void rawGet(String str, HttpResponseCallback httpResponseCallback, NetworkTimeOut networkTimeOut) throws Throwable {
        rawGet(str, new HashMap<>(), httpResponseCallback, networkTimeOut);
    }

    public void rawGet(String str, HashMap<String, String> hashMap, HttpResponseCallback httpResponseCallback, NetworkTimeOut networkTimeOut) throws Throwable {
        try {
            long currentTimeMillis = System.currentTimeMillis();
            FlyLog.getInstance().d("rawGet: " + str, new Object[0]);
            HttpURLConnection connection = getConnection(str, networkTimeOut);
            setHeader(connection, hashMap);
            connection.setInstanceFollowRedirects(this.instanceFollowRedirects);
            connection.connect();
            if (isRedirects(connection)) {
                rawGet(connection.getHeaderField(o.a("008KfedkDcdi?didkFe")), new HashMap<>(), httpResponseCallback, networkTimeOut);
            } else if (httpResponseCallback != null) {
                try {
                    httpResponseCallback.onResponse(new HttpConnectionImpl23(connection));
                    connection.disconnect();
                } finally {
                }
            }
            FlyLog.getInstance().d("use time: " + (System.currentTimeMillis() - currentTimeMillis), new Object[0]);
        } catch (Throwable th) {
            handleNetworkError(th);
            throw th;
        }
    }
}
