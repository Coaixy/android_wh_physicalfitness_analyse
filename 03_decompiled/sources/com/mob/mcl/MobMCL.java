package com.mob.mcl;

import android.content.Context;
import android.os.Bundle;
import cn.fly.mcl.FlyMCL;
import com.mob.mgs.OnIdChangeListener;
import com.mob.tools.proguard.EverythingKeeper;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class MobMCL implements EverythingKeeper {
    private static Map<TcpStatusListener, cn.fly.mcl.TcpStatusListener> listenerMap = new HashMap();

    public interface ELPMessageListener extends EverythingKeeper {
        boolean messageReceived(Bundle bundle);
    }

    public static void addBusinessMessageListener(int i, final BusinessMessageListener businessMessageListener) {
        if (businessMessageListener == null) {
            FlyMCL.addBusinessMessageListener(i, null);
        } else {
            FlyMCL.addBusinessMessageListener(i, businessMessageListener instanceof BusinessMessageCallback ? new cn.fly.mcl.BusinessMessageCallback() { // from class: com.mob.mcl.MobMCL.4
                @Override // cn.fly.mcl.BusinessMessageCallback
                public void messageReceived(int i2, int i3, String str, String str2) {
                    ((BusinessMessageCallback) BusinessMessageListener.this).messageReceived(i2, i3, str, str2);
                }
            } : new cn.fly.mcl.BusinessMessageListener() { // from class: com.mob.mcl.MobMCL.5
                @Override // cn.fly.mcl.BusinessMessageListener
                public void messageReceived(int i2, String str, String str2) {
                    BusinessMessageListener.this.messageReceived(i2, str, str2);
                }
            });
        }
    }

    public static void deleteMsg(String str) {
        FlyMCL.deleteMsg(str);
    }

    public static void getClientTcpStatus(final BusinessCallBack<Boolean> businessCallBack) {
        FlyMCL.getClientTcpStatus(new cn.fly.mcl.BusinessCallBack<Boolean>() { // from class: com.mob.mcl.MobMCL.3
            @Override // cn.fly.mcl.BusinessCallBack
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void callback(Boolean bool) {
                BusinessCallBack businessCallBack2 = BusinessCallBack.this;
                if (businessCallBack2 != null) {
                    businessCallBack2.callback(bool);
                }
            }
        });
    }

    public static long getCreateSuidTime() {
        return FlyMCL.getCreateSuidTime();
    }

    public static String getSuid() {
        return FlyMCL.getSuid();
    }

    public static void getTcpStatus(final BusinessCallBack<Boolean> businessCallBack) {
        FlyMCL.getTcpStatus(new cn.fly.mcl.BusinessCallBack<Boolean>() { // from class: com.mob.mcl.MobMCL.2
            @Override // cn.fly.mcl.BusinessCallBack
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void callback(Boolean bool) {
                BusinessCallBack businessCallBack2 = BusinessCallBack.this;
                if (businessCallBack2 != null) {
                    businessCallBack2.callback(bool);
                }
            }
        });
    }

    @Deprecated
    public static void initMCLink(Context context, String str, String str2) {
    }

    public static void registerTcpStatusListener(final TcpStatusListener tcpStatusListener) {
        if (tcpStatusListener == null) {
            FlyMCL.registerTcpStatusListener(null);
            return;
        }
        cn.fly.mcl.TcpStatusListener tcpStatusListener2 = listenerMap.get(tcpStatusListener);
        if (tcpStatusListener2 == null) {
            tcpStatusListener2 = new cn.fly.mcl.TcpStatusListener() { // from class: com.mob.mcl.MobMCL.6
                @Override // cn.fly.mcl.TcpStatusListener
                public void onStatus(cn.fly.mcl.TcpStatus tcpStatus) {
                    TcpStatus obtain = TcpStatus.obtain(10);
                    obtain.code = tcpStatus.code;
                    obtain.msg = tcpStatus.msg;
                    obtain.detailedMsg = tcpStatus.detailedMsg;
                    TcpStatusListener.this.onStatus(obtain);
                }
            };
            listenerMap.put(tcpStatusListener, tcpStatusListener2);
        }
        FlyMCL.registerTcpStatusListener(tcpStatusListener2);
    }

    public void unregisterTcpStatusListener(TcpStatusListener tcpStatusListener) {
        cn.fly.mcl.TcpStatusListener remove = listenerMap.remove(tcpStatusListener);
        if (remove != null) {
            FlyMCL.unregisterTcpStatusListener(remove);
        }
    }

    public static void getSuid(final OnIdChangeListener onIdChangeListener) {
        FlyMCL.getSuid(new cn.fly.mgs.OnIdChangeListener() { // from class: com.mob.mcl.MobMCL.1
            @Override // cn.fly.mgs.OnIdChangeListener
            public void onChanged(String str, String str2) {
                OnIdChangeListener onIdChangeListener2 = OnIdChangeListener.this;
                if (onIdChangeListener2 != null) {
                    onIdChangeListener2.onChanged(str, str2);
                }
            }
        });
    }
}
