package com.zjwh.android_wh_physicalfitness.config;

import com.zjwh.android_wh_physicalfitness.BuildConfig;
import com.zjwh.android_wh_physicalfitness.secruity.SecretUtils;
import org.xutils.http.RequestParams;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class DiscoveryRequestParam extends RequestParams {
    public DiscoveryRequestParam(String action) {
        super(BuildConfig.BASE_DISCOVERY_URL + action);
    }

    private String encryptContent(String content) {
        try {
            return SecretUtils.getSecretManager().encryptStringToServer(content);
        } catch (Exception unused) {
            return content;
        }
    }

    @Override // org.xutils.http.BaseParams
    public void setBodyContent(String content) {
        super.setBodyContent(encryptContent(content));
    }
}
