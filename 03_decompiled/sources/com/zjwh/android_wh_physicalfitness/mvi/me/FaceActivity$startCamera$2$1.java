package com.zjwh.android_wh_physicalfitness.mvi.me;

import android.widget.TextView;
import com.cdo.oaps.ad.Launcher;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityMineFaceBinding;
import com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.FaceViewModel;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0014\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "saveState", "Lkotlin/Pair;", "", "", Launcher.Method.INVOKE_CALLBACK}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class FaceActivity$startCamera$2$1 extends Lambda implements Function1<Pair<? extends Boolean, ? extends String>, Unit> {
    final /* synthetic */ FaceActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FaceActivity$startCamera$2$1(FaceActivity faceActivity) {
        super(1);
        this.this$0 = faceActivity;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Pair<? extends Boolean, ? extends String> pair) {
        invoke2((Pair<Boolean, String>) pair);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull Pair<Boolean, String> saveState) {
        ActivityMineFaceBinding binding;
        FaceViewModel faceViewModel;
        ActivityMineFaceBinding binding2;
        FaceViewModel faceViewModel2;
        Intrinsics.checkNotNullParameter(saveState, "saveState");
        if (saveState.getFirst().booleanValue()) {
            faceViewModel2 = this.this$0.viewModel;
            String second = saveState.getSecond();
            if (second == null) {
                second = "";
            }
            final FaceActivity faceActivity = this.this$0;
            faceViewModel2.uploadFaceImage(second, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.me.FaceActivity$startCamera$2$1.1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    ActivityMineFaceBinding binding3;
                    FaceActivity.this.dismissLoadingDialog();
                    binding3 = FaceActivity.this.getBinding();
                    binding3.faceStart.setClickable(true);
                }
            });
            return;
        }
        this.this$0.dismissLoadingDialog();
        binding = this.this$0.getBinding();
        binding.faceStart.setClickable(true);
        faceViewModel = this.this$0.viewModel;
        faceViewModel.getFaceState().setValue(3);
        binding2 = this.this$0.getBinding();
        TextView textView = binding2.faceName;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String format = String.format("录入失败,%s", Arrays.copyOf(new Object[]{saveState.getSecond()}, 1));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        textView.setText(format);
        textView.setTextColor(AppExtendKt.toResourceColor(R.color.color_warning));
    }
}
