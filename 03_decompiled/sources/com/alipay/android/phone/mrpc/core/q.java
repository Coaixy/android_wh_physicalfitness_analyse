package com.alipay.android.phone.mrpc.core;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.CookieManager;
import com.efs.sdk.base.Constants;
import com.huawei.hms.framework.common.ContainerUtils;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URI;
import java.net.URL;
import java.util.HashMap;
import java.util.concurrent.Callable;
import org.apache.http.Header;
import org.apache.http.HttpEntity;
import org.apache.http.HttpHost;
import org.apache.http.HttpResponse;
import org.apache.http.client.CookieStore;
import org.apache.http.client.HttpRequestRetryHandler;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.entity.AbstractHttpEntity;
import org.apache.http.entity.ByteArrayEntity;
import org.apache.http.impl.client.BasicCookieStore;
import org.apache.http.protocol.BasicHttpContext;
import org.apache.http.protocol.HttpContext;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class q implements Callable<u> {
    private static final HttpRequestRetryHandler e = new ad();

    /* renamed from: a, reason: collision with root package name */
    protected l f2322a;
    protected Context b;
    protected o c;
    String d;
    private HttpUriRequest f;
    private CookieManager i;
    private AbstractHttpEntity j;
    private HttpHost k;
    private URL l;
    private String q;
    private HttpContext g = new BasicHttpContext();
    private CookieStore h = new BasicCookieStore();
    private int m = 0;
    private boolean n = false;
    private boolean o = false;
    private String p = null;

    public q(l lVar, o oVar) {
        this.f2322a = lVar;
        this.b = lVar.f2319a;
        this.c = oVar;
    }

    private static long a(String[] strArr) {
        String str;
        for (int i = 0; i < strArr.length; i++) {
            if ("max-age".equalsIgnoreCase(strArr[i]) && (str = strArr[i + 1]) != null) {
                try {
                    return Long.parseLong(str);
                } catch (Exception unused) {
                    continue;
                }
            }
        }
        return 0L;
    }

    private static long b(HttpResponse httpResponse) {
        Header firstHeader = httpResponse.getFirstHeader("Cache-Control");
        if (firstHeader != null) {
            String[] split = firstHeader.getValue().split(ContainerUtils.KEY_VALUE_DELIMITER);
            if (split.length >= 2) {
                try {
                    return a(split);
                } catch (NumberFormatException unused) {
                }
            }
        }
        Header firstHeader2 = httpResponse.getFirstHeader("Expires");
        if (firstHeader2 != null) {
            return b.b(firstHeader2.getValue()) - System.currentTimeMillis();
        }
        return 0L;
    }

    private HttpUriRequest c() {
        HttpUriRequest httpUriRequest = this.f;
        if (httpUriRequest != null) {
            return httpUriRequest;
        }
        if (this.j == null) {
            byte[] b = this.c.b();
            String b2 = this.c.b(Constants.CP_GZIP);
            if (b != null) {
                if (TextUtils.equals(b2, "true")) {
                    this.j = b.a(b);
                } else {
                    this.j = new ByteArrayEntity(b);
                }
                this.j.setContentType(this.c.c());
            }
        }
        AbstractHttpEntity abstractHttpEntity = this.j;
        if (abstractHttpEntity != null) {
            HttpPost httpPost = new HttpPost(b());
            httpPost.setEntity(abstractHttpEntity);
            this.f = httpPost;
        } else {
            this.f = new HttpGet(b());
        }
        return this.f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0133 A[Catch: Exception -> 0x004e, NullPointerException -> 0x0051, IOException -> 0x0054, UnknownHostException -> 0x0057, HttpHostConnectException -> 0x005a, NoHttpResponseException -> 0x005d, SocketTimeoutException -> 0x0060, ConnectTimeoutException -> 0x0063, ConnectionPoolTimeoutException -> 0x0066, SSLException -> 0x0069, SSLPeerUnverifiedException -> 0x006c, SSLHandshakeException -> 0x006f, URISyntaxException -> 0x0072, HttpException -> 0x0075, TryCatch #3 {HttpException -> 0x0075, NullPointerException -> 0x0051, SocketTimeoutException -> 0x0060, URISyntaxException -> 0x0072, UnknownHostException -> 0x0057, SSLHandshakeException -> 0x006f, SSLPeerUnverifiedException -> 0x006c, SSLException -> 0x0069, NoHttpResponseException -> 0x005d, ConnectionPoolTimeoutException -> 0x0066, ConnectTimeoutException -> 0x0063, HttpHostConnectException -> 0x005a, IOException -> 0x0054, Exception -> 0x004e, blocks: (B:4:0x0006, B:6:0x0014, B:8:0x0018, B:10:0x001c, B:12:0x0022, B:15:0x0028, B:17:0x0030, B:19:0x0036, B:20:0x003a, B:22:0x0040, B:24:0x0078, B:26:0x00dc, B:28:0x00e2, B:30:0x00ec, B:32:0x00f5, B:34:0x0101, B:37:0x010b, B:40:0x012b, B:42:0x0133, B:43:0x0140, B:45:0x0166, B:46:0x016d, B:48:0x0173, B:49:0x0177, B:51:0x017d, B:54:0x0189, B:57:0x01b8, B:63:0x01d4, B:68:0x01ed, B:69:0x0206, B:71:0x0207, B:73:0x020f, B:75:0x0215, B:78:0x0221, B:80:0x0225, B:85:0x0235, B:87:0x023d, B:89:0x0247, B:92:0x0113, B:96:0x024b, B:100:0x024f, B:101:0x025b), top: B:3:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0166 A[Catch: Exception -> 0x004e, NullPointerException -> 0x0051, IOException -> 0x0054, UnknownHostException -> 0x0057, HttpHostConnectException -> 0x005a, NoHttpResponseException -> 0x005d, SocketTimeoutException -> 0x0060, ConnectTimeoutException -> 0x0063, ConnectionPoolTimeoutException -> 0x0066, SSLException -> 0x0069, SSLPeerUnverifiedException -> 0x006c, SSLHandshakeException -> 0x006f, URISyntaxException -> 0x0072, HttpException -> 0x0075, TryCatch #3 {HttpException -> 0x0075, NullPointerException -> 0x0051, SocketTimeoutException -> 0x0060, URISyntaxException -> 0x0072, UnknownHostException -> 0x0057, SSLHandshakeException -> 0x006f, SSLPeerUnverifiedException -> 0x006c, SSLException -> 0x0069, NoHttpResponseException -> 0x005d, ConnectionPoolTimeoutException -> 0x0066, ConnectTimeoutException -> 0x0063, HttpHostConnectException -> 0x005a, IOException -> 0x0054, Exception -> 0x004e, blocks: (B:4:0x0006, B:6:0x0014, B:8:0x0018, B:10:0x001c, B:12:0x0022, B:15:0x0028, B:17:0x0030, B:19:0x0036, B:20:0x003a, B:22:0x0040, B:24:0x0078, B:26:0x00dc, B:28:0x00e2, B:30:0x00ec, B:32:0x00f5, B:34:0x0101, B:37:0x010b, B:40:0x012b, B:42:0x0133, B:43:0x0140, B:45:0x0166, B:46:0x016d, B:48:0x0173, B:49:0x0177, B:51:0x017d, B:54:0x0189, B:57:0x01b8, B:63:0x01d4, B:68:0x01ed, B:69:0x0206, B:71:0x0207, B:73:0x020f, B:75:0x0215, B:78:0x0221, B:80:0x0225, B:85:0x0235, B:87:0x023d, B:89:0x0247, B:92:0x0113, B:96:0x024b, B:100:0x024f, B:101:0x025b), top: B:3:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0173 A[Catch: Exception -> 0x004e, NullPointerException -> 0x0051, IOException -> 0x0054, UnknownHostException -> 0x0057, HttpHostConnectException -> 0x005a, NoHttpResponseException -> 0x005d, SocketTimeoutException -> 0x0060, ConnectTimeoutException -> 0x0063, ConnectionPoolTimeoutException -> 0x0066, SSLException -> 0x0069, SSLPeerUnverifiedException -> 0x006c, SSLHandshakeException -> 0x006f, URISyntaxException -> 0x0072, HttpException -> 0x0075, TryCatch #3 {HttpException -> 0x0075, NullPointerException -> 0x0051, SocketTimeoutException -> 0x0060, URISyntaxException -> 0x0072, UnknownHostException -> 0x0057, SSLHandshakeException -> 0x006f, SSLPeerUnverifiedException -> 0x006c, SSLException -> 0x0069, NoHttpResponseException -> 0x005d, ConnectionPoolTimeoutException -> 0x0066, ConnectTimeoutException -> 0x0063, HttpHostConnectException -> 0x005a, IOException -> 0x0054, Exception -> 0x004e, blocks: (B:4:0x0006, B:6:0x0014, B:8:0x0018, B:10:0x001c, B:12:0x0022, B:15:0x0028, B:17:0x0030, B:19:0x0036, B:20:0x003a, B:22:0x0040, B:24:0x0078, B:26:0x00dc, B:28:0x00e2, B:30:0x00ec, B:32:0x00f5, B:34:0x0101, B:37:0x010b, B:40:0x012b, B:42:0x0133, B:43:0x0140, B:45:0x0166, B:46:0x016d, B:48:0x0173, B:49:0x0177, B:51:0x017d, B:54:0x0189, B:57:0x01b8, B:63:0x01d4, B:68:0x01ed, B:69:0x0206, B:71:0x0207, B:73:0x020f, B:75:0x0215, B:78:0x0221, B:80:0x0225, B:85:0x0235, B:87:0x023d, B:89:0x0247, B:92:0x0113, B:96:0x024b, B:100:0x024f, B:101:0x025b), top: B:3:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0113 A[Catch: Exception -> 0x004e, NullPointerException -> 0x0051, IOException -> 0x0054, UnknownHostException -> 0x0057, HttpHostConnectException -> 0x005a, NoHttpResponseException -> 0x005d, SocketTimeoutException -> 0x0060, ConnectTimeoutException -> 0x0063, ConnectionPoolTimeoutException -> 0x0066, SSLException -> 0x0069, SSLPeerUnverifiedException -> 0x006c, SSLHandshakeException -> 0x006f, URISyntaxException -> 0x0072, HttpException -> 0x0075, TryCatch #3 {HttpException -> 0x0075, NullPointerException -> 0x0051, SocketTimeoutException -> 0x0060, URISyntaxException -> 0x0072, UnknownHostException -> 0x0057, SSLHandshakeException -> 0x006f, SSLPeerUnverifiedException -> 0x006c, SSLException -> 0x0069, NoHttpResponseException -> 0x005d, ConnectionPoolTimeoutException -> 0x0066, ConnectTimeoutException -> 0x0063, HttpHostConnectException -> 0x005a, IOException -> 0x0054, Exception -> 0x004e, blocks: (B:4:0x0006, B:6:0x0014, B:8:0x0018, B:10:0x001c, B:12:0x0022, B:15:0x0028, B:17:0x0030, B:19:0x0036, B:20:0x003a, B:22:0x0040, B:24:0x0078, B:26:0x00dc, B:28:0x00e2, B:30:0x00ec, B:32:0x00f5, B:34:0x0101, B:37:0x010b, B:40:0x012b, B:42:0x0133, B:43:0x0140, B:45:0x0166, B:46:0x016d, B:48:0x0173, B:49:0x0177, B:51:0x017d, B:54:0x0189, B:57:0x01b8, B:63:0x01d4, B:68:0x01ed, B:69:0x0206, B:71:0x0207, B:73:0x020f, B:75:0x0215, B:78:0x0221, B:80:0x0225, B:85:0x0235, B:87:0x023d, B:89:0x0247, B:92:0x0113, B:96:0x024b, B:100:0x024f, B:101:0x025b), top: B:3:0x0006 }] */
    @Override // java.util.concurrent.Callable
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.alipay.android.phone.mrpc.core.u call() {
        /*
            Method dump skipped, instructions count: 1008
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.android.phone.mrpc.core.q.call():com.alipay.android.phone.mrpc.core.u");
    }

    private void e() {
        HttpUriRequest httpUriRequest = this.f;
        if (httpUriRequest != null) {
            httpUriRequest.abort();
        }
    }

    private String f() {
        if (!TextUtils.isEmpty(this.q)) {
            return this.q;
        }
        String b = this.c.b("operationType");
        this.q = b;
        return b;
    }

    private int g() {
        URL h = h();
        return h.getPort() == -1 ? h.getDefaultPort() : h.getPort();
    }

    private URL h() {
        URL url = this.l;
        if (url != null) {
            return url;
        }
        URL url2 = new URL(this.c.a());
        this.l = url2;
        return url2;
    }

    private CookieManager i() {
        CookieManager cookieManager = this.i;
        if (cookieManager != null) {
            return cookieManager;
        }
        CookieManager cookieManager2 = CookieManager.getInstance();
        this.i = cookieManager2;
        return cookieManager2;
    }

    private static HttpUrlHeader a(HttpResponse httpResponse) {
        HttpUrlHeader httpUrlHeader = new HttpUrlHeader();
        for (Header header : httpResponse.getAllHeaders()) {
            httpUrlHeader.setHead(header.getName(), header.getValue());
        }
        return httpUrlHeader;
    }

    private URI b() {
        String a2 = this.c.a();
        String str = this.d;
        if (str != null) {
            a2 = str;
        }
        if (a2 != null) {
            return new URI(a2);
        }
        throw new RuntimeException("url should not be null");
    }

    public final o a() {
        return this.c;
    }

    private u a(HttpResponse httpResponse, int i, String str) {
        String str2;
        Thread.currentThread().getId();
        HttpEntity entity = httpResponse.getEntity();
        ByteArrayOutputStream byteArrayOutputStream = null;
        String str3 = null;
        if (entity == null || httpResponse.getStatusLine().getStatusCode() != 200) {
            if (entity != null) {
                return null;
            }
            httpResponse.getStatusLine().getStatusCode();
            return null;
        }
        Thread.currentThread().getId();
        try {
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            try {
                long currentTimeMillis = System.currentTimeMillis();
                a(entity, byteArrayOutputStream2);
                byte[] byteArray = byteArrayOutputStream2.toByteArray();
                this.o = false;
                this.f2322a.c(System.currentTimeMillis() - currentTimeMillis);
                this.f2322a.a(byteArray.length);
                p pVar = new p(a(httpResponse), i, str, byteArray);
                long b = b(httpResponse);
                Header contentType = httpResponse.getEntity().getContentType();
                if (contentType != null) {
                    HashMap<String, String> a2 = a(contentType.getValue());
                    String str4 = a2.get("charset");
                    str3 = a2.get("Content-Type");
                    str2 = str4;
                } else {
                    str2 = null;
                }
                pVar.b(str3);
                pVar.a(str2);
                pVar.a(System.currentTimeMillis());
                pVar.b(b);
                try {
                    byteArrayOutputStream2.close();
                    return pVar;
                } catch (IOException e2) {
                    throw new RuntimeException("ArrayOutputStream close error!", e2.getCause());
                }
            } catch (Throwable th) {
                th = th;
                byteArrayOutputStream = byteArrayOutputStream2;
                if (byteArrayOutputStream != null) {
                    try {
                        byteArrayOutputStream.close();
                    } catch (IOException e3) {
                        throw new RuntimeException("ArrayOutputStream close error!", e3.getCause());
                    }
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private static HashMap<String, String> a(String str) {
        HashMap<String, String> hashMap = new HashMap<>();
        for (String str2 : str.split(";")) {
            String[] split = str2.indexOf(61) == -1 ? new String[]{"Content-Type", str2} : str2.split(ContainerUtils.KEY_VALUE_DELIMITER);
            hashMap.put(split[0], split[1]);
        }
        return hashMap;
    }

    private void a(HttpEntity httpEntity, OutputStream outputStream) {
        InputStream a2 = b.a(httpEntity);
        httpEntity.getContentLength();
        try {
            try {
                byte[] bArr = new byte[2048];
                while (true) {
                    int read = a2.read(bArr);
                    if (read == -1 || this.c.h()) {
                        break;
                    }
                    outputStream.write(bArr, 0, read);
                    this.c.f();
                }
                outputStream.flush();
                r.a(a2);
            } catch (Exception e2) {
                e2.getCause();
                throw new IOException("HttpWorker Request Error!" + e2.getLocalizedMessage());
            }
        } catch (Throwable th) {
            r.a(a2);
            throw th;
        }
    }
}
