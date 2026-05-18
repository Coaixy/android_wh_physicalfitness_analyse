package com.zjwh.android_wh_physicalfitness.mvi.me.box;

import android.view.View;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.adapter.HeadImgViewerBoxAdapter;
import com.zjwh.android_wh_physicalfitness.common.BaseFragment;
import com.zjwh.android_wh_physicalfitness.databinding.FragmentHeadImgviewerBoxBinding;
import com.zjwh.android_wh_physicalfitness.entity.mine.ImgViewerBoxBean;
import com.zjwh.android_wh_physicalfitness.entity.mine.SelectedComponentsBean;
import com.zjwh.android_wh_physicalfitness.mvi.me.VipPayActivity;
import com.zjwh.android_wh_physicalfitness.mvi.me.box.HeadImgViewerBoxFragment;
import com.zjwh.android_wh_physicalfitness.mvi.me.viewmode.HeadImgViewerBoxViewModel;
import com.zjwh.android_wh_physicalfitness.statistics.EventTrackingManager;
import com.zjwh.android_wh_physicalfitness.statistics.MeTab;
import com.zjwh.android_wh_physicalfitness.statistics.TrackingModelEnum;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.utils.ItemDecorationManager;
import com.zjwh.android_wh_physicalfitness.utils.ViewExtKt;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002J\u0018\u0010\u0011\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002J\u0010\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002J\b\u0010\u0013\u001a\u00020\rH\u0014J\b\u0010\u0014\u001a\u00020\rH\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0006\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\t¨\u0006\u0015"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/me/box/HeadImgViewerBoxFragment;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseFragment;", "Lcom/zjwh/android_wh_physicalfitness/databinding/FragmentHeadImgviewerBoxBinding;", "()V", "adapter", "Lcom/zjwh/android_wh_physicalfitness/adapter/HeadImgViewerBoxAdapter;", "viewModel", "Lcom/zjwh/android_wh_physicalfitness/mvi/me/viewmode/HeadImgViewerBoxViewModel;", "getViewModel", "()Lcom/zjwh/android_wh_physicalfitness/mvi/me/viewmode/HeadImgViewerBoxViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "getHeadImageAdd", "", "componentsId", "", "position", "getHeadImageDelete", "getShowData", "initView", "loadData", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHeadImgViewerBoxFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HeadImgViewerBoxFragment.kt\ncom/zjwh/android_wh_physicalfitness/mvi/me/box/HeadImgViewerBoxFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n*L\n1#1,127:1\n172#2,9:128\n*S KotlinDebug\n*F\n+ 1 HeadImgViewerBoxFragment.kt\ncom/zjwh/android_wh_physicalfitness/mvi/me/box/HeadImgViewerBoxFragment\n*L\n24#1:128,9\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class HeadImgViewerBoxFragment extends BaseFragment<FragmentHeadImgviewerBoxBinding> {

    @NotNull
    private final HeadImgViewerBoxAdapter adapter = new HeadImgViewerBoxAdapter();

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel;

    public HeadImgViewerBoxFragment() {
        final Function0 function0 = null;
        this.viewModel = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(HeadImgViewerBoxViewModel.class), new Function0<ViewModelStore>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.me.box.HeadImgViewerBoxFragment$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ViewModelStore invoke() {
                return Fragment.this.requireActivity().getViewModelStore();
            }
        }, new Function0<CreationExtras>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.me.box.HeadImgViewerBoxFragment$special$$inlined$activityViewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final CreationExtras invoke() {
                CreationExtras creationExtras;
                Function0 function02 = Function0.this;
                return (function02 == null || (creationExtras = (CreationExtras) function02.invoke()) == null) ? this.requireActivity().getDefaultViewModelCreationExtras() : creationExtras;
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.me.box.HeadImgViewerBoxFragment$special$$inlined$activityViewModels$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ViewModelProvider.Factory invoke() {
                return Fragment.this.requireActivity().getDefaultViewModelProviderFactory();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void getHeadImageAdd(int componentsId, final int position) {
        getViewModel().addHeadImage(componentsId, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.me.box.HeadImgViewerBoxFragment$getHeadImageAdd$1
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
                HeadImgViewerBoxAdapter headImgViewerBoxAdapter;
                HeadImgViewerBoxAdapter headImgViewerBoxAdapter2;
                HeadImgViewerBoxAdapter headImgViewerBoxAdapter3;
                FragmentHeadImgviewerBoxBinding binding;
                FragmentHeadImgviewerBoxBinding binding2;
                FragmentHeadImgviewerBoxBinding binding3;
                headImgViewerBoxAdapter = HeadImgViewerBoxFragment.this.adapter;
                Iterator<T> it = headImgViewerBoxAdapter.getData().iterator();
                while (it.hasNext()) {
                    ((SelectedComponentsBean) it.next()).setInUse(0);
                }
                headImgViewerBoxAdapter2 = HeadImgViewerBoxFragment.this.adapter;
                headImgViewerBoxAdapter2.getData().get(position).setInUse(1);
                headImgViewerBoxAdapter3 = HeadImgViewerBoxFragment.this.adapter;
                headImgViewerBoxAdapter3.notifyDataSetChanged();
                binding = HeadImgViewerBoxFragment.this.getBinding();
                binding.headImageItemAddText.setText("取消装扮");
                binding2 = HeadImgViewerBoxFragment.this.getBinding();
                binding2.headImageItemAddText.setBackgroundResource(R.drawable.shape_gray);
                binding3 = HeadImgViewerBoxFragment.this.getBinding();
                binding3.headImageItemAddText.setTextColor(HeadImgViewerBoxFragment.this.requireContext().getColor(R.color.color_primary));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void getHeadImageDelete(int componentsId, final int position) {
        getViewModel().deleteHeadImage(componentsId, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.me.box.HeadImgViewerBoxFragment$getHeadImageDelete$1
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
                HeadImgViewerBoxAdapter headImgViewerBoxAdapter;
                HeadImgViewerBoxAdapter headImgViewerBoxAdapter2;
                FragmentHeadImgviewerBoxBinding binding;
                FragmentHeadImgviewerBoxBinding binding2;
                FragmentHeadImgviewerBoxBinding binding3;
                headImgViewerBoxAdapter = HeadImgViewerBoxFragment.this.adapter;
                headImgViewerBoxAdapter.getData().get(position).setInUse(0);
                headImgViewerBoxAdapter2 = HeadImgViewerBoxFragment.this.adapter;
                headImgViewerBoxAdapter2.notifyDataSetChanged();
                binding = HeadImgViewerBoxFragment.this.getBinding();
                binding.headImageItemAddText.setText("装扮");
                binding2 = HeadImgViewerBoxFragment.this.getBinding();
                binding2.headImageItemAddText.setBackgroundResource(R.drawable.bg_button_agree);
                binding3 = HeadImgViewerBoxFragment.this.getBinding();
                binding3.headImageItemAddText.setTextColor(HeadImgViewerBoxFragment.this.requireContext().getColor(R.color.color_card_1));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void getShowData(final int position) {
        if (this.adapter.getSelectedPosition() == -1) {
            LinearLayout headImageItemAdd = getBinding().headImageItemAdd;
            Intrinsics.checkNotNullExpressionValue(headImageItemAdd, "headImageItemAdd");
            ViewExtKt.gone(headImageItemAdd);
            return;
        }
        getViewModel().getBorderImageUrl().postValue(this.adapter.getData().get(position).getContent());
        LinearLayout headImageItemAdd2 = getBinding().headImageItemAdd;
        Intrinsics.checkNotNullExpressionValue(headImageItemAdd2, "headImageItemAdd");
        ViewExtKt.visible(headImageItemAdd2);
        LinearLayout linearLayout = getBinding().headImageItemAdd;
        if (this.adapter.getItem(position).getPrivilegeRoleUse()) {
            getBinding().headImageItemAddText.setBackgroundResource(R.drawable.shape_color_text_bright);
        } else {
            getBinding().headImageItemAddText.setBackgroundResource(((Number) AppExtendKt.go(TuplesKt.to(Integer.valueOf(!this.adapter.getItem(position).getPrivilegeRoleUse() ? R.drawable.bg_button_agree : R.drawable.shape_color_text_bright), Integer.valueOf(R.drawable.shape_gray)), this.adapter.getData().get(position).getInUse() == 0)).intValue());
        }
        getBinding().headImageItemAddText.setText(this.adapter.getData().get(position).getInUse() == 0 ? this.adapter.getItem(position).getPrivilegeRoleUse() ? "去开通VIP" : "装扮" : "取消装扮");
        getBinding().headImageItemAddText.setTextColor((this.adapter.getData().get(position).getInUse() == 0 || this.adapter.getItem(position).getPrivilegeRoleUse()) ? requireContext().getColor(R.color.color_card_1) : requireContext().getColor(R.color.color_primary));
        Intrinsics.checkNotNullExpressionValue(linearLayout, "apply(...)");
        AppExtendKt.setOnClickListen$default(linearLayout, 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.me.box.HeadImgViewerBoxFragment$getShowData$2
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
                HeadImgViewerBoxAdapter headImgViewerBoxAdapter;
                HeadImgViewerBoxAdapter headImgViewerBoxAdapter2;
                HeadImgViewerBoxAdapter headImgViewerBoxAdapter3;
                HeadImgViewerBoxAdapter headImgViewerBoxAdapter4;
                headImgViewerBoxAdapter = HeadImgViewerBoxFragment.this.adapter;
                if (headImgViewerBoxAdapter.getData().get(position).getInUse() != 0) {
                    HeadImgViewerBoxFragment headImgViewerBoxFragment = HeadImgViewerBoxFragment.this;
                    headImgViewerBoxAdapter2 = headImgViewerBoxFragment.adapter;
                    headImgViewerBoxFragment.getHeadImageDelete(headImgViewerBoxAdapter2.getData().get(position).getId(), position);
                    return;
                }
                headImgViewerBoxAdapter3 = HeadImgViewerBoxFragment.this.adapter;
                if (!headImgViewerBoxAdapter3.getItem(position).getPrivilegeRoleUse()) {
                    HeadImgViewerBoxFragment headImgViewerBoxFragment2 = HeadImgViewerBoxFragment.this;
                    headImgViewerBoxAdapter4 = headImgViewerBoxFragment2.adapter;
                    headImgViewerBoxFragment2.getHeadImageAdd(headImgViewerBoxAdapter4.getData().get(position).getId(), position);
                } else {
                    VipPayActivity.Companion companion = VipPayActivity.INSTANCE;
                    FragmentActivity requireActivity = HeadImgViewerBoxFragment.this.requireActivity();
                    Intrinsics.checkNotNullExpressionValue(requireActivity, "requireActivity(...)");
                    companion.start(requireActivity, HeadImgViewerBoxFragment.this.getString(R.string.vip_member_center));
                    EventTrackingManager.statistics$default(EventTrackingManager.INSTANCE, TrackingModelEnum.ME.getModelId(), MeTab.VIP_ENTRANCE_CLICK.getModelType(), null, 4, null);
                }
            }
        }, 1, null);
    }

    private final HeadImgViewerBoxViewModel getViewModel() {
        return (HeadImgViewerBoxViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$0(HeadImgViewerBoxFragment this$0, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(baseQuickAdapter, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter(view, "<anonymous parameter 1>");
        this$0.adapter.setSelectedPosition(i);
        this$0.getShowData(i);
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseFragment
    public void initView() {
        getBinding().boxRecycler.addItemDecoration(new ItemDecorationManager(AppExtendKt.getDp(15), AppExtendKt.getDp(11), AppExtendKt.getDp(11), AppExtendKt.getDp(15)));
        getBinding().boxRecycler.setAdapter(this.adapter);
        this.adapter.setOnItemClickListener(new OnItemClickListener() { // from class: ct
            @Override // com.chad.library.adapter.base.listener.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                HeadImgViewerBoxFragment.initView$lambda$0(HeadImgViewerBoxFragment.this, baseQuickAdapter, view, i);
            }
        });
        getViewModel().getHeadImageList(new Function1<ImgViewerBoxBean, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.me.box.HeadImgViewerBoxFragment$initView$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ImgViewerBoxBean imgViewerBoxBean) {
                invoke2(imgViewerBoxBean);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull ImgViewerBoxBean it) {
                Unit unit;
                FragmentHeadImgviewerBoxBinding binding;
                HeadImgViewerBoxAdapter headImgViewerBoxAdapter;
                HeadImgViewerBoxAdapter headImgViewerBoxAdapter2;
                HeadImgViewerBoxAdapter headImgViewerBoxAdapter3;
                Intrinsics.checkNotNullParameter(it, "it");
                List<SelectedComponentsBean> list = it.getList();
                if (list != null) {
                    HeadImgViewerBoxFragment headImgViewerBoxFragment = HeadImgViewerBoxFragment.this;
                    Iterator<SelectedComponentsBean> it2 = list.iterator();
                    int i = 0;
                    while (true) {
                        if (!it2.hasNext()) {
                            i = -1;
                            break;
                        } else if (it2.next().getId() == it.getSelectedComponentsId()) {
                            break;
                        } else {
                            i++;
                        }
                    }
                    headImgViewerBoxAdapter = headImgViewerBoxFragment.adapter;
                    headImgViewerBoxAdapter.setSelectedPosition(i);
                    headImgViewerBoxAdapter2 = headImgViewerBoxFragment.adapter;
                    headImgViewerBoxAdapter2.setUserinfo();
                    headImgViewerBoxAdapter3 = headImgViewerBoxFragment.adapter;
                    headImgViewerBoxAdapter3.setList(list);
                    headImgViewerBoxFragment.getShowData(i);
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                if (unit == null) {
                    binding = HeadImgViewerBoxFragment.this.getBinding();
                    LinearLayout headImageItemAdd = binding.headImageItemAdd;
                    Intrinsics.checkNotNullExpressionValue(headImageItemAdd, "headImageItemAdd");
                    ViewExtKt.gone(headImageItemAdd);
                }
            }
        }, new Function1<String, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.me.box.HeadImgViewerBoxFragment$initView$3
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                invoke2(str);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@Nullable String str) {
                AppExtendKt.toast(String.valueOf(str));
            }
        });
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseFragment
    public void loadData() {
        AppExtendKt.log("头像" + getViewModel().getMImgPath());
        this.adapter.setImageHead(getViewModel().getMImgPath());
    }
}
