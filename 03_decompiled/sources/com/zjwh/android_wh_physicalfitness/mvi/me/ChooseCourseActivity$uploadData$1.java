package com.zjwh.android_wh_physicalfitness.mvi.me;

import com.zjwh.android_wh_physicalfitness.entity.ClassResModel;
import com.zjwh.android_wh_physicalfitness.entity.TeacherResModel;
import com.zjwh.android_wh_physicalfitness.entity.eventbus.ChooseCourseEvt;
import com.zjwh.android_wh_physicalfitness.httpmanager.CommonLiveBus;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.utils.ActivityStack;
import com.zjwh.android_wh_physicalfitness.utils.ToastUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J$\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0016J\b\u0010\t\u001a\u00020\u0004H\u0016J\u0012\u0010\n\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\f"}, d2 = {"com/zjwh/android_wh_physicalfitness/mvi/me/ChooseCourseActivity$uploadData$1", "Lcom/zjwh/android_wh_physicalfitness/httpmanager/net/HttpCallback;", "", "onError", "", "code", "", "message", "data", "onFinished", "onSuccess", "result", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ChooseCourseActivity$uploadData$1 implements HttpCallback<String> {
    final /* synthetic */ ClassResModel $classResModel;
    final /* synthetic */ ChooseCourseActivity this$0;

    public ChooseCourseActivity$uploadData$1(ChooseCourseActivity chooseCourseActivity, ClassResModel classResModel) {
        this.this$0 = chooseCourseActivity;
        this.$classResModel = classResModel;
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onError(int code, @Nullable String message, @Nullable String data) {
        if (this.this$0.isFinishing()) {
            return;
        }
        ToastUtil.INSTANCE.show(message);
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onFinished() {
        this.this$0.dismissLoadingDialog();
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onSuccess(@Nullable String result) {
        TeacherResModel teacherResModel;
        TeacherResModel teacherResModel2;
        ToastUtil.INSTANCE.show("选课成功！");
        if (this.this$0.isFinishing()) {
            return;
        }
        EventBus eventBus = EventBus.getDefault();
        int cid = this.$classResModel.getCid();
        String className = this.$classResModel.getClassName();
        teacherResModel = this.this$0.teacherResModel;
        Intrinsics.checkNotNull(teacherResModel);
        int mid = teacherResModel.getMid();
        teacherResModel2 = this.this$0.teacherResModel;
        Intrinsics.checkNotNull(teacherResModel2);
        eventBus.postSticky(new ChooseCourseEvt(cid, className, mid, teacherResModel2.getTeacherName()));
        CommonLiveBus.INSTANCE.getClassChoose().postValue(Boolean.TRUE);
        ActivityStack activityStack = ActivityStack.INSTANCE;
        activityStack.remove(ChooseTeacherActivity.class);
        activityStack.remove(ChooseCourseActivity.class);
        this.this$0.finish();
    }
}
