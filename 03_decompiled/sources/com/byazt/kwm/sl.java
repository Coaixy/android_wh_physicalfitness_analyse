package com.byazt.kwm;

import androidx.annotation.NonNull;
import com.byazt.leu.BaseException;
import com.byazt.yon.DownloadInfo;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.io.IOException;

@com.byazt.od.st(st = {0, 1, 1858, MediaPlayer.MEDIA_PLAYER_OPTION_SET_TRACK_VOLUME})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class sl implements eb {
    public final com.byazt.yon.eb ix;
    public final eb l;
    public final lg st;

    public sl(DownloadInfo downloadInfo, ix ixVar, lg lgVar) throws BaseException {
        this.st = lgVar;
        this.ix = st(downloadInfo, lgVar);
        this.l = new dm(ixVar, this);
    }

    public lg eb() {
        return this.st;
    }

    @Override // com.byazt.kwm.eb
    public void ix(@NonNull st stVar) throws IOException {
        this.ix.st(stVar.st, 0, stVar.l);
        this.st.ix(stVar.l);
    }

    public void k() {
        com.byazt.eox.re.st(this.ix);
    }

    public void l() throws IOException {
        this.ix.l();
    }

    public eb st() {
        return this.l;
    }

    private com.byazt.yon.eb st(DownloadInfo downloadInfo, lg lgVar) throws BaseException {
        com.byazt.yon.eb st = com.byazt.eox.re.st(downloadInfo, downloadInfo.getTempPath(), downloadInfo.getTempName(), com.byazt.ytr.st.st(downloadInfo.getId()).st("flush_buffer_size_byte", -1));
        try {
            st.st(lgVar.eb());
            return st;
        } catch (IOException e) {
            throw new BaseException(1054, e);
        }
    }

    public void ix() throws IOException {
        this.ix.ix();
    }
}
