package com.zjwh.android_wh_physicalfitness.entity.rank;

import com.huawei.hms.support.feature.result.CommonConstant;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b \n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\u0003¢\u0006\u0002\u0010\u000bJ\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0006HÆ\u0003J\t\u0010!\u001a\u00020\u0006HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0006HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003JO\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u0003HÆ\u0001J\u0013\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010)\u001a\u00020\u0003HÖ\u0001J\t\u0010*\u001a\u00020\u0006HÖ\u0001R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\t\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0011\"\u0004\b\u0015\u0010\u0013R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\r\"\u0004\b\u0017\u0010\u000fR\u001a\u0010\u0007\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0011\"\u0004\b\u0019\u0010\u0013R\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\r\"\u0004\b\u001b\u0010\u000fR\u001a\u0010\n\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\r\"\u0004\b\u001d\u0010\u000f¨\u0006+"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/rank/IndoorExerciseRankBean;", "", "order", "", CommonConstant.KEY_GENDER, "name", "", "sign", "totalStep", "iconUrl", "uid", "(IILjava/lang/String;Ljava/lang/String;ILjava/lang/String;I)V", "getGender", "()I", "setGender", "(I)V", "getIconUrl", "()Ljava/lang/String;", "setIconUrl", "(Ljava/lang/String;)V", "getName", "setName", "getOrder", "setOrder", "getSign", "setSign", "getTotalStep", "setTotalStep", "getUid", "setUid", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class IndoorExerciseRankBean {
    private int gender;

    @NotNull
    private String iconUrl;

    @NotNull
    private String name;
    private int order;

    @NotNull
    private String sign;
    private int totalStep;
    private int uid;

    public IndoorExerciseRankBean(int i, int i2, @NotNull String name, @NotNull String sign, int i3, @NotNull String iconUrl, int i4) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(sign, "sign");
        Intrinsics.checkNotNullParameter(iconUrl, "iconUrl");
        this.order = i;
        this.gender = i2;
        this.name = name;
        this.sign = sign;
        this.totalStep = i3;
        this.iconUrl = iconUrl;
        this.uid = i4;
    }

    public static /* synthetic */ IndoorExerciseRankBean copy$default(IndoorExerciseRankBean indoorExerciseRankBean, int i, int i2, String str, String str2, int i3, String str3, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i = indoorExerciseRankBean.order;
        }
        if ((i5 & 2) != 0) {
            i2 = indoorExerciseRankBean.gender;
        }
        int i6 = i2;
        if ((i5 & 4) != 0) {
            str = indoorExerciseRankBean.name;
        }
        String str4 = str;
        if ((i5 & 8) != 0) {
            str2 = indoorExerciseRankBean.sign;
        }
        String str5 = str2;
        if ((i5 & 16) != 0) {
            i3 = indoorExerciseRankBean.totalStep;
        }
        int i7 = i3;
        if ((i5 & 32) != 0) {
            str3 = indoorExerciseRankBean.iconUrl;
        }
        String str6 = str3;
        if ((i5 & 64) != 0) {
            i4 = indoorExerciseRankBean.uid;
        }
        return indoorExerciseRankBean.copy(i, i6, str4, str5, i7, str6, i4);
    }

    /* renamed from: component1, reason: from getter */
    public final int getOrder() {
        return this.order;
    }

    /* renamed from: component2, reason: from getter */
    public final int getGender() {
        return this.gender;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getSign() {
        return this.sign;
    }

    /* renamed from: component5, reason: from getter */
    public final int getTotalStep() {
        return this.totalStep;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final String getIconUrl() {
        return this.iconUrl;
    }

    /* renamed from: component7, reason: from getter */
    public final int getUid() {
        return this.uid;
    }

    @NotNull
    public final IndoorExerciseRankBean copy(int order, int gender, @NotNull String name, @NotNull String sign, int totalStep, @NotNull String iconUrl, int uid) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(sign, "sign");
        Intrinsics.checkNotNullParameter(iconUrl, "iconUrl");
        return new IndoorExerciseRankBean(order, gender, name, sign, totalStep, iconUrl, uid);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IndoorExerciseRankBean)) {
            return false;
        }
        IndoorExerciseRankBean indoorExerciseRankBean = (IndoorExerciseRankBean) other;
        return this.order == indoorExerciseRankBean.order && this.gender == indoorExerciseRankBean.gender && Intrinsics.areEqual(this.name, indoorExerciseRankBean.name) && Intrinsics.areEqual(this.sign, indoorExerciseRankBean.sign) && this.totalStep == indoorExerciseRankBean.totalStep && Intrinsics.areEqual(this.iconUrl, indoorExerciseRankBean.iconUrl) && this.uid == indoorExerciseRankBean.uid;
    }

    public final int getGender() {
        return this.gender;
    }

    @NotNull
    public final String getIconUrl() {
        return this.iconUrl;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final int getOrder() {
        return this.order;
    }

    @NotNull
    public final String getSign() {
        return this.sign;
    }

    public final int getTotalStep() {
        return this.totalStep;
    }

    public final int getUid() {
        return this.uid;
    }

    public int hashCode() {
        return (((((((((((Integer.hashCode(this.order) * 31) + Integer.hashCode(this.gender)) * 31) + this.name.hashCode()) * 31) + this.sign.hashCode()) * 31) + Integer.hashCode(this.totalStep)) * 31) + this.iconUrl.hashCode()) * 31) + Integer.hashCode(this.uid);
    }

    public final void setGender(int i) {
        this.gender = i;
    }

    public final void setIconUrl(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.iconUrl = str;
    }

    public final void setName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.name = str;
    }

    public final void setOrder(int i) {
        this.order = i;
    }

    public final void setSign(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.sign = str;
    }

    public final void setTotalStep(int i) {
        this.totalStep = i;
    }

    public final void setUid(int i) {
        this.uid = i;
    }

    @NotNull
    public String toString() {
        return "IndoorExerciseRankBean(order=" + this.order + ", gender=" + this.gender + ", name=" + this.name + ", sign=" + this.sign + ", totalStep=" + this.totalStep + ", iconUrl=" + this.iconUrl + ", uid=" + this.uid + ")";
    }
}
