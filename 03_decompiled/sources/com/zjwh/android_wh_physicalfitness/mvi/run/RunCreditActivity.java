package com.zjwh.android_wh_physicalfitness.mvi.run;

import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.exifinterface.media.ExifInterface;
import com.huawei.hms.ads.jsb.constant.Constant;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.common.BaseDialog;
import com.zjwh.android_wh_physicalfitness.common.BaseRunActivity;
import com.zjwh.android_wh_physicalfitness.config.MyKey;
import com.zjwh.android_wh_physicalfitness.entity.GetDrawChanceBean;
import com.zjwh.android_wh_physicalfitness.mvi.run.CreditRunContract;
import com.zjwh.android_wh_physicalfitness.mvi.run.CreditRunContract.IPresenter;
import com.zjwh.android_wh_physicalfitness.mvi.run.RunHistoryActivity;
import com.zjwh.android_wh_physicalfitness.utils.GsonUtil;
import com.zjwh.android_wh_physicalfitness.utils.SPUtils;
import com.zjwh.android_wh_physicalfitness.utils.Utils;
import com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog;
import com.zjwh.android_wh_physicalfitness.view.dialog.SportTargetDialog;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b&\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u00032\u00020\u0004B\u0005¢\u0006\u0002\u0010\u0005J\b\u0010\b\u001a\u00020\tH\u0014J\u0012\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0014J\u0018\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\tH\u0016J\b\u0010\u0011\u001a\u00020\u000bH\u0016J\b\u0010\u0012\u001a\u00020\u000bH\u0016J$\u0010\u0013\u001a\u00020\u000b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J8\u0010\u0013\u001a\u00020\u000b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u00152\b\u0010\u001a\u001a\u0004\u0018\u00010\u0015H\u0016J$\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u00182\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0015H\u0016R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/run/RunCreditActivity;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/zjwh/android_wh_physicalfitness/mvi/run/CreditRunContract$IPresenter;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseRunActivity;", "Lcom/zjwh/android_wh_physicalfitness/mvi/run/CreditRunContract$IView;", "()V", "dialog", "Lcom/zjwh/android_wh_physicalfitness/view/dialog/SportTargetDialog$Builder;", "getDistance", "", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "showErrorDialog", "latitude", "longitude", "showHandleNetworkTime", "showTarget", "showUploadFailed", "title", "", "message", "recordId", "", "negative", "positive", "uploadSuccess", "bean", "Lcom/zjwh/android_wh_physicalfitness/entity/GetDrawChanceBean;", Constant.MAP_KEY_UUID, "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public abstract class RunCreditActivity<T extends CreditRunContract.IPresenter> extends BaseRunActivity<T> implements CreditRunContract.IView {

    @Nullable
    private SportTargetDialog.Builder dialog;

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseRunActivity
    public double getDistance() {
        return ((CreditRunContract.IPresenter) getPresenter()).getValidDistance();
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ((CreditRunContract.IPresenter) getPresenter()).initXBeacon();
        setCardLayoutVisibility(true);
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.run.CreditRunContract.IView
    public void showErrorDialog(double latitude, double longitude) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract.IView
    public void showHandleNetworkTime() {
        MessageDialog.Builder mNetworkTimeDialog;
        if (isFinishing()) {
            return;
        }
        if (getMNetworkTimeDialog() == null || !((mNetworkTimeDialog = getMNetworkTimeDialog()) == null || mNetworkTimeDialog.isShowing())) {
            setMNetworkTimeDialog(new MessageDialog.Builder(this));
            MessageDialog.Builder mNetworkTimeDialog2 = getMNetworkTimeDialog();
            if (mNetworkTimeDialog2 != null) {
            }
            MessageDialog.Builder mNetworkTimeDialog3 = getMNetworkTimeDialog();
            if (mNetworkTimeDialog3 != null) {
            }
            MessageDialog.Builder mNetworkTimeDialog4 = getMNetworkTimeDialog();
            if (mNetworkTimeDialog4 != null) {
                mNetworkTimeDialog4.setTitle("提示");
            }
            MessageDialog.Builder mNetworkTimeDialog5 = getMNetworkTimeDialog();
            if (mNetworkTimeDialog5 != null) {
                mNetworkTimeDialog5.setMessage("为了您跑步记录的有效性，请修改为准确的北京时间后再上传记录");
            }
            MessageDialog.Builder mNetworkTimeDialog6 = getMNetworkTimeDialog();
            if (mNetworkTimeDialog6 != null) {
                mNetworkTimeDialog6.setConfirm("好的");
            }
            MessageDialog.Builder mNetworkTimeDialog7 = getMNetworkTimeDialog();
            if (mNetworkTimeDialog7 != null) {
                mNetworkTimeDialog7.setListener(new MessageDialog.OnListener(this) { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.RunCreditActivity$showHandleNetworkTime$1
                    final /* synthetic */ RunCreditActivity<T> this$0;

                    {
                        this.this$0 = this;
                    }

                    @Override // com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog.OnListener
                    public void onCancel(@Nullable BaseDialog baseDialog) {
                        MessageDialog.OnListener.DefaultImpls.onCancel(this, baseDialog);
                    }

                    @Override // com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog.OnListener
                    public void onConfirm(@Nullable BaseDialog dialog) {
                        RunHistoryActivity.Companion companion = RunHistoryActivity.INSTANCE;
                        Activity scanForActivity = Utils.scanForActivity(this.this$0);
                        Intrinsics.checkNotNullExpressionValue(scanForActivity, "scanForActivity(...)");
                        companion.start(scanForActivity);
                        SPUtils.removeParam(MyKey.RUN_RESTART_COUNT);
                        this.this$0.finish();
                    }
                });
            }
            MessageDialog.Builder mNetworkTimeDialog8 = getMNetworkTimeDialog();
            if (mNetworkTimeDialog8 != null) {
                mNetworkTimeDialog8.show();
            }
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseRunActivity
    public void showTarget() {
        if (this.dialog == null) {
            this.dialog = new SportTargetDialog.Builder(this).setData(GsonUtil.getInstance().toJson(((CreditRunContract.IPresenter) getPresenter()).getTargetData()));
        }
        SportTargetDialog.Builder builder = this.dialog;
        Intrinsics.checkNotNull(builder);
        if (builder.isShowing()) {
            return;
        }
        SportTargetDialog.Builder builder2 = this.dialog;
        Intrinsics.checkNotNull(builder2);
        builder2.show();
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.run.CreditRunContract.IView
    public void showUploadFailed(@Nullable String title, @Nullable String message, int recordId) {
        showUploadFailed(title, message, recordId, getString(R.string.upload_later), getString(R.string.upload_again));
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.run.CreditRunContract.IView
    public void uploadSuccess(int recordId, @Nullable GetDrawChanceBean bean, @Nullable String uuid) {
        if (bean == null) {
            RunHistoryDetailActivity.INSTANCE.start((Activity) this, 1, uuid, false, true);
        } else if (bean.getRrid() <= 0) {
            RunHistoryDetailActivity.INSTANCE.start(this, recordId, bean, false, -1, false);
        } else {
            RunHistoryDetailActivity.INSTANCE.start(this, -1, bean, true, 1, bean.getUuid(), bean.getRrid(), true);
        }
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.zjwh.android_wh_physicalfitness.mvi.run.CreditRunContract.IView
    public void showUploadFailed(@Nullable String title, @Nullable String message, int recordId, @Nullable String negative, @Nullable String positive) {
        MessageDialog.Builder mUploadFailedDialog;
        MessageDialog.Builder mUploadFailedDialog2;
        MessageDialog.Builder mUploadFailedDialog3;
        if (isFinishing()) {
            return;
        }
        try {
            if (getMUploadFailedDialog() != null && ((mUploadFailedDialog3 = getMUploadFailedDialog()) == null || mUploadFailedDialog3.isShowing())) {
                return;
            }
            setMUploadFailedDialog(new MessageDialog.Builder(this));
            MessageDialog.Builder mUploadFailedDialog4 = getMUploadFailedDialog();
            if (mUploadFailedDialog4 != null) {
            }
            MessageDialog.Builder mUploadFailedDialog5 = getMUploadFailedDialog();
            if (mUploadFailedDialog5 != null) {
            }
            if (!TextUtils.isEmpty(title) && (mUploadFailedDialog2 = getMUploadFailedDialog()) != null) {
                mUploadFailedDialog2.setTitle(title);
            }
            if (!TextUtils.isEmpty(message) && (mUploadFailedDialog = getMUploadFailedDialog()) != null) {
                mUploadFailedDialog.setMessage(message);
            }
            MessageDialog.Builder mUploadFailedDialog6 = getMUploadFailedDialog();
            if (mUploadFailedDialog6 != null) {
                mUploadFailedDialog6.setListener(new MessageDialog.OnListener(this) { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.RunCreditActivity$showUploadFailed$1
                    final /* synthetic */ RunCreditActivity<T> this$0;

                    {
                        this.this$0 = this;
                    }

                    @Override // com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog.OnListener
                    public void onCancel(@Nullable BaseDialog dialog) {
                        this.this$0.finishRun();
                    }

                    @Override // com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog.OnListener
                    public void onConfirm(@Nullable BaseDialog dialog) {
                        RunHistoryActivity.Companion companion = RunHistoryActivity.INSTANCE;
                        Activity scanForActivity = Utils.scanForActivity(this.this$0);
                        Intrinsics.checkNotNullExpressionValue(scanForActivity, "scanForActivity(...)");
                        companion.start(scanForActivity);
                        SPUtils.removeParam(MyKey.RUN_RESTART_COUNT);
                        this.this$0.finish();
                    }
                });
            }
            MessageDialog.Builder mUploadFailedDialog7 = getMUploadFailedDialog();
            if (mUploadFailedDialog7 != null) {
                mUploadFailedDialog7.show();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
