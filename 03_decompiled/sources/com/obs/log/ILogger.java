package com.obs.log;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public interface ILogger {
    void accessRecord(Object obj);

    void debug(CharSequence charSequence);

    void debug(Object obj);

    void debug(Object obj, Throwable th);

    void error(CharSequence charSequence);

    void error(Object obj);

    void error(Object obj, Throwable th);

    void info(CharSequence charSequence);

    void info(Object obj);

    void info(Object obj, Throwable th);

    boolean isDebugEnabled();

    boolean isErrorEnabled();

    boolean isInfoEnabled();

    boolean isTraceEnabled();

    boolean isWarnEnabled();

    void trace(CharSequence charSequence);

    void trace(Object obj);

    void trace(Object obj, Throwable th);

    void warn(CharSequence charSequence);

    void warn(Object obj);

    void warn(Object obj, Throwable th);
}
