package com.zjwh.android_wh_physicalfitness.mvi.notice;

import android.content.Context;
import androidx.lifecycle.ViewModelKt;
import com.zjwh.android_wh_physicalfitness.common.BasePImpl;
import com.zjwh.android_wh_physicalfitness.entity.NoticeListBean;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.mvi.notice.NoticeContract;
import com.zjwh.android_wh_physicalfitness.net.CommonApiManager;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u0000 \f2\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00012\u00020\u0003:\u0001\fB\r\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0002\u0010\u0005J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¨\u0006\r"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/notice/NoticePImpl;", "Lcom/zjwh/android_wh_physicalfitness/common/BasePImpl;", "Lcom/zjwh/android_wh_physicalfitness/mvi/notice/NoticeContract$IView;", "Lcom/zjwh/android_wh_physicalfitness/mvi/notice/NoticeContract$IPresenter;", "view", "(Lcom/zjwh/android_wh_physicalfitness/mvi/notice/NoticeContract$IView;)V", "requestNotice", "", "context", "Landroid/content/Context;", "type", "", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class NoticePImpl extends BasePImpl<NoticeContract.IView> implements NoticeContract.IPresenter {
    public static final int NOTICE_TYPE_ALL = 0;
    public static final int NOTICE_TYPE_FIND = 1;

    /* JADX WARN: Multi-variable type inference failed */
    public NoticePImpl(@NotNull NoticeContract.IView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.mView = view;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.zjwh.android_wh_physicalfitness.mvi.notice.NoticeContract.IPresenter
    public void requestNotice(@NotNull Context context, final int type) {
        Intrinsics.checkNotNullParameter(context, "context");
        FlowKt.launchIn(CommonApiManager.INSTANCE.getNoticeList(type, new HttpCallback<List<? extends NoticeListBean>>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.notice.NoticePImpl$requestNotice$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
                Object obj;
                obj = ((BasePImpl) this).mView;
                NoticeContract.IView iView = (NoticeContract.IView) obj;
                if (iView != null) {
                    if (message == null) {
                        message = "";
                    }
                    iView.hideNotices(message);
                }
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                HttpCallback.DefaultImpls.onFinished(this);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable List<? extends NoticeListBean> result) {
                Object obj;
                Object obj2;
                if (result != null) {
                    int i = type;
                    NoticePImpl noticePImpl = this;
                    boolean z = false;
                    if (i == 1 && (!result.isEmpty())) {
                        for (NoticeListBean noticeListBean : result) {
                            if (!z) {
                                z = noticeListBean.isNewAdd();
                            }
                        }
                    }
                    if (result.isEmpty()) {
                        obj2 = ((BasePImpl) noticePImpl).mView;
                        NoticeContract.IView iView = (NoticeContract.IView) obj2;
                        if (iView != null) {
                            iView.hideNotices("");
                            return;
                        }
                        return;
                    }
                    obj = ((BasePImpl) noticePImpl).mView;
                    NoticeContract.IView iView2 = (NoticeContract.IView) obj;
                    if (iView2 != null) {
                        iView2.showNotices(result, z);
                    }
                }
            }
        }), ViewModelKt.getViewModelScope(this));
    }
}
