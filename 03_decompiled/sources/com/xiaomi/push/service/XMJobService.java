package com.xiaomi.push.service;

import android.annotation.TargetApi;
import android.app.Service;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.content.Context;
import android.content.Intent;
import android.os.Binder;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import com.xiaomi.push.ea;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class XMJobService extends Service {

    /* renamed from: a, reason: collision with root package name */
    static Service f12301a;

    /* renamed from: a, reason: collision with other field name */
    private IBinder f902a = null;

    @TargetApi(21)
    public static class a extends JobService {

        /* renamed from: a, reason: collision with root package name */
        Binder f12302a;

        /* renamed from: a, reason: collision with other field name */
        private Handler f903a;

        /* renamed from: com.xiaomi.push.service.XMJobService$a$a, reason: collision with other inner class name */
        public static class HandlerC1174a extends Handler {

            /* renamed from: a, reason: collision with root package name */
            JobService f12303a;

            public HandlerC1174a(JobService jobService) {
                super(jobService.getMainLooper());
                this.f12303a = jobService;
            }

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                if (message.what != 1) {
                    return;
                }
                JobParameters jobParameters = (JobParameters) message.obj;
                com.xiaomi.channel.commonutils.logger.b.m131a("Job finished " + jobParameters.getJobId());
                this.f12303a.jobFinished(jobParameters, false);
                if (jobParameters.getJobId() == 1) {
                    ea.a(false);
                }
            }
        }

        public a(Service service) {
            this.f12302a = null;
            this.f12302a = (Binder) com.xiaomi.push.ax.a((Object) this, "onBind", new Intent());
            com.xiaomi.push.ax.a((Object) this, "attachBaseContext", service);
        }

        @Override // android.app.job.JobService
        public boolean onStartJob(JobParameters jobParameters) {
            com.xiaomi.channel.commonutils.logger.b.m131a("Job started " + jobParameters.getJobId());
            Intent intent = new Intent(this, (Class<?>) XMPushService.class);
            intent.setAction("com.xiaomi.push.timer");
            intent.setPackage(getPackageName());
            startService(intent);
            if (this.f903a == null) {
                this.f903a = new HandlerC1174a(this);
            }
            Handler handler = this.f903a;
            handler.sendMessage(Message.obtain(handler, 1, jobParameters));
            return true;
        }

        @Override // android.app.job.JobService
        public boolean onStopJob(JobParameters jobParameters) {
            com.xiaomi.channel.commonutils.logger.b.m131a("Job stop " + jobParameters.getJobId());
            return false;
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        IBinder iBinder = this.f902a;
        return iBinder != null ? iBinder : new Binder();
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        this.f902a = new a(this).f12302a;
        f12301a = this;
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        f12301a = null;
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        int onStartCommand = super.onStartCommand(intent, i, i2);
        if (com.xiaomi.push.j.m708a((Context) this)) {
            return onStartCommand;
        }
        return 2;
    }
}
