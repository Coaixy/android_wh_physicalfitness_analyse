package com.amap.api.navi.view.statusbar;

import android.content.Context;
import android.media.AudioManager;
import android.util.AttributeSet;
import com.amap.api.col.p0003nsl.hx;
import com.amap.api.col.p0003nsl.ip;
import com.amap.api.col.p0003nsl.iq;
import com.amap.api.navi.AmapRouteActivity;
import com.amap.api.navi.R;
import com.amap.api.navi.view.nightmode.NightModeImageView;
import com.amap.api.navi.view.statusbar.StatusBarVolumeReceiver;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class StatusBarVolumeItemView extends NightModeImageView implements IStatusBarItemView, StatusBarVolumeReceiver.OnVolumeChangeCallBack {
    public boolean isVolumeMute;
    AudioManager mAudioManager;
    StatusBarVolumeReceiver statusBarVolumeReceiver;

    /* renamed from: com.amap.api.navi.view.statusbar.StatusBarVolumeItemView$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f3273a;

        static {
            int[] iArr = new int[ip.values().length];
            f3273a = iArr;
            try {
                iArr[ip.CUTOUT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3273a[ip.NORMAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public StatusBarVolumeItemView(Context context) {
        this(context, null);
    }

    private boolean isVolumeMute() {
        try {
            return this.mAudioManager.getStreamVolume(3) <= 0;
        } catch (Throwable unused) {
            return false;
        }
    }

    @Override // com.amap.api.navi.view.statusbar.IStatusBarItemView
    public void init() {
        this.mAudioManager = (AudioManager) getContext().getSystemService("audio");
        StatusBarVolumeReceiver statusBarVolumeReceiver = new StatusBarVolumeReceiver();
        this.statusBarVolumeReceiver = statusBarVolumeReceiver;
        statusBarVolumeReceiver.setOnVolumeChangeCallBack(this);
        this.statusBarVolumeReceiver.register(getContext());
    }

    @Override // com.amap.api.navi.view.statusbar.IStatusBarItemView
    public void onDestroy() {
        StatusBarVolumeReceiver statusBarVolumeReceiver = this.statusBarVolumeReceiver;
        if (statusBarVolumeReceiver != null) {
            statusBarVolumeReceiver.unRegister(getContext());
            this.statusBarVolumeReceiver = null;
        }
    }

    @Override // com.amap.api.navi.view.statusbar.StatusBarVolumeReceiver.OnVolumeChangeCallBack
    public void onVolumeUpdate() {
        this.isVolumeMute = isVolumeMute();
        updateMuteMode();
    }

    @Override // com.amap.api.navi.view.statusbar.IStatusBarItemView
    public void reloadItemView(int i) {
        int[] iArr = AnonymousClass1.f3273a;
        getContext();
        if (iArr[iq.a().ordinal()] != 1) {
            setDayNightModeImageResource(R.drawable.status_bar_volume_day, R.drawable.status_bar_volume_night);
        } else if (hx.d(getContext()) != 2) {
            setDayNightModeImageResource(R.drawable.status_bar_volume_cutout_day, R.drawable.status_bar_volume_cutout_night);
        } else {
            setDayNightModeImageResource(R.drawable.status_bar_volume_day, R.drawable.status_bar_volume_night);
        }
        updateMuteMode();
    }

    public void updateMuteMode() {
        setVisibility((this.isVolumeMute || AmapRouteActivity.isMuteMode) ? 0 : 8);
    }

    public StatusBarVolumeItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public StatusBarVolumeItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.isVolumeMute = false;
        this.mAudioManager = null;
    }
}
