package com.byazt.ud;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;

@com.byazt.od.st(st = {0, 1, 240, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class k {
    public int st;

    @com.byazt.od.st(st = {0, 1, 240, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_SAVED_HOST_TIME})
    public class st extends BroadcastReceiver {
        private st() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            try {
                if ("android.intent.action.BATTERY_CHANGED".equals(intent.getAction())) {
                    k.this.st = (int) ((intent.getIntExtra("level", 0) * 100.0f) / intent.getIntExtra("scale", 100));
                }
            } catch (Throwable unused) {
            }
        }
    }

    public k(Context context) {
        try {
            st(context);
        } catch (Throwable unused) {
        }
    }

    private void st(Context context) {
        context.registerReceiver(new st(), new IntentFilter("android.intent.action.BATTERY_CHANGED"));
    }

    public int st() {
        return this.st;
    }
}
