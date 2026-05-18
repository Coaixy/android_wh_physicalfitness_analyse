package com.byazt.br;

import android.util.SparseArray;
import com.byazt.hv.dm;
import com.byazt.hv.jf;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_RTC_MAX_JITTER_BUFFER_DELAY, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class k implements Function<SparseArray<Object>, Object> {
    public static volatile k st;

    private k() {
    }

    public static k st() {
        if (st == null) {
            st = new k();
        }
        return st;
    }

    @Override // java.util.function.Function
    /* renamed from: st, reason: merged with bridge method [inline-methods] */
    public Object apply(SparseArray<Object> sparseArray) {
        PluginValueSet ix = com.byazt.n.st.st(sparseArray).ix();
        int intValue = ix.intValue(-99999987);
        if (intValue == 10001) {
            dm.iy().v(ix.booleanValue(1));
        } else {
            if (intValue == 10002) {
                return Boolean.valueOf(dm.iy().d());
            }
            if (intValue == 10003) {
                jf.st().st((Function<SparseArray<Object>, Object>) ix.objectValue(0, Function.class));
            } else if (intValue == 10004) {
                Function<SparseArray<Object>, Object> function = (Function) ix.objectValue(0, Function.class);
                String str = (String) ix.objectValue(1, String.class);
                String str2 = (String) ix.objectValue(2, String.class);
                String str3 = (String) ix.objectValue(3, String.class);
                String str4 = (String) ix.objectValue(4, String.class);
                HashMap hashMap = new HashMap();
                hashMap.put("adtype", str2);
                hashMap.put("rit", str);
                hashMap.put("image_mode", str3);
                hashMap.put("preview_extra", str4);
                jf.st().st(hashMap, function);
            } else {
                if (intValue == 10005) {
                    com.byazt.n.st st2 = com.byazt.n.st.st();
                    st2.st(0, dm.iy().aa());
                    st2.st(1, dm.iy().n());
                    st2.st(2, dm.iy().tf());
                    st2.st(3, dm.iy().oy());
                    st2.st(4, dm.iy().qm());
                    return st2.ix().sparseArray();
                }
                if (intValue == 10006) {
                    jf.st().st((Map<String, Object>) ix.objectValue(0, Map.class), (Function<SparseArray<Object>, Object>) ix.objectValue(1, Function.class));
                } else if (intValue == 10007) {
                    dm.iy().st((dm.k) null);
                } else if (intValue == 10008) {
                    return Boolean.valueOf(dm.iy().uh());
                }
            }
        }
        return null;
    }
}
