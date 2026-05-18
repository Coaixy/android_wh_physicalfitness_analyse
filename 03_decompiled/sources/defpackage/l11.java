package defpackage;

import android.media.MediaPlayer;
import com.zjwh.android_wh_physicalfitness.mvi.VideoPlayActivity;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final /* synthetic */ class l11 implements MediaPlayer.OnPreparedListener {
    public final /* synthetic */ VideoPlayActivity OooO00o;

    @Override // android.media.MediaPlayer.OnPreparedListener
    public final void onPrepared(MediaPlayer mediaPlayer) {
        VideoPlayActivity.initView$lambda$4(this.OooO00o, mediaPlayer);
    }
}
