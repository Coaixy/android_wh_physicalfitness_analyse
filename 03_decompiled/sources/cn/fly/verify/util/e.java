package cn.fly.verify.util;

import android.content.Context;
import android.net.wifi.WifiManager;
import android.os.Build;
import cn.fly.verify.ah;
import com.efs.sdk.base.core.util.NetworkUtil;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class e {
    public static void a() {
        if (h.d(a.c()) && h.b(a.c()) && a.i().equalsIgnoreCase(h.a("4F50706F")) && Build.VERSION.SDK_INT <= 28 && ah.a().h() == 0 && !f.g()) {
            try {
                a(a.c().getApplicationContext());
                cn.fly.verify.e.a().b("[FlyVerify] ==>%s", "oppo reconnect");
            } catch (Exception e) {
                cn.fly.verify.e.a().c(e);
            }
        }
    }

    public static void a(Context context) {
        WifiManager wifiManager;
        if (context == null || (wifiManager = (WifiManager) a.a(NetworkUtil.NETWORK_TYPE_WIFI)) == null) {
            return;
        }
        int networkId = wifiManager.getConnectionInfo().getNetworkId();
        wifiManager.disableNetwork(networkId);
        wifiManager.disconnect();
        try {
            Thread.sleep(500L);
        } catch (InterruptedException e) {
            cn.fly.verify.e.a().b("[FlyVerify] ==>%s", "reconnect wifi interrupted " + e.getMessage());
        }
        wifiManager.enableNetwork(networkId, true);
        wifiManager.reconnect();
    }
}
