package com.kwad.sdk.utils.a;

import com.kwad.sdk.utils.a.c;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class d {
    static ExecutorService brA = Executors.newSingleThreadExecutor();
    static c.d bry;
    static volatile Executor brz;

    private d() {
    }

    public static void a(c.d dVar) {
        bry = dVar;
    }

    public static Executor getExecutor() {
        if (brz == null) {
            synchronized (d.class) {
                try {
                    if (brz == null) {
                        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(4, 4, 10L, TimeUnit.SECONDS, new LinkedBlockingQueue());
                        threadPoolExecutor.allowCoreThreadTimeOut(true);
                        brz = threadPoolExecutor;
                    }
                } finally {
                }
            }
        }
        return brz;
    }

    public static void setExecutor(Executor executor) {
        if (executor != null) {
            brz = executor;
        }
    }
}
