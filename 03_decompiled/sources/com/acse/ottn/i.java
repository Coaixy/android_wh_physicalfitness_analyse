package com.acse.ottn;

import android.os.Handler;
import android.os.Looper;
import com.acse.ottn.io.reactivex.annotations.NonNull;
import com.acse.ottn.io.reactivex.schedulers.Schedulers;
import java.util.concurrent.Executor;
import rx.Scheduler;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class i implements Executor {
    public static i c;
    public final Handler b = new Handler(Looper.myLooper());

    /* renamed from: a, reason: collision with root package name */
    public final Scheduler f2010a = Schedulers.from(this);

    public static synchronized Scheduler a() {
        Scheduler scheduler;
        synchronized (i.class) {
            try {
                if (c == null) {
                    c = new i();
                }
                scheduler = c.f2010a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return scheduler;
    }

    @Override // java.util.concurrent.Executor
    public void execute(@NonNull Runnable runnable) {
        this.b.post(runnable);
    }
}
