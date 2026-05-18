package com.zjwh.android_wh_physicalfitness.mvi.run.mode;

import android.content.Context;
import com.huawei.hms.ads.jsb.constant.Constant;
import com.zjwh.android_wh_physicalfitness.entity.room.RunFaceCheckDao;
import com.zjwh.android_wh_physicalfitness.entity.rundata.RunFaceCheckEntity;
import com.zjwh.android_wh_physicalfitness.entity.sport.RunHistoryDetailBean;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.net.CommonApiManager;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.utils.Utils;
import com.zjwh.android_wh_physicalfitness.utils.rundata.RunFaceCheckDatabase;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryDetailPImpl$getFaceRecord$1", f = "RunHistoryDetailPImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nRunHistoryDetailPImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RunHistoryDetailPImpl.kt\ncom/zjwh/android_wh_physicalfitness/mvi/run/mode/RunHistoryDetailPImpl$getFaceRecord$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1607:1\n1549#2:1608\n1620#2,3:1609\n*S KotlinDebug\n*F\n+ 1 RunHistoryDetailPImpl.kt\ncom/zjwh/android_wh_physicalfitness/mvi/run/mode/RunHistoryDetailPImpl$getFaceRecord$1\n*L\n673#1:1608\n673#1:1609,3\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class RunHistoryDetailPImpl$getFaceRecord$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ RunHistoryDetailPImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RunHistoryDetailPImpl$getFaceRecord$1(RunHistoryDetailPImpl runHistoryDetailPImpl, Continuation<? super RunHistoryDetailPImpl$getFaceRecord$1> continuation) {
        super(2, continuation);
        this.this$0 = runHistoryDetailPImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        RunHistoryDetailPImpl$getFaceRecord$1 runHistoryDetailPImpl$getFaceRecord$1 = new RunHistoryDetailPImpl$getFaceRecord$1(this.this$0, continuation);
        runHistoryDetailPImpl$getFaceRecord$1.L$0 = obj;
        return runHistoryDetailPImpl$getFaceRecord$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        long j;
        ArrayList arrayList;
        RunHistoryDetailBean runHistoryDetailBean;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        RunFaceCheckDatabase.Companion companion = RunFaceCheckDatabase.INSTANCE;
        Context context = this.this$0.getMContext().get();
        Intrinsics.checkNotNull(context);
        RunFaceCheckDao runFaceCheckDao = companion.getDatabase(context).runFaceCheckDao();
        j = this.this$0.mFlag;
        List queryRecord$default = RunFaceCheckDao.DefaultImpls.queryRecord$default(runFaceCheckDao, 0, j, 1, null);
        if (queryRecord$default != null) {
            List<RunFaceCheckEntity> list = queryRecord$default;
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (RunFaceCheckEntity runFaceCheckEntity : list) {
                arrayList.add(MapsKt.hashMapOf(TuplesKt.to("type", Boxing.boxInt(runFaceCheckEntity.getType())), TuplesKt.to("distance", Boxing.boxFloat(runFaceCheckEntity.getDistance())), TuplesKt.to("verifyType", Boxing.boxInt(runFaceCheckEntity.getVerifyType())), TuplesKt.to("checkStatus", Boxing.boxBoolean(runFaceCheckEntity.getCheckStatus())), TuplesKt.to("failureReason", Boxing.boxInt(runFaceCheckEntity.getFailureReason()))));
            }
        } else {
            arrayList = null;
        }
        if (arrayList != null && !arrayList.isEmpty()) {
            Pair pair = TuplesKt.to("unid", Boxing.boxInt(Utils.getRunUnId()));
            runHistoryDetailBean = this.this$0.mRunHistoryDetailBean;
            Intrinsics.checkNotNull(runHistoryDetailBean);
            FlowKt.launchIn(CommonApiManager.INSTANCE.getRunPv(AppExtendKt.covertRequestBody((Map<?, ?>) MapsKt.hashMapOf(pair, TuplesKt.to(Constant.MAP_KEY_UUID, runHistoryDetailBean.getUuid()), TuplesKt.to("runRecordDetails", arrayList))), new HttpCallback<String>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryDetailPImpl$getFaceRecord$1.1
                @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
                public void onError(int code, @Nullable String message, @Nullable String data) {
                }

                @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
                public void onFinished() {
                    HttpCallback.DefaultImpls.onFinished(this);
                }

                @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
                public void onSuccess(@Nullable String result) {
                }
            }), coroutineScope);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((RunHistoryDetailPImpl$getFaceRecord$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
