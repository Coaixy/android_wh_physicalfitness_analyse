package com.zjwh.android_wh_physicalfitness.mvi.register;

import android.text.TextUtils;
import com.cdo.oaps.ad.Launcher;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityBindAccountBinding;
import com.zjwh.android_wh_physicalfitness.utils.Utils;
import com.zjwh.android_wh_physicalfitness.view.dialog.RollSelectDialog;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", Launcher.Method.INVOKE_CALLBACK}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class BindAccountActivity$onClick$1$5 extends Lambda implements Function0<Unit> {
    final /* synthetic */ BindAccountActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BindAccountActivity$onClick$1$5(BindAccountActivity bindAccountActivity) {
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
        ActivityBindAccountBinding binding;
        try {
            final ArrayList<String> yearData = Utils.getYearData(10);
            binding = this.this$0.getBinding();
            String obj = StringsKt.trim((CharSequence) binding.tvEnterYear.getText().toString()).toString();
            if (TextUtils.isEmpty(obj)) {
                obj = yearData.get(8);
            }
            String str = obj;
            BindAccountActivity bindAccountActivity = this.this$0;
            String obj2 = bindAccountActivity.getResources().getText(R.string.txt_sel_entrance_year).toString();
            Intrinsics.checkNotNull(yearData);
            final BindAccountActivity bindAccountActivity2 = this.this$0;
            new RollSelectDialog.Builder(bindAccountActivity, obj2, yearData, str, new Function1<Integer, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.register.BindAccountActivity$onClick$1$5.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@Nullable Integer num) {
                    ActivityBindAccountBinding binding2;
                    ArrayList<String> arrayList = yearData;
                    Intrinsics.checkNotNull(num);
                    String str2 = arrayList.get(num.intValue());
                    binding2 = bindAccountActivity2.getBinding();
                    binding2.tvEnterYear.setText(str2);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                    invoke2(num);
                    return Unit.INSTANCE;
                }
            }).show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
