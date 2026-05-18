package com.yfanads.android.core.act;

import com.yfanads.android.core.inter.YFAdInterEventCallback;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class a {
    public static final a b = new a();

    /* renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f12524a = new ConcurrentHashMap();

    public static a a() {
        return b;
    }

    public final void a(String str, YFAdInterEventCallback yFAdInterEventCallback) {
        this.f12524a.put(str, new WeakReference(yFAdInterEventCallback));
    }
}
