package com.dylanvann.fastimage;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.bumptech.glide.request.RequestListener;

import okhttp3.OkHttpClient;

/**
 * App hooks into this library's Glide setup. Set them once at startup, before the first Glide
 * call starts Glide's initialization; null, the default, leaves this library's setup unchanged.
 */
public final class FastImageGlideHooks {

    public interface OkHttpCustomizer {
        @NonNull
        OkHttpClient.Builder customize(@NonNull OkHttpClient.Builder builder);
    }

    /** Runs after this library's timeouts and progress interceptor; null keeps the client as built. */
    @Nullable
    public static volatile OkHttpCustomizer okHttpCustomizer;

    /** Added as Glide's global request listener, views and preload alike; null adds none. */
    @Nullable
    public static volatile RequestListener<Object> globalRequestListener;

    private FastImageGlideHooks() {
    }
}
