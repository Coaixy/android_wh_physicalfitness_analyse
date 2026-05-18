package com.byazt.vg;

import android.text.TextUtils;
import com.byazt.lx.ax;
import com.byazt.lx.e;
import com.byazt.lx.iy;
import com.byazt.lx.v;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.google.common.net.HttpHeaders;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_RTC_ANSWER_RECV_TIME, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class re extends e {
    public v eb = null;
    public ax ix;
    public long k;
    public long l;
    public HttpURLConnection st;

    public re(HttpURLConnection httpURLConnection, ax axVar) {
        this.st = httpURLConnection;
        this.ix = axVar;
    }

    @Override // com.byazt.lx.e, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        try {
            re().close();
        } catch (Exception unused) {
        }
    }

    @Override // com.byazt.lx.e
    public v dm() {
        return this.eb;
    }

    @Override // com.byazt.lx.e
    public String eb() throws IOException {
        return this.st.getResponseMessage();
    }

    @Override // com.byazt.lx.e
    public long ix() {
        return this.k;
    }

    @Override // com.byazt.lx.e
    public boolean k() {
        return l() >= 200 && l() < 300;
    }

    @Override // com.byazt.lx.e
    public int l() {
        try {
            return this.st.getResponseCode();
        } catch (Exception unused) {
            return -1;
        }
    }

    @Override // com.byazt.lx.e
    public com.byazt.lx.re mi() {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, List<String>> entry : this.st.getHeaderFields().entrySet()) {
            for (String str : entry.getValue()) {
                if (!HttpHeaders.CONTENT_RANGE.equalsIgnoreCase(entry.getKey()) || l() != 206) {
                    arrayList.add(entry.getKey());
                    arrayList.add(str);
                }
            }
        }
        return new com.byazt.lx.re((String[]) arrayList.toArray(new String[arrayList.size()]));
    }

    @Override // com.byazt.lx.e
    public iy re() {
        try {
            return new mi(this.st);
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.byazt.lx.e
    public long st() {
        return this.l;
    }

    public String toString() {
        return "";
    }

    @Override // com.byazt.lx.e
    public String st(String str) {
        return this.st.getHeaderField(str);
    }

    @Override // com.byazt.lx.e
    public String st(String str, String str2) {
        return !TextUtils.isEmpty(st(str)) ? st(str) : str2;
    }
}
