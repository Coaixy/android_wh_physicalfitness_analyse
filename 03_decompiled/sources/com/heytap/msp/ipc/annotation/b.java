package com.heytap.msp.ipc.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public @interface b {
    IPCType a() default IPCType.UNKNOWN;

    String b() default "";

    String c() default "";

    String[] d() default {};

    String e() default "com.heytap.htms";
}
