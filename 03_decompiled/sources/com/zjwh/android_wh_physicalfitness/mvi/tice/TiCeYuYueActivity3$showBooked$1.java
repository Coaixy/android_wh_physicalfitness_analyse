package com.zjwh.android_wh_physicalfitness.mvi.tice;

import com.zjwh.android_wh_physicalfitness.adapter.TiCeYuYueAdapter3;
import com.zjwh.android_wh_physicalfitness.common.BaseDialog;
import com.zjwh.android_wh_physicalfitness.mvi.tice.TiCeContract3;
import com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0018\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0005H\u0016¨\u0006\t"}, d2 = {"com/zjwh/android_wh_physicalfitness/mvi/tice/TiCeYuYueActivity3$showBooked$1", "Lcom/zjwh/android_wh_physicalfitness/adapter/TiCeYuYueAdapter3$Callback;", "onBookingClick", "", "selectedId", "", "onCancelClick", "recordId", "cancelTimes", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class TiCeYuYueActivity3$showBooked$1 implements TiCeYuYueAdapter3.Callback {
    final /* synthetic */ TiCeYuYueActivity3 this$0;

    public TiCeYuYueActivity3$showBooked$1(TiCeYuYueActivity3 tiCeYuYueActivity3) {
        this.this$0 = tiCeYuYueActivity3;
    }

    @Override // com.zjwh.android_wh_physicalfitness.adapter.TiCeYuYueAdapter3.Callback
    public void onBookingClick(final int selectedId) {
        MessageDialog.Builder builder = new MessageDialog.Builder(this.this$0);
        builder.setMessage("确定预约该场次？");
        builder.setCancel("取消");
        builder.setConfirm("确定");
        final TiCeYuYueActivity3 tiCeYuYueActivity3 = this.this$0;
        builder.setListener(new MessageDialog.OnListener() { // from class: com.zjwh.android_wh_physicalfitness.mvi.tice.TiCeYuYueActivity3$showBooked$1$onBookingClick$1
            @Override // com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog.OnListener
            public void onCancel(@Nullable BaseDialog baseDialog) {
                MessageDialog.OnListener.DefaultImpls.onCancel(this, baseDialog);
            }

            @Override // com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog.OnListener
            public void onConfirm(@Nullable BaseDialog dialog) {
                TiCeContract3.IPresenter mPresenter;
                mPresenter = TiCeYuYueActivity3.this.getMPresenter();
                mPresenter.requestBookingClick(selectedId);
            }
        });
        builder.show();
    }

    @Override // com.zjwh.android_wh_physicalfitness.adapter.TiCeYuYueAdapter3.Callback
    public void onCancelClick(final int recordId, int cancelTimes) {
        if (cancelTimes == -1) {
            MessageDialog.Builder builder = new MessageDialog.Builder(this.this$0);
            builder.setMessage("是否确定取消？");
            builder.setCancel("取消");
            builder.setConfirm("确定");
            final TiCeYuYueActivity3 tiCeYuYueActivity3 = this.this$0;
            builder.setListener(new MessageDialog.OnListener() { // from class: com.zjwh.android_wh_physicalfitness.mvi.tice.TiCeYuYueActivity3$showBooked$1$onCancelClick$1
                @Override // com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog.OnListener
                public void onCancel(@Nullable BaseDialog baseDialog) {
                    MessageDialog.OnListener.DefaultImpls.onCancel(this, baseDialog);
                }

                @Override // com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog.OnListener
                public void onConfirm(@Nullable BaseDialog dialog) {
                    TiCeContract3.IPresenter mPresenter;
                    mPresenter = TiCeYuYueActivity3.this.getMPresenter();
                    mPresenter.requestBookingCancel(recordId);
                }
            });
            builder.show();
            return;
        }
        if (cancelTimes == 0) {
            MessageDialog.Builder builder2 = new MessageDialog.Builder(this.this$0);
            builder2.setMessage("已达取消次数上限，无法取消");
            builder2.setCancel("");
            builder2.setConfirm("确定");
            builder2.show();
            return;
        }
        MessageDialog.Builder builder3 = new MessageDialog.Builder(this.this$0);
        builder3.setMessage("取消预约次数剩余" + cancelTimes + "次，是否确定取消？");
        builder3.setCancel("取消");
        builder3.setConfirm("确定");
        final TiCeYuYueActivity3 tiCeYuYueActivity32 = this.this$0;
        builder3.setListener(new MessageDialog.OnListener() { // from class: com.zjwh.android_wh_physicalfitness.mvi.tice.TiCeYuYueActivity3$showBooked$1$onCancelClick$2
            @Override // com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog.OnListener
            public void onCancel(@Nullable BaseDialog baseDialog) {
                MessageDialog.OnListener.DefaultImpls.onCancel(this, baseDialog);
            }

            @Override // com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog.OnListener
            public void onConfirm(@Nullable BaseDialog dialog) {
                TiCeContract3.IPresenter mPresenter;
                mPresenter = TiCeYuYueActivity3.this.getMPresenter();
                mPresenter.requestBookingCancel(recordId);
            }
        });
        builder3.show();
    }
}
