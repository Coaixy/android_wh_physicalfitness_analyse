package com.zjwh.android_wh_physicalfitness.mvi.run;

import android.text.SpannableString;
import com.zjwh.android_wh_physicalfitness.entity.GetDrawChanceBean;
import com.zjwh.android_wh_physicalfitness.entity.sport.TargetItemBean;
import com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class CreditRunContract {

    public interface IPresenter extends BaseRunContract.IPresenter {
        void getFivePoint(double latitude, double longitude);

        List<TargetItemBean> getTargetData();

        SpannableString getTipMsgAndSetStatus();

        double getValidDistance();

        void initXBeacon();
    }

    public interface IView extends BaseRunContract.IView {
        boolean isFinishing();

        void showErrorDialog(double latitude, double longitude);

        void showUploadFailed(String title, String message, int recordId);

        void showUploadFailed(String title, String message, final int recordId, String negative, String positive);

        void uploadSuccess(int recordId, GetDrawChanceBean bean, String uuid);
    }
}
