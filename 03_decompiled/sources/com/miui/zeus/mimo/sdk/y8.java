package com.miui.zeus.mimo.sdk;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.miui.zeus.utils.network.NetState;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class y8 {
    public static String a(Context context) {
        NetState netState;
        int b = b(context);
        if (b != -1) {
            if (b != 20) {
                switch (b) {
                    case 1:
                    case 2:
                    case 4:
                    case 7:
                    case 11:
                        netState = NetState.MN2G;
                        break;
                    case 3:
                    case 5:
                    case 6:
                    case 8:
                    case 9:
                    case 10:
                    case 12:
                    case 14:
                    case 15:
                        netState = NetState.MN3G;
                        break;
                    case 13:
                        break;
                    default:
                        netState = NetState.NONE;
                        break;
                }
            }
            netState = NetState.MN4G;
        } else {
            netState = NetState.WIFI;
        }
        return netState.name();
    }

    public static int b(Context context) {
        ConnectivityManager connectivityManager;
        NetworkInfo activeNetworkInfo;
        try {
            connectivityManager = (ConnectivityManager) context.getSystemService(ijiami_1011.s.s.s.d(new byte[]{81, 95, 8, 89, 92, 86, Ascii.NAK, 12, 68, 89, 67, Ascii.US}, "20f795"));
            activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        } catch (Exception e) {
            m.b(ijiami_1011.s.s.s.d(new byte[]{123, 1, 67, 67, 12, 75, 10, 48, 70, 89, 91, Ascii.NAK}, "5d74c9"), ijiami_1011.s.s.s.d(new byte[]{6, 80, 76, Ascii.NAK, 91, 0, Ascii.NAK, 69, 70, 73, 71, 3, 65, 80, SignedBytes.MAX_POWER_OF_TWO, 86, 80, Ascii.NAK, Ascii.NAK, 12, 93, 94}, "a5855e"), e);
        }
        if (activeNetworkInfo != null && activeNetworkInfo.isConnectedOrConnecting()) {
            if (!connectivityManager.isActiveNetworkMetered()) {
                return -1;
            }
            if (activeNetworkInfo.getType() == 0) {
                return activeNetworkInfo.getSubtype();
            }
            return 0;
        }
        return 0;
    }
}
