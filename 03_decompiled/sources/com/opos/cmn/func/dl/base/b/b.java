package com.opos.cmn.func.dl.base.b;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class b implements Executor {

    /* renamed from: a, reason: collision with root package name */
    private Handler f7444a = new Handler(Looper.getMainLooper());

    @Override // java.util.concurrent.Executor
    public final void execute(final Runnable runnable) {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            this.f7444a.post(new Runnable() { // from class: com.opos.cmn.func.dl.base.b.b.1
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        runnable.run();
                    } catch (Throwable th) {
                        com.opos.cmn.an.f.a.c("DelegateMain", "uncaughtException", th);
                    }
                }
            });
            return;
        }
        try {
            runnable.run();
        } catch (Throwable th) {
            com.opos.cmn.an.f.a.c("DelegateMain", "uncaughtException", th);
        }
    }
}
