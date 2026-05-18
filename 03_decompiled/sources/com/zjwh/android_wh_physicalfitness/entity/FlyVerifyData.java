package com.zjwh.android_wh_physicalfitness.entity;

import android.os.Parcel;
import android.os.Parcelable;
import com.cdo.oaps.ad.OapsKey;
import com.huawei.openalliance.ad.constant.br;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\b\u0018\u0000 #2\u00020\u0001:\u0001#B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B7\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\u0006¢\u0006\u0002\u0010\u000bJ\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÆ\u0003J;\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u0006HÆ\u0001J\b\u0010\u0018\u001a\u00020\u0019H\u0016J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001f\u001a\u00020\u0006HÖ\u0001J\u0018\u0010 \u001a\u00020!2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\"\u001a\u00020\u0019H\u0016R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\t\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\n\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\r¨\u0006$"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/FlyVerifyData;", "Landroid/os/Parcelable;", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "securityPhone", "", "operator", "privacyName", "privacyUrl", "slogan", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getOperator", "()Ljava/lang/String;", "getPrivacyName", "getPrivacyUrl", "getSecurityPhone", "getSlogan", "component1", "component2", "component3", "component4", "component5", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", br.f.z, "CREATOR", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class FlyVerifyData implements Parcelable {

    /* renamed from: CREATOR, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final String operator;

    @NotNull
    private final String privacyName;

    @NotNull
    private final String privacyUrl;

    @NotNull
    private final String securityPhone;

    @NotNull
    private final String slogan;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u001d\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/FlyVerifyData$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/zjwh/android_wh_physicalfitness/entity/FlyVerifyData;", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", OapsKey.KEY_SIZE, "", "(I)[Lcom/zjwh/android_wh_physicalfitness/entity/FlyVerifyData;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* renamed from: com.zjwh.android_wh_physicalfitness.entity.FlyVerifyData$CREATOR, reason: from kotlin metadata */
    public static final class Companion implements Parcelable.Creator<FlyVerifyData> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public FlyVerifyData createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new FlyVerifyData(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public FlyVerifyData[] newArray(int size) {
            return new FlyVerifyData[size];
        }
    }

    public FlyVerifyData() {
        this(null, null, null, null, null, 31, null);
    }

    public static /* synthetic */ FlyVerifyData copy$default(FlyVerifyData flyVerifyData, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = flyVerifyData.securityPhone;
        }
        if ((i & 2) != 0) {
            str2 = flyVerifyData.operator;
        }
        String str6 = str2;
        if ((i & 4) != 0) {
            str3 = flyVerifyData.privacyName;
        }
        String str7 = str3;
        if ((i & 8) != 0) {
            str4 = flyVerifyData.privacyUrl;
        }
        String str8 = str4;
        if ((i & 16) != 0) {
            str5 = flyVerifyData.slogan;
        }
        return flyVerifyData.copy(str, str6, str7, str8, str5);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getSecurityPhone() {
        return this.securityPhone;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getOperator() {
        return this.operator;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getPrivacyName() {
        return this.privacyName;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getPrivacyUrl() {
        return this.privacyUrl;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final String getSlogan() {
        return this.slogan;
    }

    @NotNull
    public final FlyVerifyData copy(@NotNull String securityPhone, @NotNull String operator, @NotNull String privacyName, @NotNull String privacyUrl, @NotNull String slogan) {
        Intrinsics.checkNotNullParameter(securityPhone, "securityPhone");
        Intrinsics.checkNotNullParameter(operator, "operator");
        Intrinsics.checkNotNullParameter(privacyName, "privacyName");
        Intrinsics.checkNotNullParameter(privacyUrl, "privacyUrl");
        Intrinsics.checkNotNullParameter(slogan, "slogan");
        return new FlyVerifyData(securityPhone, operator, privacyName, privacyUrl, slogan);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlyVerifyData)) {
            return false;
        }
        FlyVerifyData flyVerifyData = (FlyVerifyData) other;
        return Intrinsics.areEqual(this.securityPhone, flyVerifyData.securityPhone) && Intrinsics.areEqual(this.operator, flyVerifyData.operator) && Intrinsics.areEqual(this.privacyName, flyVerifyData.privacyName) && Intrinsics.areEqual(this.privacyUrl, flyVerifyData.privacyUrl) && Intrinsics.areEqual(this.slogan, flyVerifyData.slogan);
    }

    @NotNull
    public final String getOperator() {
        return this.operator;
    }

    @NotNull
    public final String getPrivacyName() {
        return this.privacyName;
    }

    @NotNull
    public final String getPrivacyUrl() {
        return this.privacyUrl;
    }

    @NotNull
    public final String getSecurityPhone() {
        return this.securityPhone;
    }

    @NotNull
    public final String getSlogan() {
        return this.slogan;
    }

    public int hashCode() {
        return (((((((this.securityPhone.hashCode() * 31) + this.operator.hashCode()) * 31) + this.privacyName.hashCode()) * 31) + this.privacyUrl.hashCode()) * 31) + this.slogan.hashCode();
    }

    @NotNull
    public String toString() {
        return "FlyVerifyData(securityPhone=" + this.securityPhone + ", operator=" + this.operator + ", privacyName=" + this.privacyName + ", privacyUrl=" + this.privacyUrl + ", slogan=" + this.slogan + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.securityPhone);
        parcel.writeString(this.operator);
        parcel.writeString(this.privacyName);
        parcel.writeString(this.privacyUrl);
        parcel.writeString(this.slogan);
    }

    public FlyVerifyData(@NotNull String securityPhone, @NotNull String operator, @NotNull String privacyName, @NotNull String privacyUrl, @NotNull String slogan) {
        Intrinsics.checkNotNullParameter(securityPhone, "securityPhone");
        Intrinsics.checkNotNullParameter(operator, "operator");
        Intrinsics.checkNotNullParameter(privacyName, "privacyName");
        Intrinsics.checkNotNullParameter(privacyUrl, "privacyUrl");
        Intrinsics.checkNotNullParameter(slogan, "slogan");
        this.securityPhone = securityPhone;
        this.operator = operator;
        this.privacyName = privacyName;
        this.privacyUrl = privacyUrl;
        this.slogan = slogan;
    }

    public /* synthetic */ FlyVerifyData(String str, String str2, String str3, String str4, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4, (i & 16) != 0 ? "" : str5);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public FlyVerifyData(@org.jetbrains.annotations.NotNull android.os.Parcel r9) {
        /*
            r8 = this;
            java.lang.String r0 = "parcel"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = r9.readString()
            java.lang.String r1 = ""
            if (r0 != 0) goto Lf
            r3 = r1
            goto L10
        Lf:
            r3 = r0
        L10:
            java.lang.String r0 = r9.readString()
            if (r0 != 0) goto L18
            r4 = r1
            goto L19
        L18:
            r4 = r0
        L19:
            java.lang.String r0 = r9.readString()
            if (r0 != 0) goto L21
            r5 = r1
            goto L22
        L21:
            r5 = r0
        L22:
            java.lang.String r0 = r9.readString()
            if (r0 != 0) goto L2a
            r6 = r1
            goto L2b
        L2a:
            r6 = r0
        L2b:
            java.lang.String r9 = r9.readString()
            if (r9 != 0) goto L33
            r7 = r1
            goto L34
        L33:
            r7 = r9
        L34:
            r2 = r8
            r2.<init>(r3, r4, r5, r6, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.entity.FlyVerifyData.<init>(android.os.Parcel):void");
    }
}
