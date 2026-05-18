package com.zjwh.android_wh_physicalfitness.entity.sport;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0013"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/sport/FaceContractBean;", "", "url", "", "checkStatus", "", "(Ljava/lang/String;Z)V", "getCheckStatus", "()Z", "getUrl", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class FaceContractBean {
    private final boolean checkStatus;

    @NotNull
    private final String url;

    public FaceContractBean(@NotNull String url, boolean z) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.url = url;
        this.checkStatus = z;
    }

    public static /* synthetic */ FaceContractBean copy$default(FaceContractBean faceContractBean, String str, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = faceContractBean.url;
        }
        if ((i & 2) != 0) {
            z = faceContractBean.checkStatus;
        }
        return faceContractBean.copy(str, z);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getCheckStatus() {
        return this.checkStatus;
    }

    @NotNull
    public final FaceContractBean copy(@NotNull String url, boolean checkStatus) {
        Intrinsics.checkNotNullParameter(url, "url");
        return new FaceContractBean(url, checkStatus);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FaceContractBean)) {
            return false;
        }
        FaceContractBean faceContractBean = (FaceContractBean) other;
        return Intrinsics.areEqual(this.url, faceContractBean.url) && this.checkStatus == faceContractBean.checkStatus;
    }

    public final boolean getCheckStatus() {
        return this.checkStatus;
    }

    @NotNull
    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        return (this.url.hashCode() * 31) + Boolean.hashCode(this.checkStatus);
    }

    @NotNull
    public String toString() {
        return "FaceContractBean(url=" + this.url + ", checkStatus=" + this.checkStatus + ")";
    }
}
