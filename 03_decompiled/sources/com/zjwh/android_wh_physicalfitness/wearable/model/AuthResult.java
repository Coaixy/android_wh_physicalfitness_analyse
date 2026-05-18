package com.zjwh.android_wh_physicalfitness.wearable.model;

import com.huawei.hms.support.api.entity.common.CommonConstant;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\bHÆ\u0003J/\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\bHÖ\u0001R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/wearable/model/AuthResult;", "", CommonConstant.ReqAccessTokenParam.STATE_LABEL, "Lcom/zjwh/android_wh_physicalfitness/wearable/model/AuthState;", "grantedMetrics", "", "Lcom/zjwh/android_wh_physicalfitness/wearable/model/MetricType;", "message", "", "(Lcom/zjwh/android_wh_physicalfitness/wearable/model/AuthState;Ljava/util/Set;Ljava/lang/String;)V", "getGrantedMetrics", "()Ljava/util/Set;", "getMessage", "()Ljava/lang/String;", "getState", "()Lcom/zjwh/android_wh_physicalfitness/wearable/model/AuthState;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "wearable_core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final /* data */ class AuthResult {

    @NotNull
    private final Set<MetricType> grantedMetrics;

    @Nullable
    private final String message;

    @NotNull
    private final AuthState state;

    /* JADX WARN: Multi-variable type inference failed */
    public AuthResult(@NotNull AuthState state, @NotNull Set<? extends MetricType> grantedMetrics, @Nullable String str) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(grantedMetrics, "grantedMetrics");
        this.state = state;
        this.grantedMetrics = grantedMetrics;
        this.message = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AuthResult copy$default(AuthResult authResult, AuthState authState, Set set, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            authState = authResult.state;
        }
        if ((i & 2) != 0) {
            set = authResult.grantedMetrics;
        }
        if ((i & 4) != 0) {
            str = authResult.message;
        }
        return authResult.copy(authState, set, str);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final AuthState getState() {
        return this.state;
    }

    @NotNull
    public final Set<MetricType> component2() {
        return this.grantedMetrics;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    @NotNull
    public final AuthResult copy(@NotNull AuthState state, @NotNull Set<? extends MetricType> grantedMetrics, @Nullable String message) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(grantedMetrics, "grantedMetrics");
        return new AuthResult(state, grantedMetrics, message);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AuthResult)) {
            return false;
        }
        AuthResult authResult = (AuthResult) other;
        return this.state == authResult.state && Intrinsics.areEqual(this.grantedMetrics, authResult.grantedMetrics) && Intrinsics.areEqual(this.message, authResult.message);
    }

    @NotNull
    public final Set<MetricType> getGrantedMetrics() {
        return this.grantedMetrics;
    }

    @Nullable
    public final String getMessage() {
        return this.message;
    }

    @NotNull
    public final AuthState getState() {
        return this.state;
    }

    public int hashCode() {
        int hashCode = ((this.state.hashCode() * 31) + this.grantedMetrics.hashCode()) * 31;
        String str = this.message;
        return hashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "AuthResult(state=" + this.state + ", grantedMetrics=" + this.grantedMetrics + ", message=" + this.message + ")";
    }

    public /* synthetic */ AuthResult(AuthState authState, Set set, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(authState, (i & 2) != 0 ? SetsKt.emptySet() : set, (i & 4) != 0 ? null : str);
    }
}
