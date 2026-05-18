package com.acse.ottn.io.reactivex.schedulers;

import java.util.concurrent.Executor;
import rx.Scheduler;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class Schedulers {
    public static Scheduler computation() {
        return rx.schedulers.Schedulers.computation();
    }

    public static Scheduler from(Executor executor) {
        return rx.schedulers.Schedulers.from(executor);
    }

    public static Scheduler immediate() {
        return rx.schedulers.Schedulers.immediate();
    }

    public static Scheduler io() {
        return rx.schedulers.Schedulers.io();
    }

    public static Scheduler newThread() {
        return rx.schedulers.Schedulers.newThread();
    }

    public static Scheduler trampoline() {
        return rx.schedulers.Schedulers.trampoline();
    }
}
