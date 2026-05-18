package com.byazt.xu;

import android.os.RemoteException;
import com.byazt.cjq.k;
import com.byazt.cjq.t;

@com.byazt.od.st(st = {0, 1, 1862, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix extends k.st {
    public final t st;

    public ix(t tVar) {
        this.st = tVar;
    }

    @Override // com.byazt.cjq.k
    public void st(String str, int i, String str2) throws RemoteException {
        t tVar = this.st;
        if (tVar != null) {
            tVar.st(str, i, str2);
        }
    }
}
