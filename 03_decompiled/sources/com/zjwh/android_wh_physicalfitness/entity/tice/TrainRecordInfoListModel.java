package com.zjwh.android_wh_physicalfitness.entity.tice;

import com.huawei.hms.support.feature.result.CommonConstant;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b2\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B£\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0003\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0015J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0005HÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0005HÆ\u0003J\t\u00100\u001a\u00020\u0003HÆ\u0003J\t\u00101\u001a\u00020\u0003HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u00103\u001a\u00020\u0005HÆ\u0003J\t\u00104\u001a\u00020\u0005HÆ\u0003J\t\u00105\u001a\u00020\u0003HÆ\u0003J\t\u00106\u001a\u00020\u0003HÆ\u0003J\t\u00107\u001a\u00020\nHÆ\u0003J\t\u00108\u001a\u00020\u0005HÆ\u0003J\t\u00109\u001a\u00020\u0003HÆ\u0003J\t\u0010:\u001a\u00020\u0003HÆ\u0003J«\u0001\u0010;\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00052\b\b\u0002\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010<\u001a\u00020=2\b\u0010>\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010?\u001a\u00020\u0003HÖ\u0001J\t\u0010@\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0011\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0017R\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0019R\u0011\u0010\u000f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0019R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0019\"\u0004\b\u001f\u0010 R\u0011\u0010\u0013\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0017R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0019R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0019R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0017R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0017R\u0011\u0010\u0012\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0017R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u0017R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u0017¨\u0006A"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/tice/TrainRecordInfoListModel;", "", "id", "", "sportItemCode", "", "sportItemName", "value1", "used", "uploadTime", "", "mode", "type", "abnormal", "status", "name", CommonConstant.KEY_GENDER, "campusid", "uid", "recordId", "physicalName", "(ILjava/lang/String;Ljava/lang/String;IIJLjava/lang/String;IIILjava/lang/String;ILjava/lang/String;IILjava/lang/String;)V", "getAbnormal", "()I", "getCampusid", "()Ljava/lang/String;", "getGender", "getId", "getMode", "getName", "getPhysicalName", "setPhysicalName", "(Ljava/lang/String;)V", "getRecordId", "getSportItemCode", "getSportItemName", "getStatus", "getType", "getUid", "getUploadTime", "()J", "getUsed", "getValue1", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class TrainRecordInfoListModel {
    private final int abnormal;

    @NotNull
    private final String campusid;
    private final int gender;
    private final int id;

    @NotNull
    private final String mode;

    @NotNull
    private final String name;

    @Nullable
    private String physicalName;
    private final int recordId;

    @NotNull
    private final String sportItemCode;

    @NotNull
    private final String sportItemName;
    private final int status;
    private final int type;
    private final int uid;
    private final long uploadTime;
    private final int used;
    private final int value1;

    public TrainRecordInfoListModel(int i, @NotNull String sportItemCode, @NotNull String sportItemName, int i2, int i3, long j, @NotNull String mode, int i4, int i5, int i6, @NotNull String name, int i7, @NotNull String campusid, int i8, int i9, @Nullable String str) {
        Intrinsics.checkNotNullParameter(sportItemCode, "sportItemCode");
        Intrinsics.checkNotNullParameter(sportItemName, "sportItemName");
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(campusid, "campusid");
        this.id = i;
        this.sportItemCode = sportItemCode;
        this.sportItemName = sportItemName;
        this.value1 = i2;
        this.used = i3;
        this.uploadTime = j;
        this.mode = mode;
        this.type = i4;
        this.abnormal = i5;
        this.status = i6;
        this.name = name;
        this.gender = i7;
        this.campusid = campusid;
        this.uid = i8;
        this.recordId = i9;
        this.physicalName = str;
    }

    /* renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* renamed from: component10, reason: from getter */
    public final int getStatus() {
        return this.status;
    }

    @NotNull
    /* renamed from: component11, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* renamed from: component12, reason: from getter */
    public final int getGender() {
        return this.gender;
    }

    @NotNull
    /* renamed from: component13, reason: from getter */
    public final String getCampusid() {
        return this.campusid;
    }

    /* renamed from: component14, reason: from getter */
    public final int getUid() {
        return this.uid;
    }

    /* renamed from: component15, reason: from getter */
    public final int getRecordId() {
        return this.recordId;
    }

    @Nullable
    /* renamed from: component16, reason: from getter */
    public final String getPhysicalName() {
        return this.physicalName;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getSportItemCode() {
        return this.sportItemCode;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getSportItemName() {
        return this.sportItemName;
    }

    /* renamed from: component4, reason: from getter */
    public final int getValue1() {
        return this.value1;
    }

    /* renamed from: component5, reason: from getter */
    public final int getUsed() {
        return this.used;
    }

    /* renamed from: component6, reason: from getter */
    public final long getUploadTime() {
        return this.uploadTime;
    }

    @NotNull
    /* renamed from: component7, reason: from getter */
    public final String getMode() {
        return this.mode;
    }

    /* renamed from: component8, reason: from getter */
    public final int getType() {
        return this.type;
    }

    /* renamed from: component9, reason: from getter */
    public final int getAbnormal() {
        return this.abnormal;
    }

    @NotNull
    public final TrainRecordInfoListModel copy(int id, @NotNull String sportItemCode, @NotNull String sportItemName, int value1, int used, long uploadTime, @NotNull String mode, int type, int abnormal, int status, @NotNull String name, int gender, @NotNull String campusid, int uid, int recordId, @Nullable String physicalName) {
        Intrinsics.checkNotNullParameter(sportItemCode, "sportItemCode");
        Intrinsics.checkNotNullParameter(sportItemName, "sportItemName");
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(campusid, "campusid");
        return new TrainRecordInfoListModel(id, sportItemCode, sportItemName, value1, used, uploadTime, mode, type, abnormal, status, name, gender, campusid, uid, recordId, physicalName);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TrainRecordInfoListModel)) {
            return false;
        }
        TrainRecordInfoListModel trainRecordInfoListModel = (TrainRecordInfoListModel) other;
        return this.id == trainRecordInfoListModel.id && Intrinsics.areEqual(this.sportItemCode, trainRecordInfoListModel.sportItemCode) && Intrinsics.areEqual(this.sportItemName, trainRecordInfoListModel.sportItemName) && this.value1 == trainRecordInfoListModel.value1 && this.used == trainRecordInfoListModel.used && this.uploadTime == trainRecordInfoListModel.uploadTime && Intrinsics.areEqual(this.mode, trainRecordInfoListModel.mode) && this.type == trainRecordInfoListModel.type && this.abnormal == trainRecordInfoListModel.abnormal && this.status == trainRecordInfoListModel.status && Intrinsics.areEqual(this.name, trainRecordInfoListModel.name) && this.gender == trainRecordInfoListModel.gender && Intrinsics.areEqual(this.campusid, trainRecordInfoListModel.campusid) && this.uid == trainRecordInfoListModel.uid && this.recordId == trainRecordInfoListModel.recordId && Intrinsics.areEqual(this.physicalName, trainRecordInfoListModel.physicalName);
    }

    public final int getAbnormal() {
        return this.abnormal;
    }

    @NotNull
    public final String getCampusid() {
        return this.campusid;
    }

    public final int getGender() {
        return this.gender;
    }

    public final int getId() {
        return this.id;
    }

    @NotNull
    public final String getMode() {
        return this.mode;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @Nullable
    public final String getPhysicalName() {
        return this.physicalName;
    }

    public final int getRecordId() {
        return this.recordId;
    }

    @NotNull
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

    public final int getUid() {
        return this.uid;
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

    public int hashCode() {
        int hashCode = ((((((((((((((((((((((((((((Integer.hashCode(this.id) * 31) + this.sportItemCode.hashCode()) * 31) + this.sportItemName.hashCode()) * 31) + Integer.hashCode(this.value1)) * 31) + Integer.hashCode(this.used)) * 31) + Long.hashCode(this.uploadTime)) * 31) + this.mode.hashCode()) * 31) + Integer.hashCode(this.type)) * 31) + Integer.hashCode(this.abnormal)) * 31) + Integer.hashCode(this.status)) * 31) + this.name.hashCode()) * 31) + Integer.hashCode(this.gender)) * 31) + this.campusid.hashCode()) * 31) + Integer.hashCode(this.uid)) * 31) + Integer.hashCode(this.recordId)) * 31;
        String str = this.physicalName;
        return hashCode + (str == null ? 0 : str.hashCode());
    }

    public final void setPhysicalName(@Nullable String str) {
        this.physicalName = str;
    }

    @NotNull
    public String toString() {
        return "TrainRecordInfoListModel(id=" + this.id + ", sportItemCode=" + this.sportItemCode + ", sportItemName=" + this.sportItemName + ", value1=" + this.value1 + ", used=" + this.used + ", uploadTime=" + this.uploadTime + ", mode=" + this.mode + ", type=" + this.type + ", abnormal=" + this.abnormal + ", status=" + this.status + ", name=" + this.name + ", gender=" + this.gender + ", campusid=" + this.campusid + ", uid=" + this.uid + ", recordId=" + this.recordId + ", physicalName=" + this.physicalName + ")";
    }

    public /* synthetic */ TrainRecordInfoListModel(int i, String str, String str2, int i2, int i3, long j, String str3, int i4, int i5, int i6, String str4, int i7, String str5, int i8, int i9, String str6, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? 0 : i, (i10 & 2) != 0 ? "" : str, (i10 & 4) != 0 ? "" : str2, (i10 & 8) != 0 ? 0 : i2, (i10 & 16) != 0 ? 0 : i3, j, (i10 & 64) != 0 ? "" : str3, (i10 & 128) != 0 ? 0 : i4, (i10 & 256) != 0 ? 0 : i5, (i10 & 512) != 0 ? 0 : i6, (i10 & 1024) != 0 ? "" : str4, (i10 & 2048) != 0 ? 0 : i7, (i10 & 4096) != 0 ? "" : str5, (i10 & 8192) != 0 ? 0 : i8, (i10 & 16384) != 0 ? 0 : i9, str6);
    }
}
