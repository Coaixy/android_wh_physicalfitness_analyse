package com.zjwh.android_wh_physicalfitness.utils;

import com.zjwh.android_wh_physicalfitness.secruity.SecretUtils;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class AiJiaMiUtils {
    public static String decryptFromBase64(String decryStr) {
        return SecretUtils.getSecretManager().decryptStringFromServer(decryStr);
    }
}
