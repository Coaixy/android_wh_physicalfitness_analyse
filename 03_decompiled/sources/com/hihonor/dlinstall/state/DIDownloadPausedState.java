package com.hihonor.dlinstall.state;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class DIDownloadPausedState extends DIState {
    private final long currSize;
    private final String pkgName;
    private final int taskType;
    private final long totalSize;

    public DIDownloadPausedState(String str, long j, long j2) {
        this.pkgName = str;
        this.currSize = j;
        this.totalSize = j2;
        this.taskType = 0;
    }

    public long getCurrSize() {
        return this.currSize;
    }

    public String getPkgName() {
        return this.pkgName;
    }

    public int getTaskType() {
        return this.taskType;
    }

    public long getTotalSize() {
        return this.totalSize;
    }

    public DIDownloadPausedState(String str, long j, long j2, int i) {
        this.pkgName = str;
        this.currSize = j;
        this.totalSize = j2;
        this.taskType = i;
    }
}
