package com.zjwh.android_wh_physicalfitness.mvi.appeal;

import com.cdo.oaps.ad.Launcher;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityAppealBinding;
import com.zjwh.android_wh_physicalfitness.utils.ToastUtil;
import com.zjwh.android_wh_physicalfitness.utils.Utils;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", Launcher.Method.INVOKE_CALLBACK}, k = 3, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAppealActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppealActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/appeal/AppealActivity$initData$1\n+ 2 Strings.kt\nkotlin/text/StringsKt__StringsKt\n*L\n1#1,298:1\n107#2:299\n79#2,22:300\n*S KotlinDebug\n*F\n+ 1 AppealActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/appeal/AppealActivity$initData$1\n*L\n57#1:299\n57#1:300,22\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class AppealActivity$initData$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ AppealActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppealActivity$initData$1(AppealActivity appealActivity) {
        super(0);
        this.this$0 = appealActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ActivityAppealBinding binding;
        String str;
        ActivityAppealBinding binding2;
        AppealActivity appealActivity = this.this$0;
        binding = appealActivity.getBinding();
        String obj = binding.etAppeal.getText().toString();
        int length = obj.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean z2 = Intrinsics.compare((int) obj.charAt(!z ? i : length), 32) <= 0;
            if (z) {
                if (!z2) {
                    break;
                } else {
                    length--;
                }
            } else if (z2) {
                i++;
            } else {
                z = true;
            }
        }
        appealActivity.mAppealContent = obj.subSequence(i, length + 1).toString();
        str = this.this$0.mAppealContent;
        if (Utils.containsEmoji(str)) {
            ToastUtil.show(R.string.txt_no_emoji);
            return;
        }
        binding2 = this.this$0.getBinding();
        if (binding2.etAppeal.getText().toString().length() == 0) {
            ToastUtil.INSTANCE.show("请填写申诉理由");
        } else {
            this.this$0.postInfo();
        }
    }
}
