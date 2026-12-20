package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.fonts.FontVariationAxis;
import android.os.Build;
import java.Ads_io.File;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class VbBTmg {
    public boolean ezDzCv6;
    public final VqSDH2 f6rOkeW;
    public final File l844Z;
    public Typeface ul9uLJUM = f6rOkeW(null);
    public final ZSYDwg6 whjgU;

    public VbBTmg(File file, ZSYDwg6 zSYDwg6, VqSDH2 vqSDH2) {
        this.f6rOkeW = vqSDH2;
        this.whjgU = zSYDwg6;
        this.l844Z = file;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Typeface f6rOkeW(Context context) {
        int i;
        int size;
        FontVariationAxis[] fontVariationAxisArr;
        int i2;
        if (context == null) {
            return null;
        }
        Typeface.Builder builder = new Typeface.Builder(this.l844Z);
        EffectDef_ahYTF0COw.whjgU(context);
        int i3 = 0;
        if (Build.VERSION.SDK_INT >= 31) {
            i2 = context.getResources().getConfiguration().fontWeightAdjustment;
            if (i2 != Integer.MAX_VALUE) {
                i = context.getResources().getConfiguration().fontWeightAdjustment;
                ArrayList arrayList = this.f6rOkeW.f6rOkeW;
                if (i != 0) {
                    int size2 = arrayList.size();
                    fontVariationAxisArr = new FontVariationAxis[size2];
                    while (i3 < size2) {
                        fontVariationAxisArr[i3] = new FontVariationAxis(((hkKMMD5) arrayList.get(i3)).whjgU(), ((hkKMMD5) arrayList.get(i3)).f6rOkeW());
                        i3++;
                    }
                } else {
                    int size3 = arrayList.size();
                    int i4 = 0;
                    while (true) {
                        if (i4 >= size3) {
                            size = arrayList.size() + 1;
                            break;
                        }
                        if (EffectDef_kpF3wsvz.efpUr(((hkKMMD5) arrayList.get(i4)).whjgU(), "wght")) {
                            size = arrayList.size();
                            break;
                        }
                        i4++;
                    }
                    FontVariationAxis[] fontVariationAxisArr2 = new FontVariationAxis[size];
                    while (i3 < size) {
                        fontVariationAxisArr2[i3] = i3 == arrayList.size() ? new FontVariationAxis("wght", EffectDef_p54LN8d.j8bBm6Bc(i + 400.0f, 1.0f, 1000.0f)) : EffectDef_kpF3wsvz.efpUr(((hkKMMD5) arrayList.get(i3)).whjgU(), "wght") ? new FontVariationAxis("wght", EffectDef_p54LN8d.j8bBm6Bc(((hkKMMD5) arrayList.get(i3)).f6rOkeW() + i, 1.0f, 1000.0f)) : new FontVariationAxis(((hkKMMD5) arrayList.get(i3)).whjgU(), ((hkKMMD5) arrayList.get(i3)).f6rOkeW());
                        i3++;
                    }
                    fontVariationAxisArr = fontVariationAxisArr2;
                }
                return builder.setFontVariationSettings(fontVariationAxisArr).build();
            }
        }
        i = 0;
        ArrayList arrayList2 = this.f6rOkeW.f6rOkeW;
        if (i != 0) {
        }
        return builder.setFontVariationSettings(fontVariationAxisArr).build();
    }

    public final String toString() {
        return "Font(file=" + this.l844Z + ", weight=" + this.whjgU + ", style=" + ((Object) "Normal") + ')';
    }
}
