package com.zjwh.android_wh_physicalfitness.mvi.me;

import androidx.core.content.ContextCompat;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityCourseBinding;
import com.zjwh.android_wh_physicalfitness.entity.TeaClassResModel;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.view.StatusLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J$\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J\u0012\u0010\n\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\f"}, d2 = {"com/zjwh/android_wh_physicalfitness/mvi/me/MyCourseActivity$getCourseList$1", "Lcom/zjwh/android_wh_physicalfitness/httpmanager/net/HttpCallback;", "Lcom/zjwh/android_wh_physicalfitness/entity/TeaClassResModel;", "onError", "", "code", "", "message", "", "data", "onSuccess", "result", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class MyCourseActivity$getCourseList$1 implements HttpCallback<TeaClassResModel> {
    final /* synthetic */ MyCourseActivity this$0;

    public MyCourseActivity$getCourseList$1(MyCourseActivity myCourseActivity) {
        this.this$0 = myCourseActivity;
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onError(int code, @Nullable String message, @Nullable String data) {
        if (this.this$0.isFinishing()) {
            return;
        }
        if (code == 11101) {
            MyCourseActivity myCourseActivity = this.this$0;
            myCourseActivity.showEmptyLayout(ContextCompat.getDrawable(myCourseActivity, R.drawable.empty_class_icon), this.this$0.getString(R.string.nocourse));
        } else {
            final MyCourseActivity myCourseActivity2 = this.this$0;
            if (message == null) {
                message = "";
            }
            myCourseActivity2.showError(null, message, new StatusLayout.OnRetryListener() { // from class: com.zjwh.android_wh_physicalfitness.mvi.me.MyCourseActivity$getCourseList$1$onError$1
                @Override // com.zjwh.android_wh_physicalfitness.view.StatusLayout.OnRetryListener
                public void onRetry(@NotNull StatusLayout layout) {
                    Intrinsics.checkNotNullParameter(layout, "layout");
                    MyCourseActivity.this.getCourseList();
                }
            });
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onFinished() {
        HttpCallback.DefaultImpls.onFinished(this);
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onSuccess(@Nullable TeaClassResModel result) {
        ActivityCourseBinding binding;
        TeaClassResModel teaClassResModel;
        TeaClassResModel teaClassResModel2;
        if (this.this$0.isFinishing()) {
            return;
        }
        binding = this.this$0.getBinding();
        binding.clTeacherCourse.setVisibility(0);
        this.this$0.teaClassResModel = result;
        teaClassResModel = this.this$0.teaClassResModel;
        if (teaClassResModel != null) {
            MyCourseActivity myCourseActivity = this.this$0;
            teaClassResModel2 = myCourseActivity.teaClassResModel;
            Intrinsics.checkNotNull(teaClassResModel2);
            myCourseActivity.initView(teaClassResModel2);
        }
        this.this$0.showComplete();
    }
}
