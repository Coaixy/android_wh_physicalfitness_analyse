package com.yfanads.ads.chanel.ylh.utils;

import android.content.Context;
import android.text.TextUtils;
import com.hihonor.adsdk.base.g.j.e.a;
import com.qq.e.ads.nativ.NativeUnifiedADAppMiitInfo;
import com.qq.e.ads.nativ.NativeUnifiedADData;
import com.qq.e.comm.managers.GDTAdSdk;
import com.qq.e.comm.managers.setting.GlobalSetting;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import com.yfanads.android.YFAdsConfig;
import com.yfanads.android.YFAdsManager;
import com.yfanads.android.model.AdInfo;
import com.yfanads.android.model.InitBean;
import com.yfanads.android.model.SdkSupplier;
import com.yfanads.android.model.YFAdError;
import com.yfanads.android.utils.InitUtils;
import com.yfanads.android.utils.YFAdsConst;
import com.yfanads.android.utils.YFConfigUtils;
import com.yfanads.android.utils.YFLog;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class YlhUtil extends InitUtils {
    private static final String[] METHODS = {YFAdsConst.CUW, YFAdsConst.CUAID, YFAdsConst.CUP, YFAdsConst.CUO, YFAdsConst.LP, YFAdsConst.CUA, YFAdsConst.CAR};

    private static void doInit(final String str, final SdkSupplier sdkSupplier, Context context, final String str2, final long j) {
        GDTAdSdk.initWithoutStart(context, str2);
        GDTAdSdk.start(new GDTAdSdk.OnStartListener() { // from class: com.yfanads.ads.chanel.ylh.utils.YlhUtil.1
            @Override // com.qq.e.comm.managers.GDTAdSdk.OnStartListener
            public void onStartFailed(Exception exc) {
                YFLog.error(str + " init fail ylh: msg = " + exc.getMessage());
                SdkSupplier sdkSupplier2 = sdkSupplier;
                if (sdkSupplier2 != null) {
                    InitUtils.initReport(sdkSupplier2, YFAdsConst.ReportETypeValue.ADS_INIT_FAIL.getValue());
                }
                InitUtils.queueFail(exc.getMessage(), str2);
            }

            @Override // com.qq.e.comm.managers.GDTAdSdk.OnStartListener
            public void onStartSuccess() {
                YFLog.high(str + " init asy success ylh:" + str2 + "|t_" + (System.currentTimeMillis() - j));
                SdkSupplier sdkSupplier2 = sdkSupplier;
                if (sdkSupplier2 != null) {
                    InitUtils.initReport(sdkSupplier2, YFAdsConst.ReportETypeValue.ADS_INIT_SUCCESS.getValue());
                }
                InitUtils.queueSuccess(str2);
            }
        });
    }

    public static AdInfo getAdInfo(NativeUnifiedADData nativeUnifiedADData, String str) {
        if (nativeUnifiedADData == null) {
            return null;
        }
        String desc = TextUtils.isEmpty(nativeUnifiedADData.getTitle()) ? nativeUnifiedADData.getDesc() : nativeUnifiedADData.getTitle();
        NativeUnifiedADAppMiitInfo appMiitInfo = nativeUnifiedADData.getAppMiitInfo();
        return new AdInfo(desc, appMiitInfo != null ? appMiitInfo.getAuthorName() : "", str);
    }

    public static int getAdnId(boolean z, SdkSupplier sdkSupplier, SdkSupplier sdkSupplier2) {
        String adnId = sdkSupplier.getAdnId();
        return (sdkSupplier2 == null || !sdkSupplier2.getAdnId().equals(adnId)) ? adnId.equals(String.valueOf(12)) ? 3 : 2 : z ? 4 : 1;
    }

    public static Map<String, Object> getLossBiddingMap(int i, int i2) {
        HashMap hashMap = new HashMap();
        hashMap.put("winPrice", Integer.valueOf(i));
        hashMap.put("lossReason", 1);
        hashMap.put("adnId", Integer.valueOf(i2));
        return hashMap;
    }

    public static Map<String, Object> getWindBiddingMap(int i, int i2) {
        HashMap hashMap = new HashMap();
        hashMap.put("expectCostPrice", Integer.valueOf(i));
        hashMap.put("highestLossPrice", Integer.valueOf(i2));
        return hashMap;
    }

    public static void initAD(String str, Context context, InitBean initBean, InitUtils.InitListener initListener) {
        initAD(str, null, context, initBean, initListener);
    }

    private static void updateConfig(YFAdsConfig yFAdsConfig) {
        YFAdsConst.ReportAdnIdValue reportAdnIdValue = YFAdsConst.ReportAdnIdValue.YLH;
        boolean[] permissionValues = InitUtils.getPermissionValues(reportAdnIdValue, yFAdsConfig, true);
        boolean permissionValue = InitUtils.getPermissionValue(permissionValues, YFAdsConst.CUA, true);
        boolean permissionValue2 = InitUtils.getPermissionValue(permissionValues, YFAdsConst.CUP, true);
        boolean permissionValue3 = InitUtils.getPermissionValue(permissionValues, YFAdsConst.CUO, true);
        boolean permissionValue4 = InitUtils.getPermissionValue(permissionValues, YFAdsConst.CUW, true);
        boolean permissionValue5 = InitUtils.getPermissionValue(permissionValues, YFAdsConst.CUAID, true);
        boolean permissionValue6 = InitUtils.getPermissionValue(permissionValues, YFAdsConst.LP, false);
        boolean z = !InitUtils.getPermissionValue(permissionValues, YFAdsConst.CAR, true);
        InitUtils.printLog(reportAdnIdValue, METHODS, permissionValue4, permissionValue5, permissionValue2, permissionValue3, permissionValue6, permissionValue, z);
        HashMap hashMap = new HashMap();
        hashMap.put("mac_address", Boolean.valueOf(permissionValue4));
        hashMap.put("ssid", Boolean.valueOf(permissionValue4));
        hashMap.put("bssid", Boolean.valueOf(permissionValue4));
        hashMap.put("wipaddr", Boolean.valueOf(permissionValue4));
        hashMap.put("netop", Boolean.valueOf(permissionValue4));
        hashMap.put("cell_id", Boolean.valueOf(permissionValue4));
        hashMap.put("mipaddr", Boolean.valueOf(permissionValue4));
        hashMap.put(SocializeProtocolConstants.PROTOCOL_KEY_ANDROID_ID, Boolean.valueOf(permissionValue5));
        hashMap.put("device_id", Boolean.valueOf(permissionValue2));
        hashMap.put(a.hnadsw, Boolean.valueOf(permissionValue3));
        GlobalSetting.setAgreeReadPrivacyInfo(hashMap);
        GlobalSetting.setEnableCollectAppInstallStatus(permissionValue);
        GlobalSetting.setAgreePrivacyStrategy(true);
        HashMap hashMap2 = new HashMap();
        hashMap2.put("hieib", Boolean.valueOf(z));
        GlobalSetting.setConvOptimizeInfo(hashMap2);
        GlobalSetting.setPersonalizedState(permissionValue6 ? 1 : 0);
        if (YFConfigUtils.getBooleanValue(YFConfigUtils.ConfigType.EXT, "is_shake_action", true)) {
            return;
        }
        YFLog.debug("YlhUtil isShakeAction false");
        HashMap hashMap3 = new HashMap();
        hashMap3.put("shakable", "0");
        hashMap3.put("sensor_ts", "0");
        GlobalSetting.setExtraUserData(hashMap3);
    }

    public static void initAD(String str, SdkSupplier sdkSupplier, Context context, InitBean initBean, InitUtils.InitListener initListener) {
        if (initBean == null || TextUtils.isEmpty(initBean.appId)) {
            String str2 = str + " init failed AppID empty ylh";
            initListener.fail(YFAdError.ERROR_DATA_NULL, str2);
            YFLog.error(str2);
            return;
        }
        String str3 = initBean.appId;
        try {
            YFAdsConfig yFAdsConfig = YFAdsManager.getInstance().getYFAdsConfig();
            if (InitUtils.isInitSuc(str, str3, initListener) || InitUtils.isInQueue(str, initListener, str3)) {
                return;
            }
            long currentTimeMillis = System.currentTimeMillis();
            YFLog.high(str + " init asy start ylh:" + str3);
            if (sdkSupplier != null) {
                InitUtils.initReport(sdkSupplier, YFAdsConst.ReportETypeValue.ADS_INIT_START.getValue());
            }
            YFLog.info(" close app receiver " + yFAdsConfig.isCloseAppReceiver());
            updateConfig(yFAdsConfig);
            doInit(str, sdkSupplier, context, str3, currentTimeMillis);
        } catch (Exception e) {
            YFLog.error(str + e.getMessage());
            InitUtils.queueFail(e.getMessage(), str3);
        }
    }
}
