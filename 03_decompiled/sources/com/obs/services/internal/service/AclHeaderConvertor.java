package com.obs.services.internal.service;

import com.obs.log.ILogger;
import com.obs.log.LoggerBuilder;
import com.obs.services.internal.Constants;
import com.obs.services.internal.ServiceException;
import com.obs.services.internal.trans.NewTransResult;
import com.obs.services.internal.utils.Mimetypes;
import com.obs.services.internal.utils.ServiceUtils;
import com.obs.services.model.AccessControlList;
import com.obs.services.model.AuthTypeEnum;
import com.obs.services.model.HttpMethodEnum;
import com.obs.services.model.SpecialParamEnum;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public abstract class AclHeaderConvertor extends AbstractRequestConvertor {
    private static final ILogger log = LoggerBuilder.getLogger("com.obs.services.ObsClient");

    public String getCredential(String str, String str2) {
        return str2 + "/" + str + "/region/" + Constants.SERVICE + "/" + Constants.REQUEST_TAG;
    }

    public boolean prepareRESTHeaderAcl(String str, Map<String, String> map, AccessControlList accessControlList) throws ServiceException {
        return getProviderCredentials().getLocalAuthType(str) == AuthTypeEnum.OBS ? prepareRESTHeaderAclForOBS(str, map, accessControlList) : prepareRESTHeaderAclForV2(str, map, accessControlList);
    }

    public boolean prepareRESTHeaderAclForOBS(String str, Map<String, String> map, AccessControlList accessControlList) throws ServiceException {
        String str2;
        boolean z = false;
        if (accessControlList == AccessControlList.REST_CANNED_PRIVATE) {
            str2 = "private";
        } else if (accessControlList == AccessControlList.REST_CANNED_PUBLIC_READ) {
            str2 = Constants.ACL_PUBLIC_READ;
        } else if (accessControlList == AccessControlList.REST_CANNED_PUBLIC_READ_WRITE) {
            str2 = Constants.ACL_PUBLIC_READ_WRITE;
        } else if (accessControlList == AccessControlList.REST_CANNED_PUBLIC_READ_DELIVERED) {
            str2 = Constants.ACL_PUBLIC_READ_DELIVERED;
        } else if (accessControlList == AccessControlList.REST_CANNED_PUBLIC_READ_WRITE_DELIVERED) {
            str2 = Constants.ACL_PUBLIC_READ_WRITE_DELIVERED;
        } else {
            if (accessControlList == AccessControlList.REST_CANNED_AUTHENTICATED_READ) {
                str2 = Constants.ACL_AUTHENTICATED_READ;
            } else if (accessControlList == AccessControlList.REST_CANNED_BUCKET_OWNER_READ) {
                str2 = Constants.ACL_BUCKET_OWNER_READ;
            } else if (accessControlList == AccessControlList.REST_CANNED_BUCKET_OWNER_FULL_CONTROL) {
                str2 = Constants.ACL_BUCKET_OWNER_FULL_CONTROL;
            } else if (accessControlList == AccessControlList.REST_CANNED_LOG_DELIVERY_WRITE) {
                str2 = Constants.ACL_LOG_DELIVERY_WRITE;
            } else {
                str2 = null;
            }
            z = true;
        }
        if (z) {
            log.info((CharSequence) ("Invalid Canned ACL:" + str2));
        }
        String aclHeader = getIHeaders(str).aclHeader();
        if (str2 != null) {
            map.put(aclHeader, str2);
        }
        return map.containsKey(aclHeader);
    }

    public boolean prepareRESTHeaderAclForOBSObject(String str, Map<String, String> map, AccessControlList accessControlList) throws ServiceException {
        String str2;
        boolean z = false;
        if (accessControlList == AccessControlList.REST_CANNED_PRIVATE) {
            str2 = "private";
        } else {
            if (accessControlList != AccessControlList.REST_CANNED_PUBLIC_READ) {
                if (accessControlList != AccessControlList.REST_CANNED_PUBLIC_READ_WRITE) {
                    if (accessControlList != AccessControlList.REST_CANNED_PUBLIC_READ_DELIVERED) {
                        if (accessControlList != AccessControlList.REST_CANNED_PUBLIC_READ_WRITE_DELIVERED) {
                            if (accessControlList == AccessControlList.REST_CANNED_AUTHENTICATED_READ) {
                                str2 = Constants.ACL_AUTHENTICATED_READ;
                            } else if (accessControlList == AccessControlList.REST_CANNED_BUCKET_OWNER_READ) {
                                str2 = Constants.ACL_BUCKET_OWNER_READ;
                            } else if (accessControlList == AccessControlList.REST_CANNED_BUCKET_OWNER_FULL_CONTROL) {
                                str2 = Constants.ACL_BUCKET_OWNER_FULL_CONTROL;
                            } else if (accessControlList == AccessControlList.REST_CANNED_LOG_DELIVERY_WRITE) {
                                str2 = Constants.ACL_LOG_DELIVERY_WRITE;
                            } else {
                                str2 = null;
                            }
                            z = true;
                        }
                    }
                }
                str2 = Constants.ACL_PUBLIC_READ_WRITE;
            }
            str2 = Constants.ACL_PUBLIC_READ;
        }
        if (z) {
            log.info((CharSequence) ("Invalid Canned ACL:" + str2));
        }
        String aclHeader = getIHeaders(str).aclHeader();
        if (str2 != null) {
            map.put(aclHeader, str2);
        }
        return map.containsKey(aclHeader);
    }

    public boolean prepareRESTHeaderAclForV2(String str, Map<String, String> map, AccessControlList accessControlList) {
        String str2;
        if (accessControlList == AccessControlList.REST_CANNED_PRIVATE) {
            str2 = "private";
        } else {
            if (accessControlList != AccessControlList.REST_CANNED_PUBLIC_READ) {
                if (accessControlList != AccessControlList.REST_CANNED_PUBLIC_READ_WRITE) {
                    if (accessControlList != AccessControlList.REST_CANNED_PUBLIC_READ_DELIVERED) {
                        if (accessControlList != AccessControlList.REST_CANNED_PUBLIC_READ_WRITE_DELIVERED) {
                            str2 = accessControlList == AccessControlList.REST_CANNED_AUTHENTICATED_READ ? Constants.ACL_AUTHENTICATED_READ : accessControlList == AccessControlList.REST_CANNED_BUCKET_OWNER_READ ? Constants.ACL_BUCKET_OWNER_READ : accessControlList == AccessControlList.REST_CANNED_BUCKET_OWNER_FULL_CONTROL ? Constants.ACL_BUCKET_OWNER_FULL_CONTROL : accessControlList == AccessControlList.REST_CANNED_LOG_DELIVERY_WRITE ? Constants.ACL_LOG_DELIVERY_WRITE : null;
                        }
                    }
                }
                str2 = Constants.ACL_PUBLIC_READ_WRITE;
            }
            str2 = Constants.ACL_PUBLIC_READ;
        }
        String aclHeader = getIHeaders(str).aclHeader();
        if (str2 != null) {
            map.put(aclHeader, str2);
        }
        return map.containsKey(aclHeader);
    }

    public boolean prepareRESTHeaderAclObject(String str, Map<String, String> map, AccessControlList accessControlList) throws ServiceException {
        return getProviderCredentials().getLocalAuthType(str) == AuthTypeEnum.OBS ? prepareRESTHeaderAclForOBSObject(str, map, accessControlList) : prepareRESTHeaderAclForV2(str, map, accessControlList);
    }

    public void putAclImpl(String str, String str2, AccessControlList accessControlList, String str3, boolean z) throws ServiceException {
        if (accessControlList != null) {
            HashMap hashMap = new HashMap();
            hashMap.put(SpecialParamEnum.ACL.getOriginalStringCode(), "");
            if (str3 != null) {
                hashMap.put(Constants.ObsRequestParams.VERSION_ID, str3);
            }
            HashMap hashMap2 = new HashMap();
            hashMap2.put("Content-Type", Mimetypes.MIMETYPE_XML);
            String transAccessControlList = getIConvertor(str).transAccessControlList(accessControlList, !ServiceUtils.isValid(str2));
            hashMap2.put("Content-Length", String.valueOf(transAccessControlList.length()));
            hashMap2.put("Content-MD5", ServiceUtils.computeMD5(transAccessControlList));
            transRequestPaymentHeaders(z, hashMap2, getIHeaders(str));
            NewTransResult newTransResult = new NewTransResult();
            newTransResult.setHttpMethod(HttpMethodEnum.PUT);
            newTransResult.setBucketName(str);
            newTransResult.setObjectKey(str2);
            newTransResult.setHeaders(hashMap2);
            newTransResult.setParams(hashMap);
            newTransResult.setBody(createRequestBody(Mimetypes.MIMETYPE_XML, transAccessControlList));
            performRequest(newTransResult);
        }
    }
}
