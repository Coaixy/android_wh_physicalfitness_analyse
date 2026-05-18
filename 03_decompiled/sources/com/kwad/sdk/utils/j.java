package com.kwad.sdk.utils;

import android.annotation.TargetApi;
import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class j {
    private AudioManager aYA;
    private AudioManager.OnAudioFocusChangeListener bnw = new AudioManager.OnAudioFocusChangeListener() { // from class: com.kwad.sdk.utils.j.1
        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public final void onAudioFocusChange(final int i) {
            if (j.this.kl == null) {
                return;
            }
            by.postOnUiThread(new Runnable() { // from class: com.kwad.sdk.utils.j.1.1
                @Override // java.lang.Runnable
                public final void run() {
                    if (i < 0) {
                        j.this.kl.onAudioBeOccupied();
                    } else {
                        j.this.kl.onAudioBeReleased();
                    }
                }
            });
        }
    };
    private a kl;

    public interface a {
        void onAudioBeOccupied();

        void onAudioBeReleased();
    }

    public j(Context context) {
        this.aYA = (AudioManager) context.getSystemService("audio");
    }

    @TargetApi(26)
    private AudioFocusRequest Ul() {
        return new AudioFocusRequest.Builder(2).setAudioAttributes(new AudioAttributes.Builder().setLegacyStreamType(3).setUsage(1).setContentType(2).build()).setAcceptsDelayedFocusGain(false).setOnAudioFocusChangeListener(this.bnw).build();
    }

    public final boolean Uk() {
        AudioManager audioManager;
        try {
            if (this.bnw != null && (audioManager = this.aYA) != null) {
                if (1 == audioManager.requestAudioFocus(Ul())) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    public final void c(a aVar) {
        this.kl = aVar;
    }
}
