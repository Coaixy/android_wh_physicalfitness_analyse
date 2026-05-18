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
import androidx.collection.ArrayMap;
import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.ViewModelKt;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.google.gson.Gson;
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
import com.zjwh.android_wh_physicalfitness.entity.PointJsonEntity;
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
import com.zjwh.android_wh_physicalfitness.mvi.sport.BaseDueRunPImpl;
import com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract;
import com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IView;
import com.zjwh.android_wh_physicalfitness.net.CommonApiManager;
import com.zjwh.android_wh_physicalfitness.service.RunLocationService;
import com.zjwh.android_wh_physicalfitness.utils.ActivityStack;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.utils.CacheDataUtils;
import com.zjwh.android_wh_physicalfitness.utils.DateUtil;
import com.zjwh.android_wh_physicalfitness.utils.DbUtils;
import com.zjwh.android_wh_physicalfitness.utils.DeepKnowUtils;
import com.zjwh.android_wh_physicalfitness.utils.GsonUtil;
import com.zjwh.android_wh_physicalfitness.utils.HttpUtil;
import com.zjwh.android_wh_physicalfitness.utils.MyRunningGoalStore;
import com.zjwh.android_wh_physicalfitness.utils.SPUtils;
import com.zjwh.android_wh_physicalfitness.utils.SafeAsyncTask;
import com.zjwh.android_wh_physicalfitness.utils.SportLogUtils;
import com.zjwh.android_wh_physicalfitness.utils.ToastUtil;
import com.zjwh.android_wh_physicalfitness.utils.UserManager;
import com.zjwh.android_wh_physicalfitness.utils.Utils;
import com.zjwh.android_wh_physicalfitness.utils.log.Log;
import com.zjwh.android_wh_physicalfitness.utils.rundata.RunDataUploadManger;
import com.zjwh.android_wh_physicalfitness.utils.sport.SportRecordManager;
import com.zjwh.sw.map.entity.LineBean;
import com.zjwh.sw.map.entity.SWLatLng;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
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

@Metadata(d1 = {"\u0000Æ\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0010\u0006\n\u0002\b$\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0007\n\u0002\b9\b&\u0018\u0000 \u0083\u0002*\n\b\u0000\u0010\u0001*\u0004\u0018\u00010\u00022\b\u0012\u0004\u0012\u0002H\u00010\u00032\u00020\u00042\u00020\u0005:\u0002\u0083\u0002B\u0011\b\u0000\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\b\u0010\u0098\u0001\u001a\u00030\u0099\u0001J\n\u0010\u009a\u0001\u001a\u00030\u0099\u0001H\u0016J\u0013\u0010\u009b\u0001\u001a\u00030\u0099\u00012\u0007\u0010\u009c\u0001\u001a\u00020\u000fH\u0016J\u0013\u0010\u009d\u0001\u001a\u00030\u0099\u00012\u0007\u0010\u009e\u0001\u001a\u00020\u000fH\u0016J\n\u0010\u009f\u0001\u001a\u00030\u0099\u0001H\u0016J\u0013\u0010 \u0001\u001a\u00030\u0099\u00012\u0007\u0010¡\u0001\u001a\u00020SH\u0016J\n\u0010¢\u0001\u001a\u00030£\u0001H\u0016J\n\u0010¤\u0001\u001a\u00030\u0099\u0001H\u0016J\u001c\u0010¥\u0001\u001a\u00030\u0099\u00012\u0007\u0010¦\u0001\u001a\u00020i2\u0007\u0010§\u0001\u001a\u00020\u000fH\u0016J\t\u0010¨\u0001\u001a\u00020\u000fH\u0014J\n\u0010©\u0001\u001a\u00030\u0099\u0001H\u0002J\n\u0010ª\u0001\u001a\u00030\u0099\u0001H\u0016J\u0013\u0010«\u0001\u001a\u00030\u0099\u00012\u0007\u0010¬\u0001\u001a\u00020\u000fH\u0016J\n\u0010\u00ad\u0001\u001a\u00030\u0099\u0001H\u0002J\t\u0010®\u0001\u001a\u00020\u001dH\u0016J\n\u0010¯\u0001\u001a\u00030\u0099\u0001H\u0002J\t\u0010°\u0001\u001a\u0004\u0018\u00010HJ\u0016\u0010±\u0001\u001a\u00030\u0099\u00012\n\u0010²\u0001\u001a\u0005\u0018\u00010³\u0001H\u0002J\u000b\u0010´\u0001\u001a\u0004\u0018\u00010\u000bH$J\t\u0010µ\u0001\u001a\u00020SH\u0016J1\u0010¶\u0001\u001a\u00030\u0099\u00012\u0007\u0010·\u0001\u001a\u00020\u000b2\t\u0010¸\u0001\u001a\u0004\u0018\u00010\u000b2\u0007\u0010¹\u0001\u001a\u00020F2\b\u0010\u008d\u0001\u001a\u00030\u008e\u0001H\u0002J\n\u0010º\u0001\u001a\u00030\u0099\u0001H\u0016J\n\u0010»\u0001\u001a\u00030\u0099\u0001H$J\n\u0010¼\u0001\u001a\u00030½\u0001H\u0016J\u0016\u0010¾\u0001\u001a\u00030\u0099\u00012\n\u0010¿\u0001\u001a\u0005\u0018\u00010À\u0001H\u0016J\t\u0010Á\u0001\u001a\u00020\u000fH\u0016J\t\u0010Â\u0001\u001a\u00020\u000fH\u0016J\t\u0010Ã\u0001\u001a\u00020\u000fH\u0016J\t\u0010Ä\u0001\u001a\u00020\u000fH\u0016J\t\u0010Å\u0001\u001a\u00020\u000fH\u0016J\u0015\u0010Æ\u0001\u001a\u00030\u0099\u00012\t\u0010Ç\u0001\u001a\u0004\u0018\u00010DH\u0016J\u001f\u0010È\u0001\u001a\u00030\u0099\u00012\t\u0010É\u0001\u001a\u0004\u0018\u00010\u001d2\b\u0010Ê\u0001\u001a\u00030Ë\u0001H\u0016J\n\u0010Ì\u0001\u001a\u00030\u0099\u0001H\u0016J\n\u0010Í\u0001\u001a\u00030\u0099\u0001H\u0016J\n\u0010Î\u0001\u001a\u00030\u0099\u0001H\u0016J\n\u0010Ï\u0001\u001a\u00030\u0099\u0001H\u0016J\u0014\u0010Ð\u0001\u001a\u00030\u0099\u00012\b\u0010Ñ\u0001\u001a\u00030À\u0001H\u0016J\n\u0010Ò\u0001\u001a\u00030\u0099\u0001H\u0016J\u0013\u0010Ó\u0001\u001a\u00030\u0099\u00012\u0007\u0010Ô\u0001\u001a\u00020SH\u0016J%\u0010Ó\u0001\u001a\u00030\u0099\u00012\u0007\u0010Ô\u0001\u001a\u00020S2\u0007\u0010Õ\u0001\u001a\u00020\u000f2\u0007\u0010Ö\u0001\u001a\u00020SH\u0016J\u001b\u0010×\u0001\u001a\u00020S2\u0007\u0010Ø\u0001\u001a\u00020i2\u0007\u0010Ù\u0001\u001a\u00020iH\u0016J\n\u0010Ú\u0001\u001a\u00030\u0099\u0001H\u0002J\b\u0010Û\u0001\u001a\u00030\u0099\u0001J\n\u0010Ü\u0001\u001a\u00030\u0099\u0001H\u0016J\u0012\u0010Ý\u0001\u001a\u00020\u000f2\u0007\u0010Þ\u0001\u001a\u00020SH\u0016J\n\u0010ß\u0001\u001a\u00030\u0099\u0001H\u0016J\u0013\u0010à\u0001\u001a\u00030\u0099\u00012\u0007\u0010á\u0001\u001a\u00020SH\u0016J\n\u0010â\u0001\u001a\u00030\u0099\u0001H\u0016J\n\u0010ã\u0001\u001a\u00030\u0099\u0001H\u0016J\u0011\u0010ä\u0001\u001a\u00030\u0099\u00012\u0007\u0010å\u0001\u001a\u00020HJ\n\u0010æ\u0001\u001a\u00030\u0099\u0001H\u0016J\n\u0010ç\u0001\u001a\u00030\u0099\u0001H$J\u001c\u0010è\u0001\u001a\u00030\u0099\u00012\u0007\u0010é\u0001\u001a\u00020\u000f2\u0007\u0010ê\u0001\u001a\u00020\u000fH\u0016J\u0013\u0010ë\u0001\u001a\u00030\u0099\u00012\u0007\u0010ì\u0001\u001a\u00020\u000fH$J\u001c\u0010í\u0001\u001a\u00030\u0099\u00012\u0007\u0010î\u0001\u001a\u00020i2\u0007\u0010ï\u0001\u001a\u00020FH\u0016J\n\u0010ð\u0001\u001a\u00030\u0099\u0001H\u0002J\n\u0010ñ\u0001\u001a\u00030\u0099\u0001H\u0002J\u0013\u0010ò\u0001\u001a\u00030\u0099\u00012\u0007\u0010ó\u0001\u001a\u00020FH\u0016J\n\u0010ô\u0001\u001a\u00030\u0099\u0001H\u0016J\u001c\u0010õ\u0001\u001a\u00030\u0099\u00012\u0007\u0010ö\u0001\u001a\u00020F2\u0007\u0010÷\u0001\u001a\u00020\u000fH\u0016J\n\u0010ø\u0001\u001a\u00030\u0099\u0001H\u0016J\b\u0010ù\u0001\u001a\u00030\u0099\u0001J\n\u0010ú\u0001\u001a\u00030\u0099\u0001H$J\b\u0010û\u0001\u001a\u00030\u0099\u0001J\b\u0010ü\u0001\u001a\u00030\u0099\u0001J\n\u0010ý\u0001\u001a\u00030\u0099\u0001H\u0002J\u001c\u0010þ\u0001\u001a\u00030\u0099\u00012\u0007\u0010ÿ\u0001\u001a\u00020\u000b2\u0007\u0010\u0080\u0002\u001a\u00020\u000bH\u0002J\u0015\u0010\u0081\u0002\u001a\u00030\u0099\u00012\t\u0010\u0082\u0002\u001a\u0004\u0018\u00010\u0017H\u0014R \u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\n8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0013\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0010\"\u0004\b\u0015\u0010\u0012R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0019\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0019¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u001e\u001a\u00020\u001fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001a\u0010$\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0010\"\u0004\b&\u0010\u0012R\u001a\u0010'\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u0010\"\u0004\b)\u0010\u0012R\"\u0010*\u001a\n\u0012\u0004\u0012\u00020,\u0018\u00010+X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u000e\u00101\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u00104\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010\u0010\"\u0004\b6\u0010\u0012R\u001a\u00107\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010\u0010\"\u0004\b9\u0010\u0012R\u000e\u0010:\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010=\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010\u0010\"\u0004\b?\u0010\u0012R\u000e\u0010@\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010C\u001a\u0004\u0018\u00010DX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010E\u001a\u00020FX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010G\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010H0\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010I\u001a\u0004\u0018\u00010JX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010K\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010L\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bM\u0010\u0010\"\u0004\bN\u0010\u0012R\u001a\u0010O\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bP\u0010\u0010\"\u0004\bQ\u0010\u0012R\u001a\u0010R\u001a\u00020SX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bT\u0010U\"\u0004\bV\u0010WR\u001c\u0010X\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\\R\u000e\u0010]\u001a\u00020FX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010^\u001a\u00020SX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b_\u0010U\"\u0004\b`\u0010WR\u001a\u0010a\u001a\u00020SX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bb\u0010U\"\u0004\bc\u0010WR\u001a\u0010d\u001a\u00020SX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\be\u0010U\"\u0004\bf\u0010WR\u000e\u0010g\u001a\u00020SX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010h\u001a\u00020iX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bj\u0010k\"\u0004\bl\u0010mR\u001a\u0010n\u001a\u00020iX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bo\u0010k\"\u0004\bp\u0010mR\u001a\u0010q\u001a\u00020SX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\br\u0010U\"\u0004\bs\u0010WR\u001a\u0010t\u001a\u00020SX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bu\u0010U\"\u0004\bv\u0010WR\u001a\u0010w\u001a\u00020SX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bx\u0010U\"\u0004\by\u0010WR\u001a\u0010z\u001a\u00020iX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b{\u0010k\"\u0004\b|\u0010mR\u001c\u0010}\u001a\u00020FX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0004\b~\u0010\u007f\"\u0006\b\u0080\u0001\u0010\u0081\u0001R\u001d\u0010\u0082\u0001\u001a\u00020SX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0083\u0001\u0010U\"\u0005\b\u0084\u0001\u0010WR\u001d\u0010\u0085\u0001\u001a\u00020SX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0086\u0001\u0010U\"\u0005\b\u0087\u0001\u0010WR!\u0010\u0088\u0001\u001a\u0004\u0018\u00010\u001dX\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u0089\u0001\u0010\u008a\u0001\"\u0006\b\u008b\u0001\u0010\u008c\u0001R \u0010\u008d\u0001\u001a\u00030\u008e\u0001X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u008f\u0001\u0010\u0090\u0001\"\u0006\b\u0091\u0001\u0010\u0092\u0001R\u000f\u0010\u0093\u0001\u001a\u00020SX\u0082\u000e¢\u0006\u0002\n\u0000R\u0015\u0010\u0094\u0001\u001a\u00030\u0095\u00018F¢\u0006\b\u001a\u0006\b\u0096\u0001\u0010\u0097\u0001¨\u0006\u0084\u0002"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/sport/BaseDueRunPImpl;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/zjwh/android_wh_physicalfitness/mvi/sport/BaseRunContract$IView;", "Lcom/zjwh/android_wh_physicalfitness/common/BasePImpl;", "Lcom/zjwh/android_wh_physicalfitness/mvi/sport/BaseRunContract$IPresenter;", "Lcom/zjwh/android_wh_physicalfitness/listener/RunLocationCallback;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "gt3RequestMap", "", "", "getGt3RequestMap", "()Ljava/util/Map;", "isSessionIdPause", "", "()Z", "setSessionIdPause", "(Z)V", "mAssesPass", "getMAssesPass", "setMAssesPass", "mBean", "Lcom/zjwh/android_wh_physicalfitness/entity/GetDrawChanceBean;", "mContext", "Ljava/lang/ref/WeakReference;", "getMContext", "()Ljava/lang/ref/WeakReference;", "mCurLocation", "Lcom/zjwh/sw/map/entity/SWLatLng;", "mDbManager", "Lorg/xutils/DbManager;", "getMDbManager", "()Lorg/xutils/DbManager;", "setMDbManager", "(Lorg/xutils/DbManager;)V", "mDisEnough", "getMDisEnough", "setMDisEnough", "mFivePointFailed", "getMFivePointFailed", "setMFivePointFailed", "mFivePoints", "", "Lcom/zjwh/android_wh_physicalfitness/entity/database/FivePoint;", "getMFivePoints", "()Ljava/util/List;", "setMFivePoints", "(Ljava/util/List;)V", "mHasFeedback", "mHasLock", "mInArea", "mIsFinish", "getMIsFinish", "setMIsFinish", "mIsLocOpen", "getMIsLocOpen", "setMIsLocOpen", "mIsManualPause", "mIsPause", "mIsReAlive", "mIsReStart", "getMIsReStart", "setMIsReStart", "mIsServiceBind", "mIsSetLocValid", "mIsVisible", "mLastLocation", "Lcom/zjwh/android_wh_physicalfitness/entity/database/MyLocation;", "mLastSetCenterTime", "", "mLocService", "Lcom/zjwh/android_wh_physicalfitness/service/RunLocationService;", "mLocationConn", "Landroid/content/ServiceConnection;", "mNeedSend", "mOnUpload", "getMOnUpload", "setMOnUpload", "mPassEnough", "getMPassEnough", "setMPassEnough", "mRoomId", "", "getMRoomId", "()I", "setMRoomId", "(I)V", "mRunec", "getMRunec", "()Ljava/lang/String;", "setMRunec", "(Ljava/lang/String;)V", "mSatelliteRemindTime", "mSelDistance", "getMSelDistance", "setMSelDistance", "mSelMinRunTime", "getMSelMinRunTime", "setMSelMinRunTime", "mServiceType", "getMServiceType", "setMServiceType", "mSignalLevel", "mSpeedBottom", "", "getMSpeedBottom", "()D", "setMSpeedBottom", "(D)V", "mSpeedTop", "getMSpeedTop", "setMSpeedTop", "mSportType", "getMSportType", "setMSportType", "mStepBottom", "getMStepBottom", "setMStepBottom", "mStepTop", "getMStepTop", "setMStepTop", "mTotalDis", "getMTotalDis", "setMTotalDis", "mTotalTime", "getMTotalTime", "()J", "setMTotalTime", "(J)V", "mUId", "getMUId", "setMUId", "mUnId", "getMUnId", "setMUnId", "mValidLatLng", "getMValidLatLng", "()Lcom/zjwh/sw/map/entity/SWLatLng;", "setMValidLatLng", "(Lcom/zjwh/sw/map/entity/SWLatLng;)V", "runDataEntity", "Lcom/zjwh/android_wh_physicalfitness/entity/rundata/RunDataEntity;", "getRunDataEntity", "()Lcom/zjwh/android_wh_physicalfitness/entity/rundata/RunDataEntity;", "setRunDataEntity", "(Lcom/zjwh/android_wh_physicalfitness/entity/rundata/RunDataEntity;)V", "upload", "uploadEntity", "Lcom/zjwh/android_wh_physicalfitness/entity/UploadFormatEntity;", "getUploadEntity", "()Lcom/zjwh/android_wh_physicalfitness/entity/UploadFormatEntity;", "addEntity", "", "bindLocService", "changeInArea", "inArea", "changeLock", "lock", "changePause", "changeSignal", "level", "createTipDialog", "Lcom/zjwh/android_wh_physicalfitness/entity/BlurDialogMsg;", "dismissTipShow", "distanceChanged", "distance", "isForce", "drawOldLocus", "emitSenseData", "finish", "finishSport", "needUpload", "getCodeDialog", "getCurLocation", "getEmitSenseData", "getRunLocationService", "getSaveSportRecord", "params", "Lokhttp3/RequestBody;", "getSportRecord", "getSportType", "getUploadObsError", "errorMessage", "errorCode", "startTime", "giveUpSportRecord", "gtCheckFailed", "initBroadcast", "Landroid/content/BroadcastReceiver;", "initExtra", "bundle", "Landroid/os/Bundle;", "isFinish", "isFivePointUnValid", "isLock", "isPause", "isShowSearchGps", "latLngChanged", "location", "locDataChanged", "latLng", HiAnalyticsConstant.HaKey.BI_KEY_DIRECTION, "", "onConfigurationChanged", "onDestroy", "onPause", "onResume", "onSaveInstanceState", "outState", "onStop", "passFivePoint", "fivePointId", "isComplete", "passCount", "passPointAndBackType", f.C, f.D, "reBindLocService", "releaseResources", "removeSportRecord", "reportUMeng", "type", "requestFeedback", "satelliteChanged", "satelliteNum", "saveSportRecord", "setLocIsOpen", "setRunLocationService", "locService", "setServiceValid", "showHandleNetworkTime", "showSpaceTip", "isOpenSpace", "showRebootTip", "showUploadFailed", "isNetworkDisConnected", "speedChanged", "speed", "avgStep", "startAlarm", "stopAlarm", "timeChanged", CrashHianalyticsData.TIME, "tipForceLocation", "tipPauseTime", "lastPauseTime", "showDialog", "unbindLocService", "updateLastValidPoint", "uploadFailed", "uploadObs", "uploadRecord", "uploadScore", "uploadSing", "originalSign", Constant.MAP_KEY_UUID, "uploadSuccess", "bean", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBaseDueRunPImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseDueRunPImpl.kt\ncom/zjwh/android_wh_physicalfitness/mvi/sport/BaseDueRunPImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1244:1\n1#2:1245\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public abstract class BaseDueRunPImpl<T extends BaseRunContract.IView> extends BasePImpl<T> implements BaseRunContract.IPresenter, RunLocationCallback {

    @NotNull
    public static final String ACTION_DAEMON_WEAK = "action_daemon_weak";

    @NotNull
    private static final String SAVE_ASSES_PASS = "save_asses_pass";

    @NotNull
    private static final String SAVE_DIS_ENOUGH = "save_dis_enough";

    @NotNull
    private static final String SAVE_PASS_ENOUGH = "save_pass_enough";

    @NotNull
    private static final String SAVE_RUNEC = "save_runec";

    @NotNull
    private static final String SAVE_TOTAL_TIME = "save_total_time";

    @NotNull
    public static final String SP_MOCK_LIST = "sp_mock_list";

    @NotNull
    public static final String Session_id = "436cb925-0840-8fd1-524f-7c43e44a8e73";
    public static final int UPLOAD_MOCK_SHOW_DIALOG = 2;
    private static final int UPLOAD_MOCK_START_POINT = 1;
    private static final int UPLOAD_MOCK_UPLOAD_SCORE = 3;
    public static final int UPLOAD_TYPE_HOOK = 2;
    public static final int UPLOAD_TYPE_MOCK = 1;
    public static final int UPLOAD_TYPE_VIRTUAL = 3;
    private boolean mAssesPass;

    @Nullable
    private GetDrawChanceBean mBean;

    @NotNull
    private final WeakReference<Context> mContext;

    @Nullable
    private SWLatLng mCurLocation;

    @NotNull
    private DbManager mDbManager;
    private boolean mDisEnough;
    private boolean mFivePointFailed;
    private boolean mHasFeedback;
    private boolean mHasLock;
    private boolean mIsFinish;
    private boolean mIsLocOpen;
    private boolean mIsManualPause;
    private boolean mIsPause;
    private boolean mIsReAlive;
    private boolean mIsReStart;
    private boolean mIsServiceBind;
    private boolean mIsSetLocValid;

    @Nullable
    private MyLocation mLastLocation;
    private long mLastSetCenterTime;
    private boolean mNeedSend;
    private boolean mOnUpload;
    private boolean mPassEnough;
    private int mRoomId;
    private long mSatelliteRemindTime;
    private int mSelDistance;
    private int mSelMinRunTime;
    private int mServiceType;
    private int mSignalLevel;
    private double mSpeedBottom;
    private double mSpeedTop;
    private int mStepBottom;
    private int mStepTop;
    private double mTotalDis;
    private long mTotalTime;
    private int mUId;
    private int mUnId;

    @Nullable
    private SWLatLng mValidLatLng;
    private int upload;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private static String geeToken = "";
    private static int errorCode = -999;

    @NotNull
    private WeakReference<RunLocationService> mLocService = new WeakReference<>(null);
    private boolean mIsVisible = true;
    private boolean mInArea = true;

    @Nullable
    private List<FivePoint> mFivePoints = new ArrayList();

    @Nullable
    private String mRunec = "";
    private int mSportType = 1;
    private boolean isSessionIdPause = true;

    @NotNull
    private RunDataEntity runDataEntity = new RunDataEntity("", "", "", "", "", "", "", "", "", "", false, 0, null, "", 0);

    @Nullable
    private ServiceConnection mLocationConn = new ServiceConnection(this) { // from class: com.zjwh.android_wh_physicalfitness.mvi.sport.BaseDueRunPImpl$mLocationConn$1
        final /* synthetic */ BaseDueRunPImpl<T> this$0;

        {
            this.this$0 = this;
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(@NotNull ComponentName name, @NotNull IBinder service) {
            Object obj;
            Object obj2;
            boolean z;
            boolean z2;
            boolean z3;
            boolean z4;
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(service, "service");
            if (!(service instanceof RunLocationService.LocBinder)) {
                MobclickAgent.reportError(MyApplication.INSTANCE.getMInstance(), "服务异常，无法进行跑步！" + service.getClass());
                obj = ((BasePImpl) this.this$0).mView;
                if (obj != null) {
                    obj2 = ((BasePImpl) this.this$0).mView;
                    Intrinsics.checkNotNull(obj2);
                    ((BaseRunContract.IView) obj2).showExtraError();
                    return;
                }
                return;
            }
            this.this$0.setRunLocationService(((RunLocationService.LocBinder) service).getThis$0());
            z = ((BaseDueRunPImpl) this.this$0).mIsReAlive;
            if (z) {
                RunLocationService runLocationService = this.this$0.getRunLocationService();
                Intrinsics.checkNotNull(runLocationService);
                z4 = ((BaseDueRunPImpl) this.this$0).mIsPause;
                runLocationService.aliveStart(z4, SportRecordManager.getInstance().getStartPoint() != null, this.this$0.getMTotalTime());
                Utils.errDataCollection(30099, SportRecordManager.getInstance().getUUID());
            }
            RunLocationService runLocationService2 = this.this$0.getRunLocationService();
            Intrinsics.checkNotNull(runLocationService2);
            runLocationService2.registerCallback(this.this$0);
            RunLocationService runLocationService3 = this.this$0.getRunLocationService();
            Intrinsics.checkNotNull(runLocationService3);
            runLocationService3.startLocation();
            if (this.this$0.getMSportType() == 4) {
                z3 = ((BaseDueRunPImpl) this.this$0).mIsSetLocValid;
                if (z3) {
                    RunLocationService runLocationService4 = this.this$0.getRunLocationService();
                    Intrinsics.checkNotNull(runLocationService4);
                    runLocationService4.setValid();
                }
            }
            if (this.this$0.getMIsReStart()) {
                z2 = ((BaseDueRunPImpl) this.this$0).mIsReAlive;
                if (!z2) {
                    this.this$0.drawOldLocus();
                }
            }
            ((BaseDueRunPImpl) this.this$0).mIsServiceBind = true;
            ((BaseDueRunPImpl) this.this$0).mIsReAlive = false;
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
            this.this$0.releaseResources();
            this.this$0.reportUMeng(30007);
            this.this$0.reBindLocService();
        }
    };

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0010\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000R\u001a\u0010\u0013\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/sport/BaseDueRunPImpl$Companion;", "", "()V", "ACTION_DAEMON_WEAK", "", "SAVE_ASSES_PASS", "SAVE_DIS_ENOUGH", "SAVE_PASS_ENOUGH", "SAVE_RUNEC", "SAVE_TOTAL_TIME", "SP_MOCK_LIST", "Session_id", "UPLOAD_MOCK_SHOW_DIALOG", "", "UPLOAD_MOCK_START_POINT", "UPLOAD_MOCK_UPLOAD_SCORE", "UPLOAD_TYPE_HOOK", "UPLOAD_TYPE_MOCK", "UPLOAD_TYPE_VIRTUAL", "errorCode", "getErrorCode", "()I", "setErrorCode", "(I)V", "geeToken", "getGeeToken", "()Ljava/lang/String;", "setGeeToken", "(Ljava/lang/String;)V", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int getErrorCode() {
            return BaseDueRunPImpl.errorCode;
        }

        @Nullable
        public final String getGeeToken() {
            return BaseDueRunPImpl.geeToken;
        }

        public final void setErrorCode(int i) {
            BaseDueRunPImpl.errorCode = i;
        }

        public final void setGeeToken(@Nullable String str) {
            BaseDueRunPImpl.geeToken = str;
        }

        private Companion() {
        }
    }

    public BaseDueRunPImpl(@Nullable Context context) {
        this.mContext = new WeakReference<>(context);
        this.mUId = -1;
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
            this.mStepTop = runRuleModel.getStepTop() > 0 ? runRuleModel.getStepTop() : 0;
            this.mStepBottom = runRuleModel.getStepBottom() > 0 ? runRuleModel.getStepBottom() : 0;
        }
        SPUtils.removeParam(SP_MOCK_LIST);
    }

    private final void emitSenseData() {
        FlowKt.launchIn(CommonApiManager.INSTANCE.getSystemTime(new HttpCallback<Long>(this) { // from class: com.zjwh.android_wh_physicalfitness.mvi.sport.BaseDueRunPImpl$emitSenseData$1
            final /* synthetic */ BaseDueRunPImpl<T> this$0;

            {
                this.this$0 = this;
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
                Object obj;
                Object obj2;
                obj = ((BasePImpl) this.this$0).mView;
                if (obj != null) {
                    obj2 = ((BasePImpl) this.this$0).mView;
                    Intrinsics.checkNotNull(obj2);
                    ((BaseRunContract.IView) obj2).showUploadDialog(0);
                }
                this.this$0.uploadFailed();
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable Long result) {
                if (result != null) {
                    if (TimeUnit.MILLISECONDS.toMinutes(Math.abs(System.currentTimeMillis() - result.longValue())) <= 5) {
                        this.this$0.uploadObs();
                    } else {
                        this.this$0.showHandleNetworkTime();
                    }
                }
            }
        }), ViewModelKt.getViewModelScope(this));
    }

    private final void getCodeDialog() {
        uploadScore();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void getEmitSenseData() {
        DeepKnowUtils.INSTANCE.emitSenseData(new Function2<String, Integer, Unit>(this) { // from class: com.zjwh.android_wh_physicalfitness.mvi.sport.BaseDueRunPImpl$getEmitSenseData$1
            final /* synthetic */ BaseDueRunPImpl<T> this$0;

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
                BaseDueRunPImpl.Companion companion = BaseDueRunPImpl.INSTANCE;
                companion.setErrorCode(i);
                companion.setGeeToken(str);
                this.this$0.setSessionIdPause(false);
            }
        });
    }

    private final Map<String, String> getGt3RequestMap() {
        ArrayMap arrayMap = new ArrayMap();
        String uuid = SportRecordManager.getInstance().getUUID();
        Intrinsics.checkNotNullExpressionValue(uuid, "getUUID(...)");
        arrayMap.put(Constant.MAP_KEY_UUID, uuid);
        arrayMap.put("uid", String.valueOf(this.mUId));
        arrayMap.put("osType", "0");
        return arrayMap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void getSaveSportRecord(RequestBody params) {
        FlowKt.launchIn(CommonApiManager.INSTANCE.getSaveSportRecord(params, new HttpCallback<GetDrawChanceBean>(this) { // from class: com.zjwh.android_wh_physicalfitness.mvi.sport.BaseDueRunPImpl$getSaveSportRecord$1
            final /* synthetic */ BaseDueRunPImpl<T> this$0;

            {
                this.this$0 = this;
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
                Context context = this.this$0.getMContext().get();
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                if (((Activity) context).isFinishing()) {
                    return;
                }
                if (code == 10304) {
                    this.this$0.uploadSuccess(null);
                } else {
                    this.this$0.showUploadFailed(false);
                }
                if (Intrinsics.areEqual("验证签名失败", message)) {
                    BaseDueRunPImpl<T> baseDueRunPImpl = this.this$0;
                    String signRunRecord2 = HttpUtil.signRunRecord2(baseDueRunPImpl.getUploadEntity(), this.this$0.getUploadEntity().getSportType() == 3);
                    Intrinsics.checkNotNullExpressionValue(signRunRecord2, "signRunRecord2(...)");
                    String uuid = this.this$0.getUploadEntity().getUuid();
                    Intrinsics.checkNotNullExpressionValue(uuid, "getUuid(...)");
                    baseDueRunPImpl.uploadSing(signRunRecord2, uuid);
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
                this.this$0.setMOnUpload(false);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable GetDrawChanceBean result) {
                Object obj;
                GetDrawChanceBean getDrawChanceBean;
                GetDrawChanceBean getDrawChanceBean2;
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
                    BaseDueRunPImpl<T> baseDueRunPImpl = this.this$0;
                    ((BaseDueRunPImpl) baseDueRunPImpl).mBean = result;
                    RunDataEntity runDataEntity = baseDueRunPImpl.getRunDataEntity();
                    getDrawChanceBean = ((BaseDueRunPImpl) baseDueRunPImpl).mBean;
                    runDataEntity.setRrid(String.valueOf(getDrawChanceBean != null ? Integer.valueOf(getDrawChanceBean.getRrid()) : null));
                    RunDataUploadManger.INSTANCE.update(baseDueRunPImpl.getRunDataEntity());
                    getDrawChanceBean2 = ((BaseDueRunPImpl) baseDueRunPImpl).mBean;
                    baseDueRunPImpl.uploadSuccess(getDrawChanceBean2);
                    RunBlueToothBean.deleteMsg(baseDueRunPImpl.getMDbManager(), SportRecordManager.getInstance().getTimestamp());
                }
            }
        }), ViewModelKt.getViewModelScope(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void getUploadObsError(String errorMessage, String errorCode2, long startTime, final RunDataEntity runDataEntity) {
        FlowKt.launchIn(CommonApiManager.INSTANCE.getUploadObsError(errorMessage, errorCode2, startTime, runDataEntity, new HttpCallback<String>(this) { // from class: com.zjwh.android_wh_physicalfitness.mvi.sport.BaseDueRunPImpl$getUploadObsError$1
            final /* synthetic */ BaseDueRunPImpl<T> this$0;

            {
                this.this$0 = this;
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
                Context context = this.this$0.getMContext().get();
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                if (((Activity) context).isFinishing()) {
                    return;
                }
                if (code == 10304) {
                    this.this$0.uploadSuccess(null);
                } else {
                    this.this$0.showUploadFailed(false);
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
                this.this$0.setMOnUpload(false);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable String result) {
                this.this$0.uploadFailed();
                runDataEntity.setUploadSuccess(false);
                RunDataUploadManger.INSTANCE.update(runDataEntity);
            }
        }), ViewModelKt.getViewModelScope(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized void reBindLocService() {
        try {
            if (!this.mIsReAlive && !this.mIsFinish) {
                unbindLocService();
                this.mIsReAlive = true;
                this.mIsReStart = true;
                bindLocService();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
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

    private final void uploadScore() {
        this.mOnUpload = true;
        T t = this.mView;
        if (t != 0) {
            Intrinsics.checkNotNull(t);
            BaseRunContract.IView iView = (BaseRunContract.IView) t;
            Context context = this.mContext.get();
            iView.showLoadingDialog(context != null ? context.getString(R.string.txt_saving_record) : null);
        }
        emitSenseData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void uploadSing(String originalSign, String uuid) {
        FlowKt.launchIn(CommonApiManager.INSTANCE.getUploadSing(originalSign, uuid, new HttpCallback<String>(this) { // from class: com.zjwh.android_wh_physicalfitness.mvi.sport.BaseDueRunPImpl$uploadSing$1
            final /* synthetic */ BaseDueRunPImpl<T> this$0;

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
                ((BaseDueRunPImpl) this.this$0).mHasFeedback = true;
            }
        }), ViewModelKt.getViewModelScope(this));
    }

    public final void addEntity() {
        getUploadEntity();
        PointJsonEntity pointJsonEntity = new PointJsonEntity(false, GsonUtil.getInstance().toJson(SportRecordManager.getInstance().getFivePoint()), SportRecordManager.getInstance().getRunAreaId(), SportRecordManager.getInstance().getGeoFencesJson());
        RunDataEntity runDataEntity = this.runDataEntity;
        String json = GsonUtil.getInstance().toJson(pointJsonEntity);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        runDataEntity.setFixed_point_json(json);
        this.runDataEntity.setSegment_json("");
        RunDataUploadManger.INSTANCE.addUUID(this.runDataEntity);
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IPresenter
    public synchronized void bindLocService() {
        try {
            unbindLocService();
            try {
                if (this.mLocationConn != null) {
                    Intent intent = new Intent(this.mContext.get(), (Class<?>) RunLocationService.class);
                    intent.putExtra("extra_service_type", this.mServiceType);
                    intent.putExtra("extra_service_restart", this.mIsReStart);
                    T t = this.mView;
                    if (t != 0) {
                        Intrinsics.checkNotNull(t);
                        ((BaseRunContract.IView) t).bindLocService(intent, this.mLocationConn);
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
            T t4 = this.mView;
            if (t4 != 0) {
                Intrinsics.checkNotNull(t4);
                ((BaseRunContract.IView) t4).showTipDialog("跑步区域提示", "当前位置不在规定区域，请尽快回到规定区域！");
            }
            if (!this.mIsPause && !this.mIsManualPause && (t2 = this.mView) != 0) {
                Intrinsics.checkNotNull(t2);
                ((BaseRunContract.IView) t2).runPause();
            }
        } else if (this.mIsPause && !this.mInArea && !this.mIsManualPause && (t = this.mView) != 0) {
            Intrinsics.checkNotNull(t);
            ((BaseRunContract.IView) t).runPause();
            T t5 = this.mView;
            Intrinsics.checkNotNull(t5);
            ((BaseRunContract.IView) t5).dismissTipDialog();
        }
        this.mInArea = inArea;
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IPresenter
    public void changeLock(boolean lock) {
        this.mHasLock = lock;
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IPresenter
    public void changePause() {
        boolean z = !this.mIsPause;
        this.mIsPause = z;
        this.mIsManualPause = z;
        if (getRunLocationService() != null) {
            RunLocationService runLocationService = getRunLocationService();
            Intrinsics.checkNotNull(runLocationService);
            runLocationService.setPause(this.mIsPause);
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.RunLocationCallback
    public void changeSignal(int level) {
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
            if (t != 0) {
                Intrinsics.checkNotNull(t);
                ((BaseRunContract.IView) t).setGps(isShowSearchGps() ? R.string.txt_gps_in_building : R.string.txt_gps_bad, R.drawable.run_gps_low);
            }
        } else {
            T t2 = this.mView;
            if (t2 != 0) {
                Intrinsics.checkNotNull(t2);
                ((BaseRunContract.IView) t2).setGps(R.string.txt_gps_good, R.drawable.run_gps_high);
            }
        }
        this.mSignalLevel = level;
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IPresenter
    @NotNull
    public BlurDialogMsg createTipDialog() {
        String str;
        int i;
        BlurDialogMsg blurDialogMsg = new BlurDialogMsg();
        double d = this.mSpeedTop;
        String str2 = "";
        if (d <= 0.0d || this.mSpeedBottom <= 0.0d) {
            str = "";
        } else {
            str = "配速有效范围 " + Utils.formatSpeed(d) + "至" + Utils.formatSpeed(this.mSpeedBottom);
        }
        int i2 = this.mStepTop;
        if (i2 > 0 && (i = this.mStepBottom) > 0) {
            str2 = "步频有效范围 " + i + " 至 " + i2 + "（步/分钟）";
        }
        blurDialogMsg.setValidSpeed(str);
        blurDialogMsg.setValidStep(str2);
        blurDialogMsg.setTitle(R.string.run_condition);
        blurDialogMsg.setTip(R.string.run_rule_tip);
        return blurDialogMsg;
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
        if (!this.mIsPause || isForce) {
            this.mTotalDis = distance;
            if (distance >= 10.0d) {
                double convertKmDouble = Utils.convertKmDouble(distance);
                str = Utils.convertDouble3(convertKmDouble);
                this.mDisEnough = convertKmDouble >= Utils.convertKmDouble((double) this.mSelDistance);
            } else {
                str = "0.00";
            }
            T t = this.mView;
            if (t != 0) {
                Intrinsics.checkNotNull(t);
                ((BaseRunContract.IView) t).setDistance(str);
            }
        }
    }

    public boolean drawOldLocus() {
        if (!reportUMeng(30002) && this.mView != 0) {
            try {
                if (SportRecordManager.getInstance().isUnFinish()) {
                    this.mSelDistance = SportRecordManager.getInstance().getSelDistance();
                    this.mSelMinRunTime = SportRecordManager.getInstance().getSelMinRunTime();
                    List<MyLocation> locationList = SportRecordManager.getInstance().getLocationList();
                    AppExtendKt.log(this.mSportType + " 恢复跑步出现错误" + (locationList != null && locationList.size() > 0));
                    if (locationList != null && locationList.size() > 0) {
                        MyLocation myLocation = locationList.get(locationList.size() - 1);
                        double convertKmDouble = Utils.convertKmDouble(myLocation.getTotalDis());
                        this.mTotalTime = myLocation.getTotalTime();
                        T t = this.mView;
                        Intrinsics.checkNotNull(t);
                        ((BaseRunContract.IView) t).setDistance(Utils.convertDouble3(convertKmDouble));
                        this.mDisEnough = myLocation.getValidDis() >= ((double) this.mSelDistance);
                        for (MyLocation myLocation2 : locationList) {
                            if (myLocation2.getType() != -1) {
                                SWLatLng sWLatLng = new SWLatLng(myLocation2.getgLat(), myLocation2.getgLng(), myLocation2.getLat(), myLocation2.getLng());
                                LineBean lineBean = new LineBean(sWLatLng, myLocation2.getType(), myLocation2.getSpeed(), myLocation2.getBdD());
                                if (myLocation2.getType() == 5) {
                                    T t2 = this.mView;
                                    Intrinsics.checkNotNull(t2);
                                    ((BaseRunContract.IView) t2).setStartPoint(sWLatLng);
                                }
                                MyLocation myLocation3 = this.mLastLocation;
                                if (myLocation3 != null) {
                                    Intrinsics.checkNotNull(myLocation3);
                                    double d = myLocation3.getgLat();
                                    MyLocation myLocation4 = this.mLastLocation;
                                    Intrinsics.checkNotNull(myLocation4);
                                    double d2 = myLocation4.getgLng();
                                    MyLocation myLocation5 = this.mLastLocation;
                                    Intrinsics.checkNotNull(myLocation5);
                                    double lat = myLocation5.getLat();
                                    MyLocation myLocation6 = this.mLastLocation;
                                    Intrinsics.checkNotNull(myLocation6);
                                    SWLatLng sWLatLng2 = new SWLatLng(d, d2, lat, myLocation6.getLng());
                                    MyLocation myLocation7 = this.mLastLocation;
                                    Intrinsics.checkNotNull(myLocation7);
                                    int type = myLocation7.getType();
                                    MyLocation myLocation8 = this.mLastLocation;
                                    Intrinsics.checkNotNull(myLocation8);
                                    double speed = myLocation8.getSpeed();
                                    MyLocation myLocation9 = this.mLastLocation;
                                    Intrinsics.checkNotNull(myLocation9);
                                    LineBean lineBean2 = new LineBean(sWLatLng2, type, speed, myLocation9.getBdD());
                                    T t3 = this.mView;
                                    Intrinsics.checkNotNull(t3);
                                    ((BaseRunContract.IView) t3).drawLocus(lineBean2, lineBean);
                                }
                                this.mLastLocation = myLocation2;
                            }
                        }
                        RunLocationService runLocationService = getRunLocationService();
                        Intrinsics.checkNotNull(runLocationService);
                        runLocationService.setRecovery();
                        locationList.clear();
                    }
                    if (this.mSportType == 4) {
                        return true;
                    }
                    List<FivePoint> fivePoint = SportRecordManager.getInstance().getFivePoint();
                    AppExtendKt.log(this.mSportType + " 恢复跑步出现错误" + (fivePoint != null && fivePoint.size() > 0));
                    if (fivePoint != null && fivePoint.size() > 0) {
                        List<FivePoint> list = this.mFivePoints;
                        Intrinsics.checkNotNull(list);
                        list.clear();
                        List<FivePoint> list2 = this.mFivePoints;
                        Intrinsics.checkNotNull(list2);
                        list2.addAll(fivePoint);
                        return true;
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
                SportLogUtils.getInstanceLog().writeLogToSDCard("恢复跑步出现错误");
                MobclickAgent.reportError(MyApplication.INSTANCE.getMInstance(), "恢复跑步出现错误 ==> " + GsonUtil.getInstance().toJson(e));
            }
            AppExtendKt.log("恢复跑步出现错误");
            T t4 = this.mView;
            Intrinsics.checkNotNull(t4);
            ((BaseRunContract.IView) t4).showWarning();
        }
        return false;
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IPresenter
    public void finish() {
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IPresenter
    public void finishSport(boolean needUpload) {
        MyRunningGoalStore myRunningGoalStore = MyRunningGoalStore.INSTANCE;
        MyRunningGoalStore.RunType runTypeFromSportType = myRunningGoalStore.runTypeFromSportType(this.mSportType);
        if (runTypeFromSportType != null) {
            myRunningGoalStore.clear(runTypeFromSportType);
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IPresenter
    @NotNull
    public SWLatLng getCurLocation() {
        SWLatLng sWLatLng = this.mCurLocation;
        Intrinsics.checkNotNull(sWLatLng);
        return sWLatLng;
    }

    public final boolean getMAssesPass() {
        return this.mAssesPass;
    }

    @NotNull
    public final WeakReference<Context> getMContext() {
        return this.mContext;
    }

    @NotNull
    public final DbManager getMDbManager() {
        return this.mDbManager;
    }

    public final boolean getMDisEnough() {
        return this.mDisEnough;
    }

    public final boolean getMFivePointFailed() {
        return this.mFivePointFailed;
    }

    @Nullable
    public final List<FivePoint> getMFivePoints() {
        return this.mFivePoints;
    }

    public final boolean getMIsFinish() {
        return this.mIsFinish;
    }

    public final boolean getMIsLocOpen() {
        return this.mIsLocOpen;
    }

    public final boolean getMIsReStart() {
        return this.mIsReStart;
    }

    public final boolean getMOnUpload() {
        return this.mOnUpload;
    }

    public final boolean getMPassEnough() {
        return this.mPassEnough;
    }

    public final int getMRoomId() {
        return this.mRoomId;
    }

    @Nullable
    public final String getMRunec() {
        return this.mRunec;
    }

    public final int getMSelDistance() {
        return this.mSelDistance;
    }

    public final int getMSelMinRunTime() {
        return this.mSelMinRunTime;
    }

    public final int getMServiceType() {
        return this.mServiceType;
    }

    public final double getMSpeedBottom() {
        return this.mSpeedBottom;
    }

    public final double getMSpeedTop() {
        return this.mSpeedTop;
    }

    public final int getMSportType() {
        return this.mSportType;
    }

    public final int getMStepBottom() {
        return this.mStepBottom;
    }

    public final int getMStepTop() {
        return this.mStepTop;
    }

    public final double getMTotalDis() {
        return this.mTotalDis;
    }

    public final long getMTotalTime() {
        return this.mTotalTime;
    }

    public final int getMUId() {
        return this.mUId;
    }

    public final int getMUnId() {
        return this.mUnId;
    }

    @Nullable
    public final SWLatLng getMValidLatLng() {
        return this.mValidLatLng;
    }

    @NotNull
    public final RunDataEntity getRunDataEntity() {
        return this.runDataEntity;
    }

    @Nullable
    public final RunLocationService getRunLocationService() {
        return this.mLocService.get();
    }

    @Nullable
    public abstract String getSportRecord() throws Exception;

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IPresenter
    /* renamed from: getSportType */
    public int getMSportType() {
        return this.mSportType;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00ac  */
    @org.jetbrains.annotations.NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.zjwh.android_wh_physicalfitness.entity.UploadFormatEntity getUploadEntity() {
        /*
            Method dump skipped, instructions count: 597
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.mvi.sport.BaseDueRunPImpl.getUploadEntity():com.zjwh.android_wh_physicalfitness.entity.UploadFormatEntity");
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
        T t = this.mView;
        if (t != 0) {
            Intrinsics.checkNotNull(t);
            ((BaseRunContract.IView) t).setMapPopView(false);
        }
        return new BroadcastReceiver(this) { // from class: com.zjwh.android_wh_physicalfitness.mvi.sport.BaseDueRunPImpl$initBroadcast$1
            final /* synthetic */ BaseDueRunPImpl<T> this$0;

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
                    ((BaseDueRunPImpl) this.this$0).mNeedSend = intent.getBooleanExtra(com.zjwh.android_wh_physicalfitness.config.Constant.EXTRA_NEED_SEND, false);
                }
            }
        };
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IPresenter
    public void initExtra(@Nullable Bundle bundle) {
        if (bundle != null) {
            if (bundle.containsKey("save_total_time")) {
                this.mTotalTime = bundle.getLong("save_total_time");
            }
            if (bundle.containsKey("save_dis_enough")) {
                this.mDisEnough = bundle.getBoolean("save_dis_enough");
            }
            if (bundle.containsKey("save_pass_enough")) {
                this.mPassEnough = bundle.getBoolean("save_pass_enough");
            }
            if (bundle.containsKey("save_asses_pass")) {
                this.mAssesPass = bundle.getBoolean("save_asses_pass");
            }
            if (bundle.containsKey("save_runec")) {
                this.mRunec = bundle.getString("save_runec");
            }
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IPresenter
    public boolean isFinish() {
        return this.mIsFinish;
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IPresenter
    public boolean isFivePointUnValid() {
        List<FivePoint> list = this.mFivePoints;
        if (list != null) {
            Intrinsics.checkNotNull(list);
            if (list.size() != 0) {
                return false;
            }
        }
        return true;
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IPresenter
    /* renamed from: isLock, reason: from getter */
    public boolean getMHasLock() {
        return this.mHasLock;
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IPresenter
    /* renamed from: isPause, reason: from getter */
    public boolean getMIsPause() {
        return this.mIsPause;
    }

    /* renamed from: isSessionIdPause, reason: from getter */
    public final boolean getIsSessionIdPause() {
        return this.isSessionIdPause;
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IPresenter
    public boolean isShowSearchGps() {
        return isFivePointUnValid() && !this.mFivePointFailed;
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.RunLocationCallback
    public void latLngChanged(@Nullable MyLocation location) {
        T t;
        Intrinsics.checkNotNull(location);
        if (location.getFlag() != SportRecordManager.getInstance().getTimestamp()) {
            if (location.getType() == 5) {
                Utils.reportError("跑步标示不一致 标示1：" + location.getFlag() + " 标示2：" + SportRecordManager.getInstance().getTimestamp());
            }
            try {
                location.setFlag(SportRecordManager.getInstance().getTimestamp());
                if (location.getType() != 0) {
                    if (location.getType() != 8) {
                        if (location.getType() == 9) {
                        }
                        this.mDbManager.saveBindingId(location);
                    }
                }
                location.setType(passPointAndBackType(location.getgLat(), location.getgLng()));
                this.mDbManager.saveBindingId(location);
            } catch (DbException e) {
                e.printStackTrace();
            }
        }
        SWLatLng sWLatLng = new SWLatLng(location.getgLat(), location.getgLng(), location.getLat(), location.getLng());
        LineBean lineBean = new LineBean(sWLatLng, location.getType(), location.getSpeed(), location.getBdD());
        MyLocation myLocation = this.mLastLocation;
        if (myLocation != null) {
            Intrinsics.checkNotNull(myLocation);
            double d = myLocation.getgLat();
            MyLocation myLocation2 = this.mLastLocation;
            Intrinsics.checkNotNull(myLocation2);
            double d2 = myLocation2.getgLng();
            MyLocation myLocation3 = this.mLastLocation;
            Intrinsics.checkNotNull(myLocation3);
            double lat = myLocation3.getLat();
            MyLocation myLocation4 = this.mLastLocation;
            Intrinsics.checkNotNull(myLocation4);
            SWLatLng sWLatLng2 = new SWLatLng(d, d2, lat, myLocation4.getLng());
            MyLocation myLocation5 = this.mLastLocation;
            Intrinsics.checkNotNull(myLocation5);
            int type = myLocation5.getType();
            MyLocation myLocation6 = this.mLastLocation;
            Intrinsics.checkNotNull(myLocation6);
            double speed = myLocation6.getSpeed();
            MyLocation myLocation7 = this.mLastLocation;
            Intrinsics.checkNotNull(myLocation7);
            LineBean lineBean2 = new LineBean(sWLatLng2, type, speed, myLocation7.getBdD());
            T t2 = this.mView;
            if (t2 != 0) {
                Intrinsics.checkNotNull(t2);
                ((BaseRunContract.IView) t2).drawLocus(lineBean2, lineBean);
            }
        }
        this.mLastLocation = location;
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - this.mLastSetCenterTime > 60000) {
            this.mLastSetCenterTime = currentTimeMillis;
            if (this.mIsVisible && (t = this.mView) != 0) {
                Intrinsics.checkNotNull(t);
                ((BaseRunContract.IView) t).checkGPS();
            }
        }
        if (location.getType() == 5) {
            this.mValidLatLng = sWLatLng;
            T t3 = this.mView;
            if (t3 != 0) {
                Intrinsics.checkNotNull(t3);
                ((BaseRunContract.IView) t3).setStartPoint(sWLatLng);
            }
            Utils.errDataCollection(10002, SportRecordManager.getInstance().getUUID());
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.LocationCallback
    public void locDataChanged(@Nullable SWLatLng latLng, float direction) {
        T t;
        if (latLng != null && latLng.getGLat() > 1.0d && latLng.getGLon() > 1.0d) {
            this.mCurLocation = latLng;
        }
        if (this.mCurLocation == null || (t = this.mView) == 0) {
            return;
        }
        Intrinsics.checkNotNull(t);
        BaseRunContract.IView iView = (BaseRunContract.IView) t;
        SWLatLng sWLatLng = this.mCurLocation;
        Intrinsics.checkNotNull(sWLatLng);
        double gLat = sWLatLng.getGLat();
        SWLatLng sWLatLng2 = this.mCurLocation;
        Intrinsics.checkNotNull(sWLatLng2);
        iView.setMyLocation(gLat, sWLatLng2.getGLon(), direction);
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
            reBindLocService();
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
            if (this.mIsLocOpen && !this.mIsFinish && !Utils.isServiceRunning(RunLocationService.ACTION_RUN_SERVICE)) {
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
        outState.putLong("save_total_time", this.mTotalTime);
        outState.putBoolean("save_dis_enough", this.mDisEnough);
        outState.putBoolean("save_pass_enough", this.mPassEnough);
        outState.putBoolean("save_asses_pass", this.mAssesPass);
        outState.putString("save_runec", this.mRunec);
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
        DbUtils.removeSportRecord(SportRecordManager.getInstance().getTimestamp());
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IPresenter
    public boolean reportUMeng(int type) {
        try {
            if (this.mLocService != null && Utils.isServiceRunning(RunLocationService.ACTION_RUN_SERVICE)) {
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
        JSONObject jSONObject = new JSONObject();
        try {
            List<MyLocation> locationList = SportRecordManager.getInstance().getLocationList();
            jSONObject.put(Constant.MAP_KEY_UUID, SportRecordManager.getInstance().getUUID());
            Gson gsonUtil = GsonUtil.getInstance();
            if (locationList == null) {
                locationList = Collections.EMPTY_LIST;
            }
            jSONObject.put("runData", gsonUtil.toJson(locationList));
        } catch (JSONException e) {
            e.printStackTrace();
        }
        FlowKt.launchIn(CommonApiManager.INSTANCE.getFeedBackRun(jSONObject, new HttpCallback<String>(this) { // from class: com.zjwh.android_wh_physicalfitness.mvi.sport.BaseDueRunPImpl$requestFeedback$1
            final /* synthetic */ BaseDueRunPImpl<T> this$0;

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
                ((BaseDueRunPImpl) this.this$0).mHasFeedback = true;
            }
        }), ViewModelKt.getViewModelScope(this));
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
                getCodeDialog();
            } else {
                uploadFailed();
            }
        } catch (Exception e) {
            e.printStackTrace();
            uploadFailed();
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IPresenter
    public void setLocIsOpen() {
        this.mIsLocOpen = true;
    }

    public final void setMAssesPass(boolean z) {
        this.mAssesPass = z;
    }

    public final void setMDbManager(@NotNull DbManager dbManager) {
        Intrinsics.checkNotNullParameter(dbManager, "<set-?>");
        this.mDbManager = dbManager;
    }

    public final void setMDisEnough(boolean z) {
        this.mDisEnough = z;
    }

    public final void setMFivePointFailed(boolean z) {
        this.mFivePointFailed = z;
    }

    public final void setMFivePoints(@Nullable List<FivePoint> list) {
        this.mFivePoints = list;
    }

    public final void setMIsFinish(boolean z) {
        this.mIsFinish = z;
    }

    public final void setMIsLocOpen(boolean z) {
        this.mIsLocOpen = z;
    }

    public final void setMIsReStart(boolean z) {
        this.mIsReStart = z;
    }

    public final void setMOnUpload(boolean z) {
        this.mOnUpload = z;
    }

    public final void setMPassEnough(boolean z) {
        this.mPassEnough = z;
    }

    public final void setMRoomId(int i) {
        this.mRoomId = i;
    }

    public final void setMRunec(@Nullable String str) {
        this.mRunec = str;
    }

    public final void setMSelDistance(int i) {
        this.mSelDistance = i;
    }

    public final void setMSelMinRunTime(int i) {
        this.mSelMinRunTime = i;
    }

    public final void setMServiceType(int i) {
        this.mServiceType = i;
    }

    public final void setMSpeedBottom(double d) {
        this.mSpeedBottom = d;
    }

    public final void setMSpeedTop(double d) {
        this.mSpeedTop = d;
    }

    public final void setMSportType(int i) {
        this.mSportType = i;
    }

    public final void setMStepBottom(int i) {
        this.mStepBottom = i;
    }

    public final void setMStepTop(int i) {
        this.mStepTop = i;
    }

    public final void setMTotalDis(double d) {
        this.mTotalDis = d;
    }

    public final void setMTotalTime(long j) {
        this.mTotalTime = j;
    }

    public final void setMUId(int i) {
        this.mUId = i;
    }

    public final void setMUnId(int i) {
        this.mUnId = i;
    }

    public final void setMValidLatLng(@Nullable SWLatLng sWLatLng) {
        this.mValidLatLng = sWLatLng;
    }

    public final void setRunDataEntity(@NotNull RunDataEntity runDataEntity) {
        Intrinsics.checkNotNullParameter(runDataEntity, "<set-?>");
        this.runDataEntity = runDataEntity;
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
            this.mIsSetLocValid = true;
        }
    }

    public final void setSessionIdPause(boolean z) {
        this.isSessionIdPause = z;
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

    @Override // com.zjwh.android_wh_physicalfitness.listener.RunLocationCallback
    public void speedChanged(double speed, long avgStep) {
        T t;
        if (this.mIsPause || (t = this.mView) == 0) {
            return;
        }
        Intrinsics.checkNotNull(t);
        ((BaseRunContract.IView) t).setSpeed(speed < 250.0d ? Utils.formatSpeed(speed) : "00'00\"");
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.LocationWithTimeCallback
    public void timeChanged(long time) {
        this.mTotalTime = time;
        T t = this.mView;
        if (t != 0) {
            Intrinsics.checkNotNull(t);
            ((BaseRunContract.IView) t).setTime(Utils.formatTime(time));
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
    public void tipPauseTime(long lastPauseTime, boolean showDialog) {
        long j = 60;
        long j2 = lastPauseTime / j;
        long j3 = lastPauseTime % j;
        StringBuilder sb = new StringBuilder();
        sb.append("本次跑步剩余暂停时长：");
        if (j2 > 0) {
            sb.append(j2);
            sb.append("分钟");
        }
        if (j3 > 0) {
            sb.append(j3);
            sb.append("秒");
        }
        if (lastPauseTime == 0) {
            sb = new StringBuilder("本次跑步暂停时间过长，已自动结束");
            finishSport(false);
            showDialog = true;
        }
        T t = this.mView;
        if (t == 0) {
            return;
        }
        BaseRunContract.IView iView = (BaseRunContract.IView) t;
        if (iView != null) {
            iView.vibratorPhone(1);
        }
        BaseRunContract.IView iView2 = (BaseRunContract.IView) this.mView;
        if (iView2 != null) {
            iView2.showPauseTimeTip(sb.toString(), showDialog);
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IPresenter
    public synchronized void unbindLocService() {
        try {
            try {
                if (this.mLocationConn != null && this.mIsServiceBind && this.mIsLocOpen) {
                    T t = this.mView;
                    if (t != 0) {
                        Intrinsics.checkNotNull(t);
                        ((BaseRunContract.IView) t).unbindLocService(this.mLocationConn);
                    }
                    reBindLocService();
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
        }
    }

    public abstract void uploadFailed();

    public final void uploadObs() {
        RunDataUploadManger.INSTANCE.uploadUUID(DateUtil.INSTANCE.dateFormat(DateUtil.FORMAT_TYPE_YMDH, getUploadEntity().getStartTime()), this.runDataEntity, new Function1<String, Unit>(this) { // from class: com.zjwh.android_wh_physicalfitness.mvi.sport.BaseDueRunPImpl$uploadObs$1
            final /* synthetic */ BaseDueRunPImpl<T> this$0;

            @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002*\u0004\u0018\u00010\u0003*\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/zjwh/android_wh_physicalfitness/mvi/sport/BaseRunContract$IView;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
            @DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.mvi.sport.BaseDueRunPImpl$uploadObs$1$1", f = "BaseDueRunPImpl.kt", i = {}, l = {1031}, m = "invokeSuspend", n = {}, s = {})
            /* renamed from: com.zjwh.android_wh_physicalfitness.mvi.sport.BaseDueRunPImpl$uploadObs$1$1, reason: invalid class name */
            public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                final /* synthetic */ Ref.LongRef $countTime;
                int label;
                final /* synthetic */ BaseDueRunPImpl<T> this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(BaseDueRunPImpl<T> baseDueRunPImpl, Ref.LongRef longRef, Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                    this.this$0 = baseDueRunPImpl;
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
                        com.zjwh.android_wh_physicalfitness.mvi.sport.BaseDueRunPImpl<T> r8 = r7.this$0
                        boolean r8 = r8.getIsSessionIdPause()
                        java.lang.String r1 = "日志"
                        if (r8 == 0) goto L6a
                        com.zjwh.android_wh_physicalfitness.mvi.sport.BaseDueRunPImpl<T> r8 = r7.this$0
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
                        com.zjwh.android_wh_physicalfitness.mvi.sport.BaseDueRunPImpl<T> r8 = r7.this$0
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
                        com.zjwh.android_wh_physicalfitness.mvi.sport.BaseDueRunPImpl<T> r8 = r7.this$0
                        r8.uploadRecord()
                        kotlin.Unit r8 = kotlin.Unit.INSTANCE
                        return r8
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.mvi.sport.BaseDueRunPImpl$uploadObs$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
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
        }, new Function1<HttpResult.Error, Unit>(this) { // from class: com.zjwh.android_wh_physicalfitness.mvi.sport.BaseDueRunPImpl$uploadObs$2
            final /* synthetic */ BaseDueRunPImpl<T> this$0;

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
                BaseDueRunPImpl<T> baseDueRunPImpl = this.this$0;
                String message = it.getException().getMessage();
                if (message == null) {
                    message = "";
                }
                baseDueRunPImpl.getUploadObsError(message, String.valueOf(it.getErrorCode()), this.this$0.getUploadEntity().getStartTime(), this.this$0.getRunDataEntity());
            }
        });
    }

    public final void uploadRecord() {
        MyRunningGoalStore myRunningGoalStore = MyRunningGoalStore.INSTANCE;
        MyRunningGoalStore.RunType runTypeFromSportType = myRunningGoalStore.runTypeFromSportType(this.mSportType);
        if (runTypeFromSportType != null) {
            myRunningGoalStore.clear(runTypeFromSportType);
        }
        int i = this.upload + 1;
        this.upload = i;
        Log.i("日志", "上传跑步记录数量" + i);
        new SafeAsyncTask<RequestBody>(this) { // from class: com.zjwh.android_wh_physicalfitness.mvi.sport.BaseDueRunPImpl$uploadRecord$2
            final /* synthetic */ BaseDueRunPImpl<T> this$0;

            {
                this.this$0 = this;
            }

            @Override // com.zjwh.android_wh_physicalfitness.utils.SafeAsyncTask
            public void onException(@NotNull Exception e) throws RuntimeException {
                Intrinsics.checkNotNullParameter(e, "e");
                super.onException(e);
                this.this$0.uploadFailed();
            }

            @Override // com.zjwh.android_wh_physicalfitness.utils.SafeAsyncTask
            public void onThrowable(@NotNull Throwable t) throws RuntimeException {
                Intrinsics.checkNotNullParameter(t, "t");
                super.onThrowable(t);
                this.this$0.uploadFailed();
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
                super.onSuccess((BaseDueRunPImpl$uploadRecord$2) params);
                this.this$0.getSaveSportRecord(params);
            }
        }.execute();
    }

    public void uploadSuccess(@Nullable GetDrawChanceBean bean) {
        Log.d("日志", "base");
        SPUtils.removeParam(MyKey.RUN_RESTART_COUNT);
        removeSportRecord();
        EventBus.getDefault().post(new MainDataEvt(true));
    }

    @Override // com.zjwh.android_wh_physicalfitness.listener.RunLocationCallback
    public void passFivePoint(int fivePointId, boolean isComplete, int passCount) {
    }
}
