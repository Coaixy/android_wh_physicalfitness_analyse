package com.zjwh.android_wh_physicalfitness.utils;

import android.content.Context;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.utils.AiCertificateUtils$saveCertificate$1", f = "AiCertificateUtils.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class AiCertificateUtils$saveCertificate$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ long $expirationTime;
    final /* synthetic */ String $str;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiCertificateUtils$saveCertificate$1(Context context, String str, long j, Continuation<? super AiCertificateUtils$saveCertificate$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$str = str;
        this.$expirationTime = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new AiCertificateUtils$saveCertificate$1(this.$context, this.$str, this.$expirationTime, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        AiCertificateUtils aiCertificateUtils = AiCertificateUtils.INSTANCE;
        File certificateDir = aiCertificateUtils.getCertificateDir(this.$context);
        try {
            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(certificateDir), "UTF-8");
            outputStreamWriter.write(this.$str);
            String absolutePath = certificateDir.getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
            aiCertificateUtils.setExpirationTime(absolutePath, this.$expirationTime);
            outputStreamWriter.close();
        } catch (Exception unused) {
            AppExtendKt.log("保存AI证书失败");
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((AiCertificateUtils$saveCertificate$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
