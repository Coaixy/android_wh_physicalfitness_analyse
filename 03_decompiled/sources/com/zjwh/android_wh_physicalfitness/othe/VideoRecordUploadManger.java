package com.zjwh.android_wh_physicalfitness.othe;

import android.annotation.SuppressLint;
import androidx.camera.core.impl.LiveDataObservable;
import com.cdo.oaps.ad.Launcher;
import com.huawei.hms.actions.SearchIntents;
import com.zjwh.android_wh_physicalfitness.application.MyApplication;
import com.zjwh.android_wh_physicalfitness.entity.ai.VideoRecordEntity;
import com.zjwh.android_wh_physicalfitness.entity.room.VideoRecordDao;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.net.CommonApiManager;
import com.zjwh.android_wh_physicalfitness.utils.rundata.VideoRecordDatabase;
import java.io.File;
import java.util.HashSet;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0007J\u0010\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0007H\u0002J\u0010\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\fH\u0002J\u000e\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0019\u001a\u00020\fJ\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0019\u001a\u00020\fH\u0086@¢\u0006\u0002\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0007H\u0002J\u0010\u0010\u001f\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0007H\u0002J\"\u0010 \u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010!\u001a\u00020\u001b2\b\b\u0002\u0010\"\u001a\u00020\u001bH\u0003J\u000e\u0010#\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001e\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\f0\u000bj\b\u0012\u0004\u0012\u00020\f`\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u000e\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0010\u0010\u0011¨\u0006$"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/othe/VideoRecordUploadManger;", "", "()V", "scope", "Lkotlinx/coroutines/CoroutineScope;", "uploadSuccessListener", "Landroidx/camera/core/impl/LiveDataObservable;", "Lcom/zjwh/android_wh_physicalfitness/entity/ai/VideoRecordEntity;", "getUploadSuccessListener", "()Landroidx/camera/core/impl/LiveDataObservable;", "uploadingSet", "Ljava/util/HashSet;", "", "Lkotlin/collections/HashSet;", "videoDao", "Lcom/zjwh/android_wh_physicalfitness/entity/room/VideoRecordDao;", "getVideoDao", "()Lcom/zjwh/android_wh_physicalfitness/entity/room/VideoRecordDao;", "videoDao$delegate", "Lkotlin/Lazy;", "add", "", "recordEntity", "commitSever", Launcher.Method.DELETE_CALLBACK, "recordId", "isUploading", "", SearchIntents.EXTRA_QUERY, "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "update", "uploadAliOSS", "uploadComplete", "isUploadSuccess", "isDelete", "uploadRecord", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class VideoRecordUploadManger {

    @NotNull
    public static final VideoRecordUploadManger INSTANCE = new VideoRecordUploadManger();

    @SuppressLint({"RestrictedApi"})
    @NotNull
    private static final LiveDataObservable<VideoRecordEntity> uploadSuccessListener = new LiveDataObservable<>();

    /* renamed from: videoDao$delegate, reason: from kotlin metadata */
    @NotNull
    private static final Lazy videoDao = LazyKt.lazy(new Function0<VideoRecordDao>() { // from class: com.zjwh.android_wh_physicalfitness.othe.VideoRecordUploadManger$videoDao$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final VideoRecordDao invoke() {
            return VideoRecordDatabase.INSTANCE.getDatabase(MyApplication.INSTANCE.getMInstance()).videoRecordDao();
        }
    });

    @NotNull
    private static final CoroutineScope scope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null));

    @NotNull
    private static final HashSet<String> uploadingSet = new HashSet<>();

    private VideoRecordUploadManger() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void commitSever(final VideoRecordEntity recordEntity) {
        FlowKt.launchIn(CommonApiManager.INSTANCE.upLoadAiSportDataUrl(recordEntity.getRecordId(), recordEntity.getRemotePath(), new HttpCallback<String>() { // from class: com.zjwh.android_wh_physicalfitness.othe.VideoRecordUploadManger$commitSever$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
                VideoRecordUploadManger.uploadComplete$default(VideoRecordUploadManger.INSTANCE, VideoRecordEntity.this, false, false, 4, null);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                HttpCallback.DefaultImpls.onFinished(this);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable String result) {
                VideoRecordUploadManger.uploadComplete$default(VideoRecordUploadManger.INSTANCE, VideoRecordEntity.this, true, false, 4, null);
            }
        }), scope);
    }

    private final void delete(String recordId) {
        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new VideoRecordUploadManger$delete$1(recordId, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final VideoRecordDao getVideoDao() {
        return (VideoRecordDao) videoDao.getValue();
    }

    private final void update(VideoRecordEntity recordEntity) {
        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new VideoRecordUploadManger$update$1(recordEntity, null), 3, null);
    }

    private final void uploadAliOSS(VideoRecordEntity recordEntity) {
        File file = new File(recordEntity.getLocalPath());
        if (file.exists()) {
            BuildersKt__Builders_commonKt.launch$default(scope, null, null, new VideoRecordUploadManger$uploadAliOSS$1(file, recordEntity, null), 3, null);
        } else {
            uploadComplete(recordEntity, false, true);
        }
    }

    @SuppressLint({"RestrictedApi"})
    private final void uploadComplete(VideoRecordEntity recordEntity, boolean isUploadSuccess, boolean isDelete) {
        uploadingSet.remove(recordEntity.getRecordId());
        if (isDelete) {
            recordEntity.setLocalPath("");
            delete(recordEntity.getRecordId());
        } else if (isUploadSuccess) {
            delete(recordEntity.getRecordId());
        } else {
            update(recordEntity);
        }
        recordEntity.setUploadSuccess(!isDelete && isUploadSuccess);
        uploadSuccessListener.postValue(recordEntity);
        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new VideoRecordUploadManger$uploadComplete$1(recordEntity, null), 3, null);
    }

    public static /* synthetic */ void uploadComplete$default(VideoRecordUploadManger videoRecordUploadManger, VideoRecordEntity videoRecordEntity, boolean z, boolean z2, int i, Object obj) {
        if ((i & 4) != 0) {
            z2 = false;
        }
        videoRecordUploadManger.uploadComplete(videoRecordEntity, z, z2);
    }

    public final void add(@NotNull VideoRecordEntity recordEntity) {
        Intrinsics.checkNotNullParameter(recordEntity, "recordEntity");
        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new VideoRecordUploadManger$add$1(recordEntity, null), 3, null);
    }

    @NotNull
    public final LiveDataObservable<VideoRecordEntity> getUploadSuccessListener() {
        return uploadSuccessListener;
    }

    public final boolean isUploading(@NotNull String recordId) {
        Intrinsics.checkNotNullParameter(recordId, "recordId");
        return uploadingSet.contains(recordId);
    }

    @Nullable
    public final Object query(@NotNull String str, @NotNull Continuation<? super VideoRecordEntity> continuation) {
        return BuildersKt.withContext(Dispatchers.getDefault(), new VideoRecordUploadManger$query$2(str, null), continuation);
    }

    public final void uploadRecord(@NotNull VideoRecordEntity recordEntity) {
        Intrinsics.checkNotNullParameter(recordEntity, "recordEntity");
        uploadingSet.add(recordEntity.getRecordId());
        if (recordEntity.getRemotePath().length() > 0) {
            commitSever(recordEntity);
        } else {
            uploadAliOSS(recordEntity);
        }
    }
}
