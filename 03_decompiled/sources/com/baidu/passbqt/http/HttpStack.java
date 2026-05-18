package com.baidu.passbqt.http;

import android.text.TextUtils;
import com.baidu.passbqt.http.MultipartHashMap;
import com.huawei.hms.framework.common.ContainerUtils;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.URL;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class HttpStack {

    /* renamed from: a, reason: collision with root package name */
    private static final String f3725a = "HttpStack";
    private static final String b = "Set-Cookie";
    private static final char[] c = "-_1234567890abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ".toCharArray();
    private static final String f = "User-Agent";
    private static final int g = 15000;
    private String d = "AgzTBLLDxWSdvY0AbyfzsK8KCwpuSV";
    private boolean e = false;
    private HttpRequestHandler h = null;

    /* renamed from: com.baidu.passbqt.http.HttpStack$1, reason: invalid class name */
    /* synthetic */ class AnonymousClass1 {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f3726a;

        static {
            int[] iArr = new int[Method.values().length];
            f3726a = iArr;
            try {
                iArr[Method.GET.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3726a[Method.POST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private HttpURLConnection b(PassHttpParamDTO passHttpParamDTO) throws IOException {
        URL url = new URL(passHttpParamDTO.f3734a);
        HttpURLConnection httpURLConnection = TextUtils.isEmpty(passHttpParamDTO.i) ? (HttpURLConnection) url.openConnection() : (HttpURLConnection) url.openConnection(new Proxy(Proxy.Type.HTTP, new InetSocketAddress(passHttpParamDTO.i, passHttpParamDTO.j)));
        httpURLConnection.setRequestMethod("POST");
        httpURLConnection.setDoOutput(true);
        return httpURLConnection;
    }

    public HttpStack a(HttpRequestHandler httpRequestHandler) {
        this.h = httpRequestHandler;
        return this;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0076, code lost:
    
        if (r2 != null) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0078, code lost:
    
        r2.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0082, code lost:
    
        if (r2 != null) goto L43;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(com.baidu.passbqt.http.PassHttpClientRequest r7) throws java.io.IOException, java.lang.IllegalArgumentException {
        /*
            r6 = this;
            if (r7 == 0) goto Laa
            boolean r0 = r7.f
            if (r0 == 0) goto L8
            goto Laa
        L8:
            r6.a()
            int[] r0 = com.baidu.passbqt.http.HttpStack.AnonymousClass1.f3726a
            com.baidu.passbqt.http.Method r1 = r7.e
            int r1 = r1.ordinal()
            r0 = r0[r1]
            r1 = 1
            r2 = 0
            if (r0 == r1) goto L42
            r1 = 2
            if (r0 != r1) goto L29
            com.baidu.passbqt.http.PassHttpParamDTO r0 = r7.d
            java.net.HttpURLConnection r0 = r6.b(r0)
            com.baidu.passbqt.http.PassHttpParamDTO r1 = r7.d
            byte[] r1 = r6.a(r0, r1)
            goto L49
        L29:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            com.baidu.passbqt.http.Method r7 = r7.e
            r1.append(r7)
            java.lang.String r7 = " method not support"
            r1.append(r7)
            java.lang.String r7 = r1.toString()
            r0.<init>(r7)
            throw r0
        L42:
            com.baidu.passbqt.http.PassHttpParamDTO r0 = r7.d
            java.net.HttpURLConnection r0 = r6.a(r0)
            r1 = r2
        L49:
            com.baidu.passbqt.http.PassHttpParamDTO r3 = r7.d
            int r3 = r3.e
            r6.a(r0, r3)
            com.baidu.passbqt.http.PassHttpParamDTO r3 = r7.d
            java.lang.String r3 = r3.c
            r6.a(r0, r3)
            com.baidu.passbqt.http.PassHttpParamDTO r3 = r7.d
            java.util.HashMap<java.lang.String, java.lang.String> r3 = r3.h
            r6.a(r0, r3)
            android.content.Context r3 = r7.f3732a
            com.baidu.passbqt.http.PassHttpParamDTO r4 = r7.d
            com.baidu.passbqt.http.PassHttpCookieUtil.a(r3, r0, r4)
            if (r1 == 0) goto L85
            java.io.OutputStream r2 = r0.getOutputStream()     // Catch: java.lang.Throwable -> L74 java.lang.Exception -> L82
            if (r2 == 0) goto L76
            r2.write(r1)     // Catch: java.lang.Throwable -> L74 java.lang.Exception -> L82
            r2.flush()     // Catch: java.lang.Throwable -> L74 java.lang.Exception -> L82
            goto L76
        L74:
            r7 = move-exception
            goto L7c
        L76:
            if (r2 == 0) goto L85
        L78:
            r2.close()     // Catch: java.lang.Exception -> L85
            goto L85
        L7c:
            if (r2 == 0) goto L81
            r2.close()     // Catch: java.lang.Exception -> L81
        L81:
            throw r7
        L82:
            if (r2 == 0) goto L85
            goto L78
        L85:
            java.io.InputStream r1 = r0.getInputStream()
            int r2 = r0.getResponseCode()
            java.util.HashMap r3 = r6.a(r0)
            byte[] r4 = r6.a(r1)
            r1.close()     // Catch: java.lang.Exception -> L98
        L98:
            android.content.Context r1 = r7.f3732a
            com.baidu.passbqt.http.PassHttpParamDTO r5 = r7.d
            com.baidu.passbqt.http.PassHttpCookieUtil.b(r1, r0, r5)
            boolean r0 = r7.f
            if (r0 != 0) goto Laa
            com.baidu.passbqt.http.HttpResponseHandler r7 = r7.b
            if (r7 == 0) goto Laa
            r7.c(r2, r3, r4)
        Laa:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.passbqt.http.HttpStack.a(com.baidu.passbqt.http.PassHttpClientRequest):void");
    }

    private void a(HttpURLConnection httpURLConnection, HashMap<String, String> hashMap) {
        if (hashMap != null) {
            for (Map.Entry<String, String> entry : hashMap.entrySet()) {
                httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
            }
        }
    }

    public void a(HttpURLConnection httpURLConnection, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        httpURLConnection.setRequestProperty("User-Agent", str);
    }

    private void a(HttpURLConnection httpURLConnection, int i) {
        httpURLConnection.setConnectTimeout(i == 0 ? 15000 : i);
        if (i == 0) {
            i = 15000;
        }
        httpURLConnection.setReadTimeout(i);
    }

    private byte[] a(HttpURLConnection httpURLConnection, PassHttpParamDTO passHttpParamDTO) throws IOException {
        HttpHashMap httpHashMap = passHttpParamDTO.d;
        if (httpHashMap instanceof MultipartHashMap) {
            httpURLConnection.setRequestProperty("Content-Type", "multipart/form-data;boundary=" + this.d);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            HttpHashMap httpHashMap2 = passHttpParamDTO.d;
            if (httpHashMap2 != null) {
                for (Map.Entry entry : httpHashMap2.a().entrySet()) {
                    if (!TextUtils.isEmpty((CharSequence) entry.getKey()) && !TextUtils.isEmpty((CharSequence) entry.getValue())) {
                        a(byteArrayOutputStream, URLEncoder.encode((String) entry.getKey(), "UTF-8"), URLEncoder.encode((String) entry.getValue(), "UTF-8"));
                    }
                }
            }
            MultipartHashMap.FileWrapper fileWrapper = ((MultipartHashMap) passHttpParamDTO.d).f3728a;
            a(byteArrayOutputStream, fileWrapper.f3729a, fileWrapper.b, fileWrapper.d, fileWrapper.c);
            a(byteArrayOutputStream);
            return byteArrayOutputStream.toByteArray();
        }
        if (!(httpHashMap instanceof HttpHashMap)) {
            return null;
        }
        byte[] bytes = a(httpHashMap).getBytes("UTF-8");
        HttpRequestHandler httpRequestHandler = this.h;
        return httpRequestHandler != null ? httpRequestHandler.a(bytes) : bytes;
    }

    private HttpURLConnection a(PassHttpParamDTO passHttpParamDTO) throws IOException {
        HttpURLConnection httpURLConnection;
        String a2 = a(passHttpParamDTO.d);
        if (!TextUtils.isEmpty(a2)) {
            passHttpParamDTO.f3734a += "?" + a2;
        }
        URL url = new URL(passHttpParamDTO.f3734a);
        if (TextUtils.isEmpty(passHttpParamDTO.i)) {
            httpURLConnection = (HttpURLConnection) url.openConnection();
        } else {
            httpURLConnection = (HttpURLConnection) url.openConnection(new Proxy(Proxy.Type.HTTP, new InetSocketAddress(passHttpParamDTO.i, passHttpParamDTO.j)));
        }
        httpURLConnection.setRequestMethod("GET");
        httpURLConnection.setUseCaches(false);
        return httpURLConnection;
    }

    private byte[] a(InputStream inputStream) {
        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(byteArrayOutputStream);
        byte[] bArr = new byte[8192];
        while (true) {
            try {
                try {
                    int read = bufferedInputStream.read(bArr);
                    if (read <= 0) {
                        break;
                    }
                    bufferedOutputStream.write(bArr, 0, read);
                } catch (IOException e) {
                    e.printStackTrace();
                    try {
                        bufferedOutputStream.close();
                    } catch (IOException e2) {
                        e2.printStackTrace();
                    }
                    try {
                        bufferedInputStream.close();
                    } catch (IOException e3) {
                        e3.printStackTrace();
                    }
                    try {
                        byteArrayOutputStream.close();
                    } catch (IOException e4) {
                        e4.printStackTrace();
                    }
                    return null;
                }
            } finally {
            }
        }
        bufferedOutputStream.flush();
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        try {
            bufferedOutputStream.close();
        } catch (IOException e5) {
            e5.printStackTrace();
        }
        try {
            bufferedInputStream.close();
        } catch (IOException e6) {
            e6.printStackTrace();
        }
        try {
            byteArrayOutputStream.close();
            return byteArray;
        } catch (IOException e7) {
            e7.printStackTrace();
            return byteArray;
        }
    }

    private HashMap<String, String> a(HttpURLConnection httpURLConnection) {
        HashMap<String, String> hashMap = new HashMap<>();
        int size = httpURLConnection.getHeaderFields().size();
        for (int i = 0; i < size; i++) {
            String headerFieldKey = httpURLConnection.getHeaderFieldKey(i);
            String headerField = httpURLConnection.getHeaderField(i);
            if ("Set-Cookie".equals(headerFieldKey) && !TextUtils.isEmpty(headerField) && headerField.contains(ContainerUtils.KEY_VALUE_DELIMITER)) {
                headerFieldKey = headerField.substring(0, headerField.indexOf(ContainerUtils.KEY_VALUE_DELIMITER));
            }
            hashMap.put(headerFieldKey, headerField);
        }
        return hashMap;
    }

    private void a() {
        StringBuilder sb = new StringBuilder();
        Random random = new Random();
        for (int i = 0; i < 30; i++) {
            char[] cArr = c;
            sb.append(cArr[random.nextInt(cArr.length)]);
        }
        this.d = sb.toString();
    }

    private void a(ByteArrayOutputStream byteArrayOutputStream) throws IOException {
        Random random = new Random();
        for (int i = 0; i < 30; i++) {
            char[] cArr = c;
            char c2 = cArr[random.nextInt(cArr.length)];
        }
        byte[] bytes = ("\r\n--" + this.d + "\r\n").getBytes();
        if (!this.e) {
            this.e = true;
            byteArrayOutputStream.write(("--" + this.d + "\r\n").getBytes());
            return;
        }
        byteArrayOutputStream.write(bytes);
    }

    private void a(ByteArrayOutputStream byteArrayOutputStream, String str, String str2) throws IOException {
        a(byteArrayOutputStream);
        byteArrayOutputStream.write(("Content-Disposition: form-data; name=\"" + str + "\"\r\n\r\n").getBytes());
        byteArrayOutputStream.write(str2.getBytes());
    }

    private ByteArrayOutputStream a(ByteArrayOutputStream byteArrayOutputStream, String str, String str2, InputStream inputStream, String str3) throws IOException {
        try {
            try {
                a(byteArrayOutputStream);
                byteArrayOutputStream.write(("Content-Disposition: form-data; name=\"" + str + "\"; filename=\"" + str2 + "\"\r\n").getBytes());
                if (str3 != null) {
                    byteArrayOutputStream.write(("Content-Type: " + str3 + "\r\n\r\n").getBytes());
                } else {
                    byteArrayOutputStream.write("Content-Type: application/octet-stream\r\n\r\n".getBytes());
                }
                byte[] bArr = new byte[4096];
                while (true) {
                    int read = inputStream.read(bArr);
                    if (read == -1) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr, 0, read);
                }
                byteArrayOutputStream.flush();
                try {
                    inputStream.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
                return byteArrayOutputStream;
            } catch (IOException e2) {
                throw e2;
            }
        } catch (Throwable th) {
            try {
                inputStream.close();
            } catch (IOException e3) {
                e3.printStackTrace();
            }
            throw th;
        }
    }

    private String a(HttpHashMap httpHashMap) {
        StringBuilder sb = new StringBuilder();
        if (httpHashMap != null && httpHashMap.a() != null) {
            for (Map.Entry entry : httpHashMap.a().entrySet()) {
                if (!TextUtils.isEmpty((CharSequence) entry.getKey()) && !TextUtils.isEmpty((CharSequence) entry.getValue())) {
                    try {
                        sb.append(URLEncoder.encode((String) entry.getKey(), "UTF-8"));
                        sb.append(ContainerUtils.KEY_VALUE_DELIMITER);
                        sb.append(URLEncoder.encode((String) entry.getValue(), "UTF-8"));
                        sb.append("&");
                    } catch (UnsupportedEncodingException e) {
                        PassHttpUtils.a(e.getMessage());
                    }
                }
            }
        }
        if (!TextUtils.isEmpty(sb)) {
            sb.deleteCharAt(sb.length() - 1);
        }
        return sb.toString();
    }
}
