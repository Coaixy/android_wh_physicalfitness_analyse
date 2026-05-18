package com.zjwh.android_wh_physicalfitness.mvi.appeal;

import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.entity.AppealInfoBean;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.utils.DateUtil;
import com.zjwh.android_wh_physicalfitness.view.StatusLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J$\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J\b\u0010\n\u001a\u00020\u0004H\u0016J\u0012\u0010\u000b\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\r"}, d2 = {"com/zjwh/android_wh_physicalfitness/mvi/appeal/MyAppealInfoActivity$getData$1", "Lcom/zjwh/android_wh_physicalfitness/httpmanager/net/HttpCallback;", "Lcom/zjwh/android_wh_physicalfitness/entity/AppealInfoBean;", "onError", "", "code", "", "message", "", "data", "onFinished", "onSuccess", "result", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class MyAppealInfoActivity$getData$1 implements HttpCallback<AppealInfoBean> {
    final /* synthetic */ MyAppealInfoActivity this$0;

    public MyAppealInfoActivity$getData$1(MyAppealInfoActivity myAppealInfoActivity) {
        this.this$0 = myAppealInfoActivity;
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onError(int code, @Nullable String message, @Nullable String data) {
        this.this$0.dismissLoadingDialog();
        if (this.this$0.isFinishing()) {
            return;
        }
        final MyAppealInfoActivity myAppealInfoActivity = this.this$0;
        myAppealInfoActivity.showError(new StatusLayout.OnRetryListener() { // from class: com.zjwh.android_wh_physicalfitness.mvi.appeal.MyAppealInfoActivity$getData$1$onError$1
            @Override // com.zjwh.android_wh_physicalfitness.view.StatusLayout.OnRetryListener
            public void onRetry(@NotNull StatusLayout layout) {
                Intrinsics.checkNotNullParameter(layout, "layout");
                MyAppealInfoActivity.this.getData();
            }
        });
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onFinished() {
        this.this$0.dismissLoadingDialog();
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onSuccess(@Nullable AppealInfoBean result) {
        AppealInfoBean appealInfoBean;
        AppealInfoBean appealInfoBean2;
        TextView mTvAppealResult;
        TextView mTvAppealResult2;
        TextView mTvAppealResult3;
        TextView mTvAppealResult4;
        TextView mTvAppealPerson;
        AppealInfoBean appealInfoBean3;
        TextView mEtAppealInfo;
        AppealInfoBean appealInfoBean4;
        TextView mTvAppealTime;
        AppealInfoBean appealInfoBean5;
        TextView mTvAppealResult5;
        TextView mTvAppealResult6;
        if (this.this$0.isFinishing()) {
            return;
        }
        this.this$0.showComplete();
        this.this$0.bean = result;
        appealInfoBean = this.this$0.bean;
        if (appealInfoBean == null) {
            return;
        }
        appealInfoBean2 = this.this$0.bean;
        Intrinsics.checkNotNull(appealInfoBean2);
        Integer appealStatus = appealInfoBean2.getAppealStatus();
        if (appealStatus != null && appealStatus.intValue() == 3) {
            mTvAppealResult5 = this.this$0.getMTvAppealResult();
            mTvAppealResult5.setText("审核通过");
            mTvAppealResult6 = this.this$0.getMTvAppealResult();
            mTvAppealResult6.setTextColor(ContextCompat.getColor(this.this$0, R.color.sport_green_cyan));
        } else if (appealStatus != null && appealStatus.intValue() == 4) {
            mTvAppealResult3 = this.this$0.getMTvAppealResult();
            mTvAppealResult3.setText("审核未通过");
            mTvAppealResult4 = this.this$0.getMTvAppealResult();
            mTvAppealResult4.setTextColor(ContextCompat.getColor(this.this$0, R.color.color_warning));
        } else if (appealStatus != null && appealStatus.intValue() == 2) {
            mTvAppealResult = this.this$0.getMTvAppealResult();
            mTvAppealResult.setText("审核中");
            mTvAppealResult2 = this.this$0.getMTvAppealResult();
            mTvAppealResult2.setTextColor(ContextCompat.getColor(this.this$0, R.color.text_color_hint));
        }
        mTvAppealPerson = this.this$0.getMTvAppealPerson();
        appealInfoBean3 = this.this$0.bean;
        Intrinsics.checkNotNull(appealInfoBean3);
        mTvAppealPerson.setText(appealInfoBean3.getVerifier());
        mEtAppealInfo = this.this$0.getMEtAppealInfo();
        appealInfoBean4 = this.this$0.bean;
        Intrinsics.checkNotNull(appealInfoBean4);
        mEtAppealInfo.setText(appealInfoBean4.getVerifyInfo());
        mTvAppealTime = this.this$0.getMTvAppealTime();
        DateUtil dateUtil = DateUtil.INSTANCE;
        appealInfoBean5 = this.this$0.bean;
        Intrinsics.checkNotNull(appealInfoBean5);
        Long verifyTime = appealInfoBean5.getVerifyTime();
        mTvAppealTime.setText(dateUtil.dateFormat(DateUtil.FORMAT_TYPE_YMDHM, verifyTime != null ? verifyTime.longValue() : 0L));
    }
}
