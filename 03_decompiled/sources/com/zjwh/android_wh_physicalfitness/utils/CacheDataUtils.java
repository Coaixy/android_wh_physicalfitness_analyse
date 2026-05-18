package com.zjwh.android_wh_physicalfitness.utils;

import android.text.TextUtils;
import androidx.collection.ArrayMap;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.zjwh.android_wh_physicalfitness.config.MyKey;
import com.zjwh.android_wh_physicalfitness.config.SpKey;
import com.zjwh.android_wh_physicalfitness.entity.GeoFenceBean2;
import com.zjwh.android_wh_physicalfitness.entity.HomePageInfo;
import com.zjwh.android_wh_physicalfitness.entity.RunAreaModels;
import com.zjwh.android_wh_physicalfitness.entity.RunRuleModel;
import com.zjwh.android_wh_physicalfitness.entity.ad.AdUserMatchDTO;
import com.zjwh.android_wh_physicalfitness.entity.config.MockConfigBean;
import com.zjwh.android_wh_physicalfitness.entity.database.HomePageInfoCache;
import com.zjwh.android_wh_physicalfitness.entity.database.UserInfo;
import com.zjwh.android_wh_physicalfitness.entity.homepage.ConfigModel;
import com.zjwh.android_wh_physicalfitness.entity.homepage.SemesterInfoModel;
import com.zjwh.android_wh_physicalfitness.entity.response.SdkAdSwitchBean;
import com.zjwh.android_wh_physicalfitness.entity.response.SdkAdSwitchItemBeanItem;
import com.zjwh.android_wh_physicalfitness.entity.sport.ActivityRunThemeEntity;
import com.zjwh.android_wh_physicalfitness.entity.sport.GeoFenceBean;
import com.zjwh.android_wh_physicalfitness.entity.sport.GeoFencesBean;
import com.zjwh.android_wh_physicalfitness.entity.sport.SemesterInfoModelV2;
import com.zjwh.android_wh_physicalfitness.entity.sport.ThemeSportEntity;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.Nullable;
import org.xutils.ex.DbException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class CacheDataUtils {
    public static String DEFAULT_MODULES_MINE_STU = "[{\"moduleId\":30001,\"iconUrl\":\"\",\"jumpUrl\":\"zjwh://runPrize\",\"moduleName\":\"我的奖励\"},{\"moduleId\":30002,\"iconUrl\":\"\",\"jumpUrl\":\"zjwh://runHistory\",\"moduleName\":\"跑步记录\"},{\"moduleId\":30003,\"iconUrl\":\"\",\"jumpUrl\":\"zjwh://rankHistory\",\"moduleName\":\"历史排名\"},{\"moduleId\":30004,\"iconUrl\":\"\",\"jumpUrl\":\"zjwh://smartAttendance\",\"moduleName\":\"考勤签到\"},{\"moduleId\":30005,\"iconUrl\":\"\",\"jumpUrl\":\"zjwh://score\",\"moduleName\":\"我的成绩\"},{\"moduleId\":30006,\"iconUrl\":\"\",\"jumpUrl\":\"zjwh://course\",\"moduleName\":\"我的课程\"},{\"moduleId\":30008,\"iconUrl\":\"\",\"jumpUrl\":\"zjwh://noticeList\",\"moduleName\":\"校园公告\"},{\"moduleId\":30009,\"iconUrl\":\"\",\"jumpUrl\":\"zjwh://rollCall\",\"moduleName\":\"课堂点名\"}]";
    public static String DEFAULT_MODULES_MINE_TEA = "[{\"moduleId\":30001,\"iconUrl\":\"\",\"jumpUrl\":\"zjwh://runPrize\",\"moduleName\":\"我的奖励\"},{\"moduleId\":30002,\"iconUrl\":\"\",\"jumpUrl\":\"zjwh://runHistory\",\"moduleName\":\"跑步记录\"},{\"moduleId\":30003,\"iconUrl\":\"\",\"jumpUrl\":\"zjwh://rankHistory\",\"moduleName\":\"历史排名\"},{\"moduleId\":30004,\"iconUrl\":\"\",\"jumpUrl\":\"zjwh://smartAttendance\",\"moduleName\":\"考勤签到\"},{\"moduleId\":30005,\"iconUrl\":\"\",\"jumpUrl\":\"zjwh://score\",\"moduleName\":\"我的成绩\"},{\"moduleId\":30007,\"iconUrl\":\"\",\"jumpUrl\":\"zjwh://student\",\"moduleName\":\"我的学生\"},{\"moduleId\":30008,\"iconUrl\":\"\",\"jumpUrl\":\"zjwh://noticeList\",\"moduleName\":\"校园公告\"},{\"moduleId\":30009,\"iconUrl\":\"\",\"jumpUrl\":\"zjwh://rollCall\",\"moduleName\":\"课堂点名\"}]";
    public static final String DEVICE_KEY_ANDROID_ID = "androidId";
    public static final String DEVICE_KEY_BL_MAC = "blMac";
    public static final String DEVICE_KEY_CPU_MODEL = "cpuModel";
    public static final String DEVICE_KEY_DEVICE_NAME = "deviceName";
    public static final String DEVICE_KEY_IMEI = "IMEI";
    public static final String DEVICE_KEY_IMSI = "IMSI";
    public static final String DEVICE_KEY_INSTALLTIME = "appInstallTime";
    public static final String DEVICE_KEY_LOGIC_PIXEL = "logicPixel";
    public static final String DEVICE_KEY_OS_VERSION = "osVersion";
    public static final String DEVICE_KEY_PHYSIC_PIXEL = "physicPixel";
    public static final String DEVICE_KEY_ROOT = "isRoot";
    public static final String DEVICE_KEY_UPDATETIME = "appUpdateTime";
    public static final String DEVICE_KEY_VERSION_NAME = "versionName";
    public static final String DEVICE_KEY_WIFI_MAC = "wifiMac";
    private static String SP_KEY_AD_MATCH_CONFIG = "sp_key_ad_match_config";
    public static String SP_KEY_SDK_AD_ITEM_SWITCH = "sp_key_sdk_ad_item_switch";
    private static String SP_KEY_SDK_AD_SWITCH = "sp_key_sdk_ad_switch";
    private static String SP_RUN_AREA = "sp_run_area";
    private static String SP_THEME_LIST = "sp_theme_list";
    private static String SP_THEME_SELECT = "sp_theme_select";
    private static Map<String, String> deviceInfo;
    private static List<AdUserMatchDTO> mAdMatchConfigList;
    private static RunRuleModel mExerciseRunRuleModel;
    private static SemesterInfoModelV2 mExerciseSemesterInfoModel;
    private static GeoFenceBean mGeoFenceBean;
    private static HomePageInfo mHomePageInfo;
    private static List<RunAreaModels> mRunAreaModelsList;
    private static RunRuleModel mRunRuleModel;
    private static SdkAdSwitchBean mSdkAdSwitch;
    private static List<SdkAdSwitchItemBeanItem> mSdkAdSwitchItemBeanItem = new ArrayList();
    private static ActivityRunThemeEntity mSelectThemeSport;
    private static ThemeSportEntity mThemeSportEntity;
    private static MockConfigBean mockConfigBean;

    public static void clearCache(boolean isLogout) {
        clearGeoFenceCache();
        SPUtils.removeParam(RunRuleModel.SP_RUN_RULE);
        SPUtils.removeParam(RunRuleModel.SP_RUN_RULE_EXERCISE);
        mExerciseRunRuleModel = null;
        mRunRuleModel = null;
        if (isLogout) {
            SPUtils.removeParam(MyKey.HTTP_TOKEN);
            SPUtils.removeParam(MyKey.HTTP_UID);
            SPUtils.removeParam(SpKey.RECEIVER_BROADCAST);
            SPUtils.removeParam(SemesterInfoModelV2.SP_KEY_EXERCISE + UserManager.getInstance().getUId());
            mExerciseSemesterInfoModel = null;
            mHomePageInfo = null;
        }
    }

    public static void clearGeoFenceCache() {
        SPUtils.removeParam(GeoFenceBean.SP_GEO_FENCE);
        SPUtils.removeParam(GeoFenceBean2.SP_GEO_FENCE);
        SPUtils.removeParam(SP_KEY_SDK_AD_ITEM_SWITCH);
        mGeoFenceBean = null;
        mSdkAdSwitchItemBeanItem.clear();
        setGeoFencesBean(null);
        DataStoreUtils.INSTANCE.putSyncData(SP_KEY_SDK_AD_ITEM_SWITCH, "");
    }

    public static List<AdUserMatchDTO> getAdMatchConfig() {
        List<AdUserMatchDTO> list = mAdMatchConfigList;
        if (list != null) {
            return list;
        }
        List<AdUserMatchDTO> list2 = (List) GsonUtil.getInstance().fromJson((String) DataStoreUtils.INSTANCE.getSyncData(SP_KEY_AD_MATCH_CONFIG, ""), new TypeToken<List<AdUserMatchDTO>>() { // from class: com.zjwh.android_wh_physicalfitness.utils.CacheDataUtils.2
        }.getType());
        if (list2 == null) {
            return new ArrayList();
        }
        mAdMatchConfigList = list2;
        return list2;
    }

    @Nullable
    public static HomePageInfo getCacheHomePageInfo() {
        synchronized (HomePageInfo.class) {
            if (mHomePageInfo == null) {
                try {
                    HomePageInfoCache homePageInfoCache = (HomePageInfoCache) Utils.getDb().findById(HomePageInfoCache.class, Integer.valueOf(UserManager.getInstance().getUId()));
                    if (homePageInfoCache != null) {
                        mHomePageInfo = (HomePageInfo) new Gson().fromJson(homePageInfoCache.getHomepageInfoJson(), HomePageInfo.class);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
        return mHomePageInfo;
    }

    public static <T> List<T> getCacheList(String defaultJson, String cacheKey, Type type) {
        String str = (String) SPUtils.getParam(cacheKey, defaultJson);
        return !TextUtils.isEmpty(str) ? (List) GsonUtil.getInstance().fromJson(str, type) : new ArrayList();
    }

    public static ConfigModel getConfigModel() {
        HomePageInfo cacheHomePageInfo = getCacheHomePageInfo();
        if (cacheHomePageInfo != null) {
            return cacheHomePageInfo.getConfigModel();
        }
        return null;
    }

    public static String getDeviceId() {
        Map<String, String> map = deviceInfo;
        String str = "";
        if (map != null) {
            map.get(OAidHelper.DEVICE_KEY_DEVICE_ID);
            if (TextUtils.isEmpty("")) {
                str = (String) DataStoreUtils.INSTANCE.getSyncData(OAidHelper.DEVICE_KEY_DEVICE_ID, "");
                deviceInfo.put(OAidHelper.DEVICE_KEY_DEVICE_ID, str);
            }
        }
        return AppExtendKt.toMD5(str);
    }

    public static Map<String, String> getDeviceInfo() {
        synchronized (Map.class) {
            try {
                if (deviceInfo == null) {
                    ArrayMap arrayMap = new ArrayMap();
                    deviceInfo = arrayMap;
                    arrayMap.put(DEVICE_KEY_OS_VERSION, DeviceInfo.getOsVersion());
                    deviceInfo.put(DEVICE_KEY_DEVICE_NAME, DeviceInfo.getDeviceName());
                    deviceInfo.put(DEVICE_KEY_LOGIC_PIXEL, DeviceInfo.getLogicPixel());
                    deviceInfo.put(DEVICE_KEY_PHYSIC_PIXEL, DeviceInfo.getPhysicPixel());
                    deviceInfo.put(DEVICE_KEY_BL_MAC, DeviceInfo.getBtAddressViaReflection());
                    deviceInfo.put(DEVICE_KEY_WIFI_MAC, DeviceInfo.getMac());
                    deviceInfo.put(DEVICE_KEY_CPU_MODEL, DeviceInfo.getCpuName());
                    deviceInfo.put(DEVICE_KEY_ROOT, String.valueOf(DeviceInfo.isRoot()));
                    deviceInfo.put(DEVICE_KEY_UPDATETIME, String.valueOf(DeviceInfo.getApkUpdateTime()));
                    deviceInfo.put(DEVICE_KEY_INSTALLTIME, String.valueOf(DeviceInfo.getApkInstallTime()));
                    deviceInfo.put(DEVICE_KEY_IMSI, "");
                    deviceInfo.put(DEVICE_KEY_VERSION_NAME, DeviceInfo.getVersionName());
                    deviceInfo.put(OAidHelper.DEVICE_KEY_DEVICE_ID, getDeviceId());
                    SportLogUtils.getInstanceLog().writeLogToSDCard("手机型号: " + deviceInfo.get(DEVICE_KEY_DEVICE_NAME) + " 手机系统: " + deviceInfo.get(DEVICE_KEY_OS_VERSION));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return deviceInfo;
    }

    public static RunRuleModel getExerciseRunRuleModel() {
        synchronized (RunRuleModel.class) {
            try {
                if (mExerciseRunRuleModel == null) {
                    String str = (String) SPUtils.getParam(RunRuleModel.SP_RUN_RULE_EXERCISE, "");
                    if (!TextUtils.isEmpty(str)) {
                        mExerciseRunRuleModel = (RunRuleModel) GsonUtil.getInstance().fromJson(str, RunRuleModel.class);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return mExerciseRunRuleModel;
    }

    public static SemesterInfoModelV2 getExerciseSemesterInfoModel() {
        synchronized (SemesterInfoModelV2.class) {
            try {
                if (mExerciseSemesterInfoModel == null) {
                    String str = (String) SPUtils.getParam(SemesterInfoModelV2.SP_KEY_EXERCISE + UserManager.getInstance().getUId(), "");
                    if (!TextUtils.isEmpty(str)) {
                        mExerciseSemesterInfoModel = (SemesterInfoModelV2) GsonUtil.getInstance().fromJson(str, SemesterInfoModelV2.class);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return mExerciseSemesterInfoModel;
    }

    public static GeoFenceBean getGeoFence() {
        synchronized (GeoFencesBean.class) {
            try {
                if (mGeoFenceBean == null) {
                    String str = (String) DataStoreUtils.INSTANCE.getSyncData(GeoFenceBean.SP_GEO_FENCE, "");
                    if (!TextUtils.isEmpty(str)) {
                        mGeoFenceBean = (GeoFenceBean) GsonUtil.getInstance().fromJson(str, GeoFenceBean.class);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return mGeoFenceBean;
    }

    public static GeoFenceBean2 getGeoFence2() {
        GeoFenceBean2 geoFenceBean2;
        synchronized (GeoFenceBean2.class) {
            try {
                String str = (String) SPUtils.getParam(GeoFenceBean2.SP_GEO_FENCE, "");
                geoFenceBean2 = !TextUtils.isEmpty(str) ? (GeoFenceBean2) GsonUtil.getInstance().fromJson(str, GeoFenceBean2.class) : null;
            } catch (Throwable th) {
                throw th;
            }
        }
        return geoFenceBean2;
    }

    public static MockConfigBean getMockConfig() {
        synchronized (MockConfigBean.class) {
            if (mockConfigBean == null) {
                String str = (String) SPUtils.getParam(MockConfigBean.SP_KEY_MOCK_DATA, "");
                if (!TextUtils.isEmpty(str)) {
                    try {
                        mockConfigBean = (MockConfigBean) GsonUtil.getInstance().fromJson(str, MockConfigBean.class);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
        }
        return mockConfigBean;
    }

    public static List<RunAreaModels> getRunAreaModelsList() {
        List<RunAreaModels> list = mRunAreaModelsList;
        if (list != null) {
            synchronized (list) {
                try {
                    if (mRunAreaModelsList == null) {
                        String str = (String) SPUtils.getParam(SP_RUN_AREA, "");
                        if (!TextUtils.isEmpty(str)) {
                            mRunAreaModelsList = GsonUtil.GsonToList(str, RunAreaModels.class);
                        }
                    }
                } finally {
                }
            }
        }
        return mRunAreaModelsList;
    }

    public static String getRunCampus() {
        UserInfo userInfo = UserManager.getInstance().getUserInfo();
        String str = (String) SPUtils.getParam(SpKey.SP_KEY_RUN_CAMPUS, "");
        return (userInfo == null || !TextUtils.isEmpty(str)) ? str : userInfo.getCampusName();
    }

    public static RunRuleModel getRunRuleModel() {
        synchronized (RunRuleModel.class) {
            try {
                if (mRunRuleModel == null) {
                    String str = (String) SPUtils.getParam(RunRuleModel.SP_RUN_RULE, "");
                    if (!TextUtils.isEmpty(str)) {
                        mRunRuleModel = (RunRuleModel) GsonUtil.getInstance().fromJson(str, RunRuleModel.class);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return mRunRuleModel;
    }

    public static List<SdkAdSwitchItemBeanItem> getSdkAdSwitchItemBeanItem() {
        List<SdkAdSwitchItemBeanItem> list = (List) GsonUtil.getInstance().fromJson((String) DataStoreUtils.INSTANCE.getSyncData(SP_KEY_SDK_AD_ITEM_SWITCH, ""), new TypeToken<List<SdkAdSwitchItemBeanItem>>() { // from class: com.zjwh.android_wh_physicalfitness.utils.CacheDataUtils.1
        }.getType());
        return list == null ? new ArrayList() : list;
    }

    public static ActivityRunThemeEntity getSelectThemeSport() {
        synchronized (ActivityRunThemeEntity.class) {
            try {
                if (mSelectThemeSport == null) {
                    String str = (String) DataStoreUtils.INSTANCE.getSyncData(SP_THEME_SELECT, "");
                    if (!TextUtils.isEmpty(str)) {
                        mSelectThemeSport = (ActivityRunThemeEntity) GsonUtil.getInstance().fromJson(str, ActivityRunThemeEntity.class);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return mSelectThemeSport;
    }

    public static SemesterInfoModel getSemesterInfo() {
        HomePageInfo cacheHomePageInfo = getCacheHomePageInfo();
        if (cacheHomePageInfo != null) {
            return cacheHomePageInfo.getSemesterInfoModel();
        }
        return null;
    }

    public static ThemeSportEntity getThemeSportEntity() {
        synchronized (ThemeSportEntity.class) {
            try {
                if (mThemeSportEntity == null) {
                    String str = (String) DataStoreUtils.INSTANCE.getSyncData(SP_THEME_LIST, "");
                    if (!TextUtils.isEmpty(str)) {
                        mThemeSportEntity = (ThemeSportEntity) GsonUtil.getInstance().fromJson(str, ThemeSportEntity.class);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return mThemeSportEntity;
    }

    public static void removeExerciseSemesterInfoModel() {
        mExerciseRunRuleModel = null;
        SPUtils.removeParam(SemesterInfoModelV2.SP_KEY_EXERCISE + UserManager.getInstance().getUId());
    }

    public static void setAdMatchConfig(List<AdUserMatchDTO> list) {
        mAdMatchConfigList = list;
        DataStoreUtils.INSTANCE.putSyncData(SP_KEY_AD_MATCH_CONFIG, GsonUtil.getInstance().toJson(list));
    }

    public static void setExerciseRunRuleModel(RunRuleModel runRuleModel) {
        mExerciseRunRuleModel = runRuleModel;
        SPUtils.setParam(RunRuleModel.SP_RUN_RULE_EXERCISE, GsonUtil.getInstance().toJson(runRuleModel));
    }

    public static void setExerciseSemesterInfoModel(SemesterInfoModelV2 infoModel) {
        mExerciseSemesterInfoModel = infoModel;
        SPUtils.setParam(SemesterInfoModelV2.SP_KEY_EXERCISE + UserManager.getInstance().getUId(), GsonUtil.getInstance().toJson(infoModel));
    }

    public static void setGeoFencesBean(GeoFenceBean geoFencesBean) {
        mGeoFenceBean = geoFencesBean;
        DataStoreUtils.INSTANCE.putSyncData(GeoFenceBean.SP_GEO_FENCE, GsonUtil.getInstance().toJson(geoFencesBean));
    }

    public static void setGeoFencesBean2(GeoFenceBean2 geoFencesBean) {
        SPUtils.setParam(GeoFenceBean2.SP_GEO_FENCE, GsonUtil.getInstance().toJson(geoFencesBean));
    }

    public static void setHomepageInfo(HomePageInfoCache homepageInfo) {
        if (homepageInfo != null) {
            mHomePageInfo = (HomePageInfo) new Gson().fromJson(homepageInfo.getHomepageInfoJson(), HomePageInfo.class);
        }
    }

    public static void setMockConfig(MockConfigBean bean) {
        mockConfigBean = bean;
        SPUtils.setParam(MockConfigBean.SP_KEY_MOCK_DATA, GsonUtil.getInstance().toJson(bean));
    }

    public static void setRunAreaModelsList(List<RunAreaModels> list) {
        mRunAreaModelsList = list;
        SPUtils.setParam(SP_RUN_AREA, GsonUtil.getInstance().toJson(mRunAreaModelsList));
    }

    public static void setRunRuleModel(RunRuleModel runRuleModel) {
        mRunRuleModel = runRuleModel;
        SPUtils.setParam(RunRuleModel.SP_RUN_RULE, GsonUtil.getInstance().toJson(runRuleModel));
    }

    public static void setSdkAdSwitch(String json) {
        SPUtils.setParam(SP_KEY_SDK_AD_SWITCH, json);
        if (TextUtils.isEmpty(json)) {
            return;
        }
        mSdkAdSwitch = (SdkAdSwitchBean) GsonUtil.getInstance().fromJson(json, SdkAdSwitchBean.class);
    }

    public static void setSdkAdSwitchItemBeanItem(List<SdkAdSwitchItemBeanItem> sdkAdSwitchItemBeanItem) {
        mSdkAdSwitchItemBeanItem = sdkAdSwitchItemBeanItem;
        DataStoreUtils.INSTANCE.putSyncData(SP_KEY_SDK_AD_ITEM_SWITCH, GsonUtil.getInstance().toJson(sdkAdSwitchItemBeanItem));
    }

    public static void setSelectThemeSport(ActivityRunThemeEntity mSelectThemeSport2) {
        mSelectThemeSport = mSelectThemeSport2;
        DataStoreUtils.INSTANCE.putSyncData(SP_THEME_SELECT, GsonUtil.getInstance().toJson(mSelectThemeSport2));
    }

    public static void setThemeSportEntity(ThemeSportEntity mThemeSportEntity2) {
        mThemeSportEntity = mThemeSportEntity2;
        DataStoreUtils.INSTANCE.putSyncData(SP_THEME_LIST, GsonUtil.getInstance().toJson(mThemeSportEntity2));
    }

    public static void updateCacheHomePageInfo(HomePageInfo homePageInfo) throws DbException {
        if (homePageInfo == null) {
            return;
        }
        Utils.getDb().saveOrUpdate(new HomePageInfoCache(UserManager.getInstance().getUId(), GsonUtil.getInstance().toJson(homePageInfo)));
        mHomePageInfo = homePageInfo;
    }
}
