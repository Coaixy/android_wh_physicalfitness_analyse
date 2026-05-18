package com.life.humanaction.staisport.algorithms.intermediate;

import android.graphics.PointF;
import com.hihonor.adsdk.base.g.j.e.a;
import com.life.humanaction.staisport.entity.MonitorFrameIn;
import com.life.humanaction.staisport.sdk.IAlgorithm;
import com.life.humanaction.staisport.utils.AiSDKExtKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J&\u0010\u001d\u001a\u00020\u00132\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010!\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\u0004H\u0016J\u001e\u0010#\u001a\u00020\u00042\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010$\u001a\u00020\u0004H\u0016J\b\u0010%\u001a\u00020\u0004H\u0016J\b\u0010&\u001a\u00020'H\u0016J\u0016\u0010(\u001a\u00020)2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001fH\u0016J\u0016\u0010*\u001a\u00020)2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001fH\u0002J\b\u0010+\u001a\u00020)H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\n0\tj\b\u0012\u0004\u0012\u00020\n`\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\n0\tj\b\u0012\u0004\u0012\u00020\n`\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\n0\tj\b\u0012\u0004\u0012\u00020\n`\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\n0\tj\b\u0012\u0004\u0012\u00020\n`\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"Lcom/life/humanaction/staisport/algorithms/intermediate/OneLegJumpIV;", "Lcom/life/humanaction/staisport/sdk/IAlgorithm;", "()V", a.Q0, "", "counters", "errornum", "exidx", "filteredObjectInfo0", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "filteredObjectInfo12", "filteredObjectInfo2", "filteredObjectInfo8", "height", "idx", "isReady", "isStart", "Lcom/life/humanaction/staisport/entity/MonitorFrameIn;", "lankleY", "lshoulderY", "noseY", "rankleY", "refD", "reskneehip", "rshoulderY", "var_counter", "width", "checkPoseReady", "objectInfoArray", "", "Landroid/graphics/PointF;", "drawViewWidth", "drawViewHeight", "counterNow", "millsec", "getCounter", "getMis", "", "isInScreen", "", "nextState1", "nextState2", "STAIsport_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class OneLegJumpIV implements IAlgorithm {
    private int count;
    private int counters;
    private int errornum;
    private int exidx;
    private int height;
    private int idx;
    private int isReady;
    private float lankleY;
    private float lshoulderY;
    private float noseY;
    private float rankleY;
    private float refD;
    private float reskneehip;
    private float rshoulderY;
    private int var_counter;
    private int width;

    @NotNull
    private MonitorFrameIn isStart = new MonitorFrameIn(false, false, 3, null);

    @NotNull
    private final ArrayList<Float> filteredObjectInfo0 = new ArrayList<>();

    @NotNull
    private final ArrayList<Float> filteredObjectInfo2 = new ArrayList<>();

    @NotNull
    private final ArrayList<Float> filteredObjectInfo8 = new ArrayList<>();

    @NotNull
    private final ArrayList<Float> filteredObjectInfo12 = new ArrayList<>();

    private final boolean nextState1(List<PointF> objectInfoArray) {
        if (objectInfoArray.get(0).y > 0.0f && objectInfoArray.get(2).y > 0.0f && objectInfoArray.get(3).y > 0.0f) {
            if (objectInfoArray.get(12).y - objectInfoArray.get(13).y > this.reskneehip * 0.6d && objectInfoArray.get(11).y - objectInfoArray.get(9).y < this.reskneehip * 0.8d && Math.abs(objectInfoArray.get(11).x - objectInfoArray.get(9).x) < this.reskneehip * 0.7d) {
                this.idx = 0;
                this.count++;
                return true;
            }
            if (objectInfoArray.get(13).y - objectInfoArray.get(12).y > this.reskneehip * 0.6d && objectInfoArray.get(10).y - objectInfoArray.get(8).y < this.reskneehip * 0.8d && Math.abs(objectInfoArray.get(10).x - objectInfoArray.get(8).x) < this.reskneehip * 0.7d) {
                this.idx = 1;
                this.count++;
                return true;
            }
        }
        return false;
    }

    private final boolean nextState2() {
        int size = this.filteredObjectInfo0.size();
        int i = size - 1;
        int i2 = size - 2;
        if (this.filteredObjectInfo0.get(i).doubleValue() + (this.refD * 0.02d) >= this.filteredObjectInfo0.get(i2).floatValue() || this.filteredObjectInfo2.get(i).doubleValue() + (this.refD * 0.02d) >= this.filteredObjectInfo2.get(i2).floatValue()) {
            return false;
        }
        return this.filteredObjectInfo8.get(i).doubleValue() + (((double) this.refD) * 0.02d) < ((double) this.filteredObjectInfo8.get(i2).floatValue()) || this.filteredObjectInfo12.get(i).doubleValue() + (((double) this.refD) * 0.02d) < ((double) this.filteredObjectInfo12.get(i2).floatValue());
    }

    @Override // com.life.humanaction.staisport.sdk.IAlgorithm
    @NotNull
    public MonitorFrameIn checkPoseReady(@NotNull List<PointF> objectInfoArray, int drawViewWidth, int drawViewHeight) {
        Intrinsics.checkNotNullParameter(objectInfoArray, "objectInfoArray");
        if (objectInfoArray.isEmpty()) {
            return this.isStart;
        }
        if (objectInfoArray.get(1).y <= 0.0f || objectInfoArray.get(2).y <= 0.0f || objectInfoArray.get(3).y <= 0.0f || objectInfoArray.get(4).y <= 0.0f || objectInfoArray.get(5).y <= 0.0f || objectInfoArray.get(10).y <= 0.0f || objectInfoArray.get(11).y <= 0.0f) {
            this.isStart.setFrameIn(false);
        } else {
            this.isStart.setMonitorIn(true);
            if (!this.isStart.getFrameIn()) {
                if (objectInfoArray.get(0).y >= objectInfoArray.get(2).y || objectInfoArray.get(2).y >= objectInfoArray.get(4).y || objectInfoArray.get(4).y >= objectInfoArray.get(6).y || objectInfoArray.get(3).y >= objectInfoArray.get(5).y || objectInfoArray.get(5).y >= objectInfoArray.get(7).y) {
                    this.isReady = 0;
                } else {
                    float f = objectInfoArray.get(2).y;
                    float f2 = this.lshoulderY;
                    if (AiSDKExtKt.isBetween(f, f2 * 0.8d, f2 * 1.2d)) {
                        float f3 = objectInfoArray.get(3).y;
                        float f4 = this.rshoulderY;
                        if (AiSDKExtKt.isBetween(f3, f4 * 0.8d, f4 * 1.2d)) {
                            float f5 = objectInfoArray.get(0).y;
                            float f6 = this.noseY;
                            if (AiSDKExtKt.isBetween(f5, f6 * 0.8d, f6 * 1.2d)) {
                                float f7 = objectInfoArray.get(12).y;
                                float f8 = this.lankleY;
                                if (AiSDKExtKt.isBetween(f7, f8 * 0.8d, f8 * 1.2d)) {
                                    float f9 = objectInfoArray.get(13).y;
                                    float f10 = this.rankleY;
                                    if (AiSDKExtKt.isBetween(f9, f10 * 0.8d, f10 * 1.2d)) {
                                        this.isReady++;
                                    }
                                }
                            }
                        }
                    }
                    this.isReady = 0;
                    this.lshoulderY = objectInfoArray.get(2).y;
                    this.rshoulderY = objectInfoArray.get(3).y;
                    this.noseY = objectInfoArray.get(0).y;
                    this.lankleY = objectInfoArray.get(12).y;
                    this.rankleY = objectInfoArray.get(13).y;
                    this.reskneehip = objectInfoArray.get(10).y - objectInfoArray.get(8).y;
                }
                if (this.isReady >= 10) {
                    this.width = drawViewWidth;
                    this.height = drawViewHeight;
                    this.isStart.setFrameIn(true);
                }
            }
        }
        return this.isStart;
    }

    @Override // com.life.humanaction.staisport.sdk.IAlgorithm
    public int counterNow(@NotNull List<PointF> objectInfoArray, int millsec) {
        int i;
        Intrinsics.checkNotNullParameter(objectInfoArray, "objectInfoArray");
        if (this.isStart.getFrameIn() && objectInfoArray.get(12).y > 0.0f && objectInfoArray.get(13).y > 0.0f && objectInfoArray.get(0).y > 0.0f && objectInfoArray.get(2).y > 0.0f && objectInfoArray.get(3).y > 0.0f) {
            this.filteredObjectInfo0.add(Float.valueOf(objectInfoArray.get(0).y));
            this.filteredObjectInfo2.add(Float.valueOf(objectInfoArray.get(2).y));
            this.filteredObjectInfo8.add(Float.valueOf(objectInfoArray.get(8).y));
            this.filteredObjectInfo12.add(Float.valueOf(objectInfoArray.get(12).y));
            if (this.filteredObjectInfo0.size() >= 2) {
                this.refD = objectInfoArray.get(3).x - objectInfoArray.get(2).x;
                if (nextState2() && nextState1(objectInfoArray)) {
                    int i2 = this.count;
                    if (i2 == 0) {
                        this.counters++;
                        this.var_counter = 1;
                        this.exidx = this.idx;
                        return 1;
                    }
                    if (i2 >= 1 && (i = this.idx) != this.exidx) {
                        this.counters++;
                        this.var_counter = 1;
                        this.exidx = i;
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

    @Override // com.life.humanaction.staisport.sdk.IAlgorithm
    @NotNull
    /* renamed from: getMis */
    public int[] getMisAction() {
        return new int[5];
    }

    @Override // com.life.humanaction.staisport.sdk.IAlgorithm
    public boolean isInScreen(@NotNull List<PointF> objectInfoArray) {
        Intrinsics.checkNotNullParameter(objectInfoArray, "objectInfoArray");
        if (objectInfoArray.get(2).y <= 0.0f || objectInfoArray.get(3).y <= 0.0f || objectInfoArray.get(4).y <= 0.0f || objectInfoArray.get(5).y <= 0.0f || objectInfoArray.get(12).y <= 0.0f || objectInfoArray.get(13).y <= 0.0f) {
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
}
