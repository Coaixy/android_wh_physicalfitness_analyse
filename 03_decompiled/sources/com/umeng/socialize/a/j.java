package com.umeng.socialize.a;

import java.lang.ref.WeakReference;
import java.util.concurrent.Future;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class j {

    /* renamed from: a, reason: collision with root package name */
    private static WeakReference<Future<?>> f11484a;
    private static WeakReference<Future<?>> b;

    public static void a() {
        Future<?> future;
        WeakReference<Future<?>> weakReference = f11484a;
        if (weakReference == null || (future = weakReference.get()) == null || future.isDone() || future.isCancelled()) {
            f11484a = new WeakReference<>(l.a(new h()));
        }
    }

    public static void a(JSONObject jSONObject) {
        Future<?> future;
        WeakReference<Future<?>> weakReference = b;
        if (weakReference == null || (future = weakReference.get()) == null || future.isDone() || future.isCancelled()) {
            b = new WeakReference<>(l.a(new i(jSONObject)));
        }
    }
}
