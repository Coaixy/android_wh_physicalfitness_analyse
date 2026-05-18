package com.zjwh.android_wh_physicalfitness.mvi.wearable;

import com.zjwh.android_wh_physicalfitness.wearable.api.WearableModelFacade;
import com.zjwh.android_wh_physicalfitness.wearable.provider.huawei.HuaweiWearableProvider;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.InjectedFieldSignature;
import dagger.internal.QualifierMetadata;
import javax.inject.Provider;

@DaggerGenerated
@QualifierMetadata
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class WearableConnectTestActivity_MembersInjector implements MembersInjector<WearableConnectTestActivity> {
    private final Provider<HuaweiWearableProvider> huaweiProvider;
    private final Provider<WearableModelFacade> wearableFacadeProvider;

    public WearableConnectTestActivity_MembersInjector(Provider<WearableModelFacade> wearableFacadeProvider, Provider<HuaweiWearableProvider> huaweiProvider) {
        this.wearableFacadeProvider = wearableFacadeProvider;
        this.huaweiProvider = huaweiProvider;
    }

    public static native MembersInjector<WearableConnectTestActivity> create(Provider<WearableModelFacade> wearableFacadeProvider, Provider<HuaweiWearableProvider> huaweiProvider);

    @InjectedFieldSignature("com.zjwh.android_wh_physicalfitness.mvi.wearable.WearableConnectTestActivity.huaweiProvider")
    public static void injectHuaweiProvider(WearableConnectTestActivity instance, HuaweiWearableProvider huaweiProvider) {
        instance.huaweiProvider = huaweiProvider;
    }

    @InjectedFieldSignature("com.zjwh.android_wh_physicalfitness.mvi.wearable.WearableConnectTestActivity.wearableFacade")
    public static void injectWearableFacade(WearableConnectTestActivity instance, WearableModelFacade wearableFacade) {
        instance.wearableFacade = wearableFacade;
    }

    @Override // dagger.MembersInjector
    public native void injectMembers(WearableConnectTestActivity instance);
}
