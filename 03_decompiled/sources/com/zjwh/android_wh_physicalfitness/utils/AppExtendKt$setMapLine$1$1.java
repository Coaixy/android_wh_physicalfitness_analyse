package com.zjwh.android_wh_physicalfitness.utils;

import com.zjwh.map.gaode.IRunHistoryControlKt;
import com.zjwh.sw.map.entity.LineBean;
import com.zjwh.sw.map.entity.SWFixedPoint;
import com.zjwh.sw.map.entity.SWLatLng;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.FlowCollector;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.utils.AppExtendKt$setMapLine$1$1", f = "AppExtend.kt", i = {0, 0, 0, 1, 1, 1}, l = {411, 412}, m = "invokeSuspend", n = {"$this$flow", "index$iv", "index", "$this$flow", "index$iv", "index"}, s = {"L$0", "I$0", "I$1", "L$0", "I$0", "I$1"})
@SourceDebugExtension({"SMAP\nAppExtend.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppExtend.kt\ncom/zjwh/android_wh_physicalfitness/utils/AppExtendKt$setMapLine$1$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,694:1\n1864#2,3:695\n*S KotlinDebug\n*F\n+ 1 AppExtend.kt\ncom/zjwh/android_wh_physicalfitness/utils/AppExtendKt$setMapLine$1$1\n*L\n409#1:695,3\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class AppExtendKt$setMapLine$1$1 extends SuspendLambda implements Function2<FlowCollector<? super Integer>, Continuation<? super Unit>, Object> {
    final /* synthetic */ SWLatLng $end;
    final /* synthetic */ List<SWFixedPoint> $mFivePoint;
    final /* synthetic */ IRunHistoryControlKt $mapControl;
    final /* synthetic */ Function0<Unit> $playComplete;
    final /* synthetic */ int $policy;
    final /* synthetic */ int $sportType;
    final /* synthetic */ SWLatLng $start;
    final /* synthetic */ List<LineBean> $this_apply;
    int I$0;
    int I$1;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppExtendKt$setMapLine$1$1(IRunHistoryControlKt iRunHistoryControlKt, List<SWFixedPoint> list, int i, int i2, SWLatLng sWLatLng, SWLatLng sWLatLng2, List<LineBean> list2, Function0<Unit> function0, Continuation<? super AppExtendKt$setMapLine$1$1> continuation) {
        super(2, continuation);
        this.$mapControl = iRunHistoryControlKt;
        this.$mFivePoint = list;
        this.$sportType = i;
        this.$policy = i2;
        this.$start = sWLatLng;
        this.$end = sWLatLng2;
        this.$this_apply = list2;
        this.$playComplete = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        AppExtendKt$setMapLine$1$1 appExtendKt$setMapLine$1$1 = new AppExtendKt$setMapLine$1$1(this.$mapControl, this.$mFivePoint, this.$sportType, this.$policy, this.$start, this.$end, this.$this_apply, this.$playComplete, continuation);
        appExtendKt$setMapLine$1$1.L$0 = obj;
        return appExtendKt$setMapLine$1$1;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00c2 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x00cb  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x008b -> B:7:0x00c9). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00c0 -> B:6:0x00c3). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r12) {
        /*
            Method dump skipped, instructions count: 219
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.utils.AppExtendKt$setMapLine$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull FlowCollector<? super Integer> flowCollector, @Nullable Continuation<? super Unit> continuation) {
        return ((AppExtendKt$setMapLine$1$1) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
