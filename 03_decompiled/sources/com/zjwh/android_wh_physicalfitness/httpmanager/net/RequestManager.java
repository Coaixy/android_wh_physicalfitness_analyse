package com.zjwh.android_wh_physicalfitness.httpmanager.net;

import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.paging.CachedPagingDataKt;
import androidx.paging.Pager;
import androidx.paging.PagingConfig;
import androidx.paging.PagingData;
import androidx.paging.PagingSource;
import androidx.paging.PagingState;
import com.huawei.openalliance.ad.constant.br;
import com.igexin.push.core.b;
import com.zjwh.android_wh_physicalfitness.httpmanager.entity.AppPagingConfig;
import com.zjwh.android_wh_physicalfitness.httpmanager.entity.BasicBean;
import com.zjwh.android_wh_physicalfitness.httpmanager.entity.DownloadState;
import com.zjwh.android_wh_physicalfitness.httpmanager.entity.HttpResult;
import com.zjwh.android_wh_physicalfitness.httpmanager.entity.ListWrapper;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import okhttp3.MultipartBody;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0007\u001a\u00020\bJ5\u0010\t\u001a\u00020\b\"\u0004\b\u0000\u0010\n2\"\u0010\u000b\u001a\u001e\b\u0001\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\n0\u000e0\r\u0012\u0006\u0012\u0004\u0018\u00010\u00010\f¢\u0006\u0002\u0010\u000fJ=\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011\"\u0004\b\u0000\u0010\n2\u001c\u0010\u000b\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\r\u0012\u0006\u0012\u0004\u0018\u00010\u00010\f2\u0006\u0010\u0014\u001a\u00020\u0015¢\u0006\u0002\u0010\u0016J0\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u00152\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\fH\u0086\bø\u0001\u0000JA\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\n0\u001c0\u0011\"\u0004\b\u0000\u0010\n2\"\u0010\u000b\u001a\u001e\b\u0001\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\n0\u000e0\r\u0012\u0006\u0012\u0004\u0018\u00010\u00010\f¢\u0006\u0002\u0010\u001dJ]\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\n0\u001c0\u0011\"\u0004\b\u0000\u0010\n2\"\u0010\u000b\u001a\u001e\b\u0001\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\n0\u000e0\r\u0012\u0006\u0012\u0004\u0018\u00010\u00010\f2\u0010\b\u0002\u0010\u001e\u001a\n\u0012\u0004\u0012\u0002H\n\u0018\u00010\u001f2\b\b\u0002\u0010 \u001a\u00020\u0005¢\u0006\u0002\u0010!JS\u0010\"\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\n0\u001c0\u0011\"\u0004\b\u0000\u0010\n2\"\u0010\u000b\u001a\u001e\b\u0001\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\n0\u000e0\r\u0012\u0006\u0012\u0004\u0018\u00010\u00010\f2\u0010\b\u0002\u0010\u001e\u001a\n\u0012\u0004\u0012\u0002H\n\u0018\u00010\u001f¢\u0006\u0002\u0010#J;\u0010$\u001a\b\u0012\u0004\u0012\u0002H\n0\u001c\"\u0004\b\u0000\u0010\n2\"\u0010\u000b\u001a\u001e\b\u0001\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\n0\u000e0\r\u0012\u0006\u0012\u0004\u0018\u00010\u00010\f¢\u0006\u0002\u0010%Ja\u0010&\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\n0\u001c0\u0011\"\u0004\b\u0000\u0010\n27\u0010\u000b\u001a3\b\u0001\u0012\u0013\u0012\u00110(¢\u0006\f\b)\u0012\b\b*\u0012\u0004\b\b(+\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\n0\u000e0\r\u0012\u0006\u0012\u0004\u0018\u00010\u00010'2\u0006\u0010\u0019\u001a\u00020\u0015H\u0086@¢\u0006\u0002\u0010,JX\u0010-\u001a\b\u0012\u0004\u0012\u0002H\n0\u001c\"\u0004\b\u0000\u0010\n27\u0010\u000b\u001a3\b\u0001\u0012\u0013\u0012\u00110(¢\u0006\f\b)\u0012\b\b*\u0012\u0004\b\b(+\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\n0\u000e0\r\u0012\u0006\u0012\u0004\u0018\u00010\u00010'2\u0006\u0010\u0019\u001a\u00020\u0015¢\u0006\u0002\u0010.J}\u0010/\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H1000\u0011\"\b\b\u0000\u00102*\u00020\u0001\"\b\b\u0001\u00101*\u00020\u0001*\u0002032\b\b\u0002\u00104\u001a\u0002052\n\b\u0002\u00106\u001a\u0004\u0018\u0001H224\u00107\u001a0\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H208\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H2\u0012\u0004\u0012\u0002H1090\r\u0012\u0006\u0012\u0004\u0018\u00010\u00010'H\u0002¢\u0006\u0002\u0010:Jn\u0010;\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\n000\u0011\"\b\b\u0000\u0010\n*\u00020\u0001*\u0002032\b\b\u0002\u00104\u001a\u0002052=\u0010<\u001a9\b\u0001\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b)\u0012\b\b*\u0012\u0004\b\b(=\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\n0>0\u000e0\r\u0012\u0006\u0012\u0004\u0018\u00010\u00010'¢\u0006\u0002\u0010?R\u001a\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006@"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/httpmanager/net/RequestManager;", "", "()V", "jobMap", "Ljava/util/concurrent/ConcurrentHashMap;", "", "Lkotlinx/coroutines/Job;", "cancelAllRequests", "", "cancelRequest", ExifInterface.GPS_DIRECTION_TRUE, "requestServer", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "Lcom/zjwh/android_wh_physicalfitness/httpmanager/entity/BasicBean;", "(Lkotlin/jvm/functions/Function1;)V", "downloadFileAsync", "Lkotlinx/coroutines/flow/Flow;", "Lcom/zjwh/android_wh_physicalfitness/httpmanager/entity/DownloadState;", "Lokhttp3/ResponseBody;", "destinationFile", "Ljava/io/File;", "(Lkotlin/jvm/functions/Function1;Ljava/io/File;)Lkotlinx/coroutines/flow/Flow;", "saveToFile", "responseBody", "file", "progressListener", "sendRequest", "Lcom/zjwh/android_wh_physicalfitness/httpmanager/entity/HttpResult;", "(Lkotlin/jvm/functions/Function1;)Lkotlinx/coroutines/flow/Flow;", br.f.s, "Lcom/zjwh/android_wh_physicalfitness/httpmanager/net/HttpCallback;", "errorCode", "(Lkotlin/jvm/functions/Function1;Lcom/zjwh/android_wh_physicalfitness/httpmanager/net/HttpCallback;I)Lkotlinx/coroutines/flow/Flow;", "sendRequestBd", "(Lkotlin/jvm/functions/Function1;Lcom/zjwh/android_wh_physicalfitness/httpmanager/net/HttpCallback;)Lkotlinx/coroutines/flow/Flow;", "sendRequestSync", "(Lkotlin/jvm/functions/Function1;)Lcom/zjwh/android_wh_physicalfitness/httpmanager/entity/HttpResult;", "uploadFileAsync", "Lkotlin/Function2;", "Lokhttp3/MultipartBody$Part;", "Lkotlin/ParameterName;", "name", "filePart", "(Lkotlin/jvm/functions/Function2;Ljava/io/File;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "uploadFileSync", "(Lkotlin/jvm/functions/Function2;Ljava/io/File;)Lcom/zjwh/android_wh_physicalfitness/httpmanager/entity/HttpResult;", "pager", "Landroidx/paging/PagingData;", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "K", "Landroidx/lifecycle/ViewModel;", b.X, "Lcom/zjwh/android_wh_physicalfitness/httpmanager/entity/AppPagingConfig;", "initialKey", "loadData", "Landroidx/paging/PagingSource$LoadParams;", "Landroidx/paging/PagingSource$LoadResult;", "(Landroidx/lifecycle/ViewModel;Lcom/zjwh/android_wh_physicalfitness/httpmanager/entity/AppPagingConfig;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/flow/Flow;", "simplePager", "callAction", "page", "Lcom/zjwh/android_wh_physicalfitness/httpmanager/entity/ListWrapper;", "(Landroidx/lifecycle/ViewModel;Lcom/zjwh/android_wh_physicalfitness/httpmanager/entity/AppPagingConfig;Lkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/flow/Flow;", "httpManager_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRequestManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RequestManager.kt\ncom/zjwh/android_wh_physicalfitness/httpmanager/net/RequestManager\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,551:1\n215#2,2:552\n*S KotlinDebug\n*F\n+ 1 RequestManager.kt\ncom/zjwh/android_wh_physicalfitness/httpmanager/net/RequestManager\n*L\n546#1:552,2\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class RequestManager {

    @NotNull
    public static final RequestManager INSTANCE = new RequestManager();

    @NotNull
    private static final ConcurrentHashMap<Integer, Job> jobMap = new ConcurrentHashMap<>();

    private RequestManager() {
    }

    private final <K, V> Flow<PagingData<V>> pager(ViewModel viewModel, AppPagingConfig appPagingConfig, final K k, final Function2<? super PagingSource.LoadParams<K>, ? super Continuation<? super PagingSource.LoadResult<K, V>>, ? extends Object> function2) {
        int pageSize = appPagingConfig.getPageSize();
        int initialLoadSize = appPagingConfig.getInitialLoadSize();
        return CachedPagingDataKt.cachedIn(new Pager(new PagingConfig(pageSize, appPagingConfig.getPrefetchDistance(), appPagingConfig.getEnablePlaceholders(), initialLoadSize, appPagingConfig.getMaxSize(), 0, 32, null), k, new Function0<PagingSource<K, V>>() { // from class: com.zjwh.android_wh_physicalfitness.httpmanager.net.RequestManager$pager$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final PagingSource<K, V> invoke() {
                final Function2<PagingSource.LoadParams<K>, Continuation<? super PagingSource.LoadResult<K, V>>, Object> function22 = function2;
                final K k2 = k;
                return new PagingSource<K, V>() { // from class: com.zjwh.android_wh_physicalfitness.httpmanager.net.RequestManager$pager$1.1
                    @Override // androidx.paging.PagingSource
                    @Nullable
                    public K getRefreshKey(@NotNull PagingState<K, V> state) {
                        Intrinsics.checkNotNullParameter(state, "state");
                        return k2;
                    }

                    @Override // androidx.paging.PagingSource
                    @Nullable
                    public Object load(@NotNull PagingSource.LoadParams<K> loadParams, @NotNull Continuation<? super PagingSource.LoadResult<K, V>> continuation) {
                        return function22.invoke(loadParams, continuation);
                    }
                };
            }
        }).getFlow(), ViewModelKt.getViewModelScope(viewModel));
    }

    public static /* synthetic */ Flow pager$default(RequestManager requestManager, ViewModel viewModel, AppPagingConfig appPagingConfig, Object obj, Function2 function2, int i, Object obj2) {
        if ((i & 1) != 0) {
            appPagingConfig = new AppPagingConfig(0, 0, 0, 0, false, 31, null);
        }
        if ((i & 2) != 0) {
            obj = null;
        }
        return requestManager.pager(viewModel, appPagingConfig, obj, function2);
    }

    public static /* synthetic */ Flow sendRequest$default(RequestManager requestManager, Function1 function1, HttpCallback httpCallback, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            httpCallback = null;
        }
        if ((i2 & 4) != 0) {
            i = 10000;
        }
        return requestManager.sendRequest(function1, httpCallback, i);
    }

    public static /* synthetic */ Flow sendRequestBd$default(RequestManager requestManager, Function1 function1, HttpCallback httpCallback, int i, Object obj) {
        if ((i & 2) != 0) {
            httpCallback = null;
        }
        return requestManager.sendRequestBd(function1, httpCallback);
    }

    public static /* synthetic */ Flow simplePager$default(RequestManager requestManager, ViewModel viewModel, AppPagingConfig appPagingConfig, Function2 function2, int i, Object obj) {
        if ((i & 1) != 0) {
            appPagingConfig = new AppPagingConfig(0, 0, 0, 0, false, 31, null);
        }
        return requestManager.simplePager(viewModel, appPagingConfig, function2);
    }

    public final void cancelAllRequests() {
        Iterator<Map.Entry<Integer, Job>> it = jobMap.entrySet().iterator();
        while (it.hasNext()) {
            Job.DefaultImpls.cancel$default(it.next().getValue(), (CancellationException) null, 1, (Object) null);
        }
    }

    public final <T> void cancelRequest(@NotNull Function1<? super Continuation<? super BasicBean<T>>, ? extends Object> requestServer) {
        Intrinsics.checkNotNullParameter(requestServer, "requestServer");
        Job job = jobMap.get(Integer.valueOf(requestServer.hashCode()));
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
    }

    @NotNull
    public final <T> Flow<DownloadState> downloadFileAsync(@NotNull Function1<? super Continuation<? super ResponseBody>, ? extends Object> requestServer, @NotNull File destinationFile) {
        Intrinsics.checkNotNullParameter(requestServer, "requestServer");
        Intrinsics.checkNotNullParameter(destinationFile, "destinationFile");
        return FlowKt.flowOn(FlowKt.callbackFlow(new RequestManager$downloadFileAsync$1(requestServer, destinationFile, null)), Dispatchers.getIO());
    }

    public final void saveToFile(@NotNull ResponseBody responseBody, @NotNull File file, @NotNull Function1<? super Integer, Unit> progressListener) {
        Intrinsics.checkNotNullParameter(responseBody, "responseBody");
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(progressListener, "progressListener");
        long contentLength = responseBody.getContentLength();
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            InputStream byteStream = responseBody.byteStream();
            byte[] bArr = new byte[8192];
            int read = byteStream.read(bArr);
            int i = 0;
            int i2 = 0;
            while (read >= 0) {
                fileOutputStream.write(bArr, 0, read);
                i += read;
                read = byteStream.read(bArr);
                int i3 = (int) ((i * 100) / contentLength);
                if (i3 - i2 > 0) {
                    progressListener.invoke(Integer.valueOf(i3));
                    i2 = i3;
                }
            }
            Unit unit = Unit.INSTANCE;
            InlineMarker.finallyStart(1);
            CloseableKt.closeFinally(fileOutputStream, null);
            InlineMarker.finallyEnd(1);
        } finally {
        }
    }

    @NotNull
    public final <T> Flow<HttpResult<T>> sendRequest(@NotNull Function1<? super Continuation<? super BasicBean<T>>, ? extends Object> requestServer) {
        Intrinsics.checkNotNullParameter(requestServer, "requestServer");
        return FlowKt.flowOn(FlowKt.callbackFlow(new RequestManager$sendRequest$1(requestServer, null)), Dispatchers.getIO());
    }

    @NotNull
    public final <T> Flow<HttpResult<T>> sendRequestBd(@NotNull Function1<? super Continuation<? super BasicBean<T>>, ? extends Object> requestServer, @Nullable HttpCallback<T> listener) {
        Intrinsics.checkNotNullParameter(requestServer, "requestServer");
        return FlowKt.onEach(FlowKt.flowOn(FlowKt.callbackFlow(new RequestManager$sendRequestBd$1(requestServer, null)), Dispatchers.getIO()), new RequestManager$sendRequestBd$2(listener, null));
    }

    @NotNull
    public final <T> HttpResult<T> sendRequestSync(@NotNull Function1<? super Continuation<? super BasicBean<T>>, ? extends Object> requestServer) {
        Object runBlocking$default;
        Intrinsics.checkNotNullParameter(requestServer, "requestServer");
        runBlocking$default = BuildersKt__BuildersKt.runBlocking$default(null, new RequestManager$sendRequestSync$1(requestServer, null), 1, null);
        return (HttpResult) runBlocking$default;
    }

    @NotNull
    public final <T> Flow<PagingData<T>> simplePager(@NotNull ViewModel viewModel, @NotNull AppPagingConfig config, @NotNull Function2<? super Integer, ? super Continuation<? super BasicBean<ListWrapper<T>>>, ? extends Object> callAction) {
        Intrinsics.checkNotNullParameter(viewModel, "<this>");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(callAction, "callAction");
        return pager(viewModel, config, 0, new RequestManager$simplePager$1(callAction, null));
    }

    @Nullable
    public final <T> Object uploadFileAsync(@NotNull Function2<? super MultipartBody.Part, ? super Continuation<? super BasicBean<T>>, ? extends Object> function2, @NotNull File file, @NotNull Continuation<? super Flow<? extends HttpResult<? extends T>>> continuation) {
        return FlowKt.flowOn(FlowKt.callbackFlow(new RequestManager$uploadFileAsync$2(file, function2, null)), Dispatchers.getIO());
    }

    @NotNull
    public final <T> HttpResult<T> uploadFileSync(@NotNull Function2<? super MultipartBody.Part, ? super Continuation<? super BasicBean<T>>, ? extends Object> requestServer, @NotNull File file) {
        Object runBlocking$default;
        Intrinsics.checkNotNullParameter(requestServer, "requestServer");
        Intrinsics.checkNotNullParameter(file, "file");
        runBlocking$default = BuildersKt__BuildersKt.runBlocking$default(null, new RequestManager$uploadFileSync$1(file, requestServer, null), 1, null);
        return (HttpResult) runBlocking$default;
    }

    @NotNull
    public final <T> Flow<HttpResult<T>> sendRequest(@NotNull Function1<? super Continuation<? super BasicBean<T>>, ? extends Object> requestServer, @Nullable HttpCallback<T> listener, int errorCode) {
        Intrinsics.checkNotNullParameter(requestServer, "requestServer");
        return FlowKt.onEach(FlowKt.flowOn(FlowKt.callbackFlow(new RequestManager$sendRequest$2(requestServer, errorCode, null)), Dispatchers.getIO()), new RequestManager$sendRequest$3(listener, null));
    }
}
