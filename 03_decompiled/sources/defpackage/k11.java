package defpackage;

import android.media.MediaPlayer;
import com.zjwh.android_wh_physicalfitness.mvi.VideoPlayActivity;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final /* synthetic */ class k11 implements MediaPlayer.OnCompletionListener {
    public final /* synthetic */ VideoPlayActivity OooO00o;

    @Override // android.media.MediaPlayer.OnCompletionListener
    public final void onCompletion(MediaPlayer mediaPlayer) {
        VideoPlayActivity.initView$lambda$1(this.OooO00o, mediaPlayer);
    }
}
