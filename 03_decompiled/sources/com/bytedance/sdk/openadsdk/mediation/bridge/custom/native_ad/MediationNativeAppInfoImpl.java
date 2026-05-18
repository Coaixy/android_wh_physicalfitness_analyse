package com.bytedance.sdk.openadsdk.mediation.bridge.custom.native_ad;

import android.util.SparseArray;
import com.byazt.od.st;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.bykv.vk.openvk.api.proto.ValueSet;
import com.bytedance.sdk.openadsdk.mediation.ad.MediationNativeAdAppInfo;

@st(st = {0, 86, 87, 88, 89, MediaPlayer.MEDIA_PLAYER_OPTION_LIVE_START_INDEX, 299, 1474, 1590})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class MediationNativeAppInfoImpl extends com.byazt.mz.st {
    private SparseArray<Object> ix = new SparseArray<>();
    private MediationNativeAdAppInfo st;

    public MediationNativeAppInfoImpl(MediationNativeAdAppInfo mediationNativeAdAppInfo) {
        this.st = mediationNativeAdAppInfo;
    }

    @Override // com.byazt.mz.st
    public <T> T applyFunction(int i, ValueSet valueSet, Class<T> cls) {
        if (i == -99999986) {
            return (T) values();
        }
        return null;
    }

    @Override // com.byazt.mz.st
    public SparseArray<Object> get() {
        SparseArray<Object> values = values();
        if (values != null) {
            return values;
        }
        return null;
    }

    public SparseArray<Object> values() {
        MediationNativeAdAppInfo mediationNativeAdAppInfo = this.st;
        if (mediationNativeAdAppInfo != null) {
            this.ix.put(8505, mediationNativeAdAppInfo.getAppName());
            this.ix.put(8506, this.st.getAuthorName());
            this.ix.put(8507, Long.valueOf(this.st.getPackageSizeBytes()));
            this.ix.put(8508, this.st.getPermissionsUrl());
            this.ix.put(8509, this.st.getPermissionsMap());
            this.ix.put(8510, this.st.getPrivacyAgreement());
            this.ix.put(8511, this.st.getVersionName());
            this.ix.put(8512, this.st.getAppInfoExtra());
            this.ix.put(8551, this.st.getFunctionDescUrl());
            this.ix.put(8559, this.st.getRegUrl());
        }
        return this.ix;
    }
}
