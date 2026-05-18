package com.obs.services.internal;

import com.obs.services.model.ProgressListener;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class SimpleProgressManager extends ProgressManager {
    protected long currentSecondBytes;
    protected long lastSecondBytes;
    protected long lastSwapTimeStamp;
    protected long newlyTransferredBytes;
    protected long transferredBytes;

    public SimpleProgressManager(long j, long j2, ProgressListener progressListener, long j3) {
        super(j, progressListener, j3);
        this.lastSecondBytes = -1L;
        this.lastSwapTimeStamp = System.currentTimeMillis();
        this.transferredBytes = j2 < 0 ? 0L : j2;
    }

    @Override // com.obs.services.internal.ProgressManager
    public void doProgressChanged(int i) {
        long j = i;
        this.transferredBytes += j;
        this.newlyTransferredBytes += j;
        long currentTimeMillis = System.currentTimeMillis();
        long j2 = currentTimeMillis - this.lastSwapTimeStamp;
        long j3 = this.currentSecondBytes + j;
        this.currentSecondBytes = j3;
        if (j2 > 1000) {
            this.lastSecondBytes = (long) (j3 / (j2 / 1000.0d));
            this.currentSecondBytes = 0L;
            this.lastSwapTimeStamp = currentTimeMillis;
        }
        long j4 = this.newlyTransferredBytes;
        if (j4 >= this.intervalBytes) {
            long j5 = this.transferredBytes;
            long j6 = this.totalBytes;
            if (j5 < j6 || j6 == -1) {
                DefaultProgressStatus defaultProgressStatus = new DefaultProgressStatus(j4, j5, j6, currentTimeMillis - this.lastCheckpoint, currentTimeMillis - this.startCheckpoint);
                defaultProgressStatus.setInstantaneousSpeed(this.lastSecondBytes);
                this.progressListener.progressChanged(defaultProgressStatus);
                this.newlyTransferredBytes = 0L;
                this.lastCheckpoint = currentTimeMillis;
            }
        }
    }

    @Override // com.obs.services.internal.ProgressManager
    public void progressEnd() {
        if (this.progressListener == null) {
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        this.progressListener.progressChanged(new DefaultProgressStatus(this.newlyTransferredBytes, this.transferredBytes, this.totalBytes, currentTimeMillis - this.lastCheckpoint, currentTimeMillis - this.startCheckpoint));
    }
}
