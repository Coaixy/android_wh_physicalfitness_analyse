package com.zjwh.android_wh_physicalfitness.common;

import android.app.Activity;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.StringRes;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.viewbinding.ViewBinding;
import com.alipay.sdk.widget.d;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.gtups.sdk.core.ErrorCode;
import com.gyf.immersionbar.ImmersionBar;
import com.hjq.bar.TitleBar;
import com.huawei.hms.push.AttributionReporter;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.huawei.openalliance.ad.constant.br;
import com.umeng.socialize.tracker.a;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.adapter.DoubleTypeAdapter;
import com.zjwh.android_wh_physicalfitness.common.BaseActivity;
import com.zjwh.android_wh_physicalfitness.common.action.BundleAction;
import com.zjwh.android_wh_physicalfitness.common.action.HandlerAction;
import com.zjwh.android_wh_physicalfitness.common.action.TitleBarAction;
import com.zjwh.android_wh_physicalfitness.listener.OnActivityCallback;
import com.zjwh.android_wh_physicalfitness.utils.ActivityStack;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.utils.BindingReflex;
import com.zjwh.android_wh_physicalfitness.utils.net.ConnectivityObserver;
import com.zjwh.android_wh_physicalfitness.utils.net.NetworkConnectivityObserver;
import com.zjwh.android_wh_physicalfitness.view.dialog.WaitDialog;
import com.zjwh.android_wh_physicalfitness.view.swapeback.SwipeBackHelper;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Random;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0002\b\t\n\u0002\u0010\r\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b&\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u0006B\u0005¢\u0006\u0002\u0010\u0007J\u0010\u00103\u001a\u00020(2\u0006\u00104\u001a\u00020\tH\u0004J\b\u00105\u001a\u000206H\u0014J\b\u00107\u001a\u000208H\u0016J\u0010\u00109\u001a\u00020(2\u0006\u0010:\u001a\u00020;H\u0016J\b\u0010<\u001a\u000208H\u0016J\n\u0010=\u001a\u0004\u0018\u00010>H\u0016J\b\u0010?\u001a\u000206H\u0016J\n\u0010@\u001a\u0004\u0018\u000102H\u0016J\b\u0010A\u001a\u000208H$J\b\u0010B\u001a\u000208H$J\u0012\u0010B\u001a\u0002082\b\u0010C\u001a\u0004\u0018\u00010>H\u0016J\b\u0010D\u001a\u00020(H\u0016J\b\u0010E\u001a\u00020(H\u0016J\b\u0010F\u001a\u00020(H\u0016J\b\u0010G\u001a\u00020(H\u0014J\"\u0010H\u001a\u0002082\u0006\u0010I\u001a\u00020 2\u0006\u0010J\u001a\u00020 2\b\u0010K\u001a\u0004\u0018\u00010LH\u0014J\u0012\u0010M\u001a\u0002082\b\u0010C\u001a\u0004\u0018\u00010>H\u0014J\b\u0010N\u001a\u000208H\u0014J\u0012\u0010O\u001a\u0002082\b\u00101\u001a\u0004\u0018\u000102H\u0016J\u0010\u0010P\u001a\u0002082\u0006\u0010Q\u001a\u00020LH\u0014J+\u0010R\u001a\u0002082\u0006\u0010I\u001a\u00020 2\f\u0010S\u001a\b\u0012\u0004\u0012\u00020\t0T2\u0006\u0010U\u001a\u00020VH\u0014¢\u0006\u0002\u0010WJ+\u0010X\u001a\u0002082\u0006\u0010I\u001a\u00020 2\f\u0010S\u001a\b\u0012\u0004\u0012\u00020\t0T2\u0006\u0010U\u001a\u00020VH\u0016¢\u0006\u0002\u0010WJ\u0012\u0010Y\u001a\u00020(2\b\u0010:\u001a\u0004\u0018\u00010;H\u0016J#\u0010Z\u001a\u0002082\f\u0010S\u001a\b\u0012\u0004\u0012\u00020\t0T2\u0006\u0010I\u001a\u00020 H\u0004¢\u0006\u0002\u0010[J\u0010\u0010\\\u001a\u0002082\u0006\u0010]\u001a\u00020(H\u0016J\u0012\u0010^\u001a\u0002082\b\u0010_\u001a\u0004\u0018\u00010`H\u0016J\u0012\u0010^\u001a\u0002082\b\b\u0001\u0010a\u001a\u00020 H\u0016J\u0012\u0010b\u001a\u0002082\b\u0010c\u001a\u0004\u0018\u00010\tH\u0016J\u0012\u0010d\u001a\u0002082\b\b\u0001\u0010c\u001a\u00020 H\u0016J\u0012\u0010e\u001a\u0002082\b\b\u0001\u0010c\u001a\u00020 H\u0016J\u0010\u0010e\u001a\u0002082\u0006\u0010c\u001a\u00020\tH\u0004J$\u0010f\u001a\u0002082\u0006\u0010Q\u001a\u00020L2\b\u0010g\u001a\u0004\u0018\u00010>2\b\u0010h\u001a\u0004\u0018\u00010\u000eH\u0016J\u001a\u0010f\u001a\u0002082\u0006\u0010Q\u001a\u00020L2\b\u0010h\u001a\u0004\u0018\u00010\u000eH\u0016J\"\u0010f\u001a\u0002082\u0006\u0010Q\u001a\u00020L2\u0006\u0010I\u001a\u00020 2\b\u0010g\u001a\u0004\u0018\u00010>H\u0016J\"\u0010f\u001a\u0002082\u000e\u0010i\u001a\n\u0012\u0006\b\u0001\u0012\u00020k0j2\b\u0010h\u001a\u0004\u0018\u00010\u000eH\u0016R\u0014\u0010\b\u001a\u00020\tX\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR#\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0013\u001a\u00028\u00008DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0012\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0017\u001a\u00020\u0018X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010!\u001a\u00020\"X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001a\u0010'\u001a\u00020(X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010)\"\u0004\b*\u0010+R\u001b\u0010,\u001a\u00020-8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b0\u0010\u0012\u001a\u0004\b.\u0010/R\u0010\u00101\u001a\u0004\u0018\u000102X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006l"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/common/BaseActivity;", "VB", "Landroidx/viewbinding/ViewBinding;", "Landroidx/appcompat/app/AppCompatActivity;", "Lcom/zjwh/android_wh_physicalfitness/common/action/TitleBarAction;", "Lcom/zjwh/android_wh_physicalfitness/common/action/HandlerAction;", "Lcom/zjwh/android_wh_physicalfitness/common/action/BundleAction;", "()V", "TAG", "", "getTAG", "()Ljava/lang/String;", "activityCallbacks", "Landroid/util/SparseArray;", "Lcom/zjwh/android_wh_physicalfitness/listener/OnActivityCallback;", "getActivityCallbacks", "()Landroid/util/SparseArray;", "activityCallbacks$delegate", "Lkotlin/Lazy;", "binding", "getBinding", "()Landroidx/viewbinding/ViewBinding;", "binding$delegate", "connectivityObserver", "Lcom/zjwh/android_wh_physicalfitness/utils/net/ConnectivityObserver;", "getConnectivityObserver", "()Lcom/zjwh/android_wh_physicalfitness/utils/net/ConnectivityObserver;", "setConnectivityObserver", "(Lcom/zjwh/android_wh_physicalfitness/utils/net/ConnectivityObserver;)V", "dialog", "Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog;", "dialogCount", "", "gson", "Lcom/google/gson/Gson;", "getGson", "()Lcom/google/gson/Gson;", "setGson", "(Lcom/google/gson/Gson;)V", "isEyeCare", "", "()Z", "setEyeCare", "(Z)V", "mSwipeBackHelper", "Lcom/zjwh/android_wh_physicalfitness/view/swapeback/SwipeBackHelper;", "getMSwipeBackHelper", "()Lcom/zjwh/android_wh_physicalfitness/view/swapeback/SwipeBackHelper;", "mSwipeBackHelper$delegate", "titleBar", "Lcom/hjq/bar/TitleBar;", "checkPermission", AttributionReporter.SYSTEM_PERMISSION, "createStatusBarConfig", "Lcom/gyf/immersionbar/ImmersionBar;", "dismissLoadingDialog", "", "dispatchTouchEvent", "event", "Landroid/view/MotionEvent;", "finish", "getBundle", "Landroid/os/Bundle;", "getStatusBarConfig", "getTitleBar", a.c, "initView", "savedInstanceState", "isActivityColor", "isShowDialog", "isStatusBarDarkFont", "isStatusBarEnabled", "onActivityResult", "requestCode", ErrorCode.RESULT_CODE, "data", "Landroid/content/Intent;", "onCreate", "onDestroy", "onLeftClick", "onNewIntent", CommonCode.Resolution.HAS_RESOLUTION_FROM_APK, "onPermissionResult", "permissions", "", "grantResults", "", "(I[Ljava/lang/String;[I)V", "onRequestPermissionsResult", "onTouchEvent", "requestPermission", "([Ljava/lang/String;I)V", "setSwipeBackEnabled", "isSwipeBackEnabled", d.f, "title", "", "id", "showDialog", "message", "showLoadingRes", "showToast", "startActivityForResult", "options", br.f.L, "clazz", "Ljava/lang/Class;", "Landroid/app/Activity;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBaseActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseActivity.kt\ncom/zjwh/android_wh_physicalfitness/common/BaseActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,383:1\n1#2:384\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public abstract class BaseActivity<VB extends ViewBinding> extends AppCompatActivity implements TitleBarAction, HandlerAction, BundleAction {

    @NotNull
    private final String TAG;

    /* renamed from: activityCallbacks$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy activityCallbacks;

    /* renamed from: binding$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy binding;
    public ConnectivityObserver connectivityObserver;

    @Nullable
    private BaseDialog dialog;
    private int dialogCount;

    @NotNull
    private Gson gson;
    private boolean isEyeCare;

    /* renamed from: mSwipeBackHelper$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy mSwipeBackHelper;

    @Nullable
    private TitleBar titleBar;

    public BaseActivity() {
        String simpleName = getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        this.TAG = simpleName;
        this.binding = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<VB>(this) { // from class: com.zjwh.android_wh_physicalfitness.common.BaseActivity$binding$2
            final /* synthetic */ BaseActivity<VB> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
                this.this$0 = this;
            }

            /* JADX WARN: Incorrect return type in method signature: ()TVB; */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ViewBinding invoke() {
                return BindingReflex.INSTANCE.reflexViewBinding(this.this$0.getClass(), this.this$0.getLayoutInflater());
            }
        });
        Gson create = new GsonBuilder().registerTypeAdapter(Double.TYPE, new DoubleTypeAdapter()).create();
        Intrinsics.checkNotNullExpressionValue(create, "create(...)");
        this.gson = create;
        this.activityCallbacks = LazyKt.lazy(new Function0<SparseArray<OnActivityCallback>>() { // from class: com.zjwh.android_wh_physicalfitness.common.BaseActivity$activityCallbacks$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final SparseArray<OnActivityCallback> invoke() {
                return new SparseArray<>(1);
            }
        });
        this.mSwipeBackHelper = LazyKt.lazy(new Function0<SwipeBackHelper>(this) { // from class: com.zjwh.android_wh_physicalfitness.common.BaseActivity$mSwipeBackHelper$2
            final /* synthetic */ BaseActivity<VB> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
                this.this$0 = this;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final SwipeBackHelper invoke() {
                return new SwipeBackHelper(this.this$0);
            }
        });
    }

    private final SparseArray<OnActivityCallback> getActivityCallbacks() {
        return (SparseArray) this.activityCallbacks.getValue();
    }

    private final SwipeBackHelper getMSwipeBackHelper() {
        return (SwipeBackHelper) this.mSwipeBackHelper.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showDialog$lambda$0(BaseActivity this$0, String str) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.dialogCount <= 0 || this$0.isFinishing() || this$0.isDestroyed()) {
            return;
        }
        if (this$0.dialog == null) {
            this$0.dialog = new WaitDialog.Builder(this$0).setMessage(str).setCancelable(false).create();
        }
        BaseDialog baseDialog = this$0.dialog;
        Intrinsics.checkNotNull(baseDialog);
        if (baseDialog.isShowing()) {
            return;
        }
        BaseDialog baseDialog2 = this$0.dialog;
        Intrinsics.checkNotNull(baseDialog2);
        baseDialog2.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showLoadingRes$lambda$1(BaseActivity this$0, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.dialogCount <= 0 || this$0.isFinishing() || this$0.isDestroyed()) {
            return;
        }
        if (this$0.dialog == null) {
            this$0.dialog = new WaitDialog.Builder(this$0).setMessage(i).setCancelable(false).create();
        }
        BaseDialog baseDialog = this$0.dialog;
        Intrinsics.checkNotNull(baseDialog);
        if (baseDialog.isShowing()) {
            return;
        }
        BaseDialog baseDialog2 = this$0.dialog;
        Intrinsics.checkNotNull(baseDialog2);
        baseDialog2.show();
    }

    public final boolean checkPermission(@NotNull String permission) {
        Intrinsics.checkNotNullParameter(permission, "permission");
        return checkSelfPermission(permission) == 0;
    }

    @NotNull
    public ImmersionBar createStatusBarConfig() {
        ImmersionBar navigationBarColor = ImmersionBar.with(this).statusBarDarkFont(isStatusBarDarkFont()).autoDarkModeEnable(true).navigationBarColor(R.color.color_background_1);
        Intrinsics.checkNotNullExpressionValue(navigationBarColor, "navigationBarColor(...)");
        return navigationBarColor;
    }

    public void dismissLoadingDialog() {
        BaseDialog baseDialog;
        BaseDialog baseDialog2;
        if (isFinishing() || isDestroyed()) {
            return;
        }
        int i = this.dialogCount;
        if (i > 0) {
            this.dialogCount = i - 1;
        }
        if (this.dialogCount != 0 || (baseDialog = this.dialog) == null) {
            return;
        }
        Intrinsics.checkNotNull(baseDialog);
        if (baseDialog.isShowing() && (baseDialog2 = this.dialog) != null) {
            baseDialog2.dismiss();
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(@NotNull MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (getMSwipeBackHelper().dispatchTouchEvent(event)) {
            return true;
        }
        return super.dispatchTouchEvent(event);
    }

    @Override // android.app.Activity
    public void finish() {
        if (Build.VERSION.SDK_INT < 34) {
            overridePendingTransition(R.anim.left_in_activity, R.anim.left_out_activity);
        } else {
            overrideActivityTransition(1, R.anim.left_in_activity, R.anim.left_out_activity);
        }
        super.finish();
    }

    @NotNull
    public final VB getBinding() {
        return (VB) this.binding.getValue();
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.action.BundleAction
    public boolean getBoolean(@NotNull String str) {
        return BundleAction.DefaultImpls.getBoolean(this, str);
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.action.BundleAction
    @Nullable
    public Bundle getBundle() {
        return getIntent().getExtras();
    }

    @NotNull
    public final ConnectivityObserver getConnectivityObserver() {
        ConnectivityObserver connectivityObserver = this.connectivityObserver;
        if (connectivityObserver != null) {
            return connectivityObserver;
        }
        Intrinsics.throwUninitializedPropertyAccessException("connectivityObserver");
        return null;
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.action.BundleAction
    public double getDouble(@NotNull String str) {
        return BundleAction.DefaultImpls.getDouble(this, str);
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.action.BundleAction
    public float getFloat(@NotNull String str) {
        return BundleAction.DefaultImpls.getFloat(this, str);
    }

    @NotNull
    public final Gson getGson() {
        return this.gson;
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.action.HandlerAction
    @NotNull
    public Handler getHandler() {
        return HandlerAction.DefaultImpls.getHandler(this);
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.action.BundleAction
    public int getInt(@NotNull String str) {
        return BundleAction.DefaultImpls.getInt(this, str);
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.action.BundleAction
    @Nullable
    public ArrayList<Integer> getIntegerArrayList(@NotNull String str) {
        return BundleAction.DefaultImpls.getIntegerArrayList(this, str);
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.action.TitleBarAction
    @Nullable
    public Drawable getLeftIcon() {
        return TitleBarAction.DefaultImpls.getLeftIcon(this);
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.action.TitleBarAction
    @Nullable
    public CharSequence getLeftTitle() {
        return TitleBarAction.DefaultImpls.getLeftTitle(this);
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.action.BundleAction
    public long getLong(@NotNull String str) {
        return BundleAction.DefaultImpls.getLong(this, str);
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.action.BundleAction
    @Nullable
    public <P extends Parcelable> P getParcelable(@NotNull String str) {
        return (P) BundleAction.DefaultImpls.getParcelable(this, str);
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.action.TitleBarAction
    @Nullable
    public Drawable getRightIcon() {
        return TitleBarAction.DefaultImpls.getRightIcon(this);
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.action.TitleBarAction
    @Nullable
    public CharSequence getRightTitle() {
        return TitleBarAction.DefaultImpls.getRightTitle(this);
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.action.BundleAction
    @Nullable
    public <S extends Serializable> S getSerializable(@NotNull String str) {
        return (S) BundleAction.DefaultImpls.getSerializable(this, str);
    }

    @NotNull
    public ImmersionBar getStatusBarConfig() {
        return createStatusBarConfig();
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.action.BundleAction
    @Nullable
    public String getString(@NotNull String str) {
        return BundleAction.DefaultImpls.getString(this, str);
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.action.BundleAction
    @Nullable
    public ArrayList<String> getStringArrayList(@NotNull String str) {
        return BundleAction.DefaultImpls.getStringArrayList(this, str);
    }

    @NotNull
    public final String getTAG() {
        return this.TAG;
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.action.TitleBarAction
    @Nullable
    public TitleBar getTitleBar() {
        if (this.titleBar == null) {
            View root = getBinding().getRoot();
            Intrinsics.checkNotNull(root, "null cannot be cast to non-null type android.view.ViewGroup");
            this.titleBar = obtainTitleBar((ViewGroup) root);
        }
        return this.titleBar;
    }

    public abstract void initData();

    public abstract void initView();

    public void initView(@Nullable Bundle savedInstanceState) {
    }

    public boolean isActivityColor() {
        return true;
    }

    /* renamed from: isEyeCare, reason: from getter */
    public final boolean getIsEyeCare() {
        return this.isEyeCare;
    }

    public boolean isShowDialog() {
        BaseDialog baseDialog = this.dialog;
        if (baseDialog != null) {
            Intrinsics.checkNotNull(baseDialog);
            if (baseDialog.isShowing()) {
                return true;
            }
        }
        return false;
    }

    public boolean isStatusBarDarkFont() {
        return true;
    }

    public boolean isStatusBarEnabled() {
        return true;
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.action.TitleBarAction
    @Nullable
    public TitleBar obtainTitleBar(@Nullable ViewGroup viewGroup) {
        return TitleBarAction.DefaultImpls.obtainTitleBar(this, viewGroup);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        OnActivityCallback onActivityCallback = getActivityCallbacks().get(requestCode);
        OnActivityCallback onActivityCallback2 = onActivityCallback;
        if (onActivityCallback == null) {
            super.onActivityResult(requestCode, resultCode, data);
            return;
        }
        if (onActivityCallback2 != null) {
            onActivityCallback2.onActivityResult(resultCode, data);
        }
        getActivityCallbacks().remove(requestCode);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(getBinding().getRoot());
        TitleBar titleBar = getTitleBar();
        if (titleBar != null) {
            titleBar.setOnTitleBarListener(this);
        }
        ActivityStack.INSTANCE.registerActivity(this);
        if (titleBar != null) {
            titleBar.setTitleColor(ContextCompat.getColor(this, R.color.color_text_white));
        }
        if (isActivityColor() && titleBar != null) {
            titleBar.setBackgroundColor(getColor(R.color.color_activity_bg));
        }
        if (isStatusBarEnabled()) {
            getStatusBarConfig().init();
            if (titleBar != null) {
                ImmersionBar.setTitleBar(this, titleBar);
            }
        }
        initView(savedInstanceState);
        initView();
        setConnectivityObserver(new NetworkConnectivityObserver(this));
        initData();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (isShowDialog()) {
            dismissLoadingDialog();
        }
        this.dialog = null;
        ActivityStack.INSTANCE.unRegisterActivity(this);
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.action.TitleBarAction, com.hjq.bar.OnTitleBarListener
    public void onLeftClick(@Nullable TitleBar titleBar) {
        TitleBarAction.DefaultImpls.onLeftClick(this, titleBar);
        onBackPressed();
        finish();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onNewIntent(@NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        super.onNewIntent(intent);
        setIntent(intent);
    }

    public void onPermissionResult(int requestCode, @NotNull String[] permissions, @NotNull int[] grantResults) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int requestCode, @NotNull String[] permissions, @NotNull int[] grantResults) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        onPermissionResult(requestCode, permissions, grantResults);
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.action.TitleBarAction, com.hjq.bar.OnTitleBarListener
    public void onRightClick(@Nullable TitleBar titleBar) {
        TitleBarAction.DefaultImpls.onRightClick(this, titleBar);
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.action.TitleBarAction, com.hjq.bar.OnTitleBarListener
    public void onTitleClick(@Nullable TitleBar titleBar) {
        TitleBarAction.DefaultImpls.onTitleClick(this, titleBar);
    }

    @Override // android.app.Activity
    public boolean onTouchEvent(@Nullable MotionEvent event) {
        getMSwipeBackHelper().onTouchEvent(event);
        return super.onTouchEvent(event);
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.action.HandlerAction
    public boolean post(@NotNull Runnable runnable) {
        return HandlerAction.DefaultImpls.post(this, runnable);
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.action.HandlerAction
    public boolean postAtTime(@NotNull Runnable runnable, long j) {
        return HandlerAction.DefaultImpls.postAtTime(this, runnable, j);
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.action.HandlerAction
    public boolean postDelayed(@NotNull Runnable runnable, long j) {
        return HandlerAction.DefaultImpls.postDelayed(this, runnable, j);
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.action.HandlerAction
    public void removeCallbacks() {
        HandlerAction.DefaultImpls.removeCallbacks(this);
    }

    public final void requestPermission(@NotNull String[] permissions, int requestCode) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        requestPermissions(permissions, requestCode);
    }

    public final void setConnectivityObserver(@NotNull ConnectivityObserver connectivityObserver) {
        Intrinsics.checkNotNullParameter(connectivityObserver, "<set-?>");
        this.connectivityObserver = connectivityObserver;
    }

    public final void setEyeCare(boolean z) {
        this.isEyeCare = z;
    }

    public final void setGson(@NotNull Gson gson) {
        Intrinsics.checkNotNullParameter(gson, "<set-?>");
        this.gson = gson;
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.action.TitleBarAction
    public void setLeftIcon(int i) {
        TitleBarAction.DefaultImpls.setLeftIcon(this, i);
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.action.TitleBarAction
    public void setLeftTitle(int i) {
        TitleBarAction.DefaultImpls.setLeftTitle(this, i);
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.action.TitleBarAction
    public void setRightIcon(int i) {
        TitleBarAction.DefaultImpls.setRightIcon(this, i);
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.action.TitleBarAction
    public void setRightTitle(int i) {
        TitleBarAction.DefaultImpls.setRightTitle(this, i);
    }

    public void setSwipeBackEnabled(boolean isSwipeBackEnabled) {
        getMSwipeBackHelper().setSwipeBackEnabled(isSwipeBackEnabled);
    }

    @Override // android.app.Activity, com.zjwh.android_wh_physicalfitness.common.action.TitleBarAction
    public void setTitle(@StringRes int id) {
        setTitle(getString(id));
    }

    public void showDialog(@Nullable final String message) {
        if (isFinishing() || isDestroyed()) {
            return;
        }
        this.dialogCount++;
        postDelayed(new Runnable() { // from class: t0
            @Override // java.lang.Runnable
            public final void run() {
                BaseActivity.showDialog$lambda$0(BaseActivity.this, message);
            }
        }, 300L);
    }

    public void showLoadingRes(@StringRes final int message) {
        if (isFinishing() || isDestroyed()) {
            return;
        }
        this.dialogCount++;
        postDelayed(new Runnable() { // from class: u0
            @Override // java.lang.Runnable
            public final void run() {
                BaseActivity.showLoadingRes$lambda$1(BaseActivity.this, message);
            }
        }, 300L);
    }

    public final void showToast(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        AppExtendKt.toast(message);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void startActivityForResult(@NotNull Intent intent, int requestCode, @Nullable Bundle options) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        super.startActivityForResult(intent, requestCode, options);
        if (Build.VERSION.SDK_INT < 34) {
            overridePendingTransition(R.anim.right_in_activity, R.anim.right_out_activity);
        } else {
            overrideActivityTransition(1, R.anim.right_in_activity, R.anim.right_out_activity);
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.action.BundleAction
    public boolean getBoolean(@NotNull String str, boolean z) {
        return BundleAction.DefaultImpls.getBoolean(this, str, z);
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.action.BundleAction
    public double getDouble(@NotNull String str, double d) {
        return BundleAction.DefaultImpls.getDouble(this, str, d);
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.action.BundleAction
    public float getFloat(@NotNull String str, float f) {
        return BundleAction.DefaultImpls.getFloat(this, str, f);
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.action.BundleAction
    public int getInt(@NotNull String str, int i) {
        return BundleAction.DefaultImpls.getInt(this, str, i);
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.action.BundleAction
    public long getLong(@NotNull String str, long j) {
        return BundleAction.DefaultImpls.getLong(this, str, j);
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.action.HandlerAction
    public void removeCallbacks(@NotNull Runnable runnable) {
        HandlerAction.DefaultImpls.removeCallbacks(this, runnable);
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.action.TitleBarAction
    public void setLeftIcon(@Nullable Drawable drawable) {
        TitleBarAction.DefaultImpls.setLeftIcon(this, drawable);
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.action.TitleBarAction
    public void setLeftTitle(@Nullable CharSequence charSequence) {
        TitleBarAction.DefaultImpls.setLeftTitle(this, charSequence);
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.action.TitleBarAction
    public void setRightIcon(@Nullable Drawable drawable) {
        TitleBarAction.DefaultImpls.setRightIcon(this, drawable);
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.action.TitleBarAction
    public void setRightTitle(@Nullable CharSequence charSequence) {
        TitleBarAction.DefaultImpls.setRightTitle(this, charSequence);
    }

    @Override // android.app.Activity, com.zjwh.android_wh_physicalfitness.common.action.TitleBarAction
    public void setTitle(@Nullable CharSequence title) {
        TitleBar titleBar = getTitleBar();
        if (titleBar == null) {
            return;
        }
        titleBar.setTitle(title);
    }

    public void showToast(@StringRes int message) {
        String string = getString(message);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        AppExtendKt.toast(string);
    }

    public void startActivityForResult(@NotNull Class<? extends Activity> clazz, @Nullable OnActivityCallback callback) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        startActivityForResult(new Intent(this, clazz), (Bundle) null, callback);
    }

    public void startActivityForResult(@NotNull Intent intent, @Nullable OnActivityCallback callback) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        startActivityForResult(intent, (Bundle) null, callback);
    }

    public void startActivityForResult(@NotNull Intent intent, @Nullable Bundle options, @Nullable OnActivityCallback callback) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        int nextInt = new Random().nextInt((int) Math.pow(2.0d, 16.0d));
        getActivityCallbacks().put(nextInt, callback);
        startActivityForResult(intent, nextInt, options);
    }
}
