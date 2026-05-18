package com.zjwh.android_wh_physicalfitness.mvi.sport;

import android.content.Intent;
import com.baidu.oauth.sdkbqt.result.OauthResult;
import com.zjwh.android_wh_physicalfitness.mvi.sport.FaceContractActivity$startFaceTimer$1;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.utils.Utils;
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
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.mvi.sport.FaceContractActivity$startFaceTimer$1", f = "FaceContractActivity.kt", i = {}, l = {1143, 1146, 1152}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class FaceContractActivity$startFaceTimer$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ FaceContractActivity this$0;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.mvi.sport.FaceContractActivity$startFaceTimer$1$1", f = "FaceContractActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.zjwh.android_wh_physicalfitness.mvi.sport.FaceContractActivity$startFaceTimer$1$1, reason: invalid class name */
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
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.this$0.updateTimerDisplay();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.mvi.sport.FaceContractActivity$startFaceTimer$1$2", f = "FaceContractActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.zjwh.android_wh_physicalfitness.mvi.sport.FaceContractActivity$startFaceTimer$1$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ FaceContractActivity this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(FaceContractActivity faceContractActivity, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = faceContractActivity;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$0(FaceContractActivity faceContractActivity) {
            boolean z;
            String str;
            Intent putExtra = new Intent().putExtra("isNetworkAvailable", false).putExtra("failureReason", FaceContractFailureReason.NETWORK_ERROR.getCode()).putExtra("serverCheckStatus", false);
            z = faceContractActivity.isUsingAlipayFace;
            Intent putExtra2 = putExtra.putExtra("isAlipayFaceVerify", z);
            str = faceContractActivity.alipayUuid;
            faceContractActivity.setResult(-1, putExtra2.putExtra("alipayUuid", str));
            faceContractActivity.finish();
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new AnonymousClass2(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            boolean z;
            String str;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (this.this$0.isFinishing() || this.this$0.isDestroyed()) {
                return Unit.INSTANCE;
            }
            FaceContractActivity faceContractActivity = this.this$0;
            FaceContractFailureReason faceContractFailureReason = FaceContractFailureReason.TIMEOUT_OR_CANCELLED;
            faceContractActivity.contractFailed("人脸验证超时", faceContractFailureReason.getCode());
            if (Utils.isNetworkConnected(this.this$0)) {
                FaceContractActivity faceContractActivity2 = this.this$0;
                Intent putExtra = new Intent().putExtra("face_image_url", "").putExtra("checkStatus", false).putExtra("is_finish", true).putExtra("LeftClick", true).putExtra("failureReason", faceContractFailureReason.getCode()).putExtra("serverCheckStatus", false);
                z = this.this$0.isUsingAlipayFace;
                Intent putExtra2 = putExtra.putExtra("isAlipayFaceVerify", z);
                str = this.this$0.alipayUuid;
                faceContractActivity2.setResult(-1, putExtra2.putExtra("alipayUuid", str));
                this.this$0.finish();
            } else {
                AppExtendKt.toast(OauthResult.RESULT_MSG_NETWORK_EXCEPTION);
                final FaceContractActivity faceContractActivity3 = this.this$0;
                faceContractActivity3.postDelayed(new Runnable() { // from class: com.zjwh.android_wh_physicalfitness.mvi.sport.OooO0OO
                    @Override // java.lang.Runnable
                    public final void run() {
                        FaceContractActivity$startFaceTimer$1.AnonymousClass2.invokeSuspend$lambda$0(FaceContractActivity.this);
                    }
                }, 3000L);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FaceContractActivity$startFaceTimer$1(FaceContractActivity faceContractActivity, Continuation<? super FaceContractActivity$startFaceTimer$1> continuation) {
        super(2, continuation);
        this.this$0 = faceContractActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new FaceContractActivity$startFaceTimer$1(this.this$0, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x005d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0072  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x005b -> B:13:0x005e). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r2 = 3
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L26
            if (r1 == r4) goto L22
            if (r1 == r3) goto L1e
            if (r1 != r2) goto L16
            kotlin.ResultKt.throwOnFailure(r8)
            goto L8e
        L16:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L1e:
            kotlin.ResultKt.throwOnFailure(r8)
            goto L5e
        L22:
            kotlin.ResultKt.throwOnFailure(r8)
            goto L53
        L26:
            kotlin.ResultKt.throwOnFailure(r8)
            com.zjwh.android_wh_physicalfitness.mvi.sport.FaceContractActivity r8 = r7.this$0
            com.zjwh.android_wh_physicalfitness.mvi.sport.FaceContractActivity.access$setTimerRunning$p(r8, r4)
        L2e:
            com.zjwh.android_wh_physicalfitness.mvi.sport.FaceContractActivity r8 = r7.this$0
            int r8 = com.zjwh.android_wh_physicalfitness.mvi.sport.FaceContractActivity.access$getRemainingTime$p(r8)
            r1 = 0
            if (r8 < 0) goto L6a
            com.zjwh.android_wh_physicalfitness.mvi.sport.FaceContractActivity r8 = r7.this$0
            boolean r8 = com.zjwh.android_wh_physicalfitness.mvi.sport.FaceContractActivity.access$isTimerRunning$p(r8)
            if (r8 == 0) goto L6a
            kotlinx.coroutines.MainCoroutineDispatcher r8 = kotlinx.coroutines.Dispatchers.getMain()
            com.zjwh.android_wh_physicalfitness.mvi.sport.FaceContractActivity$startFaceTimer$1$1 r5 = new com.zjwh.android_wh_physicalfitness.mvi.sport.FaceContractActivity$startFaceTimer$1$1
            com.zjwh.android_wh_physicalfitness.mvi.sport.FaceContractActivity r6 = r7.this$0
            r5.<init>(r6, r1)
            r7.label = r4
            java.lang.Object r8 = kotlinx.coroutines.BuildersKt.withContext(r8, r5, r7)
            if (r8 != r0) goto L53
            return r0
        L53:
            r7.label = r3
            r5 = 1000(0x3e8, double:4.94E-321)
            java.lang.Object r8 = kotlinx.coroutines.DelayKt.delay(r5, r7)
            if (r8 != r0) goto L5e
            return r0
        L5e:
            com.zjwh.android_wh_physicalfitness.mvi.sport.FaceContractActivity r8 = r7.this$0
            int r1 = com.zjwh.android_wh_physicalfitness.mvi.sport.FaceContractActivity.access$getRemainingTime$p(r8)
            int r1 = r1 + (-1)
            com.zjwh.android_wh_physicalfitness.mvi.sport.FaceContractActivity.access$setRemainingTime$p(r8, r1)
            goto L2e
        L6a:
            com.zjwh.android_wh_physicalfitness.mvi.sport.FaceContractActivity r8 = r7.this$0
            int r8 = com.zjwh.android_wh_physicalfitness.mvi.sport.FaceContractActivity.access$getRemainingTime$p(r8)
            if (r8 > 0) goto L8e
            com.zjwh.android_wh_physicalfitness.mvi.sport.FaceContractActivity r8 = r7.this$0
            boolean r8 = com.zjwh.android_wh_physicalfitness.mvi.sport.FaceContractActivity.access$isTimerRunning$p(r8)
            if (r8 == 0) goto L8e
            kotlinx.coroutines.MainCoroutineDispatcher r8 = kotlinx.coroutines.Dispatchers.getMain()
            com.zjwh.android_wh_physicalfitness.mvi.sport.FaceContractActivity$startFaceTimer$1$2 r3 = new com.zjwh.android_wh_physicalfitness.mvi.sport.FaceContractActivity$startFaceTimer$1$2
            com.zjwh.android_wh_physicalfitness.mvi.sport.FaceContractActivity r4 = r7.this$0
            r3.<init>(r4, r1)
            r7.label = r2
            java.lang.Object r8 = kotlinx.coroutines.BuildersKt.withContext(r8, r3, r7)
            if (r8 != r0) goto L8e
            return r0
        L8e:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.mvi.sport.FaceContractActivity$startFaceTimer$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((FaceContractActivity$startFaceTimer$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
