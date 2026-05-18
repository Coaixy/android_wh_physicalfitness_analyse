package com.huawei.hms.ads;

import android.app.Activity;
import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class lf {
    private static final String Code = "ShareManager";
    private static final Map<String, la> I = new HashMap(5);
    private static final int V = 5;
    private static final Map<String, Class<? extends la>> Z;

    static {
        HashMap hashMap = new HashMap();
        Z = hashMap;
        hashMap.put(ld.B, lb.class);
        hashMap.put(ld.V, lk.class);
        hashMap.put("QQ", lc.class);
        hashMap.put(ld.I, lj.class);
        hashMap.put(ld.Z, li.class);
    }

    public static void Code(String str, Activity activity, le leVar, lg lgVar) {
        fh.Code(Code, "shareAd : %s", str);
        try {
            Map<String, la> map = I;
            la V2 = !map.containsKey(str) ? V(str) : map.get(str);
            if (V2 != null) {
                V2.Code(activity, leVar, lgVar);
            }
        } catch (Throwable unused) {
            fh.I(Code, "Share throws exception");
        }
    }

    @Nullable
    private static la V(String str) {
        Class<? extends la> cls = Z.get(str);
        if (cls == null) {
            fh.Code(Code, "There is no matching type for %s", str);
            return null;
        }
        la newInstance = cls.newInstance();
        I.put(str, newInstance);
        return newInstance;
    }

    public static boolean Code(String str) {
        try {
            Class<? extends la> cls = Z.get(str);
            if (cls != null) {
                return cls.newInstance().Code();
            }
            fh.Code(Code, "There is no matching type for %s", str);
            return false;
        } catch (Throwable unused) {
            fh.I(Code, "Share throws exception");
            return false;
        }
    }
}
