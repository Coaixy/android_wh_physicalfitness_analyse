package com.byazt.vi;

import android.os.Bundle;
import android.os.RemoteException;
import com.byazt.hv.ax;
import com.byazt.hv.jf;
import com.byazt.id.lg;
import com.byazt.id.m;
import com.byazt.wv.eb;
import com.byazt.wv.k;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_HW_DEC_DROP_NON_REF, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {
    public static HashMap<Integer, ax> st = new HashMap<>();
    public static final ExecutorService ix = com.byazt.id.l.st(new m("RewardFullCallback"));

    public static void st(final int i, final String str, final String str2, final Bundle bundle) {
        ix.execute(new lg("executeMultiProcessCallback") { // from class: com.byazt.vi.st.1
            @Override // java.lang.Runnable
            public void run() {
                ax axVar = st.st.get(Integer.valueOf(i));
                if (axVar == null) {
                    axVar = ax.st.st(com.byazt.ch.st.st(jf.getContext()).st(i));
                    st.st.put(Integer.valueOf(i), axVar);
                }
                if (axVar == null) {
                    return;
                }
                try {
                    int i2 = i;
                    if (i2 == 0) {
                        axVar.st(str, str2, bundle);
                    } else if (i2 == 1) {
                        axVar.ix(str, str2, bundle);
                    } else {
                        if (i2 != 5) {
                            return;
                        }
                        axVar.l(str, str2, bundle);
                    }
                } catch (RemoteException e) {
                    com.byazt.hd.ax.st(e);
                }
            }
        });
    }

    public static void st(final String str, final com.byazt.ro.st stVar) {
        ix.execute(new lg("registerMultiProcessListener") { // from class: com.byazt.vi.st.2
            @Override // java.lang.Runnable
            public void run() {
                com.byazt.ch.st st2 = com.byazt.ch.st.st(jf.getContext());
                if (stVar != null) {
                    eb ebVar = new eb(stVar);
                    ax st3 = ax.st.st(st2.st(0));
                    if (st3 != null) {
                        try {
                            st3.st(str, ebVar);
                        } catch (RemoteException e) {
                            com.byazt.hd.ax.st(e);
                        }
                    }
                }
            }
        });
    }

    public static void st(final String str, final com.byazt.ro.ix ixVar) {
        ix.execute(new lg("registerMultiProcessListener") { // from class: com.byazt.vi.st.3
            @Override // java.lang.Runnable
            public void run() {
                com.byazt.ch.st st2 = com.byazt.ch.st.st(jf.getContext());
                if (ixVar != null) {
                    k kVar = new k(ixVar);
                    ax st3 = ax.st.st(st2.st(5));
                    if (st3 != null) {
                        try {
                            st3.st(str, kVar);
                        } catch (RemoteException e) {
                            com.byazt.hd.ax.st(e);
                        }
                    }
                }
            }
        });
    }

    public static void st(final String str, final com.byazt.vj.st stVar) {
        ix.execute(new lg("registerMultiProcessListener") { // from class: com.byazt.vi.st.4
            @Override // java.lang.Runnable
            public void run() {
                com.byazt.ch.st st2 = com.byazt.ch.st.st(jf.getContext());
                if (stVar != null) {
                    com.byazt.wv.l lVar = new com.byazt.wv.l(stVar);
                    ax st3 = ax.st.st(st2.st(1));
                    if (st3 != null) {
                        try {
                            st3.st(str, lVar);
                        } catch (RemoteException e) {
                            com.byazt.hd.ax.st(e);
                        }
                    }
                }
            }
        });
    }
}
