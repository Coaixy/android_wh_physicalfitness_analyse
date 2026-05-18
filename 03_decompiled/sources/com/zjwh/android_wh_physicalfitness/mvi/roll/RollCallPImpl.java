package com.zjwh.android_wh_physicalfitness.mvi.roll;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothManager;
import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import androidx.lifecycle.ViewModelKt;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.common.BasePImpl;
import com.zjwh.android_wh_physicalfitness.entity.rollcall.RollCallClassInfoBean;
import com.zjwh.android_wh_physicalfitness.entity.rollcall.RollCallRankInfoBean;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.mvi.roll.RollCallContract;
import com.zjwh.android_wh_physicalfitness.mvi.roll.RollCallPImpl;
import com.zjwh.android_wh_physicalfitness.net.CommonApiManager;
import com.zjwh.android_wh_physicalfitness.utils.BluetoothUtils;
import com.zjwh.android_wh_physicalfitness.utils.ToastUtil;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00012\u00020\u0003B\u0017\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\b\u0010\u001e\u001a\u00020\u001fH\u0016J\b\u0010 \u001a\u00020\u001fH\u0002J\u0010\u0010!\u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020\u0006H\u0016J\b\u0010#\u001a\u00020\u001fH\u0002J\b\u0010$\u001a\u00020\u001fH\u0002J\b\u0010%\u001a\u00020\u001fH\u0016J\u0010\u0010&\u001a\u00020\u001f2\u0006\u0010'\u001a\u00020\tH\u0002J\u0010\u0010(\u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020\u0006H\u0016R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\u00020\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/roll/RollCallPImpl;", "Lcom/zjwh/android_wh_physicalfitness/common/BasePImpl;", "Lcom/zjwh/android_wh_physicalfitness/mvi/roll/RollCallContract$IView;", "Lcom/zjwh/android_wh_physicalfitness/mvi/roll/RollCallContract$IPresenter;", "view", "context", "Landroid/content/Context;", "(Lcom/zjwh/android_wh_physicalfitness/mvi/roll/RollCallContract$IView;Landroid/content/Context;)V", "isBluetoothOpen", "", "isCallingAndNotSign", "()Z", "isRangeIn", "mBean", "Lcom/zjwh/android_wh_physicalfitness/entity/rollcall/RollCallClassInfoBean;", "mBlueManager", "Lcom/zjwh/android_wh_physicalfitness/utils/BluetoothUtils;", "mContext", "mHandleTime", "", "mHandler", "Landroid/os/Handler;", "mLeScanCallback", "Lcom/zjwh/android_wh_physicalfitness/utils/BluetoothUtils$LeScanCallback;", "mRunnable", "Ljava/lang/Runnable;", "mScanning", "macs", "", "", "bluetoothStateChange", "", "checkBluetooth", "getClassInfo", "weakReference", "getRankList", "handleDeviceData", "onResume", "scanLeDevice", "enable", "signIn", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class RollCallPImpl extends BasePImpl<RollCallContract.IView> implements RollCallContract.IPresenter {
    private boolean isBluetoothOpen;
    private boolean isRangeIn;

    @Nullable
    private RollCallClassInfoBean mBean;

    @Nullable
    private BluetoothUtils mBlueManager;

    @NotNull
    private final Context mContext;
    private long mHandleTime;

    @NotNull
    private final Handler mHandler;

    @NotNull
    private final BluetoothUtils.LeScanCallback mLeScanCallback;

    @NotNull
    private final Runnable mRunnable;
    private boolean mScanning;

    @NotNull
    private final List<String> macs;

    /* JADX WARN: Multi-variable type inference failed */
    public RollCallPImpl(@Nullable RollCallContract.IView iView, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.mHandler = new Handler();
        this.macs = new ArrayList();
        this.mRunnable = new Runnable() { // from class: com.zjwh.android_wh_physicalfitness.mvi.roll.RollCallPImpl$mRunnable$1
            /* JADX WARN: Code restructure failed: missing block: B:4:0x0022, code lost:
            
                if ((r3 % 10) == 0) goto L6;
             */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void run() {
                /*
                    r7 = this;
                    com.zjwh.android_wh_physicalfitness.mvi.roll.RollCallPImpl r0 = com.zjwh.android_wh_physicalfitness.mvi.roll.RollCallPImpl.this
                    long r1 = com.zjwh.android_wh_physicalfitness.mvi.roll.RollCallPImpl.access$getMHandleTime$p(r0)
                    r3 = 1
                    long r1 = r1 + r3
                    com.zjwh.android_wh_physicalfitness.mvi.roll.RollCallPImpl.access$setMHandleTime$p(r0, r1)
                    com.zjwh.android_wh_physicalfitness.mvi.roll.RollCallPImpl r0 = com.zjwh.android_wh_physicalfitness.mvi.roll.RollCallPImpl.this
                    boolean r0 = com.zjwh.android_wh_physicalfitness.mvi.roll.RollCallPImpl.access$isRangeIn$p(r0)
                    r1 = 0
                    if (r0 == 0) goto L24
                    com.zjwh.android_wh_physicalfitness.mvi.roll.RollCallPImpl r0 = com.zjwh.android_wh_physicalfitness.mvi.roll.RollCallPImpl.this
                    long r3 = com.zjwh.android_wh_physicalfitness.mvi.roll.RollCallPImpl.access$getMHandleTime$p(r0)
                    r0 = 10
                    long r5 = (long) r0
                    long r3 = r3 % r5
                    int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                    if (r0 != 0) goto L36
                L24:
                    com.zjwh.android_wh_physicalfitness.mvi.roll.RollCallPImpl r0 = com.zjwh.android_wh_physicalfitness.mvi.roll.RollCallPImpl.this
                    boolean r0 = com.zjwh.android_wh_physicalfitness.mvi.roll.RollCallPImpl.access$getMScanning$p(r0)
                    if (r0 == 0) goto L36
                    com.zjwh.android_wh_physicalfitness.mvi.roll.RollCallPImpl r0 = com.zjwh.android_wh_physicalfitness.mvi.roll.RollCallPImpl.this
                    com.zjwh.android_wh_physicalfitness.mvi.roll.RollCallPImpl.access$setMHandleTime$p(r0, r1)
                    com.zjwh.android_wh_physicalfitness.mvi.roll.RollCallPImpl r0 = com.zjwh.android_wh_physicalfitness.mvi.roll.RollCallPImpl.this
                    com.zjwh.android_wh_physicalfitness.mvi.roll.RollCallPImpl.access$handleDeviceData(r0)
                L36:
                    com.zjwh.android_wh_physicalfitness.mvi.roll.RollCallPImpl r0 = com.zjwh.android_wh_physicalfitness.mvi.roll.RollCallPImpl.this
                    android.os.Handler r0 = com.zjwh.android_wh_physicalfitness.mvi.roll.RollCallPImpl.access$getMHandler$p(r0)
                    r1 = 1000(0x3e8, double:4.94E-321)
                    r0.postDelayed(r7, r1)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.mvi.roll.RollCallPImpl$mRunnable$1.run():void");
            }
        };
        this.mLeScanCallback = new BluetoothUtils.LeScanCallback() { // from class: wo0
            @Override // com.zjwh.android_wh_physicalfitness.utils.BluetoothUtils.LeScanCallback
            public final void onScanResult(BluetoothDevice bluetoothDevice) {
                RollCallPImpl.mLeScanCallback$lambda$0(RollCallPImpl.this, bluetoothDevice);
            }
        };
        this.mView = iView;
        this.mContext = context;
    }

    private final void checkBluetooth() {
        Object systemService = this.mContext.getSystemService("bluetooth");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.bluetooth.BluetoothManager");
        BluetoothAdapter adapter = ((BluetoothManager) systemService).getAdapter();
        if (adapter == null || !adapter.isEnabled()) {
            this.isBluetoothOpen = false;
            T t = this.mView;
            Intrinsics.checkNotNull(t);
            ((RollCallContract.IView) t).showBluetoothError(adapter);
            return;
        }
        if (this.isBluetoothOpen) {
            return;
        }
        this.isBluetoothOpen = true;
        BluetoothUtils bluetoothUtils = new BluetoothUtils(adapter);
        this.mBlueManager = bluetoothUtils;
        Intrinsics.checkNotNull(bluetoothUtils);
        bluetoothUtils.setLeScanCallback(this.mLeScanCallback);
        scanLeDevice(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void getRankList() {
        JSONObject jSONObject = new JSONObject();
        try {
            RollCallClassInfoBean rollCallClassInfoBean = this.mBean;
            Intrinsics.checkNotNull(rollCallClassInfoBean);
            jSONObject.put("crcid", rollCallClassInfoBean.getCrcid());
        } catch (JSONException e) {
            e.printStackTrace();
        }
        CommonApiManager commonApiManager = CommonApiManager.INSTANCE;
        String jSONObject2 = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(jSONObject2, "toString(...)");
        FlowKt.launchIn(commonApiManager.getRollCallDiligentList(jSONObject2, new HttpCallback<RollCallRankInfoBean>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.roll.RollCallPImpl$getRankList$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
                ToastUtil toastUtil = ToastUtil.INSTANCE;
                if (message == null) {
                    message = "";
                }
                toastUtil.show(message);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                HttpCallback.DefaultImpls.onFinished(this);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable RollCallRankInfoBean result) {
                Object obj;
                if (result != null) {
                    obj = ((BasePImpl) RollCallPImpl.this).mView;
                    Intrinsics.checkNotNull(obj);
                    ((RollCallContract.IView) obj).showRankList(result);
                }
            }
        }), ViewModelKt.getViewModelScope(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized void handleDeviceData() {
        boolean z;
        try {
            if (this.mBean != null) {
                for (String str : this.macs) {
                    RollCallClassInfoBean rollCallClassInfoBean = this.mBean;
                    Intrinsics.checkNotNull(rollCallClassInfoBean);
                    z = true;
                    if (StringsKt.equals(str, rollCallClassInfoBean.getDevice(), true)) {
                        break;
                    }
                }
            }
            z = false;
            this.isRangeIn = z;
            this.macs.clear();
            T t = this.mView;
            if (t != 0) {
                Intrinsics.checkNotNull(t);
                ((RollCallContract.IView) t).onRangeChange(this.isRangeIn);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private final boolean isCallingAndNotSign() {
        RollCallClassInfoBean rollCallClassInfoBean = this.mBean;
        if (rollCallClassInfoBean != null) {
            Intrinsics.checkNotNull(rollCallClassInfoBean);
            if (rollCallClassInfoBean.getRollCallStatus() == 1) {
                RollCallClassInfoBean rollCallClassInfoBean2 = this.mBean;
                Intrinsics.checkNotNull(rollCallClassInfoBean2);
                if (rollCallClassInfoBean2.getSignStatus() == 0) {
                    RollCallClassInfoBean rollCallClassInfoBean3 = this.mBean;
                    Intrinsics.checkNotNull(rollCallClassInfoBean3);
                    if (!TextUtils.isEmpty(rollCallClassInfoBean3.getDevice())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void mLeScanCallback$lambda$0(RollCallPImpl this$0, BluetoothDevice bluetoothDevice) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (bluetoothDevice != null) {
            List<String> list = this$0.macs;
            String address = bluetoothDevice.getAddress();
            Intrinsics.checkNotNullExpressionValue(address, "getAddress(...)");
            list.add(address);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void scanLeDevice(boolean enable) {
        BluetoothUtils bluetoothUtils = this.mBlueManager;
        if (bluetoothUtils == null) {
            return;
        }
        if (!enable) {
            this.mScanning = false;
            Intrinsics.checkNotNull(bluetoothUtils);
            bluetoothUtils.stopScan();
            this.mHandler.removeCallbacks(this.mRunnable);
            this.mHandler.removeCallbacksAndMessages(null);
            return;
        }
        this.mScanning = true;
        this.isRangeIn = false;
        Intrinsics.checkNotNull(bluetoothUtils);
        bluetoothUtils.stopScan();
        BluetoothUtils bluetoothUtils2 = this.mBlueManager;
        Intrinsics.checkNotNull(bluetoothUtils2);
        bluetoothUtils2.startScan();
        this.mRunnable.run();
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.roll.RollCallContract.IPresenter
    public void bluetoothStateChange() {
        checkBluetooth();
        if (isCallingAndNotSign()) {
            scanLeDevice(true);
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.roll.RollCallContract.IPresenter
    public void getClassInfo(@NotNull Context weakReference) {
        Intrinsics.checkNotNullParameter(weakReference, "weakReference");
        if (((Context) new WeakReference(weakReference).get()) == null) {
            return;
        }
        FlowKt.launchIn(CommonApiManager.INSTANCE.getRollCallClassList(new HttpCallback<RollCallClassInfoBean>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.roll.RollCallPImpl$getClassInfo$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
                Object obj;
                obj = ((BasePImpl) RollCallPImpl.this).mView;
                Intrinsics.checkNotNull(obj);
                RollCallContract.IView iView = (RollCallContract.IView) obj;
                if (message == null) {
                    message = "获取失败";
                }
                iView.showError(message);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                HttpCallback.DefaultImpls.onFinished(this);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable RollCallClassInfoBean result) {
                Object obj;
                Object obj2;
                if (result == null) {
                    obj = ((BasePImpl) RollCallPImpl.this).mView;
                    RollCallContract.IView iView = (RollCallContract.IView) obj;
                    if (iView != null) {
                        iView.showEmpty();
                        return;
                    }
                    return;
                }
                obj2 = ((BasePImpl) RollCallPImpl.this).mView;
                Intrinsics.checkNotNull(obj2);
                ((RollCallContract.IView) obj2).showClassInfo(result);
                RollCallPImpl.this.mBean = result;
                if (result.getCrcid() <= 0 || result.getRollCallStatus() == 0) {
                    return;
                }
                RollCallPImpl.this.getRankList();
            }
        }), ViewModelKt.getViewModelScope(this));
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.roll.RollCallContract.IPresenter
    public void onResume() {
        if (isCallingAndNotSign()) {
            if (!this.isBluetoothOpen) {
                checkBluetooth();
            } else {
                if (this.mScanning) {
                    return;
                }
                scanLeDevice(true);
            }
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.roll.RollCallContract.IPresenter
    public void signIn(@NotNull Context weakReference) {
        Intrinsics.checkNotNullParameter(weakReference, "weakReference");
        Context context = (Context) new WeakReference(weakReference).get();
        if (context == null || this.mBean == null) {
            return;
        }
        T t = this.mView;
        Intrinsics.checkNotNull(t);
        ((RollCallContract.IView) t).showLoadingDialog(context.getString(R.string.txt_loading));
        JSONObject jSONObject = new JSONObject();
        try {
            RollCallClassInfoBean rollCallClassInfoBean = this.mBean;
            Intrinsics.checkNotNull(rollCallClassInfoBean);
            jSONObject.put("crcid", rollCallClassInfoBean.getCrcid());
            RollCallClassInfoBean rollCallClassInfoBean2 = this.mBean;
            Intrinsics.checkNotNull(rollCallClassInfoBean2);
            jSONObject.put("studentCount", rollCallClassInfoBean2.getStudentCount());
        } catch (JSONException e) {
            e.printStackTrace();
        }
        CommonApiManager commonApiManager = CommonApiManager.INSTANCE;
        String jSONObject2 = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(jSONObject2, "toString(...)");
        FlowKt.launchIn(commonApiManager.getRollCallStuAttendanct(jSONObject2, new HttpCallback<String>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.roll.RollCallPImpl$signIn$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
                ToastUtil toastUtil = ToastUtil.INSTANCE;
                if (message == null) {
                    message = "一键报到失败";
                }
                toastUtil.show(message);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                Object obj;
                obj = ((BasePImpl) RollCallPImpl.this).mView;
                Intrinsics.checkNotNull(obj);
                ((RollCallContract.IView) obj).dismissLoadingDialog();
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable String result) {
                RollCallClassInfoBean rollCallClassInfoBean3;
                Object obj;
                RollCallClassInfoBean rollCallClassInfoBean4;
                rollCallClassInfoBean3 = RollCallPImpl.this.mBean;
                Intrinsics.checkNotNull(rollCallClassInfoBean3);
                rollCallClassInfoBean3.setSignStatus(1);
                RollCallPImpl.this.scanLeDevice(false);
                obj = ((BasePImpl) RollCallPImpl.this).mView;
                Intrinsics.checkNotNull(obj);
                ((RollCallContract.IView) obj).showSignSuccess();
                rollCallClassInfoBean4 = RollCallPImpl.this.mBean;
                Intrinsics.checkNotNull(rollCallClassInfoBean4);
                if (rollCallClassInfoBean4.getCrcid() > 0) {
                    RollCallPImpl.this.getRankList();
                }
            }
        }), ViewModelKt.getViewModelScope(this));
    }
}
