package defpackage;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.res.AssetManager;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Build;
import java.Ads_io.File;
import java.Ads_io.FileInputStream;
import java.Ads_io.FileNotFoundException;
import java.Ads_io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public final class NcFkgVSma {
    public Object HFMOOd6dn;
    public Object UgSSdblux;
    public Object ezDzCv6;
    public Object f6rOkeW;
    public Object l844Z;
    public final Object ul9uLJUM;
    public boolean whjgU;

    public NcFkgVSma(AQxJ86p36 aQxJ86p36, Map map, X6fMYNBX x6fMYNBX) {
        H2ruV HFMOOd6dn;
        aQxJ86p36.getClass();
        this.ezDzCv6 = aQxJ86p36;
        this.ul9uLJUM = map;
        this.f6rOkeW = x6fMYNBX;
        H2ruV h2ruV = new H2ruV(TimelineKeyframeEngine.ezDzCv6, 1.0f, TimelineKeyframeEngine.ezDzCv6);
        H2ruV HFMOOd6dn2 = HFMOOd6dn(x6fMYNBX.ul9uLJUM);
        H2ruV rj2oTU = (HFMOOd6dn2 == null || (HFMOOd6dn = HFMOOd6dn(x6fMYNBX.f6rOkeW)) == null) ? null : rj2oTU(HFMOOd6dn2.ezDzCv6(HFMOOd6dn));
        if (rj2oTU != null && l844Z(rj2oTU, h2ruV) < 0.5f) {
            h2ruV = rj2oTU;
        }
        QYVbb qYVbb = x6fMYNBX.l844Z;
        String str = qYVbb.whjgU;
        if (str == null && (str = qYVbb.f6rOkeW) == null) {
            str = qYVbb.ul9uLJUM;
        }
        H2ruV HFMOOd6dn3 = HFMOOd6dn(str);
        QYVbb qYVbb2 = x6fMYNBX.UgSSdblux;
        String str2 = qYVbb2.whjgU;
        if (str2 == null && (str2 = qYVbb2.f6rOkeW) == null) {
            str2 = qYVbb2.ul9uLJUM;
        }
        H2ruV HFMOOd6dn4 = HFMOOd6dn(str2);
        H2ruV ezDzCv6 = (HFMOOd6dn3 == null || HFMOOd6dn4 == null) ? null : HFMOOd6dn3.ezDzCv6(HFMOOd6dn4);
        H2ruV rj2oTU2 = ezDzCv6 != null ? rj2oTU(ezDzCv6.ezDzCv6(h2ruV.l844Z(l844Z(ezDzCv6, h2ruV)))) : null;
        this.l844Z = h2ruV;
        H2ruV h2ruV2 = rj2oTU2 == null ? new H2ruV(1.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6) : rj2oTU2;
        this.UgSSdblux = h2ruV2;
        H2ruV rj2oTU3 = rj2oTU(h2ruV2.whjgU(h2ruV));
        this.HFMOOd6dn = rj2oTU3 == null ? new H2ruV(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f) : rj2oTU3;
        this.whjgU = rj2oTU2 != null;
    }

    public static final Map ADIKda(NcFkgVSma ncFkgVSma, H2ruV h2ruV, float f, float f2) {
        X6fMYNBX x6fMYNBX = (X6fMYNBX) ncFkgVSma.f6rOkeW;
        boolean isEmpty = x6fMYNBX.ezDzCv6.isEmpty();
        String str = x6fMYNBX.ul9uLJUM;
        return isEmpty ? ncFkgVSma.ETXmI(f + f2, h2ruV, str) : P70L5.QsFrG(ncFkgVSma.ETXmI(f, h2ruV, str), ncFkgVSma.qLct9R1Ik(x6fMYNBX.ezDzCv6, h2ruV, f2));
    }

    public static H2ruV f6rOkeW(H2ruV h2ruV, H2ruV h2ruV2) {
        H2ruV whjgU = h2ruV.whjgU(h2ruV2);
        if (((float) Math.sqrt(l844Z(whjgU, whjgU))) < 0.001f) {
            return null;
        }
        return rj2oTU(whjgU);
    }

    public static float l844Z(H2ruV h2ruV, H2ruV h2ruV2) {
        return (h2ruV.ezDzCv6 * h2ruV2.ezDzCv6) + (h2ruV.whjgU * h2ruV2.whjgU) + (h2ruV.f6rOkeW * h2ruV2.f6rOkeW);
    }

    public static H2ruV rj2oTU(H2ruV h2ruV) {
        float sqrt = (float) Math.sqrt(l844Z(h2ruV, h2ruV));
        if (Math.abs(sqrt) > Float.MAX_VALUE || sqrt < 1.0E-6f) {
            return null;
        }
        return h2ruV.l844Z(1.0f / sqrt);
    }

    public PMNuJ88 AAWjF6fH(boolean Ads_z) {
        H2ruV f6rOkeW;
        X6fMYNBX x6fMYNBX = (X6fMYNBX) this.f6rOkeW;
        QYVbb qYVbb = Ads_z ? x6fMYNBX.l844Z : x6fMYNBX.UgSSdblux;
        String str = qYVbb.l844Z;
        if (str == null) {
            return null;
        }
        String str2 = qYVbb.UgSSdblux;
        if (str2 == null) {
            str2 = qYVbb.HFMOOd6dn;
        }
        H2ruV ul9uLJUM = ul9uLJUM(str, str2);
        if (ul9uLJUM == null || (f6rOkeW = f6rOkeW(ul9uLJUM, (H2ruV) this.HFMOOd6dn)) == null) {
            return null;
        }
        return new PMNuJ88(-100.0f, oq9Xze3p.w1oFEcp8(new DataModel_yluye(Float.valueOf(100.0f), ETXmI(90.0f, f6rOkeW, str)), new DataModel_yluye(Float.valueOf(-100.0f), ETXmI(-30.0f, f6rOkeW, str))));
    }

    public Map ETXmI(float f, H2ruV h2ruV, String str) {
        H2ruV QVd7WzeM = QVd7WzeM(f, h2ruV, str);
        if (QVd7WzeM == null) {
            return LQieKsISC.ADIKda;
        }
        Map singletonMap = Collections.singletonMap(str, QVd7WzeM);
        singletonMap.getClass();
        return singletonMap;
    }

    public H2ruV HFMOOd6dn(String str) {
        tCN3uD tcn3ud;
        if (str == null || (tcn3ud = (tCN3uD) ((Map) this.ul9uLJUM).get(str)) == null) {
            return null;
        }
        return tcn3ud.f6rOkeW;
    }

    public void K9OlLG(final int i, final Serializable serializable) {
        new Runnable() { // from class: eGrZtyhZ
            @Override // java.lang.Runnable
            public final void run() {
                ((e5Ajv) NcFkgVSma.this.ezDzCv6).ADIKda(i, serializable);
            }
        }.run();
    }

    public boolean LyrUgTu(Uri uri) {
        ContentValues contentValues = new ContentValues();
        boolean Ads_z = this.whjgU;
        if (Ads_z) {
            contentValues.put("is_pending", (Integer) 0);
        } else {
            File file = (File) this.ezDzCv6;
            contentValues.put("_size", Long.valueOf(file != null ? file.length() : 0L));
        }
        boolean z2 = ((ContentResolver) this.ul9uLJUM).update(uri, contentValues, null, null) == 1;
        if (z2 && !Ads_z) {
            try {
                Context context = (Context) this.HFMOOd6dn;
                File file2 = (File) this.ezDzCv6;
                if (file2 == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                MediaScannerConnection.scanFile(context, new String[]{file2.getAbsolutePath()}, new String[]{((VA9YPkl) this.UgSSdblux).ADIKda}, null);
                return z2;
            } catch (Exception unused) {
            }
        }
        return z2;
    }

    public H2ruV QVd7WzeM(float f, H2ruV h2ruV, String str) {
        double[] YjE2wtb2;
        tCN3uD tcn3ud = (tCN3uD) ((Map) this.ul9uLJUM).get(str);
        if (tcn3ud == null) {
            return null;
        }
        float l844Z = l844Z(tcn3ud.whjgU, h2ruV);
        float l844Z2 = l844Z(tcn3ud.ezDzCv6, h2ruV);
        float l844Z3 = l844Z(tcn3ud.ul9uLJUM, h2ruV);
        if (Math.abs(l844Z) > Float.MAX_VALUE || Math.abs(l844Z2) > Float.MAX_VALUE || Math.abs(l844Z3) > Float.MAX_VALUE) {
            Analytics_hLre3N.wZgCypW("Nonfinite model vector");
            return null;
        }
        double sqrt = Math.sqrt((l844Z3 * l844Z3) + (l844Z2 * l844Z2) + (l844Z * l844Z));
        if (sqrt < 1.0E-12d || Math.abs(f) > Float.MAX_VALUE) {
            YjE2wtb2 = Graphics_k91.YjE2wtb2();
        } else {
            double d = (f * 0.017453292519943295d) / 2.0d;
            double sin = Math.sin(d) / sqrt;
            YjE2wtb2 = new double[]{l844Z * sin, l844Z2 * sin, l844Z3 * sin, Math.cos(d)};
        }
        return Graphics_k91.nccOKIk2y(YjE2wtb2);
    }

    public PMNuJ88 UgSSdblux(boolean Ads_z) {
        H2ruV HFMOOd6dn;
        H2ruV HFMOOd6dn2;
        H2ruV f6rOkeW;
        H2ruV QVd7WzeM;
        X6fMYNBX x6fMYNBX = (X6fMYNBX) this.f6rOkeW;
        Map map = (Ads_z ? x6fMYNBX.l844Z : x6fMYNBX.UgSSdblux).ADIKda;
        List list = (List) map.get(nzLX2USK.AAWjF6fH);
        nzLX2USK nzlx2usk = nzLX2USK.QVd7WzeM;
        if (list == null && (list = (List) map.get(nzlx2usk)) == null) {
            return null;
        }
        List list2 = (List) map.get(nzLX2USK.yzolvGg);
        if ((list2 == null && (list2 = (List) map.get(nzLX2USK.ETXmI)) == null) || EffectDef_kpF3wsvz.efpUr(list.get(0), list2.get(0)) || (HFMOOd6dn = HFMOOd6dn((String) list.get(0))) == null || (HFMOOd6dn2 = HFMOOd6dn((String) list2.get(0))) == null) {
            return null;
        }
        H2ruV ezDzCv6 = HFMOOd6dn.ezDzCv6(HFMOOd6dn2);
        List list3 = (List) map.get(nzlx2usk);
        if (list3 != null) {
            list = list3;
        }
        H2ruV VqSO4Lt = VqSO4Lt(list, 0);
        if (VqSO4Lt == null) {
            return null;
        }
        H2ruV rj2oTU = rj2oTU(ezDzCv6.whjgU(VqSO4Lt).l844Z(Ads_z ? -1.0f : 1.0f));
        if (rj2oTU == null) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            nzLX2USK nzlx2usk2 = (nzLX2USK) entry.getKey();
            List list4 = (List) entry.getValue();
            float[] fArr = nzlx2usk2 == nzLX2USK.ADIKda ? new float[]{30.0f, 30.0f, 30.0f} : new float[]{70.0f, 90.0f, 70.0f};
            int min = Math.min(list4.size(), fArr.length);
            for (int i = 0; i < min; i++) {
                H2ruV VqSO4Lt2 = VqSO4Lt(list4, i);
                if (VqSO4Lt2 != null && (f6rOkeW = f6rOkeW(VqSO4Lt2, rj2oTU)) != null && (QVd7WzeM = QVd7WzeM(fArr[i], f6rOkeW, (String) list4.get(i))) != null) {
                    linkedHashMap.put(list4.get(i), QVd7WzeM);
                }
            }
        }
        return new PMNuJ88(TimelineKeyframeEngine.ezDzCv6, Timeline_xc1.LjzdkTaiR(new DataModel_yluye(Float.valueOf(100.0f), linkedHashMap)));
    }

    public H2ruV VqSO4Lt(List list, int i) {
        H2ruV ul9uLJUM;
        String str = (String) list.get(i);
        String str2 = (String) BVWVeKmIb.rhcemTaC(list, i + 1);
        if (str2 == null) {
            Ary37 ary37 = (Ary37) BVWVeKmIb.Jtx7w0m(((AQxJ86p36) this.ezDzCv6).f6rOkeW(str));
            str2 = ary37 != null ? ary37.f6rOkeW : null;
        }
        if (str2 != null && (ul9uLJUM = ul9uLJUM(str, str2)) != null) {
            return ul9uLJUM;
        }
        if (i > 0) {
            return VqSO4Lt(list, i - 1);
        }
        return null;
    }

    public PMNuJ88 ezDzCv6(boolean Ads_z) {
        H2ruV ul9uLJUM;
        H2ruV f6rOkeW;
        X6fMYNBX x6fMYNBX = (X6fMYNBX) this.f6rOkeW;
        QYVbb qYVbb = Ads_z ? x6fMYNBX.l844Z : x6fMYNBX.UgSSdblux;
        String str = qYVbb.UgSSdblux;
        if (str == null || (ul9uLJUM = ul9uLJUM(str, qYVbb.HFMOOd6dn)) == null || (f6rOkeW = f6rOkeW(ul9uLJUM, ((H2ruV) this.HFMOOd6dn).l844Z(-1.0f))) == null) {
            return null;
        }
        return new PMNuJ88(TimelineKeyframeEngine.ezDzCv6, Timeline_xc1.LjzdkTaiR(new DataModel_yluye(Float.valueOf(100.0f), ETXmI(120.0f, f6rOkeW, str))));
    }

    public PMNuJ88 pCMOplmOO(H2ruV h2ruV, float f, float f2, float f3, float f4) {
        return new PMNuJ88(-100.0f, oq9Xze3p.w1oFEcp8(new DataModel_yluye(Float.valueOf(100.0f), ADIKda(this, h2ruV, f, f2)), new DataModel_yluye(Float.valueOf(-100.0f), ADIKda(this, h2ruV, -f3, -f4))));
    }

    public Map qLct9R1Ik(ArrayList arrayList, H2ruV h2ruV, float f) {
        if (arrayList.isEmpty()) {
            return LQieKsISC.ADIKda;
        }
        float size = f / arrayList.size();
        CG2OL92Z7 cg2ol92z7 = new CG2OL92Z7();
        int size2 = arrayList.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            String str = (String) obj;
            H2ruV QVd7WzeM = QVd7WzeM(size, h2ruV, str);
            if (QVd7WzeM != null) {
            }
        }
        return cg2ol92z7.whjgU();
    }

    public H2ruV ul9uLJUM(String str, String str2) {
        H2ruV HFMOOd6dn;
        H2ruV HFMOOd6dn2 = HFMOOd6dn(str);
        if (HFMOOd6dn2 == null || (HFMOOd6dn = HFMOOd6dn(str2)) == null) {
            return null;
        }
        return rj2oTU(HFMOOd6dn.ezDzCv6(HFMOOd6dn2));
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0039, code lost:
    
        if (r4 == null) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public PMNuJ88 wZgCypW(boolean Ads_z) {
        H2ruV h2ruV = (H2ruV) this.l844Z;
        X6fMYNBX x6fMYNBX = (X6fMYNBX) this.f6rOkeW;
        QYVbb qYVbb = Ads_z ? x6fMYNBX.l844Z : x6fMYNBX.UgSSdblux;
        String str = qYVbb.whjgU;
        if (str != null) {
            String str2 = qYVbb.ezDzCv6;
            if (str2 == null) {
                str2 = qYVbb.ul9uLJUM;
            }
            H2ruV ul9uLJUM = ul9uLJUM(str, str2);
            if (ul9uLJUM != null) {
                H2ruV f6rOkeW = f6rOkeW(ul9uLJUM, h2ruV);
                if (f6rOkeW == null) {
                    H2ruV h2ruV2 = (H2ruV) this.UgSSdblux;
                    if (!Ads_z) {
                        h2ruV2 = h2ruV2.l844Z(-1.0f);
                    }
                    f6rOkeW = f6rOkeW(ul9uLJUM, h2ruV2);
                }
                float min = Math.min(60.0f, ((((float) Math.acos(EffectDef_p54LN8d.j8bBm6Bc(-l844Z(ul9uLJUM, h2ruV), -1.0f, 1.0f))) * 180.0f) / 3.1415927f) - 5.0f);
                return new PMNuJ88(-100.0f, vgE25n5N.krCyMP(new DataModel_yluye[]{new DataModel_yluye(Float.valueOf(100.0f), ETXmI(90.0f, f6rOkeW, str)), min >= 1.0f ? new DataModel_yluye(Float.valueOf(-100.0f), ETXmI(-min, f6rOkeW, str)) : null}));
            }
        }
        return null;
    }

    public PMNuJ88 whjgU(boolean Ads_z) {
        H2ruV ul9uLJUM;
        H2ruV f6rOkeW;
        X6fMYNBX x6fMYNBX = (X6fMYNBX) this.f6rOkeW;
        QYVbb qYVbb = Ads_z ? x6fMYNBX.l844Z : x6fMYNBX.UgSSdblux;
        String str = qYVbb.ezDzCv6;
        if (str == null || (ul9uLJUM = ul9uLJUM(str, qYVbb.ul9uLJUM)) == null || (f6rOkeW = f6rOkeW(ul9uLJUM, (H2ruV) this.HFMOOd6dn)) == null) {
            return null;
        }
        return new PMNuJ88(TimelineKeyframeEngine.ezDzCv6, Timeline_xc1.LjzdkTaiR(new DataModel_yluye(Float.valueOf(100.0f), ETXmI(110.0f, f6rOkeW, str))));
    }

    public FileInputStream yzolvGg(AssetManager assetManager, String str) {
        try {
            return assetManager.openFd(str).createInputStream();
        } catch (FileNotFoundException e) {
            String message = e.getMessage();
            if (message == null) {
                return null;
            }
            message.contains("compressed");
            return null;
        }
    }

    public NcFkgVSma(Context context) {
        this.ezDzCv6 = context;
        this.ul9uLJUM = u02.UgSSdblux;
    }

    public NcFkgVSma(boolean Ads_z, UI_vCrHxP vcrhxp, ArrayList arrayList, String str, f1nT5 f1nt5, Integer num, keVpa kevpa) {
        kevpa.getClass();
        this.whjgU = Ads_z;
        this.ezDzCv6 = vcrhxp;
        this.ul9uLJUM = arrayList;
        this.f6rOkeW = str;
        this.l844Z = f1nt5;
        this.UgSSdblux = num;
        this.HFMOOd6dn = kevpa;
    }

    public NcFkgVSma(Context context, BillingSubscriptionManager zrEd35, Analytics_xm xmVar) {
        int i = ip.QVd7WzeM;
        this.HFMOOd6dn = ru.qLct9R1Ik;
        this.ezDzCv6 = context;
        this.ul9uLJUM = zrEd35;
        this.f6rOkeW = xmVar;
        this.l844Z = new b62(this, true);
        this.UgSSdblux = new b62(this, false);
    }

    public NcFkgVSma(AssetManager assetManager, dSta2FfV2 dsta2ffv2, e5Ajv e5ajv, String str, File file) {
        byte[] bArr;
        this.whjgU = false;
        this.ezDzCv6 = e5ajv;
        this.f6rOkeW = str;
        this.l844Z = file;
        int i = Build.VERSION.SDK_INT;
        if (i >= 31) {
            bArr = EffectDef_dw.UgSSdblux;
        } else {
            switch (i) {
                case 27:
                    bArr = EffectDef_dw.pCMOplmOO;
                    break;
                case 28:
                case 29:
                case Token.NEW /* 30 */:
                    bArr = EffectDef_dw.HFMOOd6dn;
                    break;
                default:
                    bArr = null;
                    break;
            }
        }
        this.ul9uLJUM = bArr;
    }

    public NcFkgVSma(ContentResolver contentResolver, Uri uri, String str, VA9YPkl vA9YPkl, boolean Ads_z, Context context) {
        this.ul9uLJUM = contentResolver;
        this.l844Z = uri;
        this.f6rOkeW = str;
        this.UgSSdblux = vA9YPkl;
        this.whjgU = Ads_z;
        this.HFMOOd6dn = context;
    }
}
