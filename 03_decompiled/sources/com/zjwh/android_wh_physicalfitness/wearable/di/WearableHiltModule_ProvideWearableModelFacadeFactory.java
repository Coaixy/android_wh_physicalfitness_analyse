package com.zjwh.android_wh_physicalfitness.wearable.di;

import com.zjwh.android_wh_physicalfitness.wearable.api.WearableBootstrapConfig;
import com.zjwh.android_wh_physicalfitness.wearable.api.WearableModelFacade;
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
public final class WearableHiltModule_ProvideWearableModelFacadeFactory implements Factory<WearableModelFacade> {
    private final Provider<WearableBootstrapConfig> configProvider;

    public WearableHiltModule_ProvideWearableModelFacadeFactory(Provider<WearableBootstrapConfig> provider) {
        this.configProvider = provider;
    }

    public static WearableHiltModule_ProvideWearableModelFacadeFactory create(Provider<WearableBootstrapConfig> provider) {
        return new WearableHiltModule_ProvideWearableModelFacadeFactory(provider);
    }

    public static WearableModelFacade provideWearableModelFacade(WearableBootstrapConfig wearableBootstrapConfig) {
        return (WearableModelFacade) Preconditions.checkNotNullFromProvides(WearableHiltModule.INSTANCE.provideWearableModelFacade(wearableBootstrapConfig));
    }

    @Override // javax.inject.Provider
    public WearableModelFacade get() {
        return provideWearableModelFacade(this.configProvider.get());
    }
}
