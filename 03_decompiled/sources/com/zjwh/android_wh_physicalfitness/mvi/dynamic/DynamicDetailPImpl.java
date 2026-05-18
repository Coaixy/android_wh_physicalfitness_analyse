package com.zjwh.android_wh_physicalfitness.mvi.dynamic;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.ArrayMap;
import androidx.lifecycle.ViewModelKt;
import com.byazt.pw.BaseConstants;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.common.BasePImpl;
import com.zjwh.android_wh_physicalfitness.entity.dynamic.DynamicBean;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.mvi.dynamic.DynamicDetailContract;
import com.zjwh.android_wh_physicalfitness.mvi.me.UserInfoActivity;
import com.zjwh.android_wh_physicalfitness.net.DiscoveryApiManager;
import com.zjwh.android_wh_physicalfitness.utils.FileUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0002\u0010\u0005J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\u0010\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\u0018\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\b\u0010\u001c\u001a\u00020\u0007H\u0016J\b\u0010\u001d\u001a\u00020\tH\u0016J\b\u0010\u001e\u001a\u00020\u0015H\u0002J\b\u0010\u001f\u001a\u00020\tH\u0016J\b\u0010 \u001a\u00020\tH\u0016J\b\u0010!\u001a\u00020\tH\u0016J\b\u0010\"\u001a\u00020#H\u0016J\u0012\u0010$\u001a\u00020\u00152\b\u0010%\u001a\u0004\u0018\u00010&H\u0016J\b\u0010'\u001a\u00020\u001bH\u0016J\b\u0010(\u001a\u00020\u0015H\u0016J\u0010\u0010)\u001a\u00020\u00152\u0006\u0010*\u001a\u00020&H\u0016J\u0018\u0010+\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010,\u001a\u00020\u0007H\u0016J\u0010\u0010-\u001a\u00020\u00152\u0006\u0010.\u001a\u00020\tH\u0016J\u0010\u0010/\u001a\u00020\u00152\u0006\u00100\u001a\u00020\fH\u0016R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00061"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/dynamic/DynamicDetailPImpl;", "Lcom/zjwh/android_wh_physicalfitness/common/BasePImpl;", "Lcom/zjwh/android_wh_physicalfitness/mvi/dynamic/DynamicDetailContract$IView;", "Lcom/zjwh/android_wh_physicalfitness/mvi/dynamic/DynamicDetailContract$IPresenter;", "view", "(Lcom/zjwh/android_wh_physicalfitness/mvi/dynamic/DynamicDetailContract$IView;)V", "mDetailBean", "Lcom/zjwh/android_wh_physicalfitness/entity/dynamic/DynamicBean;", "mDynamicId", "", "mLastComment", "Landroid/util/ArrayMap;", "", "mParentId", "mParentType", "mParentUId", "mUri", "Landroid/net/Uri;", "mVideoSize", "url", "clearLastComment", "", "deleteDynamic", "context", "Landroid/content/Context;", "getDetail", "needLikeList", "", "getDetailBean", "getDynamicId", "getLikeList", "getParentId", "getParentType", "getParentUId", "initBroadcast", "Landroid/content/BroadcastReceiver;", "initExtra", BaseConstants.EVENT_LABEL_EXTRA, "Landroid/os/Bundle;", "needSetLastCommentText", "onResume", "onSaveInstanceState", "outState", "operateConcern", "fansBean", "setCommentParentType", "parentType", "setLastComment", "comment", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class DynamicDetailPImpl extends BasePImpl<DynamicDetailContract.IView> implements DynamicDetailContract.IPresenter {

    @Nullable
    private DynamicBean mDetailBean;
    private int mDynamicId;

    @NotNull
    private final ArrayMap<String, String> mLastComment;
    private int mParentId;
    private int mParentType;
    private int mParentUId;

    @Nullable
    private Uri mUri;

    @Nullable
    private String mVideoSize;

    @Nullable
    private String url;

    /* JADX WARN: Multi-variable type inference failed */
    public DynamicDetailPImpl(@NotNull DynamicDetailContract.IView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.mParentType = 2;
        this.mLastComment = new ArrayMap<>();
        this.url = "";
        this.mView = view;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void getLikeList() {
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.dynamic.DynamicDetailContract.IPresenter
    public void clearLastComment() {
        this.mLastComment.clear();
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.dynamic.DynamicDetailContract.IPresenter
    public void deleteDynamic(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.dynamic.DynamicDetailContract.IPresenter
    public void getDetail(@NotNull final Context context, final boolean needLikeList) {
        Intrinsics.checkNotNullParameter(context, "context");
        FlowKt.launchIn(DiscoveryApiManager.INSTANCE.getDynamicDetail(this.mDynamicId, new HttpCallback<DynamicBean>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.dynamic.DynamicDetailPImpl$getDetail$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
                Object obj;
                Object obj2;
                if (code != 11403) {
                    obj = ((BasePImpl) DynamicDetailPImpl.this).mView;
                    DynamicDetailContract.IView iView = (DynamicDetailContract.IView) obj;
                    if (iView != null) {
                        if (message == null) {
                            message = "";
                        }
                        iView.showError(message);
                        return;
                    }
                    return;
                }
                obj2 = ((BasePImpl) DynamicDetailPImpl.this).mView;
                DynamicDetailContract.IView iView2 = (DynamicDetailContract.IView) obj2;
                if (iView2 != null) {
                    String string = context.getString(R.string.read_fail);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    if (message == null) {
                        message = "";
                    }
                    iView2.showSubmitDialog(string, message, true);
                }
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                HttpCallback.DefaultImpls.onFinished(this);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable DynamicBean result) {
                DynamicBean dynamicBean;
                Object obj;
                Object obj2;
                Object obj3;
                Uri uri;
                String str;
                DynamicDetailPImpl.this.mDetailBean = result;
                dynamicBean = DynamicDetailPImpl.this.mDetailBean;
                if (dynamicBean != null) {
                    DynamicDetailPImpl dynamicDetailPImpl = DynamicDetailPImpl.this;
                    dynamicDetailPImpl.mParentUId = dynamicBean.getUid();
                    obj2 = ((BasePImpl) dynamicDetailPImpl).mView;
                    DynamicDetailContract.IView iView = (DynamicDetailContract.IView) obj2;
                    if (iView != null) {
                        iView.showDetail(dynamicBean);
                    }
                    if (dynamicBean.getFiles().size() >= 1) {
                        dynamicDetailPImpl.mUri = Uri.parse(dynamicBean.getFiles().get(0).getUrl());
                        dynamicDetailPImpl.url = dynamicBean.getFiles().get(0).getUrl();
                        dynamicDetailPImpl.mVideoSize = FileUtil.INSTANCE.formatFileSize(dynamicBean.getFiles().get(0).getFileSize());
                        obj3 = ((BasePImpl) dynamicDetailPImpl).mView;
                        DynamicDetailContract.IView iView2 = (DynamicDetailContract.IView) obj3;
                        if (iView2 != null) {
                            uri = dynamicDetailPImpl.mUri;
                            Intrinsics.checkNotNull(uri);
                            str = dynamicDetailPImpl.mVideoSize;
                            Intrinsics.checkNotNull(str);
                            iView2.showVideo(uri, str);
                        }
                    }
                }
                if (needLikeList) {
                    DynamicDetailPImpl.this.getLikeList();
                    return;
                }
                obj = ((BasePImpl) DynamicDetailPImpl.this).mView;
                DynamicDetailContract.IView iView3 = (DynamicDetailContract.IView) obj;
                if (iView3 != null) {
                    iView3.handleComment();
                }
            }
        }), ViewModelKt.getViewModelScope(this));
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.dynamic.DynamicDetailContract.IPresenter
    @NotNull
    public DynamicBean getDetailBean() {
        DynamicBean dynamicBean = this.mDetailBean;
        Intrinsics.checkNotNull(dynamicBean);
        return dynamicBean;
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.dynamic.DynamicDetailContract.IPresenter
    /* renamed from: getDynamicId, reason: from getter */
    public int getMDynamicId() {
        return this.mDynamicId;
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.dynamic.DynamicDetailContract.IPresenter
    /* renamed from: getParentId, reason: from getter */
    public int getMParentId() {
        return this.mParentId;
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.dynamic.DynamicDetailContract.IPresenter
    /* renamed from: getParentType, reason: from getter */
    public int getMParentType() {
        return this.mParentType;
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.dynamic.DynamicDetailContract.IPresenter
    /* renamed from: getParentUId, reason: from getter */
    public int getMParentUId() {
        return this.mParentUId;
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.dynamic.DynamicDetailContract.IPresenter
    @NotNull
    public BroadcastReceiver initBroadcast() {
        return new BroadcastReceiver() { // from class: com.zjwh.android_wh_physicalfitness.mvi.dynamic.DynamicDetailPImpl$initBroadcast$1
            @Override // android.content.BroadcastReceiver
            public void onReceive(@NotNull Context context, @NotNull Intent intent) {
                DynamicBean dynamicBean;
                DynamicBean dynamicBean2;
                Object obj;
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(intent, "intent");
                String action = intent.getAction();
                dynamicBean = DynamicDetailPImpl.this.mDetailBean;
                if (dynamicBean == null || action == null) {
                    return;
                }
                int intExtra = intent.getIntExtra(UserInfoActivity.KEY_INTEREST_STATUS, -1);
                dynamicBean2 = DynamicDetailPImpl.this.mDetailBean;
                if (dynamicBean2 != null) {
                    dynamicBean2.setInterestStatus(intExtra);
                }
                obj = ((BasePImpl) DynamicDetailPImpl.this).mView;
                DynamicDetailContract.IView iView = (DynamicDetailContract.IView) obj;
                if (iView != null) {
                    iView.changeConcernStatus(intExtra);
                }
            }
        };
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.dynamic.DynamicDetailContract.IPresenter
    public void initExtra(@Nullable Bundle extra) {
        if (extra != null) {
            int i = extra.getInt("dynamic_id");
            this.mDynamicId = i;
            this.mParentId = i;
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.dynamic.DynamicDetailContract.IPresenter
    public boolean needSetLastCommentText() {
        return false;
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.dynamic.DynamicDetailContract.IPresenter
    public void onResume() {
        DynamicDetailContract.IView iView;
        Uri uri = this.mUri;
        if (uri == null || (iView = (DynamicDetailContract.IView) this.mView) == null) {
            return;
        }
        String str = this.mVideoSize;
        Intrinsics.checkNotNull(str);
        iView.showVideo(uri, str);
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.dynamic.DynamicDetailContract.IPresenter
    public void onSaveInstanceState(@NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        outState.putInt("dynamic_id", this.mDynamicId);
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.dynamic.DynamicDetailContract.IPresenter
    public void operateConcern(@NotNull Context context, @NotNull DynamicBean fansBean) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fansBean, "fansBean");
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.dynamic.DynamicDetailContract.IPresenter
    public void setCommentParentType(int parentType) {
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.dynamic.DynamicDetailContract.IPresenter
    public void setLastComment(@NotNull String comment) {
        Intrinsics.checkNotNullParameter(comment, "comment");
    }
}
