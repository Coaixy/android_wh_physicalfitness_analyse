package com.zjwh.android_wh_physicalfitness.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.OnLifecycleEvent;
import com.shuyu.gsyvideoplayer.cache.CacheFactory;
import com.shuyu.gsyvideoplayer.cache.ProxyCacheManager;
import com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer;
import com.zjwh.android_wh_physicalfitness.view.VideoPlayView;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.HashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class VideoPlayView extends StandardGSYVideoPlayer implements LifecycleObserver {
    private Context context;
    private MyHandler mHandler;

    public static class MyHandler extends Handler {
        private final WeakReference<VideoPlayView> playView;

        public MyHandler(VideoPlayView playView) {
            this.playView = new WeakReference<>(playView);
        }

        @Override // android.os.Handler
        public void handleMessage(@NonNull Message msg) {
            super.handleMessage(msg);
            if (msg.what == 17) {
                Bitmap bitmap = (Bitmap) msg.obj;
                VideoPlayView videoPlayView = this.playView.get();
                if (videoPlayView == null || videoPlayView.context == null) {
                    return;
                }
                ImageView imageView = new ImageView(videoPlayView.context);
                imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                imageView.setImageBitmap(bitmap);
                videoPlayView.setThumbImageView(imageView);
            }
        }
    }

    public VideoPlayView(Context context) {
        super(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ void lambda$getVideoThumbnail$0(String str) {
        MediaMetadataRetriever mediaMetadataRetriever;
        MediaMetadataRetriever mediaMetadataRetriever2 = null;
        mediaMetadataRetriever2 = null;
        mediaMetadataRetriever2 = null;
        try {
            try {
                try {
                    mediaMetadataRetriever = new MediaMetadataRetriever();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            } catch (Exception e2) {
                e = e2;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            mediaMetadataRetriever.setDataSource(str, new HashMap());
            Bitmap frameAtTime = mediaMetadataRetriever.getFrameAtTime();
            Message obtainMessage = this.mHandler.obtainMessage();
            obtainMessage.obj = frameAtTime;
            obtainMessage.what = 17;
            this.mHandler.sendMessage(obtainMessage);
            mediaMetadataRetriever.release();
            mediaMetadataRetriever2 = obtainMessage;
        } catch (Exception e3) {
            e = e3;
            mediaMetadataRetriever2 = mediaMetadataRetriever;
            e.printStackTrace();
            if (mediaMetadataRetriever2 != null) {
                mediaMetadataRetriever2.release();
                mediaMetadataRetriever2 = mediaMetadataRetriever2;
            }
        } catch (Throwable th2) {
            th = th2;
            mediaMetadataRetriever2 = mediaMetadataRetriever;
            if (mediaMetadataRetriever2 != null) {
                try {
                    mediaMetadataRetriever2.release();
                } catch (IOException e4) {
                    e4.printStackTrace();
                }
            }
            throw th;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent ev) {
        setFocusable(true);
        setFocusableInTouchMode(true);
        requestFocus();
        return super.dispatchTouchEvent(ev);
    }

    public void getVideoThumbnail(final String url) {
        if (url.length() < 5 || !url.startsWith("http")) {
            return;
        }
        new Thread(new Runnable() { // from class: g21
            @Override // java.lang.Runnable
            public final void run() {
                VideoPlayView.this.lambda$getVideoThumbnail$0(url);
            }
        }).start();
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public void init(Context context) {
        super.init(context);
        this.context = context;
        this.mHandler = new MyHandler(this);
        CacheFactory.setCacheManager(ProxyCacheManager.class);
        getBackButton().setVisibility(8);
        getFullscreenButton().setVisibility(8);
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        release();
        this.context = null;
        this.mHandler.removeCallbacksAndMessages(null);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public void onPause() {
        releaseVideos();
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public boolean setUp(String url, boolean cacheWithPlay, String title) {
        getVideoThumbnail(url);
        getFullscreenButton().setOnClickListener(new View.OnClickListener() { // from class: com.zjwh.android_wh_physicalfitness.view.VideoPlayView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
            }
        });
        return super.setUp(url, cacheWithPlay, title);
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void showWifiDialog() {
    }

    public VideoPlayView(Context context, AttributeSet attrs) {
        super(context, attrs);
    }
}
