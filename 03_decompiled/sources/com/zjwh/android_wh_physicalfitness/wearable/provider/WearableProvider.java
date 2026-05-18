package com.zjwh.android_wh_physicalfitness.wearable.provider;

import com.zjwh.android_wh_physicalfitness.wearable.model.AuthResult;
import com.zjwh.android_wh_physicalfitness.wearable.model.AuthState;
import com.zjwh.android_wh_physicalfitness.wearable.model.ConnectionState;
import com.zjwh.android_wh_physicalfitness.wearable.model.MetricType;
import com.zjwh.android_wh_physicalfitness.wearable.model.VendorId;
import java.util.Set;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\tH&J\b\u0010\n\u001a\u00020\u000bH&J\b\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\rH\u0016J\u000e\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\u0010H&J\u000e\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\t0\u0010H&J\u001c\u0010\u0012\u001a\u00020\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H¦@¢\u0006\u0002\u0010\u0017J\u000e\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0019"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/wearable/provider/WearableProvider;", "", "vendor", "Lcom/zjwh/android_wh_physicalfitness/wearable/model/VendorId;", "getVendor", "()Lcom/zjwh/android_wh_physicalfitness/wearable/model/VendorId;", "currentAuthState", "Lcom/zjwh/android_wh_physicalfitness/wearable/model/AuthState;", "currentConnectionState", "Lcom/zjwh/android_wh_physicalfitness/wearable/model/ConnectionState;", "initialize", "", "isRealtimeHeartRateLinked", "", "isRealtimeStepsLinked", "observeAuthState", "Lkotlinx/coroutines/flow/Flow;", "observeConnection", "requestAuthorization", "Lcom/zjwh/android_wh_physicalfitness/wearable/model/AuthResult;", "metrics", "", "Lcom/zjwh/android_wh_physicalfitness/wearable/model/MetricType;", "(Ljava/util/Set;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "supportedMetrics", "wearable_core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public interface WearableProvider {

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class DefaultImpls {
        public static boolean isRealtimeHeartRateLinked(@NotNull WearableProvider wearableProvider) {
            return false;
        }

        public static boolean isRealtimeStepsLinked(@NotNull WearableProvider wearableProvider) {
            return false;
        }
    }

    @NotNull
    AuthState currentAuthState();

    @NotNull
    ConnectionState currentConnectionState();

    @NotNull
    VendorId getVendor();

    void initialize();

    boolean isRealtimeHeartRateLinked();

    boolean isRealtimeStepsLinked();

    @NotNull
    Flow<AuthState> observeAuthState();

    @NotNull
    Flow<ConnectionState> observeConnection();

    @Nullable
    Object requestAuthorization(@NotNull Set<? extends MetricType> set, @NotNull Continuation<? super AuthResult> continuation);

    @NotNull
    Set<MetricType> supportedMetrics();
}
