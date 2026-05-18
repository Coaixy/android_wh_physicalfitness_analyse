package com.miui.zeus.mimo.sdk.common;

import android.content.Context;
import android.graphics.Bitmap;
import com.huawei.openalliance.ad.constant.ai;
import com.miui.zeus.mimo.sdk.bean.MimoAdInfo;
import com.miui.zeus.mimo.sdk.m3;
import com.miui.zeus.mimo.sdk.r3;
import com.obs.services.internal.ObsConstraint;
import com.tencent.smtt.sdk.TbsListener;
import ijiami_1011.NCall;
import java.io.File;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class CommonEventImpl implements r3 {
    public MimoAdInfo mAdInfo;
    public Context mContext;
    public m3 mDownloadListener;
    public Bitmap mVideoBitmap;

    public CommonEventImpl(Context context) {
        this.mContext = context;
    }

    @Override // com.miui.zeus.mimo.sdk.r3
    public String getCachedResource(String str, boolean z) {
        return (String) NCall.IL(new Object[]{Integer.valueOf(TbsListener.ErrorCode.INFO_CORE_CHECK_VALIDITY_FALSE), this, str, Boolean.valueOf(z)});
    }

    @Override // com.miui.zeus.mimo.sdk.r3
    public int getDialogThemeId() {
        return NCall.II(new Object[]{420, this});
    }

    @Deprecated
    public File getHttpVideoCacheFile(String str) {
        return (File) NCall.IL(new Object[]{421, this, str});
    }

    @Deprecated
    public String getHttpVideoProxyUrl(String str, boolean z) {
        return (String) NCall.IL(new Object[]{422, this, str, Boolean.valueOf(z)});
    }

    @Override // com.miui.zeus.mimo.sdk.r3
    public Bitmap getVideoBitmap() {
        return (Bitmap) NCall.IL(new Object[]{Integer.valueOf(ai.p), this});
    }

    @Override // com.miui.zeus.mimo.sdk.r3
    public boolean isMuted() {
        return NCall.IZ(new Object[]{Integer.valueOf(ai.q), this});
    }

    @Override // com.miui.zeus.mimo.sdk.r3
    public void onClickCloseView() {
        NCall.IV(new Object[]{Integer.valueOf(ai.r), this});
    }

    @Override // com.miui.zeus.mimo.sdk.r3
    public void onClicked() {
        NCall.IV(new Object[]{426, this});
    }

    @Override // com.miui.zeus.mimo.sdk.r3
    public void onDownloadCancel() {
        NCall.IV(new Object[]{427, this});
    }

    @Override // com.miui.zeus.mimo.sdk.r3
    public void onDownloadFailed(int i) {
        NCall.IV(new Object[]{428, this, Integer.valueOf(i)});
    }

    @Override // com.miui.zeus.mimo.sdk.r3
    public void onDownloadFinished() {
        NCall.IV(new Object[]{429, this});
    }

    @Override // com.miui.zeus.mimo.sdk.r3
    public void onDownloadPaused() {
        NCall.IV(new Object[]{430, this});
    }

    @Override // com.miui.zeus.mimo.sdk.r3
    public void onDownloadProgressUpdated(int i) {
        NCall.IV(new Object[]{431, this, Integer.valueOf(i)});
    }

    @Override // com.miui.zeus.mimo.sdk.r3
    public void onDownloadStarted() {
        NCall.IV(new Object[]{Integer.valueOf(ai.s), this});
    }

    @Override // com.miui.zeus.mimo.sdk.r3
    public void onGetReward() {
        NCall.IV(new Object[]{433, this});
    }

    @Override // com.miui.zeus.mimo.sdk.r3
    public void onInstallFailed(int i) {
        NCall.IV(new Object[]{434, this, Integer.valueOf(i)});
    }

    @Override // com.miui.zeus.mimo.sdk.r3
    public void onInstallStart() {
        NCall.IV(new Object[]{435, this});
    }

    @Override // com.miui.zeus.mimo.sdk.r3
    public void onInstallSuccess() {
        NCall.IV(new Object[]{436, this});
    }

    @Override // com.miui.zeus.mimo.sdk.r3
    public boolean onJumpWebView(String str) {
        return NCall.IZ(new Object[]{437, this, str});
    }

    @Override // com.miui.zeus.mimo.sdk.r3
    public void onPicAdEnd() {
        NCall.IV(new Object[]{438, this});
    }

    @Override // com.miui.zeus.mimo.sdk.r3
    public void onVideoComplete() {
        NCall.IV(new Object[]{439, this});
    }

    @Override // com.miui.zeus.mimo.sdk.r3
    public void onVideoPause() {
        NCall.IV(new Object[]{440, this});
    }

    @Override // com.miui.zeus.mimo.sdk.r3
    public void onVideoResume() {
        NCall.IV(new Object[]{441, this});
    }

    @Override // com.miui.zeus.mimo.sdk.r3
    public void onVideoSkip() {
        NCall.IV(new Object[]{Integer.valueOf(ai.t), this});
    }

    @Override // com.miui.zeus.mimo.sdk.r3
    public void onVideoStart() {
        NCall.IV(new Object[]{Integer.valueOf(ObsConstraint.HTTPS_PORT_VALUE), this});
    }

    public void onViewCreateFailed(Throwable th) {
        NCall.IV(new Object[]{444, this, th});
    }

    public void onViewCreateSuccess() {
        NCall.IV(new Object[]{445, this});
    }

    @Override // com.miui.zeus.mimo.sdk.r3
    public boolean openAdInfoWebView(long j) {
        return NCall.IZ(new Object[]{446, this, Long.valueOf(j)});
    }

    public void setAdInfo(MimoAdInfo mimoAdInfo) {
        NCall.IV(new Object[]{447, this, mimoAdInfo});
    }

    public void setDownloadListener(m3 m3Var) {
        NCall.IV(new Object[]{448, this, m3Var});
    }

    public void setVideoBitmap(Bitmap bitmap) {
        NCall.IV(new Object[]{449, this, bitmap});
    }
}
