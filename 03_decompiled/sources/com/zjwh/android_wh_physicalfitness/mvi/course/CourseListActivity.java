package com.zjwh.android_wh_physicalfitness.mvi.course;

import android.app.Activity;
import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.umeng.socialize.tracker.a;
import com.zjwh.android_wh_physicalfitness.adapter.CourseListAdapter;
import com.zjwh.android_wh_physicalfitness.adapter.CourseListTypeAdapter;
import com.zjwh.android_wh_physicalfitness.common.BaseActivity;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityCourseListBinding;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u0000 \u00102\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0010B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u000b\u001a\u00020\fH\u0002J\b\u0010\r\u001a\u00020\fH\u0002J\b\u0010\u000e\u001a\u00020\fH\u0014J\b\u0010\u000f\u001a\u00020\fH\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/course/CourseListActivity;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseActivity;", "Lcom/zjwh/android_wh_physicalfitness/databinding/ActivityCourseListBinding;", "()V", "mSportListAdapter", "Lcom/zjwh/android_wh_physicalfitness/adapter/CourseListAdapter;", "mSportTypeAdapter", "Lcom/zjwh/android_wh_physicalfitness/adapter/CourseListTypeAdapter;", "pageNumber", "", "typeId", "getSportCourseList", "", "getTypeList", a.c, "initView", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCourseListActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CourseListActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/course/CourseListActivity\n+ 2 AppExtend.kt\ncom/zjwh/android_wh_physicalfitness/utils/AppExtendKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,116:1\n325#2,4:117\n329#2,11:122\n340#2,2:134\n13309#3:121\n13310#3:133\n*S KotlinDebug\n*F\n+ 1 CourseListActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/course/CourseListActivity\n*L\n49#1:117,4\n49#1:122,11\n49#1:134,2\n49#1:121\n49#1:133\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class CourseListActivity extends BaseActivity<ActivityCourseListBinding> {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final CourseListTypeAdapter mSportTypeAdapter = new CourseListTypeAdapter();

    @NotNull
    private final CourseListAdapter mSportListAdapter = new CourseListAdapter();
    private int pageNumber = 1;
    private int typeId = -1;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/course/CourseListActivity$Companion;", "", "()V", "start", "", "activity", "Landroid/app/Activity;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final native void start(@NotNull Activity activity);

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final native void getSportCourseList();

    private final native void getTypeList();

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void initData$lambda$0(CourseListActivity courseListActivity, BaseQuickAdapter baseQuickAdapter, View view, int i);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void initData$lambda$1(CourseListActivity courseListActivity, BaseQuickAdapter baseQuickAdapter, View view, int i);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void initData$lambda$2(CourseListActivity courseListActivity, RefreshLayout refreshLayout);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void initData$lambda$3(CourseListActivity courseListActivity, RefreshLayout refreshLayout);

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public native void initData();

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public native void initView();
}
