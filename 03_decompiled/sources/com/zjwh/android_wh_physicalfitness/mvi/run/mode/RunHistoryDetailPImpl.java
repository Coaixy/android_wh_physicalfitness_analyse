package com.zjwh.android_wh_physicalfitness.mvi.run.mode;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.lifecycle.ViewModelKt;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.huawei.hms.ads.jsb.constant.Constant;
import com.huawei.openalliance.ad.views.PPSLabelView;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.advertise.AdManager;
import com.zjwh.android_wh_physicalfitness.advertise.AdPosition;
import com.zjwh.android_wh_physicalfitness.common.BasePImpl;
import com.zjwh.android_wh_physicalfitness.config.MyKey;
import com.zjwh.android_wh_physicalfitness.entity.BlueToothUploadMsg;
import com.zjwh.android_wh_physicalfitness.entity.GetDrawChanceBean;
import com.zjwh.android_wh_physicalfitness.entity.HistoryRefresh;
import com.zjwh.android_wh_physicalfitness.entity.LocJsonEntity;
import com.zjwh.android_wh_physicalfitness.entity.OutdoorDecoder;
import com.zjwh.android_wh_physicalfitness.entity.PointJsonEntity;
import com.zjwh.android_wh_physicalfitness.entity.PrizeListBean;
import com.zjwh.android_wh_physicalfitness.entity.RunAreaModels;
import com.zjwh.android_wh_physicalfitness.entity.UploadFormatEntity;
import com.zjwh.android_wh_physicalfitness.entity.database.FivePoint;
import com.zjwh.android_wh_physicalfitness.entity.database.MyLocation;
import com.zjwh.android_wh_physicalfitness.entity.database.RunBlueToothBean;
import com.zjwh.android_wh_physicalfitness.entity.database.SpeedPerTenSec;
import com.zjwh.android_wh_physicalfitness.entity.database.StepsPerTenSec;
import com.zjwh.android_wh_physicalfitness.entity.eventbus.MainDataEvt;
import com.zjwh.android_wh_physicalfitness.entity.eventbus.RunCompleteInfoEvt;
import com.zjwh.android_wh_physicalfitness.entity.homepage.ActivityBean;
import com.zjwh.android_wh_physicalfitness.entity.rundata.RunDataEntity;
import com.zjwh.android_wh_physicalfitness.entity.sport.AnalysisStateBean;
import com.zjwh.android_wh_physicalfitness.entity.sport.CompleteConditionBean;
import com.zjwh.android_wh_physicalfitness.entity.sport.GeoFenceBean;
import com.zjwh.android_wh_physicalfitness.entity.sport.GeoFencesBean;
import com.zjwh.android_wh_physicalfitness.entity.sport.GeoFencesPointBean;
import com.zjwh.android_wh_physicalfitness.entity.sport.RunCompleteInfoBean;
import com.zjwh.android_wh_physicalfitness.entity.sport.RunHistoryDetailBean;
import com.zjwh.android_wh_physicalfitness.httpmanager.entity.HttpResult;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.mvi.WebViewActivity;
import com.zjwh.android_wh_physicalfitness.mvi.run.PaceChartFromLocationsKt;
import com.zjwh.android_wh_physicalfitness.mvi.run.RunHistoryDetailActivity;
import com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryDetailContract;
import com.zjwh.android_wh_physicalfitness.net.CommonApiManager;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.utils.CacheDataUtils;
import com.zjwh.android_wh_physicalfitness.utils.DateUtil;
import com.zjwh.android_wh_physicalfitness.utils.DbUtils;
import com.zjwh.android_wh_physicalfitness.utils.GZipHelper;
import com.zjwh.android_wh_physicalfitness.utils.GsonUtil;
import com.zjwh.android_wh_physicalfitness.utils.HttpUtil;
import com.zjwh.android_wh_physicalfitness.utils.MyRunningGoalStore;
import com.zjwh.android_wh_physicalfitness.utils.SafeAsyncTask;
import com.zjwh.android_wh_physicalfitness.utils.ToastUtil;
import com.zjwh.android_wh_physicalfitness.utils.Utils;
import com.zjwh.android_wh_physicalfitness.utils.log.Log;
import com.zjwh.android_wh_physicalfitness.utils.rundata.RunDataUploadManger;
import com.zjwh.sw.map.entity.LineBean;
import com.zjwh.sw.map.entity.SWFixedPoint;
import com.zjwh.sw.map.entity.SWLatLng;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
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
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;
import org.xutils.DbManager;
import org.xutils.ex.DbException;

@Metadata(d1 = {"\u0000È\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0016\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00012\u00020\u0003B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0002\u0010\u0007J\u0018\u0010N\u001a\u00020,2\u000e\u0010O\u001a\n\u0012\u0004\u0012\u000205\u0018\u00010&H\u0002J\b\u0010P\u001a\u00020QH\u0002J\b\u0010R\u001a\u00020QH\u0002J\b\u0010S\u001a\u00020QH\u0002J\b\u0010T\u001a\u00020QH\u0002J\b\u0010U\u001a\u00020QH\u0016J\u0010\u0010V\u001a\u00020Q2\u0006\u0010W\u001a\u00020,H\u0016J\b\u0010X\u001a\u00020QH\u0002J \u0010Y\u001a\b\u0012\u0004\u0012\u00020Z0&2\b\u0010[\u001a\u0004\u0018\u00010\\2\u0006\u0010]\u001a\u00020^H\u0002J\u0010\u0010_\u001a\u00020Q2\u0006\u0010`\u001a\u00020\tH\u0016J\b\u0010a\u001a\u00020\tH\u0016J\b\u0010b\u001a\u00020QH\u0002J\b\u0010c\u001a\u0004\u0018\u00010\u0005J\n\u0010d\u001a\u0004\u0018\u00010$H\u0016J\b\u0010e\u001a\u00020QH\u0002J\b\u0010f\u001a\u00020QH\u0002J\b\u0010g\u001a\u00020\tH\u0016J\u000e\u0010h\u001a\b\u0012\u0004\u0012\u00020.0&H\u0016J\b\u0010i\u001a\u00020\u0012H\u0016J\b\u0010j\u001a\u00020\u0012H\u0016J\u0012\u0010k\u001a\u00020Q2\b\u0010l\u001a\u0004\u0018\u00010mH\u0007J\u0006\u0010n\u001a\u00020QJ\u0006\u0010o\u001a\u00020QJ\b\u0010p\u001a\u00020\tH\u0016J\n\u0010q\u001a\u0004\u0018\u00010:H\u0016J*\u0010r\u001a\u00020Q2\u0006\u0010s\u001a\u00020,2\b\u0010t\u001a\u0004\u0018\u00010,2\u0006\u0010u\u001a\u00020)2\u0006\u0010v\u001a\u00020IH\u0002J\b\u0010w\u001a\u00020QH\u0002J\b\u0010x\u001a\u00020\u0012H\u0002J\b\u0010y\u001a\u00020\u0012H\u0016J\u0012\u0010z\u001a\u00020Q2\b\u0010{\u001a\u0004\u0018\u00010|H\u0016J\u0010\u0010}\u001a\u00020Q2\u0006\u0010\u0004\u001a\u00020\u0005H\u0002J\b\u0010~\u001a\u00020QH\u0002J\b\u0010\u007f\u001a\u00020QH\u0016J\t\u0010\u0080\u0001\u001a\u00020\u0012H\u0016J\t\u0010\u0081\u0001\u001a\u00020QH\u0016J\t\u0010\u0082\u0001\u001a\u00020QH\u0016J\u0014\u0010\u0083\u0001\u001a\u00020Q2\t\u0010\u0084\u0001\u001a\u0004\u0018\u00010|H\u0016J\t\u0010\u0085\u0001\u001a\u00020QH\u0016J\t\u0010\u0086\u0001\u001a\u00020QH\u0016J\t\u0010\u0087\u0001\u001a\u00020QH\u0016J\u0012\u0010\u0088\u0001\u001a\u00020Q2\u0007\u0010\u0089\u0001\u001a\u00020,H\u0016J\t\u0010\u008a\u0001\u001a\u00020QH\u0002J\u0012\u0010\u008b\u0001\u001a\u00020,2\u0007\u0010\u008c\u0001\u001a\u00020,H\u0002J\t\u0010\u008d\u0001\u001a\u00020QH\u0002J\u0007\u0010\u008e\u0001\u001a\u00020QJ\t\u0010\u008f\u0001\u001a\u00020QH\u0016J\t\u0010\u0090\u0001\u001a\u00020QH\u0002J\t\u0010\u0091\u0001\u001a\u00020QH\u0002R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u000b\"\u0004\b\u0010\u0010\rR\u001a\u0010\u0011\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0013\"\u0004\b\u0017\u0010\u0015R\u000e\u0010\u0018\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0019\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u001e¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0010\u0010!\u001a\u0004\u0018\u00010\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010#\u001a\u0004\u0018\u00010$X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010%\u001a\n\u0012\u0004\u0012\u00020'\u0018\u00010&X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020)X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010*\u001a\b\u0012\u0004\u0012\u00020,0+X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010-\u001a\n\u0012\u0004\u0012\u00020.\u0018\u00010+X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010/\u001a\u0004\u0018\u00010,X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00102\u001a\u0004\u0018\u000103X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u00104\u001a\n\u0012\u0004\u0012\u000205\u0018\u00010&X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020,X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00109\u001a\u0004\u0018\u00010:X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010;\u001a\u0004\u0018\u00010,X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020,X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010=\u001a\n\u0012\u0004\u0012\u00020>\u0018\u00010&X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020,X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010A\u001a\n\u0012\u0004\u0012\u00020B\u0018\u00010&X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010E\u001a\u0004\u0018\u00010,X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010F\u001a\u0004\u0018\u00010GX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010H\u001a\u00020IX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010M¨\u0006\u0092\u0001"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/run/mode/RunHistoryDetailPImpl;", "Lcom/zjwh/android_wh_physicalfitness/common/BasePImpl;", "Lcom/zjwh/android_wh_physicalfitness/mvi/run/mode/RunHistoryDetailContract$IView;", "Lcom/zjwh/android_wh_physicalfitness/mvi/run/mode/RunHistoryDetailContract$IPresenter;", "context", "Landroid/content/Context;", "view", "(Landroid/content/Context;Lcom/zjwh/android_wh_physicalfitness/mvi/run/mode/RunHistoryDetailContract$IView;)V", "faceCheckState", "", "getFaceCheckState", "()I", "setFaceCheckState", "(I)V", "faceTimes", "getFaceTimes", "setFaceTimes", "isCheckStatus", "", "()Z", "setCheckStatus", "(Z)V", "isRunFaceCheck", "setRunFaceCheck", "isSessionIdPause", WebViewActivity.ISUNCOMPRESS, "locJsonEntity", "Lcom/zjwh/android_wh_physicalfitness/entity/LocJsonEntity;", "mAvgStepFreq", "mContext", "Ljava/lang/ref/WeakReference;", "getMContext", "()Ljava/lang/ref/WeakReference;", "mDbManager", "Lorg/xutils/DbManager;", "mDrawChanceBean", "Lcom/zjwh/android_wh_physicalfitness/entity/GetDrawChanceBean;", "mFivePoints", "", "Lcom/zjwh/android_wh_physicalfitness/entity/database/FivePoint;", "mFlag", "", "mHasNotUploadMsg", "", "", "mInvaliSectionList", "Lcom/zjwh/android_wh_physicalfitness/entity/sport/AnalysisStateBean;", "mLapsJson", "mNeedShowRunCompleteDialog", "mNeedShowShareDialog", "mObsData", "Lorg/json/JSONObject;", "mPoints", "Lcom/zjwh/android_wh_physicalfitness/entity/database/MyLocation;", "mRecordId", "mRrId", "mRunFaceCheck", "mRunHistoryDetailBean", "Lcom/zjwh/android_wh_physicalfitness/entity/sport/RunHistoryDetailBean;", "mSegmentJson", "mSpeedPerTenSec", "mSpeedPerTenSecList", "Lcom/zjwh/android_wh_physicalfitness/entity/database/SpeedPerTenSec;", "mSportsType", "mStepsPerTenSec", "mStepsPerTenSecList", "Lcom/zjwh/android_wh_physicalfitness/entity/database/StepsPerTenSec;", "mTotalSteps", "mUnValidQueueCount", "mUuId", "pointJsonEntity", "Lcom/zjwh/android_wh_physicalfitness/entity/PointJsonEntity;", "runHistoryDataEntity", "Lcom/zjwh/android_wh_physicalfitness/entity/rundata/RunDataEntity;", "getRunHistoryDataEntity", "()Lcom/zjwh/android_wh_physicalfitness/entity/rundata/RunDataEntity;", "setRunHistoryDataEntity", "(Lcom/zjwh/android_wh_physicalfitness/entity/rundata/RunDataEntity;)V", "buildPaceJson", "points", "clearLocalGoalOnUploadFail", "", "drawFivePoint", "drawGeoFence", "drawLineAndStartEndPoint", "drawPointAndLine", "editSportMoodImg", "imgPath", "emitSenseData", "filterGeoFences", "Lcom/zjwh/android_wh_physicalfitness/entity/sport/GeoFencesBean;", "geoFence", "Lcom/zjwh/android_wh_physicalfitness/entity/sport/GeoFenceBean;", "runAreaModels", "Lcom/zjwh/android_wh_physicalfitness/entity/RunAreaModels;", "getActivityConfig", WebViewActivity.SPORT_TYPE, "getAppealStatus", "getCodeDialog", "getContext", "getDrawChanceBean", "getEmitSenseData", "getFaceRecord", "getFaceTime", "getInvalidSection", "getIsCheckStatus", "getIsRunFaceCheck", "getJPushMsg", "evt", "Lcom/zjwh/android_wh_physicalfitness/entity/eventbus/RunCompleteInfoEvt;", "getNetData", "getObsData", "getRRID", "getRunHistoryDetailBean", "getUploadObsError", "errorMessage", "errorCode", "startTime", "runDataEntity", "handleAndShowData", "hasNotUploadMsg", "hasUploadRecord", "initExtra", "bundle", "Landroid/os/Bundle;", "initGt3Utils", "loadLocalData", "loadSportRecord", "needShowRunCompleteDialog", "onConfigurationChanged", "onDestroy", "onSaveInstanceState", "outState", "requestAd", "requestRunCompleteDialogInfo", "requestSportRecord", "setAppealSuccess", "statusInfo", "setBottomView", "toCompatStateEmoji", "rawEmoji", "uploadBlueToothMsg", "uploadObs", "uploadRecord", "uploadScore", "uploadSuccess", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class RunHistoryDetailPImpl extends BasePImpl<RunHistoryDetailContract.IView> implements RunHistoryDetailContract.IPresenter {
    private int faceCheckState;
    private int faceTimes;
    private boolean isCheckStatus;
    private boolean isRunFaceCheck;
    private boolean isSessionIdPause;
    private boolean isUncompress;

    @Nullable
    private LocJsonEntity locJsonEntity;
    private int mAvgStepFreq;

    @NotNull
    private final WeakReference<Context> mContext;

    @Nullable
    private DbManager mDbManager;

    @Nullable
    private GetDrawChanceBean mDrawChanceBean;

    @Nullable
    private List<? extends FivePoint> mFivePoints;
    private long mFlag;

    @NotNull
    private List<String> mHasNotUploadMsg;

    @Nullable
    private List<AnalysisStateBean> mInvaliSectionList;

    @Nullable
    private String mLapsJson;
    private boolean mNeedShowRunCompleteDialog;
    private boolean mNeedShowShareDialog;

    @Nullable
    private JSONObject mObsData;

    @Nullable
    private List<? extends MyLocation> mPoints;
    private int mRecordId;
    private int mRrId;

    @NotNull
    private String mRunFaceCheck;

    @Nullable
    private RunHistoryDetailBean mRunHistoryDetailBean;

    @Nullable
    private String mSegmentJson;

    @NotNull
    private String mSpeedPerTenSec;

    @Nullable
    private List<? extends SpeedPerTenSec> mSpeedPerTenSecList;
    private int mSportsType;

    @NotNull
    private String mStepsPerTenSec;

    @Nullable
    private List<? extends StepsPerTenSec> mStepsPerTenSecList;
    private int mTotalSteps;
    private int mUnValidQueueCount;

    @Nullable
    private String mUuId;

    @Nullable
    private PointJsonEntity pointJsonEntity;

    @NotNull
    private RunDataEntity runHistoryDataEntity;

    /* JADX WARN: Multi-variable type inference failed */
    public RunHistoryDetailPImpl(@NotNull Context context, @Nullable RunHistoryDetailContract.IView iView) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.mContext = new WeakReference<>(context);
        this.mFlag = -1L;
        this.mRecordId = -1;
        this.mRrId = -1;
        this.mHasNotUploadMsg = new ArrayList();
        this.isSessionIdPause = true;
        this.mStepsPerTenSec = "";
        this.mSpeedPerTenSec = "";
        this.mRunFaceCheck = "";
        this.isRunFaceCheck = true;
        this.runHistoryDataEntity = new RunDataEntity("0", "", "", "", "", "", "", "", "", "", false, 0L, null, "", 0);
        this.mView = iView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String buildPaceJson(List<? extends MyLocation> points) {
        Map buildPaceChartPayloadFromLocations$default = PaceChartFromLocationsKt.buildPaceChartPayloadFromLocations$default(points, false, 2, null);
        if (buildPaceChartPayloadFromLocations$default.isEmpty()) {
            return "{}";
        }
        String json = GsonUtil.getInstance().toJson(buildPaceChartPayloadFromLocations$default);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void clearLocalGoalOnUploadFail() {
        RunHistoryDetailBean runHistoryDetailBean = this.mRunHistoryDetailBean;
        if (runHistoryDetailBean != null) {
            int sportType = runHistoryDetailBean.getSportType();
            MyRunningGoalStore myRunningGoalStore = MyRunningGoalStore.INSTANCE;
            MyRunningGoalStore.RunType runTypeFromSportType = myRunningGoalStore.runTypeFromSportType(sportType);
            if (runTypeFromSportType != null) {
                myRunningGoalStore.clear(runTypeFromSportType);
            }
        }
    }

    private final void drawFivePoint() {
        new SafeAsyncTask<List<? extends SWFixedPoint>>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryDetailPImpl$drawFivePoint$1
            @Override // java.util.concurrent.Callable
            @NotNull
            public List<SWFixedPoint> call() {
                List list;
                int i;
                int i2;
                List list2;
                List list3;
                ArrayList arrayList = new ArrayList();
                list = RunHistoryDetailPImpl.this.mFivePoints;
                if (list != null) {
                    list2 = RunHistoryDetailPImpl.this.mFivePoints;
                    Intrinsics.checkNotNull(list2);
                    if (!list2.isEmpty()) {
                        list3 = RunHistoryDetailPImpl.this.mFivePoints;
                        Intrinsics.checkNotNull(list3);
                        for (Iterator it = list3.iterator(); it.hasNext(); it = it) {
                            FivePoint fivePoint = (FivePoint) it.next();
                            arrayList.add(new SWFixedPoint(fivePoint.getLat(), fivePoint.getLon(), fivePoint.getGlat(), fivePoint.getGlon(), fivePoint.getIsFixed(), fivePoint.getPosition(), fivePoint.getIsPass(), fivePoint.getPointName()));
                        }
                        return arrayList;
                    }
                }
                i = RunHistoryDetailPImpl.this.mSportsType;
                if (i != 4) {
                    i2 = RunHistoryDetailPImpl.this.mSportsType;
                    if (i2 != 6) {
                        ToastUtil.INSTANCE.show("数据异常！");
                    }
                }
                return arrayList;
            }

            @Override // com.zjwh.android_wh_physicalfitness.utils.SafeAsyncTask
            public void onSuccess(@Nullable List<? extends SWFixedPoint> list) throws Exception {
                Object obj;
                Object obj2;
                int i;
                RunHistoryDetailBean runHistoryDetailBean;
                RunHistoryDetailBean runHistoryDetailBean2;
                int policy;
                super.onSuccess((RunHistoryDetailPImpl$drawFivePoint$1) list);
                obj = ((BasePImpl) RunHistoryDetailPImpl.this).mView;
                if (obj != null) {
                    obj2 = ((BasePImpl) RunHistoryDetailPImpl.this).mView;
                    Intrinsics.checkNotNull(obj2);
                    RunHistoryDetailContract.IView iView = (RunHistoryDetailContract.IView) obj2;
                    i = RunHistoryDetailPImpl.this.mSportsType;
                    runHistoryDetailBean = RunHistoryDetailPImpl.this.mRunHistoryDetailBean;
                    if (runHistoryDetailBean == null) {
                        policy = 0;
                    } else {
                        runHistoryDetailBean2 = RunHistoryDetailPImpl.this.mRunHistoryDetailBean;
                        Intrinsics.checkNotNull(runHistoryDetailBean2);
                        policy = runHistoryDetailBean2.getPolicy();
                    }
                    iView.setFivePoint(list, i, policy);
                }
            }
        }.execute();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void drawGeoFence() {
        RunAreaModels runAreaModels;
        List<GeoFencesBean> geoFences;
        PointJsonEntity pointJsonEntity = this.pointJsonEntity;
        Intrinsics.checkNotNull(pointJsonEntity);
        if (pointJsonEntity.getGeoFencesJson() != null) {
            Gson gsonUtil = GsonUtil.getInstance();
            PointJsonEntity pointJsonEntity2 = this.pointJsonEntity;
            Intrinsics.checkNotNull(pointJsonEntity2);
            List<GeoFencesBean> list = (List) gsonUtil.fromJson(pointJsonEntity2.getGeoFencesJson(), new TypeToken<List<? extends GeoFencesBean>>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryDetailPImpl$drawGeoFence$geoFencesBeanList$1
            }.getType());
            if (list != null) {
                for (GeoFencesBean geoFencesBean : list) {
                    ArrayList arrayList = new ArrayList();
                    for (GeoFencesPointBean geoFencesPointBean : geoFencesBean.getPoints()) {
                        arrayList.add(new SWLatLng(geoFencesPointBean.getGlat(), geoFencesPointBean.getGlon(), geoFencesPointBean.getLat(), geoFencesPointBean.getLng()));
                    }
                    T t = this.mView;
                    if (t != 0) {
                        Intrinsics.checkNotNull(t);
                        ((RunHistoryDetailContract.IView) t).drawGeoFence(arrayList);
                    }
                }
                return;
            }
            return;
        }
        GeoFenceBean geoFence = CacheDataUtils.getGeoFence();
        try {
            List<RunAreaModels> runAreaModelsList = CacheDataUtils.getRunAreaModelsList();
            Intrinsics.checkNotNullExpressionValue(runAreaModelsList, "getRunAreaModelsList(...)");
            Iterator<RunAreaModels> it = runAreaModelsList.iterator();
            while (it.hasNext()) {
                runAreaModels = it.next();
                PointJsonEntity pointJsonEntity3 = this.pointJsonEntity;
                Intrinsics.checkNotNull(pointJsonEntity3);
                Integer runAreaId = pointJsonEntity3.getRunAreaId();
                int id = runAreaModels.getId();
                if (runAreaId != null && runAreaId.intValue() == id) {
                    break;
                }
            }
        } catch (NullPointerException unused) {
            Log.d("日志-", "跑区为空");
        }
        runAreaModels = null;
        if (geoFence == null || (geoFences = geoFence.getGeoFences()) == null) {
            return;
        }
        if (runAreaModels != null) {
            geoFences = filterGeoFences(geoFence, runAreaModels);
        }
        for (GeoFencesBean geoFencesBean2 : geoFences) {
            ArrayList arrayList2 = new ArrayList();
            for (GeoFencesPointBean geoFencesPointBean2 : geoFencesBean2.getPoints()) {
                arrayList2.add(new SWLatLng(geoFencesPointBean2.getGlat(), geoFencesPointBean2.getGlon(), geoFencesPointBean2.getLat(), geoFencesPointBean2.getLng()));
            }
            T t2 = this.mView;
            if (t2 != 0) {
                Intrinsics.checkNotNull(t2);
                ((RunHistoryDetailContract.IView) t2).drawGeoFence(arrayList2);
            }
        }
    }

    private final void drawLineAndStartEndPoint() {
        new SafeAsyncTask<List<? extends LineBean>>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryDetailPImpl$drawLineAndStartEndPoint$1
            @Override // com.zjwh.android_wh_physicalfitness.utils.SafeAsyncTask
            public void onPreExecute() throws Exception {
                List list;
                List list2;
                super.onPreExecute();
                list = RunHistoryDetailPImpl.this.mPoints;
                Log.d("日志-", "mPoints====" + list);
                list2 = RunHistoryDetailPImpl.this.mPoints;
                if (list2 == null) {
                    ToastUtil.INSTANCE.show("数据异常，无法绘制线路！");
                }
            }

            @Override // java.util.concurrent.Callable
            @Nullable
            public List<LineBean> call() {
                List list;
                List<MyLocation> list2;
                Object obj;
                Object obj2;
                Object obj3;
                Object obj4;
                list = RunHistoryDetailPImpl.this.mPoints;
                if (list == null) {
                    return null;
                }
                ArrayList arrayList = new ArrayList();
                list2 = RunHistoryDetailPImpl.this.mPoints;
                Intrinsics.checkNotNull(list2);
                for (MyLocation myLocation : list2) {
                    if (myLocation.getType() != -1) {
                        SWLatLng sWLatLng = new SWLatLng(myLocation.getgLat(), myLocation.getgLng(), myLocation.getLat(), myLocation.getLng());
                        arrayList.add(new LineBean(sWLatLng, myLocation.getType(), myLocation.getSpeed(), myLocation.getBdD()));
                        if (myLocation.getType() == 5) {
                            obj3 = ((BasePImpl) RunHistoryDetailPImpl.this).mView;
                            if (obj3 != null) {
                                obj4 = ((BasePImpl) RunHistoryDetailPImpl.this).mView;
                                Intrinsics.checkNotNull(obj4);
                                ((RunHistoryDetailContract.IView) obj4).setStartPoint(sWLatLng);
                            }
                        }
                        if (myLocation.getType() == 6) {
                            obj = ((BasePImpl) RunHistoryDetailPImpl.this).mView;
                            if (obj != null) {
                                obj2 = ((BasePImpl) RunHistoryDetailPImpl.this).mView;
                                Intrinsics.checkNotNull(obj2);
                                ((RunHistoryDetailContract.IView) obj2).setEndPoint(sWLatLng);
                            }
                        }
                    }
                }
                return arrayList;
            }

            @Override // com.zjwh.android_wh_physicalfitness.utils.SafeAsyncTask
            public void onSuccess(@Nullable List<? extends LineBean> list) throws Exception {
                Object obj;
                Object obj2;
                RunHistoryDetailBean runHistoryDetailBean;
                super.onSuccess((RunHistoryDetailPImpl$drawLineAndStartEndPoint$1) list);
                List<? extends LineBean> list2 = list;
                if (list2 == null || list2.isEmpty()) {
                    return;
                }
                obj = ((BasePImpl) RunHistoryDetailPImpl.this).mView;
                if (obj != null) {
                    for (LineBean lineBean : list) {
                        if (lineBean != null) {
                            runHistoryDetailBean = RunHistoryDetailPImpl.this.mRunHistoryDetailBean;
                            Intrinsics.checkNotNull(runHistoryDetailBean);
                            lineBean.setCheckInterval(runHistoryDetailBean.isCheckInterval());
                        }
                    }
                    obj2 = ((BasePImpl) RunHistoryDetailPImpl.this).mView;
                    Intrinsics.checkNotNull(obj2);
                    ((RunHistoryDetailContract.IView) obj2).addLine(list);
                }
            }
        }.execute();
    }

    private final void emitSenseData() {
        RunHistoryDetailBean runHistoryDetailBean = this.mRunHistoryDetailBean;
        String geeToken = runHistoryDetailBean != null ? runHistoryDetailBean.getGeeToken() : null;
        RunHistoryDetailBean runHistoryDetailBean2 = this.mRunHistoryDetailBean;
        AppExtendKt.log(geeToken + PPSLabelView.Code + (runHistoryDetailBean2 != null ? Integer.valueOf(runHistoryDetailBean2.getErrorCode()) : null));
        FlowKt.launchIn(CommonApiManager.INSTANCE.getSystemTime(new HttpCallback<Long>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryDetailPImpl$emitSenseData$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
                Object obj;
                Object obj2;
                RunHistoryDetailPImpl.this.clearLocalGoalOnUploadFail();
                obj = ((BasePImpl) RunHistoryDetailPImpl.this).mView;
                if (obj != null) {
                    obj2 = ((BasePImpl) RunHistoryDetailPImpl.this).mView;
                    Intrinsics.checkNotNull(obj2);
                    ((RunHistoryDetailContract.IView) obj2).uploadRecordFail();
                }
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable Long result) {
                Object obj;
                Object obj2;
                if (result != null) {
                    AppExtendKt.log("得到网络时间" + result);
                    long minutes = TimeUnit.MILLISECONDS.toMinutes(Math.abs(System.currentTimeMillis() - result.longValue()));
                    AppExtendKt.log("获取网络时间与本地时间时间差" + minutes);
                    if (minutes <= 5) {
                        RunHistoryDetailPImpl.this.uploadObs();
                        return;
                    }
                    obj = ((BasePImpl) RunHistoryDetailPImpl.this).mView;
                    if (obj != null) {
                        obj2 = ((BasePImpl) RunHistoryDetailPImpl.this).mView;
                        Intrinsics.checkNotNull(obj2);
                        ((RunHistoryDetailContract.IView) obj2).showHandleNetworkTime();
                    }
                }
            }
        }), ViewModelKt.getViewModelScope(this));
    }

    private final List<GeoFencesBean> filterGeoFences(GeoFenceBean geoFence, RunAreaModels runAreaModels) {
        if (geoFence == null || geoFence.getGeoFences() == null || geoFence.getGeoFences().isEmpty()) {
            return CollectionsKt.emptyList();
        }
        HashMap hashMap = new HashMap();
        for (GeoFencesBean geoFencesBean : geoFence.getGeoFences()) {
            Integer valueOf = Integer.valueOf(geoFencesBean.getId());
            Intrinsics.checkNotNull(geoFencesBean);
            hashMap.put(valueOf, geoFencesBean);
        }
        List<Integer> fenceIds = runAreaModels.getFenceIds();
        ArrayList arrayList = new ArrayList();
        Iterator<Integer> it = fenceIds.iterator();
        while (it.hasNext()) {
            GeoFencesBean geoFencesBean2 = (GeoFencesBean) hashMap.get(Integer.valueOf(it.next().intValue()));
            if (geoFencesBean2 != null) {
                arrayList.add(geoFencesBean2);
            }
        }
        return arrayList;
    }

    private final void getCodeDialog() {
        emitSenseData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void getEmitSenseData() {
        CommonApiManager.INSTANCE.getEmitSenseData(new Function2<String, Integer, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryDetailPImpl$getEmitSenseData$1
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(String str, Integer num) {
                invoke(str, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(@Nullable String str, int i) {
                RunHistoryDetailBean runHistoryDetailBean;
                RunHistoryDetailBean runHistoryDetailBean2;
                runHistoryDetailBean = RunHistoryDetailPImpl.this.mRunHistoryDetailBean;
                if (runHistoryDetailBean != null) {
                    runHistoryDetailBean.setErrorCode(i);
                }
                runHistoryDetailBean2 = RunHistoryDetailPImpl.this.mRunHistoryDetailBean;
                if (runHistoryDetailBean2 != null) {
                    runHistoryDetailBean2.setGeeToken(str);
                }
                RunHistoryDetailPImpl.this.isSessionIdPause = false;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void getFaceRecord() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new RunHistoryDetailPImpl$getFaceRecord$1(this, null), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void getUploadObsError(String errorMessage, String errorCode, long startTime, final RunDataEntity runDataEntity) {
        FlowKt.launchIn(CommonApiManager.INSTANCE.getUploadObsError(errorMessage, errorCode, startTime, runDataEntity, new HttpCallback<String>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryDetailPImpl$getUploadObsError$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
                Object obj;
                RunHistoryDetailPImpl.this.clearLocalGoalOnUploadFail();
                obj = ((BasePImpl) RunHistoryDetailPImpl.this).mView;
                RunHistoryDetailContract.IView iView = (RunHistoryDetailContract.IView) obj;
                if (iView != null) {
                    iView.uploadRecordFail();
                }
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable String result) {
                Object obj;
                RunHistoryDetailPImpl.this.clearLocalGoalOnUploadFail();
                obj = ((BasePImpl) RunHistoryDetailPImpl.this).mView;
                RunHistoryDetailContract.IView iView = (RunHistoryDetailContract.IView) obj;
                if (iView != null) {
                    iView.uploadRecordFail();
                }
                runDataEntity.setUploadSuccess(true);
                RunDataUploadManger.INSTANCE.update(runDataEntity);
            }
        }), ViewModelKt.getViewModelScope(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleAndShowData() {
        String str;
        int i;
        boolean z;
        String compatStateEmoji;
        String str2;
        String str3;
        Object obj;
        RunHistoryDetailBean runHistoryDetailBean = this.mRunHistoryDetailBean;
        if (runHistoryDetailBean != null) {
            Intrinsics.checkNotNull(runHistoryDetailBean);
            RunHistoryDetailBean runHistoryDetailBean2 = this.mRunHistoryDetailBean;
            Intrinsics.checkNotNull(runHistoryDetailBean2);
            if (runHistoryDetailBean2.getIsUpload()) {
                RunHistoryDetailBean runHistoryDetailBean3 = this.mRunHistoryDetailBean;
                Intrinsics.checkNotNull(runHistoryDetailBean3);
                str = runHistoryDetailBean3.getStatusInfo();
            } else {
                str = "成绩已暂时保存至本地，请于3天内上传成绩";
            }
            runHistoryDetailBean.setStatusInfo(str);
            setBottomView();
            ArrayList arrayList = new ArrayList();
            if (this.mInvaliSectionList == null) {
                this.mInvaliSectionList = new ArrayList();
            }
            List<AnalysisStateBean> list = this.mInvaliSectionList;
            Intrinsics.checkNotNull(list);
            if (list.size() <= 0) {
                RunHistoryDetailBean runHistoryDetailBean4 = this.mRunHistoryDetailBean;
                Intrinsics.checkNotNull(runHistoryDetailBean4);
                if (!TextUtils.isEmpty(runHistoryDetailBean4.getSegmentJson())) {
                    Gson gsonUtil = GsonUtil.getInstance();
                    RunHistoryDetailBean runHistoryDetailBean5 = this.mRunHistoryDetailBean;
                    Intrinsics.checkNotNull(runHistoryDetailBean5);
                    List<AnalysisStateBean> list2 = (List) gsonUtil.fromJson(runHistoryDetailBean5.getSegmentJson(), new TypeToken<List<? extends AnalysisStateBean>>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryDetailPImpl$handleAndShowData$tempList$1
                    }.getType());
                    if (list2 != null && (!list2.isEmpty())) {
                        for (AnalysisStateBean analysisStateBean : list2) {
                            if (!analysisStateBean.isValid()) {
                                List<AnalysisStateBean> list3 = this.mInvaliSectionList;
                                Intrinsics.checkNotNull(list3);
                                list3.add(analysisStateBean);
                                this.mUnValidQueueCount++;
                            }
                        }
                    }
                }
            }
            RunHistoryDetailBean runHistoryDetailBean6 = this.mRunHistoryDetailBean;
            Intrinsics.checkNotNull(runHistoryDetailBean6);
            if (runHistoryDetailBean6.getIsUpload()) {
                RunHistoryDetailBean runHistoryDetailBean7 = this.mRunHistoryDetailBean;
                Intrinsics.checkNotNull(runHistoryDetailBean7);
                if (runHistoryDetailBean7.getComplete()) {
                    RunHistoryDetailBean runHistoryDetailBean8 = this.mRunHistoryDetailBean;
                    Intrinsics.checkNotNull(runHistoryDetailBean8);
                    if (runHistoryDetailBean8.getStatus() == 0) {
                        int i2 = R.drawable.bg_card_primary;
                        String compatStateEmoji2 = toCompatStateEmoji("👏");
                        RunHistoryDetailBean runHistoryDetailBean9 = this.mRunHistoryDetailBean;
                        Intrinsics.checkNotNull(runHistoryDetailBean9);
                        List<CompleteConditionBean> reasonList = runHistoryDetailBean9.getReasonList();
                        Intrinsics.checkNotNullExpressionValue(reasonList, "getReasonList(...)");
                        Iterator<T> it = reasonList.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                obj = it.next();
                                if (((CompleteConditionBean) obj).getCompleteStatus() == 2) {
                                    break;
                                }
                            } else {
                                obj = null;
                                break;
                            }
                        }
                        i = i2;
                        z = obj != null;
                        str2 = "成绩达标";
                        str3 = str2;
                        compatStateEmoji = compatStateEmoji2;
                    }
                }
                i = R.drawable.bg_card_primary;
                z = true;
                compatStateEmoji = toCompatStateEmoji("😢");
                str2 = "成绩未达标";
                str3 = str2;
            } else {
                i = R.drawable.bg_card_primary;
                compatStateEmoji = toCompatStateEmoji("⚠️");
                z = false;
                str2 = "成绩未上传";
                str3 = "本地跑步数据未上传";
            }
            RunHistoryDetailBean runHistoryDetailBean10 = this.mRunHistoryDetailBean;
            Intrinsics.checkNotNull(runHistoryDetailBean10);
            double speed = runHistoryDetailBean10.getSpeed();
            T t = this.mView;
            if (t != 0) {
                Intrinsics.checkNotNull(t);
                RunHistoryDetailContract.IView iView = (RunHistoryDetailContract.IView) t;
                RunHistoryDetailBean runHistoryDetailBean11 = this.mRunHistoryDetailBean;
                Intrinsics.checkNotNull(runHistoryDetailBean11);
                double totalDis = runHistoryDetailBean11.getTotalDis();
                RunHistoryDetailBean runHistoryDetailBean12 = this.mRunHistoryDetailBean;
                Intrinsics.checkNotNull(runHistoryDetailBean12);
                long totalTime = runHistoryDetailBean12.getTotalTime();
                RunHistoryDetailBean runHistoryDetailBean13 = this.mRunHistoryDetailBean;
                Intrinsics.checkNotNull(runHistoryDetailBean13);
                long startTime = runHistoryDetailBean13.getStartTime();
                RunHistoryDetailBean runHistoryDetailBean14 = this.mRunHistoryDetailBean;
                Intrinsics.checkNotNull(runHistoryDetailBean14);
                long stopTime = runHistoryDetailBean14.getStopTime();
                RunHistoryDetailBean runHistoryDetailBean15 = this.mRunHistoryDetailBean;
                Intrinsics.checkNotNull(runHistoryDetailBean15);
                String address = runHistoryDetailBean15.getAddress();
                if (address == null) {
                    address = "";
                }
                String str4 = address;
                RunHistoryDetailBean runHistoryDetailBean16 = this.mRunHistoryDetailBean;
                Intrinsics.checkNotNull(runHistoryDetailBean16);
                String statusInfo = runHistoryDetailBean16.getStatusInfo();
                RunHistoryDetailBean runHistoryDetailBean17 = this.mRunHistoryDetailBean;
                Intrinsics.checkNotNull(runHistoryDetailBean17);
                List<CompleteConditionBean> reasonList2 = runHistoryDetailBean17.getReasonList();
                int i3 = this.mUnValidQueueCount;
                RunHistoryDetailBean runHistoryDetailBean18 = this.mRunHistoryDetailBean;
                Intrinsics.checkNotNull(runHistoryDetailBean18);
                int avgStepFreq = runHistoryDetailBean18.getAvgStepFreq();
                RunHistoryDetailBean runHistoryDetailBean19 = this.mRunHistoryDetailBean;
                Intrinsics.checkNotNull(runHistoryDetailBean19);
                List<PrizeListBean> prizeList = runHistoryDetailBean19.getPrizeList();
                RunHistoryDetailBean runHistoryDetailBean20 = this.mRunHistoryDetailBean;
                Intrinsics.checkNotNull(runHistoryDetailBean20);
                boolean isUpload = runHistoryDetailBean20.getIsUpload();
                RunHistoryDetailBean runHistoryDetailBean21 = this.mRunHistoryDetailBean;
                Intrinsics.checkNotNull(runHistoryDetailBean21);
                int sportType = runHistoryDetailBean21.getSportType();
                RunHistoryDetailBean runHistoryDetailBean22 = this.mRunHistoryDetailBean;
                Intrinsics.checkNotNull(runHistoryDetailBean22);
                String homeAirdropImage = runHistoryDetailBean22.getHomeAirdropImage();
                RunHistoryDetailBean runHistoryDetailBean23 = this.mRunHistoryDetailBean;
                Intrinsics.checkNotNull(runHistoryDetailBean23);
                String badgeId = runHistoryDetailBean23.getBadgeId();
                RunHistoryDetailBean runHistoryDetailBean24 = this.mRunHistoryDetailBean;
                Intrinsics.checkNotNull(runHistoryDetailBean24);
                String clickLinkNew = runHistoryDetailBean24.getClickLinkNew();
                RunHistoryDetailBean runHistoryDetailBean25 = this.mRunHistoryDetailBean;
                Intrinsics.checkNotNull(runHistoryDetailBean25);
                int calorie = runHistoryDetailBean25.getCalorie();
                RunHistoryDetailBean runHistoryDetailBean26 = this.mRunHistoryDetailBean;
                Intrinsics.checkNotNull(runHistoryDetailBean26);
                int totalAscent = runHistoryDetailBean26.getTotalAscent();
                RunHistoryDetailBean runHistoryDetailBean27 = this.mRunHistoryDetailBean;
                Intrinsics.checkNotNull(runHistoryDetailBean27);
                int avgPower = runHistoryDetailBean27.getAvgPower();
                RunHistoryDetailBean runHistoryDetailBean28 = this.mRunHistoryDetailBean;
                Intrinsics.checkNotNull(runHistoryDetailBean28);
                iView.showData(totalDis, speed, totalTime, startTime, stopTime, str4, str2, i, statusInfo, arrayList, reasonList2, str3, i3, avgStepFreq, z, prizeList, isUpload, sportType, homeAirdropImage, badgeId, clickLinkNew, compatStateEmoji, calorie, totalAscent, avgPower, runHistoryDetailBean28.getTotalSteps());
            }
        }
    }

    private final boolean hasNotUploadMsg() {
        List<String> uploadMsgByType;
        try {
            uploadMsgByType = RunBlueToothBean.getUploadMsgByType(this.mDbManager, this.mFlag, 0);
            Intrinsics.checkNotNullExpressionValue(uploadMsgByType, "getUploadMsgByType(...)");
            this.mHasNotUploadMsg = uploadMsgByType;
        } catch (DbException e) {
            e.printStackTrace();
        }
        return uploadMsgByType.size() > 0;
    }

    private final void initGt3Utils(Context context) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void loadLocalData() {
        new SafeAsyncTask<Void>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryDetailPImpl$loadLocalData$1
            @Override // com.zjwh.android_wh_physicalfitness.utils.SafeAsyncTask
            public void onPreExecute() throws Exception {
                Object obj;
                Object obj2;
                super.onPreExecute();
                obj = ((BasePImpl) RunHistoryDetailPImpl.this).mView;
                if (obj != null) {
                    obj2 = ((BasePImpl) RunHistoryDetailPImpl.this).mView;
                    Intrinsics.checkNotNull(obj2);
                    RunHistoryDetailContract.IView iView = (RunHistoryDetailContract.IView) obj2;
                    Context context = RunHistoryDetailPImpl.this.getContext();
                    iView.showLoadingDialog(context != null ? context.getString(R.string.txt_loading) : null);
                }
            }

            @Override // com.zjwh.android_wh_physicalfitness.utils.SafeAsyncTask
            public void onThrowable(@NotNull Throwable t) throws RuntimeException {
                Object obj;
                Object obj2;
                Intrinsics.checkNotNullParameter(t, "t");
                super.onThrowable(t);
                obj = ((BasePImpl) RunHistoryDetailPImpl.this).mView;
                if (obj != null) {
                    obj2 = ((BasePImpl) RunHistoryDetailPImpl.this).mView;
                    Intrinsics.checkNotNull(obj2);
                    ((RunHistoryDetailContract.IView) obj2).dismissLoadingDialog();
                }
                ToastUtil.INSTANCE.show("数据异常，请重启后再尝试！");
            }

            /* JADX WARN: Code restructure failed: missing block: B:215:0x0503, code lost:
            
                if (r2 != false) goto L207;
             */
            /* JADX WARN: Code restructure failed: missing block: B:218:0x050b, code lost:
            
                if (r28 == false) goto L202;
             */
            /* JADX WARN: Removed duplicated region for block: B:106:0x036b  */
            /* JADX WARN: Removed duplicated region for block: B:115:0x0389 A[ADDED_TO_REGION] */
            /* JADX WARN: Removed duplicated region for block: B:117:0x038d  */
            /* JADX WARN: Removed duplicated region for block: B:137:0x03cf  */
            /* JADX WARN: Removed duplicated region for block: B:173:0x05c3  */
            /* JADX WARN: Removed duplicated region for block: B:176:0x05e9  */
            /* JADX WARN: Removed duplicated region for block: B:179:0x067d  */
            /* JADX WARN: Removed duplicated region for block: B:182:0x068b  */
            /* JADX WARN: Removed duplicated region for block: B:185:0x06ac  */
            /* JADX WARN: Removed duplicated region for block: B:189:0x06cb  */
            /* JADX WARN: Removed duplicated region for block: B:192:0x06e9  */
            /* JADX WARN: Removed duplicated region for block: B:196:0x06e1  */
            /* JADX WARN: Removed duplicated region for block: B:198:0x05f2  */
            /* JADX WARN: Removed duplicated region for block: B:230:0x054c  */
            /* JADX WARN: Removed duplicated region for block: B:235:0x0568  */
            /* JADX WARN: Removed duplicated region for block: B:240:0x0581  */
            /* JADX WARN: Removed duplicated region for block: B:245:0x0598  */
            /* JADX WARN: Removed duplicated region for block: B:253:0x05b5  */
            /* JADX WARN: Removed duplicated region for block: B:256:0x0574  */
            /* JADX WARN: Removed duplicated region for block: B:87:0x032f  */
            @Override // java.util.concurrent.Callable
            @org.jetbrains.annotations.Nullable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public java.lang.Void call() throws java.lang.Exception {
                /*
                    Method dump skipped, instructions count: 1823
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryDetailPImpl$loadLocalData$1.call():java.lang.Void");
            }

            @Override // com.zjwh.android_wh_physicalfitness.utils.SafeAsyncTask
            public void onSuccess(@Nullable Void aVoid) throws Exception {
                Object obj;
                Object obj2;
                super.onSuccess((RunHistoryDetailPImpl$loadLocalData$1) aVoid);
                obj = ((BasePImpl) RunHistoryDetailPImpl.this).mView;
                if (obj != null) {
                    obj2 = ((BasePImpl) RunHistoryDetailPImpl.this).mView;
                    Intrinsics.checkNotNull(obj2);
                    ((RunHistoryDetailContract.IView) obj2).dismissLoadingDialog();
                }
                RunHistoryDetailPImpl.this.handleAndShowData();
            }
        }.execute();
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x002c, code lost:
    
        if (r0.getAppealStatus() != 1) goto L10;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void setBottomView() {
        /*
            r9 = this;
            com.zjwh.android_wh_physicalfitness.entity.sport.RunHistoryDetailBean r0 = r9.mRunHistoryDetailBean
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            boolean r0 = r0.getIsUpload()
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L30
            com.zjwh.android_wh_physicalfitness.entity.sport.RunHistoryDetailBean r0 = r9.mRunHistoryDetailBean
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r0 = r0.getStatus()
            if (r0 == 0) goto L30
            com.zjwh.android_wh_physicalfitness.entity.sport.RunHistoryDetailBean r0 = r9.mRunHistoryDetailBean
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r0 = r0.getCanAppeal()
            if (r0 == r2) goto L2e
            com.zjwh.android_wh_physicalfitness.entity.sport.RunHistoryDetailBean r0 = r9.mRunHistoryDetailBean
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r0 = r0.getAppealStatus()
            if (r0 == r2) goto L30
        L2e:
            r4 = r2
            goto L31
        L30:
            r4 = r1
        L31:
            com.zjwh.android_wh_physicalfitness.entity.sport.RunHistoryDetailBean r0 = r9.mRunHistoryDetailBean
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            boolean r0 = r0.getIsUpload()
            if (r0 == 0) goto L54
            com.zjwh.android_wh_physicalfitness.entity.sport.RunHistoryDetailBean r0 = r9.mRunHistoryDetailBean
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            boolean r0 = r0.getComplete()
            if (r0 == 0) goto L54
            com.zjwh.android_wh_physicalfitness.entity.sport.RunHistoryDetailBean r0 = r9.mRunHistoryDetailBean
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r0 = r0.getStatus()
            if (r0 != 0) goto L54
            r5 = r2
            goto L55
        L54:
            r5 = r1
        L55:
            com.zjwh.android_wh_physicalfitness.entity.sport.RunHistoryDetailBean r0 = r9.mRunHistoryDetailBean
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            boolean r0 = r0.getIsUpload()
            r6 = r0 ^ 1
            T r0 = r9.mView
            if (r0 == 0) goto L7f
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            r3 = r0
            com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryDetailContract$IView r3 = (com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryDetailContract.IView) r3
            com.zjwh.android_wh_physicalfitness.entity.sport.RunHistoryDetailBean r0 = r9.mRunHistoryDetailBean
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r7 = r0.getAppealStatus()
            com.zjwh.android_wh_physicalfitness.entity.sport.RunHistoryDetailBean r0 = r9.mRunHistoryDetailBean
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r8 = r0.getIsCheat()
            r3.setBottomViewStatus(r4, r5, r6, r7, r8)
        L7f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryDetailPImpl.setBottomView():void");
    }

    private final String toCompatStateEmoji(String rawEmoji) {
        return rawEmoji;
    }

    private final void uploadBlueToothMsg() {
        BlueToothUploadMsg blueToothUploadMsg = new BlueToothUploadMsg(this.mHasNotUploadMsg);
        CommonApiManager commonApiManager = CommonApiManager.INSTANCE;
        String json = GsonUtil.getInstance().toJson(blueToothUploadMsg);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        FlowKt.launchIn(commonApiManager.getUploadBlueToothMsg(json, new HttpCallback<String>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryDetailPImpl$uploadBlueToothMsg$1
            private int mUploadStatus = -1;

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
                if (message == null) {
                    message = "";
                }
                ToastUtil.showSuccessToast(message, false);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                HttpCallback.DefaultImpls.onFinished(this);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable String result) {
                DbManager dbManager;
                long j;
                List list;
                dbManager = RunHistoryDetailPImpl.this.mDbManager;
                j = RunHistoryDetailPImpl.this.mFlag;
                RunBlueToothBean.deleteMsg(dbManager, j);
                list = RunHistoryDetailPImpl.this.mHasNotUploadMsg;
                list.clear();
                RunHistoryDetailPImpl.this.uploadRecord();
            }
        }), ViewModelKt.getViewModelScope(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void uploadScore() {
        Log.d("日志", "RunHistoryDetailPImpl--------------------00000----------99");
        T t = this.mView;
        if (t != 0) {
            Intrinsics.checkNotNull(t);
            ((RunHistoryDetailContract.IView) t).showUploading();
        }
        new SafeAsyncTask<RequestBody>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryDetailPImpl$uploadScore$1
            @Override // com.zjwh.android_wh_physicalfitness.utils.SafeAsyncTask
            public void onException(@NotNull Exception e) throws RuntimeException {
                Object obj;
                Object obj2;
                Intrinsics.checkNotNullParameter(e, "e");
                super.onException(e);
                obj = ((BasePImpl) RunHistoryDetailPImpl.this).mView;
                if (obj != null) {
                    obj2 = ((BasePImpl) RunHistoryDetailPImpl.this).mView;
                    Intrinsics.checkNotNull(obj2);
                    ((RunHistoryDetailContract.IView) obj2).dismissLoadingDialog();
                }
            }

            @Override // com.zjwh.android_wh_physicalfitness.utils.SafeAsyncTask
            public void onThrowable(@NotNull Throwable t2) throws RuntimeException {
                Object obj;
                Object obj2;
                Intrinsics.checkNotNullParameter(t2, "t");
                super.onThrowable(t2);
                obj = ((BasePImpl) RunHistoryDetailPImpl.this).mView;
                if (obj != null) {
                    obj2 = ((BasePImpl) RunHistoryDetailPImpl.this).mView;
                    Intrinsics.checkNotNull(obj2);
                    ((RunHistoryDetailContract.IView) obj2).dismissLoadingDialog();
                }
            }

            @Override // java.util.concurrent.Callable
            @NotNull
            public RequestBody call() {
                RunHistoryDetailBean runHistoryDetailBean;
                RunHistoryDetailBean runHistoryDetailBean2;
                RunHistoryDetailBean runHistoryDetailBean3;
                int i;
                RunHistoryDetailBean runHistoryDetailBean4;
                RunHistoryDetailBean runHistoryDetailBean5;
                RunHistoryDetailBean runHistoryDetailBean6;
                RunHistoryDetailBean runHistoryDetailBean7;
                RunHistoryDetailBean runHistoryDetailBean8;
                RunHistoryDetailBean runHistoryDetailBean9;
                RunHistoryDetailBean runHistoryDetailBean10;
                RunHistoryDetailBean runHistoryDetailBean11;
                RunHistoryDetailBean runHistoryDetailBean12;
                RunHistoryDetailBean runHistoryDetailBean13;
                RunHistoryDetailBean runHistoryDetailBean14;
                RunHistoryDetailBean runHistoryDetailBean15;
                RunHistoryDetailBean runHistoryDetailBean16;
                RunHistoryDetailBean runHistoryDetailBean17;
                RunHistoryDetailBean runHistoryDetailBean18;
                RunHistoryDetailBean runHistoryDetailBean19;
                int i2;
                int i3;
                List<SpeedPerTenSec> list;
                RunHistoryDetailBean runHistoryDetailBean20;
                RunHistoryDetailBean runHistoryDetailBean21;
                RunHistoryDetailBean runHistoryDetailBean22;
                RunHistoryDetailBean runHistoryDetailBean23;
                RunHistoryDetailBean runHistoryDetailBean24;
                RunHistoryDetailBean runHistoryDetailBean25;
                RunHistoryDetailBean runHistoryDetailBean26;
                RunHistoryDetailBean runHistoryDetailBean27;
                RunHistoryDetailBean runHistoryDetailBean28;
                RunHistoryDetailBean runHistoryDetailBean29;
                RunHistoryDetailBean runHistoryDetailBean30;
                RunHistoryDetailBean runHistoryDetailBean31;
                RunHistoryDetailBean runHistoryDetailBean32;
                RunHistoryDetailBean runHistoryDetailBean33;
                RunHistoryDetailBean runHistoryDetailBean34;
                RunHistoryDetailBean runHistoryDetailBean35;
                UploadFormatEntity uploadFormatEntity = new UploadFormatEntity();
                runHistoryDetailBean = RunHistoryDetailPImpl.this.mRunHistoryDetailBean;
                Intrinsics.checkNotNull(runHistoryDetailBean);
                uploadFormatEntity.setRoomId(runHistoryDetailBean.getRoomId());
                runHistoryDetailBean2 = RunHistoryDetailPImpl.this.mRunHistoryDetailBean;
                Intrinsics.checkNotNull(runHistoryDetailBean2);
                uploadFormatEntity.setIsUpload(runHistoryDetailBean2.getIsUpload());
                runHistoryDetailBean3 = RunHistoryDetailPImpl.this.mRunHistoryDetailBean;
                Intrinsics.checkNotNull(runHistoryDetailBean3);
                if (runHistoryDetailBean3.getFaceCheck() != 2) {
                    runHistoryDetailBean35 = RunHistoryDetailPImpl.this.mRunHistoryDetailBean;
                    Intrinsics.checkNotNull(runHistoryDetailBean35);
                    i = runHistoryDetailBean35.getStatus();
                } else {
                    i = 1;
                }
                uploadFormatEntity.setStatus(i);
                uploadFormatEntity.setAllLocJson("");
                runHistoryDetailBean4 = RunHistoryDetailPImpl.this.mRunHistoryDetailBean;
                Intrinsics.checkNotNull(runHistoryDetailBean4);
                uploadFormatEntity.setComplete(runHistoryDetailBean4.getComplete());
                runHistoryDetailBean5 = RunHistoryDetailPImpl.this.mRunHistoryDetailBean;
                Intrinsics.checkNotNull(runHistoryDetailBean5);
                uploadFormatEntity.setFivePointJson(runHistoryDetailBean5.getFivePointJson());
                runHistoryDetailBean6 = RunHistoryDetailPImpl.this.mRunHistoryDetailBean;
                Intrinsics.checkNotNull(runHistoryDetailBean6);
                uploadFormatEntity.setPrizeName(runHistoryDetailBean6.getPrizeName());
                runHistoryDetailBean7 = RunHistoryDetailPImpl.this.mRunHistoryDetailBean;
                Intrinsics.checkNotNull(runHistoryDetailBean7);
                uploadFormatEntity.setRecordUrl(runHistoryDetailBean7.getRecordUrl());
                runHistoryDetailBean8 = RunHistoryDetailPImpl.this.mRunHistoryDetailBean;
                Intrinsics.checkNotNull(runHistoryDetailBean8);
                uploadFormatEntity.setSelDistance(runHistoryDetailBean8.getSelDistance());
                runHistoryDetailBean9 = RunHistoryDetailPImpl.this.mRunHistoryDetailBean;
                Intrinsics.checkNotNull(runHistoryDetailBean9);
                uploadFormatEntity.setSignature(runHistoryDetailBean9.getSignature());
                runHistoryDetailBean10 = RunHistoryDetailPImpl.this.mRunHistoryDetailBean;
                Intrinsics.checkNotNull(runHistoryDetailBean10);
                uploadFormatEntity.setSpeed(runHistoryDetailBean10.getSpeed());
                runHistoryDetailBean11 = RunHistoryDetailPImpl.this.mRunHistoryDetailBean;
                Intrinsics.checkNotNull(runHistoryDetailBean11);
                uploadFormatEntity.setSportType(runHistoryDetailBean11.getSportType());
                runHistoryDetailBean12 = RunHistoryDetailPImpl.this.mRunHistoryDetailBean;
                Intrinsics.checkNotNull(runHistoryDetailBean12);
                uploadFormatEntity.setStartTime(runHistoryDetailBean12.getStartTime());
                runHistoryDetailBean13 = RunHistoryDetailPImpl.this.mRunHistoryDetailBean;
                Intrinsics.checkNotNull(runHistoryDetailBean13);
                uploadFormatEntity.setStopTime(runHistoryDetailBean13.getStopTime());
                runHistoryDetailBean14 = RunHistoryDetailPImpl.this.mRunHistoryDetailBean;
                Intrinsics.checkNotNull(runHistoryDetailBean14);
                uploadFormatEntity.setTotalDis(runHistoryDetailBean14.getTotalDis());
                runHistoryDetailBean15 = RunHistoryDetailPImpl.this.mRunHistoryDetailBean;
                Intrinsics.checkNotNull(runHistoryDetailBean15);
                uploadFormatEntity.setTotalTime(runHistoryDetailBean15.getTotalTime());
                runHistoryDetailBean16 = RunHistoryDetailPImpl.this.mRunHistoryDetailBean;
                Intrinsics.checkNotNull(runHistoryDetailBean16);
                uploadFormatEntity.setUid(runHistoryDetailBean16.getUid());
                runHistoryDetailBean17 = RunHistoryDetailPImpl.this.mRunHistoryDetailBean;
                Intrinsics.checkNotNull(runHistoryDetailBean17);
                uploadFormatEntity.setUnCompleteReason(runHistoryDetailBean17.getUnCompleteReason());
                runHistoryDetailBean18 = RunHistoryDetailPImpl.this.mRunHistoryDetailBean;
                Intrinsics.checkNotNull(runHistoryDetailBean18);
                uploadFormatEntity.setUuid(runHistoryDetailBean18.getUuid());
                runHistoryDetailBean19 = RunHistoryDetailPImpl.this.mRunHistoryDetailBean;
                Intrinsics.checkNotNull(runHistoryDetailBean19);
                uploadFormatEntity.setMore(runHistoryDetailBean19.isMore());
                uploadFormatEntity.setStepsPerTenSec(CollectionsKt.emptyList());
                i2 = RunHistoryDetailPImpl.this.mTotalSteps;
                uploadFormatEntity.setTotalSteps(i2);
                i3 = RunHistoryDetailPImpl.this.mAvgStepFreq;
                uploadFormatEntity.setAvgStepFreq(i3);
                list = RunHistoryDetailPImpl.this.mSpeedPerTenSecList;
                uploadFormatEntity.setSpeedPerTenSec(list);
                runHistoryDetailBean20 = RunHistoryDetailPImpl.this.mRunHistoryDetailBean;
                Intrinsics.checkNotNull(runHistoryDetailBean20);
                uploadFormatEntity.setSelectedUnid(runHistoryDetailBean20.getSelectedUnid());
                runHistoryDetailBean21 = RunHistoryDetailPImpl.this.mRunHistoryDetailBean;
                Intrinsics.checkNotNull(runHistoryDetailBean21);
                uploadFormatEntity.setCalorie(runHistoryDetailBean21.getCalorie());
                runHistoryDetailBean22 = RunHistoryDetailPImpl.this.mRunHistoryDetailBean;
                Intrinsics.checkNotNull(runHistoryDetailBean22);
                uploadFormatEntity.setTotalAscent(runHistoryDetailBean22.getTotalAscent());
                runHistoryDetailBean23 = RunHistoryDetailPImpl.this.mRunHistoryDetailBean;
                Intrinsics.checkNotNull(runHistoryDetailBean23);
                uploadFormatEntity.setAvgPower(runHistoryDetailBean23.getAvgPower());
                runHistoryDetailBean24 = RunHistoryDetailPImpl.this.mRunHistoryDetailBean;
                Intrinsics.checkNotNull(runHistoryDetailBean24);
                uploadFormatEntity.setPolicy(runHistoryDetailBean24.getPolicy());
                runHistoryDetailBean25 = RunHistoryDetailPImpl.this.mRunHistoryDetailBean;
                Intrinsics.checkNotNull(runHistoryDetailBean25);
                uploadFormatEntity.setValidTime(runHistoryDetailBean25.getValidTime());
                runHistoryDetailBean26 = RunHistoryDetailPImpl.this.mRunHistoryDetailBean;
                Intrinsics.checkNotNull(runHistoryDetailBean26);
                uploadFormatEntity.setValidDis(runHistoryDetailBean26.getValidDis());
                runHistoryDetailBean27 = RunHistoryDetailPImpl.this.mRunHistoryDetailBean;
                Intrinsics.checkNotNull(runHistoryDetailBean27);
                uploadFormatEntity.setSelRunTime(runHistoryDetailBean27.getSelMinRunTime());
                runHistoryDetailBean28 = RunHistoryDetailPImpl.this.mRunHistoryDetailBean;
                Intrinsics.checkNotNull(runHistoryDetailBean28);
                String segmentJson = runHistoryDetailBean28.getSegmentJson();
                runHistoryDetailBean29 = RunHistoryDetailPImpl.this.mRunHistoryDetailBean;
                Intrinsics.checkNotNull(runHistoryDetailBean29);
                int unqualifiedRate = runHistoryDetailBean29.getUnqualifiedRate();
                runHistoryDetailBean30 = RunHistoryDetailPImpl.this.mRunHistoryDetailBean;
                Intrinsics.checkNotNull(runHistoryDetailBean30);
                uploadFormatEntity.setSegmentJson(segmentJson, unqualifiedRate, runHistoryDetailBean30.isOpenTimeInterval());
                runHistoryDetailBean31 = RunHistoryDetailPImpl.this.mRunHistoryDetailBean;
                Intrinsics.checkNotNull(runHistoryDetailBean31);
                uploadFormatEntity.setFaceCheck(runHistoryDetailBean31.getFaceCheck());
                runHistoryDetailBean32 = RunHistoryDetailPImpl.this.mRunHistoryDetailBean;
                Intrinsics.checkNotNull(runHistoryDetailBean32);
                int goalId = runHistoryDetailBean32.getGoalId();
                if (goalId == null) {
                    goalId = 0;
                }
                uploadFormatEntity.setGoalId(goalId);
                runHistoryDetailBean33 = RunHistoryDetailPImpl.this.mRunHistoryDetailBean;
                Intrinsics.checkNotNull(runHistoryDetailBean33);
                String address = runHistoryDetailBean33.getAddress();
                uploadFormatEntity.setAddress(address != null ? address : "");
                runHistoryDetailBean34 = RunHistoryDetailPImpl.this.mRunHistoryDetailBean;
                Intrinsics.checkNotNull(runHistoryDetailBean34);
                String signRunRecord = HttpUtil.signRunRecord(uploadFormatEntity, runHistoryDetailBean34.getSportType() == 3);
                RequestBody.Companion companion = RequestBody.INSTANCE;
                Intrinsics.checkNotNull(signRunRecord);
                return companion.create(signRunRecord, MediaType.INSTANCE.get("application/json;charset=utf-8"));
            }

            @Override // com.zjwh.android_wh_physicalfitness.utils.SafeAsyncTask
            public void onSuccess(@Nullable RequestBody params) throws Exception {
                super.onSuccess((RunHistoryDetailPImpl$uploadScore$1) params);
                CommonApiManager commonApiManager = CommonApiManager.INSTANCE;
                final RunHistoryDetailPImpl runHistoryDetailPImpl = RunHistoryDetailPImpl.this;
                FlowKt.launchIn(commonApiManager.getSaveSportRecord(params, new HttpCallback<GetDrawChanceBean>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryDetailPImpl$uploadScore$1$onSuccess$1
                    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
                    public void onError(int code, @Nullable String message, @Nullable String data) {
                        Object obj;
                        Object obj2;
                        Object obj3;
                        obj = ((BasePImpl) RunHistoryDetailPImpl.this).mView;
                        if (obj == null) {
                            return;
                        }
                        obj2 = ((BasePImpl) RunHistoryDetailPImpl.this).mView;
                        Intrinsics.checkNotNull(obj2);
                        ((RunHistoryDetailContract.IView) obj2).dismissLoadingDialog();
                        if (code == 10304) {
                            RunHistoryDetailPImpl.this.uploadSuccess();
                            return;
                        }
                        RunHistoryDetailPImpl.this.clearLocalGoalOnUploadFail();
                        obj3 = ((BasePImpl) RunHistoryDetailPImpl.this).mView;
                        Intrinsics.checkNotNull(obj3);
                        ((RunHistoryDetailContract.IView) obj3).uploadRecordFail();
                        if (message == null) {
                            message = "";
                        }
                        ToastUtil.showSuccessToast(message, false);
                    }

                    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
                    public void onFinished() {
                        Object obj;
                        Object obj2;
                        obj = ((BasePImpl) RunHistoryDetailPImpl.this).mView;
                        if (obj == null) {
                            return;
                        }
                        obj2 = ((BasePImpl) RunHistoryDetailPImpl.this).mView;
                        Intrinsics.checkNotNull(obj2);
                        ((RunHistoryDetailContract.IView) obj2).dismissLoadingDialog();
                    }

                    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
                    public void onSuccess(@Nullable GetDrawChanceBean result) {
                        Object obj;
                        GetDrawChanceBean getDrawChanceBean;
                        Object obj2;
                        Object obj3;
                        Object obj4;
                        obj = ((BasePImpl) RunHistoryDetailPImpl.this).mView;
                        if (obj != null) {
                            obj4 = ((BasePImpl) RunHistoryDetailPImpl.this).mView;
                            Intrinsics.checkNotNull(obj4);
                            ((RunHistoryDetailContract.IView) obj4).dismissLoadingDialog();
                        }
                        RunHistoryDetailPImpl.this.mDrawChanceBean = result;
                        getDrawChanceBean = RunHistoryDetailPImpl.this.mDrawChanceBean;
                        if (getDrawChanceBean != null) {
                            RunHistoryDetailPImpl runHistoryDetailPImpl2 = RunHistoryDetailPImpl.this;
                            runHistoryDetailPImpl2.mRrId = getDrawChanceBean.getRrid();
                            runHistoryDetailPImpl2.mUuId = getDrawChanceBean.getUuid();
                        }
                        RunHistoryDetailPImpl.this.mNeedShowShareDialog = true;
                        obj2 = ((BasePImpl) RunHistoryDetailPImpl.this).mView;
                        if (obj2 != null) {
                            obj3 = ((BasePImpl) RunHistoryDetailPImpl.this).mView;
                            Intrinsics.checkNotNull(obj3);
                            ((RunHistoryDetailContract.IView) obj3).uploadSuccess();
                        }
                        RunHistoryDetailPImpl.this.uploadSuccess();
                    }
                }), ViewModelKt.getViewModelScope(RunHistoryDetailPImpl.this));
            }
        }.execute();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void uploadSuccess() {
        ToastUtil.INSTANCE.show("上传成功");
        DbUtils.removeSportRecord(this.mFlag);
        RunDataUploadManger runDataUploadManger = RunDataUploadManger.INSTANCE;
        DateUtil dateUtil = DateUtil.INSTANCE;
        RunHistoryDetailBean runHistoryDetailBean = this.mRunHistoryDetailBean;
        Intrinsics.checkNotNull(runHistoryDetailBean);
        runDataUploadManger.updateUUid(dateUtil.dateFormat(DateUtil.FORMAT_TYPE_YMDH, runHistoryDetailBean.getStartTime()), this.mFlag, String.valueOf(this.mRrId));
        EventBus.getDefault().post(new HistoryRefresh(true));
        EventBus.getDefault().post(new MainDataEvt(true));
        requestSportRecord();
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryDetailContract.IPresenter
    public void drawPointAndLine() {
        drawFivePoint();
        drawLineAndStartEndPoint();
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryDetailContract.IPresenter
    public void editSportMoodImg(@NotNull String imgPath) {
        Intrinsics.checkNotNullParameter(imgPath, "imgPath");
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryDetailContract.IPresenter
    public void getActivityConfig(final int sportType) {
        FlowKt.launchIn(CommonApiManager.INSTANCE.getActivityConfig(sportType, new HttpCallback<ActivityBean>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryDetailPImpl$getActivityConfig$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
                Object obj;
                obj = ((BasePImpl) RunHistoryDetailPImpl.this).mView;
                RunHistoryDetailContract.IView iView = (RunHistoryDetailContract.IView) obj;
                if (iView != null) {
                    iView.setActivityConfig(null, sportType);
                }
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                HttpCallback.DefaultImpls.onFinished(this);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable ActivityBean result) {
                Object obj;
                obj = ((BasePImpl) RunHistoryDetailPImpl.this).mView;
                RunHistoryDetailContract.IView iView = (RunHistoryDetailContract.IView) obj;
                if (iView != null) {
                    iView.setActivityConfig(result, sportType);
                }
            }
        }), ViewModelKt.getViewModelScope(this));
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryDetailContract.IPresenter
    public int getAppealStatus() {
        RunHistoryDetailBean runHistoryDetailBean = this.mRunHistoryDetailBean;
        Intrinsics.checkNotNull(runHistoryDetailBean);
        return runHistoryDetailBean.getAppealStatus();
    }

    @Nullable
    public final Context getContext() {
        return this.mContext.get();
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryDetailContract.IPresenter
    @Nullable
    /* renamed from: getDrawChanceBean, reason: from getter */
    public GetDrawChanceBean getMDrawChanceBean() {
        return this.mDrawChanceBean;
    }

    public final int getFaceCheckState() {
        return this.faceCheckState;
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryDetailContract.IPresenter
    /* renamed from: getFaceTime, reason: from getter */
    public int getFaceTimes() {
        return this.faceTimes;
    }

    public final int getFaceTimes() {
        return this.faceTimes;
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryDetailContract.IPresenter
    @NotNull
    public List<AnalysisStateBean> getInvalidSection() {
        List<AnalysisStateBean> list = this.mInvaliSectionList;
        Intrinsics.checkNotNull(list);
        return list;
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryDetailContract.IPresenter
    public boolean getIsCheckStatus() {
        return this.isCheckStatus;
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryDetailContract.IPresenter
    public boolean getIsRunFaceCheck() {
        return this.isRunFaceCheck;
    }

    @Subscribe(sticky = true, threadMode = ThreadMode.MAIN)
    public final void getJPushMsg(@Nullable RunCompleteInfoEvt evt) {
        if (evt != null) {
            if (evt.getRrid() == this.mRrId && this.mNeedShowRunCompleteDialog) {
                requestRunCompleteDialogInfo();
            }
            EventBus.getDefault().removeStickyEvent(evt);
        }
    }

    @NotNull
    public final WeakReference<Context> getMContext() {
        return this.mContext;
    }

    public final void getNetData() {
        new SafeAsyncTask<List<? extends SWLatLng>>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryDetailPImpl$getNetData$1
            @Override // java.util.concurrent.Callable
            @NotNull
            public List<SWLatLng> call() {
                RunHistoryDetailBean runHistoryDetailBean;
                List list;
                List list2;
                List list3;
                List<FivePoint> list4;
                List list5;
                List<MyLocation> list6;
                RunHistoryDetailBean runHistoryDetailBean2;
                RunHistoryDetailBean runHistoryDetailBean3;
                PointJsonEntity pointJsonEntity;
                LocJsonEntity locJsonEntity;
                List list7;
                List list8;
                LocJsonEntity locJsonEntity2;
                LocJsonEntity locJsonEntity3;
                String allLocJson;
                LocJsonEntity locJsonEntity4;
                PointJsonEntity pointJsonEntity2;
                PointJsonEntity pointJsonEntity3;
                String fivePointJson;
                PointJsonEntity pointJsonEntity4;
                runHistoryDetailBean = RunHistoryDetailPImpl.this.mRunHistoryDetailBean;
                if (runHistoryDetailBean != null) {
                    RunHistoryDetailPImpl runHistoryDetailPImpl = RunHistoryDetailPImpl.this;
                    Gson gsonUtil = GsonUtil.getInstance();
                    runHistoryDetailBean2 = RunHistoryDetailPImpl.this.mRunHistoryDetailBean;
                    Intrinsics.checkNotNull(runHistoryDetailBean2);
                    runHistoryDetailPImpl.locJsonEntity = (LocJsonEntity) gsonUtil.fromJson(runHistoryDetailBean2.getAllLocJson(), LocJsonEntity.class);
                    RunHistoryDetailPImpl runHistoryDetailPImpl2 = RunHistoryDetailPImpl.this;
                    Gson gsonUtil2 = GsonUtil.getInstance();
                    runHistoryDetailBean3 = RunHistoryDetailPImpl.this.mRunHistoryDetailBean;
                    Intrinsics.checkNotNull(runHistoryDetailBean3);
                    runHistoryDetailPImpl2.pointJsonEntity = (PointJsonEntity) gsonUtil2.fromJson(runHistoryDetailBean3.getFivePointJson(), PointJsonEntity.class);
                    try {
                        pointJsonEntity = RunHistoryDetailPImpl.this.pointJsonEntity;
                        if (pointJsonEntity != null) {
                            RunHistoryDetailPImpl runHistoryDetailPImpl3 = RunHistoryDetailPImpl.this;
                            Gson gsonUtil3 = GsonUtil.getInstance();
                            pointJsonEntity2 = RunHistoryDetailPImpl.this.pointJsonEntity;
                            Intrinsics.checkNotNull(pointJsonEntity2);
                            if (pointJsonEntity2.getUseZip()) {
                                pointJsonEntity4 = RunHistoryDetailPImpl.this.pointJsonEntity;
                                Intrinsics.checkNotNull(pointJsonEntity4);
                                fivePointJson = Utils.uncompress(pointJsonEntity4.getFivePointJson());
                            } else {
                                pointJsonEntity3 = RunHistoryDetailPImpl.this.pointJsonEntity;
                                Intrinsics.checkNotNull(pointJsonEntity3);
                                fivePointJson = pointJsonEntity3.getFivePointJson();
                            }
                            runHistoryDetailPImpl3.mFivePoints = (List) gsonUtil3.fromJson(fivePointJson, new TypeToken<List<? extends FivePoint>>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryDetailPImpl$getNetData$1$call$1
                            }.getType());
                            RunHistoryDetailPImpl.this.drawGeoFence();
                        }
                        locJsonEntity = RunHistoryDetailPImpl.this.locJsonEntity;
                        if (locJsonEntity != null) {
                            RunHistoryDetailPImpl runHistoryDetailPImpl4 = RunHistoryDetailPImpl.this;
                            Gson gsonUtil4 = GsonUtil.getInstance();
                            locJsonEntity2 = RunHistoryDetailPImpl.this.locJsonEntity;
                            Intrinsics.checkNotNull(locJsonEntity2);
                            if (locJsonEntity2.getUseZip()) {
                                locJsonEntity4 = RunHistoryDetailPImpl.this.locJsonEntity;
                                Intrinsics.checkNotNull(locJsonEntity4);
                                allLocJson = Utils.uncompress(locJsonEntity4.getAllLocJson());
                            } else {
                                locJsonEntity3 = RunHistoryDetailPImpl.this.locJsonEntity;
                                Intrinsics.checkNotNull(locJsonEntity3);
                                allLocJson = locJsonEntity3.getAllLocJson();
                            }
                            runHistoryDetailPImpl4.mPoints = (List) gsonUtil4.fromJson(allLocJson, new TypeToken<List<? extends MyLocation>>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryDetailPImpl$getNetData$1$call$2
                            }.getType());
                        }
                        list7 = RunHistoryDetailPImpl.this.mPoints;
                        Log.d("日志-", "handleAndShowData-mPoints====" + list7);
                        list8 = RunHistoryDetailPImpl.this.mFivePoints;
                        Log.d("日志-", "handleAndShowData-mFivePoints====" + list8);
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }
                ArrayList arrayList = new ArrayList();
                list = RunHistoryDetailPImpl.this.mPoints;
                if (list != null) {
                    list5 = RunHistoryDetailPImpl.this.mPoints;
                    Intrinsics.checkNotNull(list5);
                    if (list5.size() > 0) {
                        list6 = RunHistoryDetailPImpl.this.mPoints;
                        Intrinsics.checkNotNull(list6);
                        for (MyLocation myLocation : list6) {
                            arrayList.add(new SWLatLng(myLocation.getgLat(), myLocation.getgLng(), myLocation.getLat(), myLocation.getLng()));
                        }
                    }
                }
                list2 = RunHistoryDetailPImpl.this.mFivePoints;
                if (list2 != null) {
                    list3 = RunHistoryDetailPImpl.this.mFivePoints;
                    Intrinsics.checkNotNull(list3);
                    if (list3.size() > 0) {
                        list4 = RunHistoryDetailPImpl.this.mFivePoints;
                        Intrinsics.checkNotNull(list4);
                        for (FivePoint fivePoint : list4) {
                            arrayList.add(new SWLatLng(fivePoint.getGlat(), fivePoint.getGlon(), fivePoint.getLat(), fivePoint.getLon()));
                        }
                    }
                }
                return arrayList;
            }

            @Override // com.zjwh.android_wh_physicalfitness.utils.SafeAsyncTask
            public void onSuccess(@Nullable List<? extends SWLatLng> list) throws Exception {
                Object obj;
                Object obj2;
                String str;
                String str2;
                String str3;
                String str4;
                List list2;
                String str5;
                List list3;
                String buildPaceJson;
                List list4;
                String str6;
                List list5;
                super.onSuccess((RunHistoryDetailPImpl$getNetData$1) list);
                obj = ((BasePImpl) RunHistoryDetailPImpl.this).mView;
                if (obj != null) {
                    obj2 = ((BasePImpl) RunHistoryDetailPImpl.this).mView;
                    Intrinsics.checkNotNull(obj2);
                    RunHistoryDetailContract.IView iView = (RunHistoryDetailContract.IView) obj2;
                    str = RunHistoryDetailPImpl.this.mStepsPerTenSec;
                    str2 = RunHistoryDetailPImpl.this.mSpeedPerTenSec;
                    str3 = RunHistoryDetailPImpl.this.mSegmentJson;
                    str4 = RunHistoryDetailPImpl.this.mRunFaceCheck;
                    list2 = RunHistoryDetailPImpl.this.mPoints;
                    String buildAltitudeChartJsonFromLocations$default = PaceChartFromLocationsKt.buildAltitudeChartJsonFromLocations$default(list2, false, 2, null);
                    str5 = RunHistoryDetailPImpl.this.mLapsJson;
                    String str7 = str5 == null ? "" : str5;
                    RunHistoryDetailPImpl runHistoryDetailPImpl = RunHistoryDetailPImpl.this;
                    list3 = runHistoryDetailPImpl.mPoints;
                    buildPaceJson = runHistoryDetailPImpl.buildPaceJson(list3);
                    list4 = RunHistoryDetailPImpl.this.mPoints;
                    List list6 = list4;
                    if (list6 == null || list6.isEmpty()) {
                        str6 = "";
                    } else {
                        Gson gsonUtil = GsonUtil.getInstance();
                        list5 = RunHistoryDetailPImpl.this.mPoints;
                        str6 = gsonUtil.toJson(list5);
                    }
                    iView.setMapCenter(list, str, str2, str3, false, str4, buildAltitudeChartJsonFromLocations$default, str7, buildPaceJson, str6);
                }
            }
        }.execute();
    }

    public final void getObsData() {
        new SafeAsyncTask<List<? extends SWLatLng>>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryDetailPImpl$getObsData$1
            @Override // java.util.concurrent.Callable
            @NotNull
            public List<SWLatLng> call() {
                JSONObject jSONObject;
                JSONObject jSONObject2;
                List list;
                PointJsonEntity pointJsonEntity;
                PointJsonEntity pointJsonEntity2;
                List list2;
                List list3;
                List<FivePoint> list4;
                List list5;
                List<MyLocation> list6;
                JSONObject jSONObject3;
                PointJsonEntity pointJsonEntity3;
                LocJsonEntity locJsonEntity;
                LocJsonEntity locJsonEntity2;
                LocJsonEntity locJsonEntity3;
                String allLocJson;
                LocJsonEntity locJsonEntity4;
                PointJsonEntity pointJsonEntity4;
                PointJsonEntity pointJsonEntity5;
                String fivePointJson;
                PointJsonEntity pointJsonEntity6;
                jSONObject = RunHistoryDetailPImpl.this.mObsData;
                AppExtendKt.log("数据" + jSONObject);
                jSONObject2 = RunHistoryDetailPImpl.this.mObsData;
                if (jSONObject2 != null) {
                    Gson gsonUtil = GsonUtil.getInstance();
                    jSONObject3 = RunHistoryDetailPImpl.this.mObsData;
                    OutdoorDecoder outdoorDecoder = (OutdoorDecoder) gsonUtil.fromJson(String.valueOf(jSONObject3), OutdoorDecoder.class);
                    RunHistoryDetailPImpl.this.locJsonEntity = (LocJsonEntity) GsonUtil.getInstance().fromJson(outdoorDecoder.getRunData(), LocJsonEntity.class);
                    RunHistoryDetailPImpl.this.pointJsonEntity = (PointJsonEntity) GsonUtil.getInstance().fromJson(outdoorDecoder.getFixedPointJson(), PointJsonEntity.class);
                    AppExtendKt.log("原始记录" + outdoorDecoder.getRunFaceCheck());
                    RunHistoryDetailPImpl runHistoryDetailPImpl = RunHistoryDetailPImpl.this;
                    GZipHelper gZipHelper = GZipHelper.INSTANCE;
                    String uncompress = gZipHelper.uncompress(outdoorDecoder.getRunFaceCheck());
                    if (uncompress == null) {
                        uncompress = "";
                    }
                    runHistoryDetailPImpl.mRunFaceCheck = uncompress;
                    Log.d("日志", "查询获取数据" + outdoorDecoder.getRunFaceCheckJson());
                    RunHistoryDetailPImpl.this.mStepsPerTenSec = outdoorDecoder.getStep_freq_json();
                    RunHistoryDetailPImpl.this.mSpeedPerTenSec = outdoorDecoder.getSpeed_json();
                    RunHistoryDetailPImpl.this.mSegmentJson = outdoorDecoder.getSegment_json();
                    RunHistoryDetailPImpl runHistoryDetailPImpl2 = RunHistoryDetailPImpl.this;
                    String uncompress2 = gZipHelper.uncompress(outdoorDecoder.getLaps_json());
                    runHistoryDetailPImpl2.mLapsJson = uncompress2 != null ? uncompress2 : "";
                    Log.d("日志", "查询获取数据" + outdoorDecoder.getRunData());
                    try {
                        pointJsonEntity3 = RunHistoryDetailPImpl.this.pointJsonEntity;
                        if (pointJsonEntity3 != null) {
                            RunHistoryDetailPImpl runHistoryDetailPImpl3 = RunHistoryDetailPImpl.this;
                            Gson gsonUtil2 = GsonUtil.getInstance();
                            pointJsonEntity4 = RunHistoryDetailPImpl.this.pointJsonEntity;
                            Intrinsics.checkNotNull(pointJsonEntity4);
                            if (pointJsonEntity4.getUseZip()) {
                                pointJsonEntity6 = RunHistoryDetailPImpl.this.pointJsonEntity;
                                Intrinsics.checkNotNull(pointJsonEntity6);
                                fivePointJson = Utils.uncompress(pointJsonEntity6.getFivePointJson());
                            } else {
                                pointJsonEntity5 = RunHistoryDetailPImpl.this.pointJsonEntity;
                                Intrinsics.checkNotNull(pointJsonEntity5);
                                fivePointJson = pointJsonEntity5.getFivePointJson();
                            }
                            runHistoryDetailPImpl3.mFivePoints = (List) gsonUtil2.fromJson(fivePointJson, new TypeToken<List<? extends FivePoint>>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryDetailPImpl$getObsData$1$call$1
                            }.getType());
                            RunHistoryDetailPImpl.this.drawGeoFence();
                        }
                        locJsonEntity = RunHistoryDetailPImpl.this.locJsonEntity;
                        if (locJsonEntity != null) {
                            RunHistoryDetailPImpl runHistoryDetailPImpl4 = RunHistoryDetailPImpl.this;
                            Gson gsonUtil3 = GsonUtil.getInstance();
                            locJsonEntity2 = RunHistoryDetailPImpl.this.locJsonEntity;
                            Intrinsics.checkNotNull(locJsonEntity2);
                            if (locJsonEntity2.getUseZip()) {
                                locJsonEntity4 = RunHistoryDetailPImpl.this.locJsonEntity;
                                Intrinsics.checkNotNull(locJsonEntity4);
                                allLocJson = Utils.uncompress(locJsonEntity4.getAllLocJson());
                            } else {
                                locJsonEntity3 = RunHistoryDetailPImpl.this.locJsonEntity;
                                Intrinsics.checkNotNull(locJsonEntity3);
                                allLocJson = locJsonEntity3.getAllLocJson();
                            }
                            runHistoryDetailPImpl4.mPoints = (List) gsonUtil3.fromJson(allLocJson, new TypeToken<List<? extends MyLocation>>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryDetailPImpl$getObsData$1$call$2
                            }.getType());
                        }
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }
                ArrayList arrayList = new ArrayList();
                list = RunHistoryDetailPImpl.this.mPoints;
                if (list != null) {
                    list5 = RunHistoryDetailPImpl.this.mPoints;
                    Intrinsics.checkNotNull(list5);
                    if (list5.size() > 0) {
                        list6 = RunHistoryDetailPImpl.this.mPoints;
                        Intrinsics.checkNotNull(list6);
                        for (MyLocation myLocation : list6) {
                            arrayList.add(new SWLatLng(myLocation.getgLat(), myLocation.getgLng(), myLocation.getLat(), myLocation.getLng()));
                        }
                    }
                }
                pointJsonEntity = RunHistoryDetailPImpl.this.pointJsonEntity;
                Log.d("日志", "查询数据" + (pointJsonEntity != null ? pointJsonEntity.getGeoFencesJson() : null));
                pointJsonEntity2 = RunHistoryDetailPImpl.this.pointJsonEntity;
                Log.d("日志", "查询数据" + (pointJsonEntity2 != null ? pointJsonEntity2.getFivePointJson() : null));
                list2 = RunHistoryDetailPImpl.this.mFivePoints;
                if (list2 != null) {
                    list3 = RunHistoryDetailPImpl.this.mFivePoints;
                    Intrinsics.checkNotNull(list3);
                    if (list3.size() > 0) {
                        list4 = RunHistoryDetailPImpl.this.mFivePoints;
                        Intrinsics.checkNotNull(list4);
                        for (FivePoint fivePoint : list4) {
                            arrayList.add(new SWLatLng(fivePoint.getGlat(), fivePoint.getGlon(), fivePoint.getLat(), fivePoint.getLon()));
                        }
                    }
                }
                return arrayList;
            }

            @Override // com.zjwh.android_wh_physicalfitness.utils.SafeAsyncTask
            public void onSuccess(@Nullable List<? extends SWLatLng> list) throws Exception {
                Object obj;
                Object obj2;
                String str;
                String str2;
                String str3;
                boolean z;
                String str4;
                List list2;
                String str5;
                List list3;
                String buildPaceJson;
                List list4;
                String str6;
                List list5;
                super.onSuccess((RunHistoryDetailPImpl$getObsData$1) list);
                obj = ((BasePImpl) RunHistoryDetailPImpl.this).mView;
                if (obj != null) {
                    obj2 = ((BasePImpl) RunHistoryDetailPImpl.this).mView;
                    Intrinsics.checkNotNull(obj2);
                    RunHistoryDetailContract.IView iView = (RunHistoryDetailContract.IView) obj2;
                    str = RunHistoryDetailPImpl.this.mStepsPerTenSec;
                    str2 = RunHistoryDetailPImpl.this.mSpeedPerTenSec;
                    str3 = RunHistoryDetailPImpl.this.mSegmentJson;
                    z = RunHistoryDetailPImpl.this.isUncompress;
                    str4 = RunHistoryDetailPImpl.this.mRunFaceCheck;
                    list2 = RunHistoryDetailPImpl.this.mPoints;
                    String buildAltitudeChartJsonFromLocations$default = PaceChartFromLocationsKt.buildAltitudeChartJsonFromLocations$default(list2, false, 2, null);
                    str5 = RunHistoryDetailPImpl.this.mLapsJson;
                    String str7 = str5 == null ? "" : str5;
                    RunHistoryDetailPImpl runHistoryDetailPImpl = RunHistoryDetailPImpl.this;
                    list3 = runHistoryDetailPImpl.mPoints;
                    buildPaceJson = runHistoryDetailPImpl.buildPaceJson(list3);
                    list4 = RunHistoryDetailPImpl.this.mPoints;
                    List list6 = list4;
                    if (list6 == null || list6.isEmpty()) {
                        str6 = "";
                    } else {
                        Gson gsonUtil = GsonUtil.getInstance();
                        list5 = RunHistoryDetailPImpl.this.mPoints;
                        str6 = gsonUtil.toJson(list5);
                    }
                    iView.setMapCenter(list, str, str2, str3, z, str4, buildAltitudeChartJsonFromLocations$default, str7, buildPaceJson, str6);
                }
            }
        }.execute();
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryDetailContract.IPresenter
    /* renamed from: getRRID, reason: from getter */
    public int getMRrId() {
        return this.mRrId;
    }

    @NotNull
    public final RunDataEntity getRunHistoryDataEntity() {
        return this.runHistoryDataEntity;
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryDetailContract.IPresenter
    @Nullable
    /* renamed from: getRunHistoryDetailBean, reason: from getter */
    public RunHistoryDetailBean getMRunHistoryDetailBean() {
        return this.mRunHistoryDetailBean;
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryDetailContract.IPresenter
    public boolean hasUploadRecord() {
        RunHistoryDetailBean runHistoryDetailBean = this.mRunHistoryDetailBean;
        Intrinsics.checkNotNull(runHistoryDetailBean);
        return runHistoryDetailBean.getIsUpload();
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryDetailContract.IPresenter
    public void initExtra(@Nullable Bundle bundle) {
        if (bundle == null) {
            T t = this.mView;
            if (t != 0) {
                Intrinsics.checkNotNull(t);
                ((RunHistoryDetailContract.IView) t).showExtraError();
                return;
            }
            return;
        }
        this.mDrawChanceBean = (GetDrawChanceBean) bundle.getParcelable(RunHistoryDetailActivity.EXTRA_HAS_DRAW_CHANCE);
        this.mUuId = bundle.getString(MyKey.UUID);
        this.mRecordId = bundle.getInt(MyKey.RecordId, -1);
        this.mRrId = bundle.getInt(MyKey.RRID, -1);
        this.mSportsType = bundle.getInt(RunHistoryDetailActivity.EXTRA_SPORTS_TYPE, -1);
        this.mNeedShowShareDialog = bundle.getBoolean(RunHistoryDetailActivity.EXTRA_NEED_SHOW_SHARE_DIALOG);
        this.mNeedShowRunCompleteDialog = bundle.getBoolean(RunHistoryDetailActivity.EXTRA_SHOW_RUN_COMPLETE_DIALOG);
        EventBus.getDefault().register(this);
    }

    public final boolean isCheckStatus() {
        return this.isCheckStatus;
    }

    public final boolean isRunFaceCheck() {
        return this.isRunFaceCheck;
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryDetailContract.IPresenter
    public void loadSportRecord() {
        if (this.mRrId > 0 || !TextUtils.isEmpty(this.mUuId)) {
            requestSportRecord();
        } else if (this.mRecordId >= 0) {
            loadLocalData();
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryDetailContract.IPresenter
    /* renamed from: needShowRunCompleteDialog, reason: from getter */
    public boolean getMNeedShowRunCompleteDialog() {
        return this.mNeedShowRunCompleteDialog;
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryDetailContract.IPresenter
    public void onConfigurationChanged() {
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BasePImpl, com.zjwh.android_wh_physicalfitness.common.IBasePresenter
    public void onDestroy() {
        super.onDestroy();
        EventBus.getDefault().unregister(this);
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryDetailContract.IPresenter
    public void onSaveInstanceState(@Nullable Bundle outState) {
        if (outState != null) {
            outState.putParcelable(RunHistoryDetailActivity.EXTRA_HAS_DRAW_CHANCE, this.mDrawChanceBean);
            outState.putString(MyKey.UUID, this.mUuId);
            outState.putInt(MyKey.RecordId, this.mRecordId);
            outState.putInt(MyKey.RRID, this.mRrId);
            outState.putInt(RunHistoryDetailActivity.EXTRA_SPORTS_TYPE, this.mSportsType);
            outState.putBoolean(RunHistoryDetailActivity.EXTRA_NEED_SHOW_SHARE_DIALOG, this.mNeedShowShareDialog);
            outState.putBoolean(RunHistoryDetailActivity.EXTRA_SHOW_RUN_COMPLETE_DIALOG, this.mNeedShowRunCompleteDialog);
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryDetailContract.IPresenter
    public void requestAd() {
        T t;
        if (!this.mNeedShowRunCompleteDialog || (t = this.mView) == 0) {
            return;
        }
        AdPosition adPosition = AdPosition.INTERSTITIAL_RUN_RECORD;
        AdManager adManager = AdManager.INSTANCE;
        Intrinsics.checkNotNull(t);
        Activity activity = ((RunHistoryDetailContract.IView) t).getActivity();
        Intrinsics.checkNotNullExpressionValue(activity, "getActivity(...)");
        adManager.loadRunHistoryAd(adPosition, activity);
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryDetailContract.IPresenter
    public void requestRunCompleteDialogInfo() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("rrid", this.mRrId);
        CommonApiManager commonApiManager = CommonApiManager.INSTANCE;
        String jSONObject2 = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(jSONObject2, "toString(...)");
        FlowKt.launchIn(commonApiManager.getRunCompleteInfo(jSONObject2, new HttpCallback<RunCompleteInfoBean>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryDetailPImpl$requestRunCompleteDialogInfo$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                HttpCallback.DefaultImpls.onFinished(this);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable RunCompleteInfoBean result) {
                Object obj;
                Object obj2;
                if (result != null) {
                    obj = ((BasePImpl) RunHistoryDetailPImpl.this).mView;
                    if (obj != null) {
                        obj2 = ((BasePImpl) RunHistoryDetailPImpl.this).mView;
                        Intrinsics.checkNotNull(obj2);
                        ((RunHistoryDetailContract.IView) obj2).showRunCompleteDialog(result);
                    }
                }
            }
        }), ViewModelKt.getViewModelScope(this));
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryDetailContract.IPresenter
    public void requestSportRecord() {
        T t = this.mView;
        if (t != 0) {
            Intrinsics.checkNotNull(t);
            RunHistoryDetailContract.IView iView = (RunHistoryDetailContract.IView) t;
            Context context = getContext();
            iView.showLoadingDialog(context != null ? context.getString(R.string.txt_loading) : null);
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(Constant.MAP_KEY_UUID, this.mUuId);
            jSONObject.put("rrid", this.mRrId);
            jSONObject.put("calculateBadge", this.mNeedShowRunCompleteDialog);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new RunHistoryDetailPImpl$requestSportRecord$1(jSONObject, this, null), 3, null);
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryDetailContract.IPresenter
    public void setAppealSuccess(@NotNull String statusInfo) {
        Intrinsics.checkNotNullParameter(statusInfo, "statusInfo");
        RunHistoryDetailBean runHistoryDetailBean = this.mRunHistoryDetailBean;
        if (runHistoryDetailBean != null) {
            Intrinsics.checkNotNull(runHistoryDetailBean);
            runHistoryDetailBean.setCanAppeal(1);
            RunHistoryDetailBean runHistoryDetailBean2 = this.mRunHistoryDetailBean;
            Intrinsics.checkNotNull(runHistoryDetailBean2);
            runHistoryDetailBean2.setAppealStatus(2);
            T t = this.mView;
            if (t != 0) {
                Intrinsics.checkNotNull(t);
                RunHistoryDetailContract.IView iView = (RunHistoryDetailContract.IView) t;
                RunHistoryDetailBean runHistoryDetailBean3 = this.mRunHistoryDetailBean;
                Intrinsics.checkNotNull(runHistoryDetailBean3);
                int appealStatus = runHistoryDetailBean3.getAppealStatus();
                RunHistoryDetailBean runHistoryDetailBean4 = this.mRunHistoryDetailBean;
                Intrinsics.checkNotNull(runHistoryDetailBean4);
                iView.setBottomViewStatus(true, false, false, appealStatus, runHistoryDetailBean4.getIsCheat());
            }
        }
    }

    public final void setCheckStatus(boolean z) {
        this.isCheckStatus = z;
    }

    public final void setFaceCheckState(int i) {
        this.faceCheckState = i;
    }

    public final void setFaceTimes(int i) {
        this.faceTimes = i;
    }

    public final void setRunFaceCheck(boolean z) {
        this.isRunFaceCheck = z;
    }

    public final void setRunHistoryDataEntity(@NotNull RunDataEntity runDataEntity) {
        Intrinsics.checkNotNullParameter(runDataEntity, "<set-?>");
        this.runHistoryDataEntity = runDataEntity;
    }

    public final void uploadObs() {
        DateUtil dateUtil = DateUtil.INSTANCE;
        RunHistoryDetailBean runHistoryDetailBean = this.mRunHistoryDetailBean;
        Intrinsics.checkNotNull(runHistoryDetailBean);
        String dateFormat = dateUtil.dateFormat(DateUtil.FORMAT_TYPE_YMDH, runHistoryDetailBean.getStartTime());
        RunDataUploadManger runDataUploadManger = RunDataUploadManger.INSTANCE;
        RunHistoryDetailBean runHistoryDetailBean2 = this.mRunHistoryDetailBean;
        Intrinsics.checkNotNull(runHistoryDetailBean2);
        String uuid = runHistoryDetailBean2.getUuid();
        Intrinsics.checkNotNullExpressionValue(uuid, "getUuid(...)");
        RunHistoryDetailBean runHistoryDetailBean3 = this.mRunHistoryDetailBean;
        Intrinsics.checkNotNull(runHistoryDetailBean3);
        runDataUploadManger.updateUUidV2(dateFormat, uuid, String.valueOf(runHistoryDetailBean3.getUid()), new Function1<String, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryDetailPImpl$uploadObs$1

            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
            @DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryDetailPImpl$uploadObs$1$1", f = "RunHistoryDetailPImpl.kt", i = {}, l = {MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_VIDEO_MPD_REFRESH}, m = "invokeSuspend", n = {}, s = {})
            /* renamed from: com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryDetailPImpl$uploadObs$1$1, reason: invalid class name */
            public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                final /* synthetic */ Ref.LongRef $countTime;
                int label;
                final /* synthetic */ RunHistoryDetailPImpl this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(RunHistoryDetailPImpl runHistoryDetailPImpl, Ref.LongRef longRef, Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                    this.this$0 = runHistoryDetailPImpl;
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
                        com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryDetailPImpl r8 = r7.this$0
                        boolean r8 = com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryDetailPImpl.access$isSessionIdPause$p(r8)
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
                        com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryDetailPImpl r8 = r7.this$0
                        r1 = 0
                        com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryDetailPImpl.access$setSessionIdPause$p(r8, r1)
                        goto L1a
                    L47:
                        com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryDetailPImpl r8 = r7.this$0
                        com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryDetailPImpl.access$getFaceRecord(r8)
                        com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryDetailPImpl r8 = r7.this$0
                        com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryDetailPImpl.access$uploadScore(r8)
                        kotlin.Unit r8 = kotlin.Unit.INSTANCE
                        return r8
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryDetailPImpl$uploadObs$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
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
                RunHistoryDetailPImpl.this.getEmitSenseData();
                BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(RunHistoryDetailPImpl.this), null, null, new AnonymousClass1(RunHistoryDetailPImpl.this, longRef, null), 3, null);
            }
        }, new Function2<HttpResult.Error, RunDataEntity, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryDetailPImpl$uploadObs$2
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
                RunHistoryDetailBean runHistoryDetailBean4;
                Object obj;
                Intrinsics.checkNotNullParameter(ex, "ex");
                RunHistoryDetailPImpl.this.clearLocalGoalOnUploadFail();
                if (runDataEntity == null) {
                    obj = ((BasePImpl) RunHistoryDetailPImpl.this).mView;
                    RunHistoryDetailContract.IView iView = (RunHistoryDetailContract.IView) obj;
                    if (iView != null) {
                        iView.showUploadError(R.string.title_run_network_failure, R.string.msg_save_local);
                        return;
                    }
                    return;
                }
                RunHistoryDetailPImpl runHistoryDetailPImpl = RunHistoryDetailPImpl.this;
                String message = ex.getException().getMessage();
                if (message == null) {
                    message = "";
                }
                String valueOf = String.valueOf(ex.getErrorCode());
                runHistoryDetailBean4 = RunHistoryDetailPImpl.this.mRunHistoryDetailBean;
                Intrinsics.checkNotNull(runHistoryDetailBean4);
                runHistoryDetailPImpl.getUploadObsError(message, valueOf, runHistoryDetailBean4.getStartTime(), runDataEntity);
            }
        });
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryDetailContract.IPresenter
    public void uploadRecord() {
        try {
            if (hasNotUploadMsg()) {
                uploadBlueToothMsg();
            } else if (Utils.isNetworkConnected(getContext())) {
                getCodeDialog();
            } else {
                T t = this.mView;
                if (t != 0) {
                    Intrinsics.checkNotNull(t);
                    ((RunHistoryDetailContract.IView) t).showUploadError(R.string.title_run_network_failure, R.string.msg_save_local);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
