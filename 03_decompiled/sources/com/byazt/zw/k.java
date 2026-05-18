package com.byazt.zw;

import android.os.RemoteCallbackList;
import android.os.RemoteException;
import com.byazt.hv.sl;
import java.util.HashMap;

@com.byazt.od.st(st = {0, 1, 1615, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class k extends st {
    public static volatile k ix;
    public static HashMap<String, RemoteCallbackList<sl>> st = new HashMap<>();

    public static k ix() {
        if (ix == null) {
            synchronized (k.class) {
                try {
                    if (ix == null) {
                        ix = new k();
                    }
                } finally {
                }
            }
        }
        return ix;
    }

    @Override // com.byazt.zw.st, com.byazt.hv.ax
    public void st(String str, sl slVar) throws RemoteException {
        if (slVar == null) {
            return;
        }
        RemoteCallbackList<sl> remoteCallbackList = new RemoteCallbackList<>();
        remoteCallbackList.register(slVar);
        st.put(str, remoteCallbackList);
    }

    @Override // com.byazt.zw.st, com.byazt.hv.ax
    public void st(String str, String str2) throws RemoteException {
        RemoteCallbackList<sl> remove = st.remove(str);
        if (remove == null) {
            return;
        }
        int beginBroadcast = remove.beginBroadcast();
        for (int i = 0; i < beginBroadcast; i++) {
            sl broadcastItem = remove.getBroadcastItem(i);
            if (broadcastItem != null) {
                if (str2 == null) {
                    broadcastItem.st();
                } else {
                    broadcastItem.st(str2);
                }
            }
        }
        remove.finishBroadcast();
        remove.kill();
    }
}
