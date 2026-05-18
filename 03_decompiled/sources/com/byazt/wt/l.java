package com.byazt.wt;

import com.acse.ottn.p3;
import com.byazt.gq.x;
import com.tencent.smtt.sdk.TbsListener;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.List;
import javax.net.ssl.SSLSocket;

@com.byazt.od.st(st = {0, 1, 916, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l extends eb {
    public final Class<?> eb;
    public final Method ix;
    public final Class<?> k;
    public final Method l;
    public final Method st;

    @com.byazt.od.st(st = {0, 1, 916, TbsListener.ErrorCode.INCR_UPDATE_FAIL})
    public static class st implements InvocationHandler {
        public String ix;
        public final List<String> l;
        public boolean st;

        public st(List<String> list) {
            this.l = list;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            String name = method.getName();
            Class<?> returnType = method.getReturnType();
            if (objArr == null) {
                objArr = com.byazt.jj.l.ix;
            }
            if (name.equals("supports") && Boolean.TYPE == returnType) {
                return Boolean.TRUE;
            }
            if (name.equals("unsupported") && Void.TYPE == returnType) {
                this.st = true;
                return null;
            }
            if (name.equals("protocols") && objArr.length == 0) {
                return this.l;
            }
            if ((name.equals("selectProtocol") || name.equals("select")) && String.class == returnType && objArr.length == 1) {
                Object obj2 = objArr[0];
                if (obj2 instanceof List) {
                    List list = (List) obj2;
                    int size = list.size();
                    for (int i = 0; i < size; i++) {
                        if (this.l.contains(list.get(i))) {
                            String str = (String) list.get(i);
                            this.ix = str;
                            return str;
                        }
                    }
                    String str2 = this.l.get(0);
                    this.ix = str2;
                    return str2;
                }
            }
            if ((!name.equals("protocolSelected") && !name.equals("selected")) || objArr.length != 1) {
                return method.invoke(this, objArr);
            }
            this.ix = (String) objArr[0];
            return null;
        }
    }

    public l(Method method, Method method2, Method method3, Class<?> cls, Class<?> cls2) {
        this.st = method;
        this.ix = method2;
        this.l = method3;
        this.k = cls;
        this.eb = cls2;
    }

    @Override // com.byazt.wt.eb
    public void ix(SSLSocket sSLSocket) {
        try {
            this.l.invoke(null, sSLSocket);
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw com.byazt.jj.l.st("unable to remove alpn", (Exception) e);
        }
    }

    @Override // com.byazt.wt.eb
    public void st(SSLSocket sSLSocket, String str, List<x> list) {
        try {
            this.st.invoke(null, sSLSocket, Proxy.newProxyInstance(eb.class.getClassLoader(), new Class[]{this.k, this.eb}, new st(eb.st(list))));
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw com.byazt.jj.l.st("unable to set alpn", (Exception) e);
        }
    }

    @Override // com.byazt.wt.eb
    public String st(SSLSocket sSLSocket) {
        try {
            st stVar = (st) Proxy.getInvocationHandler(this.ix.invoke(null, sSLSocket));
            boolean z = stVar.st;
            if (!z && stVar.ix == null) {
                eb.ix().st(4, "ALPN callback dropped: HTTP/2 is disabled. Is alpn-boot on the boot class path?", (Throwable) null);
                return null;
            }
            if (z) {
                return null;
            }
            return stVar.ix;
        } catch (IllegalAccessException e) {
            e = e;
            throw com.byazt.jj.l.st("unable to get selected protocol", e);
        } catch (InvocationTargetException e2) {
            e = e2;
            throw com.byazt.jj.l.st("unable to get selected protocol", e);
        }
    }

    public static eb st() {
        try {
            Class<?> cls = Class.forName("org.eclipse.jetty.alpn.ALPN");
            Class<?> cls2 = Class.forName("org.eclipse.jetty.alpn.ALPN$Provider");
            return new l(cls.getMethod("put", SSLSocket.class, cls2), cls.getMethod(p3.f, SSLSocket.class), cls.getMethod("remove", SSLSocket.class), Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider"), Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider"));
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
            return null;
        }
    }
}
