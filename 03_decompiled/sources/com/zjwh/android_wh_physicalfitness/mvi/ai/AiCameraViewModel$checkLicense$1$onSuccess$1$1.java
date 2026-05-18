package com.zjwh.android_wh_physicalfitness.mvi.ai;

import android.content.Context;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.zjwh.android_wh_physicalfitness.entity.ai.CertificateEntity;
import com.zjwh.android_wh_physicalfitness.utils.AiCertificateUtils;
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
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.mvi.ai.AiCameraViewModel$checkLicense$1$onSuccess$1$1", f = "AiCameraViewModel.kt", i = {}, l = {MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class AiCameraViewModel$checkLicense$1$onSuccess$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ CertificateEntity $it;
    Object L$0;
    int label;
    final /* synthetic */ AiCameraViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiCameraViewModel$checkLicense$1$onSuccess$1$1(AiCameraViewModel aiCameraViewModel, CertificateEntity certificateEntity, Context context, Continuation<? super AiCameraViewModel$checkLicense$1$onSuccess$1$1> continuation) {
        super(2, continuation);
        this.this$0 = aiCameraViewModel;
        this.$it = certificateEntity;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new AiCameraViewModel$checkLicense$1$onSuccess$1$1(this.this$0, this.$it, this.$context, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        AiCameraViewModel aiCameraViewModel;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            AiCameraViewModel aiCameraViewModel2 = this.this$0;
            AiCertificateUtils aiCertificateUtils = AiCertificateUtils.INSTANCE;
            String file = this.$it.getFile();
            long endTime = this.$it.getEndTime();
            Context context = this.$context;
            this.L$0 = aiCameraViewModel2;
            this.label = 1;
            Object downCertificate = aiCertificateUtils.downCertificate(file, endTime, context, this);
            if (downCertificate == coroutine_suspended) {
                return coroutine_suspended;
            }
            aiCameraViewModel = aiCameraViewModel2;
            obj = downCertificate;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aiCameraViewModel = (AiCameraViewModel) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        aiCameraViewModel.setAiCertificate((String) obj);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((AiCameraViewModel$checkLicense$1$onSuccess$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
