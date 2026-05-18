package com.zjwh.android_wh_physicalfitness.mvi.me.viewmode;

import android.bluetooth.BluetoothAdapter;
import android.content.Context;
import android.content.ServiceConnection;
import com.zjwh.android_wh_physicalfitness.common.IBasePresenter;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class AttendanceContract {

    public interface IPresenter extends IBasePresenter {
        void bluetoothStateChange();

        void checkSignOut(Context weakReference);

        void getData(Context weakReference);

        void getPermissionUtils();

        void onResume();

        boolean overStartTime();

        void sign(Context weakReference);

        void signOut(Context weakReference);
    }

    public interface IView {
        void bindBluetoothService(ServiceConnection locationConn);

        void dismissLoadingDialog();

        void rangeChange(boolean inRange, boolean isOutTime);

        void setIsStartService(boolean isStart);

        void showBluetoothError(BluetoothAdapter bluetoothAdapter);

        void showBottomView(int duration);

        void showHeaderView(String url, String name, int sex, String attendanceName);

        void showLoadingDialog();

        void showNotSignView();

        void showSignInNotOutView(boolean isRangeIn, long startTime, long endTime, long signInTime, long validTime);

        void showSignOutTipDialog(long minDuration);

        void showSignOutView(long startTime, long endTime, long signInTime, long signOutTime, long validTime, boolean isValid);

        void showSupportError();

        void showTimeChange(long time, boolean isOutTime);

        void showUnSignInView(long startTime, long endTime, long currentTimestamp, boolean isOutTime, boolean isOverStartTime);

        void stopBluetoothService();

        void unbindBluetoothService(ServiceConnection locationConn);

        void validChange(long validTime);
    }
}
