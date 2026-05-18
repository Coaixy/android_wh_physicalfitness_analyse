package com.zjwh.android_wh_physicalfitness.entity;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0007HÆ\u0003J0\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0013J\u0013\u0010\u0014\u001a\u00020\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0007HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/OneClickLoginEntity;", "", "checkCode", "", "isRegistered", "", "phone", "", "(Ljava/lang/Integer;ZLjava/lang/String;)V", "getCheckCode", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "()Z", "getPhone", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "(Ljava/lang/Integer;ZLjava/lang/String;)Lcom/zjwh/android_wh_physicalfitness/entity/OneClickLoginEntity;", "equals", "other", "hashCode", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class OneClickLoginEntity {

    @Nullable
    private final Integer checkCode;
    private final boolean isRegistered;

    @Nullable
    private final String phone;

    public OneClickLoginEntity(@Nullable Integer num, boolean z, @Nullable String str) {
        this.checkCode = num;
        this.isRegistered = z;
        this.phone = str;
    }

    public static /* synthetic */ OneClickLoginEntity copy$default(OneClickLoginEntity oneClickLoginEntity, Integer num, boolean z, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            num = oneClickLoginEntity.checkCode;
        }
        if ((i & 2) != 0) {
            z = oneClickLoginEntity.isRegistered;
        }
        if ((i & 4) != 0) {
            str = oneClickLoginEntity.phone;
        }
        return oneClickLoginEntity.copy(num, z, str);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final Integer getCheckCode() {
        return this.checkCode;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getIsRegistered() {
        return this.isRegistered;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final String getPhone() {
        return this.phone;
    }

    @NotNull
    public final OneClickLoginEntity copy(@Nullable Integer checkCode, boolean isRegistered, @Nullable String phone) {
        return new OneClickLoginEntity(checkCode, isRegistered, phone);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OneClickLoginEntity)) {
            return false;
        }
        OneClickLoginEntity oneClickLoginEntity = (OneClickLoginEntity) other;
        return Intrinsics.areEqual(this.checkCode, oneClickLoginEntity.checkCode) && this.isRegistered == oneClickLoginEntity.isRegistered && Intrinsics.areEqual(this.phone, oneClickLoginEntity.phone);
    }

    @Nullable
    public final Integer getCheckCode() {
        return this.checkCode;
    }

    @Nullable
    public final String getPhone() {
        return this.phone;
    }

    public int hashCode() {
        Integer num = this.checkCode;
        int hashCode = (((num == null ? 0 : num.hashCode()) * 31) + Boolean.hashCode(this.isRegistered)) * 31;
        String str = this.phone;
        return hashCode + (str != null ? str.hashCode() : 0);
    }

    public final boolean isRegistered() {
        return this.isRegistered;
    }

    @NotNull
    public String toString() {
        return "OneClickLoginEntity(checkCode=" + this.checkCode + ", isRegistered=" + this.isRegistered + ", phone=" + this.phone + ")";
    }

    public /* synthetic */ OneClickLoginEntity(Integer num, boolean z, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : num, z, (i & 4) != 0 ? null : str);
    }
}
