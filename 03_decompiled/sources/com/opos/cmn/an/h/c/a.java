package com.opos.cmn.an.h.c;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import com.efs.sdk.base.core.util.NetworkUtil;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    private static ConnectivityManager f7262a;
    private static TelephonyManager b;

    public static TelephonyManager a(Context context) {
        if (b == null && context != null) {
            b = (TelephonyManager) context.getSystemService("phone");
        }
        return b;
    }

    public static ConnectivityManager b(Context context) {
        if (f7262a == null && context != null) {
            f7262a = (ConnectivityManager) context.getSystemService("connectivity");
        }
        return f7262a;
    }

    public static boolean c(Context context) {
        NetworkInfo activeNetworkInfo;
        try {
            ConnectivityManager b2 = b(context);
            if (b2 == null || (activeNetworkInfo = b2.getActiveNetworkInfo()) == null) {
                return false;
            }
            return activeNetworkInfo.getType() == 0;
        } catch (Exception e) {
            com.opos.cmn.an.f.a.c("ConnMgrTool", "", e);
            return false;
        }
    }

    public static boolean d(Context context) {
        NetworkInfo activeNetworkInfo;
        try {
            ConnectivityManager b2 = b(context);
            if (b2 == null || (activeNetworkInfo = b2.getActiveNetworkInfo()) == null) {
                return false;
            }
            return NetworkInfo.State.CONNECTED == activeNetworkInfo.getState();
        } catch (Exception e) {
            com.opos.cmn.an.f.a.c("ConnMgrTool", "", e);
            return false;
        }
    }

    public static boolean e(Context context) {
        NetworkInfo activeNetworkInfo;
        if (context == null) {
            return false;
        }
        try {
            ConnectivityManager b2 = b(context);
            if (b2 == null || (activeNetworkInfo = b2.getActiveNetworkInfo()) == null) {
                return false;
            }
            return activeNetworkInfo.getType() == 1;
        } catch (Exception e) {
            com.opos.cmn.an.f.a.c("ConnMgrTool", "", e);
            return false;
        }
    }

    public static String f(Context context) {
        NetworkInfo activeNetworkInfo;
        if (context == null) {
            return "";
        }
        try {
            ConnectivityManager b2 = b(context);
            if (b2 == null || (activeNetworkInfo = b2.getActiveNetworkInfo()) == null) {
                return "";
            }
            StringBuilder sb = new StringBuilder();
            if (activeNetworkInfo.getTypeName() == null) {
                return "";
            }
            if ("WIFI".equalsIgnoreCase(activeNetworkInfo.getTypeName())) {
                sb.append(activeNetworkInfo.getTypeName());
            } else {
                if (Build.VERSION.SDK_INT > 29) {
                    if (!com.opos.cmn.an.h.d.a.a(context, "android.permission.READ_PHONE_STATE")) {
                        return c(context) ? "mobile" : "";
                    }
                    TelephonyManager a2 = a(context);
                    return a2 != null ? a(a2.getDataNetworkType()) : "";
                }
                if (activeNetworkInfo.getSubtypeName() == null) {
                    return "";
                }
                sb.append(activeNetworkInfo.getSubtypeName());
            }
            return sb.toString();
        } catch (Exception e) {
            com.opos.cmn.an.f.a.c("ConnMgrTool", "", e);
            return "";
        }
    }

    public static int g(Context context) {
        NetworkInfo activeNetworkInfo;
        int i = 0;
        if (context != null) {
            try {
                ConnectivityManager b2 = b(context);
                if (b2 != null && (activeNetworkInfo = b2.getActiveNetworkInfo()) != null) {
                    if (1 == activeNetworkInfo.getType()) {
                        i = -1;
                    } else if (activeNetworkInfo.getType() == 0) {
                        if (Build.VERSION.SDK_INT <= 29) {
                            i = activeNetworkInfo.getSubtype();
                        } else if (com.opos.cmn.an.h.d.a.a(context, "android.permission.READ_PHONE_STATE")) {
                            TelephonyManager a2 = a(context);
                            if (a2 != null) {
                                i = a2.getDataNetworkType();
                            }
                        } else if (c(context)) {
                            i = -2;
                        }
                    }
                }
            } catch (Exception e) {
                com.opos.cmn.an.f.a.c("ConnMgrTool", "", e);
            }
        }
        return i;
    }

    public static String h(Context context) {
        int g;
        if (context == null) {
            return "none";
        }
        try {
            g = g(context);
        } catch (Exception e) {
            com.opos.cmn.an.f.a.c("ConnMgrTool", "", e);
            return "none";
        }
        if (g == -2) {
            return "mobile";
        }
        if (g == -1) {
            return NetworkUtil.NETWORK_TYPE_WIFI;
        }
        if (g == 20) {
            return NetworkUtil.NETWORK_CLASS_5G;
        }
        switch (g) {
        }
        return "none";
    }

    private static String a(int i) {
        switch (i) {
            case 1:
                return "GPRS";
            case 2:
                return "EDGE";
            case 3:
                return "UMTS";
            case 4:
                return "CDMA";
            case 5:
                return "CDMA - EvDo rev. 0";
            case 6:
                return "CDMA - EvDo rev. A";
            case 7:
                return "CDMA - 1xRTT";
            case 8:
                return "HSDPA";
            case 9:
                return "HSUPA";
            case 10:
                return "HSPA";
            case 11:
                return "iDEN";
            case 12:
                return "CDMA - EvDo rev. B";
            case 13:
                return "LTE";
            case 14:
                return "CDMA - eHRPD";
            case 15:
                return "HSPA+";
            case 16:
                return "GSM";
            case 17:
                return "TD_SCDMA";
            case 18:
                return "IWLAN";
            case 19:
                return "LTE_CA";
            case 20:
                return "NR";
            default:
                return "UNKNOWN";
        }
    }
}
