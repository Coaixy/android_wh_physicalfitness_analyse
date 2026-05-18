package com.zjwh.android_wh_physicalfitness.mvi.home;

import android.app.Activity;
import android.app.NotificationManager;
import android.content.Context;
import android.webkit.CookieManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.acse.ottn.activity.AcseHelpManager;
import com.baidu.mobads.sdk.internal.ay;
import com.cmic.promopush.PromoPush;
import com.google.gson.Gson;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.advertise.AdManager;
import com.zjwh.android_wh_physicalfitness.advertise.AdPosition;
import com.zjwh.android_wh_physicalfitness.application.MyApplication;
import com.zjwh.android_wh_physicalfitness.config.Constant;
import com.zjwh.android_wh_physicalfitness.config.MyKey;
import com.zjwh.android_wh_physicalfitness.config.SpKey;
import com.zjwh.android_wh_physicalfitness.entity.GeoFenceBean2;
import com.zjwh.android_wh_physicalfitness.entity.HomePageInfo;
import com.zjwh.android_wh_physicalfitness.entity.MineFragmentListBean;
import com.zjwh.android_wh_physicalfitness.entity.database.FivePoint;
import com.zjwh.android_wh_physicalfitness.entity.database.HomePageInfoCache;
import com.zjwh.android_wh_physicalfitness.entity.database.MyLocation;
import com.zjwh.android_wh_physicalfitness.entity.database.SportRecord;
import com.zjwh.android_wh_physicalfitness.entity.database.SportRecordV2;
import com.zjwh.android_wh_physicalfitness.entity.database.UserInfo;
import com.zjwh.android_wh_physicalfitness.entity.homepage.HomepageBounceBean;
import com.zjwh.android_wh_physicalfitness.entity.homepage.HomepageBounceWithType;
import com.zjwh.android_wh_physicalfitness.entity.mine.BaseExtendedInfoEntity;
import com.zjwh.android_wh_physicalfitness.entity.mine.BaseUserInfoEntity;
import com.zjwh.android_wh_physicalfitness.entity.mine.SelectedComponentsBean;
import com.zjwh.android_wh_physicalfitness.entity.mine.UserModuleTypeEntity;
import com.zjwh.android_wh_physicalfitness.entity.run.AlipayIdentityAuthEntity;
import com.zjwh.android_wh_physicalfitness.entity.sport.BarrierFreeBean;
import com.zjwh.android_wh_physicalfitness.entity.sport.SemesterInfoModelV2;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.manager.UmengManger;
import com.zjwh.android_wh_physicalfitness.mvi.register.BindAccountActivity;
import com.zjwh.android_wh_physicalfitness.net.CommonApiManager;
import com.zjwh.android_wh_physicalfitness.net.DiscoveryApiManager;
import com.zjwh.android_wh_physicalfitness.othe.JPushCmdUtils;
import com.zjwh.android_wh_physicalfitness.utils.ActivityStack;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.utils.CacheDataUtils;
import com.zjwh.android_wh_physicalfitness.utils.DataStoreUtils;
import com.zjwh.android_wh_physicalfitness.utils.DateUtil;
import com.zjwh.android_wh_physicalfitness.utils.DbUtils;
import com.zjwh.android_wh_physicalfitness.utils.GsonUtil;
import com.zjwh.android_wh_physicalfitness.utils.SPUtils;
import com.zjwh.android_wh_physicalfitness.utils.ToastUtil;
import com.zjwh.android_wh_physicalfitness.utils.UserManager;
import com.zjwh.android_wh_physicalfitness.utils.Utils;
import com.zjwh.android_wh_physicalfitness.utils.sport.LocationAnalysisHelper;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;
import org.xutils.DbManager;
import org.xutils.ex.DbException;

@Metadata(d1 = {"\u0000ð\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u0082\u00012\u00020\u00012\u00020\u0002:\u0002\u0082\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u0014\u00109\u001a\u00020:2\f\u0010;\u001a\b\u0012\u0004\u0012\u00020:0<J\u0010\u0010=\u001a\u00020:2\u0006\u0010>\u001a\u000204H\u0002J\u0006\u0010?\u001a\u00020:J\u0006\u0010@\u001a\u00020:J\u0006\u0010A\u001a\u00020:J\u0006\u0010B\u001a\u00020:J\u0006\u0010C\u001a\u00020:J\b\u0010D\u001a\u0004\u0018\u00010EJ\b\u0010F\u001a\u00020:H\u0002JA\u0010G\u001a\u00020:2\u0014\u0010H\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010J\u0012\u0004\u0012\u00020:0I2#\u0010K\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u001e¢\u0006\f\bL\u0012\b\bM\u0012\u0004\b\b(N\u0012\u0004\u0012\u00020:0IJ\u001c\u0010O\u001a\u00020:2\u0014\u0010H\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010P\u0012\u0004\u0012\u00020:0IJ\u0006\u0010Q\u001a\u00020$J@\u0010R\u001a\u00020:2\u0014\u0010H\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u001e\u0012\u0004\u0012\u00020:0I2\"\u0010K\u001a\u001e\u0012\u0004\u0012\u00020$\u0012\u0006\u0012\u0004\u0018\u00010\u001e\u0012\u0006\u0012\u0004\u0018\u00010\u001e\u0012\u0004\u0012\u00020:0SJ\u0010\u0010T\u001a\u00020:2\u0006\u0010U\u001a\u00020VH\u0002J \u0010W\u001a\u00020:2\u0006\u0010X\u001a\u00020Y2\u0006\u0010U\u001a\u0002042\u0006\u0010Z\u001a\u00020\nH\u0002J*\u0010[\u001a\u00020:2\u0006\u0010U\u001a\u0002042\u0006\u0010Z\u001a\u00020\n2\u0006\u0010\\\u001a\u00020\n2\b\u0010]\u001a\u0004\u0018\u00010^H\u0002J\u0006\u0010_\u001a\u00020:J\u001a\u0010`\u001a\u00020\n2\b\u0010]\u001a\u0004\u0018\u00010^2\u0006\u0010U\u001a\u000204H\u0002JL\u0010a\u001a\u00020:2\u0006\u0010b\u001a\u00020c2\u0012\u0010d\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020:0I2\f\u0010e\u001a\b\u0012\u0004\u0012\u00020:0<2\f\u0010;\u001a\b\u0012\u0004\u0012\u00020:0<2\f\u0010f\u001a\b\u0012\u0004\u0012\u00020:0<J\u0006\u0010g\u001a\u00020:J\u0006\u0010h\u001a\u00020:J\u0018\u0010i\u001a\u00020:2\u0006\u0010j\u001a\u00020k2\u0006\u0010l\u001a\u00020mH\u0016J\b\u0010n\u001a\u00020:H\u0002J\b\u0010o\u001a\u00020:H\u0002J\u000e\u0010p\u001a\u00020:2\u0006\u0010q\u001a\u00020rJ\"\u0010s\u001a\u00020:2\u0006\u0010t\u001a\u00020c2\u0012\u0010u\u001a\u000e\u0012\u0004\u0012\u00020v\u0012\u0004\u0012\u00020:0IJ\u0006\u0010w\u001a\u00020:J\u0006\u0010x\u001a\u00020:J\u001a\u0010y\u001a\u00020:2\u0012\u0010u\u001a\u000e\u0012\u0004\u0012\u00020v\u0012\u0004\u0012\u00020:0IJ\u000e\u0010z\u001a\u00020:2\u0006\u0010q\u001a\u00020rJ\u000e\u0010{\u001a\u00020:2\u0006\u0010q\u001a\u00020rJ \u0010|\u001a\u00020:2\u0018\u0010}\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u007f0~\u0012\u0004\u0012\u00020:0IJ\u0011\u0010\u0080\u0001\u001a\u00020:2\u0006\u0010U\u001a\u000204H\u0002J\u0011\u0010\u0081\u0001\u001a\u00020:2\u0006\u0010U\u001a\u000204H\u0002R\u0016\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\u000b\"\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\"\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0013\"\u0004\b\u0018\u0010\u0015R\u000e\u0010\u0019\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u001d\u001a\u00020\u001eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u000e\u0010#\u001a\u00020$X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001d\u0010&\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0'0\u0005¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0017\u0010+\u001a\b\u0012\u0004\u0012\u00020\u001e0\u0005¢\u0006\b\n\u0000\u001a\u0004\b,\u0010*R\u0017\u0010-\u001a\b\u0012\u0004\u0012\u00020\n0\u0005¢\u0006\b\n\u0000\u001a\u0004\b.\u0010*R#\u0010/\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020$000\u0005¢\u0006\b\n\u0000\u001a\u0004\b1\u0010*R)\u00102\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n030\u0005¢\u0006\b\n\u0000\u001a\u0004\b5\u0010*R'\u00106\u001a\u0018\u0012\u0014\u0012\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u000307\u0012\u0004\u0012\u00020$000\u0005¢\u0006\b\n\u0000\u001a\u0004\b8\u0010*¨\u0006\u0083\u0001"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/home/HomeViewModel;", "Landroidx/lifecycle/ViewModel;", "Landroidx/lifecycle/LifecycleEventObserver;", "()V", "_homePageBaseUserInfo", "Landroidx/lifecycle/MutableLiveData;", "Lcom/zjwh/android_wh_physicalfitness/entity/mine/BaseUserInfoEntity;", "_homePageHeadInfoBean", "Lcom/zjwh/android_wh_physicalfitness/entity/mine/BaseExtendedInfoEntity;", "isNetworkAvailable", "", "()Z", "setNetworkAvailable", "(Z)V", "mDbManager", "Lorg/xutils/DbManager;", "mHomePageBaseUserInfo", "Landroidx/lifecycle/LiveData;", "getMHomePageBaseUserInfo", "()Landroidx/lifecycle/LiveData;", "setMHomePageBaseUserInfo", "(Landroidx/lifecycle/LiveData;)V", "mHomePageHeadInfoBean", "getMHomePageHeadInfoBean", "setMHomePageHeadInfoBean", "mIsChecked", "mIsInterestChecked", "mIsPause", "mIsRunChecked", "mRoomKey", "", "getMRoomKey", "()Ljava/lang/String;", "setMRoomKey", "(Ljava/lang/String;)V", "mUId", "", "misResume", "showActivityDialog", "", "Lcom/zjwh/android_wh_physicalfitness/entity/homepage/HomepageBounceWithType;", "getShowActivityDialog", "()Landroidx/lifecycle/MutableLiveData;", "showDueRunTip", "getShowDueRunTip", "showExerciseRunRestart", "getShowExerciseRunRestart", "showRunTipDialog", "Lkotlin/Pair;", "getShowRunTipDialog", "showRunningTipDialog", "Lkotlin/Triple;", "Lcom/zjwh/android_wh_physicalfitness/entity/database/SportRecord;", "getShowRunningTipDialog", "startActivity", "Ljava/lang/Class;", "getStartActivity", "agreeSecret", "", "dismissAgreeDialog", "Lkotlin/Function0;", "analysisRecord", "record", "checkUserInfoComplete", "clearSportCache", "geoFenceForRun", "getAczkHelpOpen", "getAlipayGetIdentityInfo", "getCmccInstance", "Lcom/cmic/promopush/PromoPush;", "getMeBaseUserInfo", "getPhotoPendant", "onSuccess", "Lkotlin/Function1;", "Lcom/zjwh/android_wh_physicalfitness/entity/mine/SelectedComponentsBean;", "onError", "Lkotlin/ParameterName;", "name", "error", "getSemesterInfo", "Lcom/zjwh/android_wh_physicalfitness/entity/sport/SemesterInfoModelV2;", "getUid", "getUserData", "Lkotlin/Function3;", "handleExerciseOverTime", "sportRecord", "Lcom/zjwh/android_wh_physicalfitness/entity/database/SportRecordV2;", "handleOverTime", "lastPoint", "Lcom/zjwh/android_wh_physicalfitness/entity/database/MyLocation;", "isFreeSport", "handleRestart", "isOutdoorSport", "firstPoint", "Lcom/zjwh/android_wh_physicalfitness/entity/database/FivePoint;", "initUserInfo", "isSequence", ay.b, "context", "Landroid/content/Context;", "showLoadingDialog", "dismissLoadingDialog", "jump2Login", "onPause", "onResume", "onStateChanged", "source", "Landroidx/lifecycle/LifecycleOwner;", "event", "Landroidx/lifecycle/Lifecycle$Event;", "remind", "removeAllCookie", "requestAd", "activity", "Landroid/app/Activity;", "requestData", "mContext", "showHomePage", "Lcom/zjwh/android_wh_physicalfitness/entity/HomePageInfo;", "requestDueRunInfo", "requestHomeBounce", "requestHomePageData", "requestHostAd", "requestReverseAd", "requestTopList", "onSuccessListener", "", "Lcom/zjwh/android_wh_physicalfitness/entity/MineFragmentListBean;", "saveSportRecord", "updateLastValidPoint", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class HomeViewModel extends ViewModel implements LifecycleEventObserver {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String RUN_POINT_RES_AD_CODE = "run_point_res_ad_code";
    private static final int RUN_POINT_RES_CLEAR = 1;
    private static final int RUN_POINT_RES_DEFAULT = 0;
    private static final int RUN_POINT_RES_DOWNLOAD = 2;

    @NotNull
    public static final String RUN_POINT_RES_URL = "run_point_res_url";

    @NotNull
    private static final MutableStateFlow<HomePageInfo> _homePageInfoFlow;

    @NotNull
    private static final Flow<HomePageInfo> homePageInfoFlow;

    @NotNull
    private final MutableLiveData<BaseUserInfoEntity> _homePageBaseUserInfo;

    @NotNull
    private final MutableLiveData<BaseExtendedInfoEntity> _homePageHeadInfoBean;
    private boolean isNetworkAvailable;

    @NotNull
    private final DbManager mDbManager;

    @NotNull
    private LiveData<BaseUserInfoEntity> mHomePageBaseUserInfo;

    @NotNull
    private LiveData<BaseExtendedInfoEntity> mHomePageHeadInfoBean;
    private boolean mIsChecked;
    private boolean mIsInterestChecked;
    private boolean mIsPause;
    private int mUId;
    private boolean misResume;
    private boolean mIsRunChecked = true;

    @NotNull
    private String mRoomKey = UserManager.getInstance().getUId() + MyKey.DueRunRoomId;

    @NotNull
    private final MutableLiveData<Pair<Integer, Integer>> showRunTipDialog = new MutableLiveData<>();

    @NotNull
    private final MutableLiveData<Triple<SportRecord, Boolean, Boolean>> showRunningTipDialog = new MutableLiveData<>();

    @NotNull
    private final MutableLiveData<Pair<Class<?>, Integer>> startActivity = new MutableLiveData<>();

    @NotNull
    private final MutableLiveData<String> showDueRunTip = new MutableLiveData<>();

    @NotNull
    private final MutableLiveData<Boolean> showExerciseRunRestart = new MutableLiveData<>();

    @NotNull
    private final MutableLiveData<List<HomepageBounceWithType>> showActivityDialog = new MutableLiveData<>();

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0011\u001a\u00020\u0012R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0013"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/home/HomeViewModel$Companion;", "", "()V", "RUN_POINT_RES_AD_CODE", "", "RUN_POINT_RES_CLEAR", "", "RUN_POINT_RES_DEFAULT", "RUN_POINT_RES_DOWNLOAD", "RUN_POINT_RES_URL", "_homePageInfoFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/zjwh/android_wh_physicalfitness/entity/HomePageInfo;", "homePageInfoFlow", "Lkotlinx/coroutines/flow/Flow;", "getHomePageInfoFlow", "()Lkotlinx/coroutines/flow/Flow;", "clearHomePageInfoFlow", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void clearHomePageInfoFlow() {
            HomeViewModel._homePageInfoFlow.setValue(null);
            AppExtendKt.log("清空首页数据Flow");
        }

        @NotNull
        public final Flow<HomePageInfo> getHomePageInfoFlow() {
            return HomeViewModel.homePageInfoFlow;
        }

        private Companion() {
        }
    }

    static {
        MutableStateFlow<HomePageInfo> MutableStateFlow = StateFlowKt.MutableStateFlow(null);
        _homePageInfoFlow = MutableStateFlow;
        homePageInfoFlow = MutableStateFlow;
    }

    public HomeViewModel() {
        MutableLiveData<BaseExtendedInfoEntity> mutableLiveData = new MutableLiveData<>();
        this._homePageHeadInfoBean = mutableLiveData;
        this.mHomePageHeadInfoBean = mutableLiveData;
        MutableLiveData<BaseUserInfoEntity> mutableLiveData2 = new MutableLiveData<>();
        this._homePageBaseUserInfo = mutableLiveData2;
        this.mHomePageBaseUserInfo = mutableLiveData2;
        this.mUId = -1;
        DbManager db = Utils.getDb();
        Intrinsics.checkNotNullExpressionValue(db, "getDb(...)");
        this.mDbManager = db;
    }

    private final void analysisRecord(SportRecord record) {
        try {
            if (CacheDataUtils.getRunRuleModel() == null || CacheDataUtils.getRunRuleModel().getTimeInterval() < 10 || record.getSportType() != 1) {
                return;
            }
            LocationAnalysisHelper locationAnalysisHelper = new LocationAnalysisHelper();
            MyLocation location = record.getLocation(Utils.getDb(), null, true);
            if (location != null) {
                int queueNum = location.getQueueNum();
                locationAnalysisHelper.setFirstTotalTime(queueNum, location.getFlag());
                if (locationAnalysisHelper.nextQueue(location.getTotalTime())) {
                    return;
                }
                locationAnalysisHelper.analysisDataByAsync(record, queueNum);
            }
        } catch (DbException e) {
            e.printStackTrace();
        }
    }

    private final void getMeBaseUserInfo() {
        FlowKt.launchIn(DiscoveryApiManager.INSTANCE.getMeBaseExtendedUserInfo(this.mUId, new HttpCallback<BaseExtendedInfoEntity>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.HomeViewModel$getMeBaseUserInfo$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
                MutableLiveData mutableLiveData;
                mutableLiveData = HomeViewModel.this._homePageHeadInfoBean;
                mutableLiveData.postValue(null);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                HttpCallback.DefaultImpls.onFinished(this);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable BaseExtendedInfoEntity result) {
                MutableLiveData mutableLiveData;
                mutableLiveData = HomeViewModel.this._homePageHeadInfoBean;
                mutableLiveData.postValue(result);
            }
        }), ViewModelKt.getViewModelScope(this));
    }

    private final void handleExerciseOverTime(SportRecordV2 sportRecord) {
        if (sportRecord.getTotalTime() < 30) {
            DbUtils.removeSportRecordV2(sportRecord.getTimestamp());
        } else {
            sportRecord.setStopTime(System.currentTimeMillis());
            Utils.getDb().saveOrUpdate(sportRecord);
        }
        remind();
    }

    private final void handleOverTime(MyLocation lastPoint, SportRecord sportRecord, boolean isFreeSport) throws DbException {
        if (lastPoint.getTotalTime() < 30 || (isFreeSport && lastPoint.getTotalDis() < 100.0d)) {
            clearSportCache();
            DbUtils.removeSportRecord(sportRecord.getTimestamp());
            checkUserInfoComplete();
        } else {
            saveSportRecord(sportRecord);
            updateLastValidPoint(sportRecord);
            this.showRunTipDialog.postValue(new Pair<>(Integer.valueOf(R.string.tip_run), Integer.valueOf(R.string.home_dialog_run_save)));
        }
    }

    private final void handleRestart(SportRecord sportRecord, boolean isFreeSport, boolean isOutdoorSport, FivePoint firstPoint) throws DbException {
        boolean isSequence = isSequence(firstPoint, sportRecord);
        Object param = SPUtils.getParam(MyKey.RUN_RESTART_COUNT, 0);
        Intrinsics.checkNotNull(param, "null cannot be cast to non-null type kotlin.Int");
        int intValue = ((Integer) param).intValue();
        if (!isFreeSport && !isOutdoorSport) {
            intValue++;
            SPUtils.setParam(MyKey.RUN_RESTART_COUNT, Integer.valueOf(intValue));
        }
        if (intValue < 5) {
            this.showRunningTipDialog.postValue(new Triple<>(sportRecord, Boolean.valueOf(isFreeSport), Boolean.valueOf(isSequence)));
        } else {
            saveSportRecord(sportRecord);
            this.showRunTipDialog.postValue(new Pair<>(Integer.valueOf(R.string.tip_run), Integer.valueOf(R.string.home_dialog_restart_count)));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    private final boolean isSequence(FivePoint firstPoint, SportRecord sportRecord) {
        ?? r2 = 0;
        r2 = 0;
        if (sportRecord.getPolicy() != -1) {
            return sportRecord.getPolicy() == 1 && sportRecord.getSportType() == 1;
        }
        if (firstPoint != null && firstPoint.getPosition() < 5) {
            r2 = 1;
        }
        sportRecord.setPolicy(r2);
        return r2;
    }

    private final void remind() {
        FivePoint fivePoint;
        this.mIsRunChecked = true;
        SportRecord abnormalSportRecord = DbUtils.getAbnormalSportRecord();
        SportRecordV2 abnormalSportRecordV2 = DbUtils.getAbnormalSportRecordV2();
        if (abnormalSportRecordV2 != null) {
            if (System.currentTimeMillis() - (abnormalSportRecordV2.getCreateTime() + ((abnormalSportRecordV2.getTotalTime() + abnormalSportRecordV2.getTotalPauseTime()) * 1000)) > 300000) {
                handleExerciseOverTime(abnormalSportRecordV2);
                return;
            } else {
                AppExtendKt.log("发送了一次");
                this.showExerciseRunRestart.postValue(Boolean.TRUE);
                return;
            }
        }
        if (abnormalSportRecord == null) {
            requestDueRunInfo();
            return;
        }
        try {
            List<MyLocation> locList = abnormalSportRecord.getLocList(Utils.getDb());
            List<FivePoint> fivePoint2 = abnormalSportRecord.getFivePoint(Utils.getDb());
            boolean z = fivePoint2 != null && fivePoint2.size() > 0;
            boolean z2 = abnormalSportRecord.getSportType() == 4;
            boolean z3 = abnormalSportRecord.getSportType() == 6;
            if (locList == null || locList.size() <= 0 || !(z || z2 || z3)) {
                DbUtils.removeSportRecord(abnormalSportRecord.getTimestamp());
                requestDueRunInfo();
                return;
            }
            MyLocation myLocation = locList.get(locList.size() - 1);
            DateUtil dateUtil = DateUtil.INSTANCE;
            String gainTime = myLocation.getGainTime();
            Intrinsics.checkNotNullExpressionValue(gainTime, "getGainTime(...)");
            if (dateUtil.getTimeOver3(gainTime) > 1800) {
                Intrinsics.checkNotNull(myLocation);
                handleOverTime(myLocation, abnormalSportRecord, z2);
                return;
            }
            if (z) {
                Intrinsics.checkNotNull(fivePoint2);
                fivePoint = fivePoint2.get(0);
            } else {
                fivePoint = null;
            }
            handleRestart(abnormalSportRecord, z2, z3, fivePoint);
        } catch (DbException e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void removeAllCookie() {
        CookieManager cookieManager = CookieManager.getInstance();
        cookieManager.setAcceptCookie(true);
        cookieManager.removeAllCookies(null);
        cookieManager.removeSessionCookies(null);
        cookieManager.flush();
    }

    private final void saveSportRecord(SportRecord sportRecord) throws DbException {
        sportRecord.setStopTime(System.currentTimeMillis());
        Utils.getDb().saveOrUpdate(sportRecord);
        analysisRecord(sportRecord);
        clearSportCache();
    }

    private final void updateLastValidPoint(SportRecord sportRecord) throws DbException {
        MyLocation location = sportRecord.getLocation(Utils.getDb(), -1, true);
        if (location != null) {
            location.setType(6);
            Utils.getDb().update(location, new String[0]);
        }
    }

    public final void agreeSecret(@NotNull final Function0<Unit> dismissAgreeDialog) {
        Intrinsics.checkNotNullParameter(dismissAgreeDialog, "dismissAgreeDialog");
        FlowKt.launchIn(CommonApiManager.INSTANCE.getAgreementSign(new HttpCallback<String>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.HomeViewModel$agreeSecret$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
                ToastUtil toastUtil = ToastUtil.INSTANCE;
                if (message == null) {
                    message = "";
                }
                toastUtil.show(message);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                HttpCallback.DefaultImpls.onFinished(this);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable String result) {
                HomePageInfo cacheHomePageInfo = CacheDataUtils.getCacheHomePageInfo();
                if (cacheHomePageInfo != null) {
                    cacheHomePageInfo.setShouldSign(false);
                    try {
                        CacheDataUtils.updateCacheHomePageInfo(cacheHomePageInfo);
                    } catch (DbException e) {
                        e.printStackTrace();
                    }
                }
                dismissAgreeDialog.invoke();
            }
        }), ViewModelKt.getViewModelScope(this));
    }

    public final synchronized void checkUserInfoComplete() {
        int unid;
        try {
            this.mIsRunChecked = false;
            if (!this.mIsChecked) {
                Object param = SPUtils.getParam(SpKey.RECEIVER_BROADCAST, Boolean.FALSE);
                Intrinsics.checkNotNull(param, "null cannot be cast to non-null type kotlin.Boolean");
                if (!((Boolean) param).booleanValue()) {
                    UserInfo userInfo = UserManager.getInstance().getUserInfo();
                    if (userInfo != null && !userInfo.isInfoComplete() && (123400 > (unid = userInfo.getUnid()) || unid >= 123500)) {
                        this.startActivity.postValue(new Pair<>(BindAccountActivity.class, 0));
                    }
                    requestHomeBounce();
                }
            }
            requestHomeBounce();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void clearSportCache() {
        SPUtils.removeParam(MyKey.RUN_RESTART_COUNT);
        SPUtils.removeParam(this.mRoomKey);
    }

    public final void geoFenceForRun() {
        FlowKt.launchIn(CommonApiManager.INSTANCE.getGeoFenceForRun(new HttpCallback<GeoFenceBean2>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.HomeViewModel$geoFenceForRun$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                HttpCallback.DefaultImpls.onFinished(this);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable GeoFenceBean2 result) {
                if (result != null) {
                    CacheDataUtils.setGeoFencesBean2(result);
                }
            }
        }), ViewModelKt.getViewModelScope(this));
    }

    public final void getAczkHelpOpen() {
        FlowKt.launchIn(DiscoveryApiManager.INSTANCE.getAczkHelpOpen(new HttpCallback<BarrierFreeBean>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.HomeViewModel$getAczkHelpOpen$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                HttpCallback.DefaultImpls.onFinished(this);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable BarrierFreeBean result) {
                DataStoreUtils.INSTANCE.putSyncData("ACZK_HELP_OPEN", Boolean.valueOf(result != null ? result.isOpen() : false));
            }
        }), ViewModelKt.getViewModelScope(this));
    }

    public final void getAlipayGetIdentityInfo() {
        FlowKt.launchIn(CommonApiManager.INSTANCE.getAlipayGetIdentityInfo(new HttpCallback<AlipayIdentityAuthEntity>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.HomeViewModel$getAlipayGetIdentityInfo$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                HttpCallback.DefaultImpls.onFinished(this);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable AlipayIdentityAuthEntity result) {
                if (result != null) {
                    DataStoreUtils.INSTANCE.putSyncData(SpKey.ALI_PAY_CONFIG, GsonUtil.getInstance().toJson(result));
                }
            }
        }), ViewModelKt.getViewModelScope(this));
    }

    @Nullable
    public final PromoPush getCmccInstance() {
        return PromoPush.getInstance(MyApplication.INSTANCE.getMInstance(), Constant.APP_ID, "A5DDABED3F1338665CBFAAD679622166");
    }

    @NotNull
    public final LiveData<BaseUserInfoEntity> getMHomePageBaseUserInfo() {
        return this.mHomePageBaseUserInfo;
    }

    @NotNull
    public final LiveData<BaseExtendedInfoEntity> getMHomePageHeadInfoBean() {
        return this.mHomePageHeadInfoBean;
    }

    @NotNull
    public final String getMRoomKey() {
        return this.mRoomKey;
    }

    public final void getPhotoPendant(@NotNull final Function1<? super SelectedComponentsBean, Unit> onSuccess, @NotNull final Function1<? super String, Unit> onError) {
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onError, "onError");
        FlowKt.launchIn(DiscoveryApiManager.INSTANCE.getHeadImageSelect(new HttpCallback<SelectedComponentsBean>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.HomeViewModel$getPhotoPendant$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
                onError.invoke(message);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                HttpCallback.DefaultImpls.onFinished(this);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable SelectedComponentsBean result) {
                onSuccess.invoke(result);
            }
        }), ViewModelKt.getViewModelScope(this));
    }

    public final void getSemesterInfo(@NotNull final Function1<? super SemesterInfoModelV2, Unit> onSuccess) {
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("runMode", 5);
        CommonApiManager commonApiManager = CommonApiManager.INSTANCE;
        String jSONObject2 = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(jSONObject2, "toString(...)");
        FlowKt.launchIn(commonApiManager.getSemesterInfo(jSONObject2, new HttpCallback<SemesterInfoModelV2>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.HomeViewModel$getSemesterInfo$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
                if (code == 10405) {
                    CacheDataUtils.removeExerciseSemesterInfoModel();
                }
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                HttpCallback.DefaultImpls.onFinished(this);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable SemesterInfoModelV2 result) {
                if (result != null) {
                    CacheDataUtils.setExerciseSemesterInfoModel(result);
                    onSuccess.invoke(result);
                }
            }
        }), ViewModelKt.getViewModelScope(this));
    }

    @NotNull
    public final MutableLiveData<List<HomepageBounceWithType>> getShowActivityDialog() {
        return this.showActivityDialog;
    }

    @NotNull
    public final MutableLiveData<String> getShowDueRunTip() {
        return this.showDueRunTip;
    }

    @NotNull
    public final MutableLiveData<Boolean> getShowExerciseRunRestart() {
        return this.showExerciseRunRestart;
    }

    @NotNull
    public final MutableLiveData<Pair<Integer, Integer>> getShowRunTipDialog() {
        return this.showRunTipDialog;
    }

    @NotNull
    public final MutableLiveData<Triple<SportRecord, Boolean, Boolean>> getShowRunningTipDialog() {
        return this.showRunningTipDialog;
    }

    @NotNull
    public final MutableLiveData<Pair<Class<?>, Integer>> getStartActivity() {
        return this.startActivity;
    }

    /* renamed from: getUid, reason: from getter */
    public final int getMUId() {
        return this.mUId;
    }

    public final void getUserData(@NotNull final Function1<? super String, Unit> onSuccess, @NotNull final Function3<? super Integer, ? super String, ? super String, Unit> onError) {
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onError, "onError");
        FlowKt.launchIn(CommonApiManager.INSTANCE.getMeBaseUserInfo(this.mUId, new HttpCallback<BaseUserInfoEntity>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.HomeViewModel$getUserData$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
                onError.invoke(Integer.valueOf(code), message, data);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                HttpCallback.DefaultImpls.onFinished(this);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable BaseUserInfoEntity result) {
                MutableLiveData mutableLiveData;
                mutableLiveData = HomeViewModel.this._homePageBaseUserInfo;
                mutableLiveData.postValue(result);
                onSuccess.invoke(null);
            }
        }), ViewModelKt.getViewModelScope(this));
        getMeBaseUserInfo();
    }

    public final void initUserInfo() {
        UserInfo userInfo = UserManager.getInstance().getUserInfo();
        if (userInfo != null) {
            int uid = userInfo.getUid();
            this.mUId = uid;
            AcseHelpManager.syncUserIdState(AppExtendKt.toMD5(String.valueOf(uid)));
            if (UmengManger.INSTANCE.isOpen()) {
                JPushCmdUtils.setAliasAndTags();
            }
        }
    }

    /* renamed from: isNetworkAvailable, reason: from getter */
    public final boolean getIsNetworkAvailable() {
        return this.isNetworkAvailable;
    }

    public final void logout(@NotNull final Context context, @NotNull Function1<? super String, Unit> showLoadingDialog, @NotNull final Function0<Unit> dismissLoadingDialog, @NotNull final Function0<Unit> dismissAgreeDialog, @NotNull final Function0<Unit> jump2Login) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(showLoadingDialog, "showLoadingDialog");
        Intrinsics.checkNotNullParameter(dismissLoadingDialog, "dismissLoadingDialog");
        Intrinsics.checkNotNullParameter(dismissAgreeDialog, "dismissAgreeDialog");
        Intrinsics.checkNotNullParameter(jump2Login, "jump2Login");
        showLoadingDialog.invoke(AppExtendKt.toResourceString(R.string.txt_logouting));
        FlowKt.launchIn(CommonApiManager.INSTANCE.getLogout(new HttpCallback<String>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.HomeViewModel$logout$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
                ToastUtil toastUtil = ToastUtil.INSTANCE;
                if (message == null) {
                    message = "退出失败";
                }
                toastUtil.show(message);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                dismissLoadingDialog.invoke();
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable String result) {
                try {
                    JPushCmdUtils.clearAliasAndTags();
                    Object systemService = context.getSystemService("notification");
                    Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
                    ((NotificationManager) systemService).cancelAll();
                    UserManager.getInstance().logoutUser();
                    CacheDataUtils.clearCache(true);
                    HomeViewModel.INSTANCE.clearHomePageInfoFlow();
                    ActivityStack.INSTANCE.remove(HomeActivity.class);
                    this.removeAllCookie();
                    dismissAgreeDialog.invoke();
                    jump2Login.invoke();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }), ViewModelKt.getViewModelScope(this));
    }

    public final void onPause() {
        this.mIsPause = true;
    }

    public final void onResume() {
        this.mIsPause = false;
        if (this.misResume) {
            return;
        }
        remind();
        this.misResume = true;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(@NotNull LifecycleOwner source, @NotNull Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
    }

    public final void requestAd(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        AdManager.INSTANCE.loadInteraction(AdPosition.INTERSTITIAL_HOME_INFORMATION, activity);
    }

    public final void requestData(@NotNull Context mContext, @NotNull Function1<? super HomePageInfo, Unit> showHomePage) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(showHomePage, "showHomePage");
        requestHomePageData(showHomePage);
    }

    public final void requestDueRunInfo() {
        checkUserInfoComplete();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void requestHomeBounce() {
        this.mIsChecked = true;
        final ArrayList arrayList = new ArrayList();
        FlowKt.launchIn(DiscoveryApiManager.INSTANCE.getHomePageBounce(new HttpCallback<List<? extends HomepageBounceBean>>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.HomeViewModel$requestHomeBounce$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                this.getShowActivityDialog().postValue(arrayList);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public /* bridge */ /* synthetic */ void onSuccess(List<? extends HomepageBounceBean> list) {
                onSuccess2((List<HomepageBounceBean>) list);
            }

            /* renamed from: onSuccess, reason: avoid collision after fix types in other method */
            public void onSuccess2(@Nullable List<HomepageBounceBean> result) {
                if (result != null) {
                    List<HomepageBounceWithType> list = arrayList;
                    if (!result.isEmpty()) {
                        list.add(new HomepageBounceWithType(result, 1));
                    }
                }
            }
        }), ViewModelKt.getViewModelScope(this));
    }

    public final void requestHomePageData(@NotNull final Function1<? super HomePageInfo, Unit> showHomePage) {
        Intrinsics.checkNotNullParameter(showHomePage, "showHomePage");
        FlowKt.launchIn(CommonApiManager.INSTANCE.getHomePage(new HttpCallback<HomePageInfo>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.HomeViewModel$requestHomePageData$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
                ToastUtil toastUtil = ToastUtil.INSTANCE;
                if (message == null) {
                    message = "";
                }
                toastUtil.show(message);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                HttpCallback.DefaultImpls.onFinished(this);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable HomePageInfo result) {
                int i;
                DbManager dbManager;
                if (result != null) {
                    try {
                        String json = new Gson().toJson(result);
                        i = HomeViewModel.this.mUId;
                        HomePageInfoCache homePageInfoCache = new HomePageInfoCache(i, json);
                        dbManager = HomeViewModel.this.mDbManager;
                        dbManager.saveOrUpdate(homePageInfoCache);
                        CacheDataUtils.setHomepageInfo(homePageInfoCache);
                        showHomePage.invoke(result);
                        HomeViewModel._homePageInfoFlow.setValue(result);
                        AppExtendKt.log("获取首页配置数据 " + HomeViewModel._homePageInfoFlow.getValue());
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
        }), ViewModelKt.getViewModelScope(this));
    }

    public final void requestHostAd(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        AdManager.INSTANCE.loadInteraction(AdPosition.INTERSTITIAL_HOME_HOST, activity);
    }

    public final void requestReverseAd(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        AdManager.INSTANCE.loadInteraction(AdPosition.INTERSTITIAL_HOME_REVERSE, activity);
    }

    public final void requestTopList(@NotNull final Function1<? super List<MineFragmentListBean>, Unit> onSuccessListener) {
        Intrinsics.checkNotNullParameter(onSuccessListener, "onSuccessListener");
        FlowKt.launchIn(CommonApiManager.INSTANCE.getMineList(new HttpCallback<UserModuleTypeEntity>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.HomeViewModel$requestTopList$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
                ToastUtil toastUtil = ToastUtil.INSTANCE;
                if (message == null) {
                    message = "获取失败";
                }
                toastUtil.show(message);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                HttpCallback.DefaultImpls.onFinished(this);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable UserModuleTypeEntity result) {
                if (result != null) {
                    Function1<List<MineFragmentListBean>, Unit> function1 = onSuccessListener;
                    List<MineFragmentListBean> normalList = result.getNormalList();
                    if (normalList != null && !normalList.isEmpty()) {
                        DataStoreUtils.INSTANCE.putSyncData(MyKey.MineSportList, GsonUtil.GsonString(result.getNormalList()));
                    }
                    List<MineFragmentListBean> sportList = result.getSportList();
                    if (sportList == null || sportList.isEmpty()) {
                        return;
                    }
                    SPUtils.setParam(MyKey.MineList, GsonUtil.GsonString(result.getNormalList()));
                    DataStoreUtils.INSTANCE.putSyncData(MyKey.MineList, GsonUtil.GsonString(result.getSportList()));
                    function1.invoke(CollectionsKt.toMutableList((Collection) result.getSportList()));
                }
            }
        }), ViewModelKt.getViewModelScope(this));
    }

    public final void setMHomePageBaseUserInfo(@NotNull LiveData<BaseUserInfoEntity> liveData) {
        Intrinsics.checkNotNullParameter(liveData, "<set-?>");
        this.mHomePageBaseUserInfo = liveData;
    }

    public final void setMHomePageHeadInfoBean(@NotNull LiveData<BaseExtendedInfoEntity> liveData) {
        Intrinsics.checkNotNullParameter(liveData, "<set-?>");
        this.mHomePageHeadInfoBean = liveData;
    }

    public final void setMRoomKey(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.mRoomKey = str;
    }

    public final void setNetworkAvailable(boolean z) {
        this.isNetworkAvailable = z;
    }
}
