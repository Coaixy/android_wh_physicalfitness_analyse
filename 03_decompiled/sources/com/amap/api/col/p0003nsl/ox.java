package com.amap.api.col.p0003nsl;

import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import com.amap.api.col.p0003nsl.mg;
import com.amap.api.col.p0003nsl.ot;
import com.amap.api.col.p0003nsl.pa;
import com.amap.api.maps.AMapException;
import com.amap.apis.utils.core.api.AMapUtilCoreApi;
import com.amap.apis.utils.core.api.NetProxy;
import com.huawei.hms.framework.common.ContainerUtils;
import com.igexin.push.g.q;
import com.umeng.analytics.pro.q;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.ref.SoftReference;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.Proxy;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.URLEncoder;
import java.net.UnknownHostException;
import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.Vector;
import java.util.concurrent.atomic.AtomicInteger;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLKeyException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLProtocolException;
import javax.net.ssl.SSLSession;
import org.apache.http.conn.ConnectTimeoutException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class ox {
    private static SoftReference<SSLContext> k;
    private static SoftReference<oy> t;

    /* renamed from: a, reason: collision with root package name */
    private boolean f3069a;
    private SSLContext b;
    private Proxy c;
    private String g;
    private ot.a h;
    private d i;
    private boolean l;
    private String m;
    private String n;
    private volatile boolean d = false;
    private long e = -1;
    private long f = 0;
    private String j = "";
    private boolean o = false;
    private boolean p = false;
    private String q = "";
    private String r = "";
    private String s = "";
    private f u = new f();

    public static class a implements Cloneable, Comparable {

        /* renamed from: a, reason: collision with root package name */
        public int f3070a;
        public String b;
        public String c;
        public String d;
        public String e;
        public int f;
        public int g;
        public int h;
        public long i;
        public volatile AtomicInteger j = new AtomicInteger(1);

        public a(c cVar) {
            this.b = cVar.c;
            this.c = cVar.e;
            this.e = cVar.d;
            this.f = cVar.m;
            this.g = cVar.n;
            this.h = cVar.b.a();
            this.d = cVar.f3072a;
            this.i = cVar.f;
            if (this.f == 10) {
                this.f3070a = 0;
            }
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final a clone() {
            try {
                return (a) super.clone();
            } catch (CloneNotSupportedException unused) {
                return null;
            }
        }

        public final String b() {
            String str;
            String str2;
            String str3;
            String str4;
            try {
                String str5 = this.f + "#";
                if (TextUtils.isEmpty(this.e)) {
                    str = str5 + "-#";
                } else {
                    str = str5 + this.e + "#";
                }
                String str6 = (str + this.h + "#") + this.j + "#";
                if (TextUtils.isEmpty(this.b)) {
                    str2 = str6 + "-#";
                } else {
                    str2 = str6 + this.b + "#";
                }
                if (this.f == 1) {
                    str3 = str2 + this.d + "#";
                } else {
                    str3 = str2 + "-#";
                }
                if (this.f == 1) {
                    str4 = str3 + this.i + "#";
                } else {
                    str4 = str3 + "-#";
                }
                String b = mk.b(op.a(((str4 + this.c + "#") + this.g).getBytes(), "YXBtX25ldHdvcmtf".getBytes()));
                ox.b();
                return b;
            } catch (Exception unused) {
                return null;
            }
        }

        @Override // java.lang.Comparable
        public final int compareTo(Object obj) {
            return this.f3070a - ((a) obj).f3070a;
        }
    }

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        public HttpURLConnection f3071a;
        public int b = this.b;
        public int b = this.b;

        public b(HttpURLConnection httpURLConnection) {
            this.f3071a = httpURLConnection;
        }
    }

    public static class c implements Cloneable {

        /* renamed from: a, reason: collision with root package name */
        public String f3072a = "";
        public pa.b b = pa.b.FIRST_NONDEGRADE;
        public String c = "";
        public String d = "";
        public String e = "";
        public long f = 0;
        public long g = 0;
        public long h = 0;
        public long i = 0;
        public long j = 0;
        public String k = "-";
        public String l = "-";
        public int m = 0;
        public int n = 0;

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final c clone() {
            try {
                return (c) super.clone();
            } catch (CloneNotSupportedException unused) {
                return null;
            }
        }

        public final String b() {
            String str;
            String str2;
            if (TextUtils.isEmpty(this.c)) {
                str = "-#";
            } else {
                str = this.c + "#";
            }
            if (TextUtils.isEmpty(this.d)) {
                str2 = str + "-#";
            } else {
                str2 = str + this.d + "#";
            }
            String b = mk.b(op.a(((((str2 + this.b.a() + "#") + this.h + "#") + this.j + "#") + this.f).getBytes(), "YXBtX25ldHdvcmtf".getBytes()));
            ox.b();
            return b;
        }

        public final String toString() {
            return "RequestInfo{csid='" + this.f3072a + "', degradeType=" + this.b + ", serverIp='" + this.c + "', path='" + this.d + "', hostname='" + this.e + "', totalTime=" + this.f + ", DNSTime=" + this.g + ", connectionTime=" + this.h + ", writeTime=" + this.i + ", readTime=" + this.j + ", serverTime='" + this.k + "', datasize='" + this.l + "', errorcode=" + this.m + ", errorcodeSub=" + this.n + '}';
        }
    }

    public static class e implements HostnameVerifier {

        /* renamed from: a, reason: collision with root package name */
        private String f3074a;
        private String b;

        private e() {
        }

        public final void a(String str) {
            String[] split;
            if (TextUtils.isEmpty(this.f3074a) || !str.contains(":") || (split = str.split(":")) == null || split.length <= 0) {
                this.f3074a = str;
            } else {
                this.f3074a = split[0];
            }
        }

        public final void b(String str) {
            this.b = str;
        }

        @Override // javax.net.ssl.HostnameVerifier
        public final boolean verify(String str, SSLSession sSLSession) {
            HostnameVerifier defaultHostnameVerifier = HttpsURLConnection.getDefaultHostnameVerifier();
            return !TextUtils.isEmpty(this.f3074a) ? this.f3074a.equals(str) : !TextUtils.isEmpty(this.b) ? defaultHostnameVerifier.verify(this.b, sSLSession) : defaultHostnameVerifier.verify(str, sSLSession);
        }

        public /* synthetic */ e(byte b) {
            this();
        }

        public final String a() {
            return this.b;
        }
    }

    public class f {

        /* renamed from: a, reason: collision with root package name */
        long f3075a = 0;
        long b = 0;
        c c = new c();
        a d;
        c e;
        String f;
        URL g;

        public f() {
        }

        public final void a(pa paVar, URL url) {
            this.g = url;
            this.c.d = url.getPath();
            this.c.e = url.getHost();
            if (!TextUtils.isEmpty(ox.this.n) && paVar.getDegradeType().b()) {
                c cVar = this.c;
                cVar.c = cVar.e.replace("[", "").replace("]", "");
                this.c.e = ox.this.n;
            }
            if (paVar.getDegradeType().b()) {
                paVar.setNon_degrade_final_Host(this.c.e);
            }
            if (paVar.getDegradeType().d()) {
                this.f = paVar.getNon_degrade_final_Host();
            }
        }

        public final void b() {
            this.c.i = SystemClock.elapsedRealtime() - this.b;
        }

        public final void c() {
            this.c.j = SystemClock.elapsedRealtime() - this.b;
        }

        public final void d() {
            c clone = this.c.clone();
            if (this.c.f > mg.e) {
                clone.m = 1;
            }
            mg.a(clone);
        }

        public final void b(int i) {
            this.c.n = i;
        }

        public final void a() {
            this.c.h = SystemClock.elapsedRealtime() - this.b;
        }

        public final void a(pb pbVar) {
            c clone;
            try {
                this.c.f = SystemClock.elapsedRealtime() - this.f3075a;
                if (pbVar != null) {
                    pbVar.f = this.c.b.c();
                }
                if (this.c.b.b()) {
                    c cVar = this.c;
                    if (cVar.f > 10000) {
                        mg.a(false, cVar.e);
                    }
                }
                if (this.c.b.d()) {
                    mg.a(false, this.f);
                }
                boolean b = ox.this.b(this.c.e);
                if (b) {
                    mg.c(this.c);
                    mg.a(true, this.d);
                    c cVar2 = this.c;
                    if (cVar2.f > mg.e && (clone = cVar2.clone()) != null) {
                        clone.m = 1;
                        mg.b(clone);
                        clone.toString();
                        ox.b();
                    }
                }
                mg.a(this.g.toString(), this.c.b.c(), false, b);
                this.c.toString();
                ox.b();
            } catch (Throwable unused) {
            }
        }

        public final void a(int i) {
            "----errorcode-----".concat(String.valueOf(i));
            ox.b();
            try {
                this.c.f = SystemClock.elapsedRealtime() - this.f3075a;
                c cVar = this.c;
                cVar.m = i;
                if (cVar.b.e()) {
                    mg.a(false, this.c.e);
                }
                boolean b = ox.this.b(this.c.e);
                if (b) {
                    if (ox.this.p && !TextUtils.isEmpty(ox.this.n) && this.c.b.b()) {
                        mg.d();
                    }
                    if (this.c.b.c()) {
                        mg.a(this.c.b.c(), this.c.e);
                    }
                    mg.c(this.e);
                    mg.a(false, this.d);
                    mg.b(this.c);
                }
                mg.a(this.g.toString(), this.c.b.c(), true, b);
                this.c.toString();
                ox.b();
            } catch (Throwable unused) {
            }
        }

        public final void a(long j) {
            this.c.l = new DecimalFormat("0.00").format(j / 1024.0f);
        }
    }

    public ox() {
        mg.e();
        try {
            this.g = UUID.randomUUID().toString().replaceAll("-", "").toLowerCase();
        } catch (Throwable th) {
            ns.a(th, "ht", "ic");
        }
    }

    public static void b() {
    }

    private void d(pa paVar) throws me {
        this.i = new d((byte) 0);
        this.p = paVar.isIPV6Request();
        this.c = paVar.getProxy();
        this.h = paVar.getUrlConnectionImpl();
        this.l = paVar.isBinary();
        this.j = paVar.parseSdkNameFromRequest();
        this.f3069a = ml.a().b(paVar.isHttps());
        String b2 = paVar.getDegradeType().b() ? paVar.b() : paVar.a();
        this.m = b2;
        String a2 = a(b2);
        this.m = a2;
        String a3 = ow.a(a2, this.j);
        this.m = a3;
        "restrictionURLTest: ".concat(String.valueOf(a3));
        if (pd.a().a(a3)) {
            "restriction hit: ".concat(String.valueOf(a3));
            throw new me("限制访问的接口");
        }
        this.n = paVar.getIPDNSName();
        if ("loc".equals(this.j)) {
            String a4 = paVar.a();
            String b3 = paVar.b();
            if (!TextUtils.isEmpty(a4)) {
                try {
                    this.r = new URL(a4).getHost();
                } catch (Exception unused) {
                }
            }
            if (TextUtils.isEmpty(b3)) {
                return;
            }
            try {
                if (TextUtils.isEmpty(this.n)) {
                    this.q = new URL(b3).getHost();
                } else {
                    this.q = this.n;
                }
            } catch (Exception unused2) {
            }
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:10|11|(8:13|(1:15)|(9:19|20|21|22|23|24|25|(1:27)|28)|44|45|46|47|48)|52|(1:(1:55)(1:56))|57|(1:59)|(10:17|19|20|21|22|23|24|25|(0)|28)|44|45|46|47|48) */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00d4, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00d5, code lost:
    
        com.amap.api.col.p0003nsl.ns.a(r0, "ht", "mPt");
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00a3 A[Catch: all -> 0x0040, me -> 0x0044, IOException -> 0x0048, SocketTimeoutException -> 0x004c, SocketException -> 0x0050, UnknownHostException -> 0x0054, MalformedURLException -> 0x0058, ConnectTimeoutException -> 0x005c, ConnectException -> 0x0060, SSLException -> 0x0064, InterruptedIOException -> 0x00de, TryCatch #10 {me -> 0x0044, InterruptedIOException -> 0x00de, ConnectException -> 0x0060, MalformedURLException -> 0x0058, SocketException -> 0x0050, SocketTimeoutException -> 0x004c, UnknownHostException -> 0x0054, SSLException -> 0x0064, ConnectTimeoutException -> 0x005c, IOException -> 0x0048, all -> 0x0040, blocks: (B:11:0x0026, B:13:0x003c, B:17:0x0087, B:25:0x009e, B:27:0x00a3, B:28:0x00a6, B:33:0x00b5, B:35:0x00ba, B:36:0x00bd, B:37:0x00c2, B:44:0x00c3, B:52:0x0068, B:55:0x0072, B:57:0x0077, B:59:0x0081), top: B:10:0x0026 }] */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r7v13, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.amap.api.col.p0003nsl.pb c(com.amap.api.col.p0003nsl.pa r15) throws com.amap.api.col.p0003nsl.me {
        /*
            Method dump skipped, instructions count: 501
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.col.p0003nsl.ox.c(com.amap.api.col.3nsl.pa):com.amap.api.col.3nsl.pb");
    }

    public static class d {

        /* renamed from: a, reason: collision with root package name */
        private Vector<e> f3073a;
        private volatile e b;

        private d() {
            this.f3073a = new Vector<>();
            this.b = new e((byte) 0);
        }

        public final e a(String str) {
            if (TextUtils.isEmpty(str)) {
                return this.b;
            }
            byte b = 0;
            for (int i = 0; i < this.f3073a.size(); i++) {
                e eVar = this.f3073a.get(i);
                if (eVar != null && eVar.a().equals(str)) {
                    return eVar;
                }
            }
            e eVar2 = new e(b);
            eVar2.b(str);
            this.f3073a.add(eVar2);
            return eVar2;
        }

        public /* synthetic */ d(byte b) {
            this();
        }
    }

    private static String a(String str) {
        URL url;
        int i;
        NetProxy netProxy = AMapUtilCoreApi.getNetProxy();
        if (netProxy == null) {
            return str;
        }
        URL url2 = null;
        try {
            url = new URL(str);
        } catch (Exception e2) {
            e2.printStackTrace();
            url = null;
        }
        if (url == null) {
            return str;
        }
        String onHostProxy = netProxy.onHostProxy(url.getHost(), url.getPath());
        if (TextUtils.isEmpty(onHostProxy)) {
            return str;
        }
        String[] split = onHostProxy.split(":");
        int i2 = 0;
        if (split.length == 2) {
            try {
                i = Integer.parseInt(split[1]);
            } catch (Exception e3) {
                e3.printStackTrace();
                i = 0;
            }
            i2 = i;
            onHostProxy = split[0];
        }
        try {
            String protocol = url.getProtocol();
            if (i2 == 0) {
                i2 = url.getPort();
            }
            url2 = new URL(protocol, onHostProxy, i2, url.getFile().toString());
        } catch (Exception e4) {
            e4.printStackTrace();
        }
        return url2 == null ? str : url2.toString();
    }

    public final void b(long j) {
        this.e = j;
    }

    public final pb b(pa paVar) throws me {
        HttpURLConnection httpURLConnection = null;
        try {
            try {
                try {
                    try {
                        try {
                            try {
                                try {
                                    d(paVar);
                                    String a2 = a(this.m, paVar.getParams());
                                    this.m = a2;
                                    pb b2 = ow.b(a2, this.j);
                                    if (b2 != null) {
                                        this.u.d();
                                        return b2;
                                    }
                                    b a3 = a(paVar, false, true);
                                    httpURLConnection = a3.f3071a;
                                    this.u.b = SystemClock.elapsedRealtime();
                                    httpURLConnection.connect();
                                    this.u.a();
                                    pb a4 = a(a3, paVar.isIgnoreGZip());
                                    this.u.a(a4);
                                    try {
                                        httpURLConnection.disconnect();
                                    } catch (Throwable th) {
                                        ns.a(th, "ht", "mgr");
                                    }
                                    this.u.d();
                                    return a4;
                                } catch (Throwable th2) {
                                    th2.printStackTrace();
                                    this.u.a(9);
                                    throw new me(AMapException.ERROR_UNKNOWN);
                                }
                            } catch (SSLException e2) {
                                e2.printStackTrace();
                                this.u.b(a(e2));
                                this.u.a(4);
                                throw new me("IO 操作异常 - IOException");
                            } catch (IOException unused) {
                                this.u.a(7);
                                throw new me("IO 操作异常 - IOException");
                            }
                        } catch (SocketTimeoutException e3) {
                            this.u.b(a(e3));
                            this.u.a(2);
                            throw new me("socket 连接超时 - SocketTimeoutException");
                        } catch (ConnectTimeoutException e4) {
                            e4.printStackTrace();
                            this.u.b(a(e4));
                            this.u.a(2);
                            throw new me("IO 操作异常 - IOException");
                        }
                    } catch (me e5) {
                        if (!e5.i() && e5.g() != 10) {
                            this.u.a(e5.f());
                        }
                        throw e5;
                    } catch (InterruptedIOException unused2) {
                        this.u.b(7101);
                        this.u.a(7);
                        throw new me(AMapException.ERROR_UNKNOWN);
                    }
                } catch (ConnectException e6) {
                    this.u.b(a(e6));
                    this.u.a(6);
                    throw new me(AMapException.ERROR_CONNECTION);
                } catch (SocketException e7) {
                    this.u.b(a(e7));
                    this.u.a(6);
                    throw new me(AMapException.ERROR_SOCKET);
                }
            } catch (MalformedURLException unused3) {
                this.u.a(8);
                throw new me("url异常 - MalformedURLException");
            } catch (UnknownHostException unused4) {
                this.u.a(9);
                throw new me("未知主机 - UnKnowHostException");
            }
        } catch (Throwable th3) {
            if (httpURLConnection != null) {
                try {
                    httpURLConnection.disconnect();
                } catch (Throwable th4) {
                    ns.a(th4, "ht", "mgr");
                }
            }
            this.u.d();
            throw th3;
        }
    }

    public final void a() {
        this.d = true;
    }

    public final void a(long j) {
        this.f = j;
    }

    private static String a(String str, Map<String, String> map) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        HashMap<String, String> hashMap = ot.e;
        if (hashMap != null) {
            if (map != null) {
                map.putAll(hashMap);
            } else {
                map = hashMap;
            }
        }
        if (map == null || map.size() <= 0) {
            return str;
        }
        int indexOf = str.indexOf("?");
        if (indexOf >= 0) {
            HashMap hashMap2 = new HashMap();
            String substring = str.substring(indexOf);
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                if (value == null) {
                    value = "";
                }
                if (!substring.matches(".*[\\?\\&]" + URLEncoder.encode(key) + "=.*")) {
                    hashMap2.put(key, value);
                }
            }
            map = hashMap2;
        }
        if (map.size() == 0) {
            return str;
        }
        String a2 = a(map);
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(str);
        if (indexOf >= 0) {
            if (!str.endsWith("?") && !str.endsWith("&")) {
                stringBuffer.append("&");
            }
        } else {
            stringBuffer.append("?");
        }
        if (a2 != null) {
            stringBuffer.append(a2);
        }
        return stringBuffer.toString();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(19:6|7|8|(3:494|495|(15:497|11|13|14|(4:444|445|447|448)(1:16)|17|18|19|(1:21)(1:421)|22|(1:24)|25|(4:27|28|29|(2:31|32))(13:309|310|311|312|(6:319|320|(4:322|323|324|(1:326)(1:333))(1:392)|(2:328|329)(2:331|332)|330|313)|394|334|(1:336)(1:358)|337|(2:350|351)|339|340|(2:342|343))|37|38))|10|11|13|14|(0)(0)|17|18|19|(0)(0)|22|(0)|25|(0)(0)|37|38) */
    /* JADX WARN: Code restructure failed: missing block: B:422:0x02b6, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:423:0x02b7, code lost:
    
        r5 = r0;
        r8 = null;
        r7 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:424:0x02d4, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:425:0x02d5, code lost:
    
        r5 = r0;
        r8 = null;
        r7 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:426:0x02ca, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:427:0x02cb, code lost:
    
        r5 = r0;
        r8 = null;
        r7 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:428:0x0310, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:429:0x0311, code lost:
    
        r5 = r0;
        r8 = null;
        r7 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:430:0x02f2, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:431:0x02f3, code lost:
    
        r5 = r0;
        r8 = null;
        r7 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:432:0x02de, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:433:0x02df, code lost:
    
        r5 = r0;
        r8 = null;
        r7 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:434:0x02e8, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:435:0x02e9, code lost:
    
        r5 = r0;
        r8 = null;
        r7 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:436:0x0306, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:437:0x0307, code lost:
    
        r5 = r0;
        r8 = null;
        r7 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:438:0x02fc, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:439:0x02fd, code lost:
    
        r5 = r0;
        r8 = null;
        r7 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:440:0x02c0, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:441:0x02c1, code lost:
    
        r5 = r0;
        r8 = null;
        r7 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:442:0x02ac, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:443:0x02ad, code lost:
    
        r5 = r0;
        r8 = null;
        r7 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:472:0x0320, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:473:0x0321, code lost:
    
        r7 = null;
        r5 = r0;
        r8 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:474:0x032c, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:475:0x032d, code lost:
    
        r7 = null;
        r5 = r0;
        r8 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:476:0x0356, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:477:0x0357, code lost:
    
        r7 = null;
        r5 = r0;
        r8 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:478:0x0344, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:479:0x0345, code lost:
    
        r7 = null;
        r5 = r0;
        r8 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:480:0x0338, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:481:0x0339, code lost:
    
        r7 = null;
        r5 = r0;
        r8 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:482:0x0332, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:483:0x0333, code lost:
    
        r7 = null;
        r5 = r0;
        r8 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:484:0x033e, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:485:0x033f, code lost:
    
        r7 = null;
        r5 = r0;
        r8 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:486:0x0350, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:487:0x0351, code lost:
    
        r7 = null;
        r5 = r0;
        r8 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:488:0x034a, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:489:0x034b, code lost:
    
        r7 = null;
        r5 = r0;
        r8 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:490:0x0326, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:491:0x0327, code lost:
    
        r7 = null;
        r5 = r0;
        r8 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:492:0x031a, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:493:0x031b, code lost:
    
        r7 = null;
        r5 = r0;
        r8 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x046f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0464 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0453 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x05f3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x05e8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:134:0x05d7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0542 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0537 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0526 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x04e1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:177:0x04d6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:182:0x04c5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0511 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0506 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:206:0x04f5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x05ba A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:225:0x05af A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:230:0x059e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:244:0x057e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0573 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0562 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:268:0x0438 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:273:0x042d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:278:0x041c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0148 A[Catch: all -> 0x00cc, me -> 0x00d1, IOException -> 0x00d6, InterruptedIOException -> 0x00db, SocketTimeoutException -> 0x00e0, SocketException -> 0x00e5, UnknownHostException -> 0x00ea, MalformedURLException -> 0x00ef, ConnectTimeoutException -> 0x00f4, SSLException -> 0x00f9, ConnectException -> 0x00fe, TRY_ENTER, TRY_LEAVE, TryCatch #53 {me -> 0x00d1, SocketTimeoutException -> 0x00e0, InterruptedIOException -> 0x00db, ConnectException -> 0x00fe, MalformedURLException -> 0x00ef, SocketException -> 0x00e5, UnknownHostException -> 0x00ea, SSLException -> 0x00f9, ConnectTimeoutException -> 0x00f4, IOException -> 0x00d6, all -> 0x00cc, blocks: (B:448:0x00bc, B:27:0x0148), top: B:447:0x00bc }] */
    /* JADX WARN: Removed duplicated region for block: B:292:0x03d1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:297:0x03c6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:302:0x03b5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:309:0x0193 A[Catch: all -> 0x02ac, me -> 0x02b6, IOException -> 0x02c0, InterruptedIOException -> 0x02ca, SocketTimeoutException -> 0x02d4, SocketException -> 0x02de, UnknownHostException -> 0x02e8, MalformedURLException -> 0x02f2, ConnectTimeoutException -> 0x02fc, SSLException -> 0x0306, ConnectException -> 0x0310, TRY_ENTER, TRY_LEAVE, TryCatch #57 {me -> 0x02b6, SocketTimeoutException -> 0x02d4, InterruptedIOException -> 0x02ca, ConnectException -> 0x0310, MalformedURLException -> 0x02f2, SocketException -> 0x02de, UnknownHostException -> 0x02e8, SSLException -> 0x0306, ConnectTimeoutException -> 0x02fc, IOException -> 0x02c0, all -> 0x02ac, blocks: (B:18:0x0130, B:309:0x0193), top: B:17:0x0130 }] */
    /* JADX WARN: Removed duplicated region for block: B:421:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:444:0x00ab A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0408 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x03fd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x03ec A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x04a8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x049d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x048c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(com.amap.api.col.p0003nsl.pa r19, com.amap.api.col.3nsl.ov.a r20) {
        /*
            Method dump skipped, instructions count: 1577
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.col.p0003nsl.ox.a(com.amap.api.col.3nsl.pa, com.amap.api.col.3nsl.ov$a):void");
    }

    private static String b(Map<String, List<String>> map) {
        try {
            List<String> list = map.get(q.e);
            if (list == null || list.size() <= 0) {
                return "";
            }
            String str = list.get(0);
            if (TextUtils.isEmpty(str)) {
                return "";
            }
            if (!str.contains("#")) {
                return str;
            }
            String[] split = str.split("#");
            return split.length > 1 ? split[0] : "";
        } catch (Throwable unused) {
            return "";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean b(String str) {
        if (this.l) {
            return true;
        }
        return (!TextUtils.isEmpty(this.n) && (this.n.contains("rest") || this.n.contains("apilocate"))) || c(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0022 A[Catch: all -> 0x000c, TryCatch #0 {all -> 0x000c, blocks: (B:3:0x0001, B:5:0x0005, B:8:0x001e, B:10:0x0022, B:12:0x002e, B:18:0x000e), top: B:2:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x002e A[Catch: all -> 0x000c, TRY_LEAVE, TryCatch #0 {all -> 0x000c, blocks: (B:3:0x0001, B:5:0x0005, B:8:0x001e, B:10:0x0022, B:12:0x002e, B:18:0x000e), top: B:2:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private com.amap.api.col.p0003nsl.oy c() {
        /*
            r5 = this;
            r0 = 0
            java.lang.ref.SoftReference<com.amap.api.col.3nsl.oy> r1 = com.amap.api.col.p0003nsl.ox.t     // Catch: java.lang.Throwable -> Lc
            if (r1 == 0) goto Le
            java.lang.Object r1 = r1.get()     // Catch: java.lang.Throwable -> Lc
            if (r1 != 0) goto L1e
            goto Le
        Lc:
            r1 = move-exception
            goto L38
        Le:
            java.lang.ref.SoftReference r1 = new java.lang.ref.SoftReference     // Catch: java.lang.Throwable -> Lc
            com.amap.api.col.3nsl.oy r2 = new com.amap.api.col.3nsl.oy     // Catch: java.lang.Throwable -> Lc
            android.content.Context r3 = com.amap.api.col.p0003nsl.mg.c     // Catch: java.lang.Throwable -> Lc
            javax.net.ssl.SSLContext r4 = r5.b     // Catch: java.lang.Throwable -> Lc
            r2.<init>(r3, r4)     // Catch: java.lang.Throwable -> Lc
            r1.<init>(r2)     // Catch: java.lang.Throwable -> Lc
            com.amap.api.col.p0003nsl.ox.t = r1     // Catch: java.lang.Throwable -> Lc
        L1e:
            java.lang.ref.SoftReference<javax.net.ssl.SSLContext> r1 = com.amap.api.col.p0003nsl.ox.k     // Catch: java.lang.Throwable -> Lc
            if (r1 == 0) goto L2b
            java.lang.ref.SoftReference<com.amap.api.col.3nsl.oy> r1 = com.amap.api.col.p0003nsl.ox.t     // Catch: java.lang.Throwable -> Lc
            java.lang.Object r1 = r1.get()     // Catch: java.lang.Throwable -> Lc
            com.amap.api.col.3nsl.oy r1 = (com.amap.api.col.p0003nsl.oy) r1     // Catch: java.lang.Throwable -> Lc
            goto L2c
        L2b:
            r1 = r0
        L2c:
            if (r1 != 0) goto L37
            com.amap.api.col.3nsl.oy r1 = new com.amap.api.col.3nsl.oy     // Catch: java.lang.Throwable -> Lc
            android.content.Context r2 = com.amap.api.col.p0003nsl.mg.c     // Catch: java.lang.Throwable -> Lc
            javax.net.ssl.SSLContext r3 = r5.b     // Catch: java.lang.Throwable -> Lc
            r1.<init>(r2, r3)     // Catch: java.lang.Throwable -> Lc
        L37:
            return r1
        L38:
            java.lang.String r2 = "ht"
            java.lang.String r3 = "gsf"
            com.amap.api.col.p0003nsl.nv.c(r1, r2, r3)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.col.p0003nsl.ox.c():com.amap.api.col.3nsl.oy");
    }

    private static boolean c(String str) {
        return str.contains("rest") || str.contains("apilocate");
    }

    public final Map<String, String> a(pa paVar) throws me {
        int i;
        HttpURLConnection httpURLConnection;
        String headerFieldKey;
        HttpURLConnection httpURLConnection2 = null;
        try {
            try {
                d(paVar);
                this.m = a(this.m, paVar.getParams());
                httpURLConnection = a(paVar, false, false).f3071a;
            } finally {
                if (0 != 0) {
                    try {
                        httpURLConnection2.disconnect();
                    } catch (Throwable th) {
                        ns.a(th, "hth", "mgr");
                    }
                }
                this.u.d();
            }
        } catch (me e2) {
            e = e2;
        } catch (SocketTimeoutException e3) {
            e = e3;
        } catch (InterruptedIOException unused) {
        } catch (ConnectException e4) {
            e = e4;
        } catch (MalformedURLException unused2) {
        } catch (SocketException e5) {
            e = e5;
        } catch (UnknownHostException unused3) {
        } catch (SSLException e6) {
            e = e6;
        } catch (ConnectTimeoutException e7) {
            e = e7;
        } catch (IOException unused4) {
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            this.u.b = SystemClock.elapsedRealtime();
            httpURLConnection.connect();
            this.u.a();
            int responseCode = httpURLConnection.getResponseCode();
            if (responseCode < 400) {
                HashMap hashMap = new HashMap();
                for (i = 0; i < 50 && (headerFieldKey = httpURLConnection.getHeaderFieldKey(i)) != null; i++) {
                    hashMap.put(headerFieldKey.toLowerCase(), httpURLConnection.getHeaderField(headerFieldKey));
                }
                this.u.a((pb) null);
                try {
                    httpURLConnection.disconnect();
                } catch (Throwable th3) {
                    ns.a(th3, "hth", "mgr");
                }
                this.u.d();
                return hashMap;
            }
            this.u.b(responseCode);
            this.u.a(10);
            me meVar = new me("http读取header失败");
            meVar.a(responseCode);
            throw meVar;
        } catch (me e8) {
            e = e8;
            this.u.a(e.g());
            throw e;
        } catch (InterruptedIOException unused5) {
            this.u.b(7101);
            this.u.a(7);
            throw new me(AMapException.ERROR_UNKNOWN);
        } catch (ConnectException e9) {
            e = e9;
            this.u.b(a(e));
            this.u.a(6);
            throw new me(AMapException.ERROR_CONNECTION);
        } catch (MalformedURLException unused6) {
            this.u.a(8);
            throw new me("url异常 - MalformedURLException");
        } catch (SocketException e10) {
            e = e10;
            this.u.b(a(e));
            this.u.a(6);
            throw new me(AMapException.ERROR_SOCKET);
        } catch (SocketTimeoutException e11) {
            e = e11;
            this.u.b(a(e));
            this.u.a(2);
            throw new me("socket 连接超时 - SocketTimeoutException");
        } catch (UnknownHostException unused7) {
            this.u.a(9);
            throw new me("未知主机 - UnKnowHostException");
        } catch (SSLException e12) {
            e = e12;
            e.printStackTrace();
            this.u.b(a(e));
            this.u.a(4);
            throw new me("IO 操作异常 - IOException");
        } catch (ConnectTimeoutException e13) {
            e = e13;
            e.printStackTrace();
            this.u.b(a(e));
            this.u.a(2);
            throw new me("IO 操作异常 - IOException");
        } catch (IOException unused8) {
            this.u.a(7);
            throw new me("IO 操作异常 - IOException");
        } catch (Throwable th4) {
            th = th4;
            this.u.a(9);
            th.printStackTrace();
            throw new me(AMapException.ERROR_UNKNOWN);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01e2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:118:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0205 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x013d A[Catch: all -> 0x01aa, TryCatch #2 {all -> 0x01aa, blocks: (B:30:0x00c8, B:33:0x00e0, B:35:0x00e3, B:37:0x00e7, B:39:0x00ed, B:42:0x00f6, B:45:0x0102, B:47:0x0105, B:51:0x010b, B:52:0x0137, B:54:0x013d, B:56:0x0147, B:57:0x0158, B:59:0x0180, B:61:0x01a1, B:62:0x01a4, B:49:0x0121, B:67:0x0125, B:69:0x0128, B:73:0x012e, B:71:0x0133), top: B:29:0x00c8 }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0180 A[Catch: all -> 0x01aa, TryCatch #2 {all -> 0x01aa, blocks: (B:30:0x00c8, B:33:0x00e0, B:35:0x00e3, B:37:0x00e7, B:39:0x00ed, B:42:0x00f6, B:45:0x0102, B:47:0x0105, B:51:0x010b, B:52:0x0137, B:54:0x013d, B:56:0x0147, B:57:0x0158, B:59:0x0180, B:61:0x01a1, B:62:0x01a4, B:49:0x0121, B:67:0x0125, B:69:0x0128, B:73:0x012e, B:71:0x0133), top: B:29:0x00c8 }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0249  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private com.amap.api.col.3nsl.ox.b a(com.amap.api.col.p0003nsl.pa r17, boolean r18, boolean r19) throws java.io.IOException, com.amap.api.col.p0003nsl.me {
        /*
            Method dump skipped, instructions count: 650
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.col.p0003nsl.ox.a(com.amap.api.col.3nsl.pa, boolean, boolean):com.amap.api.col.3nsl.ox$b");
    }

    private static String a(HttpURLConnection httpURLConnection) {
        List<String> list;
        if (httpURLConnection == null) {
            return "";
        }
        try {
            Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
            if (headerFields != null && (list = headerFields.get("gsid")) != null && list.size() > 0) {
                return list.get(0);
            }
        } catch (Throwable unused) {
        }
        return "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0238 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:111:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:112:0x022d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0222 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0217 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0196 A[Catch: all -> 0x0035, IOException -> 0x003c, SocketTimeoutException -> 0x0042, ConnectTimeoutException -> 0x0048, TRY_ENTER, TryCatch #19 {SocketTimeoutException -> 0x0042, ConnectTimeoutException -> 0x0048, IOException -> 0x003c, all -> 0x0035, blocks: (B:3:0x0009, B:5:0x001d, B:7:0x0027, B:9:0x002d, B:10:0x004e, B:32:0x00c0, B:148:0x0196, B:149:0x01e3), top: B:2:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c0 A[Catch: all -> 0x0035, IOException -> 0x003c, SocketTimeoutException -> 0x0042, ConnectTimeoutException -> 0x0048, TRY_ENTER, TRY_LEAVE, TryCatch #19 {SocketTimeoutException -> 0x0042, ConnectTimeoutException -> 0x0048, IOException -> 0x003c, all -> 0x0035, blocks: (B:3:0x0009, B:5:0x001d, B:7:0x0027, B:9:0x002d, B:10:0x004e, B:32:0x00c0, B:148:0x0196, B:149:0x01e3), top: B:2:0x0009 }] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private com.amap.api.col.p0003nsl.pb a(com.amap.api.col.3nsl.ox.b r17, boolean r18) throws com.amap.api.col.p0003nsl.me, java.io.IOException {
        /*
            Method dump skipped, instructions count: 578
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.col.p0003nsl.ox.a(com.amap.api.col.3nsl.ox$b, boolean):com.amap.api.col.3nsl.pb");
    }

    private boolean a(Map<String, List<String>> map, boolean z) {
        List<String> list;
        try {
            List<String> list2 = map.get(q.e);
            if (list2 == null || list2.size() <= 0) {
                return false;
            }
            String str = list2.get(0);
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            if (str.contains("#")) {
                String[] split = str.split("#");
                if (split.length <= 1 || !"1".equals(split[1])) {
                    return false;
                }
            }
            if (!z) {
                return true;
            }
            if (!map.containsKey("lct") || (list = map.get("lct")) == null || list.size() <= 0) {
                return false;
            }
            return mg.a(this.j, mg.a(list));
        } catch (Throwable unused) {
            return false;
        }
    }

    private void a(Map<String, String> map, HttpURLConnection httpURLConnection, boolean z) {
        c g;
        String str;
        if (map != null) {
            try {
                for (String str2 : map.keySet()) {
                    httpURLConnection.addRequestProperty(str2, map.get(str2));
                }
            } catch (Throwable th) {
                ns.a(th, "ht", "adh");
                return;
            }
        }
        HashMap<String, String> hashMap = ot.d;
        if (hashMap != null) {
            for (String str3 : hashMap.keySet()) {
                httpURLConnection.addRequestProperty(str3, ot.d.get(str3));
            }
        }
        String str4 = "";
        if (z && !this.m.contains("/v3/iasdkauth") && !TextUtils.isEmpty(this.j) && mg.d(this.j)) {
            this.o = true;
            mg.g f2 = mg.f(this.j);
            httpURLConnection.addRequestProperty("lct", String.valueOf(f2.f2965a));
            httpURLConnection.addRequestProperty("lct-info", f2.b);
            httpURLConnection.addRequestProperty("aks", mg.c(mg.a(this.j)));
            if (mg.b(this.j) == null) {
                str = "";
            } else {
                str = mg.b(this.j).b();
            }
            httpURLConnection.addRequestProperty("lct-args", a(str, this.j));
        }
        httpURLConnection.addRequestProperty("csid", this.g);
        if (b(this.u.c.e)) {
            f fVar = this.u;
            if (!TextUtils.isEmpty(fVar.c.c)) {
                str4 = mk.b(op.a(fVar.c.c.getBytes(), "YXBtX25ldHdvcmtf".getBytes()));
                String str5 = fVar.c.c;
            }
            if (!TextUtils.isEmpty(str4)) {
                httpURLConnection.addRequestProperty("sip", str4);
            }
            if (mg.j && (g = mg.g()) != null) {
                httpURLConnection.addRequestProperty("nls", g.b());
                this.u.e = g;
            }
            a f3 = mg.f();
            if (f3 != null) {
                httpURLConnection.addRequestProperty("nlf", f3.b());
                this.u.d = f3;
            }
        }
    }

    public static String a(Map<String, String> map) {
        if (map == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (value == null) {
                value = "";
            }
            if (sb.length() > 0) {
                sb.append("&");
            }
            sb.append(URLEncoder.encode(key));
            sb.append(ContainerUtils.KEY_VALUE_DELIMITER);
            sb.append(URLEncoder.encode(value));
        }
        return sb.toString();
    }

    private static int a(Exception exc) {
        if (exc instanceof SSLHandshakeException) {
            return 4101;
        }
        if (exc instanceof SSLKeyException) {
            return 4102;
        }
        if (exc instanceof SSLProtocolException) {
            return 4103;
        }
        if (exc instanceof SSLPeerUnverifiedException) {
            return q.a.h;
        }
        if (exc instanceof ConnectException) {
            return 6101;
        }
        if (exc instanceof SocketException) {
            return 6102;
        }
        return exc instanceof ConnectTimeoutException ? com.amap.api.services.core.AMapException.CODE_AMAP_NEARBY_KEY_NOT_BIND : exc instanceof SocketTimeoutException ? 2102 : 0;
    }

    private static String a(String str, String str2) {
        String str3;
        String str4 = Build.MANUFACTURER;
        Context context = mg.c;
        if (context != null) {
            str3 = ms.a(context);
        } else {
            str3 = "";
        }
        return String.format("platform=Android&sdkversion=%s&product=%s&manufacture=%s&abitype=%s", str, str2, str4, str3);
    }
}
