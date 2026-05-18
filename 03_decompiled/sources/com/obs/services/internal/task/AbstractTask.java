package com.obs.services.internal.task;

import com.obs.services.AbstractClient;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public abstract class AbstractTask implements Runnable {
    private String bucketName;
    private AbstractClient obsClient;

    public AbstractTask(AbstractClient abstractClient, String str) {
        this.obsClient = abstractClient;
        this.bucketName = str;
    }

    public String getBucketName() {
        return this.bucketName;
    }

    public AbstractClient getObsClient() {
        return this.obsClient;
    }

    public void setBucketName(String str) {
        this.bucketName = str;
    }

    public void setObsClient(AbstractClient abstractClient) {
        this.obsClient = abstractClient;
    }
}
