package com.zjwh.android_wh_physicalfitness.mvi.sport;

import android.widget.TextView;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityMineFaceBinding;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.mvi.sport.FaceContractActivity$startFinishTime$1", f = "FaceContractActivity.kt", i = {}, l = {1220, 1223}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class FaceContractActivity$startFinishTime$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ FaceContractActivity this$0;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.mvi.sport.FaceContractActivity$startFinishTime$1$1", f = "FaceContractActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.zjwh.android_wh_physicalfitness.mvi.sport.FaceContractActivity$startFinishTime$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ FaceContractActivity this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(FaceContractActivity faceContractActivity, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = faceContractActivity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            ActivityMineFaceBinding binding;
            int i;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            binding = this.this$0.getBinding();
            TextView textView = binding.faceCapture;
            i = this.this$0.finishTimeTime;
            textView.setText("关闭" + i);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FaceContractActivity$startFinishTime$1(FaceContractActivity faceContractActivity, Continuation<? super FaceContractActivity$startFinishTime$1> continuation) {
        super(2, continuation);
        this.this$0 = faceContractActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new FaceContractActivity$startFinishTime$1(this.this$0, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0048 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0046 -> B:6:0x0049). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1e
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            kotlin.ResultKt.throwOnFailure(r7)
            goto L49
        L12:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L1a:
            kotlin.ResultKt.throwOnFailure(r7)
            goto L3e
        L1e:
            kotlin.ResultKt.throwOnFailure(r7)
        L21:
            com.zjwh.android_wh_physicalfitness.mvi.sport.FaceContractActivity r7 = r6.this$0
            int r7 = com.zjwh.android_wh_physicalfitness.mvi.sport.FaceContractActivity.access$getFinishTimeTime$p(r7)
            if (r7 < 0) goto L62
            kotlinx.coroutines.MainCoroutineDispatcher r7 = kotlinx.coroutines.Dispatchers.getMain()
            com.zjwh.android_wh_physicalfitness.mvi.sport.FaceContractActivity$startFinishTime$1$1 r1 = new com.zjwh.android_wh_physicalfitness.mvi.sport.FaceContractActivity$startFinishTime$1$1
            com.zjwh.android_wh_physicalfitness.mvi.sport.FaceContractActivity r4 = r6.this$0
            r5 = 0
            r1.<init>(r4, r5)
            r6.label = r3
            java.lang.Object r7 = kotlinx.coroutines.BuildersKt.withContext(r7, r1, r6)
            if (r7 != r0) goto L3e
            return r0
        L3e:
            r6.label = r2
            r4 = 1000(0x3e8, double:4.94E-321)
            java.lang.Object r7 = kotlinx.coroutines.DelayKt.delay(r4, r6)
            if (r7 != r0) goto L49
            return r0
        L49:
            com.zjwh.android_wh_physicalfitness.mvi.sport.FaceContractActivity r7 = r6.this$0
            int r1 = com.zjwh.android_wh_physicalfitness.mvi.sport.FaceContractActivity.access$getFinishTimeTime$p(r7)
            int r1 = r1 + (-1)
            com.zjwh.android_wh_physicalfitness.mvi.sport.FaceContractActivity.access$setFinishTimeTime$p(r7, r1)
            com.zjwh.android_wh_physicalfitness.mvi.sport.FaceContractActivity r7 = r6.this$0
            int r7 = com.zjwh.android_wh_physicalfitness.mvi.sport.FaceContractActivity.access$getFinishTimeTime$p(r7)
            if (r7 > 0) goto L21
            com.zjwh.android_wh_physicalfitness.mvi.sport.FaceContractActivity r7 = r6.this$0
            r7.finish()
            goto L21
        L62:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.mvi.sport.FaceContractActivity$startFinishTime$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((FaceContractActivity$startFinishTime$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
