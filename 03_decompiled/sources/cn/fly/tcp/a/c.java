package cn.fly.tcp.a;

import cn.fly.tools.FlyLog;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    private static c f1312a = new c();

    private c() {
    }

    public static c a() {
        return f1312a;
    }

    public void b(String str) {
        FlyLog.getInstance().d("[TP]" + str, new Object[0]);
    }

    public void a(String str) {
        FlyLog.getInstance().d("[TP]" + str, new Object[0]);
    }

    public void a(Throwable th) {
        FlyLog.getInstance().d(th, "%s", "[TP]");
    }

    public void a(String str, Throwable th) {
        FlyLog.getInstance().d(th, "%s", "[TP]" + str);
    }
}
