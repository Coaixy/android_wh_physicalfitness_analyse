package com.tianmu.ad.bean;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import com.tianmu.ad.NativeExpressAd;
import com.tianmu.ad.listener.NativeVideoAdListener;
import com.tianmu.ad.listener.VideoListener;
import com.tianmu.ad.model.ITianmuNativeVideoAd;
import com.tianmu.biz.bean.AdType;
import com.tianmu.biz.listener.a;
import com.tianmu.biz.utils.h1;
import com.tianmu.c.b.b.b;
import com.tianmu.c.b.b.e;
import com.tianmu.c.j.i;
import com.tianmu.c.j.l;
import com.tianmu.c.o.d;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class NativeExpressAdInfo extends b {
    private Integer A;
    private NativeExpressAd x;
    private e y;
    private Context z;

    public NativeExpressAdInfo(@NonNull NativeExpressAd nativeExpressAd, @NonNull Context context, d dVar) {
        super(dVar);
        this.x = nativeExpressAd;
        this.z = context;
    }

    private boolean f() {
        return isVideo() && getAdData() != null && (getAdData() instanceof i);
    }

    public String getAction() {
        return getAdData() == null ? "" : getAdData().b();
    }

    public String getDesc() {
        return getAdData() == null ? "" : getAdData().getDesc();
    }

    public String getImageUrl() {
        return (getAdData() == null || getAdData().getImageUrl() == null) ? "" : getAdData().getImageUrl();
    }

    public View getMediaView(FrameLayout frameLayout) {
        h1.a(frameLayout, new View[0]);
        if (!isVideo() || !(getAdData() instanceof i)) {
            return null;
        }
        ((i) getAdData()).a(this.A);
        return ((i) getAdData()).getAdView(frameLayout.getContext(), this.e, getVideoAutoPlayType());
    }

    public View getNativeExpressAdView() {
        if (this.y == null) {
            this.y = new com.tianmu.c.b.d.b(this.x, this, this.z);
        }
        return this.y;
    }

    public String getTitle() {
        return getAdData() == null ? "" : getAdData().getTitle();
    }

    public View getViewGroup() {
        return this.y;
    }

    public boolean isVideo() {
        return getAdData() != null && (getAdData() instanceof ITianmuNativeVideoAd) && getAdData().isVideo();
    }

    public void onAdContainerClick(RelativeLayout relativeLayout) {
        relativeLayout.setOnClickListener(new a(this) { // from class: com.tianmu.ad.bean.NativeExpressAdInfo.2
            final NativeExpressAdInfo d;

            {
                this.d = this;
            }

            @Override // com.tianmu.biz.listener.a
            public void onSingleClick(View view) {
                if (this.d.getAdInfoStatus() != null) {
                    this.d.getAdInfoStatus().a(true);
                }
                if (this.d.x != null) {
                    this.d.x.onAdClick(this.d.getViewGroup(), this.d, 0);
                    if (this.d.y != null) {
                        this.d.y.c();
                    }
                }
            }
        });
    }

    public void onAdSlideClick(int i, Map<Object, Object> map) {
        if (getAdInfoStatus() != null) {
            getAdInfoStatus().a(true);
        }
        NativeExpressAd nativeExpressAd = this.x;
        if (nativeExpressAd != null) {
            nativeExpressAd.onAdClick(getViewGroup(), this, i, map);
        }
    }

    @Override // com.tianmu.c.b.b.b
    public void pause() {
        if (f()) {
            ((i) getAdData()).F0();
        }
    }

    public void registerCloseView(ImageView imageView) {
        imageView.setOnClickListener(new a(this) { // from class: com.tianmu.ad.bean.NativeExpressAdInfo.1
            final NativeExpressAdInfo d;

            {
                this.d = this;
            }

            @Override // com.tianmu.biz.listener.a
            public void onSingleClick(View view) {
                if (this.d.getAdInfoStatus() != null) {
                    this.d.getAdInfoStatus().b(true);
                }
                if (this.d.x != null) {
                    this.d.x.onAdClose(this.d);
                }
            }
        });
    }

    @Override // com.tianmu.c.b.b.b
    public void release() {
        super.release();
        e eVar = this.y;
        if (eVar != null) {
            h1.a(eVar);
            this.y.f();
            this.y = null;
        }
    }

    public void render() {
        if (isAvailable()) {
            e();
            if (this.y == null) {
                this.y = new com.tianmu.c.b.d.b(this.x, this, this.z);
            }
            this.y.g();
            setHasShow(true);
        }
    }

    @Override // com.tianmu.c.b.b.b
    public void resume() {
        if (f()) {
            ((i) getAdData()).G0();
        }
    }

    @Override // com.tianmu.c.b.b.b
    public void setMute(boolean z) {
        if (f()) {
            ((i) getAdData()).f(z);
        }
    }

    @Deprecated
    public void setVideoListener(NativeVideoAdListener nativeVideoAdListener) {
        this.g = nativeVideoAdListener;
    }

    public NativeExpressAdInfo(l lVar, @NonNull NativeExpressAd nativeExpressAd, @NonNull Context context, boolean z, int i, d dVar, Integer num) {
        super(dVar);
        a(lVar);
        this.x = nativeExpressAd;
        this.z = context;
        this.d = z;
        this.e = new com.tianmu.c.r.a.e.a(z);
        this.A = num;
        this.f = i;
    }

    @Override // com.tianmu.c.b.b.b
    public String a() {
        return AdType.TYPE_FLOW;
    }

    public void onAdSlideClick(ViewGroup viewGroup) {
        if (getAdInfoStatus() != null) {
            getAdInfoStatus().a(true);
        }
        NativeExpressAd nativeExpressAd = this.x;
        if (nativeExpressAd != null) {
            nativeExpressAd.onAdClick(getViewGroup(), this, 2);
        }
    }

    public void setVideoListener(VideoListener videoListener) {
        this.h = videoListener;
    }
}
