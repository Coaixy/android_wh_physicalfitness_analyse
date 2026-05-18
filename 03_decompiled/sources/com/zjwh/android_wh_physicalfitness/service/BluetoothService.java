package com.zjwh.android_wh_physicalfitness.service;

import android.app.Service;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothManager;
import android.content.Intent;
import android.os.Binder;
import android.os.Handler;
import android.os.IBinder;
import android.os.PowerManager;
import android.text.TextUtils;
import android.util.ArrayMap;
import cn.fly.tools.utils.DH;
import com.google.gson.reflect.TypeToken;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.huawei.openalliance.ad.constant.br;
import com.igexin.push.config.c;
import com.zjwh.android_wh_physicalfitness.entity.SignInIndexUploadEntity;
import com.zjwh.android_wh_physicalfitness.entity.database.BluetoothDeviceBean;
import com.zjwh.android_wh_physicalfitness.entity.database.BluetoothSignBean;
import com.zjwh.android_wh_physicalfitness.entity.request.BluetoothUploadInfo;
import com.zjwh.android_wh_physicalfitness.entity.request.BluetoothUploadInfoItem;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.net.CommonApiManager;
import com.zjwh.android_wh_physicalfitness.service.BluetoothService;
import com.zjwh.android_wh_physicalfitness.utils.AiJiaMiUtils;
import com.zjwh.android_wh_physicalfitness.utils.BluetoothUtils;
import com.zjwh.android_wh_physicalfitness.utils.GsonUtil;
import com.zjwh.android_wh_physicalfitness.utils.SPUtils;
import com.zjwh.android_wh_physicalfitness.utils.ToastUtil;
import com.zjwh.android_wh_physicalfitness.utils.Utils;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.xutils.DbManager;
import org.xutils.ex.DbException;

@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\u0018\u0000 S2\u00020\u0001:\u0003RSTB\u0005¢\u0006\u0002\u0010\u0002J\b\u00101\u001a\u000202H\u0002J\b\u00103\u001a\u000202H\u0002J\b\u00104\u001a\u000202H\u0002J\b\u00105\u001a\u000202H\u0002J\b\u00106\u001a\u000202H\u0002J\u0012\u00107\u001a\u0004\u0018\u0001082\u0006\u00109\u001a\u00020:H\u0016J\b\u0010;\u001a\u000202H\u0016J\b\u0010<\u001a\u000202H\u0016J \u0010=\u001a\u00020\u00162\u0006\u00109\u001a\u00020:2\u0006\u0010>\u001a\u00020\u00162\u0006\u0010?\u001a\u00020\u0016H\u0016J\u0010\u0010@\u001a\u00020\u00042\u0006\u00109\u001a\u00020:H\u0016J\u0010\u0010A\u001a\u0002022\b\u0010B\u001a\u0004\u0018\u00010\u0011J\b\u0010C\u001a\u000202H\u0002J\u000e\u0010D\u001a\u0002022\u0006\u0010E\u001a\u00020\u0004J\u000e\u0010F\u001a\u0002022\u0006\u0010G\u001a\u00020\rJ\u000e\u0010H\u001a\u0002022\u0006\u0010I\u001a\u00020\rJ\u000e\u0010J\u001a\u0002022\u0006\u0010K\u001a\u00020\rJ\u0006\u0010L\u001a\u000202J\u0006\u0010M\u001a\u000202J\b\u0010N\u001a\u000202H\u0002J \u0010N\u001a\u0002022\u0006\u0010O\u001a\u00020\r2\u0006\u0010P\u001a\u00020\r2\u0006\u0010Q\u001a\u00020\u0004H\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0003\u0010\u0005\"\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\u0005\"\u0004\b\t\u0010\u0007R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010 \u001a\u0004\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00150&X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020(X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010)\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u0014\u0010.\u001a\b\u0018\u00010/R\u000200X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006U"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/service/BluetoothService;", "Landroid/app/Service;", "()V", "isNeedSaveDeviceInfo", "", "()Z", "setNeedSaveDeviceInfo", "(Z)V", "isRangeIn", "setRangeIn", "mBean", "Lcom/zjwh/android_wh_physicalfitness/entity/database/BluetoothSignBean;", "mBindTotalTime", "", "mBlueManager", "Lcom/zjwh/android_wh_physicalfitness/utils/BluetoothUtils;", "mCallback", "Lcom/zjwh/android_wh_physicalfitness/service/BluetoothService$MyCallback;", "mCurrentTimestamp", "mDeviceInfo", "Landroid/util/ArrayMap;", "", "", "mEndTimestamp", "mHandleTime", "mHandler", "Landroid/os/Handler;", "mHasBinded", "mLeScanCallback", "Lcom/zjwh/android_wh_physicalfitness/utils/BluetoothUtils$LeScanCallback;", "mNormalRecord", "mNormalRecordTime", "mRunnable", "Ljava/lang/Runnable;", "mSaveTotalTime", "mScanning", "mServiceFirst", "macs", "", "scope", "Lkotlinx/coroutines/CoroutineScope;", "uploadStartTime", "getUploadStartTime", "()J", "setUploadStartTime", "(J)V", "wakeLock", "Landroid/os/PowerManager$WakeLock;", "Landroid/os/PowerManager;", "acquireWakeLock", "", "autoSignOut", "getDeviceInfo", "handleDeviceData", "initBluetooth", "onBind", "Landroid/os/IBinder;", CommonCode.Resolution.HAS_RESOLUTION_FROM_APK, "Landroid/content/Intent;", "onCreate", "onDestroy", "onStartCommand", br.f.z, "startId", "onUnbind", "registerCallback", br.f.L, "releaseWakeLock", "scanLeDevice", "enable", "setCurrentTimestamp", "currentTimestamp", "setEndTimestamp", "endTimestamp", "startSaveDeviceInfo", "recordId", "startValidRecord", "unRegisterCallback", "uploadData", "startTime", br.f.h, "isAutoSignOut", "BluetoothBinder", "Companion", "MyCallback", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBluetoothService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BluetoothService.kt\ncom/zjwh/android_wh_physicalfitness/service/BluetoothService\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,410:1\n1#2:411\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class BluetoothService extends Service {

    @NotNull
    public static final String BLUETOOTH_SIGN_DEVICE = "bluetooth_sign_device";
    private boolean isNeedSaveDeviceInfo;
    private boolean isRangeIn;

    @Nullable
    private BluetoothSignBean mBean;
    private long mBindTotalTime;

    @Nullable
    private BluetoothUtils mBlueManager;

    @Nullable
    private MyCallback mCallback;
    private long mCurrentTimestamp;

    @Nullable
    private ArrayMap<String, Integer> mDeviceInfo;
    private long mEndTimestamp;
    private long mHandleTime;
    private boolean mHasBinded;
    private boolean mNormalRecord;
    private long mNormalRecordTime;
    private long mSaveTotalTime;
    private boolean mScanning;
    private long uploadStartTime;

    @Nullable
    private PowerManager.WakeLock wakeLock;

    @Nullable
    private Handler mHandler = new Handler();

    @NotNull
    private final List<String> macs = new ArrayList();
    private boolean mServiceFirst = true;

    @NotNull
    private final CoroutineScope scope = CoroutineScopeKt.CoroutineScope(Dispatchers.getIO());

    @Nullable
    private Runnable mRunnable = new Runnable() { // from class: com.zjwh.android_wh_physicalfitness.service.BluetoothService$mRunnable$1
        /* JADX WARN: Code restructure failed: missing block: B:12:0x0054, code lost:
        
            if ((r7 % 10) == 0) goto L15;
         */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void run() {
            /*
                Method dump skipped, instructions count: 302
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.service.BluetoothService$mRunnable$1.run():void");
        }
    };

    @NotNull
    private final BluetoothUtils.LeScanCallback mLeScanCallback = new BluetoothUtils.LeScanCallback() { // from class: i3
        @Override // com.zjwh.android_wh_physicalfitness.utils.BluetoothUtils.LeScanCallback
        public final void onScanResult(BluetoothDevice bluetoothDevice) {
            BluetoothService.mLeScanCallback$lambda$1(BluetoothService.this, bluetoothDevice);
        }
    };

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/service/BluetoothService$BluetoothBinder;", "Landroid/os/Binder;", "(Lcom/zjwh/android_wh_physicalfitness/service/BluetoothService;)V", "service", "Lcom/zjwh/android_wh_physicalfitness/service/BluetoothService;", "getService", "()Lcom/zjwh/android_wh_physicalfitness/service/BluetoothService;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class BluetoothBinder extends Binder {
        public BluetoothBinder() {
        }

        @NotNull
        /* renamed from: getService, reason: from getter */
        public final BluetoothService getThis$0() {
            return BluetoothService.this;
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0005H&J\u0018\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\bH&¨\u0006\r"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/service/BluetoothService$MyCallback;", "", "onAutoSignOut", "", "validTime", "", "onRangeChange", "isIn", "", "onTimeChange", CrashHianalyticsData.TIME, "onValidChange", "uploadSuccess", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface MyCallback {
        void onAutoSignOut(long validTime);

        void onRangeChange(boolean isIn);

        void onTimeChange(long time);

        void onValidChange(long validTime, boolean uploadSuccess);
    }

    private final synchronized void acquireWakeLock() {
        if (this.wakeLock == null) {
            Object systemService = getSystemService("power");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.os.PowerManager");
            PowerManager.WakeLock newWakeLock = ((PowerManager) systemService).newWakeLock(536870913, ":BluetoothService");
            this.wakeLock = newWakeLock;
            if (newWakeLock != null) {
                Intrinsics.checkNotNull(newWakeLock);
                newWakeLock.acquire(3600000L);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void autoSignOut() throws DbException {
        long j;
        if (this.isNeedSaveDeviceInfo) {
            this.isNeedSaveDeviceInfo = false;
            BluetoothSignBean bluetoothSignBean = this.mBean;
            Intrinsics.checkNotNull(bluetoothSignBean);
            uploadData(bluetoothSignBean.getLastUploadTime(), (this.mBindTotalTime * 1000) + this.mCurrentTimestamp, true);
            return;
        }
        MyCallback myCallback = this.mCallback;
        if (myCallback != null) {
            Intrinsics.checkNotNull(myCallback);
            BluetoothSignBean bluetoothSignBean2 = this.mBean;
            if (bluetoothSignBean2 != null) {
                Intrinsics.checkNotNull(bluetoothSignBean2);
                j = bluetoothSignBean2.getValidTime();
            } else {
                j = 0;
            }
            myCallback.onAutoSignOut(j);
        }
    }

    private final void getDeviceInfo() {
        if (this.mDeviceInfo == null) {
            try {
                Object param = SPUtils.getParam(BLUETOOTH_SIGN_DEVICE, "");
                Intrinsics.checkNotNull(param, "null cannot be cast to non-null type kotlin.String");
                String str = (String) param;
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                this.mDeviceInfo = !TextUtils.isEmpty(str) ? (ArrayMap) GsonUtil.getInstance().fromJson(AiJiaMiUtils.decryptFromBase64(str), new TypeToken<ArrayMap<String, Integer>>() { // from class: com.zjwh.android_wh_physicalfitness.service.BluetoothService$getDeviceInfo$1
                }.getType()) : new ArrayMap<>();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:19:0x009e A[Catch: all -> 0x0090, TRY_LEAVE, TryCatch #0 {all -> 0x0090, blocks: (B:3:0x0001, B:5:0x0005, B:6:0x0010, B:8:0x0016, B:9:0x002e, B:11:0x0034, B:14:0x0064, B:16:0x0068, B:17:0x0093, B:19:0x009e), top: B:2:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void handleDeviceData() throws org.xutils.ex.DbException {
        /*
            r12 = this;
            monitor-enter(r12)
            android.util.ArrayMap<java.lang.String, java.lang.Integer> r0 = r12.mDeviceInfo     // Catch: java.lang.Throwable -> L90
            if (r0 == 0) goto L92
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)     // Catch: java.lang.Throwable -> L90
            java.util.Set r0 = r0.entrySet()     // Catch: java.lang.Throwable -> L90
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L90
        L10:
            boolean r1 = r0.hasNext()     // Catch: java.lang.Throwable -> L90
            if (r1 == 0) goto L92
            java.lang.Object r1 = r0.next()     // Catch: java.lang.Throwable -> L90
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1     // Catch: java.lang.Throwable -> L90
            java.lang.Object r2 = r1.getKey()     // Catch: java.lang.Throwable -> L90
            java.lang.String r2 = (java.lang.String) r2     // Catch: java.lang.Throwable -> L90
            java.lang.Object r1 = r1.getValue()     // Catch: java.lang.Throwable -> L90
            java.lang.Integer r1 = (java.lang.Integer) r1     // Catch: java.lang.Throwable -> L90
            java.util.List<java.lang.String> r3 = r12.macs     // Catch: java.lang.Throwable -> L90
            java.util.Iterator r3 = r3.iterator()     // Catch: java.lang.Throwable -> L90
        L2e:
            boolean r4 = r3.hasNext()     // Catch: java.lang.Throwable -> L90
            if (r4 == 0) goto L10
            java.lang.Object r4 = r3.next()     // Catch: java.lang.Throwable -> L90
            java.lang.String r4 = (java.lang.String) r4     // Catch: java.lang.Throwable -> L90
            r5 = 1
            boolean r6 = kotlin.text.StringsKt.equals(r4, r2, r5)     // Catch: java.lang.Throwable -> L90
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L90
            r7.<init>()     // Catch: java.lang.Throwable -> L90
            r7.append(r4)     // Catch: java.lang.Throwable -> L90
            java.lang.String r8 = " "
            r7.append(r8)     // Catch: java.lang.Throwable -> L90
            r7.append(r2)     // Catch: java.lang.Throwable -> L90
            java.lang.String r8 = " "
            r7.append(r8)     // Catch: java.lang.Throwable -> L90
            r7.append(r6)     // Catch: java.lang.Throwable -> L90
            java.lang.String r6 = r7.toString()     // Catch: java.lang.Throwable -> L90
            com.zjwh.android_wh_physicalfitness.utils.AppExtendKt.log(r6)     // Catch: java.lang.Throwable -> L90
            boolean r4 = kotlin.text.StringsKt.equals(r4, r2, r5)     // Catch: java.lang.Throwable -> L90
            if (r4 == 0) goto L2e
            boolean r0 = r12.isNeedSaveDeviceInfo     // Catch: java.lang.Throwable -> L90
            if (r0 == 0) goto L93
            com.zjwh.android_wh_physicalfitness.entity.database.BluetoothDeviceBean r0 = new com.zjwh.android_wh_physicalfitness.entity.database.BluetoothDeviceBean     // Catch: java.lang.Throwable -> L90
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)     // Catch: java.lang.Throwable -> L90
            int r7 = r1.intValue()     // Catch: java.lang.Throwable -> L90
            long r1 = r12.mCurrentTimestamp     // Catch: java.lang.Throwable -> L90
            long r3 = r12.mBindTotalTime     // Catch: java.lang.Throwable -> L90
            r6 = 1000(0x3e8, float:1.401E-42)
            long r8 = (long) r6     // Catch: java.lang.Throwable -> L90
            long r3 = r3 * r8
            long r8 = r1 + r3
            com.zjwh.android_wh_physicalfitness.entity.database.BluetoothSignBean r1 = r12.mBean     // Catch: java.lang.Throwable -> L90
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)     // Catch: java.lang.Throwable -> L90
            long r10 = r1.getRecordId()     // Catch: java.lang.Throwable -> L90
            r6 = r0
            r6.<init>(r7, r8, r10)     // Catch: java.lang.Throwable -> L90
            org.xutils.DbManager r1 = com.zjwh.android_wh_physicalfitness.utils.Utils.getDb()     // Catch: java.lang.Throwable -> L90
            r1.saveBindingId(r0)     // Catch: java.lang.Throwable -> L90
            goto L93
        L90:
            r0 = move-exception
            goto La6
        L92:
            r5 = 0
        L93:
            r12.isRangeIn = r5     // Catch: java.lang.Throwable -> L90
            java.util.List<java.lang.String> r0 = r12.macs     // Catch: java.lang.Throwable -> L90
            r0.clear()     // Catch: java.lang.Throwable -> L90
            com.zjwh.android_wh_physicalfitness.service.BluetoothService$MyCallback r0 = r12.mCallback     // Catch: java.lang.Throwable -> L90
            if (r0 == 0) goto La4
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)     // Catch: java.lang.Throwable -> L90
            r0.onRangeChange(r5)     // Catch: java.lang.Throwable -> L90
        La4:
            monitor-exit(r12)
            return
        La6:
            monitor-exit(r12)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.service.BluetoothService.handleDeviceData():void");
    }

    private final void initBluetooth() {
        Object systemService = getSystemService("bluetooth");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.bluetooth.BluetoothManager");
        BluetoothAdapter adapter = ((BluetoothManager) systemService).getAdapter();
        if (adapter != null) {
            adapter.isEnabled();
        }
        BluetoothUtils bluetoothUtils = new BluetoothUtils(adapter);
        this.mBlueManager = bluetoothUtils;
        Intrinsics.checkNotNull(bluetoothUtils);
        bluetoothUtils.setLeScanCallback(this.mLeScanCallback);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void mLeScanCallback$lambda$1(BluetoothService this$0, BluetoothDevice bluetoothDevice) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (bluetoothDevice != null) {
            List<String> list = this$0.macs;
            String address = bluetoothDevice.getAddress();
            Intrinsics.checkNotNullExpressionValue(address, "getAddress(...)");
            list.add(address);
        }
    }

    private final synchronized void releaseWakeLock() {
        PowerManager.WakeLock wakeLock = this.wakeLock;
        if (wakeLock != null) {
            Intrinsics.checkNotNull(wakeLock);
            if (wakeLock.isHeld()) {
                try {
                    PowerManager.WakeLock wakeLock2 = this.wakeLock;
                    Intrinsics.checkNotNull(wakeLock2);
                    wakeLock2.release();
                } catch (Exception e) {
                    e.printStackTrace();
                }
                this.wakeLock = null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void uploadData() throws DbException {
        long lastUploadTime;
        if (this.mSaveTotalTime != 0) {
            long j = this.mCurrentTimestamp + (this.mBindTotalTime * 1000);
            BluetoothSignBean bluetoothSignBean = this.mBean;
            Intrinsics.checkNotNull(bluetoothSignBean);
            uploadData(bluetoothSignBean.getLastUploadTime(), j, false);
            return;
        }
        BluetoothSignBean bluetoothSignBean2 = this.mBean;
        Intrinsics.checkNotNull(bluetoothSignBean2);
        if (bluetoothSignBean2.getLastUploadTime() == 0) {
            lastUploadTime = this.mCurrentTimestamp + (this.mBindTotalTime * 1000);
        } else {
            BluetoothSignBean bluetoothSignBean3 = this.mBean;
            Intrinsics.checkNotNull(bluetoothSignBean3);
            lastUploadTime = bluetoothSignBean3.getLastUploadTime();
        }
        this.uploadStartTime = lastUploadTime;
        BluetoothSignBean bluetoothSignBean4 = this.mBean;
        Intrinsics.checkNotNull(bluetoothSignBean4);
        bluetoothSignBean4.setLastUploadTime(this.uploadStartTime);
        Utils.getDb().saveOrUpdate(this.mBean);
    }

    public final long getUploadStartTime() {
        return this.uploadStartTime;
    }

    /* renamed from: isNeedSaveDeviceInfo, reason: from getter */
    public final boolean getIsNeedSaveDeviceInfo() {
        return this.isNeedSaveDeviceInfo;
    }

    /* renamed from: isRangeIn, reason: from getter */
    public final boolean getIsRangeIn() {
        return this.isRangeIn;
    }

    @Override // android.app.Service
    @Nullable
    public IBinder onBind(@NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        Runnable runnable = this.mRunnable;
        Intrinsics.checkNotNull(runnable);
        runnable.run();
        return new BluetoothBinder();
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        acquireWakeLock();
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        Handler handler = this.mHandler;
        if (handler != null && this.mRunnable != null) {
            Intrinsics.checkNotNull(handler);
            Runnable runnable = this.mRunnable;
            Intrinsics.checkNotNull(runnable);
            handler.removeCallbacks(runnable);
            Handler handler2 = this.mHandler;
            Intrinsics.checkNotNull(handler2);
            handler2.removeCallbacksAndMessages(null);
            this.mHandler = null;
            this.mRunnable = null;
        }
        SPUtils.setParam(BLUETOOTH_SIGN_DEVICE, "");
        scanLeDevice(false);
    }

    @Override // android.app.Service
    public int onStartCommand(@NotNull Intent intent, int flags, int startId) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (!this.mServiceFirst) {
            return 1;
        }
        this.mServiceFirst = false;
        initBluetooth();
        return 1;
    }

    @Override // android.app.Service
    public boolean onUnbind(@NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        releaseWakeLock();
        return super.onUnbind(intent);
    }

    public final void registerCallback(@Nullable MyCallback callback) {
        this.mCallback = callback;
    }

    public final void scanLeDevice(boolean enable) {
        BluetoothUtils bluetoothUtils = this.mBlueManager;
        if (bluetoothUtils == null) {
            return;
        }
        if (!enable) {
            this.mScanning = false;
            Intrinsics.checkNotNull(bluetoothUtils);
            bluetoothUtils.stopScan();
            return;
        }
        getDeviceInfo();
        this.mScanning = true;
        this.isRangeIn = false;
        BluetoothUtils bluetoothUtils2 = this.mBlueManager;
        Intrinsics.checkNotNull(bluetoothUtils2);
        bluetoothUtils2.stopScan();
        BluetoothUtils bluetoothUtils3 = this.mBlueManager;
        Intrinsics.checkNotNull(bluetoothUtils3);
        bluetoothUtils3.startScan();
    }

    public final void setCurrentTimestamp(long currentTimestamp) {
        this.mHasBinded = true;
        this.mBindTotalTime = 0L;
        this.mCurrentTimestamp = currentTimestamp;
    }

    public final void setEndTimestamp(long endTimestamp) {
        this.mEndTimestamp = endTimestamp;
    }

    public final void setNeedSaveDeviceInfo(boolean z) {
        this.isNeedSaveDeviceInfo = z;
    }

    public final void setRangeIn(boolean z) {
        this.isRangeIn = z;
    }

    public final void setUploadStartTime(long j) {
        this.uploadStartTime = j;
    }

    public final void startSaveDeviceInfo(long recordId) {
        this.mNormalRecord = false;
        this.mNormalRecordTime = 0L;
        if (this.isNeedSaveDeviceInfo) {
            return;
        }
        this.isNeedSaveDeviceInfo = true;
        try {
            if (this.mBean == null) {
                this.mBean = BluetoothSignBean.getBean(recordId);
            }
        } catch (DbException e) {
            e.printStackTrace();
        }
    }

    public final void startValidRecord() {
        this.mNormalRecord = true;
    }

    public final void unRegisterCallback() {
        this.mCallback = null;
    }

    private final void uploadData(long startTime, final long endTime, final boolean isAutoSignOut) throws DbException {
        final long j;
        final long j2;
        long j3;
        ArrayList arrayList = new ArrayList();
        long j4 = endTime - startTime;
        int i = ((int) j4) / DH.GPI_STRATEGY_VALIDITY_3_MINUTE;
        int i2 = 1;
        if (j4 <= c.g) {
            i = 1;
        } else if (isAutoSignOut) {
            i++;
        }
        BluetoothSignBean bluetoothSignBean = this.mBean;
        Intrinsics.checkNotNull(bluetoothSignBean);
        long validTime = bluetoothSignBean.getValidTime();
        if (1 <= i) {
            long j5 = startTime;
            while (true) {
                long j6 = startTime + (i2 * DH.GPI_STRATEGY_VALIDITY_3_MINUTE);
                j3 = j6 >= endTime ? endTime : j6;
                BluetoothSignBean bluetoothSignBean2 = this.mBean;
                Intrinsics.checkNotNull(bluetoothSignBean2);
                List<BluetoothDeviceBean> list = BluetoothDeviceBean.getList(j5, j3, bluetoothSignBean2.getRecordId());
                BluetoothSignBean bluetoothSignBean3 = this.mBean;
                Intrinsics.checkNotNull(bluetoothSignBean3);
                arrayList.add(new BluetoothUploadInfoItem(j3, j5, bluetoothSignBean3.getRecordId(), Utils.getUUID(), list));
                if (list != null && list.size() > 0) {
                    validTime += 3;
                }
                if (i2 == i) {
                    break;
                }
                i2++;
                j5 = j3;
            }
            j = validTime;
            j2 = j3;
        } else {
            j = validTime;
            j2 = startTime;
        }
        CommonApiManager commonApiManager = CommonApiManager.INSTANCE;
        String json = GsonUtil.getInstance().toJson(new BluetoothUploadInfo(arrayList));
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        FlowKt.launchIn(commonApiManager.getSignInIndexUpload(json, new HttpCallback<SignInIndexUploadEntity>() { // from class: com.zjwh.android_wh_physicalfitness.service.BluetoothService$uploadData$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
                BluetoothService.MyCallback myCallback;
                BluetoothService.MyCallback myCallback2;
                ToastUtil toastUtil = ToastUtil.INSTANCE;
                if (message == null) {
                    message = "上传失败";
                }
                toastUtil.show(message);
                myCallback = BluetoothService.this.mCallback;
                if (myCallback != null) {
                    myCallback2 = BluetoothService.this.mCallback;
                    Intrinsics.checkNotNull(myCallback2);
                    myCallback2.onValidChange(j, false);
                }
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                HttpCallback.DefaultImpls.onFinished(this);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable SignInIndexUploadEntity result) {
                BluetoothSignBean bluetoothSignBean4;
                BluetoothSignBean bluetoothSignBean5;
                BluetoothSignBean bluetoothSignBean6;
                BluetoothService.MyCallback myCallback;
                BluetoothSignBean bluetoothSignBean7;
                BluetoothService.MyCallback myCallback2;
                BluetoothService.MyCallback myCallback3;
                BluetoothSignBean bluetoothSignBean8;
                BluetoothService.MyCallback myCallback4;
                try {
                    bluetoothSignBean4 = BluetoothService.this.mBean;
                    Intrinsics.checkNotNull(bluetoothSignBean4);
                    bluetoothSignBean4.setValidTime(j);
                    bluetoothSignBean5 = BluetoothService.this.mBean;
                    Intrinsics.checkNotNull(bluetoothSignBean5);
                    bluetoothSignBean5.setLastUploadTime(j2);
                    DbManager db = Utils.getDb();
                    bluetoothSignBean6 = BluetoothService.this.mBean;
                    db.saveOrUpdate(bluetoothSignBean6);
                    BluetoothService.this.setUploadStartTime(endTime);
                    myCallback = BluetoothService.this.mCallback;
                    if (myCallback != null) {
                        myCallback4 = BluetoothService.this.mCallback;
                        Intrinsics.checkNotNull(myCallback4);
                        myCallback4.onValidChange(j, true);
                    }
                    long j7 = endTime;
                    bluetoothSignBean7 = BluetoothService.this.mBean;
                    Intrinsics.checkNotNull(bluetoothSignBean7);
                    BluetoothDeviceBean.cleanOldData(j7, bluetoothSignBean7.getRecordId());
                    if ((Intrinsics.areEqual(result != null ? result.isFinished() : null, Boolean.TRUE) || isAutoSignOut) && BluetoothService.this.getIsNeedSaveDeviceInfo()) {
                        BluetoothService.this.setNeedSaveDeviceInfo(false);
                        BluetoothService.this.scanLeDevice(false);
                        myCallback2 = BluetoothService.this.mCallback;
                        if (myCallback2 != null) {
                            myCallback3 = BluetoothService.this.mCallback;
                            Intrinsics.checkNotNull(myCallback3);
                            bluetoothSignBean8 = BluetoothService.this.mBean;
                            Intrinsics.checkNotNull(bluetoothSignBean8);
                            myCallback3.onAutoSignOut(bluetoothSignBean8.getValidTime());
                        }
                    }
                } catch (JSONException e) {
                    e.printStackTrace();
                } catch (DbException e2) {
                    e2.printStackTrace();
                }
            }
        }), this.scope);
    }
}
