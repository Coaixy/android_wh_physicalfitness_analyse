package com.zjwh.android_wh_physicalfitness.entity.sport;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/sport/ActivityRankBeen;", "", "iconUrl", "", "linkUrl", "linkText", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getIconUrl", "()Ljava/lang/String;", "getLinkText", "getLinkUrl", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class ActivityRankBeen {

    @Nullable
    private final String iconUrl;

    @Nullable
    private final String linkText;

    @Nullable
    private final String linkUrl;

    public ActivityRankBeen(@Nullable String str, @Nullable String str2, @Nullable String str3) {
        this.iconUrl = str;
        this.linkUrl = str2;
        this.linkText = str3;
    }

    public static /* synthetic */ ActivityRankBeen copy$default(ActivityRankBeen activityRankBeen, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = activityRankBeen.iconUrl;
        }
        if ((i & 2) != 0) {
            str2 = activityRankBeen.linkUrl;
        }
        if ((i & 4) != 0) {
            str3 = activityRankBeen.linkText;
        }
        return activityRankBeen.copy(str, str2, str3);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final String getIconUrl() {
        return this.iconUrl;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final String getLinkUrl() {
        return this.linkUrl;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final String getLinkText() {
        return this.linkText;
    }

    @NotNull
    public final ActivityRankBeen copy(@Nullable String iconUrl, @Nullable String linkUrl, @Nullable String linkText) {
        return new ActivityRankBeen(iconUrl, linkUrl, linkText);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ActivityRankBeen)) {
            return false;
        }
        ActivityRankBeen activityRankBeen = (ActivityRankBeen) other;
        return Intrinsics.areEqual(this.iconUrl, activityRankBeen.iconUrl) && Intrinsics.areEqual(this.linkUrl, activityRankBeen.linkUrl) && Intrinsics.areEqual(this.linkText, activityRankBeen.linkText);
    }

    @Nullable
    public final String getIconUrl() {
        return this.iconUrl;
    }

    @Nullable
    public final String getLinkText() {
        return this.linkText;
    }

    @Nullable
    public final String getLinkUrl() {
        return this.linkUrl;
    }

    public int hashCode() {
        String str = this.iconUrl;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.linkUrl;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.linkText;
        return hashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ActivityRankBeen(iconUrl=" + this.iconUrl + ", linkUrl=" + this.linkUrl + ", linkText=" + this.linkText + ")";
    }
}
