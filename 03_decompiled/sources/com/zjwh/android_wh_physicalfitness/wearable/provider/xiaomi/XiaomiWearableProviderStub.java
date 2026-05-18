package com.zjwh.android_wh_physicalfitness.wearable.provider.xiaomi;

import com.igexin.push.core.b;
import com.zjwh.android_wh_physicalfitness.wearable.api.WearableBootstrapConfig;
import com.zjwh.android_wh_physicalfitness.wearable.model.AuthResult;
import com.zjwh.android_wh_physicalfitness.wearable.model.AuthState;
import com.zjwh.android_wh_physicalfitness.wearable.model.ConnectionState;
import com.zjwh.android_wh_physicalfitness.wearable.model.MetricType;
import com.zjwh.android_wh_physicalfitness.wearable.model.VendorId;
import com.zjwh.android_wh_physicalfitness.wearable.provider.WearableProvider;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u000e\u001a\u00020\u0007H\u0016J\b\u0010\u000f\u001a\u00020\tH\u0016J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\u000e\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\u0013H\u0016J\u000e\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\t0\u0013H\u0016J\u001c\u0010\u0015\u001a\u00020\u00162\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0096@¢\u0006\u0002\u0010\u001aJ\u000e\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0016R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\u00020\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u001c"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/wearable/provider/xiaomi/XiaomiWearableProviderStub;", "Lcom/zjwh/android_wh_physicalfitness/wearable/provider/WearableProvider;", b.X, "Lcom/zjwh/android_wh_physicalfitness/wearable/api/WearableBootstrapConfig;", "(Lcom/zjwh/android_wh_physicalfitness/wearable/api/WearableBootstrapConfig;)V", "authState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/zjwh/android_wh_physicalfitness/wearable/model/AuthState;", "connectionState", "Lcom/zjwh/android_wh_physicalfitness/wearable/model/ConnectionState;", "vendor", "Lcom/zjwh/android_wh_physicalfitness/wearable/model/VendorId;", "getVendor", "()Lcom/zjwh/android_wh_physicalfitness/wearable/model/VendorId;", "currentAuthState", "currentConnectionState", "initialize", "", "observeAuthState", "Lkotlinx/coroutines/flow/Flow;", "observeConnection", "requestAuthorization", "Lcom/zjwh/android_wh_physicalfitness/wearable/model/AuthResult;", "metrics", "", "Lcom/zjwh/android_wh_physicalfitness/wearable/model/MetricType;", "(Ljava/util/Set;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "supportedMetrics", "wearable_core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class XiaomiWearableProviderStub implements WearableProvider {

    @NotNull
    private final MutableStateFlow<AuthState> authState;

    @NotNull
    private final WearableBootstrapConfig config;

    @NotNull
    private final MutableStateFlow<ConnectionState> connectionState;

    @NotNull
    private final VendorId vendor;

    public XiaomiWearableProviderStub(@NotNull WearableBootstrapConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.config = config;
        this.vendor = VendorId.XIAOMI;
        this.authState = StateFlowKt.MutableStateFlow(AuthState.NOT_REQUESTED);
        this.connectionState = StateFlowKt.MutableStateFlow(ConnectionState.DISCONNECTED);
    }

    @Override // com.zjwh.android_wh_physicalfitness.wearable.provider.WearableProvider
    @NotNull
    public AuthState currentAuthState() {
        return this.authState.getValue();
    }

    @Override // com.zjwh.android_wh_physicalfitness.wearable.provider.WearableProvider
    @NotNull
    public ConnectionState currentConnectionState() {
        return this.connectionState.getValue();
    }

    @Override // com.zjwh.android_wh_physicalfitness.wearable.provider.WearableProvider
    @NotNull
    public VendorId getVendor() {
        return this.vendor;
    }

    @Override // com.zjwh.android_wh_physicalfitness.wearable.provider.WearableProvider
    public void initialize() {
    }

    @Override // com.zjwh.android_wh_physicalfitness.wearable.provider.WearableProvider
    public boolean isRealtimeHeartRateLinked() {
        return WearableProvider.DefaultImpls.isRealtimeHeartRateLinked(this);
    }

    @Override // com.zjwh.android_wh_physicalfitness.wearable.provider.WearableProvider
    public boolean isRealtimeStepsLinked() {
        return WearableProvider.DefaultImpls.isRealtimeStepsLinked(this);
    }

    @Override // com.zjwh.android_wh_physicalfitness.wearable.provider.WearableProvider
    @NotNull
    public Flow<AuthState> observeAuthState() {
        return FlowKt.asStateFlow(this.authState);
    }

    @Override // com.zjwh.android_wh_physicalfitness.wearable.provider.WearableProvider
    @NotNull
    public Flow<ConnectionState> observeConnection() {
        return FlowKt.asStateFlow(this.connectionState);
    }

    @Override // com.zjwh.android_wh_physicalfitness.wearable.provider.WearableProvider
    @Nullable
    public Object requestAuthorization(@NotNull Set<? extends MetricType> set, @NotNull Continuation<? super AuthResult> continuation) {
        return new AuthResult(AuthState.DENIED, null, "小米通道未实现：请接入 Health Connect 或 BLE 后替换本 Stub", 2, null);
    }

    @Override // com.zjwh.android_wh_physicalfitness.wearable.provider.WearableProvider
    @NotNull
    public Set<MetricType> supportedMetrics() {
        return SetsKt.emptySet();
    }
}
