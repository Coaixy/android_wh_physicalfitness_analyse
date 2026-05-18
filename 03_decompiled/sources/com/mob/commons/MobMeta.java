package com.mob.commons;

import cn.fly.commons.FlyMeta;
import com.mob.tools.proguard.PublicMemberKeeper;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class MobMeta implements PublicMemberKeeper {
    public static <T> T get(MobProduct mobProduct, String str, Class<T> cls, T t) {
        return (T) FlyMeta.get(mobProduct, str, cls, t);
    }
}
