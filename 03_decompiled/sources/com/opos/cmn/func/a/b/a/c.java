package com.opos.cmn.func.a.b.a;

import android.content.Context;
import android.text.TextUtils;
import com.efs.sdk.base.Constants;
import com.opos.acs.st.STManager;
import com.opos.cmn.func.a.a.a.b;
import com.opos.cmn.func.a.a.a.g;
import com.opos.cmn.func.a.a.d;
import com.opos.cmn.nt.crypt.EncryptUtils;
import java.util.HashMap;
import java.util.Map;
import javax.net.ssl.SSLSocketFactory;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class c {
    public static g a(Context context) {
        try {
            g.a aVar = new g.a();
            aVar.a(f(context));
            return aVar.a();
        } catch (Exception e) {
            com.opos.cmn.an.f.a.c("ParamUtils", "getDefaultInitParameter", e);
            return null;
        }
    }

    public static g b(Context context) {
        try {
            return new g.a().a();
        } catch (Exception e) {
            com.opos.cmn.an.f.a.c("ParamUtils", "getDefaultTaphttpInitParameter", e);
            return null;
        }
    }

    public static String c(Context context) {
        return com.opos.cmn.an.h.d.a.c(context, context.getPackageName());
    }

    public static String d(Context context) {
        return d.a(context);
    }

    public static b.a e(Context context) {
        return "CN".equalsIgnoreCase(d.a(context)) ? b.a.CN : STManager.REGION_OF_IN.equalsIgnoreCase(d.a(context)) ? b.a.SA : b.a.SEA;
    }

    private static SSLSocketFactory f(Context context) {
        return null;
    }

    public static com.opos.cmn.func.a.a.d a(Context context, com.opos.cmn.func.a.a.d dVar) {
        try {
            d.a a2 = new d.a().a(dVar);
            Map<String, String> a3 = a(dVar.c);
            byte[] bArr = dVar.d;
            if (TextUtils.isEmpty(a(a3, "Route-Data")) && context != null) {
                a3.put("Route-Data", com.opos.cmn.biz.a.e.a(context));
            }
            if (dVar.g && dVar.d != null) {
                if (TextUtils.isEmpty(a(a3, "Content-Encoding"))) {
                    boolean z = dVar.d.length >= 1024;
                    com.opos.cmn.an.f.a.b("ParamUtils", "neeCompress=" + z);
                    if (z) {
                        bArr = com.opos.cmn.b.c.a.a(bArr);
                        a3.put("Content-Encoding", Constants.CP_GZIP);
                    }
                } else {
                    com.opos.cmn.an.f.a.b("ParamUtils", "isAlreadyCompress=true");
                }
            }
            if (dVar.f) {
                long currentTimeMillis = System.currentTimeMillis();
                byte[] executeEncryptBytesV2 = EncryptUtils.executeEncryptBytesV2(bArr);
                if (executeEncryptBytesV2 != null && executeEncryptBytesV2.length > 0) {
                    a3.put("encrypt", "v1");
                    bArr = executeEncryptBytesV2;
                    com.opos.cmn.an.f.a.b("ParamUtils", "crypt data costTime:" + (System.currentTimeMillis() - currentTimeMillis));
                }
                com.opos.cmn.an.f.a.c("ParamUtils", "crypt data failed");
                com.opos.cmn.an.f.a.b("ParamUtils", "crypt data costTime:" + (System.currentTimeMillis() - currentTimeMillis));
            }
            return a2.a(a3).a(bArr).a();
        } catch (Exception e) {
            com.opos.cmn.an.f.a.c("ParamUtils", "getProcessedNetRequest", e);
            return dVar;
        }
    }

    private static String a(Map<String, String> map, String str) {
        if (str != null && map != null && map.size() != 0) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (str.equalsIgnoreCase(entry.getKey())) {
                    return entry.getValue();
                }
            }
            return null;
        }
        return null;
    }

    private static Map<String, String> a(Map<String, String> map) {
        HashMap hashMap = new HashMap();
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                hashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return hashMap;
    }
}
