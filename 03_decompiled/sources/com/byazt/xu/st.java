package com.byazt.xu;

import android.os.RemoteException;
import com.byazt.cjq.k;
import com.byazt.cjq.l;
import com.byazt.cjq.m;
import com.bytedance.pangle.GlobalParam;
import com.bytedance.pangle.Zeus;
import com.bytedance.pangle.ZeusPluginStateListener;
import com.bytedance.pangle.plugin.PluginManager;
import java.io.File;
import java.util.Iterator;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 1862, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st extends l.st {
    public static volatile st st;

    public static st ix() {
        if (st == null) {
            synchronized (st.class) {
                try {
                    if (st == null) {
                        st = new st();
                    }
                } finally {
                }
            }
        }
        return st;
    }

    @Override // com.byazt.cjq.l
    public boolean st(String str) {
        return PluginManager.getInstance().checkPluginInstalled(str);
    }

    @Override // com.byazt.cjq.l
    public boolean st(String str, String str2) {
        GlobalParam.getInstance().getReporter().st("zeus_stage_plugin_install", "start install pkg:" + str + ", path:" + str2);
        return PluginManager.getInstance().syncInstall(str, new File(str2));
    }

    @Override // com.byazt.cjq.l
    public void st(int i, k kVar) throws RemoteException {
        Zeus.registerPluginStateListener(new l(kVar, i));
    }

    @Override // com.byazt.cjq.l
    public void st(int i) throws RemoteException {
        ZeusPluginStateListener zeusPluginStateListener;
        List<ZeusPluginStateListener> l = m.st().l();
        Iterator<ZeusPluginStateListener> it = l.iterator();
        while (true) {
            if (!it.hasNext()) {
                zeusPluginStateListener = null;
                break;
            }
            zeusPluginStateListener = it.next();
            if ((zeusPluginStateListener instanceof l) && ((l) zeusPluginStateListener).st() == i) {
                break;
            }
        }
        if (zeusPluginStateListener != null) {
            l.remove(zeusPluginStateListener);
        }
    }

    @Override // com.byazt.cjq.l
    public int ix(String str) {
        return PluginManager.getInstance().getPlugin(str).getVersion();
    }
}
