package com.zjwh.android_wh_physicalfitness.mvi;

import android.app.Activity;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;
import android.widget.SeekBar;
import android.widget.TextView;
import com.umeng.socialize.tracker.a;
import com.zjwh.android_wh_physicalfitness.common.BaseActivity;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityVideoPlayBinding;
import com.zjwh.android_wh_physicalfitness.utils.DateUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 (2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001(B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0017\u001a\u00020\u0018H\u0014J\u0012\u0010\u0019\u001a\u00020\u00182\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0002J\b\u0010\u001c\u001a\u00020\u0018H\u0014J\b\u0010\u001d\u001a\u00020\u0018H\u0016J\b\u0010\u001e\u001a\u00020\u0018H\u0014J\b\u0010\u001f\u001a\u00020\u0018H\u0014J\b\u0010 \u001a\u00020\u0018H\u0014J\u0010\u0010!\u001a\u00020\u00182\u0006\u0010\"\u001a\u00020\u001bH\u0014J\u0010\u0010#\u001a\u00020\u00182\u0006\u0010$\u001a\u00020%H\u0002J\u0010\u0010&\u001a\u00020\u00182\u0006\u0010'\u001a\u00020\u0007H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/VideoPlayActivity;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseActivity;", "Lcom/zjwh/android_wh_physicalfitness/databinding/ActivityVideoPlayBinding;", "()V", "mCurProgress", "", "mFilePath", "", "mHandler", "Landroid/os/Handler;", "mHasTracked", "", "mHideRunnable", "Ljava/lang/Runnable;", "mId", "mIsControllerShow", "mIsDragging", "mIsPlay", "mIsVideoCompleted", "mRunnable", "mSource", "onSeekBarChangeListener", "Landroid/widget/SeekBar$OnSeekBarChangeListener;", a.c, "", "initExtra", "bundle", "Landroid/os/Bundle;", "initView", "onBackPressed", "onDestroy", "onPause", "onResume", "onSaveInstanceState", "outState", "onViewTouch", "motionEvent", "Landroid/view/MotionEvent;", "trackVideoPlay", "status", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class VideoPlayActivity extends BaseActivity<ActivityVideoPlayBinding> {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String EXTRA_FILE_PATH = "extra_file_path";

    @NotNull
    public static final String EXTRA_ID = "extra_id";

    @NotNull
    public static final String EXTRA_SAVE_PROGRESS = "extra_save_progress";

    @NotNull
    public static final String EXTRA_SOURCE = "extra_source";
    private int mCurProgress;

    @Nullable
    private String mFilePath;
    private boolean mHasTracked;

    @Nullable
    private String mId;
    private boolean mIsDragging;
    private boolean mIsVideoCompleted;

    @Nullable
    private String mSource;
    private boolean mIsPlay = true;
    private boolean mIsControllerShow = true;

    @Nullable
    private Handler mHandler = new Handler();

    @NotNull
    private final Runnable mRunnable = new Runnable() { // from class: com.zjwh.android_wh_physicalfitness.mvi.VideoPlayActivity$mRunnable$1
        @Override // java.lang.Runnable
        public void run() {
            Handler handler;
            boolean z;
            Handler handler2;
            ActivityVideoPlayBinding binding;
            ActivityVideoPlayBinding binding2;
            ActivityVideoPlayBinding binding3;
            String str;
            ActivityVideoPlayBinding binding4;
            ActivityVideoPlayBinding binding5;
            ActivityVideoPlayBinding binding6;
            handler = VideoPlayActivity.this.mHandler;
            Intrinsics.checkNotNull(handler);
            handler.removeCallbacks(this);
            z = VideoPlayActivity.this.mIsDragging;
            if (!z) {
                binding = VideoPlayActivity.this.getBinding();
                if (binding.videoView.isPlaying()) {
                    binding2 = VideoPlayActivity.this.getBinding();
                    TextView textView = binding2.tvCurDuration;
                    binding3 = VideoPlayActivity.this.getBinding();
                    if (binding3.videoView.getCurrentPosition() > 0) {
                        DateUtil dateUtil = DateUtil.INSTANCE;
                        binding6 = VideoPlayActivity.this.getBinding();
                        str = dateUtil.dateFormat(DateUtil.FORMAT_TYPE_MS, binding6.videoView.getCurrentPosition());
                    } else {
                        str = "00:00";
                    }
                    textView.setText(str);
                    binding4 = VideoPlayActivity.this.getBinding();
                    SeekBar seekBar = binding4.skbPlayer;
                    binding5 = VideoPlayActivity.this.getBinding();
                    seekBar.setProgress(binding5.videoView.getCurrentPosition());
                }
            }
            handler2 = VideoPlayActivity.this.mHandler;
            Intrinsics.checkNotNull(handler2);
            handler2.postDelayed(this, 300L);
        }
    };

    @NotNull
    private final Runnable mHideRunnable = new Runnable() { // from class: com.zjwh.android_wh_physicalfitness.mvi.VideoPlayActivity$mHideRunnable$1
        @Override // java.lang.Runnable
        public void run() {
            ActivityVideoPlayBinding binding;
            Handler handler;
            VideoPlayActivity.this.mIsControllerShow = false;
            binding = VideoPlayActivity.this.getBinding();
            binding.llVideoController.setVisibility(8);
            handler = VideoPlayActivity.this.mHandler;
            Intrinsics.checkNotNull(handler);
            handler.removeCallbacks(this);
        }
    };

    @NotNull
    private final SeekBar.OnSeekBarChangeListener onSeekBarChangeListener = new SeekBar.OnSeekBarChangeListener() { // from class: com.zjwh.android_wh_physicalfitness.mvi.VideoPlayActivity$onSeekBarChangeListener$1
        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(@NotNull SeekBar seekBar, int progress, boolean fromUser) {
            ActivityVideoPlayBinding binding;
            ActivityVideoPlayBinding binding2;
            Handler handler;
            Handler handler2;
            Runnable runnable;
            Intrinsics.checkNotNullParameter(seekBar, "seekBar");
            if (fromUser) {
                binding = VideoPlayActivity.this.getBinding();
                binding.videoView.seekTo(progress);
                binding2 = VideoPlayActivity.this.getBinding();
                binding2.videoView.pause();
                handler = VideoPlayActivity.this.mHandler;
                if (handler != null) {
                    handler2 = VideoPlayActivity.this.mHandler;
                    Intrinsics.checkNotNull(handler2);
                    runnable = VideoPlayActivity.this.mHideRunnable;
                    handler2.removeCallbacks(runnable);
                }
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(@NotNull SeekBar seekBar) {
            Intrinsics.checkNotNullParameter(seekBar, "seekBar");
            VideoPlayActivity.this.mIsDragging = true;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(@NotNull SeekBar seekBar) {
            ActivityVideoPlayBinding binding;
            Handler handler;
            Handler handler2;
            Runnable runnable;
            Intrinsics.checkNotNullParameter(seekBar, "seekBar");
            VideoPlayActivity.this.mIsDragging = false;
            int progress = seekBar.getProgress();
            binding = VideoPlayActivity.this.getBinding();
            binding.videoView.seekTo(progress);
            handler = VideoPlayActivity.this.mHandler;
            if (handler != null) {
                handler2 = VideoPlayActivity.this.mHandler;
                Intrinsics.checkNotNull(handler2);
                runnable = VideoPlayActivity.this.mHideRunnable;
                handler2.postDelayed(runnable, 3000L);
            }
        }
    };

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0004J,\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u00042\b\u0010\r\u001a\u0004\u0018\u00010\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/VideoPlayActivity$Companion;", "", "()V", "EXTRA_FILE_PATH", "", "EXTRA_ID", "EXTRA_SAVE_PROGRESS", "EXTRA_SOURCE", "start", "", "activity", "Landroid/app/Activity;", "filePath", "source", "id", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final native void start(@NotNull Activity activity, @Nullable String filePath);

        public final native void start(@NotNull Activity activity, @Nullable String filePath, @Nullable String source, @Nullable String id);

        private Companion() {
        }
    }

    private final native void initExtra(Bundle bundle);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native boolean initView$lambda$0(MediaPlayer mediaPlayer, int i, int i2);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void initView$lambda$1(VideoPlayActivity videoPlayActivity, MediaPlayer mediaPlayer);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native boolean initView$lambda$10(VideoPlayActivity videoPlayActivity, View view, MotionEvent motionEvent);

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean initView$lambda$11(View view, MotionEvent motionEvent) {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void initView$lambda$4(VideoPlayActivity videoPlayActivity, MediaPlayer mediaPlayer);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void initView$lambda$4$lambda$2(VideoPlayActivity videoPlayActivity, MediaPlayer mediaPlayer);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void initView$lambda$4$lambda$3(VideoPlayActivity videoPlayActivity);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void initView$lambda$6(VideoPlayActivity videoPlayActivity, View view);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void initView$lambda$6$lambda$5(VideoPlayActivity videoPlayActivity);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void initView$lambda$7(VideoPlayActivity videoPlayActivity, View view);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void initView$lambda$8(VideoPlayActivity videoPlayActivity, View view);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native boolean initView$lambda$9(VideoPlayActivity videoPlayActivity, View view, MotionEvent motionEvent);

    private final native void onViewTouch(MotionEvent motionEvent);

    private final native void trackVideoPlay(String status);

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public void initData() {
    }

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public native void initView();

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public native void onBackPressed();

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public native void onDestroy();

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public native void onPause();

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public native void onResume();

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public native void onSaveInstanceState(@NotNull Bundle outState);
}
