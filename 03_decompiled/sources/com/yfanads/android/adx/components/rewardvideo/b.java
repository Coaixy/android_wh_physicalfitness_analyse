package com.yfanads.android.adx.components.rewardvideo;

import android.text.TextUtils;
import com.yfanads.android.adx.core.model.AdxNativeAd;
import com.yfanads.android.libs.net.NetCallBack;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class b extends NetCallBack.NetCallBackString {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AdxNativeAd.AdInteractionListener2 f12468a;
    public final /* synthetic */ AdxRewardVideoActivity b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(AdxRewardVideoActivity adxRewardVideoActivity, AdxNativeAd.AdInteractionListener2 adInteractionListener2) {
        super(true, false);
        this.b = adxRewardVideoActivity;
        this.f12468a = adInteractionListener2;
    }

    @Override // com.yfanads.android.libs.net.NetCallBack
    /* renamed from: onFailure */
    public final void lambda$onError$0(int i, String str) {
        ((AdxNativeAd.RewardAdInteractionListener) this.f12468a).onRewardVerify(false, "get reward fail " + i);
    }

    @Override // com.yfanads.android.libs.net.NetCallBack
    /* renamed from: onResponse */
    public final void lambda$onSuccess$3(String str) {
        String str2 = str;
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        ((AdxNativeAd.RewardAdInteractionListener) this.f12468a).onRewardVerify(((com.yfanads.android.adx.components.model.c) this.b.v.fromJson(str2, com.yfanads.android.adx.components.model.c.class)) != null, "success");
    }
}
