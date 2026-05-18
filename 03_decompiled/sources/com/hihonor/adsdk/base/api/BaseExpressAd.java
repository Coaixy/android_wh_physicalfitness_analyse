package com.hihonor.adsdk.base.api;

import android.view.View;
import androidx.annotation.Keep;
import com.hihonor.adsdk.base.bean.Style;
import com.hihonor.adsdk.base.bean.TrackUrl;
import com.hihonor.adsdk.base.callback.AdListener;
import com.hihonor.adsdk.base.callback.DislikeItemClickListener;
import java.util.List;

@Keep
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public interface BaseExpressAd {
    @Keep
    int getAdFlag();

    @Keep
    String getAdId();

    @Keep
    AdListener getAdListener();

    @Keep
    int getAdSpecTemplateType();

    @Keep
    int getAdType();

    String getAdnId();

    String getAdnType();

    @Keep
    String getAppIntro();

    @Keep
    String getAppPackage();

    @Keep
    String getAppVersion();

    @Keep
    String getBrand();

    String getButtonText();

    @Keep
    String getChannelInfo();

    @Keep
    int getCloseFlag();

    @Keep
    int getCreativeTemplateId();

    int getDataType();

    @Keep
    int getDetailPageOpenMode();

    @Keep
    String getDeveloperName();

    String getDpPackageName();

    long getEcpm();

    View getExpressAdView();

    @Keep
    String getExtraJson();

    @Keep
    String getHomePage();

    @Keep
    List<String> getImages();

    @Keep
    int getImgHeight();

    @Keep
    int getImgWidth();

    @Keep
    List<Integer> getIncentivePoints();

    @Keep
    int getInstallPkgType();

    @Keep
    int getInteractType();

    @Keep
    String getIntroUrl();

    int getItemPosition();

    @Keep
    String getLandingPageUrl();

    int getLevel();

    @Keep
    String getLogo();

    @Keep
    String getPermissionsUrl();

    String getPkgSign();

    @Keep
    long getPkgSizeBytes();

    @Keep
    int getPkgType();

    @Keep
    String getPrivacyAgreementUrl();

    @Keep
    int getPromotionPurpose();

    @Keep
    float getProportion();

    @Keep
    String getRequestId();

    @Keep
    int getSequence();

    @Keep
    String getStoreChannel();

    @Keep
    Style getStyle();

    @Keep
    String getSubChannel();

    @Keep
    int getSubType();

    String getTemplateId();

    @Keep
    String getTitle();

    @Keep
    TrackUrl getTrackUrl();

    String getUnInstallFilter();

    long getUseTime();

    boolean isDownload();

    void release();

    void sendLossNotification(long j, int i, String str);

    void sendWinNotification(long j);

    void setAdListener(AdListener adListener);

    void setAdnId(String str);

    void setDislikeClickListener(DislikeItemClickListener dislikeItemClickListener);

    void setItemPosition(int i);

    void setLevel(int i);

    void setRenderType(int i);

    void setUseTime(long j);

    void unUseAd(int i, String str);
}
