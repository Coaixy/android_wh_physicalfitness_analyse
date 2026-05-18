package com.byazt.qjk;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_IS_AUDIO_EFFECT_ENABLED, 13})
@Deprecated
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix implements DownloadController {
    @Override // com.byazt.qjk.DownloadController
    public boolean enableAH() {
        return true;
    }

    @Override // com.byazt.qjk.DownloadController
    public boolean enableAM() {
        return true;
    }

    @Override // com.byazt.qjk.DownloadController
    public boolean enableNewActivity() {
        return true;
    }

    @Override // com.byazt.qjk.DownloadController
    public boolean enableShowComplianceDialog() {
        return true;
    }

    @Override // com.byazt.qjk.DownloadController
    public int getDowloadChunkCount() {
        return 0;
    }

    @Override // com.byazt.qjk.DownloadController
    public int getDownloadMode() {
        return 0;
    }

    @Override // com.byazt.qjk.DownloadController
    public Object getExtraClickOperation() {
        return null;
    }

    @Override // com.byazt.qjk.DownloadController
    public JSONObject getExtraJson() {
        return null;
    }

    @Override // com.byazt.qjk.DownloadController
    public Object getExtraObject() {
        return null;
    }

    @Override // com.byazt.qjk.DownloadController
    public int getInterceptFlag() {
        return 0;
    }

    @Override // com.byazt.qjk.DownloadController
    public int getLinkMode() {
        return 0;
    }

    @Override // com.byazt.qjk.DownloadController
    public boolean isAddToDownloadManage() {
        return false;
    }

    @Override // com.byazt.qjk.DownloadController
    public boolean isAutoDownloadOnCardShow() {
        return false;
    }

    @Override // com.byazt.qjk.DownloadController
    public boolean isEnableBackDialog() {
        return false;
    }

    @Override // com.byazt.qjk.DownloadController
    public boolean isEnableMultipleDownload() {
        return false;
    }

    @Override // com.byazt.qjk.DownloadController
    public void setDownloadMode(int i) {
    }

    @Override // com.byazt.qjk.DownloadController
    public void setEnableNewActivity(boolean z) {
    }

    @Override // com.byazt.qjk.DownloadController
    public void setEnableShowComplianceDialog(boolean z) {
    }

    @Override // com.byazt.qjk.DownloadController
    public void setLinkMode(int i) {
    }

    @Override // com.byazt.qjk.DownloadController
    public boolean shouldUseNewWebView() {
        return false;
    }
}
