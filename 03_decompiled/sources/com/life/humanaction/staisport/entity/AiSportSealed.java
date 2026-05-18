package com.life.humanaction.staisport.entity;

import com.life.humanaction.staisport.sdk.AiSportEnum;
import com.life.humanaction.staisport.utils.AiSportUtils;
import com.zjwh.android_wh_physicalfitness.mvi.WebViewActivity;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b+\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u000267Bq\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\t\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0007\u0012\u0006\u0010\u0010\u001a\u00020\f\u0012\b\b\u0002\u0010\u0011\u001a\u00020\t\u0012\u0006\u0010\u0012\u001a\u00020\u0005¢\u0006\u0002\u0010\u0013J\u0006\u00103\u001a\u00020\fJ\u0006\u00104\u001a\u00020\fJ\u0006\u00105\u001a\u00020\u0007R\u001a\u0010\u0010\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u000e\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0012\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001a\u0010 \u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0015\"\u0004\b\"\u0010\u0017R\u001a\u0010#\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0015\"\u0004\b%\u0010\u0017R\u001a\u0010\u000f\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010&\"\u0004\b'\u0010(R\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010&R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010&R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u0019R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001dR\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u0015\"\u0004\b,\u0010\u0017R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u001a\u0010\r\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u0015\"\u0004\b0\u0010\u0017R\u001a\u0010\u0011\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010\u0019\"\u0004\b2\u0010\u001b\u0082\u0001\u000289¨\u0006:"}, d2 = {"Lcom/life/humanaction/staisport/entity/AiSportSealed;", "Ljava/io/Serializable;", "sportEnum", "Lcom/life/humanaction/staisport/sdk/AiSportEnum;", "recordFilePath", "", "isLandSpace", "", "readyFrame", "", "isFree", "score", "", "sportTime", "algorithmType", "isCompiler", "aiCount", WebViewActivity.SPORT_TYPE, "certificate", "(Lcom/life/humanaction/staisport/sdk/AiSportEnum;Ljava/lang/String;ZIZJJIZJILjava/lang/String;)V", "getAiCount", "()J", "setAiCount", "(J)V", "getAlgorithmType", "()I", "setAlgorithmType", "(I)V", "getCertificate", "()Ljava/lang/String;", "setCertificate", "(Ljava/lang/String;)V", "historyScore", "getHistoryScore", "setHistoryScore", "historyTimestamp", "getHistoryTimestamp", "setHistoryTimestamp", "()Z", "setCompiler", "(Z)V", "getReadyFrame", "getRecordFilePath", "getScore", "setScore", "getSportEnum", "()Lcom/life/humanaction/staisport/sdk/AiSportEnum;", "getSportTime", "setSportTime", "getSportType", "setSportType", "getSportTargetCount", "getSportTargetTime", "isOnlyTimeSport", "Count", "Timer", "Lcom/life/humanaction/staisport/entity/AiSportSealed$Count;", "Lcom/life/humanaction/staisport/entity/AiSportSealed$Timer;", "STAIsport_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public abstract class AiSportSealed implements Serializable {
    private long aiCount;
    private int algorithmType;

    @NotNull
    private String certificate;
    private long historyScore;
    private long historyTimestamp;
    private boolean isCompiler;
    private final boolean isFree;
    private final boolean isLandSpace;
    private final int readyFrame;

    @NotNull
    private final String recordFilePath;
    private long score;

    @NotNull
    private final AiSportEnum sportEnum;
    private long sportTime;
    private int sportType;

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002BU\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\u0004\u0012\b\b\u0002\u0010\f\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0004\u0012\u0006\u0010\u0010\u001a\u00020\b¢\u0006\u0002\u0010\u0011R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/life/humanaction/staisport/entity/AiSportSealed$Count;", "Lcom/life/humanaction/staisport/entity/AiSportSealed;", "Ljava/io/Serializable;", "targetCount", "", "sportEnum", "Lcom/life/humanaction/staisport/sdk/AiSportEnum;", "recordFilePath", "", "isFeel", "", "algorithmType", "isCompiler", "aiCount", "", WebViewActivity.SPORT_TYPE, "certificate", "(ILcom/life/humanaction/staisport/sdk/AiSportEnum;Ljava/lang/String;ZIZJILjava/lang/String;)V", "getTargetCount", "()I", "STAIsport_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Count extends AiSportSealed implements Serializable {
        private final int targetCount;

        public /* synthetic */ Count(int i, AiSportEnum aiSportEnum, String str, boolean z, int i2, boolean z2, long j, int i3, String str2, int i4, DefaultConstructorMarker defaultConstructorMarker) {
            this(i, aiSportEnum, str, (i4 & 8) != 0 ? false : z, i2, (i4 & 32) != 0 ? false : z2, (i4 & 64) != 0 ? 0L : j, (i4 & 128) != 0 ? 0 : i3, str2);
        }

        public final int getTargetCount() {
            return this.targetCount;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public Count(int r19, @org.jetbrains.annotations.NotNull com.life.humanaction.staisport.sdk.AiSportEnum r20, @org.jetbrains.annotations.NotNull java.lang.String r21, boolean r22, int r23, boolean r24, long r25, int r27, @org.jetbrains.annotations.NotNull java.lang.String r28) {
            /*
                r18 = this;
                r4 = r20
                r0 = r18
                r1 = r20
                r2 = r21
                r5 = r22
                r10 = r23
                r11 = r24
                r12 = r25
                r14 = r27
                r15 = r28
                java.lang.String r3 = "sportEnum"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r3)
                java.lang.String r3 = "recordFilePath"
                r6 = r21
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r3)
                java.lang.String r3 = "certificate"
                r6 = r28
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r3)
                com.life.humanaction.staisport.utils.AiSportUtils r6 = com.life.humanaction.staisport.utils.AiSportUtils.INSTANCE
                boolean r3 = r6.isLandScapeSport(r4)
                int r4 = r6.getSportFrame(r4)
                r16 = 96
                r17 = 0
                r6 = 0
                r8 = 0
                r0.<init>(r1, r2, r3, r4, r5, r6, r8, r10, r11, r12, r14, r15, r16, r17)
                r1 = r19
                r0.targetCount = r1
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.life.humanaction.staisport.entity.AiSportSealed.Count.<init>(int, com.life.humanaction.staisport.sdk.AiSportEnum, java.lang.String, boolean, int, boolean, long, int, java.lang.String):void");
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\n\u0018\u00002\u00020\u00012\u00020\u0002BU\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\n\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u000f\u001a\u00020\f\u0012\u0006\u0010\u0010\u001a\u00020\b¢\u0006\u0002\u0010\u0011R\u0011\u0010\u0012\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/life/humanaction/staisport/entity/AiSportSealed$Timer;", "Lcom/life/humanaction/staisport/entity/AiSportSealed;", "Ljava/io/Serializable;", "targetTime", "", "sportEnum", "Lcom/life/humanaction/staisport/sdk/AiSportEnum;", "recordFilePath", "", "isFeel", "", "algorithmType", "", "isCompiler", "aiCount", WebViewActivity.SPORT_TYPE, "certificate", "(JLcom/life/humanaction/staisport/sdk/AiSportEnum;Ljava/lang/String;ZIZJILjava/lang/String;)V", "isOnlyTime", "()Z", "getTargetTime", "()J", "STAIsport_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Timer extends AiSportSealed implements Serializable {
        private final long targetTime;

        public /* synthetic */ Timer(long j, AiSportEnum aiSportEnum, String str, boolean z, int i, boolean z2, long j2, int i2, String str2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(j, aiSportEnum, str, (i3 & 8) != 0 ? false : z, i, (i3 & 32) != 0 ? false : z2, (i3 & 64) != 0 ? 0L : j2, (i3 & 128) != 0 ? 0 : i2, str2);
        }

        public final long getTargetTime() {
            return this.targetTime;
        }

        public final boolean isOnlyTime() {
            return AiSportUtils.INSTANCE.isOnlyTimerSport(getSportEnum());
        }

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public Timer(long r19, @org.jetbrains.annotations.NotNull com.life.humanaction.staisport.sdk.AiSportEnum r21, @org.jetbrains.annotations.NotNull java.lang.String r22, boolean r23, int r24, boolean r25, long r26, int r28, @org.jetbrains.annotations.NotNull java.lang.String r29) {
            /*
                r18 = this;
                r4 = r21
                r0 = r18
                r1 = r21
                r2 = r22
                r5 = r23
                r10 = r24
                r11 = r25
                r12 = r26
                r14 = r28
                r15 = r29
                java.lang.String r3 = "sportEnum"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r3)
                java.lang.String r3 = "recordFilePath"
                r6 = r22
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r3)
                java.lang.String r3 = "certificate"
                r6 = r29
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r3)
                com.life.humanaction.staisport.utils.AiSportUtils r6 = com.life.humanaction.staisport.utils.AiSportUtils.INSTANCE
                boolean r3 = r6.isLandScapeSport(r4)
                int r4 = r6.getSportFrame(r4)
                r16 = 96
                r17 = 0
                r6 = 0
                r8 = 0
                r0.<init>(r1, r2, r3, r4, r5, r6, r8, r10, r11, r12, r14, r15, r16, r17)
                r1 = r19
                r0.targetTime = r1
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.life.humanaction.staisport.entity.AiSportSealed.Timer.<init>(long, com.life.humanaction.staisport.sdk.AiSportEnum, java.lang.String, boolean, int, boolean, long, int, java.lang.String):void");
        }
    }

    public /* synthetic */ AiSportSealed(AiSportEnum aiSportEnum, String str, boolean z, int i, boolean z2, long j, long j2, int i2, boolean z3, long j3, int i3, String str2, DefaultConstructorMarker defaultConstructorMarker) {
        this(aiSportEnum, str, z, i, z2, j, j2, i2, z3, j3, i3, str2);
    }

    public final long getAiCount() {
        return this.aiCount;
    }

    public final int getAlgorithmType() {
        return this.algorithmType;
    }

    @NotNull
    public final String getCertificate() {
        return this.certificate;
    }

    public final long getHistoryScore() {
        return this.historyScore;
    }

    public final long getHistoryTimestamp() {
        return this.historyTimestamp;
    }

    public final int getReadyFrame() {
        return this.readyFrame;
    }

    @NotNull
    public final String getRecordFilePath() {
        return this.recordFilePath;
    }

    public final long getScore() {
        return this.score;
    }

    @NotNull
    public final AiSportEnum getSportEnum() {
        return this.sportEnum;
    }

    public final long getSportTargetCount() {
        if (this instanceof Count) {
            if (this.isFree) {
                return -1L;
            }
            return ((Count) this).getTargetCount();
        }
        if (this instanceof Timer) {
            return -1L;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final long getSportTargetTime() {
        if (this instanceof Count) {
            return 0L;
        }
        if (!(this instanceof Timer)) {
            throw new NoWhenBranchMatchedException();
        }
        Timer timer = (Timer) this;
        if (timer.isOnlyTime() && this.isFree) {
            return 0L;
        }
        return timer.getTargetTime();
    }

    public final long getSportTime() {
        return this.sportTime;
    }

    public final int getSportType() {
        return this.sportType;
    }

    /* renamed from: isCompiler, reason: from getter */
    public final boolean getIsCompiler() {
        return this.isCompiler;
    }

    /* renamed from: isFree, reason: from getter */
    public final boolean getIsFree() {
        return this.isFree;
    }

    /* renamed from: isLandSpace, reason: from getter */
    public final boolean getIsLandSpace() {
        return this.isLandSpace;
    }

    public final boolean isOnlyTimeSport() {
        return (this instanceof Timer) && ((Timer) this).isOnlyTime();
    }

    public final void setAiCount(long j) {
        this.aiCount = j;
    }

    public final void setAlgorithmType(int i) {
        this.algorithmType = i;
    }

    public final void setCertificate(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.certificate = str;
    }

    public final void setCompiler(boolean z) {
        this.isCompiler = z;
    }

    public final void setHistoryScore(long j) {
        this.historyScore = j;
    }

    public final void setHistoryTimestamp(long j) {
        this.historyTimestamp = j;
    }

    public final void setScore(long j) {
        this.score = j;
    }

    public final void setSportTime(long j) {
        this.sportTime = j;
    }

    public final void setSportType(int i) {
        this.sportType = i;
    }

    private AiSportSealed(AiSportEnum aiSportEnum, String str, boolean z, int i, boolean z2, long j, long j2, int i2, boolean z3, long j3, int i3, String str2) {
        this.sportEnum = aiSportEnum;
        this.recordFilePath = str;
        this.isLandSpace = z;
        this.readyFrame = i;
        this.isFree = z2;
        this.score = j;
        this.sportTime = j2;
        this.algorithmType = i2;
        this.isCompiler = z3;
        this.aiCount = j3;
        this.sportType = i3;
        this.certificate = str2;
    }

    public /* synthetic */ AiSportSealed(AiSportEnum aiSportEnum, String str, boolean z, int i, boolean z2, long j, long j2, int i2, boolean z3, long j3, int i3, String str2, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(aiSportEnum, str, z, i, z2, (i4 & 32) != 0 ? 0L : j, (i4 & 64) != 0 ? 0L : j2, (i4 & 128) != 0 ? 0 : i2, (i4 & 256) != 0 ? false : z3, j3, (i4 & 1024) != 0 ? 0 : i3, str2, null);
    }
}
