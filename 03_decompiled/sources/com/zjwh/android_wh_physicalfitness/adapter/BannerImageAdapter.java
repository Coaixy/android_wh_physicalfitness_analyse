package com.zjwh.android_wh_physicalfitness.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.cdo.oaps.ad.OapsKey;
import com.huawei.openalliance.ad.constant.br;
import com.youth.banner.adapter.BannerAdapter;
import com.zjwh.android_wh_physicalfitness.databinding.ItemBannerBinding;
import com.zjwh.android_wh_physicalfitness.entity.BannerBean;
import com.zjwh.android_wh_physicalfitness.statistics.SportTab;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.utils.image.ImageLoader;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0016B)\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nJ(\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0007H\u0016J\u0018\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0007H\u0016R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/adapter/BannerImageAdapter;", "Lcom/youth/banner/adapter/BannerAdapter;", "Lcom/zjwh/android_wh_physicalfitness/entity/BannerBean;", "Lcom/zjwh/android_wh_physicalfitness/adapter/BannerImageAdapter$ImageHolder;", "data", "", "mode", "", "statistics", "", "(Ljava/util/List;ILjava/lang/String;)V", "eventModel", "eventStatistics", "onBindView", "", "holder", "position", OapsKey.KEY_SIZE, "onCreateHolder", "parent", "Landroid/view/ViewGroup;", br.f.F, "ImageHolder", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class BannerImageAdapter extends BannerAdapter<BannerBean, ImageHolder> {
    private final int eventModel;

    @Nullable
    private final String eventStatistics;

    public /* synthetic */ BannerImageAdapter(List list, int i, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? CollectionsKt.emptyList() : list, i, (i2 & 4) != 0 ? SportTab.SPORT_BANNER_CLICK.getModelType() : str);
    }

    @Override // com.youth.banner.holder.IViewHolder
    public void onBindView(@NotNull ImageHolder holder, @NotNull BannerBean data, int position, int size) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(data, "data");
        ImageLoader.Companion companion = ImageLoader.INSTANCE;
        Context context = holder.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        String imgUrl = data.getImgUrl();
        Intrinsics.checkNotNullExpressionValue(imgUrl, "getImgUrl(...)");
        ImageView ivBanner = holder.getBinding().ivBanner;
        Intrinsics.checkNotNullExpressionValue(ivBanner, "ivBanner");
        companion.loadRoundedCornerPhoto(context, imgUrl, ivBanner, 8);
        View itemView = holder.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        AppExtendKt.setOnClickListen$default(itemView, 0L, new BannerImageAdapter$onBindView$1(this, data, holder), 1, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.youth.banner.holder.IViewHolder
    @NotNull
    public ImageHolder onCreateHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new ImageHolder(parent, null, 2, 0 == true ? 1 : 0);
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/adapter/BannerImageAdapter$ImageHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "parent", "Landroid/view/ViewGroup;", "binding", "Lcom/zjwh/android_wh_physicalfitness/databinding/ItemBannerBinding;", "(Landroid/view/ViewGroup;Lcom/zjwh/android_wh_physicalfitness/databinding/ItemBannerBinding;)V", "getBinding", "()Lcom/zjwh/android_wh_physicalfitness/databinding/ItemBannerBinding;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class ImageHolder extends RecyclerView.ViewHolder {

        @NotNull
        private final ItemBannerBinding binding;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public /* synthetic */ ImageHolder(android.view.ViewGroup r1, com.zjwh.android_wh_physicalfitness.databinding.ItemBannerBinding r2, int r3, kotlin.jvm.internal.DefaultConstructorMarker r4) {
            /*
                r0 = this;
                r3 = r3 & 2
                if (r3 == 0) goto L16
                android.content.Context r2 = r1.getContext()
                android.view.LayoutInflater r2 = android.view.LayoutInflater.from(r2)
                r3 = 0
                com.zjwh.android_wh_physicalfitness.databinding.ItemBannerBinding r2 = com.zjwh.android_wh_physicalfitness.databinding.ItemBannerBinding.inflate(r2, r1, r3)
                java.lang.String r3 = "inflate(...)"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r3)
            L16:
                r0.<init>(r1, r2)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.adapter.BannerImageAdapter.ImageHolder.<init>(android.view.ViewGroup, com.zjwh.android_wh_physicalfitness.databinding.ItemBannerBinding, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
        }

        @NotNull
        public final ItemBannerBinding getBinding() {
            return this.binding;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ImageHolder(@NotNull ViewGroup parent, @NotNull ItemBannerBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(parent, "parent");
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.binding = binding;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BannerImageAdapter(@NotNull List<? extends BannerBean> data, int i, @Nullable String str) {
        super(data);
        Intrinsics.checkNotNullParameter(data, "data");
        this.eventModel = i;
        this.eventStatistics = str;
    }
}
