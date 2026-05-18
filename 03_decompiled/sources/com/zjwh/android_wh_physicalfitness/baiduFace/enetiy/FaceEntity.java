package com.zjwh.android_wh_physicalfitness.baiduFace.enetiy;

import com.hihonor.adsdk.base.g.j.e.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u000b\u001a\u00020\b¢\u0006\u0002\u0010\fJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001a\u001a\u00020\bHÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\nHÆ\u0003J\t\u0010\u001c\u001a\u00020\bHÆ\u0003JG\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\bHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\u0003HÖ\u0001J\t\u0010\"\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u000b\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013¨\u0006#"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/baiduFace/enetiy/FaceEntity;", "", "cached", "", "error_code", a.hnadst, "", "log_id", "", "result", "Lcom/zjwh/android_wh_physicalfitness/baiduFace/enetiy/Result;", "timestamp", "(IILjava/lang/String;JLcom/zjwh/android_wh_physicalfitness/baiduFace/enetiy/Result;J)V", "getCached", "()I", "getError_code", "getError_msg", "()Ljava/lang/String;", "getLog_id", "()J", "getResult", "()Lcom/zjwh/android_wh_physicalfitness/baiduFace/enetiy/Result;", "getTimestamp", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class FaceEntity {
    private final int cached;
    private final int error_code;

    @NotNull
    private final String error_msg;
    private final long log_id;

    @Nullable
    private final Result result;
    private final long timestamp;

    public FaceEntity(int i, int i2, @NotNull String error_msg, long j, @Nullable Result result, long j2) {
        Intrinsics.checkNotNullParameter(error_msg, "error_msg");
        this.cached = i;
        this.error_code = i2;
        this.error_msg = error_msg;
        this.log_id = j;
        this.result = result;
        this.timestamp = j2;
    }

    /* renamed from: component1, reason: from getter */
    public final int getCached() {
        return this.cached;
    }

    /* renamed from: component2, reason: from getter */
    public final int getError_code() {
        return this.error_code;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getError_msg() {
        return this.error_msg;
    }

    /* renamed from: component4, reason: from getter */
    public final long getLog_id() {
        return this.log_id;
    }

    @Nullable
    /* renamed from: component5, reason: from getter */
    public final Result getResult() {
        return this.result;
    }

    /* renamed from: component6, reason: from getter */
    public final long getTimestamp() {
        return this.timestamp;
    }

    @NotNull
    public final FaceEntity copy(int cached, int error_code, @NotNull String error_msg, long log_id, @Nullable Result result, long timestamp) {
        Intrinsics.checkNotNullParameter(error_msg, "error_msg");
        return new FaceEntity(cached, error_code, error_msg, log_id, result, timestamp);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FaceEntity)) {
            return false;
        }
        FaceEntity faceEntity = (FaceEntity) other;
        return this.cached == faceEntity.cached && this.error_code == faceEntity.error_code && Intrinsics.areEqual(this.error_msg, faceEntity.error_msg) && this.log_id == faceEntity.log_id && Intrinsics.areEqual(this.result, faceEntity.result) && this.timestamp == faceEntity.timestamp;
    }

    public final int getCached() {
        return this.cached;
    }

    public final int getError_code() {
        return this.error_code;
    }

    @NotNull
    public final String getError_msg() {
        return this.error_msg;
    }

    public final long getLog_id() {
        return this.log_id;
    }

    @Nullable
    public final Result getResult() {
        return this.result;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public int hashCode() {
        int hashCode = ((((((Integer.hashCode(this.cached) * 31) + Integer.hashCode(this.error_code)) * 31) + this.error_msg.hashCode()) * 31) + Long.hashCode(this.log_id)) * 31;
        Result result = this.result;
        return ((hashCode + (result == null ? 0 : result.hashCode())) * 31) + Long.hashCode(this.timestamp);
    }

    @NotNull
    public String toString() {
        return "FaceEntity(cached=" + this.cached + ", error_code=" + this.error_code + ", error_msg=" + this.error_msg + ", log_id=" + this.log_id + ", result=" + this.result + ", timestamp=" + this.timestamp + ")";
    }
}
