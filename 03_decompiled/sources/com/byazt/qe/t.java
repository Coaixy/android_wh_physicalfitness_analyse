package com.byazt.qe;

import android.content.Context;
import android.text.TextUtils;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_GET_FIRST_AUDIO_PTS, 71})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class t extends com.byazt.svo.st {
    public final float[] hu;
    public String wd;

    public t(Context context) {
        super(context);
        this.hu = new float[]{0.0f, 0.0f, 0.0f, 0.0f};
    }

    private void v(String str) {
        String[] split;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String trim = str.trim();
        if (trim.length() <= 2 || (split = trim.substring(1, trim.length() - 1).split(",")) == null || split.length != 4) {
            return;
        }
        for (int i = 0; i < split.length; i++) {
            String str2 = split[i];
            if (!TextUtils.isEmpty(str2)) {
                try {
                    this.hu[i] = Float.parseFloat(com.byazt.sc.st.st(str2.trim(), this.k));
                } catch (NumberFormatException e) {
                    com.byazt.hd.ax.st(e);
                }
            }
        }
    }

    @Override // com.byazt.svo.st, com.byazt.lr.st, com.byazt.lr.l
    public void ix() {
        v(this.wd);
        super.ix();
    }

    public float[] sp() {
        return this.hu;
    }

    @Override // com.byazt.lr.l
    public void st(String str, String str2) {
        if (TextUtils.equals(str, "clickableInteract")) {
            this.wd = str2;
        } else {
            super.st(str, str2);
        }
    }
}
