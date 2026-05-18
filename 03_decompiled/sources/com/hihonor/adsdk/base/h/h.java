package com.hihonor.adsdk.base.h;

import com.hihonor.adsdk.base.net.m;
import com.hihonor.adsdk.base.net.resp.GameReserveResult;
import retrofit2.Callback;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class h {

    public static final class b {
        private static final h hnadsa = new h();

        private b() {
        }
    }

    public static h hnadsa() {
        return b.hnadsa;
    }

    private h() {
    }

    public void hnadsa(String str, Callback<GameReserveResult> callback) {
        m.hnadsb().hnadsc().hnadsb(str).enqueue(callback);
    }
}
