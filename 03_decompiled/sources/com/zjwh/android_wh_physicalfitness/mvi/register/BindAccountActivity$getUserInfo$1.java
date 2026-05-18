package com.zjwh.android_wh_physicalfitness.mvi.register;

import androidx.lifecycle.LifecycleOwnerKt;
import com.cdo.oaps.ad.Launcher;
import com.zjwh.android_wh_physicalfitness.net.CommonApiManager;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;

@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "s", "", "i", "", Launcher.Method.INVOKE_CALLBACK}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class BindAccountActivity$getUserInfo$1 extends Lambda implements Function2<String, Integer, Unit> {
    final /* synthetic */ BindAccountActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BindAccountActivity$getUserInfo$1(BindAccountActivity bindAccountActivity) {
        super(2);
        this.this$0 = bindAccountActivity;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(String str, Integer num) {
        invoke(str, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(@Nullable String str, int i) {
        try {
            CommonApiManager commonApiManager = CommonApiManager.INSTANCE;
            if (str == null) {
                str = "";
            }
            FlowKt.launchIn(CommonApiManager.getKeepReceipt$default(commonApiManager, str, 2, 0, null, i, 12, null), LifecycleOwnerKt.getLifecycleScope(this.this$0));
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }
}
