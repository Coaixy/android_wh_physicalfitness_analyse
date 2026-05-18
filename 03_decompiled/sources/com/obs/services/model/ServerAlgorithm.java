package com.obs.services.model;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class ServerAlgorithm {
    public static final ServerAlgorithm AES256 = new ServerAlgorithm("AES256");
    private String serverAlgorithm;

    private ServerAlgorithm(String str) {
        this.serverAlgorithm = str;
    }

    public static ServerAlgorithm parseServerAlgorithm(String str) {
        if (str != null) {
            ServerAlgorithm serverAlgorithm = AES256;
            if (str.equals(serverAlgorithm.toString())) {
                return serverAlgorithm;
            }
        }
        return null;
    }

    public boolean equals(Object obj) {
        return (obj instanceof ServerAlgorithm) && toString().equals(obj.toString());
    }

    public String getServerAlgorithm() {
        return this.serverAlgorithm;
    }

    public int hashCode() {
        return this.serverAlgorithm.hashCode();
    }

    public String toString() {
        return this.serverAlgorithm;
    }
}
