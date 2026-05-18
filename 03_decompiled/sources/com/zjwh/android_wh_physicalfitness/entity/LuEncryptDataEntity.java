package com.zjwh.android_wh_physicalfitness.entity;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0017"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/LuEncryptDataEntity;", "", "ljjAuthorized", "", "encryptData", "", "(ZLjava/lang/String;)V", "getEncryptData", "()Ljava/lang/String;", "setEncryptData", "(Ljava/lang/String;)V", "getLjjAuthorized", "()Z", "setLjjAuthorized", "(Z)V", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class LuEncryptDataEntity {

    @NotNull
    private String encryptData;
    private boolean ljjAuthorized;

    public LuEncryptDataEntity(boolean z, @NotNull String encryptData) {
        Intrinsics.checkNotNullParameter(encryptData, "encryptData");
        this.ljjAuthorized = z;
        this.encryptData = encryptData;
    }

    public static /* synthetic */ LuEncryptDataEntity copy$default(LuEncryptDataEntity luEncryptDataEntity, boolean z, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            z = luEncryptDataEntity.ljjAuthorized;
        }
        if ((i & 2) != 0) {
            str = luEncryptDataEntity.encryptData;
        }
        return luEncryptDataEntity.copy(z, str);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getLjjAuthorized() {
        return this.ljjAuthorized;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getEncryptData() {
        return this.encryptData;
    }

    @NotNull
    public final LuEncryptDataEntity copy(boolean ljjAuthorized, @NotNull String encryptData) {
        Intrinsics.checkNotNullParameter(encryptData, "encryptData");
        return new LuEncryptDataEntity(ljjAuthorized, encryptData);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LuEncryptDataEntity)) {
            return false;
        }
        LuEncryptDataEntity luEncryptDataEntity = (LuEncryptDataEntity) other;
        return this.ljjAuthorized == luEncryptDataEntity.ljjAuthorized && Intrinsics.areEqual(this.encryptData, luEncryptDataEntity.encryptData);
    }

    @NotNull
    public final String getEncryptData() {
        return this.encryptData;
    }

    public final boolean getLjjAuthorized() {
        return this.ljjAuthorized;
    }

    public int hashCode() {
        return (Boolean.hashCode(this.ljjAuthorized) * 31) + this.encryptData.hashCode();
    }

    public final void setEncryptData(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.encryptData = str;
    }

    public final void setLjjAuthorized(boolean z) {
        this.ljjAuthorized = z;
    }

    @NotNull
    public String toString() {
        return "LuEncryptDataEntity(ljjAuthorized=" + this.ljjAuthorized + ", encryptData=" + this.encryptData + ")";
    }
}
