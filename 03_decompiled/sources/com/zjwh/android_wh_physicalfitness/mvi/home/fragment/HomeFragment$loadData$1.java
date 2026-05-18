package com.zjwh.android_wh_physicalfitness.mvi.home.fragment;

import android.content.Context;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.databinding.FragmentHomeBinding;
import com.zjwh.android_wh_physicalfitness.entity.HomePageInfo;
import com.zjwh.android_wh_physicalfitness.entity.homepage.RunModel;
import com.zjwh.android_wh_physicalfitness.entity.homepage.SemesterInfoModel;
import com.zjwh.android_wh_physicalfitness.utils.Utils;
import com.zjwh.android_wh_physicalfitness.view.dialog.SemesterTargetDialog;
import com.zjwh.android_wh_physicalfitness.view.dialog.SportRingDialog;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u008a@"}, d2 = {"<anonymous>", "", "homePageInfo", "Lcom/zjwh/android_wh_physicalfitness/entity/HomePageInfo;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.mvi.home.fragment.HomeFragment$loadData$1", f = "HomeFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nHomeFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HomeFragment.kt\ncom/zjwh/android_wh_physicalfitness/mvi/home/fragment/HomeFragment$loadData$1\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,1042:1\n256#2,2:1043\n256#2,2:1045\n256#2,2:1047\n256#2,2:1049\n256#2,2:1051\n256#2,2:1053\n*S KotlinDebug\n*F\n+ 1 HomeFragment.kt\ncom/zjwh/android_wh_physicalfitness/mvi/home/fragment/HomeFragment$loadData$1\n*L\n224#1:1043,2\n225#1:1045,2\n226#1:1047,2\n278#1:1049,2\n279#1:1051,2\n280#1:1053,2\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class HomeFragment$loadData$1 extends SuspendLambda implements Function2<HomePageInfo, Continuation<? super Unit>, Object> {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ HomeFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeFragment$loadData$1(HomeFragment homeFragment, Continuation<? super HomeFragment$loadData$1> continuation) {
        super(2, continuation);
        this.this$0 = homeFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        HomeFragment$loadData$1 homeFragment$loadData$1 = new HomeFragment$loadData$1(this.this$0, continuation);
        homeFragment$loadData$1.L$0 = obj;
        return homeFragment$loadData$1;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@Nullable HomePageInfo homePageInfo, @Nullable Continuation<? super Unit> continuation) {
        return ((HomeFragment$loadData$1) create(homePageInfo, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Unit unit;
        FragmentHomeBinding binding;
        FragmentHomeBinding binding2;
        FragmentHomeBinding binding3;
        FragmentHomeBinding binding4;
        FragmentHomeBinding binding5;
        String str;
        String str2;
        FragmentHomeBinding binding6;
        FragmentHomeBinding binding7;
        FragmentHomeBinding binding8;
        FragmentHomeBinding binding9;
        SemesterTargetDialog.Builder builder;
        FragmentHomeBinding binding10;
        FragmentHomeBinding binding11;
        FragmentHomeBinding binding12;
        float max;
        SemesterTargetDialog.Builder builder2;
        SportRingDialog.Builder builder3;
        FragmentHomeBinding binding13;
        FragmentHomeBinding binding14;
        FragmentHomeBinding binding15;
        SemesterTargetDialog.Builder builder4;
        FragmentHomeBinding binding16;
        FragmentHomeBinding binding17;
        SemesterTargetDialog.Builder builder5;
        FragmentHomeBinding binding18;
        SemesterTargetDialog.Builder builder6;
        float f;
        SportRingDialog.Builder builder7;
        FragmentHomeBinding binding19;
        SemesterTargetDialog.Builder builder8;
        FragmentHomeBinding binding20;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        HomePageInfo homePageInfo = (HomePageInfo) this.L$0;
        SemesterInfoModel semesterInfoModel = homePageInfo != null ? homePageInfo.getSemesterInfoModel() : null;
        RunModel runModel = homePageInfo != null ? homePageInfo.getRunModel() : null;
        if (semesterInfoModel != null) {
            HomeFragment homeFragment = this.this$0;
            binding5 = homeFragment.getBinding();
            binding5.homeSportRing.clearAllSegments();
            if (semesterInfoModel.isOpenMorningRun()) {
                binding17 = homeFragment.getBinding();
                binding17.homeSportRing.setBackgroundStyle(ContextCompat.getColor(homeFragment.requireContext(), R.color.color_module_1_alpha));
                builder5 = homeFragment.semesterTargetDialog;
                if (builder5 == null) {
                    Context requireContext = homeFragment.requireContext();
                    Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                    homeFragment.semesterTargetDialog = new SemesterTargetDialog.Builder(requireContext);
                    binding20 = homeFragment.getBinding();
                    binding20.homeSportTitle.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.ic_right_arrow, 0);
                }
                if (semesterInfoModel.getMorningGoalMethod() == 0) {
                    float morningSemesterGoal = semesterInfoModel.getMorningSemesterGoal() / 1000.0f;
                    String convertDouble3 = Utils.convertDouble3(runModel != null ? runModel.getMorningValidTotalDis() : 0.0d);
                    Intrinsics.checkNotNullExpressionValue(convertDouble3, "convertDouble3(...)");
                    float parseFloat = Float.parseFloat(convertDouble3);
                    binding19 = homeFragment.getBinding();
                    binding19.homeSportRing.addSegmentProgressData(parseFloat, morningSemesterGoal, ContextCompat.getColor(homeFragment.requireContext(), R.color.color_module_1), "morningGoalMethod");
                    f = parseFloat / Math.max(1.0f, morningSemesterGoal);
                    builder8 = homeFragment.semesterTargetDialog;
                    if (builder8 != null) {
                        builder8.setMorningRunProgress(Boxing.boxFloat(parseFloat), Boxing.boxFloat(morningSemesterGoal), "km");
                    }
                    str = "convertDouble3(...)";
                    str2 = "km";
                } else {
                    int morningValidTotalCount = runModel != null ? runModel.getMorningValidTotalCount() : 0;
                    int morningSemesterGoalCount = semesterInfoModel.getMorningSemesterGoalCount();
                    binding18 = homeFragment.getBinding();
                    float f2 = morningValidTotalCount;
                    float f3 = morningSemesterGoalCount;
                    str2 = "km";
                    str = "convertDouble3(...)";
                    binding18.homeSportRing.addSegmentProgressData(f2, f3, ContextCompat.getColor(homeFragment.requireContext(), R.color.color_module_1), "morningGoalMethod");
                    float max2 = f2 / Math.max(1.0f, f3);
                    builder6 = homeFragment.semesterTargetDialog;
                    if (builder6 != null) {
                        builder6.setMorningRunProgress(Boxing.boxInt(morningValidTotalCount), Boxing.boxInt(morningSemesterGoalCount), "次");
                    }
                    f = max2;
                }
                builder7 = homeFragment.sportProgressDialog;
                if (builder7 != null) {
                    builder7.setMorningRunProgress(f);
                }
            } else {
                str = "convertDouble3(...)";
                str2 = "km";
            }
            if (semesterInfoModel.isOpenRun()) {
                binding6 = homeFragment.getBinding();
                binding6.homeSportRing.setBackgroundStyle(ContextCompat.getColor(homeFragment.requireContext(), R.color.color_primary_weak));
                binding7 = homeFragment.getBinding();
                TextView homeSportTargetProgress = binding7.homeSportTargetProgress;
                Intrinsics.checkNotNullExpressionValue(homeSportTargetProgress, "homeSportTargetProgress");
                homeSportTargetProgress.setVisibility(0);
                binding8 = homeFragment.getBinding();
                TextView homeSportTarget = binding8.homeSportTarget;
                Intrinsics.checkNotNullExpressionValue(homeSportTarget, "homeSportTarget");
                homeSportTarget.setVisibility(0);
                binding9 = homeFragment.getBinding();
                TextView homeSportDataNo = binding9.homeSportDataNo;
                Intrinsics.checkNotNullExpressionValue(homeSportDataNo, "homeSportDataNo");
                homeSportDataNo.setVisibility(8);
                builder = homeFragment.semesterTargetDialog;
                if (builder == null) {
                    Context requireContext2 = homeFragment.requireContext();
                    Intrinsics.checkNotNullExpressionValue(requireContext2, "requireContext(...)");
                    homeFragment.semesterTargetDialog = new SemesterTargetDialog.Builder(requireContext2);
                    binding16 = homeFragment.getBinding();
                    binding16.homeSportTitle.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.ic_right_arrow, 0);
                }
                if (semesterInfoModel.getGoalMethod() == 0) {
                    double semesterGoal = semesterInfoModel.getSemesterGoal() / 1000.0f;
                    String convertDouble32 = Utils.convertDouble3(runModel != null ? runModel.getValidTotalDis() : 0.0d);
                    Intrinsics.checkNotNullExpressionValue(convertDouble32, str);
                    float parseFloat2 = Float.parseFloat(convertDouble32);
                    binding13 = homeFragment.getBinding();
                    binding13.homeSportTargetProgress.setText(Utils.convertDouble3(runModel != null ? runModel.getValidTotalDis() : 0.0d));
                    binding14 = homeFragment.getBinding();
                    TextView textView = binding14.homeSportTarget;
                    String convertDouble2 = Utils.convertDouble2(semesterGoal);
                    StringBuilder sb = new StringBuilder();
                    sb.append("/");
                    sb.append(convertDouble2);
                    String str3 = str2;
                    sb.append(str3);
                    textView.setText(sb.toString());
                    binding15 = homeFragment.getBinding();
                    float f4 = (float) semesterGoal;
                    binding15.homeSportRing.addSegmentProgressData(parseFloat2, f4, ContextCompat.getColor(homeFragment.requireContext(), R.color.color_primary), "goalMethod");
                    max = parseFloat2 / Math.max(1.0f, f4);
                    builder4 = homeFragment.semesterTargetDialog;
                    if (builder4 != null) {
                        builder4.setOutdoorRunProgress(Boxing.boxFloat(parseFloat2), Boxing.boxFloat(f4), str3);
                    }
                } else {
                    int semesterGoalCount = semesterInfoModel.getSemesterGoalCount();
                    int validTotalCount = runModel != null ? runModel.getValidTotalCount() : 0;
                    binding10 = homeFragment.getBinding();
                    binding10.homeSportTargetProgress.setText(String.valueOf(runModel != null ? runModel.getValidTotalCount() : 0));
                    binding11 = homeFragment.getBinding();
                    binding11.homeSportTarget.setText("/" + semesterGoalCount + "次");
                    binding12 = homeFragment.getBinding();
                    float f5 = (float) validTotalCount;
                    binding12.homeSportRing.addSegmentProgressData(f5, (float) semesterGoalCount, ContextCompat.getColor(homeFragment.requireContext(), R.color.color_primary), "goalMethod");
                    max = f5 / ((float) Math.max(1, semesterGoalCount));
                    builder2 = homeFragment.semesterTargetDialog;
                    if (builder2 != null) {
                        builder2.setOutdoorRunProgress(Boxing.boxInt(validTotalCount), Boxing.boxInt(semesterGoalCount), "次");
                    }
                }
                builder3 = homeFragment.sportProgressDialog;
                if (builder3 != null) {
                    builder3.setOutdoorRunProgress(max);
                }
            }
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            HomeFragment homeFragment2 = this.this$0;
            homeFragment2.semesterTargetDialog = null;
            binding = homeFragment2.getBinding();
            binding.homeSportTitle.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
            binding2 = homeFragment2.getBinding();
            TextView homeSportTargetProgress2 = binding2.homeSportTargetProgress;
            Intrinsics.checkNotNullExpressionValue(homeSportTargetProgress2, "homeSportTargetProgress");
            homeSportTargetProgress2.setVisibility(8);
            binding3 = homeFragment2.getBinding();
            TextView homeSportTarget2 = binding3.homeSportTarget;
            Intrinsics.checkNotNullExpressionValue(homeSportTarget2, "homeSportTarget");
            homeSportTarget2.setVisibility(8);
            binding4 = homeFragment2.getBinding();
            TextView homeSportDataNo2 = binding4.homeSportDataNo;
            Intrinsics.checkNotNullExpressionValue(homeSportDataNo2, "homeSportDataNo");
            homeSportDataNo2.setVisibility(0);
        }
        return Unit.INSTANCE;
    }
}
