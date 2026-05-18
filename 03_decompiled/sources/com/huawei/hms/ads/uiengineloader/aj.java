package com.huawei.hms.ads.uiengineloader;

import java.io.Closeable;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public abstract class aj {

    /* renamed from: a, reason: collision with root package name */
    public static final String f5429a = "StreamUtil";

    public static void a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable unused) {
                af.c(f5429a, "close exception");
            }
        }
    }
}
