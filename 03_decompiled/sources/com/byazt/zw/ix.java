package com.byazt.zw;

import android.os.RemoteCallbackList;
import android.os.RemoteException;
import com.byazt.hd.ax;
import com.byazt.hv.iy;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 1615, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix extends st {
    public static volatile ix ix;
    public static Map<String, RemoteCallbackList<iy>> st = Collections.synchronizedMap(new HashMap());

    public static ix ix() {
        if (ix == null) {
            synchronized (ix.class) {
                try {
                    if (ix == null) {
                        ix = new ix();
                    }
                } finally {
                }
            }
        }
        return ix;
    }

    @Override // com.byazt.zw.st, com.byazt.hv.ax
    public void st(String str, iy iyVar) throws RemoteException {
        RemoteCallbackList<iy> remoteCallbackList = st.get(str);
        if (remoteCallbackList == null) {
            remoteCallbackList = new RemoteCallbackList<>();
        }
        remoteCallbackList.register(iyVar);
        st.put(str, remoteCallbackList);
        ax.k("DMLibManager", "aidl registerTTAppDownloadListener, materialMd5:".concat(String.valueOf(str)));
        ax.k("DMLibManager", "aidl registerTTAppDownloadListener, mListenerMap size:" + st.size());
    }

    @Override // com.byazt.zw.st, com.byazt.hv.ax
    public void ix(String str, iy iyVar) throws RemoteException {
        Map<String, RemoteCallbackList<iy>> map = st;
        if (map == null) {
            ax.k("DMLibManager", "aidl unregisterTTAppDownloadListener mListenerMap = null, materialMd5:".concat(String.valueOf(str)));
            return;
        }
        RemoteCallbackList<iy> remove = map.remove(str);
        if (remove == null) {
            ax.k("DMLibManager", "aidl unregisterTTAppDownloadListener cbs = null, materialMd5:".concat(String.valueOf(str)));
            return;
        }
        st(remove);
        ax.k("DMLibManager", "aidl unregisterTTAppDownloadListener, materialMd5:".concat(String.valueOf(str)));
        ax.k("DMLibManager", "aidl unregisterTTAppDownloadListener, mListenerMap size:" + st.size());
    }

    @Override // com.byazt.zw.st, com.byazt.hv.ax
    public void st(String str, String str2, long j, long j2, String str3, String str4) throws RemoteException {
        ix(str, str2, j, j2, str3, str4);
    }

    private void st(RemoteCallbackList<iy> remoteCallbackList) {
        if (remoteCallbackList != null) {
            try {
                int beginBroadcast = remoteCallbackList.beginBroadcast();
                for (int i = 0; i < beginBroadcast; i++) {
                    try {
                        iy broadcastItem = remoteCallbackList.getBroadcastItem(i);
                        if (broadcastItem != null) {
                            ((com.byazt.wv.re) broadcastItem).l();
                        }
                    } catch (Throwable th) {
                        ax.l("MultiProcess", "recycleRes1 throw Exception : ", th);
                    }
                }
                remoteCallbackList.finishBroadcast();
                remoteCallbackList.kill();
            } catch (Throwable th2) {
                ax.l("MultiProcess", "recycleRes2 throw Exception : ", th2);
            }
        }
    }

    private synchronized void ix(String str, String str2, long j, long j2, String str3, String str4) {
        iy broadcastItem;
        try {
            if (st == null) {
                return;
            }
            if ("recycleRes".equals(str2)) {
                st(st.remove(str));
                ax.k("DMLibManager", "aidl executeMultiProcessAppDownloadCallBack recycle res, materialMd5:".concat(String.valueOf(str)));
                ax.k("DMLibManager", "aidl executeMultiProcessAppDownloadCallBack recycle res, mListenerMap sizee:" + st.size());
                return;
            }
            RemoteCallbackList<iy> remoteCallbackList = st.get(str);
            if (remoteCallbackList != null) {
                int beginBroadcast = remoteCallbackList.beginBroadcast();
                for (int i = 0; i < beginBroadcast; i++) {
                    try {
                        broadcastItem = remoteCallbackList.getBroadcastItem(i);
                    } catch (Throwable th) {
                        th = th;
                    }
                    if (broadcastItem != null) {
                        if ("onIdle".equals(str2)) {
                            broadcastItem.st();
                        } else if ("onDownloadActive".equals(str2)) {
                            broadcastItem.st(j, j2, str3, str4);
                        } else if ("onDownloadPaused".equals(str2)) {
                            broadcastItem.ix(j, j2, str3, str4);
                        } else if ("onDownloadFailed".equals(str2)) {
                            broadcastItem.l(j, j2, str3, str4);
                        } else {
                            if ("onDownloadFinished".equals(str2)) {
                                try {
                                    broadcastItem.st(j, str3, str4);
                                } catch (Throwable th2) {
                                    th = th2;
                                    ax.l("MultiProcess", "AppDownloadListenerManagerImpl MultiProcess1: " + str2 + " throws Exception :", th);
                                }
                            } else if ("onInstalled".equals(str2)) {
                                broadcastItem.st(str3, str4);
                            }
                        }
                    }
                }
                remoteCallbackList.finishBroadcast();
            }
        } catch (Throwable th3) {
            ax.l("MultiProcess", "AppDownloadListenerManagerImpl MultiProcess2: " + str2 + " throws Exception :", th3);
        }
    }
}
