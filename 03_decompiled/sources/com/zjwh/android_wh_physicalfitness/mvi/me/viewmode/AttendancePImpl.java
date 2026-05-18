package com.zjwh.android_wh_physicalfitness.mvi.me.viewmode;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.text.TextUtils;
import androidx.collection.ArrayMap;
import androidx.lifecycle.ViewModelKt;
import cn.fly.tools.utils.DH;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.openalliance.ad.constant.br;
import com.igexin.push.config.c;
import com.tencent.open.SocialOperation;
import com.umeng.analytics.MobclickAgent;
import com.zjwh.android_wh_physicalfitness.application.MyApplication;
import com.zjwh.android_wh_physicalfitness.common.BasePImpl;
import com.zjwh.android_wh_physicalfitness.entity.BSignBean;
import com.zjwh.android_wh_physicalfitness.entity.SignInBean;
import com.zjwh.android_wh_physicalfitness.entity.SignInIndexInfoBean;
import com.zjwh.android_wh_physicalfitness.entity.SignInIndexUploadEntity;
import com.zjwh.android_wh_physicalfitness.entity.database.BluetoothDeviceBean;
import com.zjwh.android_wh_physicalfitness.entity.database.BluetoothSignBean;
import com.zjwh.android_wh_physicalfitness.entity.database.UserInfo;
import com.zjwh.android_wh_physicalfitness.entity.request.BluetoothUploadInfo;
import com.zjwh.android_wh_physicalfitness.entity.request.BluetoothUploadInfoItem;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.AttendanceContract;
import com.zjwh.android_wh_physicalfitness.net.CommonApiManager;
import com.zjwh.android_wh_physicalfitness.service.BluetoothService;
import com.zjwh.android_wh_physicalfitness.utils.GsonUtil;
import com.zjwh.android_wh_physicalfitness.utils.SPUtils;
import com.zjwh.android_wh_physicalfitness.utils.SignCode;
import com.zjwh.android_wh_physicalfitness.utils.ToastUtil;
import com.zjwh.android_wh_physicalfitness.utils.UserManager;
import com.zjwh.android_wh_physicalfitness.utils.Utils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;
import org.xutils.ex.DbException;

@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0015\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00012\u00020\u00032\u00020\u0004B\u0017\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010 \u001a\u00020!H\u0016J\b\u0010\"\u001a\u00020!H\u0002J\u0010\u0010#\u001a\u00020!2\u0006\u0010$\u001a\u00020\u0007H\u0016J\u0010\u0010%\u001a\u00020!2\u0006\u0010$\u001a\u00020\u0007H\u0016J\b\u0010&\u001a\u00020!H\u0016J\u0010\u0010'\u001a\u00020!2\u0006\u0010(\u001a\u00020)H\u0002J\u0010\u0010*\u001a\u00020!2\u0006\u0010+\u001a\u00020\u0014H\u0016J\b\u0010,\u001a\u00020!H\u0016J\u0010\u0010-\u001a\u00020!2\u0006\u0010.\u001a\u00020\nH\u0016J\b\u0010/\u001a\u00020!H\u0016J\u0010\u00100\u001a\u00020!2\u0006\u00101\u001a\u00020\u0014H\u0016J\u0018\u00102\u001a\u00020!2\u0006\u0010+\u001a\u00020\u00142\u0006\u00103\u001a\u00020\nH\u0016J\b\u00104\u001a\u00020\nH\u0016J\u0010\u00105\u001a\u00020!2\u0006\u0010$\u001a\u00020\u0007H\u0016J\u0010\u00106\u001a\u00020!2\u0006\u0010$\u001a\u00020\u0007H\u0016J\u0010\u00107\u001a\u00020!2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\b\u00108\u001a\u00020!H\u0002J\b\u00109\u001a\u00020!H\u0002J \u0010:\u001a\u00020!2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010;\u001a\u00020\u00142\u0006\u0010<\u001a\u00020\u0014H\u0002J\u0010\u0010=\u001a\u00020!2\u0006\u0010(\u001a\u00020)H\u0002R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\nX\u0082D¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006>"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/me/viewmode/AttendancePImpl;", "Lcom/zjwh/android_wh_physicalfitness/common/BasePImpl;", "Lcom/zjwh/android_wh_physicalfitness/mvi/me/viewmode/AttendanceContract$IView;", "Lcom/zjwh/android_wh_physicalfitness/mvi/me/viewmode/AttendanceContract$IPresenter;", "Lcom/zjwh/android_wh_physicalfitness/service/BluetoothService$MyCallback;", "view", "context", "Landroid/content/Context;", "(Lcom/zjwh/android_wh_physicalfitness/mvi/me/viewmode/AttendanceContract$IView;Landroid/content/Context;)V", "isAutoOut", "", "isBluetoothOpen", "isSignOut", "isSignOutFailed", "isSigning", "isStartService", "mBean", "Lcom/zjwh/android_wh_physicalfitness/entity/SignInIndexInfoBean;", "mContext", "mCurrentTimestamp", "", "mIsServiceBind", "mLocationConn", "Landroid/content/ServiceConnection;", "mNeedWatch", "mRecordId", "mService", "Lcom/zjwh/android_wh_physicalfitness/service/BluetoothService;", "mSignOutTime", "mSignTime", "mUIValidTime", "mValidTime", "bluetoothStateChange", "", "checkBluetooth", "checkSignOut", "weakReference", "getData", "getPermissionUtils", "normalSignHandle", "signInBean", "Lcom/zjwh/android_wh_physicalfitness/entity/SignInBean;", "onAutoSignOut", "validTime", "onDestroy", "onRangeChange", "isIn", "onResume", "onTimeChange", CrashHianalyticsData.TIME, "onValidChange", "uploadSuccess", "overStartTime", "sign", "signOut", "signOutRequest", "startScan", "unBindService", "uploadData", "startTime", br.f.h, "watchSignHandle", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class AttendancePImpl extends BasePImpl<AttendanceContract.IView> implements AttendanceContract.IPresenter, BluetoothService.MyCallback {
    private boolean isAutoOut;
    private boolean isBluetoothOpen;
    private boolean isSignOut;
    private boolean isSignOutFailed;
    private boolean isSigning;
    private final boolean isStartService;

    @Nullable
    private SignInIndexInfoBean mBean;

    @NotNull
    private final Context mContext;
    private long mCurrentTimestamp;
    private boolean mIsServiceBind;

    @NotNull
    private final ServiceConnection mLocationConn;
    private boolean mNeedWatch;
    private long mRecordId;

    @Nullable
    private BluetoothService mService;
    private long mSignOutTime;
    private long mSignTime;
    private long mUIValidTime;
    private long mValidTime;

    /* JADX WARN: Multi-variable type inference failed */
    public AttendancePImpl(@Nullable AttendanceContract.IView iView, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.mLocationConn = new ServiceConnection() { // from class: com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.AttendancePImpl$mLocationConn$1
            @Override // android.content.ServiceConnection
            public void onServiceConnected(@NotNull ComponentName name, @NotNull IBinder service) {
                Object obj;
                BluetoothService bluetoothService;
                SignInIndexInfoBean signInIndexInfoBean;
                SignInIndexInfoBean signInIndexInfoBean2;
                SignInIndexInfoBean signInIndexInfoBean3;
                SignInIndexInfoBean signInIndexInfoBean4;
                boolean z;
                BluetoothService bluetoothService2;
                BluetoothService bluetoothService3;
                SignInIndexInfoBean signInIndexInfoBean5;
                Intrinsics.checkNotNullParameter(name, "name");
                Intrinsics.checkNotNullParameter(service, "service");
                if (!(service instanceof BluetoothService.BluetoothBinder)) {
                    MobclickAgent.reportError(MyApplication.INSTANCE.getMInstance(), "服务异常，无法进行蓝牙考勤！" + service.getClass());
                    obj = ((BasePImpl) AttendancePImpl.this).mView;
                    Intrinsics.checkNotNull(obj);
                    ((AttendanceContract.IView) obj).showSupportError();
                    return;
                }
                AttendancePImpl.this.mService = ((BluetoothService.BluetoothBinder) service).getThis$0();
                bluetoothService = AttendancePImpl.this.mService;
                if (bluetoothService != null) {
                    bluetoothService.registerCallback(AttendancePImpl.this);
                }
                signInIndexInfoBean = AttendancePImpl.this.mBean;
                if (signInIndexInfoBean != null) {
                    signInIndexInfoBean2 = AttendancePImpl.this.mBean;
                    Intrinsics.checkNotNull(signInIndexInfoBean2);
                    if (signInIndexInfoBean2.getSignin() != null) {
                        signInIndexInfoBean3 = AttendancePImpl.this.mBean;
                        Intrinsics.checkNotNull(signInIndexInfoBean3);
                        if (signInIndexInfoBean3.getSignin().getSigninTime() > 0) {
                            signInIndexInfoBean4 = AttendancePImpl.this.mBean;
                            Intrinsics.checkNotNull(signInIndexInfoBean4);
                            if (signInIndexInfoBean4.getSignin().getSignoutTime() == 0) {
                                z = AttendancePImpl.this.mNeedWatch;
                                if (z) {
                                    bluetoothService3 = AttendancePImpl.this.mService;
                                    if (bluetoothService3 != null) {
                                        signInIndexInfoBean5 = AttendancePImpl.this.mBean;
                                        Intrinsics.checkNotNull(signInIndexInfoBean5);
                                        bluetoothService3.startSaveDeviceInfo(signInIndexInfoBean5.getSignin().getRecordId());
                                    }
                                } else {
                                    bluetoothService2 = AttendancePImpl.this.mService;
                                    if (bluetoothService2 != null) {
                                        bluetoothService2.startValidRecord();
                                    }
                                }
                            }
                        }
                    }
                }
                AttendancePImpl.this.startScan();
                AttendancePImpl.this.mIsServiceBind = true;
            }

            @Override // android.content.ServiceConnection
            public void onServiceDisconnected(@NotNull ComponentName name) {
                BluetoothService bluetoothService;
                BluetoothService bluetoothService2;
                Intrinsics.checkNotNullParameter(name, "name");
                bluetoothService = AttendancePImpl.this.mService;
                if (bluetoothService != null) {
                    bluetoothService2 = AttendancePImpl.this.mService;
                    Intrinsics.checkNotNull(bluetoothService2);
                    bluetoothService2.unRegisterCallback();
                }
                AttendancePImpl.this.mService = null;
            }
        };
        this.mView = iView;
        this.mContext = context;
    }

    private final void checkBluetooth() {
        Object systemService = this.mContext.getSystemService("bluetooth");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.bluetooth.BluetoothManager");
        BluetoothAdapter adapter = ((BluetoothManager) systemService).getAdapter();
        if (adapter != null && adapter.isEnabled()) {
            this.isBluetoothOpen = true;
            return;
        }
        this.isBluetoothOpen = false;
        T t = this.mView;
        Intrinsics.checkNotNull(t);
        ((AttendanceContract.IView) t).showBluetoothError(adapter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0095  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void normalSignHandle(com.zjwh.android_wh_physicalfitness.entity.SignInBean r19) {
        /*
            r18 = this;
            r0 = r18
            long r1 = r19.getSigninTime()
            r3 = 0
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            r2 = 0
            r5 = 1
            if (r1 != 0) goto L4f
            T r1 = r0.mView
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            r6 = r1
            com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.AttendanceContract$IView r6 = (com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.AttendanceContract.IView) r6
            long r7 = r19.getStartTime()
            long r9 = r19.getEndTime()
            com.zjwh.android_wh_physicalfitness.entity.SignInIndexInfoBean r1 = r0.mBean
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            long r11 = r1.getCurrentTime()
            com.zjwh.android_wh_physicalfitness.entity.SignInIndexInfoBean r1 = r0.mBean
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            long r13 = r1.getCurrentTime()
            long r15 = r19.getEndTime()
            long r13 = r13 - r15
            int r1 = (r13 > r3 ? 1 : (r13 == r3 ? 0 : -1))
            if (r1 <= 0) goto L3b
            r13 = r5
            goto L3c
        L3b:
            r13 = r2
        L3c:
            boolean r14 = r18.overStartTime()
            r6.showUnSignInView(r7, r9, r11, r13, r14)
            T r1 = r0.mView
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.AttendanceContract$IView r1 = (com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.AttendanceContract.IView) r1
            r1.setIsStartService(r5)
            goto Ld9
        L4f:
            long r6 = r19.getSignoutTime()
            int r1 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r1 != 0) goto La6
            com.zjwh.android_wh_physicalfitness.entity.SignInIndexInfoBean r1 = r0.mBean
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            long r3 = r1.getCurrentTime()
            long r6 = r19.getEndTime()
            int r1 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
            if (r1 >= 0) goto La6
            T r1 = r0.mView
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            r6 = r1
            com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.AttendanceContract$IView r6 = (com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.AttendanceContract.IView) r6
            com.zjwh.android_wh_physicalfitness.service.BluetoothService r1 = r0.mService
            if (r1 == 0) goto L7f
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            boolean r1 = r1.getIsRangeIn()
            if (r1 == 0) goto L7f
            r7 = r5
            goto L80
        L7f:
            r7 = r2
        L80:
            long r8 = r19.getStartTime()
            long r10 = r19.getEndTime()
            long r12 = r19.getSigninTime()
            long r14 = r0.mValidTime
            r6.showSignInNotOutView(r7, r8, r10, r12, r14)
            com.zjwh.android_wh_physicalfitness.service.BluetoothService r1 = r0.mService
            if (r1 == 0) goto L9b
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            r1.startValidRecord()
        L9b:
            T r1 = r0.mView
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.AttendanceContract$IView r1 = (com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.AttendanceContract.IView) r1
            r1.setIsStartService(r5)
            goto Ld9
        La6:
            T r1 = r0.mView
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            r6 = r1
            com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.AttendanceContract$IView r6 = (com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.AttendanceContract.IView) r6
            long r7 = r19.getStartTime()
            long r9 = r19.getEndTime()
            long r11 = r19.getSigninTime()
            long r13 = r19.getSignoutTime()
            long r3 = r0.mValidTime
            int r1 = r19.getSignStatus()
            if (r1 != r5) goto Lc9
            r17 = r5
            goto Lcb
        Lc9:
            r17 = r2
        Lcb:
            r15 = r3
            r6.showSignOutView(r7, r9, r11, r13, r15, r17)
            T r1 = r0.mView
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.AttendanceContract$IView r1 = (com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.AttendanceContract.IView) r1
            r1.setIsStartService(r2)
        Ld9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.AttendancePImpl.normalSignHandle(com.zjwh.android_wh_physicalfitness.entity.SignInBean):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void signOutRequest(Context context) {
        if (!this.mNeedWatch) {
            T t = this.mView;
            Intrinsics.checkNotNull(t);
            ((AttendanceContract.IView) t).showLoadingDialog();
            this.mSignOutTime = this.mCurrentTimestamp;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("recordId", this.mRecordId);
            jSONObject.put("signoutTime", this.mSignOutTime);
            jSONObject.put("validTime", this.mValidTime);
            CommonApiManager commonApiManager = CommonApiManager.INSTANCE;
            String jSONObject2 = jSONObject.toString();
            Intrinsics.checkNotNullExpressionValue(jSONObject2, "toString(...)");
            FlowKt.launchIn(commonApiManager.getSignInIndexSignOut(jSONObject2, new HttpCallback<String>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.AttendancePImpl$signOutRequest$1
                @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
                public void onError(int code, @Nullable String message, @Nullable String data) {
                    AttendancePImpl.this.isSignOutFailed = true;
                }

                @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
                public void onFinished() {
                    Object obj;
                    obj = ((BasePImpl) AttendancePImpl.this).mView;
                    Intrinsics.checkNotNull(obj);
                    ((AttendanceContract.IView) obj).dismissLoadingDialog();
                    AttendancePImpl.this.isSignOut = false;
                }

                @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
                public void onSuccess(@Nullable String result) {
                    SignInIndexInfoBean signInIndexInfoBean;
                    Object obj;
                    long j;
                    long j2;
                    long j3;
                    long j4;
                    boolean z;
                    signInIndexInfoBean = AttendancePImpl.this.mBean;
                    Intrinsics.checkNotNull(signInIndexInfoBean);
                    SignInBean signin = signInIndexInfoBean.getSignin();
                    obj = ((BasePImpl) AttendancePImpl.this).mView;
                    Intrinsics.checkNotNull(obj);
                    AttendanceContract.IView iView = (AttendanceContract.IView) obj;
                    long startTime = signin.getStartTime();
                    long endTime = signin.getEndTime();
                    j = AttendancePImpl.this.mSignTime;
                    j2 = AttendancePImpl.this.mSignOutTime;
                    j3 = AttendancePImpl.this.mValidTime;
                    j4 = AttendancePImpl.this.mValidTime;
                    iView.showSignOutView(startTime, endTime, j, j2, j3, j4 >= ((long) signin.getMinDuration()));
                    z = AttendancePImpl.this.mNeedWatch;
                    if (z) {
                        return;
                    }
                    AttendancePImpl.this.unBindService();
                }
            }), ViewModelKt.getViewModelScope(this));
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startScan() {
        SignInIndexInfoBean signInIndexInfoBean = this.mBean;
        if (signInIndexInfoBean != null) {
            Intrinsics.checkNotNull(signInIndexInfoBean);
            SignInBean signin = signInIndexInfoBean.getSignin();
            if (!this.isBluetoothOpen || signin == null || this.mService == null || signin.getSignStatus() != 0) {
                return;
            }
            BluetoothService bluetoothService = this.mService;
            Intrinsics.checkNotNull(bluetoothService);
            bluetoothService.scanLeDevice(true);
            BluetoothService bluetoothService2 = this.mService;
            Intrinsics.checkNotNull(bluetoothService2);
            SignInIndexInfoBean signInIndexInfoBean2 = this.mBean;
            Intrinsics.checkNotNull(signInIndexInfoBean2);
            bluetoothService2.setCurrentTimestamp(signInIndexInfoBean2.getCurrentTime());
            BluetoothService bluetoothService3 = this.mService;
            Intrinsics.checkNotNull(bluetoothService3);
            bluetoothService3.setEndTimestamp(signin.getEndTime());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void unBindService() {
        BluetoothService bluetoothService = this.mService;
        if (bluetoothService != null) {
            Intrinsics.checkNotNull(bluetoothService);
            if (!bluetoothService.getIsNeedSaveDeviceInfo()) {
                T t = this.mView;
                Intrinsics.checkNotNull(t);
                ((AttendanceContract.IView) t).stopBluetoothService();
            }
        }
        if (this.mLocationConn == null || !this.mIsServiceBind) {
            return;
        }
        this.mIsServiceBind = false;
        T t2 = this.mView;
        Intrinsics.checkNotNull(t2);
        ((AttendanceContract.IView) t2).unbindBluetoothService(this.mLocationConn);
    }

    private final void uploadData(final Context context, long startTime, final long endTime) throws DbException {
        ArrayList arrayList = new ArrayList();
        long j = endTime - startTime;
        int i = 1;
        int i2 = j > c.g ? (((int) j) / DH.GPI_STRATEGY_VALIDITY_3_MINUTE) + 1 : 1;
        if (1 <= i2) {
            long j2 = startTime;
            while (true) {
                long j3 = startTime + (i * DH.GPI_STRATEGY_VALIDITY_3_MINUTE);
                long j4 = j3 >= endTime ? endTime : j3;
                List<BluetoothDeviceBean> list = BluetoothDeviceBean.getList(j2, j4, this.mRecordId);
                arrayList.add(new BluetoothUploadInfoItem(j4, j2, this.mRecordId, Utils.getUUID(), list));
                if (list != null && list.size() > 0) {
                    this.mValidTime += 3;
                }
                if (i == i2) {
                    break;
                }
                i++;
                j2 = j4;
            }
        }
        CommonApiManager commonApiManager = CommonApiManager.INSTANCE;
        String json = GsonUtil.getInstance().toJson(new BluetoothUploadInfo(arrayList));
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        FlowKt.launchIn(commonApiManager.getSignInIndexUpload(json, new HttpCallback<SignInIndexUploadEntity>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.AttendancePImpl$uploadData$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
                ToastUtil toastUtil = ToastUtil.INSTANCE;
                if (message == null) {
                    message = "上传失败";
                }
                toastUtil.show(message);
                this.isSignOut = false;
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                HttpCallback.DefaultImpls.onFinished(this);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable SignInIndexUploadEntity result) {
                Object obj;
                long j5;
                try {
                    long j6 = endTime;
                    j5 = this.mRecordId;
                    BluetoothDeviceBean.cleanOldData(j6, j5);
                } catch (DbException e) {
                    e.printStackTrace();
                }
                this.signOutRequest(context);
                this.unBindService();
                obj = ((BasePImpl) this).mView;
                Intrinsics.checkNotNull(obj);
                ((AttendanceContract.IView) obj).stopBluetoothService();
            }
        }), ViewModelKt.getViewModelScope(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void watchSignHandle(SignInBean signInBean) throws DbException {
        boolean z;
        BluetoothSignBean bean;
        long j = this.mRecordId;
        if (j > 0 && (bean = BluetoothSignBean.getBean(j)) != null) {
            if (bean.getValidTime() < signInBean.getValidTime()) {
                bean.setValidTime(signInBean.getValidTime());
                Utils.getDb().saveOrUpdate(bean);
            } else {
                long validTime = bean.getValidTime();
                long currentTimeMillis = System.currentTimeMillis();
                long lastUploadTime = bean.getLastUploadTime();
                int i = ((int) (currentTimeMillis - lastUploadTime)) / DH.GPI_STRATEGY_VALIDITY_3_MINUTE;
                List<BluetoothDeviceBean> list = BluetoothDeviceBean.getList(lastUploadTime, currentTimeMillis, bean.getRecordId());
                if (list != null && list.size() > 0) {
                    validTime += i * 3;
                }
                long j2 = this.mUIValidTime;
                if (validTime <= j2) {
                    validTime = j2;
                }
                this.mUIValidTime = validTime;
            }
        }
        if (signInBean.getSigninTime() == 0) {
            T t = this.mView;
            Intrinsics.checkNotNull(t);
            AttendanceContract.IView iView = (AttendanceContract.IView) t;
            long startTime = signInBean.getStartTime();
            long endTime = signInBean.getEndTime();
            SignInIndexInfoBean signInIndexInfoBean = this.mBean;
            Intrinsics.checkNotNull(signInIndexInfoBean);
            long currentTime = signInIndexInfoBean.getCurrentTime();
            SignInIndexInfoBean signInIndexInfoBean2 = this.mBean;
            Intrinsics.checkNotNull(signInIndexInfoBean2);
            iView.showUnSignInView(startTime, endTime, currentTime, signInIndexInfoBean2.getCurrentTime() - signInBean.getEndTime() > 0, overStartTime());
            T t2 = this.mView;
            Intrinsics.checkNotNull(t2);
            ((AttendanceContract.IView) t2).setIsStartService(true);
            return;
        }
        if (signInBean.getSignoutTime() != 0) {
            T t3 = this.mView;
            Intrinsics.checkNotNull(t3);
            ((AttendanceContract.IView) t3).showSignOutView(signInBean.getStartTime(), signInBean.getEndTime(), signInBean.getSigninTime(), signInBean.getSignoutTime(), this.mValidTime, signInBean.getSignStatus() == 1);
            T t4 = this.mView;
            Intrinsics.checkNotNull(t4);
            ((AttendanceContract.IView) t4).setIsStartService(false);
            return;
        }
        if (BluetoothSignBean.getBean(this.mRecordId) == null) {
            BluetoothSignBean bluetoothSignBean = new BluetoothSignBean();
            bluetoothSignBean.setValidTime(signInBean.getValidTime());
            bluetoothSignBean.setRecordId(this.mRecordId);
            Utils.getDb().saveOrUpdate(bluetoothSignBean);
        }
        BluetoothService bluetoothService = this.mService;
        if (bluetoothService != null) {
            Intrinsics.checkNotNull(bluetoothService);
            bluetoothService.startSaveDeviceInfo(this.mRecordId);
        }
        T t5 = this.mView;
        Intrinsics.checkNotNull(t5);
        AttendanceContract.IView iView2 = (AttendanceContract.IView) t5;
        BluetoothService bluetoothService2 = this.mService;
        if (bluetoothService2 != null) {
            Intrinsics.checkNotNull(bluetoothService2);
            if (bluetoothService2.getIsRangeIn()) {
                z = true;
                iView2.showSignInNotOutView(z, signInBean.getStartTime(), signInBean.getEndTime(), signInBean.getSigninTime(), this.mUIValidTime);
                T t6 = this.mView;
                Intrinsics.checkNotNull(t6);
                ((AttendanceContract.IView) t6).setIsStartService(true);
            }
        }
        z = false;
        iView2.showSignInNotOutView(z, signInBean.getStartTime(), signInBean.getEndTime(), signInBean.getSigninTime(), this.mUIValidTime);
        T t62 = this.mView;
        Intrinsics.checkNotNull(t62);
        ((AttendanceContract.IView) t62).setIsStartService(true);
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.AttendanceContract.IPresenter
    public void bluetoothStateChange() {
        this.isBluetoothOpen = true;
        startScan();
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.AttendanceContract.IPresenter
    public void checkSignOut(@NotNull Context weakReference) {
        SignInIndexInfoBean signInIndexInfoBean;
        Intrinsics.checkNotNullParameter(weakReference, "weakReference");
        Context context = (Context) new WeakReference(weakReference).get();
        if (context == null || (signInIndexInfoBean = this.mBean) == null) {
            return;
        }
        Intrinsics.checkNotNull(signInIndexInfoBean);
        SignInBean signin = signInIndexInfoBean.getSignin();
        if (!this.mNeedWatch) {
            this.mUIValidTime = this.mValidTime;
        }
        if (this.mUIValidTime >= signin.getMinDuration()) {
            signOut(context);
            return;
        }
        T t = this.mView;
        Intrinsics.checkNotNull(t);
        ((AttendanceContract.IView) t).showSignOutTipDialog(signin.getMinDuration());
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.AttendanceContract.IPresenter
    public void getData(@NotNull Context weakReference) {
        Intrinsics.checkNotNullParameter(weakReference, "weakReference");
        if (((Context) new WeakReference(weakReference).get()) == null) {
            return;
        }
        FlowKt.launchIn(CommonApiManager.INSTANCE.getSignInIndexInfo(new HttpCallback<SignInIndexInfoBean>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.AttendancePImpl$getData$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
                Object obj;
                if (code == 15002) {
                    obj = ((BasePImpl) AttendancePImpl.this).mView;
                    Intrinsics.checkNotNull(obj);
                    ((AttendanceContract.IView) obj).showNotSignView();
                }
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                Object obj;
                obj = ((BasePImpl) AttendancePImpl.this).mView;
                Intrinsics.checkNotNull(obj);
                ((AttendanceContract.IView) obj).dismissLoadingDialog();
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable SignInIndexInfoBean result) {
                SignInIndexInfoBean signInIndexInfoBean;
                long j;
                Object obj;
                boolean z;
                Object obj2;
                AttendancePImpl.this.mBean = result;
                signInIndexInfoBean = AttendancePImpl.this.mBean;
                if (signInIndexInfoBean != null) {
                    AttendancePImpl attendancePImpl = AttendancePImpl.this;
                    UserInfo userInfo = UserManager.getInstance().getUserInfo();
                    SignInBean signin = signInIndexInfoBean.getSignin();
                    attendancePImpl.mUIValidTime = signin.getValidTime();
                    j = attendancePImpl.mUIValidTime;
                    attendancePImpl.mValidTime = j;
                    attendancePImpl.mSignTime = signin.getSigninTime();
                    attendancePImpl.mRecordId = signin.getRecordId();
                    attendancePImpl.mCurrentTimestamp = signInIndexInfoBean.getCurrentTime();
                    if (userInfo != null) {
                        obj2 = ((BasePImpl) attendancePImpl).mView;
                        Intrinsics.checkNotNull(obj2);
                        ((AttendanceContract.IView) obj2).showHeaderView(userInfo.getIcon(), userInfo.getName(), userInfo.getSex(), signin.getName());
                    }
                    obj = ((BasePImpl) attendancePImpl).mView;
                    Intrinsics.checkNotNull(obj);
                    ((AttendanceContract.IView) obj).showBottomView(signin.getMinDuration());
                    Object param = SPUtils.getParam(BluetoothService.BLUETOOTH_SIGN_DEVICE, "");
                    Intrinsics.checkNotNull(param, "null cannot be cast to non-null type kotlin.String");
                    if (!Intrinsics.areEqual((String) param, signin.getDevice())) {
                        if (TextUtils.isEmpty(signin.getDevice())) {
                            SPUtils.removeParam(BluetoothService.BLUETOOTH_SIGN_DEVICE);
                        } else {
                            SPUtils.setParam(BluetoothService.BLUETOOTH_SIGN_DEVICE, signin.getDevice());
                        }
                    }
                    attendancePImpl.mNeedWatch = signin.getFitAll() == 1;
                    z = attendancePImpl.mNeedWatch;
                    if (z) {
                        Intrinsics.checkNotNull(signin);
                        attendancePImpl.watchSignHandle(signin);
                    } else {
                        Intrinsics.checkNotNull(signin);
                        attendancePImpl.normalSignHandle(signin);
                    }
                }
            }
        }), ViewModelKt.getViewModelScope(this));
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.AttendanceContract.IPresenter
    public void getPermissionUtils() {
        checkBluetooth();
        if (this.mLocationConn != null) {
            T t = this.mView;
            Intrinsics.checkNotNull(t);
            ((AttendanceContract.IView) t).bindBluetoothService(this.mLocationConn);
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.service.BluetoothService.MyCallback
    public void onAutoSignOut(long validTime) {
        SignInIndexInfoBean signInIndexInfoBean = this.mBean;
        if (signInIndexInfoBean == null || this.isAutoOut) {
            return;
        }
        Intrinsics.checkNotNull(signInIndexInfoBean);
        SignInBean signin = signInIndexInfoBean.getSignin();
        this.mSignOutTime = signin.getEndTime();
        if (this.mSignTime > 0) {
            signOutRequest(this.mContext);
        } else {
            T t = this.mView;
            Intrinsics.checkNotNull(t);
            ((AttendanceContract.IView) t).showUnSignInView(signin.getStartTime(), signin.getEndTime(), this.mCurrentTimestamp, true, overStartTime());
        }
        this.isAutoOut = true;
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BasePImpl, com.zjwh.android_wh_physicalfitness.common.IBasePresenter
    public void onDestroy() {
        unBindService();
        BluetoothService bluetoothService = this.mService;
        if (bluetoothService != null) {
            Intrinsics.checkNotNull(bluetoothService);
            bluetoothService.unRegisterCallback();
        }
        super.onDestroy();
    }

    @Override // com.zjwh.android_wh_physicalfitness.service.BluetoothService.MyCallback
    public void onRangeChange(boolean isIn) {
        SignInIndexInfoBean signInIndexInfoBean = this.mBean;
        if (signInIndexInfoBean == null) {
            return;
        }
        Intrinsics.checkNotNull(signInIndexInfoBean);
        SignInBean signin = signInIndexInfoBean.getSignin();
        if (signin == null || this.mCurrentTimestamp - signin.getEndTime() > 0) {
            return;
        }
        boolean z = this.mCurrentTimestamp - signin.getEndTime() > 0;
        T t = this.mView;
        Intrinsics.checkNotNull(t);
        ((AttendanceContract.IView) t).rangeChange(isIn, z);
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.AttendanceContract.IPresenter
    public void onResume() {
        SignInIndexInfoBean signInIndexInfoBean = this.mBean;
        if (signInIndexInfoBean != null) {
            Intrinsics.checkNotNull(signInIndexInfoBean);
            if (signInIndexInfoBean.getSignin() != null) {
                SignInIndexInfoBean signInIndexInfoBean2 = this.mBean;
                Intrinsics.checkNotNull(signInIndexInfoBean2);
                if (signInIndexInfoBean2.getSignin().getSignoutTime() != 0) {
                    return;
                }
            }
            checkBluetooth();
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.service.BluetoothService.MyCallback
    public void onTimeChange(long time) {
        BluetoothService bluetoothService;
        SignInIndexInfoBean signInIndexInfoBean = this.mBean;
        if (signInIndexInfoBean != null) {
            Intrinsics.checkNotNull(signInIndexInfoBean);
            this.mCurrentTimestamp = (1000 * time) + signInIndexInfoBean.getCurrentTime();
            SignInIndexInfoBean signInIndexInfoBean2 = this.mBean;
            Intrinsics.checkNotNull(signInIndexInfoBean2);
            SignInBean signin = signInIndexInfoBean2.getSignin();
            boolean z = signin == null || this.mCurrentTimestamp - signin.getEndTime() > 0;
            if (this.mNeedWatch || !z || signin == null || signin.getSigninTime() <= 0) {
                T t = this.mView;
                Intrinsics.checkNotNull(t);
                ((AttendanceContract.IView) t).showTimeChange(this.mCurrentTimestamp, z);
            } else {
                T t2 = this.mView;
                Intrinsics.checkNotNull(t2);
                ((AttendanceContract.IView) t2).showSignOutView(signin.getStartTime(), signin.getEndTime(), signin.getSigninTime(), signin.getSignoutTime(), this.mValidTime, false);
                unBindService();
            }
            if (!z || (bluetoothService = this.mService) == null) {
                return;
            }
            Intrinsics.checkNotNull(bluetoothService);
            bluetoothService.scanLeDevice(false);
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.service.BluetoothService.MyCallback
    public void onValidChange(long validTime, boolean uploadSuccess) {
        if (this.mNeedWatch) {
            if (uploadSuccess) {
                this.mValidTime = validTime;
            }
            this.mUIValidTime = validTime;
            T t = this.mView;
            Intrinsics.checkNotNull(t);
            ((AttendanceContract.IView) t).validChange(validTime);
            return;
        }
        SignInIndexInfoBean signInIndexInfoBean = this.mBean;
        if (signInIndexInfoBean == null) {
            return;
        }
        Intrinsics.checkNotNull(signInIndexInfoBean);
        this.mValidTime = signInIndexInfoBean.getSignin().getValidTime() + validTime;
        T t2 = this.mView;
        Intrinsics.checkNotNull(t2);
        ((AttendanceContract.IView) t2).validChange(this.mValidTime);
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.AttendanceContract.IPresenter
    public boolean overStartTime() {
        SignInIndexInfoBean signInIndexInfoBean = this.mBean;
        if (signInIndexInfoBean == null) {
            return false;
        }
        Intrinsics.checkNotNull(signInIndexInfoBean);
        return this.mCurrentTimestamp - signInIndexInfoBean.getSignin().getStartTime() >= 0;
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.AttendanceContract.IPresenter
    public void sign(@NotNull Context weakReference) {
        Intrinsics.checkNotNullParameter(weakReference, "weakReference");
        if (this.isSigning) {
            return;
        }
        T t = this.mView;
        Intrinsics.checkNotNull(t);
        ((AttendanceContract.IView) t).showLoadingDialog();
        this.isSigning = true;
        this.mSignTime = this.mCurrentTimestamp;
        ArrayMap arrayMap = new ArrayMap();
        arrayMap.put("signTime", Long.valueOf(this.mSignTime));
        SignInIndexInfoBean signInIndexInfoBean = this.mBean;
        Intrinsics.checkNotNull(signInIndexInfoBean);
        arrayMap.put("targetId", Long.valueOf(signInIndexInfoBean.getSignin().getTargetId()));
        JSONObject jSONObject = new JSONObject(arrayMap);
        try {
            jSONObject.put(SocialOperation.GAME_SIGNATURE, SignCode.getSign(arrayMap));
        } catch (Exception e) {
            e.printStackTrace();
        }
        CommonApiManager commonApiManager = CommonApiManager.INSTANCE;
        String jSONObject2 = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(jSONObject2, "toString(...)");
        FlowKt.launchIn(commonApiManager.getSignInIndexSignIn(jSONObject2, new HttpCallback<BSignBean>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.AttendancePImpl$sign$1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
                ToastUtil toastUtil = ToastUtil.INSTANCE;
                if (message == null) {
                    message = "签到失败";
                }
                toastUtil.show(message);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                Object obj;
                obj = ((BasePImpl) AttendancePImpl.this).mView;
                Intrinsics.checkNotNull(obj);
                ((AttendanceContract.IView) obj).dismissLoadingDialog();
                AttendancePImpl.this.isSigning = false;
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable BSignBean result) {
                long j;
                BluetoothService bluetoothService;
                SignInIndexInfoBean signInIndexInfoBean2;
                long j2;
                Object obj;
                long j3;
                boolean z;
                BluetoothService bluetoothService2;
                BluetoothService bluetoothService3;
                long j4;
                if (result != null) {
                    try {
                        AttendancePImpl attendancePImpl = AttendancePImpl.this;
                        attendancePImpl.mRecordId = result.getRecordId();
                        BluetoothSignBean bluetoothSignBean = new BluetoothSignBean();
                        bluetoothSignBean.setValidTime(0L);
                        j = attendancePImpl.mRecordId;
                        bluetoothSignBean.setRecordId(j);
                        Utils.getDb().saveOrUpdate(bluetoothSignBean);
                        bluetoothService = attendancePImpl.mService;
                        if (bluetoothService != null) {
                            z = attendancePImpl.mNeedWatch;
                            if (z) {
                                bluetoothService3 = attendancePImpl.mService;
                                Intrinsics.checkNotNull(bluetoothService3);
                                j4 = attendancePImpl.mRecordId;
                                bluetoothService3.startSaveDeviceInfo(j4);
                            } else {
                                bluetoothService2 = attendancePImpl.mService;
                                Intrinsics.checkNotNull(bluetoothService2);
                                bluetoothService2.startValidRecord();
                            }
                        }
                        signInIndexInfoBean2 = attendancePImpl.mBean;
                        Intrinsics.checkNotNull(signInIndexInfoBean2);
                        SignInBean signin = signInIndexInfoBean2.getSignin();
                        j2 = attendancePImpl.mSignTime;
                        signin.setSigninTime(j2);
                        obj = ((BasePImpl) attendancePImpl).mView;
                        Intrinsics.checkNotNull(obj);
                        long startTime = signin.getStartTime();
                        long endTime = signin.getEndTime();
                        j3 = attendancePImpl.mSignTime;
                        ((AttendanceContract.IView) obj).showSignInNotOutView(true, startTime, endTime, j3, signin.getValidTime());
                    } catch (DbException e2) {
                        e2.printStackTrace();
                    }
                }
            }
        }), ViewModelKt.getViewModelScope(this));
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.AttendanceContract.IPresenter
    public void signOut(@NotNull Context weakReference) {
        Intrinsics.checkNotNullParameter(weakReference, "weakReference");
        try {
            Context context = (Context) new WeakReference(weakReference).get();
            if (context == null) {
                return;
            }
            if (!this.isSignOut) {
                if (!this.isSignOutFailed && this.mNeedWatch) {
                    T t = this.mView;
                    Intrinsics.checkNotNull(t);
                    ((AttendanceContract.IView) t).showLoadingDialog();
                    this.isSignOut = true;
                    this.mSignOutTime = this.mCurrentTimestamp;
                    BluetoothService bluetoothService = this.mService;
                    Intrinsics.checkNotNull(bluetoothService);
                    uploadData(context, bluetoothService.getUploadStartTime(), this.mSignOutTime);
                }
                signOutRequest(context);
            }
        } catch (DbException e) {
            e.printStackTrace();
        }
    }
}
