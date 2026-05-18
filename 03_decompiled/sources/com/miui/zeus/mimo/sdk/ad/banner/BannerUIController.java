package com.miui.zeus.mimo.sdk.ad.banner;

import android.animation.Animator;
import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.miui.zeus.mimo.sdk.BannerAd;
import com.miui.zeus.mimo.sdk.a7;
import com.miui.zeus.mimo.sdk.b0;
import com.miui.zeus.mimo.sdk.bean.MimoAdInfo;
import com.miui.zeus.mimo.sdk.c0;
import com.miui.zeus.mimo.sdk.m3;
import com.miui.zeus.mimo.sdk.view.AdImpressMonitor;
import ijiami_1011.NCall;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class BannerUIController implements b0, a7.a, BannerAd.BannerDownloadListener {
    private static final String TAG = null;
    private Activity mActivity;
    private MimoAdInfo mAdInfo;
    private m3 mBannerDownloadListener;
    private float mBannerViewScale;
    private ViewGroup mContainer;
    private final Context mContext;
    private c0 mCurrentAdView;
    private final Handler mHandler;
    private AdImpressMonitor mImpressMonitor;
    private e mInteractionEventListener;
    private boolean mIsUpdateView;
    private String mPrice;

    public class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Activity f6551a;
        public final /* synthetic */ MimoAdInfo b;

        public a(Activity activity, MimoAdInfo mimoAdInfo) {
            this.f6551a = activity;
            this.b = mimoAdInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            NCall.IV(new Object[]{268, this});
        }
    }

    public class b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ MimoAdInfo f6552a;

        public b(MimoAdInfo mimoAdInfo) {
            this.f6552a = mimoAdInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            NCall.IV(new Object[]{Integer.valueOf(MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEO_DEVICE_WAIT_END_TIME), this});
        }
    }

    public class c implements Animator.AnimatorListener {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ c0 f6553a;

        public c(c0 c0Var) {
            this.f6553a = c0Var;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(@NonNull Animator animator) {
            NCall.IV(new Object[]{269, this, animator});
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NonNull Animator animator) {
            NCall.IV(new Object[]{270, this, animator});
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(@NonNull Animator animator) {
            NCall.IV(new Object[]{Integer.valueOf(MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_SWITCH_CACHE_TIME), this, animator});
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(@NonNull Animator animator) {
            NCall.IV(new Object[]{Integer.valueOf(MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_HTTP_REQ_FINSIH_TIME), this, animator});
        }
    }

    public class d implements AdImpressMonitor.a {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ c0 f6554a;

        public d(c0 c0Var) {
            this.f6554a = c0Var;
        }

        @Override // com.miui.zeus.mimo.sdk.view.AdImpressMonitor.a
        public void onAdShow() {
            NCall.IV(new Object[]{Integer.valueOf(MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEO_DEVICE_WAIT_START_TIME), this});
        }
    }

    public interface e extends BannerAd.BannerInteractionListener {
    }

    static {
        NCall.IV(new Object[]{273});
    }

    public BannerUIController(Context context) {
        this.mContext = context.getApplicationContext();
        Handler handler = new Handler(Looper.getMainLooper());
        this.mHandler = handler;
        this.mImpressMonitor = new AdImpressMonitor(handler);
    }

    private void addView(c0 c0Var) {
        NCall.IV(new Object[]{274, this, c0Var});
    }

    private a7 getEmptyView(ViewGroup viewGroup) {
        return (a7) NCall.IL(new Object[]{Integer.valueOf(MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_HTTP_RES_FINSIH_TIME), this, viewGroup});
    }

    private void notifyViewClicked() {
        NCall.IV(new Object[]{276, this});
    }

    private void notifyViewDismissed() {
        NCall.IV(new Object[]{277, this});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyViewShown(View view) {
        NCall.IV(new Object[]{278, this, view});
    }

    private void performSwitchAnimation(c0 c0Var) {
        NCall.IV(new Object[]{Integer.valueOf(MediaPlayer.MEDIA_PLAYER_OPTION_DISABLE_HWDEC_SEAMLESS), this, c0Var});
    }

    public void destroy() {
        NCall.IV(new Object[]{Integer.valueOf(MediaPlayer.MEDIA_PLAYER_OPTION_VIDEOCODEC_PIXEL_ALIGN), this});
    }

    public ViewGroup getContainer() {
        return (ViewGroup) NCall.IL(new Object[]{Integer.valueOf(MediaPlayer.MEDIA_PLAYER_OPTION_SET_FFMPEG_LOG_LEVEL), this});
    }

    public boolean isStartBtnDownLoad() {
        return NCall.IZ(new Object[]{Integer.valueOf(MediaPlayer.MEDIA_PLAYER_OPTION_GET_LOW_UI_FPS), this});
    }

    @Override // com.miui.zeus.mimo.sdk.b0
    public void onClickCloseView() {
        NCall.IV(new Object[]{Integer.valueOf(MediaPlayer.MEDIA_PLAYER_OPTION_GET_CUR_UI_FPS), this});
    }

    @Override // com.miui.zeus.mimo.sdk.b0
    public void onClicked() {
        NCall.IV(new Object[]{Integer.valueOf(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_VSYNC_HELPER), this});
    }

    @Override // com.miui.zeus.mimo.sdk.BannerAd.BannerDownloadListener, com.miui.zeus.mimo.sdk.m3
    public void onDownloadCancel() {
        NCall.IV(new Object[]{Integer.valueOf(MediaPlayer.MEDIA_PLAYER_OPTION_FRC_LEVEL), this});
    }

    @Override // com.miui.zeus.mimo.sdk.BannerAd.BannerDownloadListener, com.miui.zeus.mimo.sdk.m3
    public void onDownloadFailed(int i) {
        NCall.IV(new Object[]{286, this, Integer.valueOf(i)});
    }

    @Override // com.miui.zeus.mimo.sdk.BannerAd.BannerDownloadListener, com.miui.zeus.mimo.sdk.m3
    public void onDownloadFinished() {
        NCall.IV(new Object[]{287, this});
    }

    @Override // com.miui.zeus.mimo.sdk.BannerAd.BannerDownloadListener, com.miui.zeus.mimo.sdk.m3
    public void onDownloadPaused() {
        NCall.IV(new Object[]{288, this});
    }

    @Override // com.miui.zeus.mimo.sdk.BannerAd.BannerDownloadListener, com.miui.zeus.mimo.sdk.m3
    public void onDownloadProgressUpdated(int i) {
        NCall.IV(new Object[]{289, this, Integer.valueOf(i)});
    }

    @Override // com.miui.zeus.mimo.sdk.BannerAd.BannerDownloadListener, com.miui.zeus.mimo.sdk.m3
    public void onDownloadStarted() {
        NCall.IV(new Object[]{290, this});
    }

    @Override // com.miui.zeus.mimo.sdk.BannerAd.BannerDownloadListener, com.miui.zeus.mimo.sdk.m3
    public void onInstallFailed(int i) {
        NCall.IV(new Object[]{291, this, Integer.valueOf(i)});
    }

    @Override // com.miui.zeus.mimo.sdk.BannerAd.BannerDownloadListener, com.miui.zeus.mimo.sdk.m3
    public void onInstallStart() {
        NCall.IV(new Object[]{292, this});
    }

    @Override // com.miui.zeus.mimo.sdk.BannerAd.BannerDownloadListener, com.miui.zeus.mimo.sdk.m3
    public void onInstallSuccess() {
        NCall.IV(new Object[]{293, this});
    }

    public void onPause() {
        NCall.IV(new Object[]{294, this});
    }

    public void onResume() {
        NCall.IV(new Object[]{295, this});
    }

    @Override // com.miui.zeus.mimo.sdk.a7.a
    public void onViewAttached() {
        NCall.IV(new Object[]{296, this});
    }

    @Override // com.miui.zeus.mimo.sdk.b0
    public void onViewCreateFailed(boolean z, Throwable th) {
        NCall.IV(new Object[]{297, this, Boolean.valueOf(z), th});
    }

    @Override // com.miui.zeus.mimo.sdk.b0
    public void onViewCreateSuccess(boolean z, c0 c0Var) {
        NCall.IV(new Object[]{Integer.valueOf(MediaPlayer.MEDIA_PLAYER_OPTION_LIVE_START_INDEX), this, Boolean.valueOf(z), c0Var});
    }

    @Override // com.miui.zeus.mimo.sdk.a7.a
    public void onViewDetached() {
        NCall.IV(new Object[]{299, this});
    }

    public void setDownLoadListener(m3 m3Var) {
        NCall.IV(new Object[]{300, this, m3Var});
    }

    public void setPrice(String str) {
        NCall.IV(new Object[]{301, this, str});
    }

    public void showBanner(Activity activity, MimoAdInfo mimoAdInfo, ViewGroup viewGroup, float f, e eVar) {
        NCall.IV(new Object[]{302, this, activity, mimoAdInfo, viewGroup, Float.valueOf(f), eVar});
    }

    public void updateBannerView(MimoAdInfo mimoAdInfo) {
        NCall.IV(new Object[]{303, this, mimoAdInfo});
    }
}
