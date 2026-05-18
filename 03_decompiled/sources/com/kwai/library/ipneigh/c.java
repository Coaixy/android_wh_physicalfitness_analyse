package com.kwai.library.ipneigh;

import android.content.Context;
import android.net.wifi.WifiManager;
import android.text.TextUtils;
import com.efs.sdk.base.core.util.NetworkUtil;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class c {
    private static d F(Context context, boolean z) {
        return b(context, false, false);
    }

    private static d b(Context context, boolean z, boolean z2) {
        String str;
        try {
            if (!b.isWifiConnected(context)) {
                return new d("", false, "");
            }
            String gi = b.gi(((WifiManager) context.getApplicationContext().getSystemService(NetworkUtil.NETWORK_TYPE_WIFI)).getDhcpInfo().gateway);
            if (z) {
                str = "";
            } else {
                str = a.iH("timeout 5 ip neigh show " + gi);
            }
            if (z || TextUtils.isEmpty(str)) {
                str = KwaiIpNeigh.j(gi, false);
            }
            return new d(b.iJ(str), !TextUtils.isEmpty(r3), str);
        } catch (Throwable th) {
            return new d("", false, th.getMessage());
        }
    }

    public static d eR(Context context) {
        return F(context, false);
    }
}
