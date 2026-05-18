package com.zjwh.android_wh_physicalfitness.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.huawei.openalliance.ad.constant.br;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.databinding.ItemInterestLabelBinding;
import com.zjwh.android_wh_physicalfitness.entity.InterestLabelBean;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import java.util.HashSet;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u001dB\u0013\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0002\u0010\u0006J\b\u0010\u0015\u001a\u00020\tH\u0016J\u001c\u0010\u0016\u001a\u00020\n2\n\u0010\u0017\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0018\u001a\u00020\tH\u0016J\u001c\u0010\u0019\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\tH\u0016R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R!\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\t0\u0011j\b\u0012\u0004\u0012\u00020\t`\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u001e"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/adapter/InterestLabelAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/zjwh/android_wh_physicalfitness/adapter/InterestLabelAdapter$ViewHolder;", "dataList", "", "Lcom/zjwh/android_wh_physicalfitness/entity/InterestLabelBean;", "(Ljava/util/List;)V", "selectChangeListener", "Lkotlin/Function1;", "", "", "getSelectChangeListener", "()Lkotlin/jvm/functions/Function1;", "setSelectChangeListener", "(Lkotlin/jvm/functions/Function1;)V", "selectCount", "selectSet", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "getSelectSet", "()Ljava/util/HashSet;", "getItemCount", "onBindViewHolder", "holder", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", br.f.F, "ViewHolder", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class InterestLabelAdapter extends RecyclerView.Adapter<ViewHolder> {

    @NotNull
    private final List<InterestLabelBean> dataList;

    @NotNull
    private Function1<? super Integer, Unit> selectChangeListener;
    private int selectCount;

    @NotNull
    private final HashSet<Integer> selectSet;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b¨\u0006\t"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/adapter/InterestLabelAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Lcom/zjwh/android_wh_physicalfitness/adapter/InterestLabelAdapter;Landroid/view/View;)V", "bind", "", "interestLabelBean", "Lcom/zjwh/android_wh_physicalfitness/entity/InterestLabelBean;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class ViewHolder extends RecyclerView.ViewHolder {
        final /* synthetic */ InterestLabelAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull InterestLabelAdapter interestLabelAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = interestLabelAdapter;
        }

        public final void bind(@NotNull final InterestLabelBean interestLabelBean) {
            Intrinsics.checkNotNullParameter(interestLabelBean, "interestLabelBean");
            final InterestLabelAdapter interestLabelAdapter = this.this$0;
            final ItemInterestLabelBinding bind = ItemInterestLabelBinding.bind(this.itemView);
            Intrinsics.checkNotNullExpressionValue(bind, "bind(...)");
            bind.ivSelect.setImageResource(interestLabelAdapter.getSelectSet().contains(Integer.valueOf(interestLabelBean.getId())) ? R.drawable.ic_color_primary_select : R.drawable.ic_color_primary_un_select);
            ImageView ivAlbum = bind.ivAlbum;
            Intrinsics.checkNotNullExpressionValue(ivAlbum, "ivAlbum");
            AppExtendKt.setOnClickListen$default(ivAlbum, 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.adapter.InterestLabelAdapter$ViewHolder$bind$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                    int i;
                    int i2;
                    int i3;
                    if (InterestLabelAdapter.this.getSelectSet().contains(Integer.valueOf(interestLabelBean.getId()))) {
                        InterestLabelAdapter.this.getSelectSet().remove(Integer.valueOf(interestLabelBean.getId()));
                        InterestLabelAdapter interestLabelAdapter2 = InterestLabelAdapter.this;
                        i3 = interestLabelAdapter2.selectCount;
                        interestLabelAdapter2.selectCount = i3 - 1;
                        bind.ivSelect.setImageResource(R.drawable.ic_color_primary_un_select);
                    } else {
                        InterestLabelAdapter.this.getSelectSet().add(Integer.valueOf(interestLabelBean.getId()));
                        InterestLabelAdapter interestLabelAdapter3 = InterestLabelAdapter.this;
                        i = interestLabelAdapter3.selectCount;
                        interestLabelAdapter3.selectCount = i + 1;
                        bind.ivSelect.setImageResource(R.drawable.ic_color_primary_select);
                    }
                    Function1<Integer, Unit> selectChangeListener = InterestLabelAdapter.this.getSelectChangeListener();
                    i2 = InterestLabelAdapter.this.selectCount;
                    selectChangeListener.invoke(Integer.valueOf(i2));
                }
            }, 1, null);
            Glide.with(bind.ivAlbum.getContext()).load(interestLabelBean.getImgUrl()).circleCrop().into(bind.ivAlbum);
            bind.tvLabel.setText(interestLabelBean.getCategoryName());
        }
    }

    public InterestLabelAdapter(@NotNull List<InterestLabelBean> dataList) {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        this.dataList = dataList;
        this.selectSet = new HashSet<>();
        this.selectChangeListener = new Function1<Integer, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.adapter.InterestLabelAdapter$selectChangeListener$1
            public final void invoke(int i) {
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                invoke(num.intValue());
                return Unit.INSTANCE;
            }
        };
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.dataList.size();
    }

    @NotNull
    public final Function1<Integer, Unit> getSelectChangeListener() {
        return this.selectChangeListener;
    }

    @NotNull
    public final HashSet<Integer> getSelectSet() {
        return this.selectSet;
    }

    public final void setSelectChangeListener(@NotNull Function1<? super Integer, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.selectChangeListener = function1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NotNull ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.bind(this.dataList.get(holder.getLayoutPosition()));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View inflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_interest_label, parent, false);
        Intrinsics.checkNotNull(inflate);
        return new ViewHolder(this, inflate);
    }
}
