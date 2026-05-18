package com.zjwh.android_wh_physicalfitness.mvi.sport.helper;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.umeng.analytics.pro.bm;
import com.zjwh.android_wh_physicalfitness.config.Constant;
import com.zjwh.android_wh_physicalfitness.entity.database.MyLocation;
import com.zjwh.android_wh_physicalfitness.mvi.sport.CreditRunPIml;
import com.zjwh.android_wh_physicalfitness.service.PassFivePointEvent;
import com.zjwh.android_wh_physicalfitness.service.PluginRunService;
import com.zjwh.android_wh_physicalfitness.service.ServiceEvent;
import com.zjwh.android_wh_physicalfitness.service.SpeedData;
import com.zjwh.android_wh_physicalfitness.utils.MyRunningGoalStore;
import com.zjwh.android_wh_physicalfitness.utils.sport.LocationAnalysisHelper;
import com.zjwh.android_wh_physicalfitness.utils.sport.LocationGeoFenceHelper;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0093\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f*\u0001\u000e\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J \u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020%2\u0006\u00100\u001a\u0002012\b\b\u0002\u00102\u001a\u00020\u0007JB\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020%2\u0006\u00100\u001a\u0002012\b\b\u0002\u00102\u001a\u00020\u00072\n\b\u0002\u00103\u001a\u0004\u0018\u0001012\n\b\u0002\u00104\u001a\u0004\u0018\u0001012\b\b\u0002\u00105\u001a\u00020%J\r\u00106\u001a\u0004\u0018\u00010.¢\u0006\u0002\u00107J\r\u00108\u001a\u0004\u0018\u00010.¢\u0006\u0002\u00107J\u0017\u00109\u001a\u0004\u0018\u00010.2\b\u0010:\u001a\u0004\u0018\u00010;¢\u0006\u0002\u0010<J\r\u0010=\u001a\u0004\u0018\u00010.¢\u0006\u0002\u00107J\r\u0010>\u001a\u0004\u0018\u00010.¢\u0006\u0002\u00107J\u0017\u0010?\u001a\u0004\u0018\u00010.2\b\u0010:\u001a\u0004\u0018\u00010@¢\u0006\u0002\u0010AJ\u0015\u0010B\u001a\u0004\u0018\u00010.2\u0006\u0010C\u001a\u00020\u0007¢\u0006\u0002\u0010DJ\r\u0010E\u001a\u0004\u0018\u00010.¢\u0006\u0002\u00107J\r\u0010F\u001a\u0004\u0018\u00010.¢\u0006\u0002\u00107J\r\u0010G\u001a\u0004\u0018\u00010.¢\u0006\u0002\u00107J\u0006\u0010H\u001a\u00020.J\u001e\u0010I\u001a\u00020.2\u0006\u0010J\u001a\u0002012\u0006\u0010\u0010\u001a\u0002012\u0006\u0010K\u001a\u000201R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0019\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\n8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0010\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00118F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00168F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\n8F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\fR\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0019\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\n8F¢\u0006\u0006\u001a\u0004\b!\u0010\fR\u0017\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00070\u0011¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0014R\u0019\u0010$\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010\u00118F¢\u0006\u0006\u001a\u0004\b&\u0010\u0014R\u0019\u0010'\u001a\n\u0012\u0004\u0012\u00020(\u0018\u00010\u00118F¢\u0006\u0006\u001a\u0004\b)\u0010\u0014R\u0019\u0010*\u001a\n\u0012\u0004\u0012\u00020+\u0018\u00010\u00118F¢\u0006\u0006\u001a\u0004\b,\u0010\u0014¨\u0006L"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/sport/helper/PluginServiceHelper;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "_serviceReady", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "bound", "changeInAreaEvents", "Lkotlinx/coroutines/flow/Flow;", "getChangeInAreaEvents", "()Lkotlinx/coroutines/flow/Flow;", "connection", "com/zjwh/android_wh_physicalfitness/mvi/sport/helper/PluginServiceHelper$connection$1", "Lcom/zjwh/android_wh_physicalfitness/mvi/sport/helper/PluginServiceHelper$connection$1;", "distance", "Lkotlinx/coroutines/flow/StateFlow;", "", "getDistance", "()Lkotlinx/coroutines/flow/StateFlow;", "locationUpdates", "Lkotlinx/coroutines/flow/SharedFlow;", "Lcom/zjwh/android_wh_physicalfitness/entity/database/MyLocation;", "getLocationUpdates", "()Lkotlinx/coroutines/flow/SharedFlow;", "passFivePointEvents", "Lcom/zjwh/android_wh_physicalfitness/service/PassFivePointEvent;", "getPassFivePointEvents", "service", "Lcom/zjwh/android_wh_physicalfitness/service/PluginRunService;", "serviceEvents", "Lcom/zjwh/android_wh_physicalfitness/service/ServiceEvent;", "getServiceEvents", "serviceReady", "getServiceReady", "signal", "", "getSignal", "speed", "Lcom/zjwh/android_wh_physicalfitness/service/SpeedData;", "getSpeed", CrashHianalyticsData.TIME, "", "getTime", "bind", "", "serviceType", "startPoint", "", "isRestart", "fivePoints", "runes", bm.bw, "disableBackgroundLocation", "()Lkotlin/Unit;", "enableBackgroundLocation", "setAnalysisHelper", "helper", "Lcom/zjwh/android_wh_physicalfitness/utils/sport/LocationAnalysisHelper;", "(Lcom/zjwh/android_wh_physicalfitness/utils/sport/LocationAnalysisHelper;)Lkotlin/Unit;", "setEndLeLapsData", "setFinish", "setGeoFenceHelper", "Lcom/zjwh/android_wh_physicalfitness/utils/sport/LocationGeoFenceHelper;", "(Lcom/zjwh/android_wh_physicalfitness/utils/sport/LocationGeoFenceHelper;)Lkotlin/Unit;", "setPause", "isPause", "(Z)Lkotlin/Unit;", "setRecovery", "setTipDismiss", "setValid", "unbind", "updateNotification", "duration", MyRunningGoalStore.TYPE_PACE, "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPluginServiceHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PluginServiceHelper.kt\ncom/zjwh/android_wh_physicalfitness/mvi/sport/helper/PluginServiceHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,109:1\n1#2:110\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class PluginServiceHelper {

    @NotNull
    private final MutableStateFlow<Boolean> _serviceReady;
    private boolean bound;

    @NotNull
    private final PluginServiceHelper$connection$1 connection;

    @NotNull
    private final Context context;

    @Nullable
    private PluginRunService service;

    @NotNull
    private final StateFlow<Boolean> serviceReady;

    /* JADX WARN: Type inference failed for: r2v3, types: [com.zjwh.android_wh_physicalfitness.mvi.sport.helper.PluginServiceHelper$connection$1] */
    public PluginServiceHelper(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        MutableStateFlow<Boolean> MutableStateFlow = StateFlowKt.MutableStateFlow(Boolean.FALSE);
        this._serviceReady = MutableStateFlow;
        this.serviceReady = MutableStateFlow;
        this.connection = new ServiceConnection() { // from class: com.zjwh.android_wh_physicalfitness.mvi.sport.helper.PluginServiceHelper$connection$1
            @Override // android.content.ServiceConnection
            public void onServiceConnected(@NotNull ComponentName name, @NotNull IBinder binder) {
                MutableStateFlow mutableStateFlow;
                Intrinsics.checkNotNullParameter(name, "name");
                Intrinsics.checkNotNullParameter(binder, "binder");
                PluginServiceHelper.this.service = ((PluginRunService.PluginBinder) binder).getThis$0();
                mutableStateFlow = PluginServiceHelper.this._serviceReady;
                mutableStateFlow.setValue(Boolean.TRUE);
            }

            @Override // android.content.ServiceConnection
            public void onServiceDisconnected(@NotNull ComponentName name) {
                MutableStateFlow mutableStateFlow;
                Intrinsics.checkNotNullParameter(name, "name");
                PluginServiceHelper.this.service = null;
                mutableStateFlow = PluginServiceHelper.this._serviceReady;
                mutableStateFlow.setValue(Boolean.FALSE);
            }
        };
    }

    public static /* synthetic */ void bind$default(PluginServiceHelper pluginServiceHelper, int i, String str, boolean z, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            z = false;
        }
        pluginServiceHelper.bind(i, str, z);
    }

    public final void bind(int serviceType, @NotNull String startPoint, boolean isRestart) {
        Intrinsics.checkNotNullParameter(startPoint, "startPoint");
        bind(serviceType, startPoint, isRestart, null, null, -1);
    }

    @Nullable
    public final Unit disableBackgroundLocation() {
        PluginRunService pluginRunService = this.service;
        if (pluginRunService == null) {
            return null;
        }
        pluginRunService.disableBackgroundLocation();
        return Unit.INSTANCE;
    }

    @Nullable
    public final Unit enableBackgroundLocation() {
        PluginRunService pluginRunService = this.service;
        if (pluginRunService == null) {
            return null;
        }
        pluginRunService.enableBackgroundLocation();
        return Unit.INSTANCE;
    }

    @Nullable
    public final Flow<Boolean> getChangeInAreaEvents() {
        PluginRunService pluginRunService = this.service;
        if (pluginRunService != null) {
            return pluginRunService.getChangeInAreaEvents();
        }
        return null;
    }

    @Nullable
    public final StateFlow<Double> getDistance() {
        PluginRunService pluginRunService = this.service;
        if (pluginRunService != null) {
            return pluginRunService.getDistance();
        }
        return null;
    }

    @Nullable
    public final SharedFlow<MyLocation> getLocationUpdates() {
        PluginRunService pluginRunService = this.service;
        if (pluginRunService != null) {
            return pluginRunService.getLocationUpdates();
        }
        return null;
    }

    @Nullable
    public final Flow<PassFivePointEvent> getPassFivePointEvents() {
        PluginRunService pluginRunService = this.service;
        if (pluginRunService != null) {
            return pluginRunService.getPassFivePointEvents();
        }
        return null;
    }

    @Nullable
    public final Flow<ServiceEvent> getServiceEvents() {
        PluginRunService pluginRunService = this.service;
        if (pluginRunService != null) {
            return pluginRunService.getServiceEvents();
        }
        return null;
    }

    @NotNull
    public final StateFlow<Boolean> getServiceReady() {
        return this.serviceReady;
    }

    @Nullable
    public final StateFlow<Integer> getSignal() {
        PluginRunService pluginRunService = this.service;
        if (pluginRunService != null) {
            return pluginRunService.getSignal();
        }
        return null;
    }

    @Nullable
    public final StateFlow<SpeedData> getSpeed() {
        PluginRunService pluginRunService = this.service;
        if (pluginRunService != null) {
            return pluginRunService.getSpeed();
        }
        return null;
    }

    @Nullable
    public final StateFlow<Long> getTime() {
        PluginRunService pluginRunService = this.service;
        if (pluginRunService != null) {
            return pluginRunService.getTime();
        }
        return null;
    }

    @Nullable
    public final Unit setAnalysisHelper(@Nullable LocationAnalysisHelper helper) {
        PluginRunService pluginRunService = this.service;
        if (pluginRunService == null) {
            return null;
        }
        pluginRunService.setAnalysisHelper(helper);
        return Unit.INSTANCE;
    }

    @Nullable
    public final Unit setEndLeLapsData() {
        PluginRunService pluginRunService = this.service;
        if (pluginRunService == null) {
            return null;
        }
        pluginRunService.setEndLeLapsData();
        return Unit.INSTANCE;
    }

    @Nullable
    public final Unit setFinish() {
        PluginRunService pluginRunService = this.service;
        if (pluginRunService == null) {
            return null;
        }
        pluginRunService.setFinish();
        return Unit.INSTANCE;
    }

    @Nullable
    public final Unit setGeoFenceHelper(@Nullable LocationGeoFenceHelper helper) {
        PluginRunService pluginRunService = this.service;
        if (pluginRunService == null) {
            return null;
        }
        pluginRunService.setGeoFenceHelper(helper);
        return Unit.INSTANCE;
    }

    @Nullable
    public final Unit setPause(boolean isPause) {
        PluginRunService pluginRunService = this.service;
        if (pluginRunService == null) {
            return null;
        }
        pluginRunService.setPause(isPause);
        return Unit.INSTANCE;
    }

    @Nullable
    public final Unit setRecovery() {
        PluginRunService pluginRunService = this.service;
        if (pluginRunService == null) {
            return null;
        }
        pluginRunService.setRecovery();
        return Unit.INSTANCE;
    }

    @Nullable
    public final Unit setTipDismiss() {
        PluginRunService pluginRunService = this.service;
        if (pluginRunService == null) {
            return null;
        }
        pluginRunService.setTipDismiss();
        return Unit.INSTANCE;
    }

    @Nullable
    public final Unit setValid() {
        PluginRunService pluginRunService = this.service;
        if (pluginRunService == null) {
            return null;
        }
        pluginRunService.setValid();
        return Unit.INSTANCE;
    }

    public final void unbind() {
        if (this.bound) {
            this.context.unbindService(this.connection);
            this.bound = false;
            this.service = null;
            this._serviceReady.setValue(Boolean.FALSE);
        }
    }

    public final void updateNotification(@NotNull String duration, @NotNull String distance, @NotNull String pace) {
        Intrinsics.checkNotNullParameter(duration, "duration");
        Intrinsics.checkNotNullParameter(distance, "distance");
        Intrinsics.checkNotNullParameter(pace, "pace");
        PluginRunService pluginRunService = this.service;
        if (pluginRunService != null) {
            pluginRunService.updateRunningNotification(duration, distance, pace);
        }
    }

    public static /* synthetic */ void bind$default(PluginServiceHelper pluginServiceHelper, int i, String str, boolean z, String str2, String str3, int i2, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            z = false;
        }
        boolean z2 = z;
        String str4 = (i3 & 8) != 0 ? null : str2;
        String str5 = (i3 & 16) != 0 ? null : str3;
        if ((i3 & 32) != 0) {
            i2 = -1;
        }
        pluginServiceHelper.bind(i, str, z2, str4, str5, i2);
    }

    public final void bind(int serviceType, @NotNull String startPoint, boolean isRestart, @Nullable String fivePoints, @Nullable String runes, int policy) {
        Intrinsics.checkNotNullParameter(startPoint, "startPoint");
        Intent intent = new Intent(this.context, (Class<?>) PluginRunService.class);
        intent.putExtra("extra_service_type", serviceType);
        intent.putExtra(Constant.EXTRA_START_POINT, startPoint);
        intent.putExtra("extra_service_restart", isRestart);
        if (fivePoints != null) {
            intent.putExtra(CreditRunPIml.EXTRA_FIVE_POINTS, fivePoints);
        }
        if (runes != null) {
            intent.putExtra(CreditRunPIml.EXTRA_START_FLAG, runes);
        }
        if (policy >= 0) {
            intent.putExtra(PluginRunService.EXTRA_POLICY, policy);
        }
        this.context.startForegroundService(intent);
        this.context.bindService(intent, this.connection, 1);
        this.bound = true;
    }
}
