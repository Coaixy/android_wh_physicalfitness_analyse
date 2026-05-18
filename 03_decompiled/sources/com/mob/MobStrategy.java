package com.mob;

import cn.fly.FlyStrategy;
import com.mob.tools.proguard.PublicMemberKeeper;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class MobStrategy implements PublicMemberKeeper {
    public static void setStrategy(int i) {
        FlyStrategy.setStrategy(i);
    }
}
