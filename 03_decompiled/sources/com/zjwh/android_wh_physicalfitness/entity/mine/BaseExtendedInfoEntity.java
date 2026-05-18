package com.zjwh.android_wh_physicalfitness.entity.mine;

import com.huawei.openalliance.ad.constant.br;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b<\b\u0086\b\u0018\u00002\u00020\u0001B\u00ad\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0006\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0006\u0012\u0006\u0010\u0011\u001a\u00020\u0006\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0015\u001a\u00020\u0003\u0012\u0006\u0010\u0016\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0018\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0018¢\u0006\u0002\u0010\u001aJ\t\u0010:\u001a\u00020\u0003HÆ\u0003J\t\u0010;\u001a\u00020\u0006HÆ\u0003J\t\u0010<\u001a\u00020\u0003HÆ\u0003J\t\u0010=\u001a\u00020\u0003HÆ\u0003J\t\u0010>\u001a\u00020\u0006HÆ\u0003J\t\u0010?\u001a\u00020\u0006HÆ\u0003J\t\u0010@\u001a\u00020\u0013HÆ\u0003J\u0010\u0010A\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001cJ\t\u0010B\u001a\u00020\u0003HÆ\u0003J\t\u0010C\u001a\u00020\u0013HÆ\u0003J\t\u0010D\u001a\u00020\u0018HÆ\u0003J\t\u0010E\u001a\u00020\u0003HÆ\u0003J\t\u0010F\u001a\u00020\u0018HÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010H\u001a\u00020\u0003HÆ\u0003J\t\u0010I\u001a\u00020\u0003HÆ\u0003J\t\u0010J\u001a\u00020\u0006HÆ\u0003J\t\u0010K\u001a\u00020\u0006HÆ\u0003J\t\u0010L\u001a\u00020\u0003HÆ\u0003J\t\u0010M\u001a\u00020\u0003HÆ\u0003JÚ\u0001\u0010N\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00062\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00062\b\b\u0002\u0010\u0011\u001a\u00020\u00062\b\b\u0002\u0010\u0012\u001a\u00020\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0015\u001a\u00020\u00032\b\b\u0002\u0010\u0016\u001a\u00020\u00132\b\b\u0002\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u0018HÆ\u0001¢\u0006\u0002\u0010OJ\u0013\u0010P\u001a\u00020\u00132\b\u0010Q\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010R\u001a\u00020\u0003HÖ\u0001J\t\u0010S\u001a\u00020\u0006HÖ\u0001R\u0015\u0010\u0014\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001d\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u0019\u001a\u00020\u0018¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u001f\"\u0004\b#\u0010$R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u001f\"\u0004\b(\u0010$R\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u001f\"\u0004\b*\u0010$R\u0011\u0010\t\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b+\u0010&R\u0011\u0010\n\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b,\u0010&R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u001fR\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\u001fR\u0011\u0010\r\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b/\u0010&R\u001a\u0010\u000e\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010\u001f\"\u0004\b1\u0010$R\u0011\u0010\u0016\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b4\u0010\u001fR\u0011\u0010\u0010\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b5\u0010&R\u0011\u0010\u0011\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b6\u0010&R\u0011\u0010\u0017\u001a\u00020\u0018¢\u0006\b\n\u0000\u001a\u0004\b7\u0010!R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b8\u00103R\u0011\u0010\u0015\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b9\u0010\u001f¨\u0006T"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/mine/BaseExtendedInfoEntity;", "", "continueDays", "", "fansNum", "headPendantUrl", "", "interestNum", "interestStatus", "invitationCopy", "invitationLink", "inviteId", "inviteStatus", "logo", "praiseNum", "rank", "rankName", "signinState", "talent", "", "accountBinding", "totalTimes", "privilegeUser", "startTime", "", br.f.h, "(IILjava/lang/String;IILjava/lang/String;Ljava/lang/String;IILjava/lang/String;IILjava/lang/String;Ljava/lang/String;ZLjava/lang/Integer;IZJJ)V", "getAccountBinding", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getContinueDays", "()I", "getEndTime", "()J", "getFansNum", "setFansNum", "(I)V", "getHeadPendantUrl", "()Ljava/lang/String;", "getInterestNum", "setInterestNum", "getInterestStatus", "setInterestStatus", "getInvitationCopy", "getInvitationLink", "getInviteId", "getInviteStatus", "getLogo", "getPraiseNum", "setPraiseNum", "getPrivilegeUser", "()Z", "getRank", "getRankName", "getSigninState", "getStartTime", "getTalent", "getTotalTimes", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(IILjava/lang/String;IILjava/lang/String;Ljava/lang/String;IILjava/lang/String;IILjava/lang/String;Ljava/lang/String;ZLjava/lang/Integer;IZJJ)Lcom/zjwh/android_wh_physicalfitness/entity/mine/BaseExtendedInfoEntity;", "equals", "other", "hashCode", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class BaseExtendedInfoEntity {

    @Nullable
    private final Integer accountBinding;
    private final int continueDays;
    private final long endTime;
    private int fansNum;

    @Nullable
    private final String headPendantUrl;
    private int interestNum;
    private int interestStatus;

    @NotNull
    private final String invitationCopy;

    @NotNull
    private final String invitationLink;
    private final int inviteId;
    private final int inviteStatus;

    @NotNull
    private final String logo;
    private int praiseNum;
    private final boolean privilegeUser;
    private final int rank;

    @NotNull
    private final String rankName;

    @NotNull
    private final String signinState;
    private final long startTime;
    private final boolean talent;
    private final int totalTimes;

    public BaseExtendedInfoEntity(int i, int i2, @Nullable String str, int i3, int i4, @NotNull String invitationCopy, @NotNull String invitationLink, int i5, int i6, @NotNull String logo, int i7, int i8, @NotNull String rankName, @NotNull String signinState, boolean z, @Nullable Integer num, int i9, boolean z2, long j, long j2) {
        Intrinsics.checkNotNullParameter(invitationCopy, "invitationCopy");
        Intrinsics.checkNotNullParameter(invitationLink, "invitationLink");
        Intrinsics.checkNotNullParameter(logo, "logo");
        Intrinsics.checkNotNullParameter(rankName, "rankName");
        Intrinsics.checkNotNullParameter(signinState, "signinState");
        this.continueDays = i;
        this.fansNum = i2;
        this.headPendantUrl = str;
        this.interestNum = i3;
        this.interestStatus = i4;
        this.invitationCopy = invitationCopy;
        this.invitationLink = invitationLink;
        this.inviteId = i5;
        this.inviteStatus = i6;
        this.logo = logo;
        this.praiseNum = i7;
        this.rank = i8;
        this.rankName = rankName;
        this.signinState = signinState;
        this.talent = z;
        this.accountBinding = num;
        this.totalTimes = i9;
        this.privilegeUser = z2;
        this.startTime = j;
        this.endTime = j2;
    }

    /* renamed from: component1, reason: from getter */
    public final int getContinueDays() {
        return this.continueDays;
    }

    @NotNull
    /* renamed from: component10, reason: from getter */
    public final String getLogo() {
        return this.logo;
    }

    /* renamed from: component11, reason: from getter */
    public final int getPraiseNum() {
        return this.praiseNum;
    }

    /* renamed from: component12, reason: from getter */
    public final int getRank() {
        return this.rank;
    }

    @NotNull
    /* renamed from: component13, reason: from getter */
    public final String getRankName() {
        return this.rankName;
    }

    @NotNull
    /* renamed from: component14, reason: from getter */
    public final String getSigninState() {
        return this.signinState;
    }

    /* renamed from: component15, reason: from getter */
    public final boolean getTalent() {
        return this.talent;
    }

    @Nullable
    /* renamed from: component16, reason: from getter */
    public final Integer getAccountBinding() {
        return this.accountBinding;
    }

    /* renamed from: component17, reason: from getter */
    public final int getTotalTimes() {
        return this.totalTimes;
    }

    /* renamed from: component18, reason: from getter */
    public final boolean getPrivilegeUser() {
        return this.privilegeUser;
    }

    /* renamed from: component19, reason: from getter */
    public final long getStartTime() {
        return this.startTime;
    }

    /* renamed from: component2, reason: from getter */
    public final int getFansNum() {
        return this.fansNum;
    }

    /* renamed from: component20, reason: from getter */
    public final long getEndTime() {
        return this.endTime;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final String getHeadPendantUrl() {
        return this.headPendantUrl;
    }

    /* renamed from: component4, reason: from getter */
    public final int getInterestNum() {
        return this.interestNum;
    }

    /* renamed from: component5, reason: from getter */
    public final int getInterestStatus() {
        return this.interestStatus;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final String getInvitationCopy() {
        return this.invitationCopy;
    }

    @NotNull
    /* renamed from: component7, reason: from getter */
    public final String getInvitationLink() {
        return this.invitationLink;
    }

    /* renamed from: component8, reason: from getter */
    public final int getInviteId() {
        return this.inviteId;
    }

    /* renamed from: component9, reason: from getter */
    public final int getInviteStatus() {
        return this.inviteStatus;
    }

    @NotNull
    public final BaseExtendedInfoEntity copy(int continueDays, int fansNum, @Nullable String headPendantUrl, int interestNum, int interestStatus, @NotNull String invitationCopy, @NotNull String invitationLink, int inviteId, int inviteStatus, @NotNull String logo, int praiseNum, int rank, @NotNull String rankName, @NotNull String signinState, boolean talent, @Nullable Integer accountBinding, int totalTimes, boolean privilegeUser, long startTime, long endTime) {
        Intrinsics.checkNotNullParameter(invitationCopy, "invitationCopy");
        Intrinsics.checkNotNullParameter(invitationLink, "invitationLink");
        Intrinsics.checkNotNullParameter(logo, "logo");
        Intrinsics.checkNotNullParameter(rankName, "rankName");
        Intrinsics.checkNotNullParameter(signinState, "signinState");
        return new BaseExtendedInfoEntity(continueDays, fansNum, headPendantUrl, interestNum, interestStatus, invitationCopy, invitationLink, inviteId, inviteStatus, logo, praiseNum, rank, rankName, signinState, talent, accountBinding, totalTimes, privilegeUser, startTime, endTime);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BaseExtendedInfoEntity)) {
            return false;
        }
        BaseExtendedInfoEntity baseExtendedInfoEntity = (BaseExtendedInfoEntity) other;
        return this.continueDays == baseExtendedInfoEntity.continueDays && this.fansNum == baseExtendedInfoEntity.fansNum && Intrinsics.areEqual(this.headPendantUrl, baseExtendedInfoEntity.headPendantUrl) && this.interestNum == baseExtendedInfoEntity.interestNum && this.interestStatus == baseExtendedInfoEntity.interestStatus && Intrinsics.areEqual(this.invitationCopy, baseExtendedInfoEntity.invitationCopy) && Intrinsics.areEqual(this.invitationLink, baseExtendedInfoEntity.invitationLink) && this.inviteId == baseExtendedInfoEntity.inviteId && this.inviteStatus == baseExtendedInfoEntity.inviteStatus && Intrinsics.areEqual(this.logo, baseExtendedInfoEntity.logo) && this.praiseNum == baseExtendedInfoEntity.praiseNum && this.rank == baseExtendedInfoEntity.rank && Intrinsics.areEqual(this.rankName, baseExtendedInfoEntity.rankName) && Intrinsics.areEqual(this.signinState, baseExtendedInfoEntity.signinState) && this.talent == baseExtendedInfoEntity.talent && Intrinsics.areEqual(this.accountBinding, baseExtendedInfoEntity.accountBinding) && this.totalTimes == baseExtendedInfoEntity.totalTimes && this.privilegeUser == baseExtendedInfoEntity.privilegeUser && this.startTime == baseExtendedInfoEntity.startTime && this.endTime == baseExtendedInfoEntity.endTime;
    }

    @Nullable
    public final Integer getAccountBinding() {
        return this.accountBinding;
    }

    public final int getContinueDays() {
        return this.continueDays;
    }

    public final long getEndTime() {
        return this.endTime;
    }

    public final int getFansNum() {
        return this.fansNum;
    }

    @Nullable
    public final String getHeadPendantUrl() {
        return this.headPendantUrl;
    }

    public final int getInterestNum() {
        return this.interestNum;
    }

    public final int getInterestStatus() {
        return this.interestStatus;
    }

    @NotNull
    public final String getInvitationCopy() {
        return this.invitationCopy;
    }

    @NotNull
    public final String getInvitationLink() {
        return this.invitationLink;
    }

    public final int getInviteId() {
        return this.inviteId;
    }

    public final int getInviteStatus() {
        return this.inviteStatus;
    }

    @NotNull
    public final String getLogo() {
        return this.logo;
    }

    public final int getPraiseNum() {
        return this.praiseNum;
    }

    public final boolean getPrivilegeUser() {
        return this.privilegeUser;
    }

    public final int getRank() {
        return this.rank;
    }

    @NotNull
    public final String getRankName() {
        return this.rankName;
    }

    @NotNull
    public final String getSigninState() {
        return this.signinState;
    }

    public final long getStartTime() {
        return this.startTime;
    }

    public final boolean getTalent() {
        return this.talent;
    }

    public final int getTotalTimes() {
        return this.totalTimes;
    }

    public int hashCode() {
        int hashCode = ((Integer.hashCode(this.continueDays) * 31) + Integer.hashCode(this.fansNum)) * 31;
        String str = this.headPendantUrl;
        int hashCode2 = (((((((((((((((((((((((((hashCode + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.interestNum)) * 31) + Integer.hashCode(this.interestStatus)) * 31) + this.invitationCopy.hashCode()) * 31) + this.invitationLink.hashCode()) * 31) + Integer.hashCode(this.inviteId)) * 31) + Integer.hashCode(this.inviteStatus)) * 31) + this.logo.hashCode()) * 31) + Integer.hashCode(this.praiseNum)) * 31) + Integer.hashCode(this.rank)) * 31) + this.rankName.hashCode()) * 31) + this.signinState.hashCode()) * 31) + Boolean.hashCode(this.talent)) * 31;
        Integer num = this.accountBinding;
        return ((((((((hashCode2 + (num != null ? num.hashCode() : 0)) * 31) + Integer.hashCode(this.totalTimes)) * 31) + Boolean.hashCode(this.privilegeUser)) * 31) + Long.hashCode(this.startTime)) * 31) + Long.hashCode(this.endTime);
    }

    public final void setFansNum(int i) {
        this.fansNum = i;
    }

    public final void setInterestNum(int i) {
        this.interestNum = i;
    }

    public final void setInterestStatus(int i) {
        this.interestStatus = i;
    }

    public final void setPraiseNum(int i) {
        this.praiseNum = i;
    }

    @NotNull
    public String toString() {
        return "BaseExtendedInfoEntity(continueDays=" + this.continueDays + ", fansNum=" + this.fansNum + ", headPendantUrl=" + this.headPendantUrl + ", interestNum=" + this.interestNum + ", interestStatus=" + this.interestStatus + ", invitationCopy=" + this.invitationCopy + ", invitationLink=" + this.invitationLink + ", inviteId=" + this.inviteId + ", inviteStatus=" + this.inviteStatus + ", logo=" + this.logo + ", praiseNum=" + this.praiseNum + ", rank=" + this.rank + ", rankName=" + this.rankName + ", signinState=" + this.signinState + ", talent=" + this.talent + ", accountBinding=" + this.accountBinding + ", totalTimes=" + this.totalTimes + ", privilegeUser=" + this.privilegeUser + ", startTime=" + this.startTime + ", endTime=" + this.endTime + ")";
    }

    public /* synthetic */ BaseExtendedInfoEntity(int i, int i2, String str, int i3, int i4, String str2, String str3, int i5, int i6, String str4, int i7, int i8, String str5, String str6, boolean z, Integer num, int i9, boolean z2, long j, long j2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, str, i3, i4, str2, str3, i5, i6, str4, i7, i8, str5, str6, z, num, i9, z2, (i10 & 262144) != 0 ? 0L : j, (i10 & 524288) != 0 ? 0L : j2);
    }
}
