package com.zjwh.android_wh_physicalfitness.net;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.tencent.connect.share.QzonePublish;
import com.zjwh.android_wh_physicalfitness.entity.response.UploadVideoBean;
import com.zjwh.android_wh_physicalfitness.httpmanager.entity.BasicBean;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", "Lcom/zjwh/android_wh_physicalfitness/httpmanager/entity/BasicBean;", "Lcom/zjwh/android_wh_physicalfitness/entity/response/UploadVideoBean;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.net.DiscoveryApiManager$getUploadVideoFile$1", f = "DiscoveryApiManager.kt", i = {}, l = {MediaPlayer.MEDIA_PLAYER_OPTION_SET_FFMPEG_LOG_LEVEL}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class DiscoveryApiManager$getUploadVideoFile$1 extends SuspendLambda implements Function1<Continuation<? super BasicBean<UploadVideoBean>>, Object> {
    final /* synthetic */ File $thumbnailFile;
    final /* synthetic */ String $uploadBusinessType;
    final /* synthetic */ String $videoDuration;
    final /* synthetic */ File $videoFile;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoveryApiManager$getUploadVideoFile$1(File file, String str, File file2, String str2, Continuation<? super DiscoveryApiManager$getUploadVideoFile$1> continuation) {
        super(1, continuation);
        this.$videoFile = file;
        this.$uploadBusinessType = str;
        this.$thumbnailFile = file2;
        this.$videoDuration = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
        return new DiscoveryApiManager$getUploadVideoFile$1(this.$videoFile, this.$uploadBusinessType, this.$thumbnailFile, this.$videoDuration, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            RequestBody.Companion companion = RequestBody.INSTANCE;
            File file = this.$videoFile;
            MediaType.Companion companion2 = MediaType.INSTANCE;
            RequestBody create = companion.create(file, companion2.get("multipart/form-data"));
            MultipartBody.Part.Companion companion3 = MultipartBody.Part.INSTANCE;
            MultipartBody.Part createFormData = companion3.createFormData("videoFile", this.$videoFile.getName(), create);
            ArrayList arrayList = new ArrayList();
            arrayList.add(createFormData);
            HashMap hashMapOf = MapsKt.hashMapOf(TuplesKt.to("uploadBusinessType", companion.create(this.$uploadBusinessType, companion2.get("application/json;charset=utf-8"))));
            File file2 = this.$thumbnailFile;
            if (file2 != null) {
                String str = this.$videoDuration;
                arrayList.add(companion3.createFormData("thumbnailFile", file2.getName(), companion.create(file2, companion2.get("multipart/form-data"))));
                hashMapOf.put(QzonePublish.PUBLISH_TO_QZONE_VIDEO_DURATION, companion.create(str, companion2.get("application/json;charset=utf-8")));
            }
            DiscoveryServer discoveryServer = CommonServerManager.INSTANCE.getDiscoveryServer();
            this.label = 1;
            obj = discoveryServer.getUploadVideoFile(arrayList, hashMapOf, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }

    @Override // kotlin.jvm.functions.Function1
    @Nullable
    public final Object invoke(@Nullable Continuation<? super BasicBean<UploadVideoBean>> continuation) {
        return ((DiscoveryApiManager$getUploadVideoFile$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
