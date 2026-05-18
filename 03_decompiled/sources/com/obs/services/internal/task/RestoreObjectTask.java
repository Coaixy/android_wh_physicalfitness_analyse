package com.obs.services.internal.task;

import com.obs.services.AbstractClient;
import com.obs.services.ObsClient;
import com.obs.services.exception.ObsException;
import com.obs.services.model.RestoreObjectRequest;
import com.obs.services.model.RestoreObjectResult;
import com.obs.services.model.TaskCallback;
import com.obs.services.model.TaskProgressListener;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class RestoreObjectTask extends AbstractObsTask {
    protected TaskCallback<RestoreObjectResult, RestoreObjectRequest> callback;
    private RestoreObjectRequest taskRequest;

    public RestoreObjectTask(ObsClient obsClient, String str) {
        super(obsClient, str);
    }

    private void restoreObjects() {
        try {
            RestoreObjectResult restoreObjectV2 = getObsClient().restoreObjectV2(this.taskRequest);
            getProgressStatus().succeedTaskIncrement();
            this.callback.onSuccess(restoreObjectV2);
        } catch (ObsException e) {
            getProgressStatus().failTaskIncrement();
            this.callback.onException(e, this.taskRequest);
        }
        getProgressStatus().execTaskIncrement();
        if (getProgressListener() != null) {
            if (getProgressStatus().getExecTaskNum() % getTaskProgressInterval() == 0) {
                getProgressListener().progressChanged(getProgressStatus());
            }
            if (getProgressStatus().getExecTaskNum() == getProgressStatus().getTotalTaskNum()) {
                getProgressListener().progressChanged(getProgressStatus());
            }
        }
    }

    public TaskCallback<RestoreObjectResult, RestoreObjectRequest> getCallback() {
        return this.callback;
    }

    public RestoreObjectRequest getTaskRequest() {
        return this.taskRequest;
    }

    @Override // java.lang.Runnable
    public void run() {
        restoreObjects();
    }

    public void setCallback(TaskCallback<RestoreObjectResult, RestoreObjectRequest> taskCallback) {
        this.callback = taskCallback;
    }

    public void setTaskRequest(RestoreObjectRequest restoreObjectRequest) {
        this.taskRequest = restoreObjectRequest;
    }

    public RestoreObjectTask(AbstractClient abstractClient, String str, RestoreObjectRequest restoreObjectRequest, TaskCallback<RestoreObjectResult, RestoreObjectRequest> taskCallback) {
        super(abstractClient, str);
        this.taskRequest = restoreObjectRequest;
        this.callback = taskCallback;
    }

    public RestoreObjectTask(AbstractClient abstractClient, String str, RestoreObjectRequest restoreObjectRequest, TaskCallback<RestoreObjectResult, RestoreObjectRequest> taskCallback, TaskProgressListener taskProgressListener, DefaultTaskProgressStatus defaultTaskProgressStatus, int i) {
        super(abstractClient, str, defaultTaskProgressStatus, taskProgressListener, i);
        this.taskRequest = restoreObjectRequest;
        this.callback = taskCallback;
    }
}
