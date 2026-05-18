package com.efs.sdk.base.core.util.concurrent;

import android.os.HandlerThread;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static HandlerThread f4102a;

    static {
        HandlerThread handlerThread = new HandlerThread("efs-base", 10);
        f4102a = handlerThread;
        handlerThread.start();
    }
}
