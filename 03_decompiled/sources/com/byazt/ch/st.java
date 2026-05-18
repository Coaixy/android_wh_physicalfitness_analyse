package com.byazt.ch;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import com.byazt.hd.ax;
import com.byazt.hv.m;
import com.byazt.zw.eb;
import com.byazt.zw.ix;
import com.byazt.zw.k;
import com.byazt.zw.l;
import com.byazt.zw.mi;
import com.byazt.zw.re;
import java.util.concurrent.CountDownLatch;

@com.byazt.od.st(st = {0, 1, 792, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class st {
    public static volatile st l;
    public m ix;
    public CountDownLatch k;
    public Context st;
    public final Object eb = new Object();
    public long re = 0;
    public ServiceConnection mi = new ServiceConnection() { // from class: com.byazt.ch.st.1
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            st.this.ix = m.st.st(iBinder);
            try {
                st.this.ix.asBinder().linkToDeath(st.this.dm, 0);
            } catch (RemoteException e) {
                ax.l("MultiProcess", "onServiceConnected throws :", e);
            }
            st.this.k.countDown();
            System.currentTimeMillis();
            long unused = st.this.re;
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            ax.st("MultiProcess", "BinderPool......onServiceDisconnected");
        }
    };
    public IBinder.DeathRecipient dm = new IBinder.DeathRecipient() { // from class: com.byazt.ch.st.2
        @Override // android.os.IBinder.DeathRecipient
        public void binderDied() {
            ax.ix("MultiProcess", "binder died.");
            st.this.ix.asBinder().unlinkToDeath(st.this.dm, 0);
            st.this.ix = null;
            st.this.st();
        }
    };

    @com.byazt.od.st(st = {0, 1, 792, 230})
    /* renamed from: com.byazt.ch.st$st, reason: collision with other inner class name */
    public static class BinderC0135st extends m.st {
        @Override // com.byazt.hv.m
        public IBinder st(int i) throws RemoteException {
            if (i == 0) {
                return mi.ix();
            }
            if (i == 1) {
                return eb.ix();
            }
            if (i == 2) {
                return l.ix();
            }
            if (i == 3) {
                return ix.ix();
            }
            if (i == 4) {
                return k.ix();
            }
            if (i != 5) {
                return null;
            }
            return re.ix();
        }
    }

    private st(Context context) {
        this.st = context.getApplicationContext();
        st();
    }

    public static st st(Context context) {
        if (l == null) {
            synchronized (st.class) {
                try {
                    if (l == null) {
                        l = new st(context);
                    }
                } finally {
                }
            }
        }
        return l;
    }

    public IBinder st(int i) {
        try {
            m mVar = this.ix;
            if (mVar != null) {
                return mVar.st(i);
            }
            return null;
        } catch (RemoteException e) {
            ax.st(e);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void st() {
        ax.st("MultiProcess", "BinderPool......connectBinderPoolService");
        this.k = new CountDownLatch(1);
        try {
            this.st.bindService(new Intent(this.st, (Class<?>) BinderPoolService.class), this.mi, 1);
            this.re = System.currentTimeMillis();
            this.k.await();
        } catch (Exception e) {
            ax.l("MultiProcess", "connectBinderPoolService throws: ", e);
        }
    }
}
