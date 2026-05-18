package androidx.work.impl.utils.taskexecutor;

import java.util.concurrent.Executor;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public interface SerialExecutor extends Executor {
    boolean hasPendingTasks();
}
