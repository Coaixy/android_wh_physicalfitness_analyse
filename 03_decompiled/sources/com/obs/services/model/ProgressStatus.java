package com.obs.services.model;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public interface ProgressStatus {
    double getAverageSpeed();

    double getInstantaneousSpeed();

    long getNewlyTransferredBytes();

    long getTotalBytes();

    int getTransferPercentage();

    long getTransferredBytes();
}
