package com.zjwh.android_wh_physicalfitness.entity;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J2\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0012J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/CheatingDetailsEntity;", "", "shootingTime", "", "name", "", "imgUrl", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;)V", "getImgUrl", "()Ljava/lang/String;", "getName", "getShootingTime", "()Ljava/lang/Long;", "Ljava/lang/Long;", "component1", "component2", "component3", "copy", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;)Lcom/zjwh/android_wh_physicalfitness/entity/CheatingDetailsEntity;", "equals", "", "other", "hashCode", "", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class CheatingDetailsEntity {

    @Nullable
    private final String imgUrl;

    @Nullable
    private final String name;

    @Nullable
    private final Long shootingTime;

    public CheatingDetailsEntity(@Nullable Long l, @Nullable String str, @Nullable String str2) {
        this.shootingTime = l;
        this.name = str;
        this.imgUrl = str2;
    }

    public static /* synthetic */ CheatingDetailsEntity copy$default(CheatingDetailsEntity cheatingDetailsEntity, Long l, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            l = cheatingDetailsEntity.shootingTime;
        }
        if ((i & 2) != 0) {
            str = cheatingDetailsEntity.name;
        }
        if ((i & 4) != 0) {
            str2 = cheatingDetailsEntity.imgUrl;
        }
        return cheatingDetailsEntity.copy(l, str, str2);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final Long getShootingTime() {
        return this.shootingTime;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final String getImgUrl() {
        return this.imgUrl;
    }

    @NotNull
    public final CheatingDetailsEntity copy(@Nullable Long shootingTime, @Nullable String name, @Nullable String imgUrl) {
        return new CheatingDetailsEntity(shootingTime, name, imgUrl);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CheatingDetailsEntity)) {
            return false;
        }
        CheatingDetailsEntity cheatingDetailsEntity = (CheatingDetailsEntity) other;
        return Intrinsics.areEqual(this.shootingTime, cheatingDetailsEntity.shootingTime) && Intrinsics.areEqual(this.name, cheatingDetailsEntity.name) && Intrinsics.areEqual(this.imgUrl, cheatingDetailsEntity.imgUrl);
    }

    @Nullable
    public final String getImgUrl() {
        return this.imgUrl;
    }

    @Nullable
    public final String getName() {
        return this.name;
    }

    @Nullable
    public final Long getShootingTime() {
        return this.shootingTime;
    }

    public int hashCode() {
        Long l = this.shootingTime;
        int hashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.name;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.imgUrl;
        return hashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CheatingDetailsEntity(shootingTime=" + this.shootingTime + ", name=" + this.name + ", imgUrl=" + this.imgUrl + ")";
    }
}
