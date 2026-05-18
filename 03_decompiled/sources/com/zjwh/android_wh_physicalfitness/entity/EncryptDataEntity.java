package com.zjwh.android_wh_physicalfitness.entity;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0006\u0010\u0004\u001a\u00020\u0012J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÆ\u0003J'\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00122\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001J\u0006\u0010\u001a\u001a\u00020\u0012J\t\u0010\u001b\u001a\u00020\u0006HÖ\u0001R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\t\"\u0004\b\u0011\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/EncryptDataEntity;", "", "yqbAuthorized", "", "bdAuthorized", "encryptData", "", "(IILjava/lang/String;)V", "getBdAuthorized", "()I", "setBdAuthorized", "(I)V", "getEncryptData", "()Ljava/lang/String;", "setEncryptData", "(Ljava/lang/String;)V", "getYqbAuthorized", "setYqbAuthorized", "", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "isAuthorized", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class EncryptDataEntity {
    private int bdAuthorized;

    @NotNull
    private String encryptData;
    private int yqbAuthorized;

    public EncryptDataEntity(int i, int i2, @NotNull String encryptData) {
        Intrinsics.checkNotNullParameter(encryptData, "encryptData");
        this.yqbAuthorized = i;
        this.bdAuthorized = i2;
        this.encryptData = encryptData;
    }

    public static /* synthetic */ EncryptDataEntity copy$default(EncryptDataEntity encryptDataEntity, int i, int i2, String str, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = encryptDataEntity.yqbAuthorized;
        }
        if ((i3 & 2) != 0) {
            i2 = encryptDataEntity.bdAuthorized;
        }
        if ((i3 & 4) != 0) {
            str = encryptDataEntity.encryptData;
        }
        return encryptDataEntity.copy(i, i2, str);
    }

    public final boolean bdAuthorized() {
        return this.bdAuthorized == 1;
    }

    /* renamed from: component1, reason: from getter */
    public final int getYqbAuthorized() {
        return this.yqbAuthorized;
    }

    /* renamed from: component2, reason: from getter */
    public final int getBdAuthorized() {
        return this.bdAuthorized;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getEncryptData() {
        return this.encryptData;
    }

    @NotNull
    public final EncryptDataEntity copy(int yqbAuthorized, int bdAuthorized, @NotNull String encryptData) {
        Intrinsics.checkNotNullParameter(encryptData, "encryptData");
        return new EncryptDataEntity(yqbAuthorized, bdAuthorized, encryptData);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EncryptDataEntity)) {
            return false;
        }
        EncryptDataEntity encryptDataEntity = (EncryptDataEntity) other;
        return this.yqbAuthorized == encryptDataEntity.yqbAuthorized && this.bdAuthorized == encryptDataEntity.bdAuthorized && Intrinsics.areEqual(this.encryptData, encryptDataEntity.encryptData);
    }

    public final int getBdAuthorized() {
        return this.bdAuthorized;
    }

    @NotNull
    public final String getEncryptData() {
        return this.encryptData;
    }

    public final int getYqbAuthorized() {
        return this.yqbAuthorized;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.yqbAuthorized) * 31) + Integer.hashCode(this.bdAuthorized)) * 31) + this.encryptData.hashCode();
    }

    public final boolean isAuthorized() {
        return this.yqbAuthorized == 1;
    }

    public final void setBdAuthorized(int i) {
        this.bdAuthorized = i;
    }

    public final void setEncryptData(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.encryptData = str;
    }

    public final void setYqbAuthorized(int i) {
        this.yqbAuthorized = i;
    }

    @NotNull
    public String toString() {
        return "EncryptDataEntity(yqbAuthorized=" + this.yqbAuthorized + ", bdAuthorized=" + this.bdAuthorized + ", encryptData=" + this.encryptData + ")";
    }
}
