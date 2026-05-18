package com.hihonor.hianalytics.hnha;

import com.hihonor.hianalytics.util.SystemUtils;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class s3 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private final Runnable f5123a;

    public s3(Runnable runnable) {
        this.f5123a = runnable;
    }

    @Override // java.lang.Runnable
    public void run() {
        Runnable runnable = this.f5123a;
        if (runnable == null) {
            j2.c("TaskThread", "InnerTaskNew realTask null");
            return;
        }
        try {
            runnable.run();
        } catch (Throwable th) {
            j2.e("TaskThread", "InnerTaskNew error has happened,error=%s", SystemUtils.getDesensitizedException(th));
        }
    }
}
