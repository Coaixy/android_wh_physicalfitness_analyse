package com.zjwh.android_wh_physicalfitness.mvi.notice;

import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.ViewModelKt;
import com.zjwh.android_wh_physicalfitness.common.BasePImpl;
import com.zjwh.android_wh_physicalfitness.entity.NoticeDetailBean;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.mvi.notice.NoticeDetailContract;
import com.zjwh.android_wh_physicalfitness.net.CommonApiManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00112\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00012\u00020\u0003:\u0001\u0011B\u000f\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0002\u0010\u0005J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0012\u0010\u000e\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/notice/NoticeDetailPImpl;", "Lcom/zjwh/android_wh_physicalfitness/common/BasePImpl;", "Lcom/zjwh/android_wh_physicalfitness/mvi/notice/NoticeDetailContract$IView;", "Lcom/zjwh/android_wh_physicalfitness/mvi/notice/NoticeDetailContract$IPresenter;", "view", "(Lcom/zjwh/android_wh_physicalfitness/mvi/notice/NoticeDetailContract$IView;)V", "mBean", "Lcom/zjwh/android_wh_physicalfitness/entity/NoticeDetailBean;", "mNoticeId", "", "getData", "", "weakReference", "Landroid/content/Context;", "initExtra", "bundle", "Landroid/os/Bundle;", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class NoticeDetailPImpl extends BasePImpl<NoticeDetailContract.IView> implements NoticeDetailContract.IPresenter {

    @NotNull
    public static final String EXTRA_NOTICE_ID = "extra_notice_id";

    @Nullable
    private NoticeDetailBean mBean;
    private int mNoticeId;

    /* JADX WARN: Multi-variable type inference failed */
    public NoticeDetailPImpl(@Nullable NoticeDetailContract.IView iView) {
        this.mView = iView;
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.notice.NoticeDetailContract.IPresenter
    public void getData(@NotNull Context weakReference) {
        Intrinsics.checkNotNullParameter(weakReference, "weakReference");
        FlowKt.launchIn(CommonApiManager.INSTANCE.getNoticeDetail(this.mNoticeId, new HttpCallback<NoticeDetailBean>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.notice.NoticeDetailPImpl$getData$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
                Object obj;
                obj = ((BasePImpl) NoticeDetailPImpl.this).mView;
                NoticeDetailContract.IView iView = (NoticeDetailContract.IView) obj;
                if (iView != null) {
                    iView.showError(message);
                }
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                HttpCallback.DefaultImpls.onFinished(this);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable NoticeDetailBean result) {
                Object obj;
                NoticeDetailBean noticeDetailBean;
                NoticeDetailPImpl.this.mBean = result;
                obj = ((BasePImpl) NoticeDetailPImpl.this).mView;
                NoticeDetailContract.IView iView = (NoticeDetailContract.IView) obj;
                if (iView != null) {
                    noticeDetailBean = NoticeDetailPImpl.this.mBean;
                    iView.showData(noticeDetailBean);
                }
            }
        }), ViewModelKt.getViewModelScope(this));
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.notice.NoticeDetailContract.IPresenter
    public void initExtra(@Nullable Bundle bundle) {
        if (bundle != null) {
            this.mNoticeId = bundle.getInt(EXTRA_NOTICE_ID, -1);
            return;
        }
        NoticeDetailContract.IView iView = (NoticeDetailContract.IView) this.mView;
        if (iView != null) {
            iView.showExtraError();
        }
    }
}
