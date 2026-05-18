package com.zjwh.android_wh_physicalfitness.httpmanager.net;

import androidx.exifinterface.media.ExifInterface;
import com.zjwh.android_wh_physicalfitness.httpmanager.entity.DownloadState;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.channels.SendChannel;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", ExifInterface.GPS_DIRECTION_TRUE, "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.httpmanager.net.RequestManager$downloadFileAsync$1$job$1", f = "RequestManager.kt", i = {}, l = {407}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nRequestManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RequestManager.kt\ncom/zjwh/android_wh_physicalfitness/httpmanager/net/RequestManager$downloadFileAsync$1$job$1\n+ 2 RequestManager.kt\ncom/zjwh/android_wh_physicalfitness/httpmanager/net/RequestManager\n*L\n1#1,551:1\n447#2,19:552\n*S KotlinDebug\n*F\n+ 1 RequestManager.kt\ncom/zjwh/android_wh_physicalfitness/httpmanager/net/RequestManager$downloadFileAsync$1$job$1\n*L\n408#1:552,19\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class RequestManager$downloadFileAsync$1$job$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ProducerScope<DownloadState> $$this$callbackFlow;
    final /* synthetic */ File $destinationFile;
    final /* synthetic */ Function1<Continuation<? super ResponseBody>, Object> $requestServer;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public RequestManager$downloadFileAsync$1$job$1(Function1<? super Continuation<? super ResponseBody>, ? extends Object> function1, File file, ProducerScope<? super DownloadState> producerScope, Continuation<? super RequestManager$downloadFileAsync$1$job$1> continuation) {
        super(2, continuation);
        this.$requestServer = function1;
        this.$destinationFile = file;
        this.$$this$callbackFlow = producerScope;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new RequestManager$downloadFileAsync$1$job$1(this.$requestServer, this.$destinationFile, this.$$this$callbackFlow, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        ResponseBody responseBody;
        ProducerScope<DownloadState> producerScope;
        long contentLength;
        Ref.IntRef intRef;
        Ref.IntRef intRef2;
        FileOutputStream fileOutputStream;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Function1<Continuation<? super ResponseBody>, Object> function1 = this.$requestServer;
                    this.label = 1;
                    obj = function1.invoke(this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                responseBody = (ResponseBody) obj;
                RequestManager requestManager = RequestManager.INSTANCE;
                File file = this.$destinationFile;
                producerScope = this.$$this$callbackFlow;
                contentLength = responseBody.getContentLength();
                intRef = new Ref.IntRef();
                intRef2 = new Ref.IntRef();
                fileOutputStream = new FileOutputStream(file);
            } finally {
                SendChannel.DefaultImpls.close$default(this.$$this$callbackFlow, null, 1, null);
            }
        } catch (ApiException e) {
            this.$$this$callbackFlow.mo14trySendJP2dKIU(new DownloadState.Error(e));
        }
        try {
            InputStream byteStream = responseBody.byteStream();
            byte[] bArr = new byte[8192];
            int read = byteStream.read(bArr);
            while (read >= 0) {
                fileOutputStream.write(bArr, 0, read);
                intRef.element += read;
                read = byteStream.read(bArr);
                int i2 = (int) ((intRef.element * 100) / contentLength);
                if (i2 - intRef2.element > 0) {
                    producerScope.mo14trySendJP2dKIU(new DownloadState.InProgress(i2));
                    intRef2.element = i2;
                }
            }
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(fileOutputStream, null);
            this.$$this$callbackFlow.mo14trySendJP2dKIU(new DownloadState.Success(this.$destinationFile));
            return Unit.INSTANCE;
        } finally {
        }
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((RequestManager$downloadFileAsync$1$job$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
