package com.zjwh.android_wh_physicalfitness.manager;

import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import java.io.File;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.manager.ObsClient$putObsFile$2", f = "ObsClient.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ObsClient$putObsFile$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Map<String, String> $actualSignedRequestHeaders;
    final /* synthetic */ File $file;
    final /* synthetic */ String $jsonUrl;
    final /* synthetic */ String $signedUrl;
    final /* synthetic */ Function1<Exception, Unit> $uploadError;
    final /* synthetic */ Function1<String, Unit> $uploadSuccess;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ObsClient$putObsFile$2(Map<String, String> map, String str, File file, Function1<? super String, Unit> function1, String str2, Function1<? super Exception, Unit> function12, Continuation<? super ObsClient$putObsFile$2> continuation) {
        super(2, continuation);
        this.$actualSignedRequestHeaders = map;
        this.$signedUrl = str;
        this.$file = file;
        this.$uploadSuccess = function1;
        this.$jsonUrl = str2;
        this.$uploadError = function12;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new ObsClient$putObsFile$2(this.$actualSignedRequestHeaders, this.$signedUrl, this.$file, this.$uploadSuccess, this.$jsonUrl, this.$uploadError, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        try {
            Request.Builder builder = new Request.Builder();
            for (Map.Entry<String, String> entry : this.$actualSignedRequestHeaders.entrySet()) {
                builder.header(entry.getKey(), entry.getValue());
            }
            Response execute = new OkHttpClient.Builder().followRedirects(false).retryOnConnectionFailure(false).cache(null).build().newCall(builder.url(this.$signedUrl).put(RequestBody.Companion.create$default(RequestBody.INSTANCE, this.$file, (MediaType) null, 1, (Object) null)).build()).execute();
            AppExtendKt.log("Status:" + execute.code());
            if (execute.isSuccessful()) {
                this.$uploadSuccess.invoke(this.$jsonUrl);
            }
            if (execute.body() != null) {
                ResponseBody body = execute.body();
                Intrinsics.checkNotNull(body);
                AppExtendKt.log("Content:" + body.string());
            }
            execute.close();
        } catch (Exception e) {
            e.printStackTrace();
            this.$uploadError.invoke(e);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((ObsClient$putObsFile$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
