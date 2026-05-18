package com.getui.gtc.i.c;

import com.getui.gtc.base.GtcProvider;
import com.getui.gtc.base.log.Logger;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final Logger f4763a;

    /* renamed from: com.getui.gtc.i.c.a$a, reason: collision with other inner class name */
    public static class C0408a {

        /* renamed from: a, reason: collision with root package name */
        private static final a f4764a = new a(0);
    }

    private a() {
        Logger logger = new Logger(GtcProvider.context());
        this.f4763a = logger;
        logger.setGlobalTag("gtc");
        logger.setFileEnableProperty("gtc.fileLog");
        logger.setLogcatEnable(false);
        logger.setLogFileNameSuffix("gtc");
        logger.setStackOffset(1);
    }

    public static void a(String str) {
        C0408a.f4764a.f4763a.d(str);
    }

    public static void b(String str) {
        C0408a.f4764a.f4763a.w(str);
    }

    public static void c(String str) {
        C0408a.f4764a.f4763a.e(str);
    }

    public static void d(String str) {
        C0408a.f4764a.f4763a.filelog(2, null, str, null);
    }

    public /* synthetic */ a(byte b) {
        this();
    }

    public static void a(String str, Throwable th) {
        C0408a.f4764a.f4763a.e(str, th);
    }

    public static void b(Throwable th) {
        C0408a.f4764a.f4763a.w(th);
    }

    public static void c(Throwable th) {
        C0408a.f4764a.f4763a.e(th);
    }

    public static void d(Throwable th) {
        C0408a.f4764a.f4763a.filelog(2, null, null, th);
    }

    public static void a(Throwable th) {
        C0408a.f4764a.f4763a.d(th);
    }
}
