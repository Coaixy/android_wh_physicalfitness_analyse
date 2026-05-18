package com.bytedance.sdk.openadsdk.mediation.bridge.valueset;

import android.util.SparseArray;
import com.byazt.ip.re;
import com.byazt.mz.ix;
import com.byazt.n.l;
import com.byazt.od.st;
import com.bykv.vk.component.ttvideo.mediakit.medialoader.AVMDLDataLoader;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.bykv.vk.openvk.api.proto.ValueSet;
import com.bytedance.sdk.openadsdk.mediation.bridge.IMediationLocation;
import com.bytedance.sdk.openadsdk.mediation.custom.MediationCustomInitConfig;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.function.Supplier;
import org.json.JSONObject;

@st(st = {0, 86, 87, 88, 89, MediaPlayer.MEDIA_PLAYER_OPTION_LIVE_START_INDEX, 1501, 1897})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class MediationInitConfig {
    private static String st = "MEDIATION_LOG";
    private ValueSet ix;
    private ValueSet k;
    private ValueSet l;

    private MediationInitConfig(ValueSet valueSet) {
        this.ix = valueSet;
        if (valueSet != null) {
            this.k = l.st((SparseArray<Object>) valueSet.objectValue(8457, SparseArray.class)).ix();
            this.l = l.st((SparseArray<Object>) this.ix.objectValue(8475, SparseArray.class)).ix();
        }
        st();
    }

    public static MediationInitConfig create(ValueSet valueSet) {
        return new MediationInitConfig(valueSet);
    }

    private boolean eb() {
        ValueSet valueSet = this.ix;
        return (valueSet == null || valueSet.isEmpty()) ? false : true;
    }

    private void ix() {
        re.l(st, "---------  sdk 聚合信息 start ----");
        re.l(st, "getHttps：" + getHttps());
        re.l(st, "getWxAppId：" + getWxAppId());
        re.l(st, "getPublisherDid：" + getPublisherDid());
        re.l(st, "isOpenAdnTest：" + isOpenAdnTest());
        re.l(st, "getMediationConfigUserInfoForSegment：" + getMediationConfigUserInfoForSegment());
        re.l(st, "getLocalExtra：" + getLocalExtra());
        re.l(st, "getCustomLocalConfig：" + getCustomLocalConfig());
        re.l(st, "getOpensdkVer：" + getOpensdkVer());
        re.l(st, "isWxInstalled：" + isWxInstalled());
        re.l(st, "isSupportH265：" + isSupportH265());
        re.l(st, "isSupportSplashZoomout：" + isSupportSplashZoomout());
        re.l(st, "---------  sdk 聚合信息 end ----");
    }

    private void k() {
        re.l(st, "---------  sdk 隐私设置 start ----");
        re.l(st, "isCanUseLocation：" + isCanUseLocation());
        IMediationLocation location = getLocation();
        if (location != null) {
            re.l(st, "getLocation getLatitude：" + location.getLatitude());
            re.l(st, "getLocation getLongitude：" + location.getLongitude());
        } else {
            re.l(st, "getLocation is null");
        }
        re.l(st, "appList：" + appList());
        re.l(st, "isCanUsePhoneState：" + isCanUsePhoneState());
        re.l(st, "isLimitPersonalAds：" + isLimitPersonalAds());
        re.l(st, "getDevImei：" + getDevImei());
        re.l(st, "isCanUseWifiState：" + isCanUseWifiState());
        re.l(st, "getMacAddress：" + getMacAddress());
        re.l(st, "isCanUseWriteExternal：" + isCanUseWriteExternal());
        re.l(st, "isCanUseAndroidId：" + isCanUseAndroidId());
        re.l(st, "getAndroidId：" + getAndroidId());
        re.l(st, "isCanUseMessage：" + isCanUseMessage());
        List<String> appList = getAppList();
        re.l(st, "getAppList：".concat(String.valueOf(appList)));
        if (appList != null) {
            Iterator<String> it = appList.iterator();
            while (it.hasNext()) {
                re.l(st, "getAppList item: ".concat(String.valueOf(it.next())));
            }
        }
        List<String> devImeis = getDevImeis();
        re.l(st, "getDevImeis：".concat(String.valueOf(devImeis)));
        if (devImeis != null) {
            Iterator<String> it2 = devImeis.iterator();
            while (it2.hasNext()) {
                re.l(st, "getDevImeis item: ".concat(String.valueOf(it2.next())));
            }
        }
        re.l(st, "getDevOaid：" + getDevOaid());
        re.l(st, "isCanUseOaid：" + isCanUseOaid());
        re.l(st, "isCanUseMacAddress：" + isCanUseMacAddress());
        re.l(st, "isProgrammaticRecommend：" + isProgrammaticRecommend());
        re.l(st, "isCanUsePermissionRecordAudio：" + isCanUsePermissionRecordAudio());
        re.l(st, "---------  sdk 隐私设置 end ----");
    }

    private void l() {
        re.l(st, "---------  sdk 初始化信息 start ----");
        re.l(st, "isDebug：" + isDebug());
        re.l(st, "getClassName：" + getClassName());
        re.l(st, "getAppId：" + getAppId());
        re.l(st, "getAppName：" + getAppName());
        re.l(st, "getADNName：" + getADNName());
        re.l(st, "getAppKey：" + getAppKey());
        re.l(st, "getInitCallback：" + getInitCallback());
        re.l(st, "getAgeGroup：" + getAgeGroup());
        re.l(st, "isCustom：" + isCustom());
        re.l(st, "getCustomInitConfig：" + getCustomInitConfig());
        re.l(st, "getCustomInitMap：" + getCustomInitMap());
        re.l(st, "getCustomGMConfiguration：" + getCustomGMConfiguration());
        re.l(st, "getKsAdapterVersion：" + getKsAdapterVersion());
        re.l(st, "getGromoreVersion：" + getGromoreVersion());
        re.l(st, "getAdmobAdapterVersion：" + getAdmobAdapterVersion());
        re.l(st, "getBaiduAdapterVersion：" + getBaiduAdapterVersion());
        re.l(st, "getGdtAdapterVersion：" + getGdtAdapterVersion());
        re.l(st, "getKlevinAdapterVersion：" + getKlevinAdapterVersion());
        re.l(st, "getMintegralAdapterVersion：" + getMintegralAdapterVersion());
        re.l(st, "getSigmobAdapterVersion：" + getSigmobAdapterVersion());
        re.l(st, "getUnityAdapterVersion：" + getUnityAdapterVersion());
        re.l(st, "getMap：" + getInitAdnMap());
        re.l(st, "---------  sdk 初始化信息 end ----");
    }

    private void st() {
        l();
        k();
        ix();
    }

    public boolean appList() {
        ValueSet valueSet = this.l;
        if (valueSet != null) {
            return valueSet.booleanValue(8026);
        }
        return true;
    }

    public String getADNName() {
        return eb() ? this.ix.stringValue(8003) : "";
    }

    public String getAdapterManagerClassName() {
        ValueSet valueSet = this.ix;
        if (valueSet != null) {
            return valueSet.stringValue(8560);
        }
        return null;
    }

    public String getAdmobAdapterVersion() {
        ValueSet valueSet = this.ix;
        return valueSet != null ? valueSet.stringValue(8412) : "";
    }

    public int getAgeGroup() {
        if (eb()) {
            return this.ix.intValue(7);
        }
        return 0;
    }

    public String getAndroidId() {
        ValueSet valueSet = this.l;
        return valueSet != null ? valueSet.stringValue(8485) : "";
    }

    public String getAppId() {
        if (eb()) {
            return this.ix.stringValue(3);
        }
        return null;
    }

    public String getAppKey() {
        return eb() ? this.ix.stringValue(AVMDLDataLoader.KeyIsLiveWatchDurationThreshold) : "";
    }

    public List<String> getAppList() {
        Function<SparseArray<Object>, Object> st2;
        ValueSet valueSet = this.l;
        if (valueSet != null && (st2 = ix.st(valueSet.objectValue(8311, Object.class))) != null) {
            Object obj = st2 instanceof Supplier ? ((Supplier) st2).get() : null;
            if (obj instanceof SparseArray) {
                return (List) MediationValueUtil.objectValue(((SparseArray) obj).get(8476), List.class, null);
            }
        }
        return new LinkedList();
    }

    public String getAppName() {
        return eb() ? this.ix.stringValue(8) : "";
    }

    public String getBaiduAdapterVersion() {
        ValueSet valueSet = this.ix;
        return valueSet != null ? valueSet.stringValue(8413) : "";
    }

    public String getClassName() {
        return eb() ? this.ix.stringValue(AVMDLDataLoader.KeyIsLiveMobileUploadAllow) : "";
    }

    public Function getCustomGMConfiguration() {
        if (eb()) {
            return ix.st(this.ix.objectValue(8401, Object.class));
        }
        return null;
    }

    public MediationCustomInitConfig getCustomInitConfig() {
        if (eb()) {
            return (MediationCustomInitConfig) this.ix.objectValue(8099, MediationCustomInitConfig.class);
        }
        return null;
    }

    public ValueSet getCustomInitConfigValueSet() {
        if (eb()) {
            return l.st((SparseArray<Object>) this.ix.objectValue(8545, SparseArray.class)).ix();
        }
        return null;
    }

    public Map getCustomInitMap() {
        if (eb()) {
            return (Map) this.ix.objectValue(8400, Map.class);
        }
        return null;
    }

    public JSONObject getCustomLocalConfig() {
        ValueSet valueSet = this.k;
        if (valueSet != null) {
            return (JSONObject) valueSet.objectValue(8463, JSONObject.class);
        }
        return null;
    }

    public String getDevImei() {
        ValueSet valueSet = this.l;
        return valueSet != null ? valueSet.stringValue(8484) : "";
    }

    public List<String> getDevImeis() {
        Function<SparseArray<Object>, Object> st2;
        ValueSet valueSet = this.l;
        if (valueSet != null && (st2 = ix.st(valueSet.objectValue(8311, Object.class))) != null) {
            Object obj = st2 instanceof Supplier ? ((Supplier) st2).get() : null;
            if (obj instanceof SparseArray) {
                return (List) MediationValueUtil.objectValue(((SparseArray) obj).get(8477), List.class, null);
            }
        }
        return new LinkedList();
    }

    public String getDevOaid() {
        ValueSet valueSet = this.l;
        return valueSet != null ? valueSet.stringValue(8486) : "";
    }

    public String getGdtAdapterVersion() {
        ValueSet valueSet = this.ix;
        return valueSet != null ? valueSet.stringValue(8414) : "";
    }

    public String getGromoreVersion() {
        ValueSet valueSet = this.ix;
        return valueSet != null ? valueSet.stringValue(8411) : "";
    }

    public boolean getHttps() {
        ValueSet valueSet = this.k;
        if (valueSet != null) {
            return valueSet.booleanValue(8458);
        }
        return false;
    }

    public Map getInitAdnMap() {
        ValueSet valueSet = this.ix;
        return valueSet != null ? (Map) valueSet.objectValue(8425, Map.class) : new HashMap();
    }

    public Function getInitCallback() {
        if (eb()) {
            return ix.st(this.ix.objectValue(8300, Object.class));
        }
        return null;
    }

    public String getKlevinAdapterVersion() {
        ValueSet valueSet = this.ix;
        return valueSet != null ? valueSet.stringValue(8415) : "";
    }

    public String getKsAdapterVersion() {
        ValueSet valueSet = this.ix;
        return valueSet != null ? valueSet.stringValue(8410) : "";
    }

    public Map getLocalExtra() {
        ValueSet valueSet = this.k;
        return valueSet != null ? (Map) valueSet.objectValue(8462, Map.class) : new HashMap();
    }

    public IMediationLocation getLocation() {
        Function<SparseArray<Object>, Object> st2;
        ValueSet valueSet = this.l;
        if (valueSet != null && (st2 = ix.st(valueSet.objectValue(8312, Object.class))) != null) {
            Object obj = st2 instanceof Supplier ? ((Supplier) st2).get() : null;
            if (obj instanceof SparseArray) {
                SparseArray sparseArray = (SparseArray) obj;
                final double doubleValue = ((Double) MediationValueUtil.objectValue(sparseArray.get(8481), Double.class, Double.valueOf(0.0d))).doubleValue();
                final double doubleValue2 = ((Double) MediationValueUtil.objectValue(sparseArray.get(8482), Double.class, Double.valueOf(0.0d))).doubleValue();
                return new IMediationLocation() { // from class: com.bytedance.sdk.openadsdk.mediation.bridge.valueset.MediationInitConfig.1
                    @Override // com.bytedance.sdk.openadsdk.mediation.bridge.IMediationLocation
                    public double getLatitude() {
                        return doubleValue;
                    }

                    @Override // com.bytedance.sdk.openadsdk.mediation.bridge.IMediationLocation
                    public double getLongitude() {
                        return doubleValue2;
                    }
                };
            }
        }
        return null;
    }

    public String getMacAddress() {
        ValueSet valueSet = this.l;
        return valueSet != null ? valueSet.stringValue(8487) : "";
    }

    public Function getMediationConfigUserInfoForSegment() {
        ValueSet valueSet = this.k;
        if (valueSet != null) {
            return ix.st(valueSet.objectValue(8310, Object.class));
        }
        return null;
    }

    public String getMintegralAdapterVersion() {
        ValueSet valueSet = this.ix;
        return valueSet != null ? valueSet.stringValue(8416) : "";
    }

    public String getOpensdkVer() {
        ValueSet valueSet = this.k;
        return valueSet != null ? valueSet.stringValue(8464) : "";
    }

    public String getPublisherDid() {
        ValueSet valueSet = this.k;
        return valueSet != null ? valueSet.stringValue(8460) : "";
    }

    public String getSigmobAdapterVersion() {
        ValueSet valueSet = this.ix;
        return valueSet != null ? valueSet.stringValue(8417) : "";
    }

    public String getUnityAdapterVersion() {
        ValueSet valueSet = this.ix;
        return valueSet != null ? valueSet.stringValue(8418) : "";
    }

    public ValueSet getValueSet() {
        return this.ix;
    }

    public String getWxAppId() {
        ValueSet valueSet = this.k;
        return valueSet != null ? valueSet.stringValue(8459) : "";
    }

    public boolean isCanUseAndroidId() {
        ValueSet valueSet = this.l;
        if (valueSet != null) {
            return valueSet.booleanValue(8479);
        }
        return true;
    }

    public boolean isCanUseLocation() {
        ValueSet valueSet = this.l;
        if (valueSet != null) {
            return valueSet.booleanValue(8024);
        }
        return true;
    }

    public boolean isCanUseMacAddress() {
        return isCanUseWifiState();
    }

    public boolean isCanUseMessage() {
        ValueSet valueSet = this.l;
        if (valueSet != null) {
            return valueSet.booleanValue(8562);
        }
        return true;
    }

    public boolean isCanUseOaid() {
        Function<SparseArray<Object>, Object> st2;
        ValueSet valueSet = this.l;
        if (valueSet == null || (st2 = ix.st(valueSet.objectValue(8311, Object.class))) == null) {
            return true;
        }
        Object obj = st2 instanceof Supplier ? ((Supplier) st2).get() : null;
        if (obj instanceof SparseArray) {
            return ((Boolean) MediationValueUtil.objectValue(((SparseArray) obj).get(8478), Boolean.class, Boolean.FALSE)).booleanValue();
        }
        return true;
    }

    public boolean isCanUsePermissionRecordAudio() {
        ValueSet valueSet = this.l;
        if (valueSet != null) {
            return valueSet.booleanValue(8549);
        }
        return true;
    }

    public boolean isCanUsePhoneState() {
        ValueSet valueSet = this.l;
        if (valueSet != null) {
            return valueSet.booleanValue(8023);
        }
        return true;
    }

    public boolean isCanUseWifiState() {
        ValueSet valueSet = this.l;
        if (valueSet != null) {
            return valueSet.booleanValue(8480);
        }
        return true;
    }

    public boolean isCanUseWriteExternal() {
        ValueSet valueSet = this.l;
        if (valueSet != null) {
            return valueSet.booleanValue(8025);
        }
        return true;
    }

    public boolean isCustom() {
        if (eb()) {
            return this.ix.booleanValue(8098);
        }
        return false;
    }

    public boolean isDebug() {
        ValueSet valueSet = this.ix;
        if (valueSet != null) {
            return valueSet.booleanValue(1);
        }
        return false;
    }

    public boolean isLimitPersonalAds() {
        Function<SparseArray<Object>, Object> st2;
        ValueSet valueSet = this.l;
        if (valueSet == null || (st2 = ix.st(valueSet.objectValue(8311, Object.class))) == null) {
            return false;
        }
        Object obj = st2 instanceof Supplier ? ((Supplier) st2).get() : null;
        if (obj instanceof SparseArray) {
            return ((Boolean) MediationValueUtil.objectValue(((SparseArray) obj).get(8027), Boolean.class, Boolean.FALSE)).booleanValue();
        }
        return false;
    }

    public boolean isOpenAdnTest() {
        ValueSet valueSet = this.k;
        if (valueSet != null) {
            return valueSet.booleanValue(8461);
        }
        return false;
    }

    public boolean isProgrammaticRecommend() {
        Function<SparseArray<Object>, Object> st2;
        ValueSet valueSet = this.l;
        if (valueSet == null || (st2 = ix.st(valueSet.objectValue(8311, Object.class))) == null) {
            return true;
        }
        Object obj = st2 instanceof Supplier ? ((Supplier) st2).get() : null;
        if (obj instanceof SparseArray) {
            return ((Boolean) MediationValueUtil.objectValue(((SparseArray) obj).get(8028), Boolean.class, Boolean.FALSE)).booleanValue();
        }
        return true;
    }

    public boolean isSupportH265() {
        ValueSet valueSet = this.k;
        if (valueSet != null) {
            return valueSet.booleanValue(8466);
        }
        return false;
    }

    public boolean isSupportSplashZoomout() {
        ValueSet valueSet = this.k;
        if (valueSet != null) {
            return valueSet.booleanValue(8467);
        }
        return false;
    }

    public boolean isWxInstalled() {
        ValueSet valueSet = this.k;
        if (valueSet != null) {
            return valueSet.booleanValue(8465);
        }
        return false;
    }

    public void setMediationCustomControllerValueSet(ValueSet valueSet) {
        this.l = valueSet;
        k();
    }

    public Map<String, Object> userPrivacyConfig() {
        ValueSet valueSet = this.l;
        if (valueSet != null) {
            return (Map) valueSet.objectValue(8554, Map.class);
        }
        return null;
    }
}
