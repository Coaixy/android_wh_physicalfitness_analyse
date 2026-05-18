package com.oplus.log.d;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.telephony.TelephonyManager;
import android.view.View;
import com.efs.sdk.base.core.util.NetworkUtil;
import com.huawei.hms.framework.common.BundleUtil;
import java.io.File;
import java.lang.reflect.Method;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class c {
    public static long a(File file) {
        if (file == null) {
            return -1L;
        }
        return file.getUsableSpace();
    }

    public static boolean b() {
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) b.a().getSystemService("connectivity");
            if (connectivityManager != null) {
                return NetworkInfo.State.CONNECTED == connectivityManager.getNetworkInfo(1).getState();
            }
            return false;
        } catch (Throwable th) {
            if (!com.oplus.log.b.c()) {
                return false;
            }
            th.printStackTrace();
            return false;
        }
    }

    public static Bitmap a(Activity activity) {
        Bitmap bitmap;
        View rootView = activity.getWindow().getDecorView().getRootView();
        try {
            Method declaredMethod = View.class.getDeclaredMethod("createSnapshot", Bitmap.Config.class, Integer.TYPE, Boolean.TYPE);
            declaredMethod.setAccessible(true);
            bitmap = (Bitmap) declaredMethod.invoke(rootView, Bitmap.Config.RGB_565, -1, Boolean.FALSE);
        } catch (Throwable th) {
            if (com.oplus.log.b.c()) {
                th.printStackTrace();
            }
            bitmap = null;
        }
        if (bitmap != null) {
            return bitmap;
        }
        try {
            rootView.setDrawingCacheEnabled(true);
            rootView.buildDrawingCache(true);
            bitmap = Bitmap.createBitmap(rootView.getDrawingCache());
            rootView.setDrawingCacheEnabled(false);
            return bitmap;
        } catch (Throwable th2) {
            if (!com.oplus.log.b.c()) {
                return bitmap;
            }
            th2.printStackTrace();
            return bitmap;
        }
    }

    public static String a() {
        return a(b.a());
    }

    private static String a(Context context) {
        NetworkInfo activeNetworkInfo;
        String str;
        StringBuilder sb = new StringBuilder();
        try {
            activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        } catch (Throwable th) {
            if (com.oplus.log.b.c()) {
                th.printStackTrace();
            }
        }
        if (activeNetworkInfo != null && activeNetworkInfo.isAvailable() && activeNetworkInfo.isConnected()) {
            if (activeNetworkInfo.getType() == 1) {
                sb.append(NetworkUtil.NETWORK_TYPE_WIFI);
                return sb.toString();
            }
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            sb.append(telephonyManager.getNetworkOperatorName());
            sb.append(BundleUtil.UNDERLINE_TAG);
            int networkType = telephonyManager.getNetworkType();
            switch (networkType) {
                case 1:
                case 2:
                case 4:
                case 7:
                case 11:
                    str = "2G";
                    sb.append(str);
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
                    str = "3G";
                    sb.append(str);
                    break;
                case 13:
                    str = "4G";
                    sb.append(str);
                    break;
                default:
                    sb.append("unknown:");
                    sb.append(networkType);
                    break;
            }
            return sb.toString();
        }
        sb.append(NetworkUtil.NETWORK_CLASS_DISCONNECTED);
        return sb.toString();
    }
}
