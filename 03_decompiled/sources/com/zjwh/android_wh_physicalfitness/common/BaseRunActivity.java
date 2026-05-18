package com.zjwh.android_wh_physicalfitness.common;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.ServiceConnection;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.PowerManager;
import android.view.KeyEvent;
import android.view.View;
import androidx.activity.ComponentActivity;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.gtups.sdk.core.ErrorCode;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.umeng.analytics.pro.f;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.common.BaseRunActivity;
import com.zjwh.android_wh_physicalfitness.config.MyKey;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityBaseRunBinding;
import com.zjwh.android_wh_physicalfitness.entity.RunFaceCheckConfigDTO;
import com.zjwh.android_wh_physicalfitness.entity.database.FivePoint;
import com.zjwh.android_wh_physicalfitness.entity.rundata.RunFaceCheckEntity;
import com.zjwh.android_wh_physicalfitness.mvi.run.RunHistoryActivity;
import com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract;
import com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IPresenter;
import com.zjwh.android_wh_physicalfitness.mvi.sport.FaceContractActivity;
import com.zjwh.android_wh_physicalfitness.othe.VibratorManage;
import com.zjwh.android_wh_physicalfitness.service.RunLocationService;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.utils.MyRunningGoalStore;
import com.zjwh.android_wh_physicalfitness.utils.SPUtils;
import com.zjwh.android_wh_physicalfitness.utils.SportLogUtils;
import com.zjwh.android_wh_physicalfitness.utils.ToastUtil;
import com.zjwh.android_wh_physicalfitness.utils.UserManager;
import com.zjwh.android_wh_physicalfitness.utils.Utils;
import com.zjwh.android_wh_physicalfitness.utils.music.VoiceManager;
import com.zjwh.android_wh_physicalfitness.utils.rundata.RunFaceCheckDatabase;
import com.zjwh.android_wh_physicalfitness.utils.sport.SportRecordManager;
import com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog;
import com.zjwh.android_wh_physicalfitness.view.dialog.SportUploadDialog;
import com.zjwh.sw.map.entity.LineBean;
import com.zjwh.sw.map.entity.SWLatLng;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000ì\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b%\b&\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u00020\u00040\u00032\u00020\u0005B\u0005¢\u0006\u0002\u0010\u0006J\u001c\u0010]\u001a\u00020^2\b\u0010_\u001a\u0004\u0018\u00010`2\b\u0010a\u001a\u0004\u0018\u00010bH\u0016J\u0010\u0010c\u001a\u00020^2\u0006\u0010d\u001a\u00020eH\u0002J\u0018\u0010f\u001a\u00020^2\u0006\u0010g\u001a\u00020\f2\u0006\u0010h\u001a\u00020\fH\u0016J\b\u0010i\u001a\u00020^H\u0016J\u001a\u0010j\u001a\u00020^2\u0006\u0010k\u001a\u00020\u000b2\b\u0010l\u001a\u0004\u0018\u00010eH\u0002J\b\u0010m\u001a\u00020^H\u0016J\b\u0010n\u001a\u00020^H\u0016J\u001c\u0010o\u001a\u00020^2\b\u0010p\u001a\u0004\u0018\u00010q2\b\u0010r\u001a\u0004\u0018\u00010qH\u0016J\b\u0010s\u001a\u00020^H\u0016J\b\u0010t\u001a\u00020^H\u0016J\b\u0010u\u001a\u00020^H&J\b\u0010v\u001a\u00020wH$J\r\u0010x\u001a\u00028\u0000H&¢\u0006\u0002\u0010\"J(\u0010y\u001a\u00020\f2\u0006\u0010z\u001a\u00020\u000b2\u0006\u0010{\u001a\u00020\u000b2\u0006\u0010|\u001a\u00020\u000b2\u0006\u0010}\u001a\u00020\u000bH\u0002J\b\u0010~\u001a\u00020^H\u0016J\b\u0010\u007f\u001a\u00020^H\u0002J\t\u0010\u0080\u0001\u001a\u00020^H\u0002J\t\u0010\u0081\u0001\u001a\u00020^H\u0014J\t\u0010\u0082\u0001\u001a\u00020\fH\u0004J&\u0010\u0083\u0001\u001a\u00020^2\u0007\u0010\u0084\u0001\u001a\u00020\u000b2\u0007\u0010\u0085\u0001\u001a\u00020\u000b2\t\u0010\u0086\u0001\u001a\u0004\u0018\u00010`H\u0014J\u0013\u0010\u0087\u0001\u001a\u00020^2\b\u0010\u0088\u0001\u001a\u00030\u0089\u0001H\u0016J\t\u0010\u008a\u0001\u001a\u00020^H\u0014J\u001e\u0010\u008b\u0001\u001a\u00020\f2\u0007\u0010\u008c\u0001\u001a\u00020\u000b2\n\u0010\u008d\u0001\u001a\u0005\u0018\u00010\u008e\u0001H\u0016J\u0011\u0010\u008f\u0001\u001a\u00020^2\u0006\u0010_\u001a\u00020`H\u0014J\t\u0010\u0090\u0001\u001a\u00020^H\u0014J\t\u0010\u0091\u0001\u001a\u00020^H\u0014J\u0013\u0010\u0092\u0001\u001a\u00020^2\b\u0010\u0093\u0001\u001a\u00030\u0094\u0001H\u0014J\t\u0010\u0095\u0001\u001a\u00020^H\u0014JR\u0010\u0096\u0001\u001a\u00020^2\u0007\u0010\u0097\u0001\u001a\u00020\u000b2\u0007\u0010\u0098\u0001\u001a\u00020\u000b2\u0006\u0010z\u001a\u00020\f2\u0007\u0010\u0099\u0001\u001a\u00020e2\u0007\u0010\u009a\u0001\u001a\u00020\u000b2\u0007\u0010\u009b\u0001\u001a\u00020\f2\u0007\u0010\u009c\u0001\u001a\u00020\f2\t\u0010\u009d\u0001\u001a\u0004\u0018\u00010eH\u0002J\t\u0010\u009e\u0001\u001a\u00020^H\u0004J\t\u0010\u009f\u0001\u001a\u00020^H\u0016J\u001b\u0010 \u0001\u001a\u00020^2\u0007\u0010¡\u0001\u001a\u00020\b2\u0007\u0010¢\u0001\u001a\u00020\u000bH\u0016J\u0012\u0010£\u0001\u001a\u00020^2\u0007\u0010¤\u0001\u001a\u00020\fH\u0016J\u0012\u0010¥\u0001\u001a\u00020^2\u0007\u0010¦\u0001\u001a\u00020\u000bH\u0016J\u0014\u0010§\u0001\u001a\u00020^2\t\u0010¨\u0001\u001a\u0004\u0018\u00010eH\u0016J\u0012\u0010©\u0001\u001a\u00020^2\u0007\u0010ª\u0001\u001a\u00020\fH\u0016J(\u0010«\u0001\u001a\u00020^2\u0011\u0010¬\u0001\u001a\f\u0012\u0005\u0012\u00030®\u0001\u0018\u00010\u00ad\u00012\n\u0010¯\u0001\u001a\u0005\u0018\u00010°\u0001H\u0016J\u001b\u0010±\u0001\u001a\u00020^2\u0007\u0010²\u0001\u001a\u00020\u000b2\u0007\u0010³\u0001\u001a\u00020\u000bH\u0016J\u0012\u0010´\u0001\u001a\u00020^2\u0007\u0010µ\u0001\u001a\u00020\fH\u0016J%\u0010¶\u0001\u001a\u00020^2\u0007\u0010·\u0001\u001a\u00020w2\u0007\u0010¸\u0001\u001a\u00020w2\b\u0010¹\u0001\u001a\u00030º\u0001H\u0016J=\u0010»\u0001\u001a\u00020^2\t\u0010¼\u0001\u001a\u0004\u0018\u00010e2\u0007\u0010½\u0001\u001a\u00020\u000b2\t\u0010¾\u0001\u001a\u0004\u0018\u00010e2\t\u0010¿\u0001\u001a\u0004\u0018\u00010e2\b\u0010l\u001a\u0004\u0018\u00010eH\u0016J\u0014\u0010À\u0001\u001a\u00020^2\t\u0010Á\u0001\u001a\u0004\u0018\u00010eH\u0016J\u001d\u0010À\u0001\u001a\u00020^2\t\u0010Á\u0001\u001a\u0004\u0018\u00010e2\u0007\u0010Â\u0001\u001a\u00020\u000bH\u0016J\u0012\u0010Ã\u0001\u001a\u00020^2\u0007\u0010Ä\u0001\u001a\u00020eH\u0016J\u0015\u0010Å\u0001\u001a\u00020^2\n\u0010Æ\u0001\u001a\u0005\u0018\u00010°\u0001H\u0016J\u0014\u0010Ç\u0001\u001a\u00020^2\t\u0010È\u0001\u001a\u0004\u0018\u00010eH\u0016J\t\u0010É\u0001\u001a\u00020^H\u0016J\u001d\u0010Ê\u0001\u001a\u00020^2\t\u0010Ë\u0001\u001a\u0004\u0018\u00010e2\u0007\u0010Ì\u0001\u001a\u00020\fH\u0016J\u001b\u0010Í\u0001\u001a\u00020^2\u0007\u0010Î\u0001\u001a\u00020\f2\u0007\u0010Ï\u0001\u001a\u00020\fH\u0016J\t\u0010Ð\u0001\u001a\u00020^H&J\t\u0010Ñ\u0001\u001a\u00020^H\u0016J\u001f\u0010Ò\u0001\u001a\u00020^2\t\u0010Ó\u0001\u001a\u0004\u0018\u00010e2\t\u0010Ë\u0001\u001a\u0004\u0018\u00010eH\u0016J\u0012\u0010Ô\u0001\u001a\u00020^2\u0007\u0010Õ\u0001\u001a\u00020\u000bH\u0016J\t\u0010Ö\u0001\u001a\u00020^H\u0016J\t\u0010×\u0001\u001a\u00020^H\u0016J$\u0010Ø\u0001\u001a\u00020^2\u0007\u0010\u0097\u0001\u001a\u00020\u000b2\u0007\u0010\u0098\u0001\u001a\u00020\u000b2\u0007\u0010Ù\u0001\u001a\u00020\u000bH\u0002J\u0013\u0010Ú\u0001\u001a\u00020^2\b\u0010a\u001a\u0004\u0018\u00010bH\u0016J\u0012\u0010Û\u0001\u001a\u00020^2\u0007\u0010Ü\u0001\u001a\u00020\u000bH\u0016J\u0013\u0010Ý\u0001\u001a\u00020^2\b\u0010Þ\u0001\u001a\u00030º\u0001H\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u0082D¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010 \u001a\u0004\u0018\u00018\u0000X\u0084\u000e¢\u0006\u0010\n\u0002\u0010%\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u0010\u0010&\u001a\u0004\u0018\u00010'X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010(\u001a\u0004\u0018\u00010)X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u001c\u0010.\u001a\u0004\u0018\u00010\u000fX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u001c\u00103\u001a\u0004\u0018\u000104X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\u001c\u00109\u001a\u0004\u0018\u00010:X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\u0010\u0010?\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010@\u001a\u0004\u0018\u00010AX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010B\u001a\u0004\u0018\u00010\u001aX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u0010\u001c\"\u0004\bD\u0010\u001eR\u0010\u0010E\u001a\u0004\u0018\u00010FX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010G\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010H\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010I\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010J\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010K\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010L\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010M\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010N\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010O\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010P\u001a\u00020Q8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\bT\u0010U\u001a\u0004\bR\u0010SR \u0010V\u001a\b\u0018\u00010WR\u00020XX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\\¨\u0006ß\u0001"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/common/BaseRunActivity;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/zjwh/android_wh_physicalfitness/mvi/sport/BaseRunContract$IPresenter;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseActivity;", "Lcom/zjwh/android_wh_physicalfitness/databinding/ActivityBaseRunBinding;", "Lcom/zjwh/android_wh_physicalfitness/mvi/sport/BaseRunContract$IView;", "()V", "VOICE_PACE_INTERVAL_MS", "", "faceCheckTriggerStatusCache", "", "", "", "isFaceCheckInProgress", "mBadRunEnvironmentDialog", "Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog;", "mFragmentManager", "Landroidx/fragment/app/FragmentManager;", "getMFragmentManager", "()Landroidx/fragment/app/FragmentManager;", "setMFragmentManager", "(Landroidx/fragment/app/FragmentManager;)V", "mGPSDialog", "mLocalBroadcastManager", "Landroidx/localbroadcastmanager/content/LocalBroadcastManager;", "mNetworkTimeDialog", "Lcom/zjwh/android_wh_physicalfitness/view/dialog/MessageDialog$Builder;", "getMNetworkTimeDialog", "()Lcom/zjwh/android_wh_physicalfitness/view/dialog/MessageDialog$Builder;", "setMNetworkTimeDialog", "(Lcom/zjwh/android_wh_physicalfitness/view/dialog/MessageDialog$Builder;)V", "mPauseTimeTipDialog", "mPresenter", "getMPresenter", "()Lcom/zjwh/android_wh_physicalfitness/mvi/sport/BaseRunContract$IPresenter;", "setMPresenter", "(Lcom/zjwh/android_wh_physicalfitness/mvi/sport/BaseRunContract$IPresenter;)V", "Lcom/zjwh/android_wh_physicalfitness/mvi/sport/BaseRunContract$IPresenter;", "mReceiver", "Landroid/content/BroadcastReceiver;", "mRunFragment", "Lcom/zjwh/android_wh_physicalfitness/common/RunMapFragment;", "getMRunFragment", "()Lcom/zjwh/android_wh_physicalfitness/common/RunMapFragment;", "setMRunFragment", "(Lcom/zjwh/android_wh_physicalfitness/common/RunMapFragment;)V", "mTimeDownDialog", "getMTimeDownDialog", "()Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog;", "setMTimeDownDialog", "(Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog;)V", "mTimeDownHandler", "Landroid/os/Handler;", "getMTimeDownHandler", "()Landroid/os/Handler;", "setMTimeDownHandler", "(Landroid/os/Handler;)V", "mTimeDownRunnable", "Ljava/lang/Runnable;", "getMTimeDownRunnable", "()Ljava/lang/Runnable;", "setMTimeDownRunnable", "(Ljava/lang/Runnable;)V", "mTipDialog", "mUploadDialog", "Lcom/zjwh/android_wh_physicalfitness/view/dialog/SportUploadDialog;", "mUploadFailedDialog", "getMUploadFailedDialog", "setMUploadFailedDialog", "mVibratorManage", "Lcom/zjwh/android_wh_physicalfitness/othe/VibratorManage;", "voiceCalories300Played", "voiceCalories600Played", "voiceGoalAchievedPlayed", "voiceGoalLast1KmPlayed", "voiceGoalLast500mPlayed", "voiceGoalOneThirdPlayed", "voiceGoalTwoThirdsPlayed", "voiceLastKm", "voiceLastPaceTime", "voiceManager", "Lcom/zjwh/android_wh_physicalfitness/utils/music/VoiceManager;", "getVoiceManager", "()Lcom/zjwh/android_wh_physicalfitness/utils/music/VoiceManager;", "voiceManager$delegate", "Lkotlin/Lazy;", "wakeLock", "Landroid/os/PowerManager$WakeLock;", "Landroid/os/PowerManager;", "getWakeLock", "()Landroid/os/PowerManager$WakeLock;", "setWakeLock", "(Landroid/os/PowerManager$WakeLock;)V", "bindLocService", "", CommonCode.Resolution.HAS_RESOLUTION_FROM_APK, "Landroid/content/Intent;", "locationConn", "Landroid/content/ServiceConnection;", "calculateRunningFaceCheck", "distanceStr", "", "changeInArea", "inArea", "isManualPause", "checkGPS", "checkGoalVoice", "percent", "remainingStr", "dismissTipDialog", "dismissUploadDialog", "drawLocus", "lastLine", "Lcom/zjwh/sw/map/entity/LineBean;", "curLine", "finish", "finishRun", "finishSport", "getDistance", "", "getPresenter", "hasTriggeredFaceCheckAtDistance", "baseDistance", "checkLength", "checkPointMin", "checkPointMax", "hideKeepOnBtn", "initBroadcast", "initDevice", "initView", "isPause", "onActivityResult", "requestCode", ErrorCode.RESULT_CODE, "data", "onConfigurationChanged", "newConfig", "Landroid/content/res/Configuration;", "onDestroy", "onKeyDown", "keyCode", "event", "Landroid/view/KeyEvent;", "onNewIntent", "onPause", "onResume", "onSaveInstanceState", "outState", "Landroid/os/Bundle;", "onStop", "recordFaceCheckTrigger", "currentDistance", "nextBaseDistance", "imageUrl", "failureReason", "serverCheckStatus", "isAlipayFaceVerify", "alipayUuid", "resetVoiceState", "runPause", "setAvgStep", "avgStep", "stepState", "setCardLayoutVisibility", "isVisible", "setConsumption", "kcal", "setDistance", "distance", "setFaceVisible", "isGone", "setFivePoint", "fivePoint", "", "Lcom/zjwh/android_wh_physicalfitness/entity/database/FivePoint;", "startLocation", "Lcom/zjwh/sw/map/entity/SWLatLng;", "setGps", "textRes", "imgRes", "setMapPopView", "isSequence", "setMyLocation", f.C, "lon", HiAnalyticsConstant.HaKey.BI_KEY_DIRECTION, "", "setRunningGoalDisplay", "titleLine", "progressPercent", "avgPaceStr", "fastestPaceStr", "setSpeed", "speed", "speedState", "setSportName", "sportName", "setStartPoint", "latLng", "setTime", CrashHianalyticsData.TIME, "showExtraError", "showPauseTimeTip", "message", "showDialog", "showSpaceTip", "isOpenSpace", "showRebootTip", "showTarget", "showTimeDown", "showTipDialog", "title", "showUploadDialog", "style", "showWarning", "startFaceContract", "triggerRunningFaceCheck", "checkValidTime", "unbindLocService", "vibratorPhone", "repeat", "zoomTo", "zoom", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBaseRunActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseRunActivity.kt\ncom/zjwh/android_wh_physicalfitness/common/BaseRunActivity\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1133:1\n1747#2,3:1134\n*S KotlinDebug\n*F\n+ 1 BaseRunActivity.kt\ncom/zjwh/android_wh_physicalfitness/common/BaseRunActivity\n*L\n869#1:1134,3\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public abstract class BaseRunActivity<T extends BaseRunContract.IPresenter> extends BaseActivity<ActivityBaseRunBinding> implements BaseRunContract.IView {
    private boolean isFaceCheckInProgress;

    @Nullable
    private BaseDialog mBadRunEnvironmentDialog;

    @Nullable
    private FragmentManager mFragmentManager;

    @Nullable
    private BaseDialog mGPSDialog;

    @Nullable
    private LocalBroadcastManager mLocalBroadcastManager;

    @Nullable
    private MessageDialog.Builder mNetworkTimeDialog;

    @Nullable
    private BaseDialog mPauseTimeTipDialog;

    @Nullable
    private T mPresenter;

    @Nullable
    private BroadcastReceiver mReceiver;

    @Nullable
    private RunMapFragment mRunFragment;

    @Nullable
    private BaseDialog mTimeDownDialog;

    @Nullable
    private Handler mTimeDownHandler;

    @Nullable
    private Runnable mTimeDownRunnable;

    @Nullable
    private BaseDialog mTipDialog;

    @Nullable
    private SportUploadDialog mUploadDialog;

    @Nullable
    private MessageDialog.Builder mUploadFailedDialog;

    @Nullable
    private VibratorManage mVibratorManage;
    private boolean voiceCalories300Played;
    private boolean voiceCalories600Played;
    private boolean voiceGoalAchievedPlayed;
    private boolean voiceGoalLast1KmPlayed;
    private boolean voiceGoalLast500mPlayed;
    private boolean voiceGoalOneThirdPlayed;
    private boolean voiceGoalTwoThirdsPlayed;
    private int voiceLastKm;
    private long voiceLastPaceTime;

    @Nullable
    private PowerManager.WakeLock wakeLock;

    @NotNull
    private final Map<Integer, Boolean> faceCheckTriggerStatusCache = new LinkedHashMap();

    /* renamed from: voiceManager$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy voiceManager = LazyKt.lazy(new Function0<VoiceManager>(this) { // from class: com.zjwh.android_wh_physicalfitness.common.BaseRunActivity$voiceManager$2
        final /* synthetic */ BaseRunActivity<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
            this.this$0 = this;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final VoiceManager invoke() {
            return VoiceManager.INSTANCE.getInstance(this.this$0);
        }
    });
    private final long VOICE_PACE_INTERVAL_MS = 60000;

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bindLocService$lambda$22() {
        ToastUtil.INSTANCE.show("服务启动失败，请检查权限设置");
    }

    private final void calculateRunningFaceCheck(String distanceStr) {
        List<Integer> type;
        try {
            Double doubleOrNull = StringsKt.toDoubleOrNull(distanceStr);
            if (doubleOrNull != null) {
                int doubleValue = (int) (doubleOrNull.doubleValue() * 1000);
                RunFaceCheckConfigDTO runFaceCheckConfigDTO = getPresenter().getRunFaceCheckConfigDTO();
                if (runFaceCheckConfigDTO != null && runFaceCheckConfigDTO.getEnable() && (type = runFaceCheckConfigDTO.getType()) != null && type.contains(2)) {
                    Integer checkLength = runFaceCheckConfigDTO.getCheckLength();
                    int intValue = checkLength != null ? checkLength.intValue() : 1000;
                    BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), Dispatchers.getIO(), null, new BaseRunActivity$calculateRunningFaceCheck$1(this, ((doubleValue / intValue) + 1) * intValue, intValue, runFaceCheckConfigDTO.getCheckPointMin(), runFaceCheckConfigDTO.getCheckPointMax(), doubleValue, runFaceCheckConfigDTO, null), 2, null);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private final void checkGoalVoice(int percent, String remainingStr) {
        Pair<Integer, Integer> load;
        if (percent <= 0) {
            return;
        }
        if (!this.voiceGoalAchievedPlayed && percent >= 100) {
            this.voiceGoalAchievedPlayed = true;
            getVoiceManager().onGoalAchieved();
            return;
        }
        MyRunningGoalStore myRunningGoalStore = MyRunningGoalStore.INSTANCE;
        MyRunningGoalStore.RunType runTypeFromSportType = myRunningGoalStore.runTypeFromSportType(getPresenter().getSportType());
        if (runTypeFromSportType == null || (load = myRunningGoalStore.load(runTypeFromSportType)) == null || load.getFirst().intValue() != 1) {
            return;
        }
        if (!this.voiceGoalLast500mPlayed && remainingStr != null && (StringsKt.contains$default((CharSequence) remainingStr, (CharSequence) "500米", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) remainingStr, (CharSequence) "0.50", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) remainingStr, (CharSequence) "0.5公里", false, 2, (Object) null))) {
            this.voiceGoalLast500mPlayed = true;
            getVoiceManager().onGoalLast500m();
            return;
        }
        if (!this.voiceGoalLast1KmPlayed && remainingStr != null && (StringsKt.contains$default((CharSequence) remainingStr, (CharSequence) "剩余1.0", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) remainingStr, (CharSequence) "剩余1公里", false, 2, (Object) null))) {
            this.voiceGoalLast1KmPlayed = true;
            getVoiceManager().onGoalLast1Km();
        } else if (!this.voiceGoalTwoThirdsPlayed && percent >= 67) {
            this.voiceGoalTwoThirdsPlayed = true;
            getVoiceManager().onGoalTwoThirds();
        } else {
            if (this.voiceGoalOneThirdPlayed || percent < 33) {
                return;
            }
            this.voiceGoalOneThirdPlayed = true;
            getVoiceManager().onGoalOneThird();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void drawLocus$lambda$17(BaseRunActivity this$0, LineBean lineBean, LineBean lineBean2) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        RunMapFragment runMapFragment = this$0.mRunFragment;
        if (runMapFragment != null) {
            runMapFragment.drawLocus(lineBean, lineBean2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void finishRun$lambda$21(BaseRunActivity this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.getPresenter().saveSportRecord();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean hasTriggeredFaceCheckAtDistance(int baseDistance, int checkLength, int checkPointMin, int checkPointMax) {
        Boolean bool = this.faceCheckTriggerStatusCache.get(Integer.valueOf(baseDistance));
        if (bool != null) {
            boolean booleanValue = bool.booleanValue();
            AppExtendKt.log("从缓存获取基准距离" + baseDistance + "m的触发状态: " + booleanValue);
            return booleanValue;
        }
        int rint = (int) Math.rint((checkPointMin * checkLength) / 100.0d);
        int rint2 = (int) Math.rint((checkPointMax * checkLength) / 100.0d);
        int i = baseDistance - checkLength;
        int i2 = rint + i;
        int i3 = i + rint2;
        List<RunFaceCheckEntity> queryRecordByType = RunFaceCheckDatabase.INSTANCE.getDatabase(this).runFaceCheckDao().queryRecordByType(UserManager.getInstance().getUId(), SportRecordManager.getInstance().getTimestamp(), 2);
        boolean z = false;
        if (queryRecordByType != null) {
            List<RunFaceCheckEntity> list = queryRecordByType;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    int distance = (int) ((RunFaceCheckEntity) it.next()).getDistance();
                    if (i2 <= distance && distance <= i3) {
                        z = true;
                        break;
                    }
                }
            }
        }
        this.faceCheckTriggerStatusCache.put(Integer.valueOf(baseDistance), Boolean.valueOf(z));
        AppExtendKt.log("查询数据库检查基准距离" + baseDistance + "m是否已触发: 触发范围=" + i2 + "-" + i3 + "m, 结果=" + z);
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void hideKeepOnBtn$lambda$1(BaseRunActivity this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        RunMapFragment runMapFragment = this$0.mRunFragment;
        if (runMapFragment != null) {
            runMapFragment.hideKeepOnBtn();
        }
    }

    private final void initBroadcast() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("action_fix_service");
        intentFilter.addAction("action_location_send");
        this.mReceiver = getPresenter().initBroadcast();
        AppExtendKt.log("开始注册广告");
        LocalBroadcastManager localBroadcastManager = LocalBroadcastManager.getInstance(this);
        this.mLocalBroadcastManager = localBroadcastManager;
        BroadcastReceiver broadcastReceiver = this.mReceiver;
        if (broadcastReceiver != null) {
            Intrinsics.checkNotNull(localBroadcastManager);
            localBroadcastManager.registerReceiver(broadcastReceiver, intentFilter);
        }
    }

    private final void initDevice() {
        this.mVibratorManage = new VibratorManage(this);
        Object systemService = getApplicationContext().getSystemService("power");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.os.PowerManager");
        PowerManager.WakeLock newWakeLock = ((PowerManager) systemService).newWakeLock(6, ":screenLock");
        this.wakeLock = newWakeLock;
        if (newWakeLock != null) {
            newWakeLock.setReferenceCounted(false);
        }
        RunMapFragment runMapFragment = this.mRunFragment;
        if (runMapFragment != null) {
            runMapFragment.setFaceVisible(getPresenter().getFaceState());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void recordFaceCheckTrigger(int currentDistance, int nextBaseDistance, boolean baseDistance, String imageUrl, int failureReason, boolean serverCheckStatus, boolean isAlipayFaceVerify, String alipayUuid) {
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), Dispatchers.getIO(), null, new BaseRunActivity$recordFaceCheckTrigger$1(this, imageUrl, currentDistance, baseDistance, failureReason, serverCheckStatus, isAlipayFaceVerify, alipayUuid, nextBaseDistance, null), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setAvgStep$lambda$8(BaseRunActivity this$0, long j, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        RunMapFragment runMapFragment = this$0.mRunFragment;
        if (runMapFragment != null) {
            runMapFragment.setAvgStep(j, i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setConsumption$lambda$16(BaseRunActivity this$0, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        RunMapFragment runMapFragment = this$0.mRunFragment;
        if (runMapFragment != null) {
            runMapFragment.setConsumption(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setDistance$lambda$4(BaseRunActivity this$0, String str) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        RunMapFragment runMapFragment = this$0.mRunFragment;
        if (runMapFragment != null) {
            runMapFragment.setDistance(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setFaceVisible$lambda$14(BaseRunActivity this$0, boolean z) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        RunMapFragment runMapFragment = this$0.mRunFragment;
        if (runMapFragment != null) {
            runMapFragment.setFaceVisible(z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setGps$lambda$10(BaseRunActivity this$0, int i, int i2) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        RunMapFragment runMapFragment = this$0.mRunFragment;
        if (runMapFragment != null) {
            runMapFragment.setGps(i, i2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setMyLocation$lambda$12(BaseRunActivity this$0, double d, double d2, float f) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        RunMapFragment runMapFragment = this$0.mRunFragment;
        if (runMapFragment != null) {
            runMapFragment.setMyLocation(d, d2, f);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setRunningGoalDisplay$lambda$15(BaseRunActivity this$0, String str, int i, String str2, String str3, String str4) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        RunMapFragment runMapFragment = this$0.mRunFragment;
        if (runMapFragment != null) {
            runMapFragment.setRunningGoalDisplay(str, i, str2, str3, str4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setSpeed$lambda$6(BaseRunActivity this$0, String str) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        RunMapFragment runMapFragment = this$0.mRunFragment;
        if (runMapFragment != null) {
            runMapFragment.setSpeed(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setSpeed$lambda$7(BaseRunActivity this$0, String str, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        RunMapFragment runMapFragment = this$0.mRunFragment;
        if (runMapFragment != null) {
            runMapFragment.setSpeed(str, i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setStartPoint$lambda$11(BaseRunActivity this$0, SWLatLng sWLatLng) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        RunMapFragment runMapFragment = this$0.mRunFragment;
        if (runMapFragment != null) {
            runMapFragment.setStartPoint(sWLatLng);
        }
        RunMapFragment runMapFragment2 = this$0.mRunFragment;
        if (runMapFragment2 != null) {
            runMapFragment2.startMusic();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setTime$lambda$9(BaseRunActivity this$0, String str) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        RunMapFragment runMapFragment = this$0.mRunFragment;
        if (runMapFragment != null) {
            runMapFragment.setTime(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void showPauseTimeTip$lambda$19(boolean z, final BaseRunActivity this$0, String str) {
        BaseDialog baseDialog;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (!z) {
            RunMapFragment runMapFragment = this$0.mRunFragment;
            if (runMapFragment != null) {
                runMapFragment.changePauseText(str);
                return;
            }
            return;
        }
        if (this$0.mPauseTimeTipDialog == null) {
            this$0.mPauseTimeTipDialog = ((MessageDialog.Builder) ((MessageDialog.Builder) new MessageDialog.Builder(this$0).setTitle("暂停时长提醒").setCancelable(true)).setMessage(str).setCanceledOnTouchOutside(true)).setConfirm(R.string.sure).setCancel((CharSequence) null).setConfirmTextColor(R.color.color_primary).setListener(new MessageDialog.OnListener(this$0) { // from class: com.zjwh.android_wh_physicalfitness.common.BaseRunActivity$showPauseTimeTip$1$1
                final /* synthetic */ BaseRunActivity<T> this$0;

                {
                    this.this$0 = this$0;
                }

                @Override // com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog.OnListener
                public void onCancel(@Nullable BaseDialog baseDialog2) {
                    MessageDialog.OnListener.DefaultImpls.onCancel(this, baseDialog2);
                }

                @Override // com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog.OnListener
                public void onConfirm(@Nullable BaseDialog dialog) {
                    RunHistoryActivity.INSTANCE.start(this.this$0);
                    this.this$0.finish();
                }
            }).create();
        }
        BaseDialog baseDialog2 = this$0.mPauseTimeTipDialog;
        if (baseDialog2 != null && baseDialog2.isShowing() && (baseDialog = this$0.mPauseTimeTipDialog) != null) {
            baseDialog.dismiss();
        }
        BaseDialog baseDialog3 = this$0.mPauseTimeTipDialog;
        if (baseDialog3 != null) {
            baseDialog3.show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showTimeDown$lambda$18(BaseRunActivity this$0) {
        BaseDialog baseDialog;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.isFinishing()) {
            return;
        }
        BaseDialog baseDialog2 = this$0.mTimeDownDialog;
        if (baseDialog2 != null && baseDialog2.isShowing() && (baseDialog = this$0.mTimeDownDialog) != null) {
            baseDialog.cancel();
        }
        this$0.getPresenter().setStartAndFivePoint();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void showTipDialog$lambda$20(BaseRunActivity this$0, String str, String str2) {
        BaseDialog baseDialog;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        BaseDialog create = ((MessageDialog.Builder) ((MessageDialog.Builder) new MessageDialog.Builder(this$0).setCancelable(true)).setTitle(str).setMessage(str2).setCanceledOnTouchOutside(true)).setConfirm(R.string.sure).setConfirmTextColor(R.color.color_primary).create();
        this$0.mTipDialog = create;
        if (create == null || create.isShowing() || (baseDialog = this$0.mTipDialog) == null) {
            return;
        }
        baseDialog.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showUploadDialog$lambda$2(BaseRunActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.finishRun();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showUploadDialog$lambda$3(BaseRunActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        RunHistoryActivity.INSTANCE.start(this$0);
        this$0.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void triggerRunningFaceCheck(final int currentDistance, final int nextBaseDistance, int checkValidTime) {
        this.isFaceCheckInProgress = true;
        AppExtendKt.log("开始人脸识别，设置进行中标记");
        FaceContractActivity.INSTANCE.start(this, 2, checkValidTime, String.valueOf(currentDistance), true, false, new FaceContractActivity.OnFaceContractListener(this) { // from class: com.zjwh.android_wh_physicalfitness.common.BaseRunActivity$triggerRunningFaceCheck$1
            final /* synthetic */ BaseRunActivity<T> this$0;

            {
                this.this$0 = this;
            }

            @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.FaceContractActivity.OnFaceContractListener
            public void onContinue(@NotNull String imageUrl, boolean checkStatus, boolean isContinue, int failureReason, boolean serverCheckStatus, boolean isAlipayFaceVerify, @Nullable String alipayUuid) {
                Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
                ((BaseRunActivity) this.this$0).isFaceCheckInProgress = false;
                AppExtendKt.log("继续跑步");
                this.this$0.recordFaceCheckTrigger(currentDistance, nextBaseDistance, checkStatus, imageUrl, failureReason, serverCheckStatus, isAlipayFaceVerify, alipayUuid);
                if (this.this$0.getPresenter().getFaceState()) {
                    this.this$0.getPresenter().setFaceState(checkStatus);
                    RunMapFragment mRunFragment = this.this$0.getMRunFragment();
                    if (mRunFragment != null) {
                        mRunFragment.setFaceVisible(this.this$0.getPresenter().getFaceState());
                    }
                }
                if (!isContinue) {
                    this.this$0.finishSport();
                    return;
                }
                this.this$0.getPresenter().setFaceCheckPause(false);
                if (this.this$0.isPause()) {
                    this.this$0.getPresenter().changePause();
                }
                this.this$0.getVoiceManager().onRunResume();
                RunMapFragment mRunFragment2 = this.this$0.getMRunFragment();
                if (mRunFragment2 != null) {
                    mRunFragment2.runPause(false);
                }
            }

            @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.FaceContractActivity.OnFaceContractListener
            public void onError(boolean isContinue, int failureReason, boolean serverCheckStatus, boolean isAlipayFaceVerify, @Nullable String alipayUuid) {
                ((BaseRunActivity) this.this$0).isFaceCheckInProgress = false;
                AppExtendKt.log("人脸识别错误完成，清除进行中标记");
                this.this$0.recordFaceCheckTrigger(currentDistance, nextBaseDistance, false, "", failureReason, serverCheckStatus, isAlipayFaceVerify, alipayUuid);
                this.this$0.getPresenter().setFaceState(false);
                RunMapFragment mRunFragment = this.this$0.getMRunFragment();
                if (mRunFragment != null) {
                    mRunFragment.setFaceVisible(this.this$0.getPresenter().getFaceState());
                }
                this.this$0.getPresenter().setFaceCheckPause(false);
                if (this.this$0.isPause()) {
                    this.this$0.getPresenter().changePause();
                }
                this.this$0.getVoiceManager().onRunResume();
                RunMapFragment mRunFragment2 = this.this$0.getMRunFragment();
                if (mRunFragment2 != null) {
                    mRunFragment2.runPause(false);
                }
            }

            @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.FaceContractActivity.OnFaceContractListener
            public void onNetworkError(int failureReason, boolean serverCheckStatus, boolean isAlipayFaceVerify, @Nullable String alipayUuid) {
                ((BaseRunActivity) this.this$0).isFaceCheckInProgress = false;
                AppExtendKt.log("人脸识别网络错误完成，清除进行中标记");
                this.this$0.recordFaceCheckTrigger(currentDistance, nextBaseDistance, false, "", failureReason, serverCheckStatus, isAlipayFaceVerify, alipayUuid);
                this.this$0.getPresenter().setFaceState(false);
                RunMapFragment mRunFragment = this.this$0.getMRunFragment();
                if (mRunFragment != null) {
                    mRunFragment.setFaceVisible(this.this$0.getPresenter().getFaceState());
                }
                this.this$0.getPresenter().setFaceCheckPause(false);
                if (this.this$0.isPause()) {
                    this.this$0.getPresenter().changePause();
                }
                this.this$0.getVoiceManager().onRunResume();
                RunMapFragment mRunFragment2 = this.this$0.getMRunFragment();
                if (mRunFragment2 != null) {
                    mRunFragment2.runPause(false);
                }
            }

            @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.FaceContractActivity.OnFaceContractListener
            public void onSuccess(@NotNull String imageUrl, boolean checkStatus, boolean isFinish, int failureReason, boolean serverCheckStatus, boolean isAlipayFaceVerify, @Nullable String alipayUuid) {
                Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
                ((BaseRunActivity) this.this$0).isFaceCheckInProgress = false;
                AppExtendKt.log("人脸识别成功完成，清除进行中标记");
                this.this$0.recordFaceCheckTrigger(currentDistance, nextBaseDistance, checkStatus, imageUrl, failureReason, serverCheckStatus, isAlipayFaceVerify, alipayUuid);
                if (this.this$0.getPresenter().getFaceState()) {
                    this.this$0.getPresenter().setFaceState(checkStatus);
                    RunMapFragment mRunFragment = this.this$0.getMRunFragment();
                    if (mRunFragment != null) {
                        mRunFragment.setFaceVisible(this.this$0.getPresenter().getFaceState());
                    }
                }
                this.this$0.getPresenter().setFaceCheckPause(false);
                if (this.this$0.isPause()) {
                    this.this$0.getPresenter().changePause();
                }
                this.this$0.getVoiceManager().onRunResume();
                RunMapFragment mRunFragment2 = this.this$0.getMRunFragment();
                if (mRunFragment2 != null) {
                    mRunFragment2.runPause(false);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void zoomTo$lambda$13(BaseRunActivity this$0, float f) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        RunMapFragment runMapFragment = this$0.mRunFragment;
        if (runMapFragment != null) {
            runMapFragment.zoomTo(f);
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IView
    public void bindLocService(@Nullable Intent intent, @Nullable ServiceConnection locationConn) {
        String message;
        try {
            if (Build.VERSION.SDK_INT >= 34) {
                try {
                    startForegroundService(intent);
                } catch (Exception e) {
                    if (!(e instanceof SecurityException) && ((message = e.getMessage()) == null || !StringsKt.contains$default((CharSequence) message, (CharSequence) "ForegroundServiceStartNotAllowedException", false, 2, (Object) null))) {
                        throw e;
                    }
                    Intrinsics.checkNotNull(intent);
                    Intrinsics.checkNotNull(locationConn);
                    bindService(intent, locationConn, 1);
                    return;
                }
            } else {
                startForegroundService(intent);
            }
            Intrinsics.checkNotNull(intent);
            Intrinsics.checkNotNull(locationConn);
            bindService(intent, locationConn, 1);
        } catch (Exception e2) {
            e2.printStackTrace();
            runOnUiThread(new Runnable() { // from class: i2
                @Override // java.lang.Runnable
                public final void run() {
                    BaseRunActivity.bindLocService$lambda$22();
                }
            });
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IView
    public void changeInArea(boolean inArea, boolean isManualPause) {
        if (!inArea) {
            getVoiceManager().onRunOutOfArea();
        }
        RunMapFragment runMapFragment = this.mRunFragment;
        if (runMapFragment != null) {
            runMapFragment.changeInArea(inArea, isManualPause);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IView
    public void checkGPS() {
        BaseDialog baseDialog;
        if (Utils.isLocationEnabled(this)) {
            return;
        }
        if (this.mGPSDialog == null) {
            this.mGPSDialog = ((MessageDialog.Builder) ((MessageDialog.Builder) new MessageDialog.Builder(this).setCanceledOnTouchOutside(false)).setCancelable(false)).setTitle(R.string.no_gps).setMessage(R.string.msg_no_gps).setCancel(R.string.cancel).setListener(new MessageDialog.OnListener(this) { // from class: com.zjwh.android_wh_physicalfitness.common.BaseRunActivity$checkGPS$1
                final /* synthetic */ BaseRunActivity<T> this$0;

                {
                    this.this$0 = this;
                }

                @Override // com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog.OnListener
                public void onCancel(@Nullable BaseDialog baseDialog2) {
                    MessageDialog.OnListener.DefaultImpls.onCancel(this, baseDialog2);
                }

                @Override // com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog.OnListener
                public void onConfirm(@Nullable BaseDialog dialog) {
                    try {
                        Intent intent = new Intent("android.settings.LOCATION_SOURCE_SETTINGS");
                        if (this.this$0.getPackageManager().resolveActivity(intent, 65536) != null) {
                            ComponentActivity componentActivity = this.this$0;
                            Intrinsics.checkNotNull(componentActivity, "null cannot be cast to non-null type android.app.Activity");
                            componentActivity.startActivityForResult(intent, 0);
                        } else {
                            ToastUtil.INSTANCE.show("启动错误，请手动开启gps");
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }).setConfirm(R.string.open).create();
        }
        BaseDialog baseDialog2 = this.mGPSDialog;
        if (baseDialog2 == null || baseDialog2.isShowing() || isFinishing() || (baseDialog = this.mGPSDialog) == null) {
            return;
        }
        baseDialog.show();
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IView
    public void dismissTipDialog() {
        BaseDialog baseDialog;
        BaseDialog baseDialog2;
        if (isFinishing() || (baseDialog = this.mTipDialog) == null || baseDialog == null || !baseDialog.isShowing() || (baseDialog2 = this.mTipDialog) == null) {
            return;
        }
        baseDialog2.dismiss();
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IView
    public void dismissUploadDialog() {
        SportUploadDialog sportUploadDialog;
        SportUploadDialog sportUploadDialog2 = this.mUploadDialog;
        if (sportUploadDialog2 != null) {
            Intrinsics.checkNotNull(sportUploadDialog2);
            if (!sportUploadDialog2.isShowing() || (sportUploadDialog = this.mUploadDialog) == null) {
                return;
            }
            sportUploadDialog.dismiss();
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IView
    public void drawLocus(@Nullable final LineBean lastLine, @Nullable final LineBean curLine) {
        runOnUiThread(new Runnable() { // from class: p2
            @Override // java.lang.Runnable
            public final void run() {
                BaseRunActivity.drawLocus$lambda$17(BaseRunActivity.this, lastLine, curLine);
            }
        });
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity, android.app.Activity
    public void finish() {
        BaseDialog baseDialog;
        BaseDialog baseDialog2 = this.mTimeDownDialog;
        if (baseDialog2 != null) {
            if (baseDialog2 != null) {
                BaseDialog.addOnDismissListener$default(baseDialog2, null, null, 2, null);
            }
            BaseDialog baseDialog3 = this.mTimeDownDialog;
            if (baseDialog3 != null && baseDialog3.isShowing() && (baseDialog = this.mTimeDownDialog) != null) {
                baseDialog.dismiss();
            }
            this.mTimeDownDialog = null;
        }
        BaseDialog baseDialog4 = this.mBadRunEnvironmentDialog;
        if (baseDialog4 != null) {
            if (baseDialog4 != null) {
                baseDialog4.dismiss();
            }
            this.mBadRunEnvironmentDialog = null;
        }
        getPresenter().finish();
        super.finish();
        T t = this.mPresenter;
        if (t != null) {
            Intrinsics.checkNotNull(t);
            t.onDestroy();
            this.mPresenter = null;
        }
        getVoiceManager().onRunFinish();
        if (isFinishing()) {
            return;
        }
        getVoiceManager().release();
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IView
    public void finishRun() {
        runOnUiThread(new Runnable() { // from class: r2
            @Override // java.lang.Runnable
            public final void run() {
                BaseRunActivity.finishRun$lambda$21(BaseRunActivity.this);
            }
        });
    }

    public abstract void finishSport();

    public abstract double getDistance();

    @Nullable
    public final FragmentManager getMFragmentManager() {
        return this.mFragmentManager;
    }

    @Nullable
    public final MessageDialog.Builder getMNetworkTimeDialog() {
        return this.mNetworkTimeDialog;
    }

    @Nullable
    public final T getMPresenter() {
        return this.mPresenter;
    }

    @Nullable
    public final RunMapFragment getMRunFragment() {
        return this.mRunFragment;
    }

    @Nullable
    public final BaseDialog getMTimeDownDialog() {
        return this.mTimeDownDialog;
    }

    @Nullable
    public final Handler getMTimeDownHandler() {
        return this.mTimeDownHandler;
    }

    @Nullable
    public final Runnable getMTimeDownRunnable() {
        return this.mTimeDownRunnable;
    }

    @Nullable
    public final MessageDialog.Builder getMUploadFailedDialog() {
        return this.mUploadFailedDialog;
    }

    @NotNull
    public abstract T getPresenter();

    @NotNull
    public final VoiceManager getVoiceManager() {
        return (VoiceManager) this.voiceManager.getValue();
    }

    @Nullable
    public final PowerManager.WakeLock getWakeLock() {
        return this.wakeLock;
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IView
    public void hideKeepOnBtn() {
        runOnUiThread(new Runnable() { // from class: l2
            @Override // java.lang.Runnable
            public final void run() {
                BaseRunActivity.hideKeepOnBtn$lambda$1(BaseRunActivity.this);
            }
        });
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public void initView() {
        getWindow().addFlags(128);
        setSwipeBackEnabled(false);
        this.isFaceCheckInProgress = false;
        this.faceCheckTriggerStatusCache.clear();
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        this.mFragmentManager = supportFragmentManager;
        Intrinsics.checkNotNull(supportFragmentManager);
        this.mRunFragment = (RunMapFragment) supportFragmentManager.findFragmentById(R.id.run_fragment);
        getPresenter().initExtra(getIntent().getExtras());
        if (!getPresenter().initSportData()) {
            showWarning();
            return;
        }
        initDevice();
        initBroadcast();
        SportLogUtils.getInstanceLog().writeLogToSDCard("进入跑步");
    }

    public final boolean isPause() {
        return getPresenter().isPause();
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == -1 && requestCode == 1000 && isPause()) {
            runPause();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(@NotNull Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        getPresenter().onConfigurationChanged();
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        SportLogUtils.getInstanceLog().writeLogToSDCard("跑步界面销毁");
        super.onDestroy();
        VibratorManage vibratorManage = this.mVibratorManage;
        if (vibratorManage != null) {
            Intrinsics.checkNotNull(vibratorManage);
            vibratorManage.onDestroy();
            this.mVibratorManage = null;
        }
        this.wakeLock = null;
        LocalBroadcastManager localBroadcastManager = this.mLocalBroadcastManager;
        if (localBroadcastManager != null) {
            Intrinsics.checkNotNull(localBroadcastManager);
            BroadcastReceiver broadcastReceiver = this.mReceiver;
            Intrinsics.checkNotNull(broadcastReceiver);
            localBroadcastManager.unregisterReceiver(broadcastReceiver);
            this.mReceiver = null;
            this.mLocalBroadcastManager = null;
        }
        Handler handler = this.mTimeDownHandler;
        if (handler == null || this.mTimeDownRunnable == null) {
            return;
        }
        Intrinsics.checkNotNull(handler);
        Runnable runnable = this.mTimeDownRunnable;
        Intrinsics.checkNotNull(runnable);
        handler.removeCallbacks(runnable);
        this.mTimeDownRunnable = null;
        this.mTimeDownHandler = null;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int keyCode, @Nullable KeyEvent event) {
        if (keyCode != 4) {
            return false;
        }
        ToastUtil.showToast(getPresenter().isLock() ? R.string.msg_back_with_lock : R.string.msg_back_with_no_finish);
        return true;
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onNewIntent(@NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        super.onNewIntent(intent);
        SportLogUtils.getInstanceLog().writeLogToSDCard("多次启动跑步");
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        getPresenter().onPause();
        PowerManager.WakeLock wakeLock = this.wakeLock;
        if (wakeLock != null) {
            Intrinsics.checkNotNull(wakeLock);
            if (wakeLock.isHeld()) {
                PowerManager.WakeLock wakeLock2 = this.wakeLock;
                Intrinsics.checkNotNull(wakeLock2);
                wakeLock2.release();
            }
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        try {
            PowerManager.WakeLock wakeLock = this.wakeLock;
            if (wakeLock != null) {
                Intrinsics.checkNotNull(wakeLock);
                wakeLock.acquire(3600000L);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        getPresenter().onResume();
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(@NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        getPresenter().onSaveInstanceState(outState);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        getPresenter().onStop();
    }

    public final void resetVoiceState() {
        this.voiceLastKm = 0;
        this.voiceCalories300Played = false;
        this.voiceCalories600Played = false;
        this.voiceGoalOneThirdPlayed = false;
        this.voiceGoalTwoThirdsPlayed = false;
        this.voiceGoalLast1KmPlayed = false;
        this.voiceGoalLast500mPlayed = false;
        this.voiceGoalAchievedPlayed = false;
        this.voiceLastPaceTime = 0L;
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IView
    public void runPause() {
        getPresenter().changePause();
        if (!isPause()) {
            getVoiceManager().onRunResume();
            RunMapFragment runMapFragment = this.mRunFragment;
            if (runMapFragment != null) {
                runMapFragment.runPause(false);
                return;
            }
            return;
        }
        vibratorPhone(1);
        getVoiceManager().onRunPause();
        RunMapFragment runMapFragment2 = this.mRunFragment;
        if (runMapFragment2 != null) {
            runMapFragment2.runPause(true);
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IView
    public void setAvgStep(final long avgStep, final int stepState) {
        runOnUiThread(new Runnable() { // from class: s2
            @Override // java.lang.Runnable
            public final void run() {
                BaseRunActivity.setAvgStep$lambda$8(BaseRunActivity.this, avgStep, stepState);
            }
        });
    }

    public void setCardLayoutVisibility(boolean isVisible) {
        RunMapFragment runMapFragment = this.mRunFragment;
        if (runMapFragment != null) {
            runMapFragment.setCardLayoutVisibility(isVisible);
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IView
    public void setConsumption(final int kcal) {
        runOnUiThread(new Runnable() { // from class: d2
            @Override // java.lang.Runnable
            public final void run() {
                BaseRunActivity.setConsumption$lambda$16(BaseRunActivity.this, kcal);
            }
        });
        if (!this.voiceCalories600Played && kcal >= 600) {
            this.voiceCalories600Played = true;
            getVoiceManager().onCalories600();
        } else {
            if (this.voiceCalories300Played || kcal < 300) {
                return;
            }
            this.voiceCalories300Played = true;
            getVoiceManager().onCalories300();
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IView
    public void setDistance(@Nullable final String distance) {
        runOnUiThread(new Runnable() { // from class: k2
            @Override // java.lang.Runnable
            public final void run() {
                BaseRunActivity.setDistance$lambda$4(BaseRunActivity.this, distance);
            }
        });
        if (distance != null) {
            calculateRunningFaceCheck(distance);
            Double doubleOrNull = StringsKt.toDoubleOrNull(distance);
            int doubleValue = doubleOrNull != null ? (int) doubleOrNull.doubleValue() : 0;
            if (doubleValue <= this.voiceLastKm || 1 > doubleValue || doubleValue >= 11) {
                return;
            }
            this.voiceLastKm = doubleValue;
            getVoiceManager().onMilestoneKm(doubleValue);
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IView
    public void setFaceVisible(final boolean isGone) {
        runOnUiThread(new Runnable() { // from class: n2
            @Override // java.lang.Runnable
            public final void run() {
                BaseRunActivity.setFaceVisible$lambda$14(BaseRunActivity.this, isGone);
            }
        });
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IView
    public void setFivePoint(@Nullable List<? extends FivePoint> fivePoint, @Nullable SWLatLng startLocation) {
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IView
    public void setGps(final int textRes, final int imgRes) {
        runOnUiThread(new Runnable() { // from class: j2
            @Override // java.lang.Runnable
            public final void run() {
                BaseRunActivity.setGps$lambda$10(BaseRunActivity.this, textRes, imgRes);
            }
        });
    }

    public final void setMFragmentManager(@Nullable FragmentManager fragmentManager) {
        this.mFragmentManager = fragmentManager;
    }

    public final void setMNetworkTimeDialog(@Nullable MessageDialog.Builder builder) {
        this.mNetworkTimeDialog = builder;
    }

    public final void setMPresenter(@Nullable T t) {
        this.mPresenter = t;
    }

    public final void setMRunFragment(@Nullable RunMapFragment runMapFragment) {
        this.mRunFragment = runMapFragment;
    }

    public final void setMTimeDownDialog(@Nullable BaseDialog baseDialog) {
        this.mTimeDownDialog = baseDialog;
    }

    public final void setMTimeDownHandler(@Nullable Handler handler) {
        this.mTimeDownHandler = handler;
    }

    public final void setMTimeDownRunnable(@Nullable Runnable runnable) {
        this.mTimeDownRunnable = runnable;
    }

    public final void setMUploadFailedDialog(@Nullable MessageDialog.Builder builder) {
        this.mUploadFailedDialog = builder;
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IView
    public void setMapPopView(boolean isSequence) {
        RunMapFragment runMapFragment = this.mRunFragment;
        if (runMapFragment != null) {
            runMapFragment.setMapPopView(isSequence);
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IView
    public void setMyLocation(final double lat, final double lon, final float direction) {
        runOnUiThread(new Runnable() { // from class: m2
            @Override // java.lang.Runnable
            public final void run() {
                BaseRunActivity.setMyLocation$lambda$12(BaseRunActivity.this, lat, lon, direction);
            }
        });
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IView
    public void setRunningGoalDisplay(@Nullable final String titleLine, final int progressPercent, @Nullable final String avgPaceStr, @Nullable final String fastestPaceStr, @Nullable final String remainingStr) {
        runOnUiThread(new Runnable() { // from class: o2
            @Override // java.lang.Runnable
            public final void run() {
                BaseRunActivity.setRunningGoalDisplay$lambda$15(BaseRunActivity.this, titleLine, progressPercent, avgPaceStr, fastestPaceStr, remainingStr);
            }
        });
        checkGoalVoice(progressPercent, remainingStr);
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IView
    public void setSpeed(@Nullable final String speed) {
        runOnUiThread(new Runnable() { // from class: e2
            @Override // java.lang.Runnable
            public final void run() {
                BaseRunActivity.setSpeed$lambda$6(BaseRunActivity.this, speed);
            }
        });
    }

    public void setSportName(@NotNull String sportName) {
        Intrinsics.checkNotNullParameter(sportName, "sportName");
        RunMapFragment runMapFragment = this.mRunFragment;
        if (runMapFragment != null) {
            runMapFragment.setSportName(sportName);
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IView
    public void setStartPoint(@Nullable final SWLatLng latLng) {
        runOnUiThread(new Runnable() { // from class: v2
            @Override // java.lang.Runnable
            public final void run() {
                BaseRunActivity.setStartPoint$lambda$11(BaseRunActivity.this, latLng);
            }
        });
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IView
    public void setTime(@Nullable final String time) {
        runOnUiThread(new Runnable() { // from class: h2
            @Override // java.lang.Runnable
            public final void run() {
                BaseRunActivity.setTime$lambda$9(BaseRunActivity.this, time);
            }
        });
    }

    public final void setWakeLock(@Nullable PowerManager.WakeLock wakeLock) {
        this.wakeLock = wakeLock;
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IView
    public void showExtraError() {
        ToastUtil.INSTANCE.showToast(getString(R.string.get_extra_fail));
        finish();
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IView
    public void showPauseTimeTip(@Nullable final String message, final boolean showDialog) {
        if (isFinishing()) {
            return;
        }
        runOnUiThread(new Runnable() { // from class: b2
            @Override // java.lang.Runnable
            public final void run() {
                BaseRunActivity.showPauseTimeTip$lambda$19(showDialog, this, message);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IView
    public void showSpaceTip(final boolean isOpenSpace, final boolean showRebootTip) {
        if (isFinishing()) {
            return;
        }
        String str = isOpenSpace ? "跑步起点检测" : showRebootTip ? "定位服务异常提醒" : "定位环境不佳";
        String str2 = isOpenSpace ? "当前起点不稳定，请在户外开阔处运动" : showRebootTip ? "如果已经在开阔处，请尝试重启手机后再开始跑步" : "当前位置定位环境不佳，请在换个地方试试";
        BaseDialog create = ((MessageDialog.Builder) ((MessageDialog.Builder) new MessageDialog.Builder(this).setTitle(str).setMessage(str2).setCancelable(false)).setCanceledOnTouchOutside(false)).setCancel(isOpenSpace ? "已在开阔处" : "继续等待").setConfirm(isOpenSpace ? "去开阔处" : showRebootTip ? "重启手机" : "换个地方").setListener(new MessageDialog.OnListener() { // from class: com.zjwh.android_wh_physicalfitness.common.BaseRunActivity$showSpaceTip$1
            @Override // com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog.OnListener
            public void onCancel(@Nullable BaseDialog dialog) {
                Utils.errDataCollection(isOpenSpace ? 50004 : showRebootTip ? 50008 : 50007, Utils.getRunningAnalyzeUUID());
                this.getPresenter().dismissTipShow();
            }

            @Override // com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog.OnListener
            public void onConfirm(@Nullable BaseDialog dialog) {
                Utils.errDataCollection(isOpenSpace ? 50003 : showRebootTip ? 50009 : 50006, Utils.getRunningAnalyzeUUID());
                if (showRebootTip) {
                    SPUtils.setParam("goRebootTime", Long.valueOf(System.currentTimeMillis()));
                    this.getPresenter().requestFeedback();
                }
                this.getPresenter().unbindLocService();
                this.getPresenter().removeSportRecord();
                this.finish();
            }
        }).create();
        this.mBadRunEnvironmentDialog = create;
        Intrinsics.checkNotNull(create);
        if (create.isShowing()) {
            return;
        }
        BaseDialog baseDialog = this.mBadRunEnvironmentDialog;
        Intrinsics.checkNotNull(baseDialog);
        baseDialog.show();
    }

    public abstract void showTarget();

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0013, code lost:
    
        if (r1.isFreeSportType() == true) goto L8;
     */
    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void showTimeDown() {
        /*
            r4 = this;
            com.zjwh.android_wh_physicalfitness.utils.music.VoiceManager r0 = r4.getVoiceManager()
            r0.onRunStart()
            com.zjwh.android_wh_physicalfitness.view.dialog.CusDialog$Builder r0 = new com.zjwh.android_wh_physicalfitness.view.dialog.CusDialog$Builder
            T extends com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract$IPresenter r1 = r4.mPresenter
            r2 = 0
            if (r1 == 0) goto L16
            boolean r1 = r1.isFreeSportType()
            r3 = 1
            if (r1 != r3) goto L16
            goto L17
        L16:
            r3 = r2
        L17:
            r0.<init>(r4, r3)
            com.zjwh.android_wh_physicalfitness.common.BaseDialog r0 = r0.create()
            r4.mTimeDownDialog = r0
            if (r0 == 0) goto L25
            r0.setCancelable(r2)
        L25:
            com.zjwh.android_wh_physicalfitness.common.BaseDialog r0 = r4.mTimeDownDialog
            if (r0 == 0) goto L2c
            r0.setCanceledOnTouchOutside(r2)
        L2c:
            com.zjwh.android_wh_physicalfitness.common.BaseDialog r0 = r4.mTimeDownDialog
            if (r0 == 0) goto L33
            r0.show()
        L33:
            android.os.Handler r0 = r4.mTimeDownHandler
            if (r0 != 0) goto L3e
            android.os.Handler r0 = new android.os.Handler
            r0.<init>()
            r4.mTimeDownHandler = r0
        L3e:
            java.lang.Runnable r0 = r4.mTimeDownRunnable
            if (r0 != 0) goto L49
            q2 r0 = new q2
            r0.<init>()
            r4.mTimeDownRunnable = r0
        L49:
            android.os.Handler r0 = r4.mTimeDownHandler
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.Runnable r1 = r4.mTimeDownRunnable
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            r2 = 3000(0xbb8, double:1.482E-320)
            r0.postDelayed(r1, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.common.BaseRunActivity.showTimeDown():void");
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IView
    public void showTipDialog(@Nullable final String title, @Nullable final String message) {
        if (isFinishing()) {
            return;
        }
        runOnUiThread(new Runnable() { // from class: f2
            @Override // java.lang.Runnable
            public final void run() {
                BaseRunActivity.showTipDialog$lambda$20(BaseRunActivity.this, title, message);
            }
        });
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IView
    public void showUploadDialog(int style) {
        SportUploadDialog sportUploadDialog;
        if (this.mUploadDialog == null) {
            this.mUploadDialog = new SportUploadDialog(this).builder().setUploadClickListenter(new View.OnClickListener() { // from class: t2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    BaseRunActivity.showUploadDialog$lambda$2(BaseRunActivity.this, view);
                }
            }).setJumpClickListener(new View.OnClickListener() { // from class: u2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    BaseRunActivity.showUploadDialog$lambda$3(BaseRunActivity.this, view);
                }
            });
        }
        if (style == 0) {
            SportUploadDialog sportUploadDialog2 = this.mUploadDialog;
            if (sportUploadDialog2 != null) {
                sportUploadDialog2.showLoadingView();
                return;
            }
            return;
        }
        if (style != 1) {
            if (style == 2 && (sportUploadDialog = this.mUploadDialog) != null) {
                sportUploadDialog.showErrorView();
                return;
            }
            return;
        }
        SportUploadDialog sportUploadDialog3 = this.mUploadDialog;
        if (sportUploadDialog3 != null) {
            sportUploadDialog3.showErrorUploadView();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IView
    public void showWarning() {
        if (isFinishing()) {
            return;
        }
        ((MessageDialog.Builder) ((MessageDialog.Builder) new MessageDialog.Builder(this).setTitle("提示").setMessage(R.string.msg_data_exception).setCancelable(false)).setCanceledOnTouchOutside(false)).setConfirm(R.string.sure).setListener(new MessageDialog.OnListener(this) { // from class: com.zjwh.android_wh_physicalfitness.common.BaseRunActivity$showWarning$1
            final /* synthetic */ BaseRunActivity<T> this$0;

            {
                this.this$0 = this;
            }

            @Override // com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog.OnListener
            public void onCancel(@Nullable BaseDialog baseDialog) {
                MessageDialog.OnListener.DefaultImpls.onCancel(this, baseDialog);
            }

            @Override // com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog.OnListener
            public void onConfirm(@Nullable BaseDialog dialog) {
                this.this$0.getPresenter().unbindLocService();
                this.this$0.getPresenter().removeSportRecord();
                this.this$0.finish();
            }
        }).show();
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IView
    public void startFaceContract() {
        vibratorPhone(1);
        getVoiceManager().onRunPauseFace();
        RunMapFragment runMapFragment = this.mRunFragment;
        if (runMapFragment != null) {
            runMapFragment.runPause(true);
        }
        getPresenter().setFaceCheckPause(true);
        if (!isPause()) {
            getPresenter().changePause();
        }
        RunFaceCheckConfigDTO runFaceCheckConfigDTO = getPresenter().getRunFaceCheckConfigDTO();
        if (runFaceCheckConfigDTO != null) {
            FaceContractActivity.INSTANCE.start(this, 3, runFaceCheckConfigDTO.getCheckValidTime(), false, false, new FaceContractActivity.OnFaceContractListener(this) { // from class: com.zjwh.android_wh_physicalfitness.common.BaseRunActivity$startFaceContract$1
                final /* synthetic */ BaseRunActivity<T> this$0;

                {
                    this.this$0 = this;
                }

                @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.FaceContractActivity.OnFaceContractListener
                public void onContinue(@NotNull String str, boolean z, boolean z2, int i, boolean z3, boolean z4, @Nullable String str2) {
                    FaceContractActivity.OnFaceContractListener.DefaultImpls.onContinue(this, str, z, z2, i, z3, z4, str2);
                }

                @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.FaceContractActivity.OnFaceContractListener
                public void onError(boolean isContinue, int failureReason, boolean serverCheckStatus, boolean isAlipayFaceVerify, @Nullable String alipayUuid) {
                    this.this$0.getPresenter().setFaceCheckPause(false);
                    if (this.this$0.isPause()) {
                        this.this$0.getPresenter().changePause();
                    }
                    this.this$0.getPresenter().addRunFaceCheckData("", false, failureReason, serverCheckStatus, isAlipayFaceVerify, alipayUuid);
                }

                @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.FaceContractActivity.OnFaceContractListener
                public void onNetworkError(int failureReason, boolean serverCheckStatus, boolean isAlipayFaceVerify, @Nullable String alipayUuid) {
                    this.this$0.getPresenter().setFaceCheckPause(false);
                    if (this.this$0.isPause()) {
                        this.this$0.getPresenter().changePause();
                    }
                    this.this$0.getPresenter().finishSport(false);
                    RunHistoryActivity.Companion companion = RunHistoryActivity.INSTANCE;
                    Activity scanForActivity = Utils.scanForActivity(this.this$0);
                    Intrinsics.checkNotNullExpressionValue(scanForActivity, "scanForActivity(...)");
                    companion.start(scanForActivity);
                    SPUtils.removeParam(MyKey.RUN_RESTART_COUNT);
                    this.this$0.finish();
                }

                @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.FaceContractActivity.OnFaceContractListener
                public void onSuccess(@NotNull String imageUrl, boolean checkStatus, boolean isFinish, int failureReason, boolean serverCheckStatus, boolean isAlipayFaceVerify, @Nullable String alipayUuid) {
                    Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
                    if (isFinish) {
                        this.this$0.getPresenter().addRunFaceCheckData(imageUrl, checkStatus, failureReason, serverCheckStatus, isAlipayFaceVerify, alipayUuid);
                        return;
                    }
                    this.this$0.getPresenter().setFaceCheckPause(false);
                    if (this.this$0.isPause()) {
                        this.this$0.getPresenter().changePause();
                    }
                    this.this$0.getVoiceManager().onRunResume();
                    RunMapFragment mRunFragment = this.this$0.getMRunFragment();
                    if (mRunFragment != null) {
                        mRunFragment.runPause(false);
                    }
                }
            });
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IView
    public void unbindLocService(@Nullable ServiceConnection locationConn) {
        stopService(new Intent(this, (Class<?>) RunLocationService.class));
        Intrinsics.checkNotNull(locationConn);
        unbindService(locationConn);
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IView
    public void vibratorPhone(int repeat) {
        VibratorManage vibratorManage = this.mVibratorManage;
        if (vibratorManage != null) {
            Intrinsics.checkNotNull(vibratorManage);
            vibratorManage.vibratorPhone(repeat);
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IView
    public void zoomTo(final float zoom) {
        runOnUiThread(new Runnable() { // from class: c2
            @Override // java.lang.Runnable
            public final void run() {
                BaseRunActivity.zoomTo$lambda$13(BaseRunActivity.this, zoom);
            }
        });
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IView
    public void setSpeed(@Nullable final String speed, final int speedState) {
        runOnUiThread(new Runnable() { // from class: g2
            @Override // java.lang.Runnable
            public final void run() {
                BaseRunActivity.setSpeed$lambda$7(BaseRunActivity.this, speed, speedState);
            }
        });
        if (speedState == 3 || speedState == 0 || getDistance() < 800.0d) {
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - this.voiceLastPaceTime >= this.VOICE_PACE_INTERVAL_MS) {
            this.voiceLastPaceTime = currentTimeMillis;
            if (speedState == 1) {
                getVoiceManager().onPaceTooSlow();
            } else {
                if (speedState != 2) {
                    return;
                }
                getVoiceManager().onPaceTooFast();
            }
        }
    }
}
