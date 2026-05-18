package com.kwad.components.offline.api.core.api;

import com.kwad.sdk.commercial.d;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public interface ILoggerReporter {

    @Retention(RetentionPolicy.SOURCE)
    public @interface Category {
        public static final String APM_LOG = "ad_client_apm_log";
        public static final String ERROR_LOG = "ad_client_error_log";
    }

    void reportEvent(d dVar);
}
