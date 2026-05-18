package com.zjwh.android_wh_physicalfitness.mvi.home;

import com.cdo.oaps.ad.Launcher;
import com.igexin.push.g.q;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityInterestLabelBinding;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", q.f, "", Launcher.Method.INVOKE_CALLBACK}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class InterestLabelActivity$initData$1 extends Lambda implements Function1<Integer, Unit> {
    final /* synthetic */ InterestLabelActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InterestLabelActivity$initData$1(InterestLabelActivity interestLabelActivity) {
        super(1);
        this.this$0 = interestLabelActivity;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i) {
        ActivityInterestLabelBinding binding;
        ActivityInterestLabelBinding binding2;
        ActivityInterestLabelBinding binding3;
        binding = this.this$0.getBinding();
        binding.tvStart.setEnabled(i > 3);
        if (i > 3) {
            binding3 = this.this$0.getBinding();
            binding3.tvStart.setText("马上开启运动世界");
        } else {
            binding2 = this.this$0.getBinding();
            binding2.tvStart.setText("至少关注4个兴趣哦！");
        }
    }
}
