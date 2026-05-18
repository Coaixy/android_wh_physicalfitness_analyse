package com.byazt.wv;

import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;
import com.byazt.hv.sl;
import com.byazt.iv.dm;

@com.byazt.od.st(st = {0, 1, 683, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix extends sl.st {
    public dm.st ix;
    public Handler st = new Handler(Looper.getMainLooper());

    public ix(dm.st stVar) {
        this.ix = stVar;
    }

    @Override // com.byazt.hv.sl
    public void st() throws RemoteException {
        st(new Runnable() { // from class: com.byazt.wv.ix.1
            @Override // java.lang.Runnable
            public void run() {
                if (ix.this.ix != null) {
                    ix.this.ix.onGranted();
                }
            }
        });
    }

    @Override // com.byazt.hv.sl
    public void st(final String str) throws RemoteException {
        st(new Runnable() { // from class: com.byazt.wv.ix.2
            @Override // java.lang.Runnable
            public void run() {
                if (ix.this.ix != null) {
                    ix.this.ix.onDenied(str);
                }
            }
        });
    }

    private void st(Runnable runnable) {
        if (this.st == null) {
            this.st = new Handler(Looper.getMainLooper());
        }
        this.st.post(runnable);
    }
}
