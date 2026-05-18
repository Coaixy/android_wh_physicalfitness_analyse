package com.zjwh.android_wh_physicalfitness.net;

import com.huawei.hms.ads.jsb.constant.Constant;
import com.zjwh.android_wh_physicalfitness.entity.rundata.RunDataEntity;
import com.zjwh.android_wh_physicalfitness.httpmanager.entity.BasicBean;
import com.zjwh.android_wh_physicalfitness.mvi.WebViewActivity;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.utils.FileUtil;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.RequestBody;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\u0010\u0000\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", "Lcom/zjwh/android_wh_physicalfitness/httpmanager/entity/BasicBean;", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.net.CommonApiManager$getUploadObsError$1", f = "CommonApiManager.kt", i = {}, l = {485}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class CommonApiManager$getUploadObsError$1 extends SuspendLambda implements Function1<Continuation<? super BasicBean<String>>, Object> {
    final /* synthetic */ String $errorCode;
    final /* synthetic */ String $errorMessage;
    final /* synthetic */ RunDataEntity $runDataEntity;
    final /* synthetic */ long $startTime;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonApiManager$getUploadObsError$1(RunDataEntity runDataEntity, String str, String str2, long j, Continuation<? super CommonApiManager$getUploadObsError$1> continuation) {
        super(1, continuation);
        this.$runDataEntity = runDataEntity;
        this.$errorMessage = str;
        this.$errorCode = str2;
        this.$startTime = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
        return new CommonApiManager$getUploadObsError$1(this.$runDataEntity, this.$errorMessage, this.$errorCode, this.$startTime, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.$runDataEntity.getFile() != null) {
                FileUtil fileUtil = FileUtil.INSTANCE;
                String file = this.$runDataEntity.getFile();
                Intrinsics.checkNotNull(file);
                FileUtil.readDataFile$default(fileUtil, file, false, 2, null);
            } else {
                this.$runDataEntity.getRun_data();
            }
            Pair pair = TuplesKt.to("errorMessage", this.$errorMessage);
            String str = this.$errorCode;
            if (str == null) {
                str = "";
            }
            HashMap hashMapOf = MapsKt.hashMapOf(pair, TuplesKt.to("errorCode", str), TuplesKt.to("startTime", Boxing.boxLong(this.$startTime)), TuplesKt.to(Constant.MAP_KEY_UUID, this.$runDataEntity.getUuid()), TuplesKt.to("runData", ""), TuplesKt.to("stepFreqJson", ""), TuplesKt.to("speedJson", ""), TuplesKt.to(WebViewActivity.SEGMENT_JSON, ""), TuplesKt.to("fixedPointJson", this.$runDataEntity.getFixed_point_json()));
            CommonServer commonServer = CommonServerManager.INSTANCE.getCommonServer();
            RequestBody covertRequestBody = AppExtendKt.covertRequestBody((Map<?, ?>) hashMapOf);
            this.label = 1;
            obj = commonServer.getUploadObsError(covertRequestBody, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }

    @Override // kotlin.jvm.functions.Function1
    @Nullable
    public final Object invoke(@Nullable Continuation<? super BasicBean<String>> continuation) {
        return ((CommonApiManager$getUploadObsError$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
