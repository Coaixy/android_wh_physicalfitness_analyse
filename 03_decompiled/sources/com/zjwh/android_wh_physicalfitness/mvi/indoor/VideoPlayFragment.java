package com.zjwh.android_wh_physicalfitness.mvi.indoor;

import android.content.Context;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.VideoView;
import androidx.core.app.NotificationCompat;
import androidx.core.content.FileProvider;
import androidx.fragment.app.FragmentActivity;
import com.bumptech.glide.Glide;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.common.BaseFragment;
import com.zjwh.android_wh_physicalfitness.config.MyKey;
import com.zjwh.android_wh_physicalfitness.databinding.FragmentVideoPlayBinding;
import com.zjwh.android_wh_physicalfitness.entity.VideoListBean;
import com.zjwh.android_wh_physicalfitness.mvi.indoor.VideoListContract;
import com.zjwh.android_wh_physicalfitness.mvi.indoor.VideoPlayFragment;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.utils.DateUtil;
import com.zjwh.android_wh_physicalfitness.utils.SdkVersionUtil;
import com.zjwh.android_wh_physicalfitness.utils.ToastUtil;
import com.zjwh.android_wh_physicalfitness.utils.Utils;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.xutils.common.util.MD5;

@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 <2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001<B\u0005¢\u0006\u0002\u0010\u0004J\u000e\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u0011J\b\u0010 \u001a\u00020\u001eH\u0016J\u0010\u0010!\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020\u000bH\u0016J\b\u0010#\u001a\u00020\u001eH\u0014J\b\u0010$\u001a\u00020\u0011H\u0002J\b\u0010%\u001a\u00020\u001eH\u0014J\u0010\u0010&\u001a\u00020\u001e2\u0006\u0010'\u001a\u00020(H\u0016J\b\u0010)\u001a\u00020\u001eH\u0016J\b\u0010*\u001a\u00020\u001eH\u0016J\b\u0010+\u001a\u00020\u001eH\u0016J\u0010\u0010,\u001a\u00020\u001e2\u0006\u0010-\u001a\u00020.H\u0016J\u0010\u0010/\u001a\u00020\u001e2\u0006\u00100\u001a\u000201H\u0002J$\u00102\u001a\u00020\u001e2\f\u00103\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u00104\u001a\u00020\b2\u0006\u00105\u001a\u00020\u0011J\b\u00106\u001a\u00020\u001eH\u0002J\b\u00107\u001a\u00020\u001eH\u0016J\u0018\u00108\u001a\u00020\u001e2\u0006\u00109\u001a\u00020\b2\u0006\u00104\u001a\u00020\bH\u0016J\u0016\u0010:\u001a\u00020\u001e2\f\u00103\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0016J\b\u0010;\u001a\u00020\u001eH\u0002R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006="}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/indoor/VideoPlayFragment;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseFragment;", "Lcom/zjwh/android_wh_physicalfitness/databinding/FragmentVideoPlayBinding;", "Lcom/zjwh/android_wh_physicalfitness/mvi/indoor/VideoListContract$IView;", "()V", "mActivity", "Lcom/zjwh/android_wh_physicalfitness/mvi/indoor/ExerciseRunActivity;", "mCurPosition", "", "mCurProgress", "mFilePath", "", "mHandler", "Landroid/os/Handler;", "mHideRunnable", "Ljava/lang/Runnable;", "mIsControllerShow", "", "mIsDragging", "mIsPlay", "mList", "", "Lcom/zjwh/android_wh_physicalfitness/entity/VideoListBean;", "mPresenter", "Lcom/zjwh/android_wh_physicalfitness/mvi/indoor/VideoListContract$IPresenter;", "mRunnable", "mShowDownload", "onSeekBarChangeListener", "Landroid/widget/SeekBar$OnSeekBarChangeListener;", "changeLockState", "", "lock", "downloadVideoError", "downloadVideoSuccess", "saveFilePath", "initView", "isVideoDownload", "loadData", "onAttach", "context", "Landroid/content/Context;", "onDestroy", "onPause", "onResume", "onSaveInstanceState", "outState", "Landroid/os/Bundle;", "onViewTouch", "motionEvent", "Landroid/view/MotionEvent;", "setVideoList", "list", "position", "showDownload", "showDownloadView", "showError", "showProgress", NotificationCompat.CATEGORY_PROGRESS, "showVideoList", "showVideoPlayView", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class VideoPlayFragment extends BaseFragment<FragmentVideoPlayBinding> implements VideoListContract.IView {

    @NotNull
    public static final String EXTRA_FILE_PATH = "extra_file_path";

    @NotNull
    public static final String EXTRA_SAVE_PROGRESS = "extra_save_progress";

    @Nullable
    private ExerciseRunActivity mActivity;
    private int mCurPosition;
    private int mCurProgress;

    @Nullable
    private String mFilePath;

    @Nullable
    private Handler mHandler;

    @Nullable
    private Runnable mHideRunnable;
    private boolean mIsDragging;
    private VideoListContract.IPresenter mPresenter;

    @Nullable
    private Runnable mRunnable;

    @NotNull
    private List<VideoListBean> mList = new ArrayList();
    private boolean mShowDownload = true;
    private boolean mIsPlay = true;
    private boolean mIsControllerShow = true;

    @NotNull
    private final SeekBar.OnSeekBarChangeListener onSeekBarChangeListener = new SeekBar.OnSeekBarChangeListener() { // from class: com.zjwh.android_wh_physicalfitness.mvi.indoor.VideoPlayFragment$onSeekBarChangeListener$1
        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(@NotNull SeekBar seekBar, int progress, boolean fromUser) {
            FragmentVideoPlayBinding binding;
            FragmentVideoPlayBinding binding2;
            Handler handler;
            Runnable runnable;
            Intrinsics.checkNotNullParameter(seekBar, "seekBar");
            if (fromUser) {
                binding = VideoPlayFragment.this.getBinding();
                VideoView videoView = binding.playView.videoView;
                if (videoView != null) {
                    videoView.seekTo(progress);
                }
                binding2 = VideoPlayFragment.this.getBinding();
                VideoView videoView2 = binding2.playView.videoView;
                if (videoView2 != null) {
                    videoView2.pause();
                }
                handler = VideoPlayFragment.this.mHandler;
                if (handler != null) {
                    runnable = VideoPlayFragment.this.mHideRunnable;
                    Intrinsics.checkNotNull(runnable);
                    handler.removeCallbacks(runnable);
                }
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(@NotNull SeekBar seekBar) {
            Intrinsics.checkNotNullParameter(seekBar, "seekBar");
            VideoPlayFragment.this.mIsDragging = true;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(@NotNull SeekBar seekBar) {
            FragmentVideoPlayBinding binding;
            Handler handler;
            Runnable runnable;
            Intrinsics.checkNotNullParameter(seekBar, "seekBar");
            VideoPlayFragment.this.mIsDragging = false;
            int progress = seekBar.getProgress();
            binding = VideoPlayFragment.this.getBinding();
            VideoView videoView = binding.playView.videoView;
            if (videoView != null) {
                videoView.seekTo(progress);
            }
            handler = VideoPlayFragment.this.mHandler;
            if (handler != null) {
                runnable = VideoPlayFragment.this.mHideRunnable;
                Intrinsics.checkNotNull(runnable);
                handler.postDelayed(runnable, 3000L);
            }
        }
    };

    private final boolean isVideoDownload() {
        String str = this.mFilePath;
        if (str == null || TextUtils.isEmpty(str)) {
            return false;
        }
        String str2 = this.mFilePath;
        Intrinsics.checkNotNull(str2);
        return new File(str2).exists();
    }

    private final void onViewTouch(MotionEvent motionEvent) {
        Handler handler;
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 1 && (handler = this.mHandler) != null) {
                Runnable runnable = this.mHideRunnable;
                Intrinsics.checkNotNull(runnable);
                handler.postDelayed(runnable, 3000L);
                return;
            }
            return;
        }
        this.mIsControllerShow = !this.mIsControllerShow;
        getBinding().playView.llVideoController.setVisibility(this.mIsControllerShow ? 0 : 8);
        getBinding().playView.llProgressController.setVisibility(this.mIsControllerShow ? 0 : 8);
        getBinding().playView.ivClose.setVisibility(this.mIsControllerShow ? 0 : 8);
        Handler handler2 = this.mHandler;
        if (handler2 != null) {
            Runnable runnable2 = this.mHideRunnable;
            Intrinsics.checkNotNull(runnable2);
            handler2.removeCallbacks(runnable2);
        }
    }

    private final void showDownloadView() {
        if (this.mList.isEmpty()) {
            return;
        }
        getBinding().downloadView.getRoot().setVisibility(0);
        getBinding().playView.getRoot().setVisibility(8);
        getBinding().downloadView.progressBar.setVisibility(0);
        getBinding().downloadView.tvDownloadProgress.setVisibility(0);
        getBinding().downloadView.progressBar.setProgress(0);
        VideoListBean videoListBean = this.mList.get(this.mCurPosition);
        String convertDouble2 = Utils.convertDouble2(videoListBean.getSize() / 1048576);
        TextView textView = getBinding().downloadView.tvDownloadProgress;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String format = String.format(Locale.getDefault(), "%sMB（%d%%,下载视频中）", Arrays.copyOf(new Object[]{convertDouble2, 0}, 2));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        textView.setText(format);
        Glide.with(requireContext()).load(videoListBean.getImageUrl()).into(getBinding().downloadView.imageView);
        VideoListContract.IPresenter iPresenter = this.mPresenter;
        if (iPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
            iPresenter = null;
        }
        FragmentActivity requireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(requireActivity, "requireActivity(...)");
        String fileUrl = videoListBean.getFileUrl();
        String str = this.mFilePath;
        Intrinsics.checkNotNull(str);
        iPresenter.downloadVideo(requireActivity, fileUrl, str, this.mCurPosition);
    }

    private final void showVideoPlayView() {
        Uri fromFile;
        getBinding().downloadView.getRoot().setVisibility(8);
        getBinding().playView.getRoot().setVisibility(0);
        try {
            if (getBinding().playView.videoView.isPlaying()) {
                getBinding().playView.videoView.stopPlayback();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (SdkVersionUtil.greaterOrEqualN()) {
            Context requireContext = requireContext();
            String str = requireContext().getApplicationContext().getPackageName() + ".fileprovider";
            String str2 = this.mFilePath;
            Intrinsics.checkNotNull(str2);
            fromFile = FileProvider.getUriForFile(requireContext, str, new File(str2));
        } else {
            String str3 = this.mFilePath;
            Intrinsics.checkNotNull(str3);
            fromFile = Uri.fromFile(new File(str3));
        }
        getBinding().playView.videoView.setVideoURI(fromFile);
        String str4 = this.mFilePath;
        if (str4 != null) {
            AppExtendKt.log(str4);
        }
        getBinding().playView.videoView.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: x11
            @Override // android.media.MediaPlayer.OnCompletionListener
            public final void onCompletion(MediaPlayer mediaPlayer) {
                VideoPlayFragment.showVideoPlayView$lambda$3(VideoPlayFragment.this, mediaPlayer);
            }
        });
        getBinding().playView.videoView.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: z11
            @Override // android.media.MediaPlayer.OnPreparedListener
            public final void onPrepared(MediaPlayer mediaPlayer) {
                VideoPlayFragment.showVideoPlayView$lambda$5(VideoPlayFragment.this, mediaPlayer);
            }
        });
        getBinding().playView.skbPlayer.setOnSeekBarChangeListener(this.onSeekBarChangeListener);
        getBinding().playView.ivPause.setOnClickListener(new View.OnClickListener() { // from class: a21
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VideoPlayFragment.showVideoPlayView$lambda$7(VideoPlayFragment.this, view);
            }
        });
        getBinding().playView.ivLastVideo.setOnClickListener(new View.OnClickListener() { // from class: b21
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VideoPlayFragment.showVideoPlayView$lambda$8(VideoPlayFragment.this, view);
            }
        });
        getBinding().playView.ivNextVideo.setOnClickListener(new View.OnClickListener() { // from class: c21
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VideoPlayFragment.showVideoPlayView$lambda$9(VideoPlayFragment.this, view);
            }
        });
        getBinding().playView.videoView.setOnClickListener(new View.OnClickListener() { // from class: d21
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VideoPlayFragment.showVideoPlayView$lambda$10(VideoPlayFragment.this, view);
            }
        });
        getBinding().playView.ivClose.setOnClickListener(new View.OnClickListener() { // from class: e21
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VideoPlayFragment.showVideoPlayView$lambda$11(VideoPlayFragment.this, view);
            }
        });
        getBinding().playView.videoView.requestFocus();
        getBinding().playView.videoView.setOnTouchListener(new View.OnTouchListener() { // from class: t11
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                boolean showVideoPlayView$lambda$12;
                showVideoPlayView$lambda$12 = VideoPlayFragment.showVideoPlayView$lambda$12(VideoPlayFragment.this, view, motionEvent);
                return showVideoPlayView$lambda$12;
            }
        });
        getBinding().playView.rootLayout.setOnTouchListener(new View.OnTouchListener() { // from class: u11
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                boolean showVideoPlayView$lambda$13;
                showVideoPlayView$lambda$13 = VideoPlayFragment.showVideoPlayView$lambda$13(VideoPlayFragment.this, view, motionEvent);
                return showVideoPlayView$lambda$13;
            }
        });
        getBinding().playView.llVideoController.setOnTouchListener(new View.OnTouchListener() { // from class: v11
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                boolean showVideoPlayView$lambda$14;
                showVideoPlayView$lambda$14 = VideoPlayFragment.showVideoPlayView$lambda$14(view, motionEvent);
                return showVideoPlayView$lambda$14;
            }
        });
        getBinding().playView.llProgressController.setOnTouchListener(new View.OnTouchListener() { // from class: y11
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                boolean showVideoPlayView$lambda$15;
                showVideoPlayView$lambda$15 = VideoPlayFragment.showVideoPlayView$lambda$15(view, motionEvent);
                return showVideoPlayView$lambda$15;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showVideoPlayView$lambda$10(VideoPlayFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.mIsControllerShow = !this$0.mIsControllerShow;
        this$0.getBinding().playView.llVideoController.setVisibility(this$0.mIsControllerShow ? 0 : 8);
        this$0.getBinding().playView.llProgressController.setVisibility(this$0.mIsControllerShow ? 0 : 8);
        this$0.getBinding().playView.ivClose.setVisibility(this$0.mIsControllerShow ? 0 : 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showVideoPlayView$lambda$11(VideoPlayFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.getBinding().playView.videoView.isPlaying()) {
            this$0.getBinding().playView.videoView.pause();
        }
        ExerciseRunActivity exerciseRunActivity = this$0.mActivity;
        if (exerciseRunActivity != null) {
            exerciseRunActivity.showVideoList();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean showVideoPlayView$lambda$12(VideoPlayFragment this$0, View view, MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNull(motionEvent);
        this$0.onViewTouch(motionEvent);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean showVideoPlayView$lambda$13(VideoPlayFragment this$0, View view, MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNull(motionEvent);
        this$0.onViewTouch(motionEvent);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean showVideoPlayView$lambda$14(View view, MotionEvent motionEvent) {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean showVideoPlayView$lambda$15(View view, MotionEvent motionEvent) {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showVideoPlayView$lambda$3(VideoPlayFragment this$0, MediaPlayer mediaPlayer) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        try {
            this$0.getBinding().playView.videoView.stopPlayback();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showVideoPlayView$lambda$5(final VideoPlayFragment this$0, MediaPlayer mediaPlayer) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.hasExist()) {
            mediaPlayer.setLooping(true);
            this$0.getBinding().playView.tvTotalDuration.setText(DateUtil.INSTANCE.dateFormat(DateUtil.FORMAT_TYPE_MS, this$0.getBinding().playView.videoView.getDuration()));
            this$0.getBinding().playView.skbPlayer.setMax(this$0.getBinding().playView.videoView.getDuration());
            mediaPlayer.setOnSeekCompleteListener(new MediaPlayer.OnSeekCompleteListener() { // from class: s11
                @Override // android.media.MediaPlayer.OnSeekCompleteListener
                public final void onSeekComplete(MediaPlayer mediaPlayer2) {
                    VideoPlayFragment.showVideoPlayView$lambda$5$lambda$4(VideoPlayFragment.this, mediaPlayer2);
                }
            });
            if (this$0.mIsPlay) {
                this$0.getBinding().playView.videoView.start();
            }
            Handler handler = this$0.mHandler;
            if (handler != null) {
                Runnable runnable = this$0.mRunnable;
                Intrinsics.checkNotNull(runnable);
                handler.removeCallbacks(runnable);
            }
            Handler handler2 = this$0.mHandler;
            if (handler2 != null) {
                Runnable runnable2 = this$0.mRunnable;
                Intrinsics.checkNotNull(runnable2);
                handler2.post(runnable2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showVideoPlayView$lambda$5$lambda$4(VideoPlayFragment this$0, MediaPlayer mediaPlayer) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.getBinding().playView.videoView.pause();
        this$0.getBinding().playView.tvCurDuration.setText(this$0.getBinding().playView.videoView.getCurrentPosition() > 0 ? DateUtil.INSTANCE.dateFormat(DateUtil.FORMAT_TYPE_MS, this$0.getBinding().playView.videoView.getCurrentPosition()) : "00:00");
        this$0.getBinding().playView.skbPlayer.setProgress(this$0.getBinding().playView.videoView.getCurrentPosition());
        if (this$0.mIsPlay) {
            this$0.getBinding().playView.videoView.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showVideoPlayView$lambda$7(final VideoPlayFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.getBinding().playView.videoView.postDelayed(new Runnable() { // from class: w11
            @Override // java.lang.Runnable
            public final void run() {
                VideoPlayFragment.showVideoPlayView$lambda$7$lambda$6(VideoPlayFragment.this);
            }
        }, 100L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showVideoPlayView$lambda$7$lambda$6(VideoPlayFragment this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        boolean z = !this$0.mIsPlay;
        this$0.mIsPlay = z;
        if (z) {
            if (this$0.getBinding().playView.videoView.isPlaying()) {
                return;
            }
            this$0.getBinding().playView.videoView.start();
            this$0.getBinding().playView.ivPause.setImageResource(R.drawable.video_pause_icon);
            return;
        }
        if (this$0.getBinding().playView.videoView.isPlaying()) {
            this$0.getBinding().playView.videoView.pause();
            this$0.getBinding().playView.ivPause.setImageResource(R.drawable.indoor_video_play_icon);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showVideoPlayView$lambda$8(VideoPlayFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.mList.isEmpty()) {
            return;
        }
        if (this$0.mCurPosition <= 0) {
            ToastUtil.INSTANCE.show("已经是第一集了");
            return;
        }
        if (this$0.getBinding().playView.videoView.isPlaying()) {
            this$0.getBinding().playView.videoView.pause();
        }
        int i = this$0.mCurPosition - 1;
        this$0.mCurPosition = i;
        this$0.mFilePath = MyKey.VIDEO_SAVE_PATH + MD5.md5(this$0.mList.get(i).getFileUrl()) + ".mp4";
        if (this$0.isVideoDownload()) {
            this$0.showVideoPlayView();
        } else {
            this$0.showDownloadView();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showVideoPlayView$lambda$9(VideoPlayFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.mList.isEmpty()) {
            return;
        }
        if (this$0.mCurPosition >= this$0.mList.size() - 1) {
            ToastUtil.INSTANCE.show("已经是最后一集了");
            return;
        }
        if (this$0.getBinding().playView.videoView.isPlaying()) {
            this$0.getBinding().playView.videoView.pause();
        }
        int i = this$0.mCurPosition + 1;
        this$0.mCurPosition = i;
        this$0.mFilePath = MyKey.VIDEO_SAVE_PATH + MD5.md5(this$0.mList.get(i).getFileUrl()) + ".mp4";
        if (this$0.isVideoDownload()) {
            this$0.showVideoPlayView();
        } else {
            this$0.showDownloadView();
        }
    }

    public final void changeLockState(boolean lock) {
        if (getBinding().lockView == null) {
            return;
        }
        if (lock) {
            getBinding().lockView.requestFocus();
        } else {
            getBinding().lockView.clearFocus();
        }
        getBinding().lockView.setClickable(lock);
        getBinding().lockView.setVisibility(lock ? 0 : 8);
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.indoor.VideoListContract.IView
    public void downloadVideoError() {
        ToastUtil.INSTANCE.show("下载失败");
        ExerciseRunActivity exerciseRunActivity = this.mActivity;
        if (exerciseRunActivity != null) {
            exerciseRunActivity.showVideoList();
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.indoor.VideoListContract.IView
    public void downloadVideoSuccess(@NotNull String saveFilePath) {
        Intrinsics.checkNotNullParameter(saveFilePath, "saveFilePath");
        showVideoPlayView();
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseFragment
    public void initView() {
        this.mHandler = new Handler(Looper.getMainLooper());
        this.mRunnable = new Runnable() { // from class: com.zjwh.android_wh_physicalfitness.mvi.indoor.VideoPlayFragment$initView$1
            @Override // java.lang.Runnable
            public void run() {
                Handler handler;
                boolean z;
                Handler handler2;
                FragmentVideoPlayBinding binding;
                FragmentVideoPlayBinding binding2;
                FragmentVideoPlayBinding binding3;
                String str;
                FragmentVideoPlayBinding binding4;
                FragmentVideoPlayBinding binding5;
                FragmentVideoPlayBinding binding6;
                if (VideoPlayFragment.this.hasExist()) {
                    handler = VideoPlayFragment.this.mHandler;
                    if (handler != null) {
                        handler.removeCallbacks(this);
                    }
                    z = VideoPlayFragment.this.mIsDragging;
                    if (!z) {
                        binding = VideoPlayFragment.this.getBinding();
                        if (binding.playView.videoView.isPlaying()) {
                            binding2 = VideoPlayFragment.this.getBinding();
                            TextView textView = binding2.playView.tvCurDuration;
                            binding3 = VideoPlayFragment.this.getBinding();
                            if (binding3.playView.videoView.getCurrentPosition() > 0) {
                                DateUtil dateUtil = DateUtil.INSTANCE;
                                binding6 = VideoPlayFragment.this.getBinding();
                                str = dateUtil.dateFormat(DateUtil.FORMAT_TYPE_MS, binding6.playView.videoView.getCurrentPosition());
                            } else {
                                str = "00:00";
                            }
                            textView.setText(str);
                            binding4 = VideoPlayFragment.this.getBinding();
                            SeekBar seekBar = binding4.playView.skbPlayer;
                            binding5 = VideoPlayFragment.this.getBinding();
                            seekBar.setProgress(binding5.playView.videoView.getCurrentPosition());
                        }
                    }
                    handler2 = VideoPlayFragment.this.mHandler;
                    if (handler2 != null) {
                        handler2.postDelayed(this, 300L);
                    }
                }
            }
        };
        this.mHideRunnable = new Runnable() { // from class: com.zjwh.android_wh_physicalfitness.mvi.indoor.VideoPlayFragment$initView$2
            @Override // java.lang.Runnable
            public void run() {
                FragmentVideoPlayBinding binding;
                FragmentVideoPlayBinding binding2;
                FragmentVideoPlayBinding binding3;
                Handler handler;
                VideoPlayFragment.this.mIsControllerShow = false;
                binding = VideoPlayFragment.this.getBinding();
                binding.playView.llVideoController.setVisibility(8);
                binding2 = VideoPlayFragment.this.getBinding();
                binding2.playView.llProgressController.setVisibility(8);
                binding3 = VideoPlayFragment.this.getBinding();
                binding3.playView.ivClose.setVisibility(8);
                handler = VideoPlayFragment.this.mHandler;
                if (handler != null) {
                    handler.removeCallbacks(this);
                }
            }
        };
        this.mPresenter = new VideoListPImpl(this);
        if (!this.mList.isEmpty()) {
            if (this.mShowDownload) {
                showDownloadView();
            } else {
                showVideoPlayView();
            }
        }
        getBinding().lockView.setVisibility(8);
        getBinding().lockView.setClickable(false);
        getBinding().lockView.clearFocus();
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

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        Handler handler;
        Handler handler2;
        super.onDestroy();
        Runnable runnable = this.mRunnable;
        if (runnable != null && (handler2 = this.mHandler) != null) {
            Intrinsics.checkNotNull(runnable);
            handler2.removeCallbacks(runnable);
        }
        Runnable runnable2 = this.mHideRunnable;
        if (runnable2 != null && (handler = this.mHandler) != null) {
            Intrinsics.checkNotNull(runnable2);
            handler.removeCallbacks(runnable2);
        }
        this.mHandler = null;
        this.mRunnable = null;
        this.mHideRunnable = null;
        this.mActivity = null;
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseFragment, androidx.fragment.app.Fragment
    public void onPause() {
        Handler handler;
        super.onPause();
        Runnable runnable = this.mRunnable;
        if (runnable != null && (handler = this.mHandler) != null) {
            handler.removeCallbacks(runnable);
        }
        this.mCurProgress = getBinding().playView.videoView.getCurrentPosition();
        getBinding().playView.videoView.pause();
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        VideoView videoView;
        Runnable runnable;
        super.onResume();
        Runnable runnable2 = this.mRunnable;
        if (runnable2 != null) {
            Handler handler = this.mHandler;
            if (handler != null) {
                handler.removeCallbacks(runnable2);
            }
            Handler handler2 = this.mHandler;
            if (handler2 != null) {
                handler2.postDelayed(runnable2, 100L);
            }
        }
        if (this.mIsControllerShow && (runnable = this.mHideRunnable) != null) {
            Handler handler3 = this.mHandler;
            if (handler3 != null) {
                handler3.removeCallbacks(runnable);
            }
            Handler handler4 = this.mHandler;
            if (handler4 != null) {
                handler4.postDelayed(runnable, 3000L);
            }
        }
        if (this.mCurProgress <= 0 || (videoView = getBinding().playView.videoView) == null) {
            return;
        }
        videoView.seekTo(this.mCurProgress);
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(@NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        outState.putString("extra_file_path", this.mFilePath);
        outState.putInt("extra_save_progress", this.mCurProgress);
    }

    public final void setVideoList(@NotNull List<VideoListBean> list, int position, boolean showDownload) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.mCurProgress = 0;
        this.mIsPlay = true;
        this.mFilePath = MyKey.VIDEO_SAVE_PATH + MD5.md5(list.get(position).getFileUrl()) + ".mp4";
        this.mList = list;
        this.mCurPosition = position;
        this.mShowDownload = showDownload;
        if (!list.isEmpty()) {
            if (this.mShowDownload) {
                showDownloadView();
            } else {
                showVideoPlayView();
            }
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.indoor.VideoListContract.IView
    public void showError() {
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.indoor.VideoListContract.IView
    public void showProgress(int progress, int position) {
        getBinding().downloadView.progressBar.setProgress(progress);
        String convertDouble2 = Utils.convertDouble2(this.mList.get(position).getSize() / 1048576);
        TextView textView = getBinding().downloadView.tvDownloadProgress;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String format = String.format(Locale.getDefault(), "%sMB（%d%%,下载视频中）", Arrays.copyOf(new Object[]{convertDouble2, Integer.valueOf(progress)}, 2));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        textView.setText(format);
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.indoor.VideoListContract.IView
    public void showVideoList(@NotNull List<VideoListBean> list) {
        Intrinsics.checkNotNullParameter(list, "list");
    }
}
