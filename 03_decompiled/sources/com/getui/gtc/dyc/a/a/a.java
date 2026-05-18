package com.getui.gtc.dyc.a.a;

import com.getui.gtc.base.GtcProvider;
import com.getui.gtc.base.log.Logger;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private Logger f4719a;

    /* renamed from: com.getui.gtc.dyc.a.a.a$a, reason: collision with other inner class name */
    public static class C0405a {

        /* renamed from: a, reason: collision with root package name */
        private static a f4720a = new a();
    }

    private a() {
        Logger logger = new Logger(GtcProvider.context());
        this.f4719a = logger;
        logger.setGlobalTag("gtc.dyc");
        this.f4719a.setFileEnableProperty("dyc.fileLog");
        this.f4719a.setLogcatEnable(false);
        this.f4719a.setLogFileNameSuffix("gtc");
        this.f4719a.setStackOffset(1);
    }

    public static Logger a() {
        return C0405a.f4720a.f4719a;
    }

    public static void c(Throwable th) {
        C0405a.f4720a.f4719a.e(th);
    }

    public static void a(String str) {
        C0405a.f4720a.f4719a.e(str);
    }

    public static void a(Throwable th) {
        C0405a.f4720a.f4719a.w(th);
    }
}
