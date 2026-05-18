package com.zjwh.android_wh_physicalfitness.mvi.course;

import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.zjwh.android_wh_physicalfitness.adapter.CourseListAdapter;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityCourseListBinding;
import com.zjwh.android_wh_physicalfitness.entity.course.ResModel;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J$\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J\b\u0010\n\u001a\u00020\u0004H\u0016J\u0012\u0010\u000b\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\r"}, d2 = {"com/zjwh/android_wh_physicalfitness/mvi/course/CourseListActivity$getSportCourseList$1", "Lcom/zjwh/android_wh_physicalfitness/httpmanager/net/HttpCallback;", "Lcom/zjwh/android_wh_physicalfitness/entity/course/ResModel;", "onError", "", "code", "", "message", "", "data", "onFinished", "onSuccess", "result", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class CourseListActivity$getSportCourseList$1 implements HttpCallback<ResModel> {
    final /* synthetic */ CourseListActivity this$0;

    public CourseListActivity$getSportCourseList$1(CourseListActivity courseListActivity) {
        this.this$0 = courseListActivity;
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onError(int code, @Nullable String message, @Nullable String data) {
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onFinished() {
        int i;
        ActivityCourseListBinding binding;
        ActivityCourseListBinding binding2;
        i = this.this$0.pageNumber;
        if (i > 1) {
            binding2 = this.this$0.getBinding();
            binding2.contentSmartRefresh.finishLoadMore();
        } else {
            binding = this.this$0.getBinding();
            binding.contentSmartRefresh.finishRefresh();
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onSuccess(@Nullable ResModel result) {
        int i;
        CourseListAdapter courseListAdapter;
        ActivityCourseListBinding binding;
        ActivityCourseListBinding binding2;
        CourseListAdapter courseListAdapter2;
        CourseListAdapter courseListAdapter3;
        ActivityCourseListBinding binding3;
        List resModels;
        i = this.this$0.pageNumber;
        if (i > 1) {
            courseListAdapter3 = this.this$0.mSportListAdapter;
            courseListAdapter3.addData((Collection) ((result == null || (resModels = result.getResModels()) == null) ? new ArrayList() : resModels));
            binding3 = this.this$0.getBinding();
            binding3.contentSmartRefresh.finishLoadMore();
        } else {
            courseListAdapter = this.this$0.mSportListAdapter;
            courseListAdapter.setList(result != null ? result.getResModels() : null);
            binding = this.this$0.getBinding();
            binding.contentSmartRefresh.finishRefresh();
        }
        binding2 = this.this$0.getBinding();
        SmartRefreshLayout smartRefreshLayout = binding2.contentSmartRefresh;
        courseListAdapter2 = this.this$0.mSportListAdapter;
        smartRefreshLayout.setNoMoreData(courseListAdapter2.getData().size() >= (result != null ? result.getCount() : 0));
    }
}
