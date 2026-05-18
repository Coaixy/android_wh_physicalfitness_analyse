package com.zjwh.android_wh_physicalfitness.entity.ai;

import com.huawei.hms.support.feature.result.CommonConstant;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/ai/FinishUser;", "", CommonConstant.KEY_GENDER, "", "headImgUrl", "(Ljava/lang/String;Ljava/lang/String;)V", "getGender", "()Ljava/lang/String;", "getHeadImgUrl", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class FinishUser {

    @NotNull
    private final String gender;

    @Nullable
    private final String headImgUrl;

    public FinishUser(@NotNull String gender, @Nullable String str) {
        Intrinsics.checkNotNullParameter(gender, "gender");
        this.gender = gender;
        this.headImgUrl = str;
    }

    public static /* synthetic */ FinishUser copy$default(FinishUser finishUser, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = finishUser.gender;
        }
        if ((i & 2) != 0) {
            str2 = finishUser.headImgUrl;
        }
        return finishUser.copy(str, str2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getGender() {
        return this.gender;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final String getHeadImgUrl() {
        return this.headImgUrl;
    }

    @NotNull
    public final FinishUser copy(@NotNull String gender, @Nullable String headImgUrl) {
        Intrinsics.checkNotNullParameter(gender, "gender");
        return new FinishUser(gender, headImgUrl);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FinishUser)) {
            return false;
        }
        FinishUser finishUser = (FinishUser) other;
        return Intrinsics.areEqual(this.gender, finishUser.gender) && Intrinsics.areEqual(this.headImgUrl, finishUser.headImgUrl);
    }

    @NotNull
    public final String getGender() {
        return this.gender;
    }

    @Nullable
    public final String getHeadImgUrl() {
        return this.headImgUrl;
    }

    public int hashCode() {
        int hashCode = this.gender.hashCode() * 31;
        String str = this.headImgUrl;
        return hashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "FinishUser(gender=" + this.gender + ", headImgUrl=" + this.headImgUrl + ")";
    }
}
