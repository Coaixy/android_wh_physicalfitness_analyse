package com.byazt.wt;

import com.byazt.gq.x;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;

@com.byazt.od.st(st = {0, 1, 916, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class ix extends eb {
    public final Method ix;
    public final Method st;

    public ix(Method method, Method method2) {
        this.st = method;
        this.ix = method2;
    }

    @Override // com.byazt.wt.eb
    public void st(SSLSocket sSLSocket, String str, List<x> list) {
        try {
            SSLParameters sSLParameters = sSLSocket.getSSLParameters();
            List<String> st = eb.st(list);
            this.st.invoke(sSLParameters, st.toArray(new String[st.size()]));
            sSLSocket.setSSLParameters(sSLParameters);
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw com.byazt.jj.l.st("unable to set ssl parameters", (Exception) e);
        }
    }

    @Override // com.byazt.wt.eb
    public String st(SSLSocket sSLSocket) {
        try {
            String str = (String) this.ix.invoke(sSLSocket, null);
            if (str != null) {
                if (!str.equals("")) {
                    return str;
                }
            }
            return null;
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw com.byazt.jj.l.st("unable to get selected protocols", (Exception) e);
        }
    }

    public static ix st() {
        try {
            return new ix(SSLParameters.class.getMethod("setApplicationProtocols", String[].class), SSLSocket.class.getMethod("getApplicationProtocol", null));
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }
}
