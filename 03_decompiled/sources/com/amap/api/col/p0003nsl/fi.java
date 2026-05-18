package com.amap.api.col.p0003nsl;

import com.amap.api.services.core.AMapException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class fi extends Exception {

    /* renamed from: a, reason: collision with root package name */
    private String f2617a;
    private int b;

    public fi(String str) {
        super(str);
        this.b = 1000;
        this.f2617a = str;
        a(str);
    }

    public final String a() {
        return this.f2617a;
    }

    public final int b() {
        return this.b;
    }

    private void a(String str) {
        if ("用户签名未通过".equals(str)) {
            this.b = 1001;
            return;
        }
        if (AMapException.AMAP_INVALID_USER_KEY.equals(str)) {
            this.b = 1002;
            return;
        }
        if (AMapException.AMAP_SERVICE_NOT_AVAILBALE.equals(str)) {
            this.b = 1003;
            return;
        }
        if (AMapException.AMAP_DAILY_QUERY_OVER_LIMIT.equals(str)) {
            this.b = 1004;
            return;
        }
        if (AMapException.AMAP_ACCESS_TOO_FREQUENT.equals(str)) {
            this.b = 1005;
            return;
        }
        if (AMapException.AMAP_INVALID_USER_IP.equals(str)) {
            this.b = 1006;
            return;
        }
        if (AMapException.AMAP_INVALID_USER_DOMAIN.equals(str)) {
            this.b = 1007;
            return;
        }
        if (AMapException.AMAP_INVALID_USER_SCODE.equals(str)) {
            this.b = 1008;
            return;
        }
        if (AMapException.AMAP_USERKEY_PLAT_NOMATCH.equals(str)) {
            this.b = 1009;
            return;
        }
        if (AMapException.AMAP_IP_QUERY_OVER_LIMIT.equals(str)) {
            this.b = 1010;
            return;
        }
        if (AMapException.AMAP_NOT_SUPPORT_HTTPS.equals(str)) {
            this.b = 1011;
            return;
        }
        if (AMapException.AMAP_INSUFFICIENT_PRIVILEGES.equals(str)) {
            this.b = 1012;
            return;
        }
        if (AMapException.AMAP_USER_KEY_RECYCLED.equals(str)) {
            this.b = 1013;
            return;
        }
        if (AMapException.AMAP_ENGINE_RESPONSE_ERROR.equals(str)) {
            this.b = 1100;
            return;
        }
        if (AMapException.AMAP_ENGINE_RESPONSE_DATA_ERROR.equals(str)) {
            this.b = AMapException.CODE_AMAP_ENGINE_RESPONSE_DATA_ERROR;
            return;
        }
        if (AMapException.AMAP_ENGINE_CONNECT_TIMEOUT.equals(str)) {
            this.b = AMapException.CODE_AMAP_ENGINE_CONNECT_TIMEOUT;
            return;
        }
        if (AMapException.AMAP_ENGINE_RETURN_TIMEOUT.equals(str)) {
            this.b = AMapException.CODE_AMAP_ENGINE_RETURN_TIMEOUT;
            return;
        }
        if (AMapException.AMAP_SERVICE_INVALID_PARAMS.equals(str)) {
            this.b = 1200;
            return;
        }
        if (AMapException.AMAP_SERVICE_MISSING_REQUIRED_PARAMS.equals(str)) {
            this.b = 1201;
            return;
        }
        if (AMapException.AMAP_SERVICE_ILLEGAL_REQUEST.equals(str)) {
            this.b = 1202;
            return;
        }
        if (AMapException.AMAP_SERVICE_UNKNOWN_ERROR.equals(str)) {
            this.b = 1203;
            return;
        }
        if ("协议解析错误 - ProtocolException".equals(str)) {
            this.b = AMapException.CODE_AMAP_CLIENT_ERROR_PROTOCOL;
            return;
        }
        if ("socket 连接超时 - SocketTimeoutException".equals(str)) {
            this.b = AMapException.CODE_AMAP_CLIENT_SOCKET_TIMEOUT_EXCEPTION;
            return;
        }
        if ("url异常 - MalformedURLException".equals(str)) {
            this.b = AMapException.CODE_AMAP_CLIENT_URL_EXCEPTION;
            return;
        }
        if ("未知主机 - UnKnowHostException".equals(str)) {
            this.b = AMapException.CODE_AMAP_CLIENT_UNKNOWHOST_EXCEPTION;
            return;
        }
        if (AMapException.AMAP_CLIENT_UNKNOWN_ERROR.equals(str)) {
            this.b = 1900;
            return;
        }
        if ("无效的参数 - IllegalArgumentException".equals(str)) {
            this.b = AMapException.CODE_AMAP_CLIENT_INVALID_PARAMETER;
            return;
        }
        if (AMapException.AMAP_CLIENT_NETWORK_EXCEPTION.equals(str)) {
            this.b = AMapException.CODE_AMAP_CLIENT_NETWORK_EXCEPTION;
            return;
        }
        if ("IO 操作异常 - IOException".equals(str)) {
            this.b = AMapException.CODE_AMAP_CLIENT_IO_EXCEPTION;
            return;
        }
        if ("空指针异常 - NullPointException".equals(str)) {
            this.b = AMapException.CODE_AMAP_CLIENT_NULLPOINT_EXCEPTION;
            return;
        }
        if (AMapException.AMAP_SERVICE_TABLEID_NOT_EXIST.equals(str)) {
            this.b = 2000;
            return;
        }
        if (AMapException.AMAP_ID_NOT_EXIST.equals(str)) {
            this.b = 2001;
            return;
        }
        if (AMapException.AMAP_SERVICE_MAINTENANCE.equals(str)) {
            this.b = 2002;
            return;
        }
        if (AMapException.AMAP_ENGINE_TABLEID_NOT_EXIST.equals(str)) {
            this.b = 2003;
            return;
        }
        if (AMapException.AMAP_NEARBY_INVALID_USERID.equals(str)) {
            this.b = 2100;
            return;
        }
        if (AMapException.AMAP_NEARBY_KEY_NOT_BIND.equals(str)) {
            this.b = AMapException.CODE_AMAP_NEARBY_KEY_NOT_BIND;
            return;
        }
        if (AMapException.AMAP_CLIENT_UPLOADAUTO_STARTED_ERROR.equals(str)) {
            this.b = AMapException.CODE_AMAP_CLIENT_UPLOADAUTO_STARTED_ERROR;
            return;
        }
        if (AMapException.AMAP_CLIENT_USERID_ILLEGAL.equals(str)) {
            this.b = AMapException.CODE_AMAP_CLIENT_USERID_ILLEGAL;
            return;
        }
        if (AMapException.AMAP_CLIENT_NEARBY_NULL_RESULT.equals(str)) {
            this.b = 2202;
            return;
        }
        if (AMapException.AMAP_CLIENT_UPLOAD_TOO_FREQUENT.equals(str)) {
            this.b = AMapException.CODE_AMAP_CLIENT_UPLOAD_TOO_FREQUENT;
            return;
        }
        if (AMapException.AMAP_CLIENT_UPLOAD_LOCATION_ERROR.equals(str)) {
            this.b = AMapException.CODE_AMAP_CLIENT_UPLOAD_LOCATION_ERROR;
            return;
        }
        if (AMapException.AMAP_ROUTE_OUT_OF_SERVICE.equals(str)) {
            this.b = 3000;
            return;
        }
        if (AMapException.AMAP_ROUTE_NO_ROADS_NEARBY.equals(str)) {
            this.b = 3001;
            return;
        }
        if (AMapException.AMAP_ROUTE_FAIL.equals(str)) {
            this.b = 3002;
            return;
        }
        if (AMapException.AMAP_OVER_DIRECTION_RANGE.equals(str)) {
            this.b = 3003;
            return;
        }
        if (AMapException.AMAP_SHARE_LICENSE_IS_EXPIRED.equals(str)) {
            this.b = 4000;
        } else if (AMapException.AMAP_SHARE_FAILURE.equals(str)) {
            this.b = 4001;
        } else {
            this.b = AMapException.CODE_AMAP_CLIENT_ERRORCODE_MISSSING;
        }
    }

    public fi() {
        this.f2617a = "";
        this.b = 1000;
    }
}
