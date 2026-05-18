package com.kwad.sdk.core.threads;

import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a {
    private static Map<String, WeakReference<C0794a>> aXr = new ConcurrentHashMap();

    /* renamed from: com.kwad.sdk.core.threads.a$a, reason: collision with other inner class name */
    public static class C0794a {
        private HandlerThread aXs;
        private Handler iS;

        public C0794a(String str) {
            String str2;
            if (TextUtils.isEmpty(str)) {
                str2 = "ksad-HT";
            } else {
                str2 = "ksad-" + str;
            }
            HandlerThread handlerThread = new HandlerThread(str2);
            this.aXs = handlerThread;
            handlerThread.start();
            this.iS = new Handler(this.aXs.getLooper());
        }

        public final Handler getHandler() {
            return this.iS;
        }
    }

    public static synchronized Handler NI() {
        Handler handler;
        synchronized (a.class) {
            handler = fn("reportHT").getHandler();
        }
        return handler;
    }

    @NonNull
    private static C0794a fn(String str) {
        WeakReference<C0794a> weakReference = aXr.get(str);
        if (weakReference != null && weakReference.get() != null) {
            return weakReference.get();
        }
        C0794a c0794a = new C0794a(str);
        aXr.put(str, new WeakReference<>(c0794a));
        return c0794a;
    }
}
