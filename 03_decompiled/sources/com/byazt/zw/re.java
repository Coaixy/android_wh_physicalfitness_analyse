package com.byazt.zw;

import android.os.Bundle;
import android.os.RemoteCallbackList;
import android.os.RemoteException;
import com.byazt.hv.ek;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 1615, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class re extends st {
    public static volatile re ix;
    public static final Map<String, RemoteCallbackList<ek>> st = Collections.synchronizedMap(new HashMap());

    public static re ix() {
        if (ix == null) {
            synchronized (re.class) {
                try {
                    if (ix == null) {
                        ix = new re();
                    }
                } finally {
                }
            }
        }
        return ix;
    }

    private synchronized Bundle k(String str, String str2, Bundle bundle) {
        Bundle bundle2;
        bundle2 = new Bundle();
        try {
            Map<String, RemoteCallbackList<ek>> map = st;
            if (map != null) {
                RemoteCallbackList<ek> remove = "recycleRes".equals(str2) ? map.remove(str) : map.get(str);
                if (remove != null) {
                    int beginBroadcast = remove.beginBroadcast();
                    for (int i = 0; i < beginBroadcast; i++) {
                        try {
                            ek broadcastItem = remove.getBroadcastItem(i);
                            if (broadcastItem != null && "getPlayAgainCondition".equals(str2)) {
                                bundle2 = broadcastItem.st(bundle.getInt("callback_extra_key_next_play_again_count"));
                            }
                        } catch (Throwable unused) {
                        }
                    }
                    remove.finishBroadcast();
                    if ("recycleRes".equals(str2)) {
                        remove.kill();
                    }
                }
            }
        } catch (Throwable unused2) {
        }
        return bundle2;
    }

    @Override // com.byazt.zw.st, com.byazt.hv.ax
    public Bundle l(String str, String str2, Bundle bundle) throws RemoteException {
        return k(str, str2, bundle);
    }

    @Override // com.byazt.zw.st, com.byazt.hv.ax
    public void st(String str, ek ekVar) throws RemoteException {
        RemoteCallbackList<ek> remoteCallbackList = new RemoteCallbackList<>();
        remoteCallbackList.register(ekVar);
        st.put(str, remoteCallbackList);
    }
}
