package defpackage;

import android.media.MediaPlayer;
import com.zjwh.android_wh_physicalfitness.mvi.VideoPlayActivity;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final /* synthetic */ class j11 implements MediaPlayer.OnErrorListener {
    @Override // android.media.MediaPlayer.OnErrorListener
    public final boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
        boolean initView$lambda$0;
        initView$lambda$0 = VideoPlayActivity.initView$lambda$0(mediaPlayer, i, i2);
        return initView$lambda$0;
    }
}
