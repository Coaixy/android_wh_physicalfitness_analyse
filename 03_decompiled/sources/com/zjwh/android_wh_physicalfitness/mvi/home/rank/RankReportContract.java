package com.zjwh.android_wh_physicalfitness.mvi.home.rank;

import android.content.Context;
import com.zjwh.android_wh_physicalfitness.common.IBasePresenter;
import com.zjwh.android_wh_physicalfitness.entity.rank.RankCheatListBean;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class RankReportContract {

    public interface IPresenter extends IBasePresenter {
        void getData(Context context);

        void loadMore(Context context);
    }

    public interface IView {
        void removeMoreItem(boolean hasMore);

        void showEmpty();

        void showFinish();

        void showFirstError(String error);

        void showMoreError(String error);

        void showMoreItem();

        void showPerData(int pageNum);

        void showView(RankCheatListBean bean, boolean isFirst);
    }
}
