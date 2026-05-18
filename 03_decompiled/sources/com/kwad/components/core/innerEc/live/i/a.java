package com.kwad.components.core.innerEc.live.i;

import com.kwad.components.offline.api.core.adInnerEc.longconnection.ServerException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a {
    public static ServerException l(Throwable th) {
        ServerException serverException = (ServerException) th;
        return new ServerException(serverException.errorCode, serverException.subCode, serverException.errorMessage);
    }
}
