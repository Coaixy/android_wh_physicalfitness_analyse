package com.mob.tools.utils;

import cn.fly.tools.utils.ExecutorDispatcher;
import com.mob.tools.proguard.PublicMemberKeeper;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class ExecutorDispatcher implements PublicMemberKeeper, a {

    /* renamed from: a, reason: collision with root package name */
    private static volatile ExecutorDispatcher f7074a;

    public static abstract class SafeRunnable extends ExecutorDispatcher.SafeRunnable {
    }

    public static a getInstance() {
        if (f7074a == null) {
            synchronized (ExecutorDispatcher.class) {
                try {
                    if (f7074a == null) {
                        f7074a = new ExecutorDispatcher();
                    }
                } finally {
                }
            }
        }
        return f7074a;
    }

    @Override // com.mob.tools.utils.a
    public <T extends SafeRunnable> void executeDelayed(T t, long j) {
        cn.fly.tools.utils.ExecutorDispatcher.getInstance().executeDelayed(t, j);
    }

    @Override // com.mob.tools.utils.a
    public <T extends SafeRunnable> void executeDuctile(T t) {
        cn.fly.tools.utils.ExecutorDispatcher.getInstance().executeDuctile(t);
    }

    @Override // com.mob.tools.utils.a
    public <T extends SafeRunnable> void executeImmediately(T t) {
        cn.fly.tools.utils.ExecutorDispatcher.getInstance().executeImmediately(t);
    }

    @Override // com.mob.tools.utils.a
    public <T extends SafeRunnable> void executeSerial(T t) {
        cn.fly.tools.utils.ExecutorDispatcher.getInstance().executeSerial(t);
    }
}
