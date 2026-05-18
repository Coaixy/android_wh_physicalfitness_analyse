package com.zjwh.android_wh_physicalfitness.mvi.dynamic;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.byazt.pw.BaseConstants;
import com.bytedance.pangle.provider.ContentProviderManager;
import com.cdo.oaps.ad.OapsKey;
import com.zjwh.android_wh_physicalfitness.common.IBasePresenter;
import com.zjwh.android_wh_physicalfitness.entity.dynamic.DynamicBean;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0005"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/dynamic/DynamicDetailContract;", "", "()V", "IPresenter", "IView", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class DynamicDetailContract {

    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0018\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\tH&J\b\u0010\n\u001a\u00020\u000bH&J\b\u0010\f\u001a\u00020\rH&J\b\u0010\u000e\u001a\u00020\rH&J\b\u0010\u000f\u001a\u00020\rH&J\b\u0010\u0010\u001a\u00020\rH&J\b\u0010\u0011\u001a\u00020\u0012H&J\u0012\u0010\u0013\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H&J\b\u0010\u0016\u001a\u00020\tH&J\b\u0010\u0017\u001a\u00020\u0003H&J\u0010\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u0015H&J\u0018\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u000bH&J\u0010\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\rH&J\u0010\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020 H&¨\u0006!"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/dynamic/DynamicDetailContract$IPresenter;", "Lcom/zjwh/android_wh_physicalfitness/common/IBasePresenter;", "clearLastComment", "", "deleteDynamic", "context", "Landroid/content/Context;", "getDetail", "needLikeList", "", "getDetailBean", "Lcom/zjwh/android_wh_physicalfitness/entity/dynamic/DynamicBean;", "getDynamicId", "", "getParentId", "getParentType", "getParentUId", "initBroadcast", "Landroid/content/BroadcastReceiver;", "initExtra", BaseConstants.EVENT_LABEL_EXTRA, "Landroid/os/Bundle;", "needSetLastCommentText", "onResume", "onSaveInstanceState", "outState", "operateConcern", "fansBean", "setCommentParentType", "parentType", "setLastComment", "comment", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface IPresenter extends IBasePresenter {
        void clearLastComment();

        void deleteDynamic(@NotNull Context context);

        void getDetail(@NotNull Context context, boolean needLikeList);

        @NotNull
        DynamicBean getDetailBean();

        int getDynamicId();

        int getParentId();

        int getParentType();

        int getParentUId();

        @NotNull
        BroadcastReceiver initBroadcast();

        void initExtra(@Nullable Bundle extra);

        boolean needSetLastCommentText();

        void onResume();

        void onSaveInstanceState(@NotNull Bundle outState);

        void operateConcern(@NotNull Context context, @NotNull DynamicBean fansBean);

        void setCommentParentType(int parentType);

        void setLastComment(@NotNull String comment);
    }

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\u0007\u001a\u00020\u0003H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH&J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH&J \u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0011H&J\u0018\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\rH&¨\u0006\u0016"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/dynamic/DynamicDetailContract$IView;", "", "changeConcernStatus", "", "interestStatus", "", "deleteSuccess", "handleComment", "showDetail", "detailBean", "Lcom/zjwh/android_wh_physicalfitness/entity/dynamic/DynamicBean;", "showError", "message", "", "showSubmitDialog", "title", "needFinish", "", "showVideo", ContentProviderManager.PROVIDER_URI, "Landroid/net/Uri;", OapsKey.KEY_SIZE, "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface IView {
        void changeConcernStatus(int interestStatus);

        void deleteSuccess();

        void handleComment();

        void showDetail(@NotNull DynamicBean detailBean);

        void showError(@NotNull String message);

        void showSubmitDialog(@NotNull String title, @NotNull String message, boolean needFinish);

        void showVideo(@NotNull Uri uri, @NotNull String size);
    }
}
