package com.zjwh.android_wh_physicalfitness.manager;

import android.content.pm.PackageInfo;
import android.location.Location;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiInfo;
import android.telephony.CellLocation;
import android.telephony.NeighboringCellInfo;
import android.telephony.ServiceState;
import android.telephony.SubscriptionInfo;
import cn.fly.verify.CustomController;
import cn.fly.verify.FlyVerify;
import cn.fly.verify.common.callback.OperationCallback;
import cn.fly.verify.common.exception.VerifyException;
import cn.fly.verify.pure.entity.PreVerifyResult;
import cn.fly.verify.pure.entity.VerifyResult;
import com.amap.api.services.core.AMapException;
import com.huawei.hms.hihealth.data.DeviceInfo;
import com.huawei.openalliance.ad.constant.br;
import com.zjwh.android_wh_physicalfitness.utils.log.Log;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\b\u001a\u00020\u0004J\u0010\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u0006J\u0006\u0010\u000b\u001a\u00020\u0006J.\u0010\f\u001a\u00020\r2&\b\u0002\u0010\u000e\u001a \u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0012\u0004\u0012\u00020\r\u0018\u00010\u000fJ\u0006\u0010\u0011\u001a\u00020\rJ\u0006\u0010\u0012\u001a\u00020\u0013J\u000e\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0013J\u0014\u0010\u0016\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017J\u0014\u0010\u0019\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/manager/FlyVerifyManager;", "", "()V", "TAG", "", "isPrefetchInitSuccess", "", "isPrefetchSuccess", "getVersion", "init", "debugMode", "isQuickLoginSupported", "preVerify", "", br.f.L, "Lkotlin/Function3;", "Lcn/fly/verify/pure/entity/PreVerifyResult;", "reset", "setDefaultCustomController", "Lcn/fly/verify/CustomController;", "updateCustomController", "controller", "verify", "Lcn/fly/verify/common/callback/OperationCallback;", "Lcn/fly/verify/pure/entity/VerifyResult;", "verifyWithFigmaDesign", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class FlyVerifyManager {

    @NotNull
    public static final FlyVerifyManager INSTANCE = new FlyVerifyManager();

    @NotNull
    private static final String TAG = "FlyVerifyManager";
    private static boolean isPrefetchInitSuccess;
    private static boolean isPrefetchSuccess;

    private FlyVerifyManager() {
    }

    public static /* synthetic */ boolean init$default(FlyVerifyManager flyVerifyManager, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return flyVerifyManager.init(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void preVerify$default(FlyVerifyManager flyVerifyManager, Function3 function3, int i, Object obj) {
        if ((i & 1) != 0) {
            function3 = null;
        }
        flyVerifyManager.preVerify(function3);
    }

    @NotNull
    public final String getVersion() {
        try {
            String version = FlyVerify.getVersion();
            Intrinsics.checkNotNull(version);
            return version;
        } catch (Exception unused) {
            return DeviceInfo.STR_TYPE_UNKNOWN;
        }
    }

    public final boolean init(boolean debugMode) {
        try {
            FlyVerify.submitPolicyGrantResult(setDefaultCustomController(), true);
            if (debugMode) {
                Log.d(TAG, "FlyVerify SDK 初始化成功，版本号: " + FlyVerify.getVersion());
            }
            return true;
        } catch (Exception e) {
            Log.e(TAG, "FlyVerify SDK 初始化失败: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    public final boolean isQuickLoginSupported() {
        return isPrefetchSuccess;
    }

    public final void preVerify(@Nullable final Function3<? super Boolean, ? super String, ? super PreVerifyResult, Unit> callback) {
        try {
            isPrefetchSuccess = false;
            FlyVerify.preVerify(new OperationCallback<PreVerifyResult>() { // from class: com.zjwh.android_wh_physicalfitness.manager.FlyVerifyManager$preVerify$1
                @Override // cn.fly.verify.common.callback.OperationCallback
                public void onFailure(@Nullable VerifyException p0) {
                    String str;
                    String str2;
                    Throwable cause;
                    FlyVerifyManager flyVerifyManager = FlyVerifyManager.INSTANCE;
                    FlyVerifyManager.isPrefetchSuccess = false;
                    int code = p0 != null ? p0.getCode() : -1;
                    if (p0 == null || (str = p0.getMessage()) == null) {
                        str = AMapException.AMAP_CLIENT_UNKNOWN_ERROR;
                    }
                    String message = (p0 == null || (cause = p0.getCause()) == null) ? null : cause.getMessage();
                    if (message != null) {
                        str2 = "\n详细: " + message;
                    } else {
                        str2 = "";
                    }
                    Log.e("FlyVerifyManager", "预取号失败 [code:" + code + "] " + str + str2);
                    Function3<Boolean, String, PreVerifyResult, Unit> function3 = callback;
                    if (function3 != null) {
                        function3.invoke(Boolean.FALSE, str, null);
                    }
                }

                @Override // cn.fly.verify.common.callback.OperationCallback
                public void onComplete(@NotNull PreVerifyResult preVerifyResult) {
                    Intrinsics.checkNotNullParameter(preVerifyResult, "preVerifyResult");
                    FlyVerifyManager flyVerifyManager = FlyVerifyManager.INSTANCE;
                    FlyVerifyManager.isPrefetchSuccess = true;
                    Log.d("FlyVerifyManager", "预取号成功");
                    Intrinsics.checkNotNullExpressionValue(preVerifyResult.getUiElement(), "getUiElement(...)");
                    Function3<Boolean, String, PreVerifyResult, Unit> function3 = callback;
                    if (function3 != null) {
                        function3.invoke(Boolean.TRUE, null, preVerifyResult);
                    }
                }
            });
        } catch (Exception e) {
            isPrefetchSuccess = false;
            Log.e(TAG, "预取号异常: " + e.getMessage());
            e.printStackTrace();
            if (callback != null) {
                callback.invoke(Boolean.FALSE, e.getMessage(), null);
            }
        }
    }

    public final void reset() {
        isPrefetchSuccess = false;
        Log.d(TAG, "FlyVerify 状态已重置");
    }

    @NotNull
    public final CustomController setDefaultCustomController() {
        return new CustomController() { // from class: com.zjwh.android_wh_physicalfitness.manager.FlyVerifyManager$setDefaultCustomController$1
            @Override // cn.fly.FlyCustomController
            public int getActiveSubscriptionInfoCount() {
                return -1;
            }

            @Override // cn.fly.FlyCustomController
            @Nullable
            public List<SubscriptionInfo> getActiveSubscriptionInfoList() {
                return null;
            }

            @Override // cn.fly.FlyCustomController
            @Nullable
            public String getAdvertisingId() {
                return null;
            }

            @Override // cn.fly.FlyCustomController
            @Nullable
            public String getAndroidId() {
                return null;
            }

            @Override // cn.fly.FlyCustomController
            @Nullable
            public String getCellIpv4() {
                return null;
            }

            @Override // cn.fly.FlyCustomController
            @Nullable
            public String getCellIpv6() {
                return null;
            }

            @Override // cn.fly.FlyCustomController
            @Nullable
            public CellLocation getCellLocation() {
                return null;
            }

            @Override // cn.fly.FlyCustomController
            @Nullable
            public WifiInfo getConnectionInfo() {
                return null;
            }

            @Override // cn.fly.FlyCustomController
            @Nullable
            public String getIpAddress() {
                return null;
            }

            @Override // cn.fly.FlyCustomController
            @Nullable
            public Location getLocation() {
                return null;
            }

            @Override // cn.fly.FlyCustomController
            @Nullable
            public List<NeighboringCellInfo> getNeighboringCellInfo() {
                return null;
            }

            @Override // cn.fly.FlyCustomController
            public int getNetworkType() {
                return -1;
            }

            @Override // cn.fly.FlyCustomController
            @Nullable
            public String getOaid() {
                return null;
            }

            @Override // cn.fly.FlyCustomController
            @Nullable
            public List<PackageInfo> getPackageInfos() {
                return null;
            }

            @Override // cn.fly.FlyCustomController
            @Nullable
            public ServiceState getServiceState() {
                return null;
            }

            @Override // cn.fly.FlyCustomController
            @Nullable
            public String getSimOperator() {
                return null;
            }

            @Override // cn.fly.FlyCustomController
            @Nullable
            public String getSimOperatorName() {
                return null;
            }

            @Override // cn.fly.FlyCustomController
            @Nullable
            public List<ScanResult> getWifiScanResults() {
                return null;
            }

            @Override // cn.fly.FlyCustomController
            public boolean isAdvertisingIdEnable() {
                return false;
            }

            @Override // cn.fly.FlyCustomController
            public boolean isAndroidIdEnable() {
                return false;
            }

            @Override // cn.fly.FlyCustomController
            public boolean isAppListDataEnable() {
                return false;
            }

            @Override // cn.fly.FlyCustomController
            public boolean isCellLocationDataEnable() {
                return true;
            }

            @Override // cn.fly.FlyCustomController
            public boolean isConfigEnable() {
                return true;
            }

            @Override // cn.fly.FlyCustomController
            public boolean isDREnable() {
                return true;
            }

            @Override // cn.fly.FlyCustomController
            public boolean isIpAddressEnable() {
                return true;
            }

            @Override // cn.fly.FlyCustomController
            public boolean isLocationDataEnable() {
                return false;
            }

            @Override // cn.fly.FlyCustomController
            public boolean isOaidEnable() {
                return true;
            }

            @Override // cn.fly.FlyCustomController
            public boolean isPhoneStateDataEnable() {
                return true;
            }

            @Override // cn.fly.FlyCustomController
            public boolean isSocietyPlatformDataEnable() {
                return false;
            }

            @Override // cn.fly.FlyCustomController
            public boolean isWifiDataEnable() {
                return true;
            }
        };
    }

    public final void updateCustomController(@NotNull CustomController controller) {
        Intrinsics.checkNotNullParameter(controller, "controller");
        try {
            FlyVerify.updateCustomController(controller);
            Log.d(TAG, "数据采集控制器已更新");
        } catch (Exception e) {
            Log.e(TAG, "更新数据采集控制器异常: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public final void verify(@NotNull OperationCallback<VerifyResult> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        try {
            FlyVerify.verify(callback);
            Log.d(TAG, "拉起授权页面");
        } catch (Exception e) {
            Log.e(TAG, "拉起授权页面异常: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public final void verifyWithFigmaDesign(@NotNull OperationCallback<VerifyResult> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        try {
            verify(callback);
            Log.d(TAG, "拉起 Figma 设计风格授权页面（含自定义 View）");
        } catch (Exception e) {
            Log.e(TAG, "拉起 Figma 设计风格授权页面异常: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
