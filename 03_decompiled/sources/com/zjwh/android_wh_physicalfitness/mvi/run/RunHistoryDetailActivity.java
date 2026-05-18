package com.zjwh.android_wh_physicalfitness.mvi.run;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.view.Choreographer;
import android.view.View;
import android.widget.FrameLayout;
import androidx.activity.ComponentActivity;
import androidx.core.widget.NestedScrollView;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.cdo.oaps.ad.OapsKey;
import com.gtups.sdk.core.ErrorCode;
import com.huawei.hms.ads.jsb.constant.Constant;
import com.huawei.openalliance.ad.constant.br;
import com.tencent.connect.common.Constants;
import com.umeng.analytics.pro.bm;
import com.umeng.socialize.tracker.a;
import com.zjwh.android_wh_physicalfitness.adapter.BannerImageAdapter;
import com.zjwh.android_wh_physicalfitness.adapter.RunHistoryPrizeAdapter;
import com.zjwh.android_wh_physicalfitness.adapter.RunLapsSummaryAdapter;
import com.zjwh.android_wh_physicalfitness.adapter.UnCompleteReasonAdapter;
import com.zjwh.android_wh_physicalfitness.common.BaseShareActivity;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityHistoryDetailBinding;
import com.zjwh.android_wh_physicalfitness.entity.BannerBean;
import com.zjwh.android_wh_physicalfitness.entity.GetDrawChanceBean;
import com.zjwh.android_wh_physicalfitness.entity.PrizeListBean;
import com.zjwh.android_wh_physicalfitness.entity.database.LapsBean;
import com.zjwh.android_wh_physicalfitness.entity.homepage.ActivityBean;
import com.zjwh.android_wh_physicalfitness.entity.sport.CompleteConditionBean;
import com.zjwh.android_wh_physicalfitness.entity.sport.RunCompleteInfoBean;
import com.zjwh.android_wh_physicalfitness.entity.sport.RunHistoryDetailBean;
import com.zjwh.android_wh_physicalfitness.mvi.WebViewActivity;
import com.zjwh.android_wh_physicalfitness.mvi.banner.BannerViewModel;
import com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryDetailContract;
import com.zjwh.android_wh_physicalfitness.statistics.SportTab;
import com.zjwh.android_wh_physicalfitness.utils.BannerExposureTracker;
import com.zjwh.android_wh_physicalfitness.utils.MyRunningGoalStore;
import com.zjwh.android_wh_physicalfitness.utils.poster.PosterGenerator;
import com.zjwh.android_wh_physicalfitness.utils.umeng.Platform;
import com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog;
import com.zjwh.android_wh_physicalfitness.view.dialog.ShareDialog;
import com.zjwh.map.gaode.IRunHistoryControlKt;
import com.zjwh.sw.map.entity.LineBean;
import com.zjwh.sw.map.entity.SWFixedPoint;
import com.zjwh.sw.map.entity.SWLatLng;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000Þ\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\r\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 ñ\u00012\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0002ñ\u0001B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010Z\u001a\u00020[H\u0016J\u0018\u0010\\\u001a\u00020[2\u000e\u0010]\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\bH\u0016J\b\u0010^\u001a\u00020\u001eH\u0002J\b\u0010_\u001a\u00020`H\u0002J\n\u0010a\u001a\u0004\u0018\u000100H\u0002J&\u0010b\u001a\u00020[2\u0006\u0010c\u001a\u00020d2\u0014\u0010e\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010*\u0012\u0004\u0012\u00020[0fH\u0002J&\u0010g\u001a\u00020[2\u0006\u0010c\u001a\u00020d2\u0014\u0010e\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010*\u0012\u0004\u0012\u00020[0fH\u0002J\u0010\u0010h\u001a\u00020[2\u0006\u0010i\u001a\u00020.H\u0002J\b\u0010j\u001a\u00020[H\u0002J\n\u0010k\u001a\u0004\u0018\u00010\u001eH\u0002J\u0014\u0010l\u001a\u0004\u0018\u00010*2\b\u0010m\u001a\u0004\u0018\u00010*H\u0002J\u0010\u0010n\u001a\u00020.2\u0006\u0010m\u001a\u00020*H\u0002J\u0018\u0010\u0007\u001a\u00020[2\u000e\u0010]\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bH\u0016J\u0012\u0010o\u001a\u0004\u0018\u00010*2\u0006\u0010c\u001a\u00020dH\u0002J\u0010\u0010p\u001a\u00020q2\u0006\u0010r\u001a\u00020.H\u0002J\b\u0010s\u001a\u00020[H\u0002J\u0010\u0010t\u001a\u00020[2\u0006\u0010u\u001a\u00020vH\u0002J\b\u0010w\u001a\u00020xH\u0016J\u0010\u0010y\u001a\u00020[2\u0006\u0010z\u001a\u00020.H\u0014J\b\u0010{\u001a\u00020[H\u0016J\b\u0010|\u001a\u00020[H\u0002J\b\u0010}\u001a\u00020[H\u0014J\u0013\u0010~\u001a\u00020[2\t\u0010\u007f\u001a\u0005\u0018\u00010\u0080\u0001H\u0002J\u0014\u0010\u0081\u0001\u001a\u00020[2\t\u0010\u007f\u001a\u0005\u0018\u00010\u0080\u0001H\u0016J\t\u0010\u0082\u0001\u001a\u00020[H\u0002J'\u0010\u0083\u0001\u001a\u00020[2\u0007\u0010\u0084\u0001\u001a\u00020.2\u0007\u0010\u0085\u0001\u001a\u00020.2\n\u0010\u0086\u0001\u001a\u0005\u0018\u00010\u0087\u0001H\u0014J\u0013\u0010\u0088\u0001\u001a\u00020[2\b\u0010\u0089\u0001\u001a\u00030\u008a\u0001H\u0016J\t\u0010\u008b\u0001\u001a\u00020[H\u0014J\t\u0010\u008c\u0001\u001a\u00020[H\u0014J\t\u0010\u008d\u0001\u001a\u00020[H\u0014J\u0013\u0010\u008e\u0001\u001a\u00020[2\b\u0010\u008f\u0001\u001a\u00030\u0080\u0001H\u0014J\t\u0010\u0090\u0001\u001a\u00020[H\u0014J\u0012\u0010\u0091\u0001\u001a\u00020.2\u0007\u0010\u0092\u0001\u001a\u00020,H\u0002J\u001b\u0010\u0093\u0001\u001a\t\u0012\u0004\u0012\u00020\u00140\u0094\u00012\t\u0010\u0095\u0001\u001a\u0004\u0018\u00010\u001eH\u0002J\u001b\u0010\u0096\u0001\u001a\u00020\u001e2\u0007\u0010\u0092\u0001\u001a\u00020,2\u0007\u0010\u0097\u0001\u001a\u00020.H\u0002J\"\u0010\u0098\u0001\u001a\u00020[2\u0007\u0010\u0099\u0001\u001a\u00020.2\u000e\u0010\u009a\u0001\u001a\t\u0012\u0004\u0012\u00020[0\u009b\u0001H\u0002J\u001f\u0010\u009c\u0001\u001a\u00020[2\u0014\u0010e\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010d\u0012\u0004\u0012\u00020[0fH\u0002J\t\u0010\u009d\u0001\u001a\u00020[H\u0002J\t\u0010\u009e\u0001\u001a\u00020[H\u0002J\t\u0010\u009f\u0001\u001a\u00020[H\u0002J\t\u0010 \u0001\u001a\u00020[H\u0002J\u0019\u0010¡\u0001\u001a\u00020[2\u000e\u0010\u009a\u0001\u001a\t\u0012\u0004\u0012\u00020[0\u009b\u0001H\u0002J\u001e\u0010¢\u0001\u001a\u00020[2\n\u0010£\u0001\u001a\u0005\u0018\u00010¤\u00012\u0007\u0010¥\u0001\u001a\u00020.H\u0016J6\u0010¦\u0001\u001a\u00020[2\u0007\u0010§\u0001\u001a\u00020\u000e2\u0007\u0010¨\u0001\u001a\u00020\u000e2\u0007\u0010©\u0001\u001a\u00020\u000e2\u0007\u0010ª\u0001\u001a\u00020.2\u0007\u0010«\u0001\u001a\u00020.H\u0016J\u0014\u0010¬\u0001\u001a\u00020[2\t\u0010\u00ad\u0001\u001a\u0004\u0018\u00010\tH\u0016J+\u0010®\u0001\u001a\u00020[2\u000e\u0010]\u001a\n\u0012\u0004\u0012\u00020Y\u0018\u00010\b2\u0007\u0010¥\u0001\u001a\u00020.2\u0007\u0010¯\u0001\u001a\u00020.H\u0016Jw\u0010°\u0001\u001a\u00020[2\u000f\u0010±\u0001\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\b\u0010P\u001a\u0004\u0018\u00010\u001e2\b\u0010N\u001a\u0004\u0018\u00010\u001e2\b\u0010K\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u0012\u001a\u00020\u000e2\t\u0010²\u0001\u001a\u0004\u0018\u00010\u001e2\t\u0010³\u0001\u001a\u0004\u0018\u00010\u001e2\t\u0010\u0095\u0001\u001a\u0004\u0018\u00010\u001e2\t\u0010´\u0001\u001a\u0004\u0018\u00010\u001e2\t\u0010µ\u0001\u001a\u0004\u0018\u00010\u001eH\u0016J\u001c\u0010¶\u0001\u001a\u00020[2\u0011\u0010·\u0001\u001a\f\u0012\u0005\u0012\u00030¸\u0001\u0018\u00010\u0094\u0001H\u0002J\u0014\u0010¹\u0001\u001a\u00020[2\t\u0010\u00ad\u0001\u001a\u0004\u0018\u00010\tH\u0016J\t\u0010º\u0001\u001a\u00020[H\u0002J\u0011\u0010»\u0001\u001a\u00020[2\u0006\u0010u\u001a\u00020vH\u0002J\u0014\u0010¼\u0001\u001a\u00020[2\t\u0010½\u0001\u001a\u0004\u0018\u00010dH\u0016J\u0096\u0002\u0010¾\u0001\u001a\u00020[2\u0007\u0010¿\u0001\u001a\u00020,2\u0007\u0010À\u0001\u001a\u00020,2\u0007\u0010Á\u0001\u001a\u00020J2\u0006\u0010V\u001a\u00020J2\u0007\u0010Â\u0001\u001a\u00020J2\t\u0010Ã\u0001\u001a\u0004\u0018\u00010\u001e2\t\u0010Ä\u0001\u001a\u0004\u0018\u00010\u001e2\u0007\u0010Å\u0001\u001a\u00020.2\t\u0010Æ\u0001\u001a\u0004\u0018\u00010\u001e2\u000e\u0010]\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u0010\u0010Ç\u0001\u001a\u000b\u0012\u0005\u0012\u00030È\u0001\u0018\u00010\b2\u0007\u0010É\u0001\u001a\u00020\u001e2\u0007\u0010Ê\u0001\u001a\u00020.2\u0007\u0010Ë\u0001\u001a\u00020.2\u0007\u0010Ì\u0001\u001a\u00020\u000e2\u0010\u0010·\u0001\u001a\u000b\u0012\u0005\u0012\u00030¸\u0001\u0018\u00010\b2\u0007\u0010Í\u0001\u001a\u00020\u000e2\u0007\u0010¥\u0001\u001a\u00020.2\t\u0010Î\u0001\u001a\u0004\u0018\u00010\u001e2\t\u0010Ï\u0001\u001a\u0004\u0018\u00010\u001e2\t\u0010Ð\u0001\u001a\u0004\u0018\u00010\u001e2\u0007\u0010Ñ\u0001\u001a\u00020\u001e2\u0007\u0010Ò\u0001\u001a\u00020.2\u0007\u0010Ó\u0001\u001a\u00020.2\u0007\u0010Ô\u0001\u001a\u00020.2\u0006\u0010r\u001a\u00020.H\u0016J\t\u0010Õ\u0001\u001a\u00020[H\u0016J\t\u0010Ö\u0001\u001a\u00020[H\u0016J\u0014\u0010×\u0001\u001a\u00020[2\t\u0010Ø\u0001\u001a\u0004\u0018\u00010\u001eH\u0016J\t\u0010Ù\u0001\u001a\u00020[H\u0002J\u0015\u0010Ú\u0001\u001a\u00020[2\n\u0010Û\u0001\u001a\u0005\u0018\u00010Ü\u0001H\u0016J\t\u0010Ý\u0001\u001a\u00020[H\u0002J\u001b\u0010Þ\u0001\u001a\u00020[2\u0007\u0010ß\u0001\u001a\u00020.2\u0007\u0010à\u0001\u001a\u00020.H\u0016J\t\u0010á\u0001\u001a\u00020[H\u0016J\t\u0010â\u0001\u001a\u00020[H\u0002J\u001b\u0010ã\u0001\u001a\u00020[2\u0006\u0010z\u001a\u00020.2\b\u0010\u0086\u0001\u001a\u00030ä\u0001H\u0002J\u001f\u0010å\u0001\u001a\u00020[2\u0014\u0010e\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010*\u0012\u0004\u0012\u00020[0fH\u0002J\t\u0010æ\u0001\u001a\u00020[H\u0002JK\u0010ç\u0001\u001a\u00020[2\n\u0010Û\u0001\u001a\u0005\u0018\u00010è\u00012\u0007\u0010¿\u0001\u001a\u00020,2\u0007\u0010À\u0001\u001a\u00020,2\u0007\u0010Á\u0001\u001a\u00020J2\u0007\u0010Ò\u0001\u001a\u00020.2\u0007\u0010Í\u0001\u001a\u00020\u000e2\u0007\u0010É\u0001\u001a\u00020\u001eH\u0002J\t\u0010é\u0001\u001a\u00020[H\u0016J\t\u0010ê\u0001\u001a\u00020[H\u0016J\u001c\u0010ë\u0001\u001a\u00030ì\u00012\u0007\u0010í\u0001\u001a\u00020\u001e2\u0007\u0010î\u0001\u001a\u00020\u001eH\u0002J\u0019\u0010ï\u0001\u001a\u00020[2\u000e\u0010ð\u0001\u001a\t\u0012\u0004\u0012\u00020[0\u009b\u0001H\u0002R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0015\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020 X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020#X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010$\u001a\u00020%8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010\u001a\u001a\u0004\b&\u0010'R\u0010\u0010)\u001a\u0004\u0018\u00010*X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020,X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010/\u001a\u0004\u0018\u000100X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00102\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00103\u001a\u0004\u0018\u000104X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00105\u001a\u0004\u0018\u00010*X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00106\u001a\u0004\u0018\u000107X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00108\u001a\u0004\u0018\u000109X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010:\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010<\u001a\u00020=8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b@\u0010\u001a\u001a\u0004\b>\u0010?R\u0010\u0010A\u001a\u0004\u0018\u00010BX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010C\u001a\u0004\u0018\u00010DX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010E\u001a\u0004\u0018\u00010FX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010G\u001a\u0004\u0018\u00010HX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010I\u001a\u00020JX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010K\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010L\u001a\u0004\u0018\u00010MX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010N\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010O\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010P\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010Q\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010R\u001a\u00020B8F¢\u0006\u0006\u001a\u0004\bS\u0010TR\u0010\u0010U\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010V\u001a\u0004\u0018\u00010JX\u0082\u000e¢\u0006\u0004\n\u0002\u0010WR\u0014\u0010X\u001a\b\u0012\u0004\u0012\u00020Y0\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006ò\u0001"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/run/RunHistoryDetailActivity;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseShareActivity;", "Lcom/zjwh/android_wh_physicalfitness/databinding/ActivityHistoryDetailBinding;", "Lcom/zjwh/android_wh_physicalfitness/mvi/run/mode/RunHistoryDetailContract$IView;", "()V", "chartFragment", "Lcom/zjwh/android_wh_physicalfitness/mvi/run/ChartFlutterFragment;", "drawGeoFence", "", "Lcom/zjwh/sw/map/entity/SWLatLng;", "endLatLng", "exposureTracker", "Lcom/zjwh/android_wh_physicalfitness/utils/BannerExposureTracker;", "isFullScreen", "", "isLapsExpanded", "isShowCity", "isShowCode", WebViewActivity.ISUNCOMPRESS, "lapsList", "Lcom/zjwh/android_wh_physicalfitness/entity/database/LapsBean;", "lapsSummaryAdapter", "Lcom/zjwh/android_wh_physicalfitness/adapter/RunLapsSummaryAdapter;", "getLapsSummaryAdapter", "()Lcom/zjwh/android_wh_physicalfitness/adapter/RunLapsSummaryAdapter;", "lapsSummaryAdapter$delegate", "Lkotlin/Lazy;", "lineBeanList", "Lcom/zjwh/sw/map/entity/LineBean;", "mAltitudeJson", "", "mAvgSpeed", "", "mAvgStepFreq", "mBannerAdapter", "Lcom/zjwh/android_wh_physicalfitness/adapter/BannerImageAdapter;", "mBannerViewModel", "Lcom/zjwh/android_wh_physicalfitness/mvi/banner/BannerViewModel;", "getMBannerViewModel", "()Lcom/zjwh/android_wh_physicalfitness/mvi/banner/BannerViewModel;", "mBannerViewModel$delegate", "mChartBitmap", "Landroid/graphics/Bitmap;", "mChartTotalDisMeters", "", "mChartTotalSteps", "", "mCurrentPosterData", "Lcom/zjwh/android_wh_physicalfitness/utils/poster/PosterGenerator$PosterData;", "mCurrentTemplateType", "mLapsJson", "mLocalBroadcastManager", "Landroidx/localbroadcastmanager/content/LocalBroadcastManager;", "mMapBitmap", "mMapControl", "Lcom/zjwh/map/gaode/IRunHistoryControlKt;", "mNetworkTimeDialog", "Lcom/zjwh/android_wh_physicalfitness/view/dialog/MessageDialog$Builder;", "mPaceJson", "mPolicy", "mPosterGenerator", "Lcom/zjwh/android_wh_physicalfitness/utils/poster/PosterGenerator;", "getMPosterGenerator", "()Lcom/zjwh/android_wh_physicalfitness/utils/poster/PosterGenerator;", "mPosterGenerator$delegate", "mPresenter", "Lcom/zjwh/android_wh_physicalfitness/mvi/run/mode/RunHistoryDetailContract$IPresenter;", "mPrizeAdapter", "Lcom/zjwh/android_wh_physicalfitness/adapter/RunHistoryPrizeAdapter;", "mReasonAdapter", "Lcom/zjwh/android_wh_physicalfitness/adapter/UnCompleteReasonAdapter;", "mReceiver", "Landroid/content/BroadcastReceiver;", "mRunTotalTimeSec", "", "mSegmentJson", "mShareDialogBuilder", "Lcom/zjwh/android_wh_physicalfitness/view/dialog/ShareDialog$Builder;", "mSpeedPerTenSec", "mSportType", "mStepsPerTenSec", "mTrailLocationsJson", "presenter", "getPresenter", "()Lcom/zjwh/android_wh_physicalfitness/mvi/run/mode/RunHistoryDetailContract$IPresenter;", "startLatLng", "startTime", "Ljava/lang/Long;", "swFixedPointList", "Lcom/zjwh/sw/map/entity/SWFixedPoint;", "adDisLike", "", "addLine", "list", "buildCombinedJson", "buildPaceData", "", "buildPosterDataWithMapAndChart", "captureFlutterChartBitmap", "view", "Landroid/view/View;", br.f.L, "Lkotlin/Function1;", "captureFlutterChartBitmapPixelCopy", "changeCityAndCode", "templateType", "changeTemplate", "computeFastestPaceFormatted", "cropFlutterPosterChartBitmap", OapsKey.KEY_SRC, "detectGreenActionAreaTop", "fallbackDrawFlutterBitmap", "formatTotalStepsForDisplay", "", "totalSteps", "generateAndSavePoster", "generateAndSharePoster", Constants.PARAM_PLATFORM, "Lcom/zjwh/android_wh_physicalfitness/utils/umeng/Platform;", "getActivity", "Landroid/app/Activity;", "getScreenShot", "position", "initAdLayout", "initBroadCast", a.c, "initMap", "savedInstanceState", "Landroid/os/Bundle;", "initView", "loadChartData", "onActivityResult", "requestCode", ErrorCode.RESULT_CODE, "data", "Landroid/content/Intent;", "onConfigurationChanged", "newConfig", "Landroid/content/res/Configuration;", "onDestroy", "onPause", "onResume", "onSaveInstanceState", "outState", "onStop", "paceSecondsPerKmFromSpeed", "speedMinPerKm", "parseLapRows", "", "lapsJson", "pickPaceMotivation", "goalSecondsPerKm", "postAfterGpuFrames", "frames", "then", "Lkotlin/Function0;", "preparePosterView", "refreshFastestPaceTextIfNeeded", "refreshPosterLapSummaryInPosterData", "renderLapsSummaryRows", "savePoster", "scrollFlutterContainerIntoViewThen", "setActivityConfig", "activityBean", "Lcom/zjwh/android_wh_physicalfitness/entity/homepage/ActivityBean;", WebViewActivity.SPORT_TYPE, "setBottomViewStatus", "showAppealView", "showShareSportMoodView", "showUploadView", "appealStatus", "isCheat", "setEndPoint", "latLng", "setFivePoint", bm.bw, "setMapCenter", "points", "mRunFaceCheck", "altitudeJson", "paceJson", "trailLocationsJson", "setPrizeDialog", "prizeList", "Lcom/zjwh/android_wh_physicalfitness/entity/PrizeListBean;", "setStartPoint", "share", "sharePosterToPlatform", "showAdLayout", "expressAdView", "showData", "totalDis", "speed", "totalTime", "stopTime", com.hihonor.adsdk.base.g.j.e.a.G0, "status", "backgroundRes", "statusInfo", "reasonList", "Lcom/zjwh/android_wh_physicalfitness/entity/sport/CompleteConditionBean;", "leftDrawableRes", "unValidQueueCount", "avgStep", "showUnCompleteReason", "isUpload", "homeAirdropImage", "badgeId", "badgeURL", "stateIcon", MyRunningGoalStore.TYPE_PACE_CALORIE, "totalAscent", "avgPower", "showExtraError", "showHandleNetworkTime", "showLoadingDialog", "text", "showNewShareDialog", "showRunCompleteDialog", "bean", "Lcom/zjwh/android_wh_physicalfitness/entity/sport/RunCompleteInfoBean;", "showStretchTipIfNeeded", "showUploadError", "title", "message", "showUploading", "toggleFullScreen", "trackBannerExposure", "Lcom/zjwh/android_wh_physicalfitness/entity/BannerBean;", "tryFallbackChartPngFromFlutter", "updateLapsSection", "updatePersonalGoalSection", "Lcom/zjwh/android_wh_physicalfitness/entity/sport/RunHistoryDetailBean;", "uploadRecordFail", "uploadSuccess", "valueWithUnitSpannable", "Landroid/text/SpannableStringBuilder;", "valueStr", "unitStr", "withChartBitmapThenRun", "block", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRunHistoryDetailActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RunHistoryDetailActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/run/RunHistoryDetailActivity\n+ 2 ActivityViewModelLazy.kt\nandroidx/activity/ActivityViewModelLazyKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n+ 4 SharedPreferences.kt\nandroidx/core/content/SharedPreferencesKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1998:1\n75#2,13:1999\n256#3,2:2012\n256#3,2:2014\n256#3,2:2029\n256#3,2:2031\n256#3,2:2033\n256#3,2:2035\n256#3,2:2037\n256#3,2:2039\n256#3,2:2041\n256#3,2:2043\n256#3,2:2045\n256#3,2:2047\n256#3,2:2049\n256#3,2:2051\n256#3,2:2053\n254#3:2055\n254#3,4:2056\n256#3,2:2060\n256#3,2:2062\n256#3,2:2064\n39#4,12:2016\n1#5:2028\n*S KotlinDebug\n*F\n+ 1 RunHistoryDetailActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/run/RunHistoryDetailActivity\n*L\n201#1:1999,13\n280#1:2012,2\n458#1:2014,2\n532#1:2029,2\n535#1:2031,2\n538#1:2033,2\n1405#1:2035,2\n1409#1:2037,2\n1413#1:2039,2\n1417#1:2041,2\n1420#1:2043,2\n1427#1:2045,2\n1431#1:2047,2\n1434#1:2049,2\n1441#1:2051,2\n1442#1:2053,2\n1496#1:2055\n1610#1:2056,4\n1611#1:2060,2\n1617#1:2062,2\n460#1:2064,2\n462#1:2016,12\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class RunHistoryDetailActivity extends BaseShareActivity<ActivityHistoryDetailBinding> implements RunHistoryDetailContract.IView {

    @NotNull
    public static final String EXTRA_HAS_DRAW_CHANCE = "extra_has_draw_chance";

    @NotNull
    public static final String EXTRA_NEED_SHOW_SHARE_DIALOG = "extra_need_show_share_dialog";

    @NotNull
    public static final String EXTRA_SHOW_RUN_COMPLETE_DIALOG = "extra_show_run_complete_dialog";

    @NotNull
    public static final String EXTRA_SPORTS_TYPE = "extra_sports_type";
    public static final int REQUEST_CODE_APPEAL = 1000;

    @Nullable
    private ChartFlutterFragment chartFragment;

    @Nullable
    private SWLatLng endLatLng;
    private boolean isFullScreen;
    private boolean isLapsExpanded;
    private boolean isUncompress;

    @Nullable
    private String mAltitudeJson;
    private float mAvgSpeed;
    private float mAvgStepFreq;

    /* renamed from: mBannerViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy mBannerViewModel;

    @Nullable
    private Bitmap mChartBitmap;
    private double mChartTotalDisMeters;
    private int mChartTotalSteps;

    @Nullable
    private PosterGenerator.PosterData mCurrentPosterData;

    @Nullable
    private String mLapsJson;

    @Nullable
    private LocalBroadcastManager mLocalBroadcastManager;

    @Nullable
    private Bitmap mMapBitmap;

    @Nullable
    private IRunHistoryControlKt mMapControl;

    @Nullable
    private MessageDialog.Builder mNetworkTimeDialog;

    @Nullable
    private String mPaceJson;
    private int mPolicy;

    @Nullable
    private RunHistoryDetailContract.IPresenter mPresenter;

    @Nullable
    private RunHistoryPrizeAdapter mPrizeAdapter;

    @Nullable
    private UnCompleteReasonAdapter mReasonAdapter;

    @Nullable
    private BroadcastReceiver mReceiver;
    private long mRunTotalTimeSec;

    @Nullable
    private String mSegmentJson;

    @Nullable
    private ShareDialog.Builder mShareDialogBuilder;

    @Nullable
    private String mSpeedPerTenSec;
    private int mSportType;

    @Nullable
    private String mStepsPerTenSec;

    @Nullable
    private String mTrailLocationsJson;

    @Nullable
    private SWLatLng startLatLng;

    @Nullable
    private Long startTime;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final List<String> PACE_GOAL_MET_MESSAGES = CollectionsKt.listOf((Object[]) new String[]{"🏃\u200d♂️ 每一步都在发光，你真的超棒！", "🌟 汗水浇灌的日子，终会开出花来～", "🎉 今天的你，又给自己交了份满意答卷！", "🔥 全力以赴的样子，真的很有力量！", "💦 所有坚持，都在这一刻有了回响！", "🎯 朝着目标奔跑的你，闪闪发光！", "🏅 今天的努力，值得给自己一个大大的赞！", "🚀 突破自我的感觉，是不是超棒！", "🎊 不负每一次迈步，你超优秀！", "🌿 奔跑的意义，都藏在这一路的风景里！"});

    @NotNull
    private static final List<String> PACE_GOAL_NOT_MET_MESSAGES = CollectionsKt.listOf((Object[]) new String[]{"🌟 今天稍作调整，明天依旧充满力量！", "💫 过程比结果重要，你已经超越很多人了！", "💦 每一滴汗水，都在让你变得更强！", "🚀 这次不是结束，是下次更好的开始！", "🌱每一次出发，都是在靠近更好的自己！", "✨脚步不停，未来可期，继续向前！", "🌟心有方向，何惧路长，加油跑下去！", "🏔️路虽远，行则将至，继续加油！", "🎯今天的坚持，都是明天的底气！", "🌈每一步努力，都在为你积蓄力量！"});

    @NotNull
    private final List<LineBean> lineBeanList = new ArrayList();

    @NotNull
    private final List<SWFixedPoint> swFixedPointList = new ArrayList();

    @NotNull
    private final List<SWLatLng> drawGeoFence = new ArrayList();
    private int mCurrentTemplateType = 1;

    /* renamed from: mPosterGenerator$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy mPosterGenerator = LazyKt.lazy(new Function0<PosterGenerator>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.RunHistoryDetailActivity$mPosterGenerator$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final PosterGenerator invoke() {
            return new PosterGenerator(RunHistoryDetailActivity.this);
        }
    });
    private boolean isShowCity = true;
    private boolean isShowCode = true;

    @NotNull
    private final List<LapsBean> lapsList = new ArrayList();

    /* renamed from: lapsSummaryAdapter$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy lapsSummaryAdapter = LazyKt.lazy(new Function0<RunLapsSummaryAdapter>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.RunHistoryDetailActivity$lapsSummaryAdapter$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final native RunLapsSummaryAdapter invoke();
    });

    @NotNull
    private final BannerImageAdapter mBannerAdapter = new BannerImageAdapter(null, 10001, SportTab.SPORT_DETAIL_BANNER_CLICK.getModelType(), 1, null);

    @NotNull
    private final BannerExposureTracker exposureTracker = new BannerExposureTracker();

    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J8\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u0015JB\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0017\u001a\u00020\u0015JL\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u0015H\u0007J.\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u0015J0\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0015R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/run/RunHistoryDetailActivity$Companion;", "", "()V", "EXTRA_HAS_DRAW_CHANCE", "", "EXTRA_NEED_SHOW_SHARE_DIALOG", "EXTRA_SHOW_RUN_COMPLETE_DIALOG", "EXTRA_SPORTS_TYPE", "PACE_GOAL_MET_MESSAGES", "", "PACE_GOAL_NOT_MET_MESSAGES", "REQUEST_CODE_APPEAL", "", "start", "", "activity", "Landroid/app/Activity;", "recordId", "bean", "Lcom/zjwh/android_wh_physicalfitness/entity/GetDrawChanceBean;", "needShowShareDialog", "", WebViewActivity.SPORT_TYPE, "needShowRunCompleteDialog", Constant.MAP_KEY_UUID, "rrid", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final native void start(@NotNull Activity activity, int recordId, @Nullable GetDrawChanceBean bean, boolean needShowShareDialog, int sportType, @Nullable String uuid, int rrid, boolean needShowRunCompleteDialog);

        public final native void start(@NotNull Activity activity, int recordId, @Nullable GetDrawChanceBean bean, boolean needShowShareDialog, int sportType, @Nullable String uuid, boolean needShowRunCompleteDialog);

        public final native void start(@NotNull Activity activity, int recordId, @Nullable GetDrawChanceBean bean, boolean needShowShareDialog, int sportType, boolean needShowRunCompleteDialog);

        public final native void start(@NotNull Activity activity, int sportType, @Nullable String uuid, boolean needShowShareDialog, boolean needShowRunCompleteDialog);

        public final native void start(@NotNull Activity activity, int recordId, boolean needShowShareDialog, int sportType, boolean needShowRunCompleteDialog);

        private Companion() {
        }
    }

    public RunHistoryDetailActivity() {
        final Function0 function0 = null;
        this.mBannerViewModel = new ViewModelLazy(Reflection.getOrCreateKotlinClass(BannerViewModel.class), new Function0<ViewModelStore>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.RunHistoryDetailActivity$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ViewModelStore invoke() {
                return ComponentActivity.this.getViewModelStore();
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.RunHistoryDetailActivity$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ViewModelProvider.Factory invoke() {
                return ComponentActivity.this.getDefaultViewModelProviderFactory();
            }
        }, new Function0<CreationExtras>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.RunHistoryDetailActivity$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final CreationExtras invoke() {
                CreationExtras creationExtras;
                Function0 function02 = Function0.this;
                return (function02 == null || (creationExtras = (CreationExtras) function02.invoke()) == null) ? this.getDefaultViewModelCreationExtras() : creationExtras;
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final /* synthetic */ ActivityHistoryDetailBinding access$getBinding(RunHistoryDetailActivity runHistoryDetailActivity) {
        return (ActivityHistoryDetailBinding) runHistoryDetailActivity.getBinding();
    }

    private final native String buildCombinedJson();

    private final native Object buildPaceData();

    /* JADX INFO: Access modifiers changed from: private */
    public final native PosterGenerator.PosterData buildPosterDataWithMapAndChart();

    private final native void captureFlutterChartBitmap(View view, Function1<? super Bitmap, Unit> callback);

    /* JADX INFO: Access modifiers changed from: private */
    public final native void captureFlutterChartBitmapPixelCopy(View view, Function1<? super Bitmap, Unit> callback);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void captureFlutterChartBitmapPixelCopy$lambda$17(Function1 function1, Bitmap bitmap, RunHistoryDetailActivity runHistoryDetailActivity, View view, int i);

    /* JADX INFO: Access modifiers changed from: private */
    public final native void changeCityAndCode(int templateType);

    /* JADX INFO: Access modifiers changed from: private */
    public final native void changeTemplate();

    private final native String computeFastestPaceFormatted();

    /* JADX INFO: Access modifiers changed from: private */
    public final native Bitmap cropFlutterPosterChartBitmap(Bitmap src);

    private final native int detectGreenActionAreaTop(Bitmap src);

    private final native Bitmap fallbackDrawFlutterBitmap(View view);

    private final native CharSequence formatTotalStepsForDisplay(int totalSteps);

    /* JADX INFO: Access modifiers changed from: private */
    public final native void generateAndSavePoster();

    /* JADX INFO: Access modifiers changed from: private */
    public final native void generateAndSharePoster(Platform platform);

    private final native RunLapsSummaryAdapter getLapsSummaryAdapter();

    private final native BannerViewModel getMBannerViewModel();

    /* JADX INFO: Access modifiers changed from: private */
    public final native PosterGenerator getMPosterGenerator();

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void getScreenShot$lambda$20(int i, RunHistoryDetailActivity runHistoryDetailActivity, Bitmap bitmap);

    private final native void initBroadCast();

    private final native void initMap(Bundle savedInstanceState);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void initView$lambda$4$lambda$1(RunHistoryDetailActivity runHistoryDetailActivity, View view);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void initView$lambda$4$lambda$2(RunHistoryDetailActivity runHistoryDetailActivity, View view);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void initView$lambda$4$lambda$3(RunHistoryDetailActivity runHistoryDetailActivity, View view);

    private final native void loadChartData();

    private final native int paceSecondsPerKmFromSpeed(double speedMinPerKm);

    private final native List<LapsBean> parseLapRows(String lapsJson);

    private final native String pickPaceMotivation(double speedMinPerKm, int goalSecondsPerKm);

    /* JADX INFO: Access modifiers changed from: private */
    public final native void postAfterGpuFrames(int frames, Function0<Unit> then);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void postAfterGpuFrames$lambda$13(Ref.IntRef intRef, Function0 function0, Choreographer choreographer, Ref.ObjectRef objectRef, long j);

    private final native void preparePosterView(Function1<? super View, Unit> callback);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void preparePosterView$lambda$18(RunHistoryDetailActivity runHistoryDetailActivity, Function1 function1, Bitmap bitmap);

    private final native void refreshFastestPaceTextIfNeeded();

    private final native void refreshPosterLapSummaryInPosterData();

    private final native void renderLapsSummaryRows();

    /* JADX INFO: Access modifiers changed from: private */
    public final native void savePoster();

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void savePoster$lambda$12(RunHistoryDetailActivity runHistoryDetailActivity, Bitmap bitmap);

    /* JADX INFO: Access modifiers changed from: private */
    public final native void scrollFlutterContainerIntoViewThen(Function0<Unit> then);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void scrollFlutterContainerIntoViewThen$lambda$16(NestedScrollView nestedScrollView, FrameLayout frameLayout, Function0 function0);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void scrollFlutterContainerIntoViewThen$lambda$16$lambda$14(Function0 function0);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void scrollFlutterContainerIntoViewThen$lambda$16$lambda$15(Function0 function0);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void setActivityConfig$lambda$36(ActivityBean activityBean, int i, RunHistoryDetailActivity runHistoryDetailActivity, View view);

    private final native void setPrizeDialog(List<? extends PrizeListBean> prizeList);

    /* JADX INFO: Access modifiers changed from: private */
    public final native void share();

    /* JADX INFO: Access modifiers changed from: private */
    public final native void sharePosterToPlatform(Platform platform);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void sharePosterToPlatform$lambda$19(RunHistoryDetailActivity runHistoryDetailActivity, Platform platform, Bitmap bitmap);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void showData$lambda$25$lambda$24(RunHistoryDetailActivity runHistoryDetailActivity, View view);

    /* JADX INFO: Access modifiers changed from: private */
    public final native void showNewShareDialog();

    private final native void showStretchTipIfNeeded();

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void showStretchTipIfNeeded$lambda$5(RunHistoryDetailActivity runHistoryDetailActivity);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void showUploadError$lambda$33(RunHistoryDetailActivity runHistoryDetailActivity, int i, int i2);

    @JvmStatic
    public static final native void start(@NotNull Activity activity, int i, @Nullable GetDrawChanceBean getDrawChanceBean, boolean z, int i2, @Nullable String str, int i3, boolean z2);

    /* JADX INFO: Access modifiers changed from: private */
    public final native void toggleFullScreen();

    /* JADX INFO: Access modifiers changed from: private */
    public final native void trackBannerExposure(int position, BannerBean data);

    private final native void tryFallbackChartPngFromFlutter(Function1<? super Bitmap, Unit> callback);

    private final native void updateLapsSection();

    private final native void updatePersonalGoalSection(RunHistoryDetailBean bean, double totalDis, double speed, long totalTime, int calorie, boolean isUpload, String leftDrawableRes);

    private final native SpannableStringBuilder valueWithUnitSpannable(String valueStr, String unitStr);

    private final native void withChartBitmapThenRun(Function0<Unit> block);

    @Override // com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryDetailContract.IView
    public void adDisLike() {
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryDetailContract.IView
    public native void addLine(@Nullable List<LineBean> list);

    @Override // com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryDetailContract.IView
    public native void drawGeoFence(@Nullable List<SWLatLng> list);

    @Override // com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryDetailContract.IView
    @NotNull
    public Activity getActivity() {
        return this;
    }

    @NotNull
    public final native RunHistoryDetailContract.IPresenter getPresenter();

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseShareActivity
    public native void getScreenShot(int position);

    @Override // com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryDetailContract.IView
    public void initAdLayout() {
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseShareActivity, com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public native void initData();

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public native void initView(@Nullable Bundle savedInstanceState);

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseShareActivity, com.zjwh.android_wh_physicalfitness.common.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public native void onActivityResult(int requestCode, int resultCode, @Nullable Intent data);

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public native void onConfigurationChanged(@NotNull Configuration newConfig);

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseShareActivity, com.zjwh.android_wh_physicalfitness.common.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public native void onDestroy();

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public native void onPause();

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public native void onResume();

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public native void onSaveInstanceState(@NotNull Bundle outState);

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public native void onStop();

    @Override // com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryDetailContract.IView
    public native void setActivityConfig(@Nullable ActivityBean activityBean, int sportType);

    @Override // com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryDetailContract.IView
    public native void setBottomViewStatus(boolean showAppealView, boolean showShareSportMoodView, boolean showUploadView, int appealStatus, int isCheat);

    @Override // com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryDetailContract.IView
    public native void setEndPoint(@Nullable SWLatLng latLng);

    @Override // com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryDetailContract.IView
    public native void setFivePoint(@Nullable List<SWFixedPoint> list, int sportType, int policy);

    @Override // com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryDetailContract.IView
    public native void setMapCenter(@Nullable List<SWLatLng> points, @Nullable String mStepsPerTenSec, @Nullable String mSpeedPerTenSec, @Nullable String mSegmentJson, boolean isUncompress, @Nullable String mRunFaceCheck, @Nullable String altitudeJson, @Nullable String lapsJson, @Nullable String paceJson, @Nullable String trailLocationsJson);

    @Override // com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryDetailContract.IView
    public native void setStartPoint(@Nullable SWLatLng latLng);

    @Override // com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryDetailContract.IView
    public void showAdLayout(@Nullable View expressAdView) {
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryDetailContract.IView
    public native void showData(double totalDis, double speed, long totalTime, long startTime, long stopTime, @Nullable String address, @Nullable String status, int backgroundRes, @Nullable String statusInfo, @Nullable List<SWLatLng> list, @Nullable List<CompleteConditionBean> reasonList, @NotNull String leftDrawableRes, int unValidQueueCount, int avgStep, boolean showUnCompleteReason, @Nullable List<PrizeListBean> prizeList, boolean isUpload, int sportType, @Nullable String homeAirdropImage, @Nullable String badgeId, @Nullable String badgeURL, @NotNull String stateIcon, int calorie, int totalAscent, int avgPower, int totalSteps);

    @Override // com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryDetailContract.IView
    public native void showExtraError();

    @Override // com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryDetailContract.IView
    public native void showHandleNetworkTime();

    @Override // com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryDetailContract.IView
    public void showLoadingDialog(@Nullable String text) {
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryDetailContract.IView
    public void showRunCompleteDialog(@Nullable RunCompleteInfoBean bean) {
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryDetailContract.IView
    public native void showUploadError(int title, int message);

    @Override // com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryDetailContract.IView
    public native void showUploading();

    @Override // com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryDetailContract.IView
    public native void uploadRecordFail();

    @Override // com.zjwh.android_wh_physicalfitness.mvi.run.mode.RunHistoryDetailContract.IView
    public native void uploadSuccess();
}
