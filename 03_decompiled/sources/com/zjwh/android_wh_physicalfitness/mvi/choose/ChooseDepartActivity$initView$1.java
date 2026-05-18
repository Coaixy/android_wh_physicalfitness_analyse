package com.zjwh.android_wh_physicalfitness.mvi.choose;

import android.text.TextUtils;
import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.zjwh.android_wh_physicalfitness.adapter.ChooseDepartAdapter;
import com.zjwh.android_wh_physicalfitness.entity.MyDepartBean;
import com.zjwh.android_wh_physicalfitness.entity.eventbus.ChooseCampusEvt;
import com.zjwh.android_wh_physicalfitness.mvi.choose.ChooseClassActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J(\u0010\u0002\u001a\u00020\u00032\u000e\u0010\u0004\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, d2 = {"com/zjwh/android_wh_physicalfitness/mvi/choose/ChooseDepartActivity$initView$1", "Lcom/chad/library/adapter/base/listener/OnItemClickListener;", "onItemClick", "", "adapter", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "view", "Landroid/view/View;", "position", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ChooseDepartActivity$initView$1 implements OnItemClickListener {
    final /* synthetic */ ChooseDepartActivity this$0;

    public ChooseDepartActivity$initView$1(ChooseDepartActivity chooseDepartActivity) {
        this.this$0 = chooseDepartActivity;
    }

    @Override // com.chad.library.adapter.base.listener.OnItemClickListener
    public void onItemClick(@NotNull BaseQuickAdapter<?, ?> adapter, @NotNull View view, int position) {
        ChooseDepartAdapter chooseDepartAdapter;
        String str;
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(view, "view");
        chooseDepartAdapter = this.this$0.mAdapter;
        MyDepartBean item = chooseDepartAdapter.getItem(position);
        if (TextUtils.isEmpty(item.getDepartment())) {
            return;
        }
        if (!item.isShowClassEnum()) {
            EventBus.getDefault().post(new ChooseCampusEvt(item));
            this.this$0.finish();
            return;
        }
        ChooseClassActivity.Companion companion = ChooseClassActivity.INSTANCE;
        ChooseDepartActivity chooseDepartActivity = this.this$0;
        int id = item.getId();
        String department = item.getDepartment();
        int rootUnid = item.getRootUnid();
        str = this.this$0.mSchoolName;
        companion.start(chooseDepartActivity, id, department, rootUnid, str);
    }
}
