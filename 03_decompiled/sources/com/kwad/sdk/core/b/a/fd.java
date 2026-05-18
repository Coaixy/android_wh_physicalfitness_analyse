package com.kwad.sdk.core.b.a;

import com.ksad.annotation.invoker.InvokeBy;
import com.kwad.sdk.crash.message.BackTraceElement;
import com.kwad.sdk.crash.message.Backtrace;
import com.kwad.sdk.crash.message.JavaBackTraceElement;
import com.kwad.sdk.crash.message.NativeBackTraceElement;
import com.kwad.sdk.crash.model.message.AnrReason;
import com.kwad.sdk.crash.online.monitor.block.BlockEvent;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class fd {
    @InvokeBy(invokerClass = hh.class, methodId = "registerHolder")
    public static void LM() {
        hh.LN().put(JavaBackTraceElement.class, new hf());
        hh.LN().put(com.kwad.sdk.crash.online.monitor.block.d.class, new cf());
        hh.LN().put(NativeBackTraceElement.class, new ja());
        hh.LN().put(com.kwad.sdk.crash.a.class, new dl());
        hh.LN().put(BlockEvent.class, new ce());
        hh.LN().put(BlockEvent.a.class, new nf());
        hh.LN().put(BackTraceElement.class, new bw());
        hh.LN().put(com.kwad.sdk.crash.online.monitor.a.c.class, new it());
        hh.LN().put(com.kwad.sdk.crash.online.monitor.a.b.class, new es());
        hh.LN().put(Backtrace.class, new bx());
        hh.LN().put(AnrReason.class, new bj());
        hh.LN().put(com.kwad.sdk.crash.online.monitor.a.a.class, new cd());
        hh.LN().put(com.kwad.sdk.crash.model.b.class, new en());
    }
}
