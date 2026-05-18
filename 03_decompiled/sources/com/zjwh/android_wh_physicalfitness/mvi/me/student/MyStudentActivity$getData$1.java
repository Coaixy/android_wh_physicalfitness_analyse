package com.zjwh.android_wh_physicalfitness.mvi.me.student;

import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.adapter.MyStudentAdapter;
import com.zjwh.android_wh_physicalfitness.entity.ClassInfoBean;
import com.zjwh.android_wh_physicalfitness.entity.StuClassResModel;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.view.StatusLayout;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J$\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J\b\u0010\n\u001a\u00020\u0004H\u0016J\u0012\u0010\u000b\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\r"}, d2 = {"com/zjwh/android_wh_physicalfitness/mvi/me/student/MyStudentActivity$getData$1", "Lcom/zjwh/android_wh_physicalfitness/httpmanager/net/HttpCallback;", "Lcom/zjwh/android_wh_physicalfitness/entity/ClassInfoBean;", "onError", "", "code", "", "message", "", "data", "onFinished", "onSuccess", "result", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class MyStudentActivity$getData$1 implements HttpCallback<ClassInfoBean> {
    final /* synthetic */ MyStudentActivity this$0;

    public MyStudentActivity$getData$1(MyStudentActivity myStudentActivity) {
        this.this$0 = myStudentActivity;
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onError(int code, @Nullable String message, @Nullable String data) {
        if (this.this$0.isFinishing()) {
            return;
        }
        final MyStudentActivity myStudentActivity = this.this$0;
        if (message == null) {
            message = "请检测您的网络设置";
        }
        myStudentActivity.showError(null, message, new StatusLayout.OnRetryListener() { // from class: com.zjwh.android_wh_physicalfitness.mvi.me.student.MyStudentActivity$getData$1$onError$1
            @Override // com.zjwh.android_wh_physicalfitness.view.StatusLayout.OnRetryListener
            public void onRetry(@NotNull StatusLayout layout) {
                List list;
                List list2;
                Intrinsics.checkNotNullParameter(layout, "layout");
                MyStudentActivity.this.getData();
                list = MyStudentActivity.this.mSchoolsAndSemeList;
                if (list != null) {
                    list2 = MyStudentActivity.this.mSchoolsAndSemeList;
                    Intrinsics.checkNotNull(list2);
                    if (!list2.isEmpty()) {
                        return;
                    }
                }
                MyStudentActivity.this.getSchoolsAndSemeData();
            }
        });
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onFinished() {
        HttpCallback.DefaultImpls.onFinished(this);
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onSuccess(@Nullable ClassInfoBean result) {
        ClassInfoBean classInfoBean;
        ClassInfoBean classInfoBean2;
        TextView textView;
        TextView textView2;
        ClassInfoBean classInfoBean3;
        ClassInfoBean classInfoBean4;
        MyStudentAdapter myStudentAdapter;
        if (this.this$0.isFinishing()) {
            return;
        }
        this.this$0.mClassInfoBean = result;
        classInfoBean = this.this$0.mClassInfoBean;
        if (classInfoBean == null) {
            MyStudentActivity myStudentActivity = this.this$0;
            myStudentActivity.showEmptyLayout(ContextCompat.getDrawable(myStudentActivity, R.drawable.empty_student_icon), "暂无任何学生");
            return;
        }
        classInfoBean2 = this.this$0.mClassInfoBean;
        Intrinsics.checkNotNull(classInfoBean2);
        List<StuClassResModel> studentAndClass = classInfoBean2.getStudentAndClass();
        if (studentAndClass == null || studentAndClass.size() <= 0) {
            MyStudentActivity myStudentActivity2 = this.this$0;
            myStudentActivity2.showEmptyLayout(ContextCompat.getDrawable(myStudentActivity2, R.drawable.empty_student_icon), "暂无任何学生");
            return;
        }
        this.this$0.showComplete();
        textView = this.this$0.mTvHead;
        Intrinsics.checkNotNull(textView);
        int i = 0;
        textView.setVisibility(0);
        Iterator<StuClassResModel> it = studentAndClass.iterator();
        while (it.hasNext()) {
            i += it.next().getStudentNum();
        }
        textView2 = this.this$0.mTvHead;
        Intrinsics.checkNotNull(textView2);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        Locale locale = Locale.CHINESE;
        classInfoBean3 = this.this$0.mClassInfoBean;
        Intrinsics.checkNotNull(classInfoBean3);
        String schoolName = classInfoBean3.getSchoolName();
        classInfoBean4 = this.this$0.mClassInfoBean;
        Intrinsics.checkNotNull(classInfoBean4);
        String format = String.format(locale, "%s %s 共有%d名学生", Arrays.copyOf(new Object[]{schoolName, classInfoBean4.getSemesterName(), Integer.valueOf(i)}, 3));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        textView2.setText(format);
        myStudentAdapter = this.this$0.mAdapter;
        Intrinsics.checkNotNull(myStudentAdapter);
        myStudentAdapter.setData(studentAndClass);
    }
}
