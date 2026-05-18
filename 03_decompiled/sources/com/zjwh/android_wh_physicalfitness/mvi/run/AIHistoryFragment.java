package com.zjwh.android_wh_physicalfitness.mvi.run;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.camera.core.impl.LiveDataObservable;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.zjwh.android_wh_physicalfitness.adapter.SportRecorderListAdapter;
import com.zjwh.android_wh_physicalfitness.common.BaseActivity;
import com.zjwh.android_wh_physicalfitness.common.BaseDialog;
import com.zjwh.android_wh_physicalfitness.common.BaseFragment;
import com.zjwh.android_wh_physicalfitness.databinding.FragmentAiHistoryBinding;
import com.zjwh.android_wh_physicalfitness.entity.ai.AiSportRecordEntity;
import com.zjwh.android_wh_physicalfitness.entity.ai.RecordInfo;
import com.zjwh.android_wh_physicalfitness.entity.ai.VideoRecordEntity;
import com.zjwh.android_wh_physicalfitness.mvi.ai.AiReportServerActivity;
import com.zjwh.android_wh_physicalfitness.mvi.ai.AiSportReportActivity;
import com.zjwh.android_wh_physicalfitness.mvi.run.mode.AiSportReportViewModel;
import com.zjwh.android_wh_physicalfitness.mvi.run.mode.SportRecorderListViewModel;
import com.zjwh.android_wh_physicalfitness.othe.VideoRecordUploadManger;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.view.dialog.AISportPermissionsDialog;
import com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u000f\u001a\u00020\u0010H\u0014J\b\u0010\u0011\u001a\u00020\u0010H\u0015J\b\u0010\u0012\u001a\u00020\u0010H\u0016J\u0010\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0007H\u0002J\b\u0010\u0015\u001a\u00020\u0010H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/run/AIHistoryFragment;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseFragment;", "Lcom/zjwh/android_wh_physicalfitness/databinding/FragmentAiHistoryBinding;", "()V", "adapter", "Lcom/zjwh/android_wh_physicalfitness/adapter/SportRecorderListAdapter;", "isOne", "", "massage", "", "viewModel", "Lcom/zjwh/android_wh_physicalfitness/mvi/run/mode/SportRecorderListViewModel;", "viewModelUpload", "Lkotlin/Lazy;", "Lcom/zjwh/android_wh_physicalfitness/mvi/run/mode/AiSportReportViewModel;", "initView", "", "loadData", "onResume", "requestData", "isRefresh", "smartRefreshListener", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class AIHistoryFragment extends BaseFragment<FragmentAiHistoryBinding> {
    private SportRecorderListAdapter adapter;
    private boolean isOne;

    @NotNull
    private final SportRecorderListViewModel viewModel = new SportRecorderListViewModel();

    @NotNull
    private final Lazy<AiSportReportViewModel> viewModelUpload = LazyKt.lazy(new Function0<AiSportReportViewModel>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.AIHistoryFragment$viewModelUpload$1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final AiSportReportViewModel invoke() {
            return new AiSportReportViewModel();
        }
    });

    @NotNull
    private CharSequence massage = "运动已结束，是否上传运动成绩及视频";

    /* JADX INFO: Access modifiers changed from: private */
    public final void requestData(boolean isRefresh) {
        SportRecorderListViewModel sportRecorderListViewModel = this.viewModel;
        SmartRefreshLayout smartRefresh = getBinding().smartRefresh;
        Intrinsics.checkNotNullExpressionValue(smartRefresh, "smartRefresh");
        sportRecorderListViewModel.getFuseSportList(smartRefresh, isRefresh, new Function2<Boolean, List<RecordInfo>, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.AIHistoryFragment$requestData$1
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, List<RecordInfo> list) {
                invoke(bool.booleanValue(), list);
                return Unit.INSTANCE;
            }

            public final void invoke(boolean z, @NotNull List<RecordInfo> dataList) {
                SportRecorderListAdapter sportRecorderListAdapter;
                FragmentAiHistoryBinding binding;
                FragmentAiHistoryBinding binding2;
                SportRecorderListAdapter sportRecorderListAdapter2;
                SportRecorderListAdapter sportRecorderListAdapter3;
                Intrinsics.checkNotNullParameter(dataList, "dataList");
                if (z) {
                    sportRecorderListAdapter3 = AIHistoryFragment.this.adapter;
                    if (sportRecorderListAdapter3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("adapter");
                        sportRecorderListAdapter3 = null;
                    }
                    sportRecorderListAdapter3.setNewInstance(dataList);
                } else {
                    sportRecorderListAdapter = AIHistoryFragment.this.adapter;
                    if (sportRecorderListAdapter == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("adapter");
                        sportRecorderListAdapter = null;
                    }
                    sportRecorderListAdapter.addData((Collection) dataList);
                }
                if (dataList.size() > 1) {
                    CollectionsKt.sortWith(dataList, new Comparator() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.AIHistoryFragment$requestData$1$invoke$$inlined$sortByDescending$1
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.util.Comparator
                        public final int compare(T t, T t2) {
                            return ComparisonsKt.compareValues(Long.valueOf(((RecordInfo) t2).getScoreDate()), Long.valueOf(((RecordInfo) t).getScoreDate()));
                        }
                    });
                }
                binding = AIHistoryFragment.this.getBinding();
                ImageView vNoContent = binding.vNoContent;
                Intrinsics.checkNotNullExpressionValue(vNoContent, "vNoContent");
                binding2 = AIHistoryFragment.this.getBinding();
                TextView tvNoContent = binding2.tvNoContent;
                Intrinsics.checkNotNullExpressionValue(tvNoContent, "tvNoContent");
                ArrayList<View> arrayListOf = CollectionsKt.arrayListOf(vNoContent, tvNoContent);
                AIHistoryFragment aIHistoryFragment = AIHistoryFragment.this;
                for (View view : arrayListOf) {
                    sportRecorderListAdapter2 = aIHistoryFragment.adapter;
                    if (sportRecorderListAdapter2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("adapter");
                        sportRecorderListAdapter2 = null;
                    }
                    view.setVisibility(sportRecorderListAdapter2.getData().isEmpty() ^ true ? 8 : 0);
                }
            }
        });
    }

    private final void smartRefreshListener() {
        SportRecorderListViewModel sportRecorderListViewModel = this.viewModel;
        FragmentActivity requireActivity = requireActivity();
        Intrinsics.checkNotNull(requireActivity, "null cannot be cast to non-null type com.zjwh.android_wh_physicalfitness.common.BaseActivity<*>");
        sportRecorderListViewModel.selectFromSQL((BaseActivity) requireActivity, new AIHistoryFragment$smartRefreshListener$1(this));
        requestData(true);
        this.isOne = true;
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseFragment
    public void initView() {
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseFragment
    @SuppressLint({"RestrictedApi"})
    public void loadData() {
        this.adapter = new SportRecorderListAdapter(new Function1<Integer, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.AIHistoryFragment$loadData$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                invoke(num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(final int i) {
                SportRecorderListAdapter sportRecorderListAdapter;
                Lazy lazy;
                sportRecorderListAdapter = AIHistoryFragment.this.adapter;
                if (sportRecorderListAdapter == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                    sportRecorderListAdapter = null;
                }
                final AiSportRecordEntity sqlDataModel = sportRecorderListAdapter.getData().get(i).getSqlDataModel();
                if (sqlDataModel != null) {
                    final AIHistoryFragment aIHistoryFragment = AIHistoryFragment.this;
                    lazy = aIHistoryFragment.viewModelUpload;
                    ((AiSportReportViewModel) lazy.getValue()).getSportHistoryPermissions(sqlDataModel.getSportId(), new Function1<Integer, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.AIHistoryFragment$loadData$1$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                            invoke(num.intValue());
                            return Unit.INSTANCE;
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.CharSequence] */
                        /* JADX WARN: Type inference failed for: r3v5, types: [java.lang.CharSequence] */
                        public final void invoke(int i2) {
                            CharSequence charSequence;
                            String str = i2 != 1 ? i2 != 2 ? i2 != 3 ? "" : "运动已结束，是否上传运动成绩及视频。上传后将允许老师查看成绩及视频" : "运动已结束，是否上传运动成绩及视频。上传后允许老师查看成绩" : "运动已结束，是否上传运动成绩及视频";
                            AIHistoryFragment aIHistoryFragment2 = AIHistoryFragment.this;
                            String str2 = str;
                            if (i2 == 2) {
                                str2 = AppExtendKt.setTextSpan(str, AppExtendKt.go(TuplesKt.to(23, 29), AppExtendKt.toStyleSpan(1)), AppExtendKt.go(TuplesKt.to(23, 29), AppExtendKt.toForegroundColorSpan("#FF333333")));
                            } else if (i2 == 3) {
                                str2 = AppExtendKt.setTextSpan(str, AppExtendKt.go(TuplesKt.to(23, 31), AppExtendKt.toStyleSpan(1)), AppExtendKt.go(TuplesKt.to(23, 31), AppExtendKt.toForegroundColorSpan("#FF333333")), AppExtendKt.go(TuplesKt.to(31, 33), AppExtendKt.toForegroundColorSpan("#FFFF0707")));
                            }
                            aIHistoryFragment2.massage = str2;
                            Context requireContext = AIHistoryFragment.this.requireContext();
                            Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                            AISportPermissionsDialog.Builder canceledOnTouchOutside = new AISportPermissionsDialog.Builder(requireContext).setCanceledOnTouchOutside(false);
                            charSequence = AIHistoryFragment.this.massage;
                            AISportPermissionsDialog.Builder message = canceledOnTouchOutside.setMessage(charSequence);
                            final AIHistoryFragment aIHistoryFragment3 = AIHistoryFragment.this;
                            final int i3 = i;
                            final AiSportRecordEntity aiSportRecordEntity = sqlDataModel;
                            message.setListener(new MessageDialog.OnListener() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.AIHistoryFragment$loadData$1$1$1.1
                                @Override // com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog.OnListener
                                public void onCancel(@Nullable BaseDialog baseDialog) {
                                    MessageDialog.OnListener.DefaultImpls.onCancel(this, baseDialog);
                                }

                                @Override // com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog.OnListener
                                public void onConfirm(@Nullable BaseDialog dialog) {
                                    SportRecorderListAdapter sportRecorderListAdapter2;
                                    SportRecorderListAdapter sportRecorderListAdapter3;
                                    Lazy lazy2;
                                    if (dialog != null) {
                                        dialog.dismiss();
                                    }
                                    sportRecorderListAdapter2 = AIHistoryFragment.this.adapter;
                                    SportRecorderListAdapter sportRecorderListAdapter4 = null;
                                    if (sportRecorderListAdapter2 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("adapter");
                                        sportRecorderListAdapter2 = null;
                                    }
                                    sportRecorderListAdapter2.getData().get(i3).setSending(true);
                                    sportRecorderListAdapter3 = AIHistoryFragment.this.adapter;
                                    if (sportRecorderListAdapter3 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("adapter");
                                    } else {
                                        sportRecorderListAdapter4 = sportRecorderListAdapter3;
                                    }
                                    sportRecorderListAdapter4.notifyItemChanged(i3);
                                    lazy2 = AIHistoryFragment.this.viewModelUpload;
                                    AiSportReportViewModel initConvertData = ((AiSportReportViewModel) lazy2.getValue()).initConvertData(aiSportRecordEntity);
                                    FragmentActivity requireActivity = AIHistoryFragment.this.requireActivity();
                                    Intrinsics.checkNotNull(requireActivity, "null cannot be cast to non-null type com.zjwh.android_wh_physicalfitness.common.BaseActivity<*>");
                                    BaseActivity baseActivity = (BaseActivity) requireActivity;
                                    final AIHistoryFragment aIHistoryFragment4 = AIHistoryFragment.this;
                                    final int i4 = i3;
                                    AiSportReportViewModel.uploadSportData$default(initConvertData, baseActivity, null, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.AIHistoryFragment$loadData$1$1$1$1$onConfirm$1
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
                                            SportRecorderListAdapter sportRecorderListAdapter5;
                                            SportRecorderListAdapter sportRecorderListAdapter6;
                                            sportRecorderListAdapter5 = AIHistoryFragment.this.adapter;
                                            SportRecorderListAdapter sportRecorderListAdapter7 = null;
                                            if (sportRecorderListAdapter5 == null) {
                                                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                                                sportRecorderListAdapter5 = null;
                                            }
                                            sportRecorderListAdapter5.getData().get(i4).setSending(false);
                                            sportRecorderListAdapter6 = AIHistoryFragment.this.adapter;
                                            if (sportRecorderListAdapter6 == null) {
                                                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                                            } else {
                                                sportRecorderListAdapter7 = sportRecorderListAdapter6;
                                            }
                                            sportRecorderListAdapter7.notifyItemChanged(i4);
                                        }
                                    }, 2, null);
                                }
                            }).show();
                        }
                    });
                }
            }
        }, new Function1<Integer, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.AIHistoryFragment$loadData$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                invoke(num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(int i) {
                SportRecorderListAdapter sportRecorderListAdapter;
                sportRecorderListAdapter = AIHistoryFragment.this.adapter;
                Unit unit = null;
                if (sportRecorderListAdapter == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                    sportRecorderListAdapter = null;
                }
                RecordInfo recordInfo = sportRecorderListAdapter.getData().get(i);
                AiSportRecordEntity sqlDataModel = recordInfo.getSqlDataModel();
                if (sqlDataModel != null) {
                    AIHistoryFragment aIHistoryFragment = AIHistoryFragment.this;
                    if (!recordInfo.getIsFromSql() || recordInfo.getIsSending() || recordInfo.getIsUploadComplete()) {
                        AiReportServerActivity.Companion companion = AiReportServerActivity.INSTANCE;
                        Context requireContext = aIHistoryFragment.requireContext();
                        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                        companion.start(requireContext, recordInfo);
                    } else {
                        AiSportReportActivity.Companion companion2 = AiSportReportActivity.INSTANCE;
                        FragmentActivity requireActivity = aIHistoryFragment.requireActivity();
                        Intrinsics.checkNotNullExpressionValue(requireActivity, "requireActivity(...)");
                        companion2.launch(requireActivity, sqlDataModel);
                    }
                    unit = Unit.INSTANCE;
                }
                if (unit == null) {
                    AiReportServerActivity.Companion companion3 = AiReportServerActivity.INSTANCE;
                    Context requireContext2 = AIHistoryFragment.this.requireContext();
                    Intrinsics.checkNotNullExpressionValue(requireContext2, "requireContext(...)");
                    companion3.start(requireContext2, recordInfo);
                }
            }
        });
        VideoRecordUploadManger.INSTANCE.getUploadSuccessListener().getLiveData().observe(requireActivity(), new AIHistoryFragment$sam$androidx_lifecycle_Observer$0(new Function1<LiveDataObservable.Result<VideoRecordEntity>, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.AIHistoryFragment$loadData$3
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(LiveDataObservable.Result<VideoRecordEntity> result) {
                invoke2(result);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(LiveDataObservable.Result<VideoRecordEntity> result) {
                SportRecorderListAdapter sportRecorderListAdapter;
                SportRecorderListAdapter sportRecorderListAdapter2;
                SportRecorderListViewModel sportRecorderListViewModel;
                SportRecorderListAdapter sportRecorderListAdapter3;
                SportRecorderListAdapter sportRecorderListAdapter4;
                SportRecorderListAdapter sportRecorderListAdapter5;
                SportRecorderListAdapter sportRecorderListAdapter6;
                VideoRecordEntity value = result.getValue();
                if (value != null) {
                    AIHistoryFragment aIHistoryFragment = AIHistoryFragment.this;
                    sportRecorderListAdapter = aIHistoryFragment.adapter;
                    SportRecorderListAdapter sportRecorderListAdapter7 = null;
                    if (sportRecorderListAdapter == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("adapter");
                        sportRecorderListAdapter = null;
                    }
                    int i = 0;
                    for (Object obj : sportRecorderListAdapter.getData()) {
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        sportRecorderListAdapter3 = aIHistoryFragment.adapter;
                        if (sportRecorderListAdapter3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("adapter");
                            sportRecorderListAdapter3 = null;
                        }
                        if (i < sportRecorderListAdapter3.getData().size()) {
                            sportRecorderListAdapter4 = aIHistoryFragment.adapter;
                            if (sportRecorderListAdapter4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                                sportRecorderListAdapter4 = null;
                            }
                            AiSportRecordEntity sqlDataModel = sportRecorderListAdapter4.getData().get(i).getSqlDataModel();
                            if (sqlDataModel != null && value.getTimeStamp() == sqlDataModel.getTimeStamp() && Intrinsics.areEqual(value.getUserId(), String.valueOf(sqlDataModel.getUserId()))) {
                                sportRecorderListAdapter5 = aIHistoryFragment.adapter;
                                if (sportRecorderListAdapter5 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                                    sportRecorderListAdapter5 = null;
                                }
                                sportRecorderListAdapter5.getData().get(i).setUploadComplete(true);
                                sportRecorderListAdapter6 = aIHistoryFragment.adapter;
                                if (sportRecorderListAdapter6 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                                    sportRecorderListAdapter6 = null;
                                }
                                sportRecorderListAdapter6.getData().get(i).setSending(false);
                            }
                        }
                        i = i2;
                    }
                    sportRecorderListAdapter2 = aIHistoryFragment.adapter;
                    if (sportRecorderListAdapter2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("adapter");
                    } else {
                        sportRecorderListAdapter7 = sportRecorderListAdapter2;
                    }
                    sportRecorderListAdapter7.notifyDataSetChanged();
                    sportRecorderListViewModel = aIHistoryFragment.viewModel;
                    sportRecorderListViewModel.deleteItem(value);
                }
            }
        }));
        this.viewModel.setSportId(0);
        RecyclerView recyclerView = getBinding().rvContent;
        SportRecorderListAdapter sportRecorderListAdapter = this.adapter;
        if (sportRecorderListAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            sportRecorderListAdapter = null;
        }
        recyclerView.setAdapter(sportRecorderListAdapter);
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (this.isOne) {
            getBinding().smartRefresh.autoRefresh();
        } else {
            smartRefreshListener();
        }
    }
}
