package com.zjwh.android_wh_physicalfitness.mvi.me.student;

import androidx.core.content.ContextCompat;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.entity.mine.StudentBean;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.utils.ToastUtil;
import com.zjwh.android_wh_physicalfitness.view.StatusLayout;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J$\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J\b\u0010\n\u001a\u00020\u0004H\u0016J\u0012\u0010\u000b\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\r"}, d2 = {"com/zjwh/android_wh_physicalfitness/mvi/me/student/StudentListActivity$getStudentList$1", "Lcom/zjwh/android_wh_physicalfitness/httpmanager/net/HttpCallback;", "Lcom/zjwh/android_wh_physicalfitness/entity/mine/StudentBean;", "onError", "", "code", "", "message", "", "data", "onFinished", "onSuccess", "result", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class StudentListActivity$getStudentList$1 implements HttpCallback<StudentBean> {
    final /* synthetic */ StudentListActivity this$0;

    public StudentListActivity$getStudentList$1(StudentListActivity studentListActivity) {
        this.this$0 = studentListActivity;
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onError(int code, @Nullable String message, @Nullable String data) {
        if (this.this$0.isFinishing()) {
            return;
        }
        final StudentListActivity studentListActivity = this.this$0;
        studentListActivity.showError(null, message == null ? "请检测您的网络设置" : message, new StatusLayout.OnRetryListener() { // from class: com.zjwh.android_wh_physicalfitness.mvi.me.student.StudentListActivity$getStudentList$1$onError$1
            @Override // com.zjwh.android_wh_physicalfitness.view.StatusLayout.OnRetryListener
            public void onRetry(@NotNull StatusLayout layout) {
                Intrinsics.checkNotNullParameter(layout, "layout");
                StudentListActivity.this.initData();
            }
        });
        ToastUtil.INSTANCE.show(message);
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onFinished() {
        this.this$0.initRecyclerView();
        this.this$0.dismissLoadingDialog();
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onSuccess(@Nullable StudentBean result) {
        List list;
        List list2;
        if (result == null || !(!result.getStudentInfo().isEmpty())) {
            StudentListActivity studentListActivity = this.this$0;
            studentListActivity.showEmptyLayout(ContextCompat.getDrawable(studentListActivity, R.drawable.empty_student_icon), this.this$0.getString(R.string.nosudent));
            return;
        }
        this.this$0.goalMethod = result.getGoalMethod();
        list = this.this$0.studentResModels;
        if (list != null) {
            list.clear();
        }
        list2 = this.this$0.studentResModels;
        if (list2 != null) {
            list2.addAll(result.getStudentInfo());
        }
        this.this$0.showComplete();
    }
}
