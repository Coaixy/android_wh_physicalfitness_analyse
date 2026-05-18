package com.hihonor.adsdk.common.d;

import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public final class b {
    private static final int hnadsb;
    private static final int hnadsc;
    private static final ThreadFactory hnadsd;
    private final ScheduledThreadPoolExecutor hnadsa;

    public class a implements ThreadFactory {
        private final AtomicInteger hnadsa = new AtomicInteger(1);

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, "HiAdsTimer #" + this.hnadsa.getAndIncrement());
        }
    }

    /* renamed from: com.hihonor.adsdk.common.d.b$b, reason: collision with other inner class name */
    public static class C0482b {
        public static final b hnadsa = new b(null);

        private C0482b() {
        }
    }

    static {
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        hnadsb = availableProcessors;
        hnadsc = availableProcessors * 2;
        hnadsd = new a();
    }

    public /* synthetic */ b(a aVar) {
        this();
    }

    public static b hnadsa() {
        return C0482b.hnadsa;
    }

    public void hnadsb() {
        this.hnadsa.shutdown();
    }

    private b() {
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(hnadsc, hnadsd);
        this.hnadsa = scheduledThreadPoolExecutor;
        scheduledThreadPoolExecutor.setKeepAliveTime(1L, TimeUnit.SECONDS);
        scheduledThreadPoolExecutor.allowCoreThreadTimeOut(true);
    }

    public void hnadsa(Runnable runnable, long j, TimeUnit timeUnit) {
        this.hnadsa.schedule(runnable, j, timeUnit);
    }

    public void hnadsa(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        this.hnadsa.scheduleAtFixedRate(runnable, j, j2, timeUnit);
    }
}
