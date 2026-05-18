package com.zjwh.android_wh_physicalfitness.wearable.api;

import com.igexin.assist.util.AssistUtils;
import com.igexin.push.core.b;
import com.zjwh.android_wh_physicalfitness.wearable.model.AuthResult;
import com.zjwh.android_wh_physicalfitness.wearable.model.AuthState;
import com.zjwh.android_wh_physicalfitness.wearable.model.AuthorizationPartition;
import com.zjwh.android_wh_physicalfitness.wearable.model.ConnectionPartition;
import com.zjwh.android_wh_physicalfitness.wearable.model.ConnectionState;
import com.zjwh.android_wh_physicalfitness.wearable.model.MetricType;
import com.zjwh.android_wh_physicalfitness.wearable.model.VendorId;
import com.zjwh.android_wh_physicalfitness.wearable.model.VendorStatusItem;
import com.zjwh.android_wh_physicalfitness.wearable.provider.WearableProvider;
import com.zjwh.android_wh_physicalfitness.wearable.provider.WearableProviderRegistry;
import com.zjwh.android_wh_physicalfitness.wearable.provider.huawei.HuaweiWearableProvider;
import com.zjwh.android_wh_physicalfitness.wearable.provider.xiaomi.XiaomiWearableProviderStub;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.Flow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 $2\u00020\u0001:\u0001$B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0017\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0006\u0010\b\u001a\u00020\tJ\u0006\u0010\n\u001a\u00020\u000bJ\u0006\u0010\f\u001a\u00020\rJ\u0006\u0010\u000e\u001a\u00020\u000fJ\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0013\u001a\u00020\u0014J\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u00112\u0006\u0010\u0013\u001a\u00020\u0014J\u000e\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u0014J$\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0013\u001a\u00020\u00142\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cH\u0086@¢\u0006\u0002\u0010\u001eJ\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020!0 J\u0006\u0010\"\u001a\u00020#R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/wearable/api/WearableModelFacade;", "", b.X, "Lcom/zjwh/android_wh_physicalfitness/wearable/api/WearableBootstrapConfig;", "(Lcom/zjwh/android_wh_physicalfitness/wearable/api/WearableBootstrapConfig;)V", "registry", "Lcom/zjwh/android_wh_physicalfitness/wearable/provider/WearableProviderRegistry;", "(Lcom/zjwh/android_wh_physicalfitness/wearable/api/WearableBootstrapConfig;Lcom/zjwh/android_wh_physicalfitness/wearable/provider/WearableProviderRegistry;)V", "authorizationPartition", "Lcom/zjwh/android_wh_physicalfitness/wearable/model/AuthorizationPartition;", "connectionPartition", "Lcom/zjwh/android_wh_physicalfitness/wearable/model/ConnectionPartition;", AssistUtils.BRAND_HW, "Lcom/zjwh/android_wh_physicalfitness/wearable/provider/huawei/HuaweiWearableProvider;", "initialize", "", "observeAuthState", "Lkotlinx/coroutines/flow/Flow;", "Lcom/zjwh/android_wh_physicalfitness/wearable/model/AuthState;", "vendor", "Lcom/zjwh/android_wh_physicalfitness/wearable/model/VendorId;", "observeConnection", "Lcom/zjwh/android_wh_physicalfitness/wearable/model/ConnectionState;", "provider", "Lcom/zjwh/android_wh_physicalfitness/wearable/provider/WearableProvider;", "requestAuthorization", "Lcom/zjwh/android_wh_physicalfitness/wearable/model/AuthResult;", "metrics", "", "Lcom/zjwh/android_wh_physicalfitness/wearable/model/MetricType;", "(Lcom/zjwh/android_wh_physicalfitness/wearable/model/VendorId;Ljava/util/Set;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "vendorStatusSnapshot", "", "Lcom/zjwh/android_wh_physicalfitness/wearable/model/VendorStatusItem;", "xiaomi", "Lcom/zjwh/android_wh_physicalfitness/wearable/provider/xiaomi/XiaomiWearableProviderStub;", "Companion", "wearable_core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWearableModelFacade.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WearableModelFacade.kt\ncom/zjwh/android_wh_physicalfitness/wearable/api/WearableModelFacade\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,103:1\n1549#2:104\n1620#2,3:105\n1045#2:108\n766#2:109\n857#2,2:110\n766#2:112\n857#2,2:113\n*S KotlinDebug\n*F\n+ 1 WearableModelFacade.kt\ncom/zjwh/android_wh_physicalfitness/wearable/api/WearableModelFacade\n*L\n58#1:104\n58#1:105,3\n67#1:108\n73#1:109\n73#1:110,2\n84#1:112\n84#1:113,2\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class WearableModelFacade {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private static volatile WearableModelFacade instance;

    @NotNull
    private final WearableBootstrapConfig config;

    @NotNull
    private final WearableProviderRegistry registry;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0007R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/wearable/api/WearableModelFacade$Companion;", "", "()V", "instance", "Lcom/zjwh/android_wh_physicalfitness/wearable/api/WearableModelFacade;", "getOrCreate", b.X, "Lcom/zjwh/android_wh_physicalfitness/wearable/api/WearableBootstrapConfig;", "wearable_core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nWearableModelFacade.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WearableModelFacade.kt\ncom/zjwh/android_wh_physicalfitness/wearable/api/WearableModelFacade$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,103:1\n1#2:104\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final WearableModelFacade getOrCreate(@NotNull WearableBootstrapConfig config) {
            Intrinsics.checkNotNullParameter(config, "config");
            WearableModelFacade wearableModelFacade = WearableModelFacade.instance;
            if (wearableModelFacade == null) {
                synchronized (this) {
                    wearableModelFacade = WearableModelFacade.instance;
                    if (wearableModelFacade == null) {
                        wearableModelFacade = new WearableModelFacade(config);
                        Companion companion = WearableModelFacade.INSTANCE;
                        WearableModelFacade.instance = wearableModelFacade;
                    }
                }
            }
            return wearableModelFacade;
        }

        private Companion() {
        }
    }

    public WearableModelFacade(@NotNull WearableBootstrapConfig config, @NotNull WearableProviderRegistry registry) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(registry, "registry");
        this.config = config;
        this.registry = registry;
    }

    @NotNull
    public final AuthorizationPartition authorizationPartition() {
        List<VendorStatusItem> vendorStatusSnapshot = vendorStatusSnapshot();
        ArrayList arrayList = new ArrayList();
        for (Object obj : vendorStatusSnapshot) {
            VendorStatusItem vendorStatusItem = (VendorStatusItem) obj;
            if (vendorStatusItem.getAuthState() == AuthState.GRANTED || vendorStatusItem.getAuthState() == AuthState.PARTIAL) {
                arrayList.add(obj);
            }
        }
        return new AuthorizationPartition(arrayList, CollectionsKt.minus((Iterable) vendorStatusSnapshot, (Iterable) CollectionsKt.toSet(arrayList)));
    }

    @NotNull
    public final ConnectionPartition connectionPartition() {
        List<VendorStatusItem> vendorStatusSnapshot = vendorStatusSnapshot();
        ArrayList arrayList = new ArrayList();
        for (Object obj : vendorStatusSnapshot) {
            VendorStatusItem vendorStatusItem = (VendorStatusItem) obj;
            if (vendorStatusItem.getConnectionState() == ConnectionState.CONNECTED || vendorStatusItem.getConnectionState() == ConnectionState.RECONNECTING) {
                arrayList.add(obj);
            }
        }
        return new ConnectionPartition(arrayList, CollectionsKt.minus((Iterable) vendorStatusSnapshot, (Iterable) CollectionsKt.toSet(arrayList)));
    }

    @NotNull
    public final HuaweiWearableProvider huawei() {
        WearableProvider provider = provider(VendorId.HUAWEI);
        Intrinsics.checkNotNull(provider, "null cannot be cast to non-null type com.zjwh.android_wh_physicalfitness.wearable.provider.huawei.HuaweiWearableProvider");
        return (HuaweiWearableProvider) provider;
    }

    public final void initialize() {
        this.registry.initializeAll();
    }

    @NotNull
    public final Flow<AuthState> observeAuthState(@NotNull VendorId vendor) {
        Intrinsics.checkNotNullParameter(vendor, "vendor");
        return provider(vendor).observeAuthState();
    }

    @NotNull
    public final Flow<ConnectionState> observeConnection(@NotNull VendorId vendor) {
        Intrinsics.checkNotNullParameter(vendor, "vendor");
        return provider(vendor).observeConnection();
    }

    @NotNull
    public final WearableProvider provider(@NotNull VendorId vendor) {
        Intrinsics.checkNotNullParameter(vendor, "vendor");
        return this.registry.provider(vendor);
    }

    @Nullable
    public final Object requestAuthorization(@NotNull VendorId vendorId, @NotNull Set<? extends MetricType> set, @NotNull Continuation<? super AuthResult> continuation) {
        return provider(vendorId).requestAuthorization(set, continuation);
    }

    @NotNull
    public final List<VendorStatusItem> vendorStatusSnapshot() {
        Collection<WearableProvider> allProviders = this.registry.allProviders();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(allProviders, 10));
        for (WearableProvider wearableProvider : allProviders) {
            arrayList.add(new VendorStatusItem(wearableProvider.getVendor(), wearableProvider.currentAuthState(), wearableProvider.currentConnectionState(), wearableProvider.isRealtimeHeartRateLinked(), wearableProvider.isRealtimeStepsLinked(), wearableProvider.supportedMetrics()));
        }
        return CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: com.zjwh.android_wh_physicalfitness.wearable.api.WearableModelFacade$vendorStatusSnapshot$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(((VendorStatusItem) t).getVendor().name(), ((VendorStatusItem) t2).getVendor().name());
            }
        });
    }

    @NotNull
    public final XiaomiWearableProviderStub xiaomi() {
        WearableProvider provider = provider(VendorId.XIAOMI);
        Intrinsics.checkNotNull(provider, "null cannot be cast to non-null type com.zjwh.android_wh_physicalfitness.wearable.provider.xiaomi.XiaomiWearableProviderStub");
        return (XiaomiWearableProviderStub) provider;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WearableModelFacade(@NotNull WearableBootstrapConfig config) {
        this(config, WearableProviderRegistry.INSTANCE.m855default(config));
        Intrinsics.checkNotNullParameter(config, "config");
    }
}
