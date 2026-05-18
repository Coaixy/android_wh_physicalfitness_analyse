package com.zjwh.android_wh_physicalfitness.view.dialog;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.ColorRes;
import androidx.annotation.StringRes;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.alipay.sdk.widget.d;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.huawei.hms.ads.jsb.constant.Constant;
import com.huawei.openalliance.ad.constant.br;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.common.BaseDialog;
import com.zjwh.android_wh_physicalfitness.common.action.AnimAction;
import com.zjwh.android_wh_physicalfitness.entity.PermissionsEntity;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.view.SWItemDecoration;
import com.zjwh.android_wh_physicalfitness.view.dialog.PermissionsDialog;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.xutils.common.util.DensityUtil;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0003\u0003\u0004\u0005B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0006"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/view/dialog/PermissionsDialog;", "", "()V", "Builder", "OnListener", "PermissionsAdapter", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class PermissionsDialog {

    @Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u00022\u00020\u0003B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u001f\u001a\u00020 H\u0002J\u000e\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$JP\u0010%\u001a\u00020\"2\u0006\u0010&\u001a\u00020$2\u0006\u0010'\u001a\u00020 2\u0006\u0010(\u001a\u00020 2\u0006\u0010)\u001a\u00020 2\u0006\u0010*\u001a\u00020 2\u0006\u0010+\u001a\u00020 2\u0006\u0010,\u001a\u00020 2\u0006\u0010-\u001a\u00020 2\u0006\u0010.\u001a\u00020 H\u0016J\b\u0010/\u001a\u00020\"H\u0016J\u0010\u00100\u001a\u00020\u00002\b\u00101\u001a\u0004\u0018\u000102J\u0010\u00100\u001a\u00020\u00002\b\b\u0001\u00103\u001a\u00020 J\u0010\u00104\u001a\u00020\u00002\b\u00101\u001a\u0004\u0018\u000102J\u0010\u00104\u001a\u00020\u00002\b\u0010\t\u001a\u0004\u0018\u000105J\u001f\u00106\u001a\u00020\u00002\u0012\u00107\u001a\n\u0012\u0006\b\u0001\u0012\u00020908\"\u000209¢\u0006\u0002\u0010:J\u001e\u00106\u001a\u00020\u00002\f\u0010;\u001a\b\u0012\u0004\u0012\u0002090<2\b\b\u0002\u0010=\u001a\u00020>J\u0010\u0010?\u001a\u00020\u00002\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016J\u0010\u0010@\u001a\u00020\u00002\b\u0010\u001c\u001a\u0004\u0018\u000105J\u0010\u0010A\u001a\u00020\u00002\b\b\u0001\u0010B\u001a\u00020 R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\t\u001a\u0004\u0018\u00010\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\fR\u001d\u0010\u000f\u001a\u0004\u0018\u00010\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u000e\u001a\u0004\b\u000f\u0010\u0011R\u001d\u0010\u0013\u001a\u0004\u0018\u00010\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u000e\u001a\u0004\b\u0013\u0010\fR\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u001d\u0010\u0017\u001a\u0004\u0018\u00010\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u000e\u001a\u0004\b\u0019\u0010\u001aR\u001d\u0010\u001c\u001a\u0004\u0018\u00010\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u000e\u001a\u0004\b\u001d\u0010\f¨\u0006C"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/view/dialog/PermissionsDialog$Builder;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog$Builder;", "Landroid/view/View$OnLayoutChangeListener;", "Ljava/lang/Runnable;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "adapter", "Lcom/zjwh/android_wh_physicalfitness/view/dialog/PermissionsDialog$PermissionsAdapter;", "content", "Landroid/widget/TextView;", "getContent", "()Landroid/widget/TextView;", "content$delegate", "Lkotlin/Lazy;", "isNo", "Landroid/widget/ImageView;", "()Landroid/widget/ImageView;", "isNo$delegate", "isOK", "isOK$delegate", br.f.s, "Lcom/zjwh/android_wh_physicalfitness/view/dialog/PermissionsDialog$OnListener;", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "getRecyclerView", "()Landroidx/recyclerview/widget/RecyclerView;", "recyclerView$delegate", "title", "getTitle", "title$delegate", "getScreenHeight", "", "onClick", "", "view", "Landroid/view/View;", "onLayoutChange", "v", TtmlNode.LEFT, Constant.MAP_KEY_TOP, "right", "bottom", "oldLeft", "oldTop", "oldRight", "oldBottom", "run", "setConfirm", "text", "", "id", "setContent", "", "setList", "permissions", "", "Lcom/zjwh/android_wh_physicalfitness/entity/PermissionsEntity;", "([Lcom/zjwh/android_wh_physicalfitness/entity/PermissionsEntity;)Lcom/zjwh/android_wh_physicalfitness/view/dialog/PermissionsDialog$Builder;", "data", "", "isSole", "", "setListener", d.f, "setTitleColor", "color", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nPermissionsDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PermissionsDialog.kt\ncom/zjwh/android_wh_physicalfitness/view/dialog/PermissionsDialog$Builder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,188:1\n1#2:189\n*E\n"})
    public static final class Builder extends BaseDialog.Builder<Builder> implements View.OnLayoutChangeListener, Runnable {

        @NotNull
        private final PermissionsAdapter adapter;

        /* renamed from: content$delegate, reason: from kotlin metadata */
        @NotNull
        private final Lazy content;

        /* renamed from: isNo$delegate, reason: from kotlin metadata */
        @NotNull
        private final Lazy isNo;

        /* renamed from: isOK$delegate, reason: from kotlin metadata */
        @NotNull
        private final Lazy isOK;

        @Nullable
        private OnListener listener;

        /* renamed from: recyclerView$delegate, reason: from kotlin metadata */
        @NotNull
        private final Lazy recyclerView;

        /* renamed from: title$delegate, reason: from kotlin metadata */
        @NotNull
        private final Lazy title;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Builder(@NotNull Context context) {
            super(context);
            Intrinsics.checkNotNullParameter(context, "context");
            this.recyclerView = LazyKt.lazy(new Function0<RecyclerView>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.PermissionsDialog$Builder$recyclerView$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @Nullable
                public final RecyclerView invoke() {
                    return (RecyclerView) PermissionsDialog.Builder.this.findViewById(R.id.rv_permissions_list);
                }
            });
            this.title = LazyKt.lazy(new Function0<TextView>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.PermissionsDialog$Builder$title$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @Nullable
                public final TextView invoke() {
                    return (TextView) PermissionsDialog.Builder.this.findViewById(R.id.permissions_title);
                }
            });
            this.content = LazyKt.lazy(new Function0<TextView>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.PermissionsDialog$Builder$content$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @Nullable
                public final TextView invoke() {
                    return (TextView) PermissionsDialog.Builder.this.findViewById(R.id.permissions_content);
                }
            });
            this.isOK = LazyKt.lazy(new Function0<TextView>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.PermissionsDialog$Builder$isOK$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @Nullable
                public final TextView invoke() {
                    return (TextView) PermissionsDialog.Builder.this.findViewById(R.id.permissions_ok);
                }
            });
            this.isNo = LazyKt.lazy(new Function0<ImageView>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.PermissionsDialog$Builder$isNo$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @Nullable
                public final ImageView invoke() {
                    return (ImageView) PermissionsDialog.Builder.this.findViewById(R.id.permissions_no);
                }
            });
            PermissionsAdapter permissionsAdapter = new PermissionsAdapter();
            this.adapter = permissionsAdapter;
            setContentView(R.layout.permissions_dialog);
            setAnimStyle(AnimAction.INSTANCE.getANIM_BOTTOM());
            RecyclerView recyclerView = getRecyclerView();
            if (recyclerView != null) {
                recyclerView.setAdapter(permissionsAdapter);
            }
            RecyclerView recyclerView2 = getRecyclerView();
            if (recyclerView2 != null) {
                recyclerView2.addItemDecoration(new SWItemDecoration(0, 0, 0, DensityUtil.dip2px(12.0f)));
            }
            TextView isOK = isOK();
            if (isOK != null) {
                AppExtendKt.setOnClickListen$default(isOK, 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.PermissionsDialog.Builder.1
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
                        OnListener onListener = Builder.this.listener;
                        if (onListener != null) {
                            onListener.onSelected(Builder.this.getDialog());
                        }
                        Builder.this.dismiss();
                    }
                }, 1, null);
            }
            ImageView isNo = isNo();
            if (isNo != null) {
                AppExtendKt.setOnClickListen$default(isNo, 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.PermissionsDialog.Builder.2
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
                        OnListener onListener = Builder.this.listener;
                        if (onListener != null) {
                            onListener.onCancel(Builder.this.getDialog());
                        }
                        Builder.this.dismiss();
                    }
                }, 1, null);
            }
        }

        private final TextView getContent() {
            return (TextView) this.content.getValue();
        }

        private final RecyclerView getRecyclerView() {
            return (RecyclerView) this.recyclerView.getValue();
        }

        private final int getScreenHeight() {
            return getResources().getDisplayMetrics().heightPixels;
        }

        private final TextView getTitle() {
            return (TextView) this.title.getValue();
        }

        private final ImageView isNo() {
            return (ImageView) this.isNo.getValue();
        }

        private final TextView isOK() {
            return (TextView) this.isOK.getValue();
        }

        public static /* synthetic */ Builder setList$default(Builder builder, List list, boolean z, int i, Object obj) {
            if ((i & 2) != 0) {
                z = false;
            }
            return builder.setList(list, z);
        }

        public final void onClick(@NotNull View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            if (Intrinsics.areEqual(view, isNo())) {
                OnListener onListener = this.listener;
                if (onListener != null) {
                    onListener.onCancel(getDialog());
                }
                dismiss();
                return;
            }
            if (Intrinsics.areEqual(view, isOK())) {
                OnListener onListener2 = this.listener;
                if (onListener2 != null) {
                    onListener2.onSelected(getDialog());
                }
                dismiss();
            }
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(@NotNull View v, int left, int top2, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) {
            Intrinsics.checkNotNullParameter(v, "v");
            RecyclerView recyclerView = getRecyclerView();
            if (recyclerView != null) {
                recyclerView.removeOnLayoutChangeListener(this);
            }
            post(this);
        }

        @Override // java.lang.Runnable
        public void run() {
            RecyclerView recyclerView;
            RecyclerView recyclerView2 = getRecyclerView();
            ViewGroup.LayoutParams layoutParams = recyclerView2 != null ? recyclerView2.getLayoutParams() : null;
            if (layoutParams == null || (recyclerView = getRecyclerView()) == null) {
                return;
            }
            int screenHeight = (getScreenHeight() / 4) * 3;
            if (recyclerView.getHeight() > screenHeight) {
                if (layoutParams.height != screenHeight) {
                    layoutParams.height = screenHeight;
                    recyclerView.setLayoutParams(layoutParams);
                    return;
                }
                return;
            }
            if (layoutParams.height != -2) {
                layoutParams.height = -2;
                recyclerView.setLayoutParams(layoutParams);
            }
        }

        @NotNull
        public final Builder setConfirm(@StringRes int id) {
            return setConfirm(getString(id));
        }

        @NotNull
        public final Builder setContent(@Nullable String content) {
            TextView content2 = getContent();
            if (content2 != null) {
                if (content == null) {
                    content = "";
                }
                content2.setText(content);
            }
            return this;
        }

        @NotNull
        public final Builder setList(@NotNull List<PermissionsEntity> data, boolean isSole) {
            Intrinsics.checkNotNullParameter(data, "data");
            this.adapter.setList(data);
            RecyclerView recyclerView = getRecyclerView();
            if (recyclerView != null) {
                recyclerView.addOnLayoutChangeListener(this);
            }
            return this;
        }

        @NotNull
        public final Builder setListener(@Nullable OnListener listener) {
            this.listener = listener;
            return this;
        }

        @NotNull
        public final Builder setTitle(@Nullable String title) {
            TextView title2 = getTitle();
            if (title2 != null) {
                if (title == null) {
                    title = null;
                } else if (title.length() == 0) {
                    title = "权限用途说明";
                }
                title2.setText(title);
            }
            return this;
        }

        @NotNull
        public final Builder setTitleColor(@ColorRes int color) {
            TextView title = getTitle();
            if (title != null) {
                title.setTextColor(ContextCompat.getColor(getContextBuilder(), color));
            }
            return this;
        }

        @NotNull
        public final Builder setConfirm(@Nullable CharSequence text) {
            TextView isOK = isOK();
            if (isOK != null) {
                isOK.setText(text);
            }
            return this;
        }

        @NotNull
        public final Builder setContent(@Nullable CharSequence text) {
            TextView content = getContent();
            if (content != null) {
                content.setText(text);
            }
            return this;
        }

        @NotNull
        public final Builder setList(@NotNull PermissionsEntity... permissions) {
            Intrinsics.checkNotNullParameter(permissions, "permissions");
            this.adapter.setList(ArraysKt.toMutableList(permissions));
            RecyclerView recyclerView = getRecyclerView();
            if (recyclerView != null) {
                recyclerView.addOnLayoutChangeListener(this);
            }
            return this;
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¨\u0006\u0007"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/view/dialog/PermissionsDialog$OnListener;", "", "onCancel", "", "dialog", "Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog;", "onSelected", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface OnListener {

        @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
        public static final class DefaultImpls {
            public static void onCancel(@NotNull OnListener onListener, @Nullable BaseDialog baseDialog) {
            }
        }

        void onCancel(@Nullable BaseDialog dialog);

        void onSelected(@Nullable BaseDialog dialog);
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0002H\u0014¨\u0006\t"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/view/dialog/PermissionsDialog$PermissionsAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/zjwh/android_wh_physicalfitness/entity/PermissionsEntity;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "()V", "convert", "", "holder", "item", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nPermissionsDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PermissionsDialog.kt\ncom/zjwh/android_wh_physicalfitness/view/dialog/PermissionsDialog$PermissionsAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,188:1\n1#2:189\n*E\n"})
    public static final class PermissionsAdapter extends BaseQuickAdapter<PermissionsEntity, BaseViewHolder> {
        public PermissionsAdapter() {
            super(R.layout.permissions_item, null, 2, null);
        }

        @Override // com.chad.library.adapter.base.BaseQuickAdapter
        public void convert(@NotNull BaseViewHolder holder, @NotNull PermissionsEntity item) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            Intrinsics.checkNotNullParameter(item, "item");
            holder.setText(R.id.permissions_text, item.getName());
            if (item.getShowIcon()) {
                holder.setImageResource(R.id.permissions_icon, item.getIcon());
            } else {
                int i = R.id.permissions_icon_txt;
                String iconTitle = item.getIconTitle();
                if (iconTitle == null) {
                    iconTitle = null;
                } else if (iconTitle.length() == 0) {
                    iconTitle = "📍";
                }
                holder.setText(i, iconTitle);
            }
            holder.setText(R.id.permissions_tip, item.getTip());
        }
    }
}
