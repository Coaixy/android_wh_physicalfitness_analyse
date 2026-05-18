package com.yfanads.android.net;

import com.yfanads.android.net.d;
import com.yfanads.android.utils.YFLog;
import java.util.concurrent.ScheduledFuture;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class c implements d.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f12539a;
    public final /* synthetic */ d b;

    public c(d dVar, String str) {
        this.b = dVar;
        this.f12539a = str;
    }

    @Override // com.yfanads.android.net.d.a
    public final void a() {
        d dVar = this.b;
        dVar.c = 3;
        dVar.d.set(0);
        ScheduledFuture<?> scheduledFuture = dVar.g;
        if (scheduledFuture != null && !scheduledFuture.isCancelled()) {
            dVar.g.cancel(false);
            YFLog.high("Domain cancelTrackerRetrySchedule");
        }
        ScheduledFuture<?> scheduledFuture2 = dVar.i;
        if (scheduledFuture2 == null || scheduledFuture2.isCancelled()) {
            return;
        }
        dVar.i.cancel(false);
        YFLog.high("Domain cancelTrackerQuerySchedule");
    }

    @Override // com.yfanads.android.net.d.a
    public final void b() {
        d dVar = this.b;
        ScheduledFuture<?> scheduledFuture = dVar.g;
        if (scheduledFuture != null && !scheduledFuture.isCancelled()) {
            dVar.g.cancel(false);
            YFLog.high("Domain cancelTrackerRetrySchedule");
        }
        this.b.b(a.TRACKER, this.f12539a);
    }
}
