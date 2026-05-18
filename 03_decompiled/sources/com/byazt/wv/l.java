package com.byazt.wv;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;
import com.byazt.hv.t;

@com.byazt.od.st(st = {0, 1, 683, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l extends t.st {
    public Handler ix = new Handler(Looper.getMainLooper());
    public com.byazt.vj.st st;

    public l(com.byazt.vj.st stVar) {
        this.st = stVar;
    }

    private Handler dm() {
        Handler handler = this.ix;
        if (handler != null) {
            return handler;
        }
        Handler handler2 = new Handler(Looper.getMainLooper());
        this.ix = handler2;
        return handler2;
    }

    private void mi() {
        this.st = null;
        this.ix = null;
    }

    @Override // com.byazt.hv.t
    public void eb() throws RemoteException {
        dm().post(new Runnable() { // from class: com.byazt.wv.l.5
            @Override // java.lang.Runnable
            public void run() {
                com.byazt.vj.st stVar = l.this.st;
                if (stVar != null) {
                    stVar.k();
                }
            }
        });
    }

    @Override // com.byazt.hv.t
    public void ix() throws RemoteException {
        dm().post(new Runnable() { // from class: com.byazt.wv.l.2
            @Override // java.lang.Runnable
            public void run() {
                com.byazt.vj.st stVar = l.this.st;
                if (stVar != null) {
                    stVar.st();
                }
            }
        });
    }

    @Override // com.byazt.hv.t
    public void k() throws RemoteException {
        dm().post(new Runnable() { // from class: com.byazt.wv.l.4
            @Override // java.lang.Runnable
            public void run() {
                com.byazt.vj.st stVar = l.this.st;
                if (stVar != null) {
                    stVar.l();
                }
            }
        });
    }

    @Override // com.byazt.hv.t
    public void l() throws RemoteException {
        dm().post(new Runnable() { // from class: com.byazt.wv.l.3
            @Override // java.lang.Runnable
            public void run() {
                com.byazt.vj.st stVar = l.this.st;
                if (stVar != null) {
                    stVar.ix();
                }
            }
        });
    }

    @Override // com.byazt.hv.t
    public void st() throws RemoteException {
        mi();
    }

    @Override // com.byazt.hv.t
    public void st(final Bundle bundle) throws RemoteException {
        dm().post(new Runnable() { // from class: com.byazt.wv.l.1
            @Override // java.lang.Runnable
            public void run() {
                com.byazt.vj.st stVar = l.this.st;
                if (stVar != null) {
                    stVar.st(bundle);
                }
            }
        });
    }
}
