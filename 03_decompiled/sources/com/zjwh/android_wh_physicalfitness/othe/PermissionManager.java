package com.zjwh.android_wh_physicalfitness.othe;

import android.content.Context;
import com.hjq.permissions.XXPermissions;
import com.zjwh.android_wh_physicalfitness.common.BaseDialog;
import com.zjwh.android_wh_physicalfitness.entity.PermissionsEntity;
import com.zjwh.android_wh_physicalfitness.view.dialog.PermissionsDialog;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006JM\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0012\u0010\u000b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\f\"\u00020\u00062\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\b0\u0012¢\u0006\u0002\u0010\u0013JB\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\u00142\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\b0\u0012JP\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\u00142\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\b0\u00122\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\b0\u0012¨\u0006\u0016"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/othe/PermissionManager;", "", "()V", "getPermissionsGPS", "Lcom/zjwh/android_wh_physicalfitness/entity/PermissionsEntity;", "tip", "", "showPermissions", "", "context", "Landroid/content/Context;", "permissions", "", "data", "", "isSole", "", "onSelected", "Lkotlin/Function0;", "(Landroid/content/Context;[Ljava/lang/String;Ljava/util/List;ZLkotlin/jvm/functions/Function0;)V", "", "onCancel", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class PermissionManager {

    @NotNull
    public static final PermissionManager INSTANCE = new PermissionManager();

    private PermissionManager() {
    }

    public static /* synthetic */ void showPermissions$default(PermissionManager permissionManager, Context context, List list, List list2, boolean z, Function0 function0, int i, Object obj) {
        if ((i & 8) != 0) {
            z = false;
        }
        permissionManager.showPermissions(context, (List<String>) list, (List<PermissionsEntity>) list2, z, (Function0<Unit>) function0);
    }

    @NotNull
    public final PermissionsEntity getPermissionsGPS(@NotNull String tip) {
        Intrinsics.checkNotNullParameter(tip, "tip");
        return new PermissionsEntity(0, "开启GPS定位服务", tip, "📍", true);
    }

    public final void showPermissions(@NotNull Context context, @NotNull List<String> permissions, @NotNull List<PermissionsEntity> data, boolean isSole, @NotNull final Function0<Unit> onSelected) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(onSelected, "onSelected");
        if (XXPermissions.isGranted(context, permissions)) {
            onSelected.invoke();
        } else {
            new PermissionsDialog.Builder(context).setList(data, isSole).setCanceledOnTouchOutside(true).setListener(new PermissionsDialog.OnListener() { // from class: com.zjwh.android_wh_physicalfitness.othe.PermissionManager$showPermissions$1
                @Override // com.zjwh.android_wh_physicalfitness.view.dialog.PermissionsDialog.OnListener
                public void onCancel(@Nullable BaseDialog baseDialog) {
                    PermissionsDialog.OnListener.DefaultImpls.onCancel(this, baseDialog);
                }

                @Override // com.zjwh.android_wh_physicalfitness.view.dialog.PermissionsDialog.OnListener
                public void onSelected(@Nullable BaseDialog dialog) {
                    onSelected.invoke();
                }
            }).show();
        }
    }

    public static /* synthetic */ void showPermissions$default(PermissionManager permissionManager, Context context, String[] strArr, List list, boolean z, Function0 function0, int i, Object obj) {
        if ((i & 8) != 0) {
            z = false;
        }
        permissionManager.showPermissions(context, strArr, (List<PermissionsEntity>) list, z, (Function0<Unit>) function0);
    }

    public static /* synthetic */ void showPermissions$default(PermissionManager permissionManager, Context context, List list, List list2, boolean z, Function0 function0, Function0 function02, int i, Object obj) {
        if ((i & 8) != 0) {
            z = false;
        }
        permissionManager.showPermissions(context, list, list2, z, function0, function02);
    }

    public final void showPermissions(@NotNull Context context, @NotNull String[] permissions, @NotNull List<PermissionsEntity> data, boolean isSole, @NotNull final Function0<Unit> onSelected) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(onSelected, "onSelected");
        if (XXPermissions.isGranted(context, permissions)) {
            onSelected.invoke();
        } else {
            new PermissionsDialog.Builder(context).setList(data, isSole).setListener(new PermissionsDialog.OnListener() { // from class: com.zjwh.android_wh_physicalfitness.othe.PermissionManager$showPermissions$2
                @Override // com.zjwh.android_wh_physicalfitness.view.dialog.PermissionsDialog.OnListener
                public void onCancel(@Nullable BaseDialog baseDialog) {
                    PermissionsDialog.OnListener.DefaultImpls.onCancel(this, baseDialog);
                }

                @Override // com.zjwh.android_wh_physicalfitness.view.dialog.PermissionsDialog.OnListener
                public void onSelected(@Nullable BaseDialog dialog) {
                    onSelected.invoke();
                }
            }).show();
        }
    }

    public final void showPermissions(@NotNull Context context, @NotNull List<String> permissions, @NotNull List<PermissionsEntity> data, boolean isSole, @NotNull final Function0<Unit> onSelected, @NotNull final Function0<Unit> onCancel) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(onSelected, "onSelected");
        Intrinsics.checkNotNullParameter(onCancel, "onCancel");
        if (XXPermissions.isGranted(context, permissions)) {
            onSelected.invoke();
        } else {
            new PermissionsDialog.Builder(context).setList(data, isSole).setCanceledOnTouchOutside(true).setListener(new PermissionsDialog.OnListener() { // from class: com.zjwh.android_wh_physicalfitness.othe.PermissionManager$showPermissions$3
                @Override // com.zjwh.android_wh_physicalfitness.view.dialog.PermissionsDialog.OnListener
                public void onCancel(@Nullable BaseDialog dialog) {
                    onCancel.invoke();
                }

                @Override // com.zjwh.android_wh_physicalfitness.view.dialog.PermissionsDialog.OnListener
                public void onSelected(@Nullable BaseDialog dialog) {
                    onSelected.invoke();
                }
            }).show();
        }
    }
}
