package com.zjwh.android_wh_physicalfitness.mvi.sport;

import androidx.camera.lifecycle.ProcessCameraProvider;
import androidx.work.DirectExecutor;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.mvi.sport.FaceContractActivity$setUpCamera$1", f = "FaceContractActivity.kt", i = {0}, l = {1466}, m = "invokeSuspend", n = {"$this$await$iv"}, s = {"L$0"})
@SourceDebugExtension({"SMAP\nFaceContractActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FaceContractActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/sport/FaceContractActivity$setUpCamera$1\n+ 2 ListenableFuture.kt\nandroidx/work/ListenableFutureKt\n+ 3 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,1457:1\n41#2,8:1458\n49#2:1475\n61#2,7:1476\n314#3,9:1466\n323#3,2:1483\n*S KotlinDebug\n*F\n+ 1 FaceContractActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/sport/FaceContractActivity$setUpCamera$1\n*L\n1249#1:1458,8\n1249#1:1475\n1249#1:1476,7\n1249#1:1466,9\n1249#1:1483,2\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class FaceContractActivity$setUpCamera$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ FaceContractActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FaceContractActivity$setUpCamera$1(FaceContractActivity faceContractActivity, Continuation<? super FaceContractActivity$setUpCamera$1> continuation) {
        super(2, continuation);
        this.this$0 = faceContractActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new FaceContractActivity$setUpCamera$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        FaceContractActivity faceContractActivity;
        Object obj2;
        FaceContractActivity faceContractActivity2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            faceContractActivity = this.this$0;
            final ListenableFuture<ProcessCameraProvider> processCameraProvider = ProcessCameraProvider.getInstance(faceContractActivity);
            Intrinsics.checkNotNullExpressionValue(processCameraProvider, "getInstance(...)");
            if (processCameraProvider.isDone()) {
                try {
                    obj2 = processCameraProvider.get();
                    faceContractActivity.cameraProvider = (ProcessCameraProvider) obj2;
                    this.this$0.bindCameraUseCases();
                    return Unit.INSTANCE;
                } catch (ExecutionException e) {
                    Throwable cause = e.getCause();
                    if (cause == null) {
                        throw e;
                    }
                    throw cause;
                }
            }
            this.L$0 = processCameraProvider;
            this.L$1 = faceContractActivity;
            this.label = 1;
            final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(this), 1);
            cancellableContinuationImpl.initCancellability();
            processCameraProvider.addListener(new Runnable() { // from class: com.zjwh.android_wh_physicalfitness.mvi.sport.FaceContractActivity$setUpCamera$1$invokeSuspend$$inlined$await$1
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        CancellableContinuation cancellableContinuation = CancellableContinuation.this;
                        Result.Companion companion = Result.INSTANCE;
                        cancellableContinuation.resumeWith(Result.m863constructorimpl(processCameraProvider.get()));
                    } catch (Throwable th) {
                        Throwable cause2 = th.getCause();
                        if (cause2 == null) {
                            cause2 = th;
                        }
                        if (th instanceof CancellationException) {
                            CancellableContinuation.this.cancel(cause2);
                            return;
                        }
                        CancellableContinuation cancellableContinuation2 = CancellableContinuation.this;
                        Result.Companion companion2 = Result.INSTANCE;
                        cancellableContinuation2.resumeWith(Result.m863constructorimpl(ResultKt.createFailure(cause2)));
                    }
                }
            }, DirectExecutor.INSTANCE);
            cancellableContinuationImpl.invokeOnCancellation(new Function1<Throwable, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.sport.FaceContractActivity$setUpCamera$1$invokeSuspend$$inlined$await$2
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                    invoke2(th);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@Nullable Throwable th) {
                    ListenableFuture.this.cancel(false);
                }
            });
            Object result = cancellableContinuationImpl.getResult();
            if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            if (result == coroutine_suspended) {
                return coroutine_suspended;
            }
            faceContractActivity2 = faceContractActivity;
            obj = result;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            faceContractActivity2 = (FaceContractActivity) this.L$1;
            ResultKt.throwOnFailure(obj);
        }
        FaceContractActivity faceContractActivity3 = faceContractActivity2;
        obj2 = obj;
        faceContractActivity = faceContractActivity3;
        faceContractActivity.cameraProvider = (ProcessCameraProvider) obj2;
        this.this$0.bindCameraUseCases();
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((FaceContractActivity$setUpCamera$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
