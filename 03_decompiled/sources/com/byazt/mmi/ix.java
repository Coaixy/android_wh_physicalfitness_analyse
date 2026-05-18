package com.byazt.mmi;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Handler;
import com.bytedance.pangle.log.ZeusLogger;
import com.bytedance.pangle.receiver.PluginBroadcastReceiver;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;

@com.byazt.od.st(st = {0, 1, 1052, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix {
    public static ix ix;
    public final Map<String, st> l = new ConcurrentHashMap();
    public final Map<PluginBroadcastReceiver, BroadcastReceiver> k = new ConcurrentHashMap();
    public final Set<Integer> st = new CopyOnWriteArraySet();

    @com.byazt.od.st(st = {0, 1, 1052, 29})
    public static class st {
        public final Set<PluginBroadcastReceiver> ix = new CopyOnWriteArraySet();
        public String st;

        public void registerReceiver(PluginBroadcastReceiver pluginBroadcastReceiver) {
            if (pluginBroadcastReceiver != null) {
                this.ix.add(pluginBroadcastReceiver);
            }
        }

        public void st(Context context, Intent intent) {
            Set<PluginBroadcastReceiver> set = this.ix;
            if (set == null || set.size() <= 0) {
                return;
            }
            for (PluginBroadcastReceiver pluginBroadcastReceiver : this.ix) {
                if (pluginBroadcastReceiver != null) {
                    try {
                        pluginBroadcastReceiver.onReceive(context, intent);
                    } catch (Throwable th) {
                        ZeusLogger.w(ZeusLogger.TAG_RECEIVER, "plugin-receiver->action:" + (intent != null ? intent.getAction() : "") + "[exception]:", th);
                    }
                }
            }
        }

        public void unregisterReceiver(PluginBroadcastReceiver pluginBroadcastReceiver) {
            if (pluginBroadcastReceiver != null) {
                try {
                    if (this.ix.size() > 0) {
                        this.ix.remove(pluginBroadcastReceiver);
                    }
                } catch (Throwable th) {
                    ZeusLogger.w(ZeusLogger.TAG_RECEIVER, "unregisterReceiver-plugin-receiver->action:" + this.st + "[exception]:", th);
                }
            }
        }
    }

    private ix() {
    }

    public static ix st() {
        if (ix == null) {
            synchronized (com.byazt.nnn.st.class) {
                try {
                    if (ix == null) {
                        ix = new ix();
                    }
                } finally {
                }
            }
        }
        return ix;
    }

    public Intent registerReceiver(Context context, PluginBroadcastReceiver pluginBroadcastReceiver, IntentFilter intentFilter) {
        if (intentFilter == null || intentFilter.actionsIterator() == null) {
            return null;
        }
        if (pluginBroadcastReceiver == null) {
            return (Build.VERSION.SDK_INT < 34 || context.getApplicationInfo().targetSdkVersion < 34) ? context.registerReceiver(null, intentFilter) : context.registerReceiver(null, intentFilter, 2);
        }
        BroadcastReceiverProxy broadcastReceiverProxy = new BroadcastReceiverProxy();
        Intent registerReceiver = (Build.VERSION.SDK_INT < 34 || context.getApplicationInfo().targetSdkVersion < 34) ? context.registerReceiver(broadcastReceiverProxy, intentFilter) : context.registerReceiver(broadcastReceiverProxy, intentFilter, 2);
        this.k.put(pluginBroadcastReceiver, broadcastReceiverProxy);
        st(intentFilter, pluginBroadcastReceiver);
        return registerReceiver;
    }

    public void unregisterReceiver(Context context, PluginBroadcastReceiver pluginBroadcastReceiver) {
        Iterator<Map.Entry<String, st>> it = this.l.entrySet().iterator();
        while (it.hasNext()) {
            st value = it.next().getValue();
            if (value != null) {
                value.unregisterReceiver(pluginBroadcastReceiver);
            }
            BroadcastReceiver broadcastReceiver = this.k.get(pluginBroadcastReceiver);
            if (broadcastReceiver != null) {
                try {
                    this.st.remove(Integer.valueOf(broadcastReceiver.hashCode()));
                    this.k.remove(pluginBroadcastReceiver);
                    context.unregisterReceiver(broadcastReceiver);
                } catch (Throwable th) {
                    ZeusLogger.w(ZeusLogger.TAG_RECEIVER, "unregisterReceiver-移除系统注册的广播发生异常:", th);
                }
            }
        }
    }

    public boolean st(int i) {
        return this.st.contains(Integer.valueOf(i));
    }

    private void st(IntentFilter intentFilter, PluginBroadcastReceiver pluginBroadcastReceiver) {
        if (intentFilter == null || intentFilter.actionsIterator() == null) {
            return;
        }
        Iterator<String> actionsIterator = intentFilter.actionsIterator();
        while (actionsIterator.hasNext()) {
            String next = actionsIterator.next();
            if (next != null) {
                st stVar = this.l.get(next);
                if (stVar != null) {
                    stVar.registerReceiver(pluginBroadcastReceiver);
                } else {
                    st stVar2 = new st();
                    stVar2.st = next;
                    stVar2.registerReceiver(pluginBroadcastReceiver);
                    this.l.put(next, stVar2);
                }
            }
        }
    }

    public Intent registerReceiver(Context context, PluginBroadcastReceiver pluginBroadcastReceiver, IntentFilter intentFilter, String str, Handler handler) {
        Intent registerReceiver;
        if (intentFilter == null || intentFilter.actionsIterator() == null) {
            return null;
        }
        if (pluginBroadcastReceiver == null) {
            if (Build.VERSION.SDK_INT >= 34 && context.getApplicationInfo().targetSdkVersion >= 34) {
                return context.registerReceiver(null, intentFilter, 2);
            }
            return context.registerReceiver(null, intentFilter);
        }
        BroadcastReceiverProxy broadcastReceiverProxy = new BroadcastReceiverProxy();
        if (Build.VERSION.SDK_INT >= 34 && context.getApplicationInfo().targetSdkVersion >= 34) {
            registerReceiver = context.registerReceiver(broadcastReceiverProxy, intentFilter, str, handler, 2);
        } else {
            registerReceiver = context.registerReceiver(broadcastReceiverProxy, intentFilter, str, handler);
        }
        this.k.put(pluginBroadcastReceiver, broadcastReceiverProxy);
        if (handler != null) {
            this.st.add(Integer.valueOf(broadcastReceiverProxy.hashCode()));
        }
        st(intentFilter, pluginBroadcastReceiver);
        return registerReceiver;
    }

    public void st(Context context, Intent intent) {
        st value;
        if (intent == null || intent.getAction() == null) {
            return;
        }
        String action = intent.getAction();
        Map<String, st> map = this.l;
        if (map == null || map.size() <= 0) {
            return;
        }
        for (Map.Entry<String, st> entry : this.l.entrySet()) {
            if (action.equals(entry.getKey()) && (value = entry.getValue()) != null) {
                value.st(context, intent);
            }
        }
    }

    public Intent registerReceiver(Context context, PluginBroadcastReceiver pluginBroadcastReceiver, IntentFilter intentFilter, int i) {
        if (intentFilter == null || intentFilter.actionsIterator() == null) {
            return null;
        }
        int i2 = Build.VERSION.SDK_INT;
        if (pluginBroadcastReceiver == null) {
            if (i2 >= 34 && context.getApplicationInfo().targetSdkVersion >= 34) {
                return context.registerReceiver(null, intentFilter, 2);
            }
            return context.registerReceiver(null, intentFilter);
        }
        BroadcastReceiverProxy broadcastReceiverProxy = new BroadcastReceiverProxy();
        Intent registerReceiver = context.registerReceiver(broadcastReceiverProxy, intentFilter, i);
        this.k.put(pluginBroadcastReceiver, broadcastReceiverProxy);
        st(intentFilter, pluginBroadcastReceiver);
        return registerReceiver;
    }

    public Intent registerReceiver(Context context, PluginBroadcastReceiver pluginBroadcastReceiver, IntentFilter intentFilter, String str, Handler handler, int i) {
        if (intentFilter == null || intentFilter.actionsIterator() == null) {
            return null;
        }
        int i2 = Build.VERSION.SDK_INT;
        if (pluginBroadcastReceiver == null) {
            if (i2 >= 34 && context.getApplicationInfo().targetSdkVersion >= 34) {
                return context.registerReceiver(null, intentFilter, 2);
            }
            return context.registerReceiver(null, intentFilter);
        }
        BroadcastReceiverProxy broadcastReceiverProxy = new BroadcastReceiverProxy();
        Intent registerReceiver = context.registerReceiver(broadcastReceiverProxy, intentFilter, str, handler, i);
        this.k.put(pluginBroadcastReceiver, broadcastReceiverProxy);
        if (handler != null) {
            this.st.add(Integer.valueOf(broadcastReceiverProxy.hashCode()));
        }
        st(intentFilter, pluginBroadcastReceiver);
        return registerReceiver;
    }
}
