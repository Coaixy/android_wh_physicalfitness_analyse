package com.zjwh.android_wh_physicalfitness.view.dialog;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.huawei.openalliance.ad.constant.br;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.common.BaseDialog;
import com.zjwh.android_wh_physicalfitness.databinding.DialogRunningAreaBinding;
import com.zjwh.android_wh_physicalfitness.entity.RunAreaModels;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.view.dialog.MenuDialog;
import com.zjwh.android_wh_physicalfitness.view.dialog.RunningAreaDialog;
import java.util.Collection;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0005"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/view/dialog/RunningAreaDialog;", "", "()V", "Builder", "OnListener", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class RunningAreaDialog {

    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0018B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0016\u0010\u0010\u001a\u00020\u00002\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012J\u0010\u0010\u0014\u001a\u00020\u00002\b\u0010\f\u001a\u0004\u0018\u00010\rJ\u000e\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u0017R\u001b\u0010\u0006\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/view/dialog/RunningAreaDialog$Builder;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog$Builder;", "Lcom/zjwh/android_wh_physicalfitness/view/dialog/MenuDialog$Builder;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "binding", "Lcom/zjwh/android_wh_physicalfitness/databinding/DialogRunningAreaBinding;", "getBinding", "()Lcom/zjwh/android_wh_physicalfitness/databinding/DialogRunningAreaBinding;", "binding$delegate", "Lkotlin/Lazy;", br.f.s, "Lcom/zjwh/android_wh_physicalfitness/view/dialog/RunningAreaDialog$OnListener;", "mAdapter", "Lcom/zjwh/android_wh_physicalfitness/view/dialog/RunningAreaDialog$Builder$RunningAreaAdapter;", "setData", "list", "", "Lcom/zjwh/android_wh_physicalfitness/entity/RunAreaModels;", "setListener", "setSelectedPosition", "position", "", "RunningAreaAdapter", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Builder extends BaseDialog.Builder<MenuDialog.Builder> {

        /* renamed from: binding$delegate, reason: from kotlin metadata */
        @NotNull
        private final Lazy binding;

        @Nullable
        private OnListener listener;

        @NotNull
        private final RunningAreaAdapter mAdapter;

        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0002H\u0014J\u0006\u0010\u000b\u001a\u00020\u0006J\u000e\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u0006R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/view/dialog/RunningAreaDialog$Builder$RunningAreaAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/zjwh/android_wh_physicalfitness/entity/RunAreaModels;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "()V", "selectedPosition", "", "convert", "", "holder", "item", "getSelectedPosition", "setSelectedPosition", "position", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nRunningAreaDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RunningAreaDialog.kt\ncom/zjwh/android_wh_physicalfitness/view/dialog/RunningAreaDialog$Builder$RunningAreaAdapter\n+ 2 Color.kt\nandroidx/core/graphics/ColorKt\n*L\n1#1,108:1\n470#2:109\n470#2:110\n*S KotlinDebug\n*F\n+ 1 RunningAreaDialog.kt\ncom/zjwh/android_wh_physicalfitness/view/dialog/RunningAreaDialog$Builder$RunningAreaAdapter\n*L\n88#1:109\n89#1:110\n*E\n"})
        public static final class RunningAreaAdapter extends BaseQuickAdapter<RunAreaModels, BaseViewHolder> {
            private int selectedPosition;

            public RunningAreaAdapter() {
                super(R.layout.item_dialog_running_area, null, 2, null);
            }

            public final int getSelectedPosition() {
                return this.selectedPosition;
            }

            public final void setSelectedPosition(int position) {
                this.selectedPosition = position;
                notifyDataSetChanged();
            }

            @Override // com.chad.library.adapter.base.BaseQuickAdapter
            public void convert(@NotNull BaseViewHolder holder, @NotNull RunAreaModels item) {
                int parseColor;
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(item, "item");
                holder.setText(R.id.tv_picker_name, item.getName());
                int i = R.id.tv_picker_name;
                if (this.selectedPosition == holder.getAdapterPosition()) {
                    parseColor = Color.parseColor("#FF15CD85");
                } else {
                    parseColor = Color.parseColor(!item.getValid() ? "#FFCCCCCC" : "#FF666666");
                }
                holder.setTextColor(i, parseColor);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Builder(@NotNull final Context context) {
            super(context);
            Intrinsics.checkNotNullParameter(context, "context");
            this.binding = LazyKt.lazy(new Function0<DialogRunningAreaBinding>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.RunningAreaDialog$Builder$binding$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final DialogRunningAreaBinding invoke() {
                    DialogRunningAreaBinding bind = DialogRunningAreaBinding.bind(LayoutInflater.from(context).inflate(R.layout.dialog_running_area, (ViewGroup) new FrameLayout(context), false));
                    Intrinsics.checkNotNullExpressionValue(bind, "bind(...)");
                    return bind;
                }
            });
            RunningAreaAdapter runningAreaAdapter = new RunningAreaAdapter();
            this.mAdapter = runningAreaAdapter;
            setContentView(getBinding().getRoot());
            ImageView selectSportClose = getBinding().selectSportClose;
            Intrinsics.checkNotNullExpressionValue(selectSportClose, "selectSportClose");
            AppExtendKt.setOnClickListen$default(selectSportClose, 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.RunningAreaDialog.Builder.1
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
                    Builder.this.dismiss();
                }
            }, 1, null);
            getBinding().runningAreaRecycler.setLayoutManager(new LinearLayoutManager(getContextBuilder()));
            getBinding().runningAreaRecycler.setAdapter(runningAreaAdapter);
            runningAreaAdapter.setOnItemClickListener(new OnItemClickListener() { // from class: br0
                @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                    RunningAreaDialog.Builder._init_$lambda$0(RunningAreaDialog.Builder.this, baseQuickAdapter, view, i);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$0(Builder this$0, BaseQuickAdapter baseQuickAdapter, View view, int i) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(baseQuickAdapter, "<anonymous parameter 0>");
            Intrinsics.checkNotNullParameter(view, "<anonymous parameter 1>");
            if (!this$0.mAdapter.getData().get(i).getValid()) {
                AppExtendKt.toast("当前跑区不在有效时间内");
                return;
            }
            this$0.mAdapter.setSelectedPosition(i);
            OnListener onListener = this$0.listener;
            if (onListener != null) {
                onListener.onSelectRunningArea(this$0.getDialog(), this$0.mAdapter.getData().get(i), this$0.mAdapter.getSelectedPosition());
            }
            this$0.dismiss();
        }

        private final DialogRunningAreaBinding getBinding() {
            return (DialogRunningAreaBinding) this.binding.getValue();
        }

        @NotNull
        public final Builder setData(@Nullable Collection<RunAreaModels> list) {
            this.mAdapter.setList(list);
            return this;
        }

        @NotNull
        public final Builder setListener(@Nullable OnListener listener) {
            this.listener = listener;
            return this;
        }

        @NotNull
        public final Builder setSelectedPosition(int position) {
            this.mAdapter.setSelectedPosition(position);
            return this;
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\"\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH&¨\u0006\u000b"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/view/dialog/RunningAreaDialog$OnListener;", "", "onCancel", "", "dialog", "Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog;", "onSelectRunningArea", "data", "Lcom/zjwh/android_wh_physicalfitness/entity/RunAreaModels;", "selectedPosition", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface OnListener {

        @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
        public static final class DefaultImpls {
            public static void onCancel(@NotNull OnListener onListener, @Nullable BaseDialog baseDialog) {
            }
        }

        void onCancel(@Nullable BaseDialog dialog);

        void onSelectRunningArea(@Nullable BaseDialog dialog, @NotNull RunAreaModels data, int selectedPosition);
    }
}
