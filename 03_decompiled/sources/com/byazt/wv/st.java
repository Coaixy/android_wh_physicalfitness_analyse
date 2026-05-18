package com.byazt.wv;

import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;
import com.byazt.hv.v;
import com.byazt.iv.mi;

@com.byazt.od.st(st = {0, 1, 683, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st extends v.st {
    public mi.st ix;
    public Handler st = new Handler(Looper.getMainLooper());

    public st(mi.st stVar) {
        this.ix = stVar;
    }

    @Override // com.byazt.hv.v
    public void ix() throws RemoteException {
        st(new Runnable() { // from class: com.byazt.wv.st.2
            @Override // java.lang.Runnable
            public void run() {
                if (st.this.ix != null) {
                    st.this.ix.onDialogBtnNo();
                }
            }
        });
    }

    @Override // com.byazt.hv.v
    public void l() throws RemoteException {
        st(new Runnable() { // from class: com.byazt.wv.st.3
            @Override // java.lang.Runnable
            public void run() {
                if (st.this.ix != null) {
                    st.this.ix.onDialogCancel();
                }
            }
        });
    }

    @Override // com.byazt.hv.v
    public void st() throws RemoteException {
        st(new Runnable() { // from class: com.byazt.wv.st.1
            @Override // java.lang.Runnable
            public void run() {
                if (st.this.ix != null) {
                    st.this.ix.onDialogBtnYes();
                }
            }
        });
    }

    private void st(Runnable runnable) {
        this.st.post(runnable);
    }
}
