package com.zjwh.android_wh_physicalfitness.secruity;

import android.content.pm.PackageManager;
import com.zjwh.android_wh_physicalfitness.application.MyApplication;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class SecretUtils {
    private static ISecretManager secretManager;

    public static ISecretManager getSecretManager() {
        synchronized (SecretUtils.class) {
            if (secretManager == null) {
                String str = "";
                try {
                    str = MyApplication.getMInstance().getPackageManager().getApplicationInfo(MyApplication.getMInstance().getPackageName(), 128).metaData.getString("SECRET_TYPE");
                } catch (PackageManager.NameNotFoundException e) {
                    e.printStackTrace();
                }
                secretManager = SecretInfoFactory.createSecretManager(str);
            }
        }
        return secretManager;
    }
}
