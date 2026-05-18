package com.zjwh.android_wh_physicalfitness.activity;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.umeng.analytics.pro.aw;
import com.umeng.socialize.tracker.a;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.common.BaseActivity;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityRunPlanBinding;
import com.zjwh.android_wh_physicalfitness.entity.RunPlanGoalType;
import com.zjwh.android_wh_physicalfitness.entity.config.RunHistoryConfig;
import com.zjwh.android_wh_physicalfitness.entity.database.UserInfo;
import com.zjwh.android_wh_physicalfitness.entity.homepage.RunModel;
import com.zjwh.android_wh_physicalfitness.entity.homepage.SemesterInfoModel;
import com.zjwh.android_wh_physicalfitness.utils.BMICalculator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002OPB\u0005¢\u0006\u0002\u0010\u0003J\b\u0010$\u001a\u00020%H\u0002J\b\u0010&\u001a\u00020%H\u0002J\u0018\u0010'\u001a\u00020%2\u0006\u0010(\u001a\u00020\t2\u0006\u0010)\u001a\u00020\tH\u0002J\b\u0010*\u001a\u00020\rH\u0002J\b\u0010+\u001a\u00020%H\u0002J\u000e\u0010,\u001a\b\u0012\u0004\u0012\u00020\t0#H\u0002J\b\u0010-\u001a\u00020%H\u0002J\b\u0010.\u001a\u00020%H\u0002J\b\u0010/\u001a\u00020%H\u0002J\b\u00100\u001a\u00020%H\u0014J\b\u00101\u001a\u00020%H\u0002J\b\u00102\u001a\u00020%H\u0002J\b\u00103\u001a\u00020%H\u0002J\b\u00104\u001a\u00020%H\u0002J\b\u00105\u001a\u00020%H\u0002J\b\u00106\u001a\u00020%H\u0014J\b\u00107\u001a\u00020%H\u0002J\b\u00108\u001a\u00020%H\u0002J\b\u00109\u001a\u00020%H\u0002J\b\u0010:\u001a\u00020%H\u0002J\u0016\u0010;\u001a\u00020%2\f\u0010<\u001a\b\u0012\u0004\u0012\u00020%0=H\u0002J\b\u0010>\u001a\u00020%H\u0002J\b\u0010?\u001a\u00020%H\u0002J\b\u0010@\u001a\u00020%H\u0002J\b\u0010A\u001a\u00020%H\u0002J\b\u0010B\u001a\u00020%H\u0002J\u0018\u0010C\u001a\u00020%2\u0006\u0010D\u001a\u00020E2\u0006\u0010F\u001a\u00020\rH\u0002J\b\u0010G\u001a\u00020%H\u0002J\b\u0010H\u001a\u00020%H\u0002J\b\u0010I\u001a\u00020%H\u0002J\b\u0010J\u001a\u00020%H\u0002J\b\u0010K\u001a\u00020%H\u0002J\b\u0010L\u001a\u00020%H\u0002J\b\u0010M\u001a\u00020%H\u0002J\b\u0010N\u001a\u00020%H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u001d\u0010\u0014\u001a\u0004\u0018\u00010\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0016\u0010\u0017R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001d\u0010\u001c\u001a\u0004\u0018\u00010\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010\u0019\u001a\u0004\b\u001e\u0010\u001fR\u0010\u0010!\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\"\u001a\b\u0012\u0004\u0012\u00020\t0#X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006Q"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/activity/RunPlanActivity;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseActivity;", "Lcom/zjwh/android_wh_physicalfitness/databinding/ActivityRunPlanBinding;", "()V", "currentBMI", "", "currentHeight", "", "currentStep", "", "currentWeight", "dailyDistance", "isPlanAchievable", "", "realUserInfo", "Lcom/zjwh/android_wh_physicalfitness/entity/database/UserInfo;", "recommendedDailyDistance", "recommendedWeeklyFrequency", "runHistoryConfig", "Lcom/zjwh/android_wh_physicalfitness/entity/config/RunHistoryConfig;", "runModel", "Lcom/zjwh/android_wh_physicalfitness/entity/homepage/RunModel;", "getRunModel", "()Lcom/zjwh/android_wh_physicalfitness/entity/homepage/RunModel;", "runModel$delegate", "Lkotlin/Lazy;", "selectedGoalType", "Lcom/zjwh/android_wh_physicalfitness/entity/RunPlanGoalType;", "semesterInfoModel", "Lcom/zjwh/android_wh_physicalfitness/entity/homepage/SemesterInfoModel;", "getSemesterInfoModel", "()Lcom/zjwh/android_wh_physicalfitness/entity/homepage/SemesterInfoModel;", "semesterInfoModel$delegate", aw.m, "weeklyFrequency", "", "addRunCalendar", "", "calculateDefaultValues", "changeHeightAndWeight", "height", "weight", "checkEditMode", "checkPlanAchievability", "getAvailableRunWeekdays", "goToStepThree", "goToStepThreeWithEditMode", "goToStepTwo", a.c, "initHeightWeightPicker", "initListener", "initStepThreeUI", "initStepTwoUI", "initStepUI", "initView", "jumpToDetailPage", "loadRealData", "loadRunHistoryConfig", "setupEditMode", "showEditConfirmationDialog", "onConfirm", "Lkotlin/Function0;", "showRunPlanTargetDialog", "toggleStepOneDown", "toggleStepTwoDown", "updateConfigFromRealData", "updateGenerateButtonState", "updateGoalButtonState", com.hihonor.adsdk.base.g.j.e.a.hnadsk, "Landroid/view/View;", "isSelected", "updateGoalSelectionUI", "updateStepOneCollapsedState", "updateStepOneExpandedState", "updateStepTwoCollapsedState", "updateStepTwoExpandedState", "updateSuggestionTip", "updateTargetDisplay", "updateUserInfo", "HeightWeightAdapter", "WeightAdapter", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRunPlanActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RunPlanActivity.kt\ncom/zjwh/android_wh_physicalfitness/activity/RunPlanActivity\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1038:1\n1549#2:1039\n1620#2,3:1040\n1549#2:1043\n1620#2,3:1044\n1549#2:1047\n1620#2,3:1048\n*S KotlinDebug\n*F\n+ 1 RunPlanActivity.kt\ncom/zjwh/android_wh_physicalfitness/activity/RunPlanActivity\n*L\n435#1:1039\n435#1:1040,3\n449#1:1043\n449#1:1044,3\n651#1:1047\n651#1:1048,3\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class RunPlanActivity extends BaseActivity<ActivityRunPlanBinding> {
    private double currentBMI;
    private boolean isPlanAchievable;

    @Nullable
    private UserInfo realUserInfo;

    @Nullable
    private RunHistoryConfig runHistoryConfig;

    @Nullable
    private RunPlanGoalType selectedGoalType;

    @Nullable
    private UserInfo user;

    /* renamed from: semesterInfoModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy semesterInfoModel = LazyKt.lazy(new Function0<SemesterInfoModel>() { // from class: com.zjwh.android_wh_physicalfitness.activity.RunPlanActivity$semesterInfoModel$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @Nullable
        public final native SemesterInfoModel invoke();
    });

    /* renamed from: runModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy runModel = LazyKt.lazy(new Function0<RunModel>() { // from class: com.zjwh.android_wh_physicalfitness.activity.RunPlanActivity$runModel$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @Nullable
        public final native RunModel invoke();
    });
    private float currentHeight = 170.0f;
    private float currentWeight = 50.0f;
    private int dailyDistance = 3;

    @NotNull
    private List<Integer> weeklyFrequency = CollectionsKt.listOf((Object[]) new Integer[]{1, 3, 5});
    private int recommendedDailyDistance = 3;
    private int recommendedWeeklyFrequency = 3;
    private int currentStep = 1;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u001a\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0014¨\u0006\t"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/activity/RunPlanActivity$HeightWeightAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "(Lcom/zjwh/android_wh_physicalfitness/activity/RunPlanActivity;)V", "convert", "", "holder", "item", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class HeightWeightAdapter extends BaseQuickAdapter<String, BaseViewHolder> {
        /* JADX WARN: Multi-variable type inference failed */
        public HeightWeightAdapter() {
            super(R.layout.item_picker, null, 2, 0 == true ? 1 : 0);
        }

        @Override // com.chad.library.adapter.base.BaseQuickAdapter
        public void convert(@NotNull BaseViewHolder holder, @Nullable String item) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            holder.setText(R.id.tv_picker_name, item);
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u001a\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0014¨\u0006\t"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/activity/RunPlanActivity$WeightAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "(Lcom/zjwh/android_wh_physicalfitness/activity/RunPlanActivity;)V", "convert", "", "holder", "item", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class WeightAdapter extends BaseQuickAdapter<String, BaseViewHolder> {
        /* JADX WARN: Multi-variable type inference failed */
        public WeightAdapter() {
            super(R.layout.item_picker, null, 2, 0 == true ? 1 : 0);
        }

        @Override // com.chad.library.adapter.base.BaseQuickAdapter
        public void convert(@NotNull BaseViewHolder holder, @Nullable String item) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            holder.setText(R.id.tv_picker_name, item);
        }
    }

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[BMICalculator.BMICategory.values().length];
            try {
                iArr[BMICalculator.BMICategory.UNDERWEIGHT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[BMICalculator.BMICategory.NORMAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[BMICalculator.BMICategory.OVERWEIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[RunPlanGoalType.values().length];
            try {
                iArr2[RunPlanGoalType.WEIGHT_LOSS.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[RunPlanGoalType.IMPROVE_RUNNING.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[RunPlanGoalType.MAINTAIN_HEALTH.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[RunPlanGoalType.COMPLETE_TASK.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final native void addRunCalendar();

    private final native void calculateDefaultValues();

    /* JADX INFO: Access modifiers changed from: private */
    public final native void changeHeightAndWeight(int height, int weight);

    /* JADX INFO: Access modifiers changed from: private */
    public final native boolean checkEditMode();

    /* JADX INFO: Access modifiers changed from: private */
    public final native void checkPlanAchievability();

    private final native List<Integer> getAvailableRunWeekdays();

    private final native RunModel getRunModel();

    /* JADX INFO: Access modifiers changed from: private */
    public final native SemesterInfoModel getSemesterInfoModel();

    /* JADX INFO: Access modifiers changed from: private */
    public final native void goToStepThree();

    private final native void goToStepThreeWithEditMode();

    /* JADX INFO: Access modifiers changed from: private */
    public final native void goToStepTwo();

    private final native void initHeightWeightPicker();

    private final native void initListener();

    private final native void initStepThreeUI();

    private final native void initStepTwoUI();

    private final native void initStepUI();

    /* JADX INFO: Access modifiers changed from: private */
    public final native void jumpToDetailPage();

    private final native void loadRealData();

    private final native void loadRunHistoryConfig();

    private final native void setupEditMode();

    private final native void showEditConfirmationDialog(Function0<Unit> onConfirm);

    /* JADX INFO: Access modifiers changed from: private */
    public final native void showRunPlanTargetDialog();

    /* JADX INFO: Access modifiers changed from: private */
    public final native void toggleStepOneDown();

    /* JADX INFO: Access modifiers changed from: private */
    public final native void toggleStepTwoDown();

    private final native void updateConfigFromRealData();

    private final native void updateGenerateButtonState();

    private final native void updateGoalButtonState(View button, boolean isSelected);

    /* JADX INFO: Access modifiers changed from: private */
    public final native void updateGoalSelectionUI();

    /* JADX INFO: Access modifiers changed from: private */
    public final native void updateStepOneCollapsedState();

    /* JADX INFO: Access modifiers changed from: private */
    public final native void updateStepOneExpandedState();

    /* JADX INFO: Access modifiers changed from: private */
    public final native void updateStepTwoCollapsedState();

    /* JADX INFO: Access modifiers changed from: private */
    public final native void updateStepTwoExpandedState();

    private final native void updateSuggestionTip();

    /* JADX INFO: Access modifiers changed from: private */
    public final native void updateTargetDisplay();

    /* JADX INFO: Access modifiers changed from: private */
    public final native void updateUserInfo();

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public native void initData();

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public native void initView();
}
