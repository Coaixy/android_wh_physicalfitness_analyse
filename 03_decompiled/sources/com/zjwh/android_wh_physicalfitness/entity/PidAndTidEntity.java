package com.zjwh.android_wh_physicalfitness.entity;

import com.igexin.sdk.PushConsts;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\u000b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/PidAndTidEntity;", "", "tid", "", PushConsts.KEY_SERVICE_PIT, "(Ljava/lang/String;Ljava/lang/String;)V", "getPid", "()Ljava/lang/String;", "getTid", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class PidAndTidEntity {

    @Nullable
    private final String pid;

    @Nullable
    private final String tid;

    public PidAndTidEntity(@Nullable String str, @Nullable String str2) {
        this.tid = str;
        this.pid = str2;
    }

    public static /* synthetic */ PidAndTidEntity copy$default(PidAndTidEntity pidAndTidEntity, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = pidAndTidEntity.tid;
        }
        if ((i & 2) != 0) {
            str2 = pidAndTidEntity.pid;
        }
        return pidAndTidEntity.copy(str, str2);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final String getTid() {
        return this.tid;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final String getPid() {
        return this.pid;
    }

    @NotNull
    public final PidAndTidEntity copy(@Nullable String tid, @Nullable String pid) {
        return new PidAndTidEntity(tid, pid);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PidAndTidEntity)) {
            return false;
        }
        PidAndTidEntity pidAndTidEntity = (PidAndTidEntity) other;
        return Intrinsics.areEqual(this.tid, pidAndTidEntity.tid) && Intrinsics.areEqual(this.pid, pidAndTidEntity.pid);
    }

    @Nullable
    public final String getPid() {
        return this.pid;
    }

    @Nullable
    public final String getTid() {
        return this.tid;
    }

    public int hashCode() {
        String str = this.tid;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.pid;
        return hashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PidAndTidEntity(tid=" + this.tid + ", pid=" + this.pid + ")";
    }
}
