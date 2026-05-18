package com.huawei.hms.ads;

import com.huawei.hms.ads.inter.data.IInterstitialAd;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public abstract class g {
    private static final byte[] I = new byte[0];
    private static IInterstitialAd V;

    public static IInterstitialAd Code() {
        IInterstitialAd iInterstitialAd;
        synchronized (I) {
            iInterstitialAd = V;
        }
        return iInterstitialAd;
    }

    public static void Code(IInterstitialAd iInterstitialAd) {
        synchronized (I) {
            try {
                if (iInterstitialAd == null) {
                    fh.Code("InterstitialGlobalDataShare", "set interstitial ad null");
                    V = null;
                } else {
                    V = iInterstitialAd;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
