package com.zjwh.android_wh_physicalfitness.statistics;

import android.content.SharedPreferences;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.utils.GsonUtil;
import com.zjwh.android_wh_physicalfitness.utils.log.Log;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.statistics.AdEventTrackingManager$saveTracking$1", f = "AdEventTrackingManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class AdEventTrackingManager$saveTracking$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ArrayList<ADTrackingModel> $trackingModels;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdEventTrackingManager$saveTracking$1(ArrayList<ADTrackingModel> arrayList, Continuation<? super AdEventTrackingManager$saveTracking$1> continuation) {
        super(2, continuation);
        this.$trackingModels = arrayList;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new AdEventTrackingManager$saveTracking$1(this.$trackingModels, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        List localDataList;
        SharedPreferences ad_spf;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.$trackingModels);
        this.$trackingModels.clear();
        AdEventTrackingManager adEventTrackingManager = AdEventTrackingManager.INSTANCE;
        localDataList = adEventTrackingManager.getLocalDataList();
        if (localDataList != null) {
            Boxing.boxBoolean(arrayList.addAll(localDataList));
        }
        int size = localDataList != null ? localDataList.size() : 0;
        Log.d("javaClass", "---->> 保存当前打点 保存前:" + size + " 新增条数：" + (arrayList.size() - (localDataList != null ? localDataList.size() : 0)) + " 总条数:" + arrayList.size());
        int size2 = localDataList != null ? localDataList.size() : 0;
        AppExtendKt.log("---->> 保存当前打点 保存前:" + size2 + " 新增条数：" + (arrayList.size() - (localDataList != null ? localDataList.size() : 0)) + " 总条数:" + arrayList.size());
        if (arrayList.size() >= 150) {
            adEventTrackingManager.uploadADTracking(arrayList);
        } else {
            String json = GsonUtil.getInstance().toJson(arrayList);
            ad_spf = adEventTrackingManager.getAd_spf();
            ad_spf.edit().putString("ad_pv_data", json).commit();
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((AdEventTrackingManager$saveTracking$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
