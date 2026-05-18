package com.zjwh.android_wh_physicalfitness.utils.geetst;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J1\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0018"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/geetst/Gt4SdkSuccessFields;", "", "lotNumber", "", "passToken", "genTime", "captchaOutput", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCaptchaOutput", "()Ljava/lang/String;", "getGenTime", "getLotNumber", "getPassToken", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final /* data */ class Gt4SdkSuccessFields {

    @NotNull
    private final String captchaOutput;

    @NotNull
    private final String genTime;

    @NotNull
    private final String lotNumber;

    @NotNull
    private final String passToken;

    public Gt4SdkSuccessFields(@NotNull String lotNumber, @NotNull String passToken, @NotNull String genTime, @NotNull String captchaOutput) {
        Intrinsics.checkNotNullParameter(lotNumber, "lotNumber");
        Intrinsics.checkNotNullParameter(passToken, "passToken");
        Intrinsics.checkNotNullParameter(genTime, "genTime");
        Intrinsics.checkNotNullParameter(captchaOutput, "captchaOutput");
        this.lotNumber = lotNumber;
        this.passToken = passToken;
        this.genTime = genTime;
        this.captchaOutput = captchaOutput;
    }

    public static /* synthetic */ Gt4SdkSuccessFields copy$default(Gt4SdkSuccessFields gt4SdkSuccessFields, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = gt4SdkSuccessFields.lotNumber;
        }
        if ((i & 2) != 0) {
            str2 = gt4SdkSuccessFields.passToken;
        }
        if ((i & 4) != 0) {
            str3 = gt4SdkSuccessFields.genTime;
        }
        if ((i & 8) != 0) {
            str4 = gt4SdkSuccessFields.captchaOutput;
        }
        return gt4SdkSuccessFields.copy(str, str2, str3, str4);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getLotNumber() {
        return this.lotNumber;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getPassToken() {
        return this.passToken;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getGenTime() {
        return this.genTime;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getCaptchaOutput() {
        return this.captchaOutput;
    }

    @NotNull
    public final Gt4SdkSuccessFields copy(@NotNull String lotNumber, @NotNull String passToken, @NotNull String genTime, @NotNull String captchaOutput) {
        Intrinsics.checkNotNullParameter(lotNumber, "lotNumber");
        Intrinsics.checkNotNullParameter(passToken, "passToken");
        Intrinsics.checkNotNullParameter(genTime, "genTime");
        Intrinsics.checkNotNullParameter(captchaOutput, "captchaOutput");
        return new Gt4SdkSuccessFields(lotNumber, passToken, genTime, captchaOutput);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Gt4SdkSuccessFields)) {
            return false;
        }
        Gt4SdkSuccessFields gt4SdkSuccessFields = (Gt4SdkSuccessFields) other;
        return Intrinsics.areEqual(this.lotNumber, gt4SdkSuccessFields.lotNumber) && Intrinsics.areEqual(this.passToken, gt4SdkSuccessFields.passToken) && Intrinsics.areEqual(this.genTime, gt4SdkSuccessFields.genTime) && Intrinsics.areEqual(this.captchaOutput, gt4SdkSuccessFields.captchaOutput);
    }

    @NotNull
    public final String getCaptchaOutput() {
        return this.captchaOutput;
    }

    @NotNull
    public final String getGenTime() {
        return this.genTime;
    }

    @NotNull
    public final String getLotNumber() {
        return this.lotNumber;
    }

    @NotNull
    public final String getPassToken() {
        return this.passToken;
    }

    public int hashCode() {
        return (((((this.lotNumber.hashCode() * 31) + this.passToken.hashCode()) * 31) + this.genTime.hashCode()) * 31) + this.captchaOutput.hashCode();
    }

    @NotNull
    public String toString() {
        return "Gt4SdkSuccessFields(lotNumber=" + this.lotNumber + ", passToken=" + this.passToken + ", genTime=" + this.genTime + ", captchaOutput=" + this.captchaOutput + ")";
    }
}
