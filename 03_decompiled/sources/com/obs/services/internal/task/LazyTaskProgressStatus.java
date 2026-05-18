package com.obs.services.internal.task;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class LazyTaskProgressStatus extends DefaultTaskProgressStatus {
    @Override // com.obs.services.internal.task.DefaultTaskProgressStatus
    public void execTaskIncrement() {
    }

    @Override // com.obs.services.internal.task.DefaultTaskProgressStatus
    public void failTaskIncrement() {
    }

    @Override // com.obs.services.internal.task.DefaultTaskProgressStatus, com.obs.services.model.TaskProgressStatus
    public int getExecPercentage() {
        return -1;
    }

    @Override // com.obs.services.internal.task.DefaultTaskProgressStatus, com.obs.services.model.TaskProgressStatus
    public int getExecTaskNum() {
        return -1;
    }

    @Override // com.obs.services.internal.task.DefaultTaskProgressStatus, com.obs.services.model.TaskProgressStatus
    public int getFailTaskNum() {
        return -1;
    }

    @Override // com.obs.services.internal.task.DefaultTaskProgressStatus, com.obs.services.model.TaskProgressStatus
    public int getSucceedTaskNum() {
        return -1;
    }

    @Override // com.obs.services.internal.task.DefaultTaskProgressStatus, com.obs.services.model.TaskProgressStatus
    public int getTotalTaskNum() {
        return -1;
    }

    @Override // com.obs.services.internal.task.DefaultTaskProgressStatus
    public void setTotalTaskNum(int i) {
    }

    @Override // com.obs.services.internal.task.DefaultTaskProgressStatus
    public void succeedTaskIncrement() {
    }
}
