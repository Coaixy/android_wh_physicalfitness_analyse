package com.mob.tools.utils;

import com.mob.tools.proguard.PublicMemberKeeper;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class FileLocker implements PublicMemberKeeper {

    /* renamed from: a, reason: collision with root package name */
    private final cn.fly.tools.utils.FileLocker f7075a = new cn.fly.tools.utils.FileLocker();

    public synchronized boolean lock(boolean z) {
        return this.f7075a.lock(z);
    }

    public synchronized void release() {
        this.f7075a.release();
    }

    public synchronized void setLockFile(String str) {
        this.f7075a.setLockFile(str);
    }

    public synchronized void unlock() {
        this.f7075a.unlock();
    }

    public synchronized boolean lock(boolean z, long j, long j2) {
        return this.f7075a.lock(z, j, j2);
    }

    public synchronized void lock(Runnable runnable, boolean z) {
        this.f7075a.lock(runnable, z);
    }
}
