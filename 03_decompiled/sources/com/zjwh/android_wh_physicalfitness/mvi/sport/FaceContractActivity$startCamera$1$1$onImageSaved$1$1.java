package com.zjwh.android_wh_physicalfitness.mvi.sport;

import android.net.Uri;
import androidx.core.net.UriKt;
import java.io.File;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.mvi.sport.FaceContractActivity$startCamera$1$1$onImageSaved$1$1", f = "FaceContractActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nFaceContractActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FaceContractActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/sport/FaceContractActivity$startCamera$1$1$onImageSaved$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1457:1\n1#2:1458\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class FaceContractActivity$startCamera$1$1$onImageSaved$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Uri $it;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ FaceContractActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FaceContractActivity$startCamera$1$1$onImageSaved$1$1(Uri uri, FaceContractActivity faceContractActivity, Continuation<? super FaceContractActivity$startCamera$1$1$onImageSaved$1$1> continuation) {
        super(2, continuation);
        this.$it = uri;
        this.this$0 = faceContractActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        FaceContractActivity$startCamera$1$1$onImageSaved$1$1 faceContractActivity$startCamera$1$1$onImageSaved$1$1 = new FaceContractActivity$startCamera$1$1$onImageSaved$1$1(this.$it, this.this$0, continuation);
        faceContractActivity$startCamera$1$1$onImageSaved$1$1.L$0 = obj;
        return faceContractActivity$startCamera$1$1$onImageSaved$1$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        File handleContentUri;
        Unit unit;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        try {
            handleContentUri = UriKt.toFile(this.$it);
        } catch (IllegalArgumentException unused) {
            handleContentUri = this.this$0.handleContentUri(this.$it);
        }
        if (handleContentUri != null) {
            this.this$0.faceContract(handleContentUri);
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            this.this$0.contractFailed("人脸文件生成失败", FaceContractFailureReason.FACE_GENERATION_FAILED.getCode());
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((FaceContractActivity$startCamera$1$1$onImageSaved$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
