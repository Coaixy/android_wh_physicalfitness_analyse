package com.zjwh.android_wh_physicalfitness.mvi.sport.helper;

import com.zjwh.android_wh_physicalfitness.entity.GetDrawChanceBean;
import com.zjwh.android_wh_physicalfitness.entity.UploadFormatEntity;
import com.zjwh.android_wh_physicalfitness.entity.rundata.RunDataEntity;
import com.zjwh.android_wh_physicalfitness.httpmanager.entity.HttpResult;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.mvi.WebViewActivity;
import com.zjwh.android_wh_physicalfitness.net.CommonApiManager;
import com.zjwh.android_wh_physicalfitness.utils.HttpUtil;
import com.zjwh.android_wh_physicalfitness.utils.MyRunningGoalStore;
import com.zjwh.android_wh_physicalfitness.utils.rundata.RunDataUploadManger;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J4\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010J0\u0010\u0011\u001a\u00020\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\u00142\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u0014J>\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\b2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00120\u00142\u0018\u0010\u0016\u001a\u0014\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00120\u001cJ@\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u00072\u0014\u0010\u001b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010 \u0012\u0004\u0012\u00020\u00120\u001f2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00120\u00142\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/sport/helper/RunUploadHelper;", "", "scope", "Lkotlinx/coroutines/CoroutineScope;", "(Lkotlinx/coroutines/CoroutineScope;)V", "buildUploadData", "Lkotlin/Pair;", "Lcom/zjwh/android_wh_physicalfitness/entity/UploadFormatEntity;", "Lcom/zjwh/android_wh_physicalfitness/entity/rundata/RunDataEntity;", "context", "Landroid/content/Context;", WebViewActivity.SPORT_TYPE, "", "totalTime", "", "totalDis", "", "checkTimeAndUpload", "", "onTimeOk", "Lkotlin/Function0;", "onTimeError", "onError", "uploadObs", "startTime", "", "runDataEntity", "onSuccess", "Lkotlin/Function2;", "uploadToServer", "entity", "Lkotlin/Function1;", "Lcom/zjwh/android_wh_physicalfitness/entity/GetDrawChanceBean;", "onDuplicate", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRunUploadHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RunUploadHelper.kt\ncom/zjwh/android_wh_physicalfitness/mvi/sport/helper/RunUploadHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,275:1\n766#2:276\n857#2,2:277\n1855#2,2:279\n1855#2,2:281\n1747#2,3:284\n1747#2,3:287\n1#3:283\n*S KotlinDebug\n*F\n+ 1 RunUploadHelper.kt\ncom/zjwh/android_wh_physicalfitness/mvi/sport/helper/RunUploadHelper\n*L\n98#1:276\n98#1:277,2\n100#1:279,2\n122#1:281,2\n208#1:284,3\n216#1:287,3\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class RunUploadHelper {

    @NotNull
    private final CoroutineScope scope;

    public RunUploadHelper(@NotNull CoroutineScope scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.scope = scope;
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0402  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0431  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0454  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0492  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x049c  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0451  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final kotlin.Pair<com.zjwh.android_wh_physicalfitness.entity.UploadFormatEntity, com.zjwh.android_wh_physicalfitness.entity.rundata.RunDataEntity> buildUploadData(@org.jetbrains.annotations.NotNull android.content.Context r45, int r46, long r47, double r49) {
        /*
            Method dump skipped, instructions count: 1221
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.mvi.sport.helper.RunUploadHelper.buildUploadData(android.content.Context, int, long, double):kotlin.Pair");
    }

    public final void checkTimeAndUpload(@NotNull final Function0<Unit> onTimeOk, @NotNull final Function0<Unit> onTimeError, @NotNull final Function0<Unit> onError) {
        Intrinsics.checkNotNullParameter(onTimeOk, "onTimeOk");
        Intrinsics.checkNotNullParameter(onTimeError, "onTimeError");
        Intrinsics.checkNotNullParameter(onError, "onError");
        FlowKt.launchIn(CommonApiManager.INSTANCE.getSystemTime(new HttpCallback<Long>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.sport.helper.RunUploadHelper$checkTimeAndUpload$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
                onError.invoke();
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable Long result) {
                if (result == null) {
                    onError.invoke();
                } else if (TimeUnit.MILLISECONDS.toMinutes(Math.abs(System.currentTimeMillis() - result.longValue())) <= 5) {
                    onTimeOk.invoke();
                } else {
                    onTimeError.invoke();
                }
            }
        }), this.scope);
    }

    public final void uploadObs(@NotNull String startTime, @NotNull RunDataEntity runDataEntity, @NotNull final Function0<Unit> onSuccess, @NotNull final Function2<? super String, ? super String, Unit> onError) {
        Intrinsics.checkNotNullParameter(startTime, "startTime");
        Intrinsics.checkNotNullParameter(runDataEntity, "runDataEntity");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onError, "onError");
        RunDataUploadManger.INSTANCE.uploadUUID(startTime, runDataEntity, new Function1<String, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.sport.helper.RunUploadHelper$uploadObs$1

            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
            @DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.mvi.sport.helper.RunUploadHelper$uploadObs$1$1", f = "RunUploadHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            /* renamed from: com.zjwh.android_wh_physicalfitness.mvi.sport.helper.RunUploadHelper$uploadObs$1$1, reason: invalid class name */
            public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                final /* synthetic */ Function0<Unit> $onSuccess;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(Function0<Unit> function0, Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                    this.$onSuccess = function0;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                    return new AnonymousClass1(this.$onSuccess, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @Nullable
                public final Object invokeSuspend(@NotNull Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    this.$onSuccess.invoke();
                    return Unit.INSTANCE;
                }

                @Override // kotlin.jvm.functions.Function2
                @Nullable
                public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
                    return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                invoke2(str);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull String it) {
                CoroutineScope coroutineScope;
                Intrinsics.checkNotNullParameter(it, "it");
                coroutineScope = RunUploadHelper.this.scope;
                BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new AnonymousClass1(onSuccess, null), 3, null);
            }
        }, new Function1<HttpResult.Error, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.sport.helper.RunUploadHelper$uploadObs$2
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
            public final void invoke2(@NotNull HttpResult.Error e) {
                Intrinsics.checkNotNullParameter(e, "e");
                Function2<String, String, Unit> function2 = onError;
                String message = e.getException().getMessage();
                if (message == null) {
                    message = "";
                }
                function2.invoke(message, String.valueOf(e.getErrorCode()));
            }
        });
    }

    public final void uploadToServer(@NotNull final UploadFormatEntity entity, @NotNull final Function1<? super GetDrawChanceBean, Unit> onSuccess, @NotNull final Function0<Unit> onDuplicate, @NotNull final Function0<Unit> onError) {
        Intrinsics.checkNotNullParameter(entity, "entity");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onDuplicate, "onDuplicate");
        Intrinsics.checkNotNullParameter(onError, "onError");
        RequestBody.Companion companion = RequestBody.INSTANCE;
        String signRunRecord = HttpUtil.signRunRecord(entity, false);
        Intrinsics.checkNotNullExpressionValue(signRunRecord, "signRunRecord(...)");
        FlowKt.launchIn(CommonApiManager.INSTANCE.getSaveSportRecord(companion.create(signRunRecord, MediaType.INSTANCE.get("application/json;charset=utf-8")), new HttpCallback<GetDrawChanceBean>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.sport.helper.RunUploadHelper$uploadToServer$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
                if (code == 10304) {
                    onDuplicate.invoke();
                } else {
                    onError.invoke();
                }
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable GetDrawChanceBean result) {
                Unit unit;
                if (result != null) {
                    UploadFormatEntity uploadFormatEntity = entity;
                    Function1<GetDrawChanceBean, Unit> function1 = onSuccess;
                    MyRunningGoalStore myRunningGoalStore = MyRunningGoalStore.INSTANCE;
                    MyRunningGoalStore.RunType runTypeFromSportType = myRunningGoalStore.runTypeFromSportType(uploadFormatEntity.getSportType());
                    if (runTypeFromSportType != null) {
                        myRunningGoalStore.clear(runTypeFromSportType);
                    }
                    function1.invoke(result);
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                if (unit == null) {
                    onSuccess.invoke(null);
                }
            }
        }), this.scope);
    }
}
