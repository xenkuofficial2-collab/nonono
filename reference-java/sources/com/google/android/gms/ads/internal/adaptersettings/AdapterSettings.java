package com.google.android.gms.ads.internal.adaptersettings;

import defpackage.g5;
import defpackage.pc;

/* loaded from: classes2.dex */
class AdapterSettings {
    private static volatile AdapterSettings instance;
    private final pc adapterSettingsInternal = g5.l844Z.ul9uLJUM;

    private boolean getBoolean(String str, boolean z) {
        pc pcVar = this.adapterSettingsInternal;
        pcVar.getClass();
        return !str.startsWith("adapter:") ? z : pcVar.ezDzCv6.optBoolean(str, z);
    }

    private float getFloat(String str, float f) {
        pc pcVar = this.adapterSettingsInternal;
        pcVar.getClass();
        return !str.startsWith("adapter:") ? f : (float) pcVar.ezDzCv6.optDouble(str, f);
    }

    public static AdapterSettings getInstance() {
        if (instance == null) {
            synchronized (AdapterSettings.class) {
                try {
                    if (instance == null) {
                        instance = new AdapterSettings();
                    }
                } finally {
                }
            }
        }
        return instance;
    }

    private int getInt(String str, int i) {
        pc pcVar = this.adapterSettingsInternal;
        pcVar.getClass();
        return !str.startsWith("adapter:") ? i : pcVar.ezDzCv6.optInt(str, i);
    }

    private long getLong(String str, long j) {
        pc pcVar = this.adapterSettingsInternal;
        pcVar.getClass();
        return !str.startsWith("adapter:") ? j : pcVar.ezDzCv6.optLong(str, j);
    }

    private String getString(String str, String str2) {
        pc pcVar = this.adapterSettingsInternal;
        pcVar.getClass();
        return !str.startsWith("adapter:") ? str2 : pcVar.ezDzCv6.optString(str, str2);
    }
}
