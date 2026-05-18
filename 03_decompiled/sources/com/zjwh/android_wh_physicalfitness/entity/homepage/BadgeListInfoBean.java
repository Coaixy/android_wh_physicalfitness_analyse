package com.zjwh.android_wh_physicalfitness.entity.homepage;

import com.huawei.openalliance.ad.constant.ba;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0003¢\u0006\u0002\u0010\u000bJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003JE\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001J\t\u0010 \u001a\u00020\u0007HÖ\u0001R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012¨\u0006!"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/homepage/BadgeListInfoBean;", "", "id", "", ba.r, "", "badgeId", "", "badgeCategory", "earnedTime", "badgeType", "(IJLjava/lang/String;IJI)V", "getBadgeCategory", "()I", "getBadgeId", "()Ljava/lang/String;", "getBadgeType", "getEarnedTime", "()J", "getId", "getUserId", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class BadgeListInfoBean {
    private final int badgeCategory;

    @NotNull
    private final String badgeId;
    private final int badgeType;
    private final long earnedTime;
    private final int id;
    private final long userId;

    public BadgeListInfoBean(int i, long j, @NotNull String badgeId, int i2, long j2, int i3) {
        Intrinsics.checkNotNullParameter(badgeId, "badgeId");
        this.id = i;
        this.userId = j;
        this.badgeId = badgeId;
        this.badgeCategory = i2;
        this.earnedTime = j2;
        this.badgeType = i3;
    }

    /* renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final long getUserId() {
        return this.userId;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getBadgeId() {
        return this.badgeId;
    }

    /* renamed from: component4, reason: from getter */
    public final int getBadgeCategory() {
        return this.badgeCategory;
    }

    /* renamed from: component5, reason: from getter */
    public final long getEarnedTime() {
        return this.earnedTime;
    }

    /* renamed from: component6, reason: from getter */
    public final int getBadgeType() {
        return this.badgeType;
    }

    @NotNull
    public final BadgeListInfoBean copy(int id, long userId, @NotNull String badgeId, int badgeCategory, long earnedTime, int badgeType) {
        Intrinsics.checkNotNullParameter(badgeId, "badgeId");
        return new BadgeListInfoBean(id, userId, badgeId, badgeCategory, earnedTime, badgeType);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BadgeListInfoBean)) {
            return false;
        }
        BadgeListInfoBean badgeListInfoBean = (BadgeListInfoBean) other;
        return this.id == badgeListInfoBean.id && this.userId == badgeListInfoBean.userId && Intrinsics.areEqual(this.badgeId, badgeListInfoBean.badgeId) && this.badgeCategory == badgeListInfoBean.badgeCategory && this.earnedTime == badgeListInfoBean.earnedTime && this.badgeType == badgeListInfoBean.badgeType;
    }

    public final int getBadgeCategory() {
        return this.badgeCategory;
    }

    @NotNull
    public final String getBadgeId() {
        return this.badgeId;
    }

    public final int getBadgeType() {
        return this.badgeType;
    }

    public final long getEarnedTime() {
        return this.earnedTime;
    }

    public final int getId() {
        return this.id;
    }

    public final long getUserId() {
        return this.userId;
    }

    public int hashCode() {
        return (((((((((Integer.hashCode(this.id) * 31) + Long.hashCode(this.userId)) * 31) + this.badgeId.hashCode()) * 31) + Integer.hashCode(this.badgeCategory)) * 31) + Long.hashCode(this.earnedTime)) * 31) + Integer.hashCode(this.badgeType);
    }

    @NotNull
    public String toString() {
        return "BadgeListInfoBean(id=" + this.id + ", userId=" + this.userId + ", badgeId=" + this.badgeId + ", badgeCategory=" + this.badgeCategory + ", earnedTime=" + this.earnedTime + ", badgeType=" + this.badgeType + ")";
    }
}
