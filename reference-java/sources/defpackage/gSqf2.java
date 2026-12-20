package defpackage;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.TypedValue;
import org.xmlpull.v1.XmlPullParser;

/* loaded from: classes.dex */
public final class gSqf2 {
    public final OYFP5 ezDzCv6;
    public final XmlPullParser f6rOkeW;
    public int whjgU = 0;

    public gSqf2(XmlResourceParser xmlResourceParser) {
        this.f6rOkeW = xmlResourceParser;
        OYFP5 oyfp5 = new OYFP5();
        oyfp5.f6rOkeW = new float[64];
        this.ezDzCv6 = oyfp5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gSqf2)) {
            return false;
        }
        gSqf2 gsqf2 = (gSqf2) obj;
        return EffectDef_kpF3wsvz.efpUr(this.f6rOkeW, gsqf2.f6rOkeW) && this.whjgU == gsqf2.whjgU;
    }

    public final void ezDzCv6(int i) {
        this.whjgU = i | this.whjgU;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0034, code lost:
    
        if (r8 == null) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final pv f6rOkeW(TypedArray typedArray, Resources.Theme theme, String str, int i) {
        pv pvVar;
        if (EffectDef_b7ZaW2Sr.l844Z(this.f6rOkeW, str)) {
            TypedValue typedValue = new TypedValue();
            typedArray.getValue(i, typedValue);
            int i2 = typedValue.type;
            if (i2 < 28 || i2 > 31) {
                try {
                    pvVar = pv.f6rOkeW(typedArray.getResources(), typedArray.getResourceId(i, 0), theme);
                } catch (Exception unused) {
                    pvVar = null;
                }
            } else {
                pvVar = new pv(null, typedValue.data, 1);
            }
            ezDzCv6(typedArray.getChangingConfigurations());
            return pvVar;
        }
        pvVar = new pv(null, 0, 1);
        ezDzCv6(typedArray.getChangingConfigurations());
        return pvVar;
    }

    public final int hashCode() {
        return Integer.hashCode(this.whjgU) + (this.f6rOkeW.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AndroidVectorParser(xmlParser=");
        sb.append(this.f6rOkeW);
        sb.append(", config=");
        return v9PYFr2V.LyrUgTu(sb, this.whjgU, ')');
    }

    public final float whjgU(TypedArray typedArray, String str, int i, float f) {
        if (EffectDef_b7ZaW2Sr.l844Z(this.f6rOkeW, str)) {
            f = typedArray.getFloat(i, f);
        }
        ezDzCv6(typedArray.getChangingConfigurations());
        return f;
    }
}
