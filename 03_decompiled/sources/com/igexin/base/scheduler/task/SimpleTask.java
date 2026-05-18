package com.igexin.base.scheduler.task;

import com.igexin.base.api.GTSchedulerManager;
import com.igexin.base.scheduler.BaseTask;
import java.util.concurrent.TimeUnit;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public abstract class SimpleTask extends BaseTask {
    public SimpleTask() {
        super(0L, TimeUnit.MILLISECONDS);
        setTaskLevel(GTSchedulerManager.TASKLEVEL.LEVEL_DEFAULT);
    }
}
