package com.byazt.fs;

import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.os.Build;

@com.byazt.od.st(st = {0, 1, 735, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class st {
    public final AudioManager ix;
    public int st = -1;
    public int l = -1;
    public int k = -1;
    public final int eb = 15;
    public final int re = 0;

    public st(Context context) {
        this.ix = (AudioManager) context.getApplicationContext().getSystemService("audio");
    }

    private boolean eb() {
        for (AudioDeviceInfo audioDeviceInfo : this.ix.getDevices(3)) {
            int type = audioDeviceInfo.getType();
            if (type == 3 || type == 4 || type == 8 || type == 7) {
                return true;
            }
        }
        return false;
    }

    private boolean re() {
        return this.ix.isWiredHeadsetOn() && this.ix.isBluetoothA2dpOn();
    }

    public int ix() {
        try {
            int i = this.l;
            if (i != -1) {
                return i;
            }
            AudioManager audioManager = this.ix;
            int streamMaxVolume = audioManager != null ? audioManager.getStreamMaxVolume(3) : 15;
            this.l = streamMaxVolume;
            return streamMaxVolume;
        } catch (Throwable unused) {
            return 15;
        }
    }

    public boolean k() {
        return Build.VERSION.SDK_INT < 31 ? re() : eb();
    }

    public int l() {
        try {
            AudioManager audioManager = this.ix;
            if (audioManager != null) {
                return audioManager.getStreamVolume(3);
            }
            return -1;
        } catch (Throwable unused) {
            return -1;
        }
    }

    public int st() {
        try {
            int i = this.k;
            if (i != -1) {
                return i;
            }
            if (Build.VERSION.SDK_INT >= 28) {
                AudioManager audioManager = this.ix;
                this.k = audioManager != null ? audioManager.getStreamMinVolume(3) : 0;
            } else {
                this.k = 0;
            }
            return this.k;
        } catch (Throwable unused) {
            return 0;
        }
    }

    public int st(int i) {
        AudioManager audioManager = this.ix;
        if (audioManager == null) {
            return -1;
        }
        audioManager.setStreamVolume(3, i, 0);
        l();
        return i;
    }
}
