package com.zjwh.android_wh_physicalfitness.mvi.me;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityMineFaceBinding;
import com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.FaceViewModel;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import java.util.ArrayList;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.mvi.me.FaceActivity$updateCameraUi$1$1", f = "FaceActivity.kt", i = {}, l = {MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_HTTP_REQ_FINSIH_TIME}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class FaceActivity$updateCameraUi$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ActivityMineFaceBinding $this_with;
    int label;
    final /* synthetic */ FaceActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FaceActivity$updateCameraUi$1$1(FaceActivity faceActivity, ActivityMineFaceBinding activityMineFaceBinding, Continuation<? super FaceActivity$updateCameraUi$1$1> continuation) {
        super(2, continuation);
        this.this$0 = faceActivity;
        this.$this_with = activityMineFaceBinding;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new FaceActivity$updateCameraUi$1$1(this.this$0, this.$this_with, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        FaceViewModel faceViewModel;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            faceViewModel = this.this$0.viewModel;
            MutableStateFlow<Integer> faceState = faceViewModel.getFaceState();
            final ActivityMineFaceBinding activityMineFaceBinding = this.$this_with;
            final FaceActivity faceActivity = this.this$0;
            FlowCollector<? super Integer> flowCollector = new FlowCollector() { // from class: com.zjwh.android_wh_physicalfitness.mvi.me.FaceActivity$updateCameraUi$1$1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit(((Number) obj2).intValue(), (Continuation<? super Unit>) continuation);
                }

                @Nullable
                public final Object emit(int i2, @NotNull Continuation<? super Unit> continuation) {
                    ActivityMineFaceBinding binding;
                    TextView faceStart = ActivityMineFaceBinding.this.faceStart;
                    Intrinsics.checkNotNullExpressionValue(faceStart, "faceStart");
                    faceStart.setVisibility(i2 != 1 && i2 != 5 ? 0 : 8);
                    TextView faceRetry = ActivityMineFaceBinding.this.faceRetry;
                    Intrinsics.checkNotNullExpressionValue(faceRetry, "faceRetry");
                    faceRetry.setVisibility(i2 == 2 ? 0 : 8);
                    TextView faceCapture = ActivityMineFaceBinding.this.faceCapture;
                    Intrinsics.checkNotNullExpressionValue(faceCapture, "faceCapture");
                    faceCapture.setVisibility(i2 == 1 ? 0 : 8);
                    TextView textView = ActivityMineFaceBinding.this.faceNameTip;
                    Intrinsics.checkNotNull(textView);
                    textView.setVisibility(i2 == 2 ? 4 : 0);
                    String str = "";
                    textView.setText((i2 == 0 || i2 == 1 || i2 == 3) ? "请正视摄像头，确保光线充足" : (i2 == 4 || i2 == 5) ? "如需重录，请联系老师" : "");
                    ImageView ivAgree = ActivityMineFaceBinding.this.ivAgree;
                    Intrinsics.checkNotNullExpressionValue(ivAgree, "ivAgree");
                    TextView tvAgreement = ActivityMineFaceBinding.this.tvAgreement;
                    Intrinsics.checkNotNullExpressionValue(tvAgreement, "tvAgreement");
                    AppExtendKt.setVis((ArrayList<View>) CollectionsKt.arrayListOf(ivAgree, tvAgreement), i2 == 0 ? 0 : 4);
                    ConstraintLayout faceTipIv = ActivityMineFaceBinding.this.faceTipIv;
                    Intrinsics.checkNotNullExpressionValue(faceTipIv, "faceTipIv");
                    faceTipIv.setVisibility(i2 == 2 || i2 == 4 || i2 == 5 ? 4 : 0);
                    binding = faceActivity.getBinding();
                    TextView textView2 = binding.faceName;
                    if (i2 == 1) {
                        textView2.setTextColor(AppExtendKt.toResourceColor(R.color.color_text_bright));
                        textView2.setText("请进行拍照录入");
                    } else if (i2 == 2) {
                        textView2.setTextColor(AppExtendKt.toResourceColor(R.color.color_text_bright));
                        textView2.setText("请确认照片");
                    } else if (i2 == 4) {
                        textView2.setTextColor(AppExtendKt.toResourceColor(R.color.color_primary));
                        textView2.setText("录入成功");
                    }
                    ActivityMineFaceBinding.this.faceOval.setImageResource(i2 != 2 ? i2 != 3 ? R.drawable.mine_shape_blue_face : R.drawable.mine_shape_red_face : R.drawable.mine_shape_gray_face);
                    TextView textView3 = ActivityMineFaceBinding.this.faceStart;
                    if (i2 == 0) {
                        str = "开始录入";
                    } else if (i2 == 2) {
                        str = "确认";
                    } else if (i2 == 3) {
                        str = "重新录入";
                    } else if (i2 == 4) {
                        str = "完成";
                    }
                    textView3.setText(str);
                    return Unit.INSTANCE;
                }
            };
            this.label = 1;
            if (faceState.collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        throw new KotlinNothingValueException();
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((FaceActivity$updateCameraUi$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
