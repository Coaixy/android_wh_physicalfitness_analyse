package com.byazt.eg;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraManager;
import android.os.Build;
import android.telephony.TelephonyManager;
import com.tencent.smtt.sdk.TbsListener;

@com.byazt.od.st(st = {0, 1, 154, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class eb {
    public static volatile boolean st = false;

    private static void eb(Context context) {
        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
        re.st(1009, new Object[]{Integer.valueOf(telephonyManager != null ? telephonyManager.getSimState() : -1)});
    }

    private static void ix(Context context) {
        boolean z = true;
        double d = -0.1d;
        try {
            Intent registerReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            if (registerReceiver != null) {
                z = registerReceiver.getBooleanExtra("present", false);
                d = registerReceiver.getIntExtra("temperature", -1) / 10.0d;
            }
        } catch (Throwable unused) {
        }
        re.st(1006, new Object[]{Boolean.valueOf(z), Double.valueOf(d)});
    }

    private static void k(Context context) {
        int i;
        Configuration configuration = context.getResources().getConfiguration();
        boolean z = true;
        if (configuration != null && ((i = configuration.touchscreen) == 1 || i == 0)) {
            z = false;
        }
        re.st(1008, new Object[]{Boolean.valueOf(z)});
    }

    private static void l(Context context) {
        int i;
        int i2;
        CameraManager cameraManager = (CameraManager) context.getSystemService("camera");
        if (cameraManager != null) {
            try {
                i = 0;
                i2 = 0;
                for (String str : cameraManager.getCameraIdList()) {
                    int intValue = ((Integer) cameraManager.getCameraCharacteristics(str).get(CameraCharacteristics.LENS_FACING)).intValue();
                    if (intValue == 0) {
                        i++;
                    } else if (intValue == 1) {
                        i2++;
                    }
                }
            } catch (Throwable unused) {
                i = -1;
            }
            re.st(1007, new Object[]{Integer.valueOf(Build.VERSION.SDK_INT), Integer.valueOf(i), Integer.valueOf(i2)});
        }
        i = -2;
        i2 = i;
        re.st(1007, new Object[]{Integer.valueOf(Build.VERSION.SDK_INT), Integer.valueOf(i), Integer.valueOf(i2)});
    }

    public static void st(Context context) {
        if (st || context == null) {
            return;
        }
        ix(context);
        l(context);
        k(context);
        eb(context);
        st = true;
    }
}
