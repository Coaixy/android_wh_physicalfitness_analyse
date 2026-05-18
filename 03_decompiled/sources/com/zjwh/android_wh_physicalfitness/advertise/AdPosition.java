package com.zjwh.android_wh_physicalfitness.advertise;

import com.huawei.openalliance.ad.constant.ba;
import com.zjwh.android_wh_physicalfitness.statistics.TrackingItemId;
import com.zjwh.android_wh_physicalfitness.statistics.UMengHelper;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0019\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B7\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0002\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fR\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\fj\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001d¨\u0006\u001e"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/advertise/AdPosition;", "", "modeId", "", ba.S, "", "clickId", "exposureId", "umKey", "umValue", "(Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getClickId", "()Ljava/lang/String;", "getExposureId", "getModeId", "()I", "getRequestId", "getUmKey", "getUmValue", "SPLASH", "HOT_SPLASH", "INTERSTITIAL_HOME_INFORMATION", "INTERSTITIAL_HOME_REVERSE", "INTERSTITIAL_HOME_HOST", "INTERSTITIAL_RUN_RECORD", "RUN_RECORD_NATIVE_EXPRESS", "INTERSTITIAL_MINE", "HOME_NATIVE_EXPRESS", "GAME_VIDEO_AD", "TIANMU_SUSPEND_AD", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class AdPosition {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AdPosition[] $VALUES;

    @NotNull
    private final String clickId;

    @NotNull
    private final String exposureId;
    private final int modeId;

    @NotNull
    private final String requestId;

    @NotNull
    private final String umKey;

    @NotNull
    private final String umValue;
    public static final AdPosition SPLASH = new AdPosition("SPLASH", 0, 10000, TrackingItemId.SPLASH_REQUEST, TrackingItemId.SPLASH_CLICK, TrackingItemId.SPLASH_EXPOSURE, "", "");
    public static final AdPosition HOT_SPLASH = new AdPosition("HOT_SPLASH", 1, 10000, TrackingItemId.SPLASH_HOST_REQUEST, TrackingItemId.SPLASH_HOST_CLICK, TrackingItemId.SPLASH_HOST_EXPOSURE, "", "");
    public static final AdPosition INTERSTITIAL_HOME_INFORMATION = new AdPosition("INTERSTITIAL_HOME_INFORMATION", 2, 10010, TrackingItemId.HOME_AD_REQUEST, TrackingItemId.HOME_AD_CLICK, TrackingItemId.HOME_AD_EXPOSURE, UMengHelper.UMengKey.SY, UMengHelper.UMengValue.SY_TANK);
    public static final AdPosition INTERSTITIAL_HOME_REVERSE = new AdPosition("INTERSTITIAL_HOME_REVERSE", 3, 10010, TrackingItemId.HOME_AD_REQUEST_REVERSE, TrackingItemId.HOME_AD_CLICK_REVERSE, TrackingItemId.HOME_AD_EXPOSURE_REVERSE, "", "");
    public static final AdPosition INTERSTITIAL_HOME_HOST = new AdPosition("INTERSTITIAL_HOME_HOST", 4, 10010, TrackingItemId.HOME_AD_REQUEST_HOST, TrackingItemId.HOME_AD_CLICK_HOST, TrackingItemId.HOME_AD_EXPOSURE_HOST, "", "");
    public static final AdPosition INTERSTITIAL_RUN_RECORD = new AdPosition("INTERSTITIAL_RUN_RECORD", 5, 10010, TrackingItemId.RUN_RECORD_REQUEST, TrackingItemId.RUN_RECORD_CLICK, TrackingItemId.RUN_RECORD_EXPOSURE, UMengHelper.UMengKey.PB, UMengHelper.UMengValue.PB_TANK);
    public static final AdPosition RUN_RECORD_NATIVE_EXPRESS = new AdPosition("RUN_RECORD_NATIVE_EXPRESS", 6, 10010, "", "", "", "", "");
    public static final AdPosition INTERSTITIAL_MINE = new AdPosition("INTERSTITIAL_MINE", 7, 10010, "", "", "", "", "");
    public static final AdPosition HOME_NATIVE_EXPRESS = new AdPosition("HOME_NATIVE_EXPRESS", 8, 10010, "", "", "", "", "");
    public static final AdPosition GAME_VIDEO_AD = new AdPosition("GAME_VIDEO_AD", 9, 10010, "", "", "", "", "");
    public static final AdPosition TIANMU_SUSPEND_AD = new AdPosition("TIANMU_SUSPEND_AD", 10, 10010, "", "", "", "", "");

    private static final /* synthetic */ AdPosition[] $values() {
        return new AdPosition[]{SPLASH, HOT_SPLASH, INTERSTITIAL_HOME_INFORMATION, INTERSTITIAL_HOME_REVERSE, INTERSTITIAL_HOME_HOST, INTERSTITIAL_RUN_RECORD, RUN_RECORD_NATIVE_EXPRESS, INTERSTITIAL_MINE, HOME_NATIVE_EXPRESS, GAME_VIDEO_AD, TIANMU_SUSPEND_AD};
    }

    static {
        AdPosition[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private AdPosition(String str, int i, int i2, String str2, String str3, String str4, String str5, String str6) {
        this.modeId = i2;
        this.requestId = str2;
        this.clickId = str3;
        this.exposureId = str4;
        this.umKey = str5;
        this.umValue = str6;
    }

    @NotNull
    public static EnumEntries<AdPosition> getEntries() {
        return $ENTRIES;
    }

    public static AdPosition valueOf(String str) {
        return (AdPosition) Enum.valueOf(AdPosition.class, str);
    }

    public static AdPosition[] values() {
        return (AdPosition[]) $VALUES.clone();
    }

    @NotNull
    public final String getClickId() {
        return this.clickId;
    }

    @NotNull
    public final String getExposureId() {
        return this.exposureId;
    }

    public final int getModeId() {
        return this.modeId;
    }

    @NotNull
    public final String getRequestId() {
        return this.requestId;
    }

    @NotNull
    public final String getUmKey() {
        return this.umKey;
    }

    @NotNull
    public final String getUmValue() {
        return this.umValue;
    }
}
