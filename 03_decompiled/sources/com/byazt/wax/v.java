package com.byazt.wax;

import android.os.Bundle;
import android.os.RemoteException;
import com.byazt.zj.st;

@com.byazt.od.st(st = {0, 1, 201, 98})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class v extends st.AbstractBinderC0332st {
    public volatile boolean st = false;

    @Override // com.byazt.zj.st
    public void st(int i, long j, boolean z, float f, double d, String str) throws RemoteException {
    }

    @Override // com.byazt.zj.st
    public void st(int i, Bundle bundle) throws RemoteException {
        if (i != 0 || bundle == null) {
            return;
        }
        this.st = bundle.getBoolean("oa_id_limit_state");
    }

    public boolean st() {
        return this.st;
    }
}
