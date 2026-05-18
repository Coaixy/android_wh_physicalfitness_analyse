package com.zjwh.android_wh_physicalfitness.entity;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b!\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0005\u0012\u0006\u0010\r\u001a\u00020\u0005\u0012\u0006\u0010\u000e\u001a\u00020\u0003¢\u0006\u0002\u0010\u000fJ\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u0007HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010\"\u001a\u00020\u0007HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0005HÆ\u0003J\t\u0010&\u001a\u00020\u0005HÆ\u0003Jo\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u0003HÆ\u0001J\u0013\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\u0006\u0010+\u001a\u00020\u0007J\t\u0010,\u001a\u00020\u0003HÖ\u0001J\t\u0010-\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0011R\u0011\u0010\f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0013R\u0011\u0010\r\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0013R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0011¨\u0006."}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/MachineListEntity;", "", "abnormal", "", "id", "", "mode", "", "sportItemCode", "sportItemName", "status", "type", "uploadTime", "used", "value1", "(IJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;IIJJI)V", "getAbnormal", "()I", "getId", "()J", "getMode", "()Ljava/lang/String;", "getSportItemCode", "getSportItemName", "getStatus", "getType", "getUploadTime", "getUsed", "getValue1", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "getUnit", "hashCode", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class MachineListEntity {
    private final int abnormal;
    private final long id;

    @NotNull
    private final String mode;

    @Nullable
    private final String sportItemCode;

    @NotNull
    private final String sportItemName;
    private final int status;
    private final int type;
    private final long uploadTime;
    private final long used;
    private final int value1;

    public MachineListEntity(int i, long j, @NotNull String mode, @Nullable String str, @NotNull String sportItemName, int i2, int i3, long j2, long j3, int i4) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(sportItemName, "sportItemName");
        this.abnormal = i;
        this.id = j;
        this.mode = mode;
        this.sportItemCode = str;
        this.sportItemName = sportItemName;
        this.status = i2;
        this.type = i3;
        this.uploadTime = j2;
        this.used = j3;
        this.value1 = i4;
    }

    /* renamed from: component1, reason: from getter */
    public final int getAbnormal() {
        return this.abnormal;
    }

    /* renamed from: component10, reason: from getter */
    public final int getValue1() {
        return this.value1;
    }

    /* renamed from: component2, reason: from getter */
    public final long getId() {
        return this.id;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getMode() {
        return this.mode;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final String getSportItemCode() {
        return this.sportItemCode;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final String getSportItemName() {
        return this.sportItemName;
    }

    /* renamed from: component6, reason: from getter */
    public final int getStatus() {
        return this.status;
    }

    /* renamed from: component7, reason: from getter */
    public final int getType() {
        return this.type;
    }

    /* renamed from: component8, reason: from getter */
    public final long getUploadTime() {
        return this.uploadTime;
    }

    /* renamed from: component9, reason: from getter */
    public final long getUsed() {
        return this.used;
    }

    @NotNull
    public final MachineListEntity copy(int abnormal, long id, @NotNull String mode, @Nullable String sportItemCode, @NotNull String sportItemName, int status, int type, long uploadTime, long used, int value1) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(sportItemName, "sportItemName");
        return new MachineListEntity(abnormal, id, mode, sportItemCode, sportItemName, status, type, uploadTime, used, value1);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MachineListEntity)) {
            return false;
        }
        MachineListEntity machineListEntity = (MachineListEntity) other;
        return this.abnormal == machineListEntity.abnormal && this.id == machineListEntity.id && Intrinsics.areEqual(this.mode, machineListEntity.mode) && Intrinsics.areEqual(this.sportItemCode, machineListEntity.sportItemCode) && Intrinsics.areEqual(this.sportItemName, machineListEntity.sportItemName) && this.status == machineListEntity.status && this.type == machineListEntity.type && this.uploadTime == machineListEntity.uploadTime && this.used == machineListEntity.used && this.value1 == machineListEntity.value1;
    }

    public final int getAbnormal() {
        return this.abnormal;
    }

    public final long getId() {
        return this.id;
    }

    @NotNull
    public final String getMode() {
        return this.mode;
    }

    @Nullable
    public final String getSportItemCode() {
        return this.sportItemCode;
    }

    @NotNull
    public final String getSportItemName() {
        return this.sportItemName;
    }

    public final int getStatus() {
        return this.status;
    }

    public final int getType() {
        return this.type;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0033 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0027 A[RETURN, SYNTHETIC] */
    @org.jetbrains.annotations.NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String getUnit() {
        /*
            r2 = this;
            java.lang.String r0 = r2.sportItemCode
            if (r0 == 0) goto L50
            int r1 = r0.hashCode()
            switch(r1) {
                case -1402667802: goto L43;
                case -225212158: goto L37;
                case 3075986: goto L2a;
                case 240083162: goto L1e;
                case 1442434335: goto L15;
                case 1472406838: goto Lc;
                default: goto Lb;
            }
        Lb:
            goto L50
        Lc:
            java.lang.String r1 = "standingLongJump"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L27
            goto L50
        L15:
            java.lang.String r1 = "dash100"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L33
            goto L50
        L1e:
            java.lang.String r1 = "sitAndReach"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L27
            goto L50
        L27:
            java.lang.String r0 = "cm"
            goto L53
        L2a:
            java.lang.String r1 = "dash"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L33
            goto L50
        L33:
            java.lang.String r0 = "秒"
            goto L53
        L37:
            java.lang.String r1 = "longDistanceRace"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L40
            goto L50
        L40:
            java.lang.String r0 = ""
            goto L53
        L43:
            java.lang.String r1 = "vitalCapacity"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L4d
            goto L50
        L4d:
            java.lang.String r0 = "ml"
            goto L53
        L50:
            java.lang.String r0 = "次"
        L53:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.entity.MachineListEntity.getUnit():java.lang.String");
    }

    public final long getUploadTime() {
        return this.uploadTime;
    }

    public final long getUsed() {
        return this.used;
    }

    public final int getValue1() {
        return this.value1;
    }

    public int hashCode() {
        int hashCode = ((((Integer.hashCode(this.abnormal) * 31) + Long.hashCode(this.id)) * 31) + this.mode.hashCode()) * 31;
        String str = this.sportItemCode;
        return ((((((((((((hashCode + (str == null ? 0 : str.hashCode())) * 31) + this.sportItemName.hashCode()) * 31) + Integer.hashCode(this.status)) * 31) + Integer.hashCode(this.type)) * 31) + Long.hashCode(this.uploadTime)) * 31) + Long.hashCode(this.used)) * 31) + Integer.hashCode(this.value1);
    }

    @NotNull
    public String toString() {
        return "MachineListEntity(abnormal=" + this.abnormal + ", id=" + this.id + ", mode=" + this.mode + ", sportItemCode=" + this.sportItemCode + ", sportItemName=" + this.sportItemName + ", status=" + this.status + ", type=" + this.type + ", uploadTime=" + this.uploadTime + ", used=" + this.used + ", value1=" + this.value1 + ")";
    }
}
