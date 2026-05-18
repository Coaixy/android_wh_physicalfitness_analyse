package com.zjwh.android_wh_physicalfitness.wearable.di;

import com.zjwh.android_wh_physicalfitness.wearable.api.WearableModelFacade;
import com.zjwh.android_wh_physicalfitness.wearable.provider.huawei.HuaweiWearableProvider;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
@DaggerGenerated
@QualifierMetadata
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class WearableHiltModule_ProvideHuaweiWearableProviderFactory implements Factory<HuaweiWearableProvider> {
    private final Provider<WearableModelFacade> facadeProvider;

    public WearableHiltModule_ProvideHuaweiWearableProviderFactory(Provider<WearableModelFacade> provider) {
        this.facadeProvider = provider;
    }

    public static WearableHiltModule_ProvideHuaweiWearableProviderFactory create(Provider<WearableModelFacade> provider) {
        return new WearableHiltModule_ProvideHuaweiWearableProviderFactory(provider);
    }

    public static HuaweiWearableProvider provideHuaweiWearableProvider(WearableModelFacade wearableModelFacade) {
        return (HuaweiWearableProvider) Preconditions.checkNotNullFromProvides(WearableHiltModule.INSTANCE.provideHuaweiWearableProvider(wearableModelFacade));
    }

    @Override // javax.inject.Provider
    public HuaweiWearableProvider get() {
        return provideHuaweiWearableProvider(this.facadeProvider.get());
    }
}
