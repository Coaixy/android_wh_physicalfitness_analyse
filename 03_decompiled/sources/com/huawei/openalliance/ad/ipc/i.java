package com.huawei.openalliance.ad.ipc;

import com.huawei.hms.ads.fh;
import com.huawei.openalliance.ad.utils.ad;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public abstract class i {
    private static final String Code = "RemoteCallUtil";

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> T Code(String str, Class<T> cls) {
        if (cls == null || cls == String.class) {
            return str;
        }
        if (!cls.isPrimitive()) {
            return (T) ad.V(str, cls, new Class[0]);
        }
        String str2 = "Response type: " + cls + " not supported!";
        fh.I(Code, str2);
        throw new IllegalArgumentException(str2);
    }
}
