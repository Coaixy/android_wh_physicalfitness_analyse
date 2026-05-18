package com.zjwh.android_wh_physicalfitness.utils.rundata;

import com.zjwh.android_wh_physicalfitness.entity.database.SportRecord;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.utils.rundata.RunSportUploadManger$getAllSports$1$onSuccess$1", f = "RunSportUploadManger.kt", i = {}, l = {99, 111}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nRunSportUploadManger.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RunSportUploadManger.kt\ncom/zjwh/android_wh_physicalfitness/utils/rundata/RunSportUploadManger$getAllSports$1$onSuccess$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,812:1\n766#2:813\n857#2,2:814\n1549#2:816\n1620#2,3:817\n*S KotlinDebug\n*F\n+ 1 RunSportUploadManger.kt\ncom/zjwh/android_wh_physicalfitness/utils/rundata/RunSportUploadManger$getAllSports$1$onSuccess$1\n*L\n105#1:813\n105#1:814,2\n105#1:816\n105#1:817,3\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class RunSportUploadManger$getAllSports$1$onSuccess$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<List<? extends SportRecord>, Unit> $onNeedFaceCheck;
    final /* synthetic */ Function1<Integer, Unit> $onShowDialog;
    final /* synthetic */ Long $result;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public RunSportUploadManger$getAllSports$1$onSuccess$1(Long l, Function1<? super List<? extends SportRecord>, Unit> function1, Function1<? super Integer, Unit> function12, Continuation<? super RunSportUploadManger$getAllSports$1$onSuccess$1> continuation) {
        super(2, continuation);
        this.$result = l;
        this.$onNeedFaceCheck = function1;
        this.$onShowDialog = function12;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new RunSportUploadManger$getAllSports$1$onSuccess$1(this.$result, this.$onNeedFaceCheck, this.$onShowDialog, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object locSportRecord;
        ArrayList arrayList;
        ArrayList arrayList2;
        Object upload;
        Function1<List<? extends SportRecord>, Unit> function1;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            RunSportUploadManger runSportUploadManger = RunSportUploadManger.INSTANCE;
            runSportUploadManger.updateDataRecord();
            long longValue = this.$result.longValue();
            this.label = 1;
            locSportRecord = runSportUploadManger.getLocSportRecord(longValue, this);
            if (locSportRecord == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
        }
        long minutes = TimeUnit.MILLISECONDS.toMinutes(Math.abs(System.currentTimeMillis() - this.$result.longValue()));
        arrayList = RunSportUploadManger.sportRecordList;
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (((Boolean) ((Pair) obj2).getSecond()).booleanValue()) {
                arrayList3.add(obj2);
            }
        }
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
        Iterator it = arrayList3.iterator();
        while (it.hasNext()) {
            arrayList4.add((SportRecord) ((Pair) it.next()).getFirst());
        }
        if ((!arrayList4.isEmpty()) && (function1 = this.$onNeedFaceCheck) != null) {
            function1.invoke(arrayList4);
        } else if (minutes <= 5) {
            RunSportUploadManger runSportUploadManger2 = RunSportUploadManger.INSTANCE;
            this.label = 2;
            upload = runSportUploadManger2.getUpload(this);
            if (upload == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            Function1<Integer, Unit> function12 = this.$onShowDialog;
            arrayList2 = RunSportUploadManger.sportRecordList;
            function12.invoke(Boxing.boxInt(arrayList2.size()));
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((RunSportUploadManger$getAllSports$1$onSuccess$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
