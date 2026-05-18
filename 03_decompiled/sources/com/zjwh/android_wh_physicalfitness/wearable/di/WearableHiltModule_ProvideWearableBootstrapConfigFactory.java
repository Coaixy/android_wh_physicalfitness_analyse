package com.zjwh.android_wh_physicalfitness.wearable.di;

import android.content.Context;
import com.zjwh.android_wh_physicalfitness.wearable.api.WearableBootstrapConfig;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
@DaggerGenerated
@QualifierMetadata({"dagger.hilt.android.qualifiers.ApplicationContext"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class WearableHiltModule_ProvideWearableBootstrapConfigFactory implements Factory<WearableBootstrapConfig> {
    private final Provider<Context> contextProvider;

    public WearableHiltModule_ProvideWearableBootstrapConfigFactory(Provider<Context> provider) {
        this.contextProvider = provider;
    }

    public static WearableHiltModule_ProvideWearableBootstrapConfigFactory create(Provider<Context> provider) {
        return new WearableHiltModule_ProvideWearableBootstrapConfigFactory(provider);
    }

    public static WearableBootstrapConfig provideWearableBootstrapConfig(Context context) {
        return (WearableBootstrapConfig) Preconditions.checkNotNullFromProvides(WearableHiltModule.INSTANCE.provideWearableBootstrapConfig(context));
    }

    @Override // javax.inject.Provider
    public WearableBootstrapConfig get() {
        return provideWearableBootstrapConfig(this.contextProvider.get());
    }
}
