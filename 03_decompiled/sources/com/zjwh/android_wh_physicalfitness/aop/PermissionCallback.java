package com.zjwh.android_wh_physicalfitness.aop;

import android.app.Activity;
import com.hjq.permissions.OnPermissionCallback;
import com.hjq.permissions.Permission;
import com.hjq.permissions.XXPermissions;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.common.BaseDialog;
import com.zjwh.android_wh_physicalfitness.utils.ActivityStack;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b&\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\bH\u0004J\u001e\u0010\t\u001a\u00020\n2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\b2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0016\u0010\r\u001a\u00020\n2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\bH\u0002¨\u0006\u000e"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/aop/PermissionCallback;", "Lcom/hjq/permissions/OnPermissionCallback;", "()V", "getPermissionHint", "", "context", "Landroid/content/Context;", "permissions", "", "onDenied", "", "never", "", "showPermissionDialog", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public abstract class PermissionCallback implements OnPermissionCallback {
    /* JADX WARN: Multi-variable type inference failed */
    private final void showPermissionDialog(final List<String> permissions) {
        final Activity currentActivity = ActivityStack.INSTANCE.currentActivity();
        if (currentActivity == null || currentActivity.isFinishing() || currentActivity.isDestroyed()) {
            return;
        }
        ((MessageDialog.Builder) new MessageDialog.Builder(currentActivity).setTitle(R.string.common_permission_alert).setMessage(getPermissionHint(currentActivity, permissions)).setConfirm(R.string.common_permission_goto).setCancel("暂不授权").setCancelable(false)).setListener(new MessageDialog.OnListener() { // from class: com.zjwh.android_wh_physicalfitness.aop.PermissionCallback$showPermissionDialog$1
            @Override // com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog.OnListener
            public void onCancel(@Nullable BaseDialog dialog) {
                if (dialog != null) {
                    dialog.dismiss();
                }
            }

            @Override // com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog.OnListener
            public void onConfirm(@Nullable BaseDialog dialog) {
                XXPermissions.startPermissionActivity(currentActivity, permissions);
            }
        }).show();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:109:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0241 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0025 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x025f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0025 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:166:0x027d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0025 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x01ca A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0025 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x021a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0025 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0122 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0025 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01e8 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0025 A[SYNTHETIC] */
    @org.jetbrains.annotations.NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String getPermissionHint(@org.jetbrains.annotations.NotNull android.content.Context r8, @org.jetbrains.annotations.NotNull java.util.List<java.lang.String> r9) {
        /*
            Method dump skipped, instructions count: 880
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.aop.PermissionCallback.getPermissionHint(android.content.Context, java.util.List):java.lang.String");
    }

    @Override // com.hjq.permissions.OnPermissionCallback
    public void onDenied(@NotNull List<String> permissions, boolean never) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        if (never) {
            showPermissionDialog(permissions);
        } else if (permissions.size() == 1 && Intrinsics.areEqual(Permission.ACCESS_BACKGROUND_LOCATION, permissions.get(0))) {
            AppExtendKt.toast(AppExtendKt.toResourceString(R.string.common_permission_fail_4));
        } else {
            AppExtendKt.toast(AppExtendKt.toResourceString(R.string.common_permission_fail_1));
        }
    }
}
