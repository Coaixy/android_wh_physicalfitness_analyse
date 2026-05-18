package com.alipay.android.phone.mrpc.core;

import android.content.Context;
import android.webkit.CookieManager;
import android.webkit.CookieSyncManager;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class l implements ab {
    private static l b;
    private static final ThreadFactory i = new n();

    /* renamed from: a, reason: collision with root package name */
    Context f2319a;
    private ThreadPoolExecutor c;
    private b d = b.a("android");
    private long e;
    private long f;
    private long g;
    private int h;

    private l(Context context) {
        this.f2319a = context;
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(10, 11, 3L, TimeUnit.SECONDS, new ArrayBlockingQueue(20), i, new ThreadPoolExecutor.CallerRunsPolicy());
        this.c = threadPoolExecutor;
        try {
            threadPoolExecutor.allowCoreThreadTimeOut(true);
        } catch (Exception unused) {
        }
        CookieSyncManager.createInstance(this.f2319a);
        CookieManager.getInstance().setAcceptCookie(true);
    }

    private static final synchronized l b(Context context) {
        synchronized (l.class) {
            l lVar = b;
            if (lVar != null) {
                return lVar;
            }
            l lVar2 = new l(context);
            b = lVar2;
            return lVar2;
        }
    }

    public final b a() {
        return this.d;
    }

    public final void c(long j) {
        this.g += j;
    }

    public static final l a(Context context) {
        l lVar = b;
        return lVar != null ? lVar : b(context);
    }

    public final void b(long j) {
        this.f += j;
        this.h++;
    }

    @Override // com.alipay.android.phone.mrpc.core.ab
    public final Future<u> a(t tVar) {
        if (s.a(this.f2319a)) {
            String str = "HttpManager" + hashCode() + ": Active Task = %d, Completed Task = %d, All Task = %d,Avarage Speed = %d KB/S, Connetct Time = %d ms, All data size = %d bytes, All enqueueConnect time = %d ms, All socket time = %d ms, All request times = %d times";
            Integer valueOf = Integer.valueOf(this.c.getActiveCount());
            Long valueOf2 = Long.valueOf(this.c.getCompletedTaskCount());
            Long valueOf3 = Long.valueOf(this.c.getTaskCount());
            long j = this.g;
            Long valueOf4 = Long.valueOf(j == 0 ? 0L : ((this.e * 1000) / j) >> 10);
            int i2 = this.h;
            String.format(str, valueOf, valueOf2, valueOf3, valueOf4, Long.valueOf(i2 != 0 ? this.f / i2 : 0L), Long.valueOf(this.e), Long.valueOf(this.f), Long.valueOf(this.g), Integer.valueOf(this.h));
        }
        q qVar = new q(this, (o) tVar);
        m mVar = new m(this, qVar, qVar);
        this.c.execute(mVar);
        return mVar;
    }

    public final void a(long j) {
        this.e += j;
    }
}
