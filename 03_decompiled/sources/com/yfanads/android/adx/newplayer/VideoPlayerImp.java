package com.yfanads.android.adx.newplayer;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.media.MediaPlayer;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.huawei.openalliance.ad.views.PPSLabelView;
import com.yfanads.android.adx.newplayer.VideoPlayerImp;
import com.yfanads.android.adx.newplayer.videocache.HttpProxyCacheServer;
import com.yfanads.android.adx.player.yfplayer.IPlayVideo;
import com.yfanads.android.adx.player.yfplayer.IVideoPlayListener;
import com.yfanads.android.utils.YFPlayerLog;
import com.yfanads.android.utils.YFPlayerUtil;
import com.yfanads.android.utils.YFScreenUtil;
import com.yfanads.sdk_player.R;
import java.io.IOException;
import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class VideoPlayerImp extends FrameLayout implements IPlayVideo, ViewTreeObserver.OnGlobalLayoutListener, ViewTreeObserver.OnWindowFocusChangeListener, MediaPlayer.OnInfoListener, MediaPlayer.OnPreparedListener, MediaPlayer.OnErrorListener, MediaPlayer.OnCompletionListener, View.OnAttachStateChangeListener, ViewTreeObserver.OnScrollChangedListener, Runnable {
    public String TAG;
    private final Map<Integer, Boolean> UPD;
    private String checkTag;
    private int currentPosition;
    private boolean isPlaying;
    private boolean isReleased;
    private boolean isViewDetached;
    private boolean mIsPrepared;
    private MediaPlayer mediaPlayer;
    private MediaPlayerState mediaPlayerState;
    private IVideoPlayListener mn;
    private boolean mute;
    private int[] screenWHSize;
    private boolean shouldAutoPlayWhenPrepared;
    private UpdHandler updHandler;
    private String videoUri;
    private ViewStatus viewStatus;

    public enum MediaPlayerState {
        IDLE,
        INITIALIZED,
        PREPARING,
        PREPARED,
        STARTED,
        PAUSED,
        STOPPED,
        ERROR,
        RELEASED
    }

    public static class UpdHandler extends Handler {
        private final SoftReference<VideoPlayerImp> view;

        public UpdHandler(VideoPlayerImp videoPlayerImp) {
            super(Looper.getMainLooper());
            this.view = new SoftReference<>(videoPlayerImp);
        }

        @Override // android.os.Handler
        public void dispatchMessage(Message message) {
            super.dispatchMessage(message);
            if (this.view.get() != null) {
                this.view.get().updateProcess();
                this.view.get().startHandler();
            }
        }
    }

    public enum ViewStatus {
        DEFAULT,
        FULLY_VISIBLE,
        COMPLETED
    }

    public VideoPlayerImp(Context context) {
        super(context);
        this.TAG = "VideoPlayView|" + hashCode() + HiAnalyticsConstant.REPORT_VAL_SEPARATOR;
        this.UPD = new HashMap();
        this.mIsPrepared = false;
        this.currentPosition = 0;
        this.mediaPlayerState = MediaPlayerState.IDLE;
        this.isReleased = false;
        this.shouldAutoPlayWhenPrepared = false;
        init(context);
    }

    private void checkVisibilityView(String str) {
        String str2;
        if (hasVideoCompleted()) {
            return;
        }
        int width = getWidth();
        int height = getHeight();
        Rect rect = new Rect();
        int[] iArr = this.screenWHSize;
        boolean z = false;
        int i = (width / 2) + iArr[0];
        int i2 = height / 2;
        int i3 = iArr[1] + i2;
        boolean z2 = getGlobalVisibleRect(rect) && rect.bottom - rect.top >= i2;
        if (z2) {
            int[] iArr2 = new int[2];
            getLocationOnScreen(iArr2);
            int i4 = iArr2[0];
            int i5 = iArr2[1];
            if (i4 >= 0 && i4 + width <= i && i5 >= 0 && i5 + height <= i3) {
                z = true;
            }
            str2 = this.TAG + " check: " + rect + " half visible , [x" + i4 + "+w" + width + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + i + ",y" + i5 + "+h" + height + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + i3 + "] result " + z;
        } else {
            str2 = this.TAG + " check: " + rect + " half not visible";
        }
        YFPlayerLog.debug(str2);
        this.viewStatus = (z2 && z) ? ViewStatus.FULLY_VISIBLE : ViewStatus.DEFAULT;
        collectExposureData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkVisibilityViewDelay() {
        Handler handler = YFPlayerUtil.MAIN_HANDLER;
        handler.removeCallbacks(this);
        handler.postDelayed(this, 100L);
    }

    private void collectExposureData() {
        if (hasVideoCompleted()) {
            return;
        }
        ViewStatus viewStatus = this.viewStatus;
        if (viewStatus != ViewStatus.FULLY_VISIBLE) {
            if (viewStatus == ViewStatus.DEFAULT) {
                MediaPlayer mediaPlayer = this.mediaPlayer;
                if (mediaPlayer != null && mediaPlayer.isPlaying()) {
                    YFPlayerLog.debug(this.TAG + " not full visible video is playing, start pause.");
                    pause();
                }
                this.shouldAutoPlayWhenPrepared = false;
                return;
            }
            return;
        }
        MediaPlayer mediaPlayer2 = this.mediaPlayer;
        if (mediaPlayer2 == null || mediaPlayer2.isPlaying()) {
            return;
        }
        YFPlayerLog.debug(this.TAG + " full visible video is not playing, start." + this.mediaPlayerState);
        MediaPlayerState mediaPlayerState = this.mediaPlayerState;
        if (mediaPlayerState != MediaPlayerState.PREPARED) {
            if (mediaPlayerState == MediaPlayerState.PREPARING) {
                if (this.shouldAutoPlayWhenPrepared) {
                    return;
                }
                this.shouldAutoPlayWhenPrepared = true;
                YFPlayerLog.debug(this.TAG + " Player preparing, will auto-play when ready");
                return;
            }
            if (mediaPlayerState != MediaPlayerState.PAUSED) {
                return;
            }
            YFPlayerLog.debug(this.TAG + " Player paused, resuming playback");
        }
        reStart();
        startHandler();
    }

    private void handleFatalError() {
        YFPlayerLog.error(this.TAG + " Handling fatal error - recreating media player");
        this.shouldAutoPlayWhenPrepared = false;
        releaseMediaPlayer();
        YFPlayerUtil.MAIN_HANDLER.postDelayed(new Runnable() { // from class: h21
            @Override // java.lang.Runnable
            public final void run() {
                VideoPlayerImp.this.lambda$handleFatalError$1();
            }
        }, 1000L);
    }

    private void handleIllegalStateError() {
        YFPlayerLog.error(this.TAG + " Handling illegal state error");
        Handler handler = YFPlayerUtil.MAIN_HANDLER;
        handler.removeCallbacks(new Runnable() { // from class: j21
            @Override // java.lang.Runnable
            public final void run() {
                VideoPlayerImp.this.rePrepareMediaPlayer();
            }
        });
        try {
            MediaPlayer mediaPlayer = this.mediaPlayer;
            if (mediaPlayer != null) {
                mediaPlayer.reset();
                this.mediaPlayerState = MediaPlayerState.IDLE;
                this.mIsPrepared = false;
                handler.postDelayed(new Runnable() { // from class: j21
                    @Override // java.lang.Runnable
                    public final void run() {
                        VideoPlayerImp.this.rePrepareMediaPlayer();
                    }
                }, 500L);
            }
        } catch (Exception e) {
            YFPlayerLog.error(this.TAG + " Failed to handle illegal state: " + e.getMessage());
            handleFatalError();
        }
    }

    private void handleMediaPlayerError(String str, Exception exc) {
        IVideoPlayListener iVideoPlayListener = this.mn;
        if (iVideoPlayListener != null) {
            iVideoPlayListener.onVideoPlayError(-1, -1);
        }
        YFPlayerLog.error(this.TAG + " video render error " + str + PPSLabelView.Code + exc.getMessage());
        resetMediaPlayer();
    }

    private boolean hasUpload() {
        Boolean bool = Boolean.TRUE;
        return bool.equals(this.UPD.get(25)) && bool.equals(this.UPD.get(50)) && bool.equals(this.UPD.get(75));
    }

    private boolean hasVideoCompleted() {
        if (this.viewStatus != ViewStatus.COMPLETED) {
            return false;
        }
        YFPlayerLog.debug(this.TAG + " video is completed, return.");
        return true;
    }

    private void init(Context context) {
        YFPlayerLog.debug(this.TAG + "init start");
        VideoMgr.init(context);
        if (this.mediaPlayer != null) {
            releaseMediaPlayer();
        }
        this.mediaPlayer = new MediaPlayer();
        this.mediaPlayerState = MediaPlayerState.IDLE;
        this.mIsPrepared = false;
        this.isReleased = false;
        if (this.updHandler == null) {
            this.updHandler = new UpdHandler(this);
        }
        initUPD();
        setupWithTextureView((TextureView) ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(R.layout.yf_video_view_layout, (ViewGroup) this, true).findViewById(R.id.textureView));
        addOnAttachStateChangeListener(this);
        getViewTreeObserver().addOnWindowFocusChangeListener(this);
        getViewTreeObserver().addOnGlobalLayoutListener(this);
        getViewTreeObserver().addOnScrollChangedListener(this);
        getScreenVisibleRect();
        YFPlayerUtil.MAIN_HANDLER.postDelayed(new Runnable() { // from class: i21
            @Override // java.lang.Runnable
            public final void run() {
                VideoPlayerImp.this.lambda$init$0();
            }
        }, 80L);
        YFPlayerLog.debug(this.TAG + "init end");
    }

    private void initUPD() {
        Map<Integer, Boolean> map = this.UPD;
        Boolean bool = Boolean.FALSE;
        map.put(25, bool);
        this.UPD.put(50, bool);
        this.UPD.put(75, bool);
    }

    private boolean isMediaPlayerValid() {
        MediaPlayerState mediaPlayerState;
        return (this.isReleased || this.mediaPlayer == null || (mediaPlayerState = this.mediaPlayerState) == MediaPlayerState.RELEASED || mediaPlayerState == MediaPlayerState.ERROR) ? false : true;
    }

    private boolean isNeedProgress(long j, int i, int i2) {
        if (!Boolean.FALSE.equals(this.UPD.get(Integer.valueOf(i))) || j < i || j >= i2) {
            return false;
        }
        this.UPD.put(Integer.valueOf(i), Boolean.TRUE);
        return true;
    }

    private boolean isStateValidFor(String str, MediaPlayerState... mediaPlayerStateArr) {
        for (MediaPlayerState mediaPlayerState : mediaPlayerStateArr) {
            if (this.mediaPlayerState == mediaPlayerState) {
                return true;
            }
        }
        YFPlayerLog.warn(this.TAG + " Invalid state " + this.mediaPlayerState + " for operation " + str);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$handleFatalError$1() {
        if (this.isReleased || this.videoUri == null) {
            return;
        }
        init(getContext());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$init$0() {
        IVideoPlayListener iVideoPlayListener = this.mn;
        if (iVideoPlayListener != null) {
            iVideoPlayListener.onVideoPlayStart();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pausePlayback() {
        MediaPlayer mediaPlayer;
        if (this.isReleased || (mediaPlayer = this.mediaPlayer) == null) {
            return;
        }
        MediaPlayerState mediaPlayerState = this.mediaPlayerState;
        if (mediaPlayerState != MediaPlayerState.PREPARED && mediaPlayerState != MediaPlayerState.STARTED && mediaPlayerState != MediaPlayerState.PAUSED) {
            YFPlayerLog.debug(this.TAG + " Cannot pause - current state: " + this.mediaPlayerState);
            return;
        }
        MediaPlayerState mediaPlayerState2 = MediaPlayerState.PAUSED;
        if (mediaPlayerState == mediaPlayerState2) {
            try {
                this.currentPosition = mediaPlayer.getCurrentPosition();
                return;
            } catch (IllegalStateException unused) {
                YFPlayerLog.error("getCurrentPosition illegal state in pause");
                return;
            }
        }
        try {
            if (mediaPlayerState == MediaPlayerState.STARTED) {
                this.currentPosition = mediaPlayer.getCurrentPosition();
                this.mediaPlayer.pause();
            }
            this.mediaPlayerState = mediaPlayerState2;
            this.isPlaying = false;
            YFPlayerLog.debug(this.TAG + " pausePlayback " + this.currentPosition);
            stopHandler();
        } catch (IllegalStateException e) {
            YFPlayerLog.error("pausePlayback illegal state error " + e.getMessage());
            handleIllegalStateError();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void prepareMediaPlayer(Surface surface) {
        StringBuilder sb;
        String str;
        String str2;
        MediaPlayerState mediaPlayerState = this.mediaPlayerState;
        MediaPlayerState mediaPlayerState2 = MediaPlayerState.PREPARING;
        if (mediaPlayerState == mediaPlayerState2 || mediaPlayerState == MediaPlayerState.PREPARED) {
            sb = new StringBuilder();
            sb.append(this.TAG);
            str = " Already preparing/prepared, ignore prepare request";
        } else {
            if (!this.isReleased) {
                try {
                    try {
                        YFPlayerLog.debug(this.TAG + "prepareMediaPlayer start");
                        MediaPlayer mediaPlayer = this.mediaPlayer;
                        if (mediaPlayer == null) {
                            this.mediaPlayer = new MediaPlayer();
                            this.mediaPlayerState = MediaPlayerState.IDLE;
                        } else {
                            try {
                                mediaPlayer.reset();
                                this.mediaPlayerState = MediaPlayerState.IDLE;
                            } catch (IllegalStateException e) {
                                YFPlayerLog.error(this.TAG + " Failed to reset player: " + e.getMessage());
                                recreateMediaPlayer();
                                return;
                            }
                        }
                        HttpProxyCacheServer proxy = VideoMgr.getProxy();
                        boolean z = proxy != null && proxy.isCached(this.videoUri);
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(this.TAG);
                        sb2.append(" video videoUri ");
                        sb2.append(z ? "in cache" : this.videoUri);
                        YFPlayerLog.debug(sb2.toString());
                        this.mediaPlayer.setDataSource(proxy != null ? proxy.getProxyUrl(this.videoUri) : this.videoUri);
                        setVolume(this.mute);
                        this.mediaPlayer.setSurface(surface);
                        this.mediaPlayerState = MediaPlayerState.INITIALIZED;
                        this.mediaPlayer.setOnPreparedListener(this);
                        this.mediaPlayer.setOnInfoListener(this);
                        this.mediaPlayer.setOnErrorListener(this);
                        this.mediaPlayer.setOnCompletionListener(this);
                        this.mediaPlayer.prepareAsync();
                        this.mediaPlayerState = mediaPlayerState2;
                        YFPlayerLog.debug(this.TAG + "prepareMediaPlayer end");
                        return;
                    } catch (IllegalStateException e2) {
                        e = e2;
                        YFPlayerLog.error("prepareMediaPlayer illegal state error " + e.getMessage());
                        str2 = "ILLEGAL_STATE";
                        handleMediaPlayerError(str2, e);
                        return;
                    }
                } catch (IOException e3) {
                    e = e3;
                    YFPlayerLog.error("prepareMediaPlayer IO error " + e.getMessage());
                    str2 = "IO_ERROR";
                    handleMediaPlayerError(str2, e);
                    return;
                } catch (Exception e4) {
                    e = e4;
                    YFPlayerLog.error("prepareMediaPlayer unexpected error " + e.getMessage());
                    str2 = "UNEXPECTED_ERROR";
                    handleMediaPlayerError(str2, e);
                    return;
                }
            }
            sb = new StringBuilder();
            sb.append(this.TAG);
            str = " Player is released, cannot prepare";
        }
        sb.append(str);
        YFPlayerLog.warn(sb.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void rePrepareMediaPlayer() {
        if (this.isReleased || this.videoUri == null) {
            return;
        }
        TextureView textureView = (TextureView) findViewById(R.id.textureView);
        if (textureView == null || !textureView.isAvailable()) {
            YFPlayerLog.warn(this.TAG + " TextureView not available for re-prepare");
            return;
        }
        try {
            prepareMediaPlayer(new Surface(textureView.getSurfaceTexture()));
        } catch (Exception e) {
            YFPlayerLog.error(this.TAG + " Failed to re-prepare: " + e.getMessage());
            handleFatalError();
        }
    }

    private void recreateMediaPlayer() {
        try {
            MediaPlayer mediaPlayer = this.mediaPlayer;
            if (mediaPlayer != null) {
                mediaPlayer.release();
            }
            this.mediaPlayer = new MediaPlayer();
            this.mediaPlayerState = MediaPlayerState.IDLE;
            this.mIsPrepared = false;
            this.isPlaying = false;
        } catch (Exception e) {
            YFPlayerLog.error("recreateMediaPlayer error: " + e.getMessage());
        }
    }

    private void releaseMediaPlayer() {
        YFPlayerLog.debug(this.TAG + " releaseMediaPlayer");
        try {
            this.isReleased = true;
            removeHandler();
            MediaPlayer mediaPlayer = this.mediaPlayer;
            if (mediaPlayer != null) {
                try {
                    if (this.mediaPlayerState == MediaPlayerState.STARTED) {
                        mediaPlayer.stop();
                    }
                } catch (Exception unused) {
                }
                this.currentPosition = 0;
                this.mediaPlayer.release();
                this.mediaPlayer = null;
                this.mediaPlayerState = MediaPlayerState.RELEASED;
            }
            removeAllViews();
            this.isPlaying = false;
            this.mIsPrepared = false;
        } catch (Exception e) {
            YFPlayerLog.error("releaseMediaPlayer error " + e.getMessage());
        }
    }

    private void removeHandler() {
        stopHandler();
        this.updHandler = null;
    }

    private void removeVisibilityView() {
        YFPlayerUtil.MAIN_HANDLER.removeCallbacks(this);
    }

    private void resetMediaPlayer() {
        try {
            MediaPlayer mediaPlayer = this.mediaPlayer;
            if (mediaPlayer != null) {
                if (this.mediaPlayerState == MediaPlayerState.STARTED) {
                    mediaPlayer.stop();
                }
                this.mediaPlayer.reset();
                this.mediaPlayerState = MediaPlayerState.IDLE;
                this.mIsPrepared = false;
                this.isPlaying = false;
            }
            removeHandler();
        } catch (Exception e) {
            YFPlayerLog.error("resetMediaPlayer error: " + e.getMessage());
            recreateMediaPlayer();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMediaPlayerSurface(Surface surface) {
        MediaPlayer mediaPlayer = this.mediaPlayer;
        if (mediaPlayer != null) {
            MediaPlayerState mediaPlayerState = this.mediaPlayerState;
            if (mediaPlayerState == MediaPlayerState.PREPARED || mediaPlayerState == MediaPlayerState.STARTED || mediaPlayerState == MediaPlayerState.PAUSED) {
                try {
                    mediaPlayer.setSurface(surface);
                } catch (IllegalStateException e) {
                    YFPlayerLog.error(this.TAG + "setSurface illegal state: " + e.getMessage());
                }
            }
        }
    }

    private void setViewDetached() {
        if (this.viewStatus != ViewStatus.COMPLETED) {
            this.viewStatus = ViewStatus.DEFAULT;
        }
    }

    private void setupWithTextureView(TextureView textureView) {
        textureView.setSurfaceTextureListener(new TextureView.SurfaceTextureListener() { // from class: com.yfanads.android.adx.newplayer.VideoPlayerImp.1
            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
                StringBuilder sb;
                String str;
                Surface surface = new Surface(surfaceTexture);
                if (VideoPlayerImp.this.mediaPlayer != null) {
                    VideoPlayerImp.this.setMediaPlayerSurface(surface);
                    if (VideoPlayerImp.this.mediaPlayerState == MediaPlayerState.STARTED) {
                        sb = new StringBuilder();
                        sb.append(VideoPlayerImp.this.TAG);
                        str = "Surface reattached while STARTED, rendering resumes";
                    } else if (VideoPlayerImp.this.mediaPlayerState == MediaPlayerState.PAUSED) {
                        sb = new StringBuilder();
                        sb.append(VideoPlayerImp.this.TAG);
                        str = "Surface reattached while PAUSED, will check visibility";
                    } else if (VideoPlayerImp.this.mediaPlayerState == MediaPlayerState.PREPARED) {
                        sb = new StringBuilder();
                        sb.append(VideoPlayerImp.this.TAG);
                        str = "Surface reattached while PREPARED";
                    }
                    sb.append(str);
                    YFPlayerLog.debug(sb.toString());
                    VideoPlayerImp.this.checkVisibilityViewDelay();
                }
                VideoPlayerImp.this.prepareMediaPlayer(surface);
                VideoPlayerImp.this.checkVisibilityViewDelay();
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
                if (VideoPlayerImp.this.mediaPlayer == null) {
                    return true;
                }
                VideoPlayerImp.this.mediaPlayer.setSurface(null);
                if (VideoPlayerImp.this.mediaPlayerState != MediaPlayerState.STARTED) {
                    return true;
                }
                VideoPlayerImp.this.pausePlayback();
                return true;
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startHandler() {
        UpdHandler updHandler = this.updHandler;
        if (updHandler != null) {
            updHandler.removeCallbacksAndMessages(null);
            this.updHandler.sendEmptyMessageDelayed(1, 700L);
        }
    }

    private void startPlayback(String str) {
        startPlayback(str, this.mIsPrepared, this.mediaPlayer);
        startHandler();
    }

    private void stopHandler() {
        UpdHandler updHandler = this.updHandler;
        if (updHandler != null) {
            updHandler.removeMessages(1);
            this.updHandler.removeCallbacksAndMessages(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateProcess() {
        StringBuilder sb;
        String str;
        IVideoPlayListener iVideoPlayListener;
        if (hasUpload()) {
            YFPlayerLog.debug(this.TAG + " hasUpload success");
            removeHandler();
        }
        MediaPlayer mediaPlayer = this.mediaPlayer;
        if (mediaPlayer == null) {
            return;
        }
        MediaPlayerState mediaPlayerState = this.mediaPlayerState;
        if (mediaPlayerState != MediaPlayerState.PREPARED && mediaPlayerState != MediaPlayerState.STARTED && mediaPlayerState != MediaPlayerState.PAUSED) {
            return;
        }
        try {
            this.currentPosition = mediaPlayer.getCurrentPosition();
            if (this.mn != null) {
                try {
                    long duration = this.mediaPlayer.getDuration();
                    if (duration <= 0) {
                        return;
                    }
                    long j = (this.currentPosition * 100) / duration;
                    int i = 25;
                    if (isNeedProgress(j, 25, 35)) {
                        YFPlayerLog.debug(this.TAG + " video 25% ");
                        iVideoPlayListener = this.mn;
                        if (iVideoPlayListener == null) {
                            return;
                        }
                    } else {
                        i = 50;
                        if (isNeedProgress(j, 50, 60)) {
                            YFPlayerLog.debug(this.TAG + " video 50% ");
                            iVideoPlayListener = this.mn;
                            if (iVideoPlayListener == null) {
                                return;
                            }
                        } else {
                            i = 75;
                            if (!isNeedProgress(j, 75, 85)) {
                                return;
                            }
                            YFPlayerLog.debug(this.TAG + " video 75% ");
                            iVideoPlayListener = this.mn;
                            if (iVideoPlayListener == null) {
                                return;
                            }
                        }
                    }
                    iVideoPlayListener.onVideoProgress(i);
                } catch (IllegalStateException unused) {
                    sb = new StringBuilder();
                    sb.append(this.TAG);
                    str = " getDuration illegal state";
                    sb.append(str);
                    YFPlayerLog.error(sb.toString());
                }
            }
        } catch (IllegalStateException unused2) {
            sb = new StringBuilder();
            sb.append(this.TAG);
            str = " getCurrentPosition illegal state";
        }
    }

    @Override // com.yfanads.android.adx.player.yfplayer.IPlayVideo
    public int getCurrentTime() {
        MediaPlayer mediaPlayer = this.mediaPlayer;
        if (mediaPlayer == null) {
            return 0;
        }
        MediaPlayerState mediaPlayerState = this.mediaPlayerState;
        if (mediaPlayerState != MediaPlayerState.PREPARED && mediaPlayerState != MediaPlayerState.STARTED && mediaPlayerState != MediaPlayerState.PAUSED) {
            return 0;
        }
        try {
            return mediaPlayer.getCurrentPosition();
        } catch (IllegalStateException unused) {
            YFPlayerLog.error("getCurrentTime illegal state");
            return 0;
        }
    }

    public void getScreenVisibleRect() {
        Context context = getContext();
        this.screenWHSize = YFScreenUtil.getScreenSize(context, false);
        float statusBarHeight = YFScreenUtil.getStatusBarHeight(context);
        Rect rect = new Rect();
        getWindowVisibleDisplayFrame(rect);
        int i = rect.bottom;
        int navigationBarHeight = (int) YFScreenUtil.getNavigationBarHeight(context);
        int[] iArr = this.screenWHSize;
        int i2 = iArr[1] - navigationBarHeight;
        if (i2 >= i) {
            iArr[1] = i2;
        }
        YFPlayerLog.debug(this.TAG + " statueHeight:" + statusBarHeight + " naviHeight:" + navigationBarHeight + " height:" + this.screenWHSize[1] + " availableHeight:" + i);
    }

    @Override // com.yfanads.android.adx.player.yfplayer.IPlayVideo
    public View getView() {
        return this;
    }

    public boolean isPlaying() {
        return this.isPlaying;
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public void onCompletion(MediaPlayer mediaPlayer) {
        YFPlayerLog.debug(this.TAG + " video completion ");
        this.mediaPlayerState = MediaPlayerState.STOPPED;
        this.isPlaying = false;
        this.viewStatus = ViewStatus.COMPLETED;
        IVideoPlayListener iVideoPlayListener = this.mn;
        if (iVideoPlayListener != null) {
            iVideoPlayListener.onVideoPlayComplete();
        }
        release();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        YFPlayerLog.debug(this.TAG + " onDetachedFromWindow");
        removeVisibilityView();
        stopHandler();
        pausePlayback();
        if (getViewTreeObserver().isAlive()) {
            getViewTreeObserver().removeOnGlobalLayoutListener(this);
            getViewTreeObserver().removeOnScrollChangedListener(this);
            getViewTreeObserver().removeOnWindowFocusChangeListener(this);
        }
        removeOnAttachStateChangeListener(this);
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
        YFPlayerLog.error(this.TAG + " video render error " + i + ", extra: " + i2);
        this.mediaPlayerState = MediaPlayerState.ERROR;
        if (i == -38) {
            YFPlayerLog.error(this.TAG + " MEDIA_ERROR_ILLEGAL_STATE (-38) received");
            handleIllegalStateError();
            return true;
        }
        if (i != 100) {
            IVideoPlayListener iVideoPlayListener = this.mn;
            if (iVideoPlayListener == null) {
                return false;
            }
            iVideoPlayListener.onVideoPlayError(i, i2);
            return false;
        }
        YFPlayerLog.error(this.TAG + " MEDIA_ERROR_SERVER_DIED received, recreating player...");
        handleFatalError();
        return true;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        this.checkTag = "onGlobalLayout";
        checkVisibilityViewDelay();
    }

    @Override // android.media.MediaPlayer.OnInfoListener
    public boolean onInfo(MediaPlayer mediaPlayer, int i, int i2) {
        if (i != 3) {
            return false;
        }
        YFPlayerLog.debug(this.TAG + " video render start");
        IVideoPlayListener iVideoPlayListener = this.mn;
        if (iVideoPlayListener != null) {
            iVideoPlayListener.onAdShow();
        }
        startHandler();
        return true;
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public void onPrepared(MediaPlayer mediaPlayer) {
        YFPlayerLog.debug(this.TAG + " video prepared");
        this.mediaPlayerState = MediaPlayerState.PREPARED;
        this.mIsPrepared = true;
        if (this.shouldAutoPlayWhenPrepared) {
            startPlayback("onPrepared");
            this.shouldAutoPlayWhenPrepared = false;
        }
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public void onScrollChanged() {
        this.checkTag = "onScrollChanged";
        checkVisibilityViewDelay();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        YFPlayerLog.debug(this.TAG + " onViewAttachedToWindow");
        this.isReleased = false;
        if (this.mediaPlayer == null) {
            this.mediaPlayer = new MediaPlayer();
            this.mediaPlayerState = MediaPlayerState.IDLE;
            this.mIsPrepared = false;
        }
        if (this.isViewDetached) {
            YFPlayerLog.debug(this.TAG + " add GS Listener");
            getViewTreeObserver().addOnGlobalLayoutListener(this);
            getViewTreeObserver().addOnScrollChangedListener(this);
            getViewTreeObserver().addOnWindowFocusChangeListener(this);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        YFPlayerLog.debug(this.TAG + " onViewDetachedFromWindow and remove GS Listener");
        this.isViewDetached = true;
        pausePlayback();
        if (getViewTreeObserver().isAlive()) {
            getViewTreeObserver().removeOnGlobalLayoutListener(this);
        }
        getViewTreeObserver().removeOnScrollChangedListener(this);
        removeVisibilityView();
        setViewDetached();
        collectExposureData();
    }

    @Override // android.view.View, android.view.ViewTreeObserver.OnWindowFocusChangeListener
    public void onWindowFocusChanged(boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.TAG);
        sb.append(" onWindowFocusChanged background:");
        sb.append(!z);
        YFPlayerLog.debug(sb.toString());
        this.checkTag = "onWindowFocusChanged " + z;
        if (z) {
            checkVisibilityViewDelay();
            return;
        }
        removeVisibilityView();
        setViewDetached();
        collectExposureData();
    }

    @Override // com.yfanads.android.adx.player.yfplayer.IPlayVideo
    public void pause() {
        pausePlayback();
    }

    @Override // com.yfanads.android.adx.player.yfplayer.IPlayVideo
    public void reStart() {
        startPlayback("reStart");
    }

    @Override // com.yfanads.android.adx.player.yfplayer.IPlayVideo
    public void release() {
        this.shouldAutoPlayWhenPrepared = false;
        releaseMediaPlayer();
    }

    @Override // java.lang.Runnable
    public void run() {
        if (isAttachedToWindow()) {
            checkVisibilityView(this.checkTag);
            return;
        }
        YFPlayerLog.debug(this.TAG + "View not attached, skip visibility check");
    }

    public void setParams(String str, boolean z, IVideoPlayListener iVideoPlayListener) {
        this.videoUri = str;
        this.mute = z;
        this.mn = iVideoPlayListener;
    }

    @Override // com.yfanads.android.adx.player.yfplayer.IPlayVideo
    public void setVolume(boolean z) {
        if (this.mediaPlayer == null || !isStateValidFor("setVolume", MediaPlayerState.IDLE, MediaPlayerState.INITIALIZED, MediaPlayerState.PREPARING, MediaPlayerState.PREPARED, MediaPlayerState.STARTED, MediaPlayerState.PAUSED)) {
            return;
        }
        try {
            if (z) {
                this.mediaPlayer.setVolume(0.0f, 0.0f);
            } else {
                this.mediaPlayer.setVolume(1.0f, 1.0f);
            }
        } catch (IllegalStateException e) {
            YFPlayerLog.error("setVolume illegal state: " + e.getMessage());
        }
    }

    @Override // com.yfanads.android.adx.player.yfplayer.IPlayVideo
    public void start() {
        startPlayback("start");
    }

    @Override // com.yfanads.android.adx.player.yfplayer.IPlayVideo
    public void stop() {
        release();
    }

    public VideoPlayerImp(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.TAG = "VideoPlayView|" + hashCode() + HiAnalyticsConstant.REPORT_VAL_SEPARATOR;
        this.UPD = new HashMap();
        this.mIsPrepared = false;
        this.currentPosition = 0;
        this.mediaPlayerState = MediaPlayerState.IDLE;
        this.isReleased = false;
        this.shouldAutoPlayWhenPrepared = false;
        init(context);
    }

    private void startPlayback(String str, boolean z, MediaPlayer mediaPlayer) {
        if (this.isReleased || mediaPlayer == null) {
            YFPlayerLog.warn(this.TAG + " Cannot start playback - player released or null");
            return;
        }
        if (this.mediaPlayerState == MediaPlayerState.PREPARING) {
            YFPlayerLog.debug(this.TAG + " Player is preparing, queue auto-play request");
            this.shouldAutoPlayWhenPrepared = true;
            return;
        }
        if (isStateValidFor(str, MediaPlayerState.PREPARED, MediaPlayerState.PAUSED) && z && !this.isPlaying) {
            try {
                try {
                    YFPlayerLog.debug(this.TAG + " startPlayback " + this.currentPosition);
                    int i = this.currentPosition;
                    if (i > 0) {
                        try {
                            mediaPlayer.seekTo(i, 3);
                        } catch (IllegalStateException e) {
                            YFPlayerLog.error("seekTo error " + e.getMessage());
                            this.currentPosition = 0;
                        }
                    }
                    mediaPlayer.start();
                    this.mediaPlayerState = MediaPlayerState.STARTED;
                    this.isPlaying = true;
                    this.shouldAutoPlayWhenPrepared = false;
                } catch (IllegalStateException e2) {
                    YFPlayerLog.error("startPlayback illegal state error " + e2.getMessage());
                    handleIllegalStateError();
                }
            } catch (Exception e3) {
                YFPlayerLog.error("startPlayback error " + e3.getMessage());
            }
        }
    }

    public VideoPlayerImp(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.TAG = "VideoPlayView|" + hashCode() + HiAnalyticsConstant.REPORT_VAL_SEPARATOR;
        this.UPD = new HashMap();
        this.mIsPrepared = false;
        this.currentPosition = 0;
        this.mediaPlayerState = MediaPlayerState.IDLE;
        this.isReleased = false;
        this.shouldAutoPlayWhenPrepared = false;
        init(context);
    }

    public VideoPlayerImp(Context context, String str, boolean z, IVideoPlayListener iVideoPlayListener) {
        super(context);
        this.TAG = "VideoPlayView|" + hashCode() + HiAnalyticsConstant.REPORT_VAL_SEPARATOR;
        this.UPD = new HashMap();
        this.mIsPrepared = false;
        this.currentPosition = 0;
        this.mediaPlayerState = MediaPlayerState.IDLE;
        this.isReleased = false;
        this.shouldAutoPlayWhenPrepared = false;
        setParams(str, z, iVideoPlayListener);
        init(context);
    }
}
