package androidx.camera.view;

import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.arch.core.util.Function;
import androidx.camera.core.impl.utils.Threads;
import androidx.camera.core.impl.utils.futures.Futures;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.core.util.Preconditions;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Objects;

@RequiresApi(api = 21)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
class PendingValue<T> {

    @Nullable
    private CallbackToFutureAdapter.Completer<Void> mCompleter;

    @Nullable
    private ListenableFuture<Void> mListenableFuture;

    @Nullable
    private T mValue;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$setValue$0(Object obj, CallbackToFutureAdapter.Completer completer) throws Exception {
        this.mCompleter = completer;
        return "PendingValue " + obj;
    }

    @MainThread
    public void propagateIfHasValue(Function<T, ListenableFuture<Void>> function) {
        Threads.checkMainThread();
        T t = this.mValue;
        if (t != null) {
            ListenableFuture<Void> apply = function.apply(t);
            CallbackToFutureAdapter.Completer<Void> completer = this.mCompleter;
            Objects.requireNonNull(completer);
            Futures.propagate(apply, completer);
        }
    }

    @MainThread
    public ListenableFuture<Void> setValue(@NonNull final T t) {
        Threads.checkMainThread();
        if (this.mListenableFuture != null) {
            Preconditions.checkState(!r0.isDone(), "#setValue() is called after the value is propagated.");
            this.mListenableFuture.cancel(false);
        }
        this.mValue = t;
        ListenableFuture<Void> future = CallbackToFutureAdapter.getFuture(new CallbackToFutureAdapter.Resolver() { // from class: androidx.camera.view.OooO
            @Override // androidx.concurrent.futures.CallbackToFutureAdapter.Resolver
            public final Object attachCompleter(CallbackToFutureAdapter.Completer completer) {
                Object lambda$setValue$0;
                lambda$setValue$0 = PendingValue.this.lambda$setValue$0(t, completer);
                return lambda$setValue$0;
            }
        });
        this.mListenableFuture = future;
        return future;
    }
}
