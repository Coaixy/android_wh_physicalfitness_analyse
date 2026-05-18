package com.yfanads.android.libs.net;

import android.text.TextUtils;
import android.util.Log;
import com.huawei.hms.framework.common.ContainerUtils;
import com.yfanads.android.libs.net.RequestTask;
import com.yfanads.android.libs.utils.NamedThreadFactory;
import com.yfanads.android.libs.utils.RejectedExeHandler;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class RequestTask {
    private static final int CORE_POOL_SIZE;
    private static final Dispatcher DISPATCHER;
    private static final long KEEP_ALIVE_TIME = 60;
    public static final String TAG = "RequestTask";
    private static final ThreadPoolExecutor THREAD_POOL;

    public static final class Dispatcher {
        private static final int MAX_REQUESTS = 6;
        private final Deque<Runnable> readyQueue;
        private final Set<Runnable> runningJobs;
        private static final String KEY = "rtNetwork";
        private static final ThreadPoolExecutor THREAD_RT_POOL = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60, TimeUnit.SECONDS, new SynchronousQueue(), new NamedThreadFactory(KEY), new RejectedExeHandler(KEY));

        private Dispatcher() {
            this.readyQueue = new ArrayDeque();
            this.runningJobs = new HashSet();
        }

        private void promoteCalls() {
            while (this.runningJobs.size() < 6 && !this.readyQueue.isEmpty()) {
                StringBuilder sb = new StringBuilder("finished: run");
                sb.append(this.runningJobs.size());
                sb.append("|queue");
                sb.append(this.readyQueue.size());
                Runnable removeFirst = this.readyQueue.removeFirst();
                this.runningJobs.add(removeFirst);
                THREAD_RT_POOL.execute(removeFirst);
            }
        }

        public synchronized void enqueue(Runnable runnable) {
            try {
                if (this.runningJobs.size() < 6) {
                    this.runningJobs.add(runnable);
                    THREAD_RT_POOL.execute(runnable);
                    StringBuilder sb = new StringBuilder("enqueue: run");
                    sb.append(this.runningJobs.size());
                    sb.append("|queue");
                    sb.append(this.readyQueue.size());
                } else {
                    this.readyQueue.addLast(runnable);
                }
            } catch (Throwable th) {
                throw th;
            }
        }

        public synchronized void finished(Runnable runnable) {
            if (this.runningJobs.remove(runnable)) {
                promoteCalls();
            } else {
                Log.e(KEY, "runningJobs is not task, return. ");
            }
        }
    }

    static {
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        CORE_POOL_SIZE = availableProcessors;
        THREAD_POOL = new ThreadPoolExecutor(availableProcessors > 0 ? availableProcessors * 3 : 3, availableProcessors * 4, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new NamedThreadFactory("network"), new RejectedExeHandler("network"));
        DISPATCHER = new Dispatcher();
    }

    public RequestTask() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getPostBody(Map<String, String> map, String str) {
        if (map != null) {
            return getPostBodyFormParameMap(map);
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return str;
    }

    private String getPostBodyFormParameMap(Map<String, String> map) {
        StringBuilder sb = new StringBuilder();
        try {
            boolean z = true;
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (z) {
                    z = false;
                } else {
                    sb.append("&");
                }
                sb.append(URLEncoder.encode(entry.getKey(), "UTF-8"));
                sb.append(ContainerUtils.KEY_VALUE_DELIMITER);
                sb.append(URLEncoder.encode(entry.getValue(), "UTF-8"));
            }
            return sb.toString();
        } catch (UnsupportedEncodingException unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getPostBodyType(Map<String, String> map, String str) {
        if (map == null && !TextUtils.isEmpty(str)) {
            return "application/json;charset=utf-8";
        }
        return null;
    }

    private String getUrl(String str, Map<String, String> map) {
        if (map == null) {
            return str;
        }
        StringBuilder sb = new StringBuilder(str + "?");
        for (String str2 : map.keySet()) {
            sb.append(str2);
            sb.append(ContainerUtils.KEY_VALUE_DELIMITER);
            sb.append(map.get(str2));
            sb.append("&");
        }
        return sb.toString().substring(0, r4.length() - 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$isNetAvailability$1(String str, Map map, NetCallBack netCallBack) {
        try {
            if (new BaseRequest().isNetAvailability(str, map)) {
                netCallBack.onSuccess();
            } else {
                netCallBack.onError(UrlConst.ERROR_CODE, "network error");
            }
        } catch (Exception e) {
            Log.e(TAG, "isNetAvailability: " + e.getMessage());
            netCallBack.onError(new BaseResponse(UrlConst.ERROR_CODE, e));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$urlHttpGet$0(String str, Map map, Map map2, NetCallBack netCallBack) {
        try {
            BaseResponse data = new BaseRequest().getData(getUrl(str, map), map2);
            if (data.code == 200) {
                netCallBack.onSuccess(data);
            } else {
                netCallBack.onError(data);
            }
        } catch (Exception e) {
            Log.e(TAG, "urlHttpGet: " + e.getMessage());
            netCallBack.onError(new BaseResponse(UrlConst.ERROR_CODE, e));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$urlHttpPost$2(String str, Map map, String str2, Map map2, NetCallBack netCallBack) {
        try {
            BaseResponse postData = new BaseRequest().postData(str, getPostBody(map, str2), getPostBodyType(map, str2), map2);
            if (postData.code == 200) {
                netCallBack.onSuccess(postData);
            } else {
                netCallBack.onError(postData);
            }
        } catch (Exception e) {
            Log.e(TAG, "urlHttpPost: " + e.getMessage());
            netCallBack.onError(new BaseResponse(UrlConst.ERROR_CODE, e));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$urlHttpUploadFile$3(String str, File file, List list, Map map, String str2, String str3, String str4, Map map2, Map map3, NetCallBack netCallBack) {
        try {
            BaseResponse uploadFile = new BaseRequest().uploadFile(str, file, list, map, str2, str3, str4, map2, map3, netCallBack);
            if (uploadFile.code == 200) {
                netCallBack.onSuccess(uploadFile);
            } else {
                netCallBack.onError(uploadFile);
            }
        } catch (Exception e) {
            Log.e(TAG, "urlHttpUploadFile: " + e.getMessage());
        }
    }

    private void urlHttpGet(final String str, final Map<String, String> map, final Map<String, String> map2, final NetCallBack<?> netCallBack) {
        THREAD_POOL.submit(new Runnable() { // from class: go0
            @Override // java.lang.Runnable
            public final void run() {
                RequestTask.this.lambda$urlHttpGet$0(str, map, map2, netCallBack);
            }
        });
    }

    private void urlHttpPost(final String str, final Map<String, String> map, final String str2, final Map<String, String> map2, final NetCallBack<?> netCallBack) {
        THREAD_POOL.submit(new Runnable() { // from class: io0
            @Override // java.lang.Runnable
            public final void run() {
                RequestTask.this.lambda$urlHttpPost$2(str, map, str2, map2, netCallBack);
            }
        });
    }

    private void urlHttpPostByTry(final String str, final Map<String, String> map, final String str2, final Map<String, String> map2, final NetCallBack<?> netCallBack) {
        DISPATCHER.enqueue(new Runnable() { // from class: com.yfanads.android.libs.net.RequestTask.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    try {
                        BaseResponse postDataByRetry = new BaseRequest().postDataByRetry(str, RequestTask.this.getPostBody(map, str2), RequestTask.this.getPostBodyType(map, str2), map2);
                        if (postDataByRetry.code == 200) {
                            netCallBack.onSuccess(postDataByRetry);
                        } else {
                            netCallBack.onError(postDataByRetry);
                        }
                    } catch (Exception e) {
                        Log.e(RequestTask.TAG, "urlHttpPostByTry: " + e.getMessage());
                        netCallBack.onError(new BaseResponse(UrlConst.ERROR_CODE, e));
                    }
                    RequestTask.DISPATCHER.finished(this);
                } catch (Throwable th) {
                    RequestTask.DISPATCHER.finished(this);
                    throw th;
                }
            }
        });
    }

    private void urlHttpUploadFile(final String str, final File file, final List<File> list, final Map<String, File> map, final String str2, final String str3, final String str4, final Map<String, String> map2, final Map<String, String> map3, final NetCallBack<?> netCallBack) {
        THREAD_POOL.submit(new Runnable() { // from class: ho0
            @Override // java.lang.Runnable
            public final void run() {
                RequestTask.lambda$urlHttpUploadFile$3(str, file, list, map, str2, str3, str4, map2, map3, netCallBack);
            }
        });
    }

    public void isNetAvailability(final String str, final Map<String, String> map, final NetCallBack<?> netCallBack) {
        THREAD_POOL.submit(new Runnable() { // from class: fo0
            @Override // java.lang.Runnable
            public final void run() {
                RequestTask.lambda$isNetAvailability$1(str, map, netCallBack);
            }
        });
    }

    public RequestTask(String str, File file, List<File> list, Map<String, File> map, String str2, String str3, String str4, Map<String, String> map2, Map<String, String> map3, NetCallBack<?> netCallBack) {
        urlHttpUploadFile(str, file, list, map, str2, str3, str4, map2, map3, netCallBack);
    }

    public RequestTask(String str, String str2, Map<String, String> map, Map<String, String> map2, NetCallBack<?> netCallBack) {
        str.getClass();
        if (str.equals("GET")) {
            urlHttpGet(str2, map, map2, netCallBack);
        } else if (str.equals("POST")) {
            urlHttpPost(str2, map, null, map2, netCallBack);
        }
    }

    public RequestTask(String str, String str2, Map<String, String> map, boolean z, NetCallBack<?> netCallBack) {
        if (z) {
            urlHttpPostByTry(str, null, str2, map, netCallBack);
        } else {
            urlHttpPost(str, null, str2, map, netCallBack);
        }
    }
}
