package com.zjwh.android_wh_physicalfitness.mvi.run.mode;

import android.app.Activity;
import android.content.Context;
import androidx.collection.ArrayMap;
import androidx.lifecycle.ViewModelKt;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.huawei.hms.ads.jsb.constant.Constant;
import com.tencent.smtt.sdk.TbsListener;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.common.BasePImpl;
import com.zjwh.android_wh_physicalfitness.entity.GetDrawChanceBean;
import com.zjwh.android_wh_physicalfitness.entity.UploadFormatEntity;
import com.zjwh.android_wh_physicalfitness.entity.rundata.RunDataEntity;
import com.zjwh.android_wh_physicalfitness.httpmanager.entity.HttpResult;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.mvi.run.mode.UploadRecordContract;
import com.zjwh.android_wh_physicalfitness.net.CommonApiManager;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.utils.DateUtil;
import com.zjwh.android_wh_physicalfitness.utils.DbUtils;
import com.zjwh.android_wh_physicalfitness.utils.DeepKnowUtils;
import com.zjwh.android_wh_physicalfitness.utils.HttpUtil;
import com.zjwh.android_wh_physicalfitness.utils.SafeAsyncTask;
import com.zjwh.android_wh_physicalfitness.utils.Utils;
import com.zjwh.android_wh_physicalfitness.utils.rundata.RunDataUploadManger;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.FlowKt;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;

@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00012\u00020\u0003B\u0017\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\b\u0010\u0014\u001a\u00020\u0015H\u0002J\b\u0010\u0016\u001a\u00020\u0015H\u0016J\b\u0010\u0017\u001a\u00020\tH\u0016J\b\u0010\u0018\u001a\u00020\u0015H\u0002J\b\u0010\u0019\u001a\u00020\u0015H\u0002J$\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J\b\u0010 \u001a\u00020\u001fH\u0016J*\u0010!\u001a\u00020\u00152\u0006\u0010\"\u001a\u00020\u001c2\b\u0010#\u001a\u0004\u0018\u00010\u001c2\u0006\u0010$\u001a\u00020\u000f2\u0006\u0010%\u001a\u00020&H\u0002J\b\u0010'\u001a\u00020\u0015H\u0002J\u0010\u0010(\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u0006H\u0002J\b\u0010)\u001a\u00020\u0015H\u0016J\b\u0010*\u001a\u00020\u0015H\u0016J\u0010\u0010+\u001a\u00020\u00152\u0006\u0010,\u001a\u00020-H\u0002J\u0006\u0010.\u001a\u00020\u0015J\u001a\u0010/\u001a\u00020\u00152\b\u00100\u001a\u0004\u0018\u00010\u00132\u0006\u00101\u001a\u00020\u000fH\u0016J\u0018\u00102\u001a\u00020\u00152\u0006\u00103\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\n\"\u0004\b\u000b\u0010\fR\u000e\u0010\r\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00064"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/run/mode/UploadRecordPImpl;", "Lcom/zjwh/android_wh_physicalfitness/common/BasePImpl;", "Lcom/zjwh/android_wh_physicalfitness/mvi/run/mode/UploadRecordContract$IView;", "Lcom/zjwh/android_wh_physicalfitness/mvi/run/mode/UploadRecordContract$IPresenter;", "view", "context", "Landroid/content/Context;", "(Lcom/zjwh/android_wh_physicalfitness/mvi/run/mode/UploadRecordContract$IView;Landroid/content/Context;)V", "isSessionIdPause", "", "()Z", "setSessionIdPause", "(Z)V", "mContext", "mFlag", "", "Ljava/lang/Long;", "mOnUpload", "mUploadFormatEntity", "Lcom/zjwh/android_wh_physicalfitness/entity/UploadFormatEntity;", "emitSenseData", "", "finish", "getComplete", "getEmitSenseData", "getFaceRecord", "getGt3RequestMap", "", "", Constant.MAP_KEY_UUID, "uId", "", "getStatus", "getUploadObsError", "errorMessage", "errorCode", "startTime", "runDataEntity", "Lcom/zjwh/android_wh_physicalfitness/entity/rundata/RunDataEntity;", "handleRecord", "initGt3Utils", "onConfigurationChanged", "onDestroy", "upload", TtmlNode.TAG_BODY, "Lokhttp3/RequestBody;", "uploadObs", "uploadRecord", "uploadFormatEntity", "flag", "uploadSing", "originalSign", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class UploadRecordPImpl extends BasePImpl<UploadRecordContract.IView> implements UploadRecordContract.IPresenter {
    private boolean isSessionIdPause;

    @NotNull
    private final Context mContext;

    @Nullable
    private Long mFlag;
    private boolean mOnUpload;

    @Nullable
    private UploadFormatEntity mUploadFormatEntity;

    /* JADX WARN: Multi-variable type inference failed */
    public UploadRecordPImpl(@Nullable UploadRecordContract.IView iView, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.isSessionIdPause = true;
        this.mView = iView;
        this.mContext = context;
        initGt3Utils(context);
    }

    private final void emitSenseData() {
        FlowKt.launchIn(CommonApiManager.INSTANCE.getSystemTime(new HttpCallback<Long>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.mode.UploadRecordPImpl$emitSenseData$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
                Object obj;
                Object obj2;
                Context context;
                Context context2;
                UploadFormatEntity uploadFormatEntity;
                Long l;
                obj = ((BasePImpl) UploadRecordPImpl.this).mView;
                if (obj != null) {
                    obj2 = ((BasePImpl) UploadRecordPImpl.this).mView;
                    UploadRecordContract.IView iView = (UploadRecordContract.IView) obj2;
                    if (iView != null) {
                        context = UploadRecordPImpl.this.mContext;
                        String string = context.getString(R.string.title_due_run_failure);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        context2 = UploadRecordPImpl.this.mContext;
                        String string2 = context2.getString(R.string.msg_record_exception);
                        uploadFormatEntity = UploadRecordPImpl.this.mUploadFormatEntity;
                        Intrinsics.checkNotNull(uploadFormatEntity);
                        l = UploadRecordPImpl.this.mFlag;
                        Intrinsics.checkNotNull(l);
                        iView.uploadFailed(string, string2, uploadFormatEntity, l.longValue());
                    }
                }
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable Long result) {
                Object obj;
                Object obj2;
                UploadFormatEntity uploadFormatEntity;
                UploadFormatEntity uploadFormatEntity2;
                if (result != null) {
                    if (TimeUnit.MILLISECONDS.toMinutes(Math.abs(System.currentTimeMillis() - result.longValue())) > 5) {
                        obj = ((BasePImpl) UploadRecordPImpl.this).mView;
                        if (obj != null) {
                            obj2 = ((BasePImpl) UploadRecordPImpl.this).mView;
                            Intrinsics.checkNotNull(obj2);
                            ((UploadRecordContract.IView) obj2).showHandleNetworkTime();
                            return;
                        }
                        return;
                    }
                    uploadFormatEntity = UploadRecordPImpl.this.mUploadFormatEntity;
                    AppExtendKt.log("查看模式" + (uploadFormatEntity != null ? Integer.valueOf(uploadFormatEntity.getSportType()) : null));
                    uploadFormatEntity2 = UploadRecordPImpl.this.mUploadFormatEntity;
                    Intrinsics.checkNotNull(uploadFormatEntity2);
                    if (uploadFormatEntity2.getSportType() == 5) {
                        UploadRecordPImpl.this.handleRecord();
                    } else {
                        UploadRecordPImpl.this.uploadObs();
                    }
                }
            }
        }), ViewModelKt.getViewModelScope(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void getEmitSenseData() {
        DeepKnowUtils.INSTANCE.emitSenseData(new Function2<String, Integer, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.mode.UploadRecordPImpl$getEmitSenseData$1
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(String str, Integer num) {
                invoke(str, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(@Nullable String str, int i) {
                UploadFormatEntity uploadFormatEntity;
                UploadFormatEntity uploadFormatEntity2;
                uploadFormatEntity = UploadRecordPImpl.this.mUploadFormatEntity;
                if (uploadFormatEntity != null) {
                    uploadFormatEntity.setGeeToken(str);
                }
                uploadFormatEntity2 = UploadRecordPImpl.this.mUploadFormatEntity;
                if (uploadFormatEntity2 != null) {
                    uploadFormatEntity2.setErrorCode(i);
                }
                UploadRecordPImpl.this.setSessionIdPause(false);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void getFaceRecord() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new UploadRecordPImpl$getFaceRecord$1(this, null), 2, null);
    }

    private final Map<String, String> getGt3RequestMap(String uuid, int uId) {
        ArrayMap arrayMap = new ArrayMap();
        arrayMap.put(Constant.MAP_KEY_UUID, uuid);
        arrayMap.put("uid", String.valueOf(uId));
        arrayMap.put("osType", "0");
        return arrayMap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void getUploadObsError(String errorMessage, String errorCode, long startTime, final RunDataEntity runDataEntity) {
        FlowKt.launchIn(CommonApiManager.INSTANCE.getUploadObsError(errorMessage, errorCode, startTime, runDataEntity, new HttpCallback<String>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.mode.UploadRecordPImpl$getUploadObsError$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
                Object obj;
                Context context;
                UploadFormatEntity uploadFormatEntity;
                Long l;
                obj = ((BasePImpl) UploadRecordPImpl.this).mView;
                UploadRecordContract.IView iView = (UploadRecordContract.IView) obj;
                if (iView != null) {
                    context = UploadRecordPImpl.this.mContext;
                    String string = context.getString(R.string.title_due_run_failure);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    Intrinsics.checkNotNull(message);
                    uploadFormatEntity = UploadRecordPImpl.this.mUploadFormatEntity;
                    Intrinsics.checkNotNull(uploadFormatEntity);
                    l = UploadRecordPImpl.this.mFlag;
                    Intrinsics.checkNotNull(l);
                    iView.uploadFailed(string, message, uploadFormatEntity, l.longValue());
                }
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                UploadRecordPImpl.this.mOnUpload = false;
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable String result) {
                Object obj;
                Context context;
                UploadFormatEntity uploadFormatEntity;
                Long l;
                obj = ((BasePImpl) UploadRecordPImpl.this).mView;
                UploadRecordContract.IView iView = (UploadRecordContract.IView) obj;
                if (iView != null) {
                    context = UploadRecordPImpl.this.mContext;
                    String string = context.getString(R.string.title_due_run_failure);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    uploadFormatEntity = UploadRecordPImpl.this.mUploadFormatEntity;
                    Intrinsics.checkNotNull(uploadFormatEntity);
                    l = UploadRecordPImpl.this.mFlag;
                    Intrinsics.checkNotNull(l);
                    iView.uploadFailed(string, "跑步成绩上传失败", uploadFormatEntity, l.longValue());
                }
                runDataEntity.setUploadSuccess(true);
                RunDataUploadManger.INSTANCE.update(runDataEntity);
            }
        }), ViewModelKt.getViewModelScope(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleRecord() {
        new SafeAsyncTask<RequestBody>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.mode.UploadRecordPImpl$handleRecord$1
            @Override // com.zjwh.android_wh_physicalfitness.utils.SafeAsyncTask
            public void onException(@NotNull Exception e) throws RuntimeException {
                Object obj;
                Context context;
                Context context2;
                UploadFormatEntity uploadFormatEntity;
                Long l;
                Intrinsics.checkNotNullParameter(e, "e");
                super.onException(e);
                obj = ((BasePImpl) UploadRecordPImpl.this).mView;
                UploadRecordContract.IView iView = (UploadRecordContract.IView) obj;
                if (iView != null) {
                    context = UploadRecordPImpl.this.mContext;
                    String string = context.getString(R.string.title_due_run_failure);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    context2 = UploadRecordPImpl.this.mContext;
                    String string2 = context2.getString(R.string.msg_record_exception);
                    uploadFormatEntity = UploadRecordPImpl.this.mUploadFormatEntity;
                    Intrinsics.checkNotNull(uploadFormatEntity);
                    l = UploadRecordPImpl.this.mFlag;
                    Intrinsics.checkNotNull(l);
                    iView.uploadFailed(string, string2, uploadFormatEntity, l.longValue());
                }
            }

            @Override // com.zjwh.android_wh_physicalfitness.utils.SafeAsyncTask
            public void onPreExecute() throws Exception {
                super.onPreExecute();
            }

            @Override // com.zjwh.android_wh_physicalfitness.utils.SafeAsyncTask
            public void onThrowable(@NotNull Throwable t) throws RuntimeException {
                Object obj;
                Context context;
                Context context2;
                UploadFormatEntity uploadFormatEntity;
                Long l;
                Intrinsics.checkNotNullParameter(t, "t");
                super.onThrowable(t);
                obj = ((BasePImpl) UploadRecordPImpl.this).mView;
                UploadRecordContract.IView iView = (UploadRecordContract.IView) obj;
                if (iView != null) {
                    context = UploadRecordPImpl.this.mContext;
                    String string = context.getString(R.string.title_due_run_failure);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    context2 = UploadRecordPImpl.this.mContext;
                    String string2 = context2.getString(R.string.msg_record_exception);
                    uploadFormatEntity = UploadRecordPImpl.this.mUploadFormatEntity;
                    Intrinsics.checkNotNull(uploadFormatEntity);
                    l = UploadRecordPImpl.this.mFlag;
                    Intrinsics.checkNotNull(l);
                    iView.uploadFailed(string, string2, uploadFormatEntity, l.longValue());
                }
            }

            @Override // java.util.concurrent.Callable
            @NotNull
            public RequestBody call() throws Exception {
                UploadFormatEntity uploadFormatEntity;
                UploadFormatEntity uploadFormatEntity2;
                UploadFormatEntity uploadFormatEntity3;
                UploadFormatEntity uploadFormatEntity4;
                UploadFormatEntity uploadFormatEntity5;
                uploadFormatEntity = UploadRecordPImpl.this.mUploadFormatEntity;
                AppExtendKt.log("查看" + uploadFormatEntity);
                uploadFormatEntity2 = UploadRecordPImpl.this.mUploadFormatEntity;
                Intrinsics.checkNotNull(uploadFormatEntity2);
                if (uploadFormatEntity2.getSportType() == 5) {
                    RequestBody.Companion companion = RequestBody.INSTANCE;
                    uploadFormatEntity5 = UploadRecordPImpl.this.mUploadFormatEntity;
                    String signExerciseRunRecord = HttpUtil.signExerciseRunRecord(uploadFormatEntity5);
                    Intrinsics.checkNotNullExpressionValue(signExerciseRunRecord, "signExerciseRunRecord(...)");
                    return companion.create(signExerciseRunRecord, MediaType.INSTANCE.get("application/json;charset=utf-8"));
                }
                RequestBody.Companion companion2 = RequestBody.INSTANCE;
                uploadFormatEntity3 = UploadRecordPImpl.this.mUploadFormatEntity;
                uploadFormatEntity4 = UploadRecordPImpl.this.mUploadFormatEntity;
                Intrinsics.checkNotNull(uploadFormatEntity4);
                String signRunRecord = HttpUtil.signRunRecord(uploadFormatEntity3, uploadFormatEntity4.getSportType() == 3);
                Intrinsics.checkNotNullExpressionValue(signRunRecord, "signRunRecord(...)");
                return companion2.create(signRunRecord, MediaType.INSTANCE.get("application/json;charset=utf-8"));
            }

            @Override // com.zjwh.android_wh_physicalfitness.utils.SafeAsyncTask
            public void onSuccess(@NotNull RequestBody body) throws Exception {
                UploadFormatEntity uploadFormatEntity;
                Intrinsics.checkNotNullParameter(body, "body");
                super.onSuccess((UploadRecordPImpl$handleRecord$1) body);
                AppExtendKt.log("查看" + body);
                uploadFormatEntity = UploadRecordPImpl.this.mUploadFormatEntity;
                Intrinsics.checkNotNull(uploadFormatEntity);
                if (uploadFormatEntity.getSportType() != 5) {
                    UploadRecordPImpl.this.upload(body);
                } else {
                    UploadRecordPImpl.this.upload(body);
                }
            }
        }.execute();
    }

    private final void initGt3Utils(Context context) {
        emitSenseData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void upload(RequestBody body) {
        CommonApiManager commonApiManager = CommonApiManager.INSTANCE;
        UploadFormatEntity uploadFormatEntity = this.mUploadFormatEntity;
        Intrinsics.checkNotNull(uploadFormatEntity);
        FlowKt.launchIn(commonApiManager.getSaveSportRecord(body, uploadFormatEntity.getSportType(), new HttpCallback<GetDrawChanceBean>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.mode.UploadRecordPImpl$upload$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
                Object obj;
                UploadFormatEntity uploadFormatEntity2;
                UploadFormatEntity uploadFormatEntity3;
                UploadFormatEntity uploadFormatEntity4;
                Context context;
                UploadFormatEntity uploadFormatEntity5;
                Long l;
                obj = ((BasePImpl) UploadRecordPImpl.this).mView;
                UploadRecordContract.IView iView = (UploadRecordContract.IView) obj;
                if (iView != null) {
                    context = UploadRecordPImpl.this.mContext;
                    String string = context.getString(R.string.title_due_run_failure);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    Intrinsics.checkNotNull(message);
                    uploadFormatEntity5 = UploadRecordPImpl.this.mUploadFormatEntity;
                    Intrinsics.checkNotNull(uploadFormatEntity5);
                    l = UploadRecordPImpl.this.mFlag;
                    Intrinsics.checkNotNull(l);
                    iView.uploadFailed(string, message, uploadFormatEntity5, l.longValue());
                }
                if (message != null) {
                    UploadRecordPImpl uploadRecordPImpl = UploadRecordPImpl.this;
                    if (Intrinsics.areEqual(message, "验证签名失败")) {
                        uploadFormatEntity2 = uploadRecordPImpl.mUploadFormatEntity;
                        uploadFormatEntity3 = uploadRecordPImpl.mUploadFormatEntity;
                        Intrinsics.checkNotNull(uploadFormatEntity3);
                        String signRunRecord2 = HttpUtil.signRunRecord2(uploadFormatEntity2, uploadFormatEntity3.getSportType() == 3);
                        Intrinsics.checkNotNullExpressionValue(signRunRecord2, "signRunRecord2(...)");
                        uploadFormatEntity4 = uploadRecordPImpl.mUploadFormatEntity;
                        Intrinsics.checkNotNull(uploadFormatEntity4);
                        String uuid = uploadFormatEntity4.getUuid();
                        Intrinsics.checkNotNullExpressionValue(uuid, "getUuid(...)");
                        uploadRecordPImpl.uploadSing(signRunRecord2, uuid);
                    }
                }
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                UploadRecordPImpl.this.mOnUpload = false;
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable final GetDrawChanceBean result) {
                Context context;
                UploadFormatEntity uploadFormatEntity2;
                Long l;
                Object obj;
                UploadFormatEntity uploadFormatEntity3;
                UploadFormatEntity uploadFormatEntity4;
                UploadFormatEntity uploadFormatEntity5;
                Long l2;
                UploadFormatEntity uploadFormatEntity6;
                Long l3;
                Long l4;
                context = UploadRecordPImpl.this.mContext;
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                if (((Activity) context).isFinishing()) {
                    return;
                }
                uploadFormatEntity2 = UploadRecordPImpl.this.mUploadFormatEntity;
                Intrinsics.checkNotNull(uploadFormatEntity2);
                if (uploadFormatEntity2.getSportType() == 5) {
                    l4 = UploadRecordPImpl.this.mFlag;
                    Intrinsics.checkNotNull(l4);
                    DbUtils.removeSportRecordV2(l4.longValue());
                } else {
                    l = UploadRecordPImpl.this.mFlag;
                    Intrinsics.checkNotNull(l);
                    DbUtils.removeSportRecord(l.longValue());
                }
                obj = ((BasePImpl) UploadRecordPImpl.this).mView;
                UploadRecordContract.IView iView = (UploadRecordContract.IView) obj;
                if (iView != null) {
                    iView.uploadSuccess(result);
                }
                if (result != null) {
                    final UploadRecordPImpl uploadRecordPImpl = UploadRecordPImpl.this;
                    DateUtil dateUtil = DateUtil.INSTANCE;
                    uploadFormatEntity3 = uploadRecordPImpl.mUploadFormatEntity;
                    Intrinsics.checkNotNull(uploadFormatEntity3);
                    String dateFormat = dateUtil.dateFormat(DateUtil.FORMAT_TYPE_YMDH, uploadFormatEntity3.getStartTime());
                    uploadFormatEntity4 = uploadRecordPImpl.mUploadFormatEntity;
                    if (uploadFormatEntity4 != null) {
                        uploadFormatEntity4.setComplete(result.isCompleted());
                    }
                    uploadFormatEntity5 = uploadRecordPImpl.mUploadFormatEntity;
                    Intrinsics.checkNotNull(uploadFormatEntity5);
                    if (uploadFormatEntity5.getSportType() == 5) {
                        RunDataUploadManger runDataUploadManger = RunDataUploadManger.INSTANCE;
                        l3 = uploadRecordPImpl.mFlag;
                        Intrinsics.checkNotNull(l3);
                        long longValue = l3.longValue();
                        int rrid = result.getRrid();
                        StringBuilder sb = new StringBuilder();
                        sb.append(rrid);
                        runDataUploadManger.updateUUid(dateFormat, longValue, sb.toString());
                    } else {
                        RunDataUploadManger runDataUploadManger2 = RunDataUploadManger.INSTANCE;
                        l2 = uploadRecordPImpl.mFlag;
                        Intrinsics.checkNotNull(l2);
                        long longValue2 = l2.longValue();
                        int rrid2 = result.getRrid();
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(rrid2);
                        runDataUploadManger2.updateRRid(longValue2, sb2.toString());
                    }
                    uploadFormatEntity6 = uploadRecordPImpl.mUploadFormatEntity;
                    Intrinsics.checkNotNull(uploadFormatEntity6);
                    if (uploadFormatEntity6.getSportType() == 5) {
                        final int i = 10;
                        CommonApiManager.INSTANCE.getEmitSenseData(new Function2<String, Integer, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.mode.UploadRecordPImpl$upload$1$onSuccess$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(String str, Integer num) {
                                invoke(str, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(@Nullable String str, int i2) {
                                try {
                                    CommonApiManager commonApiManager2 = CommonApiManager.INSTANCE;
                                    if (str == null) {
                                        str = "";
                                    }
                                    String str2 = str;
                                    FlowKt.launchIn(commonApiManager2.getKeepReceipt(str2, i, GetDrawChanceBean.this.getRrid(), GetDrawChanceBean.this.getUuid(), i2), ViewModelKt.getViewModelScope(uploadRecordPImpl));
                                } catch (JSONException e) {
                                    e.printStackTrace();
                                }
                            }
                        });
                    }
                }
            }
        }), ViewModelKt.getViewModelScope(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void uploadSing(String originalSign, String uuid) {
        FlowKt.launchIn(CommonApiManager.INSTANCE.getUploadSing(originalSign, uuid, new HttpCallback<String>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.mode.UploadRecordPImpl$uploadSing$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable String result) {
            }
        }), ViewModelKt.getViewModelScope(this));
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.run.mode.UploadRecordContract.IPresenter
    public void finish() {
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.run.mode.UploadRecordContract.IPresenter
    public boolean getComplete() {
        UploadFormatEntity uploadFormatEntity = this.mUploadFormatEntity;
        if (uploadFormatEntity != null) {
            return uploadFormatEntity.getComplete();
        }
        return false;
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.run.mode.UploadRecordContract.IPresenter
    public int getStatus() {
        UploadFormatEntity uploadFormatEntity = this.mUploadFormatEntity;
        if (uploadFormatEntity != null) {
            return uploadFormatEntity.getStatus();
        }
        return 0;
    }

    /* renamed from: isSessionIdPause, reason: from getter */
    public final boolean getIsSessionIdPause() {
        return this.isSessionIdPause;
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.run.mode.UploadRecordContract.IPresenter
    public void onConfigurationChanged() {
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BasePImpl, com.zjwh.android_wh_physicalfitness.common.IBasePresenter
    public void onDestroy() {
        super.onDestroy();
    }

    public final void setSessionIdPause(boolean z) {
        this.isSessionIdPause = z;
    }

    public final void uploadObs() {
        DateUtil dateUtil = DateUtil.INSTANCE;
        UploadFormatEntity uploadFormatEntity = this.mUploadFormatEntity;
        Intrinsics.checkNotNull(uploadFormatEntity);
        String dateFormat = dateUtil.dateFormat(DateUtil.FORMAT_TYPE_YMDH, uploadFormatEntity.getStartTime());
        RunDataUploadManger runDataUploadManger = RunDataUploadManger.INSTANCE;
        UploadFormatEntity uploadFormatEntity2 = this.mUploadFormatEntity;
        Intrinsics.checkNotNull(uploadFormatEntity2);
        String uuid = uploadFormatEntity2.getUuid();
        Intrinsics.checkNotNullExpressionValue(uuid, "getUuid(...)");
        UploadFormatEntity uploadFormatEntity3 = this.mUploadFormatEntity;
        Intrinsics.checkNotNull(uploadFormatEntity3);
        runDataUploadManger.updateUUidV2(dateFormat, uuid, String.valueOf(uploadFormatEntity3.getUid()), new Function1<String, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.mode.UploadRecordPImpl$uploadObs$1

            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
            @DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.mvi.run.mode.UploadRecordPImpl$uploadObs$1$1", f = "UploadRecordPImpl.kt", i = {}, l = {TbsListener.ErrorCode.HOST_CONTEXT_IS_NULL}, m = "invokeSuspend", n = {}, s = {})
            /* renamed from: com.zjwh.android_wh_physicalfitness.mvi.run.mode.UploadRecordPImpl$uploadObs$1$1, reason: invalid class name */
            public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                final /* synthetic */ Ref.LongRef $countTime;
                int label;
                final /* synthetic */ UploadRecordPImpl this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(UploadRecordPImpl uploadRecordPImpl, Ref.LongRef longRef, Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                    this.this$0 = uploadRecordPImpl;
                    this.$countTime = longRef;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                    return new AnonymousClass1(this.this$0, this.$countTime, continuation);
                }

                /* JADX WARN: Removed duplicated region for block: B:13:0x0047  */
                /* JADX WARN: Removed duplicated region for block: B:15:0x0040  */
                /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
                /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0033 -> B:5:0x0036). Please report as a decompilation issue!!! */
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
                        r2 = 1
                        if (r1 == 0) goto L17
                        if (r1 != r2) goto Lf
                        kotlin.ResultKt.throwOnFailure(r8)
                        goto L36
                    Lf:
                        java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                        java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                        r8.<init>(r0)
                        throw r8
                    L17:
                        kotlin.ResultKt.throwOnFailure(r8)
                    L1a:
                        com.zjwh.android_wh_physicalfitness.mvi.run.mode.UploadRecordPImpl r8 = r7.this$0
                        boolean r8 = r8.getIsSessionIdPause()
                        if (r8 == 0) goto L47
                        kotlin.jvm.internal.Ref$LongRef r8 = r7.$countTime
                        long r3 = r8.element
                        r5 = 1
                        long r3 = r3 + r5
                        r8.element = r3
                        r7.label = r2
                        r3 = 200(0xc8, double:9.9E-322)
                        java.lang.Object r8 = kotlinx.coroutines.DelayKt.delay(r3, r7)
                        if (r8 != r0) goto L36
                        return r0
                    L36:
                        kotlin.jvm.internal.Ref$LongRef r8 = r7.$countTime
                        long r3 = r8.element
                        r5 = 100
                        int r8 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                        if (r8 != 0) goto L1a
                        com.zjwh.android_wh_physicalfitness.mvi.run.mode.UploadRecordPImpl r8 = r7.this$0
                        r1 = 0
                        r8.setSessionIdPause(r1)
                        goto L1a
                    L47:
                        com.zjwh.android_wh_physicalfitness.mvi.run.mode.UploadRecordPImpl r8 = r7.this$0
                        com.zjwh.android_wh_physicalfitness.mvi.run.mode.UploadRecordPImpl.access$getFaceRecord(r8)
                        com.zjwh.android_wh_physicalfitness.mvi.run.mode.UploadRecordPImpl r8 = r7.this$0
                        com.zjwh.android_wh_physicalfitness.mvi.run.mode.UploadRecordPImpl.access$handleRecord(r8)
                        kotlin.Unit r8 = kotlin.Unit.INSTANCE
                        return r8
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.mvi.run.mode.UploadRecordPImpl$uploadObs$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
                }

                @Override // kotlin.jvm.functions.Function2
                @Nullable
                public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
                    return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                invoke2(str);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull String it) {
                Intrinsics.checkNotNullParameter(it, "it");
                Ref.LongRef longRef = new Ref.LongRef();
                UploadRecordPImpl.this.getEmitSenseData();
                BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(UploadRecordPImpl.this), null, null, new AnonymousClass1(UploadRecordPImpl.this, longRef, null), 3, null);
            }
        }, new Function2<HttpResult.Error, RunDataEntity, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.mode.UploadRecordPImpl$uploadObs$2
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(HttpResult.Error error, RunDataEntity runDataEntity) {
                invoke2(error, runDataEntity);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull HttpResult.Error ex, @Nullable RunDataEntity runDataEntity) {
                UploadFormatEntity uploadFormatEntity4;
                Object obj;
                Context context;
                Context context2;
                UploadFormatEntity uploadFormatEntity5;
                Long l;
                Intrinsics.checkNotNullParameter(ex, "ex");
                if (runDataEntity != null) {
                    UploadRecordPImpl uploadRecordPImpl = UploadRecordPImpl.this;
                    String message = ex.getException().getMessage();
                    if (message == null) {
                        message = "";
                    }
                    String valueOf = String.valueOf(ex.getErrorCode());
                    uploadFormatEntity4 = UploadRecordPImpl.this.mUploadFormatEntity;
                    Intrinsics.checkNotNull(uploadFormatEntity4);
                    uploadRecordPImpl.getUploadObsError(message, valueOf, uploadFormatEntity4.getStartTime(), runDataEntity);
                    return;
                }
                obj = ((BasePImpl) UploadRecordPImpl.this).mView;
                UploadRecordContract.IView iView = (UploadRecordContract.IView) obj;
                if (iView != null) {
                    context = UploadRecordPImpl.this.mContext;
                    String string = context.getString(R.string.title_due_run_failure);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    context2 = UploadRecordPImpl.this.mContext;
                    String string2 = context2.getString(R.string.msg_record_exception);
                    uploadFormatEntity5 = UploadRecordPImpl.this.mUploadFormatEntity;
                    Intrinsics.checkNotNull(uploadFormatEntity5);
                    l = UploadRecordPImpl.this.mFlag;
                    Intrinsics.checkNotNull(l);
                    iView.uploadFailed(string, string2, uploadFormatEntity5, l.longValue());
                }
            }
        });
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.run.mode.UploadRecordContract.IPresenter
    public void uploadRecord(@Nullable UploadFormatEntity uploadFormatEntity, long flag) {
        if (this.mOnUpload) {
            return;
        }
        this.mFlag = Long.valueOf(flag);
        UploadRecordContract.IView iView = (UploadRecordContract.IView) this.mView;
        if (iView != null) {
            iView.showLoading();
        }
        this.mUploadFormatEntity = uploadFormatEntity;
        if (!Utils.isNetworkConnected(this.mContext)) {
            UploadRecordContract.IView iView2 = (UploadRecordContract.IView) this.mView;
            if (iView2 != null) {
                String string = this.mContext.getString(R.string.title_run_network_failure);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String string2 = this.mContext.getString(R.string.msg_save_local);
                UploadFormatEntity uploadFormatEntity2 = this.mUploadFormatEntity;
                Long l = this.mFlag;
                Intrinsics.checkNotNull(l);
                iView2.uploadFailed(string, string2, uploadFormatEntity2, l.longValue());
                return;
            }
            return;
        }
        try {
            if (uploadFormatEntity != null) {
                emitSenseData();
            } else {
                UploadRecordContract.IView iView3 = (UploadRecordContract.IView) this.mView;
                if (iView3 != null) {
                    String string3 = this.mContext.getString(R.string.title_due_run_failure);
                    Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                    UploadFormatEntity uploadFormatEntity3 = this.mUploadFormatEntity;
                    Intrinsics.checkNotNull(uploadFormatEntity3);
                    Long l2 = this.mFlag;
                    Intrinsics.checkNotNull(l2);
                    iView3.uploadFailed(string3, null, uploadFormatEntity3, l2.longValue());
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            UploadRecordContract.IView iView4 = (UploadRecordContract.IView) this.mView;
            if (iView4 != null) {
                String string4 = this.mContext.getString(R.string.title_due_run_failure);
                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                String message = e.getMessage();
                if (message == null) {
                    message = "";
                }
                String str = message;
                UploadFormatEntity uploadFormatEntity4 = this.mUploadFormatEntity;
                Long l3 = this.mFlag;
                Intrinsics.checkNotNull(l3);
                iView4.uploadFailed(string4, str, uploadFormatEntity4, l3.longValue());
            }
        }
    }
}
