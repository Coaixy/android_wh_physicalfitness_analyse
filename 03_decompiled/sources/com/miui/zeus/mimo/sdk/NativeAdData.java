package com.miui.zeus.mimo.sdk;

import java.util.List;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public interface NativeAdData {
    public static final String AD_ASSET_ORIENTATION_HORIZONTAL = ijiami_1011.s.s.s.d(new byte[]{13, 10, 16, 10, 66, 88, 15, 17, 83, 92}, "eebc87");
    public static final String AD_ASSET_ORIENTATION_VERTICAL = ijiami_1011.s.s.s.d(new byte[]{70, 85, 67, 71, 89, 1, 0, 9}, "00130b");
    public static final int AD_MATERIAL_GIF = 2;
    public static final int AD_MATERIAL_PIC = 1;
    public static final int AD_MATERIAL_VIDEO = 3;
    public static final int AD_STYLE_IMAGE_AND_VIDEO = 215;
    public static final int AD_STYLE_IMAGE_BIG = 211;
    public static final int AD_STYLE_IMAGE_GROUP = 213;
    public static final int AD_STYLE_IMAGE_SMALL = 212;
    public static final int AD_STYLE_VIDEO = 214;
    public static final int AD_TYPE_DOWNLOAD = 2;
    public static final int AD_TYPE_LINK = 1;

    String getAdMark();

    int getAdStyle();

    int getAdType();

    String getAppDeveloper();

    String getAppIntroduction();

    String getAppName();

    String getAppPermission();

    String getAppPrivacy();

    String getAppVersion();

    int getAssetHeight();

    String getAssetOrientation();

    int getAssetWidth();

    String getButtonText();

    String getDesc();

    long getDuration();

    String getIconUrl();

    long getId();

    List<String> getImageList();

    int getMaterialType();

    Map<String, Object> getMediaExtraInfo();

    String getPackageName();

    String getTitle();

    String getVideoUrl();
}
