package com.byazt.z;

import android.content.Context;
import android.media.MediaDataSource;
import android.text.TextUtils;
import com.byazt.d.l;
import com.byazt.o.ix;
import com.byazt.o.re;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.io.IOException;
import java.util.concurrent.ConcurrentHashMap;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_PERFER_VIDEO, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st extends MediaDataSource {
    public static final ConcurrentHashMap<String, st> st = new ConcurrentHashMap<>();
    public final re eb;
    public final l ix;
    public final Context k;
    public long l = -2147483648L;

    public st(Context context, ix ixVar, re reVar) {
        this.k = context;
        this.eb = reVar;
        this.ix = new com.byazt.d.ix(context, ixVar, reVar);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        com.byazt.k.l.st("SdkMediaDataSource", "close: ", this.eb.getUrl());
        l lVar = this.ix;
        if (lVar != null) {
            lVar.ix();
        }
        st.remove(this.eb.getFileNameKey());
    }

    @Override // android.media.MediaDataSource
    public long getSize() throws IOException {
        if (this.l == -2147483648L) {
            if (this.k == null || TextUtils.isEmpty(this.eb.getUrl())) {
                return -1L;
            }
            this.l = this.ix.l();
            com.byazt.k.l.st("SdkMediaDataSource", "getSize: " + this.l);
        }
        return this.l;
    }

    @Override // android.media.MediaDataSource
    public int readAt(long j, byte[] bArr, int i, int i2) throws IOException {
        return this.ix.st(j, bArr, i, i2);
    }

    public re st() {
        return this.eb;
    }

    public static st st(Context context, ix ixVar, re reVar) {
        st stVar = new st(context, ixVar, reVar);
        st.put(reVar.getFileNameKey(), stVar);
        return stVar;
    }
}
