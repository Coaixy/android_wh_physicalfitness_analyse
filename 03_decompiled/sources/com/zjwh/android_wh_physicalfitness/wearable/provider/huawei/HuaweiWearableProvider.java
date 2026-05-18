package com.zjwh.android_wh_physicalfitness.wearable.provider.huawei;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.huawei.hms.hihealth.DataController;
import com.huawei.hms.hihealth.HuaweiHiHealth;
import com.huawei.hms.hihealth.SettingController;
import com.huawei.hms.hihealth.result.HealthKitAuthResult;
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
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 E2\u00020\u0001:\u0001EB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0014\u0010\u001e\u001a\u00020\u001f2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00100\u000fJ\b\u0010!\u001a\u00020\tH\u0016J\b\u0010\"\u001a\u00020\u000bH\u0016J\u0010\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u001fJ\b\u0010&\u001a\u00020'H\u0016J\b\u0010(\u001a\u00020\u0012H\u0016J\b\u0010)\u001a\u00020\u0012H\u0016J\u000e\u0010*\u001a\b\u0012\u0004\u0012\u00020\t0+H\u0016J\u000e\u0010,\u001a\b\u0012\u0004\u0012\u00020\u000b0+H\u0016J\u000e\u0010-\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140+J\u000e\u0010.\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170+J2\u0010/\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020201002\u0006\u00103\u001a\u00020\u00172\u0006\u00104\u001a\u00020\u0017H\u0086@ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b5\u00106J2\u00107\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020801002\u0006\u00103\u001a\u00020\u00172\u0006\u00104\u001a\u00020\u0017H\u0086@ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b9\u00106J\u001c\u0010:\u001a\b\u0012\u0004\u0012\u00020\u001700H\u0086@ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b;\u0010<J\u000e\u0010=\u001a\u00020>2\u0006\u0010?\u001a\u00020@J\u001c\u0010A\u001a\u00020$2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0096@¢\u0006\u0002\u0010BJ\u000e\u0010C\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0016J\b\u0010D\u001a\u00020'H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001a\u001a\u00020\u001bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006F"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/wearable/provider/huawei/HuaweiWearableProvider;", "Lcom/zjwh/android_wh_physicalfitness/wearable/provider/WearableProvider;", b.X, "Lcom/zjwh/android_wh_physicalfitness/wearable/api/WearableBootstrapConfig;", "(Lcom/zjwh/android_wh_physicalfitness/wearable/api/WearableBootstrapConfig;)V", "appContext", "Landroid/content/Context;", "authState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/zjwh/android_wh_physicalfitness/wearable/model/AuthState;", "connectionState", "Lcom/zjwh/android_wh_physicalfitness/wearable/model/ConnectionState;", "dataController", "Lcom/huawei/hms/hihealth/DataController;", "lastRequestedMetrics", "", "Lcom/zjwh/android_wh_physicalfitness/wearable/model/MetricType;", "realtimeHeartRateLinked", "", "realtimeHeartRateValue", "", "realtimeStepsLinked", "realtimeStepsValue", "", "settingController", "Lcom/huawei/hms/hihealth/SettingController;", "vendor", "Lcom/zjwh/android_wh_physicalfitness/wearable/model/VendorId;", "getVendor", "()Lcom/zjwh/android_wh_physicalfitness/wearable/model/VendorId;", "createAuthorizationIntent", "Landroid/content/Intent;", "metrics", "currentAuthState", "currentConnectionState", "handleAuthorizationResult", "Lcom/zjwh/android_wh_physicalfitness/wearable/model/AuthResult;", "data", "initialize", "", "isRealtimeHeartRateLinked", "isRealtimeStepsLinked", "observeAuthState", "Lkotlinx/coroutines/flow/Flow;", "observeConnection", "observeRealtimeHeartRateValue", "observeRealtimeStepsValue", "readHeartRateSamples", "Lkotlin/Result;", "", "Lcom/zjwh/android_wh_physicalfitness/wearable/model/MetricSample$HeartRate;", "startTimeMs", "endTimeMs", "readHeartRateSamples-0E7RQCE", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "readStepSamples", "Lcom/zjwh/android_wh_physicalfitness/wearable/model/MetricSample$Steps;", "readStepSamples-0E7RQCE", "readTodayStepsDelta", "readTodayStepsDelta-IoAF18A", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "realtimeBridge", "Lcom/zjwh/android_wh_physicalfitness/wearable/provider/huawei/HuaweiRealtimeHealthBridge;", "activity", "Landroid/app/Activity;", "requestAuthorization", "(Ljava/util/Set;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "supportedMetrics", "syncConnectionWithAuth", "Companion", "wearable_core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class HuaweiWearableProvider implements WearableProvider {

    @NotNull
    private static final String TAG = "HuaweiWearable";

    @NotNull
    private final Context appContext;

    @NotNull
    private final MutableStateFlow<AuthState> authState;

    @NotNull
    private final WearableBootstrapConfig config;

    @NotNull
    private final MutableStateFlow<ConnectionState> connectionState;

    @Nullable
    private DataController dataController;

    @NotNull
    private Set<? extends MetricType> lastRequestedMetrics;

    @NotNull
    private final MutableStateFlow<Boolean> realtimeHeartRateLinked;

    @NotNull
    private final MutableStateFlow<Integer> realtimeHeartRateValue;

    @NotNull
    private final MutableStateFlow<Boolean> realtimeStepsLinked;

    @NotNull
    private final MutableStateFlow<Long> realtimeStepsValue;

    @Nullable
    private SettingController settingController;

    @NotNull
    private final VendorId vendor;

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AuthState.values().length];
            try {
                iArr[AuthState.GRANTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AuthState.PARTIAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public HuaweiWearableProvider(@NotNull WearableBootstrapConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.config = config;
        this.vendor = VendorId.HUAWEI;
        Context applicationContext = config.getApplicationContext().getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        this.appContext = applicationContext;
        this.authState = StateFlowKt.MutableStateFlow(AuthState.NOT_REQUESTED);
        this.connectionState = StateFlowKt.MutableStateFlow(ConnectionState.DISCONNECTED);
        Boolean bool = Boolean.FALSE;
        this.realtimeHeartRateLinked = StateFlowKt.MutableStateFlow(bool);
        this.realtimeStepsLinked = StateFlowKt.MutableStateFlow(bool);
        this.realtimeHeartRateValue = StateFlowKt.MutableStateFlow(null);
        this.realtimeStepsValue = StateFlowKt.MutableStateFlow(null);
        this.lastRequestedMetrics = SetsKt.emptySet();
    }

    private final void syncConnectionWithAuth() {
        MutableStateFlow<ConnectionState> mutableStateFlow = this.connectionState;
        int i = WhenMappings.$EnumSwitchMapping$0[this.authState.getValue().ordinal()];
        mutableStateFlow.setValue((i == 1 || i == 2) ? ConnectionState.CONNECTED : ConnectionState.DISCONNECTED);
        if (this.connectionState.getValue() == ConnectionState.DISCONNECTED) {
            MutableStateFlow<Boolean> mutableStateFlow2 = this.realtimeHeartRateLinked;
            Boolean bool = Boolean.FALSE;
            mutableStateFlow2.setValue(bool);
            this.realtimeStepsLinked.setValue(bool);
            this.realtimeHeartRateValue.setValue(null);
            this.realtimeStepsValue.setValue(null);
        }
    }

    @NotNull
    public final Intent createAuthorizationIntent(@NotNull Set<? extends MetricType> metrics) {
        Intrinsics.checkNotNullParameter(metrics, "metrics");
        SettingController settingController = this.settingController;
        if (settingController == null) {
            throw new IllegalStateException("call initialize() before createAuthorizationIntent".toString());
        }
        this.lastRequestedMetrics = metrics;
        this.authState.setValue(AuthState.REQUESTING);
        Intent requestAuthorizationIntent = settingController.requestAuthorizationIntent(HuaweiHealthKitScopes.INSTANCE.scopesFor(metrics), true);
        Intrinsics.checkNotNullExpressionValue(requestAuthorizationIntent, "requestAuthorizationIntent(...)");
        return requestAuthorizationIntent;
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

    @NotNull
    public final AuthResult handleAuthorizationResult(@Nullable Intent data) {
        SettingController settingController = this.settingController;
        if (settingController == null) {
            MutableStateFlow<AuthState> mutableStateFlow = this.authState;
            AuthState authState = AuthState.DENIED;
            mutableStateFlow.setValue(authState);
            return new AuthResult(authState, null, "SettingController null, call initialize()", 2, null);
        }
        HealthKitAuthResult parseHealthKitAuthResultFromIntent = settingController.parseHealthKitAuthResultFromIntent(data);
        if (parseHealthKitAuthResultFromIntent == null) {
            MutableStateFlow<AuthState> mutableStateFlow2 = this.authState;
            AuthState authState2 = AuthState.DENIED;
            mutableStateFlow2.setValue(authState2);
            syncConnectionWithAuth();
            return new AuthResult(authState2, null, "parseHealthKitAuthResultFromIntent returned null", 2, null);
        }
        if (parseHealthKitAuthResultFromIntent.isSuccess()) {
            MutableStateFlow<AuthState> mutableStateFlow3 = this.authState;
            AuthState authState3 = AuthState.GRANTED;
            mutableStateFlow3.setValue(authState3);
            syncConnectionWithAuth();
            Set<? extends MetricType> set = this.lastRequestedMetrics;
            if (set.isEmpty()) {
                set = SetsKt.setOf((Object[]) new MetricType[]{MetricType.STEPS, MetricType.HEART_RATE});
            }
            return new AuthResult(authState3, set, null, 4, null);
        }
        MutableStateFlow<AuthState> mutableStateFlow4 = this.authState;
        AuthState authState4 = AuthState.DENIED;
        mutableStateFlow4.setValue(authState4);
        syncConnectionWithAuth();
        return new AuthResult(authState4, null, "Huawei auth error: " + parseHealthKitAuthResultFromIntent.getErrorCode(), 2, null);
    }

    @Override // com.zjwh.android_wh_physicalfitness.wearable.provider.WearableProvider
    public void initialize() {
        this.settingController = HuaweiHiHealth.getSettingController(this.appContext);
        this.dataController = HuaweiHiHealth.getDataController(this.appContext);
        this.config.getDebugLogging();
    }

    @Override // com.zjwh.android_wh_physicalfitness.wearable.provider.WearableProvider
    public boolean isRealtimeHeartRateLinked() {
        return this.realtimeHeartRateLinked.getValue().booleanValue();
    }

    @Override // com.zjwh.android_wh_physicalfitness.wearable.provider.WearableProvider
    public boolean isRealtimeStepsLinked() {
        return this.realtimeStepsLinked.getValue().booleanValue();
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

    @NotNull
    public final Flow<Integer> observeRealtimeHeartRateValue() {
        return FlowKt.asStateFlow(this.realtimeHeartRateValue);
    }

    @NotNull
    public final Flow<Long> observeRealtimeStepsValue() {
        return FlowKt.asStateFlow(this.realtimeStepsValue);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0035  */
    @org.jetbrains.annotations.Nullable
    /* renamed from: readHeartRateSamples-0E7RQCE, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m856readHeartRateSamples0E7RQCE(long r9, long r11, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Result<? extends java.util.List<com.zjwh.android_wh_physicalfitness.wearable.model.MetricSample.HeartRate>>> r13) {
        /*
            r8 = this;
            boolean r0 = r13 instanceof com.zjwh.android_wh_physicalfitness.wearable.provider.huawei.HuaweiWearableProvider$readHeartRateSamples$1
            if (r0 == 0) goto L14
            r0 = r13
            com.zjwh.android_wh_physicalfitness.wearable.provider.huawei.HuaweiWearableProvider$readHeartRateSamples$1 r0 = (com.zjwh.android_wh_physicalfitness.wearable.provider.huawei.HuaweiWearableProvider$readHeartRateSamples$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.label = r1
        L12:
            r7 = r0
            goto L1a
        L14:
            com.zjwh.android_wh_physicalfitness.wearable.provider.huawei.HuaweiWearableProvider$readHeartRateSamples$1 r0 = new com.zjwh.android_wh_physicalfitness.wearable.provider.huawei.HuaweiWearableProvider$readHeartRateSamples$1
            r0.<init>(r8, r13)
            goto L12
        L1a:
            java.lang.Object r13 = r7.result
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r2 = 1
            if (r1 == 0) goto L35
            if (r1 != r2) goto L2d
            kotlin.ResultKt.throwOnFailure(r13)     // Catch: java.lang.Throwable -> L2b
            goto L4c
        L2b:
            r9 = move-exception
            goto L5f
        L2d:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L35:
            kotlin.ResultKt.throwOnFailure(r13)
            kotlin.Result$Companion r13 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L2b
            com.huawei.hms.hihealth.DataController r13 = r8.dataController     // Catch: java.lang.Throwable -> L2b
            if (r13 == 0) goto L53
            com.zjwh.android_wh_physicalfitness.wearable.provider.huawei.HuaweiHealthDataReader r1 = com.zjwh.android_wh_physicalfitness.wearable.provider.huawei.HuaweiHealthDataReader.INSTANCE     // Catch: java.lang.Throwable -> L2b
            r7.label = r2     // Catch: java.lang.Throwable -> L2b
            r2 = r13
            r3 = r9
            r5 = r11
            java.lang.Object r13 = r1.readHeartRateSamples(r2, r3, r5, r7)     // Catch: java.lang.Throwable -> L2b
            if (r13 != r0) goto L4c
            return r0
        L4c:
            java.util.List r13 = (java.util.List) r13     // Catch: java.lang.Throwable -> L2b
            java.lang.Object r9 = kotlin.Result.m863constructorimpl(r13)     // Catch: java.lang.Throwable -> L2b
            goto L69
        L53:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L2b
            java.lang.String r10 = "DataController null, call initialize()"
            java.lang.String r10 = r10.toString()     // Catch: java.lang.Throwable -> L2b
            r9.<init>(r10)     // Catch: java.lang.Throwable -> L2b
            throw r9     // Catch: java.lang.Throwable -> L2b
        L5f:
            kotlin.Result$Companion r10 = kotlin.Result.INSTANCE
            java.lang.Object r9 = kotlin.ResultKt.createFailure(r9)
            java.lang.Object r9 = kotlin.Result.m863constructorimpl(r9)
        L69:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.wearable.provider.huawei.HuaweiWearableProvider.m856readHeartRateSamples0E7RQCE(long, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0035  */
    @org.jetbrains.annotations.Nullable
    /* renamed from: readStepSamples-0E7RQCE, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m857readStepSamples0E7RQCE(long r9, long r11, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Result<? extends java.util.List<com.zjwh.android_wh_physicalfitness.wearable.model.MetricSample.Steps>>> r13) {
        /*
            r8 = this;
            boolean r0 = r13 instanceof com.zjwh.android_wh_physicalfitness.wearable.provider.huawei.HuaweiWearableProvider$readStepSamples$1
            if (r0 == 0) goto L14
            r0 = r13
            com.zjwh.android_wh_physicalfitness.wearable.provider.huawei.HuaweiWearableProvider$readStepSamples$1 r0 = (com.zjwh.android_wh_physicalfitness.wearable.provider.huawei.HuaweiWearableProvider$readStepSamples$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.label = r1
        L12:
            r7 = r0
            goto L1a
        L14:
            com.zjwh.android_wh_physicalfitness.wearable.provider.huawei.HuaweiWearableProvider$readStepSamples$1 r0 = new com.zjwh.android_wh_physicalfitness.wearable.provider.huawei.HuaweiWearableProvider$readStepSamples$1
            r0.<init>(r8, r13)
            goto L12
        L1a:
            java.lang.Object r13 = r7.result
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r2 = 1
            if (r1 == 0) goto L35
            if (r1 != r2) goto L2d
            kotlin.ResultKt.throwOnFailure(r13)     // Catch: java.lang.Throwable -> L2b
            goto L4c
        L2b:
            r9 = move-exception
            goto L5f
        L2d:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L35:
            kotlin.ResultKt.throwOnFailure(r13)
            kotlin.Result$Companion r13 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L2b
            com.huawei.hms.hihealth.DataController r13 = r8.dataController     // Catch: java.lang.Throwable -> L2b
            if (r13 == 0) goto L53
            com.zjwh.android_wh_physicalfitness.wearable.provider.huawei.HuaweiHealthDataReader r1 = com.zjwh.android_wh_physicalfitness.wearable.provider.huawei.HuaweiHealthDataReader.INSTANCE     // Catch: java.lang.Throwable -> L2b
            r7.label = r2     // Catch: java.lang.Throwable -> L2b
            r2 = r13
            r3 = r9
            r5 = r11
            java.lang.Object r13 = r1.readStepSamples(r2, r3, r5, r7)     // Catch: java.lang.Throwable -> L2b
            if (r13 != r0) goto L4c
            return r0
        L4c:
            java.util.List r13 = (java.util.List) r13     // Catch: java.lang.Throwable -> L2b
            java.lang.Object r9 = kotlin.Result.m863constructorimpl(r13)     // Catch: java.lang.Throwable -> L2b
            goto L69
        L53:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L2b
            java.lang.String r10 = "DataController null, call initialize()"
            java.lang.String r10 = r10.toString()     // Catch: java.lang.Throwable -> L2b
            r9.<init>(r10)     // Catch: java.lang.Throwable -> L2b
            throw r9     // Catch: java.lang.Throwable -> L2b
        L5f:
            kotlin.Result$Companion r10 = kotlin.Result.INSTANCE
            java.lang.Object r9 = kotlin.ResultKt.createFailure(r9)
            java.lang.Object r9 = kotlin.Result.m863constructorimpl(r9)
        L69:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.wearable.provider.huawei.HuaweiWearableProvider.m857readStepSamples0E7RQCE(long, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    @org.jetbrains.annotations.Nullable
    /* renamed from: readTodayStepsDelta-IoAF18A, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m858readTodayStepsDeltaIoAF18A(@org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Result<java.lang.Long>> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.zjwh.android_wh_physicalfitness.wearable.provider.huawei.HuaweiWearableProvider$readTodayStepsDelta$1
            if (r0 == 0) goto L13
            r0 = r5
            com.zjwh.android_wh_physicalfitness.wearable.provider.huawei.HuaweiWearableProvider$readTodayStepsDelta$1 r0 = (com.zjwh.android_wh_physicalfitness.wearable.provider.huawei.HuaweiWearableProvider$readTodayStepsDelta$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.zjwh.android_wh_physicalfitness.wearable.provider.huawei.HuaweiWearableProvider$readTodayStepsDelta$1 r0 = new com.zjwh.android_wh_physicalfitness.wearable.provider.huawei.HuaweiWearableProvider$readTodayStepsDelta$1
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            kotlin.ResultKt.throwOnFailure(r5)     // Catch: java.lang.Throwable -> L29
            goto L47
        L29:
            r5 = move-exception
            goto L62
        L2b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L33:
            kotlin.ResultKt.throwOnFailure(r5)
            kotlin.Result$Companion r5 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L29
            com.huawei.hms.hihealth.DataController r5 = r4.dataController     // Catch: java.lang.Throwable -> L29
            if (r5 == 0) goto L56
            com.zjwh.android_wh_physicalfitness.wearable.provider.huawei.HuaweiHealthDataReader r2 = com.zjwh.android_wh_physicalfitness.wearable.provider.huawei.HuaweiHealthDataReader.INSTANCE     // Catch: java.lang.Throwable -> L29
            r0.label = r3     // Catch: java.lang.Throwable -> L29
            java.lang.Object r5 = r2.readTodayStepsDelta(r5, r0)     // Catch: java.lang.Throwable -> L29
            if (r5 != r1) goto L47
            return r1
        L47:
            java.lang.Number r5 = (java.lang.Number) r5     // Catch: java.lang.Throwable -> L29
            long r0 = r5.longValue()     // Catch: java.lang.Throwable -> L29
            java.lang.Long r5 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r0)     // Catch: java.lang.Throwable -> L29
            java.lang.Object r5 = kotlin.Result.m863constructorimpl(r5)     // Catch: java.lang.Throwable -> L29
            goto L6c
        L56:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L29
            java.lang.String r0 = "DataController null, call initialize()"
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L29
            r5.<init>(r0)     // Catch: java.lang.Throwable -> L29
            throw r5     // Catch: java.lang.Throwable -> L29
        L62:
            kotlin.Result$Companion r0 = kotlin.Result.INSTANCE
            java.lang.Object r5 = kotlin.ResultKt.createFailure(r5)
            java.lang.Object r5 = kotlin.Result.m863constructorimpl(r5)
        L6c:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.wearable.provider.huawei.HuaweiWearableProvider.m858readTodayStepsDeltaIoAF18A(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @NotNull
    public final HuaweiRealtimeHealthBridge realtimeBridge(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return new HuaweiRealtimeHealthBridge(activity, new Function2<MetricType, Boolean, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.wearable.provider.huawei.HuaweiWearableProvider$realtimeBridge$1

            @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
            public /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[MetricType.values().length];
                    try {
                        iArr[MetricType.HEART_RATE.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[MetricType.STEPS.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(MetricType metricType, Boolean bool) {
                invoke(metricType, bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(@NotNull MetricType metric, boolean z) {
                MutableStateFlow mutableStateFlow;
                MutableStateFlow mutableStateFlow2;
                Intrinsics.checkNotNullParameter(metric, "metric");
                int i = WhenMappings.$EnumSwitchMapping$0[metric.ordinal()];
                if (i == 1) {
                    mutableStateFlow = HuaweiWearableProvider.this.realtimeHeartRateLinked;
                    mutableStateFlow.setValue(Boolean.valueOf(z));
                } else {
                    if (i != 2) {
                        return;
                    }
                    mutableStateFlow2 = HuaweiWearableProvider.this.realtimeStepsLinked;
                    mutableStateFlow2.setValue(Boolean.valueOf(z));
                }
            }
        }, new Function2<MetricType, Double, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.wearable.provider.huawei.HuaweiWearableProvider$realtimeBridge$2

            @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
            public /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[MetricType.values().length];
                    try {
                        iArr[MetricType.HEART_RATE.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[MetricType.STEPS.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(MetricType metricType, Double d) {
                invoke(metricType, d.doubleValue());
                return Unit.INSTANCE;
            }

            public final void invoke(@NotNull MetricType metric, double d) {
                MutableStateFlow mutableStateFlow;
                MutableStateFlow mutableStateFlow2;
                Intrinsics.checkNotNullParameter(metric, "metric");
                int i = WhenMappings.$EnumSwitchMapping$0[metric.ordinal()];
                if (i == 1) {
                    mutableStateFlow = HuaweiWearableProvider.this.realtimeHeartRateValue;
                    mutableStateFlow.setValue(Integer.valueOf((int) d));
                } else {
                    if (i != 2) {
                        return;
                    }
                    mutableStateFlow2 = HuaweiWearableProvider.this.realtimeStepsValue;
                    mutableStateFlow2.setValue(Long.valueOf((long) d));
                }
            }
        });
    }

    @Override // com.zjwh.android_wh_physicalfitness.wearable.provider.WearableProvider
    @Nullable
    public Object requestAuthorization(@NotNull Set<? extends MetricType> set, @NotNull Continuation<? super AuthResult> continuation) {
        return new AuthResult(AuthState.NOT_REQUESTED, null, "华为运动健康授权请在界面中调用 createAuthorizationIntent() 启动授权页，并在回调中使用 handleAuthorizationResult()", 2, null);
    }

    @Override // com.zjwh.android_wh_physicalfitness.wearable.provider.WearableProvider
    @NotNull
    public Set<MetricType> supportedMetrics() {
        return SetsKt.setOf((Object[]) new MetricType[]{MetricType.HEART_RATE, MetricType.STEPS, MetricType.GROUND_CONTACT_TIME, MetricType.VERTICAL_OSCILLATION});
    }
}
