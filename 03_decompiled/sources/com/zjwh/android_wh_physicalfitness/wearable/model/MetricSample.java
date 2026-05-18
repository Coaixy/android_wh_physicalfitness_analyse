package com.zjwh.android_wh_physicalfitness.wearable.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u000f\u0010\u0011\u0012B\u0007\b\u0004¢\u0006\u0002\u0010\u0002R\u0012\u0010\u0003\u001a\u00020\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0012\u0010\u0007\u001a\u00020\bX¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0012\u0010\u000b\u001a\u00020\fX¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e\u0082\u0001\u0004\u0013\u0014\u0015\u0016¨\u0006\u0017"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/wearable/model/MetricSample;", "", "()V", "pipeline", "Lcom/zjwh/android_wh_physicalfitness/wearable/model/DataPipeline;", "getPipeline", "()Lcom/zjwh/android_wh_physicalfitness/wearable/model/DataPipeline;", "timestampMillis", "", "getTimestampMillis", "()J", "vendor", "Lcom/zjwh/android_wh_physicalfitness/wearable/model/VendorId;", "getVendor", "()Lcom/zjwh/android_wh_physicalfitness/wearable/model/VendorId;", "GroundContactTime", "HeartRate", "Steps", "VerticalOscillation", "Lcom/zjwh/android_wh_physicalfitness/wearable/model/MetricSample$GroundContactTime;", "Lcom/zjwh/android_wh_physicalfitness/wearable/model/MetricSample$HeartRate;", "Lcom/zjwh/android_wh_physicalfitness/wearable/model/MetricSample$Steps;", "Lcom/zjwh/android_wh_physicalfitness/wearable/model/MetricSample$VerticalOscillation;", "wearable_core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public abstract class MetricSample {

    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0016\u001a\u00020\tHÆ\u0003J1\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006 "}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/wearable/model/MetricSample$GroundContactTime;", "Lcom/zjwh/android_wh_physicalfitness/wearable/model/MetricSample;", "timestampMillis", "", "vendor", "Lcom/zjwh/android_wh_physicalfitness/wearable/model/VendorId;", "pipeline", "Lcom/zjwh/android_wh_physicalfitness/wearable/model/DataPipeline;", "millis", "", "(JLcom/zjwh/android_wh_physicalfitness/wearable/model/VendorId;Lcom/zjwh/android_wh_physicalfitness/wearable/model/DataPipeline;D)V", "getMillis", "()D", "getPipeline", "()Lcom/zjwh/android_wh_physicalfitness/wearable/model/DataPipeline;", "getTimestampMillis", "()J", "getVendor", "()Lcom/zjwh/android_wh_physicalfitness/wearable/model/VendorId;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "wearable_core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class GroundContactTime extends MetricSample {
        private final double millis;

        @NotNull
        private final DataPipeline pipeline;
        private final long timestampMillis;

        @NotNull
        private final VendorId vendor;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GroundContactTime(long j, @NotNull VendorId vendor, @NotNull DataPipeline pipeline, double d) {
            super(null);
            Intrinsics.checkNotNullParameter(vendor, "vendor");
            Intrinsics.checkNotNullParameter(pipeline, "pipeline");
            this.timestampMillis = j;
            this.vendor = vendor;
            this.pipeline = pipeline;
            this.millis = d;
        }

        public static /* synthetic */ GroundContactTime copy$default(GroundContactTime groundContactTime, long j, VendorId vendorId, DataPipeline dataPipeline, double d, int i, Object obj) {
            if ((i & 1) != 0) {
                j = groundContactTime.timestampMillis;
            }
            long j2 = j;
            if ((i & 2) != 0) {
                vendorId = groundContactTime.vendor;
            }
            VendorId vendorId2 = vendorId;
            if ((i & 4) != 0) {
                dataPipeline = groundContactTime.pipeline;
            }
            DataPipeline dataPipeline2 = dataPipeline;
            if ((i & 8) != 0) {
                d = groundContactTime.millis;
            }
            return groundContactTime.copy(j2, vendorId2, dataPipeline2, d);
        }

        /* renamed from: component1, reason: from getter */
        public final long getTimestampMillis() {
            return this.timestampMillis;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final VendorId getVendor() {
            return this.vendor;
        }

        @NotNull
        /* renamed from: component3, reason: from getter */
        public final DataPipeline getPipeline() {
            return this.pipeline;
        }

        /* renamed from: component4, reason: from getter */
        public final double getMillis() {
            return this.millis;
        }

        @NotNull
        public final GroundContactTime copy(long timestampMillis, @NotNull VendorId vendor, @NotNull DataPipeline pipeline, double millis) {
            Intrinsics.checkNotNullParameter(vendor, "vendor");
            Intrinsics.checkNotNullParameter(pipeline, "pipeline");
            return new GroundContactTime(timestampMillis, vendor, pipeline, millis);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof GroundContactTime)) {
                return false;
            }
            GroundContactTime groundContactTime = (GroundContactTime) other;
            return this.timestampMillis == groundContactTime.timestampMillis && this.vendor == groundContactTime.vendor && this.pipeline == groundContactTime.pipeline && Double.compare(this.millis, groundContactTime.millis) == 0;
        }

        public final double getMillis() {
            return this.millis;
        }

        @Override // com.zjwh.android_wh_physicalfitness.wearable.model.MetricSample
        @NotNull
        public DataPipeline getPipeline() {
            return this.pipeline;
        }

        @Override // com.zjwh.android_wh_physicalfitness.wearable.model.MetricSample
        public long getTimestampMillis() {
            return this.timestampMillis;
        }

        @Override // com.zjwh.android_wh_physicalfitness.wearable.model.MetricSample
        @NotNull
        public VendorId getVendor() {
            return this.vendor;
        }

        public int hashCode() {
            return (((((Long.hashCode(this.timestampMillis) * 31) + this.vendor.hashCode()) * 31) + this.pipeline.hashCode()) * 31) + Double.hashCode(this.millis);
        }

        @NotNull
        public String toString() {
            return "GroundContactTime(timestampMillis=" + this.timestampMillis + ", vendor=" + this.vendor + ", pipeline=" + this.pipeline + ", millis=" + this.millis + ")";
        }
    }

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0016\u001a\u00020\tHÆ\u0003J1\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\tHÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001f"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/wearable/model/MetricSample$HeartRate;", "Lcom/zjwh/android_wh_physicalfitness/wearable/model/MetricSample;", "timestampMillis", "", "vendor", "Lcom/zjwh/android_wh_physicalfitness/wearable/model/VendorId;", "pipeline", "Lcom/zjwh/android_wh_physicalfitness/wearable/model/DataPipeline;", "bpm", "", "(JLcom/zjwh/android_wh_physicalfitness/wearable/model/VendorId;Lcom/zjwh/android_wh_physicalfitness/wearable/model/DataPipeline;I)V", "getBpm", "()I", "getPipeline", "()Lcom/zjwh/android_wh_physicalfitness/wearable/model/DataPipeline;", "getTimestampMillis", "()J", "getVendor", "()Lcom/zjwh/android_wh_physicalfitness/wearable/model/VendorId;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "toString", "", "wearable_core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class HeartRate extends MetricSample {
        private final int bpm;

        @NotNull
        private final DataPipeline pipeline;
        private final long timestampMillis;

        @NotNull
        private final VendorId vendor;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HeartRate(long j, @NotNull VendorId vendor, @NotNull DataPipeline pipeline, int i) {
            super(null);
            Intrinsics.checkNotNullParameter(vendor, "vendor");
            Intrinsics.checkNotNullParameter(pipeline, "pipeline");
            this.timestampMillis = j;
            this.vendor = vendor;
            this.pipeline = pipeline;
            this.bpm = i;
        }

        public static /* synthetic */ HeartRate copy$default(HeartRate heartRate, long j, VendorId vendorId, DataPipeline dataPipeline, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                j = heartRate.timestampMillis;
            }
            long j2 = j;
            if ((i2 & 2) != 0) {
                vendorId = heartRate.vendor;
            }
            VendorId vendorId2 = vendorId;
            if ((i2 & 4) != 0) {
                dataPipeline = heartRate.pipeline;
            }
            DataPipeline dataPipeline2 = dataPipeline;
            if ((i2 & 8) != 0) {
                i = heartRate.bpm;
            }
            return heartRate.copy(j2, vendorId2, dataPipeline2, i);
        }

        /* renamed from: component1, reason: from getter */
        public final long getTimestampMillis() {
            return this.timestampMillis;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final VendorId getVendor() {
            return this.vendor;
        }

        @NotNull
        /* renamed from: component3, reason: from getter */
        public final DataPipeline getPipeline() {
            return this.pipeline;
        }

        /* renamed from: component4, reason: from getter */
        public final int getBpm() {
            return this.bpm;
        }

        @NotNull
        public final HeartRate copy(long timestampMillis, @NotNull VendorId vendor, @NotNull DataPipeline pipeline, int bpm) {
            Intrinsics.checkNotNullParameter(vendor, "vendor");
            Intrinsics.checkNotNullParameter(pipeline, "pipeline");
            return new HeartRate(timestampMillis, vendor, pipeline, bpm);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HeartRate)) {
                return false;
            }
            HeartRate heartRate = (HeartRate) other;
            return this.timestampMillis == heartRate.timestampMillis && this.vendor == heartRate.vendor && this.pipeline == heartRate.pipeline && this.bpm == heartRate.bpm;
        }

        public final int getBpm() {
            return this.bpm;
        }

        @Override // com.zjwh.android_wh_physicalfitness.wearable.model.MetricSample
        @NotNull
        public DataPipeline getPipeline() {
            return this.pipeline;
        }

        @Override // com.zjwh.android_wh_physicalfitness.wearable.model.MetricSample
        public long getTimestampMillis() {
            return this.timestampMillis;
        }

        @Override // com.zjwh.android_wh_physicalfitness.wearable.model.MetricSample
        @NotNull
        public VendorId getVendor() {
            return this.vendor;
        }

        public int hashCode() {
            return (((((Long.hashCode(this.timestampMillis) * 31) + this.vendor.hashCode()) * 31) + this.pipeline.hashCode()) * 31) + Integer.hashCode(this.bpm);
        }

        @NotNull
        public String toString() {
            return "HeartRate(timestampMillis=" + this.timestampMillis + ", vendor=" + this.vendor + ", pipeline=" + this.pipeline + ", bpm=" + this.bpm + ")";
        }
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J1\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001e"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/wearable/model/MetricSample$Steps;", "Lcom/zjwh/android_wh_physicalfitness/wearable/model/MetricSample;", "timestampMillis", "", "vendor", "Lcom/zjwh/android_wh_physicalfitness/wearable/model/VendorId;", "pipeline", "Lcom/zjwh/android_wh_physicalfitness/wearable/model/DataPipeline;", "totalSteps", "(JLcom/zjwh/android_wh_physicalfitness/wearable/model/VendorId;Lcom/zjwh/android_wh_physicalfitness/wearable/model/DataPipeline;J)V", "getPipeline", "()Lcom/zjwh/android_wh_physicalfitness/wearable/model/DataPipeline;", "getTimestampMillis", "()J", "getTotalSteps", "getVendor", "()Lcom/zjwh/android_wh_physicalfitness/wearable/model/VendorId;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "wearable_core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class Steps extends MetricSample {

        @NotNull
        private final DataPipeline pipeline;
        private final long timestampMillis;
        private final long totalSteps;

        @NotNull
        private final VendorId vendor;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Steps(long j, @NotNull VendorId vendor, @NotNull DataPipeline pipeline, long j2) {
            super(null);
            Intrinsics.checkNotNullParameter(vendor, "vendor");
            Intrinsics.checkNotNullParameter(pipeline, "pipeline");
            this.timestampMillis = j;
            this.vendor = vendor;
            this.pipeline = pipeline;
            this.totalSteps = j2;
        }

        public static /* synthetic */ Steps copy$default(Steps steps, long j, VendorId vendorId, DataPipeline dataPipeline, long j2, int i, Object obj) {
            if ((i & 1) != 0) {
                j = steps.timestampMillis;
            }
            long j3 = j;
            if ((i & 2) != 0) {
                vendorId = steps.vendor;
            }
            VendorId vendorId2 = vendorId;
            if ((i & 4) != 0) {
                dataPipeline = steps.pipeline;
            }
            DataPipeline dataPipeline2 = dataPipeline;
            if ((i & 8) != 0) {
                j2 = steps.totalSteps;
            }
            return steps.copy(j3, vendorId2, dataPipeline2, j2);
        }

        /* renamed from: component1, reason: from getter */
        public final long getTimestampMillis() {
            return this.timestampMillis;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final VendorId getVendor() {
            return this.vendor;
        }

        @NotNull
        /* renamed from: component3, reason: from getter */
        public final DataPipeline getPipeline() {
            return this.pipeline;
        }

        /* renamed from: component4, reason: from getter */
        public final long getTotalSteps() {
            return this.totalSteps;
        }

        @NotNull
        public final Steps copy(long timestampMillis, @NotNull VendorId vendor, @NotNull DataPipeline pipeline, long totalSteps) {
            Intrinsics.checkNotNullParameter(vendor, "vendor");
            Intrinsics.checkNotNullParameter(pipeline, "pipeline");
            return new Steps(timestampMillis, vendor, pipeline, totalSteps);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Steps)) {
                return false;
            }
            Steps steps = (Steps) other;
            return this.timestampMillis == steps.timestampMillis && this.vendor == steps.vendor && this.pipeline == steps.pipeline && this.totalSteps == steps.totalSteps;
        }

        @Override // com.zjwh.android_wh_physicalfitness.wearable.model.MetricSample
        @NotNull
        public DataPipeline getPipeline() {
            return this.pipeline;
        }

        @Override // com.zjwh.android_wh_physicalfitness.wearable.model.MetricSample
        public long getTimestampMillis() {
            return this.timestampMillis;
        }

        public final long getTotalSteps() {
            return this.totalSteps;
        }

        @Override // com.zjwh.android_wh_physicalfitness.wearable.model.MetricSample
        @NotNull
        public VendorId getVendor() {
            return this.vendor;
        }

        public int hashCode() {
            return (((((Long.hashCode(this.timestampMillis) * 31) + this.vendor.hashCode()) * 31) + this.pipeline.hashCode()) * 31) + Long.hashCode(this.totalSteps);
        }

        @NotNull
        public String toString() {
            return "Steps(timestampMillis=" + this.timestampMillis + ", vendor=" + this.vendor + ", pipeline=" + this.pipeline + ", totalSteps=" + this.totalSteps + ")";
        }
    }

    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0016\u001a\u00020\tHÆ\u0003J1\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006 "}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/wearable/model/MetricSample$VerticalOscillation;", "Lcom/zjwh/android_wh_physicalfitness/wearable/model/MetricSample;", "timestampMillis", "", "vendor", "Lcom/zjwh/android_wh_physicalfitness/wearable/model/VendorId;", "pipeline", "Lcom/zjwh/android_wh_physicalfitness/wearable/model/DataPipeline;", "millimeters", "", "(JLcom/zjwh/android_wh_physicalfitness/wearable/model/VendorId;Lcom/zjwh/android_wh_physicalfitness/wearable/model/DataPipeline;D)V", "getMillimeters", "()D", "getPipeline", "()Lcom/zjwh/android_wh_physicalfitness/wearable/model/DataPipeline;", "getTimestampMillis", "()J", "getVendor", "()Lcom/zjwh/android_wh_physicalfitness/wearable/model/VendorId;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "wearable_core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class VerticalOscillation extends MetricSample {
        private final double millimeters;

        @NotNull
        private final DataPipeline pipeline;
        private final long timestampMillis;

        @NotNull
        private final VendorId vendor;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public VerticalOscillation(long j, @NotNull VendorId vendor, @NotNull DataPipeline pipeline, double d) {
            super(null);
            Intrinsics.checkNotNullParameter(vendor, "vendor");
            Intrinsics.checkNotNullParameter(pipeline, "pipeline");
            this.timestampMillis = j;
            this.vendor = vendor;
            this.pipeline = pipeline;
            this.millimeters = d;
        }

        public static /* synthetic */ VerticalOscillation copy$default(VerticalOscillation verticalOscillation, long j, VendorId vendorId, DataPipeline dataPipeline, double d, int i, Object obj) {
            if ((i & 1) != 0) {
                j = verticalOscillation.timestampMillis;
            }
            long j2 = j;
            if ((i & 2) != 0) {
                vendorId = verticalOscillation.vendor;
            }
            VendorId vendorId2 = vendorId;
            if ((i & 4) != 0) {
                dataPipeline = verticalOscillation.pipeline;
            }
            DataPipeline dataPipeline2 = dataPipeline;
            if ((i & 8) != 0) {
                d = verticalOscillation.millimeters;
            }
            return verticalOscillation.copy(j2, vendorId2, dataPipeline2, d);
        }

        /* renamed from: component1, reason: from getter */
        public final long getTimestampMillis() {
            return this.timestampMillis;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final VendorId getVendor() {
            return this.vendor;
        }

        @NotNull
        /* renamed from: component3, reason: from getter */
        public final DataPipeline getPipeline() {
            return this.pipeline;
        }

        /* renamed from: component4, reason: from getter */
        public final double getMillimeters() {
            return this.millimeters;
        }

        @NotNull
        public final VerticalOscillation copy(long timestampMillis, @NotNull VendorId vendor, @NotNull DataPipeline pipeline, double millimeters) {
            Intrinsics.checkNotNullParameter(vendor, "vendor");
            Intrinsics.checkNotNullParameter(pipeline, "pipeline");
            return new VerticalOscillation(timestampMillis, vendor, pipeline, millimeters);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof VerticalOscillation)) {
                return false;
            }
            VerticalOscillation verticalOscillation = (VerticalOscillation) other;
            return this.timestampMillis == verticalOscillation.timestampMillis && this.vendor == verticalOscillation.vendor && this.pipeline == verticalOscillation.pipeline && Double.compare(this.millimeters, verticalOscillation.millimeters) == 0;
        }

        public final double getMillimeters() {
            return this.millimeters;
        }

        @Override // com.zjwh.android_wh_physicalfitness.wearable.model.MetricSample
        @NotNull
        public DataPipeline getPipeline() {
            return this.pipeline;
        }

        @Override // com.zjwh.android_wh_physicalfitness.wearable.model.MetricSample
        public long getTimestampMillis() {
            return this.timestampMillis;
        }

        @Override // com.zjwh.android_wh_physicalfitness.wearable.model.MetricSample
        @NotNull
        public VendorId getVendor() {
            return this.vendor;
        }

        public int hashCode() {
            return (((((Long.hashCode(this.timestampMillis) * 31) + this.vendor.hashCode()) * 31) + this.pipeline.hashCode()) * 31) + Double.hashCode(this.millimeters);
        }

        @NotNull
        public String toString() {
            return "VerticalOscillation(timestampMillis=" + this.timestampMillis + ", vendor=" + this.vendor + ", pipeline=" + this.pipeline + ", millimeters=" + this.millimeters + ")";
        }
    }

    public /* synthetic */ MetricSample(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @NotNull
    public abstract DataPipeline getPipeline();

    public abstract long getTimestampMillis();

    @NotNull
    public abstract VendorId getVendor();

    private MetricSample() {
    }
}
