package com.xiaomi.onetrack.g;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.xiaomi.onetrack.OneTrack;
import com.xiaomi.onetrack.b.n;
import com.xiaomi.onetrack.util.p;
import ijiami_1011.s.s.s;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    private static final String f11970a = s.d(new byte[]{124, 80, Ascii.SYN, Ascii.DC4, 13, 71, 10, 48, 70, 89, 91}, "25bcb5");
    private static final int b = 16;
    private static final int c = 17;
    private static final int d = 18;
    private static final int e = 19;
    private static final int f = 20;

    public static OneTrack.NetType a(Context context) {
        NetworkInfo activeNetworkInfo;
        if (OneTrack.isRestrictGetNetworkInfo()) {
            return n.c() ? OneTrack.NetType.CONNECTED : OneTrack.NetType.NOT_CONNECTED;
        }
        try {
            activeNetworkInfo = ((ConnectivityManager) context.getSystemService(s.d(new byte[]{5, 95, 94, 11, 86, 1, Ascii.NAK, 12, 68, 89, 67, Ascii.US}, "f00e3b"))).getActiveNetworkInfo();
            p.a(f11970a, s.d(new byte[]{81, 65, 92, 86, 67, SignedBytes.MAX_POWER_OF_TWO, 4, 69, 85, 85, 67, 39, 87, 77, 80, 67, 83, 122, 4, 17, 69, 95, 69, 13, 125, 87, 95, 90, Ascii.RS, Ascii.GS}, "499564"));
        } catch (Exception e2) {
            p.b(f11970a, s.d(new byte[]{83, 0, 70, 47, 83, Ascii.DC2, Ascii.SYN, 10, SignedBytes.MAX_POWER_OF_TWO, 91, 100, Ascii.DC2, 85, 17, 87, 65, 83, Ascii.DC4, 19, 10, SignedBytes.MAX_POWER_OF_TWO}, "4e2a6f"), e2);
        }
        if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
            if (activeNetworkInfo.getType() == 1) {
                return OneTrack.NetType.WIFI;
            }
            if (activeNetworkInfo.getType() != 0) {
                if (activeNetworkInfo.getType() == 9) {
                    return OneTrack.NetType.ETHERNET;
                }
                return OneTrack.NetType.UNKNOWN;
            }
            switch (activeNetworkInfo.getSubtype()) {
                case 1:
                case 2:
                case 4:
                case 7:
                case 11:
                case 16:
                    return OneTrack.NetType.MOBILE_2G;
                case 3:
                case 5:
                case 6:
                case 8:
                case 9:
                case 10:
                case 12:
                case 14:
                case 15:
                case 17:
                    return OneTrack.NetType.MOBILE_3G;
                case 13:
                case 18:
                case 19:
                    return OneTrack.NetType.MOBILE_4G;
                case 20:
                    return OneTrack.NetType.MOBILE_5G;
                default:
                    return OneTrack.NetType.UNKNOWN;
            }
        }
        return OneTrack.NetType.NOT_CONNECTED;
    }

    public static boolean b() {
        Context b2 = com.xiaomi.onetrack.f.a.b();
        if (b2 != null) {
            try {
                NetworkInfo activeNetworkInfo = ((ConnectivityManager) b2.getSystemService(s.d(new byte[]{1, 13, 88, 12, 83, 83, Ascii.NAK, 12, 68, 89, 67, Ascii.US}, "bb6b60"))).getActiveNetworkInfo();
                p.a(f11970a, s.d(new byte[]{3, Ascii.FS, 83, 5, 16, Ascii.SYN, 4, 69, 85, 85, 67, 39, 5, 16, 95, 16, 0, 44, 4, 17, 69, 95, 69, 13, 47, 10, 80, 9, 77, 75}, "fd6feb"));
                if (activeNetworkInfo != null) {
                    return activeNetworkInfo.isConnectedOrConnecting();
                }
            } catch (Exception e2) {
                p.b(f11970a, s.d(new byte[]{93, 71, 119, 0, 65, Ascii.DC2, 14, Ascii.ETB, 89, 115, 88, 8, 90, 81, 90, 17, 80, 1, 65, 0, 74, 83, 82, Ascii.SYN, SignedBytes.MAX_POWER_OF_TWO, 93, 86, 11, Ascii.NAK, 95, 65}, "449e5e") + e2.getMessage());
            }
        }
        return false;
    }

    @SuppressLint({"MissingPermission"})
    public static boolean a() {
        return OneTrack.isRestrictGetNetworkInfo() ? n.c() : b();
    }
}
