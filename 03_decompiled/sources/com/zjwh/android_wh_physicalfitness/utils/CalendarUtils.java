package com.zjwh.android_wh_physicalfitness.utils;

import androidx.exifinterface.media.ExifInterface;
import com.heytap.mcssdk.constant.b;
import com.zjwh.android_wh_physicalfitness.entity.config.CampusConfigModel;
import com.zjwh.android_wh_physicalfitness.entity.config.RunHistoryConfig;
import com.zjwh.android_wh_physicalfitness.model.CalendarDayModel;
import com.zjwh.android_wh_physicalfitness.model.CalendarDayStatus;
import com.zjwh.android_wh_physicalfitness.model.RunCalendarConfigDetailDTO;
import com.zjwh.android_wh_physicalfitness.model.RunCalendarConfigModel;
import com.zjwh.android_wh_physicalfitness.model.RunRecordResModel;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0002J \u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u0011H\u0002J$\u0010\u0012\u001a\u00020\t2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\r0\u00112\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0011J.\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\t0\u00112\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00112\u000e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0011H\u0002J\u000e\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\u0011H\u0002J\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001c0\u001bJ\u0016\u0010\u001d\u001a\u00020\u001e2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0011H\u0002J,\u0010\u001f\u001a\u00020\u001e2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u00112\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00112\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u0010\u0010 \u001a\u00020!2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u0018\u0010\"\u001a\u0004\u0018\u00010\u000b2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0011H\u0002J \u0010#\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\u000f2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0011H\u0002J\u0006\u0010$\u001a\u00020\u001cJ&\u0010%\u001a\u00020\t2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00112\u0006\u0010&\u001a\u00020\u000f2\u0006\u0010'\u001a\u00020\u000fH\u0002J&\u0010(\u001a\u00020\t2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u00112\u0006\u0010&\u001a\u00020\u000f2\u0006\u0010'\u001a\u00020\u000fH\u0002J\u001e\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00190\u00112\u0006\u0010&\u001a\u00020\u000f2\u0006\u0010'\u001a\u00020\u000fH\u0002J\u0010\u0010*\u001a\u00020\u000f2\u0006\u0010+\u001a\u00020!H\u0002J\u001a\u0010,\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00112\b\u0010-\u001a\u0004\u0018\u00010!H\u0002J8\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00190\u00112\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\r0\u00112\b\u0010/\u001a\u0004\u0018\u0001002\b\u00101\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u00102\u001a\u00020\u0007JH\u00103\u001a\b\u0012\u0004\u0012\u00020\u00190\u00112\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\r0\u00112\b\u0010/\u001a\u0004\u0018\u0001002\b\u00101\u001a\u0004\u0018\u00010\u000b2\u0006\u0010&\u001a\u00020\u000f2\u0006\u0010'\u001a\u00020\u000f2\b\b\u0002\u00102\u001a\u00020\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00064"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/CalendarUtils;", "", "()V", "dateFormat", "Ljava/text/SimpleDateFormat;", "weekDayFormat", "checkSchoolRunningAllowed", "", "weekday", "", "historyConfig", "Lcom/zjwh/android_wh_physicalfitness/entity/config/RunHistoryConfig;", "getCalendarConfigForDate", "Lcom/zjwh/android_wh_physicalfitness/model/RunCalendarConfigModel;", "date", "Ljava/util/Date;", "calendarConfigs", "", "getCalendarStatus", "configModels", "historyConfigs", "getCommonWeekDays", "allowedWeekDays", "weeklyFrequency", "getCurrentWeekDays", "Lcom/zjwh/android_wh_physicalfitness/model/CalendarDayModel;", "getCurrentWeekTimeRange", "Lkotlin/Pair;", "", "getDailyDistanceLimitFromEnabledConfig", "", "getDailyValidDistance", "getDayOfWeekString", "", "getEnabledHistoryConfig", "getHistoryConfigForDate", "getLastWeekStartTime", "getRemainingAvailableDays", b.s, b.t, "getRemainingCalendarDays", "getWeekDays", "parseDate", "dateStr", "parseWeekDayString", "weekDay", "updateCalendarStatus", "recordModel", "Lcom/zjwh/android_wh_physicalfitness/model/RunRecordResModel;", "runConfig", "handleExpiredDates", "updateCalendarStatusForWeek", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCalendarUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CalendarUtils.kt\ncom/zjwh/android_wh_physicalfitness/utils/CalendarUtils\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,875:1\n1855#2,2:876\n533#2,6:878\n288#2,2:884\n533#2,6:887\n288#2,2:893\n1549#2:895\n1620#2,3:896\n288#2,2:899\n288#2,2:901\n1603#2,9:903\n1855#2:912\n1856#2:914\n1612#2:915\n288#2,2:916\n1#3:886\n1#3:913\n*S KotlinDebug\n*F\n+ 1 CalendarUtils.kt\ncom/zjwh/android_wh_physicalfitness/utils/CalendarUtils\n*L\n127#1:876,2\n152#1:878,6\n161#1:884,2\n284#1:887,6\n293#1:893,2\n391#1:895\n391#1:896,3\n583#1:899,2\n764#1:901,2\n774#1:903,9\n774#1:912\n774#1:914\n774#1:915\n799#1:916,2\n774#1:913\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class CalendarUtils {

    @NotNull
    public static final CalendarUtils INSTANCE = new CalendarUtils();

    @NotNull
    private static final SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());

    @NotNull
    private static final SimpleDateFormat weekDayFormat = new SimpleDateFormat(ExifInterface.LONGITUDE_EAST, Locale.CHINA);

    private CalendarUtils() {
    }

    private final boolean checkSchoolRunningAllowed(int weekday, RunHistoryConfig historyConfig) {
        CampusConfigModel campusConfigModel;
        if (historyConfig == null || (campusConfigModel = historyConfig.getCampusConfigModel()) == null) {
            return false;
        }
        List<Integer> runDateWeek = campusConfigModel.getRunDateWeek();
        if ((runDateWeek == null || !runDateWeek.isEmpty()) && campusConfigModel.getRunDateWeek() != null) {
            return campusConfigModel.getRunDateWeek().contains(Integer.valueOf(weekday));
        }
        return true;
    }

    private final RunCalendarConfigModel getCalendarConfigForDate(Date date, List<RunCalendarConfigModel> calendarConfigs) {
        Object obj;
        long time = date.getTime();
        for (RunCalendarConfigModel runCalendarConfigModel : calendarConfigs) {
            long startTime = runCalendarConfigModel.getStartTime();
            long endTime = runCalendarConfigModel.getEndTime();
            if (time >= startTime && (endTime == 0 || time <= endTime)) {
                return runCalendarConfigModel;
            }
        }
        Iterator<T> it = calendarConfigs.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((RunCalendarConfigModel) obj).getEnable() == 1) {
                break;
            }
        }
        return (RunCalendarConfigModel) obj;
    }

    private final List<Integer> getCommonWeekDays(List<Integer> allowedWeekDays, List<Integer> weeklyFrequency) {
        List<Integer> list;
        List<Integer> list2 = allowedWeekDays;
        if (list2 == null || list2.isEmpty() || (list = weeklyFrequency) == null || list.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        List<Integer> list3 = allowedWeekDays;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
        Iterator<T> it = list3.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((Number) it.next()).intValue()));
        }
        return CollectionsKt.toList(CollectionsKt.intersect(weeklyFrequency, CollectionsKt.toSet(arrayList)));
    }

    private final List<CalendarDayModel> getCurrentWeekDays() {
        Calendar calendar = Calendar.getInstance();
        boolean z = false;
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        Date time = calendar.getTime();
        int i = calendar.get(7);
        calendar.add(5, -(i == 1 ? 6 : i - 2));
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        while (i2 < 7) {
            Date time2 = calendar.getTime();
            int i3 = calendar.get(5);
            String format = weekDayFormat.format(time2);
            boolean z2 = time2.getTime() == time.getTime() ? true : z;
            Intrinsics.checkNotNull(time2);
            Intrinsics.checkNotNull(format);
            arrayList.add(new CalendarDayModel(time2, i3, format, CalendarDayStatus.NO_PLAN, 0.0f, 0.0f, 0.0f, 0, z2, 240, null));
            calendar.add(5, 1);
            i2++;
            z = false;
        }
        return arrayList;
    }

    private final double getDailyDistanceLimitFromEnabledConfig(List<RunHistoryConfig> historyConfigs) {
        float femaleDayUpper;
        RunHistoryConfig enabledHistoryConfig = getEnabledHistoryConfig(historyConfigs);
        if (enabledHistoryConfig == null) {
            return 0.0d;
        }
        if (UserManager.getInstance().getUserInfo().getSex() == 1) {
            CampusConfigModel campusConfigModel = enabledHistoryConfig.getCampusConfigModel();
            if (campusConfigModel == null) {
                return 0.0d;
            }
            femaleDayUpper = campusConfigModel.getMaleDayUpper();
        } else {
            CampusConfigModel campusConfigModel2 = enabledHistoryConfig.getCampusConfigModel();
            if (campusConfigModel2 == null) {
                return 0.0d;
            }
            femaleDayUpper = campusConfigModel2.getFemaleDayUpper();
        }
        return femaleDayUpper;
    }

    private final double getDailyValidDistance(List<RunCalendarConfigModel> calendarConfigs, List<RunHistoryConfig> historyConfigs, Date date) {
        CampusConfigModel campusConfigModel;
        float femaleDayUpper;
        CampusConfigModel campusConfigModel2;
        RunCalendarConfigModel calendarConfigForDate = getCalendarConfigForDate(date, calendarConfigs);
        double d = 0.0d;
        if ((calendarConfigForDate != null ? calendarConfigForDate.getRunCalendarConfigDetailDTO() : null) == null) {
            System.out.println((Object) "🏃\u200d♂️ [SemesterGoal] getDailyValidDistance: 未找到日历配置");
            return 0.0d;
        }
        RunHistoryConfig historyConfigForDate = getHistoryConfigForDate(date, historyConfigs);
        if (UserManager.getInstance().getUserInfo().getSex() == 1) {
            if (historyConfigForDate != null && (campusConfigModel2 = historyConfigForDate.getCampusConfigModel()) != null) {
                femaleDayUpper = campusConfigModel2.getMaleDayUpper();
                d = femaleDayUpper;
            }
            return Math.min(r4.getDayGoal(), d);
        }
        if (historyConfigForDate != null && (campusConfigModel = historyConfigForDate.getCampusConfigModel()) != null) {
            femaleDayUpper = campusConfigModel.getFemaleDayUpper();
            d = femaleDayUpper;
        }
        return Math.min(r4.getDayGoal(), d);
    }

    private final String getDayOfWeekString(Date date) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        switch (calendar.get(7)) {
            case 1:
                return "7";
            case 2:
                return "1";
            case 3:
                return "2";
            case 4:
                return "3";
            case 5:
                return "4";
            case 6:
                return "5";
            case 7:
                return "6";
            default:
                return "";
        }
    }

    private final RunHistoryConfig getEnabledHistoryConfig(List<RunHistoryConfig> historyConfigs) {
        Object obj;
        Iterator<T> it = historyConfigs.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((RunHistoryConfig) obj).getEnabled() == 1) {
                break;
            }
        }
        return (RunHistoryConfig) obj;
    }

    private final RunHistoryConfig getHistoryConfigForDate(Date date, List<RunHistoryConfig> historyConfigs) {
        Object obj;
        long time = date.getTime();
        for (RunHistoryConfig runHistoryConfig : historyConfigs) {
            long startTime = runHistoryConfig.getStartTime();
            long endTime = runHistoryConfig.getEndTime();
            if (time >= startTime && (endTime == 0 || time <= endTime)) {
                return runHistoryConfig;
            }
        }
        Iterator<T> it = historyConfigs.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((RunHistoryConfig) obj).getEnabled() == 1) {
                break;
            }
        }
        return (RunHistoryConfig) obj;
    }

    private final int getRemainingAvailableDays(List<RunHistoryConfig> historyConfigs, Date startDate, Date endDate) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(startDate);
        calendar.add(5, 1);
        int i = 0;
        for (Date time = calendar.getTime(); time.compareTo(endDate) <= 0; time = calendar.getTime()) {
            Intrinsics.checkNotNull(time);
            RunHistoryConfig historyConfigForDate = getHistoryConfigForDate(time, historyConfigs);
            calendar.setTime(time);
            int i2 = calendar.get(7);
            if (checkSchoolRunningAllowed(i2 != 1 ? i2 - 1 : 7, historyConfigForDate)) {
                i++;
            }
            calendar.add(5, 1);
        }
        return i;
    }

    private final int getRemainingCalendarDays(List<RunCalendarConfigModel> calendarConfigs, Date startDate, Date endDate) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(startDate);
        calendar.add(5, 1);
        int i = 0;
        for (Date time = calendar.getTime(); time.compareTo(endDate) <= 0; time = calendar.getTime()) {
            Intrinsics.checkNotNull(time);
            RunCalendarConfigModel calendarConfigForDate = getCalendarConfigForDate(time, calendarConfigs);
            RunCalendarConfigDetailDTO runCalendarConfigDetailDTO = calendarConfigForDate != null ? calendarConfigForDate.getRunCalendarConfigDetailDTO() : null;
            if (runCalendarConfigDetailDTO != null) {
                calendar.setTime(time);
                int i2 = calendar.get(7);
                int i3 = i2 != 1 ? i2 - 1 : 7;
                List<Integer> parseWeekDayString = parseWeekDayString(runCalendarConfigDetailDTO.getWeekDay());
                if (parseWeekDayString != null && parseWeekDayString.contains(Integer.valueOf(i3))) {
                    i++;
                }
            }
            calendar.add(5, 1);
        }
        return i;
    }

    private final List<CalendarDayModel> getWeekDays(Date startDate, Date endDate) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(startDate);
        boolean z = false;
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        Calendar calendar2 = Calendar.getInstance();
        calendar2.set(11, 0);
        calendar2.set(12, 0);
        calendar2.set(13, 0);
        calendar2.set(14, 0);
        Date time = calendar2.getTime();
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i < 7) {
            Date time2 = calendar.getTime();
            int i2 = calendar.get(5);
            String format = weekDayFormat.format(time2);
            boolean z2 = time2.getTime() == time.getTime() ? true : z;
            Intrinsics.checkNotNull(time2);
            Intrinsics.checkNotNull(format);
            arrayList.add(new CalendarDayModel(time2, i2, format, CalendarDayStatus.NO_PLAN, 0.0f, 0.0f, 0.0f, 0, z2, 240, null));
            calendar.add(5, 1);
            i++;
            z = false;
        }
        return arrayList;
    }

    private final Date parseDate(String dateStr) {
        try {
            Date parse = dateFormat.parse(dateStr);
            return parse == null ? new Date() : parse;
        } catch (Exception unused) {
            return new Date();
        }
    }

    private final List<Integer> parseWeekDayString(String weekDay) {
        ArrayList arrayList = null;
        List split$default = weekDay != null ? StringsKt.split$default((CharSequence) weekDay, new String[]{","}, false, 0, 6, (Object) null) : null;
        if (split$default != null) {
            arrayList = new ArrayList();
            Iterator it = split$default.iterator();
            while (it.hasNext()) {
                Integer intOrNull = StringsKt.toIntOrNull(StringsKt.trim((CharSequence) it.next()).toString());
                if (intOrNull != null) {
                    arrayList.add(intOrNull);
                }
            }
        }
        return arrayList;
    }

    public static /* synthetic */ List updateCalendarStatus$default(CalendarUtils calendarUtils, List list, RunRecordResModel runRecordResModel, RunHistoryConfig runHistoryConfig, boolean z, int i, Object obj) {
        if ((i & 8) != 0) {
            z = false;
        }
        return calendarUtils.updateCalendarStatus(list, runRecordResModel, runHistoryConfig, z);
    }

    public static /* synthetic */ List updateCalendarStatusForWeek$default(CalendarUtils calendarUtils, List list, RunRecordResModel runRecordResModel, RunHistoryConfig runHistoryConfig, Date date, Date date2, boolean z, int i, Object obj) {
        if ((i & 32) != 0) {
            z = false;
        }
        return calendarUtils.updateCalendarStatusForWeek(list, runRecordResModel, runHistoryConfig, date, date2, z);
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0089, code lost:
    
        if (r8 >= r13) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x008b, code lost:
    
        r13 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x008d, code lost:
    
        r13 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x009b, code lost:
    
        if (r5 >= r13) goto L31;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int getCalendarStatus(@org.jetbrains.annotations.NotNull java.util.List<com.zjwh.android_wh_physicalfitness.model.RunCalendarConfigModel> r13, @org.jetbrains.annotations.Nullable java.util.List<com.zjwh.android_wh_physicalfitness.entity.config.RunHistoryConfig> r14) {
        /*
            r12 = this;
            java.lang.String r0 = "configModels"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            r0 = 0
            if (r14 != 0) goto L9
            return r0
        L9:
            com.zjwh.android_wh_physicalfitness.entity.HomePageInfo r1 = com.zjwh.android_wh_physicalfitness.utils.CacheDataUtils.getCacheHomePageInfo()
            if (r1 == 0) goto L14
            com.zjwh.android_wh_physicalfitness.entity.homepage.SemesterInfoModel r2 = r1.getSemesterInfoModel()
            goto L15
        L14:
            r2 = 0
        L15:
            if (r2 != 0) goto L18
            return r0
        L18:
            com.zjwh.android_wh_physicalfitness.entity.homepage.RunModel r1 = r1.getRunModel()
            com.zjwh.android_wh_physicalfitness.utils.UserManager r3 = com.zjwh.android_wh_physicalfitness.utils.UserManager.getInstance()
            r3.getUserInfo()
            int r3 = r2.getGoalMethod()
            r4 = 1
            if (r3 != 0) goto L2c
            r3 = r4
            goto L2d
        L2c:
            r3 = r0
        L2d:
            java.util.Date r5 = new java.util.Date
            long r6 = java.lang.System.currentTimeMillis()
            r5.<init>(r6)
            java.util.Date r6 = new java.util.Date
            long r7 = r2.getEndDate()
            r6.<init>(r7)
            int r6 = r12.getRemainingCalendarDays(r13, r5, r6)
            java.util.Date r7 = new java.util.Date
            long r8 = r2.getEndDate()
            r7.<init>(r8)
            int r7 = r12.getRemainingAvailableDays(r14, r5, r7)
            r8 = 0
            if (r3 == 0) goto L5c
            double r10 = r12.getDailyValidDistance(r13, r14, r5)
            r12.getCalendarConfigForDate(r5, r13)
            goto L5d
        L5c:
            r10 = r8
        L5d:
            if (r3 == 0) goto L6a
            com.zjwh.android_wh_physicalfitness.utils.RunPlanCalculator r13 = com.zjwh.android_wh_physicalfitness.utils.RunPlanCalculator.INSTANCE
            float r13 = r13.calculateRemainingGoal(r2, r1)
            r1 = 1000(0x3e8, float:1.401E-42)
            float r1 = (float) r1
            float r13 = r13 * r1
            goto L70
        L6a:
            com.zjwh.android_wh_physicalfitness.utils.RunPlanCalculator r13 = com.zjwh.android_wh_physicalfitness.utils.RunPlanCalculator.INSTANCE
            float r13 = r13.calculateRemainingGoal(r2, r1)
        L70:
            if (r3 == 0) goto L79
            double r8 = r12.getDailyDistanceLimitFromEnabledConfig(r14)
            r12.getEnabledHistoryConfig(r14)
        L79:
            if (r3 == 0) goto L8f
            double r1 = (double) r6
            double r1 = r1 * r10
            double r5 = (double) r7
            double r8 = r8 * r5
            double r13 = (double) r13
            int r1 = (r1 > r13 ? 1 : (r1 == r13 ? 0 : -1))
            if (r1 < 0) goto L86
            r1 = r4
            goto L87
        L86:
            r1 = r0
        L87:
            int r13 = (r8 > r13 ? 1 : (r8 == r13 ? 0 : -1))
            if (r13 < 0) goto L8d
        L8b:
            r13 = r4
            goto L9e
        L8d:
            r13 = r0
            goto L9e
        L8f:
            double r1 = (double) r6
            double r5 = (double) r7
            double r13 = (double) r13
            int r1 = (r1 > r13 ? 1 : (r1 == r13 ? 0 : -1))
            if (r1 < 0) goto L98
            r1 = r4
            goto L99
        L98:
            r1 = r0
        L99:
            int r13 = (r5 > r13 ? 1 : (r5 == r13 ? 0 : -1))
            if (r13 < 0) goto L8d
            goto L8b
        L9e:
            if (r1 == 0) goto La1
            goto La6
        La1:
            if (r13 == 0) goto La5
            r0 = r4
            goto La6
        La5:
            r0 = 2
        La6:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.utils.CalendarUtils.getCalendarStatus(java.util.List, java.util.List):int");
    }

    @NotNull
    public final Pair<Long, Long> getCurrentWeekTimeRange() {
        Calendar calendar = Calendar.getInstance();
        calendar.set(7, 2);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        long timeInMillis = calendar.getTimeInMillis();
        calendar.add(5, 6);
        calendar.set(11, 23);
        calendar.set(12, 59);
        calendar.set(13, 59);
        calendar.set(14, 999);
        return new Pair<>(Long.valueOf(timeInMillis), Long.valueOf(calendar.getTimeInMillis()));
    }

    public final long getLastWeekStartTime() {
        Calendar calendar = Calendar.getInstance();
        calendar.set(7, 2);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        calendar.add(5, -7);
        return calendar.getTimeInMillis();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x026a  */
    @org.jetbrains.annotations.NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.zjwh.android_wh_physicalfitness.model.CalendarDayModel> updateCalendarStatus(@org.jetbrains.annotations.NotNull java.util.List<com.zjwh.android_wh_physicalfitness.model.RunCalendarConfigModel> r25, @org.jetbrains.annotations.Nullable com.zjwh.android_wh_physicalfitness.model.RunRecordResModel r26, @org.jetbrains.annotations.Nullable com.zjwh.android_wh_physicalfitness.entity.config.RunHistoryConfig r27, boolean r28) {
        /*
            Method dump skipped, instructions count: 674
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.utils.CalendarUtils.updateCalendarStatus(java.util.List, com.zjwh.android_wh_physicalfitness.model.RunRecordResModel, com.zjwh.android_wh_physicalfitness.entity.config.RunHistoryConfig, boolean):java.util.List");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x022c  */
    @org.jetbrains.annotations.NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.zjwh.android_wh_physicalfitness.model.CalendarDayModel> updateCalendarStatusForWeek(@org.jetbrains.annotations.NotNull java.util.List<com.zjwh.android_wh_physicalfitness.model.RunCalendarConfigModel> r25, @org.jetbrains.annotations.Nullable com.zjwh.android_wh_physicalfitness.model.RunRecordResModel r26, @org.jetbrains.annotations.Nullable com.zjwh.android_wh_physicalfitness.entity.config.RunHistoryConfig r27, @org.jetbrains.annotations.NotNull java.util.Date r28, @org.jetbrains.annotations.NotNull java.util.Date r29, boolean r30) {
        /*
            Method dump skipped, instructions count: 711
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.utils.CalendarUtils.updateCalendarStatusForWeek(java.util.List, com.zjwh.android_wh_physicalfitness.model.RunRecordResModel, com.zjwh.android_wh_physicalfitness.entity.config.RunHistoryConfig, java.util.Date, java.util.Date, boolean):java.util.List");
    }
}
