package defpackage;

import android.bluetooth.BluetoothAdapter;
import android.view.View;
import com.zjwh.android_wh_physicalfitness.mvi.roll.RollCallActivity;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final /* synthetic */ class vo0 implements View.OnClickListener {
    public final /* synthetic */ RollCallActivity OooO00o;
    public final /* synthetic */ BluetoothAdapter OooO0O0;

    public /* synthetic */ vo0(RollCallActivity rollCallActivity, BluetoothAdapter bluetoothAdapter) {
        this.OooO00o = rollCallActivity;
        this.OooO0O0 = bluetoothAdapter;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        RollCallActivity.showBluetoothError$lambda$0(this.OooO00o, this.OooO0O0, view);
    }
}
