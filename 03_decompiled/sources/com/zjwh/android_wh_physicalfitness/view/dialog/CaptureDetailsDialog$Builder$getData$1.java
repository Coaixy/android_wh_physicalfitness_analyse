package com.zjwh.android_wh_physicalfitness.view.dialog;

import android.app.Activity;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.adapter.CaptureDetailsAdapter;
import com.zjwh.android_wh_physicalfitness.entity.AntCheatingDetailsEntity;
import com.zjwh.android_wh_physicalfitness.entity.CheatingDetailsEntity;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.view.StatusLayout;
import com.zjwh.android_wh_physicalfitness.view.dialog.CaptureDetailsDialog;
import com.zjwh.android_wh_physicalfitness.view.dialog.CaptureDetailsDialog$Builder$getData$1;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J$\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J\u0012\u0010\n\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\f"}, d2 = {"com/zjwh/android_wh_physicalfitness/view/dialog/CaptureDetailsDialog$Builder$getData$1", "Lcom/zjwh/android_wh_physicalfitness/httpmanager/net/HttpCallback;", "Lcom/zjwh/android_wh_physicalfitness/entity/AntCheatingDetailsEntity;", "onError", "", "code", "", "message", "", "data", "onSuccess", "result", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class CaptureDetailsDialog$Builder$getData$1 implements HttpCallback<AntCheatingDetailsEntity> {
    final /* synthetic */ CaptureDetailsDialog.Builder this$0;

    public CaptureDetailsDialog$Builder$getData$1(CaptureDetailsDialog.Builder builder) {
        this.this$0 = builder;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onSuccess$lambda$2$lambda$1(AntCheatingDetailsEntity data, CaptureDetailsDialog.Builder this$0) {
        Unit unit;
        TextView couponTitle;
        CaptureDetailsAdapter captureDetailsAdapter;
        Intrinsics.checkNotNullParameter(data, "$data");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        List<CheatingDetailsEntity> list = data.getList();
        if (list != null) {
            captureDetailsAdapter = this$0.adapter;
            captureDetailsAdapter.setList(list);
            this$0.showComplete();
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            this$0.showLayout(ContextCompat.getDrawable(this$0.getContextBuilder(), R.drawable.empty_capture_icon), "未采集到图像\n（至少一张）", (StatusLayout.OnRetryListener) null);
        }
        couponTitle = this$0.getCouponTitle();
        if (couponTitle != null) {
            String config = data.getConfig();
            if (config == null) {
                config = "";
            }
            couponTitle.setText(config);
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onError(int code, @Nullable String message, @Nullable String data) {
        this.this$0.showError(null);
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onFinished() {
        HttpCallback.DefaultImpls.onFinished(this);
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
    public void onSuccess(@Nullable final AntCheatingDetailsEntity result) {
        Unit unit;
        if (result != null) {
            final CaptureDetailsDialog.Builder builder = this.this$0;
            Activity activity = builder.getActivity();
            if (activity != null) {
                activity.runOnUiThread(new Runnable() { // from class: q5
                    @Override // java.lang.Runnable
                    public final void run() {
                        CaptureDetailsDialog$Builder$getData$1.onSuccess$lambda$2$lambda$1(AntCheatingDetailsEntity.this, builder);
                    }
                });
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                builder.showLayout(ContextCompat.getDrawable(builder.getContextBuilder(), R.drawable.empty_capture_icon), "未采集到图像\n（至少一张）", (StatusLayout.OnRetryListener) null);
            }
        }
    }
}
