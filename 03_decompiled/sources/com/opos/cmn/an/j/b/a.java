package com.opos.cmn.an.j.b;

import com.huawei.hms.framework.common.BundleUtil;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a implements ThreadFactory {

    /* renamed from: a, reason: collision with root package name */
    private int f7276a;
    private String b;
    private AtomicInteger c = new AtomicInteger(0);

    public a(String str, int i) {
        this.b = str;
        this.f7276a = i;
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        Thread thread = new Thread(runnable, this.b + BundleUtil.UNDERLINE_TAG + this.c.incrementAndGet());
        thread.setPriority(this.f7276a);
        return thread;
    }
}
