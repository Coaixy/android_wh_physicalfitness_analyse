package com.zjwh.android_wh_physicalfitness.view.dialog;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.gson.reflect.TypeToken;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.common.BaseDialog;
import com.zjwh.android_wh_physicalfitness.common.action.AnimAction;
import com.zjwh.android_wh_physicalfitness.databinding.SportDialogTargetBinding;
import com.zjwh.android_wh_physicalfitness.entity.sport.TargetItemBean;
import com.zjwh.android_wh_physicalfitness.utils.GsonUtil;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u0003B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/view/dialog/SportTargetDialog;", "", "()V", "Builder", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class SportTargetDialog {

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u000b\u001a\u00020\u00002\b\u0010\f\u001a\u0004\u0018\u00010\rR\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\b¨\u0006\u000e"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/view/dialog/SportTargetDialog$Builder;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog$Builder;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "binding", "Lcom/zjwh/android_wh_physicalfitness/databinding/SportDialogTargetBinding;", "getBinding", "()Lcom/zjwh/android_wh_physicalfitness/databinding/SportDialogTargetBinding;", "binding$delegate", "Lkotlin/Lazy;", "setData", "params", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Builder extends BaseDialog.Builder<Builder> {

        /* renamed from: binding$delegate, reason: from kotlin metadata */
        @NotNull
        private final Lazy binding;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Builder(@NotNull final Context context) {
            super(context);
            Intrinsics.checkNotNullParameter(context, "context");
            this.binding = LazyKt.lazy(new Function0<SportDialogTargetBinding>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.SportTargetDialog$Builder$binding$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final SportDialogTargetBinding invoke() {
                    SportDialogTargetBinding bind = SportDialogTargetBinding.bind(LayoutInflater.from(context).inflate(R.layout.sport_dialog_target, (ViewGroup) new FrameLayout(context), false));
                    Intrinsics.checkNotNullExpressionValue(bind, "bind(...)");
                    return bind;
                }
            });
            setContentView(getBinding().getRoot());
            setAnimStyle(AnimAction.INSTANCE.getANIM_BOTTOM());
            setCancelable(true);
            setCanceledOnTouchOutside(true);
            getBinding().recyclerView.setLayoutManager(new LinearLayoutManager(getContextBuilder()));
        }

        private final SportDialogTargetBinding getBinding() {
            return (SportDialogTargetBinding) this.binding.getValue();
        }

        @NotNull
        public final Builder setData(@Nullable String params) {
            if (params != null && !StringsKt.isBlank(params) && params != null && params.length() != 0) {
                List list = (List) GsonUtil.getInstance().fromJson(params, new TypeToken<List<? extends TargetItemBean>>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.SportTargetDialog$Builder$setData$1$list$1
                }.getType());
                RecyclerView recyclerView = getBinding().recyclerView;
                final int i = R.layout.sport_target_dialog_item;
                final List mutableList = list != null ? CollectionsKt.toMutableList((Collection) list) : null;
                recyclerView.setAdapter(new BaseQuickAdapter<TargetItemBean, BaseViewHolder>(i, mutableList) { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.SportTargetDialog$Builder$setData$1$1
                    @Override // com.chad.library.adapter.base.BaseQuickAdapter
                    public void convert(@NotNull BaseViewHolder holder, @NotNull TargetItemBean item) {
                        Intrinsics.checkNotNullParameter(holder, "holder");
                        Intrinsics.checkNotNullParameter(item, "item");
                        holder.setText(R.id.tvTarget, item.getTarget());
                        ((TextView) holder.getView(R.id.tvTarget)).setCompoundDrawablesWithIntrinsicBounds(R.drawable.ic_warning, 0, 0, 0);
                    }
                });
            }
            return this;
        }
    }
}
