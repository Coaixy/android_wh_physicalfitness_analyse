package com.obs.services;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.logging.Logger;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class Log4j2Configurator {
    private static volatile boolean isWatchStart = false;
    private static volatile boolean log4j2Enabled = false;
    private static final Logger logger = Logger.getLogger(Log4j2Configurator.class.getName());

    public static class LogWatcher extends Thread {
        private String configPath;
        private Object ctx;
        private long watchInterval;

        public LogWatcher(String str, Object obj, long j) {
            this.configPath = str;
            this.ctx = obj;
            this.watchInterval = j;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                Class<?> cls = Class.forName("org.apache.logging.log4j.core.config.Configuration");
                Method method = this.ctx.getClass().getMethod("stop", null);
                Method method2 = this.ctx.getClass().getMethod("start", cls);
                Class<?> cls2 = Class.forName("org.apache.logging.log4j.core.config.xml.XmlConfiguration");
                Class<?> cls3 = Class.forName("org.apache.logging.log4j.core.config.ConfigurationSource");
                Constructor<?> constructor = cls3.getConstructor(InputStream.class);
                Constructor<?> constructor2 = cls2.getConstructor(this.ctx.getClass(), cls3);
                while (true) {
                    Thread.sleep(this.watchInterval);
                    method.invoke(this.ctx, null);
                    Object obj = this.ctx;
                    method2.invoke(obj, constructor2.newInstance(obj, constructor.newInstance(new FileInputStream(this.configPath))));
                }
            } catch (FileNotFoundException | ClassNotFoundException | IllegalAccessException | InstantiationException | InterruptedException | NoSuchMethodException | SecurityException | InvocationTargetException e) {
                Log4j2Configurator.logger.warning(e.getMessage());
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0074 A[Catch: IOException -> 0x003c, TRY_ENTER, TRY_LEAVE, TryCatch #17 {IOException -> 0x003c, blocks: (B:7:0x0038, B:18:0x0074), top: B:2:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x003d -> B:8:0x0077). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.lang.Object getLogContext(java.lang.String r6) {
        /*
            r0 = 0
            java.lang.String r1 = "org.apache.logging.log4j.core.config.ConfigurationSource"
            java.lang.Class r1 = java.lang.Class.forName(r1)     // Catch: java.lang.Throwable -> L58 java.io.FileNotFoundException -> L5a java.lang.InstantiationException -> L5d java.lang.IllegalAccessException -> L5f java.lang.reflect.InvocationTargetException -> L61 java.lang.SecurityException -> L63 java.lang.NoSuchMethodException -> L65 java.lang.ClassNotFoundException -> L67
            java.lang.String r2 = "org.apache.logging.log4j.core.config.Configurator"
            java.lang.Class r2 = java.lang.Class.forName(r2)     // Catch: java.lang.Throwable -> L58 java.io.FileNotFoundException -> L5a java.lang.InstantiationException -> L5d java.lang.IllegalAccessException -> L5f java.lang.reflect.InvocationTargetException -> L61 java.lang.SecurityException -> L63 java.lang.NoSuchMethodException -> L65 java.lang.ClassNotFoundException -> L67
            java.lang.Class<java.io.InputStream> r3 = java.io.InputStream.class
            java.lang.Class[] r3 = new java.lang.Class[]{r3}     // Catch: java.lang.Throwable -> L58 java.io.FileNotFoundException -> L5a java.lang.InstantiationException -> L5d java.lang.IllegalAccessException -> L5f java.lang.reflect.InvocationTargetException -> L61 java.lang.SecurityException -> L63 java.lang.NoSuchMethodException -> L65 java.lang.ClassNotFoundException -> L67
            java.lang.reflect.Constructor r3 = r1.getConstructor(r3)     // Catch: java.lang.Throwable -> L58 java.io.FileNotFoundException -> L5a java.lang.InstantiationException -> L5d java.lang.IllegalAccessException -> L5f java.lang.reflect.InvocationTargetException -> L61 java.lang.SecurityException -> L63 java.lang.NoSuchMethodException -> L65 java.lang.ClassNotFoundException -> L67
            java.lang.String r4 = "initialize"
            java.lang.Class<java.lang.ClassLoader> r5 = java.lang.ClassLoader.class
            java.lang.Class[] r1 = new java.lang.Class[]{r5, r1}     // Catch: java.lang.Throwable -> L58 java.io.FileNotFoundException -> L5a java.lang.InstantiationException -> L5d java.lang.IllegalAccessException -> L5f java.lang.reflect.InvocationTargetException -> L61 java.lang.SecurityException -> L63 java.lang.NoSuchMethodException -> L65 java.lang.ClassNotFoundException -> L67
            java.lang.reflect.Method r1 = r2.getMethod(r4, r1)     // Catch: java.lang.Throwable -> L58 java.io.FileNotFoundException -> L5a java.lang.InstantiationException -> L5d java.lang.IllegalAccessException -> L5f java.lang.reflect.InvocationTargetException -> L61 java.lang.SecurityException -> L63 java.lang.NoSuchMethodException -> L65 java.lang.ClassNotFoundException -> L67
            java.io.FileInputStream r2 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L58 java.io.FileNotFoundException -> L5a java.lang.InstantiationException -> L5d java.lang.IllegalAccessException -> L5f java.lang.reflect.InvocationTargetException -> L61 java.lang.SecurityException -> L63 java.lang.NoSuchMethodException -> L65 java.lang.ClassNotFoundException -> L67
            r2.<init>(r6)     // Catch: java.lang.Throwable -> L58 java.io.FileNotFoundException -> L5a java.lang.InstantiationException -> L5d java.lang.IllegalAccessException -> L5f java.lang.reflect.InvocationTargetException -> L61 java.lang.SecurityException -> L63 java.lang.NoSuchMethodException -> L65 java.lang.ClassNotFoundException -> L67
            java.lang.Object[] r6 = new java.lang.Object[]{r2}     // Catch: java.lang.Throwable -> L47 java.io.FileNotFoundException -> L4a java.lang.InstantiationException -> L4c java.lang.IllegalAccessException -> L4e java.lang.reflect.InvocationTargetException -> L50 java.lang.SecurityException -> L52 java.lang.NoSuchMethodException -> L54 java.lang.ClassNotFoundException -> L56
            java.lang.Object r6 = r3.newInstance(r6)     // Catch: java.lang.Throwable -> L47 java.io.FileNotFoundException -> L4a java.lang.InstantiationException -> L4c java.lang.IllegalAccessException -> L4e java.lang.reflect.InvocationTargetException -> L50 java.lang.SecurityException -> L52 java.lang.NoSuchMethodException -> L54 java.lang.ClassNotFoundException -> L56
            java.lang.Object[] r6 = new java.lang.Object[]{r0, r6}     // Catch: java.lang.Throwable -> L47 java.io.FileNotFoundException -> L4a java.lang.InstantiationException -> L4c java.lang.IllegalAccessException -> L4e java.lang.reflect.InvocationTargetException -> L50 java.lang.SecurityException -> L52 java.lang.NoSuchMethodException -> L54 java.lang.ClassNotFoundException -> L56
            java.lang.Object r0 = r1.invoke(r0, r6)     // Catch: java.lang.Throwable -> L47 java.io.FileNotFoundException -> L4a java.lang.InstantiationException -> L4c java.lang.IllegalAccessException -> L4e java.lang.reflect.InvocationTargetException -> L50 java.lang.SecurityException -> L52 java.lang.NoSuchMethodException -> L54 java.lang.ClassNotFoundException -> L56
            r2.close()     // Catch: java.io.IOException -> L3c
            goto L77
        L3c:
            r6 = move-exception
            java.util.logging.Logger r1 = com.obs.services.Log4j2Configurator.logger
            java.lang.String r6 = r6.getMessage()
            r1.warning(r6)
            goto L77
        L47:
            r6 = move-exception
            r0 = r2
            goto L78
        L4a:
            r6 = move-exception
            goto L69
        L4c:
            r6 = move-exception
            goto L69
        L4e:
            r6 = move-exception
            goto L69
        L50:
            r6 = move-exception
            goto L69
        L52:
            r6 = move-exception
            goto L69
        L54:
            r6 = move-exception
            goto L69
        L56:
            r6 = move-exception
            goto L69
        L58:
            r6 = move-exception
            goto L78
        L5a:
            r6 = move-exception
        L5b:
            r2 = r0
            goto L69
        L5d:
            r6 = move-exception
            goto L5b
        L5f:
            r6 = move-exception
            goto L5b
        L61:
            r6 = move-exception
            goto L5b
        L63:
            r6 = move-exception
            goto L5b
        L65:
            r6 = move-exception
            goto L5b
        L67:
            r6 = move-exception
            goto L5b
        L69:
            java.util.logging.Logger r1 = com.obs.services.Log4j2Configurator.logger     // Catch: java.lang.Throwable -> L47
            java.lang.String r6 = r6.getMessage()     // Catch: java.lang.Throwable -> L47
            r1.warning(r6)     // Catch: java.lang.Throwable -> L47
            if (r2 == 0) goto L77
            r2.close()     // Catch: java.io.IOException -> L3c
        L77:
            return r0
        L78:
            if (r0 == 0) goto L88
            r0.close()     // Catch: java.io.IOException -> L7e
            goto L88
        L7e:
            r0 = move-exception
            java.util.logging.Logger r1 = com.obs.services.Log4j2Configurator.logger
            java.lang.String r0 = r0.getMessage()
            r1.warning(r0)
        L88:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.obs.services.Log4j2Configurator.getLogContext(java.lang.String):java.lang.Object");
    }

    public static synchronized void setLogConfig(String str) {
        synchronized (Log4j2Configurator.class) {
            setLogConfig(str, false);
        }
    }

    public static synchronized void setLogConfig(String str, boolean z) {
        synchronized (Log4j2Configurator.class) {
            setLogConfig(str, z, 60000L);
        }
    }

    public static synchronized void setLogConfig(String str, boolean z, long j) {
        synchronized (Log4j2Configurator.class) {
            if (log4j2Enabled) {
                return;
            }
            Object logContext = getLogContext(str);
            if (z && logContext != null && !isWatchStart) {
                try {
                    isWatchStart = true;
                    if (j <= 0) {
                        j = 60000;
                    }
                    LogWatcher logWatcher = new LogWatcher(str, logContext, j);
                    logWatcher.setDaemon(true);
                    logWatcher.start();
                } catch (Exception e) {
                    logger.warning(e.getMessage());
                }
            }
            log4j2Enabled = true;
        }
    }
}
