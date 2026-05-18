package com.mob.tools.utils;

import com.mob.tools.proguard.PublicMemberKeeper;
import java.util.HashMap;

@Deprecated
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class Hashon implements PublicMemberKeeper {
    public String format(String str) {
        return cn.fly.tools.utils.HashonHelper.format(str);
    }

    public <T> String fromHashMap(HashMap<String, T> hashMap) {
        return cn.fly.tools.utils.HashonHelper.fromHashMap(hashMap);
    }

    public <T> HashMap<String, T> fromJson(String str) {
        return cn.fly.tools.utils.HashonHelper.fromJson(str);
    }

    public String fromObject(Object obj) {
        return cn.fly.tools.utils.HashonHelper.fromObject(obj);
    }

    public <T> T fromJson(String str, Class<T> cls) {
        return (T) cn.fly.tools.utils.HashonHelper.fromJson(str, cls);
    }
}
