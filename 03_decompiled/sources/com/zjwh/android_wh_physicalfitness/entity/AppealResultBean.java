package com.zjwh.android_wh_physicalfitness.entity;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000f"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/AppealResultBean;", "", "statusInfo", "", "(Ljava/lang/String;)V", "getStatusInfo", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class AppealResultBean {

    @NotNull
    private final String statusInfo;

    public AppealResultBean(@NotNull String statusInfo) {
        Intrinsics.checkNotNullParameter(statusInfo, "statusInfo");
        this.statusInfo = statusInfo;
    }

    public static /* synthetic */ AppealResultBean copy$default(AppealResultBean appealResultBean, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = appealResultBean.statusInfo;
        }
        return appealResultBean.copy(str);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getStatusInfo() {
        return this.statusInfo;
    }

    @NotNull
    public final AppealResultBean copy(@NotNull String statusInfo) {
        Intrinsics.checkNotNullParameter(statusInfo, "statusInfo");
        return new AppealResultBean(statusInfo);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof AppealResultBean) && Intrinsics.areEqual(this.statusInfo, ((AppealResultBean) other).statusInfo);
    }

    @NotNull
    public final String getStatusInfo() {
        return this.statusInfo;
    }

    public int hashCode() {
        return this.statusInfo.hashCode();
    }

    @NotNull
    public String toString() {
        return "AppealResultBean(statusInfo=" + this.statusInfo + ")";
    }
}
