package com.zjwh.android_wh_physicalfitness.entity;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0007J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0018"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/SportResourceEntity;", "", "buttonImageUrl", "", "resourceImageUrl", "title", "jumpUrl", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getButtonImageUrl", "()Ljava/lang/String;", "getJumpUrl", "getResourceImageUrl", "getTitle", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class SportResourceEntity {

    @Nullable
    private final String buttonImageUrl;

    @Nullable
    private final String jumpUrl;

    @Nullable
    private final String resourceImageUrl;

    @Nullable
    private final String title;

    public SportResourceEntity(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
        this.buttonImageUrl = str;
        this.resourceImageUrl = str2;
        this.title = str3;
        this.jumpUrl = str4;
    }

    public static /* synthetic */ SportResourceEntity copy$default(SportResourceEntity sportResourceEntity, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = sportResourceEntity.buttonImageUrl;
        }
        if ((i & 2) != 0) {
            str2 = sportResourceEntity.resourceImageUrl;
        }
        if ((i & 4) != 0) {
            str3 = sportResourceEntity.title;
        }
        if ((i & 8) != 0) {
            str4 = sportResourceEntity.jumpUrl;
        }
        return sportResourceEntity.copy(str, str2, str3, str4);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final String getButtonImageUrl() {
        return this.buttonImageUrl;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final String getResourceImageUrl() {
        return this.resourceImageUrl;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final String getJumpUrl() {
        return this.jumpUrl;
    }

    @NotNull
    public final SportResourceEntity copy(@Nullable String buttonImageUrl, @Nullable String resourceImageUrl, @Nullable String title, @Nullable String jumpUrl) {
        return new SportResourceEntity(buttonImageUrl, resourceImageUrl, title, jumpUrl);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SportResourceEntity)) {
            return false;
        }
        SportResourceEntity sportResourceEntity = (SportResourceEntity) other;
        return Intrinsics.areEqual(this.buttonImageUrl, sportResourceEntity.buttonImageUrl) && Intrinsics.areEqual(this.resourceImageUrl, sportResourceEntity.resourceImageUrl) && Intrinsics.areEqual(this.title, sportResourceEntity.title) && Intrinsics.areEqual(this.jumpUrl, sportResourceEntity.jumpUrl);
    }

    @Nullable
    public final String getButtonImageUrl() {
        return this.buttonImageUrl;
    }

    @Nullable
    public final String getJumpUrl() {
        return this.jumpUrl;
    }

    @Nullable
    public final String getResourceImageUrl() {
        return this.resourceImageUrl;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.buttonImageUrl;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.resourceImageUrl;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.title;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.jumpUrl;
        return hashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SportResourceEntity(buttonImageUrl=" + this.buttonImageUrl + ", resourceImageUrl=" + this.resourceImageUrl + ", title=" + this.title + ", jumpUrl=" + this.jumpUrl + ")";
    }
}
