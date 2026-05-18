package com.zjwh.android_wh_physicalfitness.entity.homepage;

import android.os.Parcel;
import android.os.Parcelable;
import com.cdo.oaps.ad.OapsKey;
import com.huawei.openalliance.ad.constant.br;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\"\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\b\u0018\u0000 82\u00020\u0001:\u00018B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004Bs\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0012J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010*\u001a\u00020\rHÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u008b\u0001\u0010-\u001a\u00020\u00002\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\b\u0010.\u001a\u00020\rH\u0016J\u0013\u0010/\u001a\u0002002\b\u00101\u001a\u0004\u0018\u000102HÖ\u0003J\t\u00103\u001a\u00020\rHÖ\u0001J\t\u00104\u001a\u00020\u0006HÖ\u0001J\u0018\u00105\u001a\u0002062\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u00107\u001a\u00020\rH\u0016R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0014\"\u0004\b\u0016\u0010\u0017R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0014R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0014R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0014R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0014R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0014R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0014R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0014¨\u00069"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/homepage/HomepageBounceBean;", "Landroid/os/Parcelable;", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "bounceId", "", "imgUrl", "mainTitle", "subTitle", "btnText", "targetUrl", "bounceType", "", "irregularImgUrl", "adExposingCodes", "hushId", "clickLinkNew", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAdExposingCodes", "()Ljava/lang/String;", "getBounceId", "setBounceId", "(Ljava/lang/String;)V", "getBounceType", "()I", "getBtnText", "getClickLinkNew", "getHushId", "getImgUrl", "getIrregularImgUrl", "getMainTitle", "getSubTitle", "getTargetUrl", "component1", "component10", "component11", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "describeContents", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", br.f.z, "CREATOR", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class HomepageBounceBean implements Parcelable {

    /* renamed from: CREATOR, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private final String adExposingCodes;

    @Nullable
    private String bounceId;
    private final int bounceType;

    @Nullable
    private final String btnText;

    @Nullable
    private final String clickLinkNew;

    @Nullable
    private final String hushId;

    @Nullable
    private final String imgUrl;

    @Nullable
    private final String irregularImgUrl;

    @Nullable
    private final String mainTitle;

    @Nullable
    private final String subTitle;

    @Nullable
    private final String targetUrl;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u001d\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/homepage/HomepageBounceBean$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/zjwh/android_wh_physicalfitness/entity/homepage/HomepageBounceBean;", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", OapsKey.KEY_SIZE, "", "(I)[Lcom/zjwh/android_wh_physicalfitness/entity/homepage/HomepageBounceBean;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* renamed from: com.zjwh.android_wh_physicalfitness.entity.homepage.HomepageBounceBean$CREATOR, reason: from kotlin metadata */
    public static final class Companion implements Parcelable.Creator<HomepageBounceBean> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public HomepageBounceBean createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new HomepageBounceBean(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public HomepageBounceBean[] newArray(int size) {
            return new HomepageBounceBean[size];
        }
    }

    public HomepageBounceBean(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, int i, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10) {
        this.bounceId = str;
        this.imgUrl = str2;
        this.mainTitle = str3;
        this.subTitle = str4;
        this.btnText = str5;
        this.targetUrl = str6;
        this.bounceType = i;
        this.irregularImgUrl = str7;
        this.adExposingCodes = str8;
        this.hushId = str9;
        this.clickLinkNew = str10;
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final String getBounceId() {
        return this.bounceId;
    }

    @Nullable
    /* renamed from: component10, reason: from getter */
    public final String getHushId() {
        return this.hushId;
    }

    @Nullable
    /* renamed from: component11, reason: from getter */
    public final String getClickLinkNew() {
        return this.clickLinkNew;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final String getImgUrl() {
        return this.imgUrl;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final String getMainTitle() {
        return this.mainTitle;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final String getSubTitle() {
        return this.subTitle;
    }

    @Nullable
    /* renamed from: component5, reason: from getter */
    public final String getBtnText() {
        return this.btnText;
    }

    @Nullable
    /* renamed from: component6, reason: from getter */
    public final String getTargetUrl() {
        return this.targetUrl;
    }

    /* renamed from: component7, reason: from getter */
    public final int getBounceType() {
        return this.bounceType;
    }

    @Nullable
    /* renamed from: component8, reason: from getter */
    public final String getIrregularImgUrl() {
        return this.irregularImgUrl;
    }

    @Nullable
    /* renamed from: component9, reason: from getter */
    public final String getAdExposingCodes() {
        return this.adExposingCodes;
    }

    @NotNull
    public final HomepageBounceBean copy(@Nullable String bounceId, @Nullable String imgUrl, @Nullable String mainTitle, @Nullable String subTitle, @Nullable String btnText, @Nullable String targetUrl, int bounceType, @Nullable String irregularImgUrl, @Nullable String adExposingCodes, @Nullable String hushId, @Nullable String clickLinkNew) {
        return new HomepageBounceBean(bounceId, imgUrl, mainTitle, subTitle, btnText, targetUrl, bounceType, irregularImgUrl, adExposingCodes, hushId, clickLinkNew);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HomepageBounceBean)) {
            return false;
        }
        HomepageBounceBean homepageBounceBean = (HomepageBounceBean) other;
        return Intrinsics.areEqual(this.bounceId, homepageBounceBean.bounceId) && Intrinsics.areEqual(this.imgUrl, homepageBounceBean.imgUrl) && Intrinsics.areEqual(this.mainTitle, homepageBounceBean.mainTitle) && Intrinsics.areEqual(this.subTitle, homepageBounceBean.subTitle) && Intrinsics.areEqual(this.btnText, homepageBounceBean.btnText) && Intrinsics.areEqual(this.targetUrl, homepageBounceBean.targetUrl) && this.bounceType == homepageBounceBean.bounceType && Intrinsics.areEqual(this.irregularImgUrl, homepageBounceBean.irregularImgUrl) && Intrinsics.areEqual(this.adExposingCodes, homepageBounceBean.adExposingCodes) && Intrinsics.areEqual(this.hushId, homepageBounceBean.hushId) && Intrinsics.areEqual(this.clickLinkNew, homepageBounceBean.clickLinkNew);
    }

    @Nullable
    public final String getAdExposingCodes() {
        return this.adExposingCodes;
    }

    @Nullable
    public final String getBounceId() {
        return this.bounceId;
    }

    public final int getBounceType() {
        return this.bounceType;
    }

    @Nullable
    public final String getBtnText() {
        return this.btnText;
    }

    @Nullable
    public final String getClickLinkNew() {
        return this.clickLinkNew;
    }

    @Nullable
    public final String getHushId() {
        return this.hushId;
    }

    @Nullable
    public final String getImgUrl() {
        return this.imgUrl;
    }

    @Nullable
    public final String getIrregularImgUrl() {
        return this.irregularImgUrl;
    }

    @Nullable
    public final String getMainTitle() {
        return this.mainTitle;
    }

    @Nullable
    public final String getSubTitle() {
        return this.subTitle;
    }

    @Nullable
    public final String getTargetUrl() {
        return this.targetUrl;
    }

    public int hashCode() {
        String str = this.bounceId;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.imgUrl;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.mainTitle;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.subTitle;
        int hashCode4 = (hashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.btnText;
        int hashCode5 = (hashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.targetUrl;
        int hashCode6 = (((hashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31) + Integer.hashCode(this.bounceType)) * 31;
        String str7 = this.irregularImgUrl;
        int hashCode7 = (hashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.adExposingCodes;
        int hashCode8 = (hashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.hushId;
        int hashCode9 = (hashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.clickLinkNew;
        return hashCode9 + (str10 != null ? str10.hashCode() : 0);
    }

    public final void setBounceId(@Nullable String str) {
        this.bounceId = str;
    }

    @NotNull
    public String toString() {
        return "HomepageBounceBean(bounceId=" + this.bounceId + ", imgUrl=" + this.imgUrl + ", mainTitle=" + this.mainTitle + ", subTitle=" + this.subTitle + ", btnText=" + this.btnText + ", targetUrl=" + this.targetUrl + ", bounceType=" + this.bounceType + ", irregularImgUrl=" + this.irregularImgUrl + ", adExposingCodes=" + this.adExposingCodes + ", hushId=" + this.hushId + ", clickLinkNew=" + this.clickLinkNew + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.bounceId);
        parcel.writeString(this.imgUrl);
        parcel.writeString(this.mainTitle);
        parcel.writeString(this.subTitle);
        parcel.writeString(this.btnText);
        parcel.writeString(this.targetUrl);
        parcel.writeInt(this.bounceType);
        parcel.writeString(this.irregularImgUrl);
        parcel.writeString(this.adExposingCodes);
        parcel.writeString(this.hushId);
        parcel.writeString(this.clickLinkNew);
    }

    public /* synthetic */ HomepageBounceBean(String str, String str2, String str3, String str4, String str5, String str6, int i, String str7, String str8, String str9, String str10, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, str6, (i2 & 64) != 0 ? 0 : i, str7, str8, str9, str10);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HomepageBounceBean(@NotNull Parcel parcel) {
        this(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        Intrinsics.checkNotNullParameter(parcel, "parcel");
    }
}
