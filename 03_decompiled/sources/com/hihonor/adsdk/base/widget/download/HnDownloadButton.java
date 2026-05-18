package com.hihonor.adsdk.base.widget.download;

import android.content.Context;
import android.graphics.Point;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.hihonor.adsdk.base.ErrorCode;
import com.hihonor.adsdk.base.R;
import com.hihonor.adsdk.base.api.BaseAd;
import com.hihonor.adsdk.base.download.g;
import com.hihonor.adsdk.base.f.i;
import com.hihonor.adsdk.base.g.j.d.x;
import com.hihonor.adsdk.base.widget.download.HnDownloadButton;
import com.hihonor.adsdk.common.f.b0;
import java.util.Locale;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class HnDownloadButton extends HnProgressButton {
    private static final String TAG_LOG = "HnDownloadButton";
    private final Point downTouchPoint;
    private a mAppearanceText;
    private BaseAd mBaseAd;
    private com.hihonor.adsdk.base.widget.download.d.a mDownloadButtonHandler;
    private View.OnClickListener onClickListener;
    private float pressure;
    private final Point upTouchPoint;

    public HnDownloadButton(@NonNull Context context) {
        super(context);
        this.downTouchPoint = new Point();
        this.upTouchPoint = new Point();
    }

    private void handleReset() {
        com.hihonor.adsdk.base.widget.download.d.a aVar = this.mDownloadButtonHandler;
        if (aVar != null) {
            aVar.hnadsg();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onClick(View view) {
        if (this.mBaseAd == null) {
            com.hihonor.adsdk.common.b.b.hnadsc(TAG_LOG, "onDownloadAndInstallClick: baseAd is null", new Object[0]);
            return;
        }
        View.OnClickListener onClickListener = this.onClickListener;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
        reportAdClick();
        com.hihonor.adsdk.base.widget.download.d.a aVar = this.mDownloadButtonHandler;
        if (aVar != null) {
            aVar.hnadsd();
        }
    }

    private void reportAdClick() {
        com.hihonor.adsdk.common.b.b.hnadsc(TAG_LOG, "call reportAdClick.", new Object[0]);
        com.hihonor.adsdk.base.widget.download.d.a aVar = this.mDownloadButtonHandler;
        if (aVar != null) {
            aVar.hnadsa(this.downTouchPoint, this.upTouchPoint, this.pressure);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.downTouchPoint.set((int) motionEvent.getX(), (int) motionEvent.getY());
        } else if (action == 1) {
            this.upTouchPoint.set((int) motionEvent.getX(), (int) motionEvent.getY());
            this.pressure = motionEvent.getPressure();
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public String getAppPackageName() {
        BaseAd baseAd = this.mBaseAd;
        if (baseAd != null) {
            return baseAd.getAppPackage();
        }
        return null;
    }

    @Override // com.hihonor.adsdk.base.widget.download.HnProgressButton
    public void initData(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        setTag(R.id.ad_common_click_type_tag, 1);
        this.mAppearanceText = new a(this, context, attributeSet, i);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        com.hihonor.adsdk.base.widget.download.d.a aVar = this.mDownloadButtonHandler;
        if (aVar != null) {
            aVar.hnadsc();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        com.hihonor.adsdk.base.widget.download.d.a aVar = this.mDownloadButtonHandler;
        if (aVar != null) {
            aVar.hnadse();
        }
    }

    public void onDownloadFail(g gVar) {
        boolean z = false;
        if (gVar == null) {
            com.hihonor.adsdk.common.b.b.hnadsc(TAG_LOG, "onDownloadFail adDIInfo is null", new Object[0]);
            handleReset();
            return;
        }
        int hnadsz = gVar.hnadsz();
        int d = gVar.d();
        int hnadsi = gVar.hnadsi();
        com.hihonor.adsdk.common.b.b.hnadsc(TAG_LOG, "onDownloadFail notifySource = %d, pkgType = %d, code = %d", Integer.valueOf(hnadsz), Integer.valueOf(d), Integer.valueOf(hnadsi));
        if (gVar.d() != 2) {
            handleReset();
            return;
        }
        if (hnadsz != 0) {
            handleReset();
            return;
        }
        if (hnadsi == 10003) {
            b0.hnadsb(R.string.ads_download_no_network);
            return;
        }
        if (hnadsi == -3) {
            b0.hnadsb(R.string.ads_download_app_removed_from_shelves);
            return;
        }
        if (hnadsi != 10004 && hnadsi != 10006) {
            handleReset();
            return;
        }
        com.hihonor.adsdk.base.widget.download.d.a aVar = this.mDownloadButtonHandler;
        int hnadsa = aVar != null ? aVar.hnadsa() : 0;
        if (getState() == 0 && hnadsa == 1) {
            z = true;
        }
        com.hihonor.adsdk.common.b.b.hnadsc(TAG_LOG, "onDownloadFail downloadType = %d, state = %d, isOpenLoadingPage = %s", Integer.valueOf(hnadsa), Integer.valueOf(getState()), Boolean.valueOf(z));
        if (z) {
            return;
        }
        i.hnadsa(this.mBaseAd).hnadsb(2).hnadsa(10000).hnadsd();
    }

    public void onDownloadPaused(int i) {
        pause(i);
    }

    public void onDownloadSuccess() {
        installing();
    }

    public void onDownloadWait(int i) {
        com.hihonor.adsdk.base.widget.download.d.a aVar = this.mDownloadButtonHandler;
        if (aVar != null) {
            aVar.hnadsa(i);
        }
    }

    public void onDownloading(int i) {
        updateProgressBy(i);
    }

    public void onInstallFail() {
        handleReset();
    }

    public void onInstallSuccess() {
        complete();
    }

    public void onInstalling() {
        installing();
    }

    public void onReserveFail() {
        handleReset();
    }

    public void onReserveSuccess() {
        onReserveComplete();
    }

    public void onStartOrContinueDownLoad() {
        start();
    }

    public void onStatusNone() {
        com.hihonor.adsdk.base.widget.download.d.a aVar = this.mDownloadButtonHandler;
        if (aVar != null) {
            aVar.hnadsb();
        }
    }

    public void setBaseAd(Object obj) {
        setBaseAd(obj, 1);
    }

    public void setDownloadType(int i) {
        a aVar = this.mAppearanceText;
        if (aVar != null) {
            aVar.hnadsa(i);
        }
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.onClickListener = onClickListener;
    }

    public void setRecoverText(CharSequence charSequence) {
        com.hihonor.adsdk.base.widget.download.d.a aVar = this.mDownloadButtonHandler;
        if (aVar != null) {
            aVar.hnadsa(charSequence);
        }
    }

    public void setReserveText(CharSequence charSequence) {
        com.hihonor.adsdk.base.widget.download.d.a aVar = this.mDownloadButtonHandler;
        if (aVar != null) {
            aVar.hnadsb(charSequence);
        }
    }

    public void setTryAgainText(CharSequence charSequence) {
        com.hihonor.adsdk.base.widget.download.d.a aVar = this.mDownloadButtonHandler;
        if (aVar != null) {
            aVar.hnadsc(charSequence);
        }
    }

    public void setViewText(CharSequence charSequence) {
        com.hihonor.adsdk.base.widget.download.d.a aVar = this.mDownloadButtonHandler;
        if (aVar != null) {
            aVar.hnadsd(charSequence);
        }
    }

    public void setWaitText(CharSequence charSequence) {
        com.hihonor.adsdk.base.widget.download.d.a aVar = this.mDownloadButtonHandler;
        if (aVar != null) {
            aVar.hnadse(charSequence);
        }
    }

    public void setBaseAd(Object obj, int i) {
        com.hihonor.adsdk.common.b.b.hnadsc(TAG_LOG, "call setBaseAd scene:%s", Integer.valueOf(i));
        if (!(obj instanceof BaseAd)) {
            String format = String.format(Locale.ROOT, "method: DownloadButton setBaseAd,msg:%s, baseAd gson is:%s", ErrorCode.STR_AD_VIEW_SET_AD_FAIL, obj == null ? com.igexin.push.core.b.m : com.hihonor.adsdk.base.j.g.hnadsa(obj));
            new x("", com.hihonor.adsdk.base.g.j.g.b.hnadsb(), ErrorCode.AD_VIEW_SET_AD_FAIL, format).hnadse();
            com.hihonor.adsdk.common.b.b.hnadsc(TAG_LOG, format, new Object[0]);
            return;
        }
        BaseAd baseAd = (BaseAd) obj;
        this.mBaseAd = baseAd;
        com.hihonor.adsdk.base.widget.download.d.a hnadsa = com.hihonor.adsdk.base.widget.download.d.c.hnadsa(baseAd, this);
        this.mDownloadButtonHandler = hnadsa;
        hnadsa.hnadsa(this.mAppearanceText);
        this.mDownloadButtonHandler.hnadsa(this.mBaseAd, i);
        super.setOnClickListener(new com.hihonor.adsdk.base.callback.g(new View.OnClickListener() { // from class: nt
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HnDownloadButton.this.onClick(view);
            }
        }));
    }

    public HnDownloadButton(@NonNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.downTouchPoint = new Point();
        this.upTouchPoint = new Point();
    }

    public HnDownloadButton(@NonNull Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.downTouchPoint = new Point();
        this.upTouchPoint = new Point();
    }
}
