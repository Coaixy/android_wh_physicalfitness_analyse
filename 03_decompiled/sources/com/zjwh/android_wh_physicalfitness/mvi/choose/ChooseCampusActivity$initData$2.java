package com.zjwh.android_wh_physicalfitness.mvi.choose;

import com.cdo.oaps.ad.Launcher;
import com.zjwh.android_wh_physicalfitness.entity.eventbus.SchoolListEvt;
import com.zjwh.android_wh_physicalfitness.utils.ToastUtil;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.greenrobot.eventbus.EventBus;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", Launcher.Method.INVOKE_CALLBACK}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ChooseCampusActivity$initData$2 extends Lambda implements Function0<Unit> {
    final /* synthetic */ ChooseCampusActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChooseCampusActivity$initData$2(ChooseCampusActivity chooseCampusActivity) {
        super(0);
        this.this$0 = chooseCampusActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ArrayList arrayList;
        ArrayList arrayList2;
        arrayList = this.this$0.schoolList;
        if (arrayList == null) {
            ToastUtil.INSTANCE.show("校区列表获取失败，请重试~");
            this.this$0.getSchoolList();
        } else {
            EventBus eventBus = EventBus.getDefault();
            arrayList2 = this.this$0.schoolList;
            eventBus.postSticky(new SchoolListEvt(arrayList2));
            SearchSchoolActivity.INSTANCE.start(this.this$0);
        }
    }
}
