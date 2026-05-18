package com.zjwh.android_wh_physicalfitness.entity.extraPoint;

import com.zjwh.android_wh_physicalfitness.utils.DateUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J1\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\u0016\u001a\u00020\u0005J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001J\u0006\u0010\u001b\u001a\u00020\u0005J\t\u0010\u001c\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001d"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/extraPoint/ExtraPointListModelEntity;", "", "id", "", "sname", "", "createTime", "", "applyStatus", "(ILjava/lang/String;JI)V", "getApplyStatus", "()I", "getCreateTime", "()J", "getId", "getSname", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "copy", "createTimeFormat", "equals", "", "other", "hashCode", "statusStr", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class ExtraPointListModelEntity {
    private final int applyStatus;
    private final long createTime;
    private final int id;

    @NotNull
    private final String sname;

    public ExtraPointListModelEntity(int i, @NotNull String sname, long j, int i2) {
        Intrinsics.checkNotNullParameter(sname, "sname");
        this.id = i;
        this.sname = sname;
        this.createTime = j;
        this.applyStatus = i2;
    }

    public static /* synthetic */ ExtraPointListModelEntity copy$default(ExtraPointListModelEntity extraPointListModelEntity, int i, String str, long j, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = extraPointListModelEntity.id;
        }
        if ((i3 & 2) != 0) {
            str = extraPointListModelEntity.sname;
        }
        String str2 = str;
        if ((i3 & 4) != 0) {
            j = extraPointListModelEntity.createTime;
        }
        long j2 = j;
        if ((i3 & 8) != 0) {
            i2 = extraPointListModelEntity.applyStatus;
        }
        return extraPointListModelEntity.copy(i, str2, j2, i2);
    }

    /* renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getSname() {
        return this.sname;
    }

    /* renamed from: component3, reason: from getter */
    public final long getCreateTime() {
        return this.createTime;
    }

    /* renamed from: component4, reason: from getter */
    public final int getApplyStatus() {
        return this.applyStatus;
    }

    @NotNull
    public final ExtraPointListModelEntity copy(int id, @NotNull String sname, long createTime, int applyStatus) {
        Intrinsics.checkNotNullParameter(sname, "sname");
        return new ExtraPointListModelEntity(id, sname, createTime, applyStatus);
    }

    @NotNull
    public final String createTimeFormat() {
        return DateUtil.INSTANCE.dateFormat("yyyy-MM-dd HH:mm:ss", this.createTime);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExtraPointListModelEntity)) {
            return false;
        }
        ExtraPointListModelEntity extraPointListModelEntity = (ExtraPointListModelEntity) other;
        return this.id == extraPointListModelEntity.id && Intrinsics.areEqual(this.sname, extraPointListModelEntity.sname) && this.createTime == extraPointListModelEntity.createTime && this.applyStatus == extraPointListModelEntity.applyStatus;
    }

    public final int getApplyStatus() {
        return this.applyStatus;
    }

    public final long getCreateTime() {
        return this.createTime;
    }

    public final int getId() {
        return this.id;
    }

    @NotNull
    public final String getSname() {
        return this.sname;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.id) * 31) + this.sname.hashCode()) * 31) + Long.hashCode(this.createTime)) * 31) + Integer.hashCode(this.applyStatus);
    }

    @NotNull
    public final String statusStr() {
        int i = this.applyStatus;
        return i != 1 ? i != 2 ? i != 3 ? "" : "已拒绝" : "已通过" : "审核中";
    }

    @NotNull
    public String toString() {
        return "ExtraPointListModelEntity(id=" + this.id + ", sname=" + this.sname + ", createTime=" + this.createTime + ", applyStatus=" + this.applyStatus + ")";
    }
}
