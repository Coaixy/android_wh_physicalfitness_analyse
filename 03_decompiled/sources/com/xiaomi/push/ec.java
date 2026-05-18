package com.xiaomi.push;

import android.annotation.TargetApi;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.os.SystemClock;
import com.xiaomi.push.ea;
import com.xiaomi.push.service.XMJobService;

@TargetApi(21)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class ec implements ea.a {

    /* renamed from: a, reason: collision with root package name */
    JobScheduler f12167a;

    /* renamed from: a, reason: collision with other field name */
    Context f393a;

    /* renamed from: a, reason: collision with other field name */
    private boolean f394a = false;

    public ec(Context context) {
        this.f393a = context;
        this.f12167a = (JobScheduler) context.getSystemService("jobscheduler");
    }

    @Override // com.xiaomi.push.ea.a
    public void a() {
        this.f394a = false;
        this.f12167a.cancel(1);
    }

    public void a(long j) {
        JobInfo.Builder builder = new JobInfo.Builder(1, new ComponentName(this.f393a.getPackageName(), XMJobService.class.getName()));
        builder.setMinimumLatency(j);
        builder.setOverrideDeadline(j);
        builder.setRequiredNetworkType(1);
        com.xiaomi.channel.commonutils.logger.b.c("schedule Job = " + builder.build().getId() + " in " + j);
        this.f12167a.schedule(builder.build());
    }

    @Override // com.xiaomi.push.ea.a
    public void a(boolean z) {
        if (z || this.f394a) {
            long b = fh.b();
            if (z) {
                a();
                b -= SystemClock.elapsedRealtime() % b;
            }
            this.f394a = true;
            a(b);
        }
    }

    @Override // com.xiaomi.push.ea.a
    /* renamed from: a */
    public boolean mo457a() {
        return this.f394a;
    }
}
