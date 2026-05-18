package com.tianmu.c.p;

import android.text.TextUtils;
import com.tianmu.ad.InterstitialAd;
import com.tianmu.ad.bean.InterstitialAdInfo;
import com.tianmu.ad.listener.InterstitialAdListener;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class l {
    private static l d;

    /* renamed from: a, reason: collision with root package name */
    private Map<String, InterstitialAdListener> f10759a = new HashMap();
    private Map<String, InterstitialAd> b = new HashMap();
    private Map<String, InterstitialAdInfo> c = new HashMap();

    public InterstitialAd a(String str) {
        Map<String, InterstitialAd> map = this.b;
        if (map != null) {
            return map.get(str);
        }
        return null;
    }

    public InterstitialAdInfo b(String str) {
        Map<String, InterstitialAdInfo> map = this.c;
        if (map != null) {
            return map.get(str);
        }
        return null;
    }

    public InterstitialAdListener c(String str) {
        Map<String, InterstitialAdListener> map = this.f10759a;
        if (map != null) {
            return map.get(str);
        }
        return null;
    }

    public void d(String str) {
        if (str != null) {
            Map<String, InterstitialAdListener> map = this.f10759a;
            if (map != null) {
                map.remove(str);
            }
            Map<String, InterstitialAd> map2 = this.b;
            if (map2 != null) {
                map2.remove(str);
            }
            Map<String, InterstitialAdInfo> map3 = this.c;
            if (map3 != null) {
                map3.remove(str);
            }
        }
    }

    public static l a() {
        if (d == null) {
            synchronized (l.class) {
                try {
                    if (d == null) {
                        d = new l();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return d;
    }

    public void a(String str, InterstitialAdListener interstitialAdListener, InterstitialAd interstitialAd, InterstitialAdInfo interstitialAdInfo) {
        if (this.f10759a == null) {
            this.f10759a = new HashMap();
        }
        if (this.b == null) {
            this.b = new HashMap();
        }
        if (this.c == null) {
            this.c = new HashMap();
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (interstitialAdListener != null) {
            this.f10759a.put(str, interstitialAdListener);
        }
        if (interstitialAd != null) {
            this.b.put(str, interstitialAd);
        }
        if (interstitialAdInfo != null) {
            this.c.put(str, interstitialAdInfo);
        }
    }
}
