package com.life.humanaction.staisport.utils;

import com.life.humanaction.staisport.utils.AiVideoTimer;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0011\u001a\u00020\tJ\u0006\u0010\u0012\u001a\u00020\fJ\u0006\u0010\u0013\u001a\u00020\fJ\u0006\u0010\u0014\u001a\u00020\fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R(\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0015"}, d2 = {"Lcom/life/humanaction/staisport/utils/AiVideoTimer;", "", "()V", "isPause", "", "isStop", "thread", "Ljava/lang/Thread;", "timestamp", "", "timestampCallback", "Lkotlin/Function1;", "", "getTimestampCallback", "()Lkotlin/jvm/functions/Function1;", "setTimestampCallback", "(Lkotlin/jvm/functions/Function1;)V", "getTime", "pause", "start", "stop", "STAIsport_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class AiVideoTimer {
    private boolean isPause;
    private boolean isStop;

    @Nullable
    private Thread thread;
    private volatile long timestamp;

    @Nullable
    private Function1<? super Long, Unit> timestampCallback;

    /* JADX INFO: Access modifiers changed from: private */
    public static final void start$lambda$0(AiVideoTimer this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        while (!this$0.isStop) {
            if (!this$0.isPause) {
                this$0.timestamp += 1000;
                Function1<? super Long, Unit> function1 = this$0.timestampCallback;
                if (function1 != null) {
                    function1.invoke(Long.valueOf(this$0.timestamp));
                }
            }
            Thread.sleep(1000L);
        }
    }

    /* renamed from: getTime, reason: from getter */
    public final long getTimestamp() {
        return this.timestamp;
    }

    @Nullable
    public final Function1<Long, Unit> getTimestampCallback() {
        return this.timestampCallback;
    }

    public final void pause() {
        this.isPause = true;
    }

    public final void setTimestampCallback(@Nullable Function1<? super Long, Unit> function1) {
        this.timestampCallback = function1;
    }

    public final void start() {
        Thread thread = this.thread;
        if (thread != null && thread.isAlive()) {
            this.isPause = false;
            return;
        }
        Thread thread2 = new Thread(new Runnable() { // from class: ooOOOOoo
            @Override // java.lang.Runnable
            public final void run() {
                AiVideoTimer.start$lambda$0(AiVideoTimer.this);
            }
        });
        this.thread = thread2;
        thread2.start();
    }

    public final void stop() {
        this.isStop = true;
    }
}
