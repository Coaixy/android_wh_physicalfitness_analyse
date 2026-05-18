package com.zjwh.android_wh_physicalfitness.adapter;

import android.content.Context;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.cdo.oaps.ad.OapsKey;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.ui.PlayerView;
import com.huawei.openalliance.ad.constant.br;
import com.makeramen.roundedimageview.RoundedImageView;
import com.umeng.commonsdk.framework.UMModuleRegister;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.adapter.DynamicAdapter;
import com.zjwh.android_wh_physicalfitness.config.Constant;
import com.zjwh.android_wh_physicalfitness.entity.dynamic.DynamicBean;
import com.zjwh.android_wh_physicalfitness.entity.dynamic.DynamicListTO;
import com.zjwh.android_wh_physicalfitness.entity.statistics.PvDataInfoV29;
import com.zjwh.android_wh_physicalfitness.statistics.StatisticsManage;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.utils.ExoPlayerManager;
import com.zjwh.android_wh_physicalfitness.utils.FileUtil;
import com.zjwh.android_wh_physicalfitness.utils.Utils;
import com.zjwh.android_wh_physicalfitness.view.dialog.MyConfirmDialog;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 C2\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0006ABCDEFB\u0005¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0015H\u0002J\b\u0010\u0018\u001a\u00020\u0015H\u0016J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u001a\u001a\u00020\u0015J\u0010\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u0015H\u0016J\u0006\u0010\u001d\u001a\u00020\u0015J\u000e\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u000eJ\u001c\u0010!\u001a\u00020\u001f2\n\u0010\"\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u0015H\u0016J*\u0010!\u001a\u00020\u001f2\n\u0010\"\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u00152\f\u0010#\u001a\b\u0012\u0004\u0012\u00020%0$H\u0016J\u001c\u0010&\u001a\u00060\u0002R\u00020\u00002\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u0015H\u0016J\u000e\u0010*\u001a\u00020\u001f2\u0006\u0010\u0017\u001a\u00020\u0015J\u000e\u0010+\u001a\u00020\u001f2\u0006\u0010\u001c\u001a\u00020\u0015J\u001c\u0010,\u001a\u00020\u001f2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u000e0.2\u0006\u0010/\u001a\u00020\u000bJ&\u0010,\u001a\u00020\u001f2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u000e0.2\u0006\u0010/\u001a\u00020\u000b2\b\b\u0002\u00100\u001a\u00020\u000bJ\u000e\u00101\u001a\u00020\u001f2\u0006\u00102\u001a\u00020\u0013J \u00103\u001a\u00020\u001f2\u0006\u00104\u001a\u0002052\u0006\u00106\u001a\u0002072\u0006\u00108\u001a\u00020\u0015H\u0002J\u0006\u00109\u001a\u00020\u001fJ&\u0010:\u001a\u00020\u001f2\u0006\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020>2\f\u0010?\u001a\b\u0012\u0004\u0012\u00020\u001f0@H\u0002R\u001b\u0010\u0004\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\u000e0\rj\b\u0012\u0004\u0012\u00020\u000e`\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006G"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/adapter/DynamicAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/zjwh/android_wh_physicalfitness/adapter/DynamicAdapter$BaseViewHolder;", "()V", "exoPlayerManager", "Lcom/zjwh/android_wh_physicalfitness/utils/ExoPlayerManager;", "getExoPlayerManager", "()Lcom/zjwh/android_wh_physicalfitness/utils/ExoPlayerManager;", "exoPlayerManager$delegate", "Lkotlin/Lazy;", "isType", "", "mList", "Ljava/util/ArrayList;", "Lcom/zjwh/android_wh_physicalfitness/entity/dynamic/DynamicBean;", "Lkotlin/collections/ArrayList;", "manage", "Lcom/zjwh/android_wh_physicalfitness/statistics/StatisticsManage;", "onItemClickListener", "Lcom/zjwh/android_wh_physicalfitness/adapter/DynamicAdapter$OnItemClickListener;", "playIndex", "", "findPositionById", "id", "getItemCount", "getItemData", "pos", "getItemViewType", "position", "getPlayIndex", "notifyAdItem", "", "bean", "onBindViewHolder", "holder", "payloads", "", "", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", br.f.F, "removeItem", "removeItemForPosition", "setData", "list", "", "isFirst", "isUser", "setItemClickListener", "onClickListener", "setViewParams", "targetView", "Landroid/view/View;", "rate", "", "halfWidth", "showEmpty", "trafficDialog", "context", "Landroid/content/Context;", OapsKey.KEY_SIZE, "", "confirm", "Lkotlin/Function0;", "ADViewHolder", "BaseViewHolder", "Companion", "DynamicVideoViewHolder", "DynamicViewHolder", "OnItemClickListener", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDynamicAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DynamicAdapter.kt\ncom/zjwh/android_wh_physicalfitness/adapter/DynamicAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,626:1\n1864#2,3:627\n*S KotlinDebug\n*F\n+ 1 DynamicAdapter.kt\ncom/zjwh/android_wh_physicalfitness/adapter/DynamicAdapter\n*L\n90#1:627,3\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class DynamicAdapter extends RecyclerView.Adapter<BaseViewHolder> {
    public static final int VIEW_TYPE_AD = 1;
    public static final int VIEW_TYPE_DYNAMIC = 0;
    public static final int VIEW_TYPE_DYNAMIC_HOT = 2;
    public static final int VIEW_TYPE_DYNAMIC_VIDEO = 3;
    private boolean isType;

    @Nullable
    private OnItemClickListener onItemClickListener;

    @NotNull
    private final ArrayList<DynamicBean> mList = new ArrayList<>();

    @NotNull
    private final StatisticsManage manage = new StatisticsManage();
    private int playIndex = -1;

    /* renamed from: exoPlayerManager$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy exoPlayerManager = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new Function0<ExoPlayerManager>() { // from class: com.zjwh.android_wh_physicalfitness.adapter.DynamicAdapter$exoPlayerManager$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final ExoPlayerManager invoke() {
            return new ExoPlayerManager();
        }
    });

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00060\u0001R\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/adapter/DynamicAdapter$ADViewHolder;", "Lcom/zjwh/android_wh_physicalfitness/adapter/DynamicAdapter$BaseViewHolder;", "Lcom/zjwh/android_wh_physicalfitness/adapter/DynamicAdapter;", "itemView", "Landroid/view/View;", "(Lcom/zjwh/android_wh_physicalfitness/adapter/DynamicAdapter;Landroid/view/View;)V", "onBind", "", "bean", "Lcom/zjwh/android_wh_physicalfitness/entity/dynamic/DynamicBean;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class ADViewHolder extends BaseViewHolder {
        final /* synthetic */ DynamicAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ADViewHolder(@NotNull DynamicAdapter dynamicAdapter, View itemView) {
            super(dynamicAdapter, itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = dynamicAdapter;
        }

        @Override // com.zjwh.android_wh_physicalfitness.adapter.DynamicAdapter.BaseViewHolder
        public void onBind(@NotNull DynamicBean bean) {
            Intrinsics.checkNotNullParameter(bean, "bean");
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0096\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/adapter/DynamicAdapter$BaseViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Lcom/zjwh/android_wh_physicalfitness/adapter/DynamicAdapter;Landroid/view/View;)V", "onBind", "", "bean", "Lcom/zjwh/android_wh_physicalfitness/entity/dynamic/DynamicBean;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public class BaseViewHolder extends RecyclerView.ViewHolder {
        final /* synthetic */ DynamicAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BaseViewHolder(@NotNull DynamicAdapter dynamicAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = dynamicAdapter;
        }

        public void onBind(@NotNull DynamicBean bean) {
            Intrinsics.checkNotNullParameter(bean, "bean");
        }
    }

    @Metadata(d1 = {"\u0000I\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0007\b\u0086\u0004\u0018\u00002\u00060\u0001R\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0010\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0019H\u0016R\u0010\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\bR\u0016\u0010\t\u001a\n \u000b*\u0004\u0018\u00010\n0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\n \u000b*\u0004\u0018\u00010\n0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\n \u000b*\u0004\u0018\u00010\n0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000e\u001a\n \u000b*\u0004\u0018\u00010\u000f0\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0010\u001a\n \u000b*\u0004\u0018\u00010\u00110\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/adapter/DynamicAdapter$DynamicVideoViewHolder;", "Lcom/zjwh/android_wh_physicalfitness/adapter/DynamicAdapter$DynamicViewHolder;", "Lcom/zjwh/android_wh_physicalfitness/adapter/DynamicAdapter;", "itemView", "Landroid/view/View;", "(Lcom/zjwh/android_wh_physicalfitness/adapter/DynamicAdapter;Landroid/view/View;)V", "eventList", "com/zjwh/android_wh_physicalfitness/adapter/DynamicAdapter$DynamicVideoViewHolder$eventList$1", "Lcom/zjwh/android_wh_physicalfitness/adapter/DynamicAdapter$DynamicVideoViewHolder$eventList$1;", "imageBg", "Landroid/widget/ImageView;", "kotlin.jvm.PlatformType", "imageVideo", "imageView3", "playerView", "Lcom/google/android/exoplayer2/ui/PlayerView;", UMModuleRegister.PROCESS, "Landroid/widget/ProgressBar;", "rate", "", "releaseMethod", "Lkotlin/Function0;", "", "onBind", "bean", "Lcom/zjwh/android_wh_physicalfitness/entity/dynamic/DynamicBean;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class DynamicVideoViewHolder extends DynamicViewHolder {

        @NotNull
        private final DynamicAdapter$DynamicVideoViewHolder$eventList$1 eventList;
        private final ImageView imageBg;
        private final ImageView imageVideo;
        private final ImageView imageView3;
        private final PlayerView playerView;
        private final ProgressBar process;
        private float rate;

        @NotNull
        private final Function0<Unit> releaseMethod;
        final /* synthetic */ DynamicAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Type inference failed for: r3v3, types: [com.zjwh.android_wh_physicalfitness.adapter.DynamicAdapter$DynamicVideoViewHolder$eventList$1] */
        public DynamicVideoViewHolder(@NotNull final DynamicAdapter dynamicAdapter, View itemView) {
            super(dynamicAdapter, itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = dynamicAdapter;
            this.imageVideo = (ImageView) itemView.findViewById(R.id.ivVideo);
            this.playerView = (PlayerView) itemView.findViewById(R.id.playerView);
            this.process = (ProgressBar) itemView.findViewById(R.id.progress);
            this.imageBg = (ImageView) itemView.findViewById(R.id.dynamic_video_bg);
            this.imageView3 = (ImageView) itemView.findViewById(R.id.imageView3);
            this.eventList = new Player.Listener() { // from class: com.zjwh.android_wh_physicalfitness.adapter.DynamicAdapter$DynamicVideoViewHolder$eventList$1
                @Override // com.google.android.exoplayer2.Player.Listener
                public void onIsPlayingChanged(boolean isPlaying) {
                    PlayerView playerView;
                    ImageView imageView;
                    PlayerView playerView2;
                    ProgressBar progressBar;
                    PlayerView playerView3;
                    ImageView imageView2;
                    PlayerView playerView4;
                    float f;
                    if (!isPlaying) {
                        playerView = DynamicAdapter.DynamicVideoViewHolder.this.playerView;
                        playerView.setVisibility(4);
                        DynamicAdapter.DynamicVideoViewHolder.this.getDynamicImageView().setVisibility(0);
                        imageView = DynamicAdapter.DynamicVideoViewHolder.this.imageVideo;
                        imageView.setAlpha(1.0f);
                        return;
                    }
                    int dp = (DynamicAdapter.DynamicVideoViewHolder.this.getDynamicImageView().getContext().getResources().getDisplayMetrics().widthPixels - AppExtendKt.getDp(40)) / 2;
                    playerView2 = DynamicAdapter.DynamicVideoViewHolder.this.playerView;
                    if (playerView2.getLayoutParams().height != DynamicAdapter.DynamicVideoViewHolder.this.getDynamicImageView().getLayoutParams().height) {
                        DynamicAdapter dynamicAdapter2 = dynamicAdapter;
                        playerView4 = DynamicAdapter.DynamicVideoViewHolder.this.playerView;
                        Intrinsics.checkNotNullExpressionValue(playerView4, "access$getPlayerView$p(...)");
                        f = DynamicAdapter.DynamicVideoViewHolder.this.rate;
                        dynamicAdapter2.setViewParams(playerView4, f, dp);
                    }
                    DynamicAdapter.DynamicVideoViewHolder.this.getDynamicImageView().setVisibility(8);
                    progressBar = DynamicAdapter.DynamicVideoViewHolder.this.process;
                    progressBar.setVisibility(8);
                    playerView3 = DynamicAdapter.DynamicVideoViewHolder.this.playerView;
                    playerView3.setVisibility(0);
                    imageView2 = DynamicAdapter.DynamicVideoViewHolder.this.imageVideo;
                    imageView2.setAlpha(0.0f);
                }
            };
            this.releaseMethod = new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.adapter.DynamicAdapter$DynamicVideoViewHolder$releaseMethod$1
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
                    PlayerView playerView;
                    ProgressBar progressBar;
                    DynamicAdapter.DynamicVideoViewHolder.this.getDynamicImageView().setVisibility(0);
                    playerView = DynamicAdapter.DynamicVideoViewHolder.this.playerView;
                    playerView.setVisibility(4);
                    progressBar = DynamicAdapter.DynamicVideoViewHolder.this.process;
                    progressBar.setVisibility(8);
                }
            };
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onBind$lambda$2(DynamicBean bean, final DynamicAdapter this$0, final DynamicVideoViewHolder this$1, View view) {
            Intrinsics.checkNotNullParameter(bean, "$bean");
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(this$1, "this$1");
            try {
                int i = 1;
                if (bean.getFiles().size() <= 1) {
                    i = 0;
                }
                final Uri parse = Uri.parse(bean.getFiles().get(i).getUrl());
                Context context = this$1.playerView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                this$0.trafficDialog(context, FileUtil.INSTANCE.formatFileSize(bean.getFiles().get(i).getFileSize()), new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.adapter.DynamicAdapter$DynamicVideoViewHolder$onBind$3$1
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
                        PlayerView playerView;
                        DynamicAdapter$DynamicVideoViewHolder$eventList$1 dynamicAdapter$DynamicVideoViewHolder$eventList$1;
                        Function0<Unit> function0;
                        ProgressBar progressBar;
                        ImageView imageView;
                        if (DynamicAdapter.this.getExoPlayerManager().getExoPlayer() != null) {
                            PlayerView currPlayerView = DynamicAdapter.this.getExoPlayerManager().getCurrPlayerView();
                            if ((currPlayerView != null ? currPlayerView.getPlayer() : null) != null && DynamicAdapter.this.playIndex == this$1.getAdapterPosition()) {
                                DynamicAdapter.this.getExoPlayerManager().setPlayStatus(!(DynamicAdapter.this.getExoPlayerManager().getExoPlayer() != null ? r2.isPlaying() : false));
                                DynamicAdapter.this.playIndex = this$1.getAdapterPosition();
                            }
                        }
                        ExoPlayerManager exoPlayerManager = DynamicAdapter.this.getExoPlayerManager();
                        Uri url = parse;
                        Intrinsics.checkNotNullExpressionValue(url, "$url");
                        playerView = this$1.playerView;
                        Intrinsics.checkNotNullExpressionValue(playerView, "access$getPlayerView$p(...)");
                        dynamicAdapter$DynamicVideoViewHolder$eventList$1 = this$1.eventList;
                        function0 = this$1.releaseMethod;
                        exoPlayerManager.initVideo(url, playerView, dynamicAdapter$DynamicVideoViewHolder$eventList$1, function0);
                        progressBar = this$1.process;
                        progressBar.setVisibility(0);
                        imageView = this$1.imageVideo;
                        imageView.setAlpha(0.0f);
                        DynamicAdapter.this.playIndex = this$1.getAdapterPosition();
                    }
                });
            } catch (Exception unused) {
                AppExtendKt.toast("播放异常");
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x006e, code lost:
        
            if (r0 == null) goto L16;
         */
        @Override // com.zjwh.android_wh_physicalfitness.adapter.DynamicAdapter.DynamicViewHolder, com.zjwh.android_wh_physicalfitness.adapter.DynamicAdapter.BaseViewHolder
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void onBind(@org.jetbrains.annotations.NotNull final com.zjwh.android_wh_physicalfitness.entity.dynamic.DynamicBean r5) {
            /*
                r4 = this;
                java.lang.String r0 = "bean"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
                super.onBind(r5)
                java.lang.String r0 = r5.getPersonalizedComponentsUrl()
                if (r0 == 0) goto L49
                com.zjwh.android_wh_physicalfitness.adapter.DynamicAdapter r0 = r4.this$0
                boolean r0 = com.zjwh.android_wh_physicalfitness.adapter.DynamicAdapter.access$isType$p(r0)
                if (r0 != 0) goto L49
                android.widget.ImageView r0 = r4.imageBg
                if (r0 == 0) goto L49
                android.view.View r0 = r4.itemView
                android.content.Context r0 = r0.getContext()
                com.bumptech.glide.RequestManager r0 = com.bumptech.glide.Glide.with(r0)
                java.lang.String r1 = r5.getPersonalizedComponentsUrl()
                com.bumptech.glide.RequestBuilder r0 = r0.load(r1)
                int r1 = com.zjwh.android_wh_physicalfitness.R.drawable.shape_white_bottom_left_right_radius_4
                com.bumptech.glide.request.BaseRequestOptions r0 = r0.placeholder(r1)
                com.bumptech.glide.RequestBuilder r0 = (com.bumptech.glide.RequestBuilder) r0
                int r1 = com.zjwh.android_wh_physicalfitness.R.drawable.shape_white_bottom_left_right_radius_4
                com.bumptech.glide.request.BaseRequestOptions r0 = r0.error(r1)
                com.bumptech.glide.RequestBuilder r0 = (com.bumptech.glide.RequestBuilder) r0
                com.bumptech.glide.load.engine.DiskCacheStrategy r1 = com.bumptech.glide.load.engine.DiskCacheStrategy.ALL
                com.bumptech.glide.request.BaseRequestOptions r0 = r0.diskCacheStrategy(r1)
                com.bumptech.glide.RequestBuilder r0 = (com.bumptech.glide.RequestBuilder) r0
                android.widget.ImageView r1 = r4.imageBg
                r0.into(r1)
            L49:
                java.lang.String r0 = r5.getHeadPendantUrl()
                java.lang.String r1 = ""
                java.lang.String r2 = "imageView3"
                if (r0 == 0) goto L70
                com.zjwh.android_wh_physicalfitness.adapter.DynamicAdapter r3 = r4.this$0
                boolean r3 = com.zjwh.android_wh_physicalfitness.adapter.DynamicAdapter.access$isType$p(r3)
                if (r3 != 0) goto L65
                android.widget.ImageView r3 = r4.imageView3
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r2)
                java.lang.Object r0 = com.zjwh.android_wh_physicalfitness.utils.AppExtendKt.load(r3, r0)
                goto L6e
            L65:
                android.widget.ImageView r0 = r4.imageView3
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
                java.lang.Object r0 = com.zjwh.android_wh_physicalfitness.utils.AppExtendKt.load(r0, r1)
            L6e:
                if (r0 != 0) goto L78
            L70:
                android.widget.ImageView r0 = r4.imageView3
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
                com.zjwh.android_wh_physicalfitness.utils.AppExtendKt.load(r0, r1)
            L78:
                int r0 = r5.getImageRate()
                float r0 = (float) r0
                r1 = 1176256512(0x461c4000, float:10000.0)
                float r0 = r0 / r1
                r4.rate = r0
                com.google.android.exoplayer2.ui.PlayerView r0 = r4.playerView
                r1 = 0
                r0.setPlayer(r1)
                com.zjwh.android_wh_physicalfitness.adapter.DynamicAdapter r0 = r4.this$0
                int r0 = com.zjwh.android_wh_physicalfitness.adapter.DynamicAdapter.access$getPlayIndex$p(r0)
                int r1 = r4.getAdapterPosition()
                if (r0 != r1) goto Lab
                com.zjwh.android_wh_physicalfitness.adapter.DynamicAdapter r0 = r4.this$0
                com.zjwh.android_wh_physicalfitness.utils.ExoPlayerManager r0 = r0.getExoPlayerManager()
                com.zjwh.android_wh_physicalfitness.adapter.DynamicAdapter$DynamicVideoViewHolder$eventList$1 r1 = r4.eventList
                r0.setCurrEventListener(r1)
                com.zjwh.android_wh_physicalfitness.adapter.DynamicAdapter r0 = r4.this$0
                com.zjwh.android_wh_physicalfitness.utils.ExoPlayerManager r0 = r0.getExoPlayerManager()
                com.google.android.exoplayer2.ui.PlayerView r1 = r4.playerView
                r0.setCurrPlayerView(r1)
            Lab:
                android.widget.ImageView r0 = r4.imageVideo
                r1 = 1065353216(0x3f800000, float:1.0)
                r0.setAlpha(r1)
                android.widget.ImageView r0 = r4.imageVideo
                com.zjwh.android_wh_physicalfitness.adapter.DynamicAdapter r1 = r4.this$0
                ri r2 = new ri
                r2.<init>()
                r0.setOnClickListener(r2)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.adapter.DynamicAdapter.DynamicVideoViewHolder.onBind(com.zjwh.android_wh_physicalfitness.entity.dynamic.DynamicBean):void");
        }
    }

    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0096\u0004\u0018\u00002\u00060\u0001R\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0010\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$H\u0016R\u0014\u0010\u0006\u001a\u00020\u0007X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\n\u001a\n \f*\u0004\u0018\u00010\u000b0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\n \f*\u0004\u0018\u00010\u000e0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000f\u001a\n \f*\u0004\u0018\u00010\u00100\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0011\u001a\n \f*\u0004\u0018\u00010\u000e0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0012\u001a\n \f*\u0004\u0018\u00010\u000e0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0013\u001a\n \f*\u0004\u0018\u00010\u000e0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0014\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0017\u001a\n \f*\u0004\u0018\u00010\u000e0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0018\u001a\u00020\u0019¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001c\u001a\n \f*\u0004\u0018\u00010\u00100\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u001d\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0016\u0010 \u001a\n \f*\u0004\u0018\u00010\u00100\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/adapter/DynamicAdapter$DynamicViewHolder;", "Lcom/zjwh/android_wh_physicalfitness/adapter/DynamicAdapter$BaseViewHolder;", "Lcom/zjwh/android_wh_physicalfitness/adapter/DynamicAdapter;", "itemView", "Landroid/view/View;", "(Lcom/zjwh/android_wh_physicalfitness/adapter/DynamicAdapter;Landroid/view/View;)V", "dynamicImageView", "Lcom/makeramen/roundedimageview/RoundedImageView;", "getDynamicImageView", "()Lcom/makeramen/roundedimageview/RoundedImageView;", "dynamicStatus", "Landroid/widget/LinearLayout;", "kotlin.jvm.PlatformType", "dynamicStatusIv", "Landroid/widget/ImageView;", "dynamicStatusTv", "Landroid/widget/TextView;", "imageBg", "imageView3", "ivAvatar", "ivLike", "getIvLike", "()Landroid/widget/ImageView;", "ivTalent", "likeAnimation", "Lcom/airbnb/lottie/LottieAnimationView;", "getLikeAnimation", "()Lcom/airbnb/lottie/LottieAnimationView;", "tvContent", "tvLikeNum", "getTvLikeNum", "()Landroid/widget/TextView;", "tvName", "onBind", "", "bean", "Lcom/zjwh/android_wh_physicalfitness/entity/dynamic/DynamicBean;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDynamicAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DynamicAdapter.kt\ncom/zjwh/android_wh_physicalfitness/adapter/DynamicAdapter$DynamicViewHolder\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,626:1\n1864#2,3:627\n*S KotlinDebug\n*F\n+ 1 DynamicAdapter.kt\ncom/zjwh/android_wh_physicalfitness/adapter/DynamicAdapter$DynamicViewHolder\n*L\n428#1:627,3\n*E\n"})
    public class DynamicViewHolder extends BaseViewHolder {

        @NotNull
        private final RoundedImageView dynamicImageView;
        private final LinearLayout dynamicStatus;
        private final ImageView dynamicStatusIv;
        private final TextView dynamicStatusTv;
        private final ImageView imageBg;
        private final ImageView imageView3;
        private final ImageView ivAvatar;

        @NotNull
        private final ImageView ivLike;
        private final ImageView ivTalent;

        @NotNull
        private final LottieAnimationView likeAnimation;
        final /* synthetic */ DynamicAdapter this$0;
        private final TextView tvContent;

        @NotNull
        private final TextView tvLikeNum;
        private final TextView tvName;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DynamicViewHolder(@NotNull DynamicAdapter dynamicAdapter, View itemView) {
            super(dynamicAdapter, itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = dynamicAdapter;
            this.tvContent = (TextView) itemView.findViewById(R.id.tvContent);
            this.tvName = (TextView) itemView.findViewById(R.id.tvName);
            View findViewById = itemView.findViewById(R.id.tvLikeNum);
            Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
            this.tvLikeNum = (TextView) findViewById;
            View findViewById2 = itemView.findViewById(R.id.ivLike);
            Intrinsics.checkNotNullExpressionValue(findViewById2, "findViewById(...)");
            this.ivLike = (ImageView) findViewById2;
            View findViewById3 = itemView.findViewById(R.id.ivLikeAnimation);
            Intrinsics.checkNotNullExpressionValue(findViewById3, "findViewById(...)");
            this.likeAnimation = (LottieAnimationView) findViewById3;
            this.ivAvatar = (ImageView) itemView.findViewById(R.id.ivAvatar);
            this.ivTalent = (ImageView) itemView.findViewById(R.id.ivTalent);
            View findViewById4 = itemView.findViewById(R.id.dynamicImageView);
            Intrinsics.checkNotNullExpressionValue(findViewById4, "findViewById(...)");
            this.dynamicImageView = (RoundedImageView) findViewById4;
            this.imageBg = (ImageView) itemView.findViewById(R.id.dynamic_image_bg);
            this.imageView3 = (ImageView) itemView.findViewById(R.id.imageView3);
            this.dynamicStatus = (LinearLayout) itemView.findViewById(R.id.dynamicStatus);
            this.dynamicStatusTv = (TextView) itemView.findViewById(R.id.tv_dynamicStatus);
            this.dynamicStatusIv = (ImageView) itemView.findViewById(R.id.iv_dynamicStatus);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onBind$lambda$5(DynamicBean bean, DynamicAdapter this$0, DynamicViewHolder this$1, View view) {
            Intrinsics.checkNotNullParameter(bean, "$bean");
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(this$1, "this$1");
            if (bean.getItemType() == 2) {
                StatisticsManage statisticsManage = this$0.manage;
                Context context = this$1.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                statisticsManage.click(context, new PvDataInfoV29(Constant.ADModule, "topic_" + bean.getTopicId() + "_dynamic_" + this$1.getAdapterPosition() + Constant.CLICK), null, null);
            }
            ArrayList<DynamicListTO> arrayList = new ArrayList<>();
            int adapterPosition = this$1.getAdapterPosition();
            int i = 0;
            for (Object obj : this$0.mList) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                DynamicBean dynamicBean = (DynamicBean) obj;
                if (dynamicBean.getItemType() != 1) {
                    arrayList.add(new DynamicListTO(dynamicBean.getId(), dynamicBean.getDynamicType()));
                } else if (i < this$1.getAdapterPosition()) {
                    adapterPosition--;
                }
                i = i2;
            }
            OnItemClickListener onItemClickListener = this$0.onItemClickListener;
            if (onItemClickListener != null) {
                onItemClickListener.onItemClick(arrayList, adapterPosition);
            }
        }

        @NotNull
        public final RoundedImageView getDynamicImageView() {
            return this.dynamicImageView;
        }

        @NotNull
        public final ImageView getIvLike() {
            return this.ivLike;
        }

        @NotNull
        public final LottieAnimationView getLikeAnimation() {
            return this.likeAnimation;
        }

        @NotNull
        public final TextView getTvLikeNum() {
            return this.tvLikeNum;
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x0097, code lost:
        
            if (r2 == null) goto L16;
         */
        /* JADX WARN: Removed duplicated region for block: B:33:0x02a2  */
        @Override // com.zjwh.android_wh_physicalfitness.adapter.DynamicAdapter.BaseViewHolder
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void onBind(@org.jetbrains.annotations.NotNull final com.zjwh.android_wh_physicalfitness.entity.dynamic.DynamicBean r15) {
            /*
                Method dump skipped, instructions count: 691
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.adapter.DynamicAdapter.DynamicViewHolder.onBind(com.zjwh.android_wh_physicalfitness.entity.dynamic.DynamicBean):void");
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J(\u0010\u0002\u001a\u00020\u00032\u0016\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u00072\u0006\u0010\b\u001a\u00020\tH&J \u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\tH&¨\u0006\u000f"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/adapter/DynamicAdapter$OnItemClickListener;", "", "onItemClick", "", "dynamicList", "Ljava/util/ArrayList;", "Lcom/zjwh/android_wh_physicalfitness/entity/dynamic/DynamicListTO;", "Lkotlin/collections/ArrayList;", "position", "", "onLikeClick", "isLike", "", "id", "uid", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface OnItemClickListener {
        void onItemClick(@NotNull ArrayList<DynamicListTO> dynamicList, int position);

        void onLikeClick(boolean isLike, int id, int uid);
    }

    private final int findPositionById(int id) {
        int size = this.mList.size();
        for (int i = 0; i < size; i++) {
            if (this.mList.get(i).getId() == id) {
                return i;
            }
        }
        return -1;
    }

    public static /* synthetic */ void setData$default(DynamicAdapter dynamicAdapter, List list, boolean z, boolean z2, int i, Object obj) {
        if ((i & 4) != 0) {
            z2 = false;
        }
        dynamicAdapter.setData(list, z, z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setViewParams(View targetView, float rate, int halfWidth) {
        double d;
        int i;
        ViewGroup.LayoutParams layoutParams = targetView.getLayoutParams();
        layoutParams.width = halfWidth;
        double d2 = rate;
        if (d2 <= 0.75d) {
            d = halfWidth * 1.0f * 0.75d;
        } else {
            if (d2 > 0.75d && d2 < 1.5d) {
                i = (int) (halfWidth * 1.0f * rate);
                layoutParams.height = i;
                targetView.setLayoutParams(layoutParams);
            }
            d = halfWidth * 1.0f * 1.5d;
        }
        i = (int) d;
        layoutParams.height = i;
        targetView.setLayoutParams(layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void trafficDialog(Context context, String size, final Function0<Unit> confirm) {
        if (Utils.getNetworkState(context) == 1 || Utils.getNetworkState(context) == 0) {
            confirm.invoke();
            return;
        }
        new MyConfirmDialog(context).builder().setTitle("流量提醒").setMsg("非WIFI环境下播放将消耗" + size + "流量").setNegative("取消", (View.OnClickListener) null).setPositive("继续播放", new View.OnClickListener() { // from class: qi
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DynamicAdapter.trafficDialog$lambda$1(Function0.this, view);
            }
        }).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void trafficDialog$lambda$1(Function0 confirm, View view) {
        Intrinsics.checkNotNullParameter(confirm, "$confirm");
        confirm.invoke();
    }

    @NotNull
    public final ExoPlayerManager getExoPlayerManager() {
        return (ExoPlayerManager) this.exoPlayerManager.getValue();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.mList.size();
    }

    @Nullable
    public final DynamicBean getItemData(int pos) {
        if (pos < 0 || pos >= this.mList.size()) {
            return null;
        }
        return this.mList.get(pos);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        DynamicBean dynamicBean = this.mList.get(position);
        Intrinsics.checkNotNullExpressionValue(dynamicBean, "get(...)");
        DynamicBean dynamicBean2 = dynamicBean;
        if (dynamicBean2.getItemType() == 0 && dynamicBean2.getDynamicType() == 1) {
            return 3;
        }
        return dynamicBean2.getItemType();
    }

    public final int getPlayIndex() {
        return this.playIndex;
    }

    public final void notifyAdItem(@NotNull DynamicBean bean) {
        Intrinsics.checkNotNullParameter(bean, "bean");
        int i = 0;
        for (Object obj : this.mList) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            if (((DynamicBean) obj).getId() == bean.getId()) {
                notifyItemChanged(i);
            }
            i = i2;
        }
    }

    public final void removeItem(int id) {
        int findPositionById = findPositionById(id);
        if (findPositionById == -1) {
            return;
        }
        this.mList.remove(findPositionById);
        notifyItemRemoved(findPositionById);
    }

    public final void removeItemForPosition(int position) {
        if (position == -1 || position >= this.mList.size()) {
            return;
        }
        this.mList.remove(position);
        notifyItemRemoved(position);
    }

    public final void setData(@NotNull List<? extends DynamicBean> list, boolean isFirst) {
        Intrinsics.checkNotNullParameter(list, "list");
        if (!isFirst) {
            int size = this.mList.size();
            this.mList.addAll(list);
            notifyItemRangeInserted(size, list.size());
        } else {
            this.manage.clear();
            this.mList.clear();
            this.mList.addAll(list);
            notifyDataSetChanged();
        }
    }

    public final void setItemClickListener(@NotNull OnItemClickListener onClickListener) {
        Intrinsics.checkNotNullParameter(onClickListener, "onClickListener");
        this.onItemClickListener = onClickListener;
    }

    public final void showEmpty() {
        this.mList.clear();
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(BaseViewHolder baseViewHolder, int i, List list) {
        onBindViewHolder2(baseViewHolder, i, (List<Object>) list);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    public BaseViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (viewType == 0) {
            View inflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_dynamic, parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
            return new DynamicViewHolder(this, inflate);
        }
        if (viewType != 3) {
            View inflate2 = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_dynamic_video, parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate2, "inflate(...)");
            return new ADViewHolder(this, inflate2);
        }
        View inflate3 = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_dynamic_video, parent, false);
        Intrinsics.checkNotNullExpressionValue(inflate3, "inflate(...)");
        return new DynamicVideoViewHolder(this, inflate3);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NotNull BaseViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        DynamicBean dynamicBean = this.mList.get(position);
        Intrinsics.checkNotNullExpressionValue(dynamicBean, "get(...)");
        holder.onBind(dynamicBean);
    }

    /* renamed from: onBindViewHolder, reason: avoid collision after fix types in other method */
    public void onBindViewHolder2(@NotNull BaseViewHolder holder, int position, @NotNull List<Object> payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (payloads.isEmpty()) {
            onBindViewHolder(holder, position);
        } else if (holder instanceof DynamicViewHolder) {
            Intrinsics.checkNotNullExpressionValue(this.mList.get(position), "get(...)");
        }
    }

    public final void setData(@NotNull List<? extends DynamicBean> list, boolean isFirst, boolean isUser) {
        Intrinsics.checkNotNullParameter(list, "list");
        if (isFirst) {
            this.manage.clear();
            this.mList.clear();
            this.mList.addAll(list);
            notifyDataSetChanged();
        } else {
            int size = this.mList.size();
            this.mList.addAll(list);
            notifyItemRangeInserted(size, list.size());
        }
        this.isType = isUser;
    }
}
