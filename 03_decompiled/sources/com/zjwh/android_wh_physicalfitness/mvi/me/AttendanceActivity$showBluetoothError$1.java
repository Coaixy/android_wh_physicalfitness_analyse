package com.zjwh.android_wh_physicalfitness.mvi.me;

import android.bluetooth.BluetoothAdapter;
import android.content.Intent;
import android.os.Handler;
import com.zjwh.android_wh_physicalfitness.common.BaseDialog;
import com.zjwh.android_wh_physicalfitness.mvi.me.AttendanceActivity;
import com.zjwh.android_wh_physicalfitness.mvi.me.AttendanceActivity$showBluetoothError$1;
import com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.AttendanceContract;
import com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/zjwh/android_wh_physicalfitness/mvi/me/AttendanceActivity$showBluetoothError$1", "Lcom/zjwh/android_wh_physicalfitness/view/dialog/MessageDialog$OnListener;", "onConfirm", "", "dialog", "Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class AttendanceActivity$showBluetoothError$1 implements MessageDialog.OnListener {
    final /* synthetic */ BluetoothAdapter $bluetoothAdapter;
    final /* synthetic */ AttendanceActivity this$0;

    public AttendanceActivity$showBluetoothError$1(BluetoothAdapter bluetoothAdapter, AttendanceActivity attendanceActivity) {
        this.$bluetoothAdapter = bluetoothAdapter;
        this.this$0 = attendanceActivity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onConfirm$lambda$0(AttendanceActivity this$0, BluetoothAdapter bluetoothAdapter) {
        AttendanceContract.IPresenter presenter;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.isFinishing()) {
            return;
        }
        Intrinsics.checkNotNull(bluetoothAdapter);
        if (!bluetoothAdapter.isEnabled()) {
            this$0.startActivityForResult(new Intent("android.bluetooth.adapter.action.REQUEST_ENABLE"), 10000);
        } else {
            presenter = this$0.getPresenter();
            presenter.bluetoothStateChange();
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog.OnListener
    public void onCancel(@Nullable BaseDialog baseDialog) {
        MessageDialog.OnListener.DefaultImpls.onCancel(this, baseDialog);
    }

    @Override // com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog.OnListener
    public void onConfirm(@Nullable BaseDialog dialog) {
        try {
            BluetoothAdapter bluetoothAdapter = this.$bluetoothAdapter;
            Intrinsics.checkNotNull(bluetoothAdapter);
            bluetoothAdapter.enable();
        } catch (Exception e) {
            e.printStackTrace();
        }
        Handler handler = new Handler();
        final AttendanceActivity attendanceActivity = this.this$0;
        final BluetoothAdapter bluetoothAdapter2 = this.$bluetoothAdapter;
        handler.postDelayed(new Runnable() { // from class: oOO00O0
            @Override // java.lang.Runnable
            public final void run() {
                AttendanceActivity$showBluetoothError$1.onConfirm$lambda$0(AttendanceActivity.this, bluetoothAdapter2);
            }
        }, 3000L);
    }
}
