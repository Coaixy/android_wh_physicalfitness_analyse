package cn.fly.tools.utils;

import cn.fly.tools.FlyLog;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public abstract class i implements Runnable {
    public abstract void a() throws Throwable;

    @Override // java.lang.Runnable
    public final void run() {
        try {
            a();
        } catch (Throwable th) {
            FlyLog.getInstance().d(th);
        }
    }
}
