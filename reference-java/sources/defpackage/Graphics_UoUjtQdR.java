package defpackage;

import android.graphics.Bitmap;
import android.graphics.Rect;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.zip.Inflater;

/* loaded from: classes2.dex */
public final class Graphics_UoUjtQdR implements WfVAZebBs {
    public static final jc66USgmO yzolvGg;
    public Inflater ETXmI;
    public final Zohj4 QVd7WzeM;
    public final xi0 ADIKda = new xi0();
    public final xi0 AAWjF6fH = new xi0();

    static {
        d41 d41Var = h41.AAWjF6fH;
        yzolvGg = new jc66USgmO(-9223372036854775807L, -9223372036854775807L, l51.yzolvGg);
    }

    public Graphics_UoUjtQdR(List list) {
        int i;
        Zohj4 zohj4 = new Zohj4();
        this.QVd7WzeM = zohj4;
        String trim = new String((byte[]) list.get(0), StandardCharsets.UTF_8).trim();
        String str = to0.f6rOkeW;
        for (String str2 : trim.split("\\r?\\n", -1)) {
            if (str2.startsWith("palette: ")) {
                String[] split = str2.substring(9).split(",", -1);
                zohj4.UgSSdblux = new int[split.length];
                for (int i2 = 0; i2 < split.length; i2++) {
                    int[] iArr = zohj4.UgSSdblux;
                    try {
                        i = Integer.parseInt(split[i2].trim(), 16);
                    } catch (RuntimeException e) {
                        EffectDef_ZbzY8.ABtCvv("Parsing color failed", e);
                        i = 0;
                    }
                    iArr[i2] = i;
                }
            } else if (str2.startsWith("size: ")) {
                String[] split2 = str2.substring(6).trim().split("x", -1);
                if (split2.length != 2) {
                    StringBuilder sb = new StringBuilder(str2.length() + 36);
                    sb.append("Ignoring malformed IDX size line: '");
                    sb.append(str2);
                    sb.append("'");
                    EffectDef_ZbzY8.EdgpIq(sb.toString());
                } else {
                    try {
                        zohj4.HFMOOd6dn = Integer.parseInt(split2[0]);
                        zohj4.pCMOplmOO = Integer.parseInt(split2[1]);
                        zohj4.ul9uLJUM = true;
                    } catch (RuntimeException e2) {
                        EffectDef_ZbzY8.ABtCvv("Parsing IDX failed", e2);
                    }
                }
            }
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:77:0x00ba. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x02a5  */
    @Override // defpackage.WfVAZebBs
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void QVd7WzeM(byte[] bArr, int i, int i2, Graphics_dVNAZ1rfE dvnaz1rfe) {
        jc66USgmO jc66usgmo;
        int i3;
        long j;
        int i4;
        long j2;
        Graphics_my myVar;
        long j3;
        long j4;
        Rect rect;
        xi0 xi0Var = this.ADIKda;
        xi0Var.nccOKIk2y(i + i2, bArr);
        xi0Var.JDp16(i);
        if (this.ETXmI == null) {
            this.ETXmI = new Inflater();
        }
        Inflater inflater = this.ETXmI;
        xi0 xi0Var2 = this.AAWjF6fH;
        if (to0.ADIKda(xi0Var, xi0Var2, inflater)) {
            xi0Var.nccOKIk2y(xi0Var2.ezDzCv6, xi0Var2.f6rOkeW);
        }
        Zohj4 zohj4 = this.QVd7WzeM;
        long j5 = -9223372036854775807L;
        zohj4.whjgU = -9223372036854775807L;
        zohj4.ezDzCv6 = -9223372036854775807L;
        int i5 = 0;
        zohj4.l844Z = false;
        zohj4.ADIKda = null;
        zohj4.AAWjF6fH = -1;
        zohj4.QVd7WzeM = -1;
        int wG8XtF = xi0Var.wG8XtF();
        if (wG8XtF < 2 || xi0Var.jFnKp() != wG8XtF) {
            jc66usgmo = yzolvGg;
        } else {
            int[] iArr = zohj4.f6rOkeW;
            if (zohj4.UgSSdblux == null) {
                EffectDef_ZbzY8.EdgpIq("Skipping SPU (Ads_no palette)");
            } else if (zohj4.ul9uLJUM) {
                int i6 = xi0Var.whjgU - 2;
                xi0Var.JDp16(xi0Var.jFnKp() + i6);
                while (true) {
                    int i7 = 4;
                    if (xi0Var.wG8XtF() < 4) {
                        j = j5;
                        i4 = i5;
                        i3 = i4;
                    } else {
                        int Ads_i8 = xi0Var.whjgU;
                        int jFnKp = xi0Var.jFnKp() * 10000;
                        int jFnKp2 = xi0Var.jFnKp() + i6;
                        i3 = (jFnKp2 == Ads_i8 || jFnKp2 >= xi0Var.ezDzCv6) ? i5 : 1;
                        int UI_i9 = i3 != 0 ? jFnKp2 : xi0Var.ezDzCv6;
                        j = j5;
                        int i10 = 1;
                        while (xi0Var.whjgU < UI_i9 && i10 != 0) {
                            long j6 = jFnKp;
                            int BeCsUfuE = xi0Var.BeCsUfuE();
                            int i11 = i5;
                            if (BeCsUfuE != 255) {
                                switch (BeCsUfuE) {
                                    case 0:
                                        i5 = i11;
                                        i10 = 1;
                                        break;
                                    case 1:
                                        zohj4.whjgU = j6;
                                        i5 = i11;
                                        i10 = 1;
                                        i7 = 4;
                                        break;
                                    case 2:
                                        zohj4.ezDzCv6 = j6;
                                        i5 = i11;
                                        i10 = 1;
                                        i7 = 4;
                                        break;
                                    case 3:
                                        if (xi0Var.wG8XtF() < 2) {
                                            EffectDef_ZbzY8.EdgpIq("Incomplete color command");
                                            i5 = i11;
                                            i10 = i5;
                                            i7 = 4;
                                            break;
                                        } else {
                                            int BeCsUfuE2 = xi0Var.BeCsUfuE();
                                            int BeCsUfuE3 = xi0Var.BeCsUfuE();
                                            int[] iArr2 = zohj4.UgSSdblux;
                                            int i12 = BeCsUfuE2 >> 4;
                                            if (i12 >= iArr2.length) {
                                                i12 = i11;
                                            }
                                            iArr[3] = iArr2[i12];
                                            int i13 = BeCsUfuE2 & 15;
                                            if (i13 >= iArr2.length) {
                                                i13 = i11;
                                            }
                                            iArr[2] = iArr2[i13];
                                            int i14 = BeCsUfuE3 >> 4;
                                            if (i14 >= iArr2.length) {
                                                i14 = i11;
                                            }
                                            iArr[1] = iArr2[i14];
                                            int i15 = BeCsUfuE3 & 15;
                                            if (i15 >= iArr2.length) {
                                                i15 = i11;
                                            }
                                            iArr[i11] = iArr2[i15];
                                            zohj4.l844Z = true;
                                            i5 = i11;
                                            i10 = 1;
                                            i7 = 4;
                                        }
                                    case 4:
                                        if (xi0Var.wG8XtF() >= 2) {
                                            if (zohj4.l844Z) {
                                                int BeCsUfuE4 = xi0Var.BeCsUfuE();
                                                int BeCsUfuE5 = xi0Var.BeCsUfuE();
                                                iArr[3] = (((BeCsUfuE4 >> 4) * 17) << 24) | (iArr[3] & 16777215);
                                                iArr[2] = (((BeCsUfuE4 & 15) * 17) << 24) | (iArr[2] & 16777215);
                                                iArr[1] = (iArr[1] & 16777215) | (((BeCsUfuE5 >> 4) * 17) << 24);
                                                iArr[i11] = (iArr[i11] & 16777215) | (((BeCsUfuE5 & 15) * 17) << 24);
                                                i5 = i11;
                                                i10 = 1;
                                                i7 = 4;
                                                break;
                                            } else {
                                                EffectDef_ZbzY8.EdgpIq("Ignoring alpha command before color command");
                                            }
                                        } else {
                                            EffectDef_ZbzY8.EdgpIq("Incomplete alpha command");
                                        }
                                        i5 = i11;
                                        i10 = i5;
                                        i7 = 4;
                                    case 5:
                                        if (xi0Var.wG8XtF() >= 6) {
                                            int BeCsUfuE6 = xi0Var.BeCsUfuE();
                                            int BeCsUfuE7 = xi0Var.BeCsUfuE();
                                            int i16 = BeCsUfuE7 >> 4;
                                            int BeCsUfuE8 = ((BeCsUfuE7 & 15) << 8) | xi0Var.BeCsUfuE();
                                            int BeCsUfuE9 = xi0Var.BeCsUfuE();
                                            int BeCsUfuE10 = xi0Var.BeCsUfuE();
                                            zohj4.ADIKda = new Rect((BeCsUfuE6 << i7) | i16, (BeCsUfuE9 << i7) | (BeCsUfuE10 >> 4), BeCsUfuE8 + 1, (((BeCsUfuE10 & 15) << 8) | xi0Var.BeCsUfuE()) + 1);
                                            i5 = i11;
                                            i10 = 1;
                                            i7 = 4;
                                            break;
                                        } else {
                                            EffectDef_ZbzY8.EdgpIq("Incomplete area command");
                                            break;
                                        }
                                    case 6:
                                        if (xi0Var.wG8XtF() >= i7) {
                                            zohj4.AAWjF6fH = xi0Var.jFnKp();
                                            zohj4.QVd7WzeM = xi0Var.jFnKp();
                                            i5 = i11;
                                            i10 = 1;
                                            break;
                                        } else {
                                            EffectDef_ZbzY8.EdgpIq("Incomplete offsets command");
                                            break;
                                        }
                                    default:
                                        cJndfciT.u7AVZt5("Unrecognized command: ", BeCsUfuE, new StringBuilder(String.valueOf(BeCsUfuE).length() + 22));
                                        break;
                                }
                            }
                            i5 = i11;
                            i10 = i5;
                        }
                        i4 = i5;
                        if (i3 != 0) {
                            xi0Var.JDp16(jFnKp2);
                        }
                    }
                    if (i3 == 0) {
                        j2 = zohj4.ezDzCv6;
                        if (zohj4.UgSSdblux != null || !zohj4.ul9uLJUM || !zohj4.l844Z || (rect = zohj4.ADIKda) == null || zohj4.AAWjF6fH == -1 || zohj4.QVd7WzeM == -1 || rect.width() < 2 || zohj4.ADIKda.height() < 2) {
                            myVar = null;
                        } else {
                            Rect rect2 = zohj4.ADIKda;
                            int[] iArr3 = new int[rect2.height() * rect2.width()];
                            tg0 tg0Var = new tg0();
                            xi0Var.JDp16(zohj4.AAWjF6fH);
                            tg0Var.f6rOkeW(xi0Var);
                            zohj4.f6rOkeW(tg0Var, true, rect2, iArr3);
                            xi0Var.JDp16(zohj4.QVd7WzeM);
                            tg0Var.f6rOkeW(xi0Var);
                            zohj4.f6rOkeW(tg0Var, i4, rect2, iArr3);
                            myVar = new Graphics_my(null, null, null, Bitmap.createBitmap(iArr3, rect2.width(), rect2.height(), Bitmap.Config.ARGB_8888), rect2.top / zohj4.pCMOplmOO, 0, 0, rect2.left / zohj4.HFMOOd6dn, 0, Integer.MIN_VALUE, -3.4028235E38f, rect2.width() / zohj4.HFMOOd6dn, rect2.height() / zohj4.pCMOplmOO, Integer.MIN_VALUE, TimelineKeyframeEngine.ezDzCv6, 0);
                        }
                        if (j2 == j) {
                            long j7 = zohj4.whjgU;
                            if (j7 != j) {
                                long j8 = zohj4.ezDzCv6;
                                if (j8 > j7) {
                                    j4 = j8 - j7;
                                    j3 = j4;
                                }
                            }
                            j4 = zohj4.ezDzCv6;
                            j3 = j4;
                        } else {
                            j3 = j;
                        }
                        jc66usgmo = new jc66USgmO(zohj4.whjgU, j3, myVar == null ? h41.VqSO4Lt(myVar) : l51.yzolvGg);
                    } else {
                        j5 = j;
                        i5 = i4;
                    }
                }
            } else {
                EffectDef_ZbzY8.EdgpIq("Skipping SPU (Ads_no plane)");
            }
            j = -9223372036854775807L;
            i4 = 0;
            j2 = zohj4.ezDzCv6;
            if (zohj4.UgSSdblux != null) {
            }
            myVar = null;
            if (j2 == j) {
            }
            jc66usgmo = new jc66USgmO(zohj4.whjgU, j3, myVar == null ? h41.VqSO4Lt(myVar) : l51.yzolvGg);
        }
        dvnaz1rfe.mo5wZgCypW(jc66usgmo);
    }
}
