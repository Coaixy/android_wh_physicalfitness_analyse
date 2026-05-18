package com.zjwh.android_wh_physicalfitness.mvi.me;

import android.app.Activity;
import android.bluetooth.BluetoothAdapter;
import android.content.Intent;
import android.content.ServiceConnection;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.annotation.DrawableRes;
import androidx.annotation.RawRes;
import androidx.annotation.StringRes;
import com.baidu.mobads.sdk.api.ArticleInfo;
import com.flyjingfish.android_aop_annotation.AndroidAopJoinPoint;
import com.flyjingfish.android_aop_annotation.aop_anno.AopKeep;
import com.flyjingfish.android_aop_annotation.utils.InvokeMethod;
import com.gtups.sdk.core.ErrorCode;
import com.hjq.bar.TitleBar;
import com.hjq.permissions.Permission;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.openalliance.ad.constant.br;
import com.umeng.socialize.tracker.a;
import com.zjwh.android_wh_physicalfitness.aop.Permissions;
import com.zjwh.android_wh_physicalfitness.common.BaseActivity;
import com.zjwh.android_wh_physicalfitness.common.BaseDialog;
import com.zjwh.android_wh_physicalfitness.common.action.StatusAction;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityAttendanceBinding;
import com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.AttendanceContract;
import com.zjwh.android_wh_physicalfitness.view.StatusLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0013\u0018\u0000 J2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004:\u0001JB\u0005¢\u0006\u0002\u0010\u0005J\u0012\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\b\u0010\u0012\u001a\u00020\tH\u0002J\n\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J\b\u0010\u0015\u001a\u00020\u000fH\u0014J\b\u0010\u0016\u001a\u00020\u000fH\u0014J\"\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0014J\b\u0010\u001d\u001a\u00020\u000fH\u0014J\b\u0010\u001e\u001a\u00020\u000fH\u0014J\u0012\u0010\u001f\u001a\u00020\u000f2\b\u0010 \u001a\u0004\u0018\u00010!H\u0016J\u0018\u0010\"\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020$H\u0016J\u0010\u0010&\u001a\u00020\u000f2\u0006\u0010'\u001a\u00020$H\u0017J\u0012\u0010(\u001a\u00020\u000f2\b\u0010)\u001a\u0004\u0018\u00010*H\u0016J\u0010\u0010+\u001a\u00020\u000f2\u0006\u0010,\u001a\u00020\u0019H\u0016J.\u0010-\u001a\u00020\u000f2\b\u0010.\u001a\u0004\u0018\u00010/2\b\u00100\u001a\u0004\u0018\u00010/2\u0006\u00101\u001a\u00020\u00192\b\u00102\u001a\u0004\u0018\u00010/H\u0016J\b\u00103\u001a\u00020\u000fH\u0016J\b\u00104\u001a\u00020\u000fH\u0016J0\u00105\u001a\u00020\u000f2\u0006\u00106\u001a\u00020$2\u0006\u00107\u001a\u0002082\u0006\u00109\u001a\u0002082\u0006\u0010:\u001a\u0002082\u0006\u0010;\u001a\u000208H\u0016J\u0010\u0010<\u001a\u00020\u000f2\u0006\u0010=\u001a\u000208H\u0016J8\u0010>\u001a\u00020\u000f2\u0006\u00107\u001a\u0002082\u0006\u00109\u001a\u0002082\u0006\u0010:\u001a\u0002082\u0006\u0010?\u001a\u0002082\u0006\u0010;\u001a\u0002082\u0006\u0010@\u001a\u00020$H\u0016J\b\u0010A\u001a\u00020\u000fH\u0016J\u0018\u0010B\u001a\u00020\u000f2\u0006\u0010C\u001a\u0002082\u0006\u0010%\u001a\u00020$H\u0016J0\u0010D\u001a\u00020\u000f2\u0006\u00107\u001a\u0002082\u0006\u00109\u001a\u0002082\u0006\u0010E\u001a\u0002082\u0006\u0010%\u001a\u00020$2\u0006\u0010F\u001a\u00020$H\u0016J\b\u0010G\u001a\u00020\u000fH\u0016J\u0012\u0010H\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\u0010\u0010I\u001a\u00020\u000f2\u0006\u0010;\u001a\u000208H\u0016R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006K"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/me/AttendanceActivity;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseActivity;", "Lcom/zjwh/android_wh_physicalfitness/databinding/ActivityAttendanceBinding;", "Lcom/zjwh/android_wh_physicalfitness/common/action/StatusAction;", "Lcom/zjwh/android_wh_physicalfitness/mvi/me/viewmode/AttendanceContract$IView;", "()V", "mBluetoothDialog", "Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog;", "mPresenter", "Lcom/zjwh/android_wh_physicalfitness/mvi/me/viewmode/AttendanceContract$IPresenter;", "mSignInView", "Landroid/view/View;", "mSignOutView", "mUnSignView", "bindBluetoothService", "", "locationConn", "Landroid/content/ServiceConnection;", "getPresenter", "getStatusLayout", "Lcom/zjwh/android_wh_physicalfitness/view/StatusLayout;", a.c, "initView", "onActivityResult", "requestCode", "", ErrorCode.RESULT_CODE, "data", "Landroid/content/Intent;", "onDestroy", "onResume", "onRightClick", "titleBar", "Lcom/hjq/bar/TitleBar;", "rangeChange", "inRange", "", "isOutTime", "setIsStartService", "isStart", "showBluetoothError", "bluetoothAdapter", "Landroid/bluetooth/BluetoothAdapter;", "showBottomView", "duration", "showHeaderView", "url", "", "name", ArticleInfo.USER_SEX, "attendanceName", "showLoadingDialog", "showNotSignView", "showSignInNotOutView", "isRangeIn", "startTime", "", br.f.h, "signInTime", "validTime", "showSignOutTipDialog", "minDuration", "showSignOutView", "signOutTime", "isValid", "showSupportError", "showTimeChange", CrashHianalyticsData.TIME, "showUnSignInView", "currentTimestamp", "isOverStartTime", "stopBluetoothService", "unbindBluetoothService", "validChange", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAttendanceActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AttendanceActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/me/AttendanceActivity\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 Strings.kt\nkotlin/text/StringsKt__StringsKt\n*L\n1#1,502:1\n254#2:503\n254#2:527\n107#3:504\n79#3,22:505\n*S KotlinDebug\n*F\n+ 1 AttendanceActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/me/AttendanceActivity\n*L\n184#1:503\n220#1:527\n198#1:504\n198#1:505,22\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class AttendanceActivity extends BaseActivity<ActivityAttendanceBinding> implements StatusAction, AttendanceContract.IView {

    @NotNull
    public static final String BLUETOOTH_SIGN_TIP = "bluetooth_sign_tip";

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int REQUEST_ENABLE_BT = 10000;

    @Nullable
    private BaseDialog mBluetoothDialog;

    @Nullable
    private AttendanceContract.IPresenter mPresenter;

    @Nullable
    private View mSignInView;

    @Nullable
    private View mSignOutView;

    @Nullable
    private View mUnSignView;
    private volatile AndroidAopJoinPoint setIsStartService$$4954188f7a049d974adc5e26c62c209c$$AndroidAOPField;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/me/AttendanceActivity$Companion;", "", "()V", "BLUETOOTH_SIGN_TIP", "", "REQUEST_ENABLE_BT", "", "start", "", "activity", "Landroid/app/Activity;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final native void start(@NotNull Activity activity);

        private Companion() {
        }
    }

    public class Invokeb391986cc9d14dde57eed41dbe99eb54 implements InvokeMethod {
        @Override // com.flyjingfish.android_aop_annotation.utils.InvokeMethod
        public native Object invoke(Object obj, Object[] objArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final native AttendanceContract.IPresenter getPresenter();

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void showSignInNotOutView$lambda$2(AttendanceActivity attendanceActivity, View view);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void showUnSignInView$lambda$1(AttendanceActivity attendanceActivity, View view);

    @Override // com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.AttendanceContract.IView
    public native void bindBluetoothService(@Nullable ServiceConnection locationConn);

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    @Nullable
    public native StatusLayout getStatusLayout();

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public void initData() {
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public native void initView();

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public native void onActivityResult(int requestCode, int resultCode, @Nullable Intent data);

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public native void onDestroy();

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public native void onResume();

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity, com.zjwh.android_wh_physicalfitness.common.action.TitleBarAction, com.hjq.bar.OnTitleBarListener
    public native void onRightClick(@Nullable TitleBar titleBar);

    @Override // com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.AttendanceContract.IView
    public native void rangeChange(boolean inRange, boolean isOutTime);

    @Override // com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.AttendanceContract.IView
    @Permissions(requestCode = {"扫描附近蓝牙信息,用于发现签到器", "将当前设备的蓝牙进行广播，供签到器扫描", "蓝牙连接权限，用于连接签到器", "用于获取用户的粗略定位", "用于获取用户的精确定位"}, value = {Permission.BLUETOOTH_SCAN, Permission.BLUETOOTH_ADVERTISE, Permission.BLUETOOTH_CONNECT, "android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"})
    @AopKeep
    public native void setIsStartService(boolean isStart);

    @AopKeep
    public final native void setIsStartService$$4954188f7a049d974adc5e26c62c209c$$AndroidAOP(boolean z);

    @Override // com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.AttendanceContract.IView
    public native void showBluetoothError(@Nullable BluetoothAdapter bluetoothAdapter);

    @Override // com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.AttendanceContract.IView
    public native void showBottomView(int duration);

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    public native void showComplete();

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    public native void showEmptyLayout();

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    public native void showEmptyLayout(@Nullable Drawable drawable, @Nullable CharSequence charSequence);

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    public native void showError(@Nullable Drawable drawable, @Nullable CharSequence charSequence, @Nullable StatusLayout.OnRetryListener onRetryListener);

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    public native void showError(@Nullable StatusLayout.OnRetryListener onRetryListener);

    @Override // com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.AttendanceContract.IView
    public native void showHeaderView(@Nullable String url, @Nullable String name, int sex, @Nullable String attendanceName);

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    public native void showLayout(@DrawableRes int i, @StringRes int i2, @Nullable StatusLayout.OnRetryListener onRetryListener);

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    public native void showLayout(@Nullable Drawable drawable, @Nullable CharSequence charSequence, @Nullable StatusLayout.OnRetryListener onRetryListener);

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    public native void showLoading(@RawRes int i);

    @Override // com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.AttendanceContract.IView
    public native void showLoadingDialog();

    @Override // com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.AttendanceContract.IView
    public native void showNotSignView();

    @Override // com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.AttendanceContract.IView
    public native void showSignInNotOutView(boolean isRangeIn, long startTime, long endTime, long signInTime, long validTime);

    @Override // com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.AttendanceContract.IView
    public native void showSignOutTipDialog(long minDuration);

    @Override // com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.AttendanceContract.IView
    public native void showSignOutView(long startTime, long endTime, long signInTime, long signOutTime, long validTime, boolean isValid);

    @Override // com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.AttendanceContract.IView
    public native void showSupportError();

    @Override // com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.AttendanceContract.IView
    public native void showTimeChange(long time, boolean isOutTime);

    @Override // com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.AttendanceContract.IView
    public native void showUnSignInView(long startTime, long endTime, long currentTimestamp, boolean isOutTime, boolean isOverStartTime);

    @Override // com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.AttendanceContract.IView
    public native void stopBluetoothService();

    @Override // com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.AttendanceContract.IView
    public native void unbindBluetoothService(@Nullable ServiceConnection locationConn);

    @Override // com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.AttendanceContract.IView
    public native void validChange(long validTime);
}
