package com.zjwh.android_wh_physicalfitness.utils.umeng;

import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.sina.weibo.BuildConfig;
import com.umeng.socialize.bean.SHARE_MEDIA;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u001b\b\u0002\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005J\b\u0010\b\u001a\u0004\u0018\u00010\u0003R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000j\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/umeng/Platform;", "", "thirdParty", "Lcom/umeng/socialize/bean/SHARE_MEDIA;", CommonConstant.ReqAccessTokenParam.PACKAGE_NAME, "", "(Ljava/lang/String;ILcom/umeng/socialize/bean/SHARE_MEDIA;Ljava/lang/String;)V", "getPackageName", "getThirdParty", "WECHAT", "CIRCLE", "QQ", "QZONE", "SINA", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class Platform {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ Platform[] $VALUES;

    @Nullable
    private final String packageName;

    @Nullable
    private final SHARE_MEDIA thirdParty;
    public static final Platform WECHAT = new Platform("WECHAT", 0, SHARE_MEDIA.WEIXIN, "com.tencent.mm");
    public static final Platform CIRCLE = new Platform("CIRCLE", 1, SHARE_MEDIA.WEIXIN_CIRCLE, "com.tencent.mm");
    public static final Platform QQ = new Platform("QQ", 2, SHARE_MEDIA.QQ, "com.tencent.mobileqq");
    public static final Platform QZONE = new Platform("QZONE", 3, SHARE_MEDIA.QZONE, "com.tencent.mobileqq");
    public static final Platform SINA = new Platform("SINA", 4, SHARE_MEDIA.SINA, BuildConfig.APPLICATION_ID);

    private static final /* synthetic */ Platform[] $values() {
        return new Platform[]{WECHAT, CIRCLE, QQ, QZONE, SINA};
    }

    static {
        Platform[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private Platform(String str, int i, SHARE_MEDIA share_media, String str2) {
        this.thirdParty = share_media;
        this.packageName = str2;
    }

    @NotNull
    public static EnumEntries<Platform> getEntries() {
        return $ENTRIES;
    }

    public static Platform valueOf(String str) {
        return (Platform) Enum.valueOf(Platform.class, str);
    }

    public static Platform[] values() {
        return (Platform[]) $VALUES.clone();
    }

    @Nullable
    public final String getPackageName() {
        return this.packageName;
    }

    @Nullable
    public final SHARE_MEDIA getThirdParty() {
        return this.thirdParty;
    }
}
