package com.zjwh.android_wh_physicalfitness.mvi.indoor;

import android.content.Intent;
import android.content.pm.PackageManager;
import com.zjwh.android_wh_physicalfitness.common.BaseDialog;
import com.zjwh.android_wh_physicalfitness.utils.ToastUtil;
import com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0007"}, d2 = {"com/zjwh/android_wh_physicalfitness/mvi/indoor/ExerciseRecordActivity$checkGPS$1", "Lcom/zjwh/android_wh_physicalfitness/view/dialog/MessageDialog$OnListener;", "onCancel", "", "dialog", "Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog;", "onConfirm", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ExerciseRecordActivity$checkGPS$1 implements MessageDialog.OnListener {
    final /* synthetic */ ExerciseRecordActivity this$0;

    public ExerciseRecordActivity$checkGPS$1(ExerciseRecordActivity exerciseRecordActivity) {
        this.this$0 = exerciseRecordActivity;
    }

    @Override // com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog.OnListener
    public void onCancel(@Nullable BaseDialog dialog) {
        if (dialog != null) {
            dialog.dismiss();
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog.OnListener
    public void onConfirm(@Nullable BaseDialog dialog) {
        if (dialog != null) {
            dialog.dismiss();
        }
        try {
            Intent intent = new Intent("android.settings.LOCATION_SOURCE_SETTINGS");
            PackageManager packageManager = this.this$0.getPackageManager();
            if ((packageManager != null ? packageManager.resolveActivity(intent, 65536) : null) != null) {
                this.this$0.startActivity(intent);
            } else {
                ToastUtil.INSTANCE.show("启动错误，请手动开启gps");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
