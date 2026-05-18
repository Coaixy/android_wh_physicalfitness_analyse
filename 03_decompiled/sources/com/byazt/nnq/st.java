package com.byazt.nnq;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.kuaishou.weapon.p0.t;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_DEMUXER_STALL_500, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st implements ix {
    public final RandomAccessFile st;

    public st(File file) throws FileNotFoundException {
        this.st = new RandomAccessFile(file, t.k);
    }

    @Override // com.byazt.nnq.ix
    public void ix() throws IOException {
        this.st.close();
    }

    @Override // com.byazt.nnq.ix
    public long st() throws IOException {
        return this.st.length();
    }

    @Override // com.byazt.nnq.ix
    public int st(byte[] bArr, int i, int i2) throws IOException {
        return this.st.read(bArr, i, i2);
    }

    @Override // com.byazt.nnq.ix
    public void st(long j, long j2) throws IOException {
        this.st.seek(j);
    }
}
