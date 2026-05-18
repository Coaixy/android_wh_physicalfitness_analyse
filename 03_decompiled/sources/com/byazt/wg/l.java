package com.byazt.wg;

import android.text.TextUtils;
import com.byazt.hd.lg;
import com.byazt.wg.st;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_DECODER_START_TIME, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class l<T, F extends com.byazt.wg.st> {
    public final Map<String, ix<T, F>> st = new ConcurrentHashMap();
    public final List<Object> ix = new CopyOnWriteArrayList();
    public Map<String, String> l = new ConcurrentHashMap();

    public interface st {
        void st(com.byazt.wg.st stVar);
    }

    public com.byazt.wg.st getContext(String str) {
        ix<T, F> ixVar;
        if (str == null || (ixVar = this.st.get(str)) == null) {
            return null;
        }
        return ixVar.getContext();
    }

    public String ix(String str) {
        String str2;
        String str3 = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        Iterator<String> it = this.l.keySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                str2 = null;
                break;
            }
            String next = it.next();
            if (!TextUtils.isEmpty(next) && str.contains(next)) {
                str2 = this.l.get(next);
                str3 = next;
                break;
            }
        }
        if (!TextUtils.isEmpty(str3)) {
            this.l.remove(str3);
        }
        return str2;
    }

    public void st(String str, st stVar) {
        ix<T, F> ixVar;
        if (stVar == null || str == null || (ixVar = this.st.get(str)) == null) {
            return;
        }
        stVar.st(ixVar.getContext());
    }

    public final void st(String str, eb<? extends com.byazt.wg.st> ebVar) {
        ix<T, F> ixVar;
        if (str == null || (ixVar = this.st.get(str)) == null) {
            return;
        }
        ixVar.st(ebVar);
    }

    private void st(final ix<?, ?> ixVar) {
        if (ixVar == null) {
            return;
        }
        lg.l().post(new Runnable() { // from class: com.byazt.wg.l.1
            @Override // java.lang.Runnable
            public void run() {
                Iterator it = l.this.ix.iterator();
                while (it.hasNext()) {
                    it.next();
                }
            }
        });
    }

    public void st(String str, ix<T, F> ixVar) {
        if (str != null && ixVar != null) {
            this.st.put(str, ixVar);
        }
        st((ix<?, ?>) ixVar);
    }

    public ix<T, F> st(String str) {
        if (str != null) {
            return this.st.get(str);
        }
        return null;
    }

    public void st(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        this.l.put(str, str2);
    }
}
