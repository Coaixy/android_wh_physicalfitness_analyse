package com.zjwh.android_wh_physicalfitness.wearable.di;

import android.content.Context;
import com.igexin.push.core.b;
import com.zjwh.android_wh_physicalfitness.wearable.api.WearableBootstrapConfig;
import com.zjwh.android_wh_physicalfitness.wearable.api.WearableModelFacade;
import com.zjwh.android_wh_physicalfitness.wearable.provider.huawei.HuaweiWearableProvider;
import dagger.Module;
import dagger.Provides;
import dagger.hilt.InstallIn;
import dagger.hilt.android.qualifiers.ApplicationContext;
import dagger.hilt.components.SingletonComponent;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0012\u0010\u0007\u001a\u00020\b2\b\b\u0001\u0010\t\u001a\u00020\nH\u0007J\u0010\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\bH\u0007¨\u0006\r"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/wearable/di/WearableHiltModule;", "", "()V", "provideHuaweiWearableProvider", "Lcom/zjwh/android_wh_physicalfitness/wearable/provider/huawei/HuaweiWearableProvider;", "facade", "Lcom/zjwh/android_wh_physicalfitness/wearable/api/WearableModelFacade;", "provideWearableBootstrapConfig", "Lcom/zjwh/android_wh_physicalfitness/wearable/api/WearableBootstrapConfig;", "context", "Landroid/content/Context;", "provideWearableModelFacade", b.X, "wearable_core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@Module
@InstallIn({SingletonComponent.class})
@SourceDebugExtension({"SMAP\nWearableHiltModule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WearableHiltModule.kt\ncom/zjwh/android_wh_physicalfitness/wearable/di/WearableHiltModule\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,46:1\n1#2:47\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class WearableHiltModule {

    @NotNull
    public static final WearableHiltModule INSTANCE = new WearableHiltModule();

    private WearableHiltModule() {
    }

    @Provides
    @Singleton
    @NotNull
    public final HuaweiWearableProvider provideHuaweiWearableProvider(@NotNull WearableModelFacade facade) {
        Intrinsics.checkNotNullParameter(facade, "facade");
        return facade.huawei();
    }

    @Provides
    @Singleton
    @NotNull
    public final WearableBootstrapConfig provideWearableBootstrapConfig(@ApplicationContext @NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new WearableBootstrapConfig(context, false);
    }

    @Provides
    @Singleton
    @NotNull
    public final WearableModelFacade provideWearableModelFacade(@NotNull WearableBootstrapConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        WearableModelFacade orCreate = WearableModelFacade.INSTANCE.getOrCreate(config);
        orCreate.initialize();
        return orCreate;
    }
}
