package com.zjwh.android_wh_physicalfitness.mvi.register;

import android.content.Intent;
import com.zjwh.android_wh_physicalfitness.common.BaseDialog;
import com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0007"}, d2 = {"com/zjwh/android_wh_physicalfitness/mvi/register/BindAccountActivity$onRightClick$1", "Lcom/zjwh/android_wh_physicalfitness/view/dialog/MessageDialog$OnListener;", "onCancel", "", "dialog", "Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog;", "onConfirm", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBindAccountActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BindAccountActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/register/BindAccountActivity$onRightClick$1\n+ 2 AppExtend.kt\ncom/zjwh/android_wh_physicalfitness/utils/AppExtendKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,707:1\n325#2,4:708\n329#2,11:713\n340#2,2:725\n13309#3:712\n13310#3:724\n*S KotlinDebug\n*F\n+ 1 BindAccountActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/register/BindAccountActivity$onRightClick$1\n*L\n110#1:708,4\n110#1:713,11\n110#1:725,2\n110#1:712\n110#1:724\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class BindAccountActivity$onRightClick$1 implements MessageDialog.OnListener {
    final /* synthetic */ BindAccountActivity this$0;

    public BindAccountActivity$onRightClick$1(BindAccountActivity bindAccountActivity) {
        this.this$0 = bindAccountActivity;
    }

    @Override // com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog.OnListener
    public void onCancel(@Nullable BaseDialog dialog) {
        if (dialog != null) {
            dialog.dismiss();
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog.OnListener
    public void onConfirm(@Nullable BaseDialog dialog) {
        BindAccountActivity bindAccountActivity = this.this$0;
        bindAccountActivity.startActivity(new Intent(bindAccountActivity, (Class<?>) TouristAccountActivity.class));
    }
}
