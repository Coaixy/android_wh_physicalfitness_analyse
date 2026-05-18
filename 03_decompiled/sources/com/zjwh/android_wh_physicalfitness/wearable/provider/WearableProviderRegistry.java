package com.zjwh.android_wh_physicalfitness.wearable.provider;

import com.igexin.push.core.b;
import com.zjwh.android_wh_physicalfitness.wearable.api.WearableBootstrapConfig;
import com.zjwh.android_wh_physicalfitness.wearable.model.VendorId;
import com.zjwh.android_wh_physicalfitness.wearable.provider.huawei.HuaweiWearableProvider;
import com.zjwh.android_wh_physicalfitness.wearable.provider.xiaomi.XiaomiWearableProviderStub;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0019\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\u0010\u0006J\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\bJ\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0004R\u001a\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/wearable/provider/WearableProviderRegistry;", "", "providers", "", "Lcom/zjwh/android_wh_physicalfitness/wearable/model/VendorId;", "Lcom/zjwh/android_wh_physicalfitness/wearable/provider/WearableProvider;", "(Ljava/util/Map;)V", "allProviders", "", "initializeAll", "", "provider", "vendor", "Companion", "wearable_core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWearableProviderRegistry.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WearableProviderRegistry.kt\ncom/zjwh/android_wh_physicalfitness/wearable/provider/WearableProviderRegistry\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,35:1\n1855#2,2:36\n*S KotlinDebug\n*F\n+ 1 WearableProviderRegistry.kt\ncom/zjwh/android_wh_physicalfitness/wearable/provider/WearableProviderRegistry\n*L\n16#1:36,2\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class WearableProviderRegistry {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final Map<VendorId, WearableProvider> providers;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/wearable/provider/WearableProviderRegistry$Companion;", "", "()V", "default", "Lcom/zjwh/android_wh_physicalfitness/wearable/provider/WearableProviderRegistry;", b.X, "Lcom/zjwh/android_wh_physicalfitness/wearable/api/WearableBootstrapConfig;", "wearable_core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: default, reason: not valid java name */
        public final WearableProviderRegistry m855default(@NotNull WearableBootstrapConfig config) {
            Intrinsics.checkNotNullParameter(config, "config");
            return new WearableProviderRegistry(MapsKt.mapOf(TuplesKt.to(VendorId.HUAWEI, new HuaweiWearableProvider(config)), TuplesKt.to(VendorId.XIAOMI, new XiaomiWearableProviderStub(config))));
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public WearableProviderRegistry(@NotNull Map<VendorId, ? extends WearableProvider> providers) {
        Intrinsics.checkNotNullParameter(providers, "providers");
        this.providers = providers;
    }

    @NotNull
    public final Collection<WearableProvider> allProviders() {
        return this.providers.values();
    }

    public final void initializeAll() {
        Iterator<T> it = this.providers.values().iterator();
        while (it.hasNext()) {
            ((WearableProvider) it.next()).initialize();
        }
    }

    @NotNull
    public final WearableProvider provider(@NotNull VendorId vendor) {
        Intrinsics.checkNotNullParameter(vendor, "vendor");
        WearableProvider wearableProvider = this.providers.get(vendor);
        if (wearableProvider != null) {
            return wearableProvider;
        }
        throw new IllegalStateException(("No WearableProvider registered for " + vendor).toString());
    }
}
