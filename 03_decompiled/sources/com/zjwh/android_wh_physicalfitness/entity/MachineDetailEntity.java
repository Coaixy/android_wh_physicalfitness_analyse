package com.zjwh.android_wh_physicalfitness.entity;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b.\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0097\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\r\u001a\u00020\u0007\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0003\u0012\u0006\u0010\u0014\u001a\u00020\u0003\u0012\u0006\u0010\u0015\u001a\u00020\u0007\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\u0017J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u00101\u001a\u00020\u0012HÆ\u0003J\t\u00102\u001a\u00020\u0003HÆ\u0003J\t\u00103\u001a\u00020\u0003HÆ\u0003J\t\u00104\u001a\u00020\u0007HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u00106\u001a\u00020\u0003HÆ\u0003J\u0010\u00107\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001cJ\t\u00108\u001a\u00020\u0007HÆ\u0003J\u0011\u00109\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0003J\t\u0010:\u001a\u00020\u0007HÆ\u0003J\u0010\u0010;\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001cJ\t\u0010<\u001a\u00020\u0007HÆ\u0003J\t\u0010=\u001a\u00020\u0003HÆ\u0003J¾\u0001\u0010>\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\b\b\u0002\u0010\u000b\u001a\u00020\u00072\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\r\u001a\u00020\u00072\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u00032\b\b\u0002\u0010\u0015\u001a\u00020\u00072\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010?J\u0013\u0010@\u001a\u00020A2\b\u0010B\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010C\u001a\u00020\u0003HÖ\u0001J\u0006\u0010D\u001a\u00020AJ\u0006\u0010E\u001a\u00020\u0007J\t\u0010F\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001d\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\u000b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001fR\u0015\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001d\u001a\u0004\b#\u0010\u001cR\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001fR\u0011\u0010\r\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001fR\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0019R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0019R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001fR\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0011\u0010\u0013\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u0019R\u0011\u0010\u0014\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u0019R\u0011\u0010\u0015\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u001f¨\u0006G"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/MachineDetailEntity;", "", "abnormal", "", "id", "level", "mode", "", "recordImageFileList", "", "Lcom/zjwh/android_wh_physicalfitness/entity/RecordImageFile;", "recordVideoFile", "score", "sportItemName", "status", "type", "upgradingSuggest", "uploadTime", "", "used", "value1", "violationConfigJson", "sportItemCode", "(IILjava/lang/Integer;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;IILjava/lang/String;JIILjava/lang/String;Ljava/lang/String;)V", "getAbnormal", "()I", "getId", "getLevel", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getMode", "()Ljava/lang/String;", "getRecordImageFileList", "()Ljava/util/List;", "getRecordVideoFile", "getScore", "getSportItemCode", "getSportItemName", "getStatus", "getType", "getUpgradingSuggest", "getUploadTime", "()J", "getUsed", "getValue1", "getViolationConfigJson", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(IILjava/lang/Integer;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;IILjava/lang/String;JIILjava/lang/String;Ljava/lang/String;)Lcom/zjwh/android_wh_physicalfitness/entity/MachineDetailEntity;", "equals", "", "other", "hashCode", "isRunning", "levelString", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class MachineDetailEntity {
    private final int abnormal;
    private final int id;

    @Nullable
    private final Integer level;

    @NotNull
    private final String mode;

    @Nullable
    private final List<RecordImageFile> recordImageFileList;

    @NotNull
    private final String recordVideoFile;

    @Nullable
    private final Integer score;

    @Nullable
    private final String sportItemCode;

    @NotNull
    private final String sportItemName;
    private final int status;
    private final int type;

    @Nullable
    private final String upgradingSuggest;
    private final long uploadTime;
    private final int used;
    private final int value1;

    @NotNull
    private final String violationConfigJson;

    public MachineDetailEntity(int i, int i2, @Nullable Integer num, @NotNull String mode, @Nullable List<RecordImageFile> list, @NotNull String recordVideoFile, @Nullable Integer num2, @NotNull String sportItemName, int i3, int i4, @Nullable String str, long j, int i5, int i6, @NotNull String violationConfigJson, @Nullable String str2) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(recordVideoFile, "recordVideoFile");
        Intrinsics.checkNotNullParameter(sportItemName, "sportItemName");
        Intrinsics.checkNotNullParameter(violationConfigJson, "violationConfigJson");
        this.abnormal = i;
        this.id = i2;
        this.level = num;
        this.mode = mode;
        this.recordImageFileList = list;
        this.recordVideoFile = recordVideoFile;
        this.score = num2;
        this.sportItemName = sportItemName;
        this.status = i3;
        this.type = i4;
        this.upgradingSuggest = str;
        this.uploadTime = j;
        this.used = i5;
        this.value1 = i6;
        this.violationConfigJson = violationConfigJson;
        this.sportItemCode = str2;
    }

    /* renamed from: component1, reason: from getter */
    public final int getAbnormal() {
        return this.abnormal;
    }

    /* renamed from: component10, reason: from getter */
    public final int getType() {
        return this.type;
    }

    @Nullable
    /* renamed from: component11, reason: from getter */
    public final String getUpgradingSuggest() {
        return this.upgradingSuggest;
    }

    /* renamed from: component12, reason: from getter */
    public final long getUploadTime() {
        return this.uploadTime;
    }

    /* renamed from: component13, reason: from getter */
    public final int getUsed() {
        return this.used;
    }

    /* renamed from: component14, reason: from getter */
    public final int getValue1() {
        return this.value1;
    }

    @NotNull
    /* renamed from: component15, reason: from getter */
    public final String getViolationConfigJson() {
        return this.violationConfigJson;
    }

    @Nullable
    /* renamed from: component16, reason: from getter */
    public final String getSportItemCode() {
        return this.sportItemCode;
    }

    /* renamed from: component2, reason: from getter */
    public final int getId() {
        return this.id;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final Integer getLevel() {
        return this.level;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getMode() {
        return this.mode;
    }

    @Nullable
    public final List<RecordImageFile> component5() {
        return this.recordImageFileList;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final String getRecordVideoFile() {
        return this.recordVideoFile;
    }

    @Nullable
    /* renamed from: component7, reason: from getter */
    public final Integer getScore() {
        return this.score;
    }

    @NotNull
    /* renamed from: component8, reason: from getter */
    public final String getSportItemName() {
        return this.sportItemName;
    }

    /* renamed from: component9, reason: from getter */
    public final int getStatus() {
        return this.status;
    }

    @NotNull
    public final MachineDetailEntity copy(int abnormal, int id, @Nullable Integer level, @NotNull String mode, @Nullable List<RecordImageFile> recordImageFileList, @NotNull String recordVideoFile, @Nullable Integer score, @NotNull String sportItemName, int status, int type, @Nullable String upgradingSuggest, long uploadTime, int used, int value1, @NotNull String violationConfigJson, @Nullable String sportItemCode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(recordVideoFile, "recordVideoFile");
        Intrinsics.checkNotNullParameter(sportItemName, "sportItemName");
        Intrinsics.checkNotNullParameter(violationConfigJson, "violationConfigJson");
        return new MachineDetailEntity(abnormal, id, level, mode, recordImageFileList, recordVideoFile, score, sportItemName, status, type, upgradingSuggest, uploadTime, used, value1, violationConfigJson, sportItemCode);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MachineDetailEntity)) {
            return false;
        }
        MachineDetailEntity machineDetailEntity = (MachineDetailEntity) other;
        return this.abnormal == machineDetailEntity.abnormal && this.id == machineDetailEntity.id && Intrinsics.areEqual(this.level, machineDetailEntity.level) && Intrinsics.areEqual(this.mode, machineDetailEntity.mode) && Intrinsics.areEqual(this.recordImageFileList, machineDetailEntity.recordImageFileList) && Intrinsics.areEqual(this.recordVideoFile, machineDetailEntity.recordVideoFile) && Intrinsics.areEqual(this.score, machineDetailEntity.score) && Intrinsics.areEqual(this.sportItemName, machineDetailEntity.sportItemName) && this.status == machineDetailEntity.status && this.type == machineDetailEntity.type && Intrinsics.areEqual(this.upgradingSuggest, machineDetailEntity.upgradingSuggest) && this.uploadTime == machineDetailEntity.uploadTime && this.used == machineDetailEntity.used && this.value1 == machineDetailEntity.value1 && Intrinsics.areEqual(this.violationConfigJson, machineDetailEntity.violationConfigJson) && Intrinsics.areEqual(this.sportItemCode, machineDetailEntity.sportItemCode);
    }

    public final int getAbnormal() {
        return this.abnormal;
    }

    public final int getId() {
        return this.id;
    }

    @Nullable
    public final Integer getLevel() {
        return this.level;
    }

    @NotNull
    public final String getMode() {
        return this.mode;
    }

    @Nullable
    public final List<RecordImageFile> getRecordImageFileList() {
        return this.recordImageFileList;
    }

    @NotNull
    public final String getRecordVideoFile() {
        return this.recordVideoFile;
    }

    @Nullable
    public final Integer getScore() {
        return this.score;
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

    @Nullable
    public final String getUpgradingSuggest() {
        return this.upgradingSuggest;
    }

    public final long getUploadTime() {
        return this.uploadTime;
    }

    public final int getUsed() {
        return this.used;
    }

    public final int getValue1() {
        return this.value1;
    }

    @NotNull
    public final String getViolationConfigJson() {
        return this.violationConfigJson;
    }

    public int hashCode() {
        int hashCode = ((Integer.hashCode(this.abnormal) * 31) + Integer.hashCode(this.id)) * 31;
        Integer num = this.level;
        int hashCode2 = (((hashCode + (num == null ? 0 : num.hashCode())) * 31) + this.mode.hashCode()) * 31;
        List<RecordImageFile> list = this.recordImageFileList;
        int hashCode3 = (((hashCode2 + (list == null ? 0 : list.hashCode())) * 31) + this.recordVideoFile.hashCode()) * 31;
        Integer num2 = this.score;
        int hashCode4 = (((((((hashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31) + this.sportItemName.hashCode()) * 31) + Integer.hashCode(this.status)) * 31) + Integer.hashCode(this.type)) * 31;
        String str = this.upgradingSuggest;
        int hashCode5 = (((((((((hashCode4 + (str == null ? 0 : str.hashCode())) * 31) + Long.hashCode(this.uploadTime)) * 31) + Integer.hashCode(this.used)) * 31) + Integer.hashCode(this.value1)) * 31) + this.violationConfigJson.hashCode()) * 31;
        String str2 = this.sportItemCode;
        return hashCode5 + (str2 != null ? str2.hashCode() : 0);
    }

    public final boolean isRunning() {
        return Intrinsics.areEqual(this.sportItemCode, "dash") || Intrinsics.areEqual(this.sportItemCode, "dash100") || Intrinsics.areEqual(this.sportItemCode, "longDistanceRace");
    }

    @NotNull
    public final String levelString() {
        Integer num = this.level;
        return (num != null && num.intValue() == 1) ? "优秀" : (num != null && num.intValue() == 2) ? "良好" : (num != null && num.intValue() == 3) ? "及格" : (num != null && num.intValue() == 4) ? "不及格" : "--";
    }

    @NotNull
    public String toString() {
        return "MachineDetailEntity(abnormal=" + this.abnormal + ", id=" + this.id + ", level=" + this.level + ", mode=" + this.mode + ", recordImageFileList=" + this.recordImageFileList + ", recordVideoFile=" + this.recordVideoFile + ", score=" + this.score + ", sportItemName=" + this.sportItemName + ", status=" + this.status + ", type=" + this.type + ", upgradingSuggest=" + this.upgradingSuggest + ", uploadTime=" + this.uploadTime + ", used=" + this.used + ", value1=" + this.value1 + ", violationConfigJson=" + this.violationConfigJson + ", sportItemCode=" + this.sportItemCode + ")";
    }

    public /* synthetic */ MachineDetailEntity(int i, int i2, Integer num, String str, List list, String str2, Integer num2, String str3, int i3, int i4, String str4, long j, int i5, int i6, String str5, String str6, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, num, str, list, str2, (i7 & 64) != 0 ? 0 : num2, str3, i3, i4, str4, j, i5, i6, str5, str6);
    }
}
