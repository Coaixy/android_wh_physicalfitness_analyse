package com.tianmu.c.i.e;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import com.tianmu.TianmuSDK;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class a {
    public static PendingIntent a(String str, String str2, String str3, String str4, int i) {
        Context context;
        int i2;
        Intent intent = new Intent(a(str3, str));
        intent.putExtra("extraCurrentAdKey", str2);
        intent.putExtra("extraAppPackageName", str4);
        if (Build.VERSION.SDK_INT >= 31) {
            context = TianmuSDK.getInstance().getContext();
            i2 = 67108864;
        } else {
            context = TianmuSDK.getInstance().getContext();
            i2 = 134217728;
        }
        return PendingIntent.getBroadcast(context, i, intent, i2);
    }

    public static IntentFilter a(String... strArr) {
        IntentFilter intentFilter = new IntentFilter();
        if (strArr != null && strArr.length > 0) {
            for (String str : strArr) {
                intentFilter.addAction(str);
            }
        }
        return intentFilter;
    }

    private static String a(String str, String str2) {
        return str + str2;
    }
}
