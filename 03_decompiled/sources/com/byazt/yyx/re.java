package com.byazt.yyx;

import android.net.Uri;
import android.text.TextUtils;
import com.byazt.qjk.DownloadModel;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.huawei.hms.ads.dynamicloader.b;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_MPD_SOCKET_CONNECT_TIME, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class re {
    public final ConcurrentHashMap<String, String> ix;
    public final ConcurrentHashMap<String, String> st;

    @com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_MPD_SOCKET_CONNECT_TIME, MediaPlayer.MEDIA_PLAYER_OPTION_RTC_STATS_REPORT_INTERVAL})
    public static class st {
        public static re st = new re();
    }

    private String l(String str) {
        try {
            Uri parse = Uri.parse(str);
            String scheme = parse.getScheme();
            String lastPathSegment = parse.getLastPathSegment();
            if (!TextUtils.equals("https", scheme) || !lastPathSegment.endsWith(b.b)) {
                return null;
            }
            this.st.put(str, lastPathSegment);
            return lastPathSegment;
        } catch (Exception e) {
            com.byazt.hd.ax.st(e);
            return null;
        }
    }

    public static re st() {
        return st.st;
    }

    public void ix(String str) {
        Iterator<Map.Entry<String, String>> it = this.ix.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, String> next = it.next();
            if (TextUtils.equals(next.getValue(), str)) {
                it.remove();
                this.st.remove(next.getKey());
            }
        }
    }

    private re() {
        this.st = new ConcurrentHashMap<>();
        this.ix = new ConcurrentHashMap<>();
    }

    public void st(String str, String str2) {
        if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str) || this.ix.containsKey(str2)) {
            return;
        }
        this.ix.put(str2, str);
    }

    public String st(String str) {
        if (TextUtils.isEmpty(str) || this.ix.isEmpty() || !this.ix.containsKey(str)) {
            return null;
        }
        String l = l(str);
        if (this.st.containsValue(l)) {
            for (Map.Entry<String, String> entry : this.st.entrySet()) {
                if (TextUtils.equals(entry.getValue(), l)) {
                    String str2 = this.ix.get(entry.getKey());
                    this.ix.put(str, str2);
                    if (!this.st.containsKey(str)) {
                        this.st.put(str, l);
                    }
                    return str2;
                }
            }
        }
        return this.ix.get(str);
    }

    public String st(DownloadModel downloadModel) {
        String l = l(downloadModel.getDownloadUrl());
        if (l == null || TextUtils.isEmpty(l)) {
            return null;
        }
        String eb = com.byazt.eox.re.eb(l + downloadModel.getPackageName());
        this.ix.put(downloadModel.getDownloadUrl(), eb);
        return eb;
    }
}
