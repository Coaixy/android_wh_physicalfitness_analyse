package com.zjwh.android_wh_physicalfitness.secruity;

import android.content.Context;
import com.netease.NetSecKit.interfacejni.SecruityInfo;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class NeteaseManager implements ISecretManager {
    private SecruityInfo secruityInfo;

    @Override // com.zjwh.android_wh_physicalfitness.secruity.ISecretManager
    public String decryptStringFromServer(String inputData) {
        return this.secruityInfo.decryptStringFromServer(inputData, 0);
    }

    @Override // com.zjwh.android_wh_physicalfitness.secruity.ISecretManager
    public String encryptStringToServer(String inputData) {
        return this.secruityInfo.encryptStringToServer(inputData, 0);
    }

    @Override // com.zjwh.android_wh_physicalfitness.secruity.ISecretManager
    public void init(Context context) {
        this.secruityInfo = new SecruityInfo(context);
    }
}
