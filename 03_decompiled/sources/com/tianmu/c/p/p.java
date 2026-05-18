package com.tianmu.c.p;

import android.text.TextUtils;
import com.tianmu.ad.RewardAd;
import com.tianmu.ad.bean.RewardAdInfo;
import com.tianmu.ad.listener.RewardAdListener;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class p {
    private static p d;

    /* renamed from: a, reason: collision with root package name */
    private Map<String, RewardAdListener> f10766a = new HashMap();
    private Map<String, RewardAd> b = new HashMap();
    private Map<String, RewardAdInfo> c = new HashMap();

    public RewardAd a(String str) {
        Map<String, RewardAd> map = this.b;
        if (map != null) {
            return map.get(str);
        }
        return null;
    }

    public RewardAdInfo b(String str) {
        Map<String, RewardAdInfo> map = this.c;
        if (map != null) {
            return map.get(str);
        }
        return null;
    }

    public void c(String str) {
        if (str != null) {
            Map<String, RewardAdListener> map = this.f10766a;
            if (map != null) {
                map.remove(str);
            }
            Map<String, RewardAd> map2 = this.b;
            if (map2 != null) {
                map2.remove(str);
            }
            Map<String, RewardAdInfo> map3 = this.c;
            if (map3 != null) {
                map3.remove(str);
            }
        }
    }

    public static p a() {
        if (d == null) {
            synchronized (p.class) {
                try {
                    if (d == null) {
                        d = new p();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return d;
    }

    public void a(String str, RewardAdListener rewardAdListener, RewardAd rewardAd, RewardAdInfo rewardAdInfo) {
        if (this.f10766a == null) {
            this.f10766a = new HashMap();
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
        if (rewardAdListener != null) {
            this.f10766a.put(str, rewardAdListener);
        }
        if (rewardAd != null) {
            this.b.put(str, rewardAd);
        }
        if (rewardAdInfo != null) {
            this.c.put(str, rewardAdInfo);
        }
    }
}
