package com.oef.services;

import com.obs.log.ILogger;
import com.obs.log.LoggerBuilder;
import com.obs.services.AbstractClient;
import com.obs.services.ObsClient;
import com.obs.services.ObsConfiguration;
import com.obs.services.exception.ObsException;
import com.obs.services.internal.ServiceException;
import com.obs.services.internal.utils.JSONChange;
import com.obs.services.internal.utils.ServiceUtils;
import com.obs.services.model.HeaderResponse;
import com.oef.services.model.CreateAsyncFetchJobsRequest;
import com.oef.services.model.CreateAsynchFetchJobsResult;
import com.oef.services.model.PutExtensionPolicyRequest;
import com.oef.services.model.QueryAsynchFetchJobsResult;
import com.oef.services.model.QueryExtensionPolicyResult;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class OefClient extends ObsClient implements IOefClient {
    private static final ILogger ILOG = LoggerBuilder.getLogger((Class<?>) OefClient.class);

    public OefClient(String str) {
        super(str);
    }

    @Override // com.oef.services.IOefClient
    public CreateAsynchFetchJobsResult createFetchJob(final CreateAsyncFetchJobsRequest createAsyncFetchJobsRequest) throws ObsException {
        ServiceUtils.asserParameterNotNull(createAsyncFetchJobsRequest.getBucketName(), "bucket is null");
        ServiceUtils.asserParameterNotNull(createAsyncFetchJobsRequest, "policy is null");
        ServiceUtils.asserParameterNotNull(createAsyncFetchJobsRequest.getUrl(), "url is null");
        if (createAsyncFetchJobsRequest.getCallBackUrl() != null) {
            ServiceUtils.asserParameterNotNull(createAsyncFetchJobsRequest.getCallBackBody(), "callbackbody is null when callbackurl is not null");
        }
        return (CreateAsynchFetchJobsResult) doActionWithResult("CreateFetchJob", createAsyncFetchJobsRequest.getBucketName(), new AbstractClient.ActionCallbackWithResult<CreateAsynchFetchJobsResult>() { // from class: com.oef.services.OefClient.4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super();
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.obs.services.AbstractClient.ActionCallbackWithResult
            public CreateAsynchFetchJobsResult action() throws ServiceException {
                return OefClient.this.createFetchJobImpl(createAsyncFetchJobsRequest.getBucketName(), JSONChange.objToJson(createAsyncFetchJobsRequest));
            }
        });
    }

    @Override // com.oef.services.IOefClient
    public HeaderResponse deleteExtensionPolicy(final String str) throws ObsException {
        ServiceUtils.asserParameterNotNull(str, "bucket is null");
        return (HeaderResponse) doActionWithResult("deleteExtensionPolicy", str, new AbstractClient.ActionCallbackWithResult<HeaderResponse>() { // from class: com.oef.services.OefClient.3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super();
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.obs.services.AbstractClient.ActionCallbackWithResult
            public HeaderResponse action() throws ServiceException {
                return OefClient.this.deleteExtensionPolicyImpl(str);
            }
        });
    }

    @Override // com.oef.services.IOefClient
    public HeaderResponse putExtensionPolicy(final String str, final PutExtensionPolicyRequest putExtensionPolicyRequest) throws ObsException {
        ServiceUtils.asserParameterNotNull(str, "bucket is null");
        ServiceUtils.asserParameterNotNull(putExtensionPolicyRequest, "policy is null");
        if (putExtensionPolicyRequest.getCompress() == null && putExtensionPolicyRequest.getFetch() == null && putExtensionPolicyRequest.getTranscode() == null) {
            throw new IllegalArgumentException("putExtensionPolicy failed: compress, fetch and transcode cannot be empty at the same time");
        }
        return (HeaderResponse) doActionWithResult("putExtensionPolicy", str, new AbstractClient.ActionCallbackWithResult<HeaderResponse>() { // from class: com.oef.services.OefClient.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super();
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.obs.services.AbstractClient.ActionCallbackWithResult
            public HeaderResponse action() throws ServiceException {
                return OefClient.this.setExtensionPolicyImpl(str, JSONChange.objToJson(putExtensionPolicyRequest));
            }
        });
    }

    @Override // com.oef.services.IOefClient
    public QueryExtensionPolicyResult queryExtensionPolicy(final String str) throws ObsException {
        ServiceUtils.asserParameterNotNull(str, "bucket is null");
        return (QueryExtensionPolicyResult) doActionWithResult("queryExtensionPolicy", str, new AbstractClient.ActionCallbackWithResult<QueryExtensionPolicyResult>() { // from class: com.oef.services.OefClient.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super();
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.obs.services.AbstractClient.ActionCallbackWithResult
            public QueryExtensionPolicyResult action() throws ServiceException {
                return OefClient.this.queryExtensionPolicyImpl(str);
            }
        });
    }

    @Override // com.oef.services.IOefClient
    public QueryAsynchFetchJobsResult queryFetchJob(final String str, final String str2) throws ObsException {
        ServiceUtils.asserParameterNotNull(str, "bucket is null");
        ServiceUtils.asserParameterNotNull(str2, "jobId is null");
        return (QueryAsynchFetchJobsResult) doActionWithResult("queryFetchJob", str, new AbstractClient.ActionCallbackWithResult<QueryAsynchFetchJobsResult>() { // from class: com.oef.services.OefClient.5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super();
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.obs.services.AbstractClient.ActionCallbackWithResult
            public QueryAsynchFetchJobsResult action() throws ServiceException {
                return OefClient.this.queryFetchJobImpl(str, str2);
            }
        });
    }

    public OefClient(ObsConfiguration obsConfiguration) {
        super(obsConfiguration);
    }

    public OefClient(String str, String str2, String str3) {
        super(str, str2, str3);
    }

    public OefClient(String str, String str2, ObsConfiguration obsConfiguration) {
        super(str, str2, obsConfiguration);
    }

    public OefClient(String str, String str2, String str3, String str4) {
        super(str, str2, str3, str4);
    }

    public OefClient(String str, String str2, String str3, ObsConfiguration obsConfiguration) {
        super(str, str2, str3, obsConfiguration);
    }
}
