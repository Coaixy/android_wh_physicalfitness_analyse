package com.zjwh.android_wh_physicalfitness.entity.rundata;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0002\u0010\u0006J\u0015\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0004HÆ\u0003J)\u0010\r\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0004HÖ\u0001R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/rundata/ObsTemporary;", "", "actualSignedRequestHeaders", "", "", "signedUrl", "(Ljava/util/Map;Ljava/lang/String;)V", "getActualSignedRequestHeaders", "()Ljava/util/Map;", "getSignedUrl", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class ObsTemporary {

    @NotNull
    private final Map<String, String> actualSignedRequestHeaders;

    @NotNull
    private final String signedUrl;

    public ObsTemporary(@NotNull Map<String, String> actualSignedRequestHeaders, @NotNull String signedUrl) {
        Intrinsics.checkNotNullParameter(actualSignedRequestHeaders, "actualSignedRequestHeaders");
        Intrinsics.checkNotNullParameter(signedUrl, "signedUrl");
        this.actualSignedRequestHeaders = actualSignedRequestHeaders;
        this.signedUrl = signedUrl;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ObsTemporary copy$default(ObsTemporary obsTemporary, Map map, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            map = obsTemporary.actualSignedRequestHeaders;
        }
        if ((i & 2) != 0) {
            str = obsTemporary.signedUrl;
        }
        return obsTemporary.copy(map, str);
    }

    @NotNull
    public final Map<String, String> component1() {
        return this.actualSignedRequestHeaders;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getSignedUrl() {
        return this.signedUrl;
    }

    @NotNull
    public final ObsTemporary copy(@NotNull Map<String, String> actualSignedRequestHeaders, @NotNull String signedUrl) {
        Intrinsics.checkNotNullParameter(actualSignedRequestHeaders, "actualSignedRequestHeaders");
        Intrinsics.checkNotNullParameter(signedUrl, "signedUrl");
        return new ObsTemporary(actualSignedRequestHeaders, signedUrl);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ObsTemporary)) {
            return false;
        }
        ObsTemporary obsTemporary = (ObsTemporary) other;
        return Intrinsics.areEqual(this.actualSignedRequestHeaders, obsTemporary.actualSignedRequestHeaders) && Intrinsics.areEqual(this.signedUrl, obsTemporary.signedUrl);
    }

    @NotNull
    public final Map<String, String> getActualSignedRequestHeaders() {
        return this.actualSignedRequestHeaders;
    }

    @NotNull
    public final String getSignedUrl() {
        return this.signedUrl;
    }

    public int hashCode() {
        return (this.actualSignedRequestHeaders.hashCode() * 31) + this.signedUrl.hashCode();
    }

    @NotNull
    public String toString() {
        return "ObsTemporary(actualSignedRequestHeaders=" + this.actualSignedRequestHeaders + ", signedUrl=" + this.signedUrl + ")";
    }
}
