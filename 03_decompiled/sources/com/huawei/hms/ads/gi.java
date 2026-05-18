package com.huawei.hms.ads;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.pm.ApplicationInfo;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public abstract class gi {
    private static final String I = "BaseNotification";
    private static final String Z = "hwpps";
    protected Context Code;
    NotificationManager V;

    public gi(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.Code = applicationContext;
        this.V = (NotificationManager) applicationContext.getSystemService("notification");
    }

    private String F() {
        return "hwpps";
    }

    private Notification.Builder V() {
        Notification.Builder builder = new Notification.Builder(this.Code);
        builder.setContentTitle(Z());
        builder.setContentText(C());
        builder.setWhen(System.currentTimeMillis());
        builder.setShowWhen(true);
        builder.setContentIntent(S());
        builder.setAutoCancel(true);
        ApplicationInfo applicationInfo = this.Code.getApplicationInfo();
        if (applicationInfo != null) {
            builder.setSmallIcon(applicationInfo.icon);
        }
        return builder;
    }

    public String B() {
        return I;
    }

    public abstract String C();

    public abstract int Code();

    public abstract void Code(Notification.Builder builder);

    public void I() {
        Notification.Builder V = V();
        Code(V);
        NotificationChannel notificationChannel = new NotificationChannel(F(), B(), 3);
        notificationChannel.setShowBadge(false);
        notificationChannel.enableLights(false);
        V.setChannelId(F());
        this.V.createNotificationChannel(notificationChannel);
        this.V.notify(Code(), V.build());
    }

    public abstract PendingIntent S();

    public abstract String Z();
}
