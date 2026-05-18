package com.zjwh.android_wh_physicalfitness.manager;

import androidx.exifinterface.media.ExifInterface;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.huawei.openalliance.ad.views.PPSLabelView;
import com.obs.services.exception.ObsException;
import com.tencent.smtt.sdk.TbsListener;
import com.zjwh.android_wh_physicalfitness.net.CommonApiManager;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.utils.OutIndoorManager;
import com.zjwh.android_wh_physicalfitness.utils.UserManager;
import com.zjwh.android_wh_physicalfitness.utils.log.Log;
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
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.manager.ObsClient$downloadTimeJsonSync$2", f = "ObsClient.kt", i = {}, l = {MediaPlayer.MEDIA_PLAYER_OPTION_LIVE_START_INDEX, 302, 309}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nObsClient.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ObsClient.kt\ncom/zjwh/android_wh_physicalfitness/manager/ObsClient$downloadTimeJsonSync$2\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,587:1\n49#2:588\n51#2:592\n46#3:589\n51#3:591\n105#4:590\n*S KotlinDebug\n*F\n+ 1 ObsClient.kt\ncom/zjwh/android_wh_physicalfitness/manager/ObsClient$downloadTimeJsonSync$2\n*L\n281#1:588\n281#1:592\n281#1:589\n281#1:591\n281#1:590\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ObsClient$downloadTimeJsonSync$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<Exception, Unit> $failure;
    final /* synthetic */ int $rrids;
    final /* synthetic */ String $startTime;
    final /* synthetic */ Function1<JSONObject, Unit> $success;
    final /* synthetic */ OutIndoorManager.TYPE $types;
    final /* synthetic */ String $uuid;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ObsClient$downloadTimeJsonSync$2(OutIndoorManager.TYPE type, String str, String str2, int i, Function1<? super JSONObject, Unit> function1, Function1<? super Exception, Unit> function12, Continuation<? super ObsClient$downloadTimeJsonSync$2> continuation) {
        super(2, continuation);
        this.$types = type;
        this.$startTime = str;
        this.$uuid = str2;
        this.$rrids = i;
        this.$success = function1;
        this.$failure = function12;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new ObsClient$downloadTimeJsonSync$2(this.$types, this.$startTime, this.$uuid, this.$rrids, this.$success, this.$failure, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        String type;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
        } catch (ObsException e) {
            AppExtendKt.log("跑步 " + e + " 下载json异常" + e.getResponseCode() + PPSLabelView.Code + e.getErrorMessage() + "用户ID：" + UserManager.getInstance().getUId());
            int i2 = this.$rrids;
            if (i2 != -1) {
                ObsClient obsClient = ObsClient.INSTANCE;
                OutIndoorManager.TYPE type2 = this.$types;
                Function1<JSONObject, Unit> function1 = this.$success;
                Function1<Exception, Unit> function12 = this.$failure;
                this.label = 2;
                if (obsClient.downloadJsonSync(i2, type2, function1, function12, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                this.$failure.invoke(e);
            }
        } catch (Exception e2) {
            Log.d("日志", "下载json异常：❌" + e2);
            int i3 = this.$rrids;
            if (i3 != -1) {
                ObsClient obsClient2 = ObsClient.INSTANCE;
                OutIndoorManager.TYPE type3 = this.$types;
                Function1<JSONObject, Unit> function13 = this.$success;
                Function1<Exception, Unit> function14 = this.$failure;
                this.label = 3;
                if (obsClient2.downloadJsonSync(i3, type3, function13, function14, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                this.$failure.invoke(e2);
            }
        }
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            type = ObsClient.INSTANCE.getType(this.$types);
            final Flow obsTemporaryUrl$default = CommonApiManager.getObsTemporaryUrl$default(CommonApiManager.INSTANCE, "iydsj-hbase-hot", type + "/" + this.$startTime + "/" + this.$uuid + ".json", "Get", "application/json", null, 16, null);
            final Function1<JSONObject, Unit> function15 = this.$success;
            Flow<Unit> flow = new Flow<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.manager.ObsClient$downloadTimeJsonSync$2$invokeSuspend$$inlined$map$1

                @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", ExifInterface.GPS_DIRECTION_TRUE, "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$map$$inlined$unsafeTransform$1$2"}, k = 3, mv = {1, 9, 0}, xi = 48)
                @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 ObsClient.kt\ncom/zjwh/android_wh_physicalfitness/manager/ObsClient$downloadTimeJsonSync$2\n*L\n1#1,218:1\n50#2:219\n282#3,17:220\n*E\n"})
                /* renamed from: com.zjwh.android_wh_physicalfitness.manager.ObsClient$downloadTimeJsonSync$2$invokeSuspend$$inlined$map$1$2, reason: invalid class name */
                public static final class AnonymousClass2<T> implements FlowCollector {
                    final /* synthetic */ Function1 $success$inlined;
                    final /* synthetic */ FlowCollector $this_unsafeFlow;

                    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
                    @DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.manager.ObsClient$downloadTimeJsonSync$2$invokeSuspend$$inlined$map$1$2", f = "ObsClient.kt", i = {}, l = {225, TbsListener.ErrorCode.RENAME_EXCEPTION}, m = "emit", n = {}, s = {})
                    @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1$emit$1\n*L\n1#1,218:1\n*E\n"})
                    /* renamed from: com.zjwh.android_wh_physicalfitness.manager.ObsClient$downloadTimeJsonSync$2$invokeSuspend$$inlined$map$1$2$1, reason: invalid class name */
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

                    public AnonymousClass2(FlowCollector flowCollector, Function1 function1) {
                        this.$this_unsafeFlow = flowCollector;
                        this.$success$inlined = function1;
                    }

                    /* JADX WARN: Removed duplicated region for block: B:20:0x0092 A[RETURN] */
                    /* JADX WARN: Removed duplicated region for block: B:21:0x003c  */
                    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    @org.jetbrains.annotations.Nullable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final java.lang.Object emit(java.lang.Object r9, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r10) {
                        /*
                            r8 = this;
                            boolean r0 = r10 instanceof com.zjwh.android_wh_physicalfitness.manager.ObsClient$downloadTimeJsonSync$2$invokeSuspend$$inlined$map$1.AnonymousClass2.AnonymousClass1
                            if (r0 == 0) goto L13
                            r0 = r10
                            com.zjwh.android_wh_physicalfitness.manager.ObsClient$downloadTimeJsonSync$2$invokeSuspend$$inlined$map$1$2$1 r0 = (com.zjwh.android_wh_physicalfitness.manager.ObsClient$downloadTimeJsonSync$2$invokeSuspend$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                            int r1 = r0.label
                            r2 = -2147483648(0xffffffff80000000, float:-0.0)
                            r3 = r1 & r2
                            if (r3 == 0) goto L13
                            int r1 = r1 - r2
                            r0.label = r1
                            goto L18
                        L13:
                            com.zjwh.android_wh_physicalfitness.manager.ObsClient$downloadTimeJsonSync$2$invokeSuspend$$inlined$map$1$2$1 r0 = new com.zjwh.android_wh_physicalfitness.manager.ObsClient$downloadTimeJsonSync$2$invokeSuspend$$inlined$map$1$2$1
                            r0.<init>(r10)
                        L18:
                            java.lang.Object r10 = r0.result
                            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                            int r2 = r0.label
                            r3 = 2
                            r4 = 1
                            if (r2 == 0) goto L3c
                            if (r2 == r4) goto L34
                            if (r2 != r3) goto L2c
                            kotlin.ResultKt.throwOnFailure(r10)
                            goto L93
                        L2c:
                            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                            r9.<init>(r10)
                            throw r9
                        L34:
                            java.lang.Object r9 = r0.L$0
                            kotlinx.coroutines.flow.FlowCollector r9 = (kotlinx.coroutines.flow.FlowCollector) r9
                            kotlin.ResultKt.throwOnFailure(r10)
                            goto L79
                        L3c:
                            kotlin.ResultKt.throwOnFailure(r10)
                            kotlinx.coroutines.flow.FlowCollector r10 = r8.$this_unsafeFlow
                            com.zjwh.android_wh_physicalfitness.httpmanager.entity.HttpResult r9 = (com.zjwh.android_wh_physicalfitness.httpmanager.entity.HttpResult) r9
                            boolean r2 = r9 instanceof com.zjwh.android_wh_physicalfitness.httpmanager.entity.HttpResult.Success
                            if (r2 == 0) goto L7f
                            com.zjwh.android_wh_physicalfitness.httpmanager.entity.HttpResult$Success r9 = (com.zjwh.android_wh_physicalfitness.httpmanager.entity.HttpResult.Success) r9
                            java.lang.Object r2 = r9.getResult()
                            if (r2 == 0) goto L85
                            com.google.gson.Gson r2 = com.zjwh.android_wh_physicalfitness.utils.GsonUtil.getInstance()
                            java.lang.Object r9 = r9.getResult()
                            java.lang.String r9 = (java.lang.String) r9
                            java.lang.Class<com.zjwh.android_wh_physicalfitness.entity.rundata.ObsTemporary> r5 = com.zjwh.android_wh_physicalfitness.entity.rundata.ObsTemporary.class
                            java.lang.Object r9 = r2.fromJson(r9, r5)
                            com.zjwh.android_wh_physicalfitness.entity.rundata.ObsTemporary r9 = (com.zjwh.android_wh_physicalfitness.entity.rundata.ObsTemporary) r9
                            com.zjwh.android_wh_physicalfitness.manager.ObsClient r2 = com.zjwh.android_wh_physicalfitness.manager.ObsClient.INSTANCE
                            java.util.Map r5 = r9.getActualSignedRequestHeaders()
                            java.lang.String r9 = r9.getSignedUrl()
                            kotlin.jvm.functions.Function1 r6 = r8.$success$inlined
                            r0.L$0 = r10
                            r0.label = r4
                            java.lang.Object r9 = com.zjwh.android_wh_physicalfitness.manager.ObsClient.access$download(r2, r5, r9, r6, r0)
                            if (r9 != r1) goto L78
                            return r1
                        L78:
                            r9 = r10
                        L79:
                            kotlin.Unit r10 = kotlin.Unit.INSTANCE
                            r7 = r10
                            r10 = r9
                            r9 = r7
                            goto L87
                        L7f:
                            boolean r2 = r9 instanceof com.zjwh.android_wh_physicalfitness.httpmanager.entity.HttpResult.Error
                            if (r2 != 0) goto L85
                            boolean r9 = r9 instanceof com.zjwh.android_wh_physicalfitness.httpmanager.entity.HttpResult.Loading
                        L85:
                            kotlin.Unit r9 = kotlin.Unit.INSTANCE
                        L87:
                            r2 = 0
                            r0.L$0 = r2
                            r0.label = r3
                            java.lang.Object r9 = r10.emit(r9, r0)
                            if (r9 != r1) goto L93
                            return r1
                        L93:
                            kotlin.Unit r9 = kotlin.Unit.INSTANCE
                            return r9
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.manager.ObsClient$downloadTimeJsonSync$2$invokeSuspend$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                    }
                }

                @Override // kotlinx.coroutines.flow.Flow
                @Nullable
                public Object collect(@NotNull FlowCollector<? super Unit> flowCollector, @NotNull Continuation continuation) {
                    Object collect = Flow.this.collect(new AnonymousClass2(flowCollector, function15), continuation);
                    return collect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? collect : Unit.INSTANCE;
                }
            };
            this.label = 1;
            if (FlowKt.collect(flow, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                if (i != 2 && i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((ObsClient$downloadTimeJsonSync$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
