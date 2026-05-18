package com.zjwh.android_wh_physicalfitness.view.dialog;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.common.BaseDialog;
import com.zjwh.android_wh_physicalfitness.common.action.AnimAction;
import com.zjwh.android_wh_physicalfitness.databinding.DialogGymTrainingImageBinding;
import com.zjwh.android_wh_physicalfitness.entity.ImageInfo;
import com.zjwh.android_wh_physicalfitness.view.dialog.GymTrainingImageDialog;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u0003B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/view/dialog/GymTrainingImageDialog;", "", "()V", "Builder", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class GymTrainingImageDialog {

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0014\u0010\r\u001a\u00020\u00002\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fR\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/view/dialog/GymTrainingImageDialog$Builder;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog$Builder;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "binding", "Lcom/zjwh/android_wh_physicalfitness/databinding/DialogGymTrainingImageBinding;", "getBinding", "()Lcom/zjwh/android_wh_physicalfitness/databinding/DialogGymTrainingImageBinding;", "binding$delegate", "Lkotlin/Lazy;", "imageAdapter", "Lcom/zjwh/android_wh_physicalfitness/view/dialog/GymTrainingImageAdapter;", "setImageData", "images", "", "Lcom/zjwh/android_wh_physicalfitness/entity/ImageInfo;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Builder extends BaseDialog.Builder<Builder> {

        /* renamed from: binding$delegate, reason: from kotlin metadata */
        @NotNull
        private final Lazy binding;

        @NotNull
        private final GymTrainingImageAdapter imageAdapter;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Builder(@NotNull final Context context) {
            super(context);
            Intrinsics.checkNotNullParameter(context, "context");
            this.binding = LazyKt.lazy(new Function0<DialogGymTrainingImageBinding>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.GymTrainingImageDialog$Builder$binding$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final DialogGymTrainingImageBinding invoke() {
                    DialogGymTrainingImageBinding bind = DialogGymTrainingImageBinding.bind(LayoutInflater.from(context).inflate(R.layout.dialog_gym_training_image, (ViewGroup) new FrameLayout(context), false));
                    Intrinsics.checkNotNullExpressionValue(bind, "bind(...)");
                    return bind;
                }
            });
            GymTrainingImageAdapter gymTrainingImageAdapter = new GymTrainingImageAdapter();
            this.imageAdapter = gymTrainingImageAdapter;
            setContentView(getBinding().getRoot());
            setAnimStyle(AnimAction.INSTANCE.getANIM_BOTTOM());
            DialogGymTrainingImageBinding binding = getBinding();
            binding.ivClose.setOnClickListener(new View.OnClickListener() { // from class: rs
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    GymTrainingImageDialog.Builder.lambda$2$lambda$0(GymTrainingImageDialog.Builder.this, view);
                }
            });
            RecyclerView recyclerView = binding.rvImages;
            recyclerView.setLayoutManager(new LinearLayoutManager(context));
            recyclerView.setAdapter(gymTrainingImageAdapter);
        }

        private final DialogGymTrainingImageBinding getBinding() {
            return (DialogGymTrainingImageBinding) this.binding.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void lambda$2$lambda$0(Builder this$0, View view) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            this$0.dismiss();
        }

        @NotNull
        public final Builder setImageData(@NotNull List<ImageInfo> images) {
            Intrinsics.checkNotNullParameter(images, "images");
            this.imageAdapter.setList(images);
            return this;
        }
    }
}
