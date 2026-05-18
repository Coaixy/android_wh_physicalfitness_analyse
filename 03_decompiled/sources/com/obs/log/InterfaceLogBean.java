package com.obs.log;

import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.text.SimpleDateFormat;
import java.util.Date;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class InterfaceLogBean {
    private static final String DATE_FMT_YYYYMMDDHHMMSS = "yyyy-MM-dd HH:mm:ss";
    private String name;
    private String reqParams;
    private String reqTimeAsString;
    private String respParams;
    private Date respTime;
    private String respTimeAsString;
    private String resultCode;
    private String transactionId = "";
    private String interfaceType = "1";
    private String product = "Storage";
    private String protocolType = "HTTP+XML";
    private Date reqTime = new Date();
    private String sourceAddr = "";
    private String targetAddr = "";

    public InterfaceLogBean(String str, String str2, String str3) {
        this.name = str;
        this.reqParams = str3;
    }

    public String getInterfaceType() {
        return this.interfaceType;
    }

    public String getName() {
        return this.name;
    }

    public String getProduct() {
        return this.product;
    }

    public String getProtocolType() {
        return this.protocolType;
    }

    public String getReqParams() {
        return this.reqParams;
    }

    public Date getReqTime() {
        Date date = this.reqTime;
        if (date == null) {
            return null;
        }
        return (Date) date.clone();
    }

    public String getReqTimeAsString() {
        String str = this.reqTimeAsString;
        return (str != null || this.reqTime == null) ? str : new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(this.reqTime);
    }

    public String getRespParams() {
        return this.respParams;
    }

    public Date getRespTime() {
        Date date = this.respTime;
        if (date == null) {
            return null;
        }
        return (Date) date.clone();
    }

    public String getRespTimeAsString() {
        String str = this.respTimeAsString;
        return (str != null || this.respTime == null) ? str : new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(this.respTime);
    }

    public String getResultCode() {
        return this.resultCode;
    }

    public String getSourceAddr() {
        return this.sourceAddr;
    }

    public String getTargetAddr() {
        return this.targetAddr;
    }

    public String getTransactionId() {
        return this.transactionId;
    }

    public void setInterfaceType(String str) {
        this.interfaceType = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setProduct(String str) {
        this.product = str;
    }

    public void setProtocolType(String str) {
        this.protocolType = str;
    }

    public void setReqParams(String str) {
        this.reqParams = str;
    }

    public void setReqTime(Date date) {
        if (date != null) {
            this.reqTime = (Date) date.clone();
        }
    }

    public void setReqTimeAsString(String str) {
        this.reqTimeAsString = str;
    }

    public void setRespParams(String str) {
        this.respParams = str;
    }

    public void setRespTime(Date date) {
        if (date != null) {
            this.respTime = (Date) date.clone();
        }
    }

    public void setRespTimeAsString(String str) {
        this.respTimeAsString = str;
    }

    public void setResponseInfo(String str, String str2) {
        this.respParams = str;
        this.resultCode = str2;
    }

    public void setResultCode(String str) {
        this.resultCode = str;
    }

    public void setSourceAddr(String str) {
        this.sourceAddr = str;
    }

    public void setTargetAddr(String str) {
        this.targetAddr = str;
    }

    public void setTransactionId(String str) {
        this.transactionId = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getProduct());
        sb.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
        sb.append(getInterfaceType());
        sb.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
        sb.append(getProtocolType());
        sb.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
        sb.append(getName());
        sb.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
        sb.append(getSourceAddr());
        sb.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
        sb.append(getTargetAddr());
        sb.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
        sb.append(getTransactionId() == null ? "" : getTransactionId());
        sb.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
        sb.append(getReqTimeAsString());
        sb.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
        sb.append(getRespTimeAsString());
        sb.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
        sb.append(getReqParams() == null ? "" : getReqParams());
        sb.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
        sb.append(getRespParams() != null ? getRespParams() : "");
        sb.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
        sb.append(getResultCode());
        sb.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
        return sb.toString();
    }
}
