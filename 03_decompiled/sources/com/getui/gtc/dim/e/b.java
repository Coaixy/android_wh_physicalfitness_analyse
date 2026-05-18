package com.getui.gtc.dim.e;

import com.getui.gtc.base.GtcProvider;
import com.getui.gtc.base.log.Logger;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    private final Logger f4711a;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private static final b f4712a = new b(0);
    }

    private b() {
        Logger logger = new Logger(GtcProvider.context());
        this.f4711a = logger;
        logger.setGlobalTag("gtc.dim");
        logger.setFileEnableProperty("dim.fileLog");
        logger.setLogcatEnable(false);
        logger.setLogFileNameSuffix("gtc");
        logger.setStackOffset(1);
    }

    public static void a(String str) {
        a.f4712a.f4711a.d(str);
    }

    public static void b(String str) {
        a.f4712a.f4711a.w(str);
    }

    public /* synthetic */ b(byte b) {
        this();
    }

    public static void a(String str, Throwable th) {
        a.f4712a.f4711a.e(str, th);
    }

    public static void b(Throwable th) {
        a.f4712a.f4711a.e(th);
    }

    public static void a(Throwable th) {
        a.f4712a.f4711a.w(th);
    }
}
