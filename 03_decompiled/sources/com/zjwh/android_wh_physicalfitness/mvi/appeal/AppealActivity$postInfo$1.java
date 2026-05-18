package com.zjwh.android_wh_physicalfitness.mvi.appeal;

import android.content.Intent;
import androidx.lifecycle.LifecycleOwnerKt;
import com.cdo.oaps.ad.Launcher;
import com.zjwh.android_wh_physicalfitness.common.BaseDialog;
import com.zjwh.android_wh_physicalfitness.entity.AppealResultBean;
import com.zjwh.android_wh_physicalfitness.entity.HistoryRefresh;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.net.CommonApiManager;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.utils.ToastUtil;
import com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.flow.FlowKt;
import okhttp3.RequestBody;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;

@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "images", "", "", Launcher.Method.INVOKE_CALLBACK}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class AppealActivity$postInfo$1 extends Lambda implements Function1<List<String>, Unit> {
    final /* synthetic */ AppealActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppealActivity$postInfo$1(AppealActivity appealActivity) {
        super(1);
        this.this$0 = appealActivity;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(List<String> list) {
        invoke2(list);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull List<String> images) {
        int i;
        String str;
        Intrinsics.checkNotNullParameter(images, "images");
        try {
            i = this.this$0.mRrId;
            Pair pair = TuplesKt.to("rrid", Integer.valueOf(i));
            str = this.this$0.mAppealContent;
            HashMap hashMapOf = MapsKt.hashMapOf(pair, TuplesKt.to("appealContent", str), TuplesKt.to("urls", images));
            CommonApiManager commonApiManager = CommonApiManager.INSTANCE;
            RequestBody covertRequestBody = AppExtendKt.covertRequestBody((Map<?, ?>) hashMapOf);
            final AppealActivity appealActivity = this.this$0;
            FlowKt.launchIn(commonApiManager.getSubmitAppeal(covertRequestBody, new HttpCallback<AppealResultBean>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.appeal.AppealActivity$postInfo$1.1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
                public void onError(int code, @Nullable String message, @Nullable String data) {
                    AppealActivity.this.dismissLoadingDialog();
                    if (AppealActivity.this.isFinishing()) {
                        return;
                    }
                    if (code != 11502) {
                        if (message == null) {
                            message = "申诉失败";
                        }
                        ToastUtil.showSuccessToast(message, false);
                    } else {
                        MessageDialog.Builder builder = (MessageDialog.Builder) ((MessageDialog.Builder) new MessageDialog.Builder(AppealActivity.this).setTitle("申诉失败").setCancelable(false)).setCanceledOnTouchOutside(false);
                        if (message == null) {
                            message = "学期已结束，不能进行申诉";
                        }
                        MessageDialog.Builder message2 = builder.setMessage(message);
                        final AppealActivity appealActivity2 = AppealActivity.this;
                        message2.setListener(new MessageDialog.OnListener() { // from class: com.zjwh.android_wh_physicalfitness.mvi.appeal.AppealActivity$postInfo$1$1$onError$1
                            @Override // com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog.OnListener
                            public void onCancel(@Nullable BaseDialog baseDialog) {
                                MessageDialog.OnListener.DefaultImpls.onCancel(this, baseDialog);
                            }

                            @Override // com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog.OnListener
                            public void onConfirm(@Nullable BaseDialog dialog) {
                                AppealActivity.this.setResult(1001);
                                AppealActivity.this.finish();
                            }
                        }).show();
                    }
                }

                @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
                public void onFinished() {
                    AppealActivity.this.dismissLoadingDialog();
                }

                @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
                public void onSuccess(@Nullable AppealResultBean result) {
                    AppealResultBean appealResultBean;
                    String str2;
                    AppealResultBean appealResultBean2;
                    ToastUtil.showSuccessToast("申诉成功", true);
                    EventBus.getDefault().post(new HistoryRefresh(true));
                    AppealActivity.this.mAppealResultBean = result;
                    Intent intent = new Intent();
                    appealResultBean = AppealActivity.this.mAppealResultBean;
                    if (appealResultBean != null) {
                        appealResultBean2 = AppealActivity.this.mAppealResultBean;
                        Intrinsics.checkNotNull(appealResultBean2);
                        str2 = appealResultBean2.getStatusInfo();
                    } else {
                        str2 = "已提交异议";
                    }
                    intent.putExtra(AppealActivity.RESULT_INFO, str2);
                    AppealActivity.this.setResult(1000, intent);
                    AppealActivity.this.finish();
                }
            }), LifecycleOwnerKt.getLifecycleScope(this.this$0));
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }
}
