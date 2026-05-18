package com.yfanads.android.adx.service;

import android.annotation.SuppressLint;
import android.content.Context;
import com.yfanads.android.adx.AdxSdkConfig;
import com.yfanads.android.adx.CustomController;
import com.yfanads.android.adx.core.impl.g;
import com.yfanads.android.adx.core.model.AdxNativeAd;
import java.util.HashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class d {

    @SuppressLint({"StaticFieldLeak"})
    public static Context b;
    public static AdxSdkConfig c;
    public static g d;
    public static com.yfanads.android.adx.download.infs.a e;

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f12506a = new HashMap();

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public static final d f12507a = new d();
    }

    public static CustomController b() {
        AdxSdkConfig adxSdkConfig = c;
        if (adxSdkConfig != null) {
            return adxSdkConfig.customController;
        }
        return null;
    }

    public final AdxNativeAd.AdInteractionListener2 a(com.yfanads.android.adx.service.a aVar) {
        return (AdxNativeAd.AdInteractionListener2) this.f12506a.get(aVar);
    }

    public static Context a() {
        return b;
    }
}
