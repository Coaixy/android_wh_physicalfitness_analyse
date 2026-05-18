package com.zjwh.android_wh_physicalfitness.mvi.choose;

import android.app.Dialog;
import android.text.TextUtils;
import com.zjwh.android_wh_physicalfitness.adapter.AddPhotoAdapter;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.utils.ToastUtil;
import java.io.File;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J$\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0016J\b\u0010\t\u001a\u00020\u0004H\u0016J\u0012\u0010\n\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\f"}, d2 = {"com/zjwh/android_wh_physicalfitness/mvi/choose/SchoolNumBackActivity$uploadFile$1", "Lcom/zjwh/android_wh_physicalfitness/httpmanager/net/HttpCallback;", "", "onError", "", "code", "", "message", "data", "onFinished", "onSuccess", "result", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class SchoolNumBackActivity$uploadFile$1 implements HttpCallback<String> {
    final /* synthetic */ File $imgFile;
    final /* synthetic */ SchoolNumBackActivity this$0;

    public SchoolNumBackActivity$uploadFile$1(SchoolNumBackActivity schoolNumBackActivity, File file) {
        this.this$0 = schoolNumBackActivity;
        this.$imgFile = file;
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onError(int code, @Nullable String message, @Nullable String data) {
        if (this.this$0.isFinishing()) {
            return;
        }
        ToastUtil toastUtil = ToastUtil.INSTANCE;
        if (message == null) {
            message = "上传失败";
        }
        toastUtil.show(message);
        this.this$0.dismissLoadingDialog();
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onFinished() {
        Dialog dialog;
        Dialog dialog2;
        Dialog dialog3;
        dialog = this.this$0.mPrepareDialog;
        if (dialog != null) {
            dialog2 = this.this$0.mPrepareDialog;
            Intrinsics.checkNotNull(dialog2);
            if (dialog2.isShowing()) {
                dialog3 = this.this$0.mPrepareDialog;
                Intrinsics.checkNotNull(dialog3);
                dialog3.cancel();
            }
        }
        this.this$0.dismissLoadingDialog();
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onSuccess(@Nullable String result) {
        List list;
        AddPhotoAdapter addPhotoAdapter;
        List list2;
        ToastUtil.INSTANCE.show("上传成功");
        if (this.this$0.isFinishing()) {
            return;
        }
        if (!TextUtils.isEmpty(result)) {
            list = this.this$0.mList;
            Intrinsics.checkNotNull(result);
            list.add(result);
            addPhotoAdapter = this.this$0.mAdapter;
            list2 = this.this$0.mList;
            addPhotoAdapter.setList(list2);
        }
        this.$imgFile.deleteOnExit();
    }
}
