package com.zjwh.android_wh_physicalfitness.wearable.model;

import com.efs.sdk.base.core.util.NetworkUtil;
import com.huawei.openalliance.ad.constant.x;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0006J\u000f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J)\u0010\f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/wearable/model/ConnectionPartition;", "", x.bs, "", "Lcom/zjwh/android_wh_physicalfitness/wearable/model/VendorStatusItem;", NetworkUtil.NETWORK_CLASS_DISCONNECTED, "(Ljava/util/List;Ljava/util/List;)V", "getConnected", "()Ljava/util/List;", "getDisconnected", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "wearable_core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final /* data */ class ConnectionPartition {

    @NotNull
    private final List<VendorStatusItem> connected;

    @NotNull
    private final List<VendorStatusItem> disconnected;

    public ConnectionPartition(@NotNull List<VendorStatusItem> connected, @NotNull List<VendorStatusItem> disconnected) {
        Intrinsics.checkNotNullParameter(connected, "connected");
        Intrinsics.checkNotNullParameter(disconnected, "disconnected");
        this.connected = connected;
        this.disconnected = disconnected;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ConnectionPartition copy$default(ConnectionPartition connectionPartition, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = connectionPartition.connected;
        }
        if ((i & 2) != 0) {
            list2 = connectionPartition.disconnected;
        }
        return connectionPartition.copy(list, list2);
    }

    @NotNull
    public final List<VendorStatusItem> component1() {
        return this.connected;
    }

    @NotNull
    public final List<VendorStatusItem> component2() {
        return this.disconnected;
    }

    @NotNull
    public final ConnectionPartition copy(@NotNull List<VendorStatusItem> connected, @NotNull List<VendorStatusItem> disconnected) {
        Intrinsics.checkNotNullParameter(connected, "connected");
        Intrinsics.checkNotNullParameter(disconnected, "disconnected");
        return new ConnectionPartition(connected, disconnected);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConnectionPartition)) {
            return false;
        }
        ConnectionPartition connectionPartition = (ConnectionPartition) other;
        return Intrinsics.areEqual(this.connected, connectionPartition.connected) && Intrinsics.areEqual(this.disconnected, connectionPartition.disconnected);
    }

    @NotNull
    public final List<VendorStatusItem> getConnected() {
        return this.connected;
    }

    @NotNull
    public final List<VendorStatusItem> getDisconnected() {
        return this.disconnected;
    }

    public int hashCode() {
        return (this.connected.hashCode() * 31) + this.disconnected.hashCode();
    }

    @NotNull
    public String toString() {
        return "ConnectionPartition(connected=" + this.connected + ", disconnected=" + this.disconnected + ")";
    }
}
