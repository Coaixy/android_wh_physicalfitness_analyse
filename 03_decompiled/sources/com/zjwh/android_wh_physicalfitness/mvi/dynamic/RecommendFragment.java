package com.zjwh.android_wh_physicalfitness.mvi.dynamic;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.SeekBar;
import androidx.annotation.DrawableRes;
import androidx.annotation.RawRes;
import androidx.annotation.StringRes;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.pangle.provider.ContentProviderManager;
import com.cdo.oaps.ad.OapsKey;
import com.google.android.exoplayer2.DefaultRenderersFactory;
import com.google.android.exoplayer2.ExoPlayer;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.Player;
import com.gyf.immersionbar.ImmersionBar;
import com.hjq.bar.OnTitleBarListener;
import com.hjq.bar.TitleBar;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.common.BaseFragment;
import com.zjwh.android_wh_physicalfitness.common.action.StatusAction;
import com.zjwh.android_wh_physicalfitness.databinding.FragmentRecommendBinding;
import com.zjwh.android_wh_physicalfitness.entity.dynamic.DynamicBean;
import com.zjwh.android_wh_physicalfitness.mvi.dynamic.DynamicDetailActivity;
import com.zjwh.android_wh_physicalfitness.mvi.dynamic.DynamicDetailContract;
import com.zjwh.android_wh_physicalfitness.mvi.dynamic.RecommendFragment;
import com.zjwh.android_wh_physicalfitness.utils.Utils;
import com.zjwh.android_wh_physicalfitness.view.ExpandableTextView;
import com.zjwh.android_wh_physicalfitness.view.StatusLayout;
import com.zjwh.android_wh_physicalfitness.view.dialog.MyConfirmDialog;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u0000 >2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u0006:\u0001>B\u0005¢\u0006\u0002\u0010\u0007J\u0010\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0016J\b\u0010 \u001a\u00020\u001dH\u0016J\n\u0010!\u001a\u0004\u0018\u00010\"H\u0016J\b\u0010#\u001a\u00020\u001dH\u0016J\u0010\u0010$\u001a\u00020\u001d2\u0006\u0010%\u001a\u00020&H\u0002J\b\u0010'\u001a\u00020\u001dH\u0014J\b\u0010(\u001a\u00020\u001dH\u0014J\b\u0010)\u001a\u00020\u001dH\u0016J\u0010\u0010*\u001a\u00020\u001d2\u0006\u0010+\u001a\u00020\rH\u0016J\b\u0010,\u001a\u00020\u001dH\u0016J\u0018\u0010-\u001a\u00020\u001d2\u0006\u0010.\u001a\u00020\r2\u0006\u0010/\u001a\u00020\u001fH\u0016J\b\u00100\u001a\u00020\u001dH\u0016J\b\u00101\u001a\u00020\u001dH\u0016J\u0010\u00102\u001a\u00020\u001d2\u0006\u00103\u001a\u000204H\u0016J\u0010\u00105\u001a\u00020\u001d2\u0006\u00106\u001a\u000207H\u0016J \u00108\u001a\u00020\u001d2\u0006\u00109\u001a\u0002072\u0006\u00106\u001a\u0002072\u0006\u0010:\u001a\u00020\rH\u0016J\u0018\u0010;\u001a\u00020\u001d2\u0006\u0010%\u001a\u00020&2\u0006\u0010<\u001a\u000207H\u0016J\b\u0010=\u001a\u00020\u001dH\u0002R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006?"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/dynamic/RecommendFragment;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseFragment;", "Lcom/zjwh/android_wh_physicalfitness/databinding/FragmentRecommendBinding;", "Lcom/zjwh/android_wh_physicalfitness/mvi/dynamic/DynamicDetailActivity$OnTouchListener;", "Lcom/google/android/exoplayer2/Player$Listener;", "Lcom/zjwh/android_wh_physicalfitness/mvi/dynamic/DynamicDetailContract$IView;", "Lcom/zjwh/android_wh_physicalfitness/common/action/StatusAction;", "()V", "firstClickTime", "", "handler", "Landroid/os/Handler;", "mNeedLikeList", "", "getMNeedLikeList", "()Z", "setMNeedLikeList", "(Z)V", "mPresenter", "Lcom/zjwh/android_wh_physicalfitness/mvi/dynamic/DynamicDetailContract$IPresenter;", "getMPresenter", "()Lcom/zjwh/android_wh_physicalfitness/mvi/dynamic/DynamicDetailContract$IPresenter;", "setMPresenter", "(Lcom/zjwh/android_wh_physicalfitness/mvi/dynamic/DynamicDetailContract$IPresenter;)V", "player", "Lcom/google/android/exoplayer2/ExoPlayer;", "updateProgressAction", "Ljava/lang/Runnable;", "changeConcernStatus", "", "interestStatus", "", "deleteSuccess", "getStatusLayout", "Lcom/zjwh/android_wh_physicalfitness/view/StatusLayout;", "handleComment", "initVideo", ContentProviderManager.PROVIDER_URI, "Landroid/net/Uri;", "initView", "loadData", "onDestroy", "onIsPlayingChanged", "isPlaying", "onPause", "onPlayerStateChanged", "playWhenReady", "playbackState", "onResume", "onTouch", "showDetail", "detailBean", "Lcom/zjwh/android_wh_physicalfitness/entity/dynamic/DynamicBean;", "showError", "message", "", "showSubmitDialog", "title", "needFinish", "showVideo", OapsKey.KEY_SIZE, "updateProgressBar", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class RecommendFragment extends BaseFragment<FragmentRecommendBinding> implements DynamicDetailActivity.OnTouchListener, Player.Listener, DynamicDetailContract.IView, StatusAction {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private long firstClickTime;

    @Nullable
    private DynamicDetailContract.IPresenter mPresenter;

    @Nullable
    private ExoPlayer player;
    private boolean mNeedLikeList = true;

    @NotNull
    private final Handler handler = new Handler();

    @NotNull
    private final Runnable updateProgressAction = new Runnable() { // from class: xm0
        @Override // java.lang.Runnable
        public final void run() {
            RecommendFragment.updateProgressAction$lambda$3(RecommendFragment.this);
        }
    };

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/dynamic/RecommendFragment$Companion;", "", "()V", "newInstance", "Lcom/zjwh/android_wh_physicalfitness/mvi/dynamic/RecommendFragment;", "dynamicId", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final RecommendFragment newInstance(int dynamicId) {
            RecommendFragment recommendFragment = new RecommendFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("dynamic_id", dynamicId);
            recommendFragment.setArguments(bundle);
            return recommendFragment;
        }

        private Companion() {
        }
    }

    private final void initVideo(Uri uri) {
        ExoPlayer exoPlayer;
        ExoPlayer exoPlayer2;
        if (this.player == null) {
            DefaultRenderersFactory forceEnableMediaCodecAsynchronousQueueing = new DefaultRenderersFactory(requireContext()).forceEnableMediaCodecAsynchronousQueueing();
            Intrinsics.checkNotNullExpressionValue(forceEnableMediaCodecAsynchronousQueueing, "forceEnableMediaCodecAsynchronousQueueing(...)");
            this.player = new ExoPlayer.Builder(requireContext(), forceEnableMediaCodecAsynchronousQueueing).build();
            getBinding().playerView.setPlayer(this.player);
            MediaItem fromUri = MediaItem.fromUri(uri);
            Intrinsics.checkNotNullExpressionValue(fromUri, "fromUri(...)");
            ExoPlayer exoPlayer3 = this.player;
            if (exoPlayer3 != null) {
                exoPlayer3.setMediaItem(fromUri);
            }
            ExoPlayer exoPlayer4 = this.player;
            if (exoPlayer4 != null) {
                exoPlayer4.prepare();
            }
            ExoPlayer exoPlayer5 = this.player;
            if (exoPlayer5 != null) {
                exoPlayer5.play();
            }
            ExoPlayer exoPlayer6 = this.player;
            if (exoPlayer6 != null) {
                exoPlayer6.setRepeatMode(1);
            }
            ExoPlayer exoPlayer7 = this.player;
            if (exoPlayer7 != null) {
                exoPlayer7.addListener(this);
            }
        }
        if (!isVisible() || (exoPlayer = this.player) == null || exoPlayer.isPlaying() || (exoPlayer2 = this.player) == null) {
            return;
        }
        exoPlayer2.setPlayWhenReady(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadData$lambda$0(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showDetail$lambda$1(RecommendFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ExoPlayer exoPlayer = this$0.player;
        if (exoPlayer == null) {
            return;
        }
        boolean z = false;
        if (exoPlayer != null && exoPlayer.isPlaying()) {
            z = true;
        }
        exoPlayer.setPlayWhenReady(!z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showVideo$lambda$2(RecommendFragment this$0, Uri uri, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(uri, "$uri");
        this$0.initVideo(uri);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateProgressAction$lambda$3(RecommendFragment this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.updateProgressBar();
    }

    private final void updateProgressBar() {
        long currentPosition;
        int playbackState;
        if (hasExist()) {
            ExoPlayer exoPlayer = this.player;
            if (exoPlayer == null) {
                currentPosition = 0;
            } else {
                Intrinsics.checkNotNull(exoPlayer);
                currentPosition = exoPlayer.getCurrentPosition();
            }
            ProgressBar progressBar = getBinding().progress;
            if (progressBar != null) {
                progressBar.setProgress((int) currentPosition);
            }
            SeekBar seekBar = getBinding().skbPlayer;
            if (seekBar != null) {
                seekBar.setProgress((int) currentPosition);
            }
            this.handler.removeCallbacks(this.updateProgressAction);
            ExoPlayer exoPlayer2 = this.player;
            if (exoPlayer2 == null) {
                playbackState = 1;
            } else {
                Intrinsics.checkNotNull(exoPlayer2);
                playbackState = exoPlayer2.getPlaybackState();
            }
            if (playbackState == 1 || playbackState == 4) {
                return;
            }
            this.handler.postDelayed(this.updateProgressAction, 100L);
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.dynamic.DynamicDetailContract.IView
    public void changeConcernStatus(int interestStatus) {
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.dynamic.DynamicDetailContract.IView
    public void deleteSuccess() {
    }

    public final boolean getMNeedLikeList() {
        return this.mNeedLikeList;
    }

    @Nullable
    public final DynamicDetailContract.IPresenter getMPresenter() {
        return this.mPresenter;
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    @Nullable
    public StatusLayout getStatusLayout() {
        return getBinding().loadingEmptyLayout;
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.dynamic.DynamicDetailContract.IView
    public void handleComment() {
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseFragment
    public void initView() {
        DynamicDetailPImpl dynamicDetailPImpl = new DynamicDetailPImpl(this);
        this.mPresenter = dynamicDetailPImpl;
        dynamicDetailPImpl.initExtra(getArguments());
        DynamicDetailContract.IPresenter iPresenter = this.mPresenter;
        if (iPresenter != null) {
            Context requireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
            iPresenter.getDetail(requireContext, this.mNeedLikeList);
        }
        this.mNeedLikeList = false;
        getBinding().expandTextView.setMaxLines(1);
        ImmersionBar.setTitleBar(this, getBinding().title);
        getBinding().title.setOnTitleBarListener(new OnTitleBarListener() { // from class: com.zjwh.android_wh_physicalfitness.mvi.dynamic.RecommendFragment$initView$1
            @Override // com.hjq.bar.OnTitleBarListener
            public void onLeftClick(@Nullable TitleBar titleBar) {
                super.onLeftClick(titleBar);
                RecommendFragment.this.requireActivity().finish();
            }
        });
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseFragment
    public void loadData() {
        getBinding().skbPlayer.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: com.zjwh.android_wh_physicalfitness.mvi.dynamic.RecommendFragment$loadData$1
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(@NotNull SeekBar seekBar, int progress, boolean fromUser) {
                Intrinsics.checkNotNullParameter(seekBar, "seekBar");
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(@NotNull SeekBar seekBar) {
                Intrinsics.checkNotNullParameter(seekBar, "seekBar");
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(@NotNull SeekBar seekBar) {
                ExoPlayer exoPlayer;
                ExoPlayer exoPlayer2;
                Intrinsics.checkNotNullParameter(seekBar, "seekBar");
                exoPlayer = RecommendFragment.this.player;
                if (exoPlayer != null) {
                    exoPlayer.seekTo(seekBar.getProgress());
                }
                exoPlayer2 = RecommendFragment.this.player;
                if (exoPlayer2 == null) {
                    return;
                }
                exoPlayer2.setPlayWhenReady(true);
            }
        });
        getBinding().commentAvatar.setOnClickListener(new View.OnClickListener() { // from class: ym0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RecommendFragment.loadData$lambda$0(view);
            }
        });
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        FragmentActivity requireActivity = requireActivity();
        Intrinsics.checkNotNull(requireActivity, "null cannot be cast to non-null type com.zjwh.android_wh_physicalfitness.mvi.dynamic.DynamicDetailActivity");
        ((DynamicDetailActivity) requireActivity).unregisterOnTouchListener(this);
        ExoPlayer exoPlayer = this.player;
        if (exoPlayer != null) {
            exoPlayer.stop();
        }
        ExoPlayer exoPlayer2 = this.player;
        if (exoPlayer2 != null) {
            exoPlayer2.release();
        }
        this.player = null;
    }

    @Override // com.google.android.exoplayer2.Player.Listener
    public void onIsPlayingChanged(boolean isPlaying) {
        if (isPlaying) {
            getBinding().btnPause.setVisibility(8);
            getBinding().skbPlayer.setVisibility(8);
        } else {
            getBinding().btnPause.setVisibility(0);
            getBinding().skbPlayer.setVisibility(0);
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        ExoPlayer exoPlayer = this.player;
        if (exoPlayer == null) {
            return;
        }
        exoPlayer.setPlayWhenReady(false);
    }

    @Override // com.google.android.exoplayer2.Player.Listener
    public void onPlayerStateChanged(boolean playWhenReady, int playbackState) {
        if (playbackState != 3) {
            return;
        }
        if (!playWhenReady) {
            getBinding().progress.setVisibility(8);
            this.handler.removeCallbacks(this.updateProgressAction);
            return;
        }
        getBinding().progress.setVisibility(0);
        ProgressBar progressBar = getBinding().progress;
        ExoPlayer exoPlayer = this.player;
        progressBar.setMax((int) (exoPlayer != null ? exoPlayer.getDuration() : 0L));
        SeekBar seekBar = getBinding().skbPlayer;
        ExoPlayer exoPlayer2 = this.player;
        seekBar.setMax((int) (exoPlayer2 != null ? exoPlayer2.getDuration() : 0L));
        updateProgressBar();
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        FragmentActivity requireActivity = requireActivity();
        Intrinsics.checkNotNull(requireActivity, "null cannot be cast to non-null type com.zjwh.android_wh_physicalfitness.mvi.dynamic.DynamicDetailActivity");
        ((DynamicDetailActivity) requireActivity).changeWindowColor(true);
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.dynamic.DynamicDetailActivity.OnTouchListener
    public void onTouch() {
        ExoPlayer exoPlayer = this.player;
        boolean z = false;
        if (exoPlayer != null && exoPlayer.isPlaying()) {
            z = true;
        }
        onIsPlayingChanged(z);
    }

    public final void setMNeedLikeList(boolean z) {
        this.mNeedLikeList = z;
    }

    public final void setMPresenter(@Nullable DynamicDetailContract.IPresenter iPresenter) {
        this.mPresenter = iPresenter;
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    public void showComplete() {
        StatusAction.DefaultImpls.showComplete(this);
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.dynamic.DynamicDetailContract.IView
    public void showDetail(@NotNull DynamicBean detailBean) {
        Intrinsics.checkNotNullParameter(detailBean, "detailBean");
        ArrayList arrayList = new ArrayList();
        String topicTitle = detailBean.getTopicTitle();
        Intrinsics.checkNotNullExpressionValue(topicTitle, "getTopicTitle(...)");
        arrayList.add(topicTitle);
        ExpandableTextView expandableTextView = getBinding().expandTextView;
        String content = detailBean.getContent();
        Intrinsics.checkNotNullExpressionValue(content, "getContent(...)");
        expandableTextView.setExpandableText(content);
        Utils.setIcon(requireActivity(), detailBean.getAvatarUrl(), getBinding().commentAvatar, detailBean.getGender());
        changeConcernStatus(detailBean.getInterestStatus());
        getBinding().playerClickView.setOnClickListener(new View.OnClickListener() { // from class: wm0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RecommendFragment.showDetail$lambda$1(RecommendFragment.this, view);
            }
        });
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    public void showEmptyLayout() {
        StatusAction.DefaultImpls.showEmptyLayout(this);
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    public void showError(@Nullable Drawable drawable, @Nullable CharSequence charSequence, @Nullable StatusLayout.OnRetryListener onRetryListener) {
        StatusAction.DefaultImpls.showError(this, drawable, charSequence, onRetryListener);
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    public void showLayout(@DrawableRes int i, @StringRes int i2, @Nullable StatusLayout.OnRetryListener onRetryListener) {
        StatusAction.DefaultImpls.showLayout(this, i, i2, onRetryListener);
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.action.StatusAction
    public void showLoading(@RawRes int i) {
        StatusAction.DefaultImpls.showLoading(this, i);
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.dynamic.DynamicDetailContract.IView
    public void showSubmitDialog(@NotNull String title, @NotNull String message, boolean needFinish) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(message, "message");
        Context requireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
        MyConfirmDialog builder = new MyConfirmDialog(requireContext).builder();
        builder.setCancelable(false);
        builder.setCanceledOnTouchOutside(false);
        if (!TextUtils.isEmpty(title)) {
            builder.setTitle(title);
        }
        if (!TextUtils.isEmpty(message)) {
            builder.setMsg(message);
        }
        builder.setNegative(R.string.sure, R.color.color_primary, (View.OnClickListener) null);
        builder.show();
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.dynamic.DynamicDetailContract.IView
    public void showVideo(@NotNull final Uri uri, @NotNull String size) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(size, "size");
        if (!isVisible() || Utils.getNetworkState(requireContext()) == 1 || Utils.getNetworkState(requireContext()) == 0) {
            initVideo(uri);
            return;
        }
        Context requireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
        new MyConfirmDialog(requireContext).builder().setTitle("流量提醒").setMsg("非WIFI环境下播放将消耗" + size + "流量").setNegative("取消", (View.OnClickListener) null).setPositive("继续播放", new View.OnClickListener() { // from class: vm0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RecommendFragment.showVideo$lambda$2(RecommendFragment.this, uri, view);
            }
        }).show();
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

    @Override // com.zjwh.android_wh_physicalfitness.mvi.dynamic.DynamicDetailContract.IView
    public void showError(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        showError(null, message, new StatusLayout.OnRetryListener() { // from class: com.zjwh.android_wh_physicalfitness.mvi.dynamic.RecommendFragment$showError$1
            @Override // com.zjwh.android_wh_physicalfitness.view.StatusLayout.OnRetryListener
            public void onRetry(@NotNull StatusLayout layout) {
                Intrinsics.checkNotNullParameter(layout, "layout");
                DynamicDetailContract.IPresenter mPresenter = RecommendFragment.this.getMPresenter();
                if (mPresenter != null) {
                    Context requireContext = RecommendFragment.this.requireContext();
                    Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                    mPresenter.getDetail(requireContext, RecommendFragment.this.getMNeedLikeList());
                }
            }
        });
    }
}
