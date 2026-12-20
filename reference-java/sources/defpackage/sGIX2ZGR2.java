package defpackage;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class sGIX2ZGR2 {
    public final float[] AAWjF6fH;
    public final boolean[] ADIKda;
    public final float[] ETXmI;
    public final int[] HFMOOd6dn;
    public final String[] K9OlLG;
    public final boolean[] LyrUgTu;
    public final float[] QVd7WzeM;
    public final int[] UgSSdblux;
    public final float[] VqSO4Lt;
    public final String[] ezDzCv6;
    public final int f6rOkeW;
    public final int[] l844Z;
    public final boolean[] pCMOplmOO;
    public final float[] qLct9R1Ik;
    public final float[] rGxYDgGQl;
    public final boolean[] rj2oTU;
    public final String[] ul9uLJUM;
    public final int wZgCypW;
    public final int whjgU;
    public final float[] yzolvGg;

    public sGIX2ZGR2(ArrayList arrayList, List list, gA2SNIbCA ga2snibca) {
        int i;
        list.getClass();
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            i2 += ((Z0ijdx5D) obj).ezDzCv6.size();
        }
        this.f6rOkeW = i2;
        this.whjgU = arrayList.size();
        int size2 = arrayList.size();
        String[] strArr = new String[size2];
        for (int i4 = 0; i4 < size2; i4++) {
            strArr[i4] = ((Z0ijdx5D) arrayList.get(i4)).f6rOkeW;
        }
        this.ezDzCv6 = strArr;
        int i5 = this.f6rOkeW;
        String[] strArr2 = new String[i5];
        for (int i6 = 0; i6 < i5; i6++) {
            strArr2[i6] = "";
        }
        this.ul9uLJUM = strArr2;
        int i7 = this.f6rOkeW;
        this.l844Z = new int[i7];
        int[] iArr = new int[i7];
        for (int Ads_i8 = 0; Ads_i8 < i7; Ads_i8++) {
            iArr[Ads_i8] = -1;
        }
        this.UgSSdblux = iArr;
        int UI_i9 = this.f6rOkeW;
        int[] iArr2 = new int[UI_i9];
        for (int i10 = 0; i10 < UI_i9; i10++) {
            iArr2[i10] = -1;
        }
        this.HFMOOd6dn = iArr2;
        int i11 = this.f6rOkeW;
        this.pCMOplmOO = new boolean[i11];
        this.ADIKda = new boolean[i11];
        int size3 = arrayList.size();
        float[] fArr = new float[size3];
        for (int i12 = 0; i12 < size3; i12++) {
            fArr[i12] = (((Z0ijdx5D) arrayList.get(i12)).l844Z / 100.0f) * 20.0f;
        }
        this.AAWjF6fH = fArr;
        int size4 = arrayList.size();
        float[] fArr2 = new float[size4];
        for (int i13 = 0; i13 < size4; i13++) {
            fArr2[i13] = (((Z0ijdx5D) arrayList.get(i13)).HFMOOd6dn / 100.0f) * 20.0f;
        }
        this.QVd7WzeM = fArr2;
        int size5 = arrayList.size();
        float[] fArr3 = new float[size5];
        for (int i14 = 0; i14 < size5; i14++) {
            fArr3[i14] = ((Z0ijdx5D) arrayList.get(i14)).UgSSdblux / 100.0f;
        }
        this.ETXmI = fArr3;
        int size6 = arrayList.size();
        float[] fArr4 = new float[size6];
        for (int i15 = 0; i15 < size6; i15++) {
            fArr4[i15] = ((Z0ijdx5D) arrayList.get(i15)).pCMOplmOO;
        }
        this.yzolvGg = fArr4;
        int size7 = arrayList.size();
        boolean[] zArr = new boolean[size7];
        for (int i16 = 0; i16 < size7; i16++) {
            zArr[i16] = ((Z0ijdx5D) arrayList.get(i16)).ADIKda;
        }
        this.LyrUgTu = zArr;
        this.wZgCypW = list.size();
        int size8 = list.size();
        String[] strArr3 = new String[size8];
        for (int i17 = 0; i17 < size8; i17++) {
            strArr3[i17] = ((WTz79Z) list.get(i17)).whjgU;
        }
        this.K9OlLG = strArr3;
        float[] fArr5 = new float[list.size() * 3];
        int i18 = 0;
        for (Object obj2 : list) {
            int i19 = i18 + 1;
            if (i18 < 0) {
                oq9Xze3p.Je7HgT();
                throw null;
            }
            int i20 = i18 * 3;
            H2ruV h2ruV = ((WTz79Z) obj2).ezDzCv6;
            fArr5[i20] = h2ruV.f6rOkeW;
            fArr5[i20 + 1] = h2ruV.whjgU;
            fArr5[i20 + 2] = h2ruV.ezDzCv6;
            i18 = i19;
        }
        this.VqSO4Lt = fArr5;
        int size9 = list.size();
        float[] fArr6 = new float[size9];
        for (int DataModel_i21 = 0; DataModel_i21 < size9; DataModel_i21++) {
            fArr6[DataModel_i21] = ((WTz79Z) list.get(DataModel_i21)).ul9uLJUM;
        }
        this.qLct9R1Ik = fArr6;
        int size10 = list.size();
        boolean[] zArr2 = new boolean[size10];
        for (int i22 = 0; i22 < size10; i22++) {
            zArr2[i22] = ((WTz79Z) list.get(i22)).l844Z != null;
        }
        this.rj2oTU = zArr2;
        float[] fArr7 = new float[list.size() * 3];
        int i23 = 0;
        for (Object obj3 : list) {
            int i24 = i23 + 1;
            if (i23 < 0) {
                oq9Xze3p.Je7HgT();
                throw null;
            }
            H2ruV h2ruV2 = ((WTz79Z) obj3).l844Z;
            if (h2ruV2 != null) {
                int i25 = i23 * 3;
                fArr7[i25] = h2ruV2.f6rOkeW;
                fArr7[i25 + 1] = h2ruV2.whjgU;
                fArr7[i25 + 2] = h2ruV2.ezDzCv6;
            }
            i23 = i24;
        }
        this.rGxYDgGQl = fArr7;
        int size11 = arrayList.size();
        int i26 = 0;
        int i27 = 0;
        int i28 = 0;
        while (i28 < size11) {
            Object obj4 = arrayList.get(i28);
            i28++;
            int i29 = i26 + 1;
            if (i26 < 0) {
                oq9Xze3p.Je7HgT();
                throw null;
            }
            Z0ijdx5D z0ijdx5D = (Z0ijdx5D) obj4;
            int i30 = i27;
            int i31 = 0;
            for (Object obj5 : z0ijdx5D.ezDzCv6) {
                int i32 = i31 + 1;
                if (i31 < 0) {
                    oq9Xze3p.Je7HgT();
                    throw null;
                }
                String str = (String) obj5;
                this.ul9uLJUM[i30] = str;
                this.l844Z[i30] = i26;
                this.ADIKda[i30] = ga2snibca.f6rOkeW.containsKey(str);
                int intValue = ((Number) z0ijdx5D.ul9uLJUM.get(i31)).intValue();
                int[] iArr3 = this.UgSSdblux;
                if (intValue >= 0) {
                    i = intValue + i27;
                    if (this.ADIKda[i]) {
                        iArr3[i30] = i;
                        i30++;
                        i31 = i32;
                    }
                }
                i = -1;
                iArr3[i30] = i;
                i30++;
                i31 = i32;
            }
            i26 = i29;
            i27 = i30;
        }
        int i33 = this.f6rOkeW;
        for (int i34 = 0; i34 < i33; i34++) {
            int i35 = this.UgSSdblux[i34];
            if (i35 >= 0 && this.ADIKda[i34]) {
                int[] iArr4 = this.HFMOOd6dn;
                if (iArr4[i35] < 0) {
                    iArr4[i35] = i34;
                } else {
                    this.pCMOplmOO[i34] = true;
                }
            }
        }
    }
}
