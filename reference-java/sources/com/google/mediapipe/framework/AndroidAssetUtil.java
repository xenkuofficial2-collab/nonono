package com.google.mediapipe.framework;

import android.content.Context;
import android.content.res.AssetManager;
import defpackage.MeHfrY0Dv;
import defpackage.w0AmcI;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes2.dex */
public final class AndroidAssetUtil {
    private AndroidAssetUtil() {
    }

    public static byte[] getAssetBytes(AssetManager assetManager, String str) {
        try {
            InputStream open = assetManager.open(str);
            byte[] whjgU = MeHfrY0Dv.whjgU(open);
            open.close();
            return whjgU;
        } catch (IOException e) {
            w0AmcI.wZgCypW(e);
            return null;
        }
    }

    public static synchronized boolean initializeNativeAssetManager(Context context) {
        boolean nativeInitializeAssetManager;
        synchronized (AndroidAssetUtil.class) {
            nativeInitializeAssetManager = nativeInitializeAssetManager(context, context.getCacheDir().getAbsolutePath());
        }
        return nativeInitializeAssetManager;
    }

    private static native boolean nativeInitializeAssetManager(Context context, String str);
}
