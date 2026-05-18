package com.zjwh.android_wh_physicalfitness.entity.reduction;

import com.zjwh.android_wh_physicalfitness.utils.DateUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\bHÆ\u0003J1\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0006\u0010\u0016\u001a\u00020\u0005J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\bHÖ\u0001J\u0006\u0010\u001b\u001a\u00020\u0005J\t\u0010\u001c\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001d"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/reduction/PhysicalFreeTestApplyListModel;", "", "id", "", "physicalName", "", "createTime", "status", "", "(JLjava/lang/String;JI)V", "getCreateTime", "()J", "getId", "getPhysicalName", "()Ljava/lang/String;", "getStatus", "()I", "component1", "component2", "component3", "component4", "copy", "createTimeFormat", "equals", "", "other", "hashCode", "statusStr", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class PhysicalFreeTestApplyListModel {
    private final long createTime;
    private final long id;

    @NotNull
    private final String physicalName;
    private final int status;

    public PhysicalFreeTestApplyListModel(long j, @NotNull String physicalName, long j2, int i) {
        Intrinsics.checkNotNullParameter(physicalName, "physicalName");
        this.id = j;
        this.physicalName = physicalName;
        this.createTime = j2;
        this.status = i;
    }

    public static /* synthetic */ PhysicalFreeTestApplyListModel copy$default(PhysicalFreeTestApplyListModel physicalFreeTestApplyListModel, long j, String str, long j2, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j = physicalFreeTestApplyListModel.id;
        }
        long j3 = j;
        if ((i2 & 2) != 0) {
            str = physicalFreeTestApplyListModel.physicalName;
        }
        String str2 = str;
        if ((i2 & 4) != 0) {
            j2 = physicalFreeTestApplyListModel.createTime;
        }
        long j4 = j2;
        if ((i2 & 8) != 0) {
            i = physicalFreeTestApplyListModel.status;
        }
        return physicalFreeTestApplyListModel.copy(j3, str2, j4, i);
    }

    /* renamed from: component1, reason: from getter */
    public final long getId() {
        return this.id;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getPhysicalName() {
        return this.physicalName;
    }

    /* renamed from: component3, reason: from getter */
    public final long getCreateTime() {
        return this.createTime;
    }

    /* renamed from: component4, reason: from getter */
    public final int getStatus() {
        return this.status;
    }

    @NotNull
    public final PhysicalFreeTestApplyListModel copy(long id, @NotNull String physicalName, long createTime, int status) {
        Intrinsics.checkNotNullParameter(physicalName, "physicalName");
        return new PhysicalFreeTestApplyListModel(id, physicalName, createTime, status);
    }

    @NotNull
    public final String createTimeFormat() {
        return DateUtil.INSTANCE.dateFormat("yyyy-MM-dd HH:mm:ss", this.createTime);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhysicalFreeTestApplyListModel)) {
            return false;
        }
        PhysicalFreeTestApplyListModel physicalFreeTestApplyListModel = (PhysicalFreeTestApplyListModel) other;
        return this.id == physicalFreeTestApplyListModel.id && Intrinsics.areEqual(this.physicalName, physicalFreeTestApplyListModel.physicalName) && this.createTime == physicalFreeTestApplyListModel.createTime && this.status == physicalFreeTestApplyListModel.status;
    }

    public final long getCreateTime() {
        return this.createTime;
    }

    public final long getId() {
        return this.id;
    }

    @NotNull
    public final String getPhysicalName() {
        return this.physicalName;
    }

    public final int getStatus() {
        return this.status;
    }

    public int hashCode() {
        return (((((Long.hashCode(this.id) * 31) + this.physicalName.hashCode()) * 31) + Long.hashCode(this.createTime)) * 31) + Integer.hashCode(this.status);
    }

    @NotNull
    public final String statusStr() {
        int i = this.status;
        return i != 0 ? i != 1 ? i != 2 ? i != 3 ? "" : "已撤回" : "已拒绝" : "已通过" : "审核中";
    }

    @NotNull
    public String toString() {
        return "PhysicalFreeTestApplyListModel(id=" + this.id + ", physicalName=" + this.physicalName + ", createTime=" + this.createTime + ", status=" + this.status + ")";
    }
}
