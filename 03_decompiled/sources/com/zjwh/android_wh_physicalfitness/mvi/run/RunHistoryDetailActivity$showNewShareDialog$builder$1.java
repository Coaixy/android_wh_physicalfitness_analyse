package com.zjwh.android_wh_physicalfitness.mvi.run;

import com.zjwh.android_wh_physicalfitness.utils.poster.PosterGenerator;
import com.zjwh.android_wh_physicalfitness.view.dialog.ShareDialog;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\u0007\u001a\u00020\u0003H\u0016J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\u0003H\u0016¨\u0006\u000b"}, d2 = {"com/zjwh/android_wh_physicalfitness/mvi/run/RunHistoryDetailActivity$showNewShareDialog$builder$1", "Lcom/zjwh/android_wh_physicalfitness/view/dialog/ShareDialog$OnPosterActionListener;", "onChangeCityAndCode", "", "isShowCity", "", "isShowCode", "onChangeTemplate", "templateType", "", "onSavePoster", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class RunHistoryDetailActivity$showNewShareDialog$builder$1 implements ShareDialog.OnPosterActionListener {
    final /* synthetic */ RunHistoryDetailActivity this$0;

    public RunHistoryDetailActivity$showNewShareDialog$builder$1(RunHistoryDetailActivity runHistoryDetailActivity) {
        this.this$0 = runHistoryDetailActivity;
    }

    @Override // com.zjwh.android_wh_physicalfitness.view.dialog.ShareDialog.OnPosterActionListener
    public void onChangeCityAndCode(boolean isShowCity, boolean isShowCode) {
        PosterGenerator mPosterGenerator;
        this.this$0.isShowCity = isShowCity;
        this.this$0.isShowCode = isShowCode;
        mPosterGenerator = this.this$0.getMPosterGenerator();
        mPosterGenerator.setView(isShowCity, isShowCode);
    }

    @Override // com.zjwh.android_wh_physicalfitness.view.dialog.ShareDialog.OnPosterActionListener
    public void onChangeTemplate() {
        this.this$0.changeTemplate();
    }

    @Override // com.zjwh.android_wh_physicalfitness.view.dialog.ShareDialog.OnPosterActionListener
    public void onSavePoster() {
        this.this$0.savePoster();
    }

    @Override // com.zjwh.android_wh_physicalfitness.view.dialog.ShareDialog.OnPosterActionListener
    public void onChangeTemplate(int templateType) {
        this.this$0.changeCityAndCode(templateType);
    }
}
