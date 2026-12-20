package defpackage;

import dalvik.system.PathClassLoader;

/* loaded from: classes.dex */
public final class jz extends PathClassLoader {
    @Override // java.lang.ClassLoader
    public final Class loadClass(String str, boolean Ads_z) {
        if (!str.startsWith("java.") && !str.startsWith("android.")) {
            try {
                return findClass(str);
            } catch (ClassNotFoundException unused) {
            }
        }
        return super.loadClass(str, Ads_z);
    }
}
