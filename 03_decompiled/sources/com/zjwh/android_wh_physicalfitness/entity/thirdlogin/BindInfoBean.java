package com.zjwh.android_wh_physicalfitness.entity.thirdlogin;

import android.os.Parcel;
import android.os.Parcelable;
import com.cdo.oaps.ad.OapsKey;
import com.huawei.openalliance.ad.constant.br;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010\u0013\u001a\u00020\bHÆ\u0003J\u001f\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\b\u0010\u0015\u001a\u00020\bH\u0016J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\bHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0006HÖ\u0001J\u0018\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\bH\u0016R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006 "}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/thirdlogin/BindInfoBean;", "Landroid/os/Parcelable;", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "openIdToken", "", "loginType", "", "(Ljava/lang/String;I)V", "getLoginType", "()I", "setLoginType", "(I)V", "getOpenIdToken", "()Ljava/lang/String;", "setOpenIdToken", "(Ljava/lang/String;)V", "component1", "component2", "copy", "describeContents", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", br.f.z, "CREATOR", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class BindInfoBean implements Parcelable {

    /* renamed from: CREATOR, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private int loginType;

    @Nullable
    private String openIdToken;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u001d\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/thirdlogin/BindInfoBean$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/zjwh/android_wh_physicalfitness/entity/thirdlogin/BindInfoBean;", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", OapsKey.KEY_SIZE, "", "(I)[Lcom/zjwh/android_wh_physicalfitness/entity/thirdlogin/BindInfoBean;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* renamed from: com.zjwh.android_wh_physicalfitness.entity.thirdlogin.BindInfoBean$CREATOR, reason: from kotlin metadata */
    public static final class Companion implements Parcelable.Creator<BindInfoBean> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public BindInfoBean createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new BindInfoBean(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public BindInfoBean[] newArray(int size) {
            return new BindInfoBean[size];
        }
    }

    public BindInfoBean(@Nullable String str, int i) {
        this.openIdToken = str;
        this.loginType = i;
    }

    public static /* synthetic */ BindInfoBean copy$default(BindInfoBean bindInfoBean, String str, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = bindInfoBean.openIdToken;
        }
        if ((i2 & 2) != 0) {
            i = bindInfoBean.loginType;
        }
        return bindInfoBean.copy(str, i);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final String getOpenIdToken() {
        return this.openIdToken;
    }

    /* renamed from: component2, reason: from getter */
    public final int getLoginType() {
        return this.loginType;
    }

    @NotNull
    public final BindInfoBean copy(@Nullable String openIdToken, int loginType) {
        return new BindInfoBean(openIdToken, loginType);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BindInfoBean)) {
            return false;
        }
        BindInfoBean bindInfoBean = (BindInfoBean) other;
        return Intrinsics.areEqual(this.openIdToken, bindInfoBean.openIdToken) && this.loginType == bindInfoBean.loginType;
    }

    public final int getLoginType() {
        return this.loginType;
    }

    @Nullable
    public final String getOpenIdToken() {
        return this.openIdToken;
    }

    public int hashCode() {
        String str = this.openIdToken;
        return ((str == null ? 0 : str.hashCode()) * 31) + Integer.hashCode(this.loginType);
    }

    public final void setLoginType(int i) {
        this.loginType = i;
    }

    public final void setOpenIdToken(@Nullable String str) {
        this.openIdToken = str;
    }

    @NotNull
    public String toString() {
        return "BindInfoBean(openIdToken=" + this.openIdToken + ", loginType=" + this.loginType + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.openIdToken);
        parcel.writeInt(this.loginType);
    }

    public /* synthetic */ BindInfoBean(String str, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, i);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BindInfoBean(@NotNull Parcel parcel) {
        this(parcel.readString(), parcel.readInt());
        Intrinsics.checkNotNullParameter(parcel, "parcel");
    }
}
