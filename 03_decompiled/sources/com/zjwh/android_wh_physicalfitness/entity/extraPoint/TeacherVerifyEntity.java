package com.zjwh.android_wh_physicalfitness.entity.extraPoint;

import com.cdo.oaps.ad.OapsKey;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0003¢\u0006\u0002\u0010\u000bJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003JE\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001J\t\u0010 \u001a\u00020\u0005HÖ\u0001R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006!"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/extraPoint/TeacherVerifyEntity;", "", "verifierId", "", "verifierName", "", "verifyTime", "", OapsKey.KEY_POINT, "verifyContent", "applyStatus", "(ILjava/lang/String;JILjava/lang/String;I)V", "getApplyStatus", "()I", "getPoint", "getVerifierId", "getVerifierName", "()Ljava/lang/String;", "getVerifyContent", "getVerifyTime", "()J", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class TeacherVerifyEntity {
    private final int applyStatus;
    private final int point;
    private final int verifierId;

    @NotNull
    private final String verifierName;

    @NotNull
    private final String verifyContent;
    private final long verifyTime;

    public TeacherVerifyEntity(int i, @NotNull String verifierName, long j, int i2, @NotNull String verifyContent, int i3) {
        Intrinsics.checkNotNullParameter(verifierName, "verifierName");
        Intrinsics.checkNotNullParameter(verifyContent, "verifyContent");
        this.verifierId = i;
        this.verifierName = verifierName;
        this.verifyTime = j;
        this.point = i2;
        this.verifyContent = verifyContent;
        this.applyStatus = i3;
    }

    public static /* synthetic */ TeacherVerifyEntity copy$default(TeacherVerifyEntity teacherVerifyEntity, int i, String str, long j, int i2, String str2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = teacherVerifyEntity.verifierId;
        }
        if ((i4 & 2) != 0) {
            str = teacherVerifyEntity.verifierName;
        }
        String str3 = str;
        if ((i4 & 4) != 0) {
            j = teacherVerifyEntity.verifyTime;
        }
        long j2 = j;
        if ((i4 & 8) != 0) {
            i2 = teacherVerifyEntity.point;
        }
        int i5 = i2;
        if ((i4 & 16) != 0) {
            str2 = teacherVerifyEntity.verifyContent;
        }
        String str4 = str2;
        if ((i4 & 32) != 0) {
            i3 = teacherVerifyEntity.applyStatus;
        }
        return teacherVerifyEntity.copy(i, str3, j2, i5, str4, i3);
    }

    /* renamed from: component1, reason: from getter */
    public final int getVerifierId() {
        return this.verifierId;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getVerifierName() {
        return this.verifierName;
    }

    /* renamed from: component3, reason: from getter */
    public final long getVerifyTime() {
        return this.verifyTime;
    }

    /* renamed from: component4, reason: from getter */
    public final int getPoint() {
        return this.point;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final String getVerifyContent() {
        return this.verifyContent;
    }

    /* renamed from: component6, reason: from getter */
    public final int getApplyStatus() {
        return this.applyStatus;
    }

    @NotNull
    public final TeacherVerifyEntity copy(int verifierId, @NotNull String verifierName, long verifyTime, int point, @NotNull String verifyContent, int applyStatus) {
        Intrinsics.checkNotNullParameter(verifierName, "verifierName");
        Intrinsics.checkNotNullParameter(verifyContent, "verifyContent");
        return new TeacherVerifyEntity(verifierId, verifierName, verifyTime, point, verifyContent, applyStatus);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TeacherVerifyEntity)) {
            return false;
        }
        TeacherVerifyEntity teacherVerifyEntity = (TeacherVerifyEntity) other;
        return this.verifierId == teacherVerifyEntity.verifierId && Intrinsics.areEqual(this.verifierName, teacherVerifyEntity.verifierName) && this.verifyTime == teacherVerifyEntity.verifyTime && this.point == teacherVerifyEntity.point && Intrinsics.areEqual(this.verifyContent, teacherVerifyEntity.verifyContent) && this.applyStatus == teacherVerifyEntity.applyStatus;
    }

    public final int getApplyStatus() {
        return this.applyStatus;
    }

    public final int getPoint() {
        return this.point;
    }

    public final int getVerifierId() {
        return this.verifierId;
    }

    @NotNull
    public final String getVerifierName() {
        return this.verifierName;
    }

    @NotNull
    public final String getVerifyContent() {
        return this.verifyContent;
    }

    public final long getVerifyTime() {
        return this.verifyTime;
    }

    public int hashCode() {
        return (((((((((Integer.hashCode(this.verifierId) * 31) + this.verifierName.hashCode()) * 31) + Long.hashCode(this.verifyTime)) * 31) + Integer.hashCode(this.point)) * 31) + this.verifyContent.hashCode()) * 31) + Integer.hashCode(this.applyStatus);
    }

    @NotNull
    public String toString() {
        return "TeacherVerifyEntity(verifierId=" + this.verifierId + ", verifierName=" + this.verifierName + ", verifyTime=" + this.verifyTime + ", point=" + this.point + ", verifyContent=" + this.verifyContent + ", applyStatus=" + this.applyStatus + ")";
    }
}
