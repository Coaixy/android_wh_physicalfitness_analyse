package com.opos.cmn.an.f.c;

import java.util.concurrent.ThreadFactory;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class e implements ThreadFactory {

    /* renamed from: a, reason: collision with root package name */
    private String f7248a;

    public e(String str) {
        this.f7248a = str;
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        Thread thread = new Thread(runnable, this.f7248a);
        thread.setUncaughtExceptionHandler(d.a());
        thread.setPriority(5);
        return thread;
    }
}
