package com.zjwh.android_wh_physicalfitness.mvi.indoor;

import android.annotation.SuppressLint;
import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.ViewModelKt;
import com.bykv.vk.component.ttvideo.mediakit.medialoader.AVMDLDataLoader;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.common.BasePImpl;
import com.zjwh.android_wh_physicalfitness.config.Constant;
import com.zjwh.android_wh_physicalfitness.entity.IndoorEncoder;
import com.zjwh.android_wh_physicalfitness.entity.RunRuleModel;
import com.zjwh.android_wh_physicalfitness.entity.UploadFormatEntity;
import com.zjwh.android_wh_physicalfitness.entity.database.MyLocation;
import com.zjwh.android_wh_physicalfitness.entity.database.SportRecordV2;
import com.zjwh.android_wh_physicalfitness.entity.database.StepsPerTenSec;
import com.zjwh.android_wh_physicalfitness.entity.database.UserInfo;
import com.zjwh.android_wh_physicalfitness.entity.rundata.RunDataEntity;
import com.zjwh.android_wh_physicalfitness.listener.RunLocationCallback;
import com.zjwh.android_wh_physicalfitness.manager.ObsClient;
import com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRunContract;
import com.zjwh.android_wh_physicalfitness.net.CommonApiManager;
import com.zjwh.android_wh_physicalfitness.service.RunLocationService;
import com.zjwh.android_wh_physicalfitness.utils.ActivityStack;
import com.zjwh.android_wh_physicalfitness.utils.CacheDataUtils;
import com.zjwh.android_wh_physicalfitness.utils.DbUtils;
import com.zjwh.android_wh_physicalfitness.utils.GsonUtil;
import com.zjwh.android_wh_physicalfitness.utils.NotificationUtil;
import com.zjwh.android_wh_physicalfitness.utils.SportLogUtils;
import com.zjwh.android_wh_physicalfitness.utils.UserManager;
import com.zjwh.android_wh_physicalfitness.utils.Utils;
import com.zjwh.android_wh_physicalfitness.utils.log.Log;
import com.zjwh.android_wh_physicalfitness.utils.rundata.RunDataUploadManger;
import com.zjwh.android_wh_physicalfitness.utils.sport.SportRecordV2Manager;
import com.zjwh.sw.map.entity.SWLatLng;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.xutils.ex.DbException;

@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0002\b\u0015\u0018\u0000 l2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004:\u0001lB\u0015\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010&\u001a\u00020'H\u0016J\u0010\u0010(\u001a\u00020'2\u0006\u0010)\u001a\u00020\u000bH\u0016J\b\u0010*\u001a\u00020'H\u0016J\u0010\u0010+\u001a\u00020'2\u0006\u0010,\u001a\u00020\u0012H\u0016J\u0018\u0010-\u001a\u00020'2\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020\u000bH\u0016J\u0010\u00101\u001a\u00020'2\u0006\u00100\u001a\u00020\u000bH\u0016J\n\u00102\u001a\u0004\u0018\u00010!H\u0016J\u0010\u00103\u001a\u0002042\u0006\u00105\u001a\u00020\u000bH\u0016J\u0018\u00106\u001a\u00020\u00122\u0006\u00107\u001a\u00020\u001b2\u0006\u00108\u001a\u00020\u0012H\u0002J\b\u00109\u001a\u00020'H\u0016J\u0012\u0010:\u001a\u00020'2\b\u0010;\u001a\u0004\u0018\u00010<H\u0016J\b\u0010=\u001a\u00020\u000bH\u0016J\b\u0010>\u001a\u00020\u000bH\u0016J\b\u0010?\u001a\u00020\u000bH\u0016J\b\u0010@\u001a\u00020\u000bH\u0016J\u0012\u0010A\u001a\u00020'2\b\u0010B\u001a\u0004\u0018\u00010CH\u0016J\u001a\u0010D\u001a\u00020'2\b\u0010E\u001a\u0004\u0018\u00010F2\u0006\u0010G\u001a\u00020HH\u0016J\b\u0010I\u001a\u00020'H\u0016J\u0010\u0010J\u001a\u00020'2\u0006\u0010K\u001a\u00020<H\u0016J\b\u0010L\u001a\u00020'H\u0002J\u0010\u0010M\u001a\u00020'2\u0006\u0010N\u001a\u00020\u0012H\u0016J \u0010M\u001a\u00020'2\u0006\u0010N\u001a\u00020\u00122\u0006\u0010O\u001a\u00020\u000b2\u0006\u0010P\u001a\u00020\u0012H\u0016J\b\u0010Q\u001a\u00020'H\u0016J\u0010\u0010R\u001a\u00020'2\u0006\u0010S\u001a\u00020\u0012H\u0016J\b\u0010T\u001a\u00020'H\u0016J\b\u0010U\u001a\u00020'H\u0016J\u0018\u0010V\u001a\u00020'2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010W\u001a\u00020XH\u0003J\u0018\u0010Y\u001a\u00020'2\u0006\u0010Z\u001a\u00020\u000b2\u0006\u0010[\u001a\u00020\u000bH\u0016J\u0018\u0010\\\u001a\u00020'2\u0006\u0010]\u001a\u00020/2\u0006\u0010^\u001a\u00020\u001bH\u0016J\b\u0010_\u001a\u00020'H\u0002J\u0010\u0010`\u001a\u00020'2\u0006\u0010a\u001a\u00020\u0012H\u0016J\b\u0010b\u001a\u00020'H\u0002J\u0010\u0010c\u001a\u00020'2\u0006\u0010d\u001a\u00020\u001bH\u0016J\b\u0010e\u001a\u00020'H\u0016J\u0018\u0010f\u001a\u00020'2\u0006\u0010g\u001a\u00020\u001b2\u0006\u0010h\u001a\u00020\u000bH\u0016J\b\u0010i\u001a\u00020'H\u0016J\u0010\u0010j\u001a\u00020'2\u0006\u0010k\u001a\u00020HH\u0016R\u0010\u0010\t\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010 \u001a\u00020!X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%¨\u0006m"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/indoor/ExerciseRunPImpl;", "Lcom/zjwh/android_wh_physicalfitness/common/BasePImpl;", "Lcom/zjwh/android_wh_physicalfitness/mvi/indoor/ExerciseRunContract$IView;", "Lcom/zjwh/android_wh_physicalfitness/mvi/indoor/ExerciseRunContract$IPresenter;", "Lcom/zjwh/android_wh_physicalfitness/listener/RunLocationCallback;", "view", "context", "Landroid/content/Context;", "(Lcom/zjwh/android_wh_physicalfitness/mvi/indoor/ExerciseRunContract$IView;Landroid/content/Context;)V", "mContext", "mIsFinish", "", "mIsLocOpen", "mIsPause", "mIsReStart", "mIsServiceBind", "mIsTimeDown", "mLimitStep", "", "mLocService", "Lcom/zjwh/android_wh_physicalfitness/service/RunLocationService;", "mLocationConn", "Landroid/content/ServiceConnection;", "mMaxTime", "mMinTime", "mOnUpload", "mStartTime", "", "mTotalStep", "mTotalTime", "mUId", "mUnId", "runDataEntity", "Lcom/zjwh/android_wh_physicalfitness/entity/rundata/RunDataEntity;", "getRunDataEntity", "()Lcom/zjwh/android_wh_physicalfitness/entity/rundata/RunDataEntity;", "setRunDataEntity", "(Lcom/zjwh/android_wh_physicalfitness/entity/rundata/RunDataEntity;)V", "bindLocService", "", "changeInArea", "inArea", "changePause", "changeSignal", "level", "distanceChanged", "distance", "", "isForce", "finishSport", "getRunData", "getSportRecord", "Lcom/zjwh/android_wh_physicalfitness/entity/UploadFormatEntity;", "isUpload", "getUnCompleteReason", "totalTime", "totalSteps", "giveUpSportRecord", "initExtra", "bundle", "Landroid/os/Bundle;", "initSportData", "isFinish", "isPause", "isReach", "latLngChanged", "location", "Lcom/zjwh/android_wh_physicalfitness/entity/database/MyLocation;", "locDataChanged", "latLng", "Lcom/zjwh/sw/map/entity/SWLatLng;", HiAnalyticsConstant.HaKey.BI_KEY_DIRECTION, "", "onDestroy", "onSaveInstanceState", "outState", "overSport", "passFivePoint", "fivePointId", "isComplete", "passCount", "removeSportRecord", "satelliteChanged", "satelliteNum", "setLocIsOpen", "setServiceValid", "showNotification", "message", "", "showSpaceTip", "isOpenSpace", "showRebootTip", "speedChanged", "speed", "avgStep", "startAlarm", "stepChanged", "step", "stopAlarm", "timeChanged", CrashHianalyticsData.TIME, "tipForceLocation", "tipPauseTime", "pauseTime", "showDialog", "unbindLocService", "zoomTo", "zoom", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExerciseRunPImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExerciseRunPImpl.kt\ncom/zjwh/android_wh_physicalfitness/mvi/indoor/ExerciseRunPImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,481:1\n1#2:482\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ExerciseRunPImpl extends BasePImpl<ExerciseRunContract.IView> implements ExerciseRunContract.IPresenter, RunLocationCallback {

    @NotNull
    public static final String EXTRA_KEY_TIME = "extra_key_time";
    private static final long MAX_PAUSE_TIME = 1800;

    @Nullable
    private Context mContext;
    private boolean mIsFinish;
    private boolean mIsLocOpen;
    private boolean mIsPause;
    private boolean mIsReStart;
    private boolean mIsServiceBind;
    private boolean mIsTimeDown;
    private int mLimitStep;

    @Nullable
    private RunLocationService mLocService;

    @NotNull
    private ServiceConnection mLocationConn;
    private int mMaxTime;
    private int mMinTime;
    private boolean mOnUpload;
    private long mStartTime;
    private int mTotalStep;
    private long mTotalTime;
    private int mUId;
    private int mUnId;
    public RunDataEntity runDataEntity;

    /* JADX WARN: Multi-variable type inference failed */
    public ExerciseRunPImpl(@NotNull ExerciseRunContract.IView view, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(context, "context");
        this.mUId = -1;
        this.mLimitStep = -1;
        this.mMinTime = -1;
        this.mMaxTime = -1;
        this.mIsTimeDown = true;
        this.mView = view;
        SportRecordV2Manager.getInstance().onDestroy();
        this.mContext = context;
        UserInfo userInfo = UserManager.getInstance().getUserInfo();
        if (userInfo != null) {
            this.mUId = userInfo.getUid();
        } else {
            Utils.reportError("跑步获取用户信息异常");
        }
        this.mUnId = UserManager.getInstance().getUnId();
        RunRuleModel exerciseRunRuleModel = CacheDataUtils.getExerciseRunRuleModel();
        if (exerciseRunRuleModel != null) {
            this.mLimitStep = exerciseRunRuleModel.getMinSteps();
            this.mMinTime = exerciseRunRuleModel.getMinRunTime();
            this.mMaxTime = exerciseRunRuleModel.getMaxRunTime();
        }
        this.mLocationConn = new ServiceConnection() { // from class: com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRunPImpl$mLocationConn$1
            /* JADX WARN: Code restructure failed: missing block: B:22:0x0058, code lost:
            
                r2 = r1.this$0.mLocService;
             */
            @Override // android.content.ServiceConnection
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void onServiceConnected(@org.jetbrains.annotations.NotNull android.content.ComponentName r2, @org.jetbrains.annotations.NotNull android.os.IBinder r3) {
                /*
                    r1 = this;
                    java.lang.String r0 = "name"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
                    java.lang.String r2 = "service"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
                    boolean r2 = r3 instanceof com.zjwh.android_wh_physicalfitness.service.RunLocationService.LocBinder
                    if (r2 == 0) goto L6f
                    com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRunPImpl r2 = com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRunPImpl.this
                    com.zjwh.android_wh_physicalfitness.service.RunLocationService$LocBinder r3 = (com.zjwh.android_wh_physicalfitness.service.RunLocationService.LocBinder) r3
                    com.zjwh.android_wh_physicalfitness.service.RunLocationService r3 = r3.getThis$0()
                    com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRunPImpl.access$setMLocService$p(r2, r3)
                    com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRunPImpl r2 = com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRunPImpl.this
                    com.zjwh.android_wh_physicalfitness.service.RunLocationService r2 = com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRunPImpl.access$getMLocService$p(r2)
                    if (r2 == 0) goto L26
                    com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRunPImpl r3 = com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRunPImpl.this
                    r2.registerCallback(r3)
                L26:
                    com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRunPImpl r2 = com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRunPImpl.this
                    com.zjwh.android_wh_physicalfitness.service.RunLocationService r2 = com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRunPImpl.access$getMLocService$p(r2)
                    if (r2 == 0) goto L31
                    r2.startLocation()
                L31:
                    com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRunPImpl r2 = com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRunPImpl.this
                    boolean r2 = com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRunPImpl.access$getMIsReStart$p(r2)
                    if (r2 == 0) goto L50
                    com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRunPImpl r2 = com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRunPImpl.this
                    com.zjwh.android_wh_physicalfitness.service.RunLocationService r2 = com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRunPImpl.access$getMLocService$p(r2)
                    if (r2 == 0) goto L44
                    r2.setRecovery()
                L44:
                    com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRunPImpl r2 = com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRunPImpl.this
                    com.zjwh.android_wh_physicalfitness.service.RunLocationService r2 = com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRunPImpl.access$getMLocService$p(r2)
                    if (r2 == 0) goto L63
                    r2.setValid()
                    goto L63
                L50:
                    com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRunPImpl r2 = com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRunPImpl.this
                    boolean r2 = com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRunPImpl.access$getMIsTimeDown$p(r2)
                    if (r2 == 0) goto L63
                    com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRunPImpl r2 = com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRunPImpl.this
                    com.zjwh.android_wh_physicalfitness.service.RunLocationService r2 = com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRunPImpl.access$getMLocService$p(r2)
                    if (r2 == 0) goto L63
                    r2.setValid()
                L63:
                    com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRunPImpl r2 = com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRunPImpl.this
                    r3 = 1
                    com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRunPImpl.access$setMIsServiceBind$p(r2, r3)
                    com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRunPImpl r2 = com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRunPImpl.this
                    com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRunPImpl.access$startAlarm(r2)
                    goto L7c
                L6f:
                    com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRunPImpl r2 = com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRunPImpl.this
                    java.lang.Object r2 = com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRunPImpl.access$getMView$p(r2)
                    com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRunContract$IView r2 = (com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRunContract.IView) r2
                    if (r2 == 0) goto L7c
                    r2.showExtraError()
                L7c:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRunPImpl$mLocationConn$1.onServiceConnected(android.content.ComponentName, android.os.IBinder):void");
            }

            @Override // android.content.ServiceConnection
            public void onServiceDisconnected(@NotNull ComponentName name) {
                RunLocationService runLocationService;
                RunLocationService runLocationService2;
                Intrinsics.checkNotNullParameter(name, "name");
                runLocationService = ExerciseRunPImpl.this.mLocService;
                if (runLocationService != null) {
                    runLocationService2 = ExerciseRunPImpl.this.mLocService;
                    Intrinsics.checkNotNull(runLocationService2);
                    runLocationService2.unRegisterCallback();
                }
                ExerciseRunPImpl.this.mLocService = null;
            }
        };
    }

    private final int getUnCompleteReason(long totalTime, int totalSteps) {
        if (totalTime < this.mMinTime) {
            return 10;
        }
        return totalSteps < this.mLimitStep ? 11 : 0;
    }

    private final void overSport() {
        RunLocationService runLocationService;
        try {
            SportRecordV2Manager.getInstance().updateStopTime();
            if (this.mIsLocOpen && (runLocationService = this.mLocService) != null) {
                Intrinsics.checkNotNull(runLocationService);
                runLocationService.setFinish();
                unbindLocService();
            }
            ExerciseRunContract.IView iView = (ExerciseRunContract.IView) this.mView;
            if (iView != null) {
                iView.saveSportRecord();
            }
            SportLogUtils.getInstanceLog().writeLogToSDCard("室内跑结束");
        } catch (DbException e) {
            e.printStackTrace();
            SportLogUtils.getInstanceLog().writeLogToSDCard("室内跑结束异常");
        }
    }

    @SuppressLint({"NewApi"})
    private final void showNotification(Context context, String message) {
        new NotificationUtil(context).sendNotification(AVMDLDataLoader.KeyIsEnableEventInfo, context.getString(R.string.app_name), message, "pause", PendingIntent.getActivity(context, 0, new Intent(context, (Class<?>) ExerciseRunActivity.class), 67108864), "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startAlarm() {
        try {
            PendingIntent service = PendingIntent.getService(this.mContext, 1, new Intent(this.mContext, (Class<?>) RunLocationService.class), 67108864);
            Context context = this.mContext;
            AlarmManager alarmManager = (AlarmManager) (context != null ? context.getSystemService(NotificationCompat.CATEGORY_ALARM) : null);
            if (alarmManager != null) {
                alarmManager.cancel(service);
                alarmManager.setRepeating(0, System.currentTimeMillis() + 1000, 60000L, service);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private final void stopAlarm() {
        try {
            PendingIntent service = PendingIntent.getService(this.mContext, 1, new Intent(this.mContext, (Class<?>) RunLocationService.class), 67108864);
            Context context = this.mContext;
            AlarmManager alarmManager = (AlarmManager) (context != null ? context.getSystemService(NotificationCompat.CATEGORY_ALARM) : null);
            if (alarmManager != null) {
                alarmManager.cancel(service);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRunContract.IPresenter
    public synchronized void bindLocService() {
        unbindLocService();
        try {
            Intent intent = new Intent(this.mContext, (Class<?>) RunLocationService.class);
            intent.putExtra("extra_service_type", 6);
            intent.putExtra("extra_service_restart", this.mIsReStart);
            ExerciseRunContract.IView iView = (ExerciseRunContract.IView) this.mView;
            if (iView != null) {
                iView.bindLocService(intent, this.mLocationConn);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.RunLocationCallback
    public void changeInArea(boolean inArea) {
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRunContract.IPresenter
    public void changePause() {
        this.mIsPause = !this.mIsPause;
        RunLocationService runLocationService = this.mLocService;
        if (runLocationService != null) {
            Intrinsics.checkNotNull(runLocationService);
            runLocationService.setPause(this.mIsPause);
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.RunLocationCallback
    public void changeSignal(int level) {
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.RunLocationCallback
    public void distanceChanged(double distance, boolean isForce) {
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRunContract.IPresenter
    public void finishSport(boolean isForce) {
        ExerciseRunContract.IView iView = (ExerciseRunContract.IView) this.mView;
        if (iView != null) {
            iView.hideKeepOnBtn();
        }
        if (this.mOnUpload) {
            return;
        }
        this.mIsFinish = true;
        ExerciseRunContract.IView iView2 = (ExerciseRunContract.IView) this.mView;
        if (iView2 != null) {
            iView2.vibratorPhone(1);
        }
        if (this.mTotalTime <= Constant.getMinRunTime()) {
            ExerciseRunContract.IView iView3 = (ExerciseRunContract.IView) this.mView;
            if (iView3 != null) {
                iView3.showGiveUpTip("您的锻炼时长太短，本次锻炼记录无法保存，是否仍然结束？");
                return;
            }
            return;
        }
        int unCompleteReason = getUnCompleteReason(this.mTotalTime, this.mTotalStep);
        if (unCompleteReason == 0 || isForce) {
            overSport();
            return;
        }
        String str = unCompleteReason == 10 ? "时长" : "步数";
        ExerciseRunContract.IView iView4 = (ExerciseRunContract.IView) this.mView;
        if (iView4 != null) {
            iView4.showNotReachTip(str + "未达标，本次锻炼判定为 “未达标”");
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRunContract.IPresenter
    @Nullable
    public RunDataEntity getRunData() {
        if (this.runDataEntity != null) {
            return getRunDataEntity();
        }
        return null;
    }

    @NotNull
    public final RunDataEntity getRunDataEntity() {
        RunDataEntity runDataEntity = this.runDataEntity;
        if (runDataEntity != null) {
            return runDataEntity;
        }
        Intrinsics.throwUninitializedPropertyAccessException("runDataEntity");
        return null;
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRunContract.IPresenter
    @NotNull
    public UploadFormatEntity getSportRecord(boolean isUpload) {
        SportRecordV2 sportRecord = SportRecordV2Manager.getInstance().getSportRecord(5, 0);
        List<StepsPerTenSec> steps = sportRecord.getSteps(Utils.getDb());
        long coerceAtLeast = RangesKt.coerceAtLeast(sportRecord.getTotalTime(), this.mTotalTime);
        int coerceAtLeast2 = RangesKt.coerceAtLeast(sportRecord.getTotalStep(), this.mTotalStep);
        UploadFormatEntity uploadFormatEntity = new UploadFormatEntity();
        SportRecordV2Manager.getInstance().updateUUID();
        uploadFormatEntity.setUuid(sportRecord.getUuid());
        uploadFormatEntity.setUid(sportRecord.getUid());
        uploadFormatEntity.setSportType(sportRecord.getSportType());
        uploadFormatEntity.setComplete(isReach());
        uploadFormatEntity.setStartTime(sportRecord.getCreateTime());
        uploadFormatEntity.setStopTime(sportRecord.getStopTime());
        uploadFormatEntity.setTotalTime(coerceAtLeast);
        uploadFormatEntity.setTotalSteps(coerceAtLeast2);
        uploadFormatEntity.setAvgStepFreq(MathKt.roundToInt((coerceAtLeast2 * 60.0f) / coerceAtLeast));
        if (isUpload) {
            String json = GsonUtil.getInstance().toJson(sportRecord.getSteps(Utils.getDb()));
            String str = sportRecord.getUuid().toString();
            String valueOf = String.valueOf(sportRecord.getUid());
            String typeIndoor = ObsClient.INSTANCE.getTypeIndoor();
            long timestamp = sportRecord.getTimestamp();
            Intrinsics.checkNotNull(json);
            setRunDataEntity(new RunDataEntity("", str, valueOf, "", json, "", "", "", null, typeIndoor, false, timestamp, null, null, 0, 28928, null));
            RunDataUploadManger.INSTANCE.addUUID(getRunDataEntity());
            IndoorEncoder indoorEncoder = IndoorEncoder.INSTANCE;
            indoorEncoder.setUID(String.valueOf(sportRecord.getUid()));
            indoorEncoder.setUUID(sportRecord.getUuid().toString());
            indoorEncoder.setStepsPerTenSec(json);
            Log.d("日志", "室内的step_json-====" + json);
        }
        if (steps == null) {
            steps = CollectionsKt.emptyList();
        }
        uploadFormatEntity.setStepsPerTenSec(steps);
        uploadFormatEntity.setSelectedUnid(sportRecord.getUnid());
        uploadFormatEntity.setPolicy(sportRecord.getPolicy());
        uploadFormatEntity.setRoomId(sportRecord.getRoomId());
        uploadFormatEntity.setUnCompleteReason(getUnCompleteReason(coerceAtLeast, coerceAtLeast2));
        uploadFormatEntity.setMaxRunTime(sportRecord.getMaxRunTime());
        uploadFormatEntity.setMinSteps(sportRecord.getLimitStep());
        uploadFormatEntity.setSelRunTime(sportRecord.getSelMinRunTime());
        uploadFormatEntity.setAllLocJson("");
        uploadFormatEntity.setFivePointJson("");
        uploadFormatEntity.setSpeed(0.0d);
        uploadFormatEntity.setTotalDis(0);
        uploadFormatEntity.setSpeedPerTenSec(CollectionsKt.emptyList());
        uploadFormatEntity.setCalorie(0);
        uploadFormatEntity.setValidDis(0);
        uploadFormatEntity.setValidTime(coerceAtLeast);
        uploadFormatEntity.setLatitude(sportRecord.getLatitude());
        uploadFormatEntity.setLongitude(sportRecord.getLongitude());
        return uploadFormatEntity;
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRunContract.IPresenter
    public void giveUpSportRecord() {
        removeSportRecord();
        if (this.mIsLocOpen) {
            unbindLocService();
        }
        ActivityStack.INSTANCE.returnToMain();
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRunContract.IPresenter
    public void initExtra(@Nullable Bundle bundle) {
        if (bundle != null) {
            this.mStartTime = bundle.getLong(EXTRA_KEY_TIME);
            return;
        }
        ExerciseRunContract.IView iView = (ExerciseRunContract.IView) this.mView;
        if (iView != null) {
            iView.showExtraError();
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRunContract.IPresenter
    public boolean initSportData() {
        ExerciseRunContract.IView iView;
        int init = SportRecordV2Manager.getInstance().init(this.mUnId, this.mMinTime, this.mMaxTime, this.mStartTime + 3000, this.mLimitStep);
        if (init == 2 && (iView = (ExerciseRunContract.IView) this.mView) != null) {
            iView.showTimeDown();
        }
        boolean z = init == 1;
        this.mIsReStart = z;
        if (z) {
            this.mLimitStep = SportRecordV2Manager.getInstance().getLimitStep();
            this.mMinTime = SportRecordV2Manager.getInstance().getSelMinRunTime();
            this.mMaxTime = SportRecordV2Manager.getInstance().getMaxRunTime();
        } else {
            CommonApiManager.INSTANCE.getEmitSenseData(new Function2<String, Integer, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRunPImpl$initSportData$1
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(String str, Integer num) {
                    invoke(str, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(@Nullable String str, int i) {
                    try {
                        CommonApiManager commonApiManager = CommonApiManager.INSTANCE;
                        if (str == null) {
                            str = "";
                        }
                        FlowKt.launchIn(commonApiManager.getKeepReceipt(str, 9, -1, SportRecordV2Manager.getInstance().getUUID(), i), ViewModelKt.getViewModelScope(ExerciseRunPImpl.this));
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                }
            });
        }
        return init != 3;
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRunContract.IPresenter
    /* renamed from: isFinish, reason: from getter */
    public boolean getMIsFinish() {
        return this.mIsFinish;
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRunContract.IPresenter
    /* renamed from: isPause, reason: from getter */
    public boolean getMIsPause() {
        return this.mIsPause;
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRunContract.IPresenter
    public boolean isReach() {
        SportRecordV2 sportRecord = SportRecordV2Manager.getInstance().getSportRecord(5, 0);
        return RangesKt.coerceAtLeast(sportRecord.getTotalStep(), this.mTotalStep) >= this.mLimitStep && RangesKt.coerceAtLeast(sportRecord.getTotalTime(), this.mTotalTime) >= ((long) this.mMinTime);
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.RunLocationCallback
    public void latLngChanged(@Nullable MyLocation location) {
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.LocationCallback
    public void locDataChanged(@Nullable SWLatLng latLng, float direction) {
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BasePImpl, com.zjwh.android_wh_physicalfitness.common.IBasePresenter
    public void onDestroy() {
        super.onDestroy();
        stopAlarm();
        RunLocationService runLocationService = this.mLocService;
        if (runLocationService != null) {
            Intrinsics.checkNotNull(runLocationService);
            runLocationService.unRegisterCallback();
            this.mLocService = null;
        }
        if (this.mIsLocOpen) {
            unbindLocService();
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRunContract.IPresenter
    public void onSaveInstanceState(@NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        outState.putLong(EXTRA_KEY_TIME, this.mStartTime);
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.RunLocationCallback
    public void passFivePoint(int fivePointId) {
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRunContract.IPresenter
    public void removeSportRecord() {
        DbUtils.removeSportRecordV2(SportRecordV2Manager.getInstance().getTimestamp());
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.RunLocationCallback
    public void satelliteChanged(int satelliteNum) {
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRunContract.IPresenter
    public void setLocIsOpen() {
        this.mIsLocOpen = true;
    }

    public final void setRunDataEntity(@NotNull RunDataEntity runDataEntity) {
        Intrinsics.checkNotNullParameter(runDataEntity, "<set-?>");
        this.runDataEntity = runDataEntity;
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRunContract.IPresenter
    public void setServiceValid() {
        RunLocationService runLocationService = this.mLocService;
        if (runLocationService != null) {
            runLocationService.setValid();
        }
        this.mIsTimeDown = true;
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.RunLocationCallback
    public void showSpaceTip(boolean isOpenSpace, boolean showRebootTip) {
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.RunLocationCallback
    public void speedChanged(double speed, long avgStep) {
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.RunLocationCallback
    public void stepChanged(int step) {
        this.mTotalStep = step;
        ExerciseRunContract.IView iView = (ExerciseRunContract.IView) this.mView;
        if (iView != null) {
            iView.changeStep(step);
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.LocationWithTimeCallback
    public void timeChanged(long time) {
        this.mTotalTime = time;
        ExerciseRunContract.IView iView = (ExerciseRunContract.IView) this.mView;
        if (iView != null) {
            iView.changeTime(time);
        }
        if (this.mTotalTime >= this.mMaxTime) {
            finishSport(true);
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.RunLocationCallback
    public void tipForceLocation() {
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.RunLocationCallback
    public void tipPauseTime(long pauseTime, boolean showDialog) {
        long runningPauseTime = CacheDataUtils.getExerciseRunRuleModel().getRunningPauseTime() - pauseTime;
        long j = 60;
        long j2 = runningPauseTime / j;
        long j3 = runningPauseTime % j;
        StringBuilder sb = new StringBuilder();
        sb.append("本次锻炼剩余暂停时长：");
        if (j2 > 0) {
            sb.append(j2);
            sb.append("分钟");
        }
        if (j3 > 0) {
            sb.append(j3);
            sb.append("秒");
        }
        if (showDialog) {
            ExerciseRunContract.IView iView = (ExerciseRunContract.IView) this.mView;
            if (iView != null) {
                iView.vibratorPhone(1);
            }
            ExerciseRunContract.IView iView2 = (ExerciseRunContract.IView) this.mView;
            if (iView2 != null) {
                String sb2 = sb.toString();
                Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
                iView2.showPauseTimeTip(sb2);
                return;
            }
            return;
        }
        if (runningPauseTime <= 0) {
            StringBuilder sb3 = new StringBuilder("本次锻炼暂停时间过长，已自动结束");
            Context context = this.mContext;
            if (context != null) {
                String sb4 = sb3.toString();
                Intrinsics.checkNotNullExpressionValue(sb4, "toString(...)");
                showNotification(context, sb4);
            }
            finishSport(true);
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRunContract.IPresenter
    public synchronized void unbindLocService() {
        try {
            try {
                if (this.mIsServiceBind && this.mIsLocOpen) {
                    ExerciseRunContract.IView iView = (ExerciseRunContract.IView) this.mView;
                    if (iView != null) {
                        iView.unbindLocService(this.mLocationConn);
                    }
                    this.mLocService = null;
                    this.mIsServiceBind = false;
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.RunLocationCallback
    public void zoomTo(float zoom) {
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.RunLocationCallback
    public void passFivePoint(int fivePointId, boolean isComplete, int passCount) {
    }
}
