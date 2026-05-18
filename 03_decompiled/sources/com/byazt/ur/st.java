package com.byazt.ur;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.IBinder;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Pair;
import com.baidu.mobads.sdk.api.IAdInterListener;
import com.byazt.hd.ax;
import com.byazt.ur.l;
import com.byazt.yyx.sl;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_DISABLE_ALGORITHM, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {
    public static String eb = "";
    public static String k = "";
    public static volatile st mi = null;
    public static String re = "";
    public l st;
    public Context v;
    public boolean dm = true;
    public boolean lg = false;
    public volatile boolean m = false;
    public final List<Pair<ix, k>> sl = new ArrayList();
    public final List<Object> ix = new ArrayList();
    public final ServiceConnection t = new ServiceConnection() { // from class: com.byazt.ur.st.1
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            synchronized (st.this.l) {
                try {
                    st.this.st(false);
                    st.this.st = l.st.st(iBinder);
                    st.this.l();
                    Iterator<Object> it = st.this.ix.iterator();
                    while (it.hasNext()) {
                        it.next();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            synchronized (st.this.l) {
                try {
                    st.this.st(false);
                    st stVar = st.this;
                    stVar.st = null;
                    Iterator<Object> it = stVar.ix.iterator();
                    while (it.hasNext()) {
                        it.next();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    };
    public String ax = "";
    public final Object l = new Object();

    private st() {
    }

    public static st st() {
        if (mi == null) {
            synchronized (st.class) {
                try {
                    if (mi == null) {
                        mi = new st();
                    }
                } finally {
                }
            }
        }
        return mi;
    }

    public void ix() {
        if (this.st != null) {
            this.v.unbindService(this.t);
            this.st = null;
        }
        this.ix.clear();
        this.sl.clear();
    }

    public boolean k() {
        return this.m;
    }

    public void l() {
        for (Pair<ix, k> pair : this.sl) {
            try {
                this.st.st((ix) pair.first, (k) pair.second);
            } catch (RemoteException e) {
                ax.st(e);
            }
        }
        this.sl.clear();
    }

    public boolean st(Context context, boolean z) {
        if (TextUtils.isEmpty(k)) {
            JSONObject lg = sl.lg();
            String optString = lg.optString("s");
            k = com.byazt.ho.l.st(lg.optString("q"), optString);
            eb = com.byazt.ho.l.st(lg.optString("u"), optString);
            re = com.byazt.ho.l.st(lg.optString(IAdInterListener.AdReqParam.WIDTH), optString);
        }
        this.lg = z;
        if (context == null) {
            return true;
        }
        this.v = context.getApplicationContext();
        if (TextUtils.isEmpty(re)) {
            re = this.v.getPackageName();
        }
        if (this.st != null || k()) {
            return true;
        }
        return this.v.bindService(st(context), this.t, 33);
    }

    public Intent st(Context context) {
        Intent intent = new Intent();
        intent.setAction(k);
        List<ResolveInfo> queryIntentServices = context.getPackageManager().queryIntentServices(intent, 0);
        if (queryIntentServices == null || queryIntentServices.size() != 1) {
            return null;
        }
        Iterator<ResolveInfo> it = queryIntentServices.iterator();
        while (it.hasNext()) {
            ServiceInfo serviceInfo = it.next().serviceInfo;
            String str = serviceInfo.packageName;
            String str2 = serviceInfo.name;
            if (eb.equals(str)) {
                ComponentName componentName = new ComponentName(str, str2);
                Intent intent2 = new Intent(intent);
                intent2.setComponent(componentName);
                return intent2;
            }
        }
        return null;
    }

    public void st(ix ixVar, k kVar) {
        synchronized (this.l) {
            try {
                ixVar.eb = re;
                if (TextUtils.isEmpty(ixVar.re)) {
                    ixVar.re = this.ax;
                }
                l lVar = this.st;
                if (lVar != null) {
                    try {
                        lVar.st(ixVar, kVar);
                    } catch (RemoteException e) {
                        ax.st(e);
                    }
                } else if (k() || st(this.v, this.lg)) {
                    this.sl.add(Pair.create(ixVar, kVar));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void st(boolean z) {
        this.m = z;
    }
}
