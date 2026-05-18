package com.igexin.assist.control.stp.util;

import android.content.Context;
import com.gtups.sdk.PushManager;
import com.gtups.sdk.core.CoreConsts;
import com.igexin.assist.control.stp.IUpsFactory;
import com.igexin.assist.control.stp.impl.HisenseFactoryImpl;
import com.igexin.assist.control.stp.impl.SmartisanFactoryImpl;
import com.igexin.assist.control.stp.impl.SonyFactoryImpl;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class DeviceUtil {
    private static final String TAG = "Assist_UPS";

    public static int compareVersions(String str, String str2) {
        int i = 0;
        String trim = str.split("-")[0].trim();
        String trim2 = str2.trim();
        if (!trim.matches("([0-9]+)?((\\.[0-9]+)*)?") || !trim2.matches("([0-9]+)?((\\.[0-9]+)*)?")) {
            return -2;
        }
        String[] split = trim.split("\\.");
        String[] split2 = trim2.split("\\.");
        int length = split.length;
        int length2 = split2.length;
        int i2 = length > length2 ? length : length2;
        int i3 = 0;
        while (i3 < i2) {
            if (i3 >= length || i3 >= length2) {
                if (length > length2) {
                    while (i3 < length) {
                        if (Integer.parseInt(split[i3]) > 0) {
                            i = 1;
                        }
                        i3++;
                    }
                    return i;
                }
                while (i3 < length2) {
                    if (Integer.parseInt(split2[i3]) > 0) {
                        i = -1;
                    }
                    i3++;
                }
                return i;
            }
            int parseInt = Integer.parseInt(split[i3]);
            int parseInt2 = Integer.parseInt(split2[i3]);
            if (parseInt > parseInt2) {
                return 1;
            }
            if (parseInt < parseInt2) {
                return -1;
            }
            i3++;
        }
        return 0;
    }

    public static IUpsFactory getDeviceFactory(Context context) {
        int deviceCode = PushManager.getInstance().getDeviceCode(context);
        if (deviceCode == CoreConsts.Device.SMARTISAN.code) {
            return new SmartisanFactoryImpl();
        }
        if (deviceCode == CoreConsts.Device.HISENSE.code) {
            return new HisenseFactoryImpl();
        }
        if (deviceCode == CoreConsts.Device.SONY.code) {
            return new SonyFactoryImpl();
        }
        "getDeviceFactory.code = ".concat(String.valueOf(deviceCode));
        return null;
    }
}
