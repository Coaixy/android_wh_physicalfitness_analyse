package com.zjwh.android_wh_physicalfitness.httpmanager.net;

import androidx.exifinterface.media.ExifInterface;
import androidx.paging.PagingSource;
import com.igexin.push.g.q;
import com.zjwh.android_wh_physicalfitness.httpmanager.entity.BasicBean;
import com.zjwh.android_wh_physicalfitness.httpmanager.entity.ListWrapper;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: Add missing generic type declarations: [T] */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u0002H\u00030\u0001\"\b\b\u0000\u0010\u0003*\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006H\u008a@"}, d2 = {"<anonymous>", "Landroidx/paging/PagingSource$LoadResult;", "", ExifInterface.GPS_DIRECTION_TRUE, "", q.f, "Landroidx/paging/PagingSource$LoadParams;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.httpmanager.net.RequestManager$simplePager$1", f = "RequestManager.kt", i = {0, 0}, l = {475}, m = "invokeSuspend", n = {q.f, "page"}, s = {"L$0", "I$0"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class RequestManager$simplePager$1<T> extends SuspendLambda implements Function2<PagingSource.LoadParams<Integer>, Continuation<? super PagingSource.LoadResult<Integer, T>>, Object> {
    final /* synthetic */ Function2<Integer, Continuation<? super BasicBean<ListWrapper<T>>>, Object> $callAction;
    int I$0;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public RequestManager$simplePager$1(Function2<? super Integer, ? super Continuation<? super BasicBean<ListWrapper<T>>>, ? extends Object> function2, Continuation<? super RequestManager$simplePager$1> continuation) {
        super(2, continuation);
        this.$callAction = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        RequestManager$simplePager$1 requestManager$simplePager$1 = new RequestManager$simplePager$1(this.$callAction, continuation);
        requestManager$simplePager$1.L$0 = obj;
        return requestManager$simplePager$1;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull PagingSource.LoadParams<Integer> loadParams, @Nullable Continuation<? super PagingSource.LoadResult<Integer, T>> continuation) {
        return ((RequestManager$simplePager$1) create(loadParams, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00c7  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r10) {
        /*
            r9 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r9.label
            r2 = 0
            r3 = 0
            r4 = 1
            if (r1 == 0) goto L21
            if (r1 != r4) goto L19
            int r0 = r9.I$0
            java.lang.Object r1 = r9.L$0
            androidx.paging.PagingSource$LoadParams r1 = (androidx.paging.PagingSource.LoadParams) r1
            kotlin.ResultKt.throwOnFailure(r10)     // Catch: com.zjwh.android_wh_physicalfitness.httpmanager.net.ApiException -> L17
            goto L4c
        L17:
            r10 = move-exception
            goto L56
        L19:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L21:
            kotlin.ResultKt.throwOnFailure(r10)
            java.lang.Object r10 = r9.L$0
            r1 = r10
            androidx.paging.PagingSource$LoadParams r1 = (androidx.paging.PagingSource.LoadParams) r1
            java.lang.Object r10 = r1.getKey()
            java.lang.Integer r10 = (java.lang.Integer) r10
            if (r10 == 0) goto L36
            int r10 = r10.intValue()
            goto L37
        L36:
            r10 = r2
        L37:
            kotlin.jvm.functions.Function2<java.lang.Integer, kotlin.coroutines.Continuation<? super com.zjwh.android_wh_physicalfitness.httpmanager.entity.BasicBean<com.zjwh.android_wh_physicalfitness.httpmanager.entity.ListWrapper<T>>>, java.lang.Object> r5 = r9.$callAction     // Catch: com.zjwh.android_wh_physicalfitness.httpmanager.net.ApiException -> L52
            java.lang.Integer r6 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r10)     // Catch: com.zjwh.android_wh_physicalfitness.httpmanager.net.ApiException -> L52
            r9.L$0 = r1     // Catch: com.zjwh.android_wh_physicalfitness.httpmanager.net.ApiException -> L52
            r9.I$0 = r10     // Catch: com.zjwh.android_wh_physicalfitness.httpmanager.net.ApiException -> L52
            r9.label = r4     // Catch: com.zjwh.android_wh_physicalfitness.httpmanager.net.ApiException -> L52
            java.lang.Object r5 = r5.invoke(r6, r9)     // Catch: com.zjwh.android_wh_physicalfitness.httpmanager.net.ApiException -> L52
            if (r5 != r0) goto L4a
            return r0
        L4a:
            r0 = r10
            r10 = r5
        L4c:
            com.zjwh.android_wh_physicalfitness.httpmanager.entity.HttpResult$Success r5 = new com.zjwh.android_wh_physicalfitness.httpmanager.entity.HttpResult$Success     // Catch: com.zjwh.android_wh_physicalfitness.httpmanager.net.ApiException -> L17
            r5.<init>(r10, r3)     // Catch: com.zjwh.android_wh_physicalfitness.httpmanager.net.ApiException -> L17
            goto L78
        L52:
            r0 = move-exception
            r8 = r0
            r0 = r10
            r10 = r8
        L56:
            com.zjwh.android_wh_physicalfitness.httpmanager.entity.HttpResult$Error r5 = new com.zjwh.android_wh_physicalfitness.httpmanager.entity.HttpResult$Error
            java.lang.Exception r6 = new java.lang.Exception
            com.zjwh.android_wh_physicalfitness.httpmanager.entity.BasicBean r7 = r10.getError()
            java.lang.String r7 = r7.getErrorMsg()
            r6.<init>(r7)
            com.zjwh.android_wh_physicalfitness.httpmanager.entity.BasicBean r7 = r10.getError()
            java.lang.String r7 = r7.getErrorMsg()
            com.zjwh.android_wh_physicalfitness.httpmanager.entity.BasicBean r10 = r10.getError()
            int r10 = r10.getErrorCode()
            r5.<init>(r6, r7, r10)
        L78:
            boolean r10 = r5 instanceof com.zjwh.android_wh_physicalfitness.httpmanager.entity.HttpResult.Success
            if (r10 == 0) goto Lc7
            com.zjwh.android_wh_physicalfitness.httpmanager.entity.HttpResult$Success r5 = (com.zjwh.android_wh_physicalfitness.httpmanager.entity.HttpResult.Success) r5
            java.lang.Object r10 = r5.getResult()
            com.zjwh.android_wh_physicalfitness.httpmanager.entity.BasicBean r10 = (com.zjwh.android_wh_physicalfitness.httpmanager.entity.BasicBean) r10
            java.lang.Object r10 = r10.getData()
            com.zjwh.android_wh_physicalfitness.httpmanager.entity.ListWrapper r10 = (com.zjwh.android_wh_physicalfitness.httpmanager.entity.ListWrapper) r10
            java.util.ArrayList r6 = r10.getDatas()
            int r6 = r6.size()
            int r1 = r1.getLoadSize()
            if (r6 >= r1) goto L9f
            boolean r10 = r10.getOver()
            if (r10 == 0) goto L9f
            r2 = r4
        L9f:
            androidx.paging.PagingSource$LoadResult$Page r10 = new androidx.paging.PagingSource$LoadResult$Page
            java.lang.Object r1 = r5.getResult()
            com.zjwh.android_wh_physicalfitness.httpmanager.entity.BasicBean r1 = (com.zjwh.android_wh_physicalfitness.httpmanager.entity.BasicBean) r1
            java.lang.Object r1 = r1.getData()
            com.zjwh.android_wh_physicalfitness.httpmanager.entity.ListWrapper r1 = (com.zjwh.android_wh_physicalfitness.httpmanager.entity.ListWrapper) r1
            java.util.ArrayList r1 = r1.getDatas()
            int r5 = r0 + (-1)
            if (r5 <= 0) goto Lba
            java.lang.Integer r5 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r5)
            goto Lbb
        Lba:
            r5 = r3
        Lbb:
            if (r2 == 0) goto Lbe
            goto Lc3
        Lbe:
            int r0 = r0 + r4
            java.lang.Integer r3 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r0)
        Lc3:
            r10.<init>(r1, r5, r3)
            goto Le0
        Lc7:
            boolean r10 = r5 instanceof com.zjwh.android_wh_physicalfitness.httpmanager.entity.HttpResult.Error
            if (r10 == 0) goto Ld7
            androidx.paging.PagingSource$LoadResult$Error r10 = new androidx.paging.PagingSource$LoadResult$Error
            com.zjwh.android_wh_physicalfitness.httpmanager.entity.HttpResult$Error r5 = (com.zjwh.android_wh_physicalfitness.httpmanager.entity.HttpResult.Error) r5
            java.lang.Exception r0 = r5.getException()
            r10.<init>(r0)
            goto Le0
        Ld7:
            androidx.paging.PagingSource$LoadResult$Page r10 = new androidx.paging.PagingSource$LoadResult$Page
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
            r10.<init>(r0, r3, r3)
        Le0:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.httpmanager.net.RequestManager$simplePager$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
