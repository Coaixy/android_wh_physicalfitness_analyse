package com.byazt.wax;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.Looper;
import androidx.annotation.Nullable;
import java.util.concurrent.CountDownLatch;

@com.byazt.od.st(st = {0, 1, 201, 169})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class c<SERVICE, RESULT> {
    public final Intent ix;
    public final Context k;
    public final ix<SERVICE, RESULT> l;
    public final CountDownLatch st = new CountDownLatch(1);

    public interface ix<T, RESULT> {
        T ix(IBinder iBinder);

        RESULT st(T t) throws Exception;
    }

    @com.byazt.od.st(st = {0, 1, 201, 529})
    public class st implements ServiceConnection {
        public final ix<SERVICE, RESULT> k;
        public final CountDownLatch l;

        @Nullable
        public SERVICE st;

        public st(CountDownLatch countDownLatch, ix<SERVICE, RESULT> ixVar) {
            this.l = countDownLatch;
            this.k = ixVar;
        }

        @Override // android.content.ServiceConnection
        public void onBindingDied(ComponentName componentName) {
        }

        @Override // android.content.ServiceConnection
        public void onNullBinding(ComponentName componentName) {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            com.byazt.oeb.m.st("ServiceBlockBinder#onServiceConnected ".concat(String.valueOf(componentName)));
            try {
                this.st = this.k.ix(iBinder);
            } catch (Throwable th) {
                try {
                    com.byazt.oeb.m.l("ServiceBlockBinder#onServiceConnected", th);
                    try {
                        this.l.countDown();
                    } catch (Exception e) {
                        com.byazt.oeb.m.st(e);
                    }
                } finally {
                    try {
                        this.l.countDown();
                    } catch (Exception e2) {
                        com.byazt.oeb.m.st(e2);
                    }
                }
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            com.byazt.oeb.m.st("ServiceBlockBinder#onServiceDisconnected".concat(String.valueOf(componentName)));
            try {
                this.l.countDown();
            } catch (Exception e) {
                com.byazt.oeb.m.st(e);
            }
        }
    }

    public c(Context context, Intent intent, ix<SERVICE, RESULT> ixVar) {
        this.k = context;
        this.ix = intent;
        this.l = ixVar;
    }

    public RESULT st() {
        c<SERVICE, RESULT>.st stVar;
        if (Looper.getMainLooper() == Looper.myLooper()) {
            com.byazt.oeb.m.l("Don't do this in ui thread.", null);
            return null;
        }
        try {
            stVar = new st(this.st, this.l);
            this.k.bindService(this.ix, stVar, 1);
            this.st.await();
            try {
                return this.l.st(stVar.st);
            } catch (Throwable th) {
                th = th;
                try {
                    com.byazt.oeb.m.st(th);
                    return null;
                } finally {
                    st(stVar);
                }
            }
        } catch (Throwable th2) {
            th = th2;
            stVar = null;
        }
    }

    private void st(c<SERVICE, RESULT>.st stVar) {
        if (stVar != null) {
            try {
                this.k.unbindService(stVar);
            } catch (Throwable th) {
                com.byazt.oeb.m.st(th);
            }
        }
    }
}
