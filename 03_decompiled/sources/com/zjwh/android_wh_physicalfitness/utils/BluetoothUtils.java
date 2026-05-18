package com.zjwh.android_wh_physicalfitness.utils;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.le.BluetoothLeScanner;
import android.bluetooth.le.ScanCallback;
import android.bluetooth.le.ScanResult;
import android.content.Context;
import androidx.core.content.PermissionChecker;
import com.alipay.sdk.packet.e;
import com.hjq.permissions.Permission;
import com.hjq.permissions.XXPermissions;
import com.zjwh.android_wh_physicalfitness.application.MyApplication;
import com.zjwh.android_wh_physicalfitness.utils.BluetoothUtils;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u0000 \r2\u00020\u0001:\u0002\r\u000eB\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\t\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006J\u0006\u0010\u000b\u001a\u00020\nJ\u0006\u0010\f\u001a\u00020\nR\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/BluetoothUtils;", "", "bluetoothAdapter", "Landroid/bluetooth/BluetoothAdapter;", "(Landroid/bluetooth/BluetoothAdapter;)V", "leScanCallback", "Lcom/zjwh/android_wh_physicalfitness/utils/BluetoothUtils$LeScanCallback;", "newLeScanCallback", "Landroid/bluetooth/le/ScanCallback;", "setLeScanCallback", "", "startScan", "stopScan", "Companion", "LeScanCallback", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class BluetoothUtils {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private final BluetoothAdapter bluetoothAdapter;

    @Nullable
    private LeScanCallback leScanCallback;

    @Nullable
    private ScanCallback newLeScanCallback;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007J\b\u0010\t\u001a\u00020\u0004H\u0007J\u0010\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\u000b"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/BluetoothUtils$Companion;", "", "()V", "checkSelfPermissionGranted", "", "context", "Landroid/content/Context;", "permissions", "", "isBluetoothOpen", "isSupportBle", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final boolean checkSelfPermissionGranted(@NotNull Context context, @NotNull String permissions) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(permissions, "permissions");
            if (context.getApplicationInfo().targetSdkVersion >= 23) {
                if (context.checkSelfPermission(permissions) != 0) {
                    return false;
                }
            } else if (PermissionChecker.checkSelfPermission(context, permissions) != 0) {
                return false;
            }
            return true;
        }

        @JvmStatic
        public final boolean isBluetoothOpen() {
            BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
            return defaultAdapter != null && defaultAdapter.isEnabled();
        }

        @JvmStatic
        public final boolean isSupportBle(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return BluetoothAdapter.getDefaultAdapter() != null && context.getPackageManager().hasSystemFeature("android.hardware.bluetooth_le");
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/BluetoothUtils$LeScanCallback;", "", "onScanResult", "", e.n, "Landroid/bluetooth/BluetoothDevice;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface LeScanCallback {
        void onScanResult(@Nullable BluetoothDevice device);
    }

    public BluetoothUtils(@Nullable BluetoothAdapter bluetoothAdapter) {
        this.bluetoothAdapter = bluetoothAdapter;
    }

    @JvmStatic
    public static final boolean checkSelfPermissionGranted(@NotNull Context context, @NotNull String str) {
        return INSTANCE.checkSelfPermissionGranted(context, str);
    }

    @JvmStatic
    public static final boolean isBluetoothOpen() {
        return INSTANCE.isBluetoothOpen();
    }

    @JvmStatic
    public static final boolean isSupportBle(@NotNull Context context) {
        return INSTANCE.isSupportBle(context);
    }

    public final void setLeScanCallback(@Nullable LeScanCallback leScanCallback) {
        this.leScanCallback = leScanCallback;
    }

    public final void startScan() {
        BluetoothLeScanner bluetoothLeScanner;
        BluetoothAdapter bluetoothAdapter = this.bluetoothAdapter;
        if (bluetoothAdapter == null || (bluetoothLeScanner = bluetoothAdapter.getBluetoothLeScanner()) == null) {
            return;
        }
        this.newLeScanCallback = new ScanCallback() { // from class: com.zjwh.android_wh_physicalfitness.utils.BluetoothUtils$startScan$1
            @Override // android.bluetooth.le.ScanCallback
            public void onScanResult(int callbackType, @NotNull ScanResult result) {
                BluetoothUtils.LeScanCallback leScanCallback;
                Intrinsics.checkNotNullParameter(result, "result");
                super.onScanResult(callbackType, result);
                leScanCallback = BluetoothUtils.this.leScanCallback;
                if (leScanCallback != null) {
                    leScanCallback.onScanResult(result.getDevice());
                }
            }
        };
        if (!XXPermissions.isGranted(MyApplication.INSTANCE.getMInstance(), Permission.BLUETOOTH_SCAN)) {
            AppExtendKt.log("蓝牙已经关闭");
        } else {
            AppExtendKt.log("蓝牙已经开启");
            bluetoothLeScanner.startScan(this.newLeScanCallback);
        }
    }

    public final void stopScan() {
        BluetoothLeScanner bluetoothLeScanner;
        BluetoothAdapter bluetoothAdapter = this.bluetoothAdapter;
        if (bluetoothAdapter == null || (bluetoothLeScanner = bluetoothAdapter.getBluetoothLeScanner()) == null || this.newLeScanCallback == null) {
            return;
        }
        if (XXPermissions.isGranted(MyApplication.INSTANCE.getMInstance(), Permission.BLUETOOTH_SCAN)) {
            bluetoothLeScanner.stopScan(this.newLeScanCallback);
        }
        this.newLeScanCallback = null;
    }
}
