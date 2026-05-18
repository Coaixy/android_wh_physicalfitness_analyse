package com.zjwh.android_wh_physicalfitness.entity.run;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003JC\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\r¨\u0006\u001c"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/run/IdentityInfoModel;", "", "certName", "", "certNo", "certType", "nextUnbindTime", "allowUnbind", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "getAllowUnbind", "()Z", "getCertName", "()Ljava/lang/String;", "getCertNo", "getCertType", "getNextUnbindTime", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class IdentityInfoModel {
    private final boolean allowUnbind;

    @Nullable
    private final String certName;

    @Nullable
    private final String certNo;

    @Nullable
    private final String certType;

    @Nullable
    private final String nextUnbindTime;

    public IdentityInfoModel(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, boolean z) {
        this.certName = str;
        this.certNo = str2;
        this.certType = str3;
        this.nextUnbindTime = str4;
        this.allowUnbind = z;
    }

    public static /* synthetic */ IdentityInfoModel copy$default(IdentityInfoModel identityInfoModel, String str, String str2, String str3, String str4, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = identityInfoModel.certName;
        }
        if ((i & 2) != 0) {
            str2 = identityInfoModel.certNo;
        }
        String str5 = str2;
        if ((i & 4) != 0) {
            str3 = identityInfoModel.certType;
        }
        String str6 = str3;
        if ((i & 8) != 0) {
            str4 = identityInfoModel.nextUnbindTime;
        }
        String str7 = str4;
        if ((i & 16) != 0) {
            z = identityInfoModel.allowUnbind;
        }
        return identityInfoModel.copy(str, str5, str6, str7, z);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final String getCertName() {
        return this.certName;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final String getCertNo() {
        return this.certNo;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final String getCertType() {
        return this.certType;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final String getNextUnbindTime() {
        return this.nextUnbindTime;
    }

    /* renamed from: component5, reason: from getter */
    public final boolean getAllowUnbind() {
        return this.allowUnbind;
    }

    @NotNull
    public final IdentityInfoModel copy(@Nullable String certName, @Nullable String certNo, @Nullable String certType, @Nullable String nextUnbindTime, boolean allowUnbind) {
        return new IdentityInfoModel(certName, certNo, certType, nextUnbindTime, allowUnbind);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IdentityInfoModel)) {
            return false;
        }
        IdentityInfoModel identityInfoModel = (IdentityInfoModel) other;
        return Intrinsics.areEqual(this.certName, identityInfoModel.certName) && Intrinsics.areEqual(this.certNo, identityInfoModel.certNo) && Intrinsics.areEqual(this.certType, identityInfoModel.certType) && Intrinsics.areEqual(this.nextUnbindTime, identityInfoModel.nextUnbindTime) && this.allowUnbind == identityInfoModel.allowUnbind;
    }

    public final boolean getAllowUnbind() {
        return this.allowUnbind;
    }

    @Nullable
    public final String getCertName() {
        return this.certName;
    }

    @Nullable
    public final String getCertNo() {
        return this.certNo;
    }

    @Nullable
    public final String getCertType() {
        return this.certType;
    }

    @Nullable
    public final String getNextUnbindTime() {
        return this.nextUnbindTime;
    }

    public int hashCode() {
        String str = this.certName;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.certNo;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.certType;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.nextUnbindTime;
        return ((hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31) + Boolean.hashCode(this.allowUnbind);
    }

    @NotNull
    public String toString() {
        return "IdentityInfoModel(certName=" + this.certName + ", certNo=" + this.certNo + ", certType=" + this.certType + ", nextUnbindTime=" + this.nextUnbindTime + ", allowUnbind=" + this.allowUnbind + ")";
    }

    public /* synthetic */ IdentityInfoModel(String str, String str2, String str3, String str4, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, str4, z);
    }
}
