
package com.vaxtrack.net;
import android.content.Context;
import java.io.IOException;
import okhttp3.Interceptor; import okhttp3.Request; import okhttp3.Response;
public class AuthInterceptor implements Interceptor {
    private final TokenManager tokenManager;
    public AuthInterceptor(Context context) { this.tokenManager = new TokenManager(context); }
    @Override public Response intercept(Chain chain) throws IOException {
        Request original = chain.request();
        String token = tokenManager.getToken();
        if (token != null && !token.isEmpty()) {
            Request newReq = original.newBuilder().addHeader("Authorization", "Bearer " + token).build();
            return chain.proceed(newReq);
        }
        return chain.proceed(original);
    }
}