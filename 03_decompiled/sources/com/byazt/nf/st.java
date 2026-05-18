package com.byazt.nf;

import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import com.byazt.hv.jf;

@com.byazt.od.st(st = {0, 1, 788, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {
    public boolean eb;
    public AudioFocusRequest ix;
    public AudioManager.OnAudioFocusChangeListener k;
    public AudioManager l;
    public AudioAttributes st;

    public st() {
        this.eb = false;
        boolean yq = jf.ix().yq();
        this.eb = yq;
        if (yq) {
            this.k = new AudioManager.OnAudioFocusChangeListener() { // from class: com.byazt.nf.st.1
                @Override // android.media.AudioManager.OnAudioFocusChangeListener
                public void onAudioFocusChange(int i) {
                }
            };
            this.l = (AudioManager) jf.getContext().getSystemService("audio");
        }
    }

    public void ix() {
        AudioManager audioManager;
        if (this.eb && (audioManager = this.l) != null) {
            audioManager.abandonAudioFocusRequest(this.ix);
        }
    }

    public int st() {
        if (!this.eb) {
            return -1;
        }
        this.st = new AudioAttributes.Builder().setUsage(1).setContentType(2).build();
        AudioFocusRequest build = new AudioFocusRequest.Builder(2).setWillPauseWhenDucked(true).setAcceptsDelayedFocusGain(true).setOnAudioFocusChangeListener(this.k).setAudioAttributes(this.st).build();
        this.ix = build;
        AudioManager audioManager = this.l;
        if (audioManager != null) {
            return audioManager.requestAudioFocus(build);
        }
        return -1;
    }
}
