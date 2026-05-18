package com.zjwh.android_wh_physicalfitness.mvi.teachplan;

import android.content.Context;
import com.zjwh.android_wh_physicalfitness.common.IBasePresenter;
import com.zjwh.android_wh_physicalfitness.entity.mine.teachplan.TeachPlanClassBean;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0005"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/teachplan/TeachPlanContract;", "", "()V", "IPresenter", "IView", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class TeachPlanContract {

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/teachplan/TeachPlanContract$IPresenter;", "Lcom/zjwh/android_wh_physicalfitness/common/IBasePresenter;", "getData", "", "context", "Landroid/content/Context;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface IPresenter extends IBasePresenter {
        void getData(@NotNull Context context);
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&J\b\u0010\u0007\u001a\u00020\u0003H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH&¨\u0006\u000b"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/teachplan/TeachPlanContract$IView;", "", "showData", "", "list", "", "Lcom/zjwh/android_wh_physicalfitness/entity/mine/teachplan/TeachPlanClassBean;", "showEmpty", "showError", "message", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface IView {
        void showData(@NotNull List<TeachPlanClassBean> list);

        void showEmpty();

        void showError(@NotNull String message);
    }
}
