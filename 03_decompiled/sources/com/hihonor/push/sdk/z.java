package com.hihonor.push.sdk;

import android.content.ComponentName;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.hihonor.push.framework.aidl.DataBuffer;
import com.hihonor.push.framework.aidl.IMessageEntity;
import com.hihonor.push.framework.aidl.IPushInvoke;
import com.hihonor.push.framework.aidl.MessageCodec;
import com.hihonor.push.framework.aidl.entity.RequestHeader;
import com.hihonor.push.sdk.b0;
import com.hihonor.push.sdk.bean.RemoteServiceBean;
import com.hihonor.push.sdk.internal.HonorPushErrorEnum;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.Objects;
import java.util.Queue;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class z implements Handler.Callback {
    public static final z c = new z();

    /* renamed from: a, reason: collision with root package name */
    public final Handler f5217a;
    public final Map<w, a> b = new ConcurrentHashMap(5, 0.75f, 1);

    public static class b implements i0 {

        /* renamed from: a, reason: collision with root package name */
        public f1<?> f5219a;

        public b(f1<?> f1Var) {
            this.f5219a = f1Var;
        }
    }

    public z() {
        HandlerThread handlerThread = new HandlerThread("HonorApiManager");
        handlerThread.start();
        this.f5217a = new Handler(handlerThread.getLooper(), this);
    }

    public <TResult> a1<TResult> a(f1<TResult> f1Var) {
        n0<TResult> n0Var = new n0<>();
        f1Var.f5178a = n0Var;
        Handler handler = this.f5217a;
        handler.sendMessage(handler.obtainMessage(1, f1Var));
        return n0Var.f5193a;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        a aVar;
        int i = message.what;
        if (i != 1) {
            if (i != 2) {
                return false;
            }
            f1 f1Var = (f1) message.obj;
            w wVar = f1Var.d;
            if (wVar != null && this.b.containsKey(wVar) && (aVar = this.b.get(wVar)) != null) {
                synchronized (aVar) {
                    try {
                        aVar.b.remove(f1Var);
                        if (aVar.f5218a.peek() != null) {
                            if (aVar.b.peek() == null) {
                            }
                        }
                        aVar.a();
                        z.this.b.remove(aVar.e);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return true;
        }
        f1<?> f1Var2 = (f1) message.obj;
        w wVar2 = f1Var2.d;
        a aVar2 = this.b.get(wVar2);
        if (aVar2 == null) {
            aVar2 = new a(wVar2);
            this.b.put(wVar2, aVar2);
        }
        synchronized (aVar2) {
            try {
                com.hihonor.push.sdk.b.a(z.this.f5217a);
                if (((d0) aVar2.c).a()) {
                    aVar2.a(f1Var2);
                } else {
                    aVar2.f5218a.add(f1Var2);
                    HonorPushErrorEnum honorPushErrorEnum = aVar2.d;
                    if (honorPushErrorEnum == null || honorPushErrorEnum.getErrorCode() == 0) {
                        synchronized (aVar2) {
                            try {
                                com.hihonor.push.sdk.b.a(z.this.f5217a);
                                if (!((d0) aVar2.c).a() && ((d0) aVar2.c).f5173a.get() != 5) {
                                    d0 d0Var = (d0) aVar2.c;
                                    d0Var.getClass();
                                    int i2 = d0Var.f5173a.get();
                                    StringBuilder sb = new StringBuilder();
                                    sb.append("enter connect, connection Status: ");
                                    sb.append(i2);
                                    if (i2 != 3 && i2 != 5 && i2 != 4) {
                                        l lVar = l.e;
                                        int b2 = com.hihonor.push.sdk.b.b(lVar.a());
                                        if (b2 == HonorPushErrorEnum.SUCCESS.getErrorCode()) {
                                            d0Var.f5173a.set(5);
                                            RemoteServiceBean a2 = com.hihonor.push.sdk.b.a(lVar.a());
                                            f0 f0Var = new f0(a2);
                                            d0Var.d = f0Var;
                                            f0Var.b = new c0(d0Var);
                                            if (a2.checkServiceInfo()) {
                                                Intent intent = new Intent();
                                                String packageName = f0Var.f5177a.getPackageName();
                                                String packageAction = f0Var.f5177a.getPackageAction();
                                                String packageServiceName = f0Var.f5177a.getPackageServiceName();
                                                if (TextUtils.isEmpty(packageServiceName)) {
                                                    intent.setAction(packageAction);
                                                    intent.setPackage(packageName);
                                                } else {
                                                    intent.setComponent(new ComponentName(packageName, packageServiceName));
                                                }
                                                synchronized (f0.e) {
                                                    if (lVar.a().bindService(intent, f0Var, 1)) {
                                                        Handler handler = f0Var.c;
                                                        if (handler != null) {
                                                            handler.removeMessages(1001);
                                                        } else {
                                                            f0Var.c = new Handler(Looper.getMainLooper(), new e0(f0Var));
                                                        }
                                                        f0Var.c.sendEmptyMessageDelayed(1001, 10000L);
                                                    } else {
                                                        f0Var.d = true;
                                                        f0Var.a(8002001);
                                                    }
                                                }
                                            } else {
                                                Objects.toString(f0Var.f5177a);
                                                f0Var.a(8002004);
                                            }
                                        } else {
                                            d0Var.a(b2);
                                        }
                                    }
                                }
                            } catch (Throwable th2) {
                                throw th2;
                            } finally {
                            }
                        }
                    } else {
                        aVar2.a(aVar2.d);
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        return true;
    }

    public class a implements b0.a {

        /* renamed from: a, reason: collision with root package name */
        public final Queue<f1<?>> f5218a = new LinkedList();
        public final Queue<f1<?>> b = new LinkedList();
        public final b0 c = new d0(this);
        public HonorPushErrorEnum d = null;
        public final w e;

        public a(w wVar) {
            this.e = wVar;
        }

        public final synchronized void a(HonorPushErrorEnum honorPushErrorEnum) {
            try {
                com.hihonor.push.sdk.b.a(z.this.f5217a);
                Iterator<f1<?>> it = this.f5218a.iterator();
                while (it.hasNext()) {
                    it.next().b(honorPushErrorEnum.toApiException(), null);
                }
                this.f5218a.clear();
                this.d = honorPushErrorEnum;
                a();
                z.this.b.remove(this.e);
            } catch (Throwable th) {
                throw th;
            }
        }

        public final synchronized void b() {
            try {
                com.hihonor.push.sdk.b.a(z.this.f5217a);
                this.d = null;
                Iterator<f1<?>> it = this.f5218a.iterator();
                while (it.hasNext()) {
                    a(it.next());
                }
                this.f5218a.clear();
            } catch (Throwable th) {
                throw th;
            }
        }

        public final synchronized void a(f1<?> f1Var) {
            Type type;
            try {
                this.b.add(f1Var);
                b0 b0Var = this.c;
                b bVar = new b(f1Var);
                f1Var.getClass();
                Object obj = null;
                try {
                    Type genericSuperclass = f1Var.getClass().getGenericSuperclass();
                    Class cls = (genericSuperclass == null || (type = ((ParameterizedType) genericSuperclass).getActualTypeArguments()[0]) == null) ? null : (Class) type;
                    if (cls != null && !cls.isPrimitive()) {
                        obj = cls.newInstance();
                    }
                } catch (Exception e) {
                    c.a("In newResponseInstance, instancing exception." + e.getMessage());
                }
                h0 h0Var = new h0(obj, bVar);
                StringBuilder sb = new StringBuilder();
                sb.append("start transport parse. ");
                sb.append(f1Var.b);
                IPushInvoke iPushInvoke = ((d0) b0Var).b;
                String str = f1Var.b;
                RequestHeader requestHeader = f1Var.e;
                IMessageEntity iMessageEntity = f1Var.c;
                Bundle bundle = new Bundle();
                Bundle bundle2 = new Bundle();
                MessageCodec.formMessageEntity(requestHeader, bundle);
                MessageCodec.formMessageEntity(iMessageEntity, bundle2);
                DataBuffer dataBuffer = new DataBuffer(str, bundle, bundle2);
                if (iPushInvoke != null) {
                    try {
                        iPushInvoke.call(dataBuffer, h0Var);
                    } catch (Exception e2) {
                        e2.toString();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }

        public void a() {
            com.hihonor.push.sdk.b.a(z.this.f5217a);
            d0 d0Var = (d0) this.c;
            int i = d0Var.f5173a.get();
            StringBuilder sb = new StringBuilder();
            sb.append("enter disconnect, connection Status: ");
            sb.append(i);
            if (i != 3) {
                if (i != 5) {
                    return;
                }
                d0Var.f5173a.set(4);
            } else {
                f0 f0Var = d0Var.d;
                if (f0Var != null) {
                    f0Var.b();
                }
                d0Var.f5173a.set(1);
            }
        }
    }
}
