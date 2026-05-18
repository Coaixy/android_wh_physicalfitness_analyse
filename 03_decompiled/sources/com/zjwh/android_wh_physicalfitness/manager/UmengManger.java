package com.zjwh.android_wh_physicalfitness.manager;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import com.byazt.pw.BaseConstants;
import com.getui.gs.ias.core.GsConfig;
import com.getui.gs.sdk.GsManager;
import com.getui.gs.sdk.IGtcIdCallback;
import com.google.android.exoplayer2.util.MimeTypes;
import com.gtups.sdk.core.ErrorCode;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.huawei.openalliance.ad.constant.br;
import com.tencent.connect.common.Constants;
import com.tencent.tauth.Tencent;
import com.umeng.analytics.MobclickAgent;
import com.umeng.commonsdk.UMConfigure;
import com.umeng.socialize.PlatformConfig;
import com.umeng.socialize.ShareAction;
import com.umeng.socialize.UMShareAPI;
import com.umeng.socialize.bean.SHARE_MEDIA;
import com.uyumao.sdk.UYMManager;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.config.SpKey;
import com.zjwh.android_wh_physicalfitness.manager.UmengManger;
import com.zjwh.android_wh_physicalfitness.push.UMPushControl;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.utils.DeviceInfo;
import com.zjwh.android_wh_physicalfitness.utils.SPUtils;
import com.zjwh.android_wh_physicalfitness.utils.Utils;
import com.zjwh.android_wh_physicalfitness.utils.umeng.Platform;
import com.zjwh.android_wh_physicalfitness.utils.umeng.UmengShare;
import com.zjwh.sw.push.um.UMPushManger;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\tJ\u0010\u0010\f\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\rH\u0002J\u0010\u0010\u000e\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\rH\u0002J\u001c\u0010\u000f\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0002J\u0006\u0010\u0012\u001a\u00020\u0006J\u0006\u0010\u0013\u001a\u00020\u0006J*\u0010\u0014\u001a\u00020\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bJ\u000e\u0010\u001c\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\rJ\u000e\u0010\u001d\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\rJ.\u0010\u001e\u001a\u00020\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\u0010\u001f\u001a\u0004\u0018\u00010 2\b\u0010!\u001a\u0004\u0018\u00010\"2\b\u0010#\u001a\u0004\u0018\u00010$¨\u0006%"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/manager/UmengManger;", "", "()V", "changeSeverStatus", "", "boolean", "", "initPushSever", "context", "Landroid/app/Application;", "initServer", MimeTypes.BASE_TYPE_APPLICATION, "initShare", "Landroid/content/Context;", "initUMSdk", "isAppInstalled", CommonConstant.ReqAccessTokenParam.PACKAGE_NAME, "", "isOpen", "isOpenUmStaticsServer", "onActivityResult", "activity", "Landroid/app/Activity;", "requestCode", "", ErrorCode.RESULT_CODE, "data", "Landroid/content/Intent;", "preInitGTSDK", "preInitUMSDK", "share", Constants.PARAM_PLATFORM, "Lcom/zjwh/android_wh_physicalfitness/utils/umeng/Platform;", "action", "Lcom/umeng/socialize/ShareAction;", br.f.s, "Lcom/zjwh/android_wh_physicalfitness/utils/umeng/UmengShare$OnShareListener;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class UmengManger {

    @NotNull
    public static final UmengManger INSTANCE = new UmengManger();

    private UmengManger() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initServer$lambda$0(Application application) {
        Intrinsics.checkNotNullParameter(application, "$application");
        try {
            UmengManger umengManger = INSTANCE;
            umengManger.initUMSdk(application);
            umengManger.initPushSever(application);
            umengManger.initShare(application);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private final void initShare(Context context) {
        PlatformConfig.setWeixin(context.getString(R.string.wechat_app_id), context.getString(R.string.wechat_app_secret));
        context.getApplicationContext().getPackageName();
        PlatformConfig.setWXFileProvider("com.zjwh.android_wh_physicalfitness.fileprovider");
        PlatformConfig.setQQZone(context.getString(R.string.qq_app_id), context.getString(R.string.qq_app_key));
        PlatformConfig.setQQFileProvider("com.zjwh.android_wh_physicalfitness.fileprovider");
        PlatformConfig.setSinaWeibo(context.getString(R.string.sina_app_key), context.getString(R.string.sina_app_secret), "http://sns.whalecloud.com/sina2/callback");
        UMShareAPI.get(context);
    }

    private final void initUMSdk(Context context) {
        UYMManager.enableYm1(context, false);
        UYMManager.enableYm2(context, false);
        UYMManager.enableYm3(context, false);
        UYMManager.enableYm4(context, false);
        UYMManager.enableYm5(context, false);
        UYMManager.enableYm6(context, false);
        UMConfigure.init(context, context.getString(R.string.umeng_key), BaseConstants.CATEGORY_UMENG, 1, "6cdf9ade0febd9f828472453f5e5060a");
        UMConfigure.submitPolicyGrantResult(context, true);
        MobclickAgent.setPageCollectionMode(MobclickAgent.PageMode.MANUAL);
        MobclickAgent.setCatchUncaughtExceptions(false);
        UMConfigure.setLogEnabled(false);
        UMConfigure.enableImsiCollection(false);
        UMConfigure.enableIccidCollection(false);
        UMConfigure.enableImeiCollection(false);
        Tencent.setIsPermissionGranted(true);
    }

    private final boolean isAppInstalled(Context context, String packageName) {
        if (packageName == null || Intrinsics.areEqual("", packageName)) {
            return false;
        }
        if (context != null) {
            try {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager != null) {
                    packageManager.getApplicationInfo(packageName, 0);
                }
            } catch (PackageManager.NameNotFoundException e) {
                e.printStackTrace();
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void preInitGTSDK$lambda$1(String str) {
        AppExtendKt.log("onGetGtcId: " + str);
    }

    public final void changeSeverStatus(boolean r2) {
        SPUtils.setParam("umengOpen", Boolean.valueOf(r2));
    }

    public final void initPushSever(@NotNull Application context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (isOpen()) {
            UMPushManger.INSTANCE.initPushSever(context, new UMPushControl());
        }
    }

    public final void initServer(@NotNull final Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
        Object param = SPUtils.getParam(SpKey.SP_ALLOW_SECRET, Boolean.FALSE);
        Intrinsics.checkNotNull(param, "null cannot be cast to non-null type kotlin.Boolean");
        if (((Boolean) param).booleanValue()) {
            try {
                if (DeviceInfo.isMainProcess()) {
                    new Thread(new Runnable() { // from class: qz0
                        @Override // java.lang.Runnable
                        public final void run() {
                            UmengManger.initServer$lambda$0(application);
                        }
                    }).start();
                } else {
                    initUMSdk(application);
                    initPushSever(application);
                    initShare(application);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public final boolean isOpen() {
        Object param = SPUtils.getParam("umengOpen", Boolean.FALSE);
        Intrinsics.checkNotNull(param, "null cannot be cast to non-null type kotlin.Boolean");
        return ((Boolean) param).booleanValue();
    }

    public final boolean isOpenUmStaticsServer() {
        Object param = SPUtils.getParam("umStaticsServer", Boolean.FALSE);
        Intrinsics.checkNotNull(param, "null cannot be cast to non-null type kotlin.Boolean");
        return ((Boolean) param).booleanValue();
    }

    public final void onActivityResult(@Nullable Activity activity, int requestCode, int resultCode, @Nullable Intent data) {
        UMShareAPI.get(activity).onActivityResult(requestCode, resultCode, data);
    }

    public final void preInitGTSDK(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        UMPushManger.INSTANCE.preInit(context);
        GsConfig.setInstallChannel(Utils.getChannelNum2(context));
        GsConfig.setMacEnable(context, false);
        GsConfig.setLocationGPSEnable(context, false);
        GsConfig.setSerialNumberEnable(context, false);
        GsConfig.setIccIdEnable(context, false);
        GsConfig.setWiFiInfoEnable(context, false);
        GsManager.getInstance().setGtcIdCallback(new IGtcIdCallback() { // from class: pz0
            @Override // com.getui.gs.sdk.IGtcIdCallback
            public final void onGetGtcId(String str) {
                UmengManger.preInitGTSDK$lambda$1(str);
            }
        });
        GsManager.getInstance().preInit(context);
    }

    public final void preInitUMSDK(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        UMConfigure.preInit(context, context.getString(R.string.umeng_key), "");
    }

    public final void share(@Nullable Activity activity, @Nullable Platform platform, @Nullable ShareAction action, @Nullable UmengShare.OnShareListener listener) {
        if (platform == null || action == null) {
            return;
        }
        if (!isAppInstalled(activity, platform.getPackageName())) {
            if (listener == null) {
                return;
            }
            listener.onError(platform, new PackageManager.NameNotFoundException("Is not installed"));
        } else {
            ShareAction platform2 = action.setPlatform(platform.getThirdParty());
            SHARE_MEDIA thirdParty = platform.getThirdParty();
            Intrinsics.checkNotNull(thirdParty);
            platform2.setCallback(new UmengShare.ShareListenerWrapper(thirdParty, listener)).share();
        }
    }
}
