package defpackage;

import android.graphics.Color;

/* loaded from: classes2.dex */
public final class tiLYYe30L {
    public final int AAWjF6fH;
    public final boolean ADIKda;
    public final boolean HFMOOd6dn;
    public final boolean UgSSdblux;
    public final Integer ezDzCv6;
    public final String f6rOkeW;
    public final float l844Z;
    public final boolean pCMOplmOO;
    public final Integer ul9uLJUM;
    public final int whjgU;

    public tiLYYe30L(String str, int i, Integer num, Integer num2, float f, boolean Ads_z, boolean z2, boolean z3, boolean Ads_z4, int i2) {
        this.f6rOkeW = str;
        this.whjgU = i;
        this.ezDzCv6 = num;
        this.ul9uLJUM = num2;
        this.l844Z = f;
        this.UgSSdblux = Ads_z;
        this.HFMOOd6dn = z2;
        this.pCMOplmOO = z3;
        this.ADIKda = Ads_z4;
        this.AAWjF6fH = i2;
    }

    public static Integer f6rOkeW(String str) {
        try {
            long parseLong = str.startsWith("&H") ? Long.parseLong(str.substring(2), 16) : Long.parseLong(str);
            PoseTrack_ATPsxy9L.IexGxNR(parseLong <= 4294967295L);
            return Integer.valueOf(Color.argb(EffectDef_QiFiuoIc.AAWjF6fH(((parseLong >> 24) & 255) ^ 255), EffectDef_QiFiuoIc.AAWjF6fH(parseLong & 255), EffectDef_QiFiuoIc.AAWjF6fH((parseLong >> 8) & 255), EffectDef_QiFiuoIc.AAWjF6fH((parseLong >> 16) & 255)));
        } catch (IllegalArgumentException e) {
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 36);
            sb.append("Failed to parse color expression: '");
            sb.append(str);
            sb.append("'");
            EffectDef_ZbzY8.ABtCvv(sb.toString(), e);
            return null;
        }
    }

    public static boolean whjgU(String str) {
        try {
            int parseInt = Integer.parseInt(str);
            return parseInt == 1 || parseInt == -1;
        } catch (NumberFormatException e) {
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 33);
            sb.append("Failed to parse boolean value: '");
            sb.append(str);
            sb.append("'");
            EffectDef_ZbzY8.ABtCvv(sb.toString(), e);
            return false;
        }
    }
}
