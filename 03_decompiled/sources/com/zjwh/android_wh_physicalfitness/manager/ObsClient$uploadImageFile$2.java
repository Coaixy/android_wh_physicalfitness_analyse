package com.zjwh.android_wh_physicalfitness.manager;

import androidx.exifinterface.media.ExifInterface;
import com.alibaba.idst.nui.FileUtil;
import com.obs.services.internal.utils.Mimetypes;
import com.tencent.smtt.sdk.TbsListener;
import com.zjwh.android_wh_physicalfitness.net.CommonApiManager;
import com.zjwh.android_wh_physicalfitness.utils.DateUtil;
import com.zjwh.android_wh_physicalfitness.utils.ServerDate;
import java.io.File;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.manager.ObsClient$uploadImageFile$2", f = "ObsClient.kt", i = {}, l = {440}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nObsClient.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ObsClient.kt\ncom/zjwh/android_wh_physicalfitness/manager/ObsClient$uploadImageFile$2\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,587:1\n49#2:588\n51#2:592\n46#3:589\n51#3:591\n105#4:590\n*S KotlinDebug\n*F\n+ 1 ObsClient.kt\ncom/zjwh/android_wh_physicalfitness/manager/ObsClient$uploadImageFile$2\n*L\n418#1:588\n418#1:592\n418#1:589\n418#1:591\n418#1:590\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ObsClient$uploadImageFile$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ File $file;
    final /* synthetic */ Function1<Exception, Unit> $uploadError;
    final /* synthetic */ Function1<String, Unit> $uploadSuccess;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ObsClient$uploadImageFile$2(File file, Function1<? super Exception, Unit> function1, Function1<? super String, Unit> function12, Continuation<? super ObsClient$uploadImageFile$2> continuation) {
        super(2, continuation);
        this.$file = file;
        this.$uploadError = function1;
        this.$uploadSuccess = function12;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new ObsClient$uploadImageFile$2(this.$file, this.$uploadError, this.$uploadSuccess, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                String mimetype = Mimetypes.getInstance().getMimetype(this.$file);
                String format = DateUtil.INSTANCE.getYYMMSS().format(Boxing.boxLong(ServerDate.INSTANCE.getServerDate()));
                String uuid = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(uuid, "toString(...)");
                final String str = "ydsj/app/ai-images/" + format + "/" + uuid + FileUtil.FILE_EXTENSION_SEPARATOR + com.zjwh.android_wh_physicalfitness.utils.FileUtil.INSTANCE.getFileSuffixName(this.$file);
                CommonApiManager commonApiManager = CommonApiManager.INSTANCE;
                Intrinsics.checkNotNull(mimetype);
                final Flow obsTemporaryUrl$default = CommonApiManager.getObsTemporaryUrl$default(commonApiManager, "gxapp-images", str, "Put", mimetype, null, 16, null);
                final File file = this.$file;
                final Function1<String, Unit> function1 = this.$uploadSuccess;
                final Function1<Exception, Unit> function12 = this.$uploadError;
                Flow<Unit> flow = new Flow<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.manager.ObsClient$uploadImageFile$2$invokeSuspend$$inlined$map$1

                    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", ExifInterface.GPS_DIRECTION_TRUE, "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$map$$inlined$unsafeTransform$1$2"}, k = 3, mv = {1, 9, 0}, xi = 48)
                    @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 ObsClient.kt\ncom/zjwh/android_wh_physicalfitness/manager/ObsClient$uploadImageFile$2\n*L\n1#1,218:1\n50#2:219\n419#3,22:220\n*E\n"})
                    /* renamed from: com.zjwh.android_wh_physicalfitness.manager.ObsClient$uploadImageFile$2$invokeSuspend$$inlined$map$1$2, reason: invalid class name */
                    public static final class AnonymousClass2<T> implements FlowCollector {
                        final /* synthetic */ File $file$inlined;
                        final /* synthetic */ String $objectKey$inlined;
                        final /* synthetic */ FlowCollector $this_unsafeFlow;
                        final /* synthetic */ Function1 $uploadError$inlined;
                        final /* synthetic */ Function1 $uploadSuccess$inlined;

                        @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
                        @DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.manager.ObsClient$uploadImageFile$2$invokeSuspend$$inlined$map$1$2", f = "ObsClient.kt", i = {}, l = {TbsListener.ErrorCode.HOST_CONTEXT_IS_NULL, TbsListener.ErrorCode.RENAME_EXCEPTION}, m = "emit", n = {}, s = {})
                        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1$emit$1\n*L\n1#1,218:1\n*E\n"})
                        /* renamed from: com.zjwh.android_wh_physicalfitness.manager.ObsClient$uploadImageFile$2$invokeSuspend$$inlined$map$1$2$1, reason: invalid class name */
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

                        public AnonymousClass2(FlowCollector flowCollector, String str, File file, Function1 function1, Function1 function12) {
                            this.$this_unsafeFlow = flowCollector;
                            this.$objectKey$inlined = str;
                            this.$file$inlined = file;
                            this.$uploadSuccess$inlined = function1;
                            this.$uploadError$inlined = function12;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:20:0x00af A[RETURN] */
                        /* JADX WARN: Removed duplicated region for block: B:21:0x003d  */
                        /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        @org.jetbrains.annotations.Nullable
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final java.lang.Object emit(java.lang.Object r13, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r14) {
                            /*
                                r12 = this;
                                boolean r0 = r14 instanceof com.zjwh.android_wh_physicalfitness.manager.ObsClient$uploadImageFile$2$invokeSuspend$$inlined$map$1.AnonymousClass2.AnonymousClass1
                                if (r0 == 0) goto L13
                                r0 = r14
                                com.zjwh.android_wh_physicalfitness.manager.ObsClient$uploadImageFile$2$invokeSuspend$$inlined$map$1$2$1 r0 = (com.zjwh.android_wh_physicalfitness.manager.ObsClient$uploadImageFile$2$invokeSuspend$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                                int r1 = r0.label
                                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                                r3 = r1 & r2
                                if (r3 == 0) goto L13
                                int r1 = r1 - r2
                                r0.label = r1
                                goto L18
                            L13:
                                com.zjwh.android_wh_physicalfitness.manager.ObsClient$uploadImageFile$2$invokeSuspend$$inlined$map$1$2$1 r0 = new com.zjwh.android_wh_physicalfitness.manager.ObsClient$uploadImageFile$2$invokeSuspend$$inlined$map$1$2$1
                                r0.<init>(r14)
                            L18:
                                java.lang.Object r14 = r0.result
                                java.lang.Object r9 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                                int r1 = r0.label
                                r10 = 2
                                r2 = 1
                                if (r1 == 0) goto L3d
                                if (r1 == r2) goto L35
                                if (r1 != r10) goto L2d
                                kotlin.ResultKt.throwOnFailure(r14)
                                goto Lb0
                            L2d:
                                java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                                java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
                                r13.<init>(r14)
                                throw r13
                            L35:
                                java.lang.Object r13 = r0.L$0
                                kotlinx.coroutines.flow.FlowCollector r13 = (kotlinx.coroutines.flow.FlowCollector) r13
                                kotlin.ResultKt.throwOnFailure(r14)
                                goto L96
                            L3d:
                                kotlin.ResultKt.throwOnFailure(r14)
                                kotlinx.coroutines.flow.FlowCollector r14 = r12.$this_unsafeFlow
                                com.zjwh.android_wh_physicalfitness.httpmanager.entity.HttpResult r13 = (com.zjwh.android_wh_physicalfitness.httpmanager.entity.HttpResult) r13
                                boolean r1 = r13 instanceof com.zjwh.android_wh_physicalfitness.httpmanager.entity.HttpResult.Success
                                if (r1 == 0) goto L9c
                                com.zjwh.android_wh_physicalfitness.httpmanager.entity.HttpResult$Success r13 = (com.zjwh.android_wh_physicalfitness.httpmanager.entity.HttpResult.Success) r13
                                java.lang.Object r1 = r13.getResult()
                                if (r1 == 0) goto La2
                                com.google.gson.Gson r1 = com.zjwh.android_wh_physicalfitness.utils.GsonUtil.getInstance()
                                java.lang.Object r13 = r13.getResult()
                                java.lang.String r13 = (java.lang.String) r13
                                java.lang.Class<com.zjwh.android_wh_physicalfitness.entity.rundata.ObsTemporary> r3 = com.zjwh.android_wh_physicalfitness.entity.rundata.ObsTemporary.class
                                java.lang.Object r13 = r1.fromJson(r13, r3)
                                com.zjwh.android_wh_physicalfitness.entity.rundata.ObsTemporary r13 = (com.zjwh.android_wh_physicalfitness.entity.rundata.ObsTemporary) r13
                                java.lang.String r1 = r12.$objectKey$inlined
                                java.lang.StringBuilder r3 = new java.lang.StringBuilder
                                r3.<init>()
                                java.lang.String r4 = "https://gxapp-images.iydsj.com/"
                                r3.append(r4)
                                r3.append(r1)
                                java.lang.String r4 = r3.toString()
                                com.zjwh.android_wh_physicalfitness.manager.ObsClient r1 = com.zjwh.android_wh_physicalfitness.manager.ObsClient.INSTANCE
                                java.io.File r3 = r12.$file$inlined
                                kotlin.jvm.functions.Function1 r5 = r12.$uploadSuccess$inlined
                                java.util.Map r6 = r13.getActualSignedRequestHeaders()
                                java.lang.String r13 = r13.getSignedUrl()
                                kotlin.jvm.functions.Function1 r7 = r12.$uploadError$inlined
                                r0.L$0 = r14
                                r0.label = r2
                                r2 = r3
                                r3 = r5
                                r5 = r6
                                r6 = r13
                                r8 = r0
                                java.lang.Object r13 = com.zjwh.android_wh_physicalfitness.manager.ObsClient.access$putObsFile(r1, r2, r3, r4, r5, r6, r7, r8)
                                if (r13 != r9) goto L95
                                return r9
                            L95:
                                r13 = r14
                            L96:
                                kotlin.Unit r14 = kotlin.Unit.INSTANCE
                                r11 = r14
                                r14 = r13
                                r13 = r11
                                goto La4
                            L9c:
                                boolean r1 = r13 instanceof com.zjwh.android_wh_physicalfitness.httpmanager.entity.HttpResult.Error
                                if (r1 != 0) goto La2
                                boolean r13 = r13 instanceof com.zjwh.android_wh_physicalfitness.httpmanager.entity.HttpResult.Loading
                            La2:
                                kotlin.Unit r13 = kotlin.Unit.INSTANCE
                            La4:
                                r1 = 0
                                r0.L$0 = r1
                                r0.label = r10
                                java.lang.Object r13 = r14.emit(r13, r0)
                                if (r13 != r9) goto Lb0
                                return r9
                            Lb0:
                                kotlin.Unit r13 = kotlin.Unit.INSTANCE
                                return r13
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.manager.ObsClient$uploadImageFile$2$invokeSuspend$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                        }
                    }

                    @Override // kotlinx.coroutines.flow.Flow
                    @Nullable
                    public Object collect(@NotNull FlowCollector<? super Unit> flowCollector, @NotNull Continuation continuation) {
                        Object collect = Flow.this.collect(new AnonymousClass2(flowCollector, str, file, function1, function12), continuation);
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
        } catch (Exception e) {
            this.$uploadError.invoke(e);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((ObsClient$uploadImageFile$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
