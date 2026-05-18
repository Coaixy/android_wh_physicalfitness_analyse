package com.huawei.hms.ads;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public abstract class dl {
    private static final byte[] I = new byte[0];
    private static com.huawei.openalliance.ad.inter.data.i V;

    public static com.huawei.openalliance.ad.inter.data.i Code() {
        com.huawei.openalliance.ad.inter.data.i iVar;
        synchronized (I) {
            iVar = V;
        }
        return iVar;
    }

    public static void Code(com.huawei.openalliance.ad.inter.data.i iVar) {
        synchronized (I) {
            try {
                if (iVar == null) {
                    fh.Code("GlobalDataShare", "set reward ad null");
                    V = null;
                } else {
                    V = iVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
