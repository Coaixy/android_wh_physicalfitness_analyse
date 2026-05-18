package com.opos.cmn.func.dl.base.h;

import java.util.concurrent.ThreadFactory;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class b implements ThreadFactory {

    /* renamed from: a, reason: collision with root package name */
    private String f7481a;

    public b(String str) {
        this.f7481a = str;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread thread = new Thread(runnable, this.f7481a);
        thread.setUncaughtExceptionHandler(a.a());
        thread.setPriority(5);
        return thread;
    }
}
