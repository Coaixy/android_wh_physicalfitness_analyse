package com.zjwh.android_wh_physicalfitness.utils.sport.plugin;

import com.zjwh.android_wh_physicalfitness.entity.database.FivePoint;
import com.zjwh.android_wh_physicalfitness.entity.database.MyLocation;
import com.zjwh.android_wh_physicalfitness.listener.RunLocationCallback;
import com.zjwh.android_wh_physicalfitness.utils.AppDiagLogStore;
import com.zjwh.android_wh_physicalfitness.utils.SportLogUtils;
import com.zjwh.android_wh_physicalfitness.utils.Utils;
import com.zjwh.android_wh_physicalfitness.utils.sport.SportRecordManager;
import com.zjwh.android_wh_physicalfitness.utils.sport.plugin.IRunPlugin;
import com.zjwh.sw.map.entity.SWLatLng;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.xutils.ex.DbException;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\b\u0018\u0000 #2\u00020\u0001:\u0001#B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J&\u0010\u000f\u001a\u00020\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\rH\u0002J&\u0010\u0015\u001a\u00020\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\rH\u0002J\u0010\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nH\u0002J\u0018\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\rH\u0002J \u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0014\u001a\u00020\rH\u0002J\b\u0010\u001d\u001a\u00020\u0019H\u0016J\u0010\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\rH\u0016J \u0010\u001f\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\rH\u0002J \u0010 \u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\rH\u0002J\u0018\u0010\"\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\rH\u0002R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/sport/plugin/FivePointPlugin;", "Lcom/zjwh/android_wh_physicalfitness/utils/sport/plugin/IRunPlugin;", "strategy", "Lcom/zjwh/android_wh_physicalfitness/utils/sport/plugin/PointCheckStrategy;", "modeName", "", "(Lcom/zjwh/android_wh_physicalfitness/utils/sport/plugin/PointCheckStrategy;Ljava/lang/String;)V", "diagLoggedFirstGetPointType", "", "fivePoints", "", "Lcom/zjwh/android_wh_physicalfitness/entity/database/FivePoint;", "runContextRef", "Lcom/zjwh/android_wh_physicalfitness/utils/sport/plugin/RunContext;", "targetPoint", "checkAllPoints", "", "points", "cur", "Lcom/zjwh/sw/map/entity/SWLatLng;", "context", "checkFirstPoint", "getFivePointList", "getPointType", "handleNearFivePoint", "", "fivePoint", "dis", "", "onDestroy", "onInit", "passPoint", "updateFivePoint", "position", "updateFivePointSeq", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFivePointPlugin.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FivePointPlugin.kt\ncom/zjwh/android_wh_physicalfitness/utils/sport/plugin/FivePointPlugin\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,194:1\n1#2:195\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class FivePointPlugin implements IRunPlugin {
    public static final int POINT_NEAR_DISTANCE = 50;
    public static final int POINT_PASS_DISTANCE = 25;
    private boolean diagLoggedFirstGetPointType;

    @Nullable
    private List<FivePoint> fivePoints;

    @NotNull
    private final String modeName;

    @Nullable
    private RunContext runContextRef;

    @NotNull
    private final PointCheckStrategy strategy;

    @Nullable
    private FivePoint targetPoint;

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PointCheckStrategy.values().length];
            try {
                iArr[PointCheckStrategy.RANDOM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PointCheckStrategy.SEQUENTIAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public FivePointPlugin(@NotNull PointCheckStrategy strategy, @NotNull String modeName) {
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        Intrinsics.checkNotNullParameter(modeName, "modeName");
        this.strategy = strategy;
        this.modeName = modeName;
    }

    private final int checkAllPoints(List<FivePoint> points, SWLatLng cur, RunContext context) {
        int size = points.size();
        for (int i = 0; i < size; i++) {
            FivePoint fivePoint = points.get(i);
            int passPoint = passPoint(fivePoint, cur, context);
            if (passPoint != 0) {
                updateFivePoint(fivePoint, i, context);
                return passPoint;
            }
        }
        return 0;
    }

    private final int checkFirstPoint(List<FivePoint> points, SWLatLng cur, RunContext context) {
        FivePoint fivePoint = points.get(0);
        if (fivePoint.getPosition() == 999) {
            return 0;
        }
        int passPoint = passPoint(fivePoint, cur, context);
        if (passPoint != 0) {
            updateFivePointSeq(fivePoint, context);
        }
        return passPoint;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.util.List<com.zjwh.android_wh_physicalfitness.entity.database.FivePoint> getFivePointList() {
        /*
            r5 = this;
            java.util.List<com.zjwh.android_wh_physicalfitness.entity.database.FivePoint> r0 = r5.fivePoints
            if (r0 == 0) goto L22
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto L22
            java.util.List<com.zjwh.android_wh_physicalfitness.entity.database.FivePoint> r0 = r5.fivePoints
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            r1 = 0
            java.lang.Object r0 = r0.get(r1)
            com.zjwh.android_wh_physicalfitness.entity.database.FivePoint r0 = (com.zjwh.android_wh_physicalfitness.entity.database.FivePoint) r0
            long r0 = r0.getFlag()
            goto L24
        L22:
            r0 = 0
        L24:
            java.util.List<com.zjwh.android_wh_physicalfitness.entity.database.FivePoint> r2 = r5.fivePoints
            if (r2 == 0) goto L34
            com.zjwh.android_wh_physicalfitness.utils.sport.SportRecordManager r2 = com.zjwh.android_wh_physicalfitness.utils.sport.SportRecordManager.getInstance()
            long r2 = r2.getTimestamp()
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 == 0) goto L7f
        L34:
            com.zjwh.android_wh_physicalfitness.utils.sport.SportRecordManager r0 = com.zjwh.android_wh_physicalfitness.utils.sport.SportRecordManager.getInstance()
            java.util.List r0 = r0.getFivePoint()
            r5.fivePoints = r0
            if (r0 == 0) goto L7f
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r0 = r0.size()
            r1 = 5
            if (r0 == r1) goto L75
            com.zjwh.android_wh_physicalfitness.utils.sport.plugin.RunContext r0 = r5.runContextRef
            if (r0 == 0) goto L6a
            com.zjwh.android_wh_physicalfitness.utils.AppDiagLogStore r1 = com.zjwh.android_wh_physicalfitness.utils.AppDiagLogStore.INSTANCE
            android.content.Context r0 = r0.getAppContext()
            java.util.List<com.zjwh.android_wh_physicalfitness.entity.database.FivePoint> r2 = r5.fivePoints
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "五个点错误"
            r3.append(r4)
            r3.append(r2)
            java.lang.String r2 = r3.toString()
            r1.appendTextLine(r0, r2)
        L6a:
            java.util.List<com.zjwh.android_wh_physicalfitness.entity.database.FivePoint> r0 = r5.fivePoints
            if (r0 == 0) goto L71
            r0.clear()
        L71:
            r0 = 0
            r5.fivePoints = r0
            goto L7f
        L75:
            java.util.List<com.zjwh.android_wh_physicalfitness.entity.database.FivePoint> r0 = r5.fivePoints
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            com.zjwh.android_wh_physicalfitness.utils.sport.plugin.FivePointPlugin$getFivePointList$1 r1 = new kotlin.jvm.functions.Function1<com.zjwh.android_wh_physicalfitness.entity.database.FivePoint, java.lang.Boolean>() { // from class: com.zjwh.android_wh_physicalfitness.utils.sport.plugin.FivePointPlugin$getFivePointList$1
                static {
                    /*
                        com.zjwh.android_wh_physicalfitness.utils.sport.plugin.FivePointPlugin$getFivePointList$1 r0 = new com.zjwh.android_wh_physicalfitness.utils.sport.plugin.FivePointPlugin$getFivePointList$1
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:com.zjwh.android_wh_physicalfitness.utils.sport.plugin.FivePointPlugin$getFivePointList$1) com.zjwh.android_wh_physicalfitness.utils.sport.plugin.FivePointPlugin$getFivePointList$1.INSTANCE com.zjwh.android_wh_physicalfitness.utils.sport.plugin.FivePointPlugin$getFivePointList$1
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.utils.sport.plugin.FivePointPlugin$getFivePointList$1.<clinit>():void");
                }

                {
                    /*
                        r1 = this;
                        r0 = 1
                        r1.<init>(r0)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.utils.sport.plugin.FivePointPlugin$getFivePointList$1.<init>():void");
                }

                @Override // kotlin.jvm.functions.Function1
                @org.jetbrains.annotations.NotNull
                public final java.lang.Boolean invoke(@org.jetbrains.annotations.NotNull com.zjwh.android_wh_physicalfitness.entity.database.FivePoint r2) {
                    /*
                        r1 = this;
                        java.lang.String r0 = "it"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
                        boolean r2 = r2.getIsPass()
                        java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
                        return r2
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.utils.sport.plugin.FivePointPlugin$getFivePointList$1.invoke(com.zjwh.android_wh_physicalfitness.entity.database.FivePoint):java.lang.Boolean");
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ java.lang.Boolean invoke(com.zjwh.android_wh_physicalfitness.entity.database.FivePoint r1) {
                    /*
                        r0 = this;
                        com.zjwh.android_wh_physicalfitness.entity.database.FivePoint r1 = (com.zjwh.android_wh_physicalfitness.entity.database.FivePoint) r1
                        java.lang.Boolean r1 = r0.invoke(r1)
                        return r1
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.utils.sport.plugin.FivePointPlugin$getFivePointList$1.invoke(java.lang.Object):java.lang.Object");
                }
            }
            kotlin.collections.CollectionsKt.removeAll(r0, r1)
        L7f:
            java.util.List<com.zjwh.android_wh_physicalfitness.entity.database.FivePoint> r0 = r5.fivePoints
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.utils.sport.plugin.FivePointPlugin.getFivePointList():java.util.List");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getPointType(SWLatLng cur, RunContext context) {
        int checkAllPoints;
        List<FivePoint> fivePointList = getFivePointList();
        if (!this.diagLoggedFirstGetPointType) {
            this.diagLoggedFirstGetPointType = true;
            int size = fivePointList != null ? fivePointList.size() : -1;
            String str = "[LocDiag] FivePointPlugin.getPointType firstCall strategy=" + this.strategy + " modeName=" + this.modeName + " listSize=" + size + " recordFlag=" + SportRecordManager.getInstance().getTimestamp() + " cur=" + cur;
            SportLogUtils.getInstanceLog().writeLogToSDCard(str);
            AppDiagLogStore.INSTANCE.appendTextLine(context.getAppContext(), str);
        }
        if (fivePointList == null || fivePointList.isEmpty()) {
            AppDiagLogStore.INSTANCE.appendTextLine(context.getAppContext(), this.modeName + " 五个点数据为空" + cur);
            return 0;
        }
        try {
            int i = WhenMappings.$EnumSwitchMapping$0[this.strategy.ordinal()];
            if (i == 1) {
                checkAllPoints = checkAllPoints(fivePointList, cur, context);
            } else {
                if (i != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                checkAllPoints = checkFirstPoint(fivePointList, cur, context);
            }
            return checkAllPoints;
        } catch (DbException e) {
            e.printStackTrace();
            AppDiagLogStore.INSTANCE.appendTextLine(context.getAppContext(), this.modeName + "服务更新五个点出现异常" + e.getLocalizedMessage());
            Utils.reportError(this.modeName + "服务更新五个点出现异常");
            return 0;
        }
    }

    private final void handleNearFivePoint(FivePoint fivePoint, double dis, RunContext context) {
        RunLocationCallback callback = context.getCallback();
        if (!(callback instanceof RunLocationCallback)) {
            callback = null;
        }
        if (callback == null) {
            return;
        }
        if (dis <= 25.0d) {
            this.targetPoint = null;
            callback.zoomTo(17.0f);
            return;
        }
        if (dis <= 50.0d) {
            this.targetPoint = fivePoint;
            callback.zoomTo(19.0f);
            return;
        }
        FivePoint fivePoint2 = this.targetPoint;
        if (fivePoint2 != null) {
            Intrinsics.checkNotNull(fivePoint2);
            if (fivePoint2.getId() != fivePoint.getId() || dis <= 50.0d) {
                return;
            }
            this.targetPoint = null;
            callback.zoomTo(17.0f);
        }
    }

    private final int passPoint(FivePoint fivePoint, SWLatLng cur, RunContext context) {
        SWLatLng sWLatLng = new SWLatLng(fivePoint.getGlat(), fivePoint.getGlon(), fivePoint.getLat(), fivePoint.getLon());
        Function2<SWLatLng, SWLatLng, Double> distanceCalculator = context.getDistanceCalculator();
        int i = 0;
        if (distanceCalculator != null) {
            double doubleValue = distanceCalculator.invoke(cur, sWLatLng).doubleValue();
            AppDiagLogStore.INSTANCE.appendTextLine(context.getAppContext(), this.modeName + " 点位数据距离" + doubleValue + "经过的五个点" + fivePoint + "获取到的点位" + cur);
            if (doubleValue <= 25.0d) {
                int i2 = WhenMappings.$EnumSwitchMapping$0[this.strategy.ordinal()];
                i = 2;
                if (i2 != 1) {
                    if (i2 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                } else if (fivePoint.getIsFixed() != 1) {
                    i = 1;
                }
            }
            handleNearFivePoint(fivePoint, doubleValue, context);
        }
        return i;
    }

    private final void updateFivePoint(FivePoint fivePoint, int position, RunContext context) throws DbException {
        fivePoint.setIsPass(true);
        Utils.getDb().saveOrUpdate(fivePoint);
        RunLocationCallback callback = context.getCallback();
        if (!(callback instanceof RunLocationCallback)) {
            callback = null;
        }
        if (callback != null) {
            callback.passFivePoint(fivePoint.getId());
        }
        List<FivePoint> list = this.fivePoints;
        if (list == null || list.size() <= position) {
            return;
        }
        list.remove(position);
    }

    private final void updateFivePointSeq(FivePoint fivePoint, RunContext context) throws DbException {
        fivePoint.setIsPass(true);
        Utils.getDb().saveOrUpdate(fivePoint);
        RunLocationCallback callback = context.getCallback();
        if (!(callback instanceof RunLocationCallback)) {
            callback = null;
        }
        if (callback != null) {
            callback.passFivePoint(fivePoint.getPosition());
        }
        List<FivePoint> list = this.fivePoints;
        if (list == null || !(!list.isEmpty())) {
            return;
        }
        list.remove(0);
    }

    @Override // com.zjwh.android_wh_physicalfitness.utils.sport.plugin.IRunPlugin
    @NotNull
    public String getPluginId() {
        return IRunPlugin.DefaultImpls.getPluginId(this);
    }

    @Override // com.zjwh.android_wh_physicalfitness.utils.sport.plugin.IRunPlugin
    public void onDestroy() {
        RunContext runContext = this.runContextRef;
        if (runContext != null) {
            runContext.setPointTypeProvider(null);
        }
        this.runContextRef = null;
    }

    @Override // com.zjwh.android_wh_physicalfitness.utils.sport.plugin.IRunPlugin
    public void onFinish(@NotNull RunContext runContext) {
        IRunPlugin.DefaultImpls.onFinish(this, runContext);
    }

    @Override // com.zjwh.android_wh_physicalfitness.utils.sport.plugin.IRunPlugin
    public void onInit(@NotNull final RunContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.runContextRef = context;
        context.setPointTypeProvider(new Function1<SWLatLng, Integer>() { // from class: com.zjwh.android_wh_physicalfitness.utils.sport.plugin.FivePointPlugin$onInit$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final Integer invoke(@NotNull SWLatLng curLatLng) {
                int pointType;
                Intrinsics.checkNotNullParameter(curLatLng, "curLatLng");
                pointType = FivePointPlugin.this.getPointType(curLatLng, context);
                return Integer.valueOf(pointType);
            }
        });
        String str = "[LocDiag] FivePointPlugin onInit strategy=" + this.strategy + " modeName=" + this.modeName + " recordFlag=" + SportRecordManager.getInstance().getTimestamp();
        SportLogUtils.getInstanceLog().writeLogToSDCard(str);
        AppDiagLogStore.INSTANCE.appendTextLine(context.getAppContext(), str);
    }

    @Override // com.zjwh.android_wh_physicalfitness.utils.sport.plugin.IRunPlugin
    public void onLocationUpdate(@NotNull MyLocation myLocation, boolean z, @NotNull RunContext runContext) {
        IRunPlugin.DefaultImpls.onLocationUpdate(this, myLocation, z, runContext);
    }

    @Override // com.zjwh.android_wh_physicalfitness.utils.sport.plugin.IRunPlugin
    public void onPauseChanged(boolean z, @NotNull RunContext runContext) {
        IRunPlugin.DefaultImpls.onPauseChanged(this, z, runContext);
    }

    @Override // com.zjwh.android_wh_physicalfitness.utils.sport.plugin.IRunPlugin
    public void onRecovery(@NotNull RunContext runContext) {
        IRunPlugin.DefaultImpls.onRecovery(this, runContext);
    }

    @Override // com.zjwh.android_wh_physicalfitness.utils.sport.plugin.IRunPlugin
    public void onTimeTick(long j, @NotNull RunContext runContext) {
        IRunPlugin.DefaultImpls.onTimeTick(this, j, runContext);
    }

    @Override // com.zjwh.android_wh_physicalfitness.utils.sport.plugin.IRunPlugin
    public void onValid(@NotNull RunContext runContext) {
        IRunPlugin.DefaultImpls.onValid(this, runContext);
    }

    @Override // com.zjwh.android_wh_physicalfitness.utils.sport.plugin.IRunPlugin
    public void onValidPoint(@NotNull MyLocation myLocation, double d, double d2, @NotNull RunContext runContext) {
        IRunPlugin.DefaultImpls.onValidPoint(this, myLocation, d, d2, runContext);
    }

    public /* synthetic */ FivePointPlugin(PointCheckStrategy pointCheckStrategy, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(pointCheckStrategy, (i & 2) != 0 ? "跑步" : str);
    }
}
