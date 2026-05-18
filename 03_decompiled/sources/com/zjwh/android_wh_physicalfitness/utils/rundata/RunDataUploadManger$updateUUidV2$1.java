package com.zjwh.android_wh_physicalfitness.utils.rundata;

import com.zjwh.android_wh_physicalfitness.application.MyApplication;
import com.zjwh.android_wh_physicalfitness.entity.room.RunDataDao;
import com.zjwh.android_wh_physicalfitness.entity.room.RunFaceCheckDao;
import com.zjwh.android_wh_physicalfitness.entity.rundata.RunDataEntity;
import com.zjwh.android_wh_physicalfitness.httpmanager.entity.HttpResult;
import com.zjwh.android_wh_physicalfitness.manager.ObsClient;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.utils.GsonUtil;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.utils.rundata.RunDataUploadManger$updateUUidV2$1", f = "RunDataUploadManger.kt", i = {}, l = {270}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class RunDataUploadManger$updateUUidV2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function2<HttpResult.Error, RunDataEntity, Unit> $failure;
    final /* synthetic */ String $startTime;
    final /* synthetic */ Function1<String, Unit> $success;
    final /* synthetic */ String $uid;
    final /* synthetic */ String $uuid;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public RunDataUploadManger$updateUUidV2$1(String str, String str2, Function2<? super HttpResult.Error, ? super RunDataEntity, Unit> function2, Function1<? super String, Unit> function1, String str3, Continuation<? super RunDataUploadManger$updateUUidV2$1> continuation) {
        super(2, continuation);
        this.$uuid = str;
        this.$uid = str2;
        this.$failure = function2;
        this.$success = function1;
        this.$startTime = str3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new RunDataUploadManger$updateUUidV2$1(this.$uuid, this.$uid, this.$failure, this.$success, this.$startTime, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        RunDataDao videoDao;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            videoDao = RunDataUploadManger.INSTANCE.getVideoDao();
            final RunDataEntity queryUUID = videoDao.queryUUID(this.$uuid, this.$uid);
            if (queryUUID == null) {
                this.$failure.invoke(new HttpResult.Error(new Exception("本地文件缺失"), "本地文件缺失", 400), null);
            }
            if (queryUUID != null) {
                final Function1<String, Unit> function1 = this.$success;
                String str = this.$startTime;
                final Function2<HttpResult.Error, RunDataEntity, Unit> function2 = this.$failure;
                String str2 = "";
                if (queryUUID.getUpload_success()) {
                    function1.invoke("");
                    return Unit.INSTANCE;
                }
                List queryRecord$default = RunFaceCheckDao.DefaultImpls.queryRecord$default(RunFaceCheckDatabase.INSTANCE.getDatabase(MyApplication.INSTANCE.getMInstance()).runFaceCheckDao(), 0, queryUUID.getTimestamp(), 1, null);
                List list = queryRecord$default;
                if (list != null && !list.isEmpty()) {
                    str2 = GsonUtil.getInstance().toJson(queryRecord$default);
                }
                queryUUID.setRunFaceCheck(str2);
                AppExtendKt.log("查看数据是否存在" + queryRecord$default);
                AppExtendKt.log("查看数据是否存在" + queryUUID.getRunFaceCheck());
                ObsClient obsClient = ObsClient.INSTANCE;
                Function1<String, Unit> function12 = new Function1<String, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.utils.rundata.RunDataUploadManger$updateUUidV2$1$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(String str3) {
                        invoke2(str3);
                        return Unit.INSTANCE;
                    }

                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull String it) {
                        RunDataDao videoDao2;
                        Intrinsics.checkNotNullParameter(it, "it");
                        RunDataEntity.this.setUploadSuccess(true);
                        videoDao2 = RunDataUploadManger.INSTANCE.getVideoDao();
                        videoDao2.update(RunDataEntity.this);
                        function1.invoke(it);
                    }
                };
                Function1<HttpResult.Error, Unit> function13 = new Function1<HttpResult.Error, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.utils.rundata.RunDataUploadManger$updateUUidV2$1$1$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(HttpResult.Error error) {
                        invoke2(error);
                        return Unit.INSTANCE;
                    }

                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull HttpResult.Error it) {
                        RunDataDao videoDao2;
                        Intrinsics.checkNotNullParameter(it, "it");
                        RunDataEntity.this.setUploadSuccess(false);
                        videoDao2 = RunDataUploadManger.INSTANCE.getVideoDao();
                        videoDao2.update(RunDataEntity.this);
                        function2.invoke(it, RunDataEntity.this);
                    }
                };
                this.label = 1;
                if (obsClient.uploadStartTimeRunData(str, queryUUID, function12, function13, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((RunDataUploadManger$updateUUidV2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
