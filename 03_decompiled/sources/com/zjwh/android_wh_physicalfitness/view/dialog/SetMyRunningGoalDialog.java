package com.zjwh.android_wh_physicalfitness.view.dialog;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.amap.api.services.core.AMapException;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.huawei.openalliance.ad.constant.br;
import com.xiaomi.onetrack.g.b;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.common.BaseDialog;
import com.zjwh.android_wh_physicalfitness.common.action.AnimAction;
import com.zjwh.android_wh_physicalfitness.entity.run.RunGoalsLastModel;
import com.zjwh.android_wh_physicalfitness.entity.run.RunGoalsModelsKt;
import com.zjwh.android_wh_physicalfitness.entity.run.RunGoalsQueryResModel;
import com.zjwh.android_wh_physicalfitness.entity.run.RunGoalsTypeModel;
import com.zjwh.android_wh_physicalfitness.entity.run.RunGoalsTypeOptionsModel;
import com.zjwh.android_wh_physicalfitness.net.CommonApiManager;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.utils.MyRunningGoalStore;
import com.zjwh.android_wh_physicalfitness.view.dialog.CustomGoalCalorieDialog;
import com.zjwh.android_wh_physicalfitness.view.dialog.CustomGoalDistanceDialog;
import com.zjwh.android_wh_physicalfitness.view.dialog.CustomGoalDurationDialog;
import com.zjwh.android_wh_physicalfitness.view.dialog.CustomGoalPaceDialog;
import com.zjwh.android_wh_physicalfitness.view.dialog.SetMyRunningGoalDialog;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0002\u0003\u0004B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0005"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/view/dialog/SetMyRunningGoalDialog;", "", "()V", "Builder", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class SetMyRunningGoalDialog {

    @NotNull
    private static final List<RunGoalsTypeModel> OPTIONS_DISTANCE = CollectionsKt.listOf((Object[]) new RunGoalsTypeModel[]{new RunGoalsTypeModel(800, null, 1), new RunGoalsTypeModel(5000, null, 1), new RunGoalsTypeModel(10000, null, 1), new RunGoalsTypeModel(b.b, null, 1), new RunGoalsTypeModel(20000, null, 1), new RunGoalsTypeModel(-1, "自定义", 1)});

    @NotNull
    private static final List<RunGoalsTypeModel> OPTIONS_DURATION = CollectionsKt.listOf((Object[]) new RunGoalsTypeModel[]{new RunGoalsTypeModel(900, null, 2), new RunGoalsTypeModel(AMapException.CODE_AMAP_CLIENT_ERRORCODE_MISSSING, null, 2), new RunGoalsTypeModel(2700, null, 2), new RunGoalsTypeModel(3600, null, 2), new RunGoalsTypeModel(5400, null, 2), new RunGoalsTypeModel(-1, "自定义", 2)});

    @NotNull
    private static final List<RunGoalsTypeModel> OPTIONS_PACE = CollectionsKt.listOf((Object[]) new RunGoalsTypeModel[]{new RunGoalsTypeModel(330, null, 3), new RunGoalsTypeModel(360, null, 3), new RunGoalsTypeModel(390, null, 3), new RunGoalsTypeModel(420, null, 3), new RunGoalsTypeModel(MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_MPD_SOCKET_CONNECT_TIME, null, 3), new RunGoalsTypeModel(-1, "自定义", 3)});

    @NotNull
    private static final List<RunGoalsTypeModel> OPTIONS_CALORIE = CollectionsKt.listOf((Object[]) new RunGoalsTypeModel[]{new RunGoalsTypeModel(200, "一碗米饭🍚", 4), new RunGoalsTypeModel(300, "一个鸡腿🍗", 4), new RunGoalsTypeModel(400, "一杯奶茶🧋", 4), new RunGoalsTypeModel(500, "一份意面🍝", 4), new RunGoalsTypeModel(600, "一顿火锅🍲", 4), new RunGoalsTypeModel(-1, "自定义", 4)});

    @Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0016\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0002ijB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0016\u0010S\u001a\b\u0012\u0004\u0012\u00020U0T2\u0006\u0010V\u001a\u00020=H\u0002J \u0010W\u001a\u00020-2\u0006\u0010X\u001a\u00020=2\u0006\u0010Y\u001a\u00020=2\u0006\u0010Z\u001a\u00020(H\u0002J\b\u0010[\u001a\u00020-H\u0002J\u000e\u0010\\\u001a\u00020\u00002\u0006\u0010]\u001a\u00020\u0016J>\u0010^\u001a\u00020\u000026\u0010_\u001a2\u0012\u0013\u0012\u00110(¢\u0006\f\b)\u0012\b\b*\u0012\u0004\b\b(+\u0012\u0013\u0012\u00110(¢\u0006\f\b)\u0012\b\b*\u0012\u0004\b\b(,\u0012\u0004\u0012\u00020-0'J\u0014\u0010`\u001a\u00020\u00002\f\u0010_\u001a\b\u0012\u0004\u0012\u00020-0/J\u000e\u0010a\u001a\u00020\u00002\u0006\u0010b\u001a\u00020;J\b\u0010c\u001a\u00020-H\u0002J\u0010\u0010d\u001a\u00020-2\u0006\u0010+\u001a\u00020\u000fH\u0002J\b\u0010e\u001a\u00020-H\u0002J\b\u0010f\u001a\u00020-H\u0002J\u0010\u0010g\u001a\u00020-2\u0006\u0010+\u001a\u00020\u000fH\u0002J\u0010\u0010h\u001a\u00020-2\u0006\u0010+\u001a\u00020\u000fH\u0002R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u001b\u0010\u000b\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\n\u001a\u0004\b\f\u0010\bR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\n\u001a\u0004\b\u0012\u0010\u0013R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0017\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\n\u001a\u0004\b\u0018\u0010\u0013R\u001b\u0010\u001a\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\n\u001a\u0004\b\u001b\u0010\u0013R\u001b\u0010\u001d\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\n\u001a\u0004\b\u001e\u0010\u0013R\u001b\u0010 \u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010\n\u001a\u0004\b!\u0010\u0013R\u001b\u0010#\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010\n\u001a\u0004\b$\u0010\u0013R@\u0010&\u001a4\u0012\u0013\u0012\u00110(¢\u0006\f\b)\u0012\b\b*\u0012\u0004\b\b(+\u0012\u0013\u0012\u00110(¢\u0006\f\b)\u0012\b\b*\u0012\u0004\b\b(,\u0012\u0004\u0012\u00020-\u0018\u00010'X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010.\u001a\n\u0012\u0004\u0012\u00020-\u0018\u00010/X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u000201X\u0082.¢\u0006\u0002\n\u0000R\u001b\u00102\u001a\u0002038BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b6\u0010\n\u001a\u0004\b4\u00105R\u001b\u00107\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b9\u0010\n\u001a\u0004\b8\u0010\u0013R\u000e\u0010:\u001a\u00020;X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020=X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010>\u001a\u0004\u0018\u00010(X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020@X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010A\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bC\u0010\n\u001a\u0004\bB\u0010\bR\u001b\u0010D\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bF\u0010\n\u001a\u0004\bE\u0010\bR\u001b\u0010G\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bI\u0010\n\u001a\u0004\bH\u0010\bR\u001b\u0010J\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bL\u0010\n\u001a\u0004\bK\u0010\bR\u001b\u0010M\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bO\u0010\n\u001a\u0004\bN\u0010\bR\u001b\u0010P\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bR\u0010\n\u001a\u0004\bQ\u0010\b¨\u0006k"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/view/dialog/SetMyRunningGoalDialog$Builder;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog$Builder;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "btnConfirm", "Landroid/widget/TextView;", "getBtnConfirm", "()Landroid/widget/TextView;", "btnConfirm$delegate", "Lkotlin/Lazy;", "btnNoGoal", "getBtnNoGoal", "btnNoGoal$delegate", "currentGoalType", "Lcom/zjwh/android_wh_physicalfitness/view/dialog/SetMyRunningGoalDialog$Builder$GoalType;", "dialogClose", "Landroid/view/View;", "getDialogClose", "()Landroid/view/View;", "dialogClose$delegate", "goalsData", "Lcom/zjwh/android_wh_physicalfitness/entity/run/RunGoalsQueryResModel;", "indicatorCalorie", "getIndicatorCalorie", "indicatorCalorie$delegate", "indicatorDistance", "getIndicatorDistance", "indicatorDistance$delegate", "indicatorDuration", "getIndicatorDuration", "indicatorDuration$delegate", "indicatorPace", "getIndicatorPace", "indicatorPace$delegate", "layoutLastGoal", "getLayoutLastGoal", "layoutLastGoal$delegate", "onConfirm", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "goalType", "goalValue", "", "onNoGoal", "Lkotlin/Function0;", "optionsAdapter", "Lcom/zjwh/android_wh_physicalfitness/view/dialog/SetMyRunningGoalDialog$Builder$GoalOptionsPagerAdapter;", "pagerOptions", "Landroidx/recyclerview/widget/RecyclerView;", "getPagerOptions", "()Landroidx/recyclerview/widget/RecyclerView;", "pagerOptions$delegate", "root", "getRoot", "root$delegate", "runType", "Lcom/zjwh/android_wh_physicalfitness/utils/MyRunningGoalStore$RunType;", "selectedChipIndex", "", "selectedChipValue", "selectedLastGoal", "", "tabCalorie", "getTabCalorie", "tabCalorie$delegate", "tabDistance", "getTabDistance", "tabDistance$delegate", "tabDuration", "getTabDuration", "tabDuration$delegate", "tabPace", "getTabPace", "tabPace$delegate", "tvLastGoalValue", "getTvLastGoalValue", "tvLastGoalValue$delegate", "tvTip", "getTvTip", "tvTip$delegate", "buildOptionsList", "", "Lcom/zjwh/android_wh_physicalfitness/entity/run/RunGoalsTypeModel;", "targetGoalType", "doSaveAndConfirm", "goalsType", "goalsValue", "displayValue", "openCustomDialog", "setGoalsData", "data", "setOnConfirm", br.f.s, "setOnNoGoal", "setRunType", "type", "setupListeners", "switchTab", "updateConfirmButton", "updateLastGoalRowStyle", "updateTabStyle", "updateTipText", "GoalOptionsPagerAdapter", "GoalType", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSetMyRunningGoalDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SetMyRunningGoalDialog.kt\ncom/zjwh/android_wh_physicalfitness/view/dialog/SetMyRunningGoalDialog$Builder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,603:1\n1#2:604\n1549#3:605\n1620#3,3:606\n288#3,2:609\n*S KotlinDebug\n*F\n+ 1 SetMyRunningGoalDialog.kt\ncom/zjwh/android_wh_physicalfitness/view/dialog/SetMyRunningGoalDialog$Builder\n*L\n264#1:605\n264#1:606,3\n342#1:609,2\n*E\n"})
    public static final class Builder extends BaseDialog.Builder<Builder> {

        /* renamed from: btnConfirm$delegate, reason: from kotlin metadata */
        @NotNull
        private final Lazy btnConfirm;

        /* renamed from: btnNoGoal$delegate, reason: from kotlin metadata */
        @NotNull
        private final Lazy btnNoGoal;

        @NotNull
        private GoalType currentGoalType;

        /* renamed from: dialogClose$delegate, reason: from kotlin metadata */
        @NotNull
        private final Lazy dialogClose;

        @Nullable
        private RunGoalsQueryResModel goalsData;

        /* renamed from: indicatorCalorie$delegate, reason: from kotlin metadata */
        @NotNull
        private final Lazy indicatorCalorie;

        /* renamed from: indicatorDistance$delegate, reason: from kotlin metadata */
        @NotNull
        private final Lazy indicatorDistance;

        /* renamed from: indicatorDuration$delegate, reason: from kotlin metadata */
        @NotNull
        private final Lazy indicatorDuration;

        /* renamed from: indicatorPace$delegate, reason: from kotlin metadata */
        @NotNull
        private final Lazy indicatorPace;

        /* renamed from: layoutLastGoal$delegate, reason: from kotlin metadata */
        @NotNull
        private final Lazy layoutLastGoal;

        @Nullable
        private Function2<? super String, ? super String, Unit> onConfirm;

        @Nullable
        private Function0<Unit> onNoGoal;
        private GoalOptionsPagerAdapter optionsAdapter;

        /* renamed from: pagerOptions$delegate, reason: from kotlin metadata */
        @NotNull
        private final Lazy pagerOptions;

        /* renamed from: root$delegate, reason: from kotlin metadata */
        @NotNull
        private final Lazy root;

        @NotNull
        private MyRunningGoalStore.RunType runType;
        private int selectedChipIndex;

        @Nullable
        private String selectedChipValue;
        private boolean selectedLastGoal;

        /* renamed from: tabCalorie$delegate, reason: from kotlin metadata */
        @NotNull
        private final Lazy tabCalorie;

        /* renamed from: tabDistance$delegate, reason: from kotlin metadata */
        @NotNull
        private final Lazy tabDistance;

        /* renamed from: tabDuration$delegate, reason: from kotlin metadata */
        @NotNull
        private final Lazy tabDuration;

        /* renamed from: tabPace$delegate, reason: from kotlin metadata */
        @NotNull
        private final Lazy tabPace;

        /* renamed from: tvLastGoalValue$delegate, reason: from kotlin metadata */
        @NotNull
        private final Lazy tvLastGoalValue;

        /* renamed from: tvTip$delegate, reason: from kotlin metadata */
        @NotNull
        private final Lazy tvTip;

        @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u000f\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0002H\u0014J\u0016\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rJ\u0010\u0010\u000f\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u0005J\u0018\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0005H\u0002R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/view/dialog/SetMyRunningGoalDialog$Builder$GoalOptionsPagerAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/zjwh/android_wh_physicalfitness/entity/run/RunGoalsTypeModel;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "selectedValue", "", "(Ljava/lang/String;)V", "convert", "", "holder", "item", "optionToDisplay", "value", "", "goalType", "setSelectedValue", "valueWithUnitSpannable", "Landroid/text/SpannableStringBuilder;", "valueStr", "unitStr", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
        public static final class GoalOptionsPagerAdapter extends BaseQuickAdapter<RunGoalsTypeModel, BaseViewHolder> {

            @Nullable
            private String selectedValue;

            public GoalOptionsPagerAdapter(@Nullable String str) {
                super(R.layout.dialog_set_goal_options_page, null, 2, null);
                this.selectedValue = str;
            }

            private final SpannableStringBuilder valueWithUnitSpannable(String valueStr, String unitStr) {
                String str = valueStr + " \n" + unitStr;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                int length = valueStr.length() + 2;
                if (unitStr.length() > 0 && length <= str.length()) {
                    spannableStringBuilder.setSpan(new AbsoluteSizeSpan((int) TypedValue.applyDimension(2, 12.0f, getContext().getResources().getDisplayMetrics())), length, str.length(), 33);
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(ContextCompat.getColor(getContext(), R.color.color_text_secondary_alpha)), length, str.length(), 33);
                }
                return spannableStringBuilder;
            }

            @NotNull
            public final String optionToDisplay(int value, int goalType) {
                if (goalType == 1) {
                    double d = value / 1000.0d;
                    long j = (long) d;
                    if (d == j) {
                        return j + "公里";
                    }
                    return d + "公里";
                }
                if (goalType != 2) {
                    if (goalType != 3) {
                        return String.valueOf(value);
                    }
                    String format = String.format((value / 60) + "'%02d''", Arrays.copyOf(new Object[]{Integer.valueOf(value % 60)}, 1));
                    Intrinsics.checkNotNullExpressionValue(format, "format(...)");
                    return format;
                }
                int i = value / 60;
                int i2 = value % 60;
                if (i2 == 0) {
                    return i + "分钟";
                }
                int i3 = value / 3600;
                int i4 = (value % 3600) / 60;
                String format2 = i3 > 0 ? String.format("%02d:%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i2)}, 3)) : String.format("%02d:%02d:%02d", Arrays.copyOf(new Object[]{0, Integer.valueOf(i4), Integer.valueOf(i2)}, 3));
                Intrinsics.checkNotNullExpressionValue(format2, "format(...)");
                return format2;
            }

            public final void setSelectedValue(@Nullable String value) {
                this.selectedValue = value;
            }

            @Override // com.chad.library.adapter.base.BaseQuickAdapter
            public void convert(@NotNull BaseViewHolder holder, @NotNull RunGoalsTypeModel item) {
                CharSequence text;
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(item, "item");
                TextView textView = (TextView) holder.getView(R.id.chip_1);
                if (item.getValue() != -1) {
                    Integer goalType = item.getGoalType();
                    if (goalType != null && goalType.intValue() == 4) {
                        int value = item.getValue();
                        Integer goalType2 = item.getGoalType();
                        text = valueWithUnitSpannable(optionToDisplay(value, goalType2 != null ? goalType2.intValue() : 1), String.valueOf(item.getText()));
                    } else {
                        int value2 = item.getValue();
                        Integer goalType3 = item.getGoalType();
                        text = optionToDisplay(value2, goalType3 != null ? goalType3.intValue() : 1);
                    }
                } else {
                    text = item.getText();
                }
                textView.setText(text);
                boolean areEqual = Intrinsics.areEqual(String.valueOf(item.getValue()), this.selectedValue);
                textView.setAlpha(areEqual ? 1.0f : 0.8f);
                textView.setBackgroundResource(areEqual ? R.drawable.bg_goal_last_goal : R.drawable.bg_goal_option_chip);
            }
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0082\u0081\u0002\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0007B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\b"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/view/dialog/SetMyRunningGoalDialog$Builder$GoalType;", "", "(Ljava/lang/String;I)V", "DISTANCE", "DURATION", "PACE", "CALORIE", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
        public static final class GoalType {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ GoalType[] $VALUES;

            /* renamed from: Companion, reason: from kotlin metadata */
            @NotNull
            public static final Companion INSTANCE;
            public static final GoalType DISTANCE = new GoalType("DISTANCE", 0);
            public static final GoalType DURATION = new GoalType("DURATION", 1);
            public static final GoalType PACE = new GoalType("PACE", 2);
            public static final GoalType CALORIE = new GoalType("CALORIE", 3);

            @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/view/dialog/SetMyRunningGoalDialog$Builder$GoalType$Companion;", "", "()V", "fromPosition", "Lcom/zjwh/android_wh_physicalfitness/view/dialog/SetMyRunningGoalDialog$Builder$GoalType;", "pos", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
            @SourceDebugExtension({"SMAP\nSetMyRunningGoalDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SetMyRunningGoalDialog.kt\ncom/zjwh/android_wh_physicalfitness/view/dialog/SetMyRunningGoalDialog$Builder$GoalType$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,603:1\n1#2:604\n*E\n"})
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                @NotNull
                public final GoalType fromPosition(int pos) {
                    EnumEntries<GoalType> entries = GoalType.getEntries();
                    return (GoalType) ((pos < 0 || pos > CollectionsKt.getLastIndex(entries)) ? GoalType.DISTANCE : entries.get(pos));
                }

                private Companion() {
                }
            }

            private static final /* synthetic */ GoalType[] $values() {
                return new GoalType[]{DISTANCE, DURATION, PACE, CALORIE};
            }

            static {
                GoalType[] $values = $values();
                $VALUES = $values;
                $ENTRIES = EnumEntriesKt.enumEntries($values);
                INSTANCE = new Companion(null);
            }

            private GoalType(String str, int i) {
            }

            @NotNull
            public static EnumEntries<GoalType> getEntries() {
                return $ENTRIES;
            }

            public static GoalType valueOf(String str) {
                return (GoalType) Enum.valueOf(GoalType.class, str);
            }

            public static GoalType[] values() {
                return (GoalType[]) $VALUES.clone();
            }
        }

        @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[GoalType.values().length];
                try {
                    iArr[GoalType.DISTANCE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[GoalType.DURATION.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[GoalType.PACE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[GoalType.CALORIE.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Builder(@NotNull final Context context) {
            super(context);
            Intrinsics.checkNotNullParameter(context, "context");
            this.root = LazyKt.lazy(new Function0<View>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.SetMyRunningGoalDialog$Builder$root$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                public final View invoke() {
                    return LayoutInflater.from(context).inflate(R.layout.dialog_set_my_running_goal, (ViewGroup) new FrameLayout(context), false);
                }
            });
            this.layoutLastGoal = LazyKt.lazy(new Function0<View>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.SetMyRunningGoalDialog$Builder$layoutLastGoal$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                public final View invoke() {
                    View root;
                    root = SetMyRunningGoalDialog.Builder.this.getRoot();
                    return root.findViewById(R.id.layout_last_goal);
                }
            });
            this.tvLastGoalValue = LazyKt.lazy(new Function0<TextView>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.SetMyRunningGoalDialog$Builder$tvLastGoalValue$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                public final TextView invoke() {
                    View root;
                    root = SetMyRunningGoalDialog.Builder.this.getRoot();
                    return (TextView) root.findViewById(R.id.tv_last_goal_value);
                }
            });
            this.dialogClose = LazyKt.lazy(new Function0<View>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.SetMyRunningGoalDialog$Builder$dialogClose$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                public final View invoke() {
                    View root;
                    root = SetMyRunningGoalDialog.Builder.this.getRoot();
                    return root.findViewById(R.id.dialog_close);
                }
            });
            this.btnNoGoal = LazyKt.lazy(new Function0<TextView>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.SetMyRunningGoalDialog$Builder$btnNoGoal$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                public final TextView invoke() {
                    View root;
                    root = SetMyRunningGoalDialog.Builder.this.getRoot();
                    return (TextView) root.findViewById(R.id.btn_no_goal);
                }
            });
            this.btnConfirm = LazyKt.lazy(new Function0<TextView>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.SetMyRunningGoalDialog$Builder$btnConfirm$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                public final TextView invoke() {
                    View root;
                    root = SetMyRunningGoalDialog.Builder.this.getRoot();
                    return (TextView) root.findViewById(R.id.btn_confirm);
                }
            });
            this.tabDistance = LazyKt.lazy(new Function0<TextView>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.SetMyRunningGoalDialog$Builder$tabDistance$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                public final TextView invoke() {
                    View root;
                    root = SetMyRunningGoalDialog.Builder.this.getRoot();
                    return (TextView) root.findViewById(R.id.tab_distance);
                }
            });
            this.tabDuration = LazyKt.lazy(new Function0<TextView>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.SetMyRunningGoalDialog$Builder$tabDuration$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                public final TextView invoke() {
                    View root;
                    root = SetMyRunningGoalDialog.Builder.this.getRoot();
                    return (TextView) root.findViewById(R.id.tab_duration);
                }
            });
            this.tabCalorie = LazyKt.lazy(new Function0<TextView>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.SetMyRunningGoalDialog$Builder$tabCalorie$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                public final TextView invoke() {
                    View root;
                    root = SetMyRunningGoalDialog.Builder.this.getRoot();
                    return (TextView) root.findViewById(R.id.tab_calorie);
                }
            });
            this.tabPace = LazyKt.lazy(new Function0<TextView>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.SetMyRunningGoalDialog$Builder$tabPace$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                public final TextView invoke() {
                    View root;
                    root = SetMyRunningGoalDialog.Builder.this.getRoot();
                    return (TextView) root.findViewById(R.id.tab_pace);
                }
            });
            this.indicatorDistance = LazyKt.lazy(new Function0<View>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.SetMyRunningGoalDialog$Builder$indicatorDistance$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                public final View invoke() {
                    View root;
                    root = SetMyRunningGoalDialog.Builder.this.getRoot();
                    return root.findViewById(R.id.indicator_distance);
                }
            });
            this.indicatorDuration = LazyKt.lazy(new Function0<View>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.SetMyRunningGoalDialog$Builder$indicatorDuration$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                public final View invoke() {
                    View root;
                    root = SetMyRunningGoalDialog.Builder.this.getRoot();
                    return root.findViewById(R.id.indicator_duration);
                }
            });
            this.indicatorCalorie = LazyKt.lazy(new Function0<View>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.SetMyRunningGoalDialog$Builder$indicatorCalorie$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                public final View invoke() {
                    View root;
                    root = SetMyRunningGoalDialog.Builder.this.getRoot();
                    return root.findViewById(R.id.indicator_calorie);
                }
            });
            this.indicatorPace = LazyKt.lazy(new Function0<View>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.SetMyRunningGoalDialog$Builder$indicatorPace$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                public final View invoke() {
                    View root;
                    root = SetMyRunningGoalDialog.Builder.this.getRoot();
                    return root.findViewById(R.id.indicator_pace);
                }
            });
            this.pagerOptions = LazyKt.lazy(new Function0<RecyclerView>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.SetMyRunningGoalDialog$Builder$pagerOptions$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                public final RecyclerView invoke() {
                    View root;
                    root = SetMyRunningGoalDialog.Builder.this.getRoot();
                    return (RecyclerView) root.findViewById(R.id.pager_options);
                }
            });
            this.tvTip = LazyKt.lazy(new Function0<TextView>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.SetMyRunningGoalDialog$Builder$tvTip$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                public final TextView invoke() {
                    View root;
                    root = SetMyRunningGoalDialog.Builder.this.getRoot();
                    return (TextView) root.findViewById(R.id.tv_tip);
                }
            });
            this.runType = MyRunningGoalStore.RunType.CREDIT;
            this.currentGoalType = GoalType.DISTANCE;
            this.selectedChipIndex = -1;
            setContentView(getRoot());
            setAnimStyle(AnimAction.INSTANCE.getANIM_BOTTOM());
            setCancelable(true);
            setCanceledOnTouchOutside(true);
            setOnCreateListener(new BaseDialog.OnCreateListener() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.SetMyRunningGoalDialog.Builder.1
                @Override // com.zjwh.android_wh_physicalfitness.common.BaseDialog.OnCreateListener
                public void onCreate(@Nullable BaseDialog dialog) {
                    Builder.this.setupListeners();
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final List<RunGoalsTypeModel> buildOptionsList(int targetGoalType) {
            Collection emptyList;
            List<RunGoalsTypeModel> optionsList;
            RunGoalsQueryResModel runGoalsQueryResModel = this.goalsData;
            Object obj = null;
            if ((runGoalsQueryResModel != null ? runGoalsQueryResModel.getGoals() : null) == null || runGoalsQueryResModel.getGoals().size() < 3) {
                return targetGoalType != 1 ? targetGoalType != 2 ? targetGoalType != 3 ? targetGoalType != 4 ? SetMyRunningGoalDialog.OPTIONS_DISTANCE : SetMyRunningGoalDialog.OPTIONS_CALORIE : SetMyRunningGoalDialog.OPTIONS_PACE : SetMyRunningGoalDialog.OPTIONS_DURATION : SetMyRunningGoalDialog.OPTIONS_DISTANCE;
            }
            Iterator<T> it = runGoalsQueryResModel.getGoals().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (((RunGoalsTypeOptionsModel) next).getGoalType() == targetGoalType) {
                    obj = next;
                    break;
                }
            }
            RunGoalsTypeOptionsModel runGoalsTypeOptionsModel = (RunGoalsTypeOptionsModel) obj;
            if (runGoalsTypeOptionsModel == null || (optionsList = runGoalsTypeOptionsModel.getOptionsList()) == null) {
                emptyList = CollectionsKt.emptyList();
            } else {
                List<RunGoalsTypeModel> list = optionsList;
                emptyList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                for (RunGoalsTypeModel runGoalsTypeModel : list) {
                    runGoalsTypeModel.setGoalType(Integer.valueOf(targetGoalType));
                    emptyList.add(runGoalsTypeModel);
                }
            }
            return CollectionsKt.plus((Collection<? extends RunGoalsTypeModel>) emptyList, new RunGoalsTypeModel(-1, "自定义", Integer.valueOf(targetGoalType)));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void doSaveAndConfirm(int goalsType, int goalsValue, String displayValue) {
            AppExtendKt.log("runType " + this.runType + "  goalsType " + goalsType + "  goalsValue " + goalsValue);
            FlowKt.launchIn(CommonApiManager.INSTANCE.saveRunGoals(this.runType, goalsType, goalsValue, new SetMyRunningGoalDialog$Builder$doSaveAndConfirm$1(this, goalsType, goalsValue, displayValue)), CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()));
        }

        private final TextView getBtnConfirm() {
            Object value = this.btnConfirm.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return (TextView) value;
        }

        private final TextView getBtnNoGoal() {
            Object value = this.btnNoGoal.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return (TextView) value;
        }

        private final View getDialogClose() {
            Object value = this.dialogClose.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return (View) value;
        }

        private final View getIndicatorCalorie() {
            Object value = this.indicatorCalorie.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return (View) value;
        }

        private final View getIndicatorDistance() {
            Object value = this.indicatorDistance.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return (View) value;
        }

        private final View getIndicatorDuration() {
            Object value = this.indicatorDuration.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return (View) value;
        }

        private final View getIndicatorPace() {
            Object value = this.indicatorPace.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return (View) value;
        }

        private final View getLayoutLastGoal() {
            Object value = this.layoutLastGoal.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return (View) value;
        }

        private final RecyclerView getPagerOptions() {
            Object value = this.pagerOptions.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return (RecyclerView) value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final View getRoot() {
            Object value = this.root.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return (View) value;
        }

        private final TextView getTabCalorie() {
            Object value = this.tabCalorie.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return (TextView) value;
        }

        private final TextView getTabDistance() {
            Object value = this.tabDistance.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return (TextView) value;
        }

        private final TextView getTabDuration() {
            Object value = this.tabDuration.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return (TextView) value;
        }

        private final TextView getTabPace() {
            Object value = this.tabPace.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return (TextView) value;
        }

        private final TextView getTvLastGoalValue() {
            Object value = this.tvLastGoalValue.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return (TextView) value;
        }

        private final TextView getTvTip() {
            Object value = this.tvTip.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return (TextView) value;
        }

        private final void openCustomDialog() {
            int i = WhenMappings.$EnumSwitchMapping$0[this.currentGoalType.ordinal()];
            if (i == 1) {
                new CustomGoalDistanceDialog.Builder(getContextBuilder()).setOnConfirm(new Function1<String, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.SetMyRunningGoalDialog$Builder$openCustomDialog$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(String str) {
                        invoke2(str);
                        return Unit.INSTANCE;
                    }

                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull String value) {
                        Intrinsics.checkNotNullParameter(value, "value");
                        Integer displayToGoalsValue = RunGoalsModelsKt.displayToGoalsValue(1, value);
                        if (displayToGoalsValue != null) {
                            SetMyRunningGoalDialog.Builder.this.doSaveAndConfirm(1, displayToGoalsValue.intValue(), value);
                        } else {
                            AppExtendKt.toast("目标值无效");
                        }
                    }
                }).show();
                return;
            }
            if (i == 2) {
                new CustomGoalDurationDialog.Builder(getContextBuilder()).setOnConfirm(new Function1<String, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.SetMyRunningGoalDialog$Builder$openCustomDialog$2
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(String str) {
                        invoke2(str);
                        return Unit.INSTANCE;
                    }

                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull String value) {
                        Intrinsics.checkNotNullParameter(value, "value");
                        AppExtendKt.log(value);
                        Integer displayToGoalsValue = RunGoalsModelsKt.displayToGoalsValue(2, value);
                        if (displayToGoalsValue != null) {
                            SetMyRunningGoalDialog.Builder.this.doSaveAndConfirm(2, displayToGoalsValue.intValue(), value);
                        } else {
                            AppExtendKt.toast("目标值无效");
                        }
                    }
                }).show();
            } else if (i == 3) {
                new CustomGoalPaceDialog.Builder(getContextBuilder()).setOnConfirm(new Function1<String, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.SetMyRunningGoalDialog$Builder$openCustomDialog$3
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(String str) {
                        invoke2(str);
                        return Unit.INSTANCE;
                    }

                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull String value) {
                        Intrinsics.checkNotNullParameter(value, "value");
                        Integer displayToGoalsValue = RunGoalsModelsKt.displayToGoalsValue(3, value);
                        if (displayToGoalsValue != null) {
                            SetMyRunningGoalDialog.Builder.this.doSaveAndConfirm(3, displayToGoalsValue.intValue(), value);
                        } else {
                            AppExtendKt.toast("目标值无效");
                        }
                    }
                }).show();
            } else {
                if (i != 4) {
                    return;
                }
                new CustomGoalCalorieDialog.Builder(getContextBuilder()).setOnConfirm(new Function1<String, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.SetMyRunningGoalDialog$Builder$openCustomDialog$4
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(String str) {
                        invoke2(str);
                        return Unit.INSTANCE;
                    }

                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull String value) {
                        Intrinsics.checkNotNullParameter(value, "value");
                        Integer displayToGoalsValue = RunGoalsModelsKt.displayToGoalsValue(4, value);
                        if (displayToGoalsValue != null) {
                            SetMyRunningGoalDialog.Builder.this.doSaveAndConfirm(4, displayToGoalsValue.intValue(), value);
                        } else {
                            AppExtendKt.toast("目标值无效");
                        }
                    }
                }).show();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void setupListeners() {
            String str;
            RunGoalsQueryResModel runGoalsQueryResModel = this.goalsData;
            GoalOptionsPagerAdapter goalOptionsPagerAdapter = null;
            final RunGoalsLastModel lastGoals = runGoalsQueryResModel != null ? runGoalsQueryResModel.getLastGoals() : null;
            boolean z = lastGoals != null;
            getLayoutLastGoal().setVisibility(z ? 0 : 8);
            TextView tvLastGoalValue = getTvLastGoalValue();
            if (lastGoals == null || (str = RunGoalsModelsKt.toDisplayString(lastGoals)) == null) {
                str = "";
            }
            tvLastGoalValue.setText(str);
            this.selectedLastGoal = z;
            this.selectedChipValue = null;
            this.selectedChipIndex = -1;
            GoalType goalType = GoalType.DISTANCE;
            updateTabStyle(goalType);
            updateTipText(goalType);
            updateLastGoalRowStyle();
            updateConfirmButton();
            AppExtendKt.setOnClickListen$default(getLayoutLastGoal(), 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.SetMyRunningGoalDialog$Builder$setupListeners$1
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
                    SetMyRunningGoalDialog.Builder.GoalOptionsPagerAdapter goalOptionsPagerAdapter2;
                    SetMyRunningGoalDialog.Builder.GoalOptionsPagerAdapter goalOptionsPagerAdapter3;
                    if (RunGoalsLastModel.this == null) {
                        return;
                    }
                    this.selectedLastGoal = true;
                    SetMyRunningGoalDialog.Builder.GoalOptionsPagerAdapter goalOptionsPagerAdapter4 = null;
                    this.selectedChipValue = null;
                    this.selectedChipIndex = -1;
                    goalOptionsPagerAdapter2 = this.optionsAdapter;
                    if (goalOptionsPagerAdapter2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("optionsAdapter");
                        goalOptionsPagerAdapter2 = null;
                    }
                    goalOptionsPagerAdapter2.setSelectedValue(null);
                    goalOptionsPagerAdapter3 = this.optionsAdapter;
                    if (goalOptionsPagerAdapter3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("optionsAdapter");
                    } else {
                        goalOptionsPagerAdapter4 = goalOptionsPagerAdapter3;
                    }
                    goalOptionsPagerAdapter4.notifyDataSetChanged();
                    this.updateLastGoalRowStyle();
                    this.updateConfirmButton();
                }
            }, 1, null);
            this.optionsAdapter = new GoalOptionsPagerAdapter(null);
            RecyclerView pagerOptions = getPagerOptions();
            GoalOptionsPagerAdapter goalOptionsPagerAdapter2 = this.optionsAdapter;
            if (goalOptionsPagerAdapter2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("optionsAdapter");
                goalOptionsPagerAdapter2 = null;
            }
            pagerOptions.setAdapter(goalOptionsPagerAdapter2);
            GoalOptionsPagerAdapter goalOptionsPagerAdapter3 = this.optionsAdapter;
            if (goalOptionsPagerAdapter3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("optionsAdapter");
                goalOptionsPagerAdapter3 = null;
            }
            goalOptionsPagerAdapter3.setList(buildOptionsList(1));
            GoalOptionsPagerAdapter goalOptionsPagerAdapter4 = this.optionsAdapter;
            if (goalOptionsPagerAdapter4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("optionsAdapter");
            } else {
                goalOptionsPagerAdapter = goalOptionsPagerAdapter4;
            }
            goalOptionsPagerAdapter.setOnItemClickListener(new OnItemClickListener() { // from class: rs0
                @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                    SetMyRunningGoalDialog.Builder.setupListeners$lambda$0(SetMyRunningGoalDialog.Builder.this, baseQuickAdapter, view, i);
                }
            });
            AppExtendKt.setOnClickListen$default(getDialogClose(), 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.SetMyRunningGoalDialog$Builder$setupListeners$3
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
                    SetMyRunningGoalDialog.Builder.this.dismiss();
                }
            }, 1, null);
            AppExtendKt.setOnClickListen$default(getBtnNoGoal(), 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.SetMyRunningGoalDialog$Builder$setupListeners$4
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
                    MyRunningGoalStore.RunType runType;
                    Function0 function0;
                    MyRunningGoalStore myRunningGoalStore = MyRunningGoalStore.INSTANCE;
                    runType = SetMyRunningGoalDialog.Builder.this.runType;
                    myRunningGoalStore.clear(runType);
                    function0 = SetMyRunningGoalDialog.Builder.this.onNoGoal;
                    if (function0 != null) {
                        function0.invoke();
                    }
                    SetMyRunningGoalDialog.Builder.this.dismiss();
                }
            }, 1, null);
            AppExtendKt.setOnClickListen$default(getBtnConfirm(), 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.SetMyRunningGoalDialog$Builder$setupListeners$5

                @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
                public /* synthetic */ class WhenMappings {
                    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                    static {
                        int[] iArr = new int[SetMyRunningGoalDialog.Builder.GoalType.values().length];
                        try {
                            iArr[SetMyRunningGoalDialog.Builder.GoalType.DISTANCE.ordinal()] = 1;
                        } catch (NoSuchFieldError unused) {
                        }
                        try {
                            iArr[SetMyRunningGoalDialog.Builder.GoalType.DURATION.ordinal()] = 2;
                        } catch (NoSuchFieldError unused2) {
                        }
                        try {
                            iArr[SetMyRunningGoalDialog.Builder.GoalType.PACE.ordinal()] = 3;
                        } catch (NoSuchFieldError unused3) {
                        }
                        try {
                            iArr[SetMyRunningGoalDialog.Builder.GoalType.CALORIE.ordinal()] = 4;
                        } catch (NoSuchFieldError unused4) {
                        }
                        $EnumSwitchMapping$0 = iArr;
                    }
                }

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
                    boolean z2;
                    String str2;
                    SetMyRunningGoalDialog.Builder.GoalType goalType2;
                    MyRunningGoalStore.RunType runType;
                    z2 = SetMyRunningGoalDialog.Builder.this.selectedLastGoal;
                    if (z2) {
                        RunGoalsLastModel runGoalsLastModel = lastGoals;
                        if (runGoalsLastModel == null) {
                            return;
                        }
                        SetMyRunningGoalDialog.Builder.this.doSaveAndConfirm(runGoalsLastModel.getGoalType(), runGoalsLastModel.getGoalValue(), RunGoalsModelsKt.toDisplayString(runGoalsLastModel));
                        return;
                    }
                    str2 = SetMyRunningGoalDialog.Builder.this.selectedChipValue;
                    if (str2 == null) {
                        return;
                    }
                    goalType2 = SetMyRunningGoalDialog.Builder.this.currentGoalType;
                    int i = WhenMappings.$EnumSwitchMapping$0[goalType2.ordinal()];
                    int i2 = 1;
                    if (i != 1) {
                        i2 = 2;
                        if (i != 2) {
                            i2 = 3;
                            if (i != 3) {
                                i2 = 4;
                                if (i != 4) {
                                    throw new NoWhenBranchMatchedException();
                                }
                            }
                        }
                    }
                    runType = SetMyRunningGoalDialog.Builder.this.runType;
                    AppExtendKt.log("runType " + runType + "  apiGoalType " + i2 + "  value " + str2);
                    SetMyRunningGoalDialog.Builder.this.doSaveAndConfirm(i2, Integer.parseInt(str2), str2);
                }
            }, 1, null);
            AppExtendKt.setOnClickListen$default(getTabDistance(), 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.SetMyRunningGoalDialog$Builder$setupListeners$6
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
                    SetMyRunningGoalDialog.Builder.GoalOptionsPagerAdapter goalOptionsPagerAdapter5;
                    List buildOptionsList;
                    SetMyRunningGoalDialog.Builder.this.switchTab(SetMyRunningGoalDialog.Builder.GoalType.DISTANCE);
                    goalOptionsPagerAdapter5 = SetMyRunningGoalDialog.Builder.this.optionsAdapter;
                    if (goalOptionsPagerAdapter5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("optionsAdapter");
                        goalOptionsPagerAdapter5 = null;
                    }
                    buildOptionsList = SetMyRunningGoalDialog.Builder.this.buildOptionsList(1);
                    goalOptionsPagerAdapter5.setList(buildOptionsList);
                }
            }, 1, null);
            AppExtendKt.setOnClickListen$default(getTabDuration(), 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.SetMyRunningGoalDialog$Builder$setupListeners$7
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
                    SetMyRunningGoalDialog.Builder.GoalOptionsPagerAdapter goalOptionsPagerAdapter5;
                    List buildOptionsList;
                    SetMyRunningGoalDialog.Builder.this.switchTab(SetMyRunningGoalDialog.Builder.GoalType.DURATION);
                    goalOptionsPagerAdapter5 = SetMyRunningGoalDialog.Builder.this.optionsAdapter;
                    if (goalOptionsPagerAdapter5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("optionsAdapter");
                        goalOptionsPagerAdapter5 = null;
                    }
                    buildOptionsList = SetMyRunningGoalDialog.Builder.this.buildOptionsList(2);
                    goalOptionsPagerAdapter5.setList(buildOptionsList);
                }
            }, 1, null);
            AppExtendKt.setOnClickListen$default(getTabCalorie(), 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.SetMyRunningGoalDialog$Builder$setupListeners$8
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
                    SetMyRunningGoalDialog.Builder.GoalOptionsPagerAdapter goalOptionsPagerAdapter5;
                    List buildOptionsList;
                    SetMyRunningGoalDialog.Builder.this.switchTab(SetMyRunningGoalDialog.Builder.GoalType.CALORIE);
                    goalOptionsPagerAdapter5 = SetMyRunningGoalDialog.Builder.this.optionsAdapter;
                    if (goalOptionsPagerAdapter5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("optionsAdapter");
                        goalOptionsPagerAdapter5 = null;
                    }
                    buildOptionsList = SetMyRunningGoalDialog.Builder.this.buildOptionsList(4);
                    goalOptionsPagerAdapter5.setList(buildOptionsList);
                }
            }, 1, null);
            AppExtendKt.setOnClickListen$default(getTabPace(), 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.SetMyRunningGoalDialog$Builder$setupListeners$9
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
                    SetMyRunningGoalDialog.Builder.GoalOptionsPagerAdapter goalOptionsPagerAdapter5;
                    List buildOptionsList;
                    SetMyRunningGoalDialog.Builder.this.switchTab(SetMyRunningGoalDialog.Builder.GoalType.PACE);
                    goalOptionsPagerAdapter5 = SetMyRunningGoalDialog.Builder.this.optionsAdapter;
                    if (goalOptionsPagerAdapter5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("optionsAdapter");
                        goalOptionsPagerAdapter5 = null;
                    }
                    buildOptionsList = SetMyRunningGoalDialog.Builder.this.buildOptionsList(3);
                    goalOptionsPagerAdapter5.setList(buildOptionsList);
                }
            }, 1, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setupListeners$lambda$0(Builder this$0, BaseQuickAdapter adapter, View view, int i) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(adapter, "adapter");
            Intrinsics.checkNotNullParameter(view, "view");
            GoalOptionsPagerAdapter goalOptionsPagerAdapter = this$0.optionsAdapter;
            GoalOptionsPagerAdapter goalOptionsPagerAdapter2 = null;
            if (goalOptionsPagerAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("optionsAdapter");
                goalOptionsPagerAdapter = null;
            }
            List<RunGoalsTypeModel> data = goalOptionsPagerAdapter.getData();
            if (data.get(i).getValue() == -1) {
                this$0.openCustomDialog();
                return;
            }
            if (this$0.selectedChipIndex == -1) {
                this$0.selectedChipIndex = i;
            } else {
                GoalOptionsPagerAdapter goalOptionsPagerAdapter3 = this$0.optionsAdapter;
                if (goalOptionsPagerAdapter3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("optionsAdapter");
                    goalOptionsPagerAdapter3 = null;
                }
                goalOptionsPagerAdapter3.notifyItemChanged(this$0.selectedChipIndex);
                this$0.selectedChipIndex = i;
            }
            this$0.selectedLastGoal = false;
            this$0.selectedChipValue = String.valueOf(data.get(i).getValue());
            GoalOptionsPagerAdapter goalOptionsPagerAdapter4 = this$0.optionsAdapter;
            if (goalOptionsPagerAdapter4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("optionsAdapter");
                goalOptionsPagerAdapter4 = null;
            }
            goalOptionsPagerAdapter4.setSelectedValue(String.valueOf(data.get(i).getValue()));
            GoalOptionsPagerAdapter goalOptionsPagerAdapter5 = this$0.optionsAdapter;
            if (goalOptionsPagerAdapter5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("optionsAdapter");
            } else {
                goalOptionsPagerAdapter2 = goalOptionsPagerAdapter5;
            }
            goalOptionsPagerAdapter2.notifyItemChanged(i);
            this$0.updateLastGoalRowStyle();
            this$0.updateConfirmButton();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void switchTab(GoalType goalType) {
            this.currentGoalType = goalType;
            this.selectedChipIndex = -1;
            this.selectedChipValue = null;
            updateTabStyle(goalType);
            updateTipText(goalType);
            GoalOptionsPagerAdapter goalOptionsPagerAdapter = this.optionsAdapter;
            if (goalOptionsPagerAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("optionsAdapter");
                goalOptionsPagerAdapter = null;
            }
            goalOptionsPagerAdapter.setSelectedValue(null);
            updateConfirmButton();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void updateConfirmButton() {
            boolean z = this.selectedLastGoal || this.selectedChipValue != null;
            getBtnConfirm().setEnabled(z);
            getBtnConfirm().setAlpha(z ? 1.0f : 0.5f);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void updateLastGoalRowStyle() {
            getLayoutLastGoal().setBackgroundResource(this.selectedLastGoal ? R.drawable.bg_goal_last_goal : R.drawable.bg_goal_option_chip);
        }

        private final void updateTabStyle(GoalType goalType) {
            Context contextBuilder = getContextBuilder();
            int color = ContextCompat.getColor(contextBuilder, R.color.color_text_bright);
            int color2 = ContextCompat.getColor(contextBuilder, R.color.color_text_secondary);
            TextView tabDistance = getTabDistance();
            GoalType goalType2 = GoalType.DISTANCE;
            tabDistance.setTextColor(goalType == goalType2 ? color : color2);
            getTabDistance().setTextSize(goalType == goalType2 ? 16.0f : 14.0f);
            getTabDistance().setTypeface(null, goalType == goalType2 ? 1 : 0);
            TextView tabDuration = getTabDuration();
            GoalType goalType3 = GoalType.DURATION;
            tabDuration.setTextColor(goalType == goalType3 ? color : color2);
            getTabDuration().setTextSize(goalType == goalType3 ? 16.0f : 14.0f);
            getTabDuration().setTypeface(null, goalType == goalType3 ? 1 : 0);
            getTabCalorie().setTextColor(goalType == goalType3 ? color : color2);
            TextView tabCalorie = getTabCalorie();
            GoalType goalType4 = GoalType.CALORIE;
            tabCalorie.setTextSize(goalType == goalType4 ? 16.0f : 14.0f);
            getTabCalorie().setTypeface(null, goalType == goalType4 ? 1 : 0);
            TextView tabPace = getTabPace();
            GoalType goalType5 = GoalType.PACE;
            if (goalType != goalType5) {
                color = color2;
            }
            tabPace.setTextColor(color);
            getTabPace().setTextSize(goalType == goalType5 ? 16.0f : 14.0f);
            getTabPace().setTypeface(null, goalType != goalType5 ? 0 : 1);
            getIndicatorDistance().setVisibility(goalType == goalType2 ? 0 : 8);
            getIndicatorDuration().setVisibility(goalType == goalType3 ? 0 : 8);
            getIndicatorCalorie().setVisibility(goalType == goalType4 ? 0 : 8);
            getIndicatorPace().setVisibility(goalType != goalType5 ? 8 : 0);
        }

        /* JADX WARN: Code restructure failed: missing block: B:30:0x005a, code lost:
        
            if (r2 != null) goto L37;
         */
        /* JADX WARN: Removed duplicated region for block: B:27:0x0052  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private final void updateTipText(com.zjwh.android_wh_physicalfitness.view.dialog.SetMyRunningGoalDialog.Builder.GoalType r6) {
            /*
                r5 = this;
                int[] r0 = com.zjwh.android_wh_physicalfitness.view.dialog.SetMyRunningGoalDialog.Builder.WhenMappings.$EnumSwitchMapping$0
                int r6 = r6.ordinal()
                r6 = r0[r6]
                r0 = 1
                if (r6 == r0) goto L1b
                r1 = 2
                if (r6 == r1) goto L1c
                r1 = 3
                if (r6 == r1) goto L1c
                r1 = 4
                if (r6 != r1) goto L15
                goto L1c
            L15:
                kotlin.NoWhenBranchMatchedException r6 = new kotlin.NoWhenBranchMatchedException
                r6.<init>()
                throw r6
            L1b:
                r1 = r0
            L1c:
                com.zjwh.android_wh_physicalfitness.entity.run.RunGoalsQueryResModel r6 = r5.goalsData
                r2 = 0
                if (r6 == 0) goto L4b
                java.util.List r6 = r6.getGoals()
                if (r6 == 0) goto L4b
                java.lang.Iterable r6 = (java.lang.Iterable) r6
                java.util.Iterator r6 = r6.iterator()
            L2d:
                boolean r3 = r6.hasNext()
                if (r3 == 0) goto L41
                java.lang.Object r3 = r6.next()
                r4 = r3
                com.zjwh.android_wh_physicalfitness.entity.run.RunGoalsTypeOptionsModel r4 = (com.zjwh.android_wh_physicalfitness.entity.run.RunGoalsTypeOptionsModel) r4
                int r4 = r4.getGoalType()
                if (r4 != r1) goto L2d
                goto L42
            L41:
                r3 = r2
            L42:
                com.zjwh.android_wh_physicalfitness.entity.run.RunGoalsTypeOptionsModel r3 = (com.zjwh.android_wh_physicalfitness.entity.run.RunGoalsTypeOptionsModel) r3
                if (r3 == 0) goto L4b
                java.lang.String r6 = r3.getText()
                goto L4c
            L4b:
                r6 = r2
            L4c:
                android.widget.TextView r1 = r5.getTvTip()
                if (r6 == 0) goto L5d
                boolean r3 = kotlin.text.StringsKt.isBlank(r6)
                r0 = r0 ^ r3
                if (r0 == 0) goto L5a
                r2 = r6
            L5a:
                if (r2 == 0) goto L5d
                goto L5f
            L5d:
                java.lang.String r2 = ""
            L5f:
                r1.setText(r2)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.view.dialog.SetMyRunningGoalDialog.Builder.updateTipText(com.zjwh.android_wh_physicalfitness.view.dialog.SetMyRunningGoalDialog$Builder$GoalType):void");
        }

        @NotNull
        public final Builder setGoalsData(@NotNull RunGoalsQueryResModel data) {
            Intrinsics.checkNotNullParameter(data, "data");
            this.goalsData = data;
            return this;
        }

        @NotNull
        public final Builder setOnConfirm(@NotNull Function2<? super String, ? super String, Unit> listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.onConfirm = listener;
            return this;
        }

        @NotNull
        public final Builder setOnNoGoal(@NotNull Function0<Unit> listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.onNoGoal = listener;
            return this;
        }

        @NotNull
        public final Builder setRunType(@NotNull MyRunningGoalStore.RunType type) {
            Intrinsics.checkNotNullParameter(type, "type");
            this.runType = type;
            return this;
        }
    }
}
