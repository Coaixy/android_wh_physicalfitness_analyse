package com.zjwh.android_wh_physicalfitness.mvi.notice;

import androidx.constraintlayout.widget.Group;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityNoticeDetailBinding;
import com.zjwh.android_wh_physicalfitness.entity.mine.NoticeSemesterBean;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.utils.ViewExtKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J$\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J\b\u0010\n\u001a\u00020\u0004H\u0016J\u0012\u0010\u000b\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\r"}, d2 = {"com/zjwh/android_wh_physicalfitness/mvi/notice/NoticeDetailActivity$refreshData$1", "Lcom/zjwh/android_wh_physicalfitness/httpmanager/net/HttpCallback;", "Lcom/zjwh/android_wh_physicalfitness/entity/mine/NoticeSemesterBean;", "onError", "", "code", "", "message", "", "data", "onFinished", "onSuccess", "result", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class NoticeDetailActivity$refreshData$1 implements HttpCallback<NoticeSemesterBean> {
    final /* synthetic */ NoticeDetailActivity this$0;

    public NoticeDetailActivity$refreshData$1(NoticeDetailActivity noticeDetailActivity) {
        this.this$0 = noticeDetailActivity;
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onError(int code, @Nullable String message, @Nullable String data) {
        if (message != null) {
            AppExtendKt.toast(message);
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onFinished() {
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onSuccess(@Nullable NoticeSemesterBean result) {
        ActivityNoticeDetailBinding binding;
        ActivityNoticeDetailBinding binding2;
        ActivityNoticeDetailBinding binding3;
        if (result != null) {
            NoticeDetailActivity noticeDetailActivity = this.this$0;
            binding = noticeDetailActivity.getBinding();
            binding.noticeDetailSemesterName.setText(String.valueOf(result.getSname()));
            if (result.isOpenMorningRun() && result.isOpenRun()) {
                noticeDetailActivity.showRun(result, result.getValidTotalDis(), result.getValidTotalCount());
                noticeDetailActivity.showDataMorning(result, result.getMorningValidTotalDis(), result.getMorningValidTotalCount(), 1);
                if (result.getDaysGoal() != -1) {
                    noticeDetailActivity.showDataSpecial(result, result.getReachStandardDays());
                    return;
                }
                return;
            }
            binding2 = noticeDetailActivity.getBinding();
            Group morningGroup2 = binding2.morningGroup2;
            Intrinsics.checkNotNullExpressionValue(morningGroup2, "morningGroup2");
            ViewExtKt.gone(morningGroup2);
            if (result.isOpenMorningRun()) {
                noticeDetailActivity.showDataMorning(result, result.getMorningValidTotalDis(), result.getMorningValidTotalCount(), 1);
                return;
            }
            if (result.isOpenRun()) {
                binding3 = noticeDetailActivity.getBinding();
                binding3.noticeDetailMorningName.setText("课外锻炼跑");
                noticeDetailActivity.showDataMorning(result, result.getValidTotalDis(), result.getValidTotalCount(), 2);
                if (result.getDaysGoal() != -1) {
                    noticeDetailActivity.showDataSpecial(result, result.getReachStandardDays());
                }
            }
        }
    }
}
