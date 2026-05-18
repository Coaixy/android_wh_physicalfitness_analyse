package com.zjwh.android_wh_physicalfitness.entity.rundata;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
import com.huawei.hms.ads.jsb.constant.Constant;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Entity(tableName = "RunData")
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b<\b\u0087\b\u0018\u00002\u00020\u0001B\u008d\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0014¢\u0006\u0002\u0010\u0015J\t\u0010<\u001a\u00020\u0003HÆ\u0003J\t\u0010=\u001a\u00020\u0003HÆ\u0003J\t\u0010>\u001a\u00020\u000eHÆ\u0003J\t\u0010?\u001a\u00020\u0010HÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010B\u001a\u00020\u0014HÆ\u0003J\t\u0010C\u001a\u00020\u0003HÆ\u0003J\t\u0010D\u001a\u00020\u0003HÆ\u0003J\t\u0010E\u001a\u00020\u0003HÆ\u0003J\t\u0010F\u001a\u00020\u0003HÆ\u0003J\t\u0010G\u001a\u00020\u0003HÆ\u0003J\t\u0010H\u001a\u00020\u0003HÆ\u0003J\t\u0010I\u001a\u00020\u0003HÆ\u0003J\u000b\u0010J\u001a\u0004\u0018\u00010\u0003HÆ\u0003J¥\u0001\u0010K\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u0014HÆ\u0001J\u0013\u0010L\u001a\u00020\u000e2\b\u0010M\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010N\u001a\u00020\u0014HÖ\u0001J\t\u0010O\u001a\u00020\u0003HÖ\u0001R \u0010\u0011\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001e\u0010\n\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0017\"\u0004\b\u001b\u0010\u0019R\u001a\u0010\u001c\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR \u0010\u0012\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0017\"\u0004\b!\u0010\u0019R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0017\"\u0004\b#\u0010\u0019R \u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0017\"\u0004\b%\u0010\u0019R\u0016\u0010\u0013\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u001e\u0010\u0006\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u0017\"\u0004\b)\u0010\u0019R\u001e\u0010\t\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u0017\"\u0004\b+\u0010\u0019R\u001e\u0010\b\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u0017\"\u0004\b-\u0010\u0019R\u001e\u0010\u0007\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\u0017\"\u0004\b/\u0010\u0019R\u001e\u0010\u000f\u001a\u00020\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u001e\u0010\f\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010\u0017\"\u0004\b5\u0010\u0019R\u001e\u0010\u0005\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u0010\u0017\"\u0004\b7\u0010\u0019R\u001e\u0010\r\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010\u001d\"\u0004\b9\u0010\u001fR\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010\u0017\"\u0004\b;\u0010\u0019¨\u0006P"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/rundata/RunDataEntity;", "", "rrid", "", Constant.MAP_KEY_UUID, "uid", "run_data", "step_freq_json", "speed_json", "segment_json", "fixed_point_json", "runFaceCheck", "type", "upload_success", "", "timestamp", "", "file", "laps_json", "runId", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZJLjava/lang/String;Ljava/lang/String;I)V", "getFile", "()Ljava/lang/String;", "setFile", "(Ljava/lang/String;)V", "getFixed_point_json", "setFixed_point_json", "isUploadSuccess", "()Z", "setUploadSuccess", "(Z)V", "getLaps_json", "setLaps_json", "getRrid", "setRrid", "getRunFaceCheck", "setRunFaceCheck", "getRunId", "()I", "getRun_data", "setRun_data", "getSegment_json", "setSegment_json", "getSpeed_json", "setSpeed_json", "getStep_freq_json", "setStep_freq_json", "getTimestamp", "()J", "setTimestamp", "(J)V", "getType", "setType", "getUid", "setUid", "getUpload_success", "setUpload_success", "getUuid", "setUuid", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class RunDataEntity {

    @ColumnInfo(name = "file")
    @Nullable
    private String file;

    @ColumnInfo(name = "fixed_point_json")
    @NotNull
    private String fixed_point_json;
    private boolean isUploadSuccess;

    @ColumnInfo(name = "laps_json")
    @Nullable
    private String laps_json;

    @ColumnInfo(name = "rrid")
    @NotNull
    private String rrid;

    @ColumnInfo(name = "runFaceCheck")
    @Nullable
    private String runFaceCheck;

    @PrimaryKey(autoGenerate = true)
    private final int runId;

    @ColumnInfo(name = "run_data", typeAffinity = 2)
    @NotNull
    private String run_data;

    @ColumnInfo(name = "segment_json")
    @NotNull
    private String segment_json;

    @ColumnInfo(name = "speed_json")
    @NotNull
    private String speed_json;

    @ColumnInfo(name = "step_freq_json")
    @NotNull
    private String step_freq_json;

    @ColumnInfo(name = "timestamp")
    private long timestamp;

    @ColumnInfo(name = "type")
    @NotNull
    private String type;

    @ColumnInfo(name = "uid")
    @NotNull
    private String uid;

    @ColumnInfo(name = "upload_success")
    private boolean upload_success;

    @ColumnInfo(name = Constant.MAP_KEY_UUID)
    @NotNull
    private String uuid;

    public RunDataEntity(@NotNull String rrid, @NotNull String uuid, @NotNull String uid, @NotNull String run_data, @NotNull String step_freq_json, @NotNull String speed_json, @NotNull String segment_json, @NotNull String fixed_point_json, @Nullable String str, @NotNull String type, boolean z, long j, @Nullable String str2, @Nullable String str3, int i) {
        Intrinsics.checkNotNullParameter(rrid, "rrid");
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(run_data, "run_data");
        Intrinsics.checkNotNullParameter(step_freq_json, "step_freq_json");
        Intrinsics.checkNotNullParameter(speed_json, "speed_json");
        Intrinsics.checkNotNullParameter(segment_json, "segment_json");
        Intrinsics.checkNotNullParameter(fixed_point_json, "fixed_point_json");
        Intrinsics.checkNotNullParameter(type, "type");
        this.rrid = rrid;
        this.uuid = uuid;
        this.uid = uid;
        this.run_data = run_data;
        this.step_freq_json = step_freq_json;
        this.speed_json = speed_json;
        this.segment_json = segment_json;
        this.fixed_point_json = fixed_point_json;
        this.runFaceCheck = str;
        this.type = type;
        this.upload_success = z;
        this.timestamp = j;
        this.file = str2;
        this.laps_json = str3;
        this.runId = i;
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getRrid() {
        return this.rrid;
    }

    @NotNull
    /* renamed from: component10, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* renamed from: component11, reason: from getter */
    public final boolean getUpload_success() {
        return this.upload_success;
    }

    /* renamed from: component12, reason: from getter */
    public final long getTimestamp() {
        return this.timestamp;
    }

    @Nullable
    /* renamed from: component13, reason: from getter */
    public final String getFile() {
        return this.file;
    }

    @Nullable
    /* renamed from: component14, reason: from getter */
    public final String getLaps_json() {
        return this.laps_json;
    }

    /* renamed from: component15, reason: from getter */
    public final int getRunId() {
        return this.runId;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getUuid() {
        return this.uuid;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getUid() {
        return this.uid;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getRun_data() {
        return this.run_data;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final String getStep_freq_json() {
        return this.step_freq_json;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final String getSpeed_json() {
        return this.speed_json;
    }

    @NotNull
    /* renamed from: component7, reason: from getter */
    public final String getSegment_json() {
        return this.segment_json;
    }

    @NotNull
    /* renamed from: component8, reason: from getter */
    public final String getFixed_point_json() {
        return this.fixed_point_json;
    }

    @Nullable
    /* renamed from: component9, reason: from getter */
    public final String getRunFaceCheck() {
        return this.runFaceCheck;
    }

    @NotNull
    public final RunDataEntity copy(@NotNull String rrid, @NotNull String uuid, @NotNull String uid, @NotNull String run_data, @NotNull String step_freq_json, @NotNull String speed_json, @NotNull String segment_json, @NotNull String fixed_point_json, @Nullable String runFaceCheck, @NotNull String type, boolean upload_success, long timestamp, @Nullable String file, @Nullable String laps_json, int runId) {
        Intrinsics.checkNotNullParameter(rrid, "rrid");
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(run_data, "run_data");
        Intrinsics.checkNotNullParameter(step_freq_json, "step_freq_json");
        Intrinsics.checkNotNullParameter(speed_json, "speed_json");
        Intrinsics.checkNotNullParameter(segment_json, "segment_json");
        Intrinsics.checkNotNullParameter(fixed_point_json, "fixed_point_json");
        Intrinsics.checkNotNullParameter(type, "type");
        return new RunDataEntity(rrid, uuid, uid, run_data, step_freq_json, speed_json, segment_json, fixed_point_json, runFaceCheck, type, upload_success, timestamp, file, laps_json, runId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RunDataEntity)) {
            return false;
        }
        RunDataEntity runDataEntity = (RunDataEntity) other;
        return Intrinsics.areEqual(this.rrid, runDataEntity.rrid) && Intrinsics.areEqual(this.uuid, runDataEntity.uuid) && Intrinsics.areEqual(this.uid, runDataEntity.uid) && Intrinsics.areEqual(this.run_data, runDataEntity.run_data) && Intrinsics.areEqual(this.step_freq_json, runDataEntity.step_freq_json) && Intrinsics.areEqual(this.speed_json, runDataEntity.speed_json) && Intrinsics.areEqual(this.segment_json, runDataEntity.segment_json) && Intrinsics.areEqual(this.fixed_point_json, runDataEntity.fixed_point_json) && Intrinsics.areEqual(this.runFaceCheck, runDataEntity.runFaceCheck) && Intrinsics.areEqual(this.type, runDataEntity.type) && this.upload_success == runDataEntity.upload_success && this.timestamp == runDataEntity.timestamp && Intrinsics.areEqual(this.file, runDataEntity.file) && Intrinsics.areEqual(this.laps_json, runDataEntity.laps_json) && this.runId == runDataEntity.runId;
    }

    @Nullable
    public final String getFile() {
        return this.file;
    }

    @NotNull
    public final String getFixed_point_json() {
        return this.fixed_point_json;
    }

    @Nullable
    public final String getLaps_json() {
        return this.laps_json;
    }

    @NotNull
    public final String getRrid() {
        return this.rrid;
    }

    @Nullable
    public final String getRunFaceCheck() {
        return this.runFaceCheck;
    }

    public final int getRunId() {
        return this.runId;
    }

    @NotNull
    public final String getRun_data() {
        return this.run_data;
    }

    @NotNull
    public final String getSegment_json() {
        return this.segment_json;
    }

    @NotNull
    public final String getSpeed_json() {
        return this.speed_json;
    }

    @NotNull
    public final String getStep_freq_json() {
        return this.step_freq_json;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    @NotNull
    public final String getUid() {
        return this.uid;
    }

    public final boolean getUpload_success() {
        return this.upload_success;
    }

    @NotNull
    public final String getUuid() {
        return this.uuid;
    }

    public int hashCode() {
        int hashCode = ((((((((((((((this.rrid.hashCode() * 31) + this.uuid.hashCode()) * 31) + this.uid.hashCode()) * 31) + this.run_data.hashCode()) * 31) + this.step_freq_json.hashCode()) * 31) + this.speed_json.hashCode()) * 31) + this.segment_json.hashCode()) * 31) + this.fixed_point_json.hashCode()) * 31;
        String str = this.runFaceCheck;
        int hashCode2 = (((((((hashCode + (str == null ? 0 : str.hashCode())) * 31) + this.type.hashCode()) * 31) + Boolean.hashCode(this.upload_success)) * 31) + Long.hashCode(this.timestamp)) * 31;
        String str2 = this.file;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.laps_json;
        return ((hashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31) + Integer.hashCode(this.runId);
    }

    /* renamed from: isUploadSuccess, reason: from getter */
    public final boolean getIsUploadSuccess() {
        return this.isUploadSuccess;
    }

    public final void setFile(@Nullable String str) {
        this.file = str;
    }

    public final void setFixed_point_json(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.fixed_point_json = str;
    }

    public final void setLaps_json(@Nullable String str) {
        this.laps_json = str;
    }

    public final void setRrid(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.rrid = str;
    }

    public final void setRunFaceCheck(@Nullable String str) {
        this.runFaceCheck = str;
    }

    public final void setRun_data(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.run_data = str;
    }

    public final void setSegment_json(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.segment_json = str;
    }

    public final void setSpeed_json(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.speed_json = str;
    }

    public final void setStep_freq_json(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.step_freq_json = str;
    }

    public final void setTimestamp(long j) {
        this.timestamp = j;
    }

    public final void setType(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.type = str;
    }

    public final void setUid(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.uid = str;
    }

    public final void setUploadSuccess(boolean z) {
        this.isUploadSuccess = z;
    }

    public final void setUpload_success(boolean z) {
        this.upload_success = z;
    }

    public final void setUuid(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.uuid = str;
    }

    @NotNull
    public String toString() {
        return "RunDataEntity(rrid=" + this.rrid + ", uuid=" + this.uuid + ", uid=" + this.uid + ", run_data=" + this.run_data + ", step_freq_json=" + this.step_freq_json + ", speed_json=" + this.speed_json + ", segment_json=" + this.segment_json + ", fixed_point_json=" + this.fixed_point_json + ", runFaceCheck=" + this.runFaceCheck + ", type=" + this.type + ", upload_success=" + this.upload_success + ", timestamp=" + this.timestamp + ", file=" + this.file + ", laps_json=" + this.laps_json + ", runId=" + this.runId + ")";
    }

    public /* synthetic */ RunDataEntity(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, boolean z, long j, String str11, String str12, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, str6, str7, str8, (i2 & 256) != 0 ? "" : str9, str10, (i2 & 1024) != 0 ? false : z, j, (i2 & 4096) != 0 ? null : str11, (i2 & 8192) != 0 ? null : str12, (i2 & 16384) != 0 ? 0 : i);
    }
}
