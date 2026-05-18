package com.yfanads.android.model;

import android.text.TextUtils;
import com.alipay.sdk.util.e;
import com.heytap.mcssdk.constant.b;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.umeng.ccg.a;
import com.yfanads.android.libs.net.UrlConst;
import com.yfanads.android.libs.thirdpart.gson.annotations.Expose;
import com.yfanads.android.libs.thirdpart.gson.annotations.SerializedName;
import com.yfanads.android.utils.YFAdsConst;
import com.yfanads.android.utils.YFLog;
import com.zjwh.android_wh_physicalfitness.statistics.UMengHelper;
import java.io.Serializable;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class SdkSupplier implements Serializable {

    @Expose
    @SerializedName("abID")
    private String abId;

    @Expose
    private String adId;
    private AdInfo adInfo;

    @Expose
    public int adType;
    private int cType;
    private long cacheTimeout;
    private Object custom;

    @Expose
    @SerializedName("ecpm")
    public long ecpm;
    private long flowTime;

    @Expose
    @SerializedName("gID")
    private String gId;

    @Expose
    public int index;
    private boolean isBidSuccess;
    private long lastLoadTime;

    @Expose
    @SerializedName("layerID")
    public String layerId;

    @Expose
    public NetworkDTO network;

    @Expose
    public int position;

    @Expose
    @SerializedName("rID")
    private String rId;
    private int refreshInterval;

    @Expose
    public long requestTimeout;

    @Expose
    @SerializedName("sID")
    private String sId;
    private long waterfallTime;
    private final AtomicInteger adStatus = new AtomicInteger(-1);
    private boolean isFromCache = false;
    private boolean isOverPrice = true;
    private long oldBEcpm = -1;

    public static class NetworkDTO implements Serializable {

        @Expose
        @SerializedName("networkID")
        public int networkId;

        @Expose
        public ParamDTO param;

        public static class ParamDTO implements Serializable {

            @Expose
            @SerializedName("appID")
            public String appId;

            @Expose
            @SerializedName(b.z)
            public String appKey;

            @Expose
            @SerializedName(b.A)
            public String appSecret;

            @Expose
            @SerializedName(a.i)
            public TemplateConf cfg;

            @Expose
            @SerializedName("headBidding")
            public int headBidding;

            @Expose
            @SerializedName("potID")
            public String potId;

            @Expose
            @SerializedName("renderID")
            public int renderId;

            @Expose
            @SerializedName("tpid")
            public String tpId;

            @Expose
            @SerializedName("wxAppID")
            public String wxAppId;
        }
    }

    private String adStatus() {
        int i = this.adStatus.get();
        return i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? "default" : UMengHelper.UMengValue.EXPOSURE : "timeOut" : "startShow" : e.f2397a : "success" : "loading";
    }

    private String getPoId() {
        NetworkDTO.ParamDTO paramDTO;
        NetworkDTO networkDTO = this.network;
        return (networkDTO == null || (paramDTO = networkDTO.param) == null) ? "" : paramDTO.potId;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        SdkSupplier sdkSupplier = (SdkSupplier) obj;
        String potId = getPotId();
        return !TextUtils.isEmpty(potId) && potId.equals(sdkSupplier.getPotId());
    }

    public String getAdId() {
        return this.adId;
    }

    public AdInfo getAdInfo() {
        return this.adInfo;
    }

    public int getAdStatus() {
        return this.adStatus.get();
    }

    public String getAdnAdId() {
        return getPoId();
    }

    public String getAdnAppId() {
        NetworkDTO.ParamDTO paramDTO;
        NetworkDTO networkDTO = this.network;
        return (networkDTO == null || (paramDTO = networkDTO.param) == null) ? "" : paramDTO.appId;
    }

    public String getAdnId() {
        NetworkDTO networkDTO = this.network;
        return networkDTO != null ? String.valueOf(networkDTO.networkId) : "";
    }

    public int getAdnIdValue() {
        NetworkDTO networkDTO = this.network;
        if (networkDTO != null) {
            return networkDTO.networkId;
        }
        return -1;
    }

    public String getAppId() {
        NetworkDTO.ParamDTO paramDTO;
        NetworkDTO networkDTO = this.network;
        return (networkDTO == null || (paramDTO = networkDTO.param) == null) ? "" : paramDTO.appId;
    }

    public int getCType() {
        return this.cType;
    }

    public int getChannel() {
        NetworkDTO networkDTO = this.network;
        if (networkDTO != null) {
            return networkDTO.networkId;
        }
        return -1;
    }

    public Object getCustom() {
        return this.custom;
    }

    public long getFlowTime() {
        return this.flowTime;
    }

    public long getOldBEcpm() {
        return this.oldBEcpm;
    }

    public String getPotId() {
        NetworkDTO.ParamDTO paramDTO;
        NetworkDTO networkDTO = this.network;
        return (networkDTO == null || (paramDTO = networkDTO.param) == null) ? "" : paramDTO.potId;
    }

    public int getRefreshInterval() {
        return this.refreshInterval;
    }

    public int getRenderId(int i) {
        NetworkDTO.ParamDTO paramDTO;
        NetworkDTO networkDTO = this.network;
        return (networkDTO == null || (paramDTO = networkDTO.param) == null) ? i : paramDTO.renderId;
    }

    public void getReport(EventData eventData) {
        if (eventData == null) {
            return;
        }
        eventData.sId = this.sId;
        eventData.abId = this.abId;
        eventData.gId = this.gId;
        eventData.adId = this.adId;
        eventData.aType = this.adType;
        eventData.lId = this.layerId;
        eventData.rId = this.rId;
        NetworkDTO networkDTO = this.network;
        if (networkDTO != null) {
            eventData.adnId = networkDTO.networkId;
            NetworkDTO.ParamDTO paramDTO = networkDTO.param;
            if (paramDTO != null) {
                eventData.adnAdId = paramDTO.potId;
                eventData.adnAppId = paramDTO.appId;
                eventData.isBid = paramDTO.headBidding;
            }
        }
        eventData.ecpm = this.ecpm;
    }

    public String getReqId() {
        return this.rId;
    }

    public String getSessionId() {
        return this.sId;
    }

    public String getSourceByLog() {
        return YFAdsConst.getSource(this.network.networkId);
    }

    public TemplateConf getTemplateConf() {
        NetworkDTO.ParamDTO paramDTO;
        NetworkDTO networkDTO = this.network;
        if (networkDTO == null || (paramDTO = networkDTO.param) == null) {
            return null;
        }
        return paramDTO.cfg;
    }

    public String getTemplateKey(String str) {
        NetworkDTO.ParamDTO paramDTO;
        NetworkDTO networkDTO = this.network;
        return (networkDTO == null || (paramDTO = networkDTO.param) == null) ? str : paramDTO.tpId;
    }

    public long getWaterfallTime() {
        return this.waterfallTime;
    }

    public String getWxAppId() {
        NetworkDTO.ParamDTO paramDTO;
        NetworkDTO networkDTO = this.network;
        return (networkDTO == null || (paramDTO = networkDTO.param) == null) ? "" : paramDTO.wxAppId;
    }

    public boolean hasNoLastLoadTime() {
        return this.lastLoadTime <= 0;
    }

    public int hashCode() {
        String potId = getPotId();
        return TextUtils.isEmpty(potId) ? super.hashCode() : potId.hashCode() + 527;
    }

    public void initKeys(String str, String str2, String str3, String str4, String str5) {
        this.adId = str;
        this.sId = str2;
        this.abId = str3;
        this.gId = str4;
        this.rId = str5;
        this.flowTime = System.currentTimeMillis();
    }

    public boolean isAdStatus(int i) {
        return this.adStatus.get() == i;
    }

    public boolean isBanner() {
        return this.adType == YFAdType.BANNER.getType() && getRenderId(1) == 1;
    }

    public boolean isBidSuccess() {
        return this.isBidSuccess;
    }

    public boolean isBidding() {
        NetworkDTO.ParamDTO paramDTO;
        NetworkDTO networkDTO = this.network;
        return (networkDTO == null || (paramDTO = networkDTO.param) == null || paramDTO.headBidding != 1) ? false : true;
    }

    public boolean isCacheExpires() {
        return System.currentTimeMillis() - this.lastLoadTime > this.cacheTimeout;
    }

    public boolean isControlClickChannel() {
        int i;
        NetworkDTO networkDTO = this.network;
        return networkDTO != null && ((i = networkDTO.networkId) == 12 || i == 1 || i == 11 || i == 2 || i == 3 || i == 4 || i == 9);
    }

    public boolean isDevelop() {
        return this.adType == YFAdType.NATIV.getType() && getRenderId(1) == 3;
    }

    public boolean isFromCache() {
        return this.isFromCache;
    }

    public boolean isInterNative() {
        YFLog.debug("isInterNative cType: " + this.cType + " renderId: " + getRenderId(1));
        return this.cType == YFAdType.INTR.getType() && getRenderId(1) == 2;
    }

    public boolean isLoadFailed() {
        return this.adStatus.get() == 2;
    }

    public boolean isLoadSuccess() {
        return this.adStatus.get() == 1;
    }

    public boolean isLoading() {
        return this.adStatus.get() == 0;
    }

    public boolean isMute() {
        return isMuted();
    }

    public boolean isMuted() {
        return getTemplateConf() == null || getTemplateConf().vm == 1;
    }

    public boolean isNative() {
        return this.adType == YFAdType.NATIV.getType() && getRenderId(1) == 2;
    }

    public boolean isOverPrice() {
        return this.isOverPrice;
    }

    public boolean isShakeAction() {
        TemplateConf templateConf = getTemplateConf();
        if (templateConf == null) {
            return false;
        }
        int i = templateConf.is;
        return i == 2 || i == 3;
    }

    public boolean isTemplate() {
        return this.adType == YFAdType.NATIV.getType() && getRenderId(1) == 1;
    }

    public boolean isTimeOut() {
        return this.adStatus.get() == 4;
    }

    public boolean isTwistAction() {
        TemplateConf templateConf = getTemplateConf();
        if (templateConf == null) {
            return false;
        }
        int i = templateConf.is;
        return i == 4 || i == 5;
    }

    public void setAdInfo(AdInfo adInfo) {
        this.adInfo = adInfo;
    }

    public void setAdStatus(int i) {
        this.adStatus.set(i);
    }

    public void setBidSuccess(boolean z) {
        this.isBidSuccess = z;
    }

    public void setCType(int i) {
        this.cType = i;
    }

    public void setCacheTimeout(long j) {
        this.cacheTimeout = j;
    }

    public void setCustom(Object obj) {
        this.custom = obj;
    }

    public void setEcpm(long j, long j2) {
        if (this.oldBEcpm == -1) {
            this.oldBEcpm = j;
        }
        this.ecpm = j2;
        long j3 = this.oldBEcpm;
        this.isOverPrice = j3 <= 0 || j3 <= j2;
    }

    public void setFlowTime() {
        this.flowTime = System.currentTimeMillis();
    }

    public void setFromCache(boolean z) {
        this.isFromCache = z;
    }

    public void setRefreshInterval(int i) {
        this.refreshInterval = i;
    }

    public void setReqId(String str) {
        this.rId = str;
    }

    public void setWaterfallTime() {
        this.waterfallTime = System.currentTimeMillis();
    }

    public String toShortString() {
        String str;
        boolean isBidding = isBidding();
        StringBuilder sb = new StringBuilder();
        if (isBidding) {
            str = "";
        } else {
            str = "ps_" + this.position;
        }
        sb.append(str);
        sb.append("|i_");
        sb.append(this.index);
        sb.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
        sb.append(getSourceByLog());
        sb.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
        sb.append(getPoId());
        sb.append("|b_");
        sb.append(isBidding());
        sb.append("|p_");
        sb.append(this.ecpm);
        sb.append("-");
        sb.append(this.oldBEcpm);
        sb.append("|rid_");
        sb.append(this.rId);
        return sb.toString();
    }

    public String toString() {
        String str;
        String str2;
        AdInfo adInfo;
        boolean isBidding = isBidding();
        StringBuilder sb = new StringBuilder();
        Object obj = "";
        if (isBidding) {
            str = "";
        } else {
            str = "ps_" + this.position;
        }
        sb.append(str);
        sb.append("|i_");
        sb.append(this.index);
        sb.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
        sb.append(getSourceByLog());
        sb.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
        sb.append(getPoId());
        sb.append("|b_");
        sb.append(isBidding);
        sb.append("|c_");
        sb.append(this.isFromCache);
        sb.append("|p_");
        sb.append(this.ecpm);
        if (isBidding) {
            str2 = "-" + this.oldBEcpm;
        } else {
            str2 = "";
        }
        sb.append(str2);
        if (UrlConst.isTestEnv() && (adInfo = this.adInfo) != null) {
            obj = adInfo;
        }
        sb.append(obj);
        return sb.toString();
    }

    public void updLastLoadTime() {
        this.lastLoadTime = System.currentTimeMillis();
    }

    public void updateData(String str) {
        setWaterfallTime();
        setFlowTime();
        this.rId = str;
    }
}
