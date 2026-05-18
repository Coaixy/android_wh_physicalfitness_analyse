package com.flyjingfish.android_aop_annotation.base;

import com.flyjingfish.android_aop_annotation.ProceedReturn2;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/flyjingfish/android_aop_annotation/base/OnSuspendReturnListener2;", "Lcom/flyjingfish/android_aop_annotation/base/OnBaseSuspendReturnListener;", "onReturn", "", "proceedReturn", "Lcom/flyjingfish/android_aop_annotation/ProceedReturn2;", "android-aop-annotation"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public interface OnSuspendReturnListener2 extends OnBaseSuspendReturnListener {
    @Nullable
    Object onReturn(@NotNull ProceedReturn2 proceedReturn);
}
