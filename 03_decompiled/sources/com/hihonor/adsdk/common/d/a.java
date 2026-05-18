package com.hihonor.adsdk.common.d;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class a implements Runnable {
    private final Runnable hnadsd;

    public a(Runnable runnable) {
        this.hnadsd = runnable;
    }

    public Runnable hnadsa() {
        return this.hnadsd;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.hnadsd.run();
        } catch (Exception e) {
            com.hihonor.adsdk.common.b.b.hnadse("ExceptionCatchingRunnable", "run error msg:" + e.getMessage(), new Object[0]);
        }
    }
}
