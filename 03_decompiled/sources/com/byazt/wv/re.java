package com.byazt.wv;

import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;
import com.byazt.hv.iy;

@com.byazt.od.st(st = {0, 1, 683, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class re extends iy.st {
    public Handler ix = new Handler(Looper.getMainLooper());
    public volatile com.byazt.sv.st st;

    public re(com.byazt.sv.st stVar) {
        this.st = stVar;
    }

    private Handler k() {
        Handler handler = this.ix;
        if (handler != null) {
            return handler;
        }
        Handler handler2 = new Handler(Looper.getMainLooper());
        this.ix = handler2;
        return handler2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean st(com.byazt.sv.st stVar) {
        return stVar != null;
    }

    @Override // com.byazt.hv.iy
    public void ix(final long j, final long j2, final String str, final String str2) throws RemoteException {
        if (this.st != null) {
            k().post(new Runnable() { // from class: com.byazt.wv.re.3
                @Override // java.lang.Runnable
                public void run() {
                    com.byazt.sv.st stVar = re.this.st;
                    if (re.this.st(stVar)) {
                        stVar.ix(j, j2, str, str2);
                    }
                }
            });
        }
    }

    @Override // com.byazt.hv.iy
    public void l(final long j, final long j2, final String str, final String str2) throws RemoteException {
        if (this.st != null) {
            k().post(new Runnable() { // from class: com.byazt.wv.re.4
                @Override // java.lang.Runnable
                public void run() {
                    com.byazt.sv.st stVar = re.this.st;
                    if (re.this.st(stVar)) {
                        stVar.l(j, j2, str, str2);
                    }
                }
            });
        }
    }

    public void l() {
        this.st = null;
        this.ix = null;
    }

    @Override // com.byazt.hv.iy
    public void st() throws RemoteException {
        if (this.st != null) {
            k().post(new Runnable() { // from class: com.byazt.wv.re.1
                @Override // java.lang.Runnable
                public void run() {
                    com.byazt.sv.st stVar = re.this.st;
                    if (re.this.st(stVar)) {
                        stVar.st();
                    }
                }
            });
        }
    }

    @Override // com.byazt.hv.iy
    public void st(final long j, final long j2, final String str, final String str2) throws RemoteException {
        if (this.st != null) {
            k().post(new Runnable() { // from class: com.byazt.wv.re.2
                @Override // java.lang.Runnable
                public void run() {
                    com.byazt.sv.st stVar = re.this.st;
                    if (re.this.st(stVar)) {
                        stVar.st(j, j2, str, str2);
                    }
                }
            });
        }
    }

    @Override // com.byazt.hv.iy
    public void st(final long j, final String str, final String str2) throws RemoteException {
        if (this.st != null) {
            k().post(new Runnable() { // from class: com.byazt.wv.re.5
                @Override // java.lang.Runnable
                public void run() {
                    com.byazt.sv.st stVar = re.this.st;
                    if (re.this.st(stVar)) {
                        stVar.st(j, str, str2);
                    }
                }
            });
        }
    }

    @Override // com.byazt.hv.iy
    public void st(final String str, final String str2) throws RemoteException {
        if (this.st != null) {
            k().post(new Runnable() { // from class: com.byazt.wv.re.6
                @Override // java.lang.Runnable
                public void run() {
                    com.byazt.sv.st stVar = re.this.st;
                    if (re.this.st(stVar)) {
                        String str3 = str;
                        if (str3 == null) {
                            str3 = "";
                        }
                        String str4 = str2;
                        stVar.st(str3, str4 != null ? str4 : "");
                    }
                }
            });
        }
    }
}
