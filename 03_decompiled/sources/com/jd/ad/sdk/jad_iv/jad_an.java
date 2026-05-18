package com.jd.ad.sdk.jad_iv;

import android.view.View;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class jad_an {
    public final ConcurrentHashMap<String, jad_dq> jad_an = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, WeakReference<View>> jad_bo = new ConcurrentHashMap<>();

    /* renamed from: com.jd.ad.sdk.jad_iv.jad_an$jad_an, reason: collision with other inner class name */
    public static class C0601jad_an {
        public static final jad_an jad_an = new jad_an();
    }
}
