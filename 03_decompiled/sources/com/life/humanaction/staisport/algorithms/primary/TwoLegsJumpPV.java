package com.life.humanaction.staisport.algorithms.primary;

import android.graphics.PointF;
import com.life.humanaction.staisport.entity.MonitorFrameIn;
import com.life.humanaction.staisport.sdk.IAlgorithm;
import com.life.humanaction.staisport.utils.AiSDKExtKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0015\n\u0002\b\r\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J&\u0010*\u001a\u00020\u00142\f\u0010+\u001a\b\u0012\u0004\u0012\u00020-0,2\u0006\u0010.\u001a\u00020\u00072\u0006\u0010/\u001a\u00020\u0007H\u0016J\u001e\u00100\u001a\u00020\u00072\f\u0010+\u001a\b\u0012\u0004\u0012\u00020-0,2\u0006\u00101\u001a\u00020\u0007H\u0016J\b\u00102\u001a\u00020\u0007H\u0016J\b\u00103\u001a\u00020\u001eH\u0016J\u0016\u00104\u001a\u00020\u00042\f\u0010+\u001a\b\u0012\u0004\u0012\u00020-0,H\u0016J\u0016\u00105\u001a\u00020\u00042\f\u0010+\u001a\b\u0012\u0004\u0012\u00020-0,H\u0002J\u0016\u00106\u001a\u00020\u00042\f\u0010+\u001a\b\u0012\u0004\u0012\u00020-0,H\u0002J\u0016\u00107\u001a\u00020\u00042\f\u0010+\u001a\b\u0012\u0004\u0012\u00020-0,H\u0002J\u0016\u00108\u001a\u00020\u00042\f\u0010+\u001a\b\u0012\u0004\u0012\u00020-0,H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\r0\fj\b\u0012\u0004\u0012\u00020\r`\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\r0\fj\b\u0012\u0004\u0012\u00020\r`\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\r0\fj\b\u0012\u0004\u0012\u00020\r`\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\r0\fj\b\u0012\u0004\u0012\u00020\r`\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0015\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u000e\u0010\u001a\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00069"}, d2 = {"Lcom/life/humanaction/staisport/algorithms/primary/TwoLegsJumpPV;", "Lcom/life/humanaction/staisport/sdk/IAlgorithm;", "()V", "bool1", "", "bool2", "counters", "", "currentTimestamp", "", "errornum", "filteredObjectInfo0", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "filteredObjectInfo11", "filteredObjectInfo15", "filteredObjectInfo5", "height", "isStart", "Lcom/life/humanaction/staisport/entity/MonitorFrameIn;", "jumoX", "getJumoX", "()F", "setJumoX", "(F)V", "lankleY", "lshoulderY", "mark", "misAction", "", "noseY", "personHeight1", "personHeight2", "rankleY", "refD", "reskneehip", "rshoulderY", "shoulderRes", "upperbody", "var_counter", "width", "checkPoseReady", "objectInfoArray", "", "Landroid/graphics/PointF;", "drawViewWidth", "drawViewHeight", "counterNow", "millsec", "getCounter", "getMis", "isInScreen", "nextState1", "nextState2", "nextState3", "nextState4", "STAIsport_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class TwoLegsJumpPV implements IAlgorithm {
    private boolean bool1;
    private boolean bool2;
    private int counters;
    private long currentTimestamp;
    private int errornum;
    private int height;
    private float jumoX;
    private float lankleY;
    private float lshoulderY;
    private int mark;
    private float noseY;
    private float personHeight1;
    private float personHeight2;
    private float rankleY;
    private float refD;
    private float reskneehip;
    private float rshoulderY;
    private float shoulderRes;
    private float upperbody;
    private int var_counter;
    private int width;

    @NotNull
    private MonitorFrameIn isStart = new MonitorFrameIn(false, false, 3, null);

    @NotNull
    private final int[] misAction = new int[5];

    @NotNull
    private final ArrayList<Float> filteredObjectInfo0 = new ArrayList<>();

    @NotNull
    private final ArrayList<Float> filteredObjectInfo5 = new ArrayList<>();

    @NotNull
    private final ArrayList<Float> filteredObjectInfo11 = new ArrayList<>();

    @NotNull
    private final ArrayList<Float> filteredObjectInfo15 = new ArrayList<>();

    private final boolean nextState1(List<PointF> objectInfoArray) {
        int size = this.filteredObjectInfo0.size();
        int i = size - 1;
        int i2 = size - 2;
        if (this.filteredObjectInfo0.get(i).doubleValue() + (this.refD * 0.01d) >= this.filteredObjectInfo0.get(i2).floatValue() || this.filteredObjectInfo5.get(i).doubleValue() + (this.refD * 0.01d) >= this.filteredObjectInfo5.get(i2).floatValue() || (this.filteredObjectInfo11.get(i).doubleValue() + (this.refD * 0.01d) >= this.filteredObjectInfo11.get(i2).floatValue() && this.filteredObjectInfo15.get(i).doubleValue() + (this.refD * 0.01d) >= this.filteredObjectInfo15.get(i2).floatValue())) {
            return false;
        }
        this.jumoX = (objectInfoArray.get(10).x + objectInfoArray.get(11).x) / 2;
        return true;
    }

    private final boolean nextState2(List<PointF> objectInfoArray) {
        return AiSDKExtKt.isBetween((objectInfoArray.get(10).x + objectInfoArray.get(11).x) / ((float) 2), 0.0d, ((double) this.width) * 0.7d) && objectInfoArray.get(3).x > objectInfoArray.get(2).x;
    }

    private final boolean nextState3(List<PointF> objectInfoArray) {
        float f = (objectInfoArray.get(10).x + objectInfoArray.get(11).x) / 2;
        int i = this.width;
        return AiSDKExtKt.isBetween(f, ((double) i) * 0.35d, ((double) i) * 1.0d) && objectInfoArray.get(3).x > objectInfoArray.get(2).x;
    }

    private final boolean nextState4(List<PointF> objectInfoArray) {
        float f = objectInfoArray.get(10).x + objectInfoArray.get(11).x;
        int i = 2;
        float f2 = f / 2;
        if (f2 > 0.0f && f2 - this.jumoX >= this.width * 0.08d) {
            i = 1;
        } else if (f2 <= 0.0f || this.jumoX - f2 < this.width * 0.08d) {
            i = 0;
        }
        if (i == 0 || i == this.mark) {
            return false;
        }
        this.mark = i;
        this.jumoX = f2;
        return true;
    }

    @Override // com.life.humanaction.staisport.sdk.IAlgorithm
    @NotNull
    public MonitorFrameIn checkPoseReady(@NotNull List<PointF> objectInfoArray, int drawViewWidth, int drawViewHeight) {
        Intrinsics.checkNotNullParameter(objectInfoArray, "objectInfoArray");
        this.width = drawViewWidth;
        this.height = drawViewHeight;
        if (objectInfoArray.isEmpty()) {
            return this.isStart;
        }
        if (isInScreen(objectInfoArray)) {
            if (this.isStart.getFrameIn()) {
                this.currentTimestamp = 0L;
            } else {
                this.personHeight1 = objectInfoArray.get(10).y - objectInfoArray.get(0).y;
                this.personHeight2 = objectInfoArray.get(11).y - objectInfoArray.get(0).y;
                this.shoulderRes = objectInfoArray.get(3).x - objectInfoArray.get(2).x;
                if (AiSDKExtKt.isBetween(this.personHeight1 / this.height, 0.3d, 0.9d) && AiSDKExtKt.isBetween(this.personHeight2 / this.height, 0.3d, 0.9d) && AiSDKExtKt.isBetween(this.shoulderRes / this.width, 0.15d, 0.9d) && objectInfoArray.get(3).x > objectInfoArray.get(2).x) {
                    float f = objectInfoArray.get(2).y;
                    float f2 = this.lshoulderY;
                    if (AiSDKExtKt.isBetween(f, f2 * 0.8d, f2 * 1.2d)) {
                        float f3 = objectInfoArray.get(8).y - objectInfoArray.get(2).y;
                        float f4 = this.upperbody;
                        if (AiSDKExtKt.isBetween(f3, f4 * 0.8d, f4 * 1.2d)) {
                            float f5 = objectInfoArray.get(0).y;
                            float f6 = this.noseY;
                            if (AiSDKExtKt.isBetween(f5, f6 * 0.8d, f6 * 1.2d)) {
                                float f7 = objectInfoArray.get(3).y;
                                float f8 = this.rshoulderY;
                                if (AiSDKExtKt.isBetween(f7, f8 * 0.8d, f8 * 1.2d)) {
                                    if (this.currentTimestamp == 0) {
                                        this.currentTimestamp = System.currentTimeMillis();
                                    }
                                }
                            }
                        }
                    }
                    this.lshoulderY = objectInfoArray.get(2).y;
                    this.rshoulderY = objectInfoArray.get(3).y;
                    this.upperbody = objectInfoArray.get(8).y - objectInfoArray.get(2).y;
                    this.noseY = objectInfoArray.get(0).y;
                    this.lankleY = objectInfoArray.get(12).y;
                    this.rankleY = objectInfoArray.get(13).y;
                    this.reskneehip = objectInfoArray.get(10).y - objectInfoArray.get(8).y;
                    this.currentTimestamp = 0L;
                }
            }
            if (this.currentTimestamp > 0 && System.currentTimeMillis() - this.currentTimestamp >= 1000) {
                this.isStart.setFrameIn(true);
            }
        } else {
            this.isStart.setMonitorIn(false);
        }
        return this.isStart;
    }

    @Override // com.life.humanaction.staisport.sdk.IAlgorithm
    public int counterNow(@NotNull List<PointF> objectInfoArray, int millsec) {
        Intrinsics.checkNotNullParameter(objectInfoArray, "objectInfoArray");
        if (this.isStart.getFrameIn() && objectInfoArray.get(12).y > 0.0f && objectInfoArray.get(13).y > 0.0f && objectInfoArray.get(0).y > 0.0f && objectInfoArray.get(2).y > 0.0f && objectInfoArray.get(3).y > 0.0f && objectInfoArray.get(8).y > 0.0f && objectInfoArray.get(9).y > 0.0f && objectInfoArray.get(10).x > 0.0f && objectInfoArray.get(11).x > 0.0f) {
            this.filteredObjectInfo0.add(Float.valueOf(objectInfoArray.get(0).y));
            this.filteredObjectInfo5.add(Float.valueOf(objectInfoArray.get(2).y));
            this.filteredObjectInfo11.add(Float.valueOf(objectInfoArray.get(8).y));
            this.filteredObjectInfo15.add(Float.valueOf(objectInfoArray.get(12).y));
            if (this.filteredObjectInfo0.size() >= 2) {
                this.refD = objectInfoArray.get(3).x - objectInfoArray.get(2).x;
                if (nextState1(objectInfoArray) || this.bool1) {
                    this.bool1 = true;
                    if (nextState4(objectInfoArray)) {
                        this.bool1 = false;
                        this.var_counter = 1;
                        return 1;
                    }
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

    public final float getJumoX() {
        return this.jumoX;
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
        if (objectInfoArray.get(0).y <= 0.0f || objectInfoArray.get(2).y <= 0.0f || objectInfoArray.get(3).y <= 0.0f || objectInfoArray.get(4).y <= 0.0f || objectInfoArray.get(5).y <= 0.0f || objectInfoArray.get(8).y <= 0.0f || objectInfoArray.get(9).y <= 0.0f || objectInfoArray.get(10).y <= 0.0f || objectInfoArray.get(11).y <= 0.0f) {
            int i = this.errornum + 1;
            this.errornum = i;
            if (i >= 60) {
                this.isStart.setMonitorIn(false);
                this.errornum = 0;
            }
        } else {
            this.isStart.setMonitorIn(true);
            this.errornum = 0;
        }
        return this.isStart.getMonitorIn();
    }

    public final void setJumoX(float f) {
        this.jumoX = f;
    }
}
