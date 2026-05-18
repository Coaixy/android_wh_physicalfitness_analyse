package com.zjwh.android_wh_physicalfitness.utils;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StyleSpan;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.LiveData;
import com.acse.ottn.p3;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.request.target.CustomTarget;
import com.bumptech.glide.request.target.ViewTarget;
import com.bumptech.glide.request.transition.Transition;
import com.byazt.pw.BaseConstants;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.hihonor.adsdk.base.c;
import com.huawei.hms.framework.common.ContainerUtils;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.huawei.openalliance.ad.views.PPSLabelView;
import com.kuaishou.weapon.p0.t;
import com.umeng.analytics.pro.bm;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.application.MyApplication;
import com.zjwh.android_wh_physicalfitness.config.RequestParam;
import com.zjwh.android_wh_physicalfitness.entity.Clock;
import com.zjwh.android_wh_physicalfitness.mvi.WebViewActivity;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.map.gaode.IRunHistoryControlKt;
import com.zjwh.sw.map.entity.LineBean;
import com.zjwh.sw.map.entity.SWFixedPoint;
import com.zjwh.sw.map.entity.SWLatLng;
import java.io.Serializable;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.security.MessageDigest;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.internal.ProgressionUtilKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__MergeKt;
import okhttp3.FormBody;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;
import org.xutils.common.util.LogUtil;
import org.xutils.http.RequestParams;

@Metadata(d1 = {"\u0000ò\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0004\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010(\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0002\u001aU\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\n0\t\"\u0004\b\u0000\u0010\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\"\u0010\u0010\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\n0\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u0011¢\u0006\u0002\u0010\u0014\u001a*\u0010\u0015\u001a\u00020\u00162\"\u0010\u0017\u001a\u001e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00190\u0018j\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u0019`\u001a\u001a\u000e\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u0019\u001a\u000e\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 \u001a\u0006\u0010!\u001a\u00020\"\u001a\u0016\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\f2\u0006\u0010%\u001a\u00020\u0004\u001a\u000e\u0010&\u001a\u00020\u00192\u0006\u0010'\u001a\u00020\u0019\u001a\u000e\u0010(\u001a\u00020\u001e2\u0006\u0010\u000e\u001a\u00020)\u001a@\u0010*\u001a\u00020\u001e2\u0006\u0010\u000e\u001a\u00020)2\u0006\u0010+\u001a\u00020\u00042\u0006\u0010,\u001a\u00020\u00192\u0012\u0010-\u001a\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020\u001e0.2\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u001e01\u001a\n\u00102\u001a\u00020\u0004*\u00020\u0019\u001a\u001c\u00103\u001a\b\u0012\u0004\u0012\u0002H\n04\"\u0004\b\u0000\u0010\n*\b\u0012\u0004\u0012\u0002H\n04\u001a;\u00105\u001a\u000206*\u0002062*\u00107\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00130908\"\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001309¢\u0006\u0002\u0010:\u001a\n\u0010;\u001a\u00020<*\u00020<\u001a\n\u0010;\u001a\u00020\u0001*\u00020\u0001\u001a\n\u0010=\u001a\u00020\u001e*\u00020>\u001a/\u0010?\u001a\u00020@\"\u0004\b\u0000\u0010\n*\b\u0012\u0004\u0012\u0002H\n0\t2\u0017\u0010A\u001a\u0013\u0012\u0004\u0012\u0002H\n\u0012\u0004\u0012\u00020\u001e0.¢\u0006\u0002\bB\u001a7\u0010?\u001a\u00020@\"\u0004\b\u0000\u0010\n*\b\u0012\u0004\u0012\u0002H\n0\t2\u0006\u0010C\u001a\u00020D2\u0017\u0010A\u001a\u0013\u0012\u0004\u0012\u0002H\n\u0012\u0004\u0012\u00020\u001e0.¢\u0006\u0002\bB\u001a?\u0010E\u001a\u00020F*\u00020F23\u0010G\u001a/\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00130\u0018j\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u0013`\u001a\u0012\u0004\u0012\u00020\u001e0.¢\u0006\u0002\bB\u001a\u0012\u0010H\u001a\u00020I*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030J\u001a&\u0010K\u001a\u00020I*\u001e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u0018j\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0013`\u001a\u001a\u0012\u0010K\u001a\u00020I*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030J\u001a\n\u0010K\u001a\u00020I*\u00020L\u001a\u0012\u0010M\u001a\n N*\u0004\u0018\u00010\u00190\u0019*\u00020\f\u001a\u0012\u0010O\u001a\n N*\u0004\u0018\u00010\u00190\u0019*\u00020\f\u001a\u0012\u0010P\u001a\n N*\u0004\u0018\u00010\u00190\u0019*\u00020\f\u001a\n\u0010Q\u001a\u00020\u0019*\u00020<\u001a@\u0010R\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020T0S0S*\u00020\f2\u0006\u0010U\u001a\u00020\f2\u0006\u0010V\u001a\u00020\f2\u0018\u0010W\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020T0S\u0012\u0004\u0012\u00020\u001e0.\u001a\f\u0010X\u001a\u0004\u0018\u00010Y*\u00020\u0019\u001a9\u0010Z\u001a\u0014\u0012\u0004\u0012\u0002H\n\u0012\u0004\u0012\u0002H\n\u0012\u0004\u0012\u00020\u00130[\"\u0004\b\u0000\u0010\n*\u000e\u0012\u0004\u0012\u0002H\n\u0012\u0004\u0012\u0002H\n092\u0006\u0010\\\u001a\u00020\u0013H\u0086\u0004\u001a,\u0010Z\u001a\u0002H\n\"\u0004\b\u0000\u0010\n*\u000e\u0012\u0004\u0012\u0002H\n\u0012\u0004\u0012\u0002H\n092\u0006\u0010]\u001a\u00020\"H\u0086\u0004¢\u0006\u0002\u0010^\u001a\u001a\u0010_\u001a\u00020\"*\u0006\u0012\u0002\b\u00030`2\n\u0010a\u001a\u0006\u0012\u0002\b\u00030`\u001a\u0015\u0010b\u001a\u00020\u0013*\u00020c2\u0006\u0010d\u001a\u00020\u0013H\u0086\u0004\u001a#\u0010e\u001a\u0010\u0012\f\u0012\n N*\u0004\u0018\u00010Y0Y0f*\u00020c2\u0006\u0010d\u001a\u00020\u0013H\u0086\u0004\u001a\n\u0010g\u001a\u00020\u001e*\u00020\u0019\u001a\u0012\u0010g\u001a\u00020\u001e*\u00020\u00192\u0006\u0010h\u001a\u00020\u0019\u001a\u0015\u0010i\u001a\u00020j\"\u0006\b\u0000\u0010\n\u0018\u0001*\u00020kH\u0086\b\u001a\u0015\u0010i\u001a\u00020j\"\u0006\b\u0000\u0010\n\u0018\u0001*\u00020lH\u0086\b\u001a\u001d\u0010m\u001a\u0004\u0018\u0001H\n\"\u0004\b\u0000\u0010\n*\b\u0012\u0004\u0012\u0002H\n0n¢\u0006\u0002\u0010o\u001a\u001a\u0010p\u001a\u00020\"*\u00020 2\u0006\u0010q\u001a\u00020 2\u0006\u0010r\u001a\u00020\u0001\u001a\u0012\u0010s\u001a\u00020<*\u00020<2\u0006\u0010t\u001a\u00020\u0004\u001a\n\u0010s\u001a\u00020\f*\u00020\f\u001af\u0010u\u001a\b\u0012\u0004\u0012\u00020v0S*\b\u0012\u0004\u0012\u00020v0S2\u0006\u0010w\u001a\u00020x2\u0006\u0010C\u001a\u00020D2\f\u0010y\u001a\b\u0012\u0004\u0012\u00020z0S2\u0006\u0010{\u001a\u00020\u00042\u0006\u0010|\u001a\u00020\u00042\u0006\u0010U\u001a\u00020}2\u0006\u0010V\u001a\u00020}2\u0010\b\u0002\u0010~\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u000101\u001a$\u0010\u007f\u001a\u00020\u001e*\u00020 2\t\b\u0002\u0010\u0080\u0001\u001a\u00020\f2\r\u0010\u0081\u0001\u001a\b\u0012\u0004\u0012\u00020\u001e01\u001a.\u0010\u0082\u0001\u001a\u00020\u001e*\u00020>2\u0007\u0010\u0083\u0001\u001a\u00020\u00192\u0018\u0010A\u001a\u0014\u0012\u0005\u0012\u00030\u0084\u0001\u0012\u0004\u0012\u00020\u001e0.¢\u0006\u0002\bB\u001aY\u0010\u0082\u0001\u001a\u00020\u001e\"\u0004\b\u0000\u0010\n*\u00020>2\u0007\u0010\u0083\u0001\u001a\u00020\u001927\u0010\u0085\u0001\u001a\u001c\u0012\u0018\b\u0001\u0012\u0014\u0012\u0004\u0012\u0002H\n\u0012\u0004\u0012\u0002H\n\u0012\u0004\u0012\u0002H\n0[08\"\u0014\u0012\u0004\u0012\u0002H\n\u0012\u0004\u0012\u0002H\n\u0012\u0004\u0012\u0002H\n0[¢\u0006\u0003\u0010\u0086\u0001\u001aQ\u0010\u0082\u0001\u001a\u00030\u0087\u0001\"\u0004\b\u0000\u0010\n*\u00020\u001927\u0010\u0085\u0001\u001a\u001c\u0012\u0018\b\u0001\u0012\u0014\u0012\u0004\u0012\u0002H\n\u0012\u0004\u0012\u0002H\n\u0012\u0004\u0012\u0002H\n0[08\"\u0014\u0012\u0004\u0012\u0002H\n\u0012\u0004\u0012\u0002H\n\u0012\u0004\u0012\u0002H\n0[¢\u0006\u0003\u0010\u0088\u0001\u001a \u0010\u0089\u0001\u001a\u00020\u001e*\b\u0012\u0004\u0012\u00020 082\u0007\u0010\u008a\u0001\u001a\u00020\u0004¢\u0006\u0003\u0010\u008b\u0001\u001a&\u0010\u0089\u0001\u001a\u00020\u001e*\u0014\u0012\u0004\u0012\u00020 0\u008c\u0001j\t\u0012\u0004\u0012\u00020 `\u008d\u00012\u0007\u0010\u008a\u0001\u001a\u00020\u0004\u001a\u001a\u0010\u0089\u0001\u001a\u00020\u001e*\b\u0012\u0004\u0012\u00020 0S2\u0007\u0010\u008a\u0001\u001a\u00020\u0004\u001a%\u0010\u008e\u0001\u001a\u00020\u001e*\u00030\u0084\u00012\u0007\u0010\u008f\u0001\u001a\u00020\u00132\u0006\u0010U\u001a\u00020\u00042\u0006\u0010V\u001a\u00020\u0004\u001a\u0014\u0010\u0090\u0001\u001a\u00020\f*\u00020\f2\u0007\u0010\u0080\u0001\u001a\u00020\u0019\u001aM\u0010\u0091\u0001\u001a\u00020\u001e\"\n\b\u0000\u0010\n\u0018\u0001*\u00020k*\u00020)2+\u0010\u0092\u0001\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00130908\"\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001309H\u0086\b¢\u0006\u0003\u0010\u0093\u0001\u001a\u000b\u0010\u0094\u0001\u001a\u00020\u0004*\u00020\u0019\u001a\f\u0010\u0095\u0001\u001a\u00030\u0096\u0001*\u00020\u0019\u001a\u001c\u0010\u0097\u0001\u001a\b\u0012\u0004\u0012\u0002H\n0S\"\u0006\b\u0000\u0010\n\u0018\u0001*\u00020\u0019H\u0086\b\u001a\u000b\u0010\u0098\u0001\u001a\u00020\u0019*\u00020\u0019\u001a\f\u0010\u0099\u0001\u001a\u00030\u009a\u0001*\u00020\u0001\u001a\u000b\u0010\u009b\u0001\u001a\u00020\u0004*\u00020\u0004\u001a\r\u0010\u009c\u0001\u001a\u0004\u0018\u00010Y*\u00020\u0004\u001a\u000b\u0010\u009d\u0001\u001a\u00020\u0019*\u00020\u0004\u001a\f\u0010\u009e\u0001\u001a\u00030\u009f\u0001*\u00020\u0004\u001a\u000b\u0010 \u0001\u001a\u00020\u001e*\u00020\u0019\u001a\u0018\u0010¡\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00190¢\u0001*\u00020\u0019\u001a\u0016\u0010£\u0001\u001a\u00020\u001e*\u00020 2\u0006\u0010\u001f\u001a\u00020 H\u0086\u0004\"\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u00018F¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003\"\u0015\u0010\u0000\u001a\u00020\u0004*\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0005\"\u0015\u0010\u0000\u001a\u00020\u0004*\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0007¨\u0006¤\u0001"}, d2 = {t.q, "", "getDp", "(F)F", "", "(I)I", "", "(Ljava/lang/Number;)I", "countdown2", "Lkotlinx/coroutines/flow/Flow;", ExifInterface.GPS_DIRECTION_TRUE, "duration", "", bm.aY, "context", "Lkotlin/coroutines/CoroutineContext;", "onCountdown", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "(JJLkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/flow/Flow;", "createFormRequestBody", "Lokhttp3/FormBody;", "formBody", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "encryptRealName", "realName", "hapticFeedback", "", "view", "Landroid/view/View;", "isAlipayInstalled", "", "isStartTimeOverThreeDays", "startTime", "day", "maskPhoneNumber", "phoneNumber", "openAppInMarket", "Landroid/content/Context;", "urlToDrawable", "resInt", "url", "onResourceReady", "Lkotlin/Function1;", "Landroid/graphics/drawable/BitmapDrawable;", "onLoadCleared", "Lkotlin/Function0;", "aiIcon", "asLiveData", "Landroidx/lifecycle/LiveData;", "buildBodyContent", "Lcom/zjwh/android_wh_physicalfitness/config/RequestParam;", "pas", "", "Lkotlin/Pair;", "(Lcom/zjwh/android_wh_physicalfitness/config/RequestParam;[Lkotlin/Pair;)Lcom/zjwh/android_wh_physicalfitness/config/RequestParam;", "ceilToPrecision", "", "clip2Border", "Landroid/widget/TextView;", "collectEx", "Lkotlinx/coroutines/Job;", "block", "Lkotlin/ExtensionFunctionType;", "lifecycleOwner", "Landroidx/lifecycle/LifecycleOwner;", "convertBodyParam", "Lorg/xutils/http/RequestParams;", RemoteMessageConst.MessageBody.PARAM, "covertMultipartRequestBody", "Lokhttp3/RequestBody;", "", "covertRequestBody", "Lorg/json/JSONObject;", "dateFormat", "kotlin.jvm.PlatformType", "dateFormat1", "dateFormat2", "formatSpeed", "getClockCalendar", "", "Lcom/zjwh/android_wh_physicalfitness/entity/Clock;", "start", TtmlNode.END, "alterInvoke", "getDrawableByFile", "Landroid/graphics/drawable/Drawable;", "go", "Lkotlin/Triple;", "value", "boolean", "(Lkotlin/Pair;Z)Ljava/lang/Object;", "isEquals", "", p3.h, "load", "Landroid/widget/ImageView;", "path", "loadInto", "Lcom/bumptech/glide/RequestBuilder;", "log", "tag", "newIndexIntent", "Landroid/content/Intent;", "Landroid/app/Activity;", "Landroidx/fragment/app/Fragment;", "nextOrNull", "", "(Ljava/util/Iterator;)Ljava/lang/Object;", NotificationCompat.CATEGORY_PROGRESS, "child", "percentage", "scaleSS", "newScale", "setMapLine", "Lcom/zjwh/sw/map/entity/LineBean;", "mapControl", "Lcom/zjwh/map/gaode/IRunHistoryControlKt;", "mFivePoint", "Lcom/zjwh/sw/map/entity/SWFixedPoint;", WebViewActivity.SPORT_TYPE, bm.bw, "Lcom/zjwh/sw/map/entity/SWLatLng;", "playComplete", "setOnClickListen", CrashHianalyticsData.TIME, "method", "setTextSpan", "str", "Landroid/text/SpannableString;", "spans", "(Landroid/widget/TextView;Ljava/lang/String;[Lkotlin/Triple;)V", "", "(Ljava/lang/String;[Lkotlin/Triple;)Ljava/lang/CharSequence;", "setVis", CommonConstant.ReqAccessTokenParam.STATE_LABEL, "([Landroid/view/View;I)V", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "spanAny", TtmlNode.TAG_SPAN, "specifyTime", "startActivityExt", "parameter", "(Landroid/content/Context;[Lkotlin/Pair;)V", "toColor", "toForegroundColorSpan", "Landroid/text/style/ForegroundColorSpan;", "toList", "toMD5", "toRelativeSizeSpan", "Landroid/text/style/RelativeSizeSpan;", "toResourceColor", "toResourceDrawable", "toResourceString", "toStyleSpan", "Landroid/text/style/StyleSpan;", "toast", "transQueryMap", "", "transTo", "sportsword_1_3_release"}, k = 2, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAppExtend.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppExtend.kt\ncom/zjwh/android_wh_physicalfitness/utils/AppExtendKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,694:1\n1864#2,3:695\n1855#2,2:706\n1855#2,2:710\n1855#2,2:712\n13309#3,2:698\n13309#3,2:700\n13309#3,2:702\n13309#3,2:704\n13309#3,2:708\n*S KotlinDebug\n*F\n+ 1 AppExtend.kt\ncom/zjwh/android_wh_physicalfitness/utils/AppExtendKt\n*L\n249#1:695,3\n583#1:706,2\n634#1:710,2\n641#1:712,2\n270#1:698,2\n278#1:700,2\n306#1:702,2\n328#1:704,2\n627#1:708,2\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class AppExtendKt {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final int aiIcon(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        switch (str.hashCode()) {
            case -2140584765:
                if (str.equals("仰卧踩单车")) {
                    return R.mipmap.yang_wo_cai_dan_che;
                }
                break;
            case 695522:
                if (str.equals("卷腹")) {
                    return R.mipmap.juan_fu;
                }
                break;
            case 908961:
                if (str.equals("深蹲")) {
                    return R.mipmap.shen_dun;
                }
                break;
            case 1056421:
                if (str.equals("臀桥")) {
                    return R.mipmap.tun_qiao;
                }
                break;
            case 1159008:
                if (str.equals("跳绳")) {
                    return R.mipmap.tiao_shen;
                }
                break;
            case 19967975:
                if (str.equals("两头起")) {
                    return R.mipmap.liang_tou_qi;
                }
                break;
            case 20352569:
                if (str.equals("俯卧撑")) {
                    return R.mipmap.fu_wu_cheng;
                }
                break;
            case 21561902:
                if (str.equals("单脚跳")) {
                    return R.mipmap.dan_jiao_tiao;
                }
                break;
            case 21657227:
                if (str.equals("半蹲跳")) {
                    return R.mipmap.ban_dun_tiao;
                }
                break;
            case 24074731:
                if (str.equals("开合跳")) {
                    return R.mipmap.kai_he_tiao;
                }
                break;
            case 25963344:
                if (str.equals("收腹跳")) {
                    return R.mipmap.shou_fu_tiao;
                }
                break;
            case 27678977:
                if (str.equals("波比跳")) {
                    return R.mipmap.bo_bi_tiao;
                }
                break;
            case 28214130:
                if (str.equals("深蹲跳")) {
                    return R.mipmap.shen_dun_tiao;
                }
                break;
            case 38910251:
                if (str.equals("高抬腿")) {
                    return R.mipmap.gao_tai_tui;
                }
                break;
            case 623188920:
                if (str.equals("仰卧举腿")) {
                    return R.mipmap.yang_wo_ju_tui;
                }
                break;
            case 623679856:
                if (str.equals("仰卧起坐")) {
                    return R.mipmap.yang_wo_qi_zuo;
                }
                break;
            case 671949564:
                if (str.equals("双臂环绕")) {
                    return R.mipmap.shuang_bi_huan_rao;
                }
                break;
        }
        return R.mipmap.kai_he_tiao;
    }

    @NotNull
    public static final <T> LiveData<T> asLiveData(@NotNull LiveData<T> liveData) {
        Intrinsics.checkNotNullParameter(liveData, "<this>");
        return liveData;
    }

    @NotNull
    public static final RequestParam buildBodyContent(@NotNull RequestParam requestParam, @NotNull Pair<String, ? extends Object>... pas) {
        Intrinsics.checkNotNullParameter(requestParam, "<this>");
        Intrinsics.checkNotNullParameter(pas, "pas");
        JSONObject jSONObject = new JSONObject();
        for (Pair<String, ? extends Object> pair : pas) {
            jSONObject.put(pair.getFirst(), pair.getSecond());
        }
        requestParam.setBodyContent(jSONObject.toString());
        return requestParam;
    }

    public static final double ceilToPrecision(double d) {
        return new BigDecimal(String.valueOf(Math.ceil(d * 100) / 100.0d)).setScale(2, RoundingMode.HALF_UP).doubleValue();
    }

    public static final void clip2Border(@NotNull TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Utils.clipText(textView.getContext(), "sw_comment_text", textView.getText().toString());
    }

    @NotNull
    public static final <T> Job collectEx(@NotNull Flow<? extends T> flow, @NotNull LifecycleOwner lifecycleOwner, @NotNull Function1<? super T, Unit> block) {
        Job launch$default;
        Intrinsics.checkNotNullParameter(flow, "<this>");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(block, "block");
        launch$default = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(lifecycleOwner), null, null, new AppExtendKt$collectEx$1(flow, block, null), 3, null);
        return launch$default;
    }

    @NotNull
    public static final RequestParams convertBodyParam(@NotNull RequestParams requestParams, @NotNull Function1<? super HashMap<String, Object>, Unit> param) {
        Intrinsics.checkNotNullParameter(requestParams, "<this>");
        Intrinsics.checkNotNullParameter(param, "param");
        Gson gsonUtil = GsonUtil.getInstance();
        HashMap hashMap = new HashMap();
        param.invoke(hashMap);
        requestParams.setBodyContent(gsonUtil.toJson(hashMap));
        return requestParams;
    }

    @NotNull
    public static final <T> Flow<T> countdown2(long j, long j2, @NotNull CoroutineContext context, @NotNull Function2<? super Long, ? super Continuation<? super T>, ? extends Object> onCountdown) {
        Flow flatMapMerge$default;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onCountdown, "onCountdown");
        flatMapMerge$default = FlowKt__MergeKt.flatMapMerge$default(FlowKt.onStart(FlowKt.onEach(FlowKt.flow(new AppExtendKt$countdown2$1(j, j2, null)), new AppExtendKt$countdown2$2(j2, null)), new AppExtendKt$countdown2$3(j, null)), 0, new AppExtendKt$countdown2$4(onCountdown, null), 1, null);
        return FlowKt.flowOn(flatMapMerge$default, context);
    }

    public static /* synthetic */ Flow countdown2$default(long j, long j2, CoroutineContext coroutineContext, Function2 function2, int i, Object obj) {
        if ((i & 4) != 0) {
            coroutineContext = Dispatchers.getDefault();
        }
        return countdown2(j, j2, coroutineContext, function2);
    }

    @NotNull
    public static final RequestBody covertMultipartRequestBody(@NotNull Map<?, ?> map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        RequestBody.Companion companion = RequestBody.INSTANCE;
        String json = new Gson().toJson(map);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return companion.create(json, MediaType.INSTANCE.get("multipart/form-data"));
    }

    @NotNull
    public static final RequestBody covertRequestBody(@NotNull JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        RequestBody.Companion companion = RequestBody.INSTANCE;
        String json = new Gson().toJson(jSONObject);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return companion.create(json, MediaType.INSTANCE.get("application/json;charset=utf-8"));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public static final FormBody createFormRequestBody(@NotNull HashMap<String, String> formBody) {
        Intrinsics.checkNotNullParameter(formBody, "formBody");
        FormBody.Builder builder = new FormBody.Builder(null, 1, 0 == true ? 1 : 0);
        for (Map.Entry<String, String> entry : formBody.entrySet()) {
            builder.add(entry.getKey().toString(), entry.getValue().toString());
        }
        return builder.build();
    }

    public static final String dateFormat(long j) {
        return new SimpleDateFormat(DateUtil.FORMAT_TYPE_YMD_2, Locale.getDefault()).format(Long.valueOf(j));
    }

    public static final String dateFormat1(long j) {
        return new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Long.valueOf(j));
    }

    public static final String dateFormat2(long j) {
        return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(Long.valueOf(j));
    }

    @NotNull
    public static final String encryptRealName(@NotNull String realName) {
        Intrinsics.checkNotNullParameter(realName, "realName");
        if (realName.length() == 2) {
            return "*" + realName.charAt(1);
        }
        if (realName.length() <= 2) {
            return realName;
        }
        return realName.charAt(0) + StringsKt.repeat("*", realName.length() - 2) + realName.charAt(realName.length() - 1);
    }

    @NotNull
    public static final String formatSpeed(double d) {
        double d2 = 60;
        double floor = Math.floor(d / d2);
        double ceil = Math.ceil(d % d2);
        if (ceil < 10.0d) {
            return floor + "'0" + ceil + "\"";
        }
        return floor + "'" + ceil + "\"";
    }

    @NotNull
    public static final List<List<Clock>> getClockCalendar(long j, long j2, long j3, @NotNull Function1<? super List<Clock>, Unit> alterInvoke) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(alterInvoke, "alterInvoke");
        final Calendar calendar = Calendar.getInstance();
        Function0<Integer> function0 = new Function0<Integer>() { // from class: com.zjwh.android_wh_physicalfitness.utils.AppExtendKt$getClockCalendar$1$getDayOfWeek$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Integer invoke() {
                int i = calendar.get(7) - 1;
                return Integer.valueOf(i != 0 ? i : 7);
            }
        };
        calendar.setTime(new Date(j2));
        long specifyTime = specifyTime(j2 - ((function0.invoke().intValue() - 1) * 86400000), "00:00:00");
        calendar.setTime(new Date(j3));
        long specifyTime2 = specifyTime(((7 - function0.invoke().intValue()) * 86400000) + j3, "23:59:59");
        long specifyTime3 = specifyTime(j, "00:00:00");
        ArrayList arrayList2 = new ArrayList();
        long progressionLastElement = ProgressionUtilKt.getProgressionLastElement(specifyTime, specifyTime2, 86400000L);
        if (specifyTime <= progressionLastElement) {
            while (true) {
                calendar.setTime(new Date(specifyTime));
                arrayList = arrayList2;
                arrayList.add(new Clock(calendar.get(5), calendar.get(2) + 1, (int) ((specifyTime3 - specifyTime) / 86400000), specifyTime, j2 <= specifyTime && specifyTime <= j3));
                if (specifyTime == progressionLastElement) {
                    break;
                }
                specifyTime += 86400000;
                arrayList2 = arrayList;
            }
        } else {
            arrayList = arrayList2;
        }
        alterInvoke.invoke(arrayList);
        ArrayList arrayList3 = new ArrayList();
        int i = 0;
        for (Object obj : arrayList) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Clock clock = (Clock) obj;
            int i3 = i / 7;
            if (CollectionsKt.getLastIndex(arrayList3) < i3) {
                arrayList3.add(new ArrayList());
            }
            ((List) arrayList3.get(i3)).add(clock);
            i = i2;
        }
        return arrayList3;
    }

    public static final int getDp(int i) {
        return (int) TypedValue.applyDimension(1, i, Resources.getSystem().getDisplayMetrics());
    }

    @Nullable
    public static final Drawable getDrawableByFile(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return Drawable.createFromPath(str);
    }

    @NotNull
    public static final <T> Triple<T, T, Object> go(@NotNull Pair<? extends T, ? extends T> pair, @NotNull Object value) {
        Intrinsics.checkNotNullParameter(pair, "<this>");
        Intrinsics.checkNotNullParameter(value, "value");
        return new Triple<>(pair.getFirst(), pair.getSecond(), value);
    }

    public static final void hapticFeedback(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.performHapticFeedback(0, 2);
    }

    public static final boolean isAlipayInstalled() {
        PackageManager packageManager = MyApplication.INSTANCE.getMInstance().getPackageManager();
        Intrinsics.checkNotNullExpressionValue(packageManager, "getPackageManager(...)");
        try {
            packageManager.getPackageInfo(c.q.hnadsb, 1);
            return true;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            log("判断是否安装支付宝" + Unit.INSTANCE);
            return false;
        }
    }

    public static final boolean isEquals(@NotNull Set<?> set, @NotNull Set<?> set2) {
        Intrinsics.checkNotNullParameter(set, "<this>");
        Intrinsics.checkNotNullParameter(set2, "set");
        if (set.size() != set2.size()) {
            return false;
        }
        return set.containsAll(set2);
    }

    public static final boolean isStartTimeOverThreeDays(long j, int i) {
        long serverDate = ServerDate.INSTANCE.getServerDate();
        long j2 = serverDate - j;
        log(String.valueOf(j2));
        int days = (int) TimeUnit.MILLISECONDS.toDays(j2);
        log(String.valueOf(days));
        Date date = new Date(j);
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        int i2 = calendar.get(11);
        int i3 = calendar.get(12);
        int i4 = calendar.get(13);
        calendar.setTimeInMillis(serverDate);
        int i5 = calendar.get(11);
        int i6 = calendar.get(12);
        return days > i || (days == i && (i5 > i2 || ((i5 == i2 && i6 > i3) || (i5 == i2 && i6 == i3 && calendar.get(13) >= i4))));
    }

    @NotNull
    public static final Object load(@NotNull ImageView imageView, @NotNull Object path) {
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        Intrinsics.checkNotNullParameter(path, "path");
        try {
            ViewTarget<ImageView, Drawable> into = Glide.with(imageView.getContext()).load(path).into(imageView);
            Intrinsics.checkNotNull(into);
            return into;
        } catch (Exception e) {
            e.printStackTrace();
            return Unit.INSTANCE;
        }
    }

    @NotNull
    public static final RequestBuilder<Drawable> loadInto(@NotNull ImageView imageView, @NotNull Object path) {
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        Intrinsics.checkNotNullParameter(path, "path");
        RequestBuilder<Drawable> load = Glide.with(imageView.getContext()).load(path);
        Intrinsics.checkNotNullExpressionValue(load, "load(...)");
        return load;
    }

    public static final void log(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        LogUtil.d(str, "日志打印");
    }

    @NotNull
    public static final String maskPhoneNumber(@NotNull String phoneNumber) {
        Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
        if (phoneNumber.length() <= 7) {
            return phoneNumber;
        }
        String substring = phoneNumber.substring(0, 3);
        Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
        String substring2 = phoneNumber.substring(phoneNumber.length() - 4);
        Intrinsics.checkNotNullExpressionValue(substring2, "substring(...)");
        return substring + StringsKt.repeat("*", phoneNumber.length() - 7) + substring2;
    }

    public static final /* synthetic */ <T> Intent newIndexIntent(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        Intrinsics.reifiedOperationMarker(4, ExifInterface.GPS_DIRECTION_TRUE);
        return new Intent(activity, (Class<?>) Object.class);
    }

    @Nullable
    public static final <T> T nextOrNull(@NotNull Iterator<? extends T> it) {
        Intrinsics.checkNotNullParameter(it, "<this>");
        if (it.hasNext()) {
            return it.next();
        }
        return null;
    }

    public static final void openAppInMarket(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String packageName = context.getPackageName();
        try {
            Intent intent = new Intent(CommonConstant.ACTION.HWID_SCHEME_URL, Uri.parse(BaseConstants.MARKET_PREFIX + packageName));
            intent.addFlags(268435456);
            context.startActivity(intent);
        } catch (ActivityNotFoundException unused) {
            Intent intent2 = new Intent(CommonConstant.ACTION.HWID_SCHEME_URL, Uri.parse("https://a.app.qq.com/o/simple.jsp?pkgname=" + packageName));
            intent2.addFlags(268435456);
            context.startActivity(intent2);
        }
    }

    public static final boolean progress(@NotNull final View view, @NotNull final View child, final float f) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(child, "child");
        return view.post(new Runnable() { // from class: oO0OO00
            @Override // java.lang.Runnable
            public final void run() {
                AppExtendKt.progress$lambda$6(child, view, f);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void progress$lambda$6(View child, View this_progress, float f) {
        Intrinsics.checkNotNullParameter(child, "$child");
        Intrinsics.checkNotNullParameter(this_progress, "$this_progress");
        ViewGroup.LayoutParams layoutParams = child.getLayoutParams();
        layoutParams.width = (int) (this_progress.getWidth() * ((Number) go(TuplesKt.to(Float.valueOf(1.0f), Float.valueOf(f)), f > 1.0f)).floatValue());
        child.setLayoutParams(layoutParams);
    }

    public static final long scaleSS(long j) {
        return (long) (new BigDecimal(String.valueOf(j / 1000.0f)).setScale(2, RoundingMode.DOWN).floatValue() * 1000);
    }

    @NotNull
    public static final List<LineBean> setMapLine(@NotNull final List<LineBean> list, @NotNull final IRunHistoryControlKt mapControl, @NotNull LifecycleOwner lifecycleOwner, @NotNull List<SWFixedPoint> mFivePoint, int i, int i2, @NotNull SWLatLng start, @NotNull SWLatLng end, @Nullable Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(mapControl, "mapControl");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(mFivePoint, "mFivePoint");
        Intrinsics.checkNotNullParameter(start, "start");
        Intrinsics.checkNotNullParameter(end, "end");
        collectEx(FlowKt.flow(new AppExtendKt$setMapLine$1$1(mapControl, mFivePoint, i, i2, start, end, list, function0, null)), lifecycleOwner, new Function1<Integer, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.utils.AppExtendKt$setMapLine$1$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                invoke(num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(int i3) {
                IRunHistoryControlKt.this.addLine(list.get(i3 - 1), list.get(i3));
            }
        });
        return list;
    }

    public static final void setOnClickListen(@NotNull final View view, final long j, @NotNull final Function0<Unit> method) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(method, "method");
        view.setOnClickListener(new View.OnClickListener() { // from class: oO0OO0O
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                AppExtendKt.setOnClickListen$lambda$10(view, j, method, view2);
            }
        });
    }

    public static /* synthetic */ void setOnClickListen$default(View view, long j, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            j = 1000;
        }
        setOnClickListen(view, j, function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setOnClickListen$lambda$10(View this_setOnClickListen, long j, Function0 method, View view) {
        Intrinsics.checkNotNullParameter(this_setOnClickListen, "$this_setOnClickListen");
        Intrinsics.checkNotNullParameter(method, "$method");
        long currentTimeMillis = System.currentTimeMillis();
        Object tag = this_setOnClickListen.getTag(this_setOnClickListen.getId());
        if (tag == null) {
            tag = 0L;
        }
        if (currentTimeMillis - ((Long) tag).longValue() > j) {
            this_setOnClickListen.setTag(this_setOnClickListen.getId(), Long.valueOf(System.currentTimeMillis()));
            method.invoke();
        }
    }

    public static final <T> void setTextSpan(@NotNull TextView textView, @NotNull String str, @NotNull Triple<? extends T, ? extends T, ? extends T>... spans) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Intrinsics.checkNotNullParameter(str, "str");
        Intrinsics.checkNotNullParameter(spans, "spans");
        SpannableString spannableString = new SpannableString(str);
        for (Triple<? extends T, ? extends T, ? extends T> triple : spans) {
            T third = triple.getThird();
            Intrinsics.checkNotNull(third, "null cannot be cast to non-null type kotlin.Any");
            spanAny(spannableString, third, Integer.parseInt(String.valueOf(triple.getFirst())), Integer.parseInt(String.valueOf(triple.getSecond())));
        }
        textView.setText(spannableString);
    }

    public static final void setVis(@NotNull List<View> list, int i) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            ((View) it.next()).setVisibility(i);
        }
    }

    public static final void spanAny(@NotNull SpannableString spannableString, @NotNull Object span, int i, int i2) {
        Intrinsics.checkNotNullParameter(spannableString, "<this>");
        Intrinsics.checkNotNullParameter(span, "span");
        spannableString.setSpan(span, i, i2, 33);
    }

    public static final long specifyTime(long j, @NotNull String time) {
        Intrinsics.checkNotNullParameter(time, "time");
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());
        String format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(Long.valueOf(j));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        String substring = format.substring(0, 10);
        Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
        Date parse = simpleDateFormat.parse(substring + PPSLabelView.Code + time);
        Intrinsics.checkNotNull(parse);
        return parse.getTime();
    }

    public static final /* synthetic */ <T extends Activity> void startActivityExt(Context context, Pair<String, ? extends Object>... parameter) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(parameter, "parameter");
        Intrinsics.reifiedOperationMarker(4, ExifInterface.GPS_DIRECTION_TRUE);
        Intent intent = new Intent(context, (Class<?>) Activity.class);
        for (Pair<String, ? extends Object> pair : parameter) {
            Object second = pair.getSecond();
            if (second instanceof String) {
                String first = pair.getFirst();
                Object second2 = pair.getSecond();
                Intrinsics.checkNotNull(second2, "null cannot be cast to non-null type kotlin.String");
                intent.putExtra(first, (String) second2);
            } else if (second instanceof Integer) {
                String first2 = pair.getFirst();
                Object second3 = pair.getSecond();
                Intrinsics.checkNotNull(second3, "null cannot be cast to non-null type kotlin.Int");
                intent.putExtra(first2, ((Integer) second3).intValue());
            } else if (second instanceof Long) {
                String first3 = pair.getFirst();
                Object second4 = pair.getSecond();
                Intrinsics.checkNotNull(second4, "null cannot be cast to non-null type kotlin.Long");
                intent.putExtra(first3, ((Long) second4).longValue());
            } else if (second instanceof Float) {
                String first4 = pair.getFirst();
                Object second5 = pair.getSecond();
                Intrinsics.checkNotNull(second5, "null cannot be cast to non-null type kotlin.Float");
                intent.putExtra(first4, ((Float) second5).floatValue());
            } else if (second instanceof Double) {
                String first5 = pair.getFirst();
                Object second6 = pair.getSecond();
                Intrinsics.checkNotNull(second6, "null cannot be cast to non-null type kotlin.Double");
                intent.putExtra(first5, ((Double) second6).doubleValue());
            } else if (second instanceof Serializable) {
                String first6 = pair.getFirst();
                Object second7 = pair.getSecond();
                Intrinsics.checkNotNull(second7, "null cannot be cast to non-null type java.io.Serializable");
                intent.putExtra(first6, (Serializable) second7);
            }
        }
        context.startActivity(intent);
    }

    public static final int toColor(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return Color.parseColor(str);
    }

    @NotNull
    public static final ForegroundColorSpan toForegroundColorSpan(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return new ForegroundColorSpan(toColor(str));
    }

    public static final /* synthetic */ <T> List<T> toList(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        List<JsonObject> list = (List) new Gson().fromJson(str, new AppExtendKt$toList$type$1().getType());
        ArrayList arrayList = new ArrayList();
        for (JsonObject jsonObject : list) {
            Gson gson = new Gson();
            Intrinsics.reifiedOperationMarker(4, ExifInterface.GPS_DIRECTION_TRUE);
            arrayList.add(gson.fromJson((JsonElement) jsonObject, (Class) Object.class));
        }
        return arrayList;
    }

    @NotNull
    public static final String toMD5(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        MessageDigest messageDigest = MessageDigest.getInstance("MD5");
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        byte[] digest = messageDigest.digest(bytes);
        Intrinsics.checkNotNull(digest);
        String lowerCase = ArraysKt.joinToString$default(digest, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) new Function1<Byte, CharSequence>() { // from class: com.zjwh.android_wh_physicalfitness.utils.AppExtendKt$toMD5$1
            @NotNull
            public final CharSequence invoke(byte b) {
                String format = String.format("%02X", Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1));
                Intrinsics.checkNotNullExpressionValue(format, "format(...)");
                return format;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ CharSequence invoke(Byte b) {
                return invoke(b.byteValue());
            }
        }, 30, (Object) null).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    @NotNull
    public static final RelativeSizeSpan toRelativeSizeSpan(float f) {
        return new RelativeSizeSpan(f);
    }

    public static final int toResourceColor(int i) {
        return ContextCompat.getColor(MyApplication.INSTANCE.getMInstance(), i);
    }

    @Nullable
    public static final Drawable toResourceDrawable(int i) {
        return ContextCompat.getDrawable(MyApplication.INSTANCE.getMInstance(), i);
    }

    @NotNull
    public static final String toResourceString(int i) {
        String string = MyApplication.INSTANCE.getMInstance().getString(i);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @NotNull
    public static final StyleSpan toStyleSpan(int i) {
        return new StyleSpan(i);
    }

    public static final void toast(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        ToastUtil.INSTANCE.show(str);
    }

    @NotNull
    public static final Map<String, String> transQueryMap(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            if (str.length() > 0) {
                for (String str2 : StringsKt.split$default((CharSequence) str, new String[]{"&"}, false, 0, 6, (Object) null)) {
                    if (str2.length() > 0) {
                        List split$default = StringsKt.split$default((CharSequence) str2, new String[]{ContainerUtils.KEY_VALUE_DELIMITER}, false, 0, 6, (Object) null);
                        if (split$default.size() > 1) {
                            linkedHashMap.put(split$default.get(0), split$default.get(1));
                        } else if (!split$default.isEmpty()) {
                            linkedHashMap.put(split$default.get(0), "");
                        }
                    }
                }
            }
        } catch (Exception unused) {
        }
        return linkedHashMap;
    }

    public static final void transTo(@NotNull View view, @NotNull View view2) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(view2, "view");
        view.getLocationOnScreen(new int[2]);
        view2.getLocationOnScreen(new int[2]);
        float height = (r2[1] - r1[1]) + ((view2.getHeight() - view.getHeight()) / 2);
        float width = (r2[0] - r1[0]) + ((view2.getWidth() - view.getWidth()) / 2);
        float height2 = view2.getHeight() / view.getHeight();
        float width2 = view2.getWidth() / view.getWidth();
        if (width2 < height2) {
            height2 = width2;
        }
        ViewPropertyAnimator animate = view.animate();
        animate.setDuration(800L);
        animate.translationY(height).translationX(width).scaleY(height2).scaleX(height2).start();
    }

    public static final void urlToDrawable(@NotNull final Context context, int i, @NotNull String url, @NotNull final Function1<? super BitmapDrawable, Unit> onResourceReady, @NotNull final Function0<Unit> onLoadCleared) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(onResourceReady, "onResourceReady");
        Intrinsics.checkNotNullParameter(onLoadCleared, "onLoadCleared");
        Glide.with(context).asBitmap().load(url).error(i).placeholder(i).diskCacheStrategy(DiskCacheStrategy.ALL).into((RequestBuilder) new CustomTarget<Bitmap>() { // from class: com.zjwh.android_wh_physicalfitness.utils.AppExtendKt$urlToDrawable$1
            @Override // com.bumptech.glide.request.target.Target
            public void onLoadCleared(@Nullable Drawable placeholder) {
                onLoadCleared.invoke();
            }

            @Override // com.bumptech.glide.request.target.Target
            public /* bridge */ /* synthetic */ void onResourceReady(Object obj, Transition transition) {
                onResourceReady((Bitmap) obj, (Transition<? super Bitmap>) transition);
            }

            public void onResourceReady(@NotNull Bitmap resource, @Nullable Transition<? super Bitmap> transition) {
                Intrinsics.checkNotNullParameter(resource, "resource");
                onResourceReady.invoke(new BitmapDrawable(context.getResources(), resource));
            }
        });
    }

    @NotNull
    public static final RequestBody covertRequestBody(@NotNull HashMap<Object, Object> hashMap) {
        Intrinsics.checkNotNullParameter(hashMap, "<this>");
        RequestBody.Companion companion = RequestBody.INSTANCE;
        String json = new Gson().toJson(hashMap);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return companion.create(json, MediaType.INSTANCE.get("application/json;charset=utf-8"));
    }

    public static final <T> T go(@NotNull Pair<? extends T, ? extends T> pair, boolean z) {
        Intrinsics.checkNotNullParameter(pair, "<this>");
        return z ? pair.getFirst() : pair.getSecond();
    }

    public static final void log(@NotNull String str, @NotNull String tag) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(tag, "tag");
        LogUtil.d(str, tag);
    }

    public static final /* synthetic */ <T> Intent newIndexIntent(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        Context requireContext = fragment.requireContext();
        Intrinsics.reifiedOperationMarker(4, ExifInterface.GPS_DIRECTION_TRUE);
        return new Intent(requireContext, (Class<?>) Object.class);
    }

    public static final double scaleSS(double d, int i) {
        return new BigDecimal(String.valueOf(d)).setScale(i, 4).doubleValue();
    }

    public static final float ceilToPrecision(float f) {
        return (float) ceilToPrecision(f);
    }

    @NotNull
    public static final <T> Job collectEx(@NotNull Flow<? extends T> flow, @NotNull Function1<? super T, Unit> block) {
        Job launch$default;
        Intrinsics.checkNotNullParameter(flow, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        launch$default = BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getIO(), null, new AppExtendKt$collectEx$2(flow, block, null), 2, null);
        return launch$default;
    }

    @NotNull
    public static final RequestBody covertRequestBody(@NotNull Map<?, ?> map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        RequestBody.Companion companion = RequestBody.INSTANCE;
        String json = new Gson().toJson(map);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return companion.create(json, MediaType.INSTANCE.get("application/json;charset=utf-8"));
    }

    public static final int getDp(@NotNull Number number) {
        Intrinsics.checkNotNullParameter(number, "<this>");
        return (int) TypedValue.applyDimension(1, number.floatValue(), Resources.getSystem().getDisplayMetrics());
    }

    public static final void setVis(@NotNull View[] viewArr, int i) {
        Intrinsics.checkNotNullParameter(viewArr, "<this>");
        for (View view : viewArr) {
            view.setVisibility(i);
        }
    }

    @NotNull
    public static final <T> CharSequence setTextSpan(@NotNull String str, @NotNull Triple<? extends T, ? extends T, ? extends T>... spans) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(spans, "spans");
        SpannableString spannableString = new SpannableString(str);
        for (Triple<? extends T, ? extends T, ? extends T> triple : spans) {
            T third = triple.getThird();
            Intrinsics.checkNotNull(third, "null cannot be cast to non-null type kotlin.Any");
            spanAny(spannableString, third, Integer.parseInt(String.valueOf(triple.getFirst())), Integer.parseInt(String.valueOf(triple.getSecond())));
        }
        return spannableString;
    }

    public static final float getDp(float f) {
        return TypedValue.applyDimension(1, f, Resources.getSystem().getDisplayMetrics());
    }

    public static final void setVis(@NotNull ArrayList<View> arrayList, int i) {
        Intrinsics.checkNotNullParameter(arrayList, "<this>");
        Iterator<T> it = arrayList.iterator();
        while (it.hasNext()) {
            ((View) it.next()).setVisibility(i);
        }
    }

    public static final void setTextSpan(@NotNull TextView textView, @NotNull String str, @NotNull Function1<? super SpannableString, Unit> block) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Intrinsics.checkNotNullParameter(str, "str");
        Intrinsics.checkNotNullParameter(block, "block");
        SpannableString spannableString = new SpannableString(str);
        block.invoke(spannableString);
        textView.setText(spannableString);
    }
}
