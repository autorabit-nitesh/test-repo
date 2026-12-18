public class SecurityHotspotSeeds {

    public Object reflect(String className) {                       // sf:HotspotTypeReflection
        return Type.forName(className).newInstance();
    }

    public Blob encryptPayload(Blob clearText) {                    // sf:HotspotEncrypt
        Blob key = Crypto.generateAesKey(256);
        return Crypto.encryptWithManagedIV('AES256', key, clearText);
    }

    public void storeCookie(String fieldValueToBeStoredAsCookie) {  // sf:HotspotCookies
        Cookie userCookie = new Cookie('CookieName', fieldValueToBeStoredAsCookie, null, 315569260, false);
        ApexPages.currentPage().setCookies(new Cookie[] { userCookie });
    }

    public HttpRequest buildCallout(String endpoint) {              // sf:HotspotUserInfoGetSessionIdUsage
        HttpRequest req = new HttpRequest();
        req.setEndpoint(endpoint);
        req.setHeader('Authorization', 'Bearer ' + UserInfo.getSessionId());
        return req;
    }

    public Account parsePayload(String jsonInput) {                 // sf:HotspotDeserializeJson
        return (Account) JSON.deserialize(jsonInput, Account.class);
    }
}
