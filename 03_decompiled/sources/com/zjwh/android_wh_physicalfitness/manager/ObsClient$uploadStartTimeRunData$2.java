package com.zjwh.android_wh_physicalfitness.manager;

import androidx.exifinterface.media.ExifInterface;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.huawei.openalliance.ad.views.PPSLabelView;
import com.obs.services.exception.ObsException;
import com.tencent.bugly.crashreport.CrashReport;
import com.tencent.smtt.sdk.TbsListener;
import com.zjwh.android_wh_physicalfitness.entity.rundata.RunDataEntity;
import com.zjwh.android_wh_physicalfitness.httpmanager.entity.HttpResult;
import com.zjwh.android_wh_physicalfitness.net.CommonApiManager;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.utils.GZipHelper;
import com.zjwh.android_wh_physicalfitness.utils.UserManager;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.manager.ObsClient$uploadStartTimeRunData$2", f = "ObsClient.kt", i = {}, l = {MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_DEVICE}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nObsClient.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ObsClient.kt\ncom/zjwh/android_wh_physicalfitness/manager/ObsClient$uploadStartTimeRunData$2\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,587:1\n49#2:588\n51#2:592\n46#3:589\n51#3:591\n105#4:590\n*S KotlinDebug\n*F\n+ 1 ObsClient.kt\ncom/zjwh/android_wh_physicalfitness/manager/ObsClient$uploadStartTimeRunData$2\n*L\n111#1:588\n111#1:592\n111#1:589\n111#1:591\n111#1:590\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ObsClient$uploadStartTimeRunData$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<HttpResult.Error, Unit> $failure;
    final /* synthetic */ RunDataEntity $json;
    final /* synthetic */ String $startTime;
    final /* synthetic */ Function1<String, Unit> $success;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ObsClient$uploadStartTimeRunData$2(RunDataEntity runDataEntity, String str, Function1<? super HttpResult.Error, Unit> function1, Function1<? super String, Unit> function12, Continuation<? super ObsClient$uploadStartTimeRunData$2> continuation) {
        super(2, continuation);
        this.$json = runDataEntity;
        this.$startTime = str;
        this.$failure = function1;
        this.$success = function12;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new ObsClient$uploadStartTimeRunData$2(this.$json, this.$startTime, this.$failure, this.$success, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final byte[] runDataToByte = StringsKt.contains$default((CharSequence) this.$json.getType(), (CharSequence) "run", false, 2, (Object) null) ? GZipHelper.INSTANCE.runDataToByte(this.$json) : GZipHelper.INSTANCE.runDataToByte2(this.$json);
                final String str = this.$json.getType() + "/" + this.$startTime + "/" + this.$json.getUuid() + ".json";
                final Flow obsTemporaryUrl$default = CommonApiManager.getObsTemporaryUrl$default(CommonApiManager.INSTANCE, "iydsj-hbase-hot", str, "Put", "text/plain", null, 16, null);
                final Function1<String, Unit> function1 = this.$success;
                final Function1<HttpResult.Error, Unit> function12 = this.$failure;
                Flow<Unit> flow = new Flow<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.manager.ObsClient$uploadStartTimeRunData$2$invokeSuspend$$inlined$map$1

                    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", ExifInterface.GPS_DIRECTION_TRUE, "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$map$$inlined$unsafeTransform$1$2"}, k = 3, mv = {1, 9, 0}, xi = 48)
                    @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 ObsClient.kt\ncom/zjwh/android_wh_physicalfitness/manager/ObsClient$uploadStartTimeRunData$2\n*L\n1#1,218:1\n50#2:219\n112#3,14:220\n139#3:234\n130#3,8:235\n*E\n"})
                    /* renamed from: com.zjwh.android_wh_physicalfitness.manager.ObsClient$uploadStartTimeRunData$2$invokeSuspend$$inlined$map$1$2, reason: invalid class name */
                    public static final class AnonymousClass2<T> implements FlowCollector {
                        final /* synthetic */ byte[] $content$inlined;
                        final /* synthetic */ Function1 $failure$inlined;
                        final /* synthetic */ String $objectKey$inlined;
                        final /* synthetic */ Function1 $success$inlined;
                        final /* synthetic */ FlowCollector $this_unsafeFlow;

                        @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
                        @DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.manager.ObsClient$uploadStartTimeRunData$2$invokeSuspend$$inlined$map$1$2", f = "ObsClient.kt", i = {}, l = {TbsListener.ErrorCode.DEXOAT_EXCEPTION, TbsListener.ErrorCode.RENAME_EXCEPTION}, m = "emit", n = {}, s = {})
                        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1$emit$1\n*L\n1#1,218:1\n*E\n"})
                        /* renamed from: com.zjwh.android_wh_physicalfitness.manager.ObsClient$uploadStartTimeRunData$2$invokeSuspend$$inlined$map$1$2$1, reason: invalid class name */
                        public static final class AnonymousClass1 extends ContinuationImpl {
                            Object L$0;
                            int label;
                            /* synthetic */ Object result;

                            public AnonymousClass1(Continuation continuation) {
                                super(continuation);
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            @Nullable
                            public final Object invokeSuspend(@NotNull Object obj) {
                                this.result = obj;
                                this.label |= Integer.MIN_VALUE;
                                return AnonymousClass2.this.emit(null, this);
                            }
                        }

                        public AnonymousClass2(FlowCollector flowCollector, String str, byte[] bArr, Function1 function1, Function1 function12) {
                            this.$this_unsafeFlow = flowCollector;
                            this.$objectKey$inlined = str;
                            this.$content$inlined = bArr;
                            this.$success$inlined = function1;
                            this.$failure$inlined = function12;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:20:0x00e9 A[RETURN] */
                        /* JADX WARN: Removed duplicated region for block: B:21:0x003d  */
                        /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        @org.jetbrains.annotations.Nullable
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final java.lang.Object emit(java.lang.Object r14, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r15) {
                            /*
                                Method dump skipped, instructions count: 237
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.manager.ObsClient$uploadStartTimeRunData$2$invokeSuspend$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                        }
                    }

                    @Override // kotlinx.coroutines.flow.Flow
                    @Nullable
                    public Object collect(@NotNull FlowCollector<? super Unit> flowCollector, @NotNull Continuation continuation) {
                        Object collect = Flow.this.collect(new AnonymousClass2(flowCollector, str, runDataToByte, function1, function12), continuation);
                        return collect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? collect : Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (FlowKt.collect(flow, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
        } catch (ObsException e) {
            e.printStackTrace();
            AppExtendKt.log("withContext 跑步" + Unit.INSTANCE + " OBS上传失败" + e.getErrorIndicator() + PPSLabelView.Code + e.getErrorMessage());
            CrashReport.postCatchedException(new Throwable("跑步 OBS上传失败" + e.getErrorCode() + PPSLabelView.Code + e.getErrorMessage() + "用户ID：" + UserManager.getInstance().getUId()));
            this.$failure.invoke(new HttpResult.Error(e, e.getMessage(), 999));
        } catch (Exception e2) {
            AppExtendKt.log("withContext 跑步" + e2 + " OBS上传失败" + e2.getMessage());
            CrashReport.postCatchedException(new Throwable("跑步  OBS上传失败" + e2.getMessage() + " 用户ID：" + UserManager.getInstance().getUId()));
            this.$failure.invoke(new HttpResult.Error(e2, e2.getMessage(), 999));
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((ObsClient$uploadStartTimeRunData$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
