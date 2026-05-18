package com.huawei.hms.ads;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class ew {
    private static final byte[] I = new byte[0];
    private static ew V;
    private final Map<String, Class<? extends ae>> B;
    private final Map<String, ae> Z = new HashMap();

    private ew() {
        HashMap hashMap = new HashMap();
        this.B = hashMap;
        hashMap.put(ak.I, ev.class);
        hashMap.put(ak.j, ey.class);
    }

    public ae Code(String str) {
        StringBuilder sb;
        String str2;
        String sb2;
        if (!TextUtils.isEmpty(str)) {
            ae aeVar = this.Z.get(str);
            if (aeVar == null) {
                fh.V("JsbRewardManger", "create command " + str);
                Class<? extends ae> cls = this.B.get(str);
                if (cls == null) {
                    sb = new StringBuilder();
                    str2 = "no class found for cmd: ";
                } else {
                    try {
                        aeVar = cls.newInstance();
                    } catch (InstantiationException unused) {
                        fh.I("JsbRewardManger", "get cmd %s Instantiation Exception", str);
                    } catch (Throwable th) {
                        fh.I("JsbRewardManger", "get cmd %s: %s", str, th.getClass().getSimpleName());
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
        fh.I("JsbRewardManger", sb2);
        return null;
    }

    public static ew Code() {
        ew ewVar;
        synchronized (I) {
            try {
                if (V == null) {
                    V = new ew();
                }
                ewVar = V;
            } catch (Throwable th) {
                throw th;
            }
        }
        return ewVar;
    }
}
