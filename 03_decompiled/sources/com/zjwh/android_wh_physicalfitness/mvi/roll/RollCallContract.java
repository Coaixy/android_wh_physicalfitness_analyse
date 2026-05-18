package com.zjwh.android_wh_physicalfitness.mvi.roll;

import android.bluetooth.BluetoothAdapter;
import android.content.Context;
import com.zjwh.android_wh_physicalfitness.common.IBasePresenter;
import com.zjwh.android_wh_physicalfitness.entity.rollcall.RollCallClassInfoBean;
import com.zjwh.android_wh_physicalfitness.entity.rollcall.RollCallRankInfoBean;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class RollCallContract {

    public interface IPresenter extends IBasePresenter {
        void bluetoothStateChange();

        void getClassInfo(Context context);

        void onResume();

        void signIn(Context context);
    }

    public interface IView {
        void dismissLoadingDialog();

        void onRangeChange(boolean isRangeIn);

        void showBluetoothError(BluetoothAdapter bluetoothAdapter);

        void showClassInfo(RollCallClassInfoBean bean);

        void showEmpty();

        void showError(String error);

        void showLoadingDialog(String msg);

        void showRankList(RollCallRankInfoBean bean);

        void showSignSuccess();
    }
}
