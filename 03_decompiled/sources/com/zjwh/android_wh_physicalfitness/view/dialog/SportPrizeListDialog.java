package com.zjwh.android_wh_physicalfitness.view.dialog;

import android.R;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.huawei.openalliance.ad.constant.br;
import com.igexin.oppo.BuildConfig;
import com.zjwh.android_wh_physicalfitness.adapter.RunCampDialogAdapter;
import com.zjwh.android_wh_physicalfitness.databinding.DialogSportPrizeListBinding;
import com.zjwh.android_wh_physicalfitness.entity.PrizeListBean;
import com.zjwh.android_wh_physicalfitness.othe.JPushCmdUtils;
import com.zjwh.android_wh_physicalfitness.statistics.EventTrackingManager;
import com.zjwh.android_wh_physicalfitness.statistics.TrackingItemId;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\u0012\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J&\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J\u001a\u0010 \u001a\u00020\u00172\u0006\u0010!\u001a\u00020\u001b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J\u001c\u0010\"\u001a\u00020\u00172\u0006\u0010#\u001a\u00020$2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00140&J\u0016\u0010'\u001a\u00020\u00172\u0006\u0010(\u001a\u00020\u0005H\u0082@¢\u0006\u0002\u0010)R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u001b\u0010\u0006\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u0012\u0010\u000e\u001a\u00020\u000fX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u001e\u0010\u0012\u001a\u0012\u0012\u0004\u0012\u00020\u00140\u0013j\b\u0012\u0004\u0012\u00020\u0014`\u0015X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/view/dialog/SportPrizeListDialog;", "Landroidx/fragment/app/DialogFragment;", "Lkotlinx/coroutines/CoroutineScope;", "()V", "DOWN_TIME", "", "adapter", "Lcom/zjwh/android_wh_physicalfitness/adapter/RunCampDialogAdapter;", "getAdapter", "()Lcom/zjwh/android_wh_physicalfitness/adapter/RunCampDialogAdapter;", "adapter$delegate", "Lkotlin/Lazy;", "binding", "Lcom/zjwh/android_wh_physicalfitness/databinding/DialogSportPrizeListBinding;", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "dateList", "Ljava/util/ArrayList;", "Lcom/zjwh/android_wh_physicalfitness/entity/PrizeListBean;", "Lkotlin/collections/ArrayList;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", TtmlNode.RUBY_CONTAINER, "Landroid/view/ViewGroup;", "onViewCreated", "view", br.b.V, "manager", "Landroidx/fragment/app/FragmentManager;", "list", "", "updateSecond", "second", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class SportPrizeListDialog extends DialogFragment implements CoroutineScope {
    private DialogSportPrizeListBinding binding;
    private final /* synthetic */ CoroutineScope $$delegate_0 = CoroutineScopeKt.MainScope();
    private final int DOWN_TIME = 3;

    @NotNull
    private final ArrayList<PrizeListBean> dateList = new ArrayList<>();

    /* renamed from: adapter$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy adapter = LazyKt.lazy(new Function0<RunCampDialogAdapter>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.SportPrizeListDialog$adapter$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final RunCampDialogAdapter invoke() {
            ArrayList arrayList;
            arrayList = SportPrizeListDialog.this.dateList;
            return new RunCampDialogAdapter(arrayList);
        }
    });

    private final RunCampDialogAdapter getAdapter() {
        return (RunCampDialogAdapter) this.adapter.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object updateSecond(int i, Continuation<? super Unit> continuation) {
        Object withContext = BuildersKt.withContext(Dispatchers.getMain(), new SportPrizeListDialog$updateSecond$2(i, this, null), continuation);
        return withContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? withContext : Unit.INSTANCE;
    }

    @Override // kotlinx.coroutines.CoroutineScope
    @NotNull
    public CoroutineContext getCoroutineContext() {
        return this.$$delegate_0.getCoroutineContext();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setStyle(2, R.style.Theme.Translucent.NoTitleBar.Fullscreen);
        setCancelable(false);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        DialogSportPrizeListBinding bind = DialogSportPrizeListBinding.bind(inflater.inflate(com.zjwh.android_wh_physicalfitness.R.layout.dialog_sport_prize_list, container, false));
        Intrinsics.checkNotNullExpressionValue(bind, "bind(...)");
        this.binding = bind;
        DialogSportPrizeListBinding dialogSportPrizeListBinding = null;
        if (bind == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            bind = null;
        }
        bind.rvContent.setAdapter(getAdapter());
        if (this.dateList.size() > 3) {
            DialogSportPrizeListBinding dialogSportPrizeListBinding2 = this.binding;
            if (dialogSportPrizeListBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                dialogSportPrizeListBinding2 = null;
            }
            dialogSportPrizeListBinding2.rvContent.getLayoutParams().height = AppExtendKt.getDp(BuildConfig.VERSION_CODE);
        }
        getAdapter().setItemClickListener(new Function1<Integer, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.SportPrizeListDialog$onCreateView$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                invoke(num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(int i) {
                ArrayList arrayList;
                ArrayList arrayList2;
                FragmentActivity requireActivity = SportPrizeListDialog.this.requireActivity();
                arrayList = SportPrizeListDialog.this.dateList;
                JPushCmdUtils.jumpAppActivity(requireActivity, ((PrizeListBean) arrayList.get(i)).getDefinedUrl());
                EventTrackingManager eventTrackingManager = EventTrackingManager.INSTANCE;
                arrayList2 = SportPrizeListDialog.this.dateList;
                EventTrackingManager.statistics$default(eventTrackingManager, 10006, TrackingItemId.ACTIVITY_DIALOG_CLICK + ((PrizeListBean) arrayList2.get(i)).getPrizeId(), null, 4, null);
            }
        });
        DialogSportPrizeListBinding dialogSportPrizeListBinding3 = this.binding;
        if (dialogSportPrizeListBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dialogSportPrizeListBinding3 = null;
        }
        dialogSportPrizeListBinding3.rvContent.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.SportPrizeListDialog$onCreateView$2
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(@NotNull Rect outRect, @NotNull View view, @NotNull RecyclerView parent, @NotNull RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                super.getItemOffsets(outRect, view, parent, state);
                outRect.left = AppExtendKt.getDp(16);
                outRect.right = AppExtendKt.getDp(16);
                if (parent.getChildAdapterPosition(view) == state.getItemCount() - 1) {
                    outRect.bottom = AppExtendKt.getDp(25);
                } else {
                    outRect.bottom = AppExtendKt.getDp(5);
                }
            }
        });
        DialogSportPrizeListBinding dialogSportPrizeListBinding4 = this.binding;
        if (dialogSportPrizeListBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dialogSportPrizeListBinding4 = null;
        }
        dialogSportPrizeListBinding4.rvContent.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.SportPrizeListDialog$onCreateView$3
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrolled(@NotNull RecyclerView recyclerView, int dx, int dy) {
                DialogSportPrizeListBinding dialogSportPrizeListBinding5;
                ArrayList arrayList;
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                super.onScrolled(recyclerView, dx, dy);
                dialogSportPrizeListBinding5 = SportPrizeListDialog.this.binding;
                if (dialogSportPrizeListBinding5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    dialogSportPrizeListBinding5 = null;
                }
                RecyclerView.LayoutManager layoutManager = dialogSportPrizeListBinding5.rvContent.getLayoutManager();
                Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
                int findFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
                int findLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
                if (findFirstVisibleItemPosition > findLastVisibleItemPosition) {
                    return;
                }
                while (true) {
                    EventTrackingManager eventTrackingManager = EventTrackingManager.INSTANCE;
                    arrayList = SportPrizeListDialog.this.dateList;
                    eventTrackingManager.statistics(10006, TrackingItemId.ACTIVITY_DIALOG_EXPOSURE + ((PrizeListBean) arrayList.get(findFirstVisibleItemPosition)).getPrizeId(), EventTrackingManager.ExposureModel.HIGH);
                    if (findFirstVisibleItemPosition == findLastVisibleItemPosition) {
                        return;
                    } else {
                        findFirstVisibleItemPosition++;
                    }
                }
            }
        });
        DialogSportPrizeListBinding dialogSportPrizeListBinding5 = this.binding;
        if (dialogSportPrizeListBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            dialogSportPrizeListBinding = dialogSportPrizeListBinding5;
        }
        return dialogSportPrizeListBinding.getRoot();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        DialogSportPrizeListBinding dialogSportPrizeListBinding = null;
        BuildersKt__Builders_commonKt.launch$default(this, Dispatchers.getIO(), null, new SportPrizeListDialog$onViewCreated$1(this, null), 2, null);
        DialogSportPrizeListBinding dialogSportPrizeListBinding2 = this.binding;
        if (dialogSportPrizeListBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            dialogSportPrizeListBinding = dialogSportPrizeListBinding2;
        }
        ImageView ivClose = dialogSportPrizeListBinding.ivClose;
        Intrinsics.checkNotNullExpressionValue(ivClose, "ivClose");
        AppExtendKt.setOnClickListen$default(ivClose, 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.SportPrizeListDialog$onViewCreated$2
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
                SportPrizeListDialog.this.dismiss();
            }
        }, 1, null);
    }

    public final void show(@NotNull FragmentManager manager, @NotNull List<? extends PrizeListBean> list) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        Intrinsics.checkNotNullParameter(list, "list");
        super.show(manager, getTag());
        this.dateList.addAll(list);
        getAdapter().notifyDataSetChanged();
    }
}
