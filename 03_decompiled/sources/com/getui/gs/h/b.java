package com.getui.gs.h;

import com.getui.gtc.base.GtcProvider;
import com.getui.gtc.base.log.Logger;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final Logger f4599a;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private static final b f4600a = new b(0);
    }

    private b() {
        Logger logger = new Logger(GtcProvider.context());
        this.f4599a = logger;
        logger.setGlobalTag("GsIdo");
        logger.setFileEnableProperty("gs.fileLog");
        logger.setLogcatEnable(false);
        logger.setLogFileNameSuffix("gs");
        logger.setStackOffset(1);
    }

    public static void a(String str) {
        a.f4600a.f4599a.d(str);
    }

    public static void b(String str) {
        a.f4600a.f4599a.e(str);
    }

    public /* synthetic */ b(byte b) {
        this();
    }

    public static void a(String str, Throwable th) {
        a.f4600a.f4599a.e(str, th);
    }

    public static void a(Throwable th) {
        a.f4600a.f4599a.e(th);
    }
}
