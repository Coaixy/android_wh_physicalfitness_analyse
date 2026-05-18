package com.zjwh.android_wh_physicalfitness.wearable.model;

import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0002\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001d\u001a\u00020\tHÆ\u0003J\t\u0010\u001e\u001a\u00020\tHÆ\u0003J\u000f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\r0\fHÆ\u0003JK\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fHÆ\u0001J\u0013\u0010!\u001a\u00020\t2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020$HÖ\u0001J\t\u0010%\u001a\u00020&HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006'"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/wearable/model/VendorStatusItem;", "", "vendor", "Lcom/zjwh/android_wh_physicalfitness/wearable/model/VendorId;", "authState", "Lcom/zjwh/android_wh_physicalfitness/wearable/model/AuthState;", "connectionState", "Lcom/zjwh/android_wh_physicalfitness/wearable/model/ConnectionState;", "realtimeHeartRateLinked", "", "realtimeStepsLinked", "supportedMetrics", "", "Lcom/zjwh/android_wh_physicalfitness/wearable/model/MetricType;", "(Lcom/zjwh/android_wh_physicalfitness/wearable/model/VendorId;Lcom/zjwh/android_wh_physicalfitness/wearable/model/AuthState;Lcom/zjwh/android_wh_physicalfitness/wearable/model/ConnectionState;ZZLjava/util/Set;)V", "getAuthState", "()Lcom/zjwh/android_wh_physicalfitness/wearable/model/AuthState;", "getConnectionState", "()Lcom/zjwh/android_wh_physicalfitness/wearable/model/ConnectionState;", "getRealtimeHeartRateLinked", "()Z", "getRealtimeStepsLinked", "getSupportedMetrics", "()Ljava/util/Set;", "getVendor", "()Lcom/zjwh/android_wh_physicalfitness/wearable/model/VendorId;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "", "wearable_core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final /* data */ class VendorStatusItem {

    @NotNull
    private final AuthState authState;

    @NotNull
    private final ConnectionState connectionState;
    private final boolean realtimeHeartRateLinked;
    private final boolean realtimeStepsLinked;

    @NotNull
    private final Set<MetricType> supportedMetrics;

    @NotNull
    private final VendorId vendor;

    /* JADX WARN: Multi-variable type inference failed */
    public VendorStatusItem(@NotNull VendorId vendor, @NotNull AuthState authState, @NotNull ConnectionState connectionState, boolean z, boolean z2, @NotNull Set<? extends MetricType> supportedMetrics) {
        Intrinsics.checkNotNullParameter(vendor, "vendor");
        Intrinsics.checkNotNullParameter(authState, "authState");
        Intrinsics.checkNotNullParameter(connectionState, "connectionState");
        Intrinsics.checkNotNullParameter(supportedMetrics, "supportedMetrics");
        this.vendor = vendor;
        this.authState = authState;
        this.connectionState = connectionState;
        this.realtimeHeartRateLinked = z;
        this.realtimeStepsLinked = z2;
        this.supportedMetrics = supportedMetrics;
    }

    public static /* synthetic */ VendorStatusItem copy$default(VendorStatusItem vendorStatusItem, VendorId vendorId, AuthState authState, ConnectionState connectionState, boolean z, boolean z2, Set set, int i, Object obj) {
        if ((i & 1) != 0) {
            vendorId = vendorStatusItem.vendor;
        }
        if ((i & 2) != 0) {
            authState = vendorStatusItem.authState;
        }
        AuthState authState2 = authState;
        if ((i & 4) != 0) {
            connectionState = vendorStatusItem.connectionState;
        }
        ConnectionState connectionState2 = connectionState;
        if ((i & 8) != 0) {
            z = vendorStatusItem.realtimeHeartRateLinked;
        }
        boolean z3 = z;
        if ((i & 16) != 0) {
            z2 = vendorStatusItem.realtimeStepsLinked;
        }
        boolean z4 = z2;
        if ((i & 32) != 0) {
            set = vendorStatusItem.supportedMetrics;
        }
        return vendorStatusItem.copy(vendorId, authState2, connectionState2, z3, z4, set);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final VendorId getVendor() {
        return this.vendor;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final AuthState getAuthState() {
        return this.authState;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final ConnectionState getConnectionState() {
        return this.connectionState;
    }

    /* renamed from: component4, reason: from getter */
    public final boolean getRealtimeHeartRateLinked() {
        return this.realtimeHeartRateLinked;
    }

    /* renamed from: component5, reason: from getter */
    public final boolean getRealtimeStepsLinked() {
        return this.realtimeStepsLinked;
    }

    @NotNull
    public final Set<MetricType> component6() {
        return this.supportedMetrics;
    }

    @NotNull
    public final VendorStatusItem copy(@NotNull VendorId vendor, @NotNull AuthState authState, @NotNull ConnectionState connectionState, boolean realtimeHeartRateLinked, boolean realtimeStepsLinked, @NotNull Set<? extends MetricType> supportedMetrics) {
        Intrinsics.checkNotNullParameter(vendor, "vendor");
        Intrinsics.checkNotNullParameter(authState, "authState");
        Intrinsics.checkNotNullParameter(connectionState, "connectionState");
        Intrinsics.checkNotNullParameter(supportedMetrics, "supportedMetrics");
        return new VendorStatusItem(vendor, authState, connectionState, realtimeHeartRateLinked, realtimeStepsLinked, supportedMetrics);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VendorStatusItem)) {
            return false;
        }
        VendorStatusItem vendorStatusItem = (VendorStatusItem) other;
        return this.vendor == vendorStatusItem.vendor && this.authState == vendorStatusItem.authState && this.connectionState == vendorStatusItem.connectionState && this.realtimeHeartRateLinked == vendorStatusItem.realtimeHeartRateLinked && this.realtimeStepsLinked == vendorStatusItem.realtimeStepsLinked && Intrinsics.areEqual(this.supportedMetrics, vendorStatusItem.supportedMetrics);
    }

    @NotNull
    public final AuthState getAuthState() {
        return this.authState;
    }

    @NotNull
    public final ConnectionState getConnectionState() {
        return this.connectionState;
    }

    public final boolean getRealtimeHeartRateLinked() {
        return this.realtimeHeartRateLinked;
    }

    public final boolean getRealtimeStepsLinked() {
        return this.realtimeStepsLinked;
    }

    @NotNull
    public final Set<MetricType> getSupportedMetrics() {
        return this.supportedMetrics;
    }

    @NotNull
    public final VendorId getVendor() {
        return this.vendor;
    }

    public int hashCode() {
        return (((((((((this.vendor.hashCode() * 31) + this.authState.hashCode()) * 31) + this.connectionState.hashCode()) * 31) + Boolean.hashCode(this.realtimeHeartRateLinked)) * 31) + Boolean.hashCode(this.realtimeStepsLinked)) * 31) + this.supportedMetrics.hashCode();
    }

    @NotNull
    public String toString() {
        return "VendorStatusItem(vendor=" + this.vendor + ", authState=" + this.authState + ", connectionState=" + this.connectionState + ", realtimeHeartRateLinked=" + this.realtimeHeartRateLinked + ", realtimeStepsLinked=" + this.realtimeStepsLinked + ", supportedMetrics=" + this.supportedMetrics + ")";
    }
}
