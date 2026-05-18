package com.zjwh.android_wh_physicalfitness.utils;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.openalliance.ad.constant.br;
import com.obs.services.internal.Constants;
import com.zjwh.android_wh_physicalfitness.R;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b*\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010C\u001a\u00020\u00042\u0006\u0010D\u001a\u00020EJ \u0010F\u001a\u00020\u00042\u0006\u0010G\u001a\u00020\u00042\u0006\u0010H\u001a\u00020\u00042\b\u0010I\u001a\u0004\u0018\u00010\u0004J\u000e\u0010J\u001a\u00020\u00042\u0006\u0010K\u001a\u00020\u0004J\u0018\u0010L\u001a\u00020\u00042\u0006\u0010K\u001a\u00020\u00042\b\u0010I\u001a\u0004\u0018\u00010MJ\u0016\u0010L\u001a\u00020\u00042\u0006\u0010K\u001a\u00020\u00042\u0006\u0010I\u001a\u00020EJ\u0010\u0010N\u001a\u00020E2\b\u0010O\u001a\u0004\u0018\u00010\u0004J\u0010\u0010P\u001a\u00020E2\b\u0010O\u001a\u0004\u0018\u00010\u0004J\u000e\u0010Q\u001a\u00020\u00042\u0006\u0010O\u001a\u00020EJ\u000e\u0010R\u001a\u00020\u00042\u0006\u0010O\u001a\u00020EJ\u000e\u0010S\u001a\u00020\u00042\u0006\u0010O\u001a\u00020EJ\u000e\u0010T\u001a\u00020\u00042\u0006\u0010U\u001a\u00020EJ\u000e\u0010V\u001a\u00020\u00042\u0006\u0010U\u001a\u00020EJ\u000e\u0010W\u001a\u00020\u00042\u0006\u0010U\u001a\u00020EJ\u000e\u0010X\u001a\u00020\u00042\u0006\u0010Y\u001a\u00020\u0004J\u000e\u0010Z\u001a\u00020\u001a2\u0006\u0010K\u001a\u00020\u0004J\u000e\u0010[\u001a\u00020\u00042\u0006\u0010\\\u001a\u00020EJ\u0016\u0010]\u001a\u00020\u00042\u0006\u0010^\u001a\u00020_2\u0006\u0010U\u001a\u00020EJ\u0014\u0010`\u001a\u00020E2\f\u0010a\u001a\b\u0012\u0004\u0012\u00020E0bJ\u000e\u0010c\u001a\u00020\u00042\u0006\u0010d\u001a\u00020eJ\u0018\u0010f\u001a\u00020\u00042\u0006\u0010^\u001a\u00020_2\b\u0010g\u001a\u0004\u0018\u00010\u0004J\u000e\u0010h\u001a\u00020e2\u0006\u0010O\u001a\u00020\u0004J\u0016\u0010i\u001a\u00020j2\u0006\u0010k\u001a\u00020E2\u0006\u0010l\u001a\u00020EJ\u0016\u0010i\u001a\u00020j2\u0006\u0010k\u001a\u00020\u00042\u0006\u0010l\u001a\u00020EJ\u000e\u0010m\u001a\u00020j2\u0006\u0010n\u001a\u00020EJ\u001a\u0010o\u001a\u0004\u0018\u00010M2\u0006\u0010K\u001a\u00020\u00042\b\u0010I\u001a\u0004\u0018\u00010\u0004J\u0018\u0010p\u001a\u00020E2\u0006\u0010K\u001a\u00020\u00042\b\u0010I\u001a\u0004\u0018\u00010\u0004J\u0010\u0010q\u001a\u0004\u0018\u00010\u00042\u0006\u0010\\\u001a\u00020EJ \u0010r\u001a\u0014\u0012\u0004\u0012\u00020e\u0012\u0004\u0012\u00020e\u0012\u0004\u0012\u00020e0s2\u0006\u0010t\u001a\u00020ER\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u001b\u0010\u0019\u001a\u00020\u001a8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001b\u0010\u001cR\u001b\u0010\u001f\u001a\u00020\u001a8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\u001e\u001a\u0004\b \u0010\u001cR\u001b\u0010\"\u001a\u00020\u001a8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b$\u0010\u001e\u001a\u0004\b#\u0010\u001cR\u001b\u0010%\u001a\u00020\u001a8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b'\u0010\u001e\u001a\u0004\b&\u0010\u001cR\u001b\u0010(\u001a\u00020\u001a8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b*\u0010\u001e\u001a\u0004\b)\u0010\u001cR\u001b\u0010+\u001a\u00020\u001a8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b-\u0010\u001e\u001a\u0004\b,\u0010\u001cR\u001b\u0010.\u001a\u00020\u001a8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b0\u0010\u001e\u001a\u0004\b/\u0010\u001cR\u001b\u00101\u001a\u00020\u001a8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b3\u0010\u001e\u001a\u0004\b2\u0010\u001cR\u001b\u00104\u001a\u00020\u001a8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b6\u0010\u001e\u001a\u0004\b5\u0010\u001cR\u001b\u00107\u001a\u00020\u001a8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b9\u0010\u001e\u001a\u0004\b8\u0010\u001cR\u001b\u0010:\u001a\u00020\u001a8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b<\u0010\u001e\u001a\u0004\b;\u0010\u001cR\u001b\u0010=\u001a\u00020\u001a8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b?\u0010\u001e\u001a\u0004\b>\u0010\u001cR\u001b\u0010@\u001a\u00020\u001a8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bB\u0010\u001e\u001a\u0004\bA\u0010\u001c¨\u0006u"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/DateUtil;", "", "()V", "FORMAT_TYPE_D", "", "FORMAT_TYPE_EEEE", "FORMAT_TYPE_EEEEHM", "FORMAT_TYPE_HM", "FORMAT_TYPE_HMS", "FORMAT_TYPE_MD", "FORMAT_TYPE_MDEEEE", "FORMAT_TYPE_MDHM", "FORMAT_TYPE_MD_2", "FORMAT_TYPE_MD_HM", "FORMAT_TYPE_MS", "FORMAT_TYPE_N_Y_R", "FORMAT_TYPE_YM", "FORMAT_TYPE_YMD", "FORMAT_TYPE_YMDH", "FORMAT_TYPE_YMDHM", "FORMAT_TYPE_YMDHM2", "FORMAT_TYPE_YMDHMS", "FORMAT_TYPE_YMD_2", "FORMAT_TYPE_YMD_3", "FORMAT_TYPE_YM_2", "HHMMSS", "Ljava/text/SimpleDateFormat;", "getHHMMSS", "()Ljava/text/SimpleDateFormat;", "HHMMSS$delegate", "Lkotlin/Lazy;", "HHMMSS_FORMAT", "getHHMMSS_FORMAT", "HHMMSS_FORMAT$delegate", "MMDD_HHMM", "getMMDD_HHMM", "MMDD_HHMM$delegate", "MMSS", "getMMSS", "MMSS$delegate", "MMSS_s", "getMMSS_s", "MMSS_s$delegate", "YYMMSS", "getYYMMSS", "YYMMSS$delegate", "YYMMSSStyle1", "getYYMMSSStyle1", "YYMMSSStyle1$delegate", "YYMMSS_2", "getYYMMSS_2", "YYMMSS_2$delegate", "YYYYMMDDHHMMSSSSS", "getYYYYMMDDHHMMSSSSS", "YYYYMMDDHHMMSSSSS$delegate", "YYYYMMDDHHMMSS_FORMAT", "getYYYYMMDDHHMMSS_FORMAT", "YYYYMMDDHHMMSS_FORMAT$delegate", "YYYYMMDDHHMMSS_FORMAT1", "getYYYYMMDDHHMMSS_FORMAT1", "YYYYMMDDHHMMSS_FORMAT1$delegate", "YYYYMMDDHHMMSS_FORMAT2", "getYYYYMMDDHHMMSS_FORMAT2", "YYYYMMDDHHMMSS_FORMAT2$delegate", "YYYYMMDDHHMMSS_FORMAT3", "getYYYYMMDDHHMMSS_FORMAT3", "YYYYMMDDHHMMSS_FORMAT3$delegate", "add0", "number", "", "changeDateFormat", "originalMat", "resultMat", "date", "currentDateFormat", "formatStr", "dateFormat", "Ljava/util/Date;", "dateTimeToTimeStamp", "dateTime", "dateTimeToTimeStamp2", "formatDate2ChatFriendly", "formatDate2ChatWithFriendly", "formatDate2Friendly", "formatDate2HourMinSen", CrashHianalyticsData.TIME, "formatDate3HourMinSen", "formatDate4HourMinSen", "getCreateFileName", Constants.ObsRequestParams.PREFIX, "getDateFormat", "getDayOfWeekByTime", "timeStamp", "getLeftTime", "context", "Landroid/content/Context;", "getMax", "arr", "", "getTime", "second", "", "getTimeOver", br.f.h, "getTimeOver3", "isSameDay", "", "date1", "date2", "isToday", "currentTime", "string2Date", "string2TimeMillis", "timeStampToDateTime", "timestampToYMD", "Lkotlin/Triple;", "timestamp", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class DateUtil {

    @NotNull
    public static final String FORMAT_TYPE_D = "dd";

    @NotNull
    public static final String FORMAT_TYPE_EEEE = "EEEE";

    @NotNull
    public static final String FORMAT_TYPE_EEEEHM = "EEEE HH:mm";

    @NotNull
    public static final String FORMAT_TYPE_HM = "HH:mm";

    @NotNull
    public static final String FORMAT_TYPE_HMS = "HH:mm:ss";

    @NotNull
    public static final String FORMAT_TYPE_MD = "MM月dd日";

    @NotNull
    public static final String FORMAT_TYPE_MDEEEE = "MM月dd日 EEEE";

    @NotNull
    public static final String FORMAT_TYPE_MDHM = "MM.dd HH:mm";

    @NotNull
    public static final String FORMAT_TYPE_MD_2 = "MM.dd";

    @NotNull
    public static final String FORMAT_TYPE_MD_HM = "MM月dd日 HH:mm";

    @NotNull
    public static final String FORMAT_TYPE_MS = "mm:ss";

    @NotNull
    public static final String FORMAT_TYPE_N_Y_R = "yyyy年MM月dd日";

    @NotNull
    public static final String FORMAT_TYPE_YM = "yyyy年MM月";

    @NotNull
    public static final String FORMAT_TYPE_YMD = "yyyyMMdd";

    @NotNull
    public static final String FORMAT_TYPE_YMDH = "yyyyMMddHH";

    @NotNull
    public static final String FORMAT_TYPE_YMDHM = "yyyy.MM.dd HH:mm";

    @NotNull
    public static final String FORMAT_TYPE_YMDHM2 = "yyyy/MM/dd HH:mm";

    @NotNull
    public static final String FORMAT_TYPE_YMDHMS = "yyyy-MM-dd HH:mm:ss";

    @NotNull
    public static final String FORMAT_TYPE_YMD_2 = "yyyy.MM.dd";

    @NotNull
    public static final String FORMAT_TYPE_YMD_3 = "yyyy-MM-dd";

    @NotNull
    public static final String FORMAT_TYPE_YM_2 = "yyyy-MM";

    @NotNull
    public static final DateUtil INSTANCE = new DateUtil();

    /* renamed from: YYYYMMDDHHMMSS_FORMAT$delegate, reason: from kotlin metadata */
    @NotNull
    private static final Lazy YYYYMMDDHHMMSS_FORMAT = LazyKt.lazy(new Function0<SimpleDateFormat>() { // from class: com.zjwh.android_wh_physicalfitness.utils.DateUtil$YYYYMMDDHHMMSS_FORMAT$2
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final SimpleDateFormat invoke() {
            return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());
        }
    });

    /* renamed from: YYYYMMDDHHMMSS_FORMAT1$delegate, reason: from kotlin metadata */
    @NotNull
    private static final Lazy YYYYMMDDHHMMSS_FORMAT1 = LazyKt.lazy(new Function0<SimpleDateFormat>() { // from class: com.zjwh.android_wh_physicalfitness.utils.DateUtil$YYYYMMDDHHMMSS_FORMAT1$2
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final SimpleDateFormat invoke() {
            return new SimpleDateFormat("yyyy.MM.dd HH:mm:ss", Locale.getDefault());
        }
    });

    /* renamed from: YYYYMMDDHHMMSS_FORMAT2$delegate, reason: from kotlin metadata */
    @NotNull
    private static final Lazy YYYYMMDDHHMMSS_FORMAT2 = LazyKt.lazy(new Function0<SimpleDateFormat>() { // from class: com.zjwh.android_wh_physicalfitness.utils.DateUtil$YYYYMMDDHHMMSS_FORMAT2$2
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final SimpleDateFormat invoke() {
            return new SimpleDateFormat(DateUtil.FORMAT_TYPE_YMDHM, Locale.getDefault());
        }
    });

    /* renamed from: YYYYMMDDHHMMSS_FORMAT3$delegate, reason: from kotlin metadata */
    @NotNull
    private static final Lazy YYYYMMDDHHMMSS_FORMAT3 = LazyKt.lazy(new Function0<SimpleDateFormat>() { // from class: com.zjwh.android_wh_physicalfitness.utils.DateUtil$YYYYMMDDHHMMSS_FORMAT3$2
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final SimpleDateFormat invoke() {
            return new SimpleDateFormat("yyyy/MM/dd HH:mm:ss", Locale.getDefault());
        }
    });

    /* renamed from: HHMMSS_FORMAT$delegate, reason: from kotlin metadata */
    @NotNull
    private static final Lazy HHMMSS_FORMAT = LazyKt.lazy(new Function0<SimpleDateFormat>() { // from class: com.zjwh.android_wh_physicalfitness.utils.DateUtil$HHMMSS_FORMAT$2
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final SimpleDateFormat invoke() {
            return new SimpleDateFormat("HH:mm:ss", Locale.getDefault());
        }
    });

    /* renamed from: MMDD_HHMM$delegate, reason: from kotlin metadata */
    @NotNull
    private static final Lazy MMDD_HHMM = LazyKt.lazy(new Function0<SimpleDateFormat>() { // from class: com.zjwh.android_wh_physicalfitness.utils.DateUtil$MMDD_HHMM$2
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final SimpleDateFormat invoke() {
            return new SimpleDateFormat("MM-dd HH:mm", Locale.getDefault());
        }
    });

    /* renamed from: MMSS_s$delegate, reason: from kotlin metadata */
    @NotNull
    private static final Lazy MMSS_s = LazyKt.lazy(new Function0<SimpleDateFormat>() { // from class: com.zjwh.android_wh_physicalfitness.utils.DateUtil$MMSS_s$2
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final SimpleDateFormat invoke() {
            return new SimpleDateFormat("mm:ss.S", Locale.getDefault());
        }
    });

    /* renamed from: MMSS$delegate, reason: from kotlin metadata */
    @NotNull
    private static final Lazy MMSS = LazyKt.lazy(new Function0<SimpleDateFormat>() { // from class: com.zjwh.android_wh_physicalfitness.utils.DateUtil$MMSS$2
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final SimpleDateFormat invoke() {
            return new SimpleDateFormat(DateUtil.FORMAT_TYPE_MS, Locale.getDefault());
        }
    });

    /* renamed from: HHMMSS$delegate, reason: from kotlin metadata */
    @NotNull
    private static final Lazy HHMMSS = LazyKt.lazy(new Function0<SimpleDateFormat>() { // from class: com.zjwh.android_wh_physicalfitness.utils.DateUtil$HHMMSS$2
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final SimpleDateFormat invoke() {
            return new SimpleDateFormat("hh:mm:ss", Locale.getDefault());
        }
    });

    /* renamed from: YYMMSS$delegate, reason: from kotlin metadata */
    @NotNull
    private static final Lazy YYMMSS = LazyKt.lazy(new Function0<SimpleDateFormat>() { // from class: com.zjwh.android_wh_physicalfitness.utils.DateUtil$YYMMSS$2
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final SimpleDateFormat invoke() {
            return new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
        }
    });

    /* renamed from: YYMMSS_2$delegate, reason: from kotlin metadata */
    @NotNull
    private static final Lazy YYMMSS_2 = LazyKt.lazy(new Function0<SimpleDateFormat>() { // from class: com.zjwh.android_wh_physicalfitness.utils.DateUtil$YYMMSS_2$2
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final SimpleDateFormat invoke() {
            return new SimpleDateFormat("yyyy/MM/dd", Locale.getDefault());
        }
    });

    /* renamed from: YYMMSSStyle1$delegate, reason: from kotlin metadata */
    @NotNull
    private static final Lazy YYMMSSStyle1 = LazyKt.lazy(new Function0<SimpleDateFormat>() { // from class: com.zjwh.android_wh_physicalfitness.utils.DateUtil$YYMMSSStyle1$2
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final SimpleDateFormat invoke() {
            return new SimpleDateFormat(DateUtil.FORMAT_TYPE_YMD_2, Locale.getDefault());
        }
    });

    /* renamed from: YYYYMMDDHHMMSSSSS$delegate, reason: from kotlin metadata */
    @NotNull
    private static final Lazy YYYYMMDDHHMMSSSSS = LazyKt.lazy(new Function0<SimpleDateFormat>() { // from class: com.zjwh.android_wh_physicalfitness.utils.DateUtil$YYYYMMDDHHMMSSSSS$2
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final SimpleDateFormat invoke() {
            return new SimpleDateFormat("yyyyMMddHHmmssSSS", Locale.getDefault());
        }
    });

    private DateUtil() {
    }

    @NotNull
    public final String add0(long number) {
        String valueOf = String.valueOf(number);
        if (number >= 10) {
            return valueOf;
        }
        return "0" + valueOf;
    }

    @NotNull
    public final String changeDateFormat(@NotNull String originalMat, @NotNull String resultMat, @Nullable String date) {
        Intrinsics.checkNotNullParameter(originalMat, "originalMat");
        Intrinsics.checkNotNullParameter(resultMat, "resultMat");
        if (TextUtils.isEmpty(date)) {
            return "";
        }
        try {
            return dateFormat(resultMat, string2Date(originalMat, date));
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    @NotNull
    public final String currentDateFormat(@NotNull String formatStr) {
        Intrinsics.checkNotNullParameter(formatStr, "formatStr");
        String format = getDateFormat(formatStr).format(new Date());
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return format;
    }

    @NotNull
    public final String dateFormat(@NotNull String formatStr, long date) {
        Intrinsics.checkNotNullParameter(formatStr, "formatStr");
        if (date <= 0) {
            return "";
        }
        String format = getDateFormat(formatStr).format(Long.valueOf(date));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return format;
    }

    public final long dateTimeToTimeStamp(@Nullable String dateTime) {
        try {
            Date parse = getYYYYMMDDHHMMSS_FORMAT().parse(dateTime);
            Intrinsics.checkNotNullExpressionValue(parse, "parse(...)");
            return parse.getTime() / 1000;
        } catch (ParseException e) {
            e.printStackTrace();
            return 0L;
        }
    }

    public final long dateTimeToTimeStamp2(@Nullable String dateTime) {
        try {
            return getYYMMSS().parse(dateTime).getTime();
        } catch (ParseException e) {
            e.printStackTrace();
            return 0L;
        }
    }

    @NotNull
    public final String formatDate2ChatFriendly(long dateTime) {
        Date date = new Date(dateTime);
        Calendar calendar = Calendar.getInstance();
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTime(date);
        SimpleDateFormat dateFormat = getDateFormat(FORMAT_TYPE_YMD_2);
        int i = calendar.get(6);
        int i2 = calendar2.get(6);
        boolean z = (Math.abs((double) (i - i2)) <= 7.0d && i2 > (calendar.get(6) - calendar.get(7)) + 1) || calendar.get(7) == 1;
        boolean z2 = calendar.get(1) == calendar2.get(1);
        String format = dateFormat.format(calendar.getTime());
        calendar.add(5, -1);
        String format2 = dateFormat.format(calendar.getTime());
        String format3 = dateFormat.format(date);
        if (Intrinsics.areEqual(format, format3)) {
            return dateFormat(FORMAT_TYPE_HM, date);
        }
        if (Intrinsics.areEqual(format2, format3)) {
            return "昨天";
        }
        if (z) {
            return dateFormat(FORMAT_TYPE_EEEE, date);
        }
        if (z2) {
            return dateFormat(FORMAT_TYPE_MD_2, date);
        }
        String format4 = dateFormat.format(date);
        Intrinsics.checkNotNull(format4);
        return format4;
    }

    @NotNull
    public final String formatDate2ChatWithFriendly(long dateTime) {
        Date date = new Date(dateTime);
        Calendar calendar = Calendar.getInstance();
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTime(date);
        SimpleDateFormat dateFormat = getDateFormat(FORMAT_TYPE_YMD_2);
        String format = dateFormat.format(calendar.getTime());
        String format2 = dateFormat.format(date);
        int i = calendar.get(6);
        int i2 = calendar2.get(6);
        boolean z = true;
        int i3 = (calendar.get(6) - calendar.get(7)) + 1;
        if ((Math.abs(i - i2) > 7.0d || i2 <= i3) && calendar.get(7) != 1) {
            z = false;
        }
        return Intrinsics.areEqual(format, format2) ? dateFormat(FORMAT_TYPE_HM, date) : z ? dateFormat(FORMAT_TYPE_EEEEHM, date) : dateFormat(FORMAT_TYPE_YMDHM, date);
    }

    @NotNull
    public final String formatDate2Friendly(long dateTime) {
        Date date = new Date(dateTime);
        Calendar calendar = Calendar.getInstance();
        SimpleDateFormat dateFormat = getDateFormat(FORMAT_TYPE_YMD_2);
        SimpleDateFormat dateFormat2 = getDateFormat(FORMAT_TYPE_YMDHM);
        if (!Intrinsics.areEqual(dateFormat.format(calendar.getTime()), dateFormat.format(date))) {
            String format = dateFormat2.format(date);
            Intrinsics.checkNotNullExpressionValue(format, "format(...)");
            return format;
        }
        int timeInMillis = (int) ((calendar.getTimeInMillis() - date.getTime()) / 3600000);
        if (timeInMillis == 0) {
            long timeInMillis2 = (calendar.getTimeInMillis() - date.getTime()) / 60000;
            if (timeInMillis2 < 1) {
                return "刚刚";
            }
            return timeInMillis2 + "分钟前";
        }
        if (timeInMillis >= 3) {
            String format2 = dateFormat2.format(date);
            Intrinsics.checkNotNullExpressionValue(format2, "format(...)");
            return format2;
        }
        return timeInMillis + "小时前";
    }

    @NotNull
    public final String formatDate2HourMinSen(long time) {
        StringBuilder sb = new StringBuilder();
        long j = 3600;
        long j2 = time / j;
        long j3 = time % j;
        long j4 = 60;
        long j5 = j3 / j4;
        long j6 = j3 % j4;
        if (j2 > 0) {
            sb.append(j2);
            sb.append("小时");
        }
        if (j5 > 0) {
            sb.append(j5);
            sb.append("分钟");
        }
        if (j6 > 0) {
            sb.append(j6);
            sb.append("秒");
        }
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        return sb2;
    }

    @NotNull
    public final String formatDate3HourMinSen(long time) {
        StringBuilder sb = new StringBuilder();
        long j = time / 86400;
        long j2 = 3600;
        long j3 = time / j2;
        long j4 = (time % j2) / 60;
        if (j > 0) {
            sb.append(j);
            sb.append("天");
        }
        if (j3 > 0) {
            sb.append(j3);
            sb.append("时");
        }
        if (j4 > 0) {
            sb.append(j4);
            sb.append("分");
        }
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        return sb2;
    }

    @NotNull
    public final String formatDate4HourMinSen(long time) {
        StringBuilder sb = new StringBuilder();
        long j = 3600;
        long j2 = time / j;
        long j3 = time % j;
        long j4 = 60;
        long j5 = j3 / j4;
        long j6 = j3 % j4;
        if (j2 > 0) {
            sb.append(j2);
            sb.append("H");
        }
        if (j5 > 0) {
            sb.append(j5);
            sb.append("m");
        }
        if (j6 > 0) {
            sb.append(j6);
            sb.append("s");
        }
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        return sb2;
    }

    @NotNull
    public final String getCreateFileName(@NotNull String prefix) {
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        return prefix + new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.CHINA).format(Long.valueOf(System.currentTimeMillis()));
    }

    @NotNull
    public final SimpleDateFormat getDateFormat(@NotNull String formatStr) {
        Intrinsics.checkNotNullParameter(formatStr, "formatStr");
        return new SimpleDateFormat(formatStr, Locale.CHINA);
    }

    @NotNull
    public final String getDayOfWeekByTime(long timeStamp) {
        Calendar.getInstance().setTime(new Date(timeStamp));
        switch (r0.get(7) - 1) {
            case 1:
                return "星期一";
            case 2:
                return "星期二";
            case 3:
                return "星期三";
            case 4:
                return "星期四";
            case 5:
                return "星期五";
            case 6:
                return "星期六";
            case 7:
                return "星期日";
            default:
                return "未知";
        }
    }

    @NotNull
    public final SimpleDateFormat getHHMMSS() {
        return (SimpleDateFormat) HHMMSS.getValue();
    }

    @NotNull
    public final SimpleDateFormat getHHMMSS_FORMAT() {
        return (SimpleDateFormat) HHMMSS_FORMAT.getValue();
    }

    @NotNull
    public final String getLeftTime(@NotNull Context context, long time) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (time == 0) {
            return "";
        }
        int currentTimeMillis = (int) ((System.currentTimeMillis() - time) / 1000);
        if (currentTimeMillis < 0) {
            currentTimeMillis = 0;
        }
        if (currentTimeMillis < 60) {
            if (currentTimeMillis < 30) {
                return "刚刚";
            }
            String string = context.getString(R.string.before_second, Integer.valueOf(currentTimeMillis));
            Intrinsics.checkNotNull(string);
            return string;
        }
        int i = currentTimeMillis / 60;
        if (i > 15) {
            return "";
        }
        String string2 = context.getString(R.string.before_min, Integer.valueOf(i));
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        return string2;
    }

    @NotNull
    public final SimpleDateFormat getMMDD_HHMM() {
        return (SimpleDateFormat) MMDD_HHMM.getValue();
    }

    @NotNull
    public final SimpleDateFormat getMMSS() {
        return (SimpleDateFormat) MMSS.getValue();
    }

    @NotNull
    public final SimpleDateFormat getMMSS_s() {
        return (SimpleDateFormat) MMSS_s.getValue();
    }

    public final long getMax(@NotNull List<Long> arr) {
        Intrinsics.checkNotNullParameter(arr, "arr");
        long longValue = arr.get(0).longValue();
        int size = arr.size();
        for (int i = 1; i < size; i++) {
            if (arr.get(i).longValue() > longValue) {
                longValue = arr.get(i).longValue();
            }
        }
        return longValue;
    }

    @NotNull
    public final String getTime(int second) {
        if (second < 10) {
            return "00:00:0" + second;
        }
        if (second < 60) {
            return "00:00:" + second;
        }
        if (second < 3600) {
            int i = second / 60;
            int i2 = second - (i * 60);
            if (i >= 10) {
                if (i2 < 10) {
                    return i + ":0" + i2;
                }
                return i + ":" + i2;
            }
            if (i2 < 10) {
                return "0" + i + ":0" + i2;
            }
            return "0" + i + ":" + i2;
        }
        int i3 = second / 3600;
        int i4 = second - (i3 * 3600);
        int i5 = i4 / 60;
        int i6 = i4 - (i5 * 60);
        if (i3 >= 10) {
            if (i5 >= 10) {
                if (i6 < 10) {
                    return i3 + i5 + ":0" + i6;
                }
                return i3 + i5 + ":" + i6;
            }
            if (i6 < 10) {
                return i3 + ":0" + i5 + ":0" + i6;
            }
            return i3 + ":0" + i5 + ":" + i6;
        }
        if (i5 >= 10) {
            if (i6 < 10) {
                return "0" + i3 + i5 + ":0" + i6;
            }
            return "0" + i3 + i5 + ":" + i6;
        }
        if (i6 < 10) {
            return "0" + i3 + ":0" + i5 + ":0" + i6;
        }
        return "0" + i3 + ":0" + i5 + ":" + i6;
    }

    @NotNull
    public final String getTimeOver(@NotNull Context context, @Nullable String endTime) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            if (TextUtils.isEmpty(endTime)) {
                return "";
            }
            Date string2Date = string2Date("yyyy-MM-dd HH:mm:ss", endTime);
            long currentTimeMillis = System.currentTimeMillis();
            Intrinsics.checkNotNull(string2Date);
            int time = (int) (((currentTimeMillis - string2Date.getTime()) / 1000) / 60);
            if (time <= 1) {
                String string = context.getString(R.string.just_now);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                return string;
            }
            if (time > 15) {
                return dateFormat(FORMAT_TYPE_HM, string2Date);
            }
            String string2 = context.getString(R.string.before_min, Integer.valueOf(time));
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            return string2;
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    public final int getTimeOver3(@NotNull String dateTime) {
        Intrinsics.checkNotNullParameter(dateTime, "dateTime");
        try {
            if (TextUtils.isEmpty(dateTime)) {
                return 0;
            }
            String substring = dateTime.substring(0, 17);
            Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
            return (int) ((System.currentTimeMillis() - string2TimeMillis("yyyy-MM-dd HH:mm:ss", substring + "00")) / 1000);
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    @NotNull
    public final SimpleDateFormat getYYMMSS() {
        return (SimpleDateFormat) YYMMSS.getValue();
    }

    @NotNull
    public final SimpleDateFormat getYYMMSSStyle1() {
        return (SimpleDateFormat) YYMMSSStyle1.getValue();
    }

    @NotNull
    public final SimpleDateFormat getYYMMSS_2() {
        return (SimpleDateFormat) YYMMSS_2.getValue();
    }

    @NotNull
    public final SimpleDateFormat getYYYYMMDDHHMMSSSSS() {
        return (SimpleDateFormat) YYYYMMDDHHMMSSSSS.getValue();
    }

    @NotNull
    public final SimpleDateFormat getYYYYMMDDHHMMSS_FORMAT() {
        return (SimpleDateFormat) YYYYMMDDHHMMSS_FORMAT.getValue();
    }

    @NotNull
    public final SimpleDateFormat getYYYYMMDDHHMMSS_FORMAT1() {
        return (SimpleDateFormat) YYYYMMDDHHMMSS_FORMAT1.getValue();
    }

    @NotNull
    public final SimpleDateFormat getYYYYMMDDHHMMSS_FORMAT2() {
        return (SimpleDateFormat) YYYYMMDDHHMMSS_FORMAT2.getValue();
    }

    @NotNull
    public final SimpleDateFormat getYYYYMMDDHHMMSS_FORMAT3() {
        return (SimpleDateFormat) YYYYMMDDHHMMSS_FORMAT3.getValue();
    }

    public final boolean isSameDay(@NotNull String date1, long date2) {
        Intrinsics.checkNotNullParameter(date1, "date1");
        return Intrinsics.areEqual(date1, getYYMMSS().format(Long.valueOf(date2)));
    }

    public final boolean isToday(long currentTime) {
        return TextUtils.equals(getYYMMSS().format(Long.valueOf(currentTime)), getYYMMSS().format(Long.valueOf(System.currentTimeMillis())));
    }

    @Nullable
    public final Date string2Date(@NotNull String formatStr, @Nullable String date) {
        Intrinsics.checkNotNullParameter(formatStr, "formatStr");
        if (TextUtils.isEmpty(date)) {
            return null;
        }
        try {
            return getDateFormat(formatStr).parse(date);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public final long string2TimeMillis(@NotNull String formatStr, @Nullable String date) {
        Intrinsics.checkNotNullParameter(formatStr, "formatStr");
        if (TextUtils.isEmpty(date)) {
            return -1L;
        }
        try {
            return getDateFormat(formatStr).parse(date).getTime();
        } catch (Exception e) {
            e.printStackTrace();
            return -1L;
        }
    }

    @Nullable
    public final String timeStampToDateTime(long timeStamp) {
        return getHHMMSS_FORMAT().format(new Date(timeStamp));
    }

    @NotNull
    public final Triple<Integer, Integer, Integer> timestampToYMD(long timestamp) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(timestamp);
        return new Triple<>(Integer.valueOf(calendar.get(1)), Integer.valueOf(calendar.get(2) + 1), Integer.valueOf(calendar.get(5)));
    }

    public final boolean isSameDay(long date1, long date2) {
        return Intrinsics.areEqual(getYYMMSS().format(Long.valueOf(date1)), getYYMMSS().format(Long.valueOf(date2)));
    }

    @NotNull
    public final String dateFormat(@NotNull String formatStr, @Nullable Date date) {
        Intrinsics.checkNotNullParameter(formatStr, "formatStr");
        if (date == null) {
            return "";
        }
        String format = getDateFormat(formatStr).format(date);
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return format;
    }
}
