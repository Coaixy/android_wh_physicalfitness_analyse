package com.zjwh.android_wh_physicalfitness.mvi.roll;

import android.content.Context;
import com.zjwh.android_wh_physicalfitness.entity.rollcall.RollCallRecordBean;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class RollCallRecordContract {

    public interface IPresenter {
        void getData(Context context);

        void loadMore(Context context);
    }

    public interface IView {
        void addData(List<RollCallRecordBean> items);

        void removeMoreItem(boolean hasMore);

        void showData(List<RollCallRecordBean> items);

        void showEmpty();

        void showFirstError(String error);

        void showMoreError(String error);

        void showMoreItem();

        void showPerData(int pageNum);
    }
}
