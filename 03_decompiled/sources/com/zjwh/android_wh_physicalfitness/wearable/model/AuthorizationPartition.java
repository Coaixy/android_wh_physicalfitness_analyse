package com.zjwh.android_wh_physicalfitness.wearable.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0006J\u000f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J)\u0010\f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/wearable/model/AuthorizationPartition;", "", "authorized", "", "Lcom/zjwh/android_wh_physicalfitness/wearable/model/VendorStatusItem;", "unauthorized", "(Ljava/util/List;Ljava/util/List;)V", "getAuthorized", "()Ljava/util/List;", "getUnauthorized", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "wearable_core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final /* data */ class AuthorizationPartition {

    @NotNull
    private final List<VendorStatusItem> authorized;

    @NotNull
    private final List<VendorStatusItem> unauthorized;

    public AuthorizationPartition(@NotNull List<VendorStatusItem> authorized, @NotNull List<VendorStatusItem> unauthorized) {
        Intrinsics.checkNotNullParameter(authorized, "authorized");
        Intrinsics.checkNotNullParameter(unauthorized, "unauthorized");
        this.authorized = authorized;
        this.unauthorized = unauthorized;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AuthorizationPartition copy$default(AuthorizationPartition authorizationPartition, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = authorizationPartition.authorized;
        }
        if ((i & 2) != 0) {
            list2 = authorizationPartition.unauthorized;
        }
        return authorizationPartition.copy(list, list2);
    }

    @NotNull
    public final List<VendorStatusItem> component1() {
        return this.authorized;
    }

    @NotNull
    public final List<VendorStatusItem> component2() {
        return this.unauthorized;
    }

    @NotNull
    public final AuthorizationPartition copy(@NotNull List<VendorStatusItem> authorized, @NotNull List<VendorStatusItem> unauthorized) {
        Intrinsics.checkNotNullParameter(authorized, "authorized");
        Intrinsics.checkNotNullParameter(unauthorized, "unauthorized");
        return new AuthorizationPartition(authorized, unauthorized);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AuthorizationPartition)) {
            return false;
        }
        AuthorizationPartition authorizationPartition = (AuthorizationPartition) other;
        return Intrinsics.areEqual(this.authorized, authorizationPartition.authorized) && Intrinsics.areEqual(this.unauthorized, authorizationPartition.unauthorized);
    }

    @NotNull
    public final List<VendorStatusItem> getAuthorized() {
        return this.authorized;
    }

    @NotNull
    public final List<VendorStatusItem> getUnauthorized() {
        return this.unauthorized;
    }

    public int hashCode() {
        return (this.authorized.hashCode() * 31) + this.unauthorized.hashCode();
    }

    @NotNull
    public String toString() {
        return "AuthorizationPartition(authorized=" + this.authorized + ", unauthorized=" + this.unauthorized + ")";
    }
}
