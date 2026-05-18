package com.zjwh.android_wh_physicalfitness.mvi.sport;

import android.app.Activity;
import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.ViewModelKt;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.google.gson.reflect.TypeToken;
import com.huawei.hms.ads.jsb.constant.Constant;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.umeng.analytics.MobclickAgent;
import com.umeng.analytics.pro.f;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.application.MyApplication;
import com.zjwh.android_wh_physicalfitness.common.BasePImpl;
import com.zjwh.android_wh_physicalfitness.config.MyKey;
import com.zjwh.android_wh_physicalfitness.entity.BlurDialogMsg;
import com.zjwh.android_wh_physicalfitness.entity.GetDrawChanceBean;
import com.zjwh.android_wh_physicalfitness.entity.RunFaceCheckConfigDTO;
import com.zjwh.android_wh_physicalfitness.entity.RunRuleModel;
import com.zjwh.android_wh_physicalfitness.entity.database.FivePoint;
import com.zjwh.android_wh_physicalfitness.entity.database.MyLocation;
import com.zjwh.android_wh_physicalfitness.entity.database.RunBlueToothBean;
import com.zjwh.android_wh_physicalfitness.entity.database.UserInfo;
import com.zjwh.android_wh_physicalfitness.entity.eventbus.MainDataEvt;
import com.zjwh.android_wh_physicalfitness.entity.rundata.RunDataEntity;
import com.zjwh.android_wh_physicalfitness.httpmanager.entity.HttpResult;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.listener.RunLocationCallback;
import com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract;
import com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IView;
import com.zjwh.android_wh_physicalfitness.net.CommonApiManager;
import com.zjwh.android_wh_physicalfitness.service.RunLocationService;
import com.zjwh.android_wh_physicalfitness.utils.ActivityStack;
import com.zjwh.android_wh_physicalfitness.utils.AppDiagLogStore;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.utils.CacheDataUtils;
import com.zjwh.android_wh_physicalfitness.utils.DateUtil;
import com.zjwh.android_wh_physicalfitness.utils.DbUtils;
import com.zjwh.android_wh_physicalfitness.utils.DeepKnowUtils;
import com.zjwh.android_wh_physicalfitness.utils.GsonUtil;
import com.zjwh.android_wh_physicalfitness.utils.HttpUtil;
import com.zjwh.android_wh_physicalfitness.utils.MyRunningGoalStore;
import com.zjwh.android_wh_physicalfitness.utils.RunConsumptionUtil;
import com.zjwh.android_wh_physicalfitness.utils.SPUtils;
import com.zjwh.android_wh_physicalfitness.utils.SafeAsyncTask;
import com.zjwh.android_wh_physicalfitness.utils.SportLogUtils;
import com.zjwh.android_wh_physicalfitness.utils.ToastUtil;
import com.zjwh.android_wh_physicalfitness.utils.UserManager;
import com.zjwh.android_wh_physicalfitness.utils.Utils;
import com.zjwh.android_wh_physicalfitness.utils.log.Log;
import com.zjwh.android_wh_physicalfitness.utils.rundata.RunConsumptionRecorder;
import com.zjwh.android_wh_physicalfitness.utils.rundata.RunDataUploadManger;
import com.zjwh.android_wh_physicalfitness.utils.sport.SportRecordManager;
import com.zjwh.sw.map.entity.LineBean;
import com.zjwh.sw.map.entity.SWLatLng;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.ranges.RangesKt;
import kotlin.sequences.SequencesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.FlowKt;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;
import org.xutils.DbManager;
import org.xutils.ex.DbException;

@Metadata(d1 = {"\u0000Ê\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0006\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\bD\b&\u0018\u0000*\n\b\u0000\u0010\u0001*\u0004\u0018\u00010\u00022\b\u0012\u0004\u0012\u0002H\u00010\u00032\u00020\u00042\u00020\u0005B\u000f\b\u0000\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010`\u001a\u00020aH\u0016J\u0010\u0010b\u001a\u00020a2\u0006\u0010c\u001a\u00020\u0010H\u0016J\u0010\u0010d\u001a\u00020a2\u0006\u0010e\u001a\u00020\u0010H\u0016J\b\u0010f\u001a\u00020aH\u0016J\u0010\u0010g\u001a\u00020a2\u0006\u0010h\u001a\u00020\fH\u0016J\n\u0010i\u001a\u0004\u0018\u00010jH\u0016J\b\u0010k\u001a\u00020aH\u0016J\u0018\u0010l\u001a\u00020a2\u0006\u0010m\u001a\u00020K2\u0006\u0010n\u001a\u00020\u0010H\u0016J\b\u0010o\u001a\u00020\u0010H\u0014J\u0006\u0010p\u001a\u00020aJ\b\u0010q\u001a\u00020aH\u0016J\u0010\u0010r\u001a\u00020a2\u0006\u0010s\u001a\u00020\u0010H\u0016J\b\u0010t\u001a\u0004\u0018\u00010\u0007J\b\u0010u\u001a\u00020aH\u0002J\b\u0010v\u001a\u00020aH\u0002J\b\u0010w\u001a\u00020\u0010H\u0016J\u000f\u0010x\u001a\u0004\u0018\u00010KH\u0002¢\u0006\u0002\u0010yJ\n\u0010z\u001a\u0004\u0018\u00010{H\u0016J\b\u0010|\u001a\u0004\u0018\u00010>J\u0012\u0010}\u001a\u00020a2\b\u0010~\u001a\u0004\u0018\u00010\u007fH\u0002J\u000b\u0010\u0080\u0001\u001a\u0004\u0018\u00010\nH$J\t\u0010\u0081\u0001\u001a\u00020\fH\u0016J.\u0010\u0082\u0001\u001a\u00020a2\u0007\u0010\u0083\u0001\u001a\u00020\n2\t\u0010\u0084\u0001\u001a\u0004\u0018\u00010\n2\u0007\u0010\u0085\u0001\u001a\u00020\u001f2\u0006\u0010X\u001a\u00020YH\u0002J\t\u0010\u0086\u0001\u001a\u00020aH\u0016J\t\u0010\u0087\u0001\u001a\u00020aH$J\n\u0010\u0088\u0001\u001a\u00030\u0089\u0001H\u0016J\u0015\u0010\u008a\u0001\u001a\u00020a2\n\u0010\u008b\u0001\u001a\u0005\u0018\u00010\u008c\u0001H\u0016J\t\u0010\u008d\u0001\u001a\u00020\u0010H\u0016J\u0014\u0010\u008e\u0001\u001a\u00020a2\t\u0010\u008f\u0001\u001a\u0004\u0018\u000108H\u0016J\u001e\u0010\u0090\u0001\u001a\u00020a2\t\u0010\u0091\u0001\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0092\u0001\u001a\u00030\u0093\u0001H\u0016J\t\u0010\u0094\u0001\u001a\u00020aH\u0016J\t\u0010\u0095\u0001\u001a\u00020aH\u0016J\t\u0010\u0096\u0001\u001a\u00020aH\u0016J\t\u0010\u0097\u0001\u001a\u00020aH\u0016J\u0013\u0010\u0098\u0001\u001a\u00020a2\b\u0010\u0099\u0001\u001a\u00030\u008c\u0001H\u0016J\t\u0010\u009a\u0001\u001a\u00020aH\u0016J\u0012\u0010\u009b\u0001\u001a\u00020a2\u0007\u0010\u009c\u0001\u001a\u00020\fH\u0016J$\u0010\u009b\u0001\u001a\u00020a2\u0007\u0010\u009c\u0001\u001a\u00020\f2\u0007\u0010\u009d\u0001\u001a\u00020\u00102\u0007\u0010\u009e\u0001\u001a\u00020\fH\u0016J\u001b\u0010\u009f\u0001\u001a\u00020\f2\u0007\u0010 \u0001\u001a\u00020K2\u0007\u0010¡\u0001\u001a\u00020KH\u0016J\t\u0010¢\u0001\u001a\u00020aH\u0002J\u0007\u0010£\u0001\u001a\u00020aJ\t\u0010¤\u0001\u001a\u00020aH\u0016J\u0012\u0010¥\u0001\u001a\u00020\u00102\u0007\u0010¦\u0001\u001a\u00020\fH\u0016J\t\u0010§\u0001\u001a\u00020aH\u0016J\t\u0010¨\u0001\u001a\u00020aH\u0002J\u0012\u0010©\u0001\u001a\u00020a2\u0007\u0010ª\u0001\u001a\u00020\fH\u0016J\u001b\u0010«\u0001\u001a\u00020a2\u0007\u0010¬\u0001\u001a\u00020\u001f2\u0007\u0010\u00ad\u0001\u001a\u00020\fH\u0002J\t\u0010®\u0001\u001a\u00020aH\u0016J\u0012\u0010¯\u0001\u001a\u00020a2\u0007\u0010°\u0001\u001a\u00020\u0010H\u0016J\u0011\u0010±\u0001\u001a\u00020a2\u0006\u0010\u000b\u001a\u00020\u0010H\u0016J\t\u0010²\u0001\u001a\u00020aH\u0016J\u0010\u0010³\u0001\u001a\u00020a2\u0007\u0010´\u0001\u001a\u00020>J\t\u0010µ\u0001\u001a\u00020aH\u0016J\t\u0010¶\u0001\u001a\u00020aH\u0016J\t\u0010·\u0001\u001a\u00020aH$J\u001b\u0010¸\u0001\u001a\u00020a2\u0007\u0010¹\u0001\u001a\u00020\u00102\u0007\u0010º\u0001\u001a\u00020\u0010H\u0016J\u0012\u0010»\u0001\u001a\u00020a2\u0007\u0010¼\u0001\u001a\u00020\u0010H$J\u001b\u0010½\u0001\u001a\u00020a2\u0007\u0010¾\u0001\u001a\u00020K2\u0007\u0010¿\u0001\u001a\u00020\u001fH\u0016J\t\u0010À\u0001\u001a\u00020aH\u0002J\t\u0010Á\u0001\u001a\u00020aH\u0002J\u0012\u0010Â\u0001\u001a\u00020a2\u0007\u0010Ã\u0001\u001a\u00020\u001fH\u0016J\t\u0010Ä\u0001\u001a\u00020aH\u0016J\u001b\u0010Å\u0001\u001a\u00020a2\u0007\u0010Æ\u0001\u001a\u00020\u001f2\u0007\u0010Ç\u0001\u001a\u00020\u0010H\u0016J\t\u0010È\u0001\u001a\u00020aH\u0002J\t\u0010É\u0001\u001a\u00020aH\u0002J\t\u0010Ê\u0001\u001a\u00020aH\u0016J\u0007\u0010Ë\u0001\u001a\u00020aJ\t\u0010Ì\u0001\u001a\u00020aH$J\u0007\u0010Í\u0001\u001a\u00020aJ\u0007\u0010Î\u0001\u001a\u00020aJ\t\u0010Ï\u0001\u001a\u00020aH\u0016J\u001b\u0010Ð\u0001\u001a\u00020a2\u0007\u0010Ñ\u0001\u001a\u00020\n2\u0007\u0010Ò\u0001\u001a\u00020\nH\u0002J\u0014\u0010Ó\u0001\u001a\u00020a2\t\u0010Ô\u0001\u001a\u0004\u0018\u00010#H\u0014J\u0013\u0010Õ\u0001\u001a\u00020a2\b\u0010Ö\u0001\u001a\u00030\u0093\u0001H\u0016R\u0014\u0010\t\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u000b\u001a\u00020\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\r\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u000f\u001a\u00020\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0011\u001a\u00020\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0012\u001a\u00020\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0013\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0014\u001a\u00020\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u00020\u00108\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0016\u001a\u00020\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0017\u001a\u00020\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0018\u001a\u00020\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0019\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u0010\u0010\u001d\u001a\u00020\u00108\u0006X\u0087D¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010!\u001a\u00020\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\"\u001a\u0004\u0018\u00010#X\u0082\u000e¢\u0006\u0002\n\u0000R\u0019\u0010$\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070%¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0010\u0010(\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010)\u001a\u00020*8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010+\u001a\u00020\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u001a\u0010,\u001a\n\u0012\u0004\u0012\u00020.\u0018\u00010-8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010/\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u00102\u001a\u00020\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u00104\u001a\u00020\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00107\u001a\u0004\u0018\u000108X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010=\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010>0%X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010?\u001a\u0004\u0018\u00010@X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010B\u001a\u00020\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010C\u001a\u00020\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0010\u0010D\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010E\u001a\u00020\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010F\u001a\u00020\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010G\u001a\u00020\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010H\u001a\u00020\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u000e\u0010I\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010J\u001a\u00020K8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010L\u001a\u00020K8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010M\u001a\u00020\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0010\u0010N\u001a\u0004\u0018\u000108X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010O\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010P\u001a\u00020\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010Q\u001a\u00020\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010R\u001a\u00020K8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010S\u001a\u00020\u001f8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010T\u001a\u00020\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010U\u001a\u00020\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u000e\u0010V\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010W\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010X\u001a\u00020Y8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010Z\u001a\u00020\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u000e\u0010[\u001a\u00020KX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\\\u001a\u00020]8F¢\u0006\u0006\u001a\u0004\b^\u0010_¨\u0006×\u0001"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/sport/BaseRunPImpl;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/zjwh/android_wh_physicalfitness/mvi/sport/BaseRunContract$IView;", "Lcom/zjwh/android_wh_physicalfitness/common/BasePImpl;", "Lcom/zjwh/android_wh_physicalfitness/mvi/sport/BaseRunContract$IPresenter;", "Lcom/zjwh/android_wh_physicalfitness/listener/RunLocationCallback;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "alipayUuid", "", "checkStatus", "", "curLocation", "Lcom/zjwh/sw/map/entity/SWLatLng;", "faceCheckState", "", "faceVerifyType", "failureReason", "imageUrL", "isFinish", "isFivePointUnValid", "isLock", "isManualPause", "isPause", "isSessionIdPause", "()Z", "setSessionIdPause", "(Z)V", "isShowSearchGps", "lastConsumptionTime", "", "lastPaceGoalDisplayUpdateTime", "mAssesPass", "mBean", "Lcom/zjwh/android_wh_physicalfitness/entity/GetDrawChanceBean;", "mContext", "Ljava/lang/ref/WeakReference;", "getMContext", "()Ljava/lang/ref/WeakReference;", "mCurLocation", "mDbManager", "Lorg/xutils/DbManager;", "mDisEnough", "mFivePoints", "", "Lcom/zjwh/android_wh_physicalfitness/entity/database/FivePoint;", "mFivePointsStr", "mHasFeedback", "mInArea", "mIsLocOpen", "mIsReAlive", "mIsReStart", "mIsServiceBind", "mIsVisible", "mLastLocation", "Lcom/zjwh/android_wh_physicalfitness/entity/database/MyLocation;", "mLastPaceStr", "mLastRunningNotificationUpdate", "mLastSetCenterTime", "mLastSpeedState", "mLocService", "Lcom/zjwh/android_wh_physicalfitness/service/RunLocationService;", "mLocationConn", "Landroid/content/ServiceConnection;", "mNeedSend", "mOnUpload", "mPassEnough", "mRunec", "mSatelliteRemindTime", "mSelDistance", "mSelMinRunTime", "mServiceType", "mSignalLevel", "mSpeedBottom", "", "mSpeedTop", "mSportType", "mStartPoint", "mStartPointStr", "mStepBottom", "mStepTop", "mTotalDis", "mTotalTime", "mUId", "mUnId", "mUploadCount", "mValidLatLng", "runDataEntity", "Lcom/zjwh/android_wh_physicalfitness/entity/rundata/RunDataEntity;", "serverCheckStatus", "totalConsumptionKcal", "uploadEntity", "Lcom/zjwh/android_wh_physicalfitness/entity/UploadFormatEntity;", "getUploadEntity", "()Lcom/zjwh/android_wh_physicalfitness/entity/UploadFormatEntity;", "bindLocService", "", "changeInArea", "inArea", "changeLock", "lock", "changePause", "changeSignal", "level", "createTipDialog", "Lcom/zjwh/android_wh_physicalfitness/entity/BlurDialogMsg;", "dismissTipShow", "distanceChanged", "distance", "isForce", "drawOldLocus", "emitSenseData", "finish", "finishSport", "needUpload", "getContext", "getEmitSenseData", "getFaceRecord", "getFaceState", "getFastestPaceMinPerKmFromStoredPoints", "()Ljava/lang/Double;", "getRunFaceCheckConfigDTO", "Lcom/zjwh/android_wh_physicalfitness/entity/RunFaceCheckConfigDTO;", "getRunLocationService", "getSaveSportRecord", "params", "Lokhttp3/RequestBody;", "getSportRecord", "getSportType", "getUploadObsError", "errorMessage", "errorCode", "startTime", "giveUpSportRecord", "gtCheckFailed", "initBroadcast", "Landroid/content/BroadcastReceiver;", "initExtra", "bundle", "Landroid/os/Bundle;", "isSportTimeComplete", "latLngChanged", "location", "locDataChanged", "latLng", HiAnalyticsConstant.HaKey.BI_KEY_DIRECTION, "", "onConfigurationChanged", "onDestroy", "onPause", "onResume", "onSaveInstanceState", "outState", "onStop", "passFivePoint", "fivePointId", "isComplete", "passCount", "passPointAndBackType", f.C, f.D, "reBindLocService", "releaseResources", "removeSportRecord", "reportUMeng", "type", "requestFeedback", "requestStartTime", "satelliteChanged", "satelliteNum", "saveConsumptionSegment", "segmentStartSec", "totalKcal", "saveSportRecord", "setFaceCheckPause", "isFaceCheckPause", "setFaceState", "setLocIsOpen", "setRunLocationService", "locService", "setServiceValid", "setStartAndFivePoint", "showHandleNetworkTime", "showSpaceTip", "isOpenSpace", "showRebootTip", "showUploadFailed", "isNetworkDisConnected", "speedChanged", "speed", "avgStep", "startAlarm", "stopAlarm", "timeChanged", CrashHianalyticsData.TIME, "tipForceLocation", "tipPauseTime", "pauseTime", "showDialog", "tryUpdateRunningGoalProgress", "tryUpdateRunningNotification", "unbindLocService", "updateLastValidPoint", "uploadFailed", "uploadObs", "uploadRecord", "uploadScore", "uploadSing", "originalSign", Constant.MAP_KEY_UUID, "uploadSuccess", "bean", "zoomTo", "zoom", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBaseRunPImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseRunPImpl.kt\ncom/zjwh/android_wh_physicalfitness/mvi/sport/BaseRunPImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1698:1\n1#2:1699\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public abstract class BaseRunPImpl<T extends BaseRunContract.IView> extends BasePImpl<T> implements BaseRunContract.IPresenter, RunLocationCallback {

    @JvmField
    @Nullable
    public String alipayUuid;

    @JvmField
    public int checkStatus;

    @JvmField
    @Nullable
    public final SWLatLng curLocation;

    @JvmField
    public boolean faceCheckState;

    @JvmField
    public int faceVerifyType;

    @JvmField
    public int failureReason;

    @JvmField
    @Nullable
    public String imageUrL;

    @JvmField
    public boolean isFinish;

    @JvmField
    public final boolean isFivePointUnValid;

    @JvmField
    public boolean isLock;

    @JvmField
    public boolean isManualPause;

    @JvmField
    public boolean isPause;
    private boolean isSessionIdPause;

    @JvmField
    public final boolean isShowSearchGps;
    private long lastConsumptionTime;
    private long lastPaceGoalDisplayUpdateTime;

    @JvmField
    public boolean mAssesPass;

    @Nullable
    private GetDrawChanceBean mBean;

    @NotNull
    private final WeakReference<Context> mContext;

    @Nullable
    private SWLatLng mCurLocation;

    @JvmField
    @NotNull
    public DbManager mDbManager;

    @JvmField
    public boolean mDisEnough;

    @JvmField
    @Nullable
    public List<FivePoint> mFivePoints;

    @JvmField
    @Nullable
    public String mFivePointsStr;
    private boolean mHasFeedback;
    private boolean mInArea;

    @JvmField
    public boolean mIsLocOpen;
    private boolean mIsReAlive;

    @JvmField
    public boolean mIsReStart;
    private boolean mIsServiceBind;
    private boolean mIsVisible;

    @Nullable
    private MyLocation mLastLocation;

    @NotNull
    private String mLastPaceStr;
    private long mLastRunningNotificationUpdate;
    private long mLastSetCenterTime;
    private int mLastSpeedState;

    @NotNull
    private WeakReference<RunLocationService> mLocService;

    @Nullable
    private ServiceConnection mLocationConn;
    private boolean mNeedSend;

    @JvmField
    public boolean mOnUpload;

    @JvmField
    public boolean mPassEnough;

    @Nullable
    private String mRunec;
    private long mSatelliteRemindTime;

    @JvmField
    public int mSelDistance;

    @JvmField
    public int mSelMinRunTime;

    @JvmField
    public int mServiceType;
    private int mSignalLevel;

    @JvmField
    public double mSpeedBottom;

    @JvmField
    public double mSpeedTop;

    @JvmField
    public int mSportType;

    @Nullable
    private MyLocation mStartPoint;

    @JvmField
    @Nullable
    public String mStartPointStr;

    @JvmField
    public int mStepBottom;

    @JvmField
    public int mStepTop;

    @JvmField
    public double mTotalDis;

    @JvmField
    public long mTotalTime;

    @JvmField
    public int mUId;

    @JvmField
    public int mUnId;
    private int mUploadCount;

    @JvmField
    @Nullable
    public SWLatLng mValidLatLng;

    @JvmField
    @NotNull
    public RunDataEntity runDataEntity;

    @JvmField
    public boolean serverCheckStatus;
    private double totalConsumptionKcal;

    public BaseRunPImpl(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.mContext = new WeakReference<>(context);
        this.mLocService = new WeakReference<>(null);
        boolean z = true;
        this.mIsVisible = true;
        this.mInArea = true;
        this.mFivePoints = new ArrayList();
        this.mRunec = "";
        this.mSportType = 1;
        this.mLastPaceStr = "0'00\"";
        this.mUId = -1;
        this.runDataEntity = new RunDataEntity("0", "", "", "", "", "", "", "", "", "", false, 0L, null, "", 0);
        this.imageUrL = "";
        this.faceCheckState = true;
        this.faceVerifyType = 1;
        this.alipayUuid = "";
        this.isSessionIdPause = true;
        this.mLocationConn = new ServiceConnection(this) { // from class: com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunPImpl$mLocationConn$1
            final /* synthetic */ BaseRunPImpl<T> this$0;

            {
                this.this$0 = this;
            }

            @Override // android.content.ServiceConnection
            public void onServiceConnected(@NotNull ComponentName name, @NotNull IBinder service) {
                Object obj;
                Object obj2;
                boolean z2;
                MyLocation myLocation;
                boolean z3;
                Intrinsics.checkNotNullParameter(name, "name");
                Intrinsics.checkNotNullParameter(service, "service");
                if (!(service instanceof RunLocationService.LocBinder)) {
                    MobclickAgent.reportError(MyApplication.INSTANCE.getMInstance(), "服务异常，无法进行跑步！" + service.getClass());
                    obj = ((BasePImpl) this.this$0).mView;
                    if (obj != null) {
                        obj2 = ((BasePImpl) this.this$0).mView;
                        BaseRunContract.IView iView = (BaseRunContract.IView) obj2;
                        if (iView != null) {
                            iView.showExtraError();
                            return;
                        }
                        return;
                    }
                    return;
                }
                this.this$0.setRunLocationService(((RunLocationService.LocBinder) service).getThis$0());
                z2 = ((BaseRunPImpl) this.this$0).mIsReAlive;
                if (z2) {
                    RunLocationService runLocationService = this.this$0.getRunLocationService();
                    if (runLocationService != null) {
                        runLocationService.aliveStart(this.this$0.isPause, SportRecordManager.getInstance().getStartPoint() != null, this.this$0.mTotalTime);
                    }
                    Utils.errDataCollection(30099, SportRecordManager.getInstance().getUUID());
                }
                RunLocationService runLocationService2 = this.this$0.getRunLocationService();
                if (runLocationService2 != null) {
                    runLocationService2.registerCallback(this.this$0);
                }
                RunLocationService runLocationService3 = this.this$0.getRunLocationService();
                if (runLocationService3 != null) {
                    runLocationService3.startLocation();
                }
                myLocation = ((BaseRunPImpl) this.this$0).mStartPoint;
                if (myLocation != null) {
                    RunLocationService runLocationService4 = this.this$0.getRunLocationService();
                    Intrinsics.checkNotNull(runLocationService4);
                    runLocationService4.setValid();
                }
                BaseRunPImpl<T> baseRunPImpl = this.this$0;
                if (baseRunPImpl.mIsReStart) {
                    z3 = ((BaseRunPImpl) baseRunPImpl).mIsReAlive;
                    if (!z3) {
                        this.this$0.drawOldLocus();
                    }
                }
                ((BaseRunPImpl) this.this$0).mIsServiceBind = true;
                ((BaseRunPImpl) this.this$0).mIsReAlive = false;
                this.this$0.startAlarm();
            }

            @Override // android.content.ServiceConnection
            public void onServiceDisconnected(@NotNull ComponentName name) {
                Intrinsics.checkNotNullParameter(name, "name");
                if (this.this$0.getRunLocationService() != null) {
                    RunLocationService runLocationService = this.this$0.getRunLocationService();
                    Intrinsics.checkNotNull(runLocationService);
                    runLocationService.unRegisterCallback();
                }
                this.this$0.reBindLocService();
                this.this$0.reportUMeng(30007);
                this.this$0.reBindLocService();
            }
        };
        SportRecordManager.getInstance().onDestroy();
        DbManager db = Utils.getDb();
        Intrinsics.checkNotNullExpressionValue(db, "getDb(...)");
        this.mDbManager = db;
        this.mSpeedTop = com.zjwh.android_wh_physicalfitness.config.Constant.getSpeedTop();
        this.mSpeedBottom = com.zjwh.android_wh_physicalfitness.config.Constant.getSpeedBottom();
        RunRuleModel runRuleModel = CacheDataUtils.getRunRuleModel();
        UserInfo userInfo = UserManager.getInstance().getUserInfo();
        if (userInfo != null) {
            this.mUId = userInfo.getUid();
        } else {
            Utils.reportError("跑步获取用户信息异常");
        }
        this.mUnId = Utils.saveAndGetUnId();
        if (runRuleModel != null) {
            this.mSpeedTop = runRuleModel.getSpeedTop() > 0.0d ? runRuleModel.getSpeedTop() : com.zjwh.android_wh_physicalfitness.config.Constant.getSpeedTop();
            this.mSpeedBottom = runRuleModel.getSpeedBottom() > 0.0d ? runRuleModel.getSpeedBottom() : com.zjwh.android_wh_physicalfitness.config.Constant.getSpeedBottom();
            this.mStepTop = RangesKt.coerceAtLeast(runRuleModel.getStepTop(), 0);
            this.mStepBottom = RangesKt.coerceAtLeast(runRuleModel.getStepBottom(), 0);
        }
        List<FivePoint> list = this.mFivePoints;
        if (list != null) {
            Intrinsics.checkNotNull(list);
            if (list.size() != 0) {
                z = false;
            }
        }
        this.isFivePointUnValid = z;
        this.curLocation = this.mCurLocation;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void getEmitSenseData() {
        DeepKnowUtils.INSTANCE.emitSenseData(new Function2<String, Integer, Unit>(this) { // from class: com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunPImpl$getEmitSenseData$1
            final /* synthetic */ BaseRunPImpl<T> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
                this.this$0 = this;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(String str, Integer num) {
                invoke(str, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(@Nullable String str, int i) {
                com.zjwh.android_wh_physicalfitness.config.Constant constant = com.zjwh.android_wh_physicalfitness.config.Constant.INSTANCE;
                constant.setErrorCode(i);
                constant.setGeeToken(str);
                this.this$0.setSessionIdPause(false);
            }
        });
    }

    private final void getFaceRecord() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new BaseRunPImpl$getFaceRecord$1(this, null), 2, null);
    }

    private final Double getFastestPaceMinPerKmFromStoredPoints() {
        try {
            List<MyLocation> locationList = SportRecordManager.getInstance().getLocationList();
            Intrinsics.checkNotNull(locationList);
            return SequencesKt.minOrNull(SequencesKt.filter(SequencesKt.map(SequencesKt.filter(SequencesKt.filter(CollectionsKt.asSequence(locationList), new Function1<MyLocation, Boolean>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunPImpl$getFastestPaceMinPerKmFromStoredPoints$1
                @Override // kotlin.jvm.functions.Function1
                @NotNull
                public final Boolean invoke(MyLocation myLocation) {
                    return Boolean.valueOf(myLocation.getType() != -1);
                }
            }), new Function1<MyLocation, Boolean>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunPImpl$getFastestPaceMinPerKmFromStoredPoints$2
                @Override // kotlin.jvm.functions.Function1
                @NotNull
                public final Boolean invoke(MyLocation myLocation) {
                    return Boolean.valueOf(myLocation.getTotalTime() > 0 && myLocation.getTotalDis() > 0.0d);
                }
            }), new Function1<MyLocation, Double>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunPImpl$getFastestPaceMinPerKmFromStoredPoints$3
                @Override // kotlin.jvm.functions.Function1
                @NotNull
                public final Double invoke(MyLocation myLocation) {
                    return Double.valueOf(myLocation.getSpeed());
                }
            }), new Function1<Double, Boolean>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunPImpl$getFastestPaceMinPerKmFromStoredPoints$4
                @NotNull
                public final Boolean invoke(double d) {
                    return Boolean.valueOf(d > 0.0d && d <= 10000.0d);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Boolean invoke(Double d) {
                    return invoke(d.doubleValue());
                }
            }));
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void getSaveSportRecord(RequestBody params) {
        getFaceRecord();
        FlowKt.launchIn(CommonApiManager.INSTANCE.getSaveSportRecord(params, new HttpCallback<GetDrawChanceBean>(this) { // from class: com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunPImpl$getSaveSportRecord$1
            final /* synthetic */ BaseRunPImpl<T> this$0;

            {
                this.this$0 = this;
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
                Object obj;
                Object obj2;
                int i;
                Object obj3;
                Object obj4;
                Context context = this.this$0.getMContext().get();
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                if (((Activity) context).isFinishing()) {
                    return;
                }
                if (code == 10304) {
                    this.this$0.uploadSuccess(null);
                    obj3 = ((BasePImpl) this.this$0).mView;
                    if (obj3 != null) {
                        obj4 = ((BasePImpl) this.this$0).mView;
                        BaseRunContract.IView iView = (BaseRunContract.IView) obj4;
                        if (iView != null) {
                            iView.dismissUploadDialog();
                        }
                    }
                } else {
                    obj = ((BasePImpl) this.this$0).mView;
                    if (obj != null) {
                        obj2 = ((BasePImpl) this.this$0).mView;
                        BaseRunContract.IView iView2 = (BaseRunContract.IView) obj2;
                        if (iView2 != null) {
                            i = ((BaseRunPImpl) this.this$0).mUploadCount;
                            iView2.showUploadDialog(i > 1 ? 2 : 1);
                        }
                    }
                }
                if (Intrinsics.areEqual("验证签名失败", message)) {
                    BaseRunPImpl<T> baseRunPImpl = this.this$0;
                    String signRunRecord2 = HttpUtil.signRunRecord2(baseRunPImpl.getUploadEntity(), this.this$0.getUploadEntity().getSportType() == 3);
                    Intrinsics.checkNotNullExpressionValue(signRunRecord2, "signRunRecord2(...)");
                    String uuid = this.this$0.getUploadEntity().getUuid();
                    Intrinsics.checkNotNullExpressionValue(uuid, "getUuid(...)");
                    baseRunPImpl.uploadSing(signRunRecord2, uuid);
                }
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                Object obj;
                obj = ((BasePImpl) this.this$0).mView;
                if (obj == null) {
                    return;
                }
                this.this$0.mOnUpload = false;
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable GetDrawChanceBean result) {
                Object obj;
                GetDrawChanceBean getDrawChanceBean;
                GetDrawChanceBean getDrawChanceBean2;
                GetDrawChanceBean getDrawChanceBean3;
                Object obj2;
                Context context = this.this$0.getMContext().get();
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                if (((Activity) context).isFinishing()) {
                    return;
                }
                obj = ((BasePImpl) this.this$0).mView;
                if (obj != null) {
                    obj2 = ((BasePImpl) this.this$0).mView;
                    BaseRunContract.IView iView = (BaseRunContract.IView) obj2;
                    if (iView != null) {
                        iView.dismissUploadDialog();
                    }
                }
                if (result != null) {
                    BaseRunPImpl<T> baseRunPImpl = this.this$0;
                    ((BaseRunPImpl) baseRunPImpl).mBean = result;
                    getDrawChanceBean = ((BaseRunPImpl) baseRunPImpl).mBean;
                    Intrinsics.checkNotNull(getDrawChanceBean);
                    Log.d("日志", "室外rrid" + getDrawChanceBean.getRrid());
                    RunDataEntity runDataEntity = baseRunPImpl.runDataEntity;
                    getDrawChanceBean2 = ((BaseRunPImpl) baseRunPImpl).mBean;
                    runDataEntity.setRrid(String.valueOf(getDrawChanceBean2 != null ? Integer.valueOf(getDrawChanceBean2.getRrid()) : null));
                    RunDataUploadManger.INSTANCE.update(baseRunPImpl.runDataEntity);
                    MyRunningGoalStore myRunningGoalStore = MyRunningGoalStore.INSTANCE;
                    MyRunningGoalStore.RunType runTypeFromSportType = myRunningGoalStore.runTypeFromSportType(baseRunPImpl.mSportType);
                    if (runTypeFromSportType != null) {
                        myRunningGoalStore.clear(runTypeFromSportType);
                    }
                    RunBlueToothBean.deleteMsg(baseRunPImpl.mDbManager, SportRecordManager.getInstance().getTimestamp());
                    getDrawChanceBean3 = ((BaseRunPImpl) baseRunPImpl).mBean;
                    baseRunPImpl.uploadSuccess(getDrawChanceBean3);
                }
            }
        }), ViewModelKt.getViewModelScope(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void getUploadObsError(String errorMessage, String errorCode, long startTime, final RunDataEntity runDataEntity) {
        FlowKt.launchIn(CommonApiManager.INSTANCE.getUploadObsError(errorMessage, errorCode, startTime, runDataEntity, new HttpCallback<String>(this) { // from class: com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunPImpl$getUploadObsError$1
            final /* synthetic */ BaseRunPImpl<T> this$0;

            {
                this.this$0 = this;
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
                Object obj;
                Object obj2;
                int i;
                Context context = this.this$0.getMContext().get();
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                if (((Activity) context).isFinishing()) {
                    return;
                }
                if (code == 10304) {
                    this.this$0.uploadSuccess(null);
                    return;
                }
                obj = ((BasePImpl) this.this$0).mView;
                if (obj != null) {
                    obj2 = ((BasePImpl) this.this$0).mView;
                    BaseRunContract.IView iView = (BaseRunContract.IView) obj2;
                    if (iView != null) {
                        i = ((BaseRunPImpl) this.this$0).mUploadCount;
                        iView.showUploadDialog(i > 1 ? 2 : 1);
                    }
                }
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                Object obj;
                Object obj2;
                obj = ((BasePImpl) this.this$0).mView;
                if (obj == null) {
                    return;
                }
                obj2 = ((BasePImpl) this.this$0).mView;
                Intrinsics.checkNotNull(obj2);
                ((BaseRunContract.IView) obj2).dismissLoadingDialog();
                this.this$0.mOnUpload = false;
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable String result) {
                this.this$0.uploadFailed();
                runDataEntity.setUploadSuccess(true);
                RunDataUploadManger.INSTANCE.update(runDataEntity);
            }
        }), ViewModelKt.getViewModelScope(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized void reBindLocService() {
        try {
            if (!this.mIsReAlive && !this.isFinish) {
                unbindLocService();
                this.mIsReAlive = true;
                this.mIsReStart = true;
                bindLocService();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private final void requestStartTime() {
        FlowKt.launchIn(CommonApiManager.INSTANCE.getSystemTime(new HttpCallback<Long>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunPImpl$requestStartTime$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable Long result) {
                if (result != null) {
                    SportRecordManager.getInstance().updateStartTime(result.longValue());
                }
            }
        }), ViewModelKt.getViewModelScope(this));
    }

    private final void saveConsumptionSegment(long segmentStartSec, int totalKcal) {
        RunLocationService runLocationService;
        if (segmentStartSec < 0) {
            return;
        }
        long timestamp = SportRecordManager.getInstance().getTimestamp();
        if (timestamp == 0 || (runLocationService = getRunLocationService()) == null) {
            return;
        }
        runLocationService.recordConsumptionSegment(timestamp, segmentStartSec, 0, totalKcal);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startAlarm() {
        try {
            PendingIntent service = PendingIntent.getService(this.mContext.get(), 1, new Intent(this.mContext.get(), (Class<?>) RunLocationService.class), 67108864);
            Context context = this.mContext.get();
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
            PendingIntent service = PendingIntent.getService(this.mContext.get(), 1, new Intent(this.mContext.get(), (Class<?>) RunLocationService.class), 67108864);
            Context context = this.mContext.get();
            Object systemService = context != null ? context.getSystemService(NotificationCompat.CATEGORY_ALARM) : null;
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.AlarmManager");
            ((AlarmManager) systemService).cancel(service);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private final void tryUpdateRunningGoalProgress() {
        String lastGoalTitleLine;
        Pair<Integer, Integer> load;
        String formatSpeed;
        MyRunningGoalStore myRunningGoalStore = MyRunningGoalStore.INSTANCE;
        MyRunningGoalStore.RunType runTypeFromSportType = myRunningGoalStore.runTypeFromSportType(this.mSportType);
        if (runTypeFromSportType == null || (lastGoalTitleLine = myRunningGoalStore.getLastGoalTitleLine(runTypeFromSportType)) == null || (load = myRunningGoalStore.load(runTypeFromSportType)) == null) {
            return;
        }
        if (load.getFirst().intValue() != 3) {
            Integer computeGoalProgressPercent = myRunningGoalStore.computeGoalProgressPercent(runTypeFromSportType, this.mTotalDis, this.mTotalTime, this.totalConsumptionKcal);
            int intValue = computeGoalProgressPercent != null ? computeGoalProgressPercent.intValue() : 0;
            String computeRemainingDisplay = myRunningGoalStore.computeRemainingDisplay(runTypeFromSportType, this.mTotalDis, this.mTotalTime, (int) this.totalConsumptionKcal);
            BaseRunContract.IView iView = (BaseRunContract.IView) this.mView;
            if (iView != null) {
                iView.setRunningGoalDisplay(lastGoalTitleLine, intValue, null, null, computeRemainingDisplay);
                return;
            }
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        long j = this.lastPaceGoalDisplayUpdateTime;
        if (j == 0 || currentTimeMillis - j >= 10000) {
            this.lastPaceGoalDisplayUpdateTime = currentTimeMillis;
            double d = this.mTotalDis;
            String formatSpeed2 = d >= 10.0d ? Utils.formatSpeed((this.mTotalTime / 60.0d) / (d / 1000.0d)) : "--";
            Intrinsics.checkNotNull(formatSpeed2);
            Double fastestPaceMinPerKmFromStoredPoints = getFastestPaceMinPerKmFromStoredPoints();
            String str = (fastestPaceMinPerKmFromStoredPoints == null || (formatSpeed = Utils.formatSpeed(fastestPaceMinPerKmFromStoredPoints.doubleValue())) == null) ? "--" : formatSpeed;
            BaseRunContract.IView iView2 = (BaseRunContract.IView) this.mView;
            if (iView2 != null) {
                iView2.setRunningGoalDisplay(lastGoalTitleLine, 0, formatSpeed2, str, null);
            }
        }
    }

    private final void tryUpdateRunningNotification() {
        RunLocationService runLocationService;
        if (this.isPause || this.isFinish || (runLocationService = getRunLocationService()) == null) {
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - this.mLastRunningNotificationUpdate < 1000) {
            return;
        }
        this.mLastRunningNotificationUpdate = currentTimeMillis;
        String formatTime = Utils.formatTime(this.mTotalTime);
        String convertDouble3 = Utils.convertDouble3(Utils.convertKmDouble(this.mTotalDis));
        Intrinsics.checkNotNull(formatTime);
        Intrinsics.checkNotNull(convertDouble3);
        runLocationService.updateRunningNotification("校园跑", formatTime, convertDouble3, this.mLastPaceStr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void uploadSing(String originalSign, String uuid) {
        FlowKt.launchIn(CommonApiManager.INSTANCE.getUploadSing(originalSign, uuid, new HttpCallback<String>(this) { // from class: com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunPImpl$uploadSing$1
            final /* synthetic */ BaseRunPImpl<T> this$0;

            {
                this.this$0 = this;
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable String result) {
                ((BaseRunPImpl) this.this$0).mHasFeedback = true;
            }
        }), ViewModelKt.getViewModelScope(this));
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IPresenter
    public synchronized void bindLocService() {
        BaseRunContract.IView iView;
        try {
            unbindLocService();
            try {
                if (this.mLocationConn != null) {
                    Intent intent = new Intent(this.mContext.get(), (Class<?>) RunLocationService.class);
                    intent.putExtra("extra_service_type", this.mServiceType);
                    intent.putExtra("extra_service_restart", this.mIsReStart);
                    intent.putExtra(com.zjwh.android_wh_physicalfitness.config.Constant.EXTRA_START_POINT, this.mStartPointStr);
                    T t = this.mView;
                    if (t != 0 && (iView = (BaseRunContract.IView) t) != null) {
                        iView.bindLocService(intent, this.mLocationConn);
                    }
                    if (this.mIsReAlive) {
                        Utils.errDataCollection(30098, SportRecordManager.getInstance().getUUID());
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.RunLocationCallback
    public void changeInArea(boolean inArea) {
        T t;
        T t2;
        if (!inArea) {
            T t3 = this.mView;
            if (t3 != 0) {
                Intrinsics.checkNotNull(t3);
                ((BaseRunContract.IView) t3).vibratorPhone(2);
            }
            if (!this.isPause && !this.isManualPause && (t2 = this.mView) != 0) {
                Intrinsics.checkNotNull(t2);
                ((BaseRunContract.IView) t2).runPause();
                this.isManualPause = false;
            }
        } else if (this.isPause && !this.mInArea && !this.isManualPause && (t = this.mView) != 0) {
            Intrinsics.checkNotNull(t);
            ((BaseRunContract.IView) t).runPause();
        }
        T t4 = this.mView;
        if (t4 != 0) {
            Intrinsics.checkNotNull(t4);
            ((BaseRunContract.IView) t4).changeInArea(inArea, this.isManualPause);
        }
        this.mInArea = inArea;
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IPresenter
    public void changeLock(boolean lock) {
        this.isLock = lock;
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IPresenter
    public void changePause() {
        boolean z = !this.isPause;
        this.isPause = z;
        this.isManualPause = z;
        if (getRunLocationService() != null) {
            RunLocationService runLocationService = getRunLocationService();
            Intrinsics.checkNotNull(runLocationService);
            runLocationService.setPause(this.isPause);
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.RunLocationCallback
    public void changeSignal(int level) {
        BaseRunContract.IView iView;
        BaseRunContract.IView iView2;
        if (!this.mIsVisible || this.mSignalLevel == level) {
            return;
        }
        if (level == 1) {
            long currentTimeMillis = System.currentTimeMillis();
            long j = this.mSatelliteRemindTime;
            if (j > 0 && currentTimeMillis - j >= 60000) {
                ToastUtil.show(R.string.txt_gps_lose);
                this.mSatelliteRemindTime = currentTimeMillis;
            }
            T t = this.mView;
            if (t != 0 && (iView2 = (BaseRunContract.IView) t) != null) {
                iView2.setGps(R.string.txt_gps_bad2, R.drawable.run_gps_low);
            }
        } else {
            T t2 = this.mView;
            if (t2 != 0 && (iView = (BaseRunContract.IView) t2) != null) {
                iView.setGps(R.string.txt_gps_good, R.drawable.run_gps_high);
            }
        }
        this.mSignalLevel = level;
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IPresenter
    @Nullable
    public BlurDialogMsg createTipDialog() {
        return null;
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IPresenter
    public void dismissTipShow() {
        if (getRunLocationService() != null) {
            RunLocationService runLocationService = getRunLocationService();
            Intrinsics.checkNotNull(runLocationService);
            runLocationService.setTipDismiss();
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.RunLocationCallback
    public void distanceChanged(double distance, boolean isForce) {
        String str;
        BaseRunContract.IView iView;
        if (!this.isPause || isForce) {
            this.mTotalDis = distance;
            if (distance >= 10.0d) {
                double convertKmDouble = Utils.convertKmDouble(distance);
                str = Utils.convertDouble3(convertKmDouble);
                this.mDisEnough = convertKmDouble >= Utils.convertKmDouble((double) this.mSelDistance);
            } else {
                str = "0.00";
            }
            T t = this.mView;
            if (t != 0 && (iView = (BaseRunContract.IView) t) != null) {
                iView.setDistance(str);
            }
            tryUpdateRunningGoalProgress();
            tryUpdateRunningNotification();
        }
    }

    public boolean drawOldLocus() {
        T t;
        BaseRunContract.IView iView;
        if (!reportUMeng(30002) && this.mView != 0) {
            try {
                if (SportRecordManager.getInstance().isUnFinish()) {
                    this.mSelDistance = SportRecordManager.getInstance().getSelDistance();
                    this.mSelMinRunTime = SportRecordManager.getInstance().getSelMinRunTime();
                    List<MyLocation> locationList = SportRecordManager.getInstance().getLocationList();
                    AppExtendKt.log(this.mSportType + " 恢复跑步出现错误" + (locationList != null && locationList.size() > 0));
                    if (locationList != null && locationList.size() > 0) {
                        MyLocation myLocation = locationList.get(locationList.size() - 1);
                        Intrinsics.checkNotNullExpressionValue(myLocation, "get(...)");
                        MyLocation myLocation2 = myLocation;
                        double convertKmDouble = Utils.convertKmDouble(myLocation2.getTotalDis());
                        this.mTotalTime = myLocation2.getTotalTime();
                        T t2 = this.mView;
                        if (t2 != 0) {
                            Intrinsics.checkNotNull(t2);
                            ((BaseRunContract.IView) t2).setDistance(Utils.convertDouble3(convertKmDouble));
                        }
                        this.mDisEnough = myLocation2.getTotalDis() >= ((double) this.mSelDistance);
                        for (MyLocation myLocation3 : locationList) {
                            if (myLocation3.getType() != -1) {
                                SWLatLng sWLatLng = new SWLatLng(myLocation3.getgLat(), myLocation3.getgLng(), myLocation3.getLat(), myLocation3.getLng());
                                LineBean lineBean = new LineBean(sWLatLng, myLocation3.getType(), myLocation3.getSpeed(), myLocation3.getBdD());
                                if (myLocation3.getType() == 5 && (t = this.mView) != 0 && (iView = (BaseRunContract.IView) t) != null) {
                                    iView.setStartPoint(sWLatLng);
                                }
                                MyLocation myLocation4 = this.mLastLocation;
                                if (myLocation4 != null) {
                                    Intrinsics.checkNotNull(myLocation4);
                                    double d = myLocation4.getgLat();
                                    MyLocation myLocation5 = this.mLastLocation;
                                    Intrinsics.checkNotNull(myLocation5);
                                    double d2 = myLocation5.getgLng();
                                    MyLocation myLocation6 = this.mLastLocation;
                                    Intrinsics.checkNotNull(myLocation6);
                                    double lat = myLocation6.getLat();
                                    MyLocation myLocation7 = this.mLastLocation;
                                    Intrinsics.checkNotNull(myLocation7);
                                    SWLatLng sWLatLng2 = new SWLatLng(d, d2, lat, myLocation7.getLng());
                                    MyLocation myLocation8 = this.mLastLocation;
                                    Intrinsics.checkNotNull(myLocation8);
                                    int type = myLocation8.getType();
                                    MyLocation myLocation9 = this.mLastLocation;
                                    Intrinsics.checkNotNull(myLocation9);
                                    double speed = myLocation9.getSpeed();
                                    MyLocation myLocation10 = this.mLastLocation;
                                    Intrinsics.checkNotNull(myLocation10);
                                    LineBean lineBean2 = new LineBean(sWLatLng2, type, speed, myLocation10.getBdD());
                                    T t3 = this.mView;
                                    if (t3 != 0) {
                                        Intrinsics.checkNotNull(t3);
                                        ((BaseRunContract.IView) t3).drawLocus(lineBean2, lineBean);
                                    }
                                }
                                this.mLastLocation = myLocation3;
                            }
                        }
                        RunLocationService runLocationService = getRunLocationService();
                        if (runLocationService != null) {
                            runLocationService.setRecovery();
                        }
                        RunLocationService runLocationService2 = getRunLocationService();
                        if (runLocationService2 != null) {
                            runLocationService2.setValid();
                        }
                        Pair<Long, Integer> lastConsumptionStateBlocking = RunConsumptionRecorder.getLastConsumptionStateBlocking(MyApplication.INSTANCE.getMInstance(), SportRecordManager.getInstance().getTimestamp());
                        long longValue = lastConsumptionStateBlocking.component1().longValue();
                        int intValue = lastConsumptionStateBlocking.component2().intValue();
                        this.lastConsumptionTime = longValue;
                        this.totalConsumptionKcal = intValue;
                        BaseRunContract.IView iView2 = (BaseRunContract.IView) this.mView;
                        if (iView2 != null) {
                            iView2.setConsumption(intValue);
                        }
                        locationList.clear();
                    }
                    if (this.mSportType == 4) {
                        return true;
                    }
                    List<FivePoint> fivePoint = SportRecordManager.getInstance().getFivePoint();
                    AppExtendKt.log(this.mSportType + " 恢复跑步出现错误" + (locationList != null && locationList.size() > 0));
                    RunFaceCheckConfigDTO runFaceCheckConfigDTO = getRunFaceCheckConfigDTO();
                    boolean enable = runFaceCheckConfigDTO != null ? runFaceCheckConfigDTO.getEnable() : false;
                    if (enable) {
                        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new BaseRunPImpl$drawOldLocus$1(this, runFaceCheckConfigDTO, enable, null), 2, null);
                    } else {
                        this.checkStatus = 0;
                        BaseRunContract.IView iView3 = (BaseRunContract.IView) this.mView;
                        if (iView3 != null) {
                            iView3.setFaceVisible(this.faceCheckState);
                        }
                        AppExtendKt.log("恢复跑步 是否开启人脸验证" + enable + " 人脸验证状态" + this.faceCheckState + "  是否存在人脸验证" + this.checkStatus);
                    }
                    List<FivePoint> list = fivePoint;
                    if (list != null && !list.isEmpty()) {
                        List<FivePoint> list2 = this.mFivePoints;
                        Intrinsics.checkNotNull(list2);
                        list2.clear();
                        List<FivePoint> list3 = this.mFivePoints;
                        Intrinsics.checkNotNull(list3);
                        list3.addAll(fivePoint);
                        return true;
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
                SportLogUtils.getInstanceLog().writeLogToSDCard("恢复跑步出现错误");
                MobclickAgent.reportError(MyApplication.INSTANCE.getMInstance(), "恢复跑步出现错误 ==> " + GsonUtil.getInstance().toJson(e));
            }
            T t4 = this.mView;
            if (t4 != 0) {
                Intrinsics.checkNotNull(t4);
                ((BaseRunContract.IView) t4).showWarning();
            }
            AppExtendKt.log("恢复跑步出现错误");
        }
        return false;
    }

    public final void emitSenseData() {
        FlowKt.launchIn(CommonApiManager.INSTANCE.getSystemTime(new HttpCallback<Long>(this) { // from class: com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunPImpl$emitSenseData$1
            final /* synthetic */ BaseRunPImpl<T> this$0;

            {
                this.this$0 = this;
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
                this.this$0.uploadFailed();
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable Long result) {
                if (result != null) {
                    AppExtendKt.log("得到网络时间" + result);
                    long minutes = TimeUnit.MILLISECONDS.toMinutes(Math.abs(System.currentTimeMillis() - result.longValue()));
                    AppExtendKt.log("获取网络时间与本地时间时间差" + minutes);
                    if (minutes <= 5) {
                        this.this$0.uploadObs();
                    } else {
                        this.this$0.showHandleNetworkTime();
                    }
                }
            }
        }), ViewModelKt.getViewModelScope(this));
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IPresenter
    public void finish() {
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IPresenter
    public void finishSport(boolean needUpload) {
    }

    @Nullable
    public final Context getContext() {
        return this.mContext.get();
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IPresenter
    /* renamed from: getFaceState, reason: from getter */
    public boolean getFaceCheckState() {
        return this.faceCheckState;
    }

    @NotNull
    public final WeakReference<Context> getMContext() {
        return this.mContext;
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IPresenter
    @Nullable
    public RunFaceCheckConfigDTO getRunFaceCheckConfigDTO() {
        String runFaceCheckConfigDTO = SportRecordManager.getInstance().getRunFaceCheckConfigDTO();
        if (runFaceCheckConfigDTO == null || runFaceCheckConfigDTO.length() == 0) {
            return null;
        }
        return (RunFaceCheckConfigDTO) GsonUtil.getInstance().fromJson(runFaceCheckConfigDTO, RunFaceCheckConfigDTO.class);
    }

    @Nullable
    public final RunLocationService getRunLocationService() {
        return this.mLocService.get();
    }

    @Nullable
    public abstract String getSportRecord() throws Exception;

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IPresenter
    /* renamed from: getSportType, reason: from getter */
    public int getMSportType() {
        return this.mSportType;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00b2  */
    @org.jetbrains.annotations.NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.zjwh.android_wh_physicalfitness.entity.UploadFormatEntity getUploadEntity() {
        /*
            Method dump skipped, instructions count: 754
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunPImpl.getUploadEntity():com.zjwh.android_wh_physicalfitness.entity.UploadFormatEntity");
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IPresenter
    public void giveUpSportRecord() {
        removeSportRecord();
        if (this.mIsLocOpen) {
            unbindLocService();
        }
        ActivityStack.INSTANCE.returnToMain();
    }

    public abstract void gtCheckFailed();

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IPresenter
    @NotNull
    public BroadcastReceiver initBroadcast() {
        BaseRunContract.IView iView;
        T t = this.mView;
        if (t != 0 && (iView = (BaseRunContract.IView) t) != null) {
            iView.setMapPopView(false);
        }
        return new BroadcastReceiver(this) { // from class: com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunPImpl$initBroadcast$1
            final /* synthetic */ BaseRunPImpl<T> this$0;

            {
                this.this$0 = this;
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(@NotNull Context context, @NotNull Intent intent) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(intent, "intent");
                String action = intent.getAction();
                if (action == null) {
                    return;
                }
                if (Intrinsics.areEqual(action, "action_fix_service")) {
                    Utils.errDataCollection(30010, SportRecordManager.getInstance().getUUID());
                    this.this$0.reBindLocService();
                } else if (Intrinsics.areEqual(action, "action_location_send")) {
                    ((BaseRunPImpl) this.this$0).mNeedSend = intent.getBooleanExtra(com.zjwh.android_wh_physicalfitness.config.Constant.EXTRA_NEED_SEND, false);
                }
            }
        };
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IPresenter
    public void initExtra(@Nullable Bundle bundle) {
        if (bundle != null) {
            if (bundle.containsKey(com.zjwh.android_wh_physicalfitness.config.Constant.SAVE_TOTAL_TIME)) {
                this.mTotalTime = bundle.getLong(com.zjwh.android_wh_physicalfitness.config.Constant.SAVE_TOTAL_TIME);
            }
            if (bundle.containsKey(com.zjwh.android_wh_physicalfitness.config.Constant.SAVE_DIS_ENOUGH)) {
                this.mDisEnough = bundle.getBoolean(com.zjwh.android_wh_physicalfitness.config.Constant.SAVE_DIS_ENOUGH);
            }
            if (bundle.containsKey(com.zjwh.android_wh_physicalfitness.config.Constant.SAVE_PASS_ENOUGH)) {
                this.mPassEnough = bundle.getBoolean(com.zjwh.android_wh_physicalfitness.config.Constant.SAVE_PASS_ENOUGH);
            }
            if (bundle.containsKey(com.zjwh.android_wh_physicalfitness.config.Constant.SAVE_ASSES_PASS)) {
                this.mAssesPass = bundle.getBoolean(com.zjwh.android_wh_physicalfitness.config.Constant.SAVE_ASSES_PASS);
            }
            if (bundle.containsKey(com.zjwh.android_wh_physicalfitness.config.Constant.SAVE_RUNEC)) {
                this.mRunec = bundle.getString(com.zjwh.android_wh_physicalfitness.config.Constant.SAVE_RUNEC);
            }
            if (bundle.containsKey(MyKey.FACE_IMAGE_URL)) {
                this.imageUrL = bundle.getString(MyKey.FACE_IMAGE_URL);
            }
            if (bundle.containsKey(MyKey.FACE_CHECK_STATE)) {
                this.faceCheckState = bundle.getBoolean(MyKey.FACE_CHECK_STATE);
            }
            if (bundle.containsKey(MyKey.FACE_FAILURE_REASON)) {
                this.failureReason = bundle.getInt(MyKey.FACE_FAILURE_REASON, 0);
            }
            if (bundle.containsKey(MyKey.FACE_SERVER_CHECK_STATUS)) {
                this.serverCheckStatus = bundle.getBoolean(MyKey.FACE_SERVER_CHECK_STATUS);
            }
            if (bundle.containsKey(MyKey.FACE_VERIFY_TYPE)) {
                this.faceVerifyType = bundle.getInt(MyKey.FACE_VERIFY_TYPE, 1);
            }
            if (bundle.containsKey(MyKey.FACE_ALI_PAY_UUID)) {
                this.alipayUuid = bundle.getString(MyKey.FACE_ALI_PAY_UUID, "");
            }
        }
    }

    /* renamed from: isSessionIdPause, reason: from getter */
    public final boolean getIsSessionIdPause() {
        return this.isSessionIdPause;
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IPresenter
    public boolean isSportTimeComplete() {
        return this.mTotalTime >= ((long) com.zjwh.android_wh_physicalfitness.config.Constant.getMinRunTime());
    }

    /* JADX WARN: Code restructure failed: missing block: B:82:0x009d, code lost:
    
        if (r20.getType() == 9) goto L32;
     */
    @Override // com.zjwh.android_wh_physicalfitness.listener.RunLocationCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void latLngChanged(@org.jetbrains.annotations.Nullable com.zjwh.android_wh_physicalfitness.entity.database.MyLocation r20) {
        /*
            Method dump skipped, instructions count: 397
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunPImpl.latLngChanged(com.zjwh.android_wh_physicalfitness.entity.database.MyLocation):void");
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.LocationCallback
    public void locDataChanged(@Nullable SWLatLng latLng, float direction) {
        T t;
        if (latLng != null && latLng.getBLat() > 1.0d && latLng.getBLon() > 1.0d) {
            this.mCurLocation = latLng;
        }
        if (this.mCurLocation == null || (t = this.mView) == 0) {
            return;
        }
        Intrinsics.checkNotNull(t);
        BaseRunContract.IView iView = (BaseRunContract.IView) t;
        SWLatLng sWLatLng = this.mCurLocation;
        Intrinsics.checkNotNull(sWLatLng);
        double bLat = sWLatLng.getBLat();
        SWLatLng sWLatLng2 = this.mCurLocation;
        Intrinsics.checkNotNull(sWLatLng2);
        iView.setMyLocation(bLat, sWLatLng2.getBLon(), direction);
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IPresenter
    public void onConfigurationChanged() {
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BasePImpl, com.zjwh.android_wh_physicalfitness.common.IBasePresenter
    public void onDestroy() {
        super.onDestroy();
        stopAlarm();
        if (getRunLocationService() != null) {
            RunLocationService runLocationService = getRunLocationService();
            Intrinsics.checkNotNull(runLocationService);
            runLocationService.unRegisterCallback();
            releaseResources();
        }
        if (this.mIsLocOpen) {
            unbindLocService();
            this.mLocationConn = null;
        }
        SportRecordManager.getInstance().onDestroy();
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IPresenter
    public void onPause() {
        this.mIsVisible = false;
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IPresenter
    public void onResume() {
        this.mIsVisible = true;
        try {
            if (this.mIsLocOpen && !this.isFinish && !Utils.isServiceRunning(RunLocationService.ACTION_RUN_SERVICE)) {
                Utils.errDataCollection(30010, SportRecordManager.getInstance().getUUID());
                reBindLocService();
            }
            if (getRunLocationService() != null) {
                RunLocationService runLocationService = getRunLocationService();
                Intrinsics.checkNotNull(runLocationService);
                runLocationService.disableBackgroundLocation();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IPresenter
    public void onSaveInstanceState(@NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        outState.putLong(com.zjwh.android_wh_physicalfitness.config.Constant.SAVE_TOTAL_TIME, this.mTotalTime);
        outState.putBoolean(com.zjwh.android_wh_physicalfitness.config.Constant.SAVE_DIS_ENOUGH, this.mDisEnough);
        outState.putBoolean(com.zjwh.android_wh_physicalfitness.config.Constant.SAVE_PASS_ENOUGH, this.mPassEnough);
        outState.putBoolean(com.zjwh.android_wh_physicalfitness.config.Constant.SAVE_ASSES_PASS, this.mAssesPass);
        outState.putString(com.zjwh.android_wh_physicalfitness.config.Constant.SAVE_RUNEC, this.mRunec);
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IPresenter
    public void onStop() {
        if (getRunLocationService() != null) {
            RunLocationService runLocationService = getRunLocationService();
            Intrinsics.checkNotNull(runLocationService);
            runLocationService.enableBackgroundLocation();
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.RunLocationCallback
    public void passFivePoint(int fivePointId) {
    }

    public int passPointAndBackType(double lat, double lng) {
        return 0;
    }

    public final void releaseResources() {
        this.mLocService.clear();
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IPresenter
    public void removeSportRecord() {
        SPUtils.removeParam(MyKey.RUN_RESTART_COUNT);
        DbUtils.removeSportRecord(SportRecordManager.getInstance().getTimestamp());
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IPresenter
    public boolean reportUMeng(int type) {
        try {
            if (getRunLocationService() != null && Utils.isServiceRunning(RunLocationService.ACTION_RUN_SERVICE)) {
                return false;
            }
            Utils.errDataCollection(type, SportRecordManager.getInstance().getUUID());
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IPresenter
    public void requestFeedback() {
        if (this.mHasFeedback) {
            return;
        }
        try {
            List<MyLocation> locationList = SportRecordManager.getInstance().getLocationList();
            Intrinsics.checkNotNullExpressionValue(locationList, "getLocationList(...)");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(Constant.MAP_KEY_UUID, SportRecordManager.getInstance().getUUID());
            jSONObject.put("runData", GsonUtil.getInstance().toJson(locationList));
            FlowKt.launchIn(CommonApiManager.INSTANCE.getFeedBackRun(jSONObject, new HttpCallback<String>(this) { // from class: com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunPImpl$requestFeedback$1
                final /* synthetic */ BaseRunPImpl<T> this$0;

                {
                    this.this$0 = this;
                }

                @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
                public void onError(int code, @Nullable String message, @Nullable String data) {
                }

                @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
                public void onFinished() {
                }

                @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
                public void onSuccess(@Nullable String result) {
                    ((BaseRunPImpl) this.this$0).mHasFeedback = true;
                }
            }), ViewModelKt.getViewModelScope(this));
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.RunLocationCallback
    public void satelliteChanged(int satelliteNum) {
        if (this.mNeedSend) {
            Intent intent = new Intent("action_location");
            intent.putExtra(com.zjwh.android_wh_physicalfitness.config.Constant.EXTRA_SATELLITE, satelliteNum);
            LocalBroadcastManager.getInstance(MyApplication.INSTANCE.getMInstance()).sendBroadcast(intent);
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IPresenter
    public void saveSportRecord() {
        if (this.mOnUpload) {
            return;
        }
        if (!Utils.isNetworkConnected(this.mContext.get())) {
            showUploadFailed(true);
            return;
        }
        try {
            if (SportRecordManager.getInstance().isNotUpload()) {
                uploadScore();
            } else {
                uploadFailed();
            }
        } catch (Exception e) {
            e.printStackTrace();
            uploadFailed();
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IPresenter
    public void setFaceCheckPause(boolean isFaceCheckPause) {
        if (getRunLocationService() != null) {
            RunLocationService runLocationService = getRunLocationService();
            Intrinsics.checkNotNull(runLocationService);
            runLocationService.setFaceCheckPause(isFaceCheckPause);
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IPresenter
    public void setFaceState(boolean checkStatus) {
        this.faceCheckState = checkStatus;
        this.checkStatus = checkStatus ? 1 : 2;
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IPresenter
    public void setLocIsOpen() {
        this.mIsLocOpen = true;
    }

    public final void setRunLocationService(@NotNull RunLocationService locService) {
        Intrinsics.checkNotNullParameter(locService, "locService");
        this.mLocService = new WeakReference<>(locService);
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IPresenter
    public void setServiceValid() {
        if (getRunLocationService() != null) {
            RunLocationService runLocationService = getRunLocationService();
            Intrinsics.checkNotNull(runLocationService);
            runLocationService.setValid();
        }
    }

    public final void setSessionIdPause(boolean z) {
        this.isSessionIdPause = z;
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IPresenter
    public void setStartAndFivePoint() {
        BaseRunContract.IView iView;
        BaseRunContract.IView iView2;
        BaseRunContract.IView iView3;
        requestStartTime();
        AppDiagLogStore appDiagLogStore = AppDiagLogStore.INSTANCE;
        MyApplication.Companion companion = MyApplication.INSTANCE;
        appDiagLogStore.appendTextLine(companion.getMInstance(), "开始跑步——设置起点" + this.mStartPoint);
        MyLocation myLocation = (MyLocation) GsonUtil.getInstance().fromJson(this.mStartPointStr, MyLocation.class);
        this.mStartPoint = myLocation;
        if (myLocation == null) {
            AppExtendKt.log("起点错误");
            appDiagLogStore.appendTextLine(companion.getMInstance(), "起点错误" + this.mStartPoint);
            T t = this.mView;
            if (t == 0 || (iView3 = (BaseRunContract.IView) t) == null) {
                return;
            }
            iView3.showWarning();
            return;
        }
        Intrinsics.checkNotNull(myLocation);
        double d = myLocation.getgLat();
        MyLocation myLocation2 = this.mStartPoint;
        Intrinsics.checkNotNull(myLocation2);
        double d2 = myLocation2.getgLng();
        MyLocation myLocation3 = this.mStartPoint;
        Intrinsics.checkNotNull(myLocation3);
        double lat = myLocation3.getLat();
        MyLocation myLocation4 = this.mStartPoint;
        Intrinsics.checkNotNull(myLocation4);
        SWLatLng sWLatLng = new SWLatLng(d, d2, lat, myLocation4.getLng());
        T t2 = this.mView;
        if (t2 != 0 && (iView2 = (BaseRunContract.IView) t2) != null) {
            iView2.setStartPoint(sWLatLng);
        }
        SportRecordManager sportRecordManager = SportRecordManager.getInstance();
        MyLocation myLocation5 = this.mStartPoint;
        sportRecordManager.setStartAlt(myLocation5 != null ? myLocation5.getBdA() : 0.0d);
        this.lastConsumptionTime = 0L;
        this.totalConsumptionKcal = 0.0d;
        this.lastPaceGoalDisplayUpdateTime = 0L;
        BaseRunContract.IView iView4 = (BaseRunContract.IView) this.mView;
        boolean z = false;
        if (iView4 != null) {
            iView4.setConsumption(0);
        }
        MyRunningGoalStore myRunningGoalStore = MyRunningGoalStore.INSTANCE;
        MyRunningGoalStore.RunType runTypeFromSportType = myRunningGoalStore.runTypeFromSportType(this.mSportType);
        String lastGoalTitleLine = runTypeFromSportType != null ? myRunningGoalStore.getLastGoalTitleLine(runTypeFromSportType) : null;
        Pair<Integer, Integer> load = runTypeFromSportType != null ? myRunningGoalStore.load(runTypeFromSportType) : null;
        if (load != null && load.getFirst().intValue() == 3) {
            z = true;
        }
        T t3 = this.mView;
        if (t3 != 0) {
            if (z) {
                BaseRunContract.IView iView5 = (BaseRunContract.IView) t3;
                if (iView5 != null) {
                    iView5.setRunningGoalDisplay(lastGoalTitleLine, 0, "--", "--", null);
                }
            } else {
                String computeRemainingDisplay = runTypeFromSportType != null ? myRunningGoalStore.computeRemainingDisplay(runTypeFromSportType, 0.0d, 0L, (int) this.totalConsumptionKcal) : null;
                BaseRunContract.IView iView6 = (BaseRunContract.IView) this.mView;
                if (iView6 != null) {
                    iView6.setRunningGoalDisplay(lastGoalTitleLine, 0, null, null, computeRemainingDisplay);
                }
            }
        }
        long timestamp = SportRecordManager.getInstance().getTimestamp();
        MyLocation myLocation6 = this.mStartPoint;
        if (myLocation6 != null) {
            myLocation6.setFlag(timestamp);
        }
        try {
            Utils.getDb().saveBindingId(this.mStartPoint);
        } catch (DbException e) {
            e.printStackTrace();
        }
        AppDiagLogStore appDiagLogStore2 = AppDiagLogStore.INSTANCE;
        MyApplication.Companion companion2 = MyApplication.INSTANCE;
        appDiagLogStore2.appendTextLine(companion2.getMInstance(), "查看五个点" + this.mFivePointsStr);
        if (TextUtils.isEmpty(this.mFivePointsStr)) {
            appDiagLogStore2.appendTextLine(companion2.getMInstance(), "传递的五个点为空 " + this.mFivePoints);
        } else {
            List<FivePoint> asMutableList = TypeIntrinsics.asMutableList(GsonUtil.getInstance().fromJson(this.mFivePointsStr, new TypeToken<List<? extends FivePoint>>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunPImpl$setStartAndFivePoint$1
            }.getType()));
            this.mFivePoints = asMutableList;
            T t4 = this.mView;
            if (t4 != 0 && (iView = (BaseRunContract.IView) t4) != null) {
                iView.setFivePoint(asMutableList, sWLatLng);
            }
            try {
                List<FivePoint> list = this.mFivePoints;
                Intrinsics.checkNotNull(list);
                Iterator<FivePoint> it = list.iterator();
                while (it.hasNext()) {
                    it.next().setFlag(timestamp);
                }
                AppDiagLogStore.INSTANCE.appendTextLine(MyApplication.INSTANCE.getMInstance(), "存入五个点" + this.mFivePoints);
                Utils.getDb().saveBindingId(this.mFivePoints);
            } catch (DbException e2) {
                AppDiagLogStore.INSTANCE.appendTextLine(MyApplication.INSTANCE.getMInstance(), "存入五个点失败 " + e2.getLocalizedMessage());
                e2.printStackTrace();
            }
        }
        if (getRunLocationService() != null) {
            RunLocationService runLocationService = getRunLocationService();
            Intrinsics.checkNotNull(runLocationService);
            runLocationService.setValid();
        }
    }

    public abstract void showHandleNetworkTime();

    @Override // com.zjwh.android_wh_physicalfitness.listener.RunLocationCallback
    public void showSpaceTip(boolean isOpenSpace, boolean showRebootTip) {
        T t = this.mView;
        if (t != 0) {
            Intrinsics.checkNotNull(t);
            ((BaseRunContract.IView) t).showSpaceTip(isOpenSpace, showRebootTip);
        }
    }

    public abstract void showUploadFailed(boolean isNetworkDisConnected);

    /* JADX WARN: Removed duplicated region for block: B:13:0x0039  */
    @Override // com.zjwh.android_wh_physicalfitness.listener.RunLocationCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void speedChanged(double r8, long r10) {
        /*
            r7 = this;
            boolean r0 = r7.isPause
            if (r0 != 0) goto L68
            r0 = 4643000109586448384(0x406f400000000000, double:250.0)
            int r0 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            if (r0 >= 0) goto L17
            java.lang.String r0 = com.zjwh.android_wh_physicalfitness.utils.Utils.formatSpeed(r8)
            java.lang.String r1 = "formatSpeed(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            goto L19
        L17:
            java.lang.String r0 = "0'00\""
        L19:
            r7.mLastPaceStr = r0
            double r1 = r7.mSpeedTop
            r3 = 0
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            r4 = 1
            r5 = 2
            r6 = 0
            if (r3 <= 0) goto L34
            int r1 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
            if (r1 >= 0) goto L2c
            r8 = r5
            goto L35
        L2c:
            double r1 = r7.mSpeedBottom
            int r8 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
            if (r8 <= 0) goto L34
            r8 = r4
            goto L35
        L34:
            r8 = r6
        L35:
            int r9 = r7.mStepTop
            if (r9 <= 0) goto L4a
            int r1 = r7.mStepBottom
            long r1 = (long) r1
            int r1 = (r10 > r1 ? 1 : (r10 == r1 ? 0 : -1))
            if (r1 >= 0) goto L41
            goto L49
        L41:
            long r1 = (long) r9
            int r9 = (r10 > r1 ? 1 : (r10 == r1 ? 0 : -1))
            if (r9 <= 0) goto L48
            r4 = r5
            goto L49
        L48:
            r4 = r6
        L49:
            r6 = r4
        L4a:
            r7.mLastSpeedState = r8
            T r9 = r7.mView
            if (r9 == 0) goto L57
            com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract$IView r9 = (com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IView) r9
            if (r9 == 0) goto L57
            r9.setSpeed(r0, r8)
        L57:
            T r8 = r7.mView
            if (r8 == 0) goto L62
            com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract$IView r8 = (com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IView) r8
            if (r8 == 0) goto L62
            r8.setAvgStep(r10, r6)
        L62:
            r7.tryUpdateRunningGoalProgress()
            r7.tryUpdateRunningNotification()
        L68:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunPImpl.speedChanged(double, long):void");
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.LocationWithTimeCallback
    public void timeChanged(long time) {
        BaseRunContract.IView iView;
        this.mTotalTime = time;
        T t = this.mView;
        if (t != 0 && (iView = (BaseRunContract.IView) t) != null) {
            iView.setTime(Utils.formatTime(time));
        }
        while (true) {
            long j = 10;
            if (time < this.lastConsumptionTime + j) {
                tryUpdateRunningGoalProgress();
                tryUpdateRunningNotification();
                return;
            }
            double instantKcalForSegment = this.totalConsumptionKcal + RunConsumptionUtil.instantKcalForSegment(this.mTotalTime, this.mTotalDis, 10);
            this.totalConsumptionKcal = instantKcalForSegment;
            long j2 = this.lastConsumptionTime;
            this.lastConsumptionTime = j + j2;
            saveConsumptionSegment(j2, (int) instantKcalForSegment);
            BaseRunContract.IView iView2 = (BaseRunContract.IView) this.mView;
            if (iView2 != null) {
                iView2.setConsumption((int) this.totalConsumptionKcal);
            }
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.RunLocationCallback
    public void tipForceLocation() {
        T t = this.mView;
        if (t != 0) {
            Intrinsics.checkNotNull(t);
            ((BaseRunContract.IView) t).vibratorPhone(2);
        }
        T t2 = this.mView;
        if (t2 != 0) {
            Intrinsics.checkNotNull(t2);
            ((BaseRunContract.IView) t2).showTipDialog("后台冻结提示", "定位服务可能被手机系统后台冻结，本次跑步请亮屏进行！");
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.RunLocationCallback
    public void tipPauseTime(long pauseTime, boolean showDialog) {
        BaseRunContract.IView iView;
        long j = 60;
        long j2 = pauseTime / j;
        long j3 = pauseTime % j;
        StringBuilder sb = new StringBuilder();
        if (j2 > 0) {
            sb.append(j2);
            sb.append("分");
        }
        if (j3 > 0) {
            sb.append(j3);
            sb.append("秒");
        }
        Context context = this.mContext.get();
        String string = context != null ? context.getString(R.string.sport_run_pause, sb.toString()) : null;
        if (pauseTime == 0) {
            string = "暂停时间已达到" + ((Object) sb) + "，系统将自动结束跑步并计算成绩";
            finishSport(false);
            showDialog = true;
        }
        T t = this.mView;
        if (t == 0 || (iView = (BaseRunContract.IView) t) == null) {
            return;
        }
        iView.showPauseTimeTip(string, showDialog);
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IPresenter
    public synchronized void unbindLocService() {
        BaseRunContract.IView iView;
        try {
            try {
                ServiceConnection serviceConnection = this.mLocationConn;
                if (serviceConnection != null && this.mIsServiceBind && this.mIsLocOpen) {
                    T t = this.mView;
                    if (t != 0 && (iView = (BaseRunContract.IView) t) != null) {
                        iView.unbindLocService(serviceConnection);
                    }
                    releaseResources();
                    this.mIsServiceBind = false;
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void updateLastValidPoint() throws DbException {
        MyLocation location = SportRecordManager.getInstance().getLocation(-1, true);
        if (location != null) {
            location.setType(6);
            this.mDbManager.update(location, new String[0]);
            double totalDis = location.getTotalDis();
            double d = this.mTotalDis;
            if (totalDis == d || d == 0.0d) {
                return;
            }
            MyLocation myLocation = new MyLocation();
            myLocation.setLng(location.getLng());
            myLocation.setLat(location.getLat());
            myLocation.setGainTime(location.getGainTime());
            myLocation.setType(-1);
            myLocation.setAvgSpeed(location.getAvgSpeed());
            myLocation.setSpeed(location.getSpeed());
            myLocation.setLocType(location.getLocType());
            myLocation.setRadius(location.getRadius());
            myLocation.setTotalTime(this.mTotalTime);
            myLocation.setTotalDis(this.mTotalDis);
            myLocation.setFlag(location.getFlag());
            myLocation.setCount(-999);
            myLocation.setBdA(location.getBdA());
            myLocation.setBdD(location.getBdD());
            myLocation.setBdG(location.getBdG());
            myLocation.setBdS(location.getBdS());
            myLocation.setState(location.getState());
            myLocation.setStepDistance(location.getStepDistance());
            myLocation.setgLng(location.getgLng());
            myLocation.setgLat(location.getgLat());
            myLocation.setValidTime(this.mTotalTime);
            myLocation.setValidDis(this.mTotalDis);
            myLocation.setQueueNum(location.getQueueNum());
            myLocation.setRa(location.getRa());
            myLocation.setIm(location.getIm());
            myLocation.setLocationId(location.getLocationId());
            myLocation.setCoorType(location.getCoorType());
            myLocation.setMp(location.getMp());
            myLocation.setDtr(location.getDtr());
            this.mDbManager.saveBindingId(myLocation);
        }
    }

    public abstract void uploadFailed();

    public final void uploadObs() {
        RunDataUploadManger.INSTANCE.uploadUUID(DateUtil.INSTANCE.dateFormat(DateUtil.FORMAT_TYPE_YMDH, getUploadEntity().getStartTime()), this.runDataEntity, new Function1<String, Unit>(this) { // from class: com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunPImpl$uploadObs$1
            final /* synthetic */ BaseRunPImpl<T> this$0;

            @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002*\u0004\u0018\u00010\u0003*\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/zjwh/android_wh_physicalfitness/mvi/sport/BaseRunContract$IView;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
            @DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunPImpl$uploadObs$1$1", f = "BaseRunPImpl.kt", i = {}, l = {1440}, m = "invokeSuspend", n = {}, s = {})
            /* renamed from: com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunPImpl$uploadObs$1$1, reason: invalid class name */
            public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                final /* synthetic */ Ref.LongRef $countTime;
                int label;
                final /* synthetic */ BaseRunPImpl<T> this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(BaseRunPImpl<T> baseRunPImpl, Ref.LongRef longRef, Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                    this.this$0 = baseRunPImpl;
                    this.$countTime = longRef;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                    return new AnonymousClass1(this.this$0, this.$countTime, continuation);
                }

                /* JADX WARN: Removed duplicated region for block: B:13:0x006a  */
                /* JADX WARN: Removed duplicated region for block: B:15:0x0063  */
                /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
                /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0056 -> B:5:0x0059). Please report as a decompilation issue!!! */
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
                        goto L59
                    Lf:
                        java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                        java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                        r8.<init>(r0)
                        throw r8
                    L17:
                        kotlin.ResultKt.throwOnFailure(r8)
                    L1a:
                        com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunPImpl<T> r8 = r7.this$0
                        boolean r8 = r8.getIsSessionIdPause()
                        java.lang.String r1 = "日志"
                        if (r8 == 0) goto L6a
                        com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunPImpl<T> r8 = r7.this$0
                        boolean r8 = r8.getIsSessionIdPause()
                        kotlin.jvm.internal.Ref$LongRef r3 = r7.$countTime
                        long r3 = r3.element
                        java.lang.StringBuilder r5 = new java.lang.StringBuilder
                        r5.<init>()
                        r5.append(r8)
                        java.lang.String r8 = " SessionId 没有回"
                        r5.append(r8)
                        r5.append(r3)
                        java.lang.String r8 = r5.toString()
                        com.zjwh.android_wh_physicalfitness.utils.log.Log.d(r1, r8)
                        kotlin.jvm.internal.Ref$LongRef r8 = r7.$countTime
                        long r3 = r8.element
                        r5 = 1
                        long r3 = r3 + r5
                        r8.element = r3
                        r7.label = r2
                        r3 = 200(0xc8, double:9.9E-322)
                        java.lang.Object r8 = kotlinx.coroutines.DelayKt.delay(r3, r7)
                        if (r8 != r0) goto L59
                        return r0
                    L59:
                        kotlin.jvm.internal.Ref$LongRef r8 = r7.$countTime
                        long r3 = r8.element
                        r5 = 100
                        int r8 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                        if (r8 != 0) goto L1a
                        com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunPImpl<T> r8 = r7.this$0
                        r1 = 0
                        r8.setSessionIdPause(r1)
                        goto L1a
                    L6a:
                        kotlin.jvm.internal.Ref$LongRef r8 = r7.$countTime
                        long r2 = r8.element
                        java.lang.StringBuilder r8 = new java.lang.StringBuilder
                        r8.<init>()
                        java.lang.String r0 = "SessionId 回来了"
                        r8.append(r0)
                        r8.append(r2)
                        java.lang.String r8 = r8.toString()
                        com.zjwh.android_wh_physicalfitness.utils.log.Log.d(r1, r8)
                        com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunPImpl<T> r8 = r7.this$0
                        r8.uploadRecord()
                        kotlin.Unit r8 = kotlin.Unit.INSTANCE
                        return r8
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunPImpl$uploadObs$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
                }

                @Override // kotlin.jvm.functions.Function2
                @Nullable
                public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
                    return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
                this.this$0 = this;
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
                this.this$0.getEmitSenseData();
                BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this.this$0), null, null, new AnonymousClass1(this.this$0, longRef, null), 3, null);
            }
        }, new Function1<HttpResult.Error, Unit>(this) { // from class: com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunPImpl$uploadObs$2
            final /* synthetic */ BaseRunPImpl<T> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
                this.this$0 = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(HttpResult.Error error) {
                invoke2(error);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull HttpResult.Error it) {
                Intrinsics.checkNotNullParameter(it, "it");
                BaseRunPImpl<T> baseRunPImpl = this.this$0;
                String message = it.getException().getMessage();
                if (message == null) {
                    message = "";
                }
                baseRunPImpl.getUploadObsError(message, String.valueOf(it.getErrorCode()), this.this$0.getUploadEntity().getStartTime(), this.this$0.runDataEntity);
            }
        });
    }

    public final void uploadRecord() {
        Log.d("日志", "----跑步=====BaseRunPImpl-00000000000");
        MyRunningGoalStore myRunningGoalStore = MyRunningGoalStore.INSTANCE;
        MyRunningGoalStore.RunType runTypeFromSportType = myRunningGoalStore.runTypeFromSportType(this.mSportType);
        if (runTypeFromSportType != null) {
            myRunningGoalStore.clear(runTypeFromSportType);
        }
        new SafeAsyncTask<RequestBody>(this) { // from class: com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunPImpl$uploadRecord$2
            final /* synthetic */ BaseRunPImpl<T> this$0;

            {
                this.this$0 = this;
            }

            @Override // com.zjwh.android_wh_physicalfitness.utils.SafeAsyncTask
            public void onException(@NotNull Exception e) throws RuntimeException {
                Object obj;
                Object obj2;
                int i;
                Intrinsics.checkNotNullParameter(e, "e");
                super.onException(e);
                obj = ((BasePImpl) this.this$0).mView;
                if (obj != null) {
                    obj2 = ((BasePImpl) this.this$0).mView;
                    BaseRunContract.IView iView = (BaseRunContract.IView) obj2;
                    if (iView != null) {
                        i = ((BaseRunPImpl) this.this$0).mUploadCount;
                        iView.showUploadDialog(i > 1 ? 2 : 1);
                    }
                }
            }

            @Override // com.zjwh.android_wh_physicalfitness.utils.SafeAsyncTask
            public void onPreExecute() throws Exception {
                int i;
                super.onPreExecute();
                BaseRunPImpl<T> baseRunPImpl = this.this$0;
                i = ((BaseRunPImpl) baseRunPImpl).mUploadCount;
                ((BaseRunPImpl) baseRunPImpl).mUploadCount = i + 1;
            }

            @Override // com.zjwh.android_wh_physicalfitness.utils.SafeAsyncTask
            public void onThrowable(@NotNull Throwable t) throws RuntimeException {
                Object obj;
                Object obj2;
                int i;
                Intrinsics.checkNotNullParameter(t, "t");
                super.onThrowable(t);
                obj = ((BasePImpl) this.this$0).mView;
                if (obj != null) {
                    obj2 = ((BasePImpl) this.this$0).mView;
                    BaseRunContract.IView iView = (BaseRunContract.IView) obj2;
                    if (iView != null) {
                        i = ((BaseRunPImpl) this.this$0).mUploadCount;
                        iView.showUploadDialog(i > 1 ? 2 : 1);
                    }
                }
            }

            @Override // java.util.concurrent.Callable
            @Nullable
            public RequestBody call() throws Exception {
                String sportRecord = this.this$0.getSportRecord();
                if (sportRecord != null) {
                    return RequestBody.INSTANCE.create(sportRecord, MediaType.INSTANCE.get("application/json;charset=utf-8"));
                }
                return null;
            }

            @Override // com.zjwh.android_wh_physicalfitness.utils.SafeAsyncTask
            public void onSuccess(@Nullable RequestBody params) throws Exception {
                super.onSuccess((BaseRunPImpl$uploadRecord$2) params);
                AppExtendKt.log("上传数据" + params);
                this.this$0.getSaveSportRecord(params);
            }
        }.execute();
    }

    public void uploadScore() {
        this.mOnUpload = true;
        T t = this.mView;
        if (t != 0) {
            Intrinsics.checkNotNull(t);
            ((BaseRunContract.IView) t).showUploadDialog(0);
        }
        emitSenseData();
    }

    public void uploadSuccess(@Nullable GetDrawChanceBean bean) {
        removeSportRecord();
        EventBus.getDefault().post(new MainDataEvt(true));
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.RunLocationCallback
    public void zoomTo(float zoom) {
        T t = this.mView;
        if (t != 0) {
            Intrinsics.checkNotNull(t);
            ((BaseRunContract.IView) t).zoomTo(zoom);
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.RunLocationCallback
    public void passFivePoint(int fivePointId, boolean isComplete, int passCount) {
    }
}
