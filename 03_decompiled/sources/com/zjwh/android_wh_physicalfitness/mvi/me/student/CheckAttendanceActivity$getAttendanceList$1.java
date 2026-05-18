package com.zjwh.android_wh_physicalfitness.mvi.me.student;

import androidx.core.content.ContextCompat;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.entity.SignResModel;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.utils.ToastUtil;
import com.zjwh.android_wh_physicalfitness.view.StatusLayout;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020\u0001J$\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016J\b\u0010\u000b\u001a\u00020\u0005H\u0016J\u0018\u0010\f\u001a\u00020\u00052\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0016¨\u0006\u000e"}, d2 = {"com/zjwh/android_wh_physicalfitness/mvi/me/student/CheckAttendanceActivity$getAttendanceList$1", "Lcom/zjwh/android_wh_physicalfitness/httpmanager/net/HttpCallback;", "", "Lcom/zjwh/android_wh_physicalfitness/entity/SignResModel;", "onError", "", "code", "", "message", "", "data", "onFinished", "onSuccess", "result", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class CheckAttendanceActivity$getAttendanceList$1 implements HttpCallback<List<? extends SignResModel>> {
    final /* synthetic */ CheckAttendanceActivity this$0;

    public CheckAttendanceActivity$getAttendanceList$1(CheckAttendanceActivity checkAttendanceActivity) {
        this.this$0 = checkAttendanceActivity;
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onError(int code, @Nullable String message, @Nullable String data) {
        this.this$0.dismissLoadingDialog();
        if (this.this$0.isFinishing()) {
            return;
        }
        final CheckAttendanceActivity checkAttendanceActivity = this.this$0;
        checkAttendanceActivity.showError(null, message == null ? "请求失败" : message, new StatusLayout.OnRetryListener() { // from class: com.zjwh.android_wh_physicalfitness.mvi.me.student.CheckAttendanceActivity$getAttendanceList$1$onError$1
            @Override // com.zjwh.android_wh_physicalfitness.view.StatusLayout.OnRetryListener
            public void onRetry(@NotNull StatusLayout layout) {
                Intrinsics.checkNotNullParameter(layout, "layout");
                CheckAttendanceActivity.this.initData();
            }
        });
        ToastUtil toastUtil = ToastUtil.INSTANCE;
        if (message == null) {
            message = "请求失败";
        }
        toastUtil.showToast(message);
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onFinished() {
        this.this$0.dismissLoadingDialog();
        List<SignResModel> list = this.this$0.all;
        if (list != null) {
            CollectionsKt.sort(list);
        }
        CheckAttendanceActivity checkAttendanceActivity = this.this$0;
        checkAttendanceActivity.sort(checkAttendanceActivity.all);
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onSuccess(@Nullable List<? extends SignResModel> result) {
        if (this.this$0.isFinishing()) {
            return;
        }
        List<? extends SignResModel> list = result;
        if (list == null || list.isEmpty()) {
            CheckAttendanceActivity checkAttendanceActivity = this.this$0;
            checkAttendanceActivity.showEmptyLayout(ContextCompat.getDrawable(checkAttendanceActivity, R.drawable.empty_student_icon), this.this$0.getString(R.string.nosudent));
            return;
        }
        List<SignResModel> list2 = this.this$0.all;
        Intrinsics.checkNotNull(list2);
        list2.clear();
        List<SignResModel> list3 = this.this$0.all;
        Intrinsics.checkNotNull(list3);
        list3.addAll(list);
        this.this$0.showComplete();
    }
}
