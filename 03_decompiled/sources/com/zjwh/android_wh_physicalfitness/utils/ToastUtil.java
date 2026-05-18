package com.zjwh.android_wh_physicalfitness.utils;

import android.os.Looper;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import com.huawei.openalliance.ad.constant.br;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.application.MyApplication;
import com.zjwh.android_wh_physicalfitness.view.CircleDoneSuccessView;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0007J\u0010\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\rJ\u001a\u0010\u000e\u001a\u00020\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0010\u001a\u00020\u0004H\u0007J\u0010\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\fH\u0007J\u0010\u0010\u0011\u001a\u00020\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\rJ\u0012\u0010\u0013\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\rH\u0002R\u0014\u0010\u0003\u001a\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0005R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/ToastUtil;", "", "()V", "isMainThread", "", "()Z", "mSuccessToast", "Landroid/widget/Toast;", "mToast", br.b.V, "", "info", "", "", "showSuccessToast", "text", "isSuccess", "showToast", "resId", "toast", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ToastUtil {

    @NotNull
    public static final ToastUtil INSTANCE = new ToastUtil();

    @Nullable
    private static Toast mSuccessToast;

    @Nullable
    private static Toast mToast;

    private ToastUtil() {
    }

    private final boolean isMainThread() {
        return Intrinsics.areEqual(Looper.getMainLooper(), Looper.myLooper());
    }

    @JvmStatic
    public static final void showSuccessToast(@Nullable String text, boolean isSuccess) {
        Toast toast = mSuccessToast;
        if (toast == null) {
            int i = R.layout.layout_toast_success;
            MyApplication.Companion companion = MyApplication.INSTANCE;
            View inflate = LayoutKt.inflate(i, companion.getMInstance());
            TextView textView = (TextView) inflate.findViewById(R.id.tv_toast);
            CircleDoneSuccessView circleDoneSuccessView = (CircleDoneSuccessView) inflate.findViewById(R.id.toast_success);
            textView.setText(text);
            Toast toast2 = new Toast(companion.getMInstance());
            mSuccessToast = toast2;
            Intrinsics.checkNotNull(toast2);
            toast2.setGravity(1, 0, 0);
            Toast toast3 = mSuccessToast;
            Intrinsics.checkNotNull(toast3);
            toast3.setDuration(0);
            Toast toast4 = mSuccessToast;
            Intrinsics.checkNotNull(toast4);
            toast4.setView(inflate);
            if (isSuccess) {
                circleDoneSuccessView.startHookAnimator();
            } else {
                circleDoneSuccessView.startCrossAnimator();
            }
        } else {
            Intrinsics.checkNotNull(toast);
            View view = toast.getView();
            Intrinsics.checkNotNull(view);
            CircleDoneSuccessView circleDoneSuccessView2 = (CircleDoneSuccessView) view.findViewById(R.id.toast_success);
            if (circleDoneSuccessView2 == null) {
                return;
            }
            if (isSuccess) {
                circleDoneSuccessView2.startHookAnimator();
            } else {
                circleDoneSuccessView2.startCrossAnimator();
            }
            Toast toast5 = mSuccessToast;
            Intrinsics.checkNotNull(toast5);
            View view2 = toast5.getView();
            Intrinsics.checkNotNull(view2);
            ((TextView) view2.findViewById(R.id.tv_toast)).setText(text);
            Toast toast6 = mSuccessToast;
            Intrinsics.checkNotNull(toast6);
            toast6.setDuration(0);
        }
        Toast toast7 = mSuccessToast;
        Intrinsics.checkNotNull(toast7);
        toast7.show();
    }

    private final void toast(String info) {
        int i = R.layout.layout_toast;
        MyApplication.Companion companion = MyApplication.INSTANCE;
        View inflate = LayoutKt.inflate(i, companion.getMInstance());
        ((TextView) inflate.findViewById(R.id.tv_toast)).setText(info);
        Toast toast = new Toast(companion.getMInstance());
        toast.setGravity(1, 0, 300);
        toast.setDuration(0);
        toast.setView(inflate);
        toast.show();
    }

    public final void show(@Nullable String info) {
        if (isMainThread()) {
            toast(info);
            return;
        }
        Looper myLooper = Looper.myLooper();
        if (myLooper == null) {
            Looper.prepare();
            myLooper = Looper.myLooper();
        }
        toast(info);
        if (myLooper != null) {
            Looper.loop();
            myLooper.quit();
        }
    }

    public final void showToast(@Nullable String text) {
        Toast toast = mToast;
        if (toast == null) {
            int i = R.layout.layout_toast;
            MyApplication.Companion companion = MyApplication.INSTANCE;
            View inflate = LayoutKt.inflate(i, companion.getMInstance());
            ((TextView) inflate.findViewById(R.id.tv_toast)).setText(text);
            Toast toast2 = new Toast(companion.getMInstance());
            mToast = toast2;
            Intrinsics.checkNotNull(toast2);
            toast2.setGravity(1, 0, 300);
            Toast toast3 = mToast;
            Intrinsics.checkNotNull(toast3);
            toast3.setDuration(0);
            Toast toast4 = mToast;
            Intrinsics.checkNotNull(toast4);
            toast4.setView(inflate);
        } else {
            Intrinsics.checkNotNull(toast);
            View view = toast.getView();
            Intrinsics.checkNotNull(view);
            ((TextView) view.findViewById(R.id.tv_toast)).setText(text);
            Toast toast5 = mToast;
            Intrinsics.checkNotNull(toast5);
            toast5.setDuration(0);
        }
        Toast toast6 = mToast;
        Intrinsics.checkNotNull(toast6);
        toast6.show();
    }

    @JvmStatic
    public static final void show(int info) {
        INSTANCE.show(MyApplication.INSTANCE.getMInstance().getText(info).toString());
    }

    @JvmStatic
    public static final void showToast(int resId) {
        Toast toast = mToast;
        if (toast == null) {
            int i = R.layout.layout_toast;
            MyApplication.Companion companion = MyApplication.INSTANCE;
            View inflate = LayoutKt.inflate(i, companion.getMInstance());
            ((TextView) inflate.findViewById(R.id.tv_toast)).setText(resId);
            Toast toast2 = new Toast(companion.getMInstance());
            mToast = toast2;
            Intrinsics.checkNotNull(toast2);
            toast2.setGravity(1, 0, 300);
            Toast toast3 = mToast;
            Intrinsics.checkNotNull(toast3);
            toast3.setDuration(0);
            Toast toast4 = mToast;
            Intrinsics.checkNotNull(toast4);
            toast4.setView(inflate);
        } else {
            Intrinsics.checkNotNull(toast);
            View view = toast.getView();
            Intrinsics.checkNotNull(view);
            TextView textView = (TextView) view.findViewById(R.id.tv_toast);
            if (textView == null) {
                return;
            }
            textView.setText(resId);
            Toast toast5 = mToast;
            Intrinsics.checkNotNull(toast5);
            toast5.setDuration(0);
        }
        Toast toast6 = mToast;
        Intrinsics.checkNotNull(toast6);
        toast6.show();
    }
}
