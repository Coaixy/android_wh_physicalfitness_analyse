package com.zjwh.android_wh_physicalfitness.mvi.run;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.annotation.DrawableRes;
import androidx.annotation.RawRes;
import androidx.annotation.StringRes;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.alipay.sdk.widget.d;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.listener.OnLoadMoreListener;
import com.scwang.smart.refresh.layout.listener.OnRefreshListener;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.adapter.ExerciseRecordAdapter;
import com.zjwh.android_wh_physicalfitness.common.BaseDialog;
import com.zjwh.android_wh_physicalfitness.common.BaseFragment;
import com.zjwh.android_wh_physicalfitness.common.action.StatusAction;
import com.zjwh.android_wh_physicalfitness.databinding.FragmentIndoorHistoryBinding;
import com.zjwh.android_wh_physicalfitness.entity.GetDrawChanceBean;
import com.zjwh.android_wh_physicalfitness.entity.PrizeListBean;
import com.zjwh.android_wh_physicalfitness.entity.UploadFormatEntity;
import com.zjwh.android_wh_physicalfitness.entity.eventbus.RecordOperateEvt;
import com.zjwh.android_wh_physicalfitness.entity.homepage.SemesterInfo;
import com.zjwh.android_wh_physicalfitness.entity.sport.ExerciseRecordBean;
import com.zjwh.android_wh_physicalfitness.listener.OnRecordClickListener;
import com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseDetailActivityKt;
import com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRecordContract;
import com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRecordPImpl;
import com.zjwh.android_wh_physicalfitness.mvi.run.IndoorHistoryFragment;
import com.zjwh.android_wh_physicalfitness.mvi.run.mode.UploadRecordContract;
import com.zjwh.android_wh_physicalfitness.mvi.run.mode.UploadRecordPImpl;
import com.zjwh.android_wh_physicalfitness.utils.ToastUtil;
import com.zjwh.android_wh_physicalfitness.utils.Utils;
import com.zjwh.android_wh_physicalfitness.view.StatusLayout;
import com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog;
import com.zjwh.android_wh_physicalfitness.view.dialog.PunchDialog;
import com.zjwh.android_wh_physicalfitness.view.recycler.LoadingFooter;
import com.zjwh.android_wh_physicalfitness.view.recycler.RecyclerViewStateUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 F2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u00042\u00020\u0005:\u0001FB\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u0017\u001a\u00020\u0018H\u0002J\b\u0010\u0019\u001a\u00020\u0018H\u0016J\b\u0010\u001a\u001a\u00020\u0018H\u0016J\n\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0016J\u0012\u0010\u001d\u001a\u00020\u00182\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0007J\b\u0010 \u001a\u00020\u0018H\u0014J\b\u0010!\u001a\u00020\u0018H\u0014J\b\u0010\"\u001a\u00020\u0018H\u0002J\u0010\u0010#\u001a\u00020\u00182\u0006\u0010$\u001a\u00020%H\u0016J\b\u0010&\u001a\u00020\u0018H\u0016J\u001a\u0010'\u001a\u00020\u00182\u0010\u0010(\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010*\u0018\u00010)H\u0016J\u0010\u0010+\u001a\u00020\u00182\u0006\u0010,\u001a\u00020-H\u0016J\u0018\u0010.\u001a\u00020\u00182\u0006\u0010/\u001a\u0002002\u0006\u00101\u001a\u00020-H\u0002J\u0010\u00102\u001a\u00020\u00182\u0006\u00103\u001a\u00020-H\u0016J\u0016\u00104\u001a\u00020\u00182\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00160)H\u0016J\b\u00105\u001a\u00020\u0018H\u0016J\u0010\u00106\u001a\u00020\u00182\u0006\u00107\u001a\u000208H\u0016J\b\u00109\u001a\u00020\u0018H\u0016J\b\u0010:\u001a\u00020\u0018H\u0016J\u0010\u0010;\u001a\u00020\u00182\u0006\u00107\u001a\u000208H\u0016J,\u0010<\u001a\u00020\u00182\u0006\u0010=\u001a\u0002082\b\u0010>\u001a\u0004\u0018\u0001082\b\u0010?\u001a\u0004\u0018\u00010@2\u0006\u0010A\u001a\u00020BH\u0016J\u0012\u0010C\u001a\u00020\u00182\b\u0010D\u001a\u0004\u0018\u00010EH\u0016R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u00020\u000eX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006G"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/run/IndoorHistoryFragment;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseFragment;", "Lcom/zjwh/android_wh_physicalfitness/databinding/FragmentIndoorHistoryBinding;", "Lcom/zjwh/android_wh_physicalfitness/mvi/indoor/ExerciseRecordContract$IView;", "Lcom/zjwh/android_wh_physicalfitness/mvi/run/mode/UploadRecordContract$IView;", "Lcom/zjwh/android_wh_physicalfitness/common/action/StatusAction;", "()V", "mAdapter", "Lcom/zjwh/android_wh_physicalfitness/adapter/ExerciseRecordAdapter;", "mGPSDialog", "Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog;", "mNetworkTimeDialog", "Lcom/zjwh/android_wh_physicalfitness/view/dialog/MessageDialog$Builder;", "mPresenter", "Lcom/zjwh/android_wh_physicalfitness/mvi/indoor/ExerciseRecordContract$IPresenter;", "getMPresenter", "()Lcom/zjwh/android_wh_physicalfitness/mvi/indoor/ExerciseRecordContract$IPresenter;", "setMPresenter", "(Lcom/zjwh/android_wh_physicalfitness/mvi/indoor/ExerciseRecordContract$IPresenter;)V", "mSavePresenter", "Lcom/zjwh/android_wh_physicalfitness/mvi/run/mode/UploadRecordContract$IPresenter;", "recordBean", "Lcom/zjwh/android_wh_physicalfitness/entity/sport/ExerciseRecordBean;", "checkGPS", "", "clickSingleSemester", "dismissLoading", "getStatusLayout", "Lcom/zjwh/android_wh_physicalfitness/view/StatusLayout;", "handlerRefresh", "evt", "Lcom/zjwh/android_wh_physicalfitness/entity/eventbus/RecordOperateEvt;", "initView", "loadData", "loadMoreData", "onConfigurationChanged", "newConfig", "Landroid/content/res/Configuration;", "onDestroy", "refreshDrawerData", "list", "", "Lcom/zjwh/android_wh_physicalfitness/entity/homepage/SemesterInfo;", "removeMoreItem", "hasMore", "", "requestList", "requestType", "", "needLoading", "setRefresh", d.n, "showData", "showEmpty", "showFirstError", "error", "", "showHandleNetworkTime", "showLoading", "showMoreError", "uploadFailed", "title", "message", "uploadFormatEntity", "Lcom/zjwh/android_wh_physicalfitness/entity/UploadFormatEntity;", "flag", "", "uploadSuccess", "bean", "Lcom/zjwh/android_wh_physicalfitness/entity/GetDrawChanceBean;", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class IndoorHistoryFragment extends BaseFragment<FragmentIndoorHistoryBinding> implements ExerciseRecordContract.IView, UploadRecordContract.IView, StatusAction {
    public static final int REQUEST_TYPE_ALL = 1;
    public static final int REQUEST_TYPE_MONTH = 2;
    public static final int REQUEST_TYPE_WEEK = 3;
    public static final int STATE_TYPE_CHEAT = 2;
    public static final int STATE_TYPE_NORMAL = 0;
    public static final int STATE_TYPE_NOT_PUNCH = 1;
    public static final int STATE_TYPE_NOT_UPLOAD = 99;

    @Nullable
    private ExerciseRecordAdapter mAdapter;

    @Nullable
    private BaseDialog mGPSDialog;

    @Nullable
    private MessageDialog.Builder mNetworkTimeDialog;
    public ExerciseRecordContract.IPresenter mPresenter;

    @Nullable
    private UploadRecordContract.IPresenter mSavePresenter;

    @Nullable
    private ExerciseRecordBean recordBean;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void checkGPS() {
        BaseDialog baseDialog;
        if (Utils.isLocationEnabled(requireContext())) {
            ExerciseRecordBean exerciseRecordBean = this.recordBean;
            if (exerciseRecordBean != null) {
                PunchDialog.Companion companion = PunchDialog.INSTANCE;
                companion.newInstance(exerciseRecordBean, 2).show(requireActivity().getSupportFragmentManager(), companion.getTAG());
                return;
            }
            return;
        }
        if (this.mGPSDialog == null) {
            Context requireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
            this.mGPSDialog = ((MessageDialog.Builder) ((MessageDialog.Builder) new MessageDialog.Builder(requireContext).setCanceledOnTouchOutside(false)).setCancelable(false)).setTitle(R.string.no_gps).setMessage(R.string.msg_no_gps).setCancel(R.string.cancel).setConfirm(R.string.open).setListener(new MessageDialog.OnListener() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.IndoorHistoryFragment$checkGPS$1
                @Override // com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog.OnListener
                public void onCancel(@Nullable BaseDialog dialog) {
                    if (dialog != null) {
                        dialog.dismiss();
                    }
                }

                @Override // com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog.OnListener
                public void onConfirm(@Nullable BaseDialog dialog) {
                    if (dialog != null) {
                        dialog.dismiss();
                    }
                    try {
                        Intent intent = new Intent("android.settings.LOCATION_SOURCE_SETTINGS");
                        PackageManager packageManager = IndoorHistoryFragment.this.requireActivity().getPackageManager();
                        if ((packageManager != null ? packageManager.resolveActivity(intent, 65536) : null) != null) {
                            IndoorHistoryFragment.this.startActivity(intent);
                        } else {
                            ToastUtil.INSTANCE.show("启动错误，请手动开启gps");
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }).create();
        }
        BaseDialog baseDialog2 = this.mGPSDialog;
        if (baseDialog2 == null || baseDialog2.isShowing() || (baseDialog = this.mGPSDialog) == null) {
            return;
        }
        baseDialog.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadData$lambda$5$lambda$0(IndoorHistoryFragment this$0, RefreshLayout it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(it, "it");
        this$0.getMPresenter().refreshData(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadData$lambda$5$lambda$1(IndoorHistoryFragment this$0, RefreshLayout it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(it, "it");
        this$0.loadMoreData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadData$lambda$5$lambda$2(IndoorHistoryFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.requestList(1, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadData$lambda$5$lambda$3(IndoorHistoryFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.requestList(2, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadData$lambda$5$lambda$4(IndoorHistoryFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.requestList(3, true);
    }

    private final void loadMoreData() {
        if (requireActivity().isFinishing() || !getMPresenter().getMHasMore() || getMPresenter().isFirstPage()) {
            return;
        }
        getMPresenter().getData(false);
    }

    private final void requestList(int requestType, boolean needLoading) {
        getBinding().tvTypeAll.setSelected(requestType == 1);
        getBinding().tvTypeMonth.setSelected(requestType == 2);
        getBinding().tvTypeWeek.setSelected(requestType == 3);
        getMPresenter().setRequestType(requestType);
        getMPresenter().refreshData(needLoading);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showMoreError$lambda$6(IndoorHistoryFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        RecyclerViewStateUtils.setFooterViewState(this$0.requireActivity(), this$0.getBinding().recyclerView, 20, LoadingFooter.State.Loading, null);
        this$0.getMPresenter().getData(false);
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRecordContract.IView
    public void clickSingleSemester() {
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRecordContract.IView
    public void dismissLoading() {
        dismissLoadingDialog();
    }

    @NotNull
    public final ExerciseRecordContract.IPresenter getMPresenter() {
        ExerciseRecordContract.IPresenter iPresenter = this.mPresenter;
        if (iPresenter != null) {
            return iPresenter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
        return null;
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    @Nullable
    public StatusLayout getStatusLayout() {
        return getBinding().loadingEmptyLayout;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void handlerRefresh(@Nullable RecordOperateEvt evt) {
        if (evt != null) {
            if (evt.getOperateType() == 3 && evt.getFromType() == 2) {
                Context requireContext = requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                ((MessageDialog.Builder) ((MessageDialog.Builder) new MessageDialog.Builder(requireContext).setCancelable(false)).setCanceledOnTouchOutside(false)).setTitle("获取定位失败").setMessage("无法获取定位，请确认开启定位功能后重试。（可在锻炼记录补充打卡）").setConfirm("确定").setCancel("取消").setListener(new MessageDialog.OnListener() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.IndoorHistoryFragment$handlerRefresh$1
                    @Override // com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog.OnListener
                    public void onCancel(@Nullable BaseDialog baseDialog) {
                        MessageDialog.OnListener.DefaultImpls.onCancel(this, baseDialog);
                    }

                    @Override // com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog.OnListener
                    public void onConfirm(@Nullable BaseDialog dialog) {
                        if (dialog != null) {
                            dialog.dismiss();
                        }
                    }
                }).show();
                return;
            }
            if (evt.getBean() == null) {
                getBinding().refreshLayout.autoRefresh();
                getMPresenter().refreshData(false);
                return;
            }
            if (evt.getFromType() == 2 && evt.getOperateType() == 1) {
                FragmentActivity requireActivity = requireActivity();
                Intrinsics.checkNotNullExpressionValue(requireActivity, "requireActivity(...)");
                long indoorId = evt.getBean().getIndoorId();
                int totalStep = evt.getBean().getTotalStep();
                ArrayList<PrizeListBean> prizeList = evt.getPrizeList();
                Intrinsics.checkNotNullExpressionValue(prizeList, "getPrizeList(...)");
                ExerciseDetailActivityKt.startExerciseDetailActivity(requireActivity, indoorId, totalStep, prizeList);
            }
            ExerciseRecordAdapter exerciseRecordAdapter = this.mAdapter;
            if (exerciseRecordAdapter != null) {
                ExerciseRecordBean bean = evt.getBean();
                Intrinsics.checkNotNullExpressionValue(bean, "getBean(...)");
                exerciseRecordAdapter.updatePunchData(bean);
            }
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseFragment
    public void initView() {
        EventBus.getDefault().register(this);
        setMPresenter(new ExerciseRecordPImpl(this));
        getMPresenter().addSemesterData();
        requestList(1, false);
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseFragment
    public void loadData() {
        FragmentIndoorHistoryBinding binding = getBinding();
        binding.recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        ExerciseRecordAdapter exerciseRecordAdapter = new ExerciseRecordAdapter(new OnRecordClickListener() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.IndoorHistoryFragment$loadData$1$1
            @Override // com.zjwh.android_wh_physicalfitness.listener.OnRecordClickListener
            public void onPunch(@NotNull ExerciseRecordBean bean) {
                Intrinsics.checkNotNullParameter(bean, "bean");
                IndoorHistoryFragment.this.recordBean = new ExerciseRecordBean(bean.getIndoorId(), bean.getComplete(), bean.getState(), bean.getTotalStep(), bean.getTotalTime(), false, bean.getMinRunTime(), bean.getStartTime(), bean.getMinSteps(), null, null, 0L, null, 0L, 0, 15872, null);
                IndoorHistoryFragment.this.checkGPS();
            }

            @Override // com.zjwh.android_wh_physicalfitness.listener.OnRecordClickListener
            public void onUpload(@NotNull ExerciseRecordBean bean) {
                UploadRecordContract.IPresenter iPresenter;
                UploadRecordContract.IPresenter iPresenter2;
                Intrinsics.checkNotNullParameter(bean, "bean");
                iPresenter = IndoorHistoryFragment.this.mSavePresenter;
                if (iPresenter == null) {
                    IndoorHistoryFragment indoorHistoryFragment = IndoorHistoryFragment.this;
                    Context requireContext = indoorHistoryFragment.requireContext();
                    Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                    indoorHistoryFragment.mSavePresenter = new UploadRecordPImpl(indoorHistoryFragment, requireContext);
                }
                iPresenter2 = IndoorHistoryFragment.this.mSavePresenter;
                if (iPresenter2 != null) {
                    iPresenter2.uploadRecord(IndoorHistoryFragment.this.getMPresenter().getSportRecord(Long.valueOf(bean.getTimestamp())), bean.getTimestamp());
                }
            }
        });
        this.mAdapter = exerciseRecordAdapter;
        binding.recyclerView.setAdapter(exerciseRecordAdapter);
        binding.refreshLayout.setOnRefreshListener(new OnRefreshListener() { // from class: zv
            @Override // com.scwang.smart.refresh.layout.listener.OnRefreshListener
            public final void onRefresh(RefreshLayout refreshLayout) {
                IndoorHistoryFragment.loadData$lambda$5$lambda$0(IndoorHistoryFragment.this, refreshLayout);
            }
        });
        binding.refreshLayout.setOnLoadMoreListener(new OnLoadMoreListener() { // from class: aw
            @Override // com.scwang.smart.refresh.layout.listener.OnLoadMoreListener
            public final void onLoadMore(RefreshLayout refreshLayout) {
                IndoorHistoryFragment.loadData$lambda$5$lambda$1(IndoorHistoryFragment.this, refreshLayout);
            }
        });
        binding.tvTypeAll.setOnClickListener(new View.OnClickListener() { // from class: bw
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                IndoorHistoryFragment.loadData$lambda$5$lambda$2(IndoorHistoryFragment.this, view);
            }
        });
        binding.tvTypeMonth.setOnClickListener(new View.OnClickListener() { // from class: cw
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                IndoorHistoryFragment.loadData$lambda$5$lambda$3(IndoorHistoryFragment.this, view);
            }
        });
        binding.tvTypeWeek.setOnClickListener(new View.OnClickListener() { // from class: dw
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                IndoorHistoryFragment.loadData$lambda$5$lambda$4(IndoorHistoryFragment.this, view);
            }
        });
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(@NotNull Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        UploadRecordContract.IPresenter iPresenter = this.mSavePresenter;
        if (iPresenter != null) {
            iPresenter.onConfigurationChanged();
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        getMPresenter().onDestroy();
        UploadRecordContract.IPresenter iPresenter = this.mSavePresenter;
        if (iPresenter != null) {
            iPresenter.onDestroy();
        }
        this.mSavePresenter = null;
        EventBus.getDefault().unregister(this);
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRecordContract.IView
    public void refreshDrawerData(@Nullable List<? extends SemesterInfo> list) {
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRecordContract.IView
    public void removeMoreItem(boolean hasMore) {
        if (requireActivity().isFinishing()) {
            return;
        }
        getBinding().refreshLayout.finishRefresh();
        getBinding().refreshLayout.finishLoadMore();
    }

    public final void setMPresenter(@NotNull ExerciseRecordContract.IPresenter iPresenter) {
        Intrinsics.checkNotNullParameter(iPresenter, "<set-?>");
        this.mPresenter = iPresenter;
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRecordContract.IView
    public void setRefresh(boolean refresh) {
        getBinding().refreshLayout.autoRefresh();
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    public void showComplete() {
        StatusAction.DefaultImpls.showComplete(this);
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRecordContract.IView
    public void showData(@NotNull List<ExerciseRecordBean> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        if (requireActivity().isFinishing()) {
            return;
        }
        showComplete();
        if (getMPresenter().isFirstPage()) {
            ExerciseRecordAdapter exerciseRecordAdapter = this.mAdapter;
            if (exerciseRecordAdapter != null) {
                exerciseRecordAdapter.setList(list);
            }
        } else {
            ExerciseRecordAdapter exerciseRecordAdapter2 = this.mAdapter;
            if (exerciseRecordAdapter2 != null) {
                exerciseRecordAdapter2.addData((Collection) list);
            }
        }
        getBinding().refreshLayout.setEnableLoadMore(getMPresenter().getMHasMore());
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRecordContract.IView
    public void showEmpty() {
        showEmptyLayout();
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    public void showEmptyLayout() {
        StatusAction.DefaultImpls.showEmptyLayout(this);
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    public void showError(@Nullable Drawable drawable, @Nullable CharSequence charSequence, @Nullable StatusLayout.OnRetryListener onRetryListener) {
        StatusAction.DefaultImpls.showError(this, drawable, charSequence, onRetryListener);
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRecordContract.IView
    public void showFirstError(@NotNull String error) {
        Intrinsics.checkNotNullParameter(error, "error");
        if (requireActivity().isFinishing()) {
            return;
        }
        showError(null, getString(R.string.txt_request_failure), new StatusLayout.OnRetryListener() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.IndoorHistoryFragment$showFirstError$1
            @Override // com.zjwh.android_wh_physicalfitness.view.StatusLayout.OnRetryListener
            public void onRetry(@NotNull StatusLayout layout) {
                Intrinsics.checkNotNullParameter(layout, "layout");
                IndoorHistoryFragment.this.showLoading();
                IndoorHistoryFragment.this.getMPresenter().refreshData(true);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.zjwh.android_wh_physicalfitness.mvi.run.mode.UploadRecordContract.IView
    public void showHandleNetworkTime() {
        MessageDialog.Builder builder = this.mNetworkTimeDialog;
        if (builder == null || !(builder == null || builder.isShowing())) {
            Context requireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
            MessageDialog.Builder builder2 = new MessageDialog.Builder(requireContext);
            this.mNetworkTimeDialog = builder2;
            MessageDialog.Builder builder3 = this.mNetworkTimeDialog;
            if (builder3 != null) {
            }
            MessageDialog.Builder builder4 = this.mNetworkTimeDialog;
            if (builder4 != null) {
                builder4.setTitle("提示");
            }
            MessageDialog.Builder builder5 = this.mNetworkTimeDialog;
            if (builder5 != null) {
                builder5.setMessage("为了您跑步记录的有效性，请修改为准确的北京时间后再上传记录");
            }
            MessageDialog.Builder builder6 = this.mNetworkTimeDialog;
            if (builder6 != null) {
                builder6.setConfirm("好的");
            }
            MessageDialog.Builder builder7 = this.mNetworkTimeDialog;
            if (builder7 != null) {
                builder7.setListener(new MessageDialog.OnListener() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.IndoorHistoryFragment$showHandleNetworkTime$1
                    @Override // com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog.OnListener
                    public void onCancel(@Nullable BaseDialog baseDialog) {
                        MessageDialog.OnListener.DefaultImpls.onCancel(this, baseDialog);
                    }

                    @Override // com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog.OnListener
                    public void onConfirm(@Nullable BaseDialog dialog) {
                        MessageDialog.Builder builder8;
                        builder8 = IndoorHistoryFragment.this.mNetworkTimeDialog;
                        if (builder8 != null) {
                            builder8.dismiss();
                        }
                    }
                });
            }
            MessageDialog.Builder builder8 = this.mNetworkTimeDialog;
            if (builder8 != null) {
                builder8.show();
            }
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    public void showLayout(@DrawableRes int i, @StringRes int i2, @Nullable StatusLayout.OnRetryListener onRetryListener) {
        StatusAction.DefaultImpls.showLayout(this, i, i2, onRetryListener);
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    public void showLoading(@RawRes int i) {
        StatusAction.DefaultImpls.showLoading(this, i);
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRecordContract.IView
    public void showMoreError(@NotNull String error) {
        Intrinsics.checkNotNullParameter(error, "error");
        if (requireActivity().isFinishing()) {
            return;
        }
        RecyclerViewStateUtils.setFooterViewState(requireActivity(), getBinding().recyclerView, 20, LoadingFooter.State.NetWorkError, new View.OnClickListener() { // from class: yv
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                IndoorHistoryFragment.showMoreError$lambda$6(IndoorHistoryFragment.this, view);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.zjwh.android_wh_physicalfitness.mvi.run.mode.UploadRecordContract.IView
    public void uploadFailed(@NotNull String title, @Nullable String message, @Nullable final UploadFormatEntity uploadFormatEntity, final long flag) {
        Intrinsics.checkNotNullParameter(title, "title");
        if (requireActivity().isFinishing()) {
            return;
        }
        dismissLoadingDialog();
        try {
            Context requireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
            MessageDialog.Builder title2 = ((MessageDialog.Builder) ((MessageDialog.Builder) new MessageDialog.Builder(requireContext).setCancelable(false)).setCanceledOnTouchOutside(false)).setTitle(title);
            if (message == null) {
                message = "";
            }
            title2.setMessage(message).setConfirm("以后再说").setConfirm("继续上传").setListener(new MessageDialog.OnListener() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.IndoorHistoryFragment$uploadFailed$1
                @Override // com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog.OnListener
                public void onCancel(@Nullable BaseDialog baseDialog) {
                    MessageDialog.OnListener.DefaultImpls.onCancel(this, baseDialog);
                }

                @Override // com.zjwh.android_wh_physicalfitness.view.dialog.MessageDialog.OnListener
                public void onConfirm(@Nullable BaseDialog dialog) {
                    UploadRecordContract.IPresenter iPresenter;
                    iPresenter = IndoorHistoryFragment.this.mSavePresenter;
                    if (iPresenter != null) {
                        iPresenter.uploadRecord(uploadFormatEntity, flag);
                    }
                }
            }).show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.run.mode.UploadRecordContract.IView
    public void uploadSuccess(@Nullable GetDrawChanceBean bean) {
        if (requireActivity().isFinishing()) {
            return;
        }
        dismissLoadingDialog();
        UploadFormatEntity sportRecord = getMPresenter().getSportRecord(null);
        if (bean == null || sportRecord == null) {
            EventBus.getDefault().post(new RecordOperateEvt(null, true, 2, 2));
            return;
        }
        this.recordBean = new ExerciseRecordBean(bean.getRrid(), bean.isCompleted(), !bean.isCompleted() ? 1 : 0, sportRecord.getTotalSteps(), (int) sportRecord.getTotalTime(), true, sportRecord.getSelRunTime(), sportRecord.getStartTime(), sportRecord.getMinSteps(), null, null, 0L, null, 0L, 0, 15872, null);
        if (bean.isCompleted()) {
            checkGPS();
        } else {
            EventBus.getDefault().post(new RecordOperateEvt(this.recordBean, true, 2, 2));
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    public void showEmptyLayout(@Nullable Drawable drawable, @Nullable CharSequence charSequence) {
        StatusAction.DefaultImpls.showEmptyLayout(this, drawable, charSequence);
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    public void showError(@Nullable StatusLayout.OnRetryListener onRetryListener) {
        StatusAction.DefaultImpls.showError(this, onRetryListener);
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    public void showLayout(@Nullable Drawable drawable, @Nullable CharSequence charSequence, @Nullable StatusLayout.OnRetryListener onRetryListener) {
        StatusAction.DefaultImpls.showLayout(this, drawable, charSequence, onRetryListener);
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRecordContract.IView, com.zjwh.android_wh_physicalfitness.mvi.run.mode.UploadRecordContract.IView
    public void showLoading() {
        showDialog(getString(R.string.txt_loading));
    }
}
