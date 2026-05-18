package com.byazt.e;

import android.content.Context;
import com.byazt.us.ek;
import com.byazt.us.sl;
import java.util.concurrent.ConcurrentHashMap;

@com.byazt.od.st(st = {0, 1, 106, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class l {
    public static final ConcurrentHashMap<String, ix> st = new ConcurrentHashMap<>();

    public static synchronized void st(Context context, ek ekVar, sl.st stVar) {
        synchronized (l.class) {
            if (ekVar == null) {
                com.byazt.k.l.st(" url、dir and hash is must property   in VideoInfoModel");
                return;
            }
            ConcurrentHashMap<String, ix> concurrentHashMap = st;
            ix ixVar = concurrentHashMap.get(ekVar.getFileNameKey());
            if (ixVar == null) {
                ixVar = new ix(context, ekVar);
                concurrentHashMap.put(ekVar.getFileNameKey(), ixVar);
                ekVar.getPreloadSize();
                ekVar.getFileNameKey();
            }
            ixVar.st(stVar);
            ekVar.getPreloadSize();
            ekVar.getFileNameKey();
        }
    }

    public static synchronized void st(ek ekVar) {
        synchronized (l.class) {
            try {
                ix remove = st.remove(ekVar.getFileNameKey());
                if (remove != null) {
                    remove.st(true);
                }
                ekVar.getPreloadSize();
                ekVar.getFileNameKey();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
