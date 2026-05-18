package com.zjwh.android_wh_physicalfitness.entity;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\u000b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/UserResourceEntity;", "", "policyImageUrl", "", "jumpUrl", "(Ljava/lang/String;Ljava/lang/String;)V", "getJumpUrl", "()Ljava/lang/String;", "getPolicyImageUrl", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class UserResourceEntity {

    @Nullable
    private final String jumpUrl;

    @Nullable
    private final String policyImageUrl;

    public UserResourceEntity(@Nullable String str, @Nullable String str2) {
        this.policyImageUrl = str;
        this.jumpUrl = str2;
    }

    public static /* synthetic */ UserResourceEntity copy$default(UserResourceEntity userResourceEntity, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = userResourceEntity.policyImageUrl;
        }
        if ((i & 2) != 0) {
            str2 = userResourceEntity.jumpUrl;
        }
        return userResourceEntity.copy(str, str2);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final String getPolicyImageUrl() {
        return this.policyImageUrl;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final String getJumpUrl() {
        return this.jumpUrl;
    }

    @NotNull
    public final UserResourceEntity copy(@Nullable String policyImageUrl, @Nullable String jumpUrl) {
        return new UserResourceEntity(policyImageUrl, jumpUrl);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserResourceEntity)) {
            return false;
        }
        UserResourceEntity userResourceEntity = (UserResourceEntity) other;
        return Intrinsics.areEqual(this.policyImageUrl, userResourceEntity.policyImageUrl) && Intrinsics.areEqual(this.jumpUrl, userResourceEntity.jumpUrl);
    }

    @Nullable
    public final String getJumpUrl() {
        return this.jumpUrl;
    }

    @Nullable
    public final String getPolicyImageUrl() {
        return this.policyImageUrl;
    }

    public int hashCode() {
        String str = this.policyImageUrl;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.jumpUrl;
        return hashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "UserResourceEntity(policyImageUrl=" + this.policyImageUrl + ", jumpUrl=" + this.jumpUrl + ")";
    }
}
