package com.huawei.hms.ads;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class ep {
    private static final byte[] I = new byte[0];
    private static ep V;
    private final Map<String, Class<? extends ae>> B;
    private final Map<String, ae> Z = new HashMap();

    private ep() {
        HashMap hashMap = new HashMap();
        this.B = hashMap;
        hashMap.put(ak.Z, es.class);
        hashMap.put(ak.k, ex.class);
    }

    public ae Code(String str) {
        StringBuilder sb;
        String str2;
        String sb2;
        if (!TextUtils.isEmpty(str)) {
            ae aeVar = this.Z.get(str);
            if (aeVar == null) {
                fh.Code("JsbInterstitialManger", "create command %s", str);
                Class<? extends ae> cls = this.B.get(str);
                if (cls == null) {
                    sb = new StringBuilder();
                    str2 = "no class found for cmd: ";
                } else {
                    try {
                        aeVar = cls.newInstance();
                    } catch (InstantiationException unused) {
                        fh.I("JsbInterstitialManger", "get cmd %s Instantiation Exception", str);
                    } catch (Throwable th) {
                        fh.I("JsbInterstitialManger", "get cmd %s: %s", str, th.getClass().getSimpleName());
                    }
                    if (aeVar == null) {
                        sb = new StringBuilder();
                        str2 = "no instance created for cmd: ";
                    } else {
                        this.Z.put(str, aeVar);
                    }
                }
                sb.append(str2);
                sb.append(str);
                sb2 = sb.toString();
            }
            return aeVar;
        }
        sb2 = "get cmd, method is empty";
        fh.I("JsbInterstitialManger", sb2);
        return null;
    }

    public static ep Code() {
        ep epVar;
        synchronized (I) {
            try {
                if (V == null) {
                    V = new ep();
                }
                epVar = V;
            } catch (Throwable th) {
                throw th;
            }
        }
        return epVar;
    }
}
