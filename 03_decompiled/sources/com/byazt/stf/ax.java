package com.byazt.stf;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.SparseArray;
import com.byazt.juy.CSJIndependentProcessDownloadService;
import com.byazt.juy.lg;
import com.byazt.yon.DownloadTask;
import com.tencent.smtt.sdk.TbsListener;
import java.util.Iterator;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 314, TbsListener.ErrorCode.DEXOAT_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ax extends com.byazt.juy.st implements ServiceConnection {
    public static final String eb = "ax";
    public int dm = -1;
    public com.byazt.juy.ax mi;
    public com.byazt.juy.lg re;

    private void mi() {
        SparseArray<List<DownloadTask>> clone;
        try {
            synchronized (this.st) {
                clone = this.st.clone();
                this.st.clear();
            }
            if (clone == null || clone.size() <= 0 || com.byazt.juy.l.ab() == null) {
                return;
            }
            for (int i = 0; i < clone.size(); i++) {
                List<DownloadTask> list = clone.get(clone.keyAt(i));
                if (list != null) {
                    Iterator<DownloadTask> it = list.iterator();
                    while (it.hasNext()) {
                        try {
                            this.re.st(com.byazt.eox.mi.st(it.next()));
                        } catch (RemoteException e) {
                            com.byazt.hd.ax.st(e);
                        }
                    }
                }
            }
        } catch (Throwable th) {
            com.byazt.vej.st.ix(eb, "resumePendingTaskForIndependent failed", th);
        }
    }

    @Override // com.byazt.juy.st, com.byazt.juy.ek
    public void ix(DownloadTask downloadTask) {
        if (downloadTask == null) {
            return;
        }
        String str = eb;
        StringBuilder sb = new StringBuilder("tryDownload aidlService == null:");
        sb.append(this.re == null);
        com.byazt.vej.st.ix(str, sb.toString());
        if (this.re == null) {
            st(downloadTask);
            startService(com.byazt.juy.l.zw(), this);
            return;
        }
        mi();
        try {
            this.re.st(com.byazt.eox.mi.st(downloadTask));
        } catch (RemoteException e) {
            com.byazt.hd.ax.st(e);
        }
    }

    @Override // com.byazt.juy.st, com.byazt.juy.ek
    public void l(DownloadTask downloadTask) {
        if (downloadTask == null) {
            return;
        }
        com.byazt.juy.k.st().st(downloadTask.getDownloadId(), true);
        st ab = com.byazt.juy.l.ab();
        if (ab != null) {
            ab.st(downloadTask);
        }
    }

    @Override // android.content.ServiceConnection
    public void onBindingDied(ComponentName componentName) {
        this.re = null;
        com.byazt.juy.ax axVar = this.mi;
        if (axVar != null) {
            axVar.dm();
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        String str = eb;
        com.byazt.vej.st.ix(str, "onServiceConnected ");
        this.re = lg.st.st(iBinder);
        com.byazt.juy.ax axVar = this.mi;
        if (axVar != null) {
            axVar.st(iBinder);
        }
        StringBuilder sb = new StringBuilder("onServiceConnected aidlService!=null");
        sb.append(this.re != null);
        sb.append(" pendingTasks.size:");
        sb.append(this.st.size());
        com.byazt.vej.st.ix(str, sb.toString());
        if (this.re != null) {
            com.byazt.juy.k.st().ix();
            this.ix = true;
            this.k = false;
            int i = this.dm;
            if (i != -1) {
                try {
                    this.re.sl(i);
                } catch (RemoteException e) {
                    com.byazt.hd.ax.st(e);
                }
            }
            if (this.re != null) {
                mi();
            }
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        com.byazt.vej.st.ix(eb, "onServiceDisconnected ");
        this.re = null;
        this.ix = false;
        com.byazt.juy.ax axVar = this.mi;
        if (axVar != null) {
            axVar.dm();
        }
    }

    @Override // com.byazt.juy.st, com.byazt.juy.ek
    public IBinder st(Intent intent) {
        if (intent != null && intent.getBooleanExtra("fix_downloader_db_sigbus", false)) {
            com.byazt.hd.ax.ix(eb, "downloader process sync database on main process!");
            com.byazt.ytr.st.st("fix_sigbus_downloader_db", true);
        }
        com.byazt.vej.st.ix(eb, "onBind IndependentDownloadBinder");
        return new t();
    }

    @Override // com.byazt.juy.st
    public void startService(Context context, ServiceConnection serviceConnection) {
        try {
            com.byazt.vej.st.ix(eb, "bindService");
            Intent intent = new Intent(context, (Class<?>) CSJIndependentProcessDownloadService.class);
            if (com.byazt.eox.re.st()) {
                intent.putExtra("fix_downloader_db_sigbus", com.byazt.ytr.st.l().st("fix_sigbus_downloader_db"));
            }
            if (serviceConnection != null) {
                context.bindService(intent, serviceConnection, 1);
            }
            context.startService(intent);
        } catch (Throwable th) {
            com.byazt.hd.ax.st(th);
        }
    }

    @Override // com.byazt.juy.st
    public void stopService(Context context, ServiceConnection serviceConnection) {
        com.byazt.vej.st.ix(eb, "stopService");
        this.ix = false;
        Intent intent = new Intent(context, (Class<?>) CSJIndependentProcessDownloadService.class);
        if (serviceConnection != null) {
            context.unbindService(serviceConnection);
        }
        context.stopService(intent);
    }

    @Override // com.byazt.juy.st, com.byazt.juy.ek
    public void st(com.byazt.juy.ax axVar) {
        this.mi = axVar;
    }

    @Override // com.byazt.juy.st, com.byazt.juy.ek
    public void st(int i) {
        com.byazt.juy.lg lgVar = this.re;
        if (lgVar == null) {
            this.dm = i;
            return;
        }
        try {
            lgVar.sl(i);
        } catch (RemoteException e) {
            com.byazt.hd.ax.st(e);
        }
    }

    @Override // com.byazt.juy.st, com.byazt.juy.ek
    public void startService() {
        if (this.re == null) {
            startService(com.byazt.juy.l.zw(), this);
        }
    }
}
