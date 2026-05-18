package com.zjwh.android_wh_physicalfitness.manager;

import com.zjwh.android_wh_physicalfitness.httpmanager.entity.HttpResult;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import java.net.SocketException;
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
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.manager.ObsClient$putObst$2", f = "ObsClient.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ObsClient$putObst$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Map<String, String> $actualSignedRequestHeaders;
    final /* synthetic */ byte[] $content;
    final /* synthetic */ String $contentType;
    final /* synthetic */ Function1<HttpResult.Error, Unit> $failure;
    final /* synthetic */ String $jsonUrl;
    final /* synthetic */ String $signedUrl;
    final /* synthetic */ Function1<String, Unit> $success;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ObsClient$putObst$2(Map<String, String> map, String str, byte[] bArr, String str2, Function1<? super String, Unit> function1, String str3, Function1<? super HttpResult.Error, Unit> function12, Continuation<? super ObsClient$putObst$2> continuation) {
        super(2, continuation);
        this.$actualSignedRequestHeaders = map;
        this.$signedUrl = str;
        this.$content = bArr;
        this.$contentType = str2;
        this.$success = function1;
        this.$jsonUrl = str3;
        this.$failure = function12;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new ObsClient$putObst$2(this.$actualSignedRequestHeaders, this.$signedUrl, this.$content, this.$contentType, this.$success, this.$jsonUrl, this.$failure, continuation);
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
            Response execute = new OkHttpClient.Builder().followRedirects(false).retryOnConnectionFailure(true).cache(null).build().newCall(builder.url(this.$signedUrl).put(RequestBody.Companion.create$default(RequestBody.INSTANCE, this.$content, MediaType.INSTANCE.get(this.$contentType), 0, 0, 6, (Object) null)).build()).execute();
            AppExtendKt.log("Status:" + execute.code());
            if (execute.isSuccessful()) {
                this.$success.invoke(this.$jsonUrl);
            }
            if (execute.body() != null) {
                ResponseBody body = execute.body();
                Intrinsics.checkNotNull(body);
                AppExtendKt.log("Content:" + body.string());
            }
            execute.close();
        } catch (SocketException e) {
            e.printStackTrace();
            this.$failure.invoke(new HttpResult.Error(e, e.getMessage(), 400));
        } catch (Exception e2) {
            e2.printStackTrace();
            this.$failure.invoke(new HttpResult.Error(e2, e2.getMessage(), 999));
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((ObsClient$putObst$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
