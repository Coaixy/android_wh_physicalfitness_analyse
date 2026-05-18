package com.zjwh.android_wh_physicalfitness.entity;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tJ\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0016J>\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u001fJ\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020\u0003HÖ\u0001J\t\u0010$\u001a\u00020\u0005HÖ\u0001R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000e\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0010\"\u0004\b\u0014\u0010\u0012R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0019\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006%"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/AppealInfoBean;", "", "appealStatus", "", "verifier", "", "verifyInfo", "verifyTime", "", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)V", "getAppealStatus", "()Ljava/lang/Integer;", "setAppealStatus", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getVerifier", "()Ljava/lang/String;", "setVerifier", "(Ljava/lang/String;)V", "getVerifyInfo", "setVerifyInfo", "getVerifyTime", "()Ljava/lang/Long;", "setVerifyTime", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)Lcom/zjwh/android_wh_physicalfitness/entity/AppealInfoBean;", "equals", "", "other", "hashCode", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class AppealInfoBean {

    @Nullable
    private Integer appealStatus;

    @Nullable
    private String verifier;

    @Nullable
    private String verifyInfo;

    @Nullable
    private Long verifyTime;

    public AppealInfoBean() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ AppealInfoBean copy$default(AppealInfoBean appealInfoBean, Integer num, String str, String str2, Long l, int i, Object obj) {
        if ((i & 1) != 0) {
            num = appealInfoBean.appealStatus;
        }
        if ((i & 2) != 0) {
            str = appealInfoBean.verifier;
        }
        if ((i & 4) != 0) {
            str2 = appealInfoBean.verifyInfo;
        }
        if ((i & 8) != 0) {
            l = appealInfoBean.verifyTime;
        }
        return appealInfoBean.copy(num, str, str2, l);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final Integer getAppealStatus() {
        return this.appealStatus;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final String getVerifier() {
        return this.verifier;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final String getVerifyInfo() {
        return this.verifyInfo;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final Long getVerifyTime() {
        return this.verifyTime;
    }

    @NotNull
    public final AppealInfoBean copy(@Nullable Integer appealStatus, @Nullable String verifier, @Nullable String verifyInfo, @Nullable Long verifyTime) {
        return new AppealInfoBean(appealStatus, verifier, verifyInfo, verifyTime);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AppealInfoBean)) {
            return false;
        }
        AppealInfoBean appealInfoBean = (AppealInfoBean) other;
        return Intrinsics.areEqual(this.appealStatus, appealInfoBean.appealStatus) && Intrinsics.areEqual(this.verifier, appealInfoBean.verifier) && Intrinsics.areEqual(this.verifyInfo, appealInfoBean.verifyInfo) && Intrinsics.areEqual(this.verifyTime, appealInfoBean.verifyTime);
    }

    @Nullable
    public final Integer getAppealStatus() {
        return this.appealStatus;
    }

    @Nullable
    public final String getVerifier() {
        return this.verifier;
    }

    @Nullable
    public final String getVerifyInfo() {
        return this.verifyInfo;
    }

    @Nullable
    public final Long getVerifyTime() {
        return this.verifyTime;
    }

    public int hashCode() {
        Integer num = this.appealStatus;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.verifier;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.verifyInfo;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l = this.verifyTime;
        return hashCode3 + (l != null ? l.hashCode() : 0);
    }

    public final void setAppealStatus(@Nullable Integer num) {
        this.appealStatus = num;
    }

    public final void setVerifier(@Nullable String str) {
        this.verifier = str;
    }

    public final void setVerifyInfo(@Nullable String str) {
        this.verifyInfo = str;
    }

    public final void setVerifyTime(@Nullable Long l) {
        this.verifyTime = l;
    }

    @NotNull
    public String toString() {
        return "AppealInfoBean(appealStatus=" + this.appealStatus + ", verifier=" + this.verifier + ", verifyInfo=" + this.verifyInfo + ", verifyTime=" + this.verifyTime + ")";
    }

    public AppealInfoBean(@Nullable Integer num, @Nullable String str, @Nullable String str2, @Nullable Long l) {
        this.appealStatus = num;
        this.verifier = str;
        this.verifyInfo = str2;
        this.verifyTime = l;
    }

    public /* synthetic */ AppealInfoBean(Integer num, String str, String str2, Long l, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 0 : num, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? 0L : l);
    }
}
