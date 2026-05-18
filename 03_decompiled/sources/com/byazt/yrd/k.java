package com.byazt.yrd;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.byazt.bk.lg;
import com.byazt.cvx.l;
import com.byazt.cvx.t;
import com.byazt.hd.ax;
import com.byazt.yyx.sl;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.io.BufferedInputStream;
import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 156, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class k extends com.byazt.eox.dm<Long, Bitmap> {
    public final Map<Long, SoftReference<st>> st;

    @com.byazt.od.st(st = {0, 1, 156, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_RENDER_ERROR})
    public static class ix {
        public static k st = new k();
    }

    public interface st {
        void st(Bitmap bitmap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int ix(int i, int i2, BitmapFactory.Options options) {
        int i3 = options.outWidth;
        if (i3 > i || options.outHeight > i2) {
            return Math.min(Math.round(i3 / i), Math.round(options.outHeight / i2));
        }
        return 1;
    }

    private k() {
        super(8, 8);
        this.st = new HashMap();
    }

    public static k st() {
        return ix.st;
    }

    public void st(long j, @NonNull st stVar) {
        if (get(Long.valueOf(j)) != null) {
            stVar.st(get(Long.valueOf(j)));
        } else {
            this.st.put(Long.valueOf(j), new SoftReference<>(stVar));
        }
    }

    public void st(final long j, final long j2, final String str) {
        if (get(Long.valueOf(j)) != null) {
            SoftReference<st> remove = this.st.remove(Long.valueOf(j));
            if (remove == null || remove.get() == null) {
                return;
            }
            remove.get().st(get(Long.valueOf(j)));
            return;
        }
        if (TextUtils.isEmpty(str)) {
            mi.st(12, j2);
        } else {
            com.byazt.cvx.l.st((l.st<Object, R>) new l.st<Object, Object>() { // from class: com.byazt.yrd.k.2
                @Override // com.byazt.cvx.l.st
                public Object st(Object obj) {
                    BufferedInputStream bufferedInputStream;
                    Throwable th;
                    lg st2;
                    try {
                        st2 = com.byazt.juy.l.st(true, 0, str, null);
                    } catch (Exception e) {
                        e = e;
                        bufferedInputStream = null;
                    } catch (Throwable th2) {
                        bufferedInputStream = null;
                        th = th2;
                        com.byazt.eox.re.st(bufferedInputStream);
                        throw th;
                    }
                    if (st2 == null) {
                        com.byazt.eox.re.st(null);
                        return null;
                    }
                    bufferedInputStream = new BufferedInputStream(st2.st());
                    try {
                        try {
                            bufferedInputStream.mark(bufferedInputStream.available());
                            BitmapFactory.Options options = new BitmapFactory.Options();
                            options.inJustDecodeBounds = true;
                            BitmapFactory.decodeStream(bufferedInputStream, null, options);
                            int i = options.outWidth;
                            int i2 = options.outHeight;
                            int st3 = t.st(sl.getContext(), 60.0f);
                            options.inSampleSize = k.ix(st3, st3, options);
                            options.inJustDecodeBounds = false;
                            bufferedInputStream.reset();
                            Bitmap decodeStream = BitmapFactory.decodeStream(bufferedInputStream, null, options);
                            JSONObject jSONObject = new JSONObject();
                            try {
                                jSONObject.putOpt("ttdownloader_type", "load_bitmap");
                                jSONObject.putOpt("bm_original_w", Integer.valueOf(i));
                                jSONObject.putOpt("bm_original_h", Integer.valueOf(i2));
                                jSONObject.putOpt("bm_bytes", Integer.valueOf(decodeStream == null ? -1 : decodeStream.getByteCount()));
                            } catch (Exception e2) {
                                ax.st(e2);
                            }
                            com.byazt.lt.st.st().st("ttd_pref_monitor", jSONObject, j2);
                            k.this.put(Long.valueOf(j), decodeStream);
                            com.byazt.eox.re.st(bufferedInputStream);
                        } catch (Exception e3) {
                            e = e3;
                            com.byazt.uzz.l.st().st(e, "BitmapCache loadBitmap");
                            com.byazt.eox.re.st(bufferedInputStream);
                            return null;
                        }
                        return null;
                    } catch (Throwable th3) {
                        th = th3;
                        com.byazt.eox.re.st(bufferedInputStream);
                        throw th;
                    }
                }
            }, (Object) null).st(new l.st<Object, Object>() { // from class: com.byazt.yrd.k.1
                @Override // com.byazt.cvx.l.st
                public Object st(Object obj) {
                    SoftReference softReference = (SoftReference) k.this.st.remove(Long.valueOf(j));
                    if (softReference == null || softReference.get() == null) {
                        return null;
                    }
                    ((st) softReference.get()).st(k.this.get(Long.valueOf(j)));
                    return null;
                }
            }).st();
        }
    }
}
