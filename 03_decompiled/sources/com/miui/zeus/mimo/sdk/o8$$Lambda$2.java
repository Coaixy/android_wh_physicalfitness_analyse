package com.miui.zeus.mimo.sdk;

import java.util.concurrent.ThreadFactory;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
final /* synthetic */ class o8$$Lambda$2 implements ThreadFactory {
    private static final o8$$Lambda$2 instance = new o8$$Lambda$2();

    private o8$$Lambda$2() {
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        return o8.b(runnable);
    }
}
