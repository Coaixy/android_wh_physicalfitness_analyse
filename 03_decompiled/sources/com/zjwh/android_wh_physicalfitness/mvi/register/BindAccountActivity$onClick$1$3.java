package com.zjwh.android_wh_physicalfitness.mvi.register;

import com.cdo.oaps.ad.Launcher;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityBindAccountBinding;
import com.zjwh.android_wh_physicalfitness.entity.database.UserInfo;
import com.zjwh.android_wh_physicalfitness.mvi.choose.ChooseDepartActivity;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", Launcher.Method.INVOKE_CALLBACK}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class BindAccountActivity$onClick$1$3 extends Lambda implements Function0<Unit> {
    final /* synthetic */ BindAccountActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BindAccountActivity$onClick$1$3(BindAccountActivity bindAccountActivity) {
        super(0);
        this.this$0 = bindAccountActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        UserInfo userInfo;
        UserInfo userInfo2;
        int i;
        ActivityBindAccountBinding binding;
        userInfo = this.this$0.mUserInfo;
        if (userInfo != null) {
            userInfo2 = this.this$0.mUserInfo;
            Intrinsics.checkNotNull(userInfo2);
            if (userInfo2.isHasEnum()) {
                ChooseDepartActivity.Companion companion = ChooseDepartActivity.INSTANCE;
                BindAccountActivity bindAccountActivity = this.this$0;
                i = bindAccountActivity.mUnId;
                binding = this.this$0.getBinding();
                companion.start(bindAccountActivity, i, StringsKt.trim((CharSequence) binding.tvCampus.getText().toString()).toString());
            }
        }
    }
}
