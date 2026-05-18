package cn.fly.commons;

import android.os.Looper;
import cn.fly.tools.FlyLog;
import cn.fly.tools.proguard.PublicMemberKeeper;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class FlyMeta implements PublicMemberKeeper {
    public static <T> T get(FlyProduct flyProduct, String str, Class<T> cls) {
        return (T) get(flyProduct, str, cls, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> T get(FlyProduct flyProduct, String str, Class<T> cls, T t) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            FlyLog.getInstance().w("WARNING: gt mta in main: key = " + str);
        }
        Object a2 = x.a(str, cls, flyProduct);
        T t2 = a2;
        if (a2 == 0) {
            t2 = x.a(str);
        }
        if (t2 != null) {
            t = t2;
        }
        FlyLog.getInstance().d("MTA p: " + flyProduct + ", [" + str + ": " + t + "]", new Object[0]);
        return t;
    }
}
