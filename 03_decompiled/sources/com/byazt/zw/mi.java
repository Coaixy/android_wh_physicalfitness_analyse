package com.byazt.zw;

import android.os.Bundle;
import android.os.RemoteCallbackList;
import android.os.RemoteException;
import com.byazt.hd.ax;
import com.byazt.hv.e;
import com.byazt.iv.uh;
import com.byazt.tmb.jz;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 1615, 75})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class mi extends st {
    public static volatile mi ix;
    public static Map<String, RemoteCallbackList<e>> st = Collections.synchronizedMap(new HashMap());

    public static mi ix() {
        if (ix == null) {
            synchronized (mi.class) {
                try {
                    if (ix == null) {
                        ix = new mi();
                    }
                } finally {
                }
            }
        }
        return ix;
    }

    private synchronized void k(String str, String str2, Bundle bundle) {
        RemoteCallbackList<e> remoteCallbackList;
        RemoteCallbackList<e> remoteCallbackList2;
        try {
            if (st != null) {
                if ("recycleRes".equals(str2)) {
                    remoteCallbackList = st.remove(str);
                    remoteCallbackList2 = st.remove(jz.st(str));
                } else {
                    remoteCallbackList = st.get(str);
                    remoteCallbackList2 = null;
                }
                if (remoteCallbackList != null) {
                    int beginBroadcast = remoteCallbackList.beginBroadcast();
                    for (int i = 0; i < beginBroadcast; i++) {
                        try {
                            e broadcastItem = remoteCallbackList.getBroadcastItem(i);
                            if (broadcastItem != null) {
                                if ("onAdShow".equals(str2)) {
                                    broadcastItem.st(bundle);
                                } else if ("onAdClose".equals(str2)) {
                                    broadcastItem.l();
                                } else if ("onVideoComplete".equals(str2)) {
                                    broadcastItem.k();
                                } else if ("onVideoError".equals(str2)) {
                                    broadcastItem.eb();
                                } else if ("onAdVideoBarClick".equals(str2)) {
                                    broadcastItem.ix();
                                } else if ("onRewardVerify".equals(str2)) {
                                    st(broadcastItem, bundle);
                                } else if ("onRewardArrived".equals(str2)) {
                                    ix(broadcastItem, bundle);
                                } else if ("onSkippedVideo".equals(str2)) {
                                    broadcastItem.re();
                                } else if ("recycleRes".equals(str2)) {
                                    broadcastItem.st();
                                }
                            }
                        } catch (Throwable th) {
                            ax.l("MultiProcess", "reward1 '" + str2 + "'  throws Exception :", th);
                        }
                    }
                    remoteCallbackList.finishBroadcast();
                    if ("recycleRes".equals(str2)) {
                        remoteCallbackList.kill();
                    }
                }
                if (remoteCallbackList2 != null) {
                    int beginBroadcast2 = remoteCallbackList2.beginBroadcast();
                    for (int i2 = 0; i2 < beginBroadcast2; i2++) {
                        try {
                            e broadcastItem2 = remoteCallbackList2.getBroadcastItem(i2);
                            if (broadcastItem2 != null && "recycleRes".equals(str2)) {
                                broadcastItem2.st();
                            }
                        } catch (Throwable unused) {
                        }
                    }
                    remoteCallbackList2.finishBroadcast();
                    if ("recycleRes".equals(str2)) {
                        remoteCallbackList2.kill();
                    }
                }
            }
        } catch (Throwable th2) {
            ax.l("MultiProcess", "reward2 '" + str2 + "'  throws Exception :", th2);
        }
    }

    @Override // com.byazt.zw.st, com.byazt.hv.ax
    public synchronized void st(String str, e eVar) throws RemoteException {
        RemoteCallbackList<e> remoteCallbackList = new RemoteCallbackList<>();
        remoteCallbackList.register(eVar);
        st.put(str, remoteCallbackList);
    }

    @Override // com.byazt.zw.st, com.byazt.hv.ax
    public void st(String str, String str2, Bundle bundle) throws RemoteException {
        k(str, str2, bundle);
    }

    private void st(e eVar, Bundle bundle) throws RemoteException {
        boolean z = bundle.getBoolean("callback_extra_key_reward_valid");
        int i = bundle.getInt("callback_extra_key_reward_amount");
        String string = bundle.getString("callback_extra_key_reward_name");
        int i2 = bundle.getInt("callback_extra_key_error_code");
        String string2 = bundle.getString("callback_extra_key_error_msg");
        eVar.st(z, i, string != null ? string : "", i2, string2 != null ? string2 : "");
    }

    private void ix(e eVar, Bundle bundle) throws RemoteException {
        boolean z = bundle.getBoolean("callback_extra_key_reward_valid");
        int i = bundle.getInt("callback_extra_key_reward_type");
        eVar.st(z, i, uh.st(i, bundle));
    }
}
