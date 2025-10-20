package com.evservicecenter.mobile.data.api;

import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import java.security.cert.X509Certificate;
import java.security.cert.CertificateException;

/**
 * API Client - Retrofit configuration
 * Clean Architecture - Data Layer
 */
public class ApiClient {
    
    // For Android Emulator: localhost của máy host là 10.0.2.2
    private static final String BASE_URL = "https://10.0.2.2:5001/api/";
    private static Retrofit retrofit;
    
    /**
     * Get Retrofit instance
     * @return Retrofit instance
     */
    public static Retrofit getRetrofit() {
        if (retrofit == null) {
            // Create logging interceptor
            HttpLoggingInterceptor loggingInterceptor = new HttpLoggingInterceptor();
            loggingInterceptor.setLevel(HttpLoggingInterceptor.Level.BODY);
            
            // Create OkHttp client with SSL bypass for development
            OkHttpClient client = createUnsafeOkHttpClient()
                    .addInterceptor(loggingInterceptor)
                    .connectTimeout(30, TimeUnit.SECONDS)
                    .readTimeout(30, TimeUnit.SECONDS)
                    .writeTimeout(30, TimeUnit.SECONDS)
                    .build();
            
            // Create Retrofit instance
            retrofit = new Retrofit.Builder()
                    .baseUrl(BASE_URL)
                    .client(client)
                    .addConverterFactory(GsonConverterFactory.create())
                    .build();
        }
        return retrofit;
    }
    
    /**
     * Get Auth API service
     * @return AuthApiService instance
     */
    public static AuthApiService getAuthApiService() {
        return getRetrofit().create(AuthApiService.class);
    }
    
    /**
     * Create unsafe OkHttpClient for development (bypasses SSL verification)
     * WARNING: Only use for development, never in production!
     */
    private static OkHttpClient.Builder createUnsafeOkHttpClient() {
        try {
            // Create a trust manager that accepts all certificates
            final TrustManager[] trustAllCerts = new TrustManager[] {
                new X509TrustManager() {
                    @Override
                    public void checkClientTrusted(X509Certificate[] chain, String authType) throws CertificateException {
                    }

                    @Override
                    public void checkServerTrusted(X509Certificate[] chain, String authType) throws CertificateException {
                    }

                    @Override
                    public X509Certificate[] getAcceptedIssuers() {
                        return new X509Certificate[]{};
                    }
                }
            };

            // Install the all-trusting trust manager
            final SSLContext sslContext = SSLContext.getInstance("SSL");
            sslContext.init(null, trustAllCerts, new java.security.SecureRandom());
            
            return new OkHttpClient.Builder()
                    .sslSocketFactory(sslContext.getSocketFactory(), (X509TrustManager) trustAllCerts[0])
                    .hostnameVerifier((hostname, session) -> true);
                    
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
