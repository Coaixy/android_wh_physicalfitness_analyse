package com.byazt.qh;

import android.net.Uri;
import android.text.TextUtils;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.obs.services.internal.utils.Mimetypes;
import com.yfanads.android.libs.net.UrlHttpUtil;
import com.zjwh.android_wh_physicalfitness.config.PictureMimeType;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_VIDEO_FIRSTSEG_CONNECT_TIME, 104})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class m {

    public enum st {
        HTML(Mimetypes.MIMETYPE_HTML),
        CSS("text/css"),
        JS("application/x-javascript"),
        IMAGE(UrlHttpUtil.FILE_TYPE_IMAGE);

        public String eb;

        st(String str) {
            this.eb = str;
        }

        public String getType() {
            return this.eb;
        }
    }

    public static boolean ix(String str) {
        Uri parse;
        if (TextUtils.isEmpty(str) || (parse = Uri.parse(str)) == null) {
            return false;
        }
        String path = parse.getPath();
        if (TextUtils.isEmpty(path)) {
            return false;
        }
        return path.endsWith(".gif");
    }

    public static st st(String str) {
        st stVar = st.IMAGE;
        if (!TextUtils.isEmpty(str)) {
            try {
                String path = Uri.parse(str).getPath();
                if (path != null) {
                    if (path.endsWith(".css")) {
                        stVar = st.CSS;
                    } else if (path.endsWith(".js")) {
                        stVar = st.JS;
                    } else if (!path.endsWith(".jpg") && !path.endsWith(".gif") && !path.endsWith(PictureMimeType.PNG) && !path.endsWith(".jpeg") && !path.endsWith(".webp") && !path.endsWith(".bmp") && !path.endsWith(".ico") && path.endsWith(".html")) {
                        stVar = st.HTML;
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return stVar;
    }
}
