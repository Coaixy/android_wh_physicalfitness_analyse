package com.zjwh.android_wh_physicalfitness.mvi.home.adapter;

import android.view.View;
import android.widget.ImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.entity.homepage.HomeNotification;
import com.zjwh.android_wh_physicalfitness.entity.homepage.NotificationType;
import com.zjwh.android_wh_physicalfitness.mvi.home.adapter.HomeNotificationAdapter;
import com.zjwh.android_wh_physicalfitness.view.AnimatedMarqueeTextView;
import com.zjwh.android_wh_physicalfitness.view.SmartTextView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0018\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0002H\u0014R(\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR(\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\t\"\u0004\b\u000e\u0010\u000b¨\u0006\u0012"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/home/adapter/HomeNotificationAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/zjwh/android_wh_physicalfitness/entity/homepage/HomeNotification;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "()V", "onItemClickListener", "Lkotlin/Function1;", "", "getOnItemClickListener", "()Lkotlin/jvm/functions/Function1;", "setOnItemClickListener", "(Lkotlin/jvm/functions/Function1;)V", "onItemCloseClickListener", "getOnItemCloseClickListener", "setOnItemCloseClickListener", "convert", "holder", "item", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class HomeNotificationAdapter extends BaseQuickAdapter<HomeNotification, BaseViewHolder> {

    @Nullable
    private Function1<? super HomeNotification, Unit> onItemClickListener;

    @Nullable
    private Function1<? super HomeNotification, Unit> onItemCloseClickListener;

    public HomeNotificationAdapter() {
        super(R.layout.item_home_notification, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void convert$lambda$0(HomeNotificationAdapter this$0, HomeNotification item, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(item, "$item");
        Function1<? super HomeNotification, Unit> function1 = this$0.onItemCloseClickListener;
        if (function1 != null) {
            function1.invoke(item);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void convert$lambda$1(HomeNotificationAdapter this$0, HomeNotification item, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(item, "$item");
        Function1<? super HomeNotification, Unit> function1 = this$0.onItemClickListener;
        if (function1 != null) {
            function1.invoke(item);
        }
    }

    @Nullable
    public final Function1<HomeNotification, Unit> getOnItemClickListener() {
        return this.onItemClickListener;
    }

    @Nullable
    public final Function1<HomeNotification, Unit> getOnItemCloseClickListener() {
        return this.onItemCloseClickListener;
    }

    public final void setOnItemClickListener(@Nullable Function1<? super HomeNotification, Unit> function1) {
        this.onItemClickListener = function1;
    }

    public final void setOnItemCloseClickListener(@Nullable Function1<? super HomeNotification, Unit> function1) {
        this.onItemCloseClickListener = function1;
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void convert(@NotNull BaseViewHolder holder, @NotNull final HomeNotification item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        ImageView imageView = (ImageView) holder.getView(R.id.item_arrow);
        if (item.getType() == NotificationType.WEEKLY_REPORT_NOTICE) {
            imageView.setImageResource(R.drawable.close_icon);
            imageView.setOnClickListener(new View.OnClickListener() { // from class: ut
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    HomeNotificationAdapter.convert$lambda$0(HomeNotificationAdapter.this, item, view);
                }
            });
        } else {
            imageView.setImageResource(R.drawable.ic_right_arrow);
        }
        holder.setText(R.id.item_title, item.getType().getIcon() + item.getType().getTitle() + "：");
        holder.setText(R.id.item_content, item.getContent());
        holder.itemView.setOnClickListener(new View.OnClickListener() { // from class: vt
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HomeNotificationAdapter.convert$lambda$1(HomeNotificationAdapter.this, item, view);
            }
        });
        SmartTextView smartTextView = (SmartTextView) holder.getView(R.id.item_title);
        AnimatedMarqueeTextView animatedMarqueeTextView = (AnimatedMarqueeTextView) holder.getView(R.id.item_content);
        if (item.isRead()) {
            smartTextView.setAlpha(0.6f);
            animatedMarqueeTextView.setAlpha(0.6f);
        } else {
            smartTextView.setAlpha(1.0f);
            animatedMarqueeTextView.setAlpha(1.0f);
        }
    }
}
