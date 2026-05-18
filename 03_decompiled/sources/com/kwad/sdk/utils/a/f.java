package com.kwad.sdk.utils.a;

import java.util.concurrent.Executor;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class f implements Executor {
    private Runnable brB;
    private Runnable brC;

    private Runnable d(final Runnable runnable) {
        return new Runnable() { // from class: com.kwad.sdk.utils.a.f.1
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    runnable.run();
                } finally {
                    f.this.scheduleNext();
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void scheduleNext() {
        Runnable runnable = this.brC;
        this.brB = runnable;
        this.brC = null;
        if (runnable != null) {
            d.getExecutor().execute(this.brB);
        }
    }

    @Override // java.util.concurrent.Executor
    public final synchronized void execute(Runnable runnable) {
        if (this.brB == null) {
            this.brB = d(runnable);
            d.getExecutor().execute(this.brB);
        } else {
            if (this.brC == null) {
                this.brC = d(runnable);
            }
        }
    }
}
