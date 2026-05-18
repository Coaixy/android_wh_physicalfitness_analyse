package com.tianmu.ad.bean;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.tianmu.ad.NativeAd;
import com.tianmu.ad.listener.NativeVideoAdListener;
import com.tianmu.ad.listener.VideoListener;
import com.tianmu.ad.model.ITianmuNativeVideoAd;
import com.tianmu.biz.bean.AdType;
import com.tianmu.biz.listener.IViewLifecycleCallbacks;
import com.tianmu.biz.utils.h1;
import com.tianmu.c.b.b.b;
import com.tianmu.c.b.c.a;
import com.tianmu.c.j.i;
import com.tianmu.c.j.l;
import com.tianmu.c.o.c;
import com.tianmu.c.p.v;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class NativeAdInfo extends b implements com.tianmu.c.k.b, a, com.tianmu.biz.listener.b {
    private IViewLifecycleCallbacks A;
    private AppInfo B;
    private boolean C;
    private NativeAd x;
    private ViewGroup y;
    private com.tianmu.c.k.a z;

    public NativeAdInfo(@NonNull NativeAd nativeAd, @NonNull Context context, c cVar) {
        super(cVar);
        this.C = false;
        this.x = nativeAd;
    }

    private void f() {
        boolean z;
        int i;
        String str;
        double d;
        try {
            if (getAdData() != null) {
                z = getAdData().h0();
                str = getAdData().R();
                i = getAdData().K();
                d = getAdData().S();
            } else {
                z = false;
                i = 0;
                str = "";
                d = 0.0d;
            }
            NativeAd nativeAd = this.x;
            v.a().a(nativeAd != null ? nativeAd.getPosId() : "", getKey(), AdType.TYPE_FLOW, 2, this.y, z, i, str, d, this);
        } catch (Exception unused) {
        }
    }

    @Override // com.tianmu.biz.listener.ILifecycleMonitor
    public void addLifecycleMonitor(IViewLifecycleCallbacks iViewLifecycleCallbacks) {
        this.A = iViewLifecycleCallbacks;
    }

    public String getAdTarget() {
        return getAdData() == null ? "" : getAdData().h();
    }

    public AppInfo getAppInfo() {
        return this.B;
    }

    public String getDesc() {
        return getAdData() == null ? "" : getAdData().getDesc();
    }

    public String getImageUrl() {
        return (getAdData() == null || getAdData().getImageUrl() == null) ? "" : getAdData().getImageUrl();
    }

    public List<String> getImageUrls() {
        if (getAdData() == null) {
            return null;
        }
        return getAdData().getImageUrlList();
    }

    public View getMediaView(ViewGroup viewGroup) {
        h1.a(viewGroup, new View[0]);
        if (isVideo()) {
            return ((i) getAdData()).getAdView(viewGroup.getContext(), this.e, this.f);
        }
        return null;
    }

    @Override // com.tianmu.c.b.b.b
    public int getRenderType() {
        return 2;
    }

    public String getTitle() {
        return getAdData() == null ? "" : getAdData().getTitle();
    }

    @Override // com.tianmu.biz.listener.IAdSListener
    public boolean isAdClick() {
        if (this.C || getAdInfoStatus() == null) {
            return true;
        }
        return getAdInfoStatus().a();
    }

    @Override // com.tianmu.biz.listener.IAdSListener
    public boolean isAdSkipOrClose() {
        if (this.C || getAdInfoStatus() == null) {
            return true;
        }
        return getAdInfoStatus().b();
    }

    public boolean isDownload() {
        return (getAdData() == null || !getAdData().a0() || getAppInfo() == null) ? false : true;
    }

    public boolean isVideo() {
        return getAdData() != null && (getAdData() instanceof ITianmuNativeVideoAd) && getAdData().isVideo();
    }

    public void onAdContainerClick(List<View> list) {
        if (list == null || list.size() <= 0) {
            return;
        }
        for (int i = 0; i < list.size(); i++) {
            list.get(i).setOnClickListener(new com.tianmu.biz.listener.a(this) { // from class: com.tianmu.ad.bean.NativeAdInfo.2
                final NativeAdInfo d;

                {
                    this.d = this;
                }

                @Override // com.tianmu.biz.listener.a
                public void onSingleClick(View view) {
                    if (this.d.getAdInfoStatus() != null) {
                        this.d.getAdInfoStatus().a(true);
                    }
                    if (this.d.x != null) {
                        this.d.x.onAdClick(view, this.d, 0);
                    }
                }
            });
        }
    }

    @Override // com.tianmu.ad.model.IInteractionListener
    public void onInteract(int i, Map<Object, Object> map) {
        if (this.C) {
            return;
        }
        if (getAdInfoStatus() != null) {
            getAdInfoStatus().a(true);
        }
        NativeAd nativeAd = this.x;
        if (nativeAd != null) {
            nativeAd.onAdClick(this.y, this, i, map);
        }
    }

    public void onVideoCache(ITianmuNativeVideoAd iTianmuNativeVideoAd) {
    }

    @Override // com.tianmu.c.b.c.a
    public void onVideoCoverLoadError() {
    }

    @Override // com.tianmu.c.b.c.a
    public void onVideoCoverLoadSuccess() {
    }

    @Override // com.tianmu.c.b.c.a
    public void onVideoError(ITianmuNativeVideoAd iTianmuNativeVideoAd) {
        NativeVideoAdListener nativeVideoAdListener = this.g;
        if (nativeVideoAdListener != null) {
            nativeVideoAdListener.onVideoError(iTianmuNativeVideoAd);
        }
        VideoListener videoListener = this.h;
        if (videoListener != null) {
            videoListener.onVideoError(iTianmuNativeVideoAd);
        }
    }

    @Override // com.tianmu.c.b.c.a
    public void onVideoFinish(ITianmuNativeVideoAd iTianmuNativeVideoAd) {
        NativeVideoAdListener nativeVideoAdListener = this.g;
        if (nativeVideoAdListener != null) {
            nativeVideoAdListener.onVideoFinish(iTianmuNativeVideoAd);
        }
        VideoListener videoListener = this.h;
        if (videoListener != null) {
            videoListener.onVideoFinish(iTianmuNativeVideoAd);
        }
    }

    @Override // com.tianmu.c.b.c.a
    public void onVideoPause(ITianmuNativeVideoAd iTianmuNativeVideoAd) {
        NativeVideoAdListener nativeVideoAdListener = this.g;
        if (nativeVideoAdListener != null) {
            nativeVideoAdListener.onVideoPause(iTianmuNativeVideoAd);
        }
        VideoListener videoListener = this.h;
        if (videoListener != null) {
            videoListener.onVideoPause(iTianmuNativeVideoAd);
        }
    }

    public void onVideoResume(ITianmuNativeVideoAd iTianmuNativeVideoAd) {
        NativeVideoAdListener nativeVideoAdListener = this.g;
        if (nativeVideoAdListener != null) {
            nativeVideoAdListener.onVideoStart(iTianmuNativeVideoAd);
        }
        VideoListener videoListener = this.h;
        if (videoListener != null) {
            videoListener.onVideoStart(iTianmuNativeVideoAd);
        }
    }

    @Override // com.tianmu.c.b.c.a
    public void onVideoStart(ITianmuNativeVideoAd iTianmuNativeVideoAd) {
        NativeVideoAdListener nativeVideoAdListener = this.g;
        if (nativeVideoAdListener != null) {
            nativeVideoAdListener.onVideoStart(iTianmuNativeVideoAd);
        }
        VideoListener videoListener = this.h;
        if (videoListener != null) {
            videoListener.onVideoStart(iTianmuNativeVideoAd);
        }
    }

    @Override // com.tianmu.c.k.b
    public void onViewExpose() {
        NativeAd nativeAd = this.x;
        if (nativeAd != null) {
            nativeAd.onAdExpose(this, this.y);
        }
        IViewLifecycleCallbacks iViewLifecycleCallbacks = this.A;
        if (iViewLifecycleCallbacks != null) {
            iViewLifecycleCallbacks.onViewRefreshed();
        }
    }

    @Override // com.tianmu.c.b.b.b
    public void pause() {
        if (isVideo() && getAdData() != null && (getAdData() instanceof i)) {
            ((i) getAdData()).F0();
        }
    }

    public void registerCloseView(View view) {
        view.setOnClickListener(new com.tianmu.biz.listener.a(this) { // from class: com.tianmu.ad.bean.NativeAdInfo.1
            final NativeAdInfo d;

            {
                this.d = this;
            }

            @Override // com.tianmu.biz.listener.a
            public void onSingleClick(View view2) {
                if (this.d.getAdInfoStatus() != null) {
                    this.d.getAdInfoStatus().b(true);
                }
                if (this.d.x != null) {
                    this.d.x.onAdClose(this.d);
                }
            }
        });
    }

    public void registerView(@NonNull ViewGroup viewGroup, View... viewArr) {
        this.y = viewGroup;
        if (getAdData() != null) {
            getAdData().readyTouch(this.y);
        }
        render();
        onAdContainerClick((viewArr == null || viewArr.length <= 0) ? null : Arrays.asList(viewArr));
        f();
    }

    @Override // com.tianmu.c.b.b.b
    public void release() {
        this.C = true;
        super.release();
        if (this.A != null) {
            this.A = null;
        }
    }

    public void render() {
        if (isAvailable()) {
            e();
            if (this.y != null) {
                com.tianmu.c.k.a aVar = new com.tianmu.c.k.a(this);
                this.z = aVar;
                aVar.a(this.y);
            }
            setHasShow(true);
        }
    }

    @Override // com.tianmu.c.b.b.b
    public void resume() {
        if (isVideo() && getAdData() != null && (getAdData() instanceof i)) {
            ((i) getAdData()).G0();
        }
    }

    @Deprecated
    public void setVideoListener(NativeVideoAdListener nativeVideoAdListener) {
        this.g = nativeVideoAdListener;
    }

    public NativeAdInfo(l lVar, @NonNull NativeAd nativeAd, @NonNull Context context, boolean z, int i, c cVar) {
        super(cVar);
        this.C = false;
        a(lVar);
        this.x = nativeAd;
        this.d = z;
        this.e = new com.tianmu.c.r.a.e.a(z);
        this.f = i;
        if (getAdData() != null) {
            this.B = getAdData().i();
        }
        if (isVideo() && getAdData() != null && (getAdData() instanceof i)) {
            ((i) getAdData()).registerVideoListener(this);
        }
    }

    @Override // com.tianmu.c.b.b.b
    public String a() {
        return AdType.TYPE_FLOW;
    }

    public void setVideoListener(VideoListener videoListener) {
        this.h = videoListener;
    }
}
