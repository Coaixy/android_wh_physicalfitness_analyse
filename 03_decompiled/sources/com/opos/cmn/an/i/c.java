package com.opos.cmn.an.i;

import com.huawei.hms.framework.common.BundleUtil;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class c implements ThreadFactory {

    /* renamed from: a, reason: collision with root package name */
    private AtomicInteger f7267a = new AtomicInteger(0);
    private String b;

    public c(String str) {
        this.b = str + BundleUtil.UNDERLINE_TAG;
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        Thread thread = new Thread(runnable, this.b + this.f7267a.incrementAndGet());
        thread.setUncaughtExceptionHandler(b.a());
        thread.setPriority(5);
        return thread;
    }
}
