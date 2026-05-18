package com.zjwh.android_wh_physicalfitness.service;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.ComponentName;
import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import android.os.PowerManager;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.huawei.openalliance.ad.constant.br;
import com.zjwh.android_wh_physicalfitness.listener.ILocationManager;
import com.zjwh.android_wh_physicalfitness.listener.LocationCallback;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.utils.NotificationUtil;
import com.zjwh.android_wh_physicalfitness.utils.sport.LocationFactory;
import com.zjwh.map.gaode.GaoDeLocationHelper;
import com.zjwh.sw.map.entity.SWLatLng;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u0000 L2\u00020\u0001:\u0002LMB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0016\u001a\u00020\u0017H\u0002J\u001e\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u001cJ\u0006\u0010\u001d\u001a\u00020\u0017J(\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020 2\u0006\u0010#\u001a\u00020 H\u0002J\u0018\u0010$\u001a\u00020\u00102\u0006\u0010%\u001a\u00020 2\u0006\u0010&\u001a\u00020 H\u0002J\u0006\u0010'\u001a\u00020\u0017J\u0006\u0010(\u001a\u00020\u0017J\u0016\u0010)\u001a\u00020\u000e2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020+J\u0012\u0010-\u001a\u0004\u0018\u00010\n2\u0006\u0010.\u001a\u00020/H\u0016J\b\u00100\u001a\u00020\u0017H\u0016J\b\u00101\u001a\u00020\u0017H\u0016J\"\u00102\u001a\u00020\u00042\b\u0010.\u001a\u0004\u0018\u00010/2\u0006\u00103\u001a\u00020\u00042\u0006\u00104\u001a\u00020\u0004H\u0016J\u0010\u00105\u001a\u00020\u000e2\u0006\u0010.\u001a\u00020/H\u0016J&\u00106\u001a\u00020\u00172\u0006\u00107\u001a\u00020\u001c2\u0006\u00108\u001a\u00020\u001c2\u0006\u00109\u001a\u00020\u00042\u0006\u0010:\u001a\u00020\u0004J\u000e\u0010;\u001a\u00020\u00172\u0006\u0010<\u001a\u00020=J\b\u0010>\u001a\u00020\u0017H\u0002J\n\u0010?\u001a\u0004\u0018\u00010@H\u0002J\u0006\u0010A\u001a\u00020\u0017J\u000e\u0010B\u001a\u00020\u00172\u0006\u0010C\u001a\u00020\u000eJ\u0006\u0010D\u001a\u00020\u0017J\u000e\u0010E\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u000eJ\u0006\u0010F\u001a\u00020\u0017J\u0006\u0010G\u001a\u00020\u0017J\u0006\u0010H\u001a\u00020\u0017J\u0006\u0010I\u001a\u00020\u0017J\u0006\u0010J\u001a\u00020\u0017J&\u0010K\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020 2\u0006\u0010#\u001a\u00020 R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u00068F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\u00020\u00108BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\b\u0018\u00010\u0014R\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006N"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/service/RunLocationService;", "Landroid/app/Service;", "()V", "currentServiceType", "", "lastLatLng", "Lcom/zjwh/sw/map/entity/SWLatLng;", "getLastLatLng", "()Lcom/zjwh/sw/map/entity/SWLatLng;", "mLocBinder", "Landroid/os/IBinder;", "mLocationManager", "Lcom/zjwh/android_wh_physicalfitness/listener/ILocationManager;", "mServiceFirst", "", "notification", "Landroid/app/Notification;", "getNotification", "()Landroid/app/Notification;", "wakeLock", "Landroid/os/PowerManager$WakeLock;", "Landroid/os/PowerManager;", "acquireWakeLock", "", "aliveStart", "isPause", "isValid", "totalTime", "", "analysisDataSync", "buildRunningNotification", "notificationTitle", "", "durationStr", "distanceStr", "paceStr", "buildSimpleNotification", "title", "content", "disableBackgroundLocation", "enableBackgroundLocation", "isAroundEnd", "targetLat", "", "targetLng", "onBind", CommonCode.Resolution.HAS_RESOLUTION_FROM_APK, "Landroid/content/Intent;", "onCreate", "onDestroy", "onStartCommand", br.f.z, "startId", "onUnbind", "recordConsumptionSegment", "sessionTimestamp", "segmentStartSec", "deltaKcal", "totalKcal", "registerCallback", br.f.L, "Lcom/zjwh/android_wh_physicalfitness/listener/LocationCallback;", "releaseWakeLock", "runningNotificationPendingIntent", "Landroid/app/PendingIntent;", "setEndLeLapsData", "setFaceCheckPause", "isFaceCheckPause", "setFinish", "setPause", "setRecovery", "setTipDismiss", "setValid", "startLocation", "unRegisterCallback", "updateRunningNotification", "Companion", "LocBinder", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class RunLocationService extends Service {

    @NotNull
    public static final String ACTION_RUN_SERVICE = "com.zjwh.android_wh_physicalfitness.service.RunLocationService";

    @NotNull
    public static final String EXTRA_SERVICE_RESTART = "extra_service_restart";

    @NotNull
    public static final String EXTRA_SERVICE_TYPE = "extra_service_type";
    public static final int NOTI_ID = 123321;
    public static final int SERVICE_TYPE_DUE_RUN = 2;
    public static final int SERVICE_TYPE_END_RUN = 5;
    public static final int SERVICE_TYPE_FREE_RUN = 3;
    public static final int SERVICE_TYPE_INDOOR = 6;
    public static final int SERVICE_TYPE_NORMAL = 0;
    public static final int SERVICE_TYPE_RUN = 1;
    public static final int SERVICE_TYPE_SEQUENCE_RUN = 4;
    private int currentServiceType;

    @Nullable
    private ILocationManager mLocationManager;

    @Nullable
    private PowerManager.WakeLock wakeLock;

    @Nullable
    private IBinder mLocBinder = new LocBinder();
    private boolean mServiceFirst = true;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/service/RunLocationService$LocBinder;", "Landroid/os/Binder;", "(Lcom/zjwh/android_wh_physicalfitness/service/RunLocationService;)V", "service", "Lcom/zjwh/android_wh_physicalfitness/service/RunLocationService;", "getService", "()Lcom/zjwh/android_wh_physicalfitness/service/RunLocationService;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class LocBinder extends Binder {
        public LocBinder() {
        }

        @NotNull
        /* renamed from: getService, reason: from getter */
        public final RunLocationService getThis$0() {
            return RunLocationService.this;
        }
    }

    private final synchronized void acquireWakeLock() {
        if (this.wakeLock == null) {
            Object systemService = getApplicationContext().getSystemService("power");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.os.PowerManager");
            PowerManager.WakeLock newWakeLock = ((PowerManager) systemService).newWakeLock(536870913, ":RunLocationService");
            this.wakeLock = newWakeLock;
            if (newWakeLock != null) {
                Intrinsics.checkNotNull(newWakeLock);
                newWakeLock.acquire(3600000L);
            }
        }
    }

    private final Notification buildRunningNotification(String notificationTitle, String durationStr, String distanceStr, String paceStr) {
        return new NotificationUtil(getApplicationContext()).createRunningNotification(notificationTitle, durationStr, distanceStr, paceStr, GaoDeLocationHelper.NOTIFICATION_CHANNEL_NAME, runningNotificationPendingIntent());
    }

    private final Notification buildSimpleNotification(String title, String content) {
        return new NotificationUtil(getApplicationContext()).createSimpleOngoingNotification(title, content, GaoDeLocationHelper.NOTIFICATION_CHANNEL_NAME, runningNotificationPendingIntent());
    }

    private final Notification getNotification() {
        return this.currentServiceType == 6 ? buildSimpleNotification("室内锻炼", "00:00:00") : buildRunningNotification("校园跑", "00:00:00", "0.00", "0'00\"");
    }

    private final synchronized void releaseWakeLock() {
        PowerManager.WakeLock wakeLock = this.wakeLock;
        if (wakeLock != null) {
            Intrinsics.checkNotNull(wakeLock);
            if (wakeLock.isHeld()) {
                try {
                    PowerManager.WakeLock wakeLock2 = this.wakeLock;
                    Intrinsics.checkNotNull(wakeLock2);
                    wakeLock2.release();
                } catch (Exception e) {
                    e.printStackTrace();
                }
                this.wakeLock = null;
            }
        }
    }

    private final PendingIntent runningNotificationPendingIntent() {
        return null;
    }

    public final void aliveStart(boolean isPause, boolean isValid, long totalTime) {
        ILocationManager iLocationManager = this.mLocationManager;
        if (iLocationManager != null) {
            Intrinsics.checkNotNull(iLocationManager);
            iLocationManager.aliveStart(isPause, isValid, totalTime);
        }
    }

    public final void analysisDataSync() {
        ILocationManager iLocationManager = this.mLocationManager;
        if (iLocationManager != null) {
            Intrinsics.checkNotNull(iLocationManager);
            iLocationManager.analysisDataSync();
        }
    }

    public final void disableBackgroundLocation() {
        ILocationManager iLocationManager = this.mLocationManager;
        if (iLocationManager != null) {
            Intrinsics.checkNotNull(iLocationManager);
            iLocationManager.disableBackgroundLocation();
        }
    }

    public final void enableBackgroundLocation() {
        ILocationManager iLocationManager = this.mLocationManager;
        if (iLocationManager != null) {
            Intrinsics.checkNotNull(iLocationManager);
            iLocationManager.enableBackgroundLocation();
        }
    }

    @Nullable
    public final SWLatLng getLastLatLng() {
        ILocationManager iLocationManager = this.mLocationManager;
        if (iLocationManager == null) {
            return null;
        }
        Intrinsics.checkNotNull(iLocationManager);
        return iLocationManager.getLastLatLng();
    }

    public final boolean isAroundEnd(double targetLat, double targetLng) {
        ILocationManager iLocationManager = this.mLocationManager;
        if (iLocationManager == null) {
            return false;
        }
        Intrinsics.checkNotNull(iLocationManager);
        return iLocationManager.isAroundEnd(targetLat, targetLng);
    }

    @Override // android.app.Service
    @Nullable
    public IBinder onBind(@NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        int intExtra = intent.getIntExtra("extra_service_type", 0);
        if (intExtra >= 0) {
            this.currentServiceType = intExtra;
        }
        AppExtendKt.log("跑步类型" + intExtra);
        ILocationManager createLocationManager = LocationFactory.createLocationManager(this, intExtra);
        this.mLocationManager = createLocationManager;
        if (createLocationManager != null) {
            createLocationManager.initLocationControl(intent);
        }
        return this.mLocBinder;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        acquireWakeLock();
    }

    @Override // android.app.Service
    public void onDestroy() {
        ILocationManager iLocationManager = this.mLocationManager;
        if (iLocationManager != null) {
            Intrinsics.checkNotNull(iLocationManager);
            iLocationManager.onDestroy();
            this.mLocationManager = null;
        }
        Object systemService = getSystemService("notification");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        ((NotificationManager) systemService).cancel(GaoDeLocationHelper.NOTIFICATION_SERVICE);
        this.mLocBinder = null;
        releaseWakeLock();
        super.onDestroy();
    }

    @Override // android.app.Service
    public int onStartCommand(@Nullable Intent intent, int flags, int startId) {
        int intExtra;
        if (intent != null && (intExtra = intent.getIntExtra("extra_service_type", -1)) >= 0) {
            this.currentServiceType = intExtra;
        }
        if (this.mServiceFirst) {
            this.mServiceFirst = false;
            startForeground(GaoDeLocationHelper.NOTIFICATION_SERVICE, getNotification());
            getPackageManager().setComponentEnabledSetting(new ComponentName(getPackageName(), DaemonService.class.getName()), 1, 1);
        }
        return 1;
    }

    @Override // android.app.Service
    public boolean onUnbind(@NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        releaseWakeLock();
        stopSelf();
        return super.onUnbind(intent);
    }

    public final void recordConsumptionSegment(long sessionTimestamp, long segmentStartSec, int deltaKcal, int totalKcal) {
        ILocationManager iLocationManager = this.mLocationManager;
        if (iLocationManager != null) {
            iLocationManager.recordConsumptionSegment(sessionTimestamp, segmentStartSec, deltaKcal, totalKcal);
        }
    }

    public final void registerCallback(@NotNull LocationCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        ILocationManager iLocationManager = this.mLocationManager;
        if (iLocationManager != null) {
            Intrinsics.checkNotNull(iLocationManager);
            iLocationManager.registerCallback(callback);
        }
    }

    public final void setEndLeLapsData() {
        ILocationManager iLocationManager = this.mLocationManager;
        if (iLocationManager != null) {
            Intrinsics.checkNotNull(iLocationManager);
            iLocationManager.setEndLeLapsData();
        }
    }

    public final void setFaceCheckPause(boolean isFaceCheckPause) {
        ILocationManager iLocationManager = this.mLocationManager;
        if (iLocationManager != null) {
            Intrinsics.checkNotNull(iLocationManager);
            iLocationManager.setFaceCheckPause(isFaceCheckPause);
        }
    }

    public final void setFinish() {
        ILocationManager iLocationManager = this.mLocationManager;
        if (iLocationManager != null) {
            Intrinsics.checkNotNull(iLocationManager);
            iLocationManager.setFinish();
        }
    }

    public final void setPause(boolean isPause) {
        ILocationManager iLocationManager = this.mLocationManager;
        if (iLocationManager != null) {
            Intrinsics.checkNotNull(iLocationManager);
            iLocationManager.setPause(isPause);
        }
    }

    public final void setRecovery() {
        ILocationManager iLocationManager = this.mLocationManager;
        if (iLocationManager != null) {
            Intrinsics.checkNotNull(iLocationManager);
            iLocationManager.setRecovery();
        }
    }

    public final void setTipDismiss() {
        ILocationManager iLocationManager = this.mLocationManager;
        if (iLocationManager != null) {
            Intrinsics.checkNotNull(iLocationManager);
            iLocationManager.setTipDismiss();
        }
    }

    public final void setValid() {
        ILocationManager iLocationManager = this.mLocationManager;
        if (iLocationManager != null) {
            Intrinsics.checkNotNull(iLocationManager);
            iLocationManager.setValid();
        }
    }

    public final void startLocation() {
        ILocationManager iLocationManager = this.mLocationManager;
        if (iLocationManager != null) {
            Intrinsics.checkNotNull(iLocationManager);
            iLocationManager.startLocation();
        }
    }

    public final void unRegisterCallback() {
        ILocationManager iLocationManager = this.mLocationManager;
        if (iLocationManager != null) {
            Intrinsics.checkNotNull(iLocationManager);
            iLocationManager.unRegisterCallback();
        }
    }

    public final void updateRunningNotification(@NotNull String notificationTitle, @NotNull String durationStr, @NotNull String distanceStr, @NotNull String paceStr) {
        Intrinsics.checkNotNullParameter(notificationTitle, "notificationTitle");
        Intrinsics.checkNotNullParameter(durationStr, "durationStr");
        Intrinsics.checkNotNullParameter(distanceStr, "distanceStr");
        Intrinsics.checkNotNullParameter(paceStr, "paceStr");
        Notification buildSimpleNotification = this.currentServiceType == 6 ? buildSimpleNotification("室内锻炼", durationStr) : buildRunningNotification(notificationTitle, durationStr, distanceStr, paceStr);
        Object systemService = getSystemService("notification");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        ((NotificationManager) systemService).notify(GaoDeLocationHelper.NOTIFICATION_SERVICE, buildSimpleNotification);
    }
}
