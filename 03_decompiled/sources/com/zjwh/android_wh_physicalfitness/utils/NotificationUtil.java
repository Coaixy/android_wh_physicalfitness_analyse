package com.zjwh.android_wh_physicalfitness.utils;

import android.annotation.SuppressLint;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import android.widget.RemoteViews;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.openalliance.ad.download.app.d;
import com.zjwh.android_wh_physicalfitness.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000bJ6\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u000fJ<\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0007J.\u0010\u001a\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013J>\u0010\u001b\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u000fR\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/NotificationUtil;", "Landroid/content/ContextWrapper;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "mManager", "Landroid/app/NotificationManager;", "cancelAllNotification", "", "cancelNotification", "id", "", "createNotification", "Landroid/app/Notification;", "title", "", "content", "channelName", d.e, "Landroid/app/PendingIntent;", RemoteMessageConst.Notification.TICKER, "createRunningNotification", "notificationTitle", "durationStr", "distanceStr", "paceStr", "createSimpleOngoingNotification", "sendNotification", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class NotificationUtil extends ContextWrapper {

    @NotNull
    public static final String sID = "com.zjwh.android_wh_physicalfitness";

    @Nullable
    private NotificationManager mManager;

    public NotificationUtil(@Nullable Context context) {
        super(context);
        Object systemService = getSystemService("notification");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        this.mManager = (NotificationManager) systemService;
    }

    public final void cancelAllNotification() {
        NotificationManager notificationManager = this.mManager;
        if (notificationManager != null) {
            notificationManager.cancelAll();
        }
    }

    public final void cancelNotification(int id) {
        NotificationManager notificationManager = this.mManager;
        if (notificationManager != null) {
            notificationManager.cancel(id);
        }
    }

    @NotNull
    public final Notification createNotification(@Nullable String title, @Nullable String content, @Nullable String channelName, @Nullable PendingIntent pendingIntent, @NotNull String ticker) {
        Notification.Builder builder;
        Intrinsics.checkNotNullParameter(ticker, "ticker");
        if (SdkVersionUtil.greaterOrEqualO()) {
            NotificationChannel notificationChannel = new NotificationChannel("com.zjwh.android_wh_physicalfitness", channelName, 4);
            notificationChannel.enableLights(true);
            notificationChannel.enableVibration(true);
            notificationChannel.setLightColor(-16776961);
            notificationChannel.setShowBadge(true);
            NotificationManager notificationManager = this.mManager;
            if (notificationManager != null) {
                notificationManager.createNotificationChannel(notificationChannel);
            }
            builder = new Notification.Builder(getApplicationContext(), "com.zjwh.android_wh_physicalfitness");
        } else {
            builder = new Notification.Builder(getApplicationContext());
        }
        builder.setContentTitle(title).setContentText(content).setSmallIcon(R.mipmap.small).setLargeIcon(BitmapFactory.decodeResource(getResources(), R.mipmap.logo_round)).setAutoCancel(true);
        if (pendingIntent != null) {
            builder.setContentIntent(pendingIntent);
            builder.setVisibility(1);
            builder.setFullScreenIntent(pendingIntent, true);
        }
        if (!TextUtils.isEmpty(ticker)) {
            builder.setTicker(ticker);
        }
        Notification build = builder.build();
        Intrinsics.checkNotNullExpressionValue(build, "build(...)");
        return build;
    }

    @SuppressLint({"RemoteViewLayout"})
    @NotNull
    public final Notification createRunningNotification(@NotNull String notificationTitle, @NotNull String durationStr, @NotNull String distanceStr, @NotNull String paceStr, @Nullable String channelName, @Nullable PendingIntent pendingIntent) {
        Notification.Builder builder;
        Intrinsics.checkNotNullParameter(notificationTitle, "notificationTitle");
        Intrinsics.checkNotNullParameter(durationStr, "durationStr");
        Intrinsics.checkNotNullParameter(distanceStr, "distanceStr");
        Intrinsics.checkNotNullParameter(paceStr, "paceStr");
        RemoteViews remoteViews = new RemoteViews(getApplicationContext().getPackageName(), R.layout.notification_running);
        remoteViews.setTextViewText(R.id.notification_running_time_value, durationStr);
        remoteViews.setTextViewText(R.id.notification_running_distance_value, distanceStr);
        remoteViews.setTextViewText(R.id.notification_running_pace_value, paceStr);
        remoteViews.setTextViewText(R.id.notification_running_title, notificationTitle);
        if (!SdkVersionUtil.greaterOrEqualO() || channelName == null || channelName.length() == 0) {
            builder = new Notification.Builder(getApplicationContext());
        } else {
            NotificationChannel notificationChannel = new NotificationChannel("com.zjwh.android_wh_physicalfitness", channelName, 2);
            notificationChannel.setShowBadge(false);
            NotificationManager notificationManager = this.mManager;
            if (notificationManager != null) {
                notificationManager.createNotificationChannel(notificationChannel);
            }
            builder = new Notification.Builder(getApplicationContext(), "com.zjwh.android_wh_physicalfitness");
        }
        builder.setSmallIcon(R.mipmap.small).setCustomContentView(remoteViews).setOngoing(true).setShowWhen(false).setOnlyAlertOnce(true);
        if (pendingIntent != null) {
            builder.setContentIntent(pendingIntent);
            builder.setVisibility(1);
        }
        Notification build = builder.build();
        Intrinsics.checkNotNullExpressionValue(build, "build(...)");
        return build;
    }

    @NotNull
    public final Notification createSimpleOngoingNotification(@Nullable String title, @Nullable String content, @Nullable String channelName, @Nullable PendingIntent pendingIntent) {
        Notification.Builder builder;
        if (!SdkVersionUtil.greaterOrEqualO() || channelName == null || channelName.length() == 0) {
            builder = new Notification.Builder(getApplicationContext());
        } else {
            NotificationChannel notificationChannel = new NotificationChannel("com.zjwh.android_wh_physicalfitness", channelName, 2);
            notificationChannel.setShowBadge(false);
            NotificationManager notificationManager = this.mManager;
            if (notificationManager != null) {
                notificationManager.createNotificationChannel(notificationChannel);
            }
            builder = new Notification.Builder(getApplicationContext(), "com.zjwh.android_wh_physicalfitness");
        }
        builder.setContentTitle(title).setContentText(content).setSmallIcon(R.mipmap.small).setLargeIcon(BitmapFactory.decodeResource(getResources(), R.mipmap.logo_round)).setOngoing(true).setAutoCancel(false);
        if (pendingIntent != null) {
            builder.setContentIntent(pendingIntent);
            builder.setVisibility(1);
        }
        Notification build = builder.build();
        Intrinsics.checkNotNullExpressionValue(build, "build(...)");
        return build;
    }

    public final void sendNotification(int id, @Nullable String title, @Nullable String content, @Nullable String channelName, @Nullable PendingIntent pendingIntent, @NotNull String ticker) {
        Intrinsics.checkNotNullParameter(ticker, "ticker");
        NotificationManager notificationManager = this.mManager;
        if (notificationManager != null) {
            notificationManager.notify(id, createNotification(title, content, channelName, pendingIntent, ticker));
        }
    }
}
