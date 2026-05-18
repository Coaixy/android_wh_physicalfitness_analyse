package com.zjwh.android_wh_physicalfitness.mvi.choose;

import com.zjwh.android_wh_physicalfitness.common.BaseDialog;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J$\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0016J\b\u0010\t\u001a\u00020\u0004H\u0016J\u0012\u0010\n\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\f"}, d2 = {"com/zjwh/android_wh_physicalfitness/mvi/choose/SchoolNumBackActivity$submitInfo$1", "Lcom/zjwh/android_wh_physicalfitness/httpmanager/net/HttpCallback;", "", "onError", "", "code", "", "message", "data", "onFinished", "onSuccess", "result", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class SchoolNumBackActivity$submitInfo$1 implements HttpCallback<String> {
    final /* synthetic */ SchoolNumBackActivity this$0;

    public SchoolNumBackActivity$submitInfo$1(SchoolNumBackActivity schoolNumBackActivity) {
        this.this$0 = schoolNumBackActivity;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onError(int code, @Nullable String message, @Nullable String data) {
        this.this$0.dismissLoadingDialog();
        MessageDialog.Builder title = new MessageDialog.Builder(this.this$0).setTitle("提交失败");
        if (message == null) {
            message = "请检查您的网络设置";
        }
        ((MessageDialog.Builder) ((MessageDialog.Builder) title.setMessage(message).setCancelable(false)).setCanceledOnTouchOutside(false)).setAutoDismiss(true).show();
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onFinished() {
        this.this$0.dismissLoadingDialog();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onSuccess(@Nullable String result) {
        ((MessageDialog.Builder) ((MessageDialog.Builder) new MessageDialog.Builder(this.this$0).setTitle("提交成功").setCancelable(false)).setCanceledOnTouchOutside(false)).setMessage("您的学号找回申请已提交\n1-7个工作日内会通过短信通知您审核结果").setListener(new MessageDialog.OnListener() { // from class: com.zjwh.android_wh_physicalfitness.mvi.choose.SchoolNumBackActivity$submitInfo$1$onSuccess$1
            @Override // com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog.OnListener
            public native void onCancel(@Nullable BaseDialog baseDialog);

            @Override // com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog.OnListener
            public void onConfirm(@Nullable BaseDialog dialog) {
            }
        }).show();
    }
}
