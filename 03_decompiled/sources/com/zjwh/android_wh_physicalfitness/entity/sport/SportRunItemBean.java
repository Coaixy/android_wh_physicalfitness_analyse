package com.zjwh.android_wh_physicalfitness.entity.sport;

import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.huawei.openalliance.ad.constant.br;
import com.zjwh.android_wh_physicalfitness.entity.BannerBean;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u0000 32\u00020\u0001:\u00013B[\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003¢\u0006\u0002\u0010\u000eJ\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0005HÆ\u0003J\t\u0010'\u001a\u00020\u0005HÆ\u0003J\t\u0010(\u001a\u00020\u0005HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0005HÆ\u0003J\u0011\u0010+\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bHÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003Ja\u0010-\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00052\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\b\b\u0002\u0010\r\u001a\u00020\u0003HÆ\u0001J\u0013\u0010.\u001a\u00020/2\b\u00100\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00101\u001a\u00020\u0003HÖ\u0001J\t\u00102\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0007\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\t\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0014\"\u0004\b\u0018\u0010\u0016R\"\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001a\u0010\r\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0010\"\u0004\b\u001e\u0010\u0012R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0014\"\u0004\b \u0010\u0016R\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0014\"\u0004\b\"\u0010\u0016R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0010\"\u0004\b$\u0010\u0012¨\u00064"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/sport/SportRunItemBean;", "", br.f.F, "", "text1", "", "text2", "imageUrl", "id", "jumpUrl", "list", "", "Lcom/zjwh/android_wh_physicalfitness/entity/BannerBean;", CommonConstant.ReqAccessTokenParam.STATE_LABEL, "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/util/List;I)V", "getId", "()I", "setId", "(I)V", "getImageUrl", "()Ljava/lang/String;", "setImageUrl", "(Ljava/lang/String;)V", "getJumpUrl", "setJumpUrl", "getList", "()Ljava/util/List;", "setList", "(Ljava/util/List;)V", "getState", "setState", "getText1", "setText1", "getText2", "setText2", "getViewType", "setViewType", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "toString", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class SportRunItemBean {
    public static final int VIEW_TYPE_ACTIVITY = 3;
    public static final int VIEW_TYPE_Article = 5;
    public static final int VIEW_TYPE_BANNER = 4;
    public static final int VIEW_TYPE_MORE = 99;
    public static final int VIEW_TYPE_TITLE = 1;
    public static final int VIEW_TYPE_TOPIC = 2;
    private int id;

    @NotNull
    private String imageUrl;

    @NotNull
    private String jumpUrl;

    @Nullable
    private List<BannerBean> list;
    private int state;

    @NotNull
    private String text1;

    @NotNull
    private String text2;
    private int viewType;

    public SportRunItemBean(int i, @NotNull String text1, @NotNull String text2, @NotNull String imageUrl, int i2, @NotNull String jumpUrl, @Nullable List<BannerBean> list, int i3) {
        Intrinsics.checkNotNullParameter(text1, "text1");
        Intrinsics.checkNotNullParameter(text2, "text2");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Intrinsics.checkNotNullParameter(jumpUrl, "jumpUrl");
        this.viewType = i;
        this.text1 = text1;
        this.text2 = text2;
        this.imageUrl = imageUrl;
        this.id = i2;
        this.jumpUrl = jumpUrl;
        this.list = list;
        this.state = i3;
    }

    /* renamed from: component1, reason: from getter */
    public final int getViewType() {
        return this.viewType;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getText1() {
        return this.text1;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getText2() {
        return this.text2;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getImageUrl() {
        return this.imageUrl;
    }

    /* renamed from: component5, reason: from getter */
    public final int getId() {
        return this.id;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final String getJumpUrl() {
        return this.jumpUrl;
    }

    @Nullable
    public final List<BannerBean> component7() {
        return this.list;
    }

    /* renamed from: component8, reason: from getter */
    public final int getState() {
        return this.state;
    }

    @NotNull
    public final SportRunItemBean copy(int viewType, @NotNull String text1, @NotNull String text2, @NotNull String imageUrl, int id, @NotNull String jumpUrl, @Nullable List<BannerBean> list, int state) {
        Intrinsics.checkNotNullParameter(text1, "text1");
        Intrinsics.checkNotNullParameter(text2, "text2");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Intrinsics.checkNotNullParameter(jumpUrl, "jumpUrl");
        return new SportRunItemBean(viewType, text1, text2, imageUrl, id, jumpUrl, list, state);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SportRunItemBean)) {
            return false;
        }
        SportRunItemBean sportRunItemBean = (SportRunItemBean) other;
        return this.viewType == sportRunItemBean.viewType && Intrinsics.areEqual(this.text1, sportRunItemBean.text1) && Intrinsics.areEqual(this.text2, sportRunItemBean.text2) && Intrinsics.areEqual(this.imageUrl, sportRunItemBean.imageUrl) && this.id == sportRunItemBean.id && Intrinsics.areEqual(this.jumpUrl, sportRunItemBean.jumpUrl) && Intrinsics.areEqual(this.list, sportRunItemBean.list) && this.state == sportRunItemBean.state;
    }

    public final int getId() {
        return this.id;
    }

    @NotNull
    public final String getImageUrl() {
        return this.imageUrl;
    }

    @NotNull
    public final String getJumpUrl() {
        return this.jumpUrl;
    }

    @Nullable
    public final List<BannerBean> getList() {
        return this.list;
    }

    public final int getState() {
        return this.state;
    }

    @NotNull
    public final String getText1() {
        return this.text1;
    }

    @NotNull
    public final String getText2() {
        return this.text2;
    }

    public final int getViewType() {
        return this.viewType;
    }

    public int hashCode() {
        int hashCode = ((((((((((Integer.hashCode(this.viewType) * 31) + this.text1.hashCode()) * 31) + this.text2.hashCode()) * 31) + this.imageUrl.hashCode()) * 31) + Integer.hashCode(this.id)) * 31) + this.jumpUrl.hashCode()) * 31;
        List<BannerBean> list = this.list;
        return ((hashCode + (list == null ? 0 : list.hashCode())) * 31) + Integer.hashCode(this.state);
    }

    public final void setId(int i) {
        this.id = i;
    }

    public final void setImageUrl(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.imageUrl = str;
    }

    public final void setJumpUrl(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.jumpUrl = str;
    }

    public final void setList(@Nullable List<BannerBean> list) {
        this.list = list;
    }

    public final void setState(int i) {
        this.state = i;
    }

    public final void setText1(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.text1 = str;
    }

    public final void setText2(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.text2 = str;
    }

    public final void setViewType(int i) {
        this.viewType = i;
    }

    @NotNull
    public String toString() {
        return "SportRunItemBean(viewType=" + this.viewType + ", text1=" + this.text1 + ", text2=" + this.text2 + ", imageUrl=" + this.imageUrl + ", id=" + this.id + ", jumpUrl=" + this.jumpUrl + ", list=" + this.list + ", state=" + this.state + ")";
    }

    public /* synthetic */ SportRunItemBean(int i, String str, String str2, String str3, int i2, String str4, List list, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, (i4 & 2) != 0 ? "" : str, (i4 & 4) != 0 ? "" : str2, (i4 & 8) != 0 ? "" : str3, (i4 & 16) != 0 ? 0 : i2, (i4 & 32) == 0 ? str4 : "", (i4 & 64) != 0 ? null : list, (i4 & 128) == 0 ? i3 : 0);
    }
}
