package com.zjwh.android_wh_physicalfitness.mvi.roll;

import android.bluetooth.BluetoothAdapter;
import android.content.Intent;
import androidx.core.content.ContextCompat;
import com.hjq.permissions.Permission;
import com.zjwh.android_wh_physicalfitness.mvi.roll.RollCallContract;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"com/zjwh/android_wh_physicalfitness/mvi/roll/RollCallActivity$showBluetoothError$1$1", "Ljava/lang/Runnable;", "run", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class RollCallActivity$showBluetoothError$1$1 implements Runnable {
    final /* synthetic */ BluetoothAdapter $bluetoothAdapter;
    final /* synthetic */ RollCallActivity this$0;

    public RollCallActivity$showBluetoothError$1$1(RollCallActivity rollCallActivity, BluetoothAdapter bluetoothAdapter) {
        this.this$0 = rollCallActivity;
        this.$bluetoothAdapter = bluetoothAdapter;
    }

    @Override // java.lang.Runnable
    public void run() {
        RollCallContract.IPresenter presenter;
        if (this.this$0.isFinishing()) {
            return;
        }
        if (this.$bluetoothAdapter.isEnabled()) {
            presenter = this.this$0.getPresenter();
            presenter.bluetoothStateChange();
        } else {
            Intent intent = new Intent("android.bluetooth.adapter.action.REQUEST_ENABLE");
            if (ContextCompat.checkSelfPermission(this.this$0, Permission.BLUETOOTH_CONNECT) != 0) {
                return;
            }
            this.this$0.startActivityForResult(intent, 10000);
        }
    }
}
