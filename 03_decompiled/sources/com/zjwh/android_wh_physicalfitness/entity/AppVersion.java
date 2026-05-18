package com.zjwh.android_wh_physicalfitness.entity;

import android.os.Parcel;
import android.os.Parcelable;
import com.cdo.oaps.ad.OapsKey;
import com.huawei.hms.push.AttributionReporter;
import com.huawei.openalliance.ad.constant.br;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b#\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\b\u0018\u0000 :2\u00020\u0001:\u0001:B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004BW\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\t\u0012\u0006\u0010\u000f\u001a\u00020\t¢\u0006\u0002\u0010\u0010J\u000b\u0010&\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010(\u001a\u00020\tHÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010+\u001a\u00020\rHÆ\u0003J\t\u0010,\u001a\u00020\tHÆ\u0003J\t\u0010-\u001a\u00020\tHÆ\u0003Ja\u0010.\u001a\u00020\u00002\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\t2\b\b\u0002\u0010\u000f\u001a\u00020\tHÆ\u0001J\b\u0010/\u001a\u00020\tH\u0016J\u0013\u00100\u001a\u0002012\b\u00102\u001a\u0004\u0018\u000103HÖ\u0003J\u0006\u00104\u001a\u000201J\t\u00105\u001a\u00020\tHÖ\u0001J\t\u00106\u001a\u00020\u0006HÖ\u0001J\u0018\u00107\u001a\u0002082\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u00109\u001a\u00020\tH\u0016R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u000e\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0012\"\u0004\b\u001a\u0010\u0014R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\u0016\"\u0004\b\u001b\u0010\u0018R\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001a\u0010\u000f\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0016\"\u0004\b!\u0010\u0018R\u001c\u0010\n\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0012\"\u0004\b#\u0010\u0014R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0012\"\u0004\b%\u0010\u0014¨\u0006;"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/AppVersion;", "Landroid/os/Parcelable;", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", AttributionReporter.APP_VERSION, "", "downloadUrl", "isForse", "", "updateMsg", "updateType", "pkgSize", "", "delayWaitTime", "updateModel", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;DII)V", "getAppVersion", "()Ljava/lang/String;", "setAppVersion", "(Ljava/lang/String;)V", "getDelayWaitTime", "()I", "setDelayWaitTime", "(I)V", "getDownloadUrl", "setDownloadUrl", "setForse", "getPkgSize", "()D", "setPkgSize", "(D)V", "getUpdateModel", "setUpdateModel", "getUpdateMsg", "setUpdateMsg", "getUpdateType", "setUpdateType", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "describeContents", "equals", "", "other", "", "gotoMarket", "hashCode", "toString", "writeToParcel", "", br.f.z, "CREATOR", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class AppVersion implements Parcelable {

    /* renamed from: CREATOR, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private String appVersion;
    private int delayWaitTime;

    @Nullable
    private String downloadUrl;
    private int isForse;
    private double pkgSize;
    private int updateModel;

    @Nullable
    private String updateMsg;

    @Nullable
    private String updateType;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u001d\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/AppVersion$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/zjwh/android_wh_physicalfitness/entity/AppVersion;", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", OapsKey.KEY_SIZE, "", "(I)[Lcom/zjwh/android_wh_physicalfitness/entity/AppVersion;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* renamed from: com.zjwh.android_wh_physicalfitness.entity.AppVersion$CREATOR, reason: from kotlin metadata */
    public static final class Companion implements Parcelable.Creator<AppVersion> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public AppVersion createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new AppVersion(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public AppVersion[] newArray(int size) {
            return new AppVersion[size];
        }
    }

    public AppVersion(@Nullable String str, @Nullable String str2, int i, @Nullable String str3, @Nullable String str4, double d, int i2, int i3) {
        this.appVersion = str;
        this.downloadUrl = str2;
        this.isForse = i;
        this.updateMsg = str3;
        this.updateType = str4;
        this.pkgSize = d;
        this.delayWaitTime = i2;
        this.updateModel = i3;
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final String getAppVersion() {
        return this.appVersion;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final String getDownloadUrl() {
        return this.downloadUrl;
    }

    /* renamed from: component3, reason: from getter */
    public final int getIsForse() {
        return this.isForse;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final String getUpdateMsg() {
        return this.updateMsg;
    }

    @Nullable
    /* renamed from: component5, reason: from getter */
    public final String getUpdateType() {
        return this.updateType;
    }

    /* renamed from: component6, reason: from getter */
    public final double getPkgSize() {
        return this.pkgSize;
    }

    /* renamed from: component7, reason: from getter */
    public final int getDelayWaitTime() {
        return this.delayWaitTime;
    }

    /* renamed from: component8, reason: from getter */
    public final int getUpdateModel() {
        return this.updateModel;
    }

    @NotNull
    public final AppVersion copy(@Nullable String appVersion, @Nullable String downloadUrl, int isForse, @Nullable String updateMsg, @Nullable String updateType, double pkgSize, int delayWaitTime, int updateModel) {
        return new AppVersion(appVersion, downloadUrl, isForse, updateMsg, updateType, pkgSize, delayWaitTime, updateModel);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AppVersion)) {
            return false;
        }
        AppVersion appVersion = (AppVersion) other;
        return Intrinsics.areEqual(this.appVersion, appVersion.appVersion) && Intrinsics.areEqual(this.downloadUrl, appVersion.downloadUrl) && this.isForse == appVersion.isForse && Intrinsics.areEqual(this.updateMsg, appVersion.updateMsg) && Intrinsics.areEqual(this.updateType, appVersion.updateType) && Double.compare(this.pkgSize, appVersion.pkgSize) == 0 && this.delayWaitTime == appVersion.delayWaitTime && this.updateModel == appVersion.updateModel;
    }

    @Nullable
    public final String getAppVersion() {
        return this.appVersion;
    }

    public final int getDelayWaitTime() {
        return this.delayWaitTime;
    }

    @Nullable
    public final String getDownloadUrl() {
        return this.downloadUrl;
    }

    public final double getPkgSize() {
        return this.pkgSize;
    }

    public final int getUpdateModel() {
        return this.updateModel;
    }

    @Nullable
    public final String getUpdateMsg() {
        return this.updateMsg;
    }

    @Nullable
    public final String getUpdateType() {
        return this.updateType;
    }

    public final boolean gotoMarket() {
        return this.updateModel == 2;
    }

    public int hashCode() {
        String str = this.appVersion;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.downloadUrl;
        int hashCode2 = (((hashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + Integer.hashCode(this.isForse)) * 31;
        String str3 = this.updateMsg;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.updateType;
        return ((((((hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31) + Double.hashCode(this.pkgSize)) * 31) + Integer.hashCode(this.delayWaitTime)) * 31) + Integer.hashCode(this.updateModel);
    }

    public final int isForse() {
        return this.isForse;
    }

    public final void setAppVersion(@Nullable String str) {
        this.appVersion = str;
    }

    public final void setDelayWaitTime(int i) {
        this.delayWaitTime = i;
    }

    public final void setDownloadUrl(@Nullable String str) {
        this.downloadUrl = str;
    }

    public final void setForse(int i) {
        this.isForse = i;
    }

    public final void setPkgSize(double d) {
        this.pkgSize = d;
    }

    public final void setUpdateModel(int i) {
        this.updateModel = i;
    }

    public final void setUpdateMsg(@Nullable String str) {
        this.updateMsg = str;
    }

    public final void setUpdateType(@Nullable String str) {
        this.updateType = str;
    }

    @NotNull
    public String toString() {
        return "AppVersion(appVersion=" + this.appVersion + ", downloadUrl=" + this.downloadUrl + ", isForse=" + this.isForse + ", updateMsg=" + this.updateMsg + ", updateType=" + this.updateType + ", pkgSize=" + this.pkgSize + ", delayWaitTime=" + this.delayWaitTime + ", updateModel=" + this.updateModel + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.appVersion);
        parcel.writeString(this.downloadUrl);
        parcel.writeInt(this.isForse);
        parcel.writeString(this.updateMsg);
        parcel.writeString(this.updateType);
        parcel.writeDouble(this.pkgSize);
        parcel.writeInt(this.delayWaitTime);
        parcel.writeInt(this.updateModel);
    }

    public /* synthetic */ AppVersion(String str, String str2, int i, String str3, String str4, double d, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? null : str, (i4 & 2) != 0 ? null : str2, (i4 & 4) != 0 ? 0 : i, (i4 & 8) != 0 ? null : str3, (i4 & 16) != 0 ? null : str4, d, i2, i3);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AppVersion(@NotNull Parcel parcel) {
        this(parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readDouble(), parcel.readInt(), parcel.readInt());
        Intrinsics.checkNotNullParameter(parcel, "parcel");
    }
}
