package com.obs.services.model;

import java.util.concurrent.ConcurrentHashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public interface UploadProgressStatus extends TaskProgressStatus {
    double getAverageSpeed();

    double getInstantaneousSpeed();

    ProgressStatus getTaskStatus(String str);

    ConcurrentHashMap<String, ProgressStatus> getTaskTable();

    long getTotalSize();

    long getTransferredSize();
}
