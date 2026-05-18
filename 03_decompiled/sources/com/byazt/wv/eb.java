package com.byazt.wv;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;
import com.byazt.hd.ax;
import com.byazt.hv.e;
import com.byazt.hv.z;
import com.tencent.smtt.sdk.TbsListener;

@com.byazt.od.st(st = {0, 1, 683, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class eb extends e.st {
    public Handler ix = new Handler(Looper.getMainLooper());
    public com.byazt.ro.st st;

    public eb(com.byazt.ro.st stVar) {
        this.st = stVar;
    }

    private void dm() {
        this.st = null;
        this.ix = null;
    }

    private Handler lg() {
        Handler handler = this.ix;
        if (handler != null) {
            return handler;
        }
        Handler handler2 = new Handler(Looper.getMainLooper());
        this.ix = handler2;
        return handler2;
    }

    @Override // com.byazt.hv.e
    public void eb() throws RemoteException {
        lg().post(new Runnable() { // from class: com.byazt.wv.eb.5
            @Override // java.lang.Runnable
            public void run() {
                com.byazt.ro.st stVar = eb.this.st;
                if (stVar != null) {
                    stVar.k();
                }
            }
        });
    }

    @Override // com.byazt.hv.e
    public void ix() throws RemoteException {
        lg().post(new Runnable() { // from class: com.byazt.wv.eb.2
            @Override // java.lang.Runnable
            public void run() {
                com.byazt.ro.st stVar = eb.this.st;
                if (stVar != null) {
                    stVar.st();
                }
            }
        });
    }

    @Override // com.byazt.hv.e
    public void k() throws RemoteException {
        lg().post(new Runnable() { // from class: com.byazt.wv.eb.4
            @Override // java.lang.Runnable
            public void run() {
                com.byazt.ro.st stVar = eb.this.st;
                if (stVar != null) {
                    stVar.l();
                }
            }
        });
    }

    @Override // com.byazt.hv.e
    public void l() throws RemoteException {
        lg().post(new Runnable() { // from class: com.byazt.wv.eb.3
            @Override // java.lang.Runnable
            public void run() {
                com.byazt.ro.st stVar = eb.this.st;
                if (stVar != null) {
                    stVar.ix();
                }
            }
        });
    }

    @Override // com.byazt.hv.e
    public void re() throws RemoteException {
        lg().post(new Runnable() { // from class: com.byazt.wv.eb.6
            @Override // java.lang.Runnable
            public void run() {
                com.byazt.ro.st stVar = eb.this.st;
                if (stVar != null) {
                    stVar.eb();
                }
            }
        });
    }

    @Override // com.byazt.hv.e
    public void st() throws RemoteException {
        dm();
    }

    @Override // com.byazt.hv.e
    public void st(final Bundle bundle) throws RemoteException {
        lg().post(new Runnable() { // from class: com.byazt.wv.eb.1
            @Override // java.lang.Runnable
            public void run() {
                com.byazt.ro.st stVar = eb.this.st;
                if (stVar != null) {
                    stVar.st(bundle);
                }
            }
        });
    }

    @Override // com.byazt.hv.e
    public void st(final boolean z, final int i, final String str, final int i2, final String str2) throws RemoteException {
        lg().post(new Runnable() { // from class: com.byazt.wv.eb.7
            @Override // java.lang.Runnable
            public void run() {
                com.byazt.ro.st stVar = eb.this.st;
                if (stVar != null) {
                    stVar.st(z, i, str, i2, str2);
                }
            }
        });
    }

    @Override // com.byazt.hv.e
    public void st(final boolean z, final int i, final Bundle bundle) {
        lg().post(new Runnable() { // from class: com.byazt.wv.eb.8
            @Override // java.lang.Runnable
            public void run() {
                com.byazt.ro.st stVar = eb.this.st;
                if (stVar == null || z.k < 4400) {
                    return;
                }
                try {
                    stVar.st(z, i, bundle);
                } catch (AbstractMethodError unused) {
                    ax.k("RewardVideoListenerImpl", "onRewardArrived 未实现！");
                }
            }
        });
    }
}
