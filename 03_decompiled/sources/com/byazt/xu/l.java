package com.byazt.xu;

import android.os.RemoteException;
import com.byazt.cjq.k;
import com.bytedance.pangle.ZeusPluginStateListener;

@com.byazt.od.st(st = {0, 1, 1862, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l extends ZeusPluginStateListener {
    public final int ix;
    public final k st;

    public l(k kVar, int i) {
        this.st = kVar;
        this.ix = i;
    }

    @Override // com.bytedance.pangle.ZeusPluginStateListener
    public void onStateChangeOnCurThread(String str, int i, Object... objArr) {
        if (i == 5 || i == 7 || i == 6) {
            String str2 = "";
            if (objArr != null) {
                try {
                    if (objArr.length > 0) {
                        str2 = String.valueOf(objArr[0]);
                    }
                } catch (RemoteException unused) {
                    return;
                }
            }
            this.st.st(str, i, str2);
        }
    }

    public int st() {
        return this.ix;
    }
}
