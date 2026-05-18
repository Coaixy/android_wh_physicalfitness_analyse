package com.zjwh.android_wh_physicalfitness.push;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.zjwh.android_wh_physicalfitness.application.MyApplication;
import com.zjwh.android_wh_physicalfitness.entity.umengpush.JPushBean;
import com.zjwh.android_wh_physicalfitness.entity.umengpush.UmengPushBean;
import com.zjwh.android_wh_physicalfitness.mvi.splash.SplashActivity;
import com.zjwh.android_wh_physicalfitness.othe.JPushCmdUtils;
import com.zjwh.android_wh_physicalfitness.utils.ActivityStack;
import com.zjwh.android_wh_physicalfitness.utils.GsonUtil;
import com.zjwh.android_wh_physicalfitness.utils.NotificationUtil;
import com.zjwh.android_wh_physicalfitness.utils.log.Log;
import com.zjwh.sw.push.um.IPushControl;
import com.zjwh.sw.push.um.MyPushReceiver;
import com.zjwh.sw.push.um.UMPushService;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.xutils.DbManager;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0002J\u0018\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0018\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0018\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000bH\u0016J(\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\bH\u0002¨\u0006\u0017"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/push/UMPushControl;", "Lcom/zjwh/sw/push/um/IPushControl;", "()V", "getChatMessageData", "", "context", "Landroid/content/Context;", "bean", "Lcom/zjwh/android_wh_physicalfitness/entity/umengpush/JPushBean;", "onMessage", "message", "", "activity", "Landroid/app/Activity;", "onMessageService", "onReceive", "jumpUrl", "showNotificationBroadcast", "dbManager", "Lorg/xutils/DbManager;", "uId", "", "chatBean", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class UMPushControl implements IPushControl {
    private final void getChatMessageData(Context context, JPushBean bean) {
    }

    private final void showNotificationBroadcast(Context context, DbManager dbManager, int uId, JPushBean chatBean) {
    }

    @Override // com.zjwh.sw.push.um.IPushControl
    public void onMessage(@NotNull String message, @NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Log.d("AAA", "UMPushActivity  onMessage " + message);
        UmengPushBean umengPushBean = (UmengPushBean) GsonUtil.getInstance().fromJson(message, UmengPushBean.class);
        Log.d("AAA", "解析成功 " + umengPushBean);
        if (ActivityStack.INSTANCE.currentActivity() != null) {
            Log.d("AAA", "activity 不为空 ");
            ActivityManager activityManager = (ActivityManager) activity.getSystemService("activity");
            if (activityManager != null) {
                activityManager.moveTaskToFront(activity.getTaskId(), 1);
            }
            JPushCmdUtils.handleMessage(activity, GsonUtil.getInstance().toJson(umengPushBean.getExtra()));
        } else {
            Log.d("AAA", "activity 为空 ");
            Log.v("TAG", "启动 App");
            Intent intent = new Intent(activity, (Class<?>) SplashActivity.class);
            intent.putExtra("data", GsonUtil.getInstance().toJson(umengPushBean.getExtra()));
            activity.startActivity(intent);
        }
        activity.finish();
    }

    @Override // com.zjwh.sw.push.um.IPushControl
    public void onMessageService(@NotNull Context context, @NotNull String message) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(message, "message");
        Log.json("AAA", message);
        Object fromJson = GsonUtil.getInstance().fromJson(message, (Class<Object>) UmengPushBean.class);
        Intrinsics.checkNotNullExpressionValue(fromJson, "fromJson(...)");
        UmengPushBean umengPushBean = (UmengPushBean) fromJson;
        if (!Intrinsics.areEqual(umengPushBean.getDisplay_type(), "notification")) {
            if (Intrinsics.areEqual(umengPushBean.getDisplay_type(), "custom")) {
                JPushBean jPushBean = (JPushBean) GsonUtil.getInstance().fromJson(umengPushBean.getBody().getCustom(), JPushBean.class);
                if (jPushBean != null) {
                    if (jPushBean.getType() == 1) {
                        ActivityStack.INSTANCE.currentActivity();
                        return;
                    } else {
                        getChatMessageData(context, jPushBean);
                        return;
                    }
                }
                return;
            }
            return;
        }
        MyApplication.Companion companion = MyApplication.INSTANCE;
        NotificationUtil notificationUtil = new NotificationUtil(companion.getMInstance().getApplicationContext());
        int currentTimeMillis = (int) System.currentTimeMillis();
        Intent intent = new Intent(context, (Class<?>) MyPushReceiver.class);
        intent.putExtra(UMPushService.EXTRA_JUMP_URL, GsonUtil.getInstance().toJson(umengPushBean.getExtra()));
        PendingIntent broadcast = PendingIntent.getBroadcast(companion.getMInstance().getApplicationContext(), currentTimeMillis, intent, 67108864);
        String title = umengPushBean.getBody().getTitle();
        String text = umengPushBean.getBody().getText();
        String ticker = umengPushBean.getBody().getTicker();
        Intrinsics.checkNotNullExpressionValue(ticker, "getTicker(...)");
        notificationUtil.sendNotification(currentTimeMillis, title, text, "notification", broadcast, ticker);
    }

    @Override // com.zjwh.sw.push.um.IPushControl
    public void onReceive(@NotNull Context context, @NotNull String jumpUrl) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(jumpUrl, "jumpUrl");
        Activity currentActivity = ActivityStack.INSTANCE.currentActivity();
        if (currentActivity != null) {
            JPushCmdUtils.handleMessage(currentActivity, jumpUrl);
            return;
        }
        Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(context.getPackageName());
        if (launchIntentForPackage != null) {
            launchIntentForPackage.setFlags(270532608);
        }
        Bundle bundle = new Bundle();
        bundle.putString("data", jumpUrl);
        if (launchIntentForPackage != null) {
            launchIntentForPackage.putExtras(bundle);
        }
        context.startActivity(launchIntentForPackage);
    }
}
