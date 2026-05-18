package com.byazt.nf;

import android.content.Context;
import android.os.Build;
import android.telephony.ServiceState;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import com.byazt.hd.iy;
import com.tencent.smtt.sdk.TbsListener;
import java.lang.reflect.Method;

@com.byazt.od.st(st = {0, 1, 788, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class eb implements iy {
    private static boolean ix(Context context, TelephonyManager telephonyManager) {
        ServiceState serviceState;
        if (context == null || Build.VERSION.SDK_INT < 29 || context.checkSelfPermission("android.permission.READ_PHONE_STATE") != 0) {
            return false;
        }
        try {
            int st = st();
            if (st == -1) {
                serviceState = telephonyManager.getServiceState();
            } else {
                Method declaredMethod = TelephonyManager.class.getDeclaredMethod("getServiceStateForSubscriber", Integer.TYPE);
                declaredMethod.setAccessible(true);
                serviceState = (ServiceState) declaredMethod.invoke(telephonyManager, Integer.valueOf(st));
            }
            return st(serviceState);
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // com.byazt.hd.iy
    public boolean st(Context context, TelephonyManager telephonyManager) {
        return ix(context, telephonyManager);
    }

    private static int st() {
        return SubscriptionManager.getDefaultDataSubscriptionId();
    }

    private static boolean st(ServiceState serviceState) {
        try {
            Method method = serviceState.getClass().getMethod("getNrState", null);
            if (method != null) {
                method.setAccessible(true);
                int intValue = ((Integer) method.invoke(serviceState, null)).intValue();
                return intValue == 3 || intValue == 2;
            }
        } catch (Exception unused) {
        }
        return false;
    }
}
