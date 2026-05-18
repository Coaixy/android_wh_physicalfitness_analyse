package com.tencent.open.a;

import android.os.Build;
import com.huawei.hms.framework.common.BundleUtil;
import com.huawei.hms.framework.common.ContainerUtils;
import com.tencent.open.log.SLog;
import com.tencent.open.utils.k;
import java.io.IOException;
import java.net.URLEncoder;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class f {

    /* renamed from: a, reason: collision with root package name */
    private static f f10021a;
    private k b;
    private a c;

    public f() {
        b();
    }

    public static f a() {
        if (f10021a == null) {
            synchronized (f.class) {
                try {
                    if (f10021a == null) {
                        f10021a = new f();
                    }
                } finally {
                }
            }
        }
        f10021a.c();
        return f10021a;
    }

    private void b() {
        String str = "AndroidSDK_" + Build.VERSION.SDK + BundleUtil.UNDERLINE_TAG + com.tencent.open.utils.g.a().b(com.tencent.open.utils.h.a()) + BundleUtil.UNDERLINE_TAG + Build.VERSION.RELEASE;
        try {
            this.c = new e(str);
        } catch (NoClassDefFoundError unused) {
            SLog.i("openSDK_LOG.OpenHttpService", "initClient okHttp fail NoClassDefFoundError");
        } catch (Throwable th) {
            SLog.e("openSDK_LOG.OpenHttpService", "initClient okHttp catch throwable", th);
        }
        if (this.c == null) {
            this.c = new b(str);
        }
    }

    private void c() {
        k kVar = this.b;
        if (kVar == null) {
            return;
        }
        int a2 = kVar.a("Common_HttpConnectionTimeout");
        if (a2 == 0) {
            a2 = com.xiaomi.onetrack.g.b.b;
        }
        int a3 = this.b.a("Common_SocketConnectionTimeout");
        if (a3 == 0) {
            a3 = 30000;
        }
        a(a2, a3);
    }

    public void a(k kVar) {
        this.b = kVar;
        c();
    }

    public g b(String str, Map<String, String> map) throws IOException {
        return this.c.a(str, map);
    }

    public void a(long j, long j2) {
        a aVar = this.c;
        if (aVar != null) {
            aVar.a(j, j2);
        }
    }

    public g a(String str, Map<String, String> map) throws IOException {
        if (map != null && !map.isEmpty()) {
            StringBuilder sb = new StringBuilder("");
            for (String str2 : map.keySet()) {
                String str3 = map.get(str2);
                if (str3 != null) {
                    sb.append(URLEncoder.encode(str2, "UTF-8"));
                    sb.append(ContainerUtils.KEY_VALUE_DELIMITER);
                    sb.append(URLEncoder.encode(str3, "UTF-8"));
                    sb.append("&");
                }
            }
            if (sb.length() > 0) {
                sb.deleteCharAt(sb.length() - 1);
            }
            return a(str, sb.toString());
        }
        return a(str, "");
    }

    public g a(String str, String str2) throws IOException {
        return this.c.a(str, str2);
    }

    public g a(String str, Map<String, String> map, Map<String, byte[]> map2) throws IOException {
        if (map2 != null && map2.size() != 0) {
            return this.c.a(str, map, map2);
        }
        return b(str, map);
    }
}
