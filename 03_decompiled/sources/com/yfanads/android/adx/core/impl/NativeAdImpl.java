package com.yfanads.android.adx.core.impl;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yfanads.android.adx.AdxSDK;
import com.yfanads.android.adx.R;
import com.yfanads.android.adx.api.AdVideoPlayConfig;
import com.yfanads.android.adx.api.LoadManager;
import com.yfanads.android.adx.components.base.a;
import com.yfanads.android.adx.core.impl.NativeAdImpl;
import com.yfanads.android.adx.core.load.AdxLoader;
import com.yfanads.android.adx.core.load.DyInstallReceiver;
import com.yfanads.android.adx.core.model.AdxFeedBean;
import com.yfanads.android.adx.core.model.AdxImage;
import com.yfanads.android.adx.core.model.AdxNativeAd;
import com.yfanads.android.adx.core.model.NativeSourceNew;
import com.yfanads.android.adx.download.DownloaderMgr;
import com.yfanads.android.adx.download.dialog.b;
import com.yfanads.android.adx.interact.a;
import com.yfanads.android.adx.interact.c;
import com.yfanads.android.adx.model.SerializableMap;
import com.yfanads.android.adx.newplayer.VideoPlayerImp;
import com.yfanads.android.adx.player.yfplayer.IPlayVideo;
import com.yfanads.android.adx.player.yfplayer.IVideoPlayListener;
import com.yfanads.android.adx.router.b;
import com.yfanads.android.adx.service.c;
import com.yfanads.android.adx.service.d;
import com.yfanads.android.custom.view.CustomDialog;
import com.yfanads.android.libs.AbsCallback;
import com.yfanads.android.libs.utils.Util;
import com.yfanads.android.lifecycle.LifecycleListener;
import com.yfanads.android.lifecycle.LifecycleObserver;
import com.yfanads.android.model.FeedCom;
import com.yfanads.android.model.TemplateConf;
import com.yfanads.android.utils.RouterMgr;
import com.yfanads.android.utils.ScreenUtil;
import com.yfanads.android.utils.YFLog;
import defpackage.xd0;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ThreadPoolExecutor;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class NativeAdImpl extends AbstractNativeAd implements DialogInterface.OnDismissListener, DialogInterface.OnShowListener, AdxNativeAd.VideoPlayWholeListener, IVideoPlayListener, Parcelable {
    public static final Parcelable.Creator<NativeAdImpl> CREATOR = new a();

    /* renamed from: a, reason: collision with root package name */
    public AdxNativeAd.AdInteractionListener f12472a;
    public AdxNativeAd.VideoPlayListener b;
    public final NativeSourceNew c;
    public int d;
    public final String[] e;
    public boolean f;
    public boolean g;
    public VideoPlayerImp h;
    public com.yfanads.android.adx.service.a i;
    public b j;
    public com.yfanads.android.adx.components.model.a k;
    public com.yfanads.android.adx.components.base.d l;
    public boolean m;
    public com.yfanads.android.adx.download.dialog.b n;
    public boolean o;
    public boolean p;
    public final ConcurrentHashMap q;

    public class a implements Parcelable.Creator<NativeAdImpl> {
        @Override // android.os.Parcelable.Creator
        public final NativeAdImpl createFromParcel(Parcel parcel) {
            return new NativeAdImpl(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final NativeAdImpl[] newArray(int i) {
            return new NativeAdImpl[i];
        }
    }

    public static class b extends AbsCallback<NativeAdImpl> implements LifecycleListener {

        /* renamed from: a, reason: collision with root package name */
        public final SoftReference<Activity> f12473a;

        public b(NativeAdImpl nativeAdImpl, Activity activity) {
            super(nativeAdImpl);
            this.f12473a = new SoftReference<>(activity);
        }

        @Override // com.yfanads.android.lifecycle.LifecycleListener
        public final void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // com.yfanads.android.lifecycle.LifecycleListener
        public final void onActivityDestroyed(Activity activity) {
        }

        @Override // com.yfanads.android.lifecycle.LifecycleListener
        public final void onActivityPaused(Activity activity) {
            com.yfanads.android.adx.utils.a.a("onActivityPaused " + activity + "| " + this.f12473a.get());
            if (this.f12473a.get() == activity) {
                NativeAdImpl nativeAdImpl = get();
                nativeAdImpl.getClass();
                YFLog.high("onActivityPause ");
                com.yfanads.android.adx.components.base.a aVar = a.C1178a.f12452a;
                aVar.getClass();
                com.yfanads.android.adx.utils.a.c("ActionHelper updateStatueBackground");
                Iterator it = aVar.f12451a.values().iterator();
                while (it.hasNext()) {
                    com.yfanads.android.adx.components.base.b bVar = ((com.yfanads.android.adx.components.model.a) it.next()).h;
                    if (bVar != null) {
                        bVar.b(true);
                    }
                }
                a.C1178a.f12452a.getClass();
                com.yfanads.android.adx.components.base.a.b();
                AdxNativeAd.AdInteractionListener adInteractionListener = nativeAdImpl.f12472a;
                if (adInteractionListener != null) {
                    adInteractionListener.onAdHide();
                }
            }
        }

        @Override // com.yfanads.android.lifecycle.LifecycleListener
        public final void onActivityResumed(Activity activity) {
            com.yfanads.android.adx.utils.a.a("onActivityResumed " + activity);
            if (this.f12473a.get() == activity) {
                NativeAdImpl nativeAdImpl = get();
                if (nativeAdImpl.m) {
                    com.yfanads.android.adx.utils.a.a("onActivityResumed isDownloadTipsShow true");
                    a.C1178a.f12452a.a(true);
                    return;
                }
                com.yfanads.android.adx.components.base.a aVar = a.C1178a.f12452a;
                aVar.getClass();
                com.yfanads.android.adx.utils.a.c("ActionHelper updateStatueForeground");
                Iterator it = aVar.f12451a.values().iterator();
                while (it.hasNext()) {
                    com.yfanads.android.adx.components.base.b bVar = ((com.yfanads.android.adx.components.model.a) it.next()).h;
                    if (bVar != null) {
                        bVar.b(false);
                    }
                }
                aVar.a("updateStatueForeground");
                AdxNativeAd.AdInteractionListener adInteractionListener = nativeAdImpl.f12472a;
                if (adInteractionListener != null) {
                    adInteractionListener.onAdShow();
                }
            }
        }

        @Override // com.yfanads.android.lifecycle.AbsLifecycleListener
        public final void onBackToBackground() {
            com.yfanads.android.adx.utils.a.a("Native onBackToBackground and stop action.");
            a.C1178a.f12452a.getClass();
            com.yfanads.android.adx.components.base.a.b();
        }

        @Override // com.yfanads.android.lifecycle.AbsLifecycleListener
        public final void onBackToForeground() {
            com.yfanads.android.adx.utils.a.a("Native onBackToForeground ");
        }
    }

    public NativeAdImpl(NativeSourceNew nativeSourceNew) {
        ThreadPoolExecutor threadPoolExecutor = com.yfanads.android.adx.utils.b.f12509a;
        this.e = new String[12];
        this.f = false;
        this.g = false;
        this.o = false;
        this.p = false;
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        this.q = concurrentHashMap;
        this.c = nativeSourceNew;
        concurrentHashMap.clear();
    }

    public final String[] a(int i, String[] strArr) {
        NativeSourceNew.SldItem sldItem;
        if (i == 1 || i == 24 || i == 22 || i == 23) {
            NativeSourceNew nativeSourceNew = this.c;
            boolean z = nativeSourceNew != null && nativeSourceNew.hasSld();
            if (i != 1) {
                switch (i) {
                    case 22:
                        if (!z) {
                            sldItem = new NativeSourceNew.SldItem("2");
                            break;
                        } else {
                            sldItem = this.c.ad.sld.get("shake");
                            break;
                        }
                    case 23:
                        if (!z) {
                            sldItem = new NativeSourceNew.SldItem("5");
                            break;
                        } else {
                            sldItem = this.c.ad.sld.get("rolling");
                            break;
                        }
                    case 24:
                        if (!z) {
                            sldItem = new NativeSourceNew.SldItem("1");
                            break;
                        } else {
                            sldItem = this.c.ad.sld.get("move");
                            break;
                        }
                    default:
                        sldItem = new NativeSourceNew.SldItem("0");
                        break;
                }
            } else {
                sldItem = z ? this.c.ad.sld.get("click") : new NativeSourceNew.SldItem("0");
            }
            if (strArr != null && strArr.length > 2) {
                if (!TextUtils.isEmpty(getDeepLink())) {
                    strArr[strArr.length - 2] = "1";
                } else if (getInteractionType() == 2) {
                    strArr[strArr.length - 2] = "2";
                }
                if (sldItem != null) {
                    strArr[strArr.length - 1] = sldItem.value;
                }
            }
        }
        return strArr;
    }

    public final void b(final ViewGroup viewGroup) {
        if (viewGroup == null) {
            com.yfanads.android.adx.utils.a.b(" group is null, return.");
            return;
        }
        com.yfanads.android.adx.utils.a.a(" startAdViewTracker.");
        com.yfanads.android.adx.components.base.d dVar = new com.yfanads.android.adx.components.base.d(new com.yfanads.android.adx.components.base.c() { // from class: be0
            @Override // com.yfanads.android.adx.components.base.c
            public final void collectExposureData(long j) {
                NativeAdImpl.this.a(viewGroup, j);
            }
        });
        this.l = dVar;
        dVar.a(viewGroup);
    }

    public final void c(final ViewGroup viewGroup) {
        if (viewGroup != null) {
            try {
                viewGroup.post(new Runnable() { // from class: fe0
                    @Override // java.lang.Runnable
                    public final void run() {
                        NativeAdImpl.this.a(viewGroup);
                    }
                });
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.yfanads.android.adx.core.model.AdxNativeAd
    public final void destroy(com.yfanads.android.adx.service.a aVar) {
        YFLog.debug("nativeAd destroy type:" + aVar);
        if (this.j != null) {
            LifecycleObserver.getInstance().unRegisterLifecycleListener(this.j);
        }
        d.a.f12507a.f12506a.remove(aVar);
        this.q.clear();
        com.yfanads.android.adx.download.dialog.b bVar = this.n;
        if (bVar != null) {
            CustomDialog customDialog = bVar.b;
            if (customDialog != null) {
                try {
                    customDialog.dismissAllowingStateLoss();
                } catch (Exception unused) {
                    com.yfanads.android.adx.utils.a.b("customDialog dismiss");
                }
            }
            this.n = null;
        }
        VideoPlayerImp videoPlayerImp = this.h;
        if (videoPlayerImp != null) {
            videoPlayerImp.release();
            this.h = null;
        }
        com.yfanads.android.adx.components.model.a aVar2 = this.k;
        if (aVar2 != null) {
            a.C1178a.f12452a.a(aVar2);
        }
        com.yfanads.android.adx.components.base.d dVar = this.l;
        if (dVar != null) {
            dVar.b();
        }
    }

    @Override // com.yfanads.android.adx.core.model.AdxNativeAd
    public final String getActionDescription() {
        NativeSourceNew nativeSourceNew = this.c;
        return (nativeSourceNew == null || !nativeSourceNew.hasDownload()) ? "" : this.c.ad.download.actionText;
    }

    @Override // com.yfanads.android.adx.core.model.AdxNativeAd
    public final String getAdDescription() {
        NativeSourceNew nativeSourceNew = this.c;
        return (nativeSourceNew == null || !nativeSourceNew.hasAsset()) ? "" : this.c.ad.asset.getTitle();
    }

    @Override // com.yfanads.android.adx.core.model.AdxNativeAd
    public final String getAdMerchant() {
        NativeSourceNew nativeSourceNew = this.c;
        return (nativeSourceNew == null || !nativeSourceNew.hasAd()) ? "" : this.c.ad.merchant;
    }

    @Override // com.yfanads.android.adx.core.model.AdxNativeAd
    public final String getAdSource() {
        return "";
    }

    @Override // com.yfanads.android.adx.core.model.AdxNativeAd
    public final int getAdSourceLogoUrl(int i) {
        return R.mipmap.ad_log_adx;
    }

    @Override // com.yfanads.android.adx.core.model.AdxNativeAd
    public final String getAppIconUrl() {
        NativeSourceNew nativeSourceNew = this.c;
        return (nativeSourceNew == null || !nativeSourceNew.hasDownload()) ? "" : this.c.ad.download.appIconUrl;
    }

    @Override // com.yfanads.android.adx.core.model.AdxNativeAd
    public final String getAppName() {
        NativeSourceNew nativeSourceNew = this.c;
        return (nativeSourceNew == null || !nativeSourceNew.isAppDownload()) ? "" : this.c.ad.download.appName;
    }

    @Override // com.yfanads.android.adx.core.model.AdxNativeAd
    public final String getAppPackageName() {
        NativeSourceNew nativeSourceNew = this.c;
        return (nativeSourceNew == null || !nativeSourceNew.hasDownload()) ? "" : this.c.ad.download.packageName;
    }

    @Override // com.yfanads.android.adx.core.model.AdxNativeAd
    public final long getAppPackageSize() {
        NativeSourceNew nativeSourceNew = this.c;
        if (nativeSourceNew == null || !nativeSourceNew.hasDownload()) {
            return 0L;
        }
        return this.c.ad.download.fileSize;
    }

    @Override // com.yfanads.android.adx.core.model.AdxNativeAd
    public final String getAppPrivacyUrl() {
        NativeSourceNew nativeSourceNew = this.c;
        return (nativeSourceNew == null || !nativeSourceNew.isAppDownload()) ? "" : this.c.ad.download.privacyUrl;
    }

    @Override // com.yfanads.android.adx.core.model.AdxNativeAd
    public final float getAppScore() {
        return 0.0f;
    }

    @Override // com.yfanads.android.adx.core.model.AdxNativeAd
    public final String getAppVersion() {
        NativeSourceNew nativeSourceNew = this.c;
        return (nativeSourceNew == null || !nativeSourceNew.isAppDownload()) ? "" : this.c.ad.download.appVer;
    }

    @Override // com.yfanads.android.adx.core.model.AdxNativeAd
    public final String getCorporationName() {
        NativeSourceNew nativeSourceNew = this.c;
        return (nativeSourceNew == null || !nativeSourceNew.isAppDownload()) ? "" : this.c.ad.download.developerName;
    }

    @Override // com.yfanads.android.adx.core.model.AdxNativeAd
    public final String getDeepLink() {
        NativeSourceNew nativeSourceNew = this.c;
        return (nativeSourceNew == null || !nativeSourceNew.hasAd()) ? "" : this.c.ad.dplUrl;
    }

    @Override // com.yfanads.android.adx.core.model.AdxNativeAd
    public final int getECPM() {
        NativeSourceNew nativeSourceNew = this.c;
        if (nativeSourceNew == null || !nativeSourceNew.hasAd()) {
            return 0;
        }
        return this.c.ad.price;
    }

    @Override // com.yfanads.android.adx.core.model.AdxNativeAd
    public final void getEndVideoBitmap(final AdxNativeAd.AdEndBitmap adEndBitmap, final int i, final int i2) {
        com.yfanads.android.adx.utils.b.f12509a.submit(new Runnable() { // from class: ud0
            @Override // java.lang.Runnable
            public final void run() {
                NativeAdImpl.this.a(adEndBitmap, i, i2);
            }
        });
    }

    @Override // com.yfanads.android.adx.core.model.AdxNativeAd
    public final AdxImage getEndVideoCoverImage() {
        if (getMaterialType() != 1) {
            return new com.yfanads.android.adx.core.impl.b(0, 0, "");
        }
        NativeSourceNew.Video video = this.c.ad.asset.video;
        return new com.yfanads.android.adx.core.impl.b(video.w, video.h, video.endImgUrl);
    }

    @Override // com.yfanads.android.adx.core.model.AdxNativeAd
    public final List<AdxImage> getImageList() {
        ArrayList arrayList = new ArrayList();
        NativeSourceNew nativeSourceNew = this.c;
        if (nativeSourceNew != null && nativeSourceNew.isImgAsset()) {
            NativeSourceNew.Image image = this.c.ad.asset.image;
            for (String str : image.urls) {
                arrayList.add(new com.yfanads.android.adx.core.impl.b(image.w, image.h, str));
            }
        }
        return arrayList;
    }

    @Override // com.yfanads.android.adx.core.model.AdxNativeAd
    public final int getInteractionType() {
        NativeSourceNew nativeSourceNew = this.c;
        if (nativeSourceNew == null || !nativeSourceNew.hasAd()) {
            return 0;
        }
        int i = this.c.ad.action;
        if (i == 1) {
            return 2;
        }
        return i == 2 ? 1 : 0;
    }

    @Override // com.yfanads.android.adx.core.model.AdxNativeAd
    public final String getIntroductionInfo() {
        return "";
    }

    @Override // com.yfanads.android.adx.core.model.AdxNativeAd
    public final String getIntroductionInfoUrl() {
        NativeSourceNew nativeSourceNew = this.c;
        return (nativeSourceNew == null || !nativeSourceNew.isAppDownload()) ? "" : this.c.ad.download.appInfoUrl;
    }

    @Override // com.yfanads.android.adx.core.model.AdxNativeAd
    public final int getMaterialType() {
        NativeSourceNew nativeSourceNew = this.c;
        if (nativeSourceNew == null) {
            return 0;
        }
        if (nativeSourceNew.isVideoAsset()) {
            return 1;
        }
        return this.c.isImgAsset() ? 2 : 0;
    }

    @Override // com.yfanads.android.adx.core.model.BaseAd
    public final Map<String, Object> getMediaExtraInfo() {
        return null;
    }

    @Override // com.yfanads.android.adx.core.model.AdxNativeAd
    @Deprecated
    public final String getPermissionInfo() {
        return "";
    }

    @Override // com.yfanads.android.adx.core.model.AdxNativeAd
    public final String getPermissionInfoUrl() {
        NativeSourceNew nativeSourceNew = this.c;
        return (nativeSourceNew == null || !nativeSourceNew.isAppDownload()) ? "" : this.c.ad.download.permissionUrl;
    }

    @Override // com.yfanads.android.adx.core.model.AdxNativeAd
    public final String getProductName() {
        NativeSourceNew nativeSourceNew = this.c;
        return (nativeSourceNew == null || !nativeSourceNew.hasDownload()) ? "" : this.c.ad.download.iconTitle;
    }

    @Override // com.yfanads.android.adx.core.model.AdxNativeAd
    public final String getTitle() {
        NativeSourceNew nativeSourceNew = this.c;
        return (nativeSourceNew == null || !nativeSourceNew.hasAsset()) ? "" : this.c.ad.asset.getTitle();
    }

    @Override // com.yfanads.android.adx.core.model.AdxNativeAd
    public final AdxImage getVideoCoverImage() {
        if (getMaterialType() != 1) {
            return new com.yfanads.android.adx.core.impl.b(0, 0, "");
        }
        NativeSourceNew.Video video = this.c.ad.asset.video;
        return new com.yfanads.android.adx.core.impl.b(video.w, video.h, video.imgUrl);
    }

    @Override // com.yfanads.android.adx.core.model.AdxNativeAd
    public final int getVideoDuration() {
        if (getMaterialType() == 1) {
            return this.c.ad.asset.video.duration;
        }
        return 0;
    }

    @Override // com.yfanads.android.adx.core.model.AdxNativeAd
    public final int getVideoHeight() {
        if (getMaterialType() == 1) {
            return this.c.ad.asset.video.h;
        }
        return 0;
    }

    @Override // com.yfanads.android.adx.core.model.AdxNativeAd
    public final int getVideoKeepTime() {
        if (getMaterialType() == 1) {
            return this.c.ad.asset.video.videoKeepTime;
        }
        return 0;
    }

    @Override // com.yfanads.android.adx.core.model.AdxNativeAd
    public final String getVideoUrl() {
        return getMaterialType() == 1 ? this.c.ad.asset.video.url : "";
    }

    @Override // com.yfanads.android.adx.core.impl.AbstractNativeAd, com.yfanads.android.adx.core.model.AdxNativeAd
    @Nullable
    public final View getVideoView(@NonNull Context context, @Nullable AdVideoPlayConfig adVideoPlayConfig) {
        VideoPlayerImp videoPlayerImp;
        if (AdxSDKImpl.get().hasInitFinish()) {
            if (adVideoPlayConfig == null) {
                adVideoPlayConfig = (AdVideoPlayConfig) AdxLoader.get().newInstance(AdVideoPlayConfig.class);
            }
            com.yfanads.android.adx.utils.a.a("getPlayVideo CustomPlayer");
            videoPlayerImp = new VideoPlayerImp(context, getVideoUrl(), !adVideoPlayConfig.isVideoSoundEnable(), this);
            this.h = videoPlayerImp;
        } else {
            videoPlayerImp = null;
        }
        return videoPlayerImp == null ? new View(context) : videoPlayerImp.getView();
    }

    @Override // com.yfanads.android.adx.core.impl.AbstractNativeAd
    public final IPlayVideo getVideoView2(@NonNull Context context, @Nullable AdVideoPlayConfig adVideoPlayConfig) {
        if (!AdxSDKImpl.get().hasInitFinish()) {
            return null;
        }
        if (adVideoPlayConfig == null) {
            adVideoPlayConfig = (AdVideoPlayConfig) AdxLoader.get().newInstance(AdVideoPlayConfig.class);
        }
        com.yfanads.android.adx.utils.a.a("getPlayVideo CustomPlayer");
        VideoPlayerImp videoPlayerImp = new VideoPlayerImp(context, getVideoUrl(), !adVideoPlayConfig.isVideoSoundEnable(), this);
        this.h = videoPlayerImp;
        return videoPlayerImp;
    }

    @Override // com.yfanads.android.adx.core.model.AdxNativeAd
    public final int getVideoWidth() {
        if (getMaterialType() == 1) {
            return this.c.ad.asset.video.w;
        }
        return 0;
    }

    @Override // com.yfanads.android.adx.player.yfplayer.IVideoPlayListener
    public final void onAdClicked(View view) {
    }

    @Override // com.yfanads.android.adx.player.yfplayer.IVideoPlayListener
    public final void onAdShow() {
        AdxNativeAd.AdInteractionListener adInteractionListener = this.f12472a;
        if (adInteractionListener != null) {
            adInteractionListener.onAdShow();
        }
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
    }

    @Override // com.yfanads.android.adx.core.model.AdxNativeAd.VideoPlayListener
    public final void onVideoPlayComplete() {
        reportAdInfo(15, null);
        AdxNativeAd.VideoPlayListener videoPlayListener = this.b;
        if (videoPlayListener != null) {
            videoPlayListener.onVideoPlayComplete();
        }
    }

    @Override // com.yfanads.android.adx.core.model.AdxNativeAd.VideoPlayListener
    public final void onVideoPlayError(int i, int i2) {
        AdxNativeAd.VideoPlayListener videoPlayListener = this.b;
        if (videoPlayListener != null) {
            videoPlayListener.onVideoPlayError(i, i2);
        }
    }

    @Override // com.yfanads.android.adx.core.model.AdxNativeAd.VideoPlayListener
    public final void onVideoPlayStart() {
        reportAdInfo(11, null);
        AdxNativeAd.VideoPlayListener videoPlayListener = this.b;
        if (videoPlayListener != null) {
            videoPlayListener.onVideoPlayStart();
        }
    }

    @Override // com.yfanads.android.adx.core.model.AdxNativeAd.VideoPlayWholeListener, com.yfanads.android.adx.player.yfplayer.IVideoPlayListener
    public final void onVideoProgress(int i) {
        if (i == 25) {
            reportAdInfo(12, null);
        } else if (i == 50) {
            reportAdInfo(13, null);
        } else {
            if (i != 75) {
                return;
            }
            reportAdInfo(14, null);
        }
    }

    @Override // com.yfanads.android.adx.core.model.AdxNativeAd
    public final void reStartInteraction() {
        this.g = false;
        if (this.i == com.yfanads.android.adx.service.a.REWARD) {
            this.m = false;
            a.C1178a.f12452a.a(false);
        }
        com.yfanads.android.adx.utils.a.c("reStartTwistOrShake ".concat("reStartInteraction"));
        int i = this.d;
        if (i == 2 || i == 1) {
            a.C1178a.f12452a.a();
        }
    }

    @Override // com.yfanads.android.adx.core.model.AdxNativeAd
    public final void registerViewForInteraction(Activity activity, com.yfanads.android.adx.service.a aVar, ViewGroup viewGroup, Map<View, Integer> map, AdxNativeAd.InteractionConf interactionConf, AdxNativeAd.AdInteractionListener adInteractionListener) {
        this.p = interactionConf.isLpaa;
        this.f12472a = adInteractionListener;
        this.i = aVar;
        if (this.c == null) {
            com.yfanads.android.adx.utils.a.b(" nativeSource is null, return.");
        } else if (viewGroup == null) {
            com.yfanads.android.adx.utils.a.b(" group is null, return.");
        } else {
            this.g = false;
            c(viewGroup);
            StringBuilder sb = new StringBuilder("AdxNativeAds registerViewForInteraction ");
            sb.append(hashCode());
            sb.append("|size:");
            sb.append(map != null ? map.size() : 0);
            YFLog.high(sb.toString());
            if (map != null && !map.isEmpty()) {
                for (View view : map.keySet()) {
                    Integer num = map.get(view);
                    if (num != null) {
                        YFLog.debug("AdxNativeAds registerViewForInteraction view:" + view + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + num + "|sdd:" + interactionConf.showDownloadDialog);
                        switch (num.intValue()) {
                            case 1:
                            case 2:
                                a(activity, viewGroup, view, num, interactionConf, a(interactionConf.showDownloadDialog, 0));
                                break;
                            case 3:
                                a(activity, viewGroup, false, interactionConf.showDeepLinkDialog, view, num, interactionConf, a(interactionConf.showDownloadDialog, 0));
                                break;
                            case 4:
                                a(activity, view, interactionConf.showDeepLinkDialog, a(interactionConf.showDownloadDialog, 0), viewGroup, interactionConf.npd, interactionConf.npdw);
                                break;
                            case 5:
                                a(activity, view, interactionConf.showDeepLinkDialog, a(interactionConf.showDownloadDialog, 0, 1), viewGroup, interactionConf.npd, interactionConf.npdw);
                                break;
                            case 6:
                                a(activity, viewGroup, true, interactionConf.showDeepLinkDialog, view, num, interactionConf, a(interactionConf.showDownloadDialog, 0, 1));
                                break;
                        }
                    }
                }
                ScreenUtil.isFullScreen(activity);
            }
            b(viewGroup);
            a(activity, viewGroup, map, interactionConf);
        }
        this.j = new b(this, activity);
        LifecycleObserver.getInstance().registerLifecycleListener(this.j);
    }

    @Override // com.yfanads.android.adx.core.model.AdxNativeAd
    public final void reportAdInfo(int i, String[] strArr) {
        String[] strArr2;
        try {
            YFLog.high("reportAdInfo " + i);
            if (this.q.get(Integer.valueOf(i)) != null && Boolean.TRUE.equals(this.q.get(Integer.valueOf(i)))) {
                YFLog.debug("reportAdInfo hasReport, return");
                return;
            }
            long currentTimeMillis = System.currentTimeMillis();
            String valueOf = String.valueOf(currentTimeMillis);
            a(7, valueOf);
            a(8, String.valueOf(currentTimeMillis / 1000));
            a(9, valueOf);
            a(10, valueOf);
            a(11, c.a.f12505a.q);
            LoadManager loadManager = AdxSDK.getLoadManager();
            String[] a2 = a(i);
            String[] strArr3 = com.yfanads.android.adx.utils.b.c;
            String[] strArr4 = this.e;
            if (i != 0) {
                if (i != 1) {
                    if (i != 10) {
                        switch (i) {
                            case 22:
                                strArr2 = com.yfanads.android.adx.utils.b.f;
                                break;
                            case 23:
                                strArr2 = com.yfanads.android.adx.utils.b.g;
                                break;
                            case 24:
                                break;
                            default:
                                strArr2 = null;
                                break;
                        }
                    } else {
                        strArr2 = com.yfanads.android.adx.utils.b.h;
                    }
                }
                strArr2 = com.yfanads.android.adx.utils.b.e;
            } else {
                strArr2 = com.yfanads.android.adx.utils.b.d;
            }
            loadManager.reportAdInfo(a2, strArr3, strArr4, strArr2, a(i, strArr));
            this.q.put(Integer.valueOf(i), Boolean.TRUE);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.yfanads.android.adx.core.model.AdxNativeAd
    public final void setAdsListener(com.yfanads.android.adx.service.a aVar, AdxNativeAd.AdInteractionListener2 adInteractionListener2) {
        com.yfanads.android.adx.utils.a.a("setAdsListener ");
        d.a.f12507a.f12506a.put(aVar, adInteractionListener2);
    }

    @Override // com.yfanads.android.adx.core.model.AdxNativeAd
    public final void setBidEcpm(long j, long j2) {
    }

    @Override // com.yfanads.android.adx.core.model.AdxNativeAd
    public final void setVideoPlayListener(AdxNativeAd.VideoPlayListener videoPlayListener) {
        this.b = videoPlayListener;
    }

    @Override // com.yfanads.android.adx.core.model.AdxNativeAd
    public final void showFullScreenVideoAd(Activity activity, AdVideoPlayConfig adVideoPlayConfig, TemplateConf templateConf, FeedCom feedCom) {
        Intent intent = new Intent();
        intent.putExtra("templateConf", templateConf);
        intent.putExtra("nativeAds", this);
        intent.putExtra("feedCom", feedCom);
        if (activity == null) {
            com.yfanads.android.adx.utils.a.b("navigation intent is null, return.");
        } else {
            intent.setClassName(activity, "com.yfanads.android.adx.components.fullscreen.AdxFullScreenVideoActivity");
            activity.startActivity(intent);
        }
        activity.overridePendingTransition(0, 0);
    }

    @Override // com.yfanads.android.adx.core.model.AdxNativeAd
    public final void showRewardVideoAd(Activity activity, AdVideoPlayConfig adVideoPlayConfig, TemplateConf templateConf, Map<String, Object> map, FeedCom feedCom) {
        Intent intent = new Intent();
        intent.putExtra("templateConf", templateConf);
        intent.putExtra("nativeAds", this);
        intent.putExtra("feedCom", feedCom);
        if (map != null) {
            intent.putExtra("data", new SerializableMap(map));
        }
        if (activity == null) {
            com.yfanads.android.adx.utils.a.b("navigation intent is null, return.");
        } else {
            intent.setClassName(activity, "com.yfanads.android.adx.components.rewardvideo.AdxRewardVideoActivity");
            activity.startActivity(intent);
        }
        activity.overridePendingTransition(0, 0);
    }

    @Override // com.yfanads.android.adx.core.model.AdxNativeAd
    public final void stopInteraction() {
        this.g = true;
        if (this.i == com.yfanads.android.adx.service.a.REWARD) {
            this.m = true;
            a.C1178a.f12452a.a(true);
        }
        int i = this.d;
        if (i == 2 || i == 1) {
            a.C1178a.f12452a.getClass();
            com.yfanads.android.adx.components.base.a.b();
        }
    }

    @Override // com.yfanads.android.adx.core.model.AdxNativeAd
    public final void traceData(TemplateConf templateConf, FeedCom feedCom, boolean z) {
        if (this.c != null) {
            new RouterMgr().routerWebView(com.yfanads.android.adx.service.d.b, new AdxFeedBean(this.c, templateConf, z), feedCom);
        }
    }

    @Override // com.yfanads.android.adx.core.model.AdxNativeAd
    public final void unRegisterViewAction() {
        int i = this.d;
        if (i == 2 || i == 1) {
            a.C1178a.f12452a.a(this.k);
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.c, i);
        parcel.writeInt(this.d);
    }

    public final void c() {
        DyInstallReceiver dyInstallReceiver = DyInstallReceiver.getInstance();
        dyInstallReceiver.setReportCallListener(new xd0(this));
        Context context = com.yfanads.android.adx.service.d.b;
        if (com.yfanads.android.adx.service.d.b() != null && com.yfanads.android.adx.service.d.b().canCloseAppReceiver()) {
            dyInstallReceiver.unregisterInstallReceiver(context);
        } else {
            dyInstallReceiver.registerToApp(context);
        }
    }

    public final void b() {
        this.m = false;
        com.yfanads.android.adx.utils.a.a("onDownloadTipsDismiss  " + this.g);
        com.yfanads.android.adx.components.base.a aVar = a.C1178a.f12452a;
        aVar.a(false);
        if (!this.g) {
            com.yfanads.android.adx.utils.a.c("reStartTwistOrShake ".concat("onBackToForeground"));
            int i = this.d;
            if (i == 2 || i == 1) {
                aVar.a();
            }
        }
        AdxNativeAd.AdInteractionListener adInteractionListener = this.f12472a;
        if (adInteractionListener != null) {
            adInteractionListener.onDownloadTipsDismiss();
        }
    }

    public static class c extends AbsCallback<NativeAdImpl> implements b.a {

        /* renamed from: a, reason: collision with root package name */
        public final SoftReference<Activity> f12474a;
        public final boolean b;
        public final boolean c;

        public c(NativeAdImpl nativeAdImpl, Activity activity, boolean z, boolean z2) {
            super(nativeAdImpl);
            this.f12474a = new SoftReference<>(activity);
            this.b = z;
            this.c = z2;
        }

        public final void a(int i, int i2, String... strArr) {
            if (get() != null) {
                NativeAdImpl nativeAdImpl = get();
                nativeAdImpl.getClass();
                if (i == 1) {
                    if (i2 == 0) {
                        throw null;
                    }
                    int i3 = i2 - 1;
                    if (i3 == 0) {
                        nativeAdImpl.reportAdInfo(8, null);
                        return;
                    }
                    if (i3 == 1) {
                        nativeAdImpl.reportAdInfo(20, null);
                        return;
                    }
                    if (i3 == 2) {
                        nativeAdImpl.reportAdInfo(21, null);
                    } else if (i3 == 3) {
                        nativeAdImpl.reportAdInfo(9, null);
                    } else {
                        if (i3 != 4) {
                            return;
                        }
                        nativeAdImpl.reportAdInfo(10, strArr);
                    }
                }
            }
        }

        public final void a(boolean z, boolean... zArr) {
            int i;
            if (get() != null) {
                NativeAdImpl nativeAdImpl = get();
                boolean z2 = this.b;
                boolean z3 = this.c;
                nativeAdImpl.getClass();
                int length = zArr.length;
                AdxNativeAd.AdInteractionListener adInteractionListener = nativeAdImpl.f12472a;
                boolean z4 = false;
                boolean z5 = length > 0 && zArr[0];
                boolean z6 = length > 1 && zArr[1];
                if (length > 2 && zArr[2]) {
                    z4 = true;
                }
                com.yfanads.android.adx.utils.a.c("handleSuccess start=" + z + " , isDirectDownload=" + z5 + ", isClick= " + z3 + ", isDpCancel= " + z6 + ", isBlocked= " + z4);
                nativeAdImpl.f = z;
                if (z && adInteractionListener != null) {
                    if (z3) {
                        adInteractionListener.onAdClickedSuccess(z2, z5, z4);
                    } else {
                        adInteractionListener.onAdShakeSuccess(z2, z5, z4);
                    }
                }
                if (nativeAdImpl.f && ((i = nativeAdImpl.d) == 2 || i == 1)) {
                    a.C1178a.f12452a.getClass();
                    com.yfanads.android.adx.components.base.a.b();
                }
                if (z6 && !z3 && adInteractionListener != null) {
                    adInteractionListener.onAdShakeCancel();
                }
                com.yfanads.android.adx.utils.a.c("handleSuccess end navigation =" + nativeAdImpl.f);
            }
        }
    }

    public NativeAdImpl(Parcel parcel) {
        ThreadPoolExecutor threadPoolExecutor = com.yfanads.android.adx.utils.b.f12509a;
        this.e = new String[12];
        this.f = false;
        this.g = false;
        this.o = false;
        this.p = false;
        this.q = new ConcurrentHashMap();
        this.c = (NativeSourceNew) parcel.readParcelable(NativeSourceNew.class.getClassLoader());
        this.d = parcel.readInt();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final AdxNativeAd.AdEndBitmap adEndBitmap, final int i, final int i2) {
        try {
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            mediaMetadataRetriever.setDataSource(getVideoUrl(), new HashMap());
            final Bitmap frameAtTime = mediaMetadataRetriever.getFrameAtTime((getVideoDuration() * 1000000) + 1, 3);
            mediaMetadataRetriever.release();
            if (frameAtTime != null && adEndBitmap != null) {
                com.yfanads.android.adx.utils.b.b.post(new Runnable() { // from class: ae0
                    @Override // java.lang.Runnable
                    public final void run() {
                        NativeAdImpl.a(AdxNativeAd.AdEndBitmap.this, frameAtTime, i, i2);
                    }
                });
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void a(AdxNativeAd.AdEndBitmap adEndBitmap, Bitmap bitmap, int i, int i2) {
        Bitmap createScaledBitmap;
        ThreadPoolExecutor threadPoolExecutor = com.yfanads.android.adx.utils.b.f12509a;
        if (i != 0 && i2 != 0 && (createScaledBitmap = Bitmap.createScaledBitmap(bitmap, i, i2, true)) != null) {
            if (!bitmap.isRecycled()) {
                bitmap.recycle();
            }
            bitmap = createScaledBitmap;
        }
        adEndBitmap.onGetData(bitmap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(ViewGroup viewGroup, long j) {
        com.yfanads.android.adx.utils.a.a(" callExposureData start.");
        if (viewGroup == null) {
            YFLog.error("callExposureData group is null, return.");
            return;
        }
        YFLog.high("callExposureData " + j);
        int[] iArr = new int[2];
        viewGroup.getLocationOnScreen(iArr);
        a(5, String.valueOf(iArr[0]));
        a(6, String.valueOf(iArr[1]));
        String[] a2 = a(0);
        if (a2 != null && a2.length != 0) {
            this.o = true;
            float currentTimeMillis = System.currentTimeMillis();
            ThreadPoolExecutor threadPoolExecutor = com.yfanads.android.adx.utils.b.f12509a;
            long currentTimeMillis2 = System.currentTimeMillis();
            String valueOf = String.valueOf(currentTimeMillis2);
            String valueOf2 = String.valueOf(currentTimeMillis2 / 1000);
            int i = (int) (currentTimeMillis2 - currentTimeMillis);
            if (i < 100) {
                i = new Random().nextInt(81) + 100;
            }
            reportAdInfo(0, new String[]{valueOf, valueOf2, String.valueOf(i), "100"});
            AdxNativeAd.AdInteractionListener adInteractionListener = this.f12472a;
            if (adInteractionListener != null) {
                adInteractionListener.onExposure(true);
            }
        } else {
            AdxNativeAd.AdInteractionListener adInteractionListener2 = this.f12472a;
            if (adInteractionListener2 != null) {
                adInteractionListener2.onExposure(false);
            }
        }
        com.yfanads.android.adx.components.base.d dVar = this.l;
        if (dVar != null) {
            dVar.b();
        }
    }

    public final void a(int i, String str) {
        String[] strArr = this.e;
        if (i < strArr.length) {
            strArr[i] = String.valueOf(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(ViewGroup viewGroup) {
        com.yfanads.android.adx.service.c cVar = c.a.f12505a;
        int width = viewGroup.getWidth();
        int height = viewGroup.getHeight();
        a(0, String.valueOf(width));
        a(1, String.valueOf(height));
        a(2, String.valueOf(cVar.f));
        a(3, String.valueOf(ScreenUtil.px2dip(viewGroup.getContext(), width)));
        a(4, String.valueOf(ScreenUtil.px2dip(viewGroup.getContext(), height)));
        int[] iArr = new int[2];
        viewGroup.getLocationOnScreen(iArr);
        a(5, String.valueOf(iArr[0]));
        a(6, String.valueOf(iArr[1]));
    }

    public static boolean a(int i, int... iArr) {
        for (int i2 : iArr) {
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }

    public final void a(final Activity activity, final ViewGroup viewGroup, final Map<View, Integer> map, final AdxNativeAd.InteractionConf interactionConf) {
        if (interactionConf.auto) {
            final Context applicationContext = activity.getApplicationContext();
            com.yfanads.android.adx.utils.b.b.postDelayed(new Runnable() { // from class: zd0
                @Override // java.lang.Runnable
                public final void run() {
                    NativeAdImpl.this.a(applicationContext, viewGroup, map, activity, interactionConf);
                }
            }, 1000L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:37:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x01d6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(android.content.Context r31, android.view.ViewGroup r32, java.util.Map r33, android.app.Activity r34, com.yfanads.android.adx.core.model.AdxNativeAd.InteractionConf r35) {
        /*
            Method dump skipped, instructions count: 474
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yfanads.android.adx.core.impl.NativeAdImpl.a(android.content.Context, android.view.ViewGroup, java.util.Map, android.app.Activity, com.yfanads.android.adx.core.model.AdxNativeAd$InteractionConf):void");
    }

    public final void a(final Activity activity, ViewGroup viewGroup, final View view, Integer num, final AdxNativeAd.InteractionConf interactionConf, final boolean z) {
        this.d = num.intValue();
        com.yfanads.android.adx.components.model.a aVar = new com.yfanads.android.adx.components.model.a(viewGroup, num.intValue(), this.i, interactionConf.isd, interactionConf.istvp, interactionConf.isActionOne, new a.InterfaceC1180a() { // from class: ce0
            @Override // com.yfanads.android.adx.interact.a.InterfaceC1180a
            public final void a(int i, String[] strArr) {
                NativeAdImpl.this.a(activity, view, interactionConf, z, i, strArr);
            }
        });
        this.k = aVar;
        com.yfanads.android.adx.components.base.a aVar2 = a.C1178a.f12452a;
        com.yfanads.android.adx.service.a aVar3 = this.i;
        aVar2.getClass();
        com.yfanads.android.adx.components.base.b bVar = new com.yfanads.android.adx.components.base.b(aVar2, aVar3);
        bVar.a(aVar.f12462a);
        aVar.h = bVar;
        aVar2.f12451a.put(Integer.valueOf(aVar.f12462a.hashCode()), aVar);
        com.yfanads.android.adx.utils.a.c("ActionHelper registerViewAction ");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Activity activity, View view, AdxNativeAd.InteractionConf interactionConf, boolean z, int i, String[] strArr) {
        reportAdInfo(i == 1 ? 22 : 23, strArr);
        a(activity, false, interactionConf.showDeepLinkDialog, z, false, interactionConf.npd, interactionConf.npdw);
    }

    public final void a(final Activity activity, final ViewGroup viewGroup, boolean z, final boolean z2, final View view, Integer num, final AdxNativeAd.InteractionConf interactionConf, final boolean z3) {
        this.d = num.intValue();
        viewGroup.getTop();
        viewGroup.getLeft();
        com.yfanads.android.adx.interact.c cVar = new com.yfanads.android.adx.interact.c();
        cVar.g = new c.a() { // from class: vd0
            @Override // com.yfanads.android.adx.interact.c.a
            public final void a(String[] strArr, String[] strArr2) {
                NativeAdImpl.this.a(viewGroup, activity, view, interactionConf, z3, strArr, strArr2);
            }
        };
        view.setOnTouchListener(cVar);
        if (z) {
            view.setOnClickListener(new View.OnClickListener() { // from class: wd0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    NativeAdImpl.this.a(viewGroup, activity, view, z2, z3, interactionConf, view2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(ViewGroup viewGroup, Activity activity, View view, AdxNativeAd.InteractionConf interactionConf, boolean z, String[] strArr, String[] strArr2) {
        if (com.yfanads.android.adx.utils.b.b()) {
            com.yfanads.android.adx.utils.a.a("NativeAdImpl onSlideAction = " + Arrays.toString(strArr) + " , " + Arrays.toString(strArr2) + " , " + Arrays.toString(this.e));
            reportAdInfo(24, com.yfanads.android.adx.utils.b.a(strArr, strArr2, viewGroup));
            a(activity, false, interactionConf.showDeepLinkDialog, z, true, interactionConf.npd, interactionConf.npdw);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(ViewGroup viewGroup, Activity activity, View view, boolean z, boolean z2, AdxNativeAd.InteractionConf interactionConf, View view2) {
        if (com.yfanads.android.adx.utils.b.b()) {
            if (!this.o) {
                this.o = true;
                float currentTimeMillis = System.currentTimeMillis();
                long currentTimeMillis2 = System.currentTimeMillis();
                String valueOf = String.valueOf(currentTimeMillis2);
                String valueOf2 = String.valueOf(currentTimeMillis2 / 1000);
                int i = (int) (currentTimeMillis2 - currentTimeMillis);
                if (i < 100) {
                    i = new Random().nextInt(81) + 100;
                }
                reportAdInfo(0, new String[]{valueOf, valueOf2, String.valueOf(i), "100"});
            }
            reportAdInfo(1, com.yfanads.android.adx.utils.b.a(new String[8], new String[8], viewGroup));
            a(activity, false, z, z2, true, interactionConf.npd, interactionConf.npdw);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:77:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(android.app.Activity r17, final boolean r18, boolean r19, boolean r20, boolean r21, java.lang.String r22, java.lang.String r23) {
        /*
            Method dump skipped, instructions count: 623
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yfanads.android.adx.core.impl.NativeAdImpl.a(android.app.Activity, boolean, boolean, boolean, boolean, java.lang.String, java.lang.String):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(boolean z, AdxNativeAd.AdInteractionListener adInteractionListener) {
        this.f12472a.onHandleClick(z);
    }

    public static boolean a(NativeAdImpl nativeAdImpl, boolean z, Activity activity) {
        if (nativeAdImpl.c != null && activity != null) {
            return nativeAdImpl.a(z, activity);
        }
        com.yfanads.android.adx.utils.a.b("Download parameter is empty or activity is null, return.");
        return false;
    }

    public final boolean a(boolean z, Activity activity) {
        String str;
        StringBuilder sb = new StringBuilder("startRealDownload ");
        NativeSourceNew nativeSourceNew = this.c;
        if (nativeSourceNew != null && nativeSourceNew.hasAd()) {
            if (this.c.isAppDownload()) {
                str = this.c.ad.download.Url;
            } else {
                str = this.c.ad.landingUrl;
            }
        } else {
            str = "";
        }
        sb.append(str);
        com.yfanads.android.adx.utils.a.a(sb.toString());
        if (z) {
            NativeSourceNew nativeSourceNew2 = this.c;
            if (nativeSourceNew2 != null && nativeSourceNew2.isAppDownload()) {
                NativeSourceNew.Download download = this.c.ad.download;
                String str2 = download.Url;
                String str3 = download.appIconUrl;
                String str4 = download.appName;
                long j = download.fileSize;
                String b2 = com.yfanads.android.adx.utils.b.b(str2);
                if (TextUtils.isEmpty(str2)) {
                    return false;
                }
                c();
                if (com.yfanads.android.adx.utils.b.a(2, str2)) {
                    com.yfanads.android.adx.utils.a.a("APK already exists");
                    reportAdInfo(5, null);
                    com.yfanads.android.adx.utils.b.c(b2);
                    AdxNativeAd.AdInteractionListener adInteractionListener = this.f12472a;
                    if (adInteractionListener != null) {
                        adInteractionListener.onDownloadTipsDismiss();
                    }
                } else {
                    com.yfanads.android.adx.utils.a.a("APK not downloaded or not completed");
                    reportAdInfo(3, null);
                    ConcurrentHashMap concurrentHashMap = DownloaderMgr.b;
                    DownloaderMgr.b.f12483a.a(str2, str3, str4, j, new f(this, b2));
                }
                return true;
            }
            com.yfanads.android.adx.utils.a.b("startDownload error, it's not app download.");
            return false;
        }
        return a(activity);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public final void a(final Activity activity, final View view, final boolean z, final boolean z2, final ViewGroup viewGroup, final String str, final String str2) {
        final String[] strArr = new String[8];
        final String[] strArr2 = new String[8];
        final float[] fArr = new float[1];
        final float[] fArr2 = new float[1];
        final long[] jArr = new long[1];
        view.setOnTouchListener(new View.OnTouchListener() { // from class: ee0
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                boolean a2;
                a2 = NativeAdImpl.this.a(fArr, fArr2, jArr, strArr, view, activity, strArr2, viewGroup, z, z2, str, str2, view2, motionEvent);
                return a2;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(float[] fArr, float[] fArr2, long[] jArr, String[] strArr, View view, Activity activity, String[] strArr2, ViewGroup viewGroup, boolean z, boolean z2, String str, String str2, View view2, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            fArr[0] = motionEvent.getX();
            fArr2[0] = motionEvent.getY();
            jArr[0] = System.currentTimeMillis();
            strArr[0] = String.valueOf(System.currentTimeMillis());
            strArr[1] = String.valueOf(System.currentTimeMillis());
            strArr[2] = String.valueOf((int) (fArr[0] + view.getTop()));
            strArr[3] = String.valueOf((int) (fArr2[0] + view.getLeft()));
            strArr[4] = String.valueOf((int) fArr[0]);
            strArr[5] = String.valueOf((int) fArr2[0]);
            strArr[6] = String.valueOf(ScreenUtil.px2dip(activity, fArr[0]));
            strArr[7] = String.valueOf(ScreenUtil.px2dip(activity, fArr2[0]));
        } else if (action == 1) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            strArr2[0] = String.valueOf(System.currentTimeMillis());
            strArr2[1] = String.valueOf(System.currentTimeMillis());
            strArr2[2] = String.valueOf((int) (view.getTop() + x));
            strArr2[3] = String.valueOf((int) (view.getLeft() + y));
            strArr2[4] = String.valueOf((int) x);
            strArr2[5] = String.valueOf((int) y);
            strArr2[6] = String.valueOf(ScreenUtil.px2dip(activity, x));
            strArr2[7] = String.valueOf(ScreenUtil.px2dip(activity, y));
            long currentTimeMillis = System.currentTimeMillis();
            float abs = Math.abs(x - fArr[0]);
            float abs2 = Math.abs(y - fArr2[0]);
            long j = currentTimeMillis - jArr[0];
            if (abs < 5.0f && abs2 < 5.0f && j < 200) {
                if (!com.yfanads.android.adx.utils.b.b()) {
                    YFLog.debug("is double click, return.");
                    return true;
                }
                com.yfanads.android.adx.utils.a.a("onClick = " + Arrays.toString(strArr) + " , " + Arrays.toString(strArr2) + " , " + Arrays.toString(this.e));
                if (!this.o) {
                    this.o = true;
                    float currentTimeMillis2 = System.currentTimeMillis();
                    long currentTimeMillis3 = System.currentTimeMillis();
                    String valueOf = String.valueOf(currentTimeMillis3);
                    String valueOf2 = String.valueOf(currentTimeMillis3 / 1000);
                    int i = (int) (currentTimeMillis3 - currentTimeMillis2);
                    if (i < 100) {
                        i = new Random().nextInt(81) + 100;
                    }
                    reportAdInfo(0, new String[]{valueOf, valueOf2, String.valueOf(i), "100"});
                }
                reportAdInfo(1, com.yfanads.android.adx.utils.b.a(strArr, strArr2, viewGroup));
                a(activity, false, z, z2, true, str, str2);
            } else {
                com.yfanads.android.adx.utils.a.a("onSlide " + abs + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + abs2 + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + j + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + view);
            }
        }
        return true;
    }

    public final boolean a() {
        NativeSourceNew nativeSourceNew = this.c;
        return nativeSourceNew != null && nativeSourceNew.hasMonitor();
    }

    public final String[] a(int i) {
        String[] strArr = new String[0];
        switch (i) {
            case 0:
                return a() ? this.c.getMonitor().exposureUrls : strArr;
            case 1:
            case 22:
            case 23:
            case 24:
                return a() ? this.c.getMonitor().clickUrls : strArr;
            case 2:
            case 7:
            case 16:
            case 17:
            default:
                return strArr;
            case 3:
                return a() ? this.c.getMonitor().downloadStartUrls : strArr;
            case 4:
                return a() ? this.c.getMonitor().downloadSuccessUrls : strArr;
            case 5:
                return a() ? this.c.getMonitor().installStartUrls : strArr;
            case 6:
                return a() ? this.c.getMonitor().installSuccessUrls : strArr;
            case 8:
                return a() ? this.c.getMonitor().dplturls : strArr;
            case 9:
                return a() ? this.c.getMonitor().dplsurls : strArr;
            case 10:
                return a() ? this.c.getMonitor().dplFailedUrls : strArr;
            case 11:
                return a() ? this.c.getMonitor().playStartUrls : strArr;
            case 12:
                return a() ? this.c.getMonitor().playOneQuarterUrls : strArr;
            case 13:
                return a() ? this.c.getMonitor().playOneHalfUrls : strArr;
            case 14:
                return a() ? this.c.getMonitor().playThreeQuarterUrls : strArr;
            case 15:
                return a() ? this.c.getMonitor().playEndUrls : strArr;
            case 18:
                return a() ? this.c.getMonitor().playCloseUrls : strArr;
            case 19:
                return a() ? this.c.getMonitor().winUrls : strArr;
            case 20:
                return a() ? this.c.getMonitor().dplInstalledUrls : strArr;
            case 21:
                return a() ? this.c.getMonitor().dplUnInstalledUrls : strArr;
        }
    }

    public final boolean a(Activity activity) {
        if (Util.isActivityDestroyed(activity)) {
            com.yfanads.android.adx.utils.a.b("startDownload dialog, but isActivityDestroyed, return.");
            return false;
        }
        Bundle bundle = new Bundle();
        bundle.putParcelable("nativeSource", this.c);
        com.yfanads.android.adx.download.dialog.b bVar = new com.yfanads.android.adx.download.dialog.b(new xd0(this));
        this.n = bVar;
        bVar.a(activity, bundle, new b.InterfaceC1179b() { // from class: yd0
            @Override // com.yfanads.android.adx.download.dialog.b.InterfaceC1179b
            public final void onDismiss() {
                NativeAdImpl.this.b();
            }
        });
        c();
        this.m = true;
        AdxNativeAd.AdInteractionListener adInteractionListener = this.f12472a;
        if (adInteractionListener != null) {
            adInteractionListener.onDownloadTipsShow();
        }
        return true;
    }

    public final void a(int[] iArr) {
        if (iArr == null) {
            return;
        }
        for (int i : iArr) {
            reportAdInfo(i, null);
        }
    }
}
