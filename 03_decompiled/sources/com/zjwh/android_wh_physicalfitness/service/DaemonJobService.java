package com.zjwh.android_wh_physicalfitness.service;

import android.annotation.TargetApi;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.content.Intent;
import com.zjwh.android_wh_physicalfitness.utils.Utils;

@TargetApi(21)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class DaemonJobService extends JobService {
    private static final String TAG = "DaemonJobService";

    @Override // android.app.job.JobService
    public boolean onStartJob(JobParameters params) {
        if (Utils.isServiceRunning(RunLocationService.ACTION_RUN_SERVICE)) {
            return false;
        }
        sendBroadcast(new Intent(RunLocationService.ACTION_RUN_SERVICE));
        return false;
    }

    @Override // android.app.job.JobService
    public boolean onStopJob(JobParameters params) {
        return false;
    }
}
