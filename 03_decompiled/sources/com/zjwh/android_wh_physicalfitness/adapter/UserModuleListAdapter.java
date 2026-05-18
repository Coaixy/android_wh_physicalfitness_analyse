package com.zjwh.android_wh_physicalfitness.adapter;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.adapter.UserModuleListAdapter;
import com.zjwh.android_wh_physicalfitness.entity.MineFragmentListBean;
import com.zjwh.android_wh_physicalfitness.entity.eventbus.MainDataEvt;
import com.zjwh.android_wh_physicalfitness.othe.JPushCmdUtils;
import com.zjwh.android_wh_physicalfitness.statistics.EventTrackingManager;
import com.zjwh.android_wh_physicalfitness.statistics.SchoolTab;
import com.zjwh.android_wh_physicalfitness.statistics.TrackingModelEnum;
import com.zjwh.android_wh_physicalfitness.utils.Utils;
import com.zjwh.android_wh_physicalfitness.utils.image.ImageLoader;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0002H\u0014¨\u0006\t"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/adapter/UserModuleListAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/zjwh/android_wh_physicalfitness/entity/MineFragmentListBean;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "()V", "convert", "", "holder", "item", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nUserModuleListAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UserModuleListAdapter.kt\ncom/zjwh/android_wh_physicalfitness/adapter/UserModuleListAdapter\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,63:1\n256#2,2:64\n*S KotlinDebug\n*F\n+ 1 UserModuleListAdapter.kt\ncom/zjwh/android_wh_physicalfitness/adapter/UserModuleListAdapter\n*L\n42#1:64,2\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class UserModuleListAdapter extends BaseQuickAdapter<MineFragmentListBean, BaseViewHolder> {
    public UserModuleListAdapter() {
        super(R.layout.item_user_module, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void convert$lambda$0(MineFragmentListBean item, UserModuleListAdapter this$0, View view) {
        Intrinsics.checkNotNullParameter(item, "$item");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        EventTrackingManager.INSTANCE.statistics(TrackingModelEnum.SCHOOL_MENU.getModelId(), SchoolTab.SCHOOL_MENU.getModelType() + item.getModuleId(), EventTrackingManager.ExposureModel.NONE);
        String jumpUrl = item.getJumpUrl();
        Intrinsics.checkNotNullExpressionValue(jumpUrl, "getJumpUrl(...)");
        if (StringsKt.contains$default((CharSequence) jumpUrl, (CharSequence) "CampusMall", false, 2, (Object) null)) {
            EventBus.getDefault().post(new MainDataEvt(10005));
        } else {
            JPushCmdUtils.jumpAppActivity(Utils.scanForActivity(this$0.getContext()), item.getJumpUrl());
        }
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void convert(@NotNull BaseViewHolder holder, @NotNull final MineFragmentListBean item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        ImageView imageView = (ImageView) holder.getView(R.id.ivImage);
        TextView textView = (TextView) holder.getView(R.id.tvText);
        AppCompatImageView appCompatImageView = (AppCompatImageView) holder.getView(R.id.ivCourseFlag);
        textView.setText(item.getModuleName());
        ImageLoader.Companion companion = ImageLoader.INSTANCE;
        Context context = getContext();
        String iconUrl = item.getIconUrl();
        Intrinsics.checkNotNullExpressionValue(iconUrl, "getIconUrl(...)");
        companion.loadStringPhoto(context, iconUrl, imageView);
        if (item.getIconCourse() != null) {
            Context context2 = getContext();
            String iconCourse = item.getIconCourse();
            Intrinsics.checkNotNullExpressionValue(iconCourse, "getIconCourse(...)");
            companion.loadStringPhoto(context2, iconCourse, appCompatImageView);
        } else {
            appCompatImageView.setVisibility(item.getModuleId() == 30006 && !item.isNewMessage() ? 0 : 8);
        }
        holder.itemView.setOnClickListener(new View.OnClickListener() { // from class: e01
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UserModuleListAdapter.convert$lambda$0(MineFragmentListBean.this, this, view);
            }
        });
    }
}
