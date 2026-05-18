package com.miui.zeus.mimo.sdk;

import java.util.concurrent.ThreadFactory;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
final /* synthetic */ class o8$$Lambda$1 implements ThreadFactory {
    private static final o8$$Lambda$1 instance = new o8$$Lambda$1();

    private o8$$Lambda$1() {
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        return o8.a(runnable);
    }
}
