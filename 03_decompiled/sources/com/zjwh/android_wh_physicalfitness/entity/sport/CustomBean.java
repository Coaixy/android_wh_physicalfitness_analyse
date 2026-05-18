package com.zjwh.android_wh_physicalfitness.entity.sport;

import com.zjwh.android_wh_physicalfitness.utils.Utils;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b!\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001BS\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u000bJ\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\u0005HÆ\u0003J\t\u0010#\u001a\u00020\u0005HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0005HÆ\u0003JW\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\u000e\u0010\b\u001a\n )*\u0004\u0018\u00010\u00050\u0005J\t\u0010*\u001a\u00020\u0003HÖ\u0001J\u000e\u0010+\u001a\n )*\u0004\u0018\u00010\u00010\u0001J\t\u0010,\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\t\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\b\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\r\"\u0004\b\u0011\u0010\u000fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\r\"\u0004\b\u0013\u0010\u000fR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\r\"\u0004\b\u0019\u0010\u000fR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\r\"\u0004\b\u001b\u0010\u000fR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\r\"\u0004\b\u001d\u0010\u000f¨\u0006-"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/sport/CustomBean;", "", "imageRes", "", "imageDescription", "", "imgUrl", "name", "general", "completed", "type", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCompleted", "()Ljava/lang/String;", "setCompleted", "(Ljava/lang/String;)V", "getGeneral", "setGeneral", "getImageDescription", "setImageDescription", "getImageRes", "()I", "setImageRes", "(I)V", "getImgUrl", "setImgUrl", "getName", "setName", "getType", "setType", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "kotlin.jvm.PlatformType", "hashCode", "remaining", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class CustomBean {

    @NotNull
    private String completed;

    @NotNull
    private String general;

    @Nullable
    private String imageDescription;
    private int imageRes;

    @Nullable
    private String imgUrl;

    @Nullable
    private String name;

    @Nullable
    private String type;

    public CustomBean() {
        this(0, null, null, null, null, null, null, 127, null);
    }

    public static /* synthetic */ CustomBean copy$default(CustomBean customBean, int i, String str, String str2, String str3, String str4, String str5, String str6, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = customBean.imageRes;
        }
        if ((i2 & 2) != 0) {
            str = customBean.imageDescription;
        }
        String str7 = str;
        if ((i2 & 4) != 0) {
            str2 = customBean.imgUrl;
        }
        String str8 = str2;
        if ((i2 & 8) != 0) {
            str3 = customBean.name;
        }
        String str9 = str3;
        if ((i2 & 16) != 0) {
            str4 = customBean.general;
        }
        String str10 = str4;
        if ((i2 & 32) != 0) {
            str5 = customBean.completed;
        }
        String str11 = str5;
        if ((i2 & 64) != 0) {
            str6 = customBean.type;
        }
        return customBean.copy(i, str7, str8, str9, str10, str11, str6);
    }

    /* renamed from: component1, reason: from getter */
    public final int getImageRes() {
        return this.imageRes;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final String getImageDescription() {
        return this.imageDescription;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final String getImgUrl() {
        return this.imgUrl;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final String getGeneral() {
        return this.general;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final String getCompleted() {
        return this.completed;
    }

    @Nullable
    /* renamed from: component7, reason: from getter */
    public final String getType() {
        return this.type;
    }

    @NotNull
    public final CustomBean copy(int imageRes, @Nullable String imageDescription, @Nullable String imgUrl, @Nullable String name, @NotNull String general, @NotNull String completed, @Nullable String type) {
        Intrinsics.checkNotNullParameter(general, "general");
        Intrinsics.checkNotNullParameter(completed, "completed");
        return new CustomBean(imageRes, imageDescription, imgUrl, name, general, completed, type);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CustomBean)) {
            return false;
        }
        CustomBean customBean = (CustomBean) other;
        return this.imageRes == customBean.imageRes && Intrinsics.areEqual(this.imageDescription, customBean.imageDescription) && Intrinsics.areEqual(this.imgUrl, customBean.imgUrl) && Intrinsics.areEqual(this.name, customBean.name) && Intrinsics.areEqual(this.general, customBean.general) && Intrinsics.areEqual(this.completed, customBean.completed) && Intrinsics.areEqual(this.type, customBean.type);
    }

    public final String general() {
        return Intrinsics.areEqual(this.type, "公里") ? Utils.convertDouble2(Double.parseDouble(this.general)) : this.general;
    }

    @NotNull
    public final String getCompleted() {
        return this.completed;
    }

    @NotNull
    public final String getGeneral() {
        return this.general;
    }

    @Nullable
    public final String getImageDescription() {
        return this.imageDescription;
    }

    public final int getImageRes() {
        return this.imageRes;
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
    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        int hashCode = Integer.hashCode(this.imageRes) * 31;
        String str = this.imageDescription;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.imgUrl;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.name;
        int hashCode4 = (((((hashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.general.hashCode()) * 31) + this.completed.hashCode()) * 31;
        String str4 = this.type;
        return hashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public final Object remaining() {
        if (!Intrinsics.areEqual(this.type, "公里")) {
            double parseDouble = Double.parseDouble(this.general) - Double.parseDouble(this.completed);
            return Integer.valueOf(parseDouble > 0.0d ? (int) parseDouble : 0);
        }
        String convertDouble2 = Utils.convertDouble2(Double.parseDouble(this.general));
        Intrinsics.checkNotNullExpressionValue(convertDouble2, "convertDouble2(...)");
        double parseDouble2 = Double.parseDouble(convertDouble2);
        String convertDouble3 = Utils.convertDouble3(Double.parseDouble(this.completed));
        Intrinsics.checkNotNullExpressionValue(convertDouble3, "convertDouble3(...)");
        double parseDouble3 = parseDouble2 - Double.parseDouble(convertDouble3);
        if (parseDouble3 > 0.0d) {
            return Utils.convertDouble3(parseDouble3);
        }
        return 0;
    }

    public final void setCompleted(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.completed = str;
    }

    public final void setGeneral(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.general = str;
    }

    public final void setImageDescription(@Nullable String str) {
        this.imageDescription = str;
    }

    public final void setImageRes(int i) {
        this.imageRes = i;
    }

    public final void setImgUrl(@Nullable String str) {
        this.imgUrl = str;
    }

    public final void setName(@Nullable String str) {
        this.name = str;
    }

    public final void setType(@Nullable String str) {
        this.type = str;
    }

    @NotNull
    public String toString() {
        return "CustomBean(imageRes=" + this.imageRes + ", imageDescription=" + this.imageDescription + ", imgUrl=" + this.imgUrl + ", name=" + this.name + ", general=" + this.general + ", completed=" + this.completed + ", type=" + this.type + ")";
    }

    public CustomBean(int i, @Nullable String str, @Nullable String str2, @Nullable String str3, @NotNull String general, @NotNull String completed, @Nullable String str4) {
        Intrinsics.checkNotNullParameter(general, "general");
        Intrinsics.checkNotNullParameter(completed, "completed");
        this.imageRes = i;
        this.imageDescription = str;
        this.imgUrl = str2;
        this.name = str3;
        this.general = general;
        this.completed = completed;
        this.type = str4;
    }

    public /* synthetic */ CustomBean(int i, String str, String str2, String str3, String str4, String str5, String str6, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0 : i, (i2 & 2) != 0 ? null : str, (i2 & 4) == 0 ? str2 : null, (i2 & 8) != 0 ? "" : str3, (i2 & 16) != 0 ? "0.00" : str4, (i2 & 32) != 0 ? "0.00" : str5, (i2 & 64) != 0 ? "" : str6);
    }
}
