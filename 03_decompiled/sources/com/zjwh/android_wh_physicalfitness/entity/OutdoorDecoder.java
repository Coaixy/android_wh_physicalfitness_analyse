package com.zjwh.android_wh_physicalfitness.entity;

import com.huawei.hms.ads.jsb.constant.Constant;
import com.zjwh.android_wh_physicalfitness.utils.GZipHelper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b!\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BU\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003¢\u0006\u0002\u0010\rJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003Jm\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u0003HÆ\u0001J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\u0006\u0010'\u001a\u00020\u0003J\u0006\u0010(\u001a\u00020\u0003J\u0006\u0010)\u001a\u00020\u0003J\u0006\u0010*\u001a\u00020\u0003J\u0006\u0010+\u001a\u00020\u0003J\u0006\u0010,\u001a\u00020\u0003J\u0006\u0010-\u001a\u00020\u0003J\u0006\u0010.\u001a\u00020\u0003J\u0006\u0010/\u001a\u00020\u0003J\t\u00100\u001a\u000201HÖ\u0001J\t\u00102\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u000f¨\u00063"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/OutdoorDecoder;", "", "rrid", "", "uid", Constant.MAP_KEY_UUID, "run_data", "speed_json", "segment_json", "step_freq_json", "fixed_point_json", "runFaceCheck", "laps_json", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getFixed_point_json", "()Ljava/lang/String;", "getLaps_json", "getRrid", "getRunFaceCheck", "getRun_data", "getSegment_json", "getSpeed_json", "getStep_freq_json", "getUid", "getUuid", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "getFixedPointJson", "getRRID", "getRunData", "getRunFaceCheckJson", "getSegmentJson", "getSpeedJson", "getStepFreqJson", "getUID", "getUUID", "hashCode", "", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class OutdoorDecoder {

    @NotNull
    private final String fixed_point_json;

    @NotNull
    private final String laps_json;

    @NotNull
    private final String rrid;

    @NotNull
    private final String runFaceCheck;

    @NotNull
    private final String run_data;

    @NotNull
    private final String segment_json;

    @NotNull
    private final String speed_json;

    @NotNull
    private final String step_freq_json;

    @NotNull
    private final String uid;

    @NotNull
    private final String uuid;

    public OutdoorDecoder(@NotNull String rrid, @NotNull String uid, @NotNull String uuid, @NotNull String run_data, @NotNull String speed_json, @NotNull String segment_json, @NotNull String step_freq_json, @NotNull String fixed_point_json, @NotNull String runFaceCheck, @NotNull String laps_json) {
        Intrinsics.checkNotNullParameter(rrid, "rrid");
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(run_data, "run_data");
        Intrinsics.checkNotNullParameter(speed_json, "speed_json");
        Intrinsics.checkNotNullParameter(segment_json, "segment_json");
        Intrinsics.checkNotNullParameter(step_freq_json, "step_freq_json");
        Intrinsics.checkNotNullParameter(fixed_point_json, "fixed_point_json");
        Intrinsics.checkNotNullParameter(runFaceCheck, "runFaceCheck");
        Intrinsics.checkNotNullParameter(laps_json, "laps_json");
        this.rrid = rrid;
        this.uid = uid;
        this.uuid = uuid;
        this.run_data = run_data;
        this.speed_json = speed_json;
        this.segment_json = segment_json;
        this.step_freq_json = step_freq_json;
        this.fixed_point_json = fixed_point_json;
        this.runFaceCheck = runFaceCheck;
        this.laps_json = laps_json;
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getRrid() {
        return this.rrid;
    }

    @NotNull
    /* renamed from: component10, reason: from getter */
    public final String getLaps_json() {
        return this.laps_json;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getUid() {
        return this.uid;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getUuid() {
        return this.uuid;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getRun_data() {
        return this.run_data;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final String getSpeed_json() {
        return this.speed_json;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final String getSegment_json() {
        return this.segment_json;
    }

    @NotNull
    /* renamed from: component7, reason: from getter */
    public final String getStep_freq_json() {
        return this.step_freq_json;
    }

    @NotNull
    /* renamed from: component8, reason: from getter */
    public final String getFixed_point_json() {
        return this.fixed_point_json;
    }

    @NotNull
    /* renamed from: component9, reason: from getter */
    public final String getRunFaceCheck() {
        return this.runFaceCheck;
    }

    @NotNull
    public final OutdoorDecoder copy(@NotNull String rrid, @NotNull String uid, @NotNull String uuid, @NotNull String run_data, @NotNull String speed_json, @NotNull String segment_json, @NotNull String step_freq_json, @NotNull String fixed_point_json, @NotNull String runFaceCheck, @NotNull String laps_json) {
        Intrinsics.checkNotNullParameter(rrid, "rrid");
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(run_data, "run_data");
        Intrinsics.checkNotNullParameter(speed_json, "speed_json");
        Intrinsics.checkNotNullParameter(segment_json, "segment_json");
        Intrinsics.checkNotNullParameter(step_freq_json, "step_freq_json");
        Intrinsics.checkNotNullParameter(fixed_point_json, "fixed_point_json");
        Intrinsics.checkNotNullParameter(runFaceCheck, "runFaceCheck");
        Intrinsics.checkNotNullParameter(laps_json, "laps_json");
        return new OutdoorDecoder(rrid, uid, uuid, run_data, speed_json, segment_json, step_freq_json, fixed_point_json, runFaceCheck, laps_json);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OutdoorDecoder)) {
            return false;
        }
        OutdoorDecoder outdoorDecoder = (OutdoorDecoder) other;
        return Intrinsics.areEqual(this.rrid, outdoorDecoder.rrid) && Intrinsics.areEqual(this.uid, outdoorDecoder.uid) && Intrinsics.areEqual(this.uuid, outdoorDecoder.uuid) && Intrinsics.areEqual(this.run_data, outdoorDecoder.run_data) && Intrinsics.areEqual(this.speed_json, outdoorDecoder.speed_json) && Intrinsics.areEqual(this.segment_json, outdoorDecoder.segment_json) && Intrinsics.areEqual(this.step_freq_json, outdoorDecoder.step_freq_json) && Intrinsics.areEqual(this.fixed_point_json, outdoorDecoder.fixed_point_json) && Intrinsics.areEqual(this.runFaceCheck, outdoorDecoder.runFaceCheck) && Intrinsics.areEqual(this.laps_json, outdoorDecoder.laps_json);
    }

    @NotNull
    public final String getFixedPointJson() {
        String uncompress = GZipHelper.INSTANCE.uncompress(this.fixed_point_json);
        return uncompress == null ? "fixed_point_json is null !" : uncompress;
    }

    @NotNull
    public final String getFixed_point_json() {
        return this.fixed_point_json;
    }

    @NotNull
    public final String getLaps_json() {
        return this.laps_json;
    }

    @NotNull
    public final String getRRID() {
        String uncompress = GZipHelper.INSTANCE.uncompress(this.rrid);
        return uncompress == null ? "rrid is null !" : uncompress;
    }

    @NotNull
    public final String getRrid() {
        return this.rrid;
    }

    @NotNull
    public final String getRunData() {
        String uncompress = GZipHelper.INSTANCE.uncompress(this.run_data);
        return uncompress == null ? "run_data is null !" : uncompress;
    }

    @NotNull
    public final String getRunFaceCheck() {
        return this.runFaceCheck;
    }

    @NotNull
    public final String getRunFaceCheckJson() {
        String uncompress = GZipHelper.INSTANCE.uncompress(this.runFaceCheck);
        return uncompress == null ? "runFaceCheck is null !" : uncompress;
    }

    @NotNull
    public final String getRun_data() {
        return this.run_data;
    }

    @NotNull
    public final String getSegmentJson() {
        String uncompress = GZipHelper.INSTANCE.uncompress(this.segment_json);
        return uncompress == null ? "segment_json is null !" : uncompress;
    }

    @NotNull
    public final String getSegment_json() {
        return this.segment_json;
    }

    @NotNull
    public final String getSpeedJson() {
        String uncompress = GZipHelper.INSTANCE.uncompress(this.speed_json);
        return uncompress == null ? "speed_json is null !" : uncompress;
    }

    @NotNull
    public final String getSpeed_json() {
        return this.speed_json;
    }

    @NotNull
    public final String getStepFreqJson() {
        String uncompress = GZipHelper.INSTANCE.uncompress(this.step_freq_json);
        return uncompress == null ? "step_frreq_json is null !" : uncompress;
    }

    @NotNull
    public final String getStep_freq_json() {
        return this.step_freq_json;
    }

    @NotNull
    public final String getUID() {
        String uncompress = GZipHelper.INSTANCE.uncompress(this.uid);
        return uncompress == null ? "uid is null !" : uncompress;
    }

    @NotNull
    public final String getUUID() {
        String uncompress = GZipHelper.INSTANCE.uncompress(this.uuid);
        return uncompress == null ? "uuid is null !" : uncompress;
    }

    @NotNull
    public final String getUid() {
        return this.uid;
    }

    @NotNull
    public final String getUuid() {
        return this.uuid;
    }

    public int hashCode() {
        return (((((((((((((((((this.rrid.hashCode() * 31) + this.uid.hashCode()) * 31) + this.uuid.hashCode()) * 31) + this.run_data.hashCode()) * 31) + this.speed_json.hashCode()) * 31) + this.segment_json.hashCode()) * 31) + this.step_freq_json.hashCode()) * 31) + this.fixed_point_json.hashCode()) * 31) + this.runFaceCheck.hashCode()) * 31) + this.laps_json.hashCode();
    }

    @NotNull
    public String toString() {
        return "OutdoorDecoder(rrid=" + this.rrid + ", uid=" + this.uid + ", uuid=" + this.uuid + ", run_data=" + this.run_data + ", speed_json=" + this.speed_json + ", segment_json=" + this.segment_json + ", step_freq_json=" + this.step_freq_json + ", fixed_point_json=" + this.fixed_point_json + ", runFaceCheck=" + this.runFaceCheck + ", laps_json=" + this.laps_json + ")";
    }
}
