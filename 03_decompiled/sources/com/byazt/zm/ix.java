package com.byazt.zm;

import android.net.Uri;
import android.text.TextUtils;
import android.webkit.WebResourceRequest;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_SKIP_FIND_UNNECESSARY_STREAM, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix {
    public String ix;
    public Map<String, String> l;
    public Uri st;

    public ix(WebResourceRequest webResourceRequest, String str) {
        if (webResourceRequest != null) {
            this.st = webResourceRequest.getUrl();
            this.ix = webResourceRequest.getMethod();
            this.l = webResourceRequest.getRequestHeaders();
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.st = Uri.parse(str);
        this.ix = "GET";
    }

    public String ix() {
        return this.ix;
    }

    public Map<String, String> l() {
        return this.l;
    }

    public Uri st() {
        return this.st;
    }
}
