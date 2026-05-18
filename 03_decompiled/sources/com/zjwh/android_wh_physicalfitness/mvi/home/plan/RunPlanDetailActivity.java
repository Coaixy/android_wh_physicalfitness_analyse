package com.zjwh.android_wh_physicalfitness.mvi.home.plan;

import android.app.Activity;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.openalliance.ad.constant.br;
import com.umeng.socialize.tracker.a;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.common.BaseActivity;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityRunPlanDetailBinding;
import com.zjwh.android_wh_physicalfitness.entity.WeekData;
import com.zjwh.android_wh_physicalfitness.entity.config.RunHistoryConfig;
import com.zjwh.android_wh_physicalfitness.entity.homepage.RunModel;
import com.zjwh.android_wh_physicalfitness.entity.homepage.SemesterInfoModel;
import com.zjwh.android_wh_physicalfitness.model.CalendarDayModel;
import com.zjwh.android_wh_physicalfitness.model.CalendarDayStatus;
import com.zjwh.android_wh_physicalfitness.model.RunCalendarModel;
import com.zjwh.android_wh_physicalfitness.mvi.home.plan.RunPlanDetailActivity;
import com.zjwh.android_wh_physicalfitness.utils.BMICalculator;
import com.zjwh.android_wh_physicalfitness.utils.DateUtil;
import com.zjwh.android_wh_physicalfitness.utils.Utils;
import com.zjwh.android_wh_physicalfitness.utils.ViewExtKt;
import com.zjwh.android_wh_physicalfitness.view.progress.HorizontalProgressBarView;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u001e\u0018\u0000 I2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003HIJB\u0005¢\u0006\u0002\u0010\u0003J$\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00182\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00182\u0006\u0010\u001c\u001a\u00020\u000fH\u0002J\u0018\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\u000fH\u0002J\u0018\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u00192\u0006\u0010#\u001a\u00020$H\u0002J\b\u0010%\u001a\u00020!H\u0002J\b\u0010&\u001a\u00020!H\u0002J\u000e\u0010'\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0018H\u0002J\b\u0010(\u001a\u00020!H\u0002J\u000e\u0010)\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0018H\u0002J\b\u0010*\u001a\u00020\u000fH\u0002J$\u0010+\u001a\u00020!2\u0006\u0010\"\u001a\u00020\u00192\u0012\u0010,\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020!0-H\u0002J$\u0010.\u001a\u00020!2\u0006\u0010\"\u001a\u00020\u00192\u0012\u0010,\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020!0-H\u0002J\b\u0010/\u001a\u00020!H\u0002J\b\u00100\u001a\u00020!H\u0014J\b\u00101\u001a\u00020!H\u0002J\b\u00102\u001a\u00020!H\u0002J\b\u00103\u001a\u00020!H\u0002J\b\u00104\u001a\u00020!H\u0014J\b\u00105\u001a\u00020!H\u0002J\b\u00106\u001a\u00020!H\u0002J\u0010\u00107\u001a\u00020!2\u0006\u00108\u001a\u00020\u000fH\u0002J\b\u00109\u001a\u00020!H\u0002J\u0010\u0010:\u001a\u00020!2\u0006\u00108\u001a\u00020\u000fH\u0002J\b\u0010;\u001a\u00020!H\u0002J\b\u0010<\u001a\u00020!H\u0002J\b\u0010=\u001a\u00020!H\u0002J\b\u0010>\u001a\u00020!H\u0002J\u0016\u0010?\u001a\u00020!2\f\u0010@\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0018H\u0002J\b\u0010A\u001a\u00020!H\u0002J\u0018\u0010B\u001a\u00020!2\u0006\u0010\"\u001a\u00020\u00192\u0006\u0010C\u001a\u00020$H\u0002J\u001e\u0010D\u001a\u00020!2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00182\u0006\u0010\u001c\u001a\u00020\u000fH\u0002J\u0016\u0010E\u001a\u00020!2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0018H\u0002J\u0010\u0010F\u001a\u00020!2\u0006\u0010\"\u001a\u00020\u0019H\u0002J\b\u0010G\u001a\u00020!H\u0002R\u0012\u0010\u0004\u001a\u00060\u0005R\u00020\u0000X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001d\u0010\b\u001a\u0004\u0018\u00010\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001d\u0010\u0010\u001a\u0004\u0018\u00010\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\r\u001a\u0004\b\u0012\u0010\u0013R\u0012\u0010\u0015\u001a\u00060\u0016R\u00020\u0000X\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006K"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/home/plan/RunPlanDetailActivity;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseActivity;", "Lcom/zjwh/android_wh_physicalfitness/databinding/ActivityRunPlanDetailBinding;", "()V", "calendarAdapter", "Lcom/zjwh/android_wh_physicalfitness/mvi/home/plan/RunPlanDetailActivity$CalendarAdapter;", "runHistoryConfig", "Lcom/zjwh/android_wh_physicalfitness/entity/config/RunHistoryConfig;", "runModel", "Lcom/zjwh/android_wh_physicalfitness/entity/homepage/RunModel;", "getRunModel", "()Lcom/zjwh/android_wh_physicalfitness/entity/homepage/RunModel;", "runModel$delegate", "Lkotlin/Lazy;", "selectedWeekIndex", "", "semesterInfoModel", "Lcom/zjwh/android_wh_physicalfitness/entity/homepage/SemesterInfoModel;", "getSemesterInfoModel", "()Lcom/zjwh/android_wh_physicalfitness/entity/homepage/SemesterInfoModel;", "semesterInfoModel$delegate", "weekAdapter", "Lcom/zjwh/android_wh_physicalfitness/mvi/home/plan/RunPlanDetailActivity$WeekAdapter;", "weekDataList", "", "Lcom/zjwh/android_wh_physicalfitness/entity/WeekData;", "adjustWeekdaysToRules", "weekdays", "dailyDistance", "checkIfLimitedByRules", "", "weeklyFrequency", "fillWeekData", "", "weekData", "runCalendarModel", "Lcom/zjwh/android_wh_physicalfitness/model/RunCalendarModel;", "generateCalendarData", "generateWeekList", "getAvailableRunWeekdays", "getCalendarDetail", "getCurrentRunWeekdays", "getCurrentWeekIndex", "getWeekCalendar", "onSuccess", "Lkotlin/Function1;", "getWeekConfig", "initCalendarView", a.c, "initListener", "initPersonalInfo", "initSemesterInfo", "initView", "initWeekSelector", "loadRunHistoryConfig", "loadWeekData", "weekIndex", "selectCurrentWeek", "selectWeek", "setupCalendarRecyclerView", "setupRecyclerView", "setupToolbar", "showRunPlanTargetDialog", "showRunPlanTargetDialogWithAdjustedWeekdays", "adjustedWeekdays", "startRunPlanActivityWithExistingData", "updateDailyRunningData", "calendarModel", "updateRunCalendarConfig", "updateRunWeekdays", "updateWeekDataUI", "updateWeekSelectorUI", "CalendarAdapter", "Companion", "WeekAdapter", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRunPlanDetailActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RunPlanDetailActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/home/plan/RunPlanDetailActivity\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,1292:1\n288#2,2:1293\n1603#2,9:1295\n1855#2:1304\n1856#2:1306\n1612#2:1307\n1864#2,3:1314\n288#2,2:1317\n288#2,2:1319\n1603#2,9:1321\n1855#2:1330\n1856#2:1332\n1612#2:1333\n288#2,2:1334\n766#2:1336\n857#2,2:1337\n288#2,2:1339\n1603#2,9:1341\n1855#2:1350\n1856#2:1352\n1612#2:1353\n1#3:1305\n1#3:1331\n1#3:1351\n256#4,2:1308\n256#4,2:1310\n256#4,2:1312\n*S KotlinDebug\n*F\n+ 1 RunPlanDetailActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/home/plan/RunPlanDetailActivity\n*L\n514#1:1293,2\n545#1:1295,9\n545#1:1304\n545#1:1306\n545#1:1307\n619#1:1314,3\n646#1:1317,2\n765#1:1319,2\n767#1:1321,9\n767#1:1330\n767#1:1332\n767#1:1333\n799#1:1334,2\n883#1:1336\n883#1:1337,2\n908#1:1339,2\n992#1:1341,9\n992#1:1350\n992#1:1352\n992#1:1353\n545#1:1305\n767#1:1331\n992#1:1351\n563#1:1308,2\n569#1:1310,2\n573#1:1312,2\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class RunPlanDetailActivity extends BaseActivity<ActivityRunPlanDetailBinding> {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private CalendarAdapter calendarAdapter;

    @Nullable
    private RunHistoryConfig runHistoryConfig;
    private int selectedWeekIndex;
    private WeekAdapter weekAdapter;

    /* renamed from: semesterInfoModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy semesterInfoModel = LazyKt.lazy(new Function0<SemesterInfoModel>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.plan.RunPlanDetailActivity$semesterInfoModel$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @Nullable
        public final native SemesterInfoModel invoke();
    });

    /* renamed from: runModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy runModel = LazyKt.lazy(new Function0<RunModel>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.plan.RunPlanDetailActivity$runModel$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @Nullable
        public final native RunModel invoke();
    });

    @NotNull
    private List<WeekData> weekDataList = CollectionsKt.emptyList();

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0082\u0004\u0018\u00002\u0010\u0012\f\u0012\n0\u0002R\u00060\u0000R\u00020\u00030\u0001:\u0001\u0017B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\n\u001a\u00020\u000bH\u0016J \u0010\f\u001a\u00020\r2\u000e\u0010\u000e\u001a\n0\u0002R\u00060\u0000R\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u000bH\u0016J \u0010\u0010\u001a\n0\u0002R\u00060\u0000R\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u000bH\u0016J\u0006\u0010\u0014\u001a\u00020\rJ\u0014\u0010\u0015\u001a\u00020\r2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/home/plan/RunPlanDetailActivity$CalendarAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/zjwh/android_wh_physicalfitness/mvi/home/plan/RunPlanDetailActivity$CalendarAdapter$CalendarViewHolder;", "Lcom/zjwh/android_wh_physicalfitness/mvi/home/plan/RunPlanDetailActivity;", "(Lcom/zjwh/android_wh_physicalfitness/mvi/home/plan/RunPlanDetailActivity;)V", "calendarDays", "", "Lcom/zjwh/android_wh_physicalfitness/model/CalendarDayModel;", "isEmptyView", "", "getItemCount", "", "onBindViewHolder", "", "holder", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", br.f.F, "showEmptyView", "updateCalendarDays", "days", "CalendarViewHolder", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class CalendarAdapter extends RecyclerView.Adapter<CalendarViewHolder> {

        @NotNull
        private List<CalendarDayModel> calendarDays = CollectionsKt.emptyList();
        private boolean isEmptyView;

        @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0016H\u0002J\u0006\u0010\u0018\u001a\u00020\u0012R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\n \u000e*\u0004\u0018\u00010\r0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/home/plan/RunPlanDetailActivity$CalendarAdapter$CalendarViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Lcom/zjwh/android_wh_physicalfitness/mvi/home/plan/RunPlanDetailActivity$CalendarAdapter;Landroid/view/View;)V", "calendarExtraInfo", "Landroid/widget/TextView;", "calendarProgressLayout", "Lcom/zjwh/android_wh_physicalfitness/view/progress/HorizontalProgressBarView;", "calendarStatusCalories", "calendarStatusIcon", "calendarStatusTitle", "itemDay", "Landroid/widget/LinearLayout;", "kotlin.jvm.PlatformType", "tvWeekLabel", "tvWeekTime", "bind", "", "day", "Lcom/zjwh/android_wh_physicalfitness/model/CalendarDayModel;", "compatEmoji", "", "rawEmoji", "showEmptyView", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nRunPlanDetailActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RunPlanDetailActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/home/plan/RunPlanDetailActivity$CalendarAdapter$CalendarViewHolder\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,1292:1\n256#2,2:1293\n*S KotlinDebug\n*F\n+ 1 RunPlanDetailActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/home/plan/RunPlanDetailActivity$CalendarAdapter$CalendarViewHolder\n*L\n1256#1:1293,2\n*E\n"})
        public final class CalendarViewHolder extends RecyclerView.ViewHolder {

            @NotNull
            private final TextView calendarExtraInfo;

            @NotNull
            private final HorizontalProgressBarView calendarProgressLayout;

            @NotNull
            private final TextView calendarStatusCalories;

            @NotNull
            private final TextView calendarStatusIcon;

            @NotNull
            private final TextView calendarStatusTitle;
            private final LinearLayout itemDay;
            final /* synthetic */ CalendarAdapter this$0;

            @NotNull
            private final TextView tvWeekLabel;

            @NotNull
            private final TextView tvWeekTime;

            @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
            public /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[CalendarDayStatus.values().length];
                    try {
                        iArr[CalendarDayStatus.COMPLETED.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[CalendarDayStatus.INCOMPLETE.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[CalendarDayStatus.PLANNED.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    try {
                        iArr[CalendarDayStatus.NO_PLAN.ordinal()] = 4;
                    } catch (NoSuchFieldError unused4) {
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public CalendarViewHolder(@NotNull CalendarAdapter calendarAdapter, View itemView) {
                super(itemView);
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                this.this$0 = calendarAdapter;
                View findViewById = itemView.findViewById(R.id.tv_week_label);
                Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
                this.tvWeekLabel = (TextView) findViewById;
                View findViewById2 = itemView.findViewById(R.id.tv_week_time);
                Intrinsics.checkNotNullExpressionValue(findViewById2, "findViewById(...)");
                this.tvWeekTime = (TextView) findViewById2;
                View findViewById3 = itemView.findViewById(R.id.calendar_status_icon);
                Intrinsics.checkNotNullExpressionValue(findViewById3, "findViewById(...)");
                this.calendarStatusIcon = (TextView) findViewById3;
                View findViewById4 = itemView.findViewById(R.id.calendar_status_title);
                Intrinsics.checkNotNullExpressionValue(findViewById4, "findViewById(...)");
                this.calendarStatusTitle = (TextView) findViewById4;
                View findViewById5 = itemView.findViewById(R.id.calendar_status_calories);
                Intrinsics.checkNotNullExpressionValue(findViewById5, "findViewById(...)");
                this.calendarStatusCalories = (TextView) findViewById5;
                View findViewById6 = itemView.findViewById(R.id.calendar_progress_layout);
                Intrinsics.checkNotNullExpressionValue(findViewById6, "findViewById(...)");
                this.calendarProgressLayout = (HorizontalProgressBarView) findViewById6;
                View findViewById7 = itemView.findViewById(R.id.calendar_extra_info);
                Intrinsics.checkNotNullExpressionValue(findViewById7, "findViewById(...)");
                this.calendarExtraInfo = (TextView) findViewById7;
                this.itemDay = (LinearLayout) itemView.findViewById(R.id.item_day);
            }

            private final String compatEmoji(String rawEmoji) {
                return Build.VERSION.SDK_INT > 29 ? rawEmoji : Intrinsics.areEqual(rawEmoji, "🥳") ? "🎉" : Intrinsics.areEqual(rawEmoji, "🫨") ? "😕" : rawEmoji;
            }

            public final void bind(@NotNull CalendarDayModel day) {
                Intrinsics.checkNotNullParameter(day, "day");
                this.tvWeekLabel.setVisibility(0);
                this.tvWeekTime.setVisibility(0);
                this.tvWeekLabel.setText(day.getDayOfWeek());
                this.tvWeekTime.setText(DateUtil.INSTANCE.dateFormat(DateUtil.FORMAT_TYPE_D, day.getDate()));
                if (day.isToday()) {
                    this.tvWeekLabel.setText("今天");
                    this.itemDay.setBackgroundResource(R.drawable.bg_calendar_day_un_selected);
                    this.tvWeekLabel.setTextColor(ContextCompat.getColor(this.itemView.getContext(), R.color.color_text_white));
                    this.calendarStatusCalories.setTextColor(ContextCompat.getColor(this.itemView.getContext(), R.color.color_primary));
                    this.calendarExtraInfo.setTextColor(ContextCompat.getColor(this.itemView.getContext(), R.color.color_primary));
                } else {
                    this.tvWeekLabel.setTextColor(ContextCompat.getColor(this.itemView.getContext(), R.color.color_text_secondary));
                    this.itemDay.setBackgroundResource(android.R.color.transparent);
                    this.calendarStatusTitle.setTextColor(ContextCompat.getColor(this.itemView.getContext(), R.color.color_text_bright));
                    this.calendarStatusCalories.setTextColor(ContextCompat.getColor(this.itemView.getContext(), R.color.color_text_secondary_alpha));
                    this.calendarExtraInfo.setTextColor(ContextCompat.getColor(this.itemView.getContext(), R.color.color_text_secondary_alpha));
                }
                String str = day.isToday() ? "今日" : "当日";
                int i = WhenMappings.$EnumSwitchMapping$0[day.getStatus().ordinal()];
                if (i == 1) {
                    this.calendarStatusIcon.setText(compatEmoji("🥳"));
                    this.calendarStatusTitle.setText(str + "跑步目标已完成");
                    this.calendarStatusCalories.setText(day.getCalories() + "千卡");
                    this.calendarExtraInfo.setText("有效里程" + Utils.convertDouble3(((double) day.getValidDistance()) / ((double) 1000)) + "公里");
                    this.calendarProgressLayout.setVisibility(8);
                    this.calendarExtraInfo.setVisibility(0);
                    return;
                }
                if (i != 2 && i != 3) {
                    if (i != 4) {
                        return;
                    }
                    this.calendarStatusIcon.setText(compatEmoji("🎉"));
                    this.calendarStatusTitle.setText(str + "没有跑步计划，适当休息下吧～");
                    this.calendarStatusCalories.setText("");
                    this.calendarProgressLayout.setVisibility(8);
                    this.calendarExtraInfo.setVisibility(8);
                    return;
                }
                this.calendarStatusIcon.setText("🏃");
                this.calendarStatusTitle.setText("校园跑目标·" + (((int) day.getGoal()) / 1000) + "公里");
                this.calendarStatusCalories.setText(day.getCalories() + "千卡");
                this.calendarProgressLayout.setProgress(day.getValidDistance(), day.getGoal(), day.getInvalidDistance());
                this.calendarProgressLayout.setVisibility(0);
                this.calendarExtraInfo.setVisibility(day.getInvalidDistance() > 0.0f ? 0 : 8);
                double d = 1000;
                this.calendarExtraInfo.setText("已跑" + Utils.convertDouble3(day.getActualDistance() / d) + "公里,其中(" + Utils.convertDouble3(day.getInvalidDistance() / d) + "公里)不计入成绩");
            }

            public final void showEmptyView() {
                ConstraintLayout runPlanNoData = RunPlanDetailActivity.access$getBinding(RunPlanDetailActivity.this).runPlanNoData;
                Intrinsics.checkNotNullExpressionValue(runPlanNoData, "runPlanNoData");
                ViewExtKt.visible(runPlanNoData);
                RecyclerView rvCalendar = RunPlanDetailActivity.access$getBinding(RunPlanDetailActivity.this).rvCalendar;
                Intrinsics.checkNotNullExpressionValue(rvCalendar, "rvCalendar");
                ViewExtKt.gone(rvCalendar);
            }
        }

        public CalendarAdapter() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            if (this.isEmptyView) {
                return 1;
            }
            return this.calendarDays.size();
        }

        public final void showEmptyView() {
            this.calendarDays = CollectionsKt.emptyList();
            this.isEmptyView = true;
            notifyDataSetChanged();
        }

        public final void updateCalendarDays(@NotNull List<CalendarDayModel> days) {
            Intrinsics.checkNotNullParameter(days, "days");
            this.calendarDays = days;
            this.isEmptyView = false;
            notifyDataSetChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(@NotNull CalendarViewHolder holder, int position) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            if (this.isEmptyView) {
                holder.showEmptyView();
                return;
            }
            if (position >= this.calendarDays.size()) {
                ConstraintLayout runPlanNoData = RunPlanDetailActivity.access$getBinding(RunPlanDetailActivity.this).runPlanNoData;
                Intrinsics.checkNotNullExpressionValue(runPlanNoData, "runPlanNoData");
                ViewExtKt.gone(runPlanNoData);
                RecyclerView rvCalendar = RunPlanDetailActivity.access$getBinding(RunPlanDetailActivity.this).rvCalendar;
                Intrinsics.checkNotNullExpressionValue(rvCalendar, "rvCalendar");
                ViewExtKt.visible(rvCalendar);
                return;
            }
            ConstraintLayout runPlanNoData2 = RunPlanDetailActivity.access$getBinding(RunPlanDetailActivity.this).runPlanNoData;
            Intrinsics.checkNotNullExpressionValue(runPlanNoData2, "runPlanNoData");
            ViewExtKt.gone(runPlanNoData2);
            RecyclerView rvCalendar2 = RunPlanDetailActivity.access$getBinding(RunPlanDetailActivity.this).rvCalendar;
            Intrinsics.checkNotNullExpressionValue(rvCalendar2, "rvCalendar");
            ViewExtKt.visible(rvCalendar2);
            holder.bind(this.calendarDays.get(position));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @NotNull
        public CalendarViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            View inflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_run_plan_detail_day, parent, false);
            Intrinsics.checkNotNull(inflate);
            return new CalendarViewHolder(this, inflate);
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/home/plan/RunPlanDetailActivity$Companion;", "", "()V", "start", "", "activity", "Landroid/app/Activity;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final native void start(@NotNull Activity activity);

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0082\u0004\u0018\u00002\u0010\u0012\f\u0012\n0\u0002R\u00060\u0000R\u00020\u00030\u0001:\u0001\u0019B'\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0002\u0010\u000bJ\b\u0010\r\u001a\u00020\tH\u0016J \u0010\u000e\u001a\u00020\n2\u000e\u0010\u000f\u001a\n0\u0002R\u00060\u0000R\u00020\u00032\u0006\u0010\u0010\u001a\u00020\tH\u0016J \u0010\u0011\u001a\n0\u0002R\u00060\u0000R\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\tH\u0016J\u000e\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\tJ\u0014\u0010\u0017\u001a\u00020\n2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/home/plan/RunPlanDetailActivity$WeekAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/zjwh/android_wh_physicalfitness/mvi/home/plan/RunPlanDetailActivity$WeekAdapter$WeekViewHolder;", "Lcom/zjwh/android_wh_physicalfitness/mvi/home/plan/RunPlanDetailActivity;", "weekDataList", "", "Lcom/zjwh/android_wh_physicalfitness/entity/WeekData;", "onWeekClick", "Lkotlin/Function1;", "", "", "(Lcom/zjwh/android_wh_physicalfitness/mvi/home/plan/RunPlanDetailActivity;Ljava/util/List;Lkotlin/jvm/functions/Function1;)V", "selectedWeekIndex", "getItemCount", "onBindViewHolder", "holder", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", br.f.F, "setSelectedWeek", "weekIndex", "updateData", "newData", "WeekViewHolder", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class WeekAdapter extends RecyclerView.Adapter<WeekViewHolder> {

        @NotNull
        private final Function1<Integer, Unit> onWeekClick;
        private int selectedWeekIndex;
        final /* synthetic */ RunPlanDetailActivity this$0;

        @NotNull
        private List<WeekData> weekDataList;

        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/home/plan/RunPlanDetailActivity$WeekAdapter$WeekViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Lcom/zjwh/android_wh_physicalfitness/mvi/home/plan/RunPlanDetailActivity$WeekAdapter;Landroid/view/View;)V", "tvWeekLabel", "Landroid/widget/TextView;", "tvWeekTime", "bind", "", "weekData", "Lcom/zjwh/android_wh_physicalfitness/entity/WeekData;", "isSelected", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
        public final class WeekViewHolder extends RecyclerView.ViewHolder {
            final /* synthetic */ WeekAdapter this$0;

            @NotNull
            private final TextView tvWeekLabel;

            @NotNull
            private final TextView tvWeekTime;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public WeekViewHolder(@NotNull WeekAdapter weekAdapter, View itemView) {
                super(itemView);
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                this.this$0 = weekAdapter;
                View findViewById = itemView.findViewById(R.id.tv_week_label);
                Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
                this.tvWeekLabel = (TextView) findViewById;
                View findViewById2 = itemView.findViewById(R.id.tv_week_time);
                Intrinsics.checkNotNullExpressionValue(findViewById2, "findViewById(...)");
                this.tvWeekTime = (TextView) findViewById2;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void bind$lambda$0(WeekAdapter this$0, WeekData weekData, View view) {
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(weekData, "$weekData");
                this$0.onWeekClick.invoke(Integer.valueOf(weekData.getWeekIndex()));
            }

            public final void bind(@NotNull final WeekData weekData, boolean isSelected) {
                Intrinsics.checkNotNullParameter(weekData, "weekData");
                this.tvWeekLabel.setText(weekData.getWeekLabel());
                TextView textView = this.tvWeekTime;
                DateUtil dateUtil = DateUtil.INSTANCE;
                textView.setText(dateUtil.dateFormat(DateUtil.FORMAT_TYPE_MD_2, weekData.getStartDate()) + "-" + dateUtil.dateFormat(DateUtil.FORMAT_TYPE_MD_2, weekData.getEndDate()));
                if (isSelected) {
                    this.itemView.setBackgroundResource(R.drawable.bg_week_selected);
                    this.tvWeekLabel.setTextColor(ContextCompat.getColor(this.itemView.getContext(), R.color.color_card_1));
                    this.tvWeekTime.setTextColor(ContextCompat.getColor(this.itemView.getContext(), R.color.color_card_1));
                } else {
                    this.itemView.setBackgroundResource(R.drawable.bg_week_normal);
                    this.tvWeekLabel.setTextColor(ContextCompat.getColor(this.itemView.getContext(), R.color.color_text_secondary));
                    this.tvWeekTime.setTextColor(ContextCompat.getColor(this.itemView.getContext(), R.color.color_text_secondary));
                }
                View view = this.itemView;
                final WeekAdapter weekAdapter = this.this$0;
                view.setOnClickListener(new View.OnClickListener() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.plan.OooO00o
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        RunPlanDetailActivity.WeekAdapter.WeekViewHolder.bind$lambda$0(RunPlanDetailActivity.WeekAdapter.this, weekData, view2);
                    }
                });
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public WeekAdapter(@NotNull RunPlanDetailActivity runPlanDetailActivity, @NotNull List<WeekData> weekDataList, Function1<? super Integer, Unit> onWeekClick) {
            Intrinsics.checkNotNullParameter(weekDataList, "weekDataList");
            Intrinsics.checkNotNullParameter(onWeekClick, "onWeekClick");
            this.this$0 = runPlanDetailActivity;
            this.weekDataList = weekDataList;
            this.onWeekClick = onWeekClick;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.weekDataList.size();
        }

        public final void setSelectedWeek(int weekIndex) {
            if (weekIndex < 0 || weekIndex >= this.weekDataList.size()) {
                return;
            }
            int i = this.selectedWeekIndex;
            this.selectedWeekIndex = weekIndex;
            if (i >= 0 && i < this.weekDataList.size()) {
                notifyItemChanged(i);
            }
            if (weekIndex < 0 || weekIndex >= this.weekDataList.size()) {
                return;
            }
            notifyItemChanged(weekIndex);
        }

        public final void updateData(@NotNull List<WeekData> newData) {
            Intrinsics.checkNotNullParameter(newData, "newData");
            this.weekDataList = newData;
            this.selectedWeekIndex = 0;
            notifyDataSetChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(@NotNull WeekViewHolder holder, int position) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            holder.bind(this.weekDataList.get(position), position == this.selectedWeekIndex);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @NotNull
        public WeekViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            View inflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_run_plan_detail_week, parent, false);
            Intrinsics.checkNotNull(inflate);
            return new WeekViewHolder(this, inflate);
        }
    }

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[BMICalculator.BMICategory.values().length];
            try {
                iArr[BMICalculator.BMICategory.NORMAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[BMICalculator.BMICategory.UNDERWEIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[BMICalculator.BMICategory.OVERWEIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final /* synthetic */ ActivityRunPlanDetailBinding access$getBinding(RunPlanDetailActivity runPlanDetailActivity) {
        return runPlanDetailActivity.getBinding();
    }

    private final native List<Integer> adjustWeekdaysToRules(List<Integer> weekdays, int dailyDistance);

    private final native boolean checkIfLimitedByRules(int dailyDistance, int weeklyFrequency);

    /* JADX INFO: Access modifiers changed from: private */
    public final native void fillWeekData(WeekData weekData, RunCalendarModel runCalendarModel);

    private final native void generateCalendarData();

    private final native void generateWeekList();

    private final native List<Integer> getAvailableRunWeekdays();

    private final native void getCalendarDetail();

    private final native List<Integer> getCurrentRunWeekdays();

    private final native int getCurrentWeekIndex();

    private final native RunModel getRunModel();

    private final native SemesterInfoModel getSemesterInfoModel();

    /* JADX INFO: Access modifiers changed from: private */
    public final native void getWeekCalendar(WeekData weekData, Function1<? super RunCalendarModel, Unit> onSuccess);

    private final native void getWeekConfig(WeekData weekData, Function1<? super RunCalendarModel, Unit> onSuccess);

    private final native void initCalendarView();

    private final native void initListener();

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void initListener$lambda$4$lambda$1(RunPlanDetailActivity runPlanDetailActivity, View view);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void initListener$lambda$4$lambda$3(RunPlanDetailActivity runPlanDetailActivity, View view);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void initListener$lambda$4$lambda$3$lambda$2(RunPlanDetailActivity runPlanDetailActivity, int i);

    private final native void initPersonalInfo();

    private final native void initSemesterInfo();

    private final native void initWeekSelector();

    private final native void loadRunHistoryConfig();

    /* JADX INFO: Access modifiers changed from: private */
    public final native void loadWeekData(int weekIndex);

    private final native void selectCurrentWeek();

    /* JADX INFO: Access modifiers changed from: private */
    public final native void selectWeek(int weekIndex);

    private final native void setupCalendarRecyclerView();

    private final native void setupRecyclerView();

    private final native void setupToolbar();

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void setupToolbar$lambda$5(RunPlanDetailActivity runPlanDetailActivity, View view);

    private final native void showRunPlanTargetDialog();

    private final native void showRunPlanTargetDialogWithAdjustedWeekdays(List<Integer> adjustedWeekdays);

    private final native void startRunPlanActivityWithExistingData();

    /* JADX INFO: Access modifiers changed from: private */
    public final native void updateDailyRunningData(WeekData weekData, RunCalendarModel calendarModel);

    private final native void updateRunCalendarConfig(List<Integer> weekdays, int dailyDistance);

    /* JADX INFO: Access modifiers changed from: private */
    public final native void updateRunWeekdays(List<Integer> weekdays);

    /* JADX INFO: Access modifiers changed from: private */
    public final native void updateWeekDataUI(WeekData weekData);

    private final native void updateWeekSelectorUI();

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public native void initData();

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public native void initView();
}
