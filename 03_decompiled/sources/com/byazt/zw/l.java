package com.byazt.zw;

import android.os.RemoteCallbackList;
import android.os.RemoteException;
import com.byazt.hv.v;
import java.util.HashMap;

@com.byazt.od.st(st = {0, 1, 1615, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l extends st {
    public static volatile l ix;
    public static HashMap<String, RemoteCallbackList<v>> st = new HashMap<>();

    public static l ix() {
        if (ix == null) {
            synchronized (l.class) {
                try {
                    if (ix == null) {
                        ix = new l();
                    }
                } finally {
                }
            }
        }
        return ix;
    }

    @Override // com.byazt.zw.st, com.byazt.hv.ax
    public void st(String str, v vVar) throws RemoteException {
        if (vVar == null) {
            return;
        }
        RemoteCallbackList<v> remoteCallbackList = new RemoteCallbackList<>();
        remoteCallbackList.register(vVar);
        st.put(str, remoteCallbackList);
    }

    @Override // com.byazt.zw.st, com.byazt.hv.ax
    public void st(String str, int i) throws RemoteException {
        RemoteCallbackList<v> remove = st.remove(str);
        if (remove == null) {
            return;
        }
        int beginBroadcast = remove.beginBroadcast();
        for (int i2 = 0; i2 < beginBroadcast; i2++) {
            v broadcastItem = remove.getBroadcastItem(i2);
            if (broadcastItem != null) {
                if (i == 1) {
                    broadcastItem.st();
                } else if (i == 2) {
                    broadcastItem.ix();
                } else if (i != 3) {
                    broadcastItem.l();
                } else {
                    broadcastItem.l();
                }
            }
        }
        remove.finishBroadcast();
        remove.kill();
    }
}
