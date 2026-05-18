package com.zjwh.android_wh_physicalfitness.view.dialog;

import android.content.Context;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.huawei.openalliance.ad.constant.br;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.common.BaseDialog;
import com.zjwh.android_wh_physicalfitness.manager.PickerLayoutManager;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.view.dialog.RollSelectDialog;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0005"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/view/dialog/RollSelectDialog;", "", "()V", "Builder", "OnListener", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class RollSelectDialog {

    @Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002:\u00016B^\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0016\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u00060\bj\b\u0012\u0004\u0012\u00020\u0006`\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012!\u0010\u000b\u001a\u001d\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00110\f¢\u0006\u0002\u0010\u0012J\u0018\u00100\u001a\u00020\u00112\u0006\u00101\u001a\u00020\u001d2\u0006\u0010\u0010\u001a\u00020\rH\u0016J\u0010\u00102\u001a\u00020\u00112\u0006\u00103\u001a\u00020\u0006H\u0002J\u0006\u00104\u001a\u00020\u0000J\u0010\u00105\u001a\u00020\u00002\b\u0010!\u001a\u0004\u0018\u00010\"R\u001d\u0010\u0013\u001a\u0004\u0018\u00010\u00148FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0015\u0010\u0016R\u001d\u0010\u0019\u001a\u0004\u0018\u00010\u00148FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u001a\u0010\u0016R\u001e\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u00060\bj\b\u0012\u0004\u0012\u00020\u0006`\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u001c\u001a\u0004\u0018\u00010\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010\u0018\u001a\u0004\b\u001e\u0010\u001fR\u0010\u0010\n\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010!\u001a\u0004\u0018\u00010\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u001d\u0010#\u001a\u0004\u0018\u00010\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010\u0018\u001a\u0004\b$\u0010\u001fR)\u0010\u000b\u001a\u001d\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00110\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010&\u001a\u0004\u0018\u00010\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010\u0018\u001a\u0004\b'\u0010\u0016R\u000e\u0010)\u001a\u00020*X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020,X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010-\u001a\u0004\u0018\u00010\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b/\u0010\u0018\u001a\u0004\b.\u0010\u001f¨\u00067"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/view/dialog/RollSelectDialog$Builder;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog$Builder;", "Lcom/zjwh/android_wh_physicalfitness/manager/PickerLayoutManager$OnPickerListener;", "context", "Landroid/content/Context;", "title", "", "data", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "defaultString", "selectListener", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "position", "", "(Landroid/content/Context;Ljava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "cancelView", "Landroid/widget/TextView;", "getCancelView", "()Landroid/widget/TextView;", "cancelView$delegate", "Lkotlin/Lazy;", "confirmView", "getConfirmView", "confirmView$delegate", "dayView", "Landroidx/recyclerview/widget/RecyclerView;", "getDayView", "()Landroidx/recyclerview/widget/RecyclerView;", "dayView$delegate", br.f.s, "Lcom/zjwh/android_wh_physicalfitness/view/dialog/RollSelectDialog$OnListener;", "monthView", "getMonthView", "monthView$delegate", "titleView", "getTitleView", "titleView$delegate", "yearAdapter", "Lcom/zjwh/android_wh_physicalfitness/view/dialog/RollSelectDialog$Builder$PickerAdapter;", "yearManager", "Lcom/zjwh/android_wh_physicalfitness/manager/PickerLayoutManager;", "yearView", "getYearView", "yearView$delegate", "onPicked", "recyclerView", "setDefaultIndex", "str", "setIgnoreDay", "setListener", "PickerAdapter", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nRollSelectDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RollSelectDialog.kt\ncom/zjwh/android_wh_physicalfitness/view/dialog/RollSelectDialog$Builder\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,132:1\n1864#2,3:133\n*S KotlinDebug\n*F\n+ 1 RollSelectDialog.kt\ncom/zjwh/android_wh_physicalfitness/view/dialog/RollSelectDialog$Builder\n*L\n77#1:133,3\n*E\n"})
    public static final class Builder extends BaseDialog.Builder<Builder> implements PickerLayoutManager.OnPickerListener {

        /* renamed from: cancelView$delegate, reason: from kotlin metadata */
        @NotNull
        private final Lazy cancelView;

        /* renamed from: confirmView$delegate, reason: from kotlin metadata */
        @NotNull
        private final Lazy confirmView;

        @NotNull
        private final ArrayList<String> data;

        /* renamed from: dayView$delegate, reason: from kotlin metadata */
        @NotNull
        private final Lazy dayView;

        @Nullable
        private final String defaultString;

        @Nullable
        private OnListener listener;

        /* renamed from: monthView$delegate, reason: from kotlin metadata */
        @NotNull
        private final Lazy monthView;

        @NotNull
        private final Function1<Integer, Unit> selectListener;

        @NotNull
        private final String title;

        /* renamed from: titleView$delegate, reason: from kotlin metadata */
        @NotNull
        private final Lazy titleView;

        @NotNull
        private final PickerAdapter yearAdapter;

        @NotNull
        private final PickerLayoutManager yearManager;

        /* renamed from: yearView$delegate, reason: from kotlin metadata */
        @NotNull
        private final Lazy yearView;

        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u001a\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0014¨\u0006\t"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/view/dialog/RollSelectDialog$Builder$PickerAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "()V", "convert", "", "holder", "item", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
        public static final class PickerAdapter extends BaseQuickAdapter<String, BaseViewHolder> {
            public PickerAdapter() {
                super(R.layout.item_picker, null, 2, null);
            }

            @Override // com.chad.library.adapter.base.BaseQuickAdapter
            public void convert(@NotNull BaseViewHolder holder, @Nullable String item) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                holder.setText(R.id.tv_picker_name, item);
            }
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        @JvmOverloads
        public Builder(@NotNull Context context, @NotNull String title, @NotNull ArrayList<String> data, @NotNull Function1<? super Integer, Unit> selectListener) {
            this(context, title, data, null, selectListener, 8, null);
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(selectListener, "selectListener");
        }

        private final RecyclerView getDayView() {
            return (RecyclerView) this.dayView.getValue();
        }

        private final RecyclerView getMonthView() {
            return (RecyclerView) this.monthView.getValue();
        }

        private final TextView getTitleView() {
            return (TextView) this.titleView.getValue();
        }

        private final RecyclerView getYearView() {
            return (RecyclerView) this.yearView.getValue();
        }

        private final void setDefaultIndex(String str) {
            Integer num = null;
            int i = 0;
            for (Object obj : this.data) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                if (Intrinsics.areEqual((String) obj, str)) {
                    num = Integer.valueOf(i);
                }
                i = i2;
            }
            if (num != null) {
                int intValue = num.intValue();
                RecyclerView yearView = getYearView();
                if (yearView != null) {
                    yearView.scrollToPosition(intValue);
                }
            }
        }

        @Nullable
        public final TextView getCancelView() {
            return (TextView) this.cancelView.getValue();
        }

        @Nullable
        public final TextView getConfirmView() {
            return (TextView) this.confirmView.getValue();
        }

        @Override // com.zjwh.android_wh_physicalfitness.manager.PickerLayoutManager.OnPickerListener
        public void onPicked(@NotNull RecyclerView recyclerView, int position) {
            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        }

        @NotNull
        public final Builder setIgnoreDay() {
            RecyclerView dayView = getDayView();
            if (dayView != null) {
                dayView.setVisibility(8);
            }
            return this;
        }

        @NotNull
        public final Builder setListener(@Nullable OnListener listener) {
            this.listener = listener;
            return this;
        }

        public /* synthetic */ Builder(Context context, String str, ArrayList arrayList, String str2, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(context, str, arrayList, (i & 8) != 0 ? null : str2, function1);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        @JvmOverloads
        public Builder(@NotNull Context context, @NotNull String title, @NotNull ArrayList<String> data, @Nullable String str, @NotNull Function1<? super Integer, Unit> selectListener) {
            super(context);
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(selectListener, "selectListener");
            this.title = title;
            this.data = data;
            this.defaultString = str;
            this.selectListener = selectListener;
            this.yearView = LazyKt.lazy(new Function0<RecyclerView>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.RollSelectDialog$Builder$yearView$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @Nullable
                public final RecyclerView invoke() {
                    return (RecyclerView) RollSelectDialog.Builder.this.findViewById(R.id.rv_date_year);
                }
            });
            this.monthView = LazyKt.lazy(new Function0<RecyclerView>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.RollSelectDialog$Builder$monthView$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @Nullable
                public final RecyclerView invoke() {
                    return (RecyclerView) RollSelectDialog.Builder.this.findViewById(R.id.rv_date_month);
                }
            });
            this.dayView = LazyKt.lazy(new Function0<RecyclerView>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.RollSelectDialog$Builder$dayView$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @Nullable
                public final RecyclerView invoke() {
                    return (RecyclerView) RollSelectDialog.Builder.this.findViewById(R.id.rv_date_day);
                }
            });
            this.titleView = LazyKt.lazy(new Function0<TextView>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.RollSelectDialog$Builder$titleView$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @Nullable
                public final TextView invoke() {
                    return (TextView) RollSelectDialog.Builder.this.findViewById(R.id.tvTitle);
                }
            });
            this.cancelView = LazyKt.lazy(new Function0<TextView>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.RollSelectDialog$Builder$cancelView$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @Nullable
                public final TextView invoke() {
                    return (TextView) RollSelectDialog.Builder.this.findViewById(R.id.tvCancel);
                }
            });
            this.confirmView = LazyKt.lazy(new Function0<TextView>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.RollSelectDialog$Builder$confirmView$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @Nullable
                public final TextView invoke() {
                    return (TextView) RollSelectDialog.Builder.this.findViewById(R.id.tvConfirm);
                }
            });
            setContentView(R.layout.dialog_roll_select);
            PickerAdapter pickerAdapter = new PickerAdapter();
            this.yearAdapter = pickerAdapter;
            PickerLayoutManager build = new PickerLayoutManager.Builder(context).build();
            this.yearManager = build;
            RecyclerView yearView = getYearView();
            if (yearView != null) {
                yearView.setLayoutManager(build);
            }
            RecyclerView yearView2 = getYearView();
            if (yearView2 != null) {
                yearView2.setAdapter(pickerAdapter);
            }
            TextView titleView = getTitleView();
            if (titleView != null) {
                titleView.setText(title);
            }
            if (str != null) {
                setDefaultIndex(str);
            }
            pickerAdapter.setList(data);
            build.setOnPickerListener(this);
            TextView cancelView = getCancelView();
            if (cancelView != null) {
                AppExtendKt.setOnClickListen$default(cancelView, 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.RollSelectDialog.Builder.1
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
            }
            TextView confirmView = getConfirmView();
            if (confirmView != null) {
                AppExtendKt.setOnClickListen$default(confirmView, 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.RollSelectDialog.Builder.2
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
                        Builder.this.selectListener.invoke(Integer.valueOf(Builder.this.yearManager.getPickedPosition()));
                        Builder.this.dismiss();
                    }
                }, 1, null);
            }
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u001a\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\bH&¨\u0006\t"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/view/dialog/RollSelectDialog$OnListener;", "", "onCancel", "", "dialog", "Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog;", "onSelected", "position", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface OnListener {

        @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
        public static final class DefaultImpls {
            public static void onCancel(@NotNull OnListener onListener, @Nullable BaseDialog baseDialog) {
            }
        }

        void onCancel(@Nullable BaseDialog dialog);

        void onSelected(@Nullable BaseDialog dialog, int position);
    }
}
