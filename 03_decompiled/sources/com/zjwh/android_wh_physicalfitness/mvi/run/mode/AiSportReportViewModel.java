package com.zjwh.android_wh_physicalfitness.mvi.run.mode;

import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.cdo.oaps.ad.Launcher;
import com.hihonor.adsdk.base.g.j.e.a;
import com.huawei.hms.ads.jsb.constant.Constant;
import com.life.humanaction.staisport.entity.AiSportSealed;
import com.life.humanaction.staisport.sdk.AiSportEnum;
import com.zjwh.android_wh_physicalfitness.application.MyApplication;
import com.zjwh.android_wh_physicalfitness.common.BaseActivity;
import com.zjwh.android_wh_physicalfitness.entity.ai.AiCameraParamSealed;
import com.zjwh.android_wh_physicalfitness.entity.ai.AiSportRecordEntity;
import com.zjwh.android_wh_physicalfitness.entity.ai.SportUploadRecordEntity;
import com.zjwh.android_wh_physicalfitness.entity.ai.VideoRecordEntity;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.mvi.WebViewActivity;
import com.zjwh.android_wh_physicalfitness.net.CommonApiManager;
import com.zjwh.android_wh_physicalfitness.othe.VideoRecordUploadManger;
import com.zjwh.android_wh_physicalfitness.utils.FileUtil;
import com.zjwh.android_wh_physicalfitness.utils.SportUtils;
import com.zjwh.android_wh_physicalfitness.utils.ToastUtil;
import com.zjwh.android_wh_physicalfitness.utils.UserManager;
import com.zjwh.android_wh_physicalfitness.utils.rundata.AiSportRecordDatabase;
import java.io.File;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001c\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u000f2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020$0'J\u0018\u0010(\u001a\u00020\n2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020*H\u0002J\u0006\u0010,\u001a\u00020\nJ&\u0010-\u001a\u00020$2\u0006\u0010.\u001a\u00020*2\u0016\b\u0002\u0010/\u001a\u0010\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020$\u0018\u000100J \u00101\u001a\u00020*2\u0006\u00102\u001a\u0002032\u0006\u00104\u001a\u0002032\u0006\u00105\u001a\u000203H\u0002J*\u00106\u001a\u00020$2\n\u00107\u001a\u0006\u0012\u0002\b\u0003082\u0016\b\u0002\u0010/\u001a\u0010\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020$\u0018\u000100J\u0006\u00109\u001a\u00020$J\u000e\u00109\u001a\u00020\u00002\u0006\u0010:\u001a\u00020\u001eJ\u001e\u0010;\u001a\u00020\n2\u0006\u00104\u001a\u0002032\u0006\u0010<\u001a\u00020\u000f2\u0006\u0010+\u001a\u00020*J\u0012\u0010=\u001a\u00020$2\n\u00107\u001a\u0006\u0012\u0002\b\u000308J\u001e\u0010>\u001a\u00020\u000f2\u0006\u00104\u001a\u0002032\u0006\u0010?\u001a\u00020\u000f2\u0006\u0010<\u001a\u00020\u000fJ~\u0010@\u001a\u00020$2\u0006\u0010.\u001a\u00020*2\u0006\u0010A\u001a\u00020*2\u0006\u0010<\u001a\u00020\n2\u0006\u0010B\u001a\u00020\u000f2\u0006\u0010C\u001a\u00020\n2\u0006\u0010D\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u0010E\u001a\u00020*2\n\b\u0002\u0010F\u001a\u0004\u0018\u00010\n2\u0010\b\u0002\u0010G\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010'2\u0016\b\u0002\u0010/\u001a\u0010\u0012\u0004\u0012\u00020H\u0012\u0004\u0012\u00020$\u0018\u000100H\u0002J\u0010\u0010I\u001a\u00020$2\u0006\u0010%\u001a\u00020\u000fH\u0002J:\u0010J\u001a\u00020$2\u0006\u0010:\u001a\u00020\u001e2\u0010\b\u0002\u0010G\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010'2\u0016\b\u0002\u0010/\u001a\u0010\u0012\u0004\u0012\u00020H\u0012\u0004\u0012\u00020$\u0018\u000100H\u0002J<\u0010K\u001a\u00020$2\n\u00107\u001a\u0006\u0012\u0002\b\u0003082\u0016\b\u0002\u0010L\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020$\u0018\u0001002\u0010\b\u0002\u0010G\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010'R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR#\u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\u00020\u0018X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001d\u001a\u00020\u001eX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"¨\u0006M"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/run/mode/AiSportReportViewModel;", "Landroidx/lifecycle/ViewModel;", "()V", "aiCameraNeed", "Lcom/zjwh/android_wh_physicalfitness/entity/ai/AiCameraParamSealed;", "getAiCameraNeed", "()Lcom/zjwh/android_wh_physicalfitness/entity/ai/AiCameraParamSealed;", "setAiCameraNeed", "(Lcom/zjwh/android_wh_physicalfitness/entity/ai/AiCameraParamSealed;)V", "compression", "", "getCompression", "()Ljava/lang/String;", "frequency", "Lkotlin/Function2;", "", "getFrequency", "()Lkotlin/jvm/functions/Function2;", "scoreDate", "getScoreDate", "()J", "setScoreDate", "(J)V", "sportData", "Lcom/life/humanaction/staisport/entity/AiSportSealed;", "getSportData", "()Lcom/life/humanaction/staisport/entity/AiSportSealed;", "setSportData", "(Lcom/life/humanaction/staisport/entity/AiSportSealed;)V", "sqliteEntity", "Lcom/zjwh/android_wh_physicalfitness/entity/ai/AiSportRecordEntity;", "getSqliteEntity", "()Lcom/zjwh/android_wh_physicalfitness/entity/ai/AiSportRecordEntity;", "setSqliteEntity", "(Lcom/zjwh/android_wh_physicalfitness/entity/ai/AiSportRecordEntity;)V", Launcher.Method.DELETE_CALLBACK, "", "id", "successListener", "Lkotlin/Function0;", "getCalories", a.Q0, "", WebViewActivity.SPORT_TYPE, "getFloatNoMoreThanTwoDigits", "getSportHistoryPermissions", "sportId", "onSuccessListener", "Lkotlin/Function1;", "getSportModuleType", "isFree", "", "isOnlyTimeSport", "isTimer", "getSportPermissions", "context", "Lcom/zjwh/android_wh_physicalfitness/common/BaseActivity;", "initConvertData", "data", "obtainCalorie", "score", "saveSportData", "speedCount", "sportTime", "sportData2Service", "type", "timeConsume", "speed", "consume", "taskId", Constant.MAP_KEY_UUID, "onFailListener", "Lcom/zjwh/android_wh_physicalfitness/entity/ai/SportUploadRecordEntity;", "upLoadVideoFile", "upSport", "uploadSportData", "onAiSportUpLoadComplete", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class AiSportReportViewModel extends ViewModel {
    public AiCameraParamSealed aiCameraNeed;

    @NotNull
    private final String compression = FileUtil.INSTANCE.getAiVideoCachePath(MyApplication.INSTANCE.getMInstance()) + "ai_" + System.currentTimeMillis() + ".mp4";

    @NotNull
    private final Function2<Long, Long, Long> frequency = new Function2<Long, Long, Long>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.mode.AiSportReportViewModel$frequency$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Long invoke(Long l, Long l2) {
            return invoke(l.longValue(), l2.longValue());
        }

        @NotNull
        public final Long invoke(long j, long j2) {
            return Long.valueOf((long) ((j / (j2 / 1000.0f)) * 60));
        }
    };
    private long scoreDate;
    public AiSportSealed sportData;
    public AiSportRecordEntity sqliteEntity;

    private final String getCalories(int count, int sportType) {
        if (SportUtils.INSTANCE.getAI_SPORT_MAP().get(Integer.valueOf(sportType)) == AiSportEnum.SitAndReach) {
            return "0";
        }
        return String.valueOf(new BigDecimal(String.valueOf(count * (sportType != 2 ? sportType != 19 ? 0.2857143f : 0.15f : 0.2f))).setScale(1, RoundingMode.HALF_UP).floatValue());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void getSportHistoryPermissions$default(AiSportReportViewModel aiSportReportViewModel, int i, Function1 function1, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            function1 = null;
        }
        aiSportReportViewModel.getSportHistoryPermissions(i, function1);
    }

    private final int getSportModuleType(boolean isFree, boolean isOnlyTimeSport, boolean isTimer) {
        if (isFree) {
            return 4;
        }
        if (isOnlyTimeSport) {
            return 3;
        }
        return isTimer ? 1 : 2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void getSportPermissions$default(AiSportReportViewModel aiSportReportViewModel, BaseActivity baseActivity, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            function1 = null;
        }
        aiSportReportViewModel.getSportPermissions(baseActivity, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sportData2Service(int sportId, int type, String score, long timeConsume, String speed, String consume, long scoreDate, int taskId, String uuid, final Function0<Unit> onFailListener, final Function1<? super SportUploadRecordEntity, Unit> onSuccessListener) {
        FlowKt.launchIn(CommonApiManager.INSTANCE.upLoadAiSportData(sportId, type, score, timeConsume, speed, consume, scoreDate, uuid, taskId, new HttpCallback<SportUploadRecordEntity>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.mode.AiSportReportViewModel$sportData2Service$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
                Function0<Unit> function0 = onFailListener;
                if (function0 != null) {
                    function0.invoke();
                }
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                HttpCallback.DefaultImpls.onFinished(this);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable SportUploadRecordEntity result) {
                Function1<SportUploadRecordEntity, Unit> function1;
                if (result == null || (function1 = onSuccessListener) == null) {
                    return;
                }
                function1.invoke(result);
            }
        }), ViewModelKt.getViewModelScope(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void upLoadVideoFile(long id) {
        VideoRecordUploadManger.INSTANCE.add(new VideoRecordEntity(String.valueOf(id), String.valueOf(UserManager.getInstance().getUserInfo().getUid()), (getSqliteEntity().isCompressionFileSuccess() && new File(getSqliteEntity().getCompression()).exists()) ? getSqliteEntity().getCompression() : getSqliteEntity().getVideoPath(), "", getSqliteEntity().getTimeStamp(), 0, 32, null));
    }

    private final void upSport(AiSportRecordEntity data, final Function0<Unit> onFailListener, final Function1<? super SportUploadRecordEntity, Unit> onSuccessListener) {
        sportData2Service(data.getSportId(), data.getType(), String.valueOf(data.getScore()), data.getTimeConsume(), String.valueOf(data.getSpeed()), data.getConsume(), data.getTimeStamp(), data.getTaskId(), data.getUuid(), new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.mode.AiSportReportViewModel$upSport$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                Function0<Unit> function0 = onFailListener;
                if (function0 != null) {
                    function0.invoke();
                }
            }
        }, new Function1<SportUploadRecordEntity, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.mode.AiSportReportViewModel$upSport$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SportUploadRecordEntity sportUploadRecordEntity) {
                invoke2(sportUploadRecordEntity);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull SportUploadRecordEntity it) {
                Intrinsics.checkNotNullParameter(it, "it");
                Function1<SportUploadRecordEntity, Unit> function1 = onSuccessListener;
                if (function1 != null) {
                    function1.invoke(it);
                }
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void upSport$default(AiSportReportViewModel aiSportReportViewModel, AiSportRecordEntity aiSportRecordEntity, Function0 function0, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            function0 = null;
        }
        if ((i & 4) != 0) {
            function1 = null;
        }
        aiSportReportViewModel.upSport(aiSportRecordEntity, function0, function1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void uploadSportData$default(AiSportReportViewModel aiSportReportViewModel, BaseActivity baseActivity, Function1 function1, Function0 function0, int i, Object obj) {
        if ((i & 2) != 0) {
            function1 = null;
        }
        if ((i & 4) != 0) {
            function0 = null;
        }
        aiSportReportViewModel.uploadSportData(baseActivity, function1, function0);
    }

    public final void delete(long id, @NotNull final Function0<Unit> successListener) {
        Intrinsics.checkNotNullParameter(successListener, "successListener");
        FlowKt.launchIn(CommonApiManager.INSTANCE.deleteAISportScore(id, new HttpCallback<String>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.mode.AiSportReportViewModel$delete$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
                ToastUtil.INSTANCE.showToast("删除失败" + message);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                HttpCallback.DefaultImpls.onFinished(this);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable String result) {
                successListener.invoke();
            }
        }), ViewModelKt.getViewModelScope(this));
    }

    @NotNull
    public final AiCameraParamSealed getAiCameraNeed() {
        AiCameraParamSealed aiCameraParamSealed = this.aiCameraNeed;
        if (aiCameraParamSealed != null) {
            return aiCameraParamSealed;
        }
        Intrinsics.throwUninitializedPropertyAccessException("aiCameraNeed");
        return null;
    }

    @NotNull
    public final String getCompression() {
        return this.compression;
    }

    @NotNull
    public final String getFloatNoMoreThanTwoDigits() {
        DecimalFormat decimalFormat = new DecimalFormat("#.#");
        decimalFormat.setRoundingMode(RoundingMode.FLOOR);
        String format = decimalFormat.format(Float.valueOf((getSqliteEntity().getScore() / getSqliteEntity().getTimeConsume()) * 100));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return format;
    }

    @NotNull
    public final Function2<Long, Long, Long> getFrequency() {
        return this.frequency;
    }

    public final long getScoreDate() {
        return this.scoreDate;
    }

    @NotNull
    public final AiSportSealed getSportData() {
        AiSportSealed aiSportSealed = this.sportData;
        if (aiSportSealed != null) {
            return aiSportSealed;
        }
        Intrinsics.throwUninitializedPropertyAccessException("sportData");
        return null;
    }

    public final void getSportHistoryPermissions(int sportId, @Nullable final Function1<? super Integer, Unit> onSuccessListener) {
        FlowKt.launchIn(CommonApiManager.INSTANCE.getAiSportPermissions(sportId, new HttpCallback<Integer>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.mode.AiSportReportViewModel$getSportHistoryPermissions$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                HttpCallback.DefaultImpls.onFinished(this);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable Integer result) {
                if (result != null) {
                    Function1<Integer, Unit> function1 = onSuccessListener;
                    int intValue = result.intValue();
                    if (function1 != null) {
                        function1.invoke(Integer.valueOf(intValue));
                    }
                }
            }
        }), ViewModelKt.getViewModelScope(this));
    }

    public final void getSportPermissions(@NotNull BaseActivity<?> context, @Nullable final Function1<? super Integer, Unit> onSuccessListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (this.sqliteEntity == null) {
            initConvertData();
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(context), null, null, new AiSportReportViewModel$getSportPermissions$1(context, this, null), 3, null);
        }
        FlowKt.launchIn(CommonApiManager.INSTANCE.getAiSportPermissions(getSqliteEntity().getSportId(), new HttpCallback<Integer>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.mode.AiSportReportViewModel$getSportPermissions$2
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                HttpCallback.DefaultImpls.onFinished(this);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable Integer result) {
                if (result != null) {
                    Function1<Integer, Unit> function1 = onSuccessListener;
                    int intValue = result.intValue();
                    if (function1 != null) {
                        function1.invoke(Integer.valueOf(intValue));
                    }
                }
            }
        }), ViewModelKt.getViewModelScope(this));
    }

    @NotNull
    public final AiSportRecordEntity getSqliteEntity() {
        AiSportRecordEntity aiSportRecordEntity = this.sqliteEntity;
        if (aiSportRecordEntity != null) {
            return aiSportRecordEntity;
        }
        Intrinsics.throwUninitializedPropertyAccessException("sqliteEntity");
        return null;
    }

    public final void initConvertData() {
        if (this.aiCameraNeed == null) {
            return;
        }
        int sportId = getAiCameraNeed().getSportId();
        String sportName = getAiCameraNeed().getSportName();
        int sportModuleType = getSportModuleType(getSportData().getIsFree(), getSportData().isOnlyTimeSport(), getSportData() instanceof AiSportSealed.Timer);
        long score = getSportData().getScore();
        long sportTime = getSportData().getSportTime();
        long speedCount = speedCount(getSportData().isOnlyTimeSport(), getSportData().getSportTime(), getSportData().getScore());
        String obtainCalorie = obtainCalorie(getSportData().isOnlyTimeSport(), getSportData().getScore(), getAiCameraNeed().getSportType());
        int uid = UserManager.getInstance().getUserInfo().getUid();
        String recordFilePath = getSportData().getRecordFilePath();
        long j = this.scoreDate;
        if (j <= 0) {
            j = System.currentTimeMillis();
        }
        setSqliteEntity(new AiSportRecordEntity(sportId, sportName, sportModuleType, score, sportTime, speedCount, obtainCalorie, uid, j, 0L, recordFilePath, false, this.compression, null, (int) getAiCameraNeed().getTaskId(), 0, 43520, null));
        AiSportRecordEntity sqliteEntity = getSqliteEntity();
        String uuid = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(uuid, "toString(...)");
        sqliteEntity.setUuid(uuid);
    }

    @NotNull
    public final String obtainCalorie(boolean isOnlyTimeSport, long score, int sportType) {
        return isOnlyTimeSport ? getCalories((int) (score / 1000), sportType) : getCalories((int) score, sportType);
    }

    public final void saveSportData(@NotNull BaseActivity<?> context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (this.sqliteEntity == null) {
            initConvertData();
        }
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new AiSportReportViewModel$saveSportData$1(context, this, null), 2, null);
    }

    public final void setAiCameraNeed(@NotNull AiCameraParamSealed aiCameraParamSealed) {
        Intrinsics.checkNotNullParameter(aiCameraParamSealed, "<set-?>");
        this.aiCameraNeed = aiCameraParamSealed;
    }

    public final void setScoreDate(long j) {
        this.scoreDate = j;
    }

    public final void setSportData(@NotNull AiSportSealed aiSportSealed) {
        Intrinsics.checkNotNullParameter(aiSportSealed, "<set-?>");
        this.sportData = aiSportSealed;
    }

    public final void setSqliteEntity(@NotNull AiSportRecordEntity aiSportRecordEntity) {
        Intrinsics.checkNotNullParameter(aiSportRecordEntity, "<set-?>");
        this.sqliteEntity = aiSportRecordEntity;
    }

    public final long speedCount(boolean isOnlyTimeSport, long sportTime, long score) {
        if (isOnlyTimeSport) {
            return 0L;
        }
        long j = sportTime / 1000;
        if (j == 0) {
            j = 1;
        }
        return (long) ((score / j) * 60);
    }

    public final void uploadSportData(@NotNull final BaseActivity<?> context, @Nullable final Function1<? super Long, Unit> onAiSportUpLoadComplete, @Nullable final Function0<Unit> onFailListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (this.sqliteEntity == null) {
            initConvertData();
        }
        if (getSqliteEntity().getAboutVideoUpId() != -1) {
            upLoadVideoFile(getSqliteEntity().getAboutVideoUpId());
        } else {
            upSport(getSqliteEntity(), new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.mode.AiSportReportViewModel$uploadSportData$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    Function0<Unit> function0 = onFailListener;
                    if (function0 != null) {
                        function0.invoke();
                    }
                }
            }, new Function1<SportUploadRecordEntity, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.mode.AiSportReportViewModel$uploadSportData$2

                @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
                @DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.mvi.run.mode.AiSportReportViewModel$uploadSportData$2$1", f = "AiSportReportViewModel.kt", i = {}, l = {213}, m = "invokeSuspend", n = {}, s = {})
                /* renamed from: com.zjwh.android_wh_physicalfitness.mvi.run.mode.AiSportReportViewModel$uploadSportData$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                    final /* synthetic */ BaseActivity<?> $context;
                    final /* synthetic */ SportUploadRecordEntity $data;
                    int label;
                    final /* synthetic */ AiSportReportViewModel this$0;

                    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
                    @DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.mvi.run.mode.AiSportReportViewModel$uploadSportData$2$1$1", f = "AiSportReportViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                    /* renamed from: com.zjwh.android_wh_physicalfitness.mvi.run.mode.AiSportReportViewModel$uploadSportData$2$1$1, reason: invalid class name and collision with other inner class name */
                    public static final class C12091 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                        final /* synthetic */ BaseActivity<?> $context;
                        final /* synthetic */ SportUploadRecordEntity $data;
                        int label;
                        final /* synthetic */ AiSportReportViewModel this$0;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public C12091(BaseActivity<?> baseActivity, AiSportReportViewModel aiSportReportViewModel, SportUploadRecordEntity sportUploadRecordEntity, Continuation<? super C12091> continuation) {
                            super(2, continuation);
                            this.$context = baseActivity;
                            this.this$0 = aiSportReportViewModel;
                            this.$data = sportUploadRecordEntity;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        @NotNull
                        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                            return new C12091(this.$context, this.this$0, this.$data, continuation);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        @Nullable
                        public final Object invokeSuspend(@NotNull Object obj) {
                            IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            if (this.label != 0) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                            AiSportRecordDatabase.INSTANCE.getDatabase(this.$context).sportRecordDao().updateRecordState(this.this$0.getSqliteEntity().getTimeStamp(), this.$data.getId());
                            return Unit.INSTANCE;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        @Nullable
                        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
                            return ((C12091) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass1(BaseActivity<?> baseActivity, AiSportReportViewModel aiSportReportViewModel, SportUploadRecordEntity sportUploadRecordEntity, Continuation<? super AnonymousClass1> continuation) {
                        super(2, continuation);
                        this.$context = baseActivity;
                        this.this$0 = aiSportReportViewModel;
                        this.$data = sportUploadRecordEntity;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    @NotNull
                    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                        return new AnonymousClass1(this.$context, this.this$0, this.$data, continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    @Nullable
                    public final Object invokeSuspend(@NotNull Object obj) {
                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i = this.label;
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj);
                            CoroutineDispatcher coroutineDispatcher = Dispatchers.getDefault();
                            C12091 c12091 = new C12091(this.$context, this.this$0, this.$data, null);
                            this.label = 1;
                            if (BuildersKt.withContext(coroutineDispatcher, c12091, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } else {
                            if (i != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                        }
                        return Unit.INSTANCE;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    @Nullable
                    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
                        return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(SportUploadRecordEntity sportUploadRecordEntity) {
                    invoke2(sportUploadRecordEntity);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull SportUploadRecordEntity data) {
                    Intrinsics.checkNotNullParameter(data, "data");
                    AiSportReportViewModel.this.getSqliteEntity().setAboutVideoUpId(data.getId());
                    Function1<Long, Unit> function1 = onAiSportUpLoadComplete;
                    if (function1 != null) {
                        function1.invoke(Long.valueOf(data.getId()));
                    }
                    BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(context), null, null, new AnonymousClass1(context, AiSportReportViewModel.this, data, null), 3, null);
                    AiSportReportViewModel.this.upLoadVideoFile(data.getId());
                }
            });
        }
    }

    @NotNull
    public final AiSportReportViewModel initConvertData(@NotNull AiSportRecordEntity data) {
        Intrinsics.checkNotNullParameter(data, "data");
        setSqliteEntity(data);
        AiSportRecordEntity sqliteEntity = getSqliteEntity();
        String uuid = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(uuid, "toString(...)");
        sqliteEntity.setUuid(uuid);
        return this;
    }
}
