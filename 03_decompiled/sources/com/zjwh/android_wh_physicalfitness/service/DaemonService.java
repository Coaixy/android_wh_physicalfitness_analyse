package com.zjwh.android_wh_physicalfitness.service;

import android.app.Notification;
import android.app.PendingIntent;
import android.app.Service;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Intent;
import android.os.IBinder;
import com.zjwh.android_wh_physicalfitness.application.MyApplication;
import com.zjwh.android_wh_physicalfitness.utils.SdkVersionUtil;
import com.zjwh.android_wh_physicalfitness.utils.log.Log;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class DaemonService extends Service {
    public static final String ACTION_DAEMON_SERVICE = "com.zjwh.android_wh_physicalfitness.service.DaemonService";
    private static final int ALARM_INTERVAL = 60000;
    protected static final int HASH_CODE = 2;
    private static final String TAG = "DaemonService";
    protected static PendingIntent sPendingIntent;

    public static class DaemonInnerService extends Service {
        @Override // android.app.Service
        public IBinder onBind(Intent intent) {
            throw new UnsupportedOperationException("onBind 未实现");
        }

        @Override // android.app.Service
        public int onStartCommand(Intent intent, int flags, int startId) {
            startForeground(2, new Notification());
            stopSelf();
            return super.onStartCommand(intent, flags, startId);
        }
    }

    public static void cancelJobAlarmSub() {
        ((JobScheduler) MyApplication.getMInstance().getSystemService("jobscheduler")).cancel(2);
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        throw new UnsupportedOperationException("onBind 未实现");
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) {
        Log.i(TAG, "VMDaemonService->onStartCommand");
        JobInfo.Builder builder = new JobInfo.Builder(2, new ComponentName(MyApplication.getMInstance(), (Class<?>) DaemonJobService.class));
        builder.setPeriodic(60000L);
        if (SdkVersionUtil.greaterOrEqualN()) {
            builder.setPeriodic(JobInfo.getMinPeriodMillis(), JobInfo.getMinFlexMillis());
        }
        builder.setPersisted(true);
        ((JobScheduler) getSystemService("jobscheduler")).schedule(builder.build());
        getPackageManager().setComponentEnabledSetting(new ComponentName(getPackageName(), RunLocationService.class.getName()), 1, 1);
        return 1;
    }
}
