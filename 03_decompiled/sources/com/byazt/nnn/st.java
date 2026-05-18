package com.byazt.nnn;

import android.content.ComponentName;
import android.content.Intent;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.byazt.cjq.dm;
import com.byazt.cjq.eb;
import com.byazt.ip.re;
import com.bytedance.pangle.Zeus;
import com.bytedance.pangle.log.ZeusLogger;
import com.bytedance.pangle.plugin.Plugin;
import com.bytedance.pangle.plugin.PluginManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 777, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st extends eb.st {
    public static volatile st ix;
    public final HashMap<ComponentName, IBinder> l = new HashMap<>();
    public final HashMap<ComponentName, ix> k = new HashMap<>();
    public final C0236st<Intent> eb = new C0236st<>();
    public final HashMap<ComponentName, com.byazt.stl.st> re = new HashMap<>();
    public final HashSet<ComponentName> mi = new HashSet<>();
    public final HashSet<ComponentName> dm = new HashSet<>();
    public final List<Runnable> lg = new ArrayList();
    public final Handler st = new Handler(Looper.getMainLooper());

    @com.byazt.od.st(st = {0, 1, 777, 100})
    public class ix extends HashSet<dm> {
        public ix() {
        }

        @Override // java.util.HashSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@Nullable Object obj) {
            if (super.contains(obj)) {
                return true;
            }
            if (!(obj instanceof dm)) {
                return false;
            }
            Iterator<dm> it = iterator();
            while (it.hasNext()) {
                try {
                } catch (RemoteException e) {
                    re.st(e);
                }
                if (it.next().st() == ((dm) obj).st()) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.HashSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(@Nullable Object obj) {
            dm dmVar;
            if (super.remove(obj)) {
                return true;
            }
            Iterator it = iterator();
            while (true) {
                if (!it.hasNext()) {
                    dmVar = null;
                    break;
                }
                dmVar = (dm) it.next();
                try {
                } catch (RemoteException e) {
                    re.st(e);
                }
                if (dmVar.st() == ((dm) obj).st()) {
                    break;
                }
            }
            return super.remove(dmVar);
        }
    }

    @com.byazt.od.st(st = {0, 1, 777, 230})
    /* renamed from: com.byazt.nnn.st$st, reason: collision with other inner class name */
    public class C0236st<T> extends HashMap<dm, T> {
        public C0236st() {
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public boolean containsKey(@Nullable Object obj) {
            if (super.containsKey(obj)) {
                return true;
            }
            if (!(obj instanceof dm)) {
                return false;
            }
            Iterator<dm> it = keySet().iterator();
            while (it.hasNext()) {
                try {
                } catch (RemoteException e) {
                    re.st(e);
                }
                if (it.next().st() == ((dm) obj).st()) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        @Nullable
        public T remove(@Nullable Object obj) {
            dm dmVar;
            T t = (T) super.remove(obj);
            if (t != null) {
                return t;
            }
            Iterator<dm> it = keySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    dmVar = null;
                    break;
                }
                dmVar = it.next();
                try {
                } catch (RemoteException e) {
                    re.st(e);
                }
                if (dmVar.st() == ((dm) obj).st()) {
                    break;
                }
            }
            return (T) super.remove(dmVar);
        }
    }

    private st() {
    }

    private com.byazt.stl.st k(Intent intent, String str) {
        boolean z;
        ComponentName component = intent.getComponent();
        Plugin plugin = PluginManager.getInstance().getPlugin(str);
        try {
            z = Zeus.loadPlugin(str);
        } catch (Exception e) {
            e = e;
            z = false;
        }
        try {
            com.byazt.stl.st stVar = (com.byazt.stl.st) plugin.mClassLoader.loadClass(component.getClassName()).newInstance();
            stVar.attach(plugin);
            return stVar;
        } catch (Exception e2) {
            e = e2;
            ZeusLogger.errReport(ZeusLogger.TAG_SERVICE, "newServiceInstance failed! loadPlugin = ".concat(String.valueOf(z)), e);
            return null;
        }
    }

    @Override // com.byazt.cjq.eb.st, android.os.IInterface
    public IBinder asBinder() {
        return null;
    }

    @Override // com.byazt.cjq.eb
    public boolean bindService(final Intent intent, final dm dmVar, final int i, final String str) throws RemoteException {
        if (!Zeus.hasInit()) {
            this.lg.add(new Runnable() { // from class: com.byazt.nnn.st.7
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        st.this.ix(intent, dmVar, i, str);
                    } catch (RemoteException e) {
                        ZeusLogger.errReport(ZeusLogger.TAG_SERVICE, "pending bindService failed", e);
                    }
                }
            });
            return true;
        }
        Plugin plugin = Zeus.getPlugin(str);
        if (plugin.isLoaded()) {
            return st(intent, dmVar, i, str);
        }
        if (Zeus.loadPlugin(str)) {
            st(intent, dmVar, i, str);
            return true;
        }
        plugin.addBindServicePluginPendingTask(new Plugin.st() { // from class: com.byazt.nnn.st.6
            @Override // com.bytedance.pangle.plugin.Plugin.st
            public void st(int i2) throws RemoteException {
                st.this.st(intent, dmVar, i, str);
            }
        });
        return true;
    }

    public void l() {
        for (Runnable runnable : this.lg) {
            if (runnable != null) {
                this.st.post(runnable);
            }
        }
        this.lg.clear();
    }

    @Override // com.byazt.cjq.eb
    public ComponentName startService(final Intent intent, final String str) {
        if (Zeus.hasInit()) {
            Plugin plugin = Zeus.getPlugin(str);
            if (plugin.isLoaded()) {
                return st(intent, str);
            }
            plugin.addStartServicePluginPendingTask(new Plugin.st() { // from class: com.byazt.nnn.st.2
                @Override // com.bytedance.pangle.plugin.Plugin.st
                public void st(int i) throws RemoteException {
                    st.this.st(intent, str);
                }
            });
        } else {
            this.lg.add(new Runnable() { // from class: com.byazt.nnn.st.3
                @Override // java.lang.Runnable
                public void run() {
                    st.this.ix(intent, str);
                }
            });
        }
        return intent.getComponent();
    }

    @Override // com.byazt.cjq.eb
    public boolean stopService(final Intent intent, String str) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            ix().st(intent.getComponent());
            return true;
        }
        this.st.post(new Runnable() { // from class: com.byazt.nnn.st.4
            @Override // java.lang.Runnable
            public void run() {
                st.ix().st(intent.getComponent());
            }
        });
        return true;
    }

    @Override // com.byazt.cjq.eb
    public void unbindService(final dm dmVar) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            st(dmVar);
        } else {
            this.st.post(new Runnable() { // from class: com.byazt.nnn.st.8
                @Override // java.lang.Runnable
                public void run() {
                    st.this.st(dmVar);
                }
            });
        }
    }

    public static st ix() {
        if (ix == null) {
            synchronized (st.class) {
                try {
                    if (ix == null) {
                        ix = new st();
                    }
                } finally {
                }
            }
        }
        return ix;
    }

    private com.byazt.stl.st l(Intent intent, String str) {
        com.byazt.stl.st k = k(intent, str);
        if (k != null) {
            k.onCreate();
        }
        return k;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ComponentName st(final Intent intent, final String str) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return ix(intent, str);
        }
        this.st.post(new Runnable() { // from class: com.byazt.nnn.st.1
            @Override // java.lang.Runnable
            public void run() {
                st.this.ix(intent, str);
            }
        });
        return intent.getComponent();
    }

    private void l(ComponentName componentName) {
        com.byazt.stl.st remove = this.re.remove(componentName);
        this.dm.remove(componentName);
        this.l.remove(componentName);
        this.mi.remove(componentName);
        if (remove != null) {
            remove.onDestroy();
        }
    }

    public synchronized boolean st(ComponentName componentName) {
        if (!this.re.containsKey(componentName)) {
            return false;
        }
        this.dm.add(componentName);
        return ix(componentName);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized ComponentName ix(Intent intent, String str) {
        try {
            ComponentName component = intent.getComponent();
            if (!this.re.containsKey(component)) {
                com.byazt.stl.st l = l(intent, str);
                if (l == null) {
                    return component;
                }
                this.re.put(component, l);
                this.mi.add(component);
            }
            com.byazt.stl.st stVar = this.re.get(component);
            if (stVar != null) {
                stVar.onStartCommand(intent, 0, 0);
            }
            return component;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean st(final Intent intent, final dm dmVar, final int i, final String str) throws RemoteException {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return ix(intent, dmVar, i, str);
        }
        this.st.post(new Runnable() { // from class: com.byazt.nnn.st.5
            @Override // java.lang.Runnable
            public void run() {
                try {
                    st.this.ix(intent, dmVar, i, str);
                } catch (RemoteException e) {
                    ZeusLogger.errReport(ZeusLogger.TAG_SERVICE, "bindService failed", e);
                }
            }
        });
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void st(dm dmVar) {
        try {
            for (ComponentName componentName : this.k.keySet()) {
                ix ixVar = this.k.get(componentName);
                if (ixVar.contains(dmVar)) {
                    ixVar.remove(dmVar);
                    Intent remove = this.eb.remove(dmVar);
                    if (ixVar.size() == 0) {
                        this.k.remove(componentName);
                        com.byazt.stl.st stVar = this.re.get(componentName);
                        if (stVar != null) {
                            stVar.onUnbind(remove);
                        }
                    }
                    ix(componentName);
                    return;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private boolean ix(ComponentName componentName) {
        if (!this.mi.contains(componentName)) {
            if (this.k.get(componentName) != null) {
                return false;
            }
            l(componentName);
            return true;
        }
        if (!this.dm.contains(componentName) || this.k.containsKey(componentName)) {
            return false;
        }
        l(componentName);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized boolean ix(Intent intent, dm dmVar, int i, String str) throws RemoteException {
        try {
            ComponentName component = intent.getComponent();
            if (!this.re.containsKey(component)) {
                com.byazt.stl.st l = l(intent, str);
                if (l == null) {
                    return false;
                }
                this.re.put(component, l);
            }
            com.byazt.stl.st stVar = this.re.get(component);
            if (!this.l.containsKey(component)) {
                this.l.put(component, stVar.onBind(intent));
            }
            IBinder iBinder = this.l.get(component);
            if (iBinder != null) {
                if (this.k.containsKey(component)) {
                    if (!this.k.get(component).contains(dmVar)) {
                        this.k.get(component).add(dmVar);
                        this.eb.put(dmVar, intent);
                        dmVar.st(component, iBinder);
                    }
                } else {
                    ix ixVar = new ix();
                    ixVar.add(dmVar);
                    this.k.put(component, ixVar);
                    this.eb.put(dmVar, intent);
                    dmVar.st(component, iBinder);
                }
            }
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }
}
