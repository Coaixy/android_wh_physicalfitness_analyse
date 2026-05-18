package com.zjwh.android_wh_physicalfitness.manager;

import com.google.gson.JsonParser;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import java.io.InputStream;
import java.io.InputStreamReader;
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
import kotlinx.coroutines.CoroutineScope;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.manager.ObsClient$download$2", f = "ObsClient.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ObsClient$download$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Map<String, String> $actualSignedRequestHeaders;
    final /* synthetic */ Function1<JSONObject, Unit> $download;
    final /* synthetic */ String $signedUrl;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ObsClient$download$2(Map<String, String> map, String str, Function1<? super JSONObject, Unit> function1, Continuation<? super ObsClient$download$2> continuation) {
        super(2, continuation);
        this.$actualSignedRequestHeaders = map;
        this.$signedUrl = str;
        this.$download = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new ObsClient$download$2(this.$actualSignedRequestHeaders, this.$signedUrl, this.$download, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        ResponseBody body;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        Request.Builder builder = new Request.Builder();
        for (Map.Entry<String, String> entry : this.$actualSignedRequestHeaders.entrySet()) {
            builder.header(entry.getKey(), entry.getValue());
        }
        InputStream inputStream = null;
        Response execute = new OkHttpClient.Builder().followRedirects(false).retryOnConnectionFailure(false).cache(null).build().newCall(builder.url(this.$signedUrl).get().build()).execute();
        if (execute.body() != null && (body = execute.body()) != null) {
            inputStream = body.byteStream();
        }
        if (inputStream != null) {
            JSONObject jSONObject = new JSONObject(JsonParser.parseReader(new InputStreamReader(inputStream)).getAsJsonObject().toString());
            AppExtendKt.log("objectContent3 " + jSONObject);
            this.$download.invoke(jSONObject);
        }
        execute.close();
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((ObsClient$download$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
