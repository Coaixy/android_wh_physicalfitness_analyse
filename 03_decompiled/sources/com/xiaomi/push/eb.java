package com.xiaomi.push;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import androidx.core.app.NotificationCompat;
import com.xiaomi.push.ea;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
class eb implements ea.a {

    /* renamed from: a, reason: collision with other field name */
    protected Context f392a;

    /* renamed from: a, reason: collision with other field name */
    private PendingIntent f391a = null;

    /* renamed from: a, reason: collision with root package name */
    private volatile long f12166a = 0;

    public eb(Context context) {
        this.f392a = null;
        this.f392a = context;
    }

    @Override // com.xiaomi.push.ea.a
    public void a() {
        if (this.f391a != null) {
            try {
                ((AlarmManager) this.f392a.getSystemService(NotificationCompat.CATEGORY_ALARM)).cancel(this.f391a);
            } catch (Exception unused) {
            } catch (Throwable th) {
                this.f391a = null;
                com.xiaomi.channel.commonutils.logger.b.c("[Alarm] unregister timer");
                this.f12166a = 0L;
                throw th;
            }
            this.f391a = null;
            com.xiaomi.channel.commonutils.logger.b.c("[Alarm] unregister timer");
            this.f12166a = 0L;
        }
        this.f12166a = 0L;
    }

    private void a(AlarmManager alarmManager, long j, PendingIntent pendingIntent) {
        try {
            AlarmManager.class.getMethod("setExact", Integer.TYPE, Long.TYPE, PendingIntent.class).invoke(alarmManager, 2, Long.valueOf(j), pendingIntent);
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.d("[Alarm] invoke setExact method meet error. ".concat(String.valueOf(e)));
        }
    }

    public void a(Intent intent, long j) {
        AlarmManager alarmManager = (AlarmManager) this.f392a.getSystemService(NotificationCompat.CATEGORY_ALARM);
        int i = Build.VERSION.SDK_INT;
        Context context = this.f392a;
        this.f391a = i >= 31 ? PendingIntent.getBroadcast(context, 0, intent, 33554432) : PendingIntent.getBroadcast(context, 0, intent, 0);
        if (i < 31 || j.m708a(this.f392a)) {
            ax.a((Object) alarmManager, "setExactAndAllowWhileIdle", 2, Long.valueOf(j), this.f391a);
        } else {
            alarmManager.set(2, j, this.f391a);
        }
        com.xiaomi.channel.commonutils.logger.b.c("[Alarm] register timer ".concat(String.valueOf(j)));
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0036, code lost:
    
        if (r8.f12166a < r4) goto L18;
     */
    @Override // com.xiaomi.push.ea.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(boolean r9) {
        /*
            r8 = this;
            android.content.Context r0 = r8.f392a
            com.xiaomi.push.service.m r0 = com.xiaomi.push.service.m.a(r0)
            long r0 = r0.m807a()
            r2 = 0
            if (r9 != 0) goto L15
            long r4 = r8.f12166a
            int r4 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r4 != 0) goto L15
            return
        L15:
            if (r9 == 0) goto L1a
            r8.a()
        L1a:
            long r4 = android.os.SystemClock.elapsedRealtime()
            if (r9 != 0) goto L3c
            long r6 = r8.f12166a
            int r9 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r9 != 0) goto L27
            goto L3c
        L27:
            long r2 = r8.f12166a
            int r9 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r9 > 0) goto L40
            long r2 = r8.f12166a
            long r2 = r2 + r0
            r8.f12166a = r2
            long r2 = r8.f12166a
            int r9 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r9 >= 0) goto L40
        L38:
            long r4 = r4 + r0
            r8.f12166a = r4
            goto L40
        L3c:
            long r2 = r4 % r0
            long r0 = r0 - r2
            goto L38
        L40:
            android.content.Intent r9 = new android.content.Intent
            java.lang.String r0 = com.xiaomi.push.service.an.r
            r9.<init>(r0)
            android.content.Context r0 = r8.f392a
            java.lang.String r0 = r0.getPackageName()
            r9.setPackage(r0)
            long r0 = r8.f12166a
            r8.a(r9, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.eb.a(boolean):void");
    }

    @Override // com.xiaomi.push.ea.a
    /* renamed from: a */
    public boolean mo457a() {
        return this.f12166a != 0;
    }
}
