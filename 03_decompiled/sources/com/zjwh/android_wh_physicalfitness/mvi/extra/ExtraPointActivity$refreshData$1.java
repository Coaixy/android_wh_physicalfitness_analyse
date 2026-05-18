package com.zjwh.android_wh_physicalfitness.mvi.extra;

import android.widget.TextView;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityExtraPointBinding;
import com.zjwh.android_wh_physicalfitness.entity.extraPoint.ExtraPointAddInfoEntity;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J$\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J\u0012\u0010\n\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\f"}, d2 = {"com/zjwh/android_wh_physicalfitness/mvi/extra/ExtraPointActivity$refreshData$1", "Lcom/zjwh/android_wh_physicalfitness/httpmanager/net/HttpCallback;", "Lcom/zjwh/android_wh_physicalfitness/entity/extraPoint/ExtraPointAddInfoEntity;", "onError", "", "code", "", "message", "", "data", "onSuccess", "result", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExtraPointActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExtraPointActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/extra/ExtraPointActivity$refreshData$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,312:1\n1#2:313\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ExtraPointActivity$refreshData$1 implements HttpCallback<ExtraPointAddInfoEntity> {
    final /* synthetic */ ExtraPointActivity this$0;

    public ExtraPointActivity$refreshData$1(ExtraPointActivity extraPointActivity) {
        this.this$0 = extraPointActivity;
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onError(int code, @Nullable String message, @Nullable String data) {
        if (message != null) {
            AppExtendKt.toast(message);
        }
        this.this$0.finish();
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onFinished() {
        HttpCallback.DefaultImpls.onFinished(this);
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onSuccess(@Nullable ExtraPointAddInfoEntity result) {
        ActivityExtraPointBinding binding;
        if (result != null) {
            ExtraPointActivity extraPointActivity = this.this$0;
            binding = extraPointActivity.getBinding();
            TextView textView = binding.tvSemester;
            String sname = result.getSname();
            if (sname == null) {
                sname = null;
            } else if (sname.length() == 0) {
                sname = "无学期目标";
            }
            textView.setText(sname);
            extraPointActivity.sid = result.getSid();
            extraPointActivity.mList = result.getCategoryDTOS();
        }
    }
}
