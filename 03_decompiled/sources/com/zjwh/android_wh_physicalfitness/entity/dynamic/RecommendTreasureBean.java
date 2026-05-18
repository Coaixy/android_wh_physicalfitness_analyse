package com.zjwh.android_wh_physicalfitness.entity.dynamic;

import com.bytedance.pangle.provider.ContentProviderManager;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b-\b\u0086\b\u0018\u00002\u00020\u0001B_\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\t\u0012\b\b\u0002\u0010\r\u001a\u00020\t\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003¢\u0006\u0002\u0010\u000fJ\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0007HÆ\u0003J\t\u0010.\u001a\u00020\tHÆ\u0003J\t\u0010/\u001a\u00020\u000bHÆ\u0003J\t\u00100\u001a\u00020\tHÆ\u0003J\t\u00101\u001a\u00020\tHÆ\u0003J\t\u00102\u001a\u00020\u0003HÆ\u0003Jc\u00103\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\t2\b\b\u0002\u0010\u000e\u001a\u00020\u0003HÆ\u0001J\u0013\u00104\u001a\u00020\u000b2\b\u00105\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00106\u001a\u00020\tHÖ\u0001J\t\u00107\u001a\u00020\u0003HÖ\u0001R\u001e\u0010\f\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001e\u0010\u0005\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\r\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0011\"\u0004\b\u0019\u0010\u0013R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0015\"\u0004\b\u001b\u0010\u0017R\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001a\u0010\u000e\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0015\"\u0004\b!\u0010\u0017R\u001e\u0010\u0006\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001e\u0010\b\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0011\"\u0004\b'\u0010\u0013R\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u0015\"\u0004\b)\u0010\u0017¨\u00068"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/dynamic/RecommendTreasureBean;", "", "id", "", "video_title", "cover", "v_price", "", "video_order_count", "", "select", "", "businessType", "goodsType", ContentProviderManager.PROVIDER_URI, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DIZIILjava/lang/String;)V", "getBusinessType", "()I", "setBusinessType", "(I)V", "getCover", "()Ljava/lang/String;", "setCover", "(Ljava/lang/String;)V", "getGoodsType", "setGoodsType", "getId", "setId", "getSelect", "()Z", "setSelect", "(Z)V", "getUri", "setUri", "getV_price", "()D", "setV_price", "(D)V", "getVideo_order_count", "setVideo_order_count", "getVideo_title", "setVideo_title", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class RecommendTreasureBean {

    @SerializedName("type")
    private int businessType;

    @SerializedName(alternate = {"logoImg"}, value = "cover")
    @NotNull
    private String cover;
    private int goodsType;

    @SerializedName(alternate = {"productId"}, value = "id")
    @NotNull
    private String id;
    private boolean select;

    @NotNull
    private String uri;

    @SerializedName(alternate = {"salesPrice"}, value = "v_price")
    private double v_price;

    @SerializedName(alternate = {"totalSales"}, value = "video_order_count")
    private int video_order_count;

    @SerializedName(alternate = {"productName"}, value = "video_title")
    @NotNull
    private String video_title;

    public RecommendTreasureBean() {
        this(null, null, null, 0.0d, 0, false, 0, 0, null, 511, null);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getVideo_title() {
        return this.video_title;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getCover() {
        return this.cover;
    }

    /* renamed from: component4, reason: from getter */
    public final double getV_price() {
        return this.v_price;
    }

    /* renamed from: component5, reason: from getter */
    public final int getVideo_order_count() {
        return this.video_order_count;
    }

    /* renamed from: component6, reason: from getter */
    public final boolean getSelect() {
        return this.select;
    }

    /* renamed from: component7, reason: from getter */
    public final int getBusinessType() {
        return this.businessType;
    }

    /* renamed from: component8, reason: from getter */
    public final int getGoodsType() {
        return this.goodsType;
    }

    @NotNull
    /* renamed from: component9, reason: from getter */
    public final String getUri() {
        return this.uri;
    }

    @NotNull
    public final RecommendTreasureBean copy(@NotNull String id, @NotNull String video_title, @NotNull String cover, double v_price, int video_order_count, boolean select, int businessType, int goodsType, @NotNull String uri) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(video_title, "video_title");
        Intrinsics.checkNotNullParameter(cover, "cover");
        Intrinsics.checkNotNullParameter(uri, "uri");
        return new RecommendTreasureBean(id, video_title, cover, v_price, video_order_count, select, businessType, goodsType, uri);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecommendTreasureBean)) {
            return false;
        }
        RecommendTreasureBean recommendTreasureBean = (RecommendTreasureBean) other;
        return Intrinsics.areEqual(this.id, recommendTreasureBean.id) && Intrinsics.areEqual(this.video_title, recommendTreasureBean.video_title) && Intrinsics.areEqual(this.cover, recommendTreasureBean.cover) && Double.compare(this.v_price, recommendTreasureBean.v_price) == 0 && this.video_order_count == recommendTreasureBean.video_order_count && this.select == recommendTreasureBean.select && this.businessType == recommendTreasureBean.businessType && this.goodsType == recommendTreasureBean.goodsType && Intrinsics.areEqual(this.uri, recommendTreasureBean.uri);
    }

    public final int getBusinessType() {
        return this.businessType;
    }

    @NotNull
    public final String getCover() {
        return this.cover;
    }

    public final int getGoodsType() {
        return this.goodsType;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    public final boolean getSelect() {
        return this.select;
    }

    @NotNull
    public final String getUri() {
        return this.uri;
    }

    public final double getV_price() {
        return this.v_price;
    }

    public final int getVideo_order_count() {
        return this.video_order_count;
    }

    @NotNull
    public final String getVideo_title() {
        return this.video_title;
    }

    public int hashCode() {
        return (((((((((((((((this.id.hashCode() * 31) + this.video_title.hashCode()) * 31) + this.cover.hashCode()) * 31) + Double.hashCode(this.v_price)) * 31) + Integer.hashCode(this.video_order_count)) * 31) + Boolean.hashCode(this.select)) * 31) + Integer.hashCode(this.businessType)) * 31) + Integer.hashCode(this.goodsType)) * 31) + this.uri.hashCode();
    }

    public final void setBusinessType(int i) {
        this.businessType = i;
    }

    public final void setCover(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.cover = str;
    }

    public final void setGoodsType(int i) {
        this.goodsType = i;
    }

    public final void setId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.id = str;
    }

    public final void setSelect(boolean z) {
        this.select = z;
    }

    public final void setUri(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.uri = str;
    }

    public final void setV_price(double d) {
        this.v_price = d;
    }

    public final void setVideo_order_count(int i) {
        this.video_order_count = i;
    }

    public final void setVideo_title(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.video_title = str;
    }

    @NotNull
    public String toString() {
        return "RecommendTreasureBean(id=" + this.id + ", video_title=" + this.video_title + ", cover=" + this.cover + ", v_price=" + this.v_price + ", video_order_count=" + this.video_order_count + ", select=" + this.select + ", businessType=" + this.businessType + ", goodsType=" + this.goodsType + ", uri=" + this.uri + ")";
    }

    public RecommendTreasureBean(@NotNull String id, @NotNull String video_title, @NotNull String cover, double d, int i, boolean z, int i2, int i3, @NotNull String uri) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(video_title, "video_title");
        Intrinsics.checkNotNullParameter(cover, "cover");
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.id = id;
        this.video_title = video_title;
        this.cover = cover;
        this.v_price = d;
        this.video_order_count = i;
        this.select = z;
        this.businessType = i2;
        this.goodsType = i3;
        this.uri = uri;
    }

    public /* synthetic */ RecommendTreasureBean(String str, String str2, String str3, double d, int i, boolean z, int i2, int i3, String str4, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? "" : str, (i4 & 2) != 0 ? "" : str2, (i4 & 4) != 0 ? "" : str3, (i4 & 8) != 0 ? 0.0d : d, (i4 & 16) != 0 ? 0 : i, (i4 & 32) != 0 ? false : z, (i4 & 64) != 0 ? 0 : i2, (i4 & 128) == 0 ? i3 : 0, (i4 & 256) == 0 ? str4 : "");
    }
}
