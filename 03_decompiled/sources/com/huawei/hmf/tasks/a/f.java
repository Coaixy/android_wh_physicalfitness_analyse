package com.huawei.hmf.tasks.a;

import com.huawei.hmf.tasks.ExecuteResult;
import com.huawei.hmf.tasks.OnFailureListener;
import com.huawei.hmf.tasks.Task;
import java.util.concurrent.Executor;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class f<TResult> implements ExecuteResult<TResult> {

    /* renamed from: a, reason: collision with root package name */
    public OnFailureListener f5274a;
    public Executor b;
    public final Object c = new Object();

    public class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Task f5275a;

        public a(Task task) {
            this.f5275a = task;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (f.this.c) {
                try {
                    OnFailureListener onFailureListener = f.this.f5274a;
                    if (onFailureListener != null) {
                        onFailureListener.onFailure(this.f5275a.getException());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public f(Executor executor, OnFailureListener onFailureListener) {
        this.f5274a = onFailureListener;
        this.b = executor;
    }

    @Override // com.huawei.hmf.tasks.ExecuteResult
    public void cancel() {
        synchronized (this.c) {
            this.f5274a = null;
        }
    }

    @Override // com.huawei.hmf.tasks.ExecuteResult
    public final void onComplete(Task<TResult> task) {
        if (task.isSuccessful() || ((i) task).c) {
            return;
        }
        this.b.execute(new a(task));
    }
}
