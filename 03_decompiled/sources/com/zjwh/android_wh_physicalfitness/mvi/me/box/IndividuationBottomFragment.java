package com.zjwh.android_wh_physicalfitness.mvi.me.box;

import android.view.View;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.google.gson.Gson;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.adapter.IndividuationBottomAdapter;
import com.zjwh.android_wh_physicalfitness.common.BaseFragment;
import com.zjwh.android_wh_physicalfitness.databinding.FragmentIndividuationBottomBinding;
import com.zjwh.android_wh_physicalfitness.entity.mine.IconBean;
import com.zjwh.android_wh_physicalfitness.entity.mine.IndividuationBottomBean;
import com.zjwh.android_wh_physicalfitness.mvi.me.VipPayActivity;
import com.zjwh.android_wh_physicalfitness.mvi.me.box.IndividuationBottomFragment;
import com.zjwh.android_wh_physicalfitness.statistics.EventTrackingManager;
import com.zjwh.android_wh_physicalfitness.statistics.MeTab;
import com.zjwh.android_wh_physicalfitness.statistics.TrackingModelEnum;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.utils.DataStoreUtils;
import com.zjwh.android_wh_physicalfitness.utils.GsonUtil;
import com.zjwh.android_wh_physicalfitness.utils.SkipManger;
import com.zjwh.android_wh_physicalfitness.utils.ViewExtKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u0018\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0002J\u0018\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0002J\b\u0010\u0015\u001a\u00020\u0010H\u0002J\u0010\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0002J\b\u0010\u0017\u001a\u00020\u0010H\u0014J\b\u0010\u0018\u001a\u00020\u0010H\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\t\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/me/box/IndividuationBottomFragment;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseFragment;", "Lcom/zjwh/android_wh_physicalfitness/databinding/FragmentIndividuationBottomBinding;", "()V", "adapter", "Lcom/zjwh/android_wh_physicalfitness/adapter/IndividuationBottomAdapter;", "clickInterval", "", "lastClickTime", "viewModel", "Lcom/zjwh/android_wh_physicalfitness/mvi/me/box/IndividuationBottomViewModel;", "getViewModel", "()Lcom/zjwh/android_wh_physicalfitness/mvi/me/box/IndividuationBottomViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "getHeadImageAdd", "", "componentsId", "", "position", "getHeadImageDelete", "getIconList", "getShowData", "initView", "loadData", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class IndividuationBottomFragment extends BaseFragment<FragmentIndividuationBottomBinding> {
    private long lastClickTime;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = LazyKt.lazy(new Function0<IndividuationBottomViewModel>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.me.box.IndividuationBottomFragment$viewModel$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final IndividuationBottomViewModel invoke() {
            return new IndividuationBottomViewModel();
        }
    });

    @NotNull
    private final IndividuationBottomAdapter adapter = new IndividuationBottomAdapter();
    private final long clickInterval = 300;

    /* JADX INFO: Access modifiers changed from: private */
    public final void getHeadImageAdd(int componentsId, final int position) {
        getViewModel().getHeadImageAdd(componentsId, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.me.box.IndividuationBottomFragment$getHeadImageAdd$1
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
                IndividuationBottomAdapter individuationBottomAdapter;
                IndividuationBottomAdapter individuationBottomAdapter2;
                IndividuationBottomAdapter individuationBottomAdapter3;
                IndividuationBottomAdapter individuationBottomAdapter4;
                FragmentIndividuationBottomBinding binding;
                FragmentIndividuationBottomBinding binding2;
                FragmentIndividuationBottomBinding binding3;
                individuationBottomAdapter = IndividuationBottomFragment.this.adapter;
                Iterator<T> it = individuationBottomAdapter.getData().iterator();
                while (it.hasNext()) {
                    ((IndividuationBottomBean) it.next()).setInUse(0);
                }
                individuationBottomAdapter2 = IndividuationBottomFragment.this.adapter;
                individuationBottomAdapter2.getData().get(position).setInUse(1);
                individuationBottomAdapter3 = IndividuationBottomFragment.this.adapter;
                individuationBottomAdapter3.notifyDataSetChanged();
                DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
                Gson gsonUtil = GsonUtil.getInstance();
                individuationBottomAdapter4 = IndividuationBottomFragment.this.adapter;
                dataStoreUtils.putSyncData(SkipManger.homeBottomKey, gsonUtil.toJson(individuationBottomAdapter4.getData().get(position)));
                binding = IndividuationBottomFragment.this.getBinding();
                binding.individuationBottomAddTv.setText("取消装扮");
                binding2 = IndividuationBottomFragment.this.getBinding();
                binding2.individuationBottomAddTv.setBackgroundResource(R.drawable.shape_gray);
                binding3 = IndividuationBottomFragment.this.getBinding();
                binding3.individuationBottomAddTv.setTextColor(IndividuationBottomFragment.this.requireContext().getColor(R.color.color_primary));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void getHeadImageDelete(int componentsId, final int position) {
        getViewModel().getHeadImageDelete(componentsId, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.me.box.IndividuationBottomFragment$getHeadImageDelete$1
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
                IndividuationBottomAdapter individuationBottomAdapter;
                IndividuationBottomAdapter individuationBottomAdapter2;
                FragmentIndividuationBottomBinding binding;
                FragmentIndividuationBottomBinding binding2;
                FragmentIndividuationBottomBinding binding3;
                individuationBottomAdapter = IndividuationBottomFragment.this.adapter;
                individuationBottomAdapter.getData().get(position).setInUse(0);
                individuationBottomAdapter2 = IndividuationBottomFragment.this.adapter;
                individuationBottomAdapter2.notifyDataSetChanged();
                binding = IndividuationBottomFragment.this.getBinding();
                binding.individuationBottomAddTv.setText("装扮");
                binding2 = IndividuationBottomFragment.this.getBinding();
                binding2.individuationBottomAddTv.setBackgroundResource(R.drawable.bg_button_agree);
                binding3 = IndividuationBottomFragment.this.getBinding();
                binding3.individuationBottomAddTv.setTextColor(IndividuationBottomFragment.this.requireContext().getColor(R.color.color_card_1));
                DataStoreUtils.INSTANCE.putSyncData(SkipManger.homeBottomKey, "");
            }
        });
    }

    private final void getIconList() {
        getViewModel().getIconList(new Function1<List<? extends IndividuationBottomBean>, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.me.box.IndividuationBottomFragment$getIconList$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<? extends IndividuationBottomBean> list) {
                invoke2((List<IndividuationBottomBean>) list);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull List<IndividuationBottomBean> it) {
                IndividuationBottomAdapter individuationBottomAdapter;
                IndividuationBottomAdapter individuationBottomAdapter2;
                Intrinsics.checkNotNullParameter(it, "it");
                Iterator<IndividuationBottomBean> it2 = it.iterator();
                int i = 0;
                while (true) {
                    if (!it2.hasNext()) {
                        i = -1;
                        break;
                    } else if (it2.next().getInUse() == 1) {
                        break;
                    } else {
                        i++;
                    }
                }
                individuationBottomAdapter = IndividuationBottomFragment.this.adapter;
                individuationBottomAdapter.setSelectedPosition(i);
                List<IndividuationBottomBean> list = it;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                for (IndividuationBottomBean individuationBottomBean : list) {
                    List<IconBean> icon = individuationBottomBean.getIcon();
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj : icon) {
                        IconBean iconBean = (IconBean) obj;
                        if (iconBean.getModuleId() == 10001 || iconBean.getModuleId() == 10004 || iconBean.getModuleId() == 10002) {
                            arrayList2.add(obj);
                        }
                    }
                    individuationBottomBean.setIcon(arrayList2);
                    arrayList.add(individuationBottomBean);
                }
                individuationBottomAdapter2 = IndividuationBottomFragment.this.adapter;
                individuationBottomAdapter2.setList(it);
                IndividuationBottomFragment.this.getShowData(i);
            }
        }, new Function1<String, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.me.box.IndividuationBottomFragment$getIconList$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                invoke2(str);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@Nullable String str) {
                FragmentIndividuationBottomBinding binding;
                binding = IndividuationBottomFragment.this.getBinding();
                LinearLayout individuationBottomAdd = binding.individuationBottomAdd;
                Intrinsics.checkNotNullExpressionValue(individuationBottomAdd, "individuationBottomAdd");
                ViewExtKt.gone(individuationBottomAdd);
                if (str != null) {
                    AppExtendKt.toast(str);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void getShowData(final int position) {
        if (position < 0 || position >= this.adapter.getData().size()) {
            LinearLayout individuationBottomAdd = getBinding().individuationBottomAdd;
            Intrinsics.checkNotNullExpressionValue(individuationBottomAdd, "individuationBottomAdd");
            ViewExtKt.gone(individuationBottomAdd);
            return;
        }
        if (this.adapter.getSelectedPosition() == -1) {
            LinearLayout individuationBottomAdd2 = getBinding().individuationBottomAdd;
            Intrinsics.checkNotNullExpressionValue(individuationBottomAdd2, "individuationBottomAdd");
            ViewExtKt.gone(individuationBottomAdd2);
            return;
        }
        LinearLayout individuationBottomAdd3 = getBinding().individuationBottomAdd;
        Intrinsics.checkNotNullExpressionValue(individuationBottomAdd3, "individuationBottomAdd");
        ViewExtKt.visible(individuationBottomAdd3);
        LinearLayout linearLayout = getBinding().individuationBottomAdd;
        if (this.adapter.getItem(position).getPrivilegeRoleUse()) {
            getBinding().individuationBottomAddTv.setBackgroundResource(R.drawable.shape_color_text_bright);
        } else {
            getBinding().individuationBottomAddTv.setBackgroundResource(((Number) AppExtendKt.go(TuplesKt.to(Integer.valueOf(!this.adapter.getItem(position).getPrivilegeRoleUse() ? R.drawable.bg_button_agree : R.drawable.shape_color_text_bright), Integer.valueOf(R.drawable.shape_gray)), this.adapter.getData().get(position).getInUse() == 0)).intValue());
        }
        getBinding().individuationBottomAddTv.setText(this.adapter.getData().get(position).getInUse() == 0 ? this.adapter.getItem(position).getPrivilegeRoleUse() ? "去开通VIP" : "装扮" : "取消使用");
        getBinding().individuationBottomAddTv.setTextColor((this.adapter.getData().get(position).getInUse() == 0 || this.adapter.getItem(position).getPrivilegeRoleUse()) ? requireContext().getColor(R.color.color_card_1) : requireContext().getColor(R.color.color_primary));
        Intrinsics.checkNotNullExpressionValue(linearLayout, "apply(...)");
        AppExtendKt.setOnClickListen$default(linearLayout, 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.me.box.IndividuationBottomFragment$getShowData$2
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
                IndividuationBottomAdapter individuationBottomAdapter;
                IndividuationBottomAdapter individuationBottomAdapter2;
                IndividuationBottomAdapter individuationBottomAdapter3;
                IndividuationBottomAdapter individuationBottomAdapter4;
                individuationBottomAdapter = IndividuationBottomFragment.this.adapter;
                if (individuationBottomAdapter.getData().get(position).getInUse() != 0) {
                    IndividuationBottomFragment individuationBottomFragment = IndividuationBottomFragment.this;
                    individuationBottomAdapter2 = individuationBottomFragment.adapter;
                    individuationBottomFragment.getHeadImageDelete(individuationBottomAdapter2.getData().get(position).getId(), position);
                    return;
                }
                individuationBottomAdapter3 = IndividuationBottomFragment.this.adapter;
                if (!individuationBottomAdapter3.getItem(position).getPrivilegeRoleUse()) {
                    IndividuationBottomFragment individuationBottomFragment2 = IndividuationBottomFragment.this;
                    individuationBottomAdapter4 = individuationBottomFragment2.adapter;
                    individuationBottomFragment2.getHeadImageAdd(individuationBottomAdapter4.getData().get(position).getId(), position);
                } else {
                    VipPayActivity.Companion companion = VipPayActivity.INSTANCE;
                    FragmentActivity requireActivity = IndividuationBottomFragment.this.requireActivity();
                    Intrinsics.checkNotNullExpressionValue(requireActivity, "requireActivity(...)");
                    companion.start(requireActivity, IndividuationBottomFragment.this.getString(R.string.vip_member_center));
                    EventTrackingManager.statistics$default(EventTrackingManager.INSTANCE, TrackingModelEnum.ME.getModelId(), MeTab.VIP_ENTRANCE_CLICK.getModelType(), null, 4, null);
                }
            }
        }, 1, null);
    }

    private final IndividuationBottomViewModel getViewModel() {
        return (IndividuationBottomViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$0(IndividuationBottomFragment this$0, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(baseQuickAdapter, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter(view, "<anonymous parameter 1>");
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - this$0.lastClickTime < this$0.clickInterval) {
            return;
        }
        this$0.lastClickTime = currentTimeMillis;
        this$0.adapter.setSelectedPosition(i);
        int selectedPosition = this$0.adapter.getSelectedPosition();
        if (selectedPosition != -1) {
            this$0.getShowData(selectedPosition);
            return;
        }
        LinearLayout individuationBottomAdd = this$0.getBinding().individuationBottomAdd;
        Intrinsics.checkNotNullExpressionValue(individuationBottomAdd, "individuationBottomAdd");
        ViewExtKt.gone(individuationBottomAdd);
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseFragment
    public void initView() {
        getBinding().individuationBottomRecyclerview.setLayoutManager(new LinearLayoutManager(requireContext()));
        getBinding().individuationBottomRecyclerview.setAdapter(this.adapter);
        this.adapter.setOnItemClickListener(new OnItemClickListener() { // from class: tv
            @Override // com.chad.library.adapter.base.listener.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                IndividuationBottomFragment.initView$lambda$0(IndividuationBottomFragment.this, baseQuickAdapter, view, i);
            }
        });
        getIconList();
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseFragment
    public void loadData() {
    }
}
