package com.miui.zeus.mimo.sdk;

import android.media.MediaPlayer;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
final /* synthetic */ class j$$Lambda$2 implements MediaPlayer.OnCompletionListener {
    private final j arg$1;

    private j$$Lambda$2(j jVar) {
        this.arg$1 = jVar;
    }

    public static MediaPlayer.OnCompletionListener lambdaFactory$(j jVar) {
        return new j$$Lambda$2(jVar);
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public void onCompletion(MediaPlayer mediaPlayer) {
        this.arg$1.b(mediaPlayer);
    }
}
