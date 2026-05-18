package com.obs.services.internal;

import com.obs.services.internal.ProgressManager;
import com.obs.services.model.ProgressStatus;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class DefaultProgressStatus implements ProgressStatus {
    private List<ProgressManager.BytesUnit> instantaneousBytes;
    private long instantaneousSpeed;
    private final long intervalMilliseconds;
    private final long newlyTransferredBytes;
    private final long totalBytes;
    private final long totalMilliseconds;
    private final long transferredBytes;

    public DefaultProgressStatus(long j, long j2, long j3, long j4, long j5) {
        this.newlyTransferredBytes = j;
        this.transferredBytes = j2;
        this.totalBytes = j3;
        this.intervalMilliseconds = j4;
        this.totalMilliseconds = j5;
    }

    @Override // com.obs.services.model.ProgressStatus
    public double getAverageSpeed() {
        long j = this.totalMilliseconds;
        if (j <= 0) {
            return -1.0d;
        }
        return (this.transferredBytes * 1000.0d) / j;
    }

    @Override // com.obs.services.model.ProgressStatus
    public double getInstantaneousSpeed() {
        if (this.intervalMilliseconds <= 0) {
            return -1.0d;
        }
        return this.instantaneousSpeed;
    }

    @Override // com.obs.services.model.ProgressStatus
    public long getNewlyTransferredBytes() {
        return this.newlyTransferredBytes;
    }

    @Deprecated
    public double getOldInstantaneousSpeed() {
        List<ProgressManager.BytesUnit> list = this.instantaneousBytes;
        long j = 0;
        if (list != null) {
            Iterator<ProgressManager.BytesUnit> it = list.iterator();
            while (it.hasNext()) {
                j += it.next().bytes;
            }
            return j;
        }
        long j2 = this.intervalMilliseconds;
        if (j2 <= 0) {
            return -1.0d;
        }
        return (this.newlyTransferredBytes * 1000.0d) / j2;
    }

    @Override // com.obs.services.model.ProgressStatus
    public long getTotalBytes() {
        return this.totalBytes;
    }

    @Override // com.obs.services.model.ProgressStatus
    public int getTransferPercentage() {
        long j = this.totalBytes;
        if (j < 0) {
            return -1;
        }
        if (j == 0) {
            return 100;
        }
        return (int) ((this.transferredBytes * 100) / j);
    }

    @Override // com.obs.services.model.ProgressStatus
    public long getTransferredBytes() {
        return this.transferredBytes;
    }

    @Deprecated
    public void setInstantaneousBytes(List<ProgressManager.BytesUnit> list) {
        this.instantaneousBytes = list;
    }

    public void setInstantaneousSpeed(long j) {
        this.instantaneousSpeed = j;
    }
}
