package com.zjwh.android_wh_physicalfitness.mvi.indoor;

import android.content.Context;
import androidx.core.app.NotificationCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.zjwh.android_wh_physicalfitness.adapter.VideoListFragmentAdapter;
import com.zjwh.android_wh_physicalfitness.common.BaseFragment;
import com.zjwh.android_wh_physicalfitness.databinding.FragmentVideoListBinding;
import com.zjwh.android_wh_physicalfitness.entity.VideoListBean;
import com.zjwh.android_wh_physicalfitness.mvi.indoor.VideoListContract;
import com.zjwh.android_wh_physicalfitness.view.SWItemDecoration;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.xutils.common.util.DensityUtil;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004B\u0005¢\u0006\u0002\u0010\u0005J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\b\u0010\u0010\u001a\u00020\rH\u0016J\u0010\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0014\u001a\u00020\rH\u0014J\b\u0010\u0015\u001a\u00020\rH\u0014J\u0010\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\u001e\u0010\u0019\u001a\u00020\r2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J\u001e\u0010\u001f\u001a\u00020\r2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J\b\u0010 \u001a\u00020\rH\u0016J\u0018\u0010!\u001a\u00020\r2\u0006\u0010\"\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J\u0016\u0010#\u001a\u00020\r2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bH\u0016R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/indoor/VideoListFragment;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseFragment;", "Lcom/zjwh/android_wh_physicalfitness/databinding/FragmentVideoListBinding;", "Lcom/zjwh/android_wh_physicalfitness/mvi/indoor/VideoListContract$IView;", "Lcom/zjwh/android_wh_physicalfitness/adapter/VideoListFragmentAdapter$OnPlayClick;", "()V", "mActivity", "Lcom/zjwh/android_wh_physicalfitness/mvi/indoor/ExerciseRunActivity;", "mAdapter", "Lcom/zjwh/android_wh_physicalfitness/adapter/VideoListFragmentAdapter;", "mPresenter", "Lcom/zjwh/android_wh_physicalfitness/mvi/indoor/VideoListContract$IPresenter;", "changeLockState", "", "lock", "", "downloadVideoError", "downloadVideoSuccess", "saveFilePath", "", "initView", "loadData", "onAttach", "context", "Landroid/content/Context;", "onDownloadClick", "list", "", "Lcom/zjwh/android_wh_physicalfitness/entity/VideoListBean;", "position", "", "onPlayClick", "showError", "showProgress", NotificationCompat.CATEGORY_PROGRESS, "showVideoList", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class VideoListFragment extends BaseFragment<FragmentVideoListBinding> implements VideoListContract.IView, VideoListFragmentAdapter.OnPlayClick {

    @Nullable
    private ExerciseRunActivity mActivity;

    @Nullable
    private VideoListFragmentAdapter mAdapter;

    @Nullable
    private VideoListContract.IPresenter mPresenter;

    public final void changeLockState(boolean lock) {
        FragmentVideoListBinding binding = getBinding();
        if (lock) {
            binding.lockView.requestFocus();
        } else {
            binding.lockView.clearFocus();
        }
        binding.lockView.setClickable(lock);
        binding.lockView.setVisibility(lock ? 0 : 8);
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.indoor.VideoListContract.IView
    public void downloadVideoError() {
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.indoor.VideoListContract.IView
    public void downloadVideoSuccess(@NotNull String saveFilePath) {
        Intrinsics.checkNotNullParameter(saveFilePath, "saveFilePath");
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseFragment
    public void initView() {
        this.mPresenter = new VideoListPImpl(this);
        VideoListFragmentAdapter videoListFragmentAdapter = new VideoListFragmentAdapter();
        this.mAdapter = videoListFragmentAdapter;
        videoListFragmentAdapter.setPlayListener(this);
        FragmentVideoListBinding binding = getBinding();
        binding.lockView.setVisibility(8);
        binding.lockView.setClickable(false);
        binding.lockView.clearFocus();
        binding.recyclerView.setLayoutManager(new LinearLayoutManager(requireContext(), 0, false));
        binding.recyclerView.addItemDecoration(new SWItemDecoration(0, 0, DensityUtil.dip2px(8.0f), 0));
        binding.recyclerView.setAdapter(this.mAdapter);
        VideoListContract.IPresenter iPresenter = this.mPresenter;
        if (iPresenter != null) {
            Context requireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
            iPresenter.getData(requireContext);
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseFragment
    public void loadData() {
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseFragment, androidx.fragment.app.Fragment
    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        this.mActivity = (ExerciseRunActivity) context;
    }

    @Override // com.zjwh.android_wh_physicalfitness.adapter.VideoListFragmentAdapter.OnPlayClick
    public void onDownloadClick(@NotNull List<VideoListBean> list, int position) {
        Intrinsics.checkNotNullParameter(list, "list");
        ExerciseRunActivity exerciseRunActivity = this.mActivity;
        if (exerciseRunActivity != null) {
            exerciseRunActivity.showDownloadView(list, position);
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.adapter.VideoListFragmentAdapter.OnPlayClick
    public void onPlayClick(@NotNull List<VideoListBean> list, int position) {
        Intrinsics.checkNotNullParameter(list, "list");
        ExerciseRunActivity exerciseRunActivity = this.mActivity;
        if (exerciseRunActivity != null) {
            exerciseRunActivity.showVideoPlayView(list, position);
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.indoor.VideoListContract.IView
    public void showError() {
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.indoor.VideoListContract.IView
    public void showProgress(int progress, int position) {
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.indoor.VideoListContract.IView
    public void showVideoList(@NotNull List<VideoListBean> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        VideoListFragmentAdapter videoListFragmentAdapter = this.mAdapter;
        if (videoListFragmentAdapter != null) {
            videoListFragmentAdapter.setData(list);
        }
    }
}
