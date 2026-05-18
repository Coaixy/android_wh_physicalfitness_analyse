package com.zjwh.android_wh_physicalfitness.service;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import android.os.PowerManager;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.huawei.openalliance.ad.constant.br;
import com.zjwh.android_wh_physicalfitness.entity.database.MyLocation;
import com.zjwh.android_wh_physicalfitness.listener.ILocationManager;
import com.zjwh.android_wh_physicalfitness.utils.MyRunningGoalStore;
import com.zjwh.android_wh_physicalfitness.utils.NotificationUtil;
import com.zjwh.android_wh_physicalfitness.utils.sport.LocationAnalysisHelper;
import com.zjwh.android_wh_physicalfitness.utils.sport.LocationGeoFenceHelper;
import com.zjwh.android_wh_physicalfitness.utils.sport.LocationManagerRegistry;
import com.zjwh.map.gaode.GaoDeLocationHelper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 P2\u00020\u0001:\u0002PQB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010(\u001a\u00020)H\u0002J\u001e\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020\u00072\u0006\u0010,\u001a\u00020\u00072\u0006\u0010-\u001a\u00020#J\u0006\u0010.\u001a\u00020)J \u0010/\u001a\u0002002\u0006\u00101\u001a\u0002022\u0006\u0010\n\u001a\u0002022\u0006\u00103\u001a\u000202H\u0002J\b\u00104\u001a\u00020)H\u0002J\u0006\u00105\u001a\u00020)J\u0006\u00106\u001a\u00020)J\u0010\u00107\u001a\u0002082\u0006\u00109\u001a\u00020:H\u0016J\b\u0010;\u001a\u00020)H\u0016J\b\u0010<\u001a\u00020)H\u0016J\"\u0010=\u001a\u00020\u001d2\b\u00109\u001a\u0004\u0018\u00010:2\u0006\u0010>\u001a\u00020\u001d2\u0006\u0010?\u001a\u00020\u001dH\u0016J\u0010\u0010@\u001a\u00020\u00072\u0006\u00109\u001a\u00020:H\u0016J\b\u0010A\u001a\u00020)H\u0002J\u0010\u0010B\u001a\u00020)2\b\u0010C\u001a\u0004\u0018\u00010DJ\u0006\u0010E\u001a\u00020)J\u000e\u0010F\u001a\u00020)2\u0006\u0010G\u001a\u00020\u0007J\u0006\u0010H\u001a\u00020)J\u0010\u0010I\u001a\u00020)2\b\u0010C\u001a\u0004\u0018\u00010JJ\u000e\u0010K\u001a\u00020)2\u0006\u0010+\u001a\u00020\u0007J\u0006\u0010L\u001a\u00020)J\u0006\u0010M\u001a\u00020)J\u0006\u0010N\u001a\u00020)J\u001e\u0010O\u001a\u00020)2\u0006\u00101\u001a\u0002022\u0006\u0010\n\u001a\u0002022\u0006\u00103\u001a\u000202R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068F¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u00068F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\tR\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00068F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\tR\u0017\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\u000b8F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u000eR\u0017\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0\u000b8F¢\u0006\u0006\u001a\u0004\b!\u0010\u000eR\u0017\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0\u000b8F¢\u0006\u0006\u001a\u0004\b$\u0010\u000eR\u0014\u0010%\u001a\b\u0018\u00010&R\u00020'X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006R"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/service/PluginRunService;", "Landroid/app/Service;", "()V", "bridge", "Lcom/zjwh/android_wh_physicalfitness/service/RunLocationBridge;", "changeInAreaEvents", "Lkotlinx/coroutines/flow/Flow;", "", "getChangeInAreaEvents", "()Lkotlinx/coroutines/flow/Flow;", "distance", "Lkotlinx/coroutines/flow/StateFlow;", "", "getDistance", "()Lkotlinx/coroutines/flow/StateFlow;", "locationManager", "Lcom/zjwh/android_wh_physicalfitness/listener/ILocationManager;", "locationUpdates", "Lkotlinx/coroutines/flow/SharedFlow;", "Lcom/zjwh/android_wh_physicalfitness/entity/database/MyLocation;", "getLocationUpdates", "()Lkotlinx/coroutines/flow/SharedFlow;", "passFivePointEvents", "Lcom/zjwh/android_wh_physicalfitness/service/PassFivePointEvent;", "getPassFivePointEvents", "serviceEvents", "Lcom/zjwh/android_wh_physicalfitness/service/ServiceEvent;", "getServiceEvents", "signal", "", "getSignal", "speed", "Lcom/zjwh/android_wh_physicalfitness/service/SpeedData;", "getSpeed", CrashHianalyticsData.TIME, "", "getTime", "wakeLock", "Landroid/os/PowerManager$WakeLock;", "Landroid/os/PowerManager;", "acquireWakeLock", "", "aliveStart", "isPause", "isValid", "totalTime", "analysisDataSync", "buildNotification", "Landroid/app/Notification;", "duration", "", MyRunningGoalStore.TYPE_PACE, "cancelNotification", "disableBackgroundLocation", "enableBackgroundLocation", "onBind", "Landroid/os/IBinder;", CommonCode.Resolution.HAS_RESOLUTION_FROM_APK, "Landroid/content/Intent;", "onCreate", "onDestroy", "onStartCommand", br.f.z, "startId", "onUnbind", "releaseWakeLock", "setAnalysisHelper", "helper", "Lcom/zjwh/android_wh_physicalfitness/utils/sport/LocationAnalysisHelper;", "setEndLeLapsData", "setFaceCheckPause", "isFaceCheckPause", "setFinish", "setGeoFenceHelper", "Lcom/zjwh/android_wh_physicalfitness/utils/sport/LocationGeoFenceHelper;", "setPause", "setRecovery", "setTipDismiss", "setValid", "updateRunningNotification", "Companion", "PluginBinder", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class PluginRunService extends Service {

    @NotNull
    public static final String EXTRA_POLICY = "extra_policy";

    @NotNull
    public static final String EXTRA_SERVICE_RESTART = "extra_service_restart";

    @NotNull
    public static final String EXTRA_SERVICE_TYPE = "extra_service_type";
    public static final int NOTIFICATION_ID = 123322;
    public static final int SERVICE_TYPE_END = 10;
    public static final int SERVICE_TYPE_OUTDOOR = 7;
    public static final int SERVICE_TYPE_RANDOM = 8;
    public static final int SERVICE_TYPE_SEQUENCE = 9;

    @NotNull
    private final RunLocationBridge bridge = new RunLocationBridge();

    @Nullable
    private ILocationManager locationManager;

    @Nullable
    private PowerManager.WakeLock wakeLock;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/service/PluginRunService$PluginBinder;", "Landroid/os/Binder;", "(Lcom/zjwh/android_wh_physicalfitness/service/PluginRunService;)V", "getService", "Lcom/zjwh/android_wh_physicalfitness/service/PluginRunService;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class PluginBinder extends Binder {
        public PluginBinder() {
        }

        @NotNull
        /* renamed from: getService, reason: from getter */
        public final PluginRunService getThis$0() {
            return PluginRunService.this;
        }
    }

    private final synchronized void acquireWakeLock() {
        if (this.wakeLock == null) {
            Object systemService = getApplicationContext().getSystemService("power");
            PowerManager powerManager = systemService instanceof PowerManager ? (PowerManager) systemService : null;
            if (powerManager == null) {
                return;
            }
            PowerManager.WakeLock newWakeLock = powerManager.newWakeLock(536870913, ":PluginRunService");
            this.wakeLock = newWakeLock;
            if (newWakeLock != null) {
                newWakeLock.acquire(3600000L);
            }
        }
    }

    private final Notification buildNotification(String duration, String distance, String pace) {
        return new NotificationUtil(getApplicationContext()).createRunningNotification("户外跑", duration, distance, pace, GaoDeLocationHelper.NOTIFICATION_CHANNEL_NAME, null);
    }

    private final void cancelNotification() {
        Object systemService = getSystemService("notification");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        ((NotificationManager) systemService).cancel(NOTIFICATION_ID);
    }

    private final synchronized void releaseWakeLock() {
        PowerManager.WakeLock wakeLock = this.wakeLock;
        if (wakeLock != null && wakeLock.isHeld()) {
            try {
                PowerManager.WakeLock wakeLock2 = this.wakeLock;
                if (wakeLock2 != null) {
                    wakeLock2.release();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            this.wakeLock = null;
        }
    }

    public final void aliveStart(boolean isPause, boolean isValid, long totalTime) {
        ILocationManager iLocationManager = this.locationManager;
        if (iLocationManager != null) {
            iLocationManager.aliveStart(isPause, isValid, totalTime);
        }
    }

    public final void analysisDataSync() {
        ILocationManager iLocationManager = this.locationManager;
        if (iLocationManager != null) {
            iLocationManager.analysisDataSync();
        }
    }

    public final void disableBackgroundLocation() {
        ILocationManager iLocationManager = this.locationManager;
        if (iLocationManager != null) {
            iLocationManager.disableBackgroundLocation();
        }
    }

    public final void enableBackgroundLocation() {
        ILocationManager iLocationManager = this.locationManager;
        if (iLocationManager != null) {
            iLocationManager.enableBackgroundLocation();
        }
    }

    @NotNull
    public final Flow<Boolean> getChangeInAreaEvents() {
        return this.bridge.getChangeInAreaEvents();
    }

    @NotNull
    public final StateFlow<Double> getDistance() {
        return this.bridge.getDistance();
    }

    @NotNull
    public final SharedFlow<MyLocation> getLocationUpdates() {
        return this.bridge.getLocationUpdates();
    }

    @NotNull
    public final Flow<PassFivePointEvent> getPassFivePointEvents() {
        return this.bridge.getPassFivePointEvents();
    }

    @NotNull
    public final Flow<ServiceEvent> getServiceEvents() {
        return this.bridge.getServiceEvents();
    }

    @NotNull
    public final StateFlow<Integer> getSignal() {
        return this.bridge.getSignal();
    }

    @NotNull
    public final StateFlow<SpeedData> getSpeed() {
        return this.bridge.getSpeed();
    }

    @NotNull
    public final StateFlow<Long> getTime() {
        return this.bridge.getTime();
    }

    @Override // android.app.Service
    @NotNull
    public IBinder onBind(@NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        ILocationManager create = LocationManagerRegistry.INSTANCE.create(this, intent.getIntExtra("extra_service_type", 7), intent);
        this.locationManager = create;
        if (create != null) {
            create.registerCallback(this.bridge);
        }
        ILocationManager iLocationManager = this.locationManager;
        if (iLocationManager != null) {
            iLocationManager.initLocationControl(intent);
        }
        ILocationManager iLocationManager2 = this.locationManager;
        if (iLocationManager2 != null) {
            iLocationManager2.startLocation();
        }
        return new PluginBinder();
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        acquireWakeLock();
    }

    @Override // android.app.Service
    public void onDestroy() {
        ILocationManager iLocationManager = this.locationManager;
        if (iLocationManager != null) {
            iLocationManager.onDestroy();
        }
        this.locationManager = null;
        cancelNotification();
        releaseWakeLock();
        super.onDestroy();
    }

    @Override // android.app.Service
    public int onStartCommand(@Nullable Intent intent, int flags, int startId) {
        startForeground(NOTIFICATION_ID, buildNotification("00:00", "0.00", "0'00\""));
        return 1;
    }

    @Override // android.app.Service
    public boolean onUnbind(@NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        releaseWakeLock();
        stopSelf();
        return super.onUnbind(intent);
    }

    public final void setAnalysisHelper(@Nullable LocationAnalysisHelper helper) {
        ILocationManager iLocationManager = this.locationManager;
        if (iLocationManager != null) {
            iLocationManager.setAnalysisHelper(helper);
        }
    }

    public final void setEndLeLapsData() {
        ILocationManager iLocationManager = this.locationManager;
        Intrinsics.checkNotNull(iLocationManager);
        iLocationManager.setEndLeLapsData();
    }

    public final void setFaceCheckPause(boolean isFaceCheckPause) {
        ILocationManager iLocationManager = this.locationManager;
        if (iLocationManager != null) {
            iLocationManager.setFaceCheckPause(isFaceCheckPause);
        }
    }

    public final void setFinish() {
        ILocationManager iLocationManager = this.locationManager;
        if (iLocationManager != null) {
            iLocationManager.setFinish();
        }
    }

    public final void setGeoFenceHelper(@Nullable LocationGeoFenceHelper helper) {
        ILocationManager iLocationManager = this.locationManager;
        if (iLocationManager != null) {
            iLocationManager.setGeoFenceHelper(helper);
        }
    }

    public final void setPause(boolean isPause) {
        ILocationManager iLocationManager = this.locationManager;
        if (iLocationManager != null) {
            iLocationManager.setPause(isPause);
        }
    }

    public final void setRecovery() {
        ILocationManager iLocationManager = this.locationManager;
        if (iLocationManager != null) {
            iLocationManager.setRecovery();
        }
    }

    public final void setTipDismiss() {
        ILocationManager iLocationManager = this.locationManager;
        if (iLocationManager != null) {
            iLocationManager.setTipDismiss();
        }
    }

    public final void setValid() {
        ILocationManager iLocationManager = this.locationManager;
        if (iLocationManager != null) {
            iLocationManager.setValid();
        }
    }

    public final void updateRunningNotification(@NotNull String duration, @NotNull String distance, @NotNull String pace) {
        Intrinsics.checkNotNullParameter(duration, "duration");
        Intrinsics.checkNotNullParameter(distance, "distance");
        Intrinsics.checkNotNullParameter(pace, "pace");
        Notification buildNotification = buildNotification(duration, distance, pace);
        Object systemService = getSystemService("notification");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        ((NotificationManager) systemService).notify(NOTIFICATION_ID, buildNotification);
    }
}
