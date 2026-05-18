package cn.fly.tools;

import cn.fly.FlySDK;
import cn.fly.tools.log.NLog;
import cn.fly.tools.proguard.EverythingKeeper;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class FlyLog implements EverythingKeeper {
    public static synchronized NLog getInstance() {
        NLog nLog;
        synchronized (FlyLog.class) {
            nLog = NLog.getInstance("FlySDK", FlySDK.SDK_VERSION_CODE, "fly.tools");
        }
        return nLog;
    }
}
