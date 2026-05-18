package com.zjwh.android_wh_physicalfitness.mvi.me;

import androidx.camera.view.PreviewView;
import androidx.lifecycle.LifecycleOwnerKt;
import com.cdo.oaps.ad.Launcher;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityMineFaceBinding;
import com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.FaceViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", Launcher.Method.INVOKE_CALLBACK}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class FaceActivity$initData$3 extends Lambda implements Function0<Unit> {
    final /* synthetic */ FaceActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FaceActivity$initData$3(FaceActivity faceActivity) {
        super(0);
        this.this$0 = faceActivity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$0(FaceActivity this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this$0), null, null, new FaceActivity$initData$3$1$1(this$0, null), 3, null);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        FaceViewModel faceViewModel;
        ActivityMineFaceBinding binding;
        ActivityMineFaceBinding binding2;
        faceViewModel = this.this$0.viewModel;
        faceViewModel.getFaceState().setValue(1);
        binding = this.this$0.getBinding();
        binding.faceStartTip.setImageResource(R.drawable.mine_ic_face_preview);
        binding2 = this.this$0.getBinding();
        PreviewView previewView = binding2.previewView;
        final FaceActivity faceActivity = this.this$0;
        previewView.post(new Runnable() { // from class: com.zjwh.android_wh_physicalfitness.mvi.me.OooO00o
            @Override // java.lang.Runnable
            public final void run() {
                FaceActivity$initData$3.invoke$lambda$0(FaceActivity.this);
            }
        });
    }
}
