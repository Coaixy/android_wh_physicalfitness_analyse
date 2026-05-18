package com.mob.tools.network;

import cn.fly.tools.network.NetCommunicator;
import com.mob.commons.MobProduct;
import com.mob.tools.network.NetworkHelper;
import com.mob.tools.proguard.PublicMemberKeeper;
import com.mob.tools.utils.HashonHelper;
import java.util.HashMap;
import java.util.concurrent.ThreadPoolExecutor;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class NetCommunicator implements PublicMemberKeeper {
    public static final String KEY_DUID = "duid";
    public static final String KEY_DUID_PREVIOUS = "duidPrevious";
    public static final String KEY_IS_MODIFIED = "isModified";

    /* renamed from: a, reason: collision with root package name */
    private final cn.fly.tools.network.NetCommunicator f7054a;

    public static class Callback<T> implements PublicMemberKeeper {
        public void onResultError(Throwable th) {
        }

        public void onResultOk(T t) {
        }
    }

    public static class NetworkError extends Exception implements PublicMemberKeeper {
        private static final long serialVersionUID = -8447657431687664787L;

        public NetworkError(String str) {
            super(str);
        }
    }

    public static class a<T> extends NetCommunicator.Callback<T> {

        /* renamed from: a, reason: collision with root package name */
        private final Callback f7055a;

        public a(Callback callback) {
            this.f7055a = callback;
        }

        @Override // cn.fly.tools.network.NetCommunicator.Callback
        public void onResultError(Throwable th) {
            if (th instanceof NetCommunicator.NetworkError) {
                this.f7055a.onResultError(new NetworkError(th.getMessage()));
            } else {
                this.f7055a.onResultError(th);
            }
        }

        @Override // cn.fly.tools.network.NetCommunicator.Callback
        public void onResultOk(T t) {
            this.f7055a.onResultOk(t);
        }
    }

    public NetCommunicator(int i, String str, String str2) {
        this.f7054a = new cn.fly.tools.network.NetCommunicator(i, str, str2);
    }

    private String a(HashMap<String, Object> hashMap) {
        if (hashMap == null) {
            return "{}";
        }
        String fromHashMap = HashonHelper.fromHashMap(hashMap);
        return fromHashMap.length() == 0 ? "{}" : fromHashMap;
    }

    public static String checkHttpRequestUrl(String str) {
        return cn.fly.tools.network.NetCommunicator.checkHRU(str);
    }

    public static String dynamicModifyUrl(String str) {
        return cn.fly.tools.network.NetCommunicator.dynaMU(str);
    }

    public static HashMap<String, String> getCommonDefaultHeaders() throws Throwable {
        return cn.fly.tools.network.NetCommunicator.getCommonDefaultHeaders();
    }

    public static synchronized String getDUID(MobProduct mobProduct) {
        String duid;
        synchronized (NetCommunicator.class) {
            duid = cn.fly.tools.network.NetCommunicator.getDUID(mobProduct);
        }
        return duid;
    }

    public static synchronized HashMap<String, Object> getDUIDWithModifyInfo(MobProduct mobProduct) {
        HashMap<String, Object> dUIDWithModifyInfo;
        synchronized (NetCommunicator.class) {
            dUIDWithModifyInfo = cn.fly.tools.network.NetCommunicator.getDUIDWithModifyInfo(mobProduct);
        }
        return dUIDWithModifyInfo;
    }

    public void addTcpIntercept(String str) {
        try {
            this.f7054a.addTcpIntercept(str);
        } catch (Throwable unused) {
        }
    }

    public void removeTcpIntercept(String str) {
        try {
            this.f7054a.removeTcpIntercept(str);
        } catch (Throwable unused) {
        }
    }

    public <T> void request(HashMap<String, Object> hashMap, String str, boolean z, Callback<T> callback) {
        request(true, null, hashMap, str, z, callback);
    }

    public <T> T requestSynchronized(HashMap<String, Object> hashMap, String str, boolean z) throws Throwable {
        try {
            return (T) this.f7054a.requestSynchronized((HashMap<String, String>) null, hashMap, str, z);
        } catch (NetCommunicator.NetworkError e) {
            throw new NetworkError(e.getMessage());
        }
    }

    public String requestSynchronizedGet(String str, HashMap<String, Object> hashMap, HashMap<String, String> hashMap2) throws Throwable {
        return this.f7054a.requestSynchronizedGet(str, hashMap, hashMap2);
    }

    public <T> T requestWithoutEncode(boolean z, HashMap<String, String> hashMap, HashMap<String, Object> hashMap2, String str, boolean z2) throws Throwable {
        try {
            return (T) this.f7054a.requestSynchronized(z, hashMap, hashMap2, str, z2);
        } catch (NetCommunicator.NetworkError e) {
            throw new NetworkError(e.getMessage());
        }
    }

    public void setThreadPool(ThreadPoolExecutor threadPoolExecutor) {
        this.f7054a.setThreadPool(threadPoolExecutor);
    }

    public <T> void request(HashMap<String, String> hashMap, HashMap<String, Object> hashMap2, String str, boolean z, Callback<T> callback) {
        request(true, hashMap, hashMap2, str, z, callback);
    }

    public NetCommunicator(int i, String str, String str2, NetworkHelper.NetworkTimeOut networkTimeOut) {
        this.f7054a = new cn.fly.tools.network.NetCommunicator(i, str, str2, NetworkHelper.getTimeoutWrapper(networkTimeOut));
    }

    public <T> void request(boolean z, HashMap<String, String> hashMap, HashMap<String, Object> hashMap2, String str, boolean z2, Callback<T> callback) {
        this.f7054a.request(z, hashMap, hashMap2, str, z2, new a(callback));
    }

    public <T> T requestSynchronized(HashMap<String, String> hashMap, HashMap<String, Object> hashMap2, String str, boolean z) throws Throwable {
        try {
            return (T) this.f7054a.requestSynchronized(true, hashMap, hashMap2, str, z);
        } catch (NetCommunicator.NetworkError e) {
            throw new NetworkError(e.getMessage());
        }
    }

    public <T> T requestSynchronized(String str, String str2, boolean z) throws Throwable {
        try {
            return (T) this.f7054a.requestSynchronized((HashMap<String, String>) null, str, str2, z);
        } catch (NetCommunicator.NetworkError e) {
            throw new NetworkError(e.getMessage());
        }
    }

    public <T> T requestSynchronized(HashMap<String, String> hashMap, String str, String str2, boolean z) throws Throwable {
        return (T) requestSynchronized(true, hashMap, str, str2, z);
    }

    public <T> T requestSynchronized(boolean z, HashMap<String, String> hashMap, HashMap<String, Object> hashMap2, String str, boolean z2) throws Throwable {
        try {
            return (T) this.f7054a.requestSynchronized(z, hashMap, a(hashMap2), str, z2);
        } catch (NetCommunicator.NetworkError e) {
            throw new NetworkError(e.getMessage());
        }
    }

    public <T> T requestSynchronized(boolean z, HashMap<String, String> hashMap, String str, String str2, boolean z2) throws Throwable {
        try {
            return (T) this.f7054a.requestSynchronized(z, hashMap, str, str2, z2);
        } catch (NetCommunicator.NetworkError e) {
            throw new NetworkError(e.getMessage());
        }
    }
}
