package com.microsoft.signalr;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/signalr-7.0.0.jar:com/microsoft/signalr/Negotiate.class */
class Negotiate {
    Negotiate() {
    }

    public static String resolveNegotiateUrl(String url, int negotiateVersion) {
        String negotiateUrl;
        int queryStringIndex = url.indexOf(63);
        if (queryStringIndex > 0) {
            negotiateUrl = url.substring(0, queryStringIndex);
        } else {
            negotiateUrl = url;
        }
        if (negotiateUrl.charAt(negotiateUrl.length() - 1) != '/') {
            negotiateUrl = negotiateUrl + "/";
        }
        String negotiateUrl2 = negotiateUrl + "negotiate";
        if (queryStringIndex > 0) {
            negotiateUrl2 = negotiateUrl2 + url.substring(queryStringIndex);
        }
        if (!url.contains("negotiateVersion")) {
            negotiateUrl2 = Utils.appendQueryString(negotiateUrl2, "negotiateVersion=" + negotiateVersion);
        }
        return negotiateUrl2;
    }
}
