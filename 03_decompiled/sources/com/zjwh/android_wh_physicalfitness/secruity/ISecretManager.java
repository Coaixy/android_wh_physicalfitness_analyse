package com.zjwh.android_wh_physicalfitness.secruity;

import android.content.Context;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public interface ISecretManager {
    String decryptStringFromServer(String inputData);

    String encryptStringToServer(String inputData);

    void init(Context context);
}
