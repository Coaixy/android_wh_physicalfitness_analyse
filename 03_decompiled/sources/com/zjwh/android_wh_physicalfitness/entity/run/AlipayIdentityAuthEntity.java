package com.zjwh.android_wh_physicalfitness.entity.run;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/run/AlipayIdentityAuthEntity;", "", "enableAlipayFaceVerification", "", "identityInfo", "Lcom/zjwh/android_wh_physicalfitness/entity/run/IdentityInfoModel;", "(ZLcom/zjwh/android_wh_physicalfitness/entity/run/IdentityInfoModel;)V", "getEnableAlipayFaceVerification", "()Z", "getIdentityInfo", "()Lcom/zjwh/android_wh_physicalfitness/entity/run/IdentityInfoModel;", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class AlipayIdentityAuthEntity {
    private final boolean enableAlipayFaceVerification;

    @NotNull
    private final IdentityInfoModel identityInfo;

    public AlipayIdentityAuthEntity(boolean z, @NotNull IdentityInfoModel identityInfo) {
        Intrinsics.checkNotNullParameter(identityInfo, "identityInfo");
        this.enableAlipayFaceVerification = z;
        this.identityInfo = identityInfo;
    }

    public static /* synthetic */ AlipayIdentityAuthEntity copy$default(AlipayIdentityAuthEntity alipayIdentityAuthEntity, boolean z, IdentityInfoModel identityInfoModel, int i, Object obj) {
        if ((i & 1) != 0) {
            z = alipayIdentityAuthEntity.enableAlipayFaceVerification;
        }
        if ((i & 2) != 0) {
            identityInfoModel = alipayIdentityAuthEntity.identityInfo;
        }
        return alipayIdentityAuthEntity.copy(z, identityInfoModel);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getEnableAlipayFaceVerification() {
        return this.enableAlipayFaceVerification;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final IdentityInfoModel getIdentityInfo() {
        return this.identityInfo;
    }

    @NotNull
    public final AlipayIdentityAuthEntity copy(boolean enableAlipayFaceVerification, @NotNull IdentityInfoModel identityInfo) {
        Intrinsics.checkNotNullParameter(identityInfo, "identityInfo");
        return new AlipayIdentityAuthEntity(enableAlipayFaceVerification, identityInfo);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AlipayIdentityAuthEntity)) {
            return false;
        }
        AlipayIdentityAuthEntity alipayIdentityAuthEntity = (AlipayIdentityAuthEntity) other;
        return this.enableAlipayFaceVerification == alipayIdentityAuthEntity.enableAlipayFaceVerification && Intrinsics.areEqual(this.identityInfo, alipayIdentityAuthEntity.identityInfo);
    }

    public final boolean getEnableAlipayFaceVerification() {
        return this.enableAlipayFaceVerification;
    }

    @NotNull
    public final IdentityInfoModel getIdentityInfo() {
        return this.identityInfo;
    }

    public int hashCode() {
        return (Boolean.hashCode(this.enableAlipayFaceVerification) * 31) + this.identityInfo.hashCode();
    }

    @NotNull
    public String toString() {
        return "AlipayIdentityAuthEntity(enableAlipayFaceVerification=" + this.enableAlipayFaceVerification + ", identityInfo=" + this.identityInfo + ")";
    }
}
