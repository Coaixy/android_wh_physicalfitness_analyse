package com.byazt.o;

import android.text.TextUtils;
import com.byazt.us.ek;
import com.byazt.us.mi;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 179, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class re implements ek, Serializable {
    public List<String> ax;
    public long e;
    public mi eb;
    public String ek;
    public boolean f;
    public int g;
    public int ix;
    public boolean iy;
    public int jf;
    public mi k;
    public int mi;
    public String re;
    public int sl;
    public String st;
    public int t;
    public String v;
    public int dm = 204800;
    public int lg = 0;
    public int m = 0;
    public long q = -1;
    public final HashMap<String, Object> l = new HashMap<>();
    public int i = 10000;
    public int p = 10000;
    public int x = 10000;
    public int c = 0;
    public JSONObject dw = new JSONObject();

    public re(String str, mi miVar, mi miVar2, int i, int i2) {
        this.g = 0;
        this.jf = 0;
        this.re = str;
        this.k = miVar;
        this.eb = miVar2;
        this.g = i;
        this.jf = i2;
    }

    @Override // com.byazt.us.ek
    public String getCacheParentDir() {
        return this.re;
    }

    @Override // com.byazt.us.ek
    public String getCid() {
        return this.v;
    }

    @Override // com.byazt.us.ek
    public String getCodeId() {
        return this.st;
    }

    @Override // com.byazt.us.ek
    public int getConnectTimeOutMills() {
        return this.i;
    }

    @Override // com.byazt.us.ek
    public long getCurrent() {
        return this.e;
    }

    @Override // com.byazt.us.ek
    public mi getCurrentVideoInfo() {
        if (isH265()) {
            return this.eb;
        }
        mi miVar = this.k;
        if (miVar != null) {
            return miVar;
        }
        return null;
    }

    @Override // com.byazt.us.ek
    public synchronized Object getExtra(String str) {
        return this.l.get(str);
    }

    @Override // com.byazt.us.ek
    public String getFileNameKey() {
        if (isH265()) {
            return this.eb.getFileHash();
        }
        mi miVar = this.k;
        if (miVar != null) {
            return miVar.getFileHash();
        }
        return null;
    }

    @Override // com.byazt.us.ek
    public int getHeight() {
        return this.t;
    }

    @Override // com.byazt.us.ek
    public String getLogExtra() {
        return this.ek;
    }

    @Override // com.byazt.us.ek
    public JSONObject getPassThroughJson() {
        return this.dw;
    }

    @Override // com.byazt.us.ek
    public int getPitayaCacheSize() {
        return this.dw.optInt("pitaya_cache_size", 0);
    }

    @Override // com.byazt.us.ek
    public int getPitayaCode() {
        return this.dw.optInt("pitaya_code", 0);
    }

    @Override // com.byazt.us.ek
    public String getPitayaErrorMsg() {
        return this.dw.optString("pitaya_msg");
    }

    @Override // com.byazt.us.ek
    public float getPlaySpeedRatio() {
        if (isH265()) {
            return this.eb.getPlay_speed_ratio();
        }
        mi miVar = this.k;
        if (miVar != null) {
            return miVar.getPlay_speed_ratio();
        }
        return -1.0f;
    }

    @Override // com.byazt.us.ek
    public List<String> getPlayTrackUrls() {
        return this.ax;
    }

    @Override // com.byazt.us.ek
    public int getPlayerType() {
        return this.g;
    }

    @Override // com.byazt.us.ek
    public int getPreloadSize() {
        if (isH265()) {
            return this.eb.getVideoPreloadSize();
        }
        mi miVar = this.k;
        if (miVar != null) {
            return miVar.getVideoPreloadSize();
        }
        return 0;
    }

    @Override // com.byazt.us.ek
    public int getReadTimeOutMills() {
        return this.p;
    }

    @Override // com.byazt.us.ek
    public int getScene() {
        return this.ix;
    }

    @Override // com.byazt.us.ek
    public int getSourceType() {
        return this.c;
    }

    @Override // com.byazt.us.ek
    public String getUrl() {
        if (isH265()) {
            return this.eb.getVideo_url();
        }
        mi miVar = this.k;
        if (miVar != null) {
            return miVar.getVideo_url();
        }
        return null;
    }

    @Override // com.byazt.us.ek
    public int getVideoEncodeType() {
        return this.jf;
    }

    @Override // com.byazt.us.ek
    public mi getVideoH264() {
        return this.k;
    }

    @Override // com.byazt.us.ek
    public mi getVideoH265() {
        return this.eb;
    }

    @Override // com.byazt.us.ek
    public long getVideoSize() {
        if (isH265()) {
            return this.eb.getSize();
        }
        mi miVar = this.k;
        if (miVar != null) {
            return miVar.getSize();
        }
        return 0L;
    }

    @Override // com.byazt.us.ek
    public int getVideoSkipResult() {
        return this.mi;
    }

    @Override // com.byazt.us.ek
    public int getWidth() {
        return this.sl;
    }

    @Override // com.byazt.us.ek
    public int getWriteTimeOutMills() {
        return this.x;
    }

    @Override // com.byazt.us.ek
    public boolean isAudio() {
        return this.f;
    }

    @Override // com.byazt.us.ek
    public boolean isH265() {
        mi miVar;
        return this.jf == 1 && (miVar = this.eb) != null && !TextUtils.isEmpty(miVar.getVideo_url()) && (com.byazt.fo.ix.eb() == 2 || this.g == 1);
    }

    @Override // com.byazt.us.ek
    public boolean isPreloadAll() {
        if (isH265()) {
            return this.eb.isCacheAllVideo();
        }
        mi miVar = this.k;
        if (miVar != null) {
            return miVar.isCacheAllVideo();
        }
        return true;
    }

    @Override // com.byazt.us.ek
    public boolean isQuiet() {
        return this.iy;
    }

    @Override // com.byazt.us.ek
    public synchronized void putExtra(String str, Object obj) {
        this.l.put(str, obj);
    }

    @Override // com.byazt.us.ek
    public Object removeExtra(String str) {
        return this.l.remove(str);
    }

    @Override // com.byazt.us.ek
    public void setAudio(boolean z) {
        this.f = z;
    }

    @Override // com.byazt.us.ek
    public void setCacheParentDir(String str) {
        this.re = str;
    }

    @Override // com.byazt.us.ek
    public void setCid(String str) {
        this.v = str;
    }

    @Override // com.byazt.us.ek
    public void setCodeId(String str) {
        this.st = str;
    }

    @Override // com.byazt.us.ek
    public void setConnectTimeOutMills(int i) {
        this.i = i;
    }

    @Override // com.byazt.us.ek
    public void setCurrent(long j) {
        this.e = j;
    }

    @Override // com.byazt.us.ek
    public void setHeight(int i) {
        this.t = i;
    }

    @Override // com.byazt.us.ek
    public void setLogExtra(String str) {
        this.ek = str;
    }

    @Override // com.byazt.us.ek
    public void setPlayTrackUrls(List<String> list) {
        this.ax = list;
    }

    @Override // com.byazt.us.ek
    public void setPlayerType(int i) {
        this.g = i;
    }

    @Override // com.byazt.us.ek
    public void setQuiet(boolean z) {
        this.iy = z;
    }

    @Override // com.byazt.us.ek
    public void setReadTimeOutMills(int i) {
        this.p = i;
    }

    @Override // com.byazt.us.ek
    public void setScene(int i) {
        this.ix = i;
    }

    @Override // com.byazt.us.ek
    public void setSourceType(int i) {
        this.c = i;
    }

    @Override // com.byazt.us.ek
    public void setVideoEncodeType(int i) {
        this.jf = i;
    }

    @Override // com.byazt.us.ek
    public void setVideoH264(mi miVar) {
        this.k = miVar;
    }

    @Override // com.byazt.us.ek
    public void setVideoH265(mi miVar) {
        this.eb = miVar;
    }

    @Override // com.byazt.us.ek
    public void setVideoSkipResult(int i) {
        this.mi = i;
    }

    @Override // com.byazt.us.ek
    public void setWidth(int i) {
        this.sl = i;
    }

    @Override // com.byazt.us.ek
    public void setWriteTimeOutMills(int i) {
        this.x = i;
    }
}
