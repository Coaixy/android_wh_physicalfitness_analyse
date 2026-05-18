package com.igexin.base.scheduler;

import com.igexin.base.scheduler.BaseTask;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public interface c<T extends BaseTask> {
    void execute(T t);

    void submit(T t);
}
