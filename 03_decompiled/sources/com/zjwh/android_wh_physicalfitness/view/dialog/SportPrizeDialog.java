package com.zjwh.android_wh_physicalfitness.view.dialog;

import android.R;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.RequestManager;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.huawei.openalliance.ad.constant.br;
import com.zjwh.android_wh_physicalfitness.databinding.DialogSportPrizeBinding;
import com.zjwh.android_wh_physicalfitness.entity.PrizeListBean;
import com.zjwh.android_wh_physicalfitness.othe.JPushCmdUtils;
import com.zjwh.android_wh_physicalfitness.statistics.EventTrackingManager;
import com.zjwh.android_wh_physicalfitness.statistics.TrackingItemId;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.view.dialog.SportPrizeDialog;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J$\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\u0016\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u0006R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/view/dialog/SportPrizeDialog;", "Landroidx/fragment/app/DialogFragment;", "()V", "binding", "Lcom/zjwh/android_wh_physicalfitness/databinding/DialogSportPrizeBinding;", "prize", "Lcom/zjwh/android_wh_physicalfitness/entity/PrizeListBean;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", TtmlNode.RUBY_CONTAINER, "Landroid/view/ViewGroup;", br.b.V, "manager", "Landroidx/fragment/app/FragmentManager;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class SportPrizeDialog extends DialogFragment {
    private DialogSportPrizeBinding binding;
    private PrizeListBean prize;

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$0(SportPrizeDialog this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        FragmentActivity requireActivity = this$0.requireActivity();
        PrizeListBean prizeListBean = this$0.prize;
        PrizeListBean prizeListBean2 = null;
        if (prizeListBean == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prize");
            prizeListBean = null;
        }
        JPushCmdUtils.jumpAppActivity(requireActivity, prizeListBean.getDefinedUrl());
        EventTrackingManager eventTrackingManager = EventTrackingManager.INSTANCE;
        PrizeListBean prizeListBean3 = this$0.prize;
        if (prizeListBean3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prize");
        } else {
            prizeListBean2 = prizeListBean3;
        }
        EventTrackingManager.statistics$default(eventTrackingManager, 10006, TrackingItemId.ACTIVITY_DIALOG_CLICK + prizeListBean2.getPrizeId(), null, 4, null);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setStyle(0, R.style.Theme.Translucent.NoTitleBar.Fullscreen);
        setCancelable(false);
    }

    @Override // androidx.fragment.app.Fragment
    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        DialogSportPrizeBinding bind = DialogSportPrizeBinding.bind(inflater.inflate(com.zjwh.android_wh_physicalfitness.R.layout.dialog_sport_prize, container, false));
        Intrinsics.checkNotNullExpressionValue(bind, "bind(...)");
        this.binding = bind;
        DialogSportPrizeBinding dialogSportPrizeBinding = null;
        if (bind == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            bind = null;
        }
        ImageView ivClose = bind.ivClose;
        Intrinsics.checkNotNullExpressionValue(ivClose, "ivClose");
        AppExtendKt.setOnClickListen$default(ivClose, 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.SportPrizeDialog$onCreateView$1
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
                SportPrizeDialog.this.dismiss();
            }
        }, 1, null);
        RequestManager with = Glide.with(this);
        PrizeListBean prizeListBean = this.prize;
        if (prizeListBean == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prize");
            prizeListBean = null;
        }
        RequestBuilder<Drawable> load = with.load(prizeListBean.getImgUrl());
        DialogSportPrizeBinding dialogSportPrizeBinding2 = this.binding;
        if (dialogSportPrizeBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dialogSportPrizeBinding2 = null;
        }
        load.into(dialogSportPrizeBinding2.ivAlbum);
        DialogSportPrizeBinding dialogSportPrizeBinding3 = this.binding;
        if (dialogSportPrizeBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dialogSportPrizeBinding3 = null;
        }
        dialogSportPrizeBinding3.ivAlbum.setOnClickListener(new View.OnClickListener() { // from class: lv0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SportPrizeDialog.onCreateView$lambda$0(SportPrizeDialog.this, view);
            }
        });
        DialogSportPrizeBinding dialogSportPrizeBinding4 = this.binding;
        if (dialogSportPrizeBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            dialogSportPrizeBinding = dialogSportPrizeBinding4;
        }
        ConstraintLayout root = dialogSportPrizeBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    public final void show(@NotNull FragmentManager manager, @NotNull PrizeListBean prize) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        Intrinsics.checkNotNullParameter(prize, "prize");
        this.prize = prize;
        super.show(manager, getTag());
        EventTrackingManager.statistics$default(EventTrackingManager.INSTANCE, 10006, TrackingItemId.ACTIVITY_DIALOG_EXPOSURE + prize.getPrizeId(), null, 4, null);
    }
}
