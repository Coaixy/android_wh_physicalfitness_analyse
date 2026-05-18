package com.huawei.hms.ads;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class fa {
    private static final String Code = "InterstitialGlobalDataShare";
    private static final byte[] I = new byte[0];
    private static ez V;

    public static ez Code() {
        ez ezVar;
        synchronized (I) {
            ezVar = V;
        }
        return ezVar;
    }

    public static void Code(ez ezVar) {
        synchronized (I) {
            try {
                if (ezVar == null) {
                    fh.Code(Code, "set interstitial ad null");
                    V = null;
                } else {
                    V = ezVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
