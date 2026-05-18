package com.zjwh.android_wh_physicalfitness.mvi.home.run;

import android.bluetooth.BluetoothAdapter;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.location.Location;
import android.net.Uri;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.acse.ottn.activity.AcseHelpManager;
import com.hjq.permissions.Permission;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.huawei.openalliance.ad.constant.br;
import com.huawei.openalliance.ad.views.PPSLabelView;
import com.umeng.analytics.pro.bm;
import com.umeng.analytics.pro.f;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.application.SWActivityLifecycleCallbacks;
import com.zjwh.android_wh_physicalfitness.common.BaseActivity;
import com.zjwh.android_wh_physicalfitness.common.BaseDialog;
import com.zjwh.android_wh_physicalfitness.common.BaseFragment;
import com.zjwh.android_wh_physicalfitness.config.MyKey;
import com.zjwh.android_wh_physicalfitness.config.SpKey;
import com.zjwh.android_wh_physicalfitness.data.ButtonClickDialogData;
import com.zjwh.android_wh_physicalfitness.databinding.FragmentHomeMapBinding;
import com.zjwh.android_wh_physicalfitness.entity.PermissionsEntity;
import com.zjwh.android_wh_physicalfitness.entity.RunAreaModels;
import com.zjwh.android_wh_physicalfitness.entity.RunFaceCheckConfigDTO;
import com.zjwh.android_wh_physicalfitness.entity.RunRuleModel;
import com.zjwh.android_wh_physicalfitness.entity.run.AlipayIdentityAuthEntity;
import com.zjwh.android_wh_physicalfitness.entity.run.RunGoalsQueryResModel;
import com.zjwh.android_wh_physicalfitness.httpmanager.CommonLiveBus;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.mvi.WebViewActivity;
import com.zjwh.android_wh_physicalfitness.mvi.home.HomeActivity;
import com.zjwh.android_wh_physicalfitness.mvi.home.SportTypeViewModel;
import com.zjwh.android_wh_physicalfitness.mvi.home.run.RunCreditFragment;
import com.zjwh.android_wh_physicalfitness.mvi.me.FaceActivity;
import com.zjwh.android_wh_physicalfitness.mvi.me.SportSettingActivityKt;
import com.zjwh.android_wh_physicalfitness.mvi.run.RunEndActivity;
import com.zjwh.android_wh_physicalfitness.mvi.run.RunFreeActivity;
import com.zjwh.android_wh_physicalfitness.mvi.run.RunRandomActivity;
import com.zjwh.android_wh_physicalfitness.mvi.run.RunSequenceActivity;
import com.zjwh.android_wh_physicalfitness.mvi.sport.FaceContractActivity;
import com.zjwh.android_wh_physicalfitness.mvi.sport.model.RunPolicyIView;
import com.zjwh.android_wh_physicalfitness.mvi.sport.model.RunPolicyViewModel;
import com.zjwh.android_wh_physicalfitness.mvi.sport.model.RunStartView;
import com.zjwh.android_wh_physicalfitness.mvi.sport.model.RunStartViewModel;
import com.zjwh.android_wh_physicalfitness.net.CommonApiManager;
import com.zjwh.android_wh_physicalfitness.statistics.EventTrackingManager;
import com.zjwh.android_wh_physicalfitness.statistics.SportTab;
import com.zjwh.android_wh_physicalfitness.statistics.UMengHelper;
import com.zjwh.android_wh_physicalfitness.utils.AppDiagLogStore;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.utils.BluetoothUtils;
import com.zjwh.android_wh_physicalfitness.utils.CacheDataUtils;
import com.zjwh.android_wh_physicalfitness.utils.DataStoreUtils;
import com.zjwh.android_wh_physicalfitness.utils.DeepKnowUtils;
import com.zjwh.android_wh_physicalfitness.utils.GsonUtil;
import com.zjwh.android_wh_physicalfitness.utils.MyRunningGoalStore;
import com.zjwh.android_wh_physicalfitness.utils.SPUtils;
import com.zjwh.android_wh_physicalfitness.utils.ToastUtil;
import com.zjwh.android_wh_physicalfitness.utils.UserManager;
import com.zjwh.android_wh_physicalfitness.utils.Utils;
import com.zjwh.android_wh_physicalfitness.utils.ViewExtKt;
import com.zjwh.android_wh_physicalfitness.view.TextViewDrawable;
import com.zjwh.android_wh_physicalfitness.view.dialog.BottomTipDialog;
import com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog;
import com.zjwh.android_wh_physicalfitness.view.dialog.MyConfirmDialog;
import com.zjwh.android_wh_physicalfitness.view.dialog.PermissionsDialog;
import com.zjwh.android_wh_physicalfitness.view.dialog.RunningAreaDialog;
import com.zjwh.android_wh_physicalfitness.view.dialog.SetMyRunningGoalDialog;
import com.zjwh.android_wh_physicalfitness.view.running.RunStartButtonState;
import com.zjwh.map.gaode.GaoDeRunControl;
import com.zjwh.map.gaode.GaoDeUtils;
import com.zjwh.map.gaode.IRunStartControl2;
import com.zjwh.sw.map.entity.SWFixedPoint;
import com.zjwh.sw.map.entity.SWLatLng;
import com.zjwh.sw.map.interfaces.listener.IDueCreateCallback;
import com.zjwh.sw.map.interfaces.listener.IMapClickListener;
import com.zjwh.sw.map.interfaces.listener.IPopViewCallback;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000È\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004B\u0005¢\u0006\u0002\u0010\u0005J\u0010\u00102\u001a\u0002032\u0006\u00104\u001a\u00020\u0007H\u0002J*\u00105\u001a\u0002032\u0006\u00106\u001a\u00020\"2\u0006\u00107\u001a\u00020$2\b\u00108\u001a\u0004\u0018\u00010\"2\u0006\u00109\u001a\u00020\u0007H\u0002J\b\u0010:\u001a\u000203H\u0002J\b\u0010;\u001a\u000203H\u0002J\b\u0010<\u001a\u000203H\u0002J*\u0010=\u001a\u0002032\u0006\u0010>\u001a\u00020&2\u0006\u0010?\u001a\u00020\"2\u0006\u00107\u001a\u00020$2\b\u00108\u001a\u0004\u0018\u00010\"H\u0002J*\u0010@\u001a\u0002032\u0006\u0010>\u001a\u00020&2\u0006\u0010?\u001a\u00020\"2\u0006\u00107\u001a\u00020$2\b\u00108\u001a\u0004\u0018\u00010\"H\u0002J\b\u0010A\u001a\u00020\u0007H\u0002J\b\u0010B\u001a\u00020\u0007H\u0002J\b\u0010C\u001a\u000203H\u0002J\b\u0010D\u001a\u000203H\u0002J\b\u0010E\u001a\u000203H\u0002J\b\u0010F\u001a\u000203H\u0014J\u0012\u0010F\u001a\u0002032\b\u0010G\u001a\u0004\u0018\u00010HH\u0016Jd\u0010I\u001a\u0002032\u0006\u00107\u001a\u00020$2\u0006\u00106\u001a\u00020\"2\u0006\u0010J\u001a\u00020\"2\u0006\u0010K\u001a\u00020\"2\b\u0010L\u001a\u0004\u0018\u00010\"2\u0006\u0010M\u001a\u00020\u00072\u0006\u0010N\u001a\u00020$2\u0006\u0010O\u001a\u00020\u00072\u0006\u00109\u001a\u00020\u00072\u0006\u0010P\u001a\u00020$2\b\u0010Q\u001a\u0004\u0018\u00010\"H\u0016J\b\u0010R\u001a\u000203H\u0014J\b\u0010S\u001a\u000203H\u0016J\b\u0010T\u001a\u000203H\u0016J\u0018\u0010U\u001a\u0002032\u0006\u00108\u001a\u00020\"2\u0006\u0010V\u001a\u00020$H\u0016J\b\u0010W\u001a\u000203H\u0016J^\u0010X\u001a\u0002032\u0006\u0010Y\u001a\u00020Z2\u0006\u0010[\u001a\u00020\u00072\b\u0010\\\u001a\u0004\u0018\u00010]2\u000e\u0010^\u001a\n\u0012\u0004\u0012\u00020_\u0018\u00010\u001e2\u0006\u00107\u001a\u00020$2\u0006\u0010V\u001a\u00020$2\b\u00108\u001a\u0004\u0018\u00010\"2\u0006\u0010`\u001a\u00020Z2\b\u0010>\u001a\u0004\u0018\u00010&H\u0016J\b\u0010a\u001a\u000203H\u0016J\u0010\u0010b\u001a\u0002032\u0006\u0010c\u001a\u00020HH\u0016JT\u0010d\u001a\u0002032\u0006\u0010J\u001a\u00020\"2\u0006\u0010K\u001a\u00020\"2\b\u0010L\u001a\u0004\u0018\u00010\"2\u0006\u0010M\u001a\u00020\u00072\u0006\u0010N\u001a\u00020$2\u0006\u0010O\u001a\u00020\u00072\u0006\u00109\u001a\u00020\u00072\u0006\u0010P\u001a\u00020$2\b\u0010Q\u001a\u0004\u0018\u00010\"H\u0002J\b\u0010e\u001a\u000203H\u0002J\u0010\u0010f\u001a\u0002032\u0006\u0010g\u001a\u00020\u0007H\u0002J\u0010\u0010h\u001a\u0002032\u0006\u0010i\u001a\u00020\u0007H\u0002J\u0012\u0010j\u001a\u0002032\b\b\u0002\u0010k\u001a\u00020\u0007H\u0002J \u0010l\u001a\u0002032\u0006\u0010m\u001a\u00020n2\u0006\u0010o\u001a\u00020n2\u0006\u0010p\u001a\u00020qH\u0016J\b\u0010r\u001a\u000203H\u0002J\b\u0010s\u001a\u000203H\u0016J*\u0010t\u001a\u0002032\u0006\u0010>\u001a\u00020&2\u0006\u0010?\u001a\u00020\"2\u0006\u00107\u001a\u00020$2\b\u00108\u001a\u0004\u0018\u00010\"H\u0002J&\u0010u\u001a\u0002032\f\u0010v\u001a\b\u0012\u0004\u0012\u00020\u001f0\u00102\u0006\u0010w\u001a\u00020\u00112\u0006\u0010x\u001a\u00020$H\u0016J\u0018\u0010y\u001a\u0002032\u0006\u00108\u001a\u00020\"2\u0006\u0010z\u001a\u00020\u0007H\u0016J\u001c\u0010{\u001a\u0002032\u0012\u0010|\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u0010H\u0016J\u0010\u0010}\u001a\u0002032\u0006\u0010~\u001a\u00020$H\u0016J\b\u0010\u007f\u001a\u000203H\u0002J*\u0010\u0080\u0001\u001a\u00030\u0081\u00012\t\u0010\u0082\u0001\u001a\u0004\u0018\u00010\"2\t\u0010\u0083\u0001\u001a\u0004\u0018\u00010\"2\n\u0010\u0084\u0001\u001a\u0005\u0018\u00010\u0085\u0001J\u0011\u0010\u0086\u0001\u001a\u0002032\u0006\u0010~\u001a\u00020$H\u0016J#\u0010\u0087\u0001\u001a\u0002032\u0006\u00109\u001a\u00020\u00072\u0006\u0010P\u001a\u00020$2\b\u0010Q\u001a\u0004\u0018\u00010\"H\u0002J=\u0010\u0087\u0001\u001a\u0002032\u0006\u00106\u001a\u00020\"2\u0006\u00107\u001a\u00020$2\b\u00108\u001a\u0004\u0018\u00010\"2\u0006\u00109\u001a\u00020\u00072\u0006\u0010P\u001a\u00020$2\b\u0010Q\u001a\u0004\u0018\u00010\"H\u0002J\u001c\u0010\u0088\u0001\u001a\u0002032\u0006\u0010~\u001a\u00020.2\t\b\u0002\u0010\u0089\u0001\u001a\u00020ZH\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u000f\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0010\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0015\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0017\u0010\u0018R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010!\u001a\u0004\u0018\u00010\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020$X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010%\u001a\u0004\u0018\u00010&X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010'\u001a\u0004\u0018\u00010\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010)\u001a\u0004\u0018\u00010*X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010+\u001a\u0004\u0018\u00010,X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u000200X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u008a\u0001"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/home/run/RunCreditFragment;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseFragment;", "Lcom/zjwh/android_wh_physicalfitness/databinding/FragmentHomeMapBinding;", "Lcom/zjwh/android_wh_physicalfitness/mvi/sport/model/RunPolicyIView;", "Lcom/zjwh/android_wh_physicalfitness/mvi/sport/model/RunStartView;", "()V", "fivePointsSuccess", "", "isChangeCampus", "isClickRunStart", "isStarFace", "lostGpsDialog", "Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog;", "mGPSDialog", "mGeoFences", "mGeoFencesList", "", "Lcom/zjwh/sw/map/entity/SWLatLng;", "mIsLocOpen", "mMapControl", "Lcom/zjwh/map/gaode/IRunStartControl2;", "mPolicyModel", "Lcom/zjwh/android_wh_physicalfitness/mvi/sport/model/RunPolicyViewModel;", "getMPolicyModel", "()Lcom/zjwh/android_wh_physicalfitness/mvi/sport/model/RunPolicyViewModel;", "mPolicyModel$delegate", "Lkotlin/Lazy;", "mPresenterMapScoring", "Lcom/zjwh/android_wh_physicalfitness/mvi/sport/model/RunStartViewModel;", "mRunPolicyList", "", "Lcom/zjwh/sw/map/entity/SWFixedPoint;", "mapPopView", "pendingMessage", "", "pendingPolicy", "", "pendingRunFaceCheckConfig", "Lcom/zjwh/android_wh_physicalfitness/entity/RunFaceCheckConfigDTO;", "pendingStringBuilder", "runPolicySuccess", "runStateBean", "Lcom/zjwh/android_wh_physicalfitness/data/ButtonClickDialogData;", "startButtonFreezeTimer", "Landroid/os/CountDownTimer;", "startButtonState", "Lcom/zjwh/android_wh_physicalfitness/view/running/RunStartButtonState;", "viewModel", "Lcom/zjwh/android_wh_physicalfitness/mvi/home/SportTypeViewModel;", "waitingForAlipayResult", "changeLostGpsView", "", br.b.V, "checkBluetooth", "runes", bm.bw, "message", "faceEnable", "checkGPS", "checkPermission", "clearPendingAlipayData", "getAliFaceDialog", "runFaceCheckConfigDTO", "stringBuilder", "getFaceDialog", "getFaceTipShownForCredit", "getLastFaceEnableForCredit", "gpsErrorDialog", "initListener", "initMapScoring", "initView", "savedInstanceState", "Landroid/os/Bundle;", "jump2Sport", "startPoint", "fivePoints", "imageUrl", "checkStatus", "failureReason", "serverCheckStatus", "faceVerifyType", "alipayUuid", "loadData", "onDestroy", "onPause", "onPolicyFailed", "operateType", "onPolicyFinish", "onPolicySuccess", "timestamp", "", "isBluetoothVerify", "geoFencesBean", "Lcom/zjwh/android_wh_physicalfitness/entity/sport/GeoFenceBean;", "runAreaModels", "Lcom/zjwh/android_wh_physicalfitness/entity/RunAreaModels;", "freezeRunTime", "onResume", "onSaveInstanceState", "outState", "prepositionService", "refreshMyGoalDisplay", "setFaceTipShownForCredit", "shown", "setLastFaceEnableForCredit", "enabled", "setMapPopView", "isSequence", "setMyLocation", f.C, "", f.D, HiAnalyticsConstant.HaKey.BI_KEY_DIRECTION, "", "showAlipayVerifyResultDialog", "showExtraError", "showFaceDialogIfNeeded", "showFivePoint", "points", "curLocation", "type", "showFivePointError", "needFinish", "showGeoFence", "fences", "showGpsState", CommonConstant.ReqAccessTokenParam.STATE_LABEL, "showMyRunningGoalDialog", "showSubmitDialog", "Lcom/zjwh/android_wh_physicalfitness/view/dialog/MyConfirmDialog;", "title", "msg", "onClickListener", "Landroid/view/View$OnClickListener;", "showTopState", "startSport", "updateStartButtonState", "freezeSeconds", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRunCreditFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RunCreditFragment.kt\ncom/zjwh/android_wh_physicalfitness/mvi/home/run/RunCreditFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,1494:1\n106#2,15:1495\n256#3,2:1510\n256#3,2:1512\n256#3,2:1514\n256#3,2:1516\n256#3,2:1518\n256#3,2:1520\n256#3,2:1522\n256#3,2:1524\n256#3,2:1526\n256#3,2:1528\n256#3,2:1530\n256#3,2:1532\n256#3,2:1534\n256#3,2:1536\n256#3,2:1538\n256#3,2:1540\n256#3,2:1542\n256#3,2:1544\n*S KotlinDebug\n*F\n+ 1 RunCreditFragment.kt\ncom/zjwh/android_wh_physicalfitness/mvi/home/run/RunCreditFragment\n*L\n97#1:1495,15\n433#1:1510,2\n438#1:1512,2\n452#1:1514,2\n470#1:1516,2\n878#1:1518,2\n879#1:1520,2\n1181#1:1522,2\n1182#1:1524,2\n1184#1:1526,2\n1185#1:1528,2\n1216#1:1530,2\n1217#1:1532,2\n1240#1:1534,2\n1241#1:1536,2\n1245#1:1538,2\n1246#1:1540,2\n1251#1:1542,2\n1252#1:1544,2\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class RunCreditFragment extends BaseFragment<FragmentHomeMapBinding> implements RunPolicyIView, RunStartView {
    private boolean fivePointsSuccess;
    private boolean isChangeCampus;
    private boolean isClickRunStart;
    private boolean isStarFace;

    @Nullable
    private BaseDialog lostGpsDialog;

    @Nullable
    private BaseDialog mGPSDialog;
    private boolean mGeoFences;

    @Nullable
    private List<? extends List<? extends SWLatLng>> mGeoFencesList;
    private boolean mIsLocOpen;

    @Nullable
    private IRunStartControl2 mMapControl;

    /* renamed from: mPolicyModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy mPolicyModel;

    @Nullable
    private RunStartViewModel mPresenterMapScoring;

    @NotNull
    private List<SWFixedPoint> mRunPolicyList;
    private boolean mapPopView;

    @Nullable
    private String pendingMessage;
    private int pendingPolicy;

    @Nullable
    private RunFaceCheckConfigDTO pendingRunFaceCheckConfig;

    @Nullable
    private String pendingStringBuilder;
    private boolean runPolicySuccess;

    @Nullable
    private ButtonClickDialogData runStateBean;

    @Nullable
    private CountDownTimer startButtonFreezeTimer;

    @NotNull
    private RunStartButtonState startButtonState;

    @NotNull
    private SportTypeViewModel viewModel;
    private boolean waitingForAlipayResult;

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[RunStartButtonState.values().length];
            try {
                iArr[RunStartButtonState.NORMAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RunStartButtonState.LOADING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RunStartButtonState.DISABLED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[RunStartButtonState.OUT_OF_AREA.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[RunStartButtonState.OUT_OF_TIME.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[RunStartButtonState.FROZEN.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public RunCreditFragment() {
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.run.RunCreditFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.run.RunCreditFragment$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ViewModelStoreOwner invoke() {
                return (ViewModelStoreOwner) Function0.this.invoke();
            }
        });
        final Function0 function02 = null;
        this.mPolicyModel = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(RunPolicyViewModel.class), new Function0<ViewModelStore>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.run.RunCreditFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ViewModelStore invoke() {
                ViewModelStoreOwner m12viewModels$lambda1;
                m12viewModels$lambda1 = FragmentViewModelLazyKt.m12viewModels$lambda1(Lazy.this);
                return m12viewModels$lambda1.getViewModelStore();
            }
        }, new Function0<CreationExtras>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.run.RunCreditFragment$special$$inlined$viewModels$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final CreationExtras invoke() {
                ViewModelStoreOwner m12viewModels$lambda1;
                CreationExtras creationExtras;
                Function0 function03 = Function0.this;
                if (function03 != null && (creationExtras = (CreationExtras) function03.invoke()) != null) {
                    return creationExtras;
                }
                m12viewModels$lambda1 = FragmentViewModelLazyKt.m12viewModels$lambda1(lazy);
                HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = m12viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) m12viewModels$lambda1 : null;
                return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.run.RunCreditFragment$special$$inlined$viewModels$default$5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ViewModelProvider.Factory invoke() {
                ViewModelStoreOwner m12viewModels$lambda1;
                ViewModelProvider.Factory defaultViewModelProviderFactory;
                m12viewModels$lambda1 = FragmentViewModelLazyKt.m12viewModels$lambda1(lazy);
                HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = m12viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) m12viewModels$lambda1 : null;
                return (hasDefaultViewModelProviderFactory == null || (defaultViewModelProviderFactory = hasDefaultViewModelProviderFactory.getDefaultViewModelProviderFactory()) == null) ? Fragment.this.getDefaultViewModelProviderFactory() : defaultViewModelProviderFactory;
            }
        });
        this.viewModel = new SportTypeViewModel();
        this.mRunPolicyList = new ArrayList();
        this.startButtonState = RunStartButtonState.DISABLED;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void changeLostGpsView(boolean show) {
        BaseDialog baseDialog;
        if (show) {
            if (this.lostGpsDialog == null) {
                gpsErrorDialog();
            }
            BaseDialog baseDialog2 = this.lostGpsDialog;
            if (baseDialog2 == null || baseDialog2.isShowing() || !isAdded() || !isResumed() || (baseDialog = this.lostGpsDialog) == null) {
                return;
            }
            baseDialog.show();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void checkBluetooth(String runes, int policy, String message, boolean faceEnable) {
        BluetoothUtils.Companion companion = BluetoothUtils.INSTANCE;
        Context requireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
        if (!companion.isSupportBle(requireContext) || companion.isBluetoothOpen()) {
            startSport(runes, policy, message, faceEnable, 1, "");
            return;
        }
        Context requireContext2 = requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext2, "requireContext(...)");
        ((MessageDialog.Builder) ((MessageDialog.Builder) new MessageDialog.Builder(requireContext2).setCancelable(false)).setCanceledOnTouchOutside(false)).setTitle("提示").setMessage(R.string.msg_no_bluetooth).setListener(new MessageDialog.OnListener() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.run.RunCreditFragment$checkBluetooth$1
            @Override // com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog.OnListener
            public void onCancel(@Nullable BaseDialog baseDialog) {
                MessageDialog.OnListener.DefaultImpls.onCancel(this, baseDialog);
            }

            @Override // com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog.OnListener
            public void onConfirm(@Nullable BaseDialog dialog) {
                BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
                if (ContextCompat.checkSelfPermission(RunCreditFragment.this.requireContext(), Permission.BLUETOOTH_CONNECT) != 0) {
                    return;
                }
                if (defaultAdapter != null) {
                    defaultAdapter.enable();
                } else {
                    ToastUtil.INSTANCE.show("启动错误，请手动开启蓝牙");
                }
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void checkGPS() {
        BaseDialog baseDialog;
        if (this.isStarFace) {
            this.isStarFace = false;
            return;
        }
        ConstraintLayout permissionNoLocation = getBinding().permissionNoLocation;
        Intrinsics.checkNotNullExpressionValue(permissionNoLocation, "permissionNoLocation");
        permissionNoLocation.setVisibility(8);
        if (Utils.isLocationEnabled(requireContext())) {
            showDialog("正在获取GPS定位");
            DeepKnowUtils.INSTANCE.emitSenseData(4, UserManager.getInstance().getUId(), (String) null);
            RunPolicyViewModel.getPolicy$default(getMPolicyModel(), 1, 0, false, 4, null);
            return;
        }
        if (this.mGPSDialog == null) {
            Context requireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
            this.mGPSDialog = ((MessageDialog.Builder) ((MessageDialog.Builder) new MessageDialog.Builder(requireContext).setCanceledOnTouchOutside(false)).setCancelable(false)).setTitle(R.string.no_gps).setMessage(R.string.msg_no_gps).setCancel(R.string.cancel).setConfirm(R.string.open).setListener(new MessageDialog.OnListener() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.run.RunCreditFragment$checkGPS$1
                @Override // com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog.OnListener
                public void onCancel(@Nullable BaseDialog dialog) {
                    if (dialog != null) {
                        dialog.dismiss();
                    }
                }

                @Override // com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog.OnListener
                public void onConfirm(@Nullable BaseDialog dialog) {
                    if (dialog != null) {
                        dialog.dismiss();
                    }
                    try {
                        Intent intent = new Intent("android.settings.LOCATION_SOURCE_SETTINGS");
                        PackageManager packageManager = RunCreditFragment.this.requireContext().getPackageManager();
                        if ((packageManager != null ? packageManager.resolveActivity(intent, 65536) : null) != null) {
                            RunCreditFragment.this.startActivity(intent);
                        } else {
                            ToastUtil.INSTANCE.show("启动错误，请手动开启gps");
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }).create();
        }
        BaseDialog baseDialog2 = this.mGPSDialog;
        if (baseDialog2 == null || baseDialog2.isShowing() || (baseDialog = this.mGPSDialog) == null) {
            return;
        }
        baseDialog.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void checkPermission() {
        SportTypeViewModel sportTypeViewModel = this.viewModel;
        Context requireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
        if (sportTypeViewModel.getPermissions(requireContext) == 1) {
            ConstraintLayout permissionNoLocation = getBinding().permissionNoLocation;
            Intrinsics.checkNotNullExpressionValue(permissionNoLocation, "permissionNoLocation");
            permissionNoLocation.setVisibility(0);
            return;
        }
        SportTypeViewModel sportTypeViewModel2 = this.viewModel;
        Context requireContext2 = requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext2, "requireContext(...)");
        if (sportTypeViewModel2.getPermissions(requireContext2) != 3) {
            checkGPS();
            ConstraintLayout permissionNoLocation2 = getBinding().permissionNoLocation;
            Intrinsics.checkNotNullExpressionValue(permissionNoLocation2, "permissionNoLocation");
            permissionNoLocation2.setVisibility(8);
            return;
        }
        getBinding().permissionNoTitle.setText("开启相关权限");
        getBinding().permissionNoTip.setText("按学校要求计分跑会计算跑步成绩，故需开启以下权限才可进行。如不开启以下权限，您可以使用自由跑");
        ConstraintLayout permissionNoLocation3 = getBinding().permissionNoLocation;
        Intrinsics.checkNotNullExpressionValue(permissionNoLocation3, "permissionNoLocation");
        permissionNoLocation3.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void clearPendingAlipayData() {
        this.pendingRunFaceCheckConfig = null;
        this.pendingStringBuilder = null;
        this.pendingPolicy = 0;
        this.pendingMessage = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void getAliFaceDialog(final RunFaceCheckConfigDTO runFaceCheckConfigDTO, final String stringBuilder, final int policy, final String message) {
        Context requireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
        new BottomTipDialog.Builder(requireContext).setTitle("实名认证").setTitleIcon("👤").setMessage("根据学校要求，实名认证后方可进行跑步").setCancelText(null).setConfirmText("去认证").setListener(new BottomTipDialog.OnListener() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.run.RunCreditFragment$getAliFaceDialog$1
            @Override // com.zjwh.android_wh_physicalfitness.view.dialog.BottomTipDialog.OnListener
            public void onCancel(@Nullable BaseDialog dialog) {
            }

            @Override // com.zjwh.android_wh_physicalfitness.view.dialog.BottomTipDialog.OnListener
            public void onClose(@Nullable BaseDialog dialog) {
                if (dialog != null) {
                    dialog.dismiss();
                }
                RunCreditFragment.this.showFaceDialogIfNeeded(runFaceCheckConfigDTO, stringBuilder, policy, message);
            }

            @Override // com.zjwh.android_wh_physicalfitness.view.dialog.BottomTipDialog.OnListener
            public void onConfirm(@Nullable BaseDialog dialog) {
                RunCreditFragment.this.waitingForAlipayResult = true;
                RunCreditFragment.this.pendingRunFaceCheckConfig = runFaceCheckConfigDTO;
                RunCreditFragment.this.pendingStringBuilder = stringBuilder;
                RunCreditFragment.this.pendingPolicy = policy;
                RunCreditFragment.this.pendingMessage = message;
                Object param = SPUtils.getParam(MyKey.HTTP_TOKEN, "");
                Intrinsics.checkNotNull(param, "null cannot be cast to non-null type kotlin.String");
                RunCreditFragment.this.startActivity(new Intent(CommonConstant.ACTION.HWID_SCHEME_URL, Uri.parse("alipays://platformapi/startapp?appId=2021006124621482&page=pages/index/index&query=token%3D" + ((String) param) + "%26type%3Dreal_name%26uid%3D" + UserManager.getInstance().getUId())));
            }
        }).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void getFaceDialog(final RunFaceCheckConfigDTO runFaceCheckConfigDTO, final String stringBuilder, final int policy, final String message) {
        Context requireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
        BottomTipDialog.Builder titleIcon = new BottomTipDialog.Builder(requireContext).setTitle("人脸验证").setTitleIcon("👤");
        Boolean hasFace = runFaceCheckConfigDTO.getHasFace();
        Boolean bool = Boolean.TRUE;
        titleIcon.setMessage(!Intrinsics.areEqual(hasFace, bool) ? "根据学校要求，人脸录入通过后方可进行跑步" : "学校已开启人脸验证，跑步需进行刷脸验证，若3次验证失败或倒计时结束未完成验证，将导致成绩不达标。").setCancelText(null).setConfirmText(!Intrinsics.areEqual(runFaceCheckConfigDTO.getHasFace(), bool) ? "去录入" : "知道了").setListener(new BottomTipDialog.OnListener() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.run.RunCreditFragment$getFaceDialog$1
            @Override // com.zjwh.android_wh_physicalfitness.view.dialog.BottomTipDialog.OnListener
            public void onCancel(@Nullable BaseDialog dialog) {
            }

            @Override // com.zjwh.android_wh_physicalfitness.view.dialog.BottomTipDialog.OnListener
            public void onClose(@Nullable BaseDialog baseDialog) {
                BottomTipDialog.OnListener.DefaultImpls.onClose(this, baseDialog);
            }

            @Override // com.zjwh.android_wh_physicalfitness.view.dialog.BottomTipDialog.OnListener
            public void onConfirm(@Nullable BaseDialog dialog) {
                RunStartViewModel runStartViewModel;
                if (!Intrinsics.areEqual(RunFaceCheckConfigDTO.this.getHasFace(), Boolean.TRUE)) {
                    FaceActivity.Companion companion = FaceActivity.INSTANCE;
                    Context requireContext2 = this.requireContext();
                    Intrinsics.checkNotNullExpressionValue(requireContext2, "requireContext(...)");
                    companion.start(requireContext2, "", "", -1);
                    return;
                }
                this.isStarFace = true;
                List<Integer> type = RunFaceCheckConfigDTO.this.getType();
                if (type == null || !type.contains(1)) {
                    this.setFaceTipShownForCredit(true);
                    runStartViewModel = this.mPresenterMapScoring;
                    if (runStartViewModel != null) {
                        runStartViewModel.setCheckStatus(true);
                    }
                    this.startSport(stringBuilder, policy, message, RunFaceCheckConfigDTO.this.getEnable(), 1, "");
                    return;
                }
                this.setFaceTipShownForCredit(true);
                FaceContractActivity.Companion companion2 = FaceContractActivity.INSTANCE;
                FragmentActivity requireActivity = this.requireActivity();
                Intrinsics.checkNotNull(requireActivity, "null cannot be cast to non-null type com.zjwh.android_wh_physicalfitness.common.BaseActivity<*>");
                int checkValidTime = RunFaceCheckConfigDTO.this.getCheckValidTime();
                final RunCreditFragment runCreditFragment = this;
                final String str = stringBuilder;
                final int i = policy;
                final String str2 = message;
                final RunFaceCheckConfigDTO runFaceCheckConfigDTO2 = RunFaceCheckConfigDTO.this;
                companion2.start((BaseActivity) requireActivity, 1, checkValidTime, true, true, new FaceContractActivity.OnFaceContractListener() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.run.RunCreditFragment$getFaceDialog$1$onConfirm$1
                    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.FaceContractActivity.OnFaceContractListener
                    public void onContinue(@NotNull String str3, boolean z, boolean z2, int i2, boolean z3, boolean z4, @Nullable String str4) {
                        FaceContractActivity.OnFaceContractListener.DefaultImpls.onContinue(this, str3, z, z2, i2, z3, z4, str4);
                    }

                    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.FaceContractActivity.OnFaceContractListener
                    public void onError(boolean z, int i2, boolean z2, boolean z3, @Nullable String str3) {
                        FaceContractActivity.OnFaceContractListener.DefaultImpls.onError(this, z, i2, z2, z3, str3);
                    }

                    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.FaceContractActivity.OnFaceContractListener
                    public void onNetworkError(int i2, boolean z, boolean z2, @Nullable String str3) {
                        FaceContractActivity.OnFaceContractListener.DefaultImpls.onNetworkError(this, i2, z, z2, str3);
                    }

                    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.FaceContractActivity.OnFaceContractListener
                    public void onSuccess(@NotNull String imageUrl, boolean checkStatus, boolean isFinish, int failureReason, boolean serverCheckStatus, boolean isAlipayFaceVerify, @Nullable String alipayUuid) {
                        RunStartViewModel runStartViewModel2;
                        RunStartViewModel runStartViewModel3;
                        RunStartViewModel runStartViewModel4;
                        RunStartViewModel runStartViewModel5;
                        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
                        RunCreditFragment.this.isClickRunStart = true;
                        runStartViewModel2 = RunCreditFragment.this.mPresenterMapScoring;
                        if (runStartViewModel2 != null) {
                            runStartViewModel2.setImageUrl(imageUrl);
                        }
                        runStartViewModel3 = RunCreditFragment.this.mPresenterMapScoring;
                        if (runStartViewModel3 != null) {
                            runStartViewModel3.setCheckStatus(checkStatus);
                        }
                        runStartViewModel4 = RunCreditFragment.this.mPresenterMapScoring;
                        if (runStartViewModel4 != null) {
                            runStartViewModel4.setFailureReason(failureReason);
                        }
                        runStartViewModel5 = RunCreditFragment.this.mPresenterMapScoring;
                        if (runStartViewModel5 != null) {
                            runStartViewModel5.setServerCheckStatus(serverCheckStatus);
                        }
                        RunCreditFragment.this.startSport(str, i, str2, runFaceCheckConfigDTO2.getEnable(), isAlipayFaceVerify ? 2 : 1, alipayUuid);
                    }
                });
            }
        }).show();
    }

    private final boolean getFaceTipShownForCredit() {
        return Intrinsics.areEqual(SPUtils.getParam("face_tip_shown_credit_" + UserManager.getInstance().getUId(), Boolean.FALSE), Boolean.TRUE);
    }

    private final boolean getLastFaceEnableForCredit() {
        return Intrinsics.areEqual(SPUtils.getParam("face_last_enable_credit_" + UserManager.getInstance().getUId(), Boolean.FALSE), Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final RunPolicyViewModel getMPolicyModel() {
        return (RunPolicyViewModel) this.mPolicyModel.getValue();
    }

    private final void gpsErrorDialog() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new PermissionsEntity(0, "去开阔处", "请到户外以及建筑物不密集的地方重试", "🧭", false));
        arrayList.add(new PermissionsEntity(0, "重启手机", "用于获取精准定位，生成跑步轨迹", "🔄", false));
        arrayList.add(new PermissionsEntity(0, "打开WIFI开关", "无需连接WIFI网络只需打开WIFI开关", "🛜", false));
        arrayList.add(new PermissionsEntity(0, "定位类型选择高精度", "在设置界面将定位类型设置为高精度", "📍", false));
        Context requireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
        this.lostGpsDialog = PermissionsDialog.Builder.setList$default(new PermissionsDialog.Builder(requireContext).setTitle("GPS信号弱 无法开始").setTitleColor(R.color.color_warning).setContent("通过以下方式改善GPS定位").setConfirm("重试"), arrayList, false, 2, null).setListener(new PermissionsDialog.OnListener() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.run.RunCreditFragment$gpsErrorDialog$1
            @Override // com.zjwh.android_wh_physicalfitness.view.dialog.PermissionsDialog.OnListener
            public void onCancel(@Nullable BaseDialog baseDialog) {
                PermissionsDialog.OnListener.DefaultImpls.onCancel(this, baseDialog);
            }

            @Override // com.zjwh.android_wh_physicalfitness.view.dialog.PermissionsDialog.OnListener
            public void onSelected(@Nullable BaseDialog dialog) {
                if (dialog != null) {
                    dialog.dismiss();
                }
            }
        }).create();
    }

    private final void initListener() {
        ConstraintLayout permissionNoLocation = getBinding().permissionNoLocation;
        Intrinsics.checkNotNullExpressionValue(permissionNoLocation, "permissionNoLocation");
        AppExtendKt.setOnClickListen$default(permissionNoLocation, 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.run.RunCreditFragment$initListener$1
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
                SportTypeViewModel sportTypeViewModel;
                SportTypeViewModel sportTypeViewModel2;
                SportTypeViewModel sportTypeViewModel3;
                SportTypeViewModel sportTypeViewModel4;
                sportTypeViewModel = RunCreditFragment.this.viewModel;
                Context requireContext = RunCreditFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                if (sportTypeViewModel.getPermissions(requireContext) == 1) {
                    sportTypeViewModel4 = RunCreditFragment.this.viewModel;
                    Context requireContext2 = RunCreditFragment.this.requireContext();
                    Intrinsics.checkNotNullExpressionValue(requireContext2, "requireContext(...)");
                    AnonymousClass1 anonymousClass1 = new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.run.RunCreditFragment$initListener$1.1
                        /* renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.INSTANCE;
                        }
                    };
                    final RunCreditFragment runCreditFragment = RunCreditFragment.this;
                    sportTypeViewModel4.getPermissionsLocation(requireContext2, "户外跑将使用移动设备的定位服务，请前往开启", "取消", "去设置", anonymousClass1, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.run.RunCreditFragment$initListener$1.2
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
                            RunCreditFragment.this.checkPermission();
                        }
                    });
                    return;
                }
                sportTypeViewModel2 = RunCreditFragment.this.viewModel;
                Context requireContext3 = RunCreditFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext3, "requireContext(...)");
                if (sportTypeViewModel2.getPermissions(requireContext3) == 3) {
                    sportTypeViewModel3 = RunCreditFragment.this.viewModel;
                    Context requireContext4 = RunCreditFragment.this.requireContext();
                    Intrinsics.checkNotNullExpressionValue(requireContext4, "requireContext(...)");
                    AnonymousClass3 anonymousClass3 = new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.run.RunCreditFragment$initListener$1.3
                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.INSTANCE;
                        }

                        /* renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            CommonLiveBus.INSTANCE.getSelectRunType().postValue(1);
                        }
                    };
                    final RunCreditFragment runCreditFragment2 = RunCreditFragment.this;
                    sportTypeViewModel3.getPermissionsType(requireContext4, "按学校要求计分跑会计算跑步成绩，故需开启以下权限才可进行。如不开启以下权限，您可以使用自由跑", "暂不设置进行自由跑", "去设置", false, anonymousClass3, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.run.RunCreditFragment$initListener$1.4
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
                            RunCreditFragment.this.checkPermission();
                        }
                    });
                }
            }
        }, 1, null);
        TextViewDrawable tvTarget = getBinding().tvTarget;
        Intrinsics.checkNotNullExpressionValue(tvTarget, "tvTarget");
        AppExtendKt.setOnClickListen$default(tvTarget, 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.run.RunCreditFragment$initListener$2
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
                RunPolicyViewModel mPolicyModel;
                if (CacheDataUtils.getSemesterInfo() == null) {
                    RunCreditFragment.this.showSubmitDialog("提示", "学校未开设学期", null).show();
                } else {
                    mPolicyModel = RunCreditFragment.this.getMPolicyModel();
                    RunPolicyViewModel.getPolicy$default(mPolicyModel, 1, 1, false, 4, null);
                }
            }
        }, 1, null);
        LinearLayout btnMapGoal = getBinding().btnMapGoal;
        Intrinsics.checkNotNullExpressionValue(btnMapGoal, "btnMapGoal");
        AppExtendKt.setOnClickListen$default(btnMapGoal, 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.run.RunCreditFragment$initListener$3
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
                UMengHelper.uMengEvent(RunCreditFragment.this.requireContext(), UMengHelper.UMengEventId.CLICK_TARGET_BUTTON, UMengHelper.UMengKey.RUN_MODEL, "1");
                RunCreditFragment.this.showMyRunningGoalDialog();
            }
        }, 1, null);
        refreshMyGoalDisplay();
        ImageView IvLocation = getBinding().IvLocation;
        Intrinsics.checkNotNullExpressionValue(IvLocation, "IvLocation");
        AppExtendKt.setOnClickListen$default(IvLocation, 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.run.RunCreditFragment$initListener$4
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
                FragmentHomeMapBinding binding;
                IRunStartControl2 iRunStartControl2;
                binding = RunCreditFragment.this.getBinding();
                Location myLocation = binding.mapView.getMap().getMyLocation();
                if (myLocation != null) {
                    SWLatLng initLatLng = GaoDeUtils.initLatLng(myLocation.getLatitude(), myLocation.getLongitude(), -1.0d, -1.0d, RunCreditFragment.this.requireContext());
                    iRunStartControl2 = RunCreditFragment.this.mMapControl;
                    if (iRunStartControl2 != null) {
                        iRunStartControl2.resetMyLocation(initLatLng.getGLat(), initLatLng.getGLon());
                    }
                }
                UMengHelper.uMengEvent(RunCreditFragment.this.requireContext(), UMengHelper.UMengEventId.CLICK_LOCATION_BUTTON, UMengHelper.UMengKey.RUN_MODEL, "1");
            }
        }, 1, null);
        ImageView btnRefresh = getBinding().btnRefresh;
        Intrinsics.checkNotNullExpressionValue(btnRefresh, "btnRefresh");
        AppExtendKt.setOnClickListen$default(btnRefresh, 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.run.RunCreditFragment$initListener$5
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
                boolean z;
                RunStartViewModel runStartViewModel;
                RunPolicyViewModel mPolicyModel;
                z = RunCreditFragment.this.runPolicySuccess;
                if (z) {
                    RunCreditFragment.updateStartButtonState$default(RunCreditFragment.this, RunStartButtonState.LOADING, 0L, 2, null);
                    runStartViewModel = RunCreditFragment.this.mPresenterMapScoring;
                    if (runStartViewModel != null) {
                        runStartViewModel.requestFivePoint(false);
                    }
                } else {
                    mPolicyModel = RunCreditFragment.this.getMPolicyModel();
                    RunPolicyViewModel.getPolicy$default(mPolicyModel, 1, 0, false, 4, null);
                }
                UMengHelper.uMengEvent(RunCreditFragment.this.requireContext(), UMengHelper.UMengEventId.CLICK_REFRESH_BUTTON, UMengHelper.UMengKey.RUN_MODEL, "1");
            }
        }, 1, null);
        FrameLayout sportTypeStartBtn = getBinding().sportTypeStartBtn;
        Intrinsics.checkNotNullExpressionValue(sportTypeStartBtn, "sportTypeStartBtn");
        AppExtendKt.setOnClickListen$default(sportTypeStartBtn, 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.run.RunCreditFragment$initListener$6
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
                SportTypeViewModel sportTypeViewModel;
                SportTypeViewModel sportTypeViewModel2;
                RunStartButtonState runStartButtonState;
                RunStartViewModel runStartViewModel;
                ButtonClickDialogData buttonClickDialogData;
                SportTypeViewModel sportTypeViewModel3;
                RunPolicyViewModel mPolicyModel;
                ButtonClickDialogData buttonClickDialogData2;
                ButtonClickDialogData buttonClickDialogData3;
                ButtonClickDialogData buttonClickDialogData4;
                ButtonClickDialogData buttonClickDialogData5;
                ButtonClickDialogData buttonClickDialogData6;
                SportTypeViewModel sportTypeViewModel4;
                SportTypeViewModel sportTypeViewModel5;
                UMengHelper.uMengEvent(RunCreditFragment.this.requireContext(), UMengHelper.UMengEventId.CLICK_GO_BUTTON, UMengHelper.UMengKey.RUN_MODEL, "1");
                sportTypeViewModel = RunCreditFragment.this.viewModel;
                Context requireContext = RunCreditFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                if (sportTypeViewModel.getPermissions(requireContext) == 1) {
                    sportTypeViewModel5 = RunCreditFragment.this.viewModel;
                    Context requireContext2 = RunCreditFragment.this.requireContext();
                    Intrinsics.checkNotNullExpressionValue(requireContext2, "requireContext(...)");
                    AnonymousClass1 anonymousClass1 = new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.run.RunCreditFragment$initListener$6.1
                        /* renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.INSTANCE;
                        }
                    };
                    final RunCreditFragment runCreditFragment = RunCreditFragment.this;
                    sportTypeViewModel5.getPermissionsLocation(requireContext2, "户外跑将使用移动设备的定位服务，请前往开启", "取消", "去设置", anonymousClass1, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.run.RunCreditFragment$initListener$6.2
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
                            RunCreditFragment.this.checkPermission();
                        }
                    });
                    return;
                }
                sportTypeViewModel2 = RunCreditFragment.this.viewModel;
                Context requireContext3 = RunCreditFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext3, "requireContext(...)");
                if (sportTypeViewModel2.getPermissions(requireContext3) == 3) {
                    sportTypeViewModel4 = RunCreditFragment.this.viewModel;
                    Context requireContext4 = RunCreditFragment.this.requireContext();
                    Intrinsics.checkNotNullExpressionValue(requireContext4, "requireContext(...)");
                    AnonymousClass3 anonymousClass3 = new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.run.RunCreditFragment$initListener$6.3
                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.INSTANCE;
                        }

                        /* renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            CommonLiveBus.INSTANCE.getSelectRunType().postValue(1);
                        }
                    };
                    final RunCreditFragment runCreditFragment2 = RunCreditFragment.this;
                    sportTypeViewModel4.getPermissionsType(requireContext4, "按学校要求计分跑会计算跑步成绩，故需开启以下权限才可进行。如不开启以下权限，您可以使用自由跑", "暂不设置进行自由跑", "去设置", false, anonymousClass3, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.run.RunCreditFragment$initListener$6.4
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
                            RunCreditFragment.this.checkPermission();
                        }
                    });
                    return;
                }
                EventTrackingManager.statistics$default(EventTrackingManager.INSTANCE, 10001, SportTab.SPORT_RUN_START.getModelType(), null, 4, null);
                runStartButtonState = RunCreditFragment.this.startButtonState;
                if (runStartButtonState == RunStartButtonState.LOADING) {
                    RunCreditFragment.this.changeLostGpsView(true);
                    return;
                }
                runStartViewModel = RunCreditFragment.this.mPresenterMapScoring;
                if (runStartViewModel != null && !runStartViewModel.isInFences()) {
                    RunCreditFragment runCreditFragment3 = RunCreditFragment.this;
                    ButtonClickDialogData buttonClickDialogData7 = new ButtonClickDialogData(null, null, null, null, null, null, null, 127, null);
                    Boolean bool = Boolean.FALSE;
                    runCreditFragment3.runStateBean = ButtonClickDialogData.copy$default(buttonClickDialogData7, bool, bool, "😿", "无法开启计分跑", "不在有效区域内", "知道了", null, 64, null);
                    RunCreditFragment.updateStartButtonState$default(RunCreditFragment.this, RunStartButtonState.OUT_OF_AREA, 0L, 2, null);
                }
                buttonClickDialogData = RunCreditFragment.this.runStateBean;
                if (buttonClickDialogData == null) {
                    sportTypeViewModel3 = RunCreditFragment.this.viewModel;
                    if (sportTypeViewModel3.getFiveType() != -1) {
                        mPolicyModel = RunCreditFragment.this.getMPolicyModel();
                        mPolicyModel.getPolicy(1, 0, true);
                        RunCreditFragment.this.isClickRunStart = true;
                        return;
                    }
                    return;
                }
                Context requireContext5 = RunCreditFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext5, "requireContext(...)");
                BottomTipDialog.Builder builder = new BottomTipDialog.Builder(requireContext5);
                buttonClickDialogData2 = RunCreditFragment.this.runStateBean;
                Intrinsics.checkNotNull(buttonClickDialogData2);
                BottomTipDialog.Builder title = builder.setTitle(buttonClickDialogData2.getTitle());
                buttonClickDialogData3 = RunCreditFragment.this.runStateBean;
                Intrinsics.checkNotNull(buttonClickDialogData3);
                BottomTipDialog.Builder titleIcon = title.setTitleIcon(buttonClickDialogData3.getIconTitle());
                buttonClickDialogData4 = RunCreditFragment.this.runStateBean;
                Intrinsics.checkNotNull(buttonClickDialogData4);
                BottomTipDialog.Builder message = titleIcon.setMessage(buttonClickDialogData4.getDialogMessage());
                buttonClickDialogData5 = RunCreditFragment.this.runStateBean;
                Intrinsics.checkNotNull(buttonClickDialogData5);
                BottomTipDialog.Builder cancelText = message.setCancelText(buttonClickDialogData5.getCancel());
                buttonClickDialogData6 = RunCreditFragment.this.runStateBean;
                Intrinsics.checkNotNull(buttonClickDialogData6);
                BottomTipDialog.Builder confirmText = cancelText.setConfirmText(buttonClickDialogData6.getConfirm());
                final RunCreditFragment runCreditFragment4 = RunCreditFragment.this;
                confirmText.setListener(new BottomTipDialog.OnListener() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.run.RunCreditFragment$initListener$6.5
                    @Override // com.zjwh.android_wh_physicalfitness.view.dialog.BottomTipDialog.OnListener
                    public void onCancel(@Nullable BaseDialog dialog) {
                        RunPolicyViewModel mPolicyModel2;
                        mPolicyModel2 = RunCreditFragment.this.getMPolicyModel();
                        RunPolicyViewModel.getPolicy$default(mPolicyModel2, 1, 0, false, 4, null);
                    }

                    @Override // com.zjwh.android_wh_physicalfitness.view.dialog.BottomTipDialog.OnListener
                    public void onClose(@Nullable BaseDialog baseDialog) {
                        BottomTipDialog.OnListener.DefaultImpls.onClose(this, baseDialog);
                    }

                    @Override // com.zjwh.android_wh_physicalfitness.view.dialog.BottomTipDialog.OnListener
                    public void onConfirm(@Nullable BaseDialog dialog) {
                    }
                }).show();
            }
        }, 1, null);
        TextViewDrawable tvRunningArea = getBinding().tvRunningArea;
        Intrinsics.checkNotNullExpressionValue(tvRunningArea, "tvRunningArea");
        AppExtendKt.setOnClickListen$default(tvRunningArea, 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.run.RunCreditFragment$initListener$7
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
                SportTypeViewModel sportTypeViewModel;
                Context requireContext = RunCreditFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                RunningAreaDialog.Builder selectedPosition = new RunningAreaDialog.Builder(requireContext).setSelectedPosition(SportTypeViewModel.INSTANCE.getSelectedPosition());
                sportTypeViewModel = RunCreditFragment.this.viewModel;
                RunningAreaDialog.Builder data = selectedPosition.setData(sportTypeViewModel.getRunAreaModels());
                final RunCreditFragment runCreditFragment = RunCreditFragment.this;
                data.setListener(new RunningAreaDialog.OnListener() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.run.RunCreditFragment$initListener$7.1
                    @Override // com.zjwh.android_wh_physicalfitness.view.dialog.RunningAreaDialog.OnListener
                    public void onCancel(@Nullable BaseDialog baseDialog) {
                        RunningAreaDialog.OnListener.DefaultImpls.onCancel(this, baseDialog);
                    }

                    @Override // com.zjwh.android_wh_physicalfitness.view.dialog.RunningAreaDialog.OnListener
                    public void onSelectRunningArea(@Nullable BaseDialog dialog, @NotNull RunAreaModels data2, int selectedPosition2) {
                        IRunStartControl2 iRunStartControl2;
                        List list;
                        SportTypeViewModel sportTypeViewModel2;
                        FragmentHomeMapBinding binding;
                        RunStartViewModel runStartViewModel;
                        RunStartViewModel runStartViewModel2;
                        RunStartViewModel runStartViewModel3;
                        Intrinsics.checkNotNullParameter(data2, "data");
                        RunCreditFragment.this.mGeoFences = false;
                        iRunStartControl2 = RunCreditFragment.this.mMapControl;
                        if (iRunStartControl2 != null) {
                            iRunStartControl2.clearFilePoint();
                        }
                        list = RunCreditFragment.this.mRunPolicyList;
                        list.clear();
                        sportTypeViewModel2 = RunCreditFragment.this.viewModel;
                        sportTypeViewModel2.setFiveType(-1);
                        binding = RunCreditFragment.this.getBinding();
                        binding.tvRunningArea.setText(data2.getName());
                        runStartViewModel = RunCreditFragment.this.mPresenterMapScoring;
                        if (runStartViewModel != null) {
                            runStartViewModel.getGeoFence(selectedPosition2);
                        }
                        runStartViewModel2 = RunCreditFragment.this.mPresenterMapScoring;
                        if (runStartViewModel2 != null) {
                            runStartViewModel2.setRunAreaIdInternal(data2.getId());
                        }
                        runStartViewModel3 = RunCreditFragment.this.mPresenterMapScoring;
                        if (runStartViewModel3 != null) {
                            runStartViewModel3.requestFivePoint(false);
                        }
                        SportTypeViewModel.INSTANCE.setSelectedPosition(selectedPosition2);
                    }
                }).show();
            }
        }, 1, null);
        LinearLayout btnMapSportWarmUp = getBinding().btnMapSportWarmUp;
        Intrinsics.checkNotNullExpressionValue(btnMapSportWarmUp, "btnMapSportWarmUp");
        AppExtendKt.setOnClickListen$default(btnMapSportWarmUp, 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.run.RunCreditFragment$initListener$8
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
                UMengHelper.uMengEvent(RunCreditFragment.this.requireContext(), UMengHelper.UMengEventId.CLICK_WARMUP_BUTTON, UMengHelper.UMengKey.RUN_MODEL, "1");
                WebViewActivity.Companion companion = WebViewActivity.INSTANCE;
                FragmentActivity requireActivity = RunCreditFragment.this.requireActivity();
                Intrinsics.checkNotNullExpressionValue(requireActivity, "requireActivity(...)");
                companion.start(requireActivity, RunCreditFragment.this.getString(R.string.sport_course) + "#/pages/detail/detail?type=warmup");
            }
        }, 1, null);
        HomeActivity.INSTANCE.getChangeCampus().observe(getViewLifecycleOwner(), new RunCreditFragment$sam$androidx_lifecycle_Observer$0(new Function1<Pair<? extends String, ? extends Integer>, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.run.RunCreditFragment$initListener$9
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Pair<? extends String, ? extends Integer> pair) {
                invoke2((Pair<String, Integer>) pair);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Pair<String, Integer> pair) {
                if (pair != null) {
                    RunCreditFragment runCreditFragment = RunCreditFragment.this;
                    if (pair.getFirst() != null) {
                        runCreditFragment.isChangeCampus = true;
                    }
                }
            }
        }));
    }

    private final void initMapScoring() {
        if (Utils.needChangeThemeRes()) {
            IRunStartControl2 iRunStartControl2 = this.mMapControl;
            if (iRunStartControl2 != null) {
                iRunStartControl2.onImageReplace(Utils.getRunPointMap(), 2);
                return;
            }
            return;
        }
        IRunStartControl2 iRunStartControl22 = this.mMapControl;
        if (iRunStartControl22 != null) {
            iRunStartControl22.onImageReplace(null, 2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void jump2Sport$lambda$4(RunCreditFragment this$0, String startPoint, String fivePoints, String str, boolean z, int i, boolean z2, boolean z3, int i2, String str2, String str3) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(startPoint, "$startPoint");
        Intrinsics.checkNotNullParameter(fivePoints, "$fivePoints");
        Intrinsics.checkNotNull(str3);
        int parseInt = Integer.parseInt(str3);
        if (parseInt != 0) {
            if (parseInt != 1) {
                if (parseInt != 2) {
                    if (parseInt != 3) {
                        updateStartButtonState$default(this$0, RunStartButtonState.NORMAL, 0L, 2, null);
                        return;
                    }
                }
            }
            FragmentActivity requireActivity = this$0.requireActivity();
            Intrinsics.checkNotNullExpressionValue(requireActivity, "requireActivity(...)");
            SportSettingActivityKt.startSportSettingActivity(requireActivity);
            updateStartButtonState$default(this$0, RunStartButtonState.NORMAL, 0L, 2, null);
            return;
        }
        this$0.prepositionService(startPoint, fivePoints, str, z, i, z2, z3, i2, str2);
    }

    private final void prepositionService(final String startPoint, final String fivePoints, final String imageUrl, final boolean checkStatus, final int failureReason, final boolean serverCheckStatus, boolean faceEnable, final int faceVerifyType, final String alipayUuid) {
        AppDiagLogStore appDiagLogStore = AppDiagLogStore.INSTANCE;
        Context requireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
        appDiagLogStore.appendTextLine(requireContext, "计分跑 " + this.runPolicySuccess + PPSLabelView.Code + this.viewModel.getRunes() + PPSLabelView.Code + this.viewModel.getPolicy() + " 起点" + startPoint + "/n 五个点" + fivePoints);
        updateStartButtonState$default(this, RunStartButtonState.DISABLED, 0L, 2, null);
        this.viewModel.getPermissionsBackgroundLocation(getMContext(), "按学校要求计分跑会计算跑步成绩，故需开启以下权限才可进行。如不开启以下权限，您可以使用自由跑", "暂不设置进行自由跑", "去设置", new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.run.RunCreditFragment$prepositionService$1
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
                RunCreditFragment.updateStartButtonState$default(RunCreditFragment.this, RunStartButtonState.NORMAL, 0L, 2, null);
            }
        }, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.run.RunCreditFragment$prepositionService$2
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
                SportTypeViewModel sportTypeViewModel;
                SportTypeViewModel sportTypeViewModel2;
                SportTypeViewModel sportTypeViewModel3;
                SportTypeViewModel sportTypeViewModel4;
                sportTypeViewModel = RunCreditFragment.this.viewModel;
                int policy = sportTypeViewModel.getPolicy();
                if (policy == 0) {
                    RunRandomActivity.Companion companion = RunRandomActivity.INSTANCE;
                    FragmentActivity requireActivity = RunCreditFragment.this.requireActivity();
                    Intrinsics.checkNotNullExpressionValue(requireActivity, "requireActivity(...)");
                    sportTypeViewModel2 = RunCreditFragment.this.viewModel;
                    companion.start(requireActivity, sportTypeViewModel2.getRunes(), startPoint, fivePoints, imageUrl, checkStatus, failureReason, serverCheckStatus, faceVerifyType, alipayUuid);
                    return;
                }
                if (policy == 1) {
                    RunSequenceActivity.Companion companion2 = RunSequenceActivity.INSTANCE;
                    FragmentActivity requireActivity2 = RunCreditFragment.this.requireActivity();
                    Intrinsics.checkNotNullExpressionValue(requireActivity2, "requireActivity(...)");
                    sportTypeViewModel3 = RunCreditFragment.this.viewModel;
                    companion2.start(requireActivity2, sportTypeViewModel3.getRunes(), startPoint, fivePoints, imageUrl, checkStatus, failureReason, serverCheckStatus, faceVerifyType, alipayUuid);
                    return;
                }
                if (policy != 2) {
                    RunFreeActivity.Companion companion3 = RunFreeActivity.INSTANCE;
                    FragmentActivity requireActivity3 = RunCreditFragment.this.requireActivity();
                    Intrinsics.checkNotNullExpressionValue(requireActivity3, "requireActivity(...)");
                    companion3.start(requireActivity3, startPoint, imageUrl, checkStatus, failureReason, serverCheckStatus, faceVerifyType, alipayUuid);
                    return;
                }
                RunEndActivity.Companion companion4 = RunEndActivity.INSTANCE;
                FragmentActivity requireActivity4 = RunCreditFragment.this.requireActivity();
                Intrinsics.checkNotNullExpressionValue(requireActivity4, "requireActivity(...)");
                sportTypeViewModel4 = RunCreditFragment.this.viewModel;
                companion4.start(requireActivity4, sportTypeViewModel4.getRunes(), startPoint, fivePoints, imageUrl, checkStatus, failureReason, serverCheckStatus, faceVerifyType, alipayUuid);
            }
        });
        this.isClickRunStart = false;
        updateStartButtonState$default(this, RunStartButtonState.NORMAL, 0L, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void refreshMyGoalDisplay() {
        Pair<String, String> lastGoalLabelAndValue = MyRunningGoalStore.INSTANCE.getLastGoalLabelAndValue(MyRunningGoalStore.RunType.CREDIT);
        if (lastGoalLabelAndValue == null) {
            getBinding().layoutGoalNoSet.setVisibility(0);
            getBinding().layoutGoalSet.setVisibility(8);
        } else {
            getBinding().layoutGoalSet.setVisibility(0);
            getBinding().layoutGoalNoSet.setVisibility(8);
            getBinding().tvMyGoalLabel.setText(lastGoalLabelAndValue.getFirst());
            getBinding().tvMyGoalValue.setText(lastGoalLabelAndValue.getSecond());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setFaceTipShownForCredit(boolean shown) {
        String str = "face_tip_shown_credit_" + UserManager.getInstance().getUId();
        if (shown) {
            SPUtils.setParam(str, Boolean.TRUE);
        } else {
            SPUtils.removeParam(str);
        }
    }

    private final void setLastFaceEnableForCredit(boolean enabled) {
        SPUtils.setParam("face_last_enable_credit_" + UserManager.getInstance().getUId(), Boolean.valueOf(enabled));
    }

    private final void setMapPopView(boolean isSequence) {
        this.mapPopView = true;
        IRunStartControl2 iRunStartControl2 = this.mMapControl;
        if (iRunStartControl2 != null) {
            iRunStartControl2.setPopViewCallback(new IPopViewCallback() { // from class: dp0
                @Override // com.zjwh.sw.map.interfaces.listener.IPopViewCallback
                public final View createInfoView(int i, String str) {
                    View mapPopView$lambda$0;
                    mapPopView$lambda$0 = RunCreditFragment.setMapPopView$lambda$0(RunCreditFragment.this, i, str);
                    return mapPopView$lambda$0;
                }
            });
        }
        IRunStartControl2 iRunStartControl22 = this.mMapControl;
        Intrinsics.checkNotNull(iRunStartControl22);
        iRunStartControl22.setMapClickListener(new IMapClickListener() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.run.RunCreditFragment$setMapPopView$2
            @Override // com.zjwh.sw.map.interfaces.listener.IMapClickListener
            public void onMapClick() {
            }

            @Override // com.zjwh.sw.map.interfaces.listener.IMapClickListener
            public void onMarkerClick(@NotNull Object marker) {
                IRunStartControl2 iRunStartControl23;
                Intrinsics.checkNotNullParameter(marker, "marker");
                iRunStartControl23 = RunCreditFragment.this.mMapControl;
                Intrinsics.checkNotNull(iRunStartControl23);
                iRunStartControl23.onMarkerClick(marker);
            }
        });
        IRunStartControl2 iRunStartControl23 = this.mMapControl;
        Intrinsics.checkNotNull(iRunStartControl23);
        iRunStartControl23.setCallback(new IDueCreateCallback() { // from class: ep0
            @Override // com.zjwh.sw.map.interfaces.listener.IDueCreateCallback
            public final void changeDesc(int i, String str) {
                RunCreditFragment.setMapPopView$lambda$1(i, str);
            }
        });
    }

    public static /* synthetic */ void setMapPopView$default(RunCreditFragment runCreditFragment, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        runCreditFragment.setMapPopView(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final View setMapPopView$lambda$0(RunCreditFragment this$0, int i, String str) {
        String string;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        View inflate = LayoutInflater.from(this$0.getContext()).inflate(R.layout.layout_infowindow, (ViewGroup) null);
        View findViewById = inflate.findViewById(R.id.tv_title);
        Intrinsics.checkNotNull(findViewById, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView = (TextView) findViewById;
        View findViewById2 = inflate.findViewById(R.id.tv_address);
        Intrinsics.checkNotNull(findViewById2, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView2 = (TextView) findViewById2;
        if (this$0.viewModel.getPolicy() == 1) {
            string = i + "号点";
        } else {
            string = i != 1 ? i != 2 ? this$0.getString(R.string.txt_normal_point) : this$0.getString(R.string.txt_end_point) : this$0.getString(R.string.txt_assess_point);
            Intrinsics.checkNotNull(string);
        }
        textView.setText(string);
        textView2.setText(str);
        if (i == 99999) {
            return null;
        }
        return inflate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setMapPopView$lambda$1(int i, String str) {
    }

    private final void showAlipayVerifyResultDialog() {
        final String str;
        final RunFaceCheckConfigDTO runFaceCheckConfigDTO = this.pendingRunFaceCheckConfig;
        if (runFaceCheckConfigDTO == null || (str = this.pendingStringBuilder) == null) {
            return;
        }
        final int i = this.pendingPolicy;
        final String str2 = this.pendingMessage;
        Context requireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
        new MessageDialog.Builder(requireContext).setTitle("实名认证").setMessage("是否已完成支付宝实名认证？").setConfirm("完成").setCancel("未完成").setListener(new MessageDialog.OnListener() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.run.RunCreditFragment$showAlipayVerifyResultDialog$1
            @Override // com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog.OnListener
            public void onCancel(@Nullable BaseDialog dialog) {
                RunCreditFragment.this.getAliFaceDialog(runFaceCheckConfigDTO, str, i, str2);
                RunCreditFragment.this.clearPendingAlipayData();
                MessageDialog.OnListener.DefaultImpls.onCancel(this, dialog);
            }

            @Override // com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog.OnListener
            public void onConfirm(@Nullable BaseDialog dialog) {
                CommonApiManager commonApiManager = CommonApiManager.INSTANCE;
                final RunCreditFragment runCreditFragment = RunCreditFragment.this;
                final RunFaceCheckConfigDTO runFaceCheckConfigDTO2 = runFaceCheckConfigDTO;
                final String str3 = str;
                final int i2 = i;
                final String str4 = str2;
                FlowKt.launchIn(commonApiManager.getAlipayGetIdentityInfo(new HttpCallback<AlipayIdentityAuthEntity>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.run.RunCreditFragment$showAlipayVerifyResultDialog$1$onConfirm$1
                    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
                    public void onError(int code, @Nullable String msg, @Nullable String data) {
                        AppExtendKt.toast("查询认证状态失败，请重试");
                        RunCreditFragment.this.getFaceDialog(runFaceCheckConfigDTO2, str3, i2, str4);
                    }

                    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
                    public void onFinished() {
                        HttpCallback.DefaultImpls.onFinished(this);
                    }

                    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
                    public void onSuccess(@Nullable AlipayIdentityAuthEntity result) {
                        if (result != null) {
                            if (result.getIdentityInfo().getCertNo() == null && result.getIdentityInfo().getCertName() == null && result.getIdentityInfo().getCertType() == null) {
                                AppExtendKt.toast("实名认证未完成，请先完成认证");
                            } else {
                                AppExtendKt.toast("实名认证成功");
                            }
                            DataStoreUtils.INSTANCE.putSyncData(SpKey.ALI_PAY_CONFIG, GsonUtil.getInstance().toJson(result));
                        }
                        RunCreditFragment.this.getFaceDialog(runFaceCheckConfigDTO2, str3, i2, str4);
                    }
                }), LifecycleOwnerKt.getLifecycleScope(RunCreditFragment.this));
            }
        }).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showFaceDialogIfNeeded(final RunFaceCheckConfigDTO runFaceCheckConfigDTO, final String stringBuilder, final int policy, final String message) {
        if (!runFaceCheckConfigDTO.getEnable() || !Intrinsics.areEqual(runFaceCheckConfigDTO.getHasFace(), Boolean.TRUE) || !getFaceTipShownForCredit()) {
            getFaceDialog(runFaceCheckConfigDTO, stringBuilder, policy, message);
            return;
        }
        List<Integer> type = runFaceCheckConfigDTO.getType();
        if (type == null || !type.contains(1)) {
            RunStartViewModel runStartViewModel = this.mPresenterMapScoring;
            if (runStartViewModel != null) {
                runStartViewModel.setCheckStatus(true);
            }
            startSport(stringBuilder, policy, message, true, 1, "");
            return;
        }
        this.isStarFace = true;
        FaceContractActivity.Companion companion = FaceContractActivity.INSTANCE;
        FragmentActivity requireActivity = requireActivity();
        Intrinsics.checkNotNull(requireActivity, "null cannot be cast to non-null type com.zjwh.android_wh_physicalfitness.common.BaseActivity<*>");
        companion.start((BaseActivity) requireActivity, 1, runFaceCheckConfigDTO.getCheckValidTime(), true, true, new FaceContractActivity.OnFaceContractListener() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.run.RunCreditFragment$showFaceDialogIfNeeded$1
            @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.FaceContractActivity.OnFaceContractListener
            public void onContinue(@NotNull String str, boolean z, boolean z2, int i, boolean z3, boolean z4, @Nullable String str2) {
                FaceContractActivity.OnFaceContractListener.DefaultImpls.onContinue(this, str, z, z2, i, z3, z4, str2);
            }

            @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.FaceContractActivity.OnFaceContractListener
            public void onError(boolean z, int i, boolean z2, boolean z3, @Nullable String str) {
                FaceContractActivity.OnFaceContractListener.DefaultImpls.onError(this, z, i, z2, z3, str);
            }

            @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.FaceContractActivity.OnFaceContractListener
            public void onNetworkError(int i, boolean z, boolean z2, @Nullable String str) {
                FaceContractActivity.OnFaceContractListener.DefaultImpls.onNetworkError(this, i, z, z2, str);
            }

            @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.FaceContractActivity.OnFaceContractListener
            public void onSuccess(@NotNull String imageUrl, boolean checkStatus, boolean isFinish, int failureReason, boolean serverCheckStatus, boolean isAlipayFaceVerify, @Nullable String alipayUuid) {
                RunStartViewModel runStartViewModel2;
                RunStartViewModel runStartViewModel3;
                RunStartViewModel runStartViewModel4;
                RunStartViewModel runStartViewModel5;
                Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
                RunCreditFragment.this.isClickRunStart = true;
                runStartViewModel2 = RunCreditFragment.this.mPresenterMapScoring;
                if (runStartViewModel2 != null) {
                    runStartViewModel2.setImageUrl(imageUrl);
                }
                runStartViewModel3 = RunCreditFragment.this.mPresenterMapScoring;
                if (runStartViewModel3 != null) {
                    runStartViewModel3.setCheckStatus(checkStatus);
                }
                runStartViewModel4 = RunCreditFragment.this.mPresenterMapScoring;
                if (runStartViewModel4 != null) {
                    runStartViewModel4.setFailureReason(failureReason);
                }
                runStartViewModel5 = RunCreditFragment.this.mPresenterMapScoring;
                if (runStartViewModel5 != null) {
                    runStartViewModel5.setServerCheckStatus(serverCheckStatus);
                }
                RunCreditFragment.this.startSport(stringBuilder, policy, message, runFaceCheckConfigDTO.getEnable(), isAlipayFaceVerify ? 2 : 1, alipayUuid);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showMyRunningGoalDialog() {
        showDialog(getString(R.string.txt_loading));
        FlowKt.launchIn(CommonApiManager.INSTANCE.queryRunGoals(MyRunningGoalStore.RunType.CREDIT, new HttpCallback<RunGoalsQueryResModel>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.run.RunCreditFragment$showMyRunningGoalDialog$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
                RunCreditFragment.this.dismissLoadingDialog();
                RunCreditFragment runCreditFragment = RunCreditFragment.this;
                if (message == null) {
                    message = "加载失败";
                }
                runCreditFragment.showToast(message);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                HttpCallback.DefaultImpls.onFinished(this);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable RunGoalsQueryResModel result) {
                RunCreditFragment.this.dismissLoadingDialog();
                Context requireContext = RunCreditFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                SetMyRunningGoalDialog.Builder runType = new SetMyRunningGoalDialog.Builder(requireContext).setRunType(MyRunningGoalStore.RunType.CREDIT);
                if (result == null) {
                    result = new RunGoalsQueryResModel(null, null, 3, null);
                }
                SetMyRunningGoalDialog.Builder goalsData = runType.setGoalsData(result);
                final RunCreditFragment runCreditFragment = RunCreditFragment.this;
                SetMyRunningGoalDialog.Builder onConfirm = goalsData.setOnConfirm(new Function2<String, String, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.run.RunCreditFragment$showMyRunningGoalDialog$1$onSuccess$1
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(String str, String str2) {
                        invoke2(str, str2);
                        return Unit.INSTANCE;
                    }

                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull String str, @NotNull String str2) {
                        Intrinsics.checkNotNullParameter(str, "<anonymous parameter 0>");
                        Intrinsics.checkNotNullParameter(str2, "<anonymous parameter 1>");
                        RunCreditFragment.this.refreshMyGoalDisplay();
                    }
                });
                final RunCreditFragment runCreditFragment2 = RunCreditFragment.this;
                onConfirm.setOnNoGoal(new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.run.RunCreditFragment$showMyRunningGoalDialog$1$onSuccess$2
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
                        RunCreditFragment.this.refreshMyGoalDisplay();
                    }
                }).show();
            }
        }), LifecycleOwnerKt.getLifecycleScope(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x008f, code lost:
    
        if (r0 == null) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void startSport(java.lang.String r9, int r10, java.lang.String r11, boolean r12, int r13, java.lang.String r14) {
        /*
            Method dump skipped, instructions count: 291
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.mvi.home.run.RunCreditFragment.startSport(java.lang.String, int, java.lang.String, boolean, int, java.lang.String):void");
    }

    private final void updateStartButtonState(RunStartButtonState state, long freezeSeconds) {
        String format;
        if (this.startButtonState != state || state == RunStartButtonState.FROZEN) {
            this.startButtonState = state;
            CountDownTimer countDownTimer = this.startButtonFreezeTimer;
            if (countDownTimer != null) {
                countDownTimer.cancel();
            }
            this.startButtonFreezeTimer = null;
            getBinding().imgStartBtn.setAlpha(1.0f);
            getBinding().imgStartBtn.setEnabled(state == RunStartButtonState.NORMAL);
            switch (WhenMappings.$EnumSwitchMapping$0[state.ordinal()]) {
                case 1:
                    getBinding().layoutStartBtnTip.setVisibility(8);
                    break;
                case 2:
                    getBinding().layoutStartBtnTip.setVisibility(0);
                    getBinding().tvStartBtnState.setText("跑步准备中");
                    getBinding().tvStartBtnFreezeTime.setVisibility(8);
                    break;
                case 3:
                    getBinding().layoutStartBtnTip.setVisibility(8);
                    getBinding().tvStartBtnState.setText("去跑步");
                    getBinding().tvStartBtnFreezeTime.setVisibility(8);
                    break;
                case 4:
                    getBinding().layoutStartBtnTip.setVisibility(0);
                    getBinding().tvStartBtnState.setText("不在有效区域内");
                    getBinding().tvStartBtnFreezeTime.setVisibility(8);
                    break;
                case 5:
                    getBinding().layoutStartBtnTip.setVisibility(0);
                    getBinding().tvStartBtnState.setText("不在有效时间内");
                    getBinding().tvStartBtnFreezeTime.setVisibility(8);
                    break;
                case 6:
                    getBinding().layoutStartBtnTip.setVisibility(0);
                    getBinding().tvStartBtnState.setText("跑步冻结中");
                    getBinding().tvStartBtnFreezeTime.setVisibility(0);
                    final long coerceAtLeast = RangesKt.coerceAtLeast(1000 * freezeSeconds, 0L);
                    this.startButtonFreezeTimer = new CountDownTimer(coerceAtLeast) { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.run.RunCreditFragment$updateStartButtonState$1
                        @Override // android.os.CountDownTimer
                        public void onFinish() {
                            FragmentHomeMapBinding binding;
                            binding = this.getBinding();
                            binding.tvStartBtnFreezeTime.setText("0天00:00:00");
                        }

                        @Override // android.os.CountDownTimer
                        public void onTick(long millisUntilFinished) {
                            FragmentHomeMapBinding binding;
                            String format2;
                            long j = millisUntilFinished / 1000;
                            long j2 = 86400;
                            long j3 = j / j2;
                            long j4 = 3600;
                            long j5 = (j % j2) / j4;
                            long j6 = 60;
                            long j7 = (j % j4) / j6;
                            long j8 = j % j6;
                            binding = this.getBinding();
                            TextView textView = binding.tvStartBtnFreezeTime;
                            if (j3 > 0) {
                                format2 = String.format("%d天%02d:%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j3), Long.valueOf(j5), Long.valueOf(j7), Long.valueOf(j8)}, 4));
                                Intrinsics.checkNotNullExpressionValue(format2, "format(...)");
                            } else {
                                format2 = String.format("%02d:%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j5), Long.valueOf(j7), Long.valueOf(j8)}, 3));
                                Intrinsics.checkNotNullExpressionValue(format2, "format(...)");
                            }
                            textView.setText(format2);
                        }
                    }.start();
                    long j = 86400;
                    long j2 = freezeSeconds / j;
                    long j3 = 3600;
                    long j4 = (freezeSeconds % j) / j3;
                    long j5 = 60;
                    long j6 = (freezeSeconds % j3) / j5;
                    long j7 = freezeSeconds % j5;
                    TextView textView = getBinding().tvStartBtnFreezeTime;
                    if (j2 > 0) {
                        format = String.format("%d天%02d:%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j2), Long.valueOf(j4), Long.valueOf(j6), Long.valueOf(j7)}, 4));
                        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
                    } else {
                        format = String.format("%02d:%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j4), Long.valueOf(j6), Long.valueOf(j7)}, 3));
                        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
                    }
                    textView.setText(format);
                    break;
            }
        }
    }

    public static /* synthetic */ void updateStartButtonState$default(RunCreditFragment runCreditFragment, RunStartButtonState runStartButtonState, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 0;
        }
        runCreditFragment.updateStartButtonState(runStartButtonState, j);
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseFragment
    public void initView(@Nullable Bundle savedInstanceState) {
        super.initView(savedInstanceState);
        GaoDeRunControl gaoDeRunControl = new GaoDeRunControl(getBinding().mapView);
        this.mMapControl = gaoDeRunControl;
        gaoDeRunControl.onCreate(savedInstanceState);
        initMapScoring();
        setMapPopView(false);
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.model.RunStartView
    public void jump2Sport(int policy, @NotNull String runes, @NotNull final String startPoint, @NotNull final String fivePoints, @Nullable final String imageUrl, final boolean checkStatus, final int failureReason, final boolean serverCheckStatus, final boolean faceEnable, final int faceVerifyType, @Nullable final String alipayUuid) {
        String str;
        Intrinsics.checkNotNullParameter(runes, "runes");
        Intrinsics.checkNotNullParameter(startPoint, "startPoint");
        Intrinsics.checkNotNullParameter(fivePoints, "fivePoints");
        AppDiagLogStore appDiagLogStore = AppDiagLogStore.INSTANCE;
        Context requireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
        if (policy == 1) {
            str = "计分跑 " + this.runPolicySuccess + PPSLabelView.Code + this.viewModel.getRunes() + PPSLabelView.Code + this.viewModel.getPolicy() + " 起点" + startPoint + "/n 五个点" + fivePoints;
        } else {
            str = "自由跑 " + this.runPolicySuccess + PPSLabelView.Code + this.viewModel.getRunes() + PPSLabelView.Code + this.viewModel.getPolicy() + " 起点" + startPoint + "/n 五个点" + fivePoints;
        }
        appDiagLogStore.appendTextLine(requireContext, str);
        if (((Boolean) DataStoreUtils.INSTANCE.getSyncData("ACZK_HELP_OPEN", Boolean.FALSE)).booleanValue()) {
            AcseHelpManager.startRunning(requireActivity(), true, false, new AcseHelpManager.OnCurrentStateCallBack() { // from class: fp0
                @Override // com.acse.ottn.activity.AcseHelpManager.OnCurrentStateCallBack
                public final void onState(String str2) {
                    RunCreditFragment.jump2Sport$lambda$4(RunCreditFragment.this, startPoint, fivePoints, imageUrl, checkStatus, failureReason, serverCheckStatus, faceEnable, faceVerifyType, alipayUuid, str2);
                }
            });
        } else {
            prepositionService(startPoint, fivePoints, imageUrl, checkStatus, failureReason, serverCheckStatus, faceEnable, faceVerifyType, alipayUuid);
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseFragment
    public void loadData() {
        getMPolicyModel().setRunPolicyIView(this);
        refreshMyGoalDisplay();
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        CountDownTimer countDownTimer = this.startButtonFreezeTimer;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this.startButtonFreezeTimer = null;
        super.onDestroy();
        getBinding().mapView.onDestroy();
        IRunStartControl2 iRunStartControl2 = this.mMapControl;
        if (iRunStartControl2 != null) {
            iRunStartControl2.onDestroy();
        }
        this.mMapControl = null;
        RunStartViewModel runStartViewModel = this.mPresenterMapScoring;
        if (runStartViewModel != null) {
            runStartViewModel.onDestroy();
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        getBinding().mapView.onPause();
        IRunStartControl2 iRunStartControl2 = this.mMapControl;
        if (iRunStartControl2 != null) {
            iRunStartControl2.onPause();
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.model.RunPolicyIView
    public void onPolicyFailed(@NotNull String message, int operateType) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.runPolicySuccess = false;
        dismissLoadingDialog();
        updateStartButtonState$default(this, RunStartButtonState.DISABLED, 0L, 2, null);
        getBinding().layoutStartBtnTip.setVisibility(0);
        getBinding().tvStartBtnState.setText(message);
        getBinding().tvStartBtnFreezeTime.setVisibility(8);
        getBinding().sportTip.setText(message);
        TextViewDrawable sportTip = getBinding().sportTip;
        Intrinsics.checkNotNullExpressionValue(sportTip, "sportTip");
        sportTip.setVisibility(0);
        AppCompatImageView ivSportTip = getBinding().ivSportTip;
        Intrinsics.checkNotNullExpressionValue(ivSportTip, "ivSportTip");
        ivSportTip.setVisibility(0);
        ButtonClickDialogData buttonClickDialogData = new ButtonClickDialogData(null, null, null, null, null, null, null, 127, null);
        Boolean bool = Boolean.FALSE;
        this.runStateBean = ButtonClickDialogData.copy$default(buttonClickDialogData, bool, bool, "😿", "无法开启计分跑", message, "知道了", null, 64, null);
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.model.RunPolicyIView
    public void onPolicyFinish() {
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x00b7, code lost:
    
        if (r0 != null) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x00a1, code lost:
    
        if (r0 == null) goto L25;
     */
    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.model.RunPolicyIView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onPolicySuccess(long r19, boolean r21, @org.jetbrains.annotations.Nullable com.zjwh.android_wh_physicalfitness.entity.sport.GeoFenceBean r22, @org.jetbrains.annotations.Nullable java.util.List<com.zjwh.android_wh_physicalfitness.entity.RunAreaModels> r23, final int r24, int r25, @org.jetbrains.annotations.Nullable final java.lang.String r26, long r27, @org.jetbrains.annotations.Nullable final com.zjwh.android_wh_physicalfitness.entity.RunFaceCheckConfigDTO r29) {
        /*
            Method dump skipped, instructions count: 592
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.mvi.home.run.RunCreditFragment.onPolicySuccess(long, boolean, com.zjwh.android_wh_physicalfitness.entity.sport.GeoFenceBean, java.util.List, int, int, java.lang.String, long, com.zjwh.android_wh_physicalfitness.entity.RunFaceCheckConfigDTO):void");
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        AppExtendKt.log("RunCreditFragment是否可见" + isHidden());
        super.onResume();
        if (!isHidden()) {
            refreshMyGoalDisplay();
        }
        this.isClickRunStart = false;
        IRunStartControl2 iRunStartControl2 = this.mMapControl;
        if (iRunStartControl2 != null) {
            iRunStartControl2.onResume();
        }
        getBinding().mapView.onResume();
        if (!isHidden()) {
            checkPermission();
        }
        if (this.waitingForAlipayResult && SWActivityLifecycleCallbacks.INSTANCE.isAppForeground()) {
            this.waitingForAlipayResult = false;
            showAlipayVerifyResultDialog();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(@NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        IRunStartControl2 iRunStartControl2 = this.mMapControl;
        if (iRunStartControl2 != null) {
            iRunStartControl2.onSaveInstanceState(outState);
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.model.RunStartView
    public void setMyLocation(double lat, double lng, float direction) {
        IRunStartControl2 iRunStartControl2 = this.mMapControl;
        if (iRunStartControl2 != null) {
            iRunStartControl2.setMyLocation(lat, lng, direction);
        }
        this.viewModel.setMCurLocLl(new SWLatLng(lat, lng, -1.0d, -1.0d));
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.model.RunStartView
    public void showExtraError() {
        ToastUtil.show(R.string.get_extra_fail);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.model.RunStartView
    public void showFivePoint(@NotNull List<? extends SWFixedPoint> points, @NotNull SWLatLng curLocation, int type) {
        Intrinsics.checkNotNullParameter(points, "points");
        Intrinsics.checkNotNullParameter(curLocation, "curLocation");
        this.mRunPolicyList.clear();
        this.mRunPolicyList.addAll(points);
        this.viewModel.setMCurLocation(curLocation);
        this.viewModel.setFiveType(type);
        IRunStartControl2 iRunStartControl2 = this.mMapControl;
        if (iRunStartControl2 != null) {
            iRunStartControl2.clearFilePoint();
        }
        this.fivePointsSuccess = true;
        ImageView btnRefresh = getBinding().btnRefresh;
        Intrinsics.checkNotNullExpressionValue(btnRefresh, "btnRefresh");
        ViewExtKt.visible(btnRefresh);
        if (this.runPolicySuccess) {
            TextViewDrawable sportTip = getBinding().sportTip;
            Intrinsics.checkNotNullExpressionValue(sportTip, "sportTip");
            sportTip.setVisibility(8);
            AppCompatImageView ivSportTip = getBinding().ivSportTip;
            Intrinsics.checkNotNullExpressionValue(ivSportTip, "ivSportTip");
            ivSportTip.setVisibility(8);
        } else {
            TextViewDrawable sportTip2 = getBinding().sportTip;
            Intrinsics.checkNotNullExpressionValue(sportTip2, "sportTip");
            sportTip2.setVisibility(0);
            AppCompatImageView ivSportTip2 = getBinding().ivSportTip;
            Intrinsics.checkNotNullExpressionValue(ivSportTip2, "ivSportTip");
            ivSportTip2.setVisibility(0);
        }
        RunRuleModel runRuleModel = CacheDataUtils.getRunRuleModel();
        if (type == 3 && runRuleModel.getSequenceRule() == 1) {
            IRunStartControl2 iRunStartControl22 = this.mMapControl;
            if (iRunStartControl22 != 0) {
                iRunStartControl22.setFivePoint(points.subList(0, 1), curLocation, type);
            }
        } else {
            IRunStartControl2 iRunStartControl23 = this.mMapControl;
            if (iRunStartControl23 != null) {
                iRunStartControl23.setFivePoint(points, curLocation, type);
            }
        }
        if (this.startButtonState != RunStartButtonState.OUT_OF_AREA) {
            RunStartViewModel runStartViewModel = this.mPresenterMapScoring;
            if ((runStartViewModel != null ? runStartViewModel.getMValidLatLng() : null) != null) {
                this.runStateBean = null;
                updateStartButtonState$default(this, RunStartButtonState.NORMAL, 0L, 2, null);
            }
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.model.RunStartView
    public void showFivePointError(@NotNull String message, boolean needFinish) {
        Intrinsics.checkNotNullParameter(message, "message");
        AppExtendKt.log("五个点错误" + message);
        ButtonClickDialogData buttonClickDialogData = new ButtonClickDialogData(null, null, null, null, null, null, null, 127, null);
        Boolean bool = Boolean.FALSE;
        this.runStateBean = ButtonClickDialogData.copy$default(buttonClickDialogData, bool, bool, "😿", getString(R.string.tip), message, "知道了", null, 64, null);
        this.viewModel.setFiveType(-1);
        this.fivePointsSuccess = false;
        ImageView btnRefresh = getBinding().btnRefresh;
        Intrinsics.checkNotNullExpressionValue(btnRefresh, "btnRefresh");
        ViewExtKt.gone(btnRefresh);
        getBinding().sportTip.setText(message);
        TextViewDrawable sportTip = getBinding().sportTip;
        Intrinsics.checkNotNullExpressionValue(sportTip, "sportTip");
        sportTip.setVisibility(0);
        AppCompatImageView ivSportTip = getBinding().ivSportTip;
        Intrinsics.checkNotNullExpressionValue(ivSportTip, "ivSportTip");
        ivSportTip.setVisibility(0);
        updateStartButtonState$default(this, RunStartButtonState.DISABLED, 0L, 2, null);
        this.mGeoFences = false;
        IRunStartControl2 iRunStartControl2 = this.mMapControl;
        if (iRunStartControl2 != null) {
            iRunStartControl2.clearFilePoint();
        }
        this.mRunPolicyList.clear();
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.model.RunStartView
    public void showGeoFence(@NotNull List<? extends List<? extends SWLatLng>> fences) {
        Intrinsics.checkNotNullParameter(fences, "fences");
        if (this.mGeoFences) {
            return;
        }
        this.mGeoFences = true;
        this.mGeoFencesList = fences;
        AppExtendKt.log("地理围栏 " + fences);
        IRunStartControl2 iRunStartControl2 = this.mMapControl;
        if (iRunStartControl2 != null) {
            iRunStartControl2.addGeoFences(fences);
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.model.RunStartView
    public void showGpsState(int state) {
        getBinding().ivGpsStrength.setImageResource(state == 1 ? R.drawable.run_gps_high : R.drawable.run_gps_low);
    }

    @NotNull
    public final MyConfirmDialog showSubmitDialog(@Nullable String title, @Nullable String msg, @Nullable View.OnClickListener onClickListener) {
        Context requireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
        MyConfirmDialog builder = new MyConfirmDialog(requireContext).builder();
        builder.setCancelable(false);
        builder.setCanceledOnTouchOutside(false);
        if (!TextUtils.isEmpty(title)) {
            builder.setTitle(title);
        }
        if (!TextUtils.isEmpty(msg)) {
            builder.setMsg(msg);
        }
        builder.setNegative(R.string.sure, R.color.color_primary, onClickListener);
        builder.show();
        return builder;
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.model.RunStartView
    public void showTopState(int state) {
        if (state != 1) {
            if (state == 2) {
                updateStartButtonState$default(this, RunStartButtonState.LOADING, 0L, 2, null);
                return;
            }
            if (state != 3) {
                updateStartButtonState$default(this, RunStartButtonState.DISABLED, 0L, 2, null);
                return;
            }
            updateStartButtonState$default(this, RunStartButtonState.OUT_OF_AREA, 0L, 2, null);
            ButtonClickDialogData buttonClickDialogData = new ButtonClickDialogData(null, null, null, null, null, null, null, 127, null);
            Boolean bool = Boolean.FALSE;
            this.runStateBean = ButtonClickDialogData.copy$default(buttonClickDialogData, bool, bool, "😿", "无法开启计分跑", "不在有效区域内", "知道了", null, 64, null);
            return;
        }
        if (!this.runPolicySuccess && !this.fivePointsSuccess) {
            TextViewDrawable sportTip = getBinding().sportTip;
            Intrinsics.checkNotNullExpressionValue(sportTip, "sportTip");
            sportTip.setVisibility(8);
            AppCompatImageView ivSportTip = getBinding().ivSportTip;
            Intrinsics.checkNotNullExpressionValue(ivSportTip, "ivSportTip");
            ivSportTip.setVisibility(8);
            updateStartButtonState$default(this, RunStartButtonState.NORMAL, 0L, 2, null);
        }
        if (this.startButtonState == RunStartButtonState.OUT_OF_AREA) {
            TextViewDrawable sportTip2 = getBinding().sportTip;
            Intrinsics.checkNotNullExpressionValue(sportTip2, "sportTip");
            sportTip2.setVisibility(8);
            AppCompatImageView ivSportTip2 = getBinding().ivSportTip;
            Intrinsics.checkNotNullExpressionValue(ivSportTip2, "ivSportTip");
            ivSportTip2.setVisibility(8);
            this.runStateBean = null;
            updateStartButtonState$default(this, RunStartButtonState.NORMAL, 0L, 2, null);
            return;
        }
        if (this.runStateBean == null) {
            updateStartButtonState$default(this, RunStartButtonState.NORMAL, 0L, 2, null);
            return;
        }
        TextViewDrawable sportTip3 = getBinding().sportTip;
        Intrinsics.checkNotNullExpressionValue(sportTip3, "sportTip");
        sportTip3.setVisibility(0);
        AppCompatImageView ivSportTip3 = getBinding().ivSportTip;
        Intrinsics.checkNotNullExpressionValue(ivSportTip3, "ivSportTip");
        ivSportTip3.setVisibility(0);
        updateStartButtonState$default(this, RunStartButtonState.DISABLED, 0L, 2, null);
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseFragment
    public void initView() {
        getBinding().tvMapUserId.setText("ID " + UserManager.getInstance().getUId());
        ImageView btnRefresh = getBinding().btnRefresh;
        Intrinsics.checkNotNullExpressionValue(btnRefresh, "btnRefresh");
        ViewExtKt.gone(btnRefresh);
        initListener();
    }

    private final void startSport(final boolean faceEnable, final int faceVerifyType, final String alipayUuid) {
        RunAreaModels runAreaModels;
        List<RunAreaModels> runAreaModels2 = this.viewModel.getRunAreaModels();
        if (runAreaModels2 != null && (runAreaModels = runAreaModels2.get(SportTypeViewModel.INSTANCE.getSelectedPosition())) != null && !runAreaModels.getValid()) {
            AppExtendKt.toast("跑区有效时间已更新，请重新选择");
            return;
        }
        SportTypeViewModel sportTypeViewModel = this.viewModel;
        Context requireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
        sportTypeViewModel.getPermissionsType(requireContext, "按学校要求计分跑会计算跑步成绩，故需开启以下权限才可进行。如不开启以下权限，您可以使用自由跑", "暂不设置进行自由跑", "去设置", faceEnable, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.run.RunCreditFragment$startSport$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                CommonLiveBus.INSTANCE.getSelectRunType().postValue(1);
            }
        }, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.run.RunCreditFragment$startSport$3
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
                RunStartViewModel runStartViewModel;
                runStartViewModel = RunCreditFragment.this.mPresenterMapScoring;
                if (runStartViewModel != null) {
                    RunStartViewModel.jump2Sport$default(runStartViewModel, -1, faceEnable, faceVerifyType, alipayUuid, null, 16, null);
                }
            }
        });
    }
}
