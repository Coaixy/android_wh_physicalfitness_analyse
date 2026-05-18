package com.life.humanaction.staisport.algorithms.junior;

import android.graphics.PointF;
import com.life.humanaction.staisport.entity.MonitorFrameIn;
import com.life.humanaction.staisport.sdk.IAlgorithm;
import com.life.humanaction.staisport.utils.AiSDKExtKt;
import com.obs.services.internal.Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0015\n\u0002\b\r\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J&\u0010%\u001a\u00020\u00142\f\u0010&\u001a\b\u0012\u0004\u0012\u00020(0'2\u0006\u0010)\u001a\u00020\r2\u0006\u0010*\u001a\u00020\rH\u0016J\u001e\u0010+\u001a\u00020\r2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020(0'2\u0006\u0010,\u001a\u00020\rH\u0016J\b\u0010-\u001a\u00020\rH\u0016J\b\u0010.\u001a\u00020\u0019H\u0016J\u0016\u0010/\u001a\u00020\u00042\f\u0010&\u001a\b\u0012\u0004\u0012\u00020(0'H\u0016J\u0016\u00100\u001a\u00020\u00042\f\u0010&\u001a\b\u0012\u0004\u0012\u00020(0'H\u0002J\u0016\u00101\u001a\u00020\u00042\f\u0010&\u001a\b\u0012\u0004\u0012\u00020(0'H\u0002J\u0016\u00102\u001a\u00020\u00042\f\u0010&\u001a\b\u0012\u0004\u0012\u00020(0'H\u0002J\u0016\u00103\u001a\u00020\u00042\f\u0010&\u001a\b\u0012\u0004\u0012\u00020(0'H\u0002J\u0016\u00104\u001a\u00020\u00042\f\u0010&\u001a\b\u0012\u0004\u0012\u00020(0'H\u0002J\u0016\u00105\u001a\u00020\u00042\f\u0010&\u001a\b\u0012\u0004\u0012\u00020(0'H\u0002J\u0016\u00106\u001a\u00020\u00042\f\u0010&\u001a\b\u0012\u0004\u0012\u00020(0'H\u0002J\u0016\u00107\u001a\u00020\u00042\f\u0010&\u001a\b\u0012\u0004\u0012\u00020(0'H\u0002J\u0016\u00108\u001a\u00020\u00042\f\u0010&\u001a\b\u0012\u0004\u0012\u00020(0'H\u0002J\u0016\u00109\u001a\u00020\u00042\f\u0010&\u001a\b\u0012\u0004\u0012\u00020(0'H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\rX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006:"}, d2 = {"Lcom/life/humanaction/staisport/algorithms/junior/ArmsRoundJV;", "Lcom/life/humanaction/staisport/sdk/IAlgorithm;", "()V", "bool1", "", "bool2", "bool3", "bool4", "bool5", "bool6", "bottomY", "", "counters", "", "currentTimestamp", "", "errornum", "height", "isReady", "isStart", "Lcom/life/humanaction/staisport/entity/MonitorFrameIn;", "lankleY", "lshoulderY", Constants.ObsRequestParams.MARKER, "misAction", "", "noseY", "now", "personHeight1", "personHeight2", "rankleY", "rshoulderY", "shoulderRes", "shoulderXRes", "then", "topY", "var_counter", "checkPoseReady", "objectInfoArray", "", "Landroid/graphics/PointF;", "drawViewWidth", "drawViewHeight", "counterNow", "millsec", "getCounter", "getMis", "isInScreen", "nextState10", "nextState11", "nextState2", "nextState3", "nextState4", "nextState5", "nextState6", "nextState7", "nextState8", "nextState9", "STAIsport_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class ArmsRoundJV implements IAlgorithm {
    private boolean bool1;
    private boolean bool2;
    private boolean bool3;
    private boolean bool4;
    private boolean bool5;
    private boolean bool6;
    private float bottomY;
    private int counters;
    private long currentTimestamp;
    private final int errornum;
    private int height;
    private int isReady;
    private float lankleY;
    private float lshoulderY;
    private int marker;
    private float noseY;
    private long now;
    private float personHeight1;
    private float personHeight2;
    private float rankleY;
    private float rshoulderY;
    private float shoulderRes;
    private float shoulderXRes;
    private long then;
    private float topY;
    private int var_counter;

    @NotNull
    private MonitorFrameIn isStart = new MonitorFrameIn(false, false, 3, null);

    @NotNull
    private final int[] misAction = new int[8];

    private final boolean nextState10(List<PointF> objectInfoArray) {
        float f = objectInfoArray.get(7).y;
        float f2 = this.topY;
        if (AiSDKExtKt.isBetween(f, f2 * 0.7d, f2 * 1.2d)) {
            float f3 = objectInfoArray.get(6).y;
            float f4 = this.topY;
            if (AiSDKExtKt.isBetween(f3, f4 * 0.7d, f4 * 1.2d)) {
                return true;
            }
        }
        return false;
    }

    private final boolean nextState11(List<PointF> objectInfoArray) {
        float f = objectInfoArray.get(6).y;
        float f2 = this.bottomY;
        if (AiSDKExtKt.isBetween(f, f2 * 0.8d, f2 * 1.2d)) {
            float f3 = objectInfoArray.get(7).y;
            float f4 = this.bottomY;
            if (AiSDKExtKt.isBetween(f3, f4 * 0.8d, f4 * 1.2d)) {
                return true;
            }
        }
        return false;
    }

    private final boolean nextState2(List<PointF> objectInfoArray) {
        float f = objectInfoArray.get(6).y;
        float f2 = this.topY;
        if (!AiSDKExtKt.isBetween(f, f2 * 0.7d, f2 * 1.2d)) {
            return false;
        }
        float f3 = objectInfoArray.get(7).y;
        float f4 = this.bottomY;
        if (!AiSDKExtKt.isBetween(f3, f4 * 0.8d, f4 * 1.2d)) {
            return false;
        }
        this.marker = 0;
        return true;
    }

    private final boolean nextState3(List<PointF> objectInfoArray) {
        return ((double) (objectInfoArray.get(7).x - objectInfoArray.get(6).x)) >= ((double) this.shoulderXRes) * 1.2d;
    }

    private final boolean nextState4(List<PointF> objectInfoArray) {
        float f = objectInfoArray.get(7).y;
        float f2 = this.topY;
        if (AiSDKExtKt.isBetween(f, f2 * 0.7d, f2 * 1.2d)) {
            float f3 = objectInfoArray.get(6).y;
            float f4 = this.bottomY;
            if (AiSDKExtKt.isBetween(f3, f4 * 0.8d, f4 * 1.2d)) {
                this.marker = 1;
                return true;
            }
        }
        return false;
    }

    private final boolean nextState5(List<PointF> objectInfoArray) {
        float f = objectInfoArray.get(6).y;
        float f2 = this.topY;
        if (AiSDKExtKt.isBetween(f, f2 * 0.7d, f2 * 1.2d)) {
            float f3 = objectInfoArray.get(7).y;
            float f4 = this.bottomY;
            if (AiSDKExtKt.isBetween(f3, f4 * 0.8d, f4 * 1.2d)) {
                return true;
            }
        }
        return false;
    }

    private final boolean nextState6(List<PointF> objectInfoArray) {
        float f = objectInfoArray.get(7).y;
        float f2 = this.topY;
        if (AiSDKExtKt.isBetween(f, f2 * 0.7d, f2 * 1.2d)) {
            float f3 = objectInfoArray.get(6).y;
            float f4 = this.bottomY;
            if (AiSDKExtKt.isBetween(f3, f4 * 0.8d, f4 * 1.2d)) {
                return true;
            }
        }
        return false;
    }

    private final boolean nextState7(List<PointF> objectInfoArray) {
        return ((double) Math.abs(objectInfoArray.get(7).x - objectInfoArray.get(6).x)) < ((double) this.shoulderXRes) * 1.1d && ((double) Math.abs(objectInfoArray.get(7).y - objectInfoArray.get(6).y)) <= ((double) this.height) * 0.1d;
    }

    private final boolean nextState8(List<PointF> objectInfoArray) {
        float f = objectInfoArray.get(7).y;
        float f2 = this.topY;
        if (AiSDKExtKt.isBetween(f, f2 * 0.7d, f2 * 1.2d)) {
            float f3 = objectInfoArray.get(6).y;
            float f4 = this.topY;
            if (AiSDKExtKt.isBetween(f3, f4 * 0.7d, f4 * 1.2d)) {
                this.marker = 1;
                return true;
            }
        }
        return false;
    }

    private final boolean nextState9(List<PointF> objectInfoArray) {
        float f = objectInfoArray.get(6).y;
        float f2 = this.bottomY;
        if (!AiSDKExtKt.isBetween(f, f2 * 0.8d, f2 * 1.2d)) {
            return false;
        }
        float f3 = objectInfoArray.get(7).y;
        float f4 = this.bottomY;
        if (!AiSDKExtKt.isBetween(f3, f4 * 0.8d, f4 * 1.2d)) {
            return false;
        }
        this.marker = 0;
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x018f  */
    @Override // com.life.humanaction.staisport.sdk.IAlgorithm
    @org.jetbrains.annotations.NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.life.humanaction.staisport.entity.MonitorFrameIn checkPoseReady(@org.jetbrains.annotations.NotNull java.util.List<android.graphics.PointF> r19, int r20, int r21) {
        /*
            Method dump skipped, instructions count: 482
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.life.humanaction.staisport.algorithms.junior.ArmsRoundJV.checkPoseReady(java.util.List, int, int):com.life.humanaction.staisport.entity.MonitorFrameIn");
    }

    @Override // com.life.humanaction.staisport.sdk.IAlgorithm
    public int counterNow(@NotNull List<PointF> objectInfoArray, int millsec) {
        Intrinsics.checkNotNullParameter(objectInfoArray, "objectInfoArray");
        if (!this.isStart.getFrameIn() || objectInfoArray.get(0).y <= 0.0f || objectInfoArray.get(2).y <= 0.0f || objectInfoArray.get(3).y <= 0.0f || objectInfoArray.get(4).y <= 0.0f || objectInfoArray.get(5).y <= 0.0f || objectInfoArray.get(6).y <= 0.0f || objectInfoArray.get(7).y <= 0.0f || objectInfoArray.get(8).y <= 0.0f || objectInfoArray.get(9).y <= 0.0f) {
            this.bool2 = false;
            this.bool3 = false;
            this.bool4 = false;
            this.bool5 = false;
            this.bool6 = false;
        } else if (this.bool2 || nextState2(objectInfoArray) || nextState4(objectInfoArray)) {
            this.bool2 = true;
            int[] iArr = this.misAction;
            int i = this.marker;
            iArr[4] = i;
            if (i != 0) {
                if (i == 1 && (nextState3(objectInfoArray) || this.bool5)) {
                    this.bool5 = true;
                    this.misAction[2] = 1;
                    if (nextState5(objectInfoArray) || this.bool6) {
                        int[] iArr2 = this.misAction;
                        iArr2[3] = 1;
                        this.bool1 = false;
                        this.bool2 = false;
                        this.bool5 = false;
                        this.bool6 = false;
                        iArr2[2] = 0;
                        iArr2[3] = 0;
                        this.counters++;
                        this.var_counter = 1;
                        return 1;
                    }
                }
            } else if (nextState3(objectInfoArray) || this.bool3) {
                this.bool3 = true;
                this.misAction[0] = 1;
                if (nextState6(objectInfoArray) || this.bool4) {
                    int[] iArr3 = this.misAction;
                    iArr3[1] = 1;
                    this.bool1 = false;
                    this.bool2 = false;
                    this.bool3 = false;
                    this.bool4 = false;
                    iArr3[0] = 0;
                    iArr3[1] = 0;
                    this.counters++;
                    this.var_counter = 1;
                    return 1;
                }
            }
        }
        this.var_counter = 0;
        return 0;
    }

    @Override // com.life.humanaction.staisport.sdk.IAlgorithm
    /* renamed from: getCounter, reason: from getter */
    public int getCounters() {
        return this.counters;
    }

    @Override // com.life.humanaction.staisport.sdk.IAlgorithm
    @NotNull
    /* renamed from: getMis, reason: from getter */
    public int[] getMisAction() {
        return this.misAction;
    }

    @Override // com.life.humanaction.staisport.sdk.IAlgorithm
    public boolean isInScreen(@NotNull List<PointF> objectInfoArray) {
        Intrinsics.checkNotNullParameter(objectInfoArray, "objectInfoArray");
        if (objectInfoArray.get(0).y <= 0.0f || objectInfoArray.get(0).y >= this.height || objectInfoArray.get(2).y <= 0.0f || objectInfoArray.get(2).y >= this.height || objectInfoArray.get(3).y <= 0.0f || objectInfoArray.get(3).y >= this.height || objectInfoArray.get(4).y <= 0.0f || objectInfoArray.get(5).y >= this.height || objectInfoArray.get(5).y <= 0.0f || objectInfoArray.get(5).y >= this.height || objectInfoArray.get(10).y <= 0.0f || objectInfoArray.get(10).y >= this.height || objectInfoArray.get(11).y <= 0.0f || objectInfoArray.get(11).y >= this.height) {
            this.then = System.currentTimeMillis();
            this.isStart.setMonitorIn(false);
        } else {
            this.isStart.setMonitorIn(true);
            this.now = System.currentTimeMillis();
        }
        return this.isStart.getMonitorIn();
    }
}
