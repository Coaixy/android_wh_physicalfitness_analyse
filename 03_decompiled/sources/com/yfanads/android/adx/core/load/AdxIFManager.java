package com.yfanads.android.adx.core.load;

import com.yfanads.android.adx.api.AdVideoPlayConfig;
import com.yfanads.android.adx.api.AdxScene;
import com.yfanads.android.adx.core.impl.a;
import com.yfanads.android.adx.core.impl.c;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class AdxIFManager {
    private static final Map<Class<?>, Class<?>> aLq = new HashMap();
    private static boolean aLs = false;

    private static void Init() {
        putClass(AdVideoPlayConfig.class, a.class);
        putClass(AdxScene.class, c.class);
    }

    private static synchronized void checkInit() {
        synchronized (AdxIFManager.class) {
            if (!aLs) {
                Init();
                aLs = true;
            }
        }
    }

    public static Class<?> getClass(Class<?> cls) {
        checkInit();
        return aLq.get(cls);
    }

    public static void putClass(Class<?> cls, Class<?> cls2) {
        aLq.put(cls, cls2);
    }
}
