package com.xiaomi.push;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.net.NetworkRequest;
import android.os.SystemClock;
import android.text.TextUtils;
import com.efs.sdk.base.Constants;
import com.efs.sdk.base.core.util.NetworkUtil;
import com.google.common.net.HttpHeaders;
import com.huawei.hms.framework.common.ContainerUtils;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Pattern;
import java.util.zip.GZIPOutputStream;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class av {

    /* renamed from: a, reason: collision with root package name */
    private static final AtomicReference<a<aw>> f12058a = new AtomicReference<>(a());

    /* renamed from: a, reason: collision with other field name */
    public static final Pattern f169a = Pattern.compile("([^\\s;]+)(.*)");
    public static final Pattern b = Pattern.compile("(.*?charset\\s*=[^a-zA-Z0-9]*)([-a-zA-Z0-9]+)(.*)", 2);
    public static final Pattern c = Pattern.compile("(\\<\\?xml\\s+.*?encoding\\s*=[^a-zA-Z0-9]*)([-a-zA-Z0-9]+)(.*)", 2);

    public static class a<T> extends FutureTask<T> {

        /* renamed from: a, reason: collision with root package name */
        private long f12059a;

        public a(Callable<T> callable) {
            super(callable);
        }

        public boolean a() {
            if (j.m708a(s.m720a())) {
                return true;
            }
            return isDone() && Math.abs(SystemClock.elapsedRealtime() - this.f12059a) > 1800000;
        }

        @Override // java.util.concurrent.FutureTask, java.util.concurrent.RunnableFuture, java.lang.Runnable
        public void run() {
            this.f12059a = SystemClock.elapsedRealtime();
            super.run();
        }
    }

    public static final class b extends FilterInputStream {

        /* renamed from: a, reason: collision with root package name */
        private boolean f12060a;

        public b(InputStream inputStream) {
            super(inputStream);
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public final int read(byte[] bArr, int i, int i2) {
            int read;
            if (!this.f12060a && (read = super.read(bArr, i, i2)) != -1) {
                return read;
            }
            this.f12060a = true;
            return -1;
        }
    }

    public static class c {

        /* renamed from: a, reason: collision with root package name */
        public int f12061a;

        /* renamed from: a, reason: collision with other field name */
        public Map<String, String> f170a;

        public String toString() {
            return String.format("resCode = %1$d, headers = %2$s", Integer.valueOf(this.f12061a), this.f170a.toString());
        }
    }

    public static int a(Context context) {
        aw m227a = m227a();
        if (m227a == null) {
            return -1;
        }
        return m227a.a();
    }

    public static void b() {
        f12058a.set(a());
    }

    public static boolean c(Context context) {
        aw m227a = m227a();
        return m227a != null && m227a.m238a();
    }

    public static boolean d(Context context) {
        aw m227a = m227a();
        return m227a != null && 1 == m227a.a();
    }

    public static boolean e(Context context) {
        aw m228a = m228a(context);
        return m228a != null && m228a.a() == 0 && 20 == m228a.b();
    }

    public static boolean f(Context context) {
        aw m228a = m228a(context);
        return m228a != null && m228a.a() == 0 && 13 == m228a.b();
    }

    public static boolean g(Context context) {
        aw m228a = m228a(context);
        if (m228a == null || m228a.a() != 0) {
            return false;
        }
        String m239b = m228a.m239b();
        if (!"TD-SCDMA".equalsIgnoreCase(m239b) && !"CDMA2000".equalsIgnoreCase(m239b) && !"WCDMA".equalsIgnoreCase(m239b)) {
            switch (m228a.b()) {
            }
            return false;
        }
        return true;
    }

    public static boolean h(Context context) {
        aw m228a = m228a(context);
        if (m228a == null || m228a.a() != 0) {
            return false;
        }
        int b2 = m228a.b();
        return b2 == 1 || b2 == 2 || b2 == 4 || b2 == 7 || b2 == 11;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static at a(Context context, String str, String str2, Map<String, String> map, String str3) {
        boolean z;
        BufferedReader bufferedReader;
        at atVar = new at();
        try {
            try {
                try {
                    HttpURLConnection m231a = m231a(context, m232a(str));
                    m231a.setConnectTimeout(10000);
                    m231a.setReadTimeout(com.xiaomi.onetrack.g.b.b);
                    String str4 = str2;
                    if (str2 == 0) {
                        str4 = "GET";
                    }
                    m231a.setRequestMethod(str4);
                    int i = 0;
                    if (map != null) {
                        z = Constants.CP_GZIP.equalsIgnoreCase(map.get("Content-Encoding"));
                        for (String str5 : map.keySet()) {
                            m231a.setRequestProperty(str5, map.get(str5));
                        }
                    } else {
                        z = false;
                    }
                    if (!TextUtils.isEmpty(str3)) {
                        m231a.setDoOutput(true);
                        byte[] bytes = str3.getBytes();
                        OutputStream gZIPOutputStream = z ? new GZIPOutputStream(m231a.getOutputStream()) : m231a.getOutputStream();
                        try {
                            gZIPOutputStream.write(bytes, 0, bytes.length);
                            gZIPOutputStream.flush();
                            gZIPOutputStream.close();
                        } catch (IOException e) {
                            e = e;
                            throw new IOException("err while request " + str + ":" + e.getClass().getSimpleName());
                        } catch (Throwable th) {
                            th = th;
                            throw new IOException(th.getMessage());
                        }
                    }
                    atVar.f12057a = m231a.getResponseCode();
                    com.xiaomi.channel.commonutils.logger.b.m131a("Http POST Response Code: " + atVar.f12057a);
                    while (true) {
                        String headerFieldKey = m231a.getHeaderFieldKey(i);
                        String headerField = m231a.getHeaderField(i);
                        if (headerFieldKey == null && headerField == null) {
                            try {
                                break;
                            } catch (IOException unused) {
                                bufferedReader = new BufferedReader(new InputStreamReader(new b(m231a.getErrorStream())));
                            }
                        } else {
                            atVar.f168a.put(headerFieldKey, headerField);
                            i += 2;
                        }
                    }
                    bufferedReader = new BufferedReader(new InputStreamReader(new b(m231a.getInputStream())));
                } catch (IOException e2) {
                    e = e2;
                }
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                StringBuffer stringBuffer = new StringBuffer();
                String property = System.getProperty("line.separator");
                for (String readLine = bufferedReader.readLine(); readLine != null; readLine = bufferedReader.readLine()) {
                    stringBuffer.append(readLine);
                    stringBuffer.append(property);
                }
                atVar.f167a = stringBuffer.toString();
                bufferedReader.close();
                x.a((Closeable) null);
                x.a((Closeable) null);
                return atVar;
            } catch (IOException e3) {
                e = e3;
                throw new IOException("err while request " + str + ":" + e.getClass().getSimpleName());
            } catch (Throwable th3) {
                th = th3;
                throw new IOException(th.getMessage());
            }
        } finally {
            x.a((Closeable) null);
            x.a((Closeable) str2);
        }
    }

    public static boolean b(Context context) {
        NetworkCapabilities networkCapabilities;
        boolean hasCapability;
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (connectivityManager != null) {
            try {
                networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
            } catch (Exception unused) {
            }
            if (networkCapabilities != null) {
                hasCapability = networkCapabilities.hasCapability(16);
                return !hasCapability && c(context);
            }
        }
        hasCapability = false;
        if (hasCapability) {
        }
    }

    public static at a(Context context, String str, Map<String, String> map) {
        return a(context, str, "POST", (Map<String, String>) null, a(map));
    }

    private static a<aw> a() {
        return new a<>(new Callable<aw>() { // from class: com.xiaomi.push.av.2
            @Override // java.util.concurrent.Callable
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final aw call() {
                NetworkInfo activeNetworkInfo;
                Context m720a = s.m720a();
                if (m720a == null) {
                    return null;
                }
                try {
                    ConnectivityManager connectivityManager = (ConnectivityManager) m720a.getSystemService("connectivity");
                    if (connectivityManager == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null) {
                        return null;
                    }
                    return new aw(activeNetworkInfo);
                } catch (Exception unused) {
                    return null;
                }
            }
        });
    }

    /* renamed from: a, reason: collision with other method in class */
    public static aw m227a() {
        AtomicReference<a<aw>> atomicReference = f12058a;
        a<aw> aVar = atomicReference.get();
        if (aVar != null) {
            try {
                if (aVar.a()) {
                    aVar = a();
                    atomicReference.set(aVar);
                }
                if (!aVar.isDone()) {
                    aVar.run();
                }
                return aVar.get();
            } catch (Exception unused) {
            }
        }
        return null;
    }

    /* renamed from: a, reason: collision with other method in class */
    public static aw m228a(Context context) {
        return m227a();
    }

    public static InputStream a(Context context, URL url, boolean z, String str, String str2) {
        return a(context, url, z, str, str2, null, null);
    }

    public static InputStream a(Context context, URL url, boolean z, String str, String str2, Map<String, String> map, c cVar) {
        if (context == null) {
            throw new IllegalArgumentException("context");
        }
        if (url == null) {
            throw new IllegalArgumentException("url");
        }
        URL url2 = !z ? new URL(a(url.toString())) : url;
        try {
            HttpURLConnection.setFollowRedirects(true);
            HttpURLConnection m231a = m231a(context, url2);
            m231a.setConnectTimeout(10000);
            m231a.setReadTimeout(com.xiaomi.onetrack.g.b.b);
            if (!TextUtils.isEmpty(str)) {
                m231a.setRequestProperty("User-Agent", str);
            }
            if (str2 != null) {
                m231a.setRequestProperty(HttpHeaders.COOKIE, str2);
            }
            if (map != null) {
                for (String str3 : map.keySet()) {
                    m231a.setRequestProperty(str3, map.get(str3));
                }
            }
            if (cVar != null && (url.getProtocol().equals("http") || url.getProtocol().equals("https"))) {
                cVar.f12061a = m231a.getResponseCode();
                if (cVar.f170a == null) {
                    cVar.f170a = new HashMap();
                }
                int i = 0;
                while (true) {
                    String headerFieldKey = m231a.getHeaderFieldKey(i);
                    String headerField = m231a.getHeaderField(i);
                    if (headerFieldKey == null && headerField == null) {
                        break;
                    }
                    if (!TextUtils.isEmpty(headerFieldKey) && !TextUtils.isEmpty(headerField)) {
                        cVar.f170a.put(headerFieldKey, headerField);
                    }
                    i++;
                }
            }
            return new b(m231a.getInputStream());
        } catch (IOException e) {
            throw new IOException("IOException:" + e.getClass().getSimpleName());
        } catch (Throwable th) {
            throw new IOException(th.getMessage());
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    public static Object m229a(Context context) {
        if (context == null) {
            context = s.m720a();
        }
        ConnectivityManager.NetworkCallback networkCallback = null;
        if (context == null || j.m708a(context)) {
            return null;
        }
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            NetworkRequest build = new NetworkRequest.Builder().build();
            ConnectivityManager.NetworkCallback networkCallback2 = new ConnectivityManager.NetworkCallback() { // from class: com.xiaomi.push.av.1
                @Override // android.net.ConnectivityManager.NetworkCallback
                public final void onAvailable(Network network) {
                    super.onAvailable(network);
                    av.b();
                }

                @Override // android.net.ConnectivityManager.NetworkCallback
                public final void onLost(Network network) {
                    super.onLost(network);
                    av.b();
                }
            };
            try {
                connectivityManager.registerNetworkCallback(build, networkCallback2);
                return networkCallback2;
            } catch (Throwable th) {
                th = th;
                networkCallback = networkCallback2;
                com.xiaomi.channel.commonutils.logger.b.m131a("exception occurred in adding network callback :".concat(String.valueOf(th)));
                return networkCallback;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    public static String m230a(Context context) {
        if (d(context)) {
            return NetworkUtil.NETWORK_TYPE_WIFI;
        }
        aw m227a = m227a();
        if (m227a == null) {
            return "";
        }
        return (m227a.m237a() + "-" + m227a.m239b()).toLowerCase();
    }

    public static String a(Context context, URL url) {
        return a(context, url, false, null, "UTF-8", null);
    }

    public static String a(Context context, URL url, boolean z, String str, String str2, String str3) {
        InputStream inputStream;
        try {
            inputStream = a(context, url, z, str, str3);
            try {
                StringBuilder sb = new StringBuilder(1024);
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, str2));
                char[] cArr = new char[4096];
                while (true) {
                    int read = bufferedReader.read(cArr);
                    if (-1 == read) {
                        x.a((Closeable) inputStream);
                        return sb.toString();
                    }
                    sb.append(cArr, 0, read);
                }
            } catch (Throwable th) {
                th = th;
                x.a((Closeable) inputStream);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            inputStream = null;
        }
    }

    public static String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        new String();
        return String.format("%s&key=%s", str, bb.a(String.format("%sbe988a6134bc8254465424e5a70ef037", str)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String a(String str, Map<String, String> map, File file, String str2) {
        if (!file.exists()) {
            return null;
        }
        String name = file.getName();
        try {
            try {
                HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
                httpURLConnection.setReadTimeout(com.xiaomi.onetrack.g.b.b);
                httpURLConnection.setConnectTimeout(10000);
                httpURLConnection.setDoInput(true);
                httpURLConnection.setDoOutput(true);
                httpURLConnection.setUseCaches(false);
                httpURLConnection.setRequestMethod("POST");
                httpURLConnection.setRequestProperty("Connection", HttpHeaders.KEEP_ALIVE);
                httpURLConnection.setRequestProperty("Content-Type", "multipart/form-data;boundary=*****");
                if (map != null) {
                    for (Map.Entry<String, String> entry : map.entrySet()) {
                        httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
                    }
                }
                httpURLConnection.setFixedLengthStreamingMode(name.length() + 77 + ((int) file.length()) + str2.length());
                DataOutputStream dataOutputStream = new DataOutputStream(httpURLConnection.getOutputStream());
                dataOutputStream.writeBytes("--*****\r\n");
                dataOutputStream.writeBytes("Content-Disposition: form-data; name=\"" + str2 + "\";filename=\"" + file.getName() + "\"\r\n");
                dataOutputStream.writeBytes("\r\n");
                FileInputStream fileInputStream = new FileInputStream(file);
                try {
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int read = fileInputStream.read(bArr);
                        if (read == -1) {
                            break;
                        }
                        dataOutputStream.write(bArr, 0, read);
                        dataOutputStream.flush();
                    }
                    dataOutputStream.writeBytes("\r\n");
                    dataOutputStream.writeBytes("--");
                    dataOutputStream.writeBytes("*****");
                    dataOutputStream.writeBytes("--");
                    dataOutputStream.writeBytes("\r\n");
                    dataOutputStream.flush();
                    StringBuffer stringBuffer = new StringBuffer();
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new b(httpURLConnection.getInputStream())));
                    while (true) {
                        try {
                            String readLine = bufferedReader.readLine();
                            if (readLine == null) {
                                String stringBuffer2 = stringBuffer.toString();
                                x.a((Closeable) fileInputStream);
                                x.a(bufferedReader);
                                return stringBuffer2;
                            }
                            stringBuffer.append(readLine);
                        } catch (IOException e) {
                            e = e;
                            throw new IOException("IOException:" + e.getClass().getSimpleName());
                        } catch (Throwable th) {
                            th = th;
                            throw new IOException(th.getMessage());
                        }
                    }
                } catch (IOException e2) {
                    e = e2;
                } catch (Throwable th2) {
                    th = th2;
                }
            } finally {
                x.a((Closeable) null);
                x.a((Closeable) file);
            }
        } catch (IOException e3) {
            e = e3;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public static String a(Map<String, String> map) {
        if (map == null || map.size() <= 0) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (entry.getKey() != null && entry.getValue() != null) {
                try {
                    stringBuffer.append(URLEncoder.encode(entry.getKey(), "UTF-8"));
                    stringBuffer.append(ContainerUtils.KEY_VALUE_DELIMITER);
                    stringBuffer.append(URLEncoder.encode(entry.getValue(), "UTF-8"));
                    stringBuffer.append("&");
                } catch (UnsupportedEncodingException e) {
                    com.xiaomi.channel.commonutils.logger.b.m131a("Failed to convert from params map to string: ".concat(String.valueOf(e)));
                    com.xiaomi.channel.commonutils.logger.b.m131a("map: " + map.toString());
                    return null;
                }
            }
        }
        if (stringBuffer.length() > 0) {
            stringBuffer = stringBuffer.deleteCharAt(stringBuffer.length() - 1);
        }
        return stringBuffer.toString();
    }

    /* renamed from: a, reason: collision with other method in class */
    public static HttpURLConnection m231a(Context context, URL url) {
        return (HttpURLConnection) url.openConnection();
    }

    /* renamed from: a, reason: collision with other method in class */
    private static URL m232a(String str) {
        return new URL(str);
    }

    /* renamed from: a, reason: collision with other method in class */
    public static void m233a() {
        b();
    }

    public static void a(Context context, Object obj) {
        if (context == null || obj == null) {
            return;
        }
        try {
            if (obj instanceof ConnectivityManager.NetworkCallback) {
                ((ConnectivityManager) context.getSystemService("connectivity")).unregisterNetworkCallback((ConnectivityManager.NetworkCallback) obj);
            }
        } catch (Throwable th) {
            com.xiaomi.channel.commonutils.logger.b.m131a("exception occurred in removing network callback :".concat(String.valueOf(th)));
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    public static boolean m234a(Context context) {
        return a(context) >= 0;
    }
}
