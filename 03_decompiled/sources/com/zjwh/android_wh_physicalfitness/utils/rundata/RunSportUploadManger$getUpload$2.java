package com.zjwh.android_wh_physicalfitness.utils.rundata;

import com.zjwh.android_wh_physicalfitness.entity.database.SportRecord;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowCollector;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001*<\u00128\u00126\u0012,\u0012*\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00030\u0004j\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0003`\u0007\u0012\u0004\u0012\u00020\b0\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lkotlin/Pair;", "Ljava/util/ArrayList;", "Lcom/zjwh/android_wh_physicalfitness/entity/database/SportRecord;", "", "Lkotlin/collections/ArrayList;", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.utils.rundata.RunSportUploadManger$getUpload$2", f = "RunSportUploadManger.kt", i = {}, l = {220}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class RunSportUploadManger$getUpload$2 extends SuspendLambda implements Function2<FlowCollector<? super Pair<? extends ArrayList<Pair<? extends SportRecord, ? extends Boolean>>, ? extends Integer>>, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;

    public RunSportUploadManger$getUpload$2(Continuation<? super RunSportUploadManger$getUpload$2> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        RunSportUploadManger$getUpload$2 runSportUploadManger$getUpload$2 = new RunSportUploadManger$getUpload$2(continuation);
        runSportUploadManger$getUpload$2.L$0 = obj;
        return runSportUploadManger$getUpload$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super Pair<? extends ArrayList<Pair<? extends SportRecord, ? extends Boolean>>, ? extends Integer>> flowCollector, Continuation<? super Unit> continuation) {
        return invoke2((FlowCollector<? super Pair<? extends ArrayList<Pair<SportRecord, Boolean>>, Integer>>) flowCollector, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            arrayList = RunSportUploadManger.sportRecordList;
            AppExtendKt.log("自动上传" + arrayList);
            arrayList2 = RunSportUploadManger.sportRecordList;
            arrayList3 = RunSportUploadManger.sportRecordList;
            Pair pair = new Pair(arrayList2, Boxing.boxInt(arrayList3.size()));
            this.label = 1;
            if (flowCollector.emit(pair, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    @Nullable
    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(@NotNull FlowCollector<? super Pair<? extends ArrayList<Pair<SportRecord, Boolean>>, Integer>> flowCollector, @Nullable Continuation<? super Unit> continuation) {
        return ((RunSportUploadManger$getUpload$2) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
