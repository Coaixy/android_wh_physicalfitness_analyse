package com.zjwh.android_wh_physicalfitness.mvi.home;

import android.annotation.SuppressLint;
import android.app.Activity;
import com.hjq.bar.TitleBar;
import com.umeng.socialize.tracker.a;
import com.zjwh.android_wh_physicalfitness.common.BaseActivity;
import com.zjwh.android_wh_physicalfitness.databinding.ActivitySportInfoBinding;
import com.zjwh.android_wh_physicalfitness.entity.HomePageInfo;
import com.zjwh.android_wh_physicalfitness.entity.homepage.RunModel;
import com.zjwh.android_wh_physicalfitness.entity.homepage.SemesterInfoModel;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u0000 '2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001'B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u000f\u001a\u00020\u0010H\u0014J\b\u0010\u0011\u001a\u00020\u0010H\u0014J\u0010\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J\u0010\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J\u0012\u0010\u0016\u001a\u00020\u00102\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016J\u0006\u0010\u0019\u001a\u00020\u001aJ\n\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0002J \u0010\u001d\u001a\u00020\u001e2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H\u0003J \u0010#\u001a\u00020\u001e2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H\u0003J\u0018\u0010$\u001a\u00020\u00142\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020\"H\u0007J\u0006\u0010&\u001a\u00020\u0010R\u001d\u0010\u0004\u001a\u0004\u0018\u00010\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001d\u0010\n\u001a\u0004\u0018\u00010\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\f\u0010\r¨\u0006("}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/home/SportProgressActivity;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseActivity;", "Lcom/zjwh/android_wh_physicalfitness/databinding/ActivitySportInfoBinding;", "()V", "homePageInfo", "Lcom/zjwh/android_wh_physicalfitness/entity/HomePageInfo;", "getHomePageInfo", "()Lcom/zjwh/android_wh_physicalfitness/entity/HomePageInfo;", "homePageInfo$delegate", "Lkotlin/Lazy;", "semesterInfoModel", "Lcom/zjwh/android_wh_physicalfitness/entity/homepage/SemesterInfoModel;", "getSemesterInfoModel", "()Lcom/zjwh/android_wh_physicalfitness/entity/homepage/SemesterInfoModel;", "semesterInfoModel$delegate", a.c, "", "initView", "isOpenMorningRunListener", "isOpen", "", "isOpenRunListener", "onRightClick", "titleBar", "Lcom/hjq/bar/TitleBar;", "refreshData", "Lkotlinx/coroutines/Job;", "runModel", "Lcom/zjwh/android_wh_physicalfitness/entity/homepage/RunModel;", "showData", "", "validTotalDis", "", "validTotalCount", "", "showDataMorning", "showDataSpecial", "reachStandardDays", "showExtraError", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class SportProgressActivity extends BaseActivity<ActivitySportInfoBinding> {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: homePageInfo$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy homePageInfo = LazyKt.lazy(new Function0<HomePageInfo>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.SportProgressActivity$homePageInfo$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @Nullable
        public final native HomePageInfo invoke();
    });

    /* renamed from: semesterInfoModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy semesterInfoModel = LazyKt.lazy(new Function0<SemesterInfoModel>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.SportProgressActivity$semesterInfoModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        /* JADX WARN: Code restructure failed: missing block: B:3:0x0009, code lost:
        
            r0 = r2.this$0.getHomePageInfo();
         */
        @Override // kotlin.jvm.functions.Function0
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final com.zjwh.android_wh_physicalfitness.entity.homepage.SemesterInfoModel invoke() {
            /*
                r2 = this;
                com.zjwh.android_wh_physicalfitness.mvi.home.SportProgressActivity r0 = com.zjwh.android_wh_physicalfitness.mvi.home.SportProgressActivity.this
                com.zjwh.android_wh_physicalfitness.entity.HomePageInfo r0 = com.zjwh.android_wh_physicalfitness.mvi.home.SportProgressActivity.access$getHomePageInfo(r0)
                r1 = 0
                if (r0 == 0) goto L15
                com.zjwh.android_wh_physicalfitness.mvi.home.SportProgressActivity r0 = com.zjwh.android_wh_physicalfitness.mvi.home.SportProgressActivity.this
                com.zjwh.android_wh_physicalfitness.entity.HomePageInfo r0 = com.zjwh.android_wh_physicalfitness.mvi.home.SportProgressActivity.access$getHomePageInfo(r0)
                if (r0 == 0) goto L15
                com.zjwh.android_wh_physicalfitness.entity.homepage.SemesterInfoModel r1 = r0.getSemesterInfoModel()
            L15:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.mvi.home.SportProgressActivity$semesterInfoModel$2.invoke():com.zjwh.android_wh_physicalfitness.entity.homepage.SemesterInfoModel");
        }
    });

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/home/SportProgressActivity$Companion;", "", "()V", "start", "", "activity", "Landroid/app/Activity;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final native void start(@NotNull Activity activity);

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final native HomePageInfo getHomePageInfo();

    /* JADX INFO: Access modifiers changed from: private */
    public final native SemesterInfoModel getSemesterInfoModel();

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void initData$lambda$0(SportProgressActivity sportProgressActivity);

    /* JADX INFO: Access modifiers changed from: private */
    public final native void isOpenMorningRunListener(boolean isOpen);

    /* JADX INFO: Access modifiers changed from: private */
    public final native void isOpenRunListener(boolean isOpen);

    /* JADX INFO: Access modifiers changed from: private */
    public final native RunModel runModel();

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"SetTextI18n"})
    public final native Object showData(SemesterInfoModel semesterInfoModel, double validTotalDis, int validTotalCount);

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"SetTextI18n"})
    public final native Object showDataMorning(SemesterInfoModel semesterInfoModel, double validTotalDis, int validTotalCount);

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public native void initData();

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public native void initView();

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity, com.zjwh.android_wh_physicalfitness.common.action.TitleBarAction, com.hjq.bar.OnTitleBarListener
    public native void onRightClick(@Nullable TitleBar titleBar);

    @NotNull
    public final native Job refreshData();

    @SuppressLint({"SetTextI18n"})
    public final native boolean showDataSpecial(@NotNull SemesterInfoModel semesterInfoModel, int reachStandardDays);

    public final native void showExtraError();
}
