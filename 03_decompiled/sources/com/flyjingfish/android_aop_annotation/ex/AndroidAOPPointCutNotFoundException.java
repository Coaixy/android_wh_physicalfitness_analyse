package com.flyjingfish.android_aop_annotation.ex;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/flyjingfish/android_aop_annotation/ex/AndroidAOPPointCutNotFoundException;", "Lcom/flyjingfish/android_aop_annotation/ex/AndroidAOPException;", "message", "", "(Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "android-aop-annotation"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class AndroidAOPPointCutNotFoundException extends AndroidAOPException {

    @NotNull
    private final String message;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidAOPPointCutNotFoundException(@NotNull String message) {
        super(message, null);
        Intrinsics.checkNotNullParameter(message, "message");
        this.message = message;
    }

    @Override // com.flyjingfish.android_aop_annotation.ex.AndroidAOPException, java.lang.Throwable
    @NotNull
    public String getMessage() {
        return this.message;
    }
}
