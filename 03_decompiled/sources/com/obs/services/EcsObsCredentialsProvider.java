package com.obs.services;

import com.obs.log.ILogger;
import com.obs.log.LoggerBuilder;
import com.obs.services.internal.security.EcsSecurityUtils;
import com.obs.services.internal.security.LimitedTimeSecurityKey;
import com.obs.services.internal.security.SecurityKey;
import com.obs.services.internal.security.SecurityKeyBean;
import com.obs.services.internal.utils.JSONChange;
import com.obs.services.model.ISecurityKey;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class EcsObsCredentialsProvider implements IObsCredentialsProvider {
    private static final ILogger ILOG = LoggerBuilder.getLogger((Class<?>) EcsObsCredentialsProvider.class);
    private AtomicBoolean getNewKeyFlag;
    private int maxRetryTimes;
    private volatile LimitedTimeSecurityKey securityKey;

    public EcsObsCredentialsProvider() {
        this.getNewKeyFlag = new AtomicBoolean(false);
        this.maxRetryTimes = 3;
    }

    private LimitedTimeSecurityKey getNewSecurityKey() throws IOException, IllegalArgumentException {
        String securityKeyInfoWithDetail = EcsSecurityUtils.getSecurityKeyInfoWithDetail();
        SecurityKey securityKey = (SecurityKey) JSONChange.jsonToObj(new SecurityKey(), securityKeyInfoWithDetail);
        if (securityKey == null) {
            throw new IllegalArgumentException("Invalid securityKey : " + securityKeyInfoWithDetail);
        }
        SecurityKeyBean bean = securityKey.getBean();
        try {
            Date parse = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS").parse(bean.getExpiresDate().substring(0, r2.length() - 4));
            StringBuilder sb = new StringBuilder();
            String accessKey = bean.getAccessKey();
            int length = accessKey.length();
            sb.append(accessKey.substring(0, length / 3));
            sb.append("******");
            sb.append(accessKey.substring((length * 2) / 3, length - 1));
            ILOG.warn((CharSequence) ("the AccessKey : " + sb.toString() + "will expiry at UTC time : " + parse));
            return new LimitedTimeSecurityKey(bean.getAccessKey(), bean.getSecretKey(), bean.getSecurityToken(), parse);
        } catch (ParseException e) {
            throw new IllegalArgumentException("Date parse failed :" + e.getMessage());
        }
    }

    private void refresh(boolean z) {
        int i = 0;
        while (true) {
            try {
                this.securityKey = getNewSecurityKey();
            } catch (IOException | RuntimeException e) {
                ILogger iLogger = ILOG;
                iLogger.warn("refresh new security key failed. times : " + i + "; maxRetryTimes is : " + this.maxRetryTimes + "; ignoreException : " + z, e);
                if (i >= this.maxRetryTimes) {
                    iLogger.error("refresh new security key failed.", e);
                    if (!z) {
                        throw new IllegalArgumentException(e);
                    }
                }
            }
            int i2 = i + 1;
            int i3 = this.maxRetryTimes;
            if (i >= i3 || i3 <= 0) {
                return;
            } else {
                i = i2;
            }
        }
    }

    @Override // com.obs.services.IObsCredentialsProvider
    public ISecurityKey getSecurityKey() {
        if (this.getNewKeyFlag.compareAndSet(false, true)) {
            try {
                if (this.securityKey != null && !this.securityKey.willSoonExpire()) {
                    if (this.securityKey.aboutToExpire()) {
                        refresh(true);
                    }
                    this.getNewKeyFlag.set(false);
                }
                refresh(false);
                this.getNewKeyFlag.set(false);
            } catch (Throwable th) {
                this.getNewKeyFlag.set(false);
                throw th;
            }
        } else {
            ILogger iLogger = ILOG;
            if (iLogger.isDebugEnabled()) {
                iLogger.debug((CharSequence) "some other thread is refreshing.");
            }
        }
        return this.securityKey;
    }

    @Override // com.obs.services.IObsCredentialsProvider
    public void setSecurityKey(ISecurityKey iSecurityKey) {
        throw new UnsupportedOperationException("EcsObsCredentialsProvider class does not support this method");
    }

    public EcsObsCredentialsProvider(int i) {
        this.getNewKeyFlag = new AtomicBoolean(false);
        this.maxRetryTimes = i;
    }
}
