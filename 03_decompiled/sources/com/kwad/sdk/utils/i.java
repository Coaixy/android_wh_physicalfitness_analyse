package com.kwad.sdk.utils;

import com.kwad.sdk.core.threads.GlobalThreadPools;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class i {
    private static volatile ExecutorService bnu;
    private static volatile ScheduledExecutorService bnv;

    public static void execute(Runnable runnable) {
        if (bnu == null) {
            synchronized (i.class) {
                try {
                    if (bnu == null) {
                        bnu = GlobalThreadPools.NY();
                    }
                } finally {
                }
            }
        }
        if (bnu == null || bnu.isShutdown() || bnu.isTerminated()) {
            return;
        }
        bnu.execute(runnable);
    }

    public static void schedule(Runnable runnable, long j, TimeUnit timeUnit) {
        if (bnv == null) {
            synchronized (i.class) {
                try {
                    if (bnv == null) {
                        bnv = GlobalThreadPools.NZ();
                    }
                } finally {
                }
            }
        }
        bnv.schedule(runnable, j, timeUnit);
    }
}
