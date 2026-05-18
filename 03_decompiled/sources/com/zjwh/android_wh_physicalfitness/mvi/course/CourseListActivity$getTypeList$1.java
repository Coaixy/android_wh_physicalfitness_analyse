package com.zjwh.android_wh_physicalfitness.mvi.course;

import com.zjwh.android_wh_physicalfitness.adapter.CourseListTypeAdapter;
import com.zjwh.android_wh_physicalfitness.entity.course.SportCourseTypeClientModel;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020\u0001J$\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016J\u0018\u0010\u000b\u001a\u00020\u00052\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0016¨\u0006\r"}, d2 = {"com/zjwh/android_wh_physicalfitness/mvi/course/CourseListActivity$getTypeList$1", "Lcom/zjwh/android_wh_physicalfitness/httpmanager/net/HttpCallback;", "", "Lcom/zjwh/android_wh_physicalfitness/entity/course/SportCourseTypeClientModel;", "onError", "", "code", "", "message", "", "data", "onSuccess", "result", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class CourseListActivity$getTypeList$1 implements HttpCallback<List<? extends SportCourseTypeClientModel>> {
    final /* synthetic */ CourseListActivity this$0;

    public CourseListActivity$getTypeList$1(CourseListActivity courseListActivity) {
        this.this$0 = courseListActivity;
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onError(int code, @Nullable String message, @Nullable String data) {
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onFinished() {
        HttpCallback.DefaultImpls.onFinished(this);
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public /* bridge */ /* synthetic */ void onSuccess(List<? extends SportCourseTypeClientModel> list) {
        onSuccess2((List<SportCourseTypeClientModel>) list);
    }

    /* renamed from: onSuccess, reason: avoid collision after fix types in other method */
    public void onSuccess2(@Nullable List<SportCourseTypeClientModel> result) {
        CourseListTypeAdapter courseListTypeAdapter;
        courseListTypeAdapter = this.this$0.mSportTypeAdapter;
        courseListTypeAdapter.setList(result);
        if (result != null) {
            CourseListActivity courseListActivity = this.this$0;
            Integer id = result.get(0).getId();
            courseListActivity.typeId = id != null ? id.intValue() : -1;
            courseListActivity.getSportCourseList();
        }
    }
}
