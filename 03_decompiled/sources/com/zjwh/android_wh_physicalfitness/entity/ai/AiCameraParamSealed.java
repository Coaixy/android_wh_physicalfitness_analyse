package com.zjwh.android_wh_physicalfitness.entity.ai;

import androidx.annotation.Keep;
import com.zjwh.android_wh_physicalfitness.mvi.WebViewActivity;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Keep
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0014\u0015B/\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\fR\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013\u0082\u0001\u0002\u0016\u0017¨\u0006\u0018"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/ai/AiCameraParamSealed;", "Ljava/io/Serializable;", "sportName", "", WebViewActivity.SPORT_TYPE, "", "isFree", "", "sportId", "taskId", "", "(Ljava/lang/String;IZIJ)V", "()Z", "getSportId", "()I", "getSportName", "()Ljava/lang/String;", "getSportType", "getTaskId", "()J", "Count", "Timer", "Lcom/zjwh/android_wh_physicalfitness/entity/ai/AiCameraParamSealed$Count;", "Lcom/zjwh/android_wh_physicalfitness/entity/ai/AiCameraParamSealed$Timer;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public abstract class AiCameraParamSealed implements Serializable {
    private final boolean isFree;
    private final int sportId;

    @NotNull
    private final String sportName;
    private final int sportType;
    private final long taskId;

    @Keep
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B7\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0004\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010\rR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/ai/AiCameraParamSealed$Count;", "Lcom/zjwh/android_wh_physicalfitness/entity/ai/AiCameraParamSealed;", "Ljava/io/Serializable;", "targetCount", "", "sportName", "", WebViewActivity.SPORT_TYPE, "isFree", "", "sportId", "taskId", "", "(ILjava/lang/String;IZIJ)V", "getTargetCount", "()I", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Count extends AiCameraParamSealed implements Serializable {
        private final int targetCount;

        public /* synthetic */ Count(int i, String str, int i2, boolean z, int i3, long j, int i4, DefaultConstructorMarker defaultConstructorMarker) {
            this(i, str, i2, (i4 & 8) != 0 ? false : z, i3, j);
        }

        public final int getTargetCount() {
            return this.targetCount;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Count(int i, @NotNull String sportName, int i2, boolean z, int i3, long j) {
            super(sportName, i2, z, i3, j, null);
            Intrinsics.checkNotNullParameter(sportName, "sportName");
            this.targetCount = i;
        }
    }

    @Keep
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B7\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\u0004¢\u0006\u0002\u0010\rR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/ai/AiCameraParamSealed$Timer;", "Lcom/zjwh/android_wh_physicalfitness/entity/ai/AiCameraParamSealed;", "Ljava/io/Serializable;", "targetTimestamp", "", "sportName", "", WebViewActivity.SPORT_TYPE, "", "isFree", "", "sportId", "taskId", "(JLjava/lang/String;IZIJ)V", "getTargetTimestamp", "()J", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Timer extends AiCameraParamSealed implements Serializable {
        private final long targetTimestamp;

        public /* synthetic */ Timer(long j, String str, int i, boolean z, int i2, long j2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(j, str, i, (i3 & 8) != 0 ? false : z, i2, j2);
        }

        public final long getTargetTimestamp() {
            return this.targetTimestamp;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Timer(long j, @NotNull String sportName, int i, boolean z, int i2, long j2) {
            super(sportName, i, z, i2, j2, null);
            Intrinsics.checkNotNullParameter(sportName, "sportName");
            this.targetTimestamp = j;
        }
    }

    public /* synthetic */ AiCameraParamSealed(String str, int i, boolean z, int i2, long j, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i, z, i2, j);
    }

    public final int getSportId() {
        return this.sportId;
    }

    @NotNull
    public final String getSportName() {
        return this.sportName;
    }

    public final int getSportType() {
        return this.sportType;
    }

    public final long getTaskId() {
        return this.taskId;
    }

    /* renamed from: isFree, reason: from getter */
    public final boolean getIsFree() {
        return this.isFree;
    }

    private AiCameraParamSealed(String str, int i, boolean z, int i2, long j) {
        this.sportName = str;
        this.sportType = i;
        this.isFree = z;
        this.sportId = i2;
        this.taskId = j;
    }
}
