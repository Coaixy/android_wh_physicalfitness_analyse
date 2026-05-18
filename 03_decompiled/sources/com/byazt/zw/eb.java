package com.byazt.zw;

import android.os.Bundle;
import android.os.RemoteCallbackList;
import android.os.RemoteException;
import com.byazt.hd.ax;
import com.byazt.hv.t;
import com.tencent.smtt.sdk.TbsListener;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 1615, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class eb extends st {
    public static volatile eb ix;
    public static Map<String, RemoteCallbackList<t>> st = Collections.synchronizedMap(new HashMap());

    public static eb ix() {
        if (ix == null) {
            synchronized (eb.class) {
                try {
                    if (ix == null) {
                        ix = new eb();
                    }
                } finally {
                }
            }
        }
        return ix;
    }

    private synchronized void k(String str, String str2, Bundle bundle) {
        try {
            if (st != null) {
                RemoteCallbackList<t> remove = "recycleRes".equals(str2) ? st.remove(str) : st.get(str);
                if (remove != null) {
                    int beginBroadcast = remove.beginBroadcast();
                    for (int i = 0; i < beginBroadcast; i++) {
                        try {
                            t broadcastItem = remove.getBroadcastItem(i);
                            if (broadcastItem != null) {
                                if ("onAdShow".equals(str2)) {
                                    broadcastItem.st(bundle);
                                } else if ("onAdClose".equals(str2)) {
                                    broadcastItem.l();
                                } else if ("onVideoComplete".equals(str2)) {
                                    broadcastItem.k();
                                } else if ("onSkippedVideo".equals(str2)) {
                                    broadcastItem.eb();
                                } else if ("onAdVideoBarClick".equals(str2)) {
                                    broadcastItem.ix();
                                } else if ("recycleRes".equals(str2)) {
                                    broadcastItem.st();
                                }
                            }
                        } catch (Throwable th) {
                            ax.l("MultiProcess", "fullScreen2 method " + str2 + " throws Exception :", th);
                        }
                    }
                    remove.finishBroadcast();
                    if ("recycleRes".equals(str2)) {
                        remove.kill();
                    }
                }
            }
        } catch (Throwable th2) {
            ax.l("MultiProcess", "fullScreen1 method " + str2 + " throws Exception :", th2);
        }
    }

    @Override // com.byazt.zw.st, com.byazt.hv.ax
    public synchronized void st(String str, t tVar) throws RemoteException {
        RemoteCallbackList<t> remoteCallbackList = new RemoteCallbackList<>();
        remoteCallbackList.register(tVar);
        st.put(str, remoteCallbackList);
    }

    @Override // com.byazt.zw.st, com.byazt.hv.ax
    public void ix(String str, String str2, Bundle bundle) throws RemoteException {
        k(str, str2, bundle);
    }
}
