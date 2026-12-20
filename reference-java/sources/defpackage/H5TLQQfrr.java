package defpackage;

import java.util.Arrays;
import java.util.Map;
import java.util.ResourceBundle;
import java.util.Set;
import java.util.logging.Level;
import java.util.logging.LogRecord;
import java.util.logging.Logger;
import org.mozilla.javascript.Token;

/* loaded from: classes2.dex */
public final class H5TLQQfrr extends LogRecord {
    public static final Object[] QVd7WzeM;
    public final TMPE42aQ7 AAWjF6fH;
    public final u44R7 ADIKda;

    static {
        new CINBLe();
        QVd7WzeM = new Object[0];
    }

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public H5TLQQfrr(u44R7 u44r7) {
        super(u44r7.ADIKda, null);
        TMPE42aQ7 t0gzef;
        EffectDef_merbN6e merbn6e = nWkrPF.vnhhF08tq;
        this.ADIKda = u44r7;
        EffectDef_merbN6e merbn6e2 = u44r7.QVd7WzeM;
        merbn6e = merbn6e2 != null ? merbn6e2 : merbn6e;
        int VIhQS3 = merbn6e.VIhQS3();
        if (VIhQS3 == 0) {
            t0gzef = TMPE42aQ7.f6rOkeW;
        } else {
            t0gzef = VIhQS3 <= 28 ? new t0GZeF(merbn6e) : new EEndLt(merbn6e);
        }
        this.AAWjF6fH = t0gzef;
        iXm0KhPt ixm0khpt = u44r7.ETXmI;
        if (ixm0khpt == null) {
            Analytics_xd5R7wH.UgSSdblux("cannot request log site information prior to postProcess()");
            throw null;
        }
        setSourceClassName(ixm0khpt.f6rOkeW());
        setSourceMethodName(ixm0khpt.ul9uLJUM());
        setLoggerName(((Logger) u44r7.wZgCypW.f6rOkeW.AAWjF6fH).getName());
        setMillis(u44r7.AAWjF6fH / 1000000);
        super.setParameters(QVd7WzeM);
    }

    public static H5TLQQfrr f6rOkeW(RuntimeException runtimeException, u44R7 u44r7) {
        H5TLQQfrr h5TLQQfrr = new H5TLQQfrr(u44r7);
        Level level = u44r7.ADIKda;
        int intValue = level.intValue();
        Level level2 = Level.WARNING;
        if (intValue < level2.intValue()) {
            level = level2;
        }
        h5TLQQfrr.setLevel(level);
        h5TLQQfrr.setThrown(runtimeException);
        StringBuilder sb = new StringBuilder("LOGGING ERROR: ");
        sb.append(runtimeException.getMessage());
        sb.append('\n');
        whjgU(u44r7, sb);
        super.setMessage(sb.toString());
        return h5TLQQfrr;
    }

    public static void whjgU(u44R7 u44r7, StringBuilder sb) {
        sb.append("  original message: ");
        u54skNWn u54sknwn = u44r7.yzolvGg;
        if (u54sknwn == null) {
            sb.append(pqWKCi4q.ezDzCv6(u44r7.ul9uLJUM()));
        } else {
            sb.append(u54sknwn.whjgU);
            sb.append("\n  original arguments:");
            if (u44r7.yzolvGg == null) {
                Analytics_xd5R7wH.UgSSdblux("cannot get arguments unless a template context exists");
                return;
            }
            for (Object obj : u44r7.LyrUgTu) {
                sb.append("\n    ");
                sb.append(pqWKCi4q.ezDzCv6(obj));
            }
        }
        EffectDef_merbN6e merbn6e = u44r7.QVd7WzeM;
        if (merbn6e == null) {
            merbn6e = nWkrPF.vnhhF08tq;
        }
        if (merbn6e.VIhQS3() > 0) {
            sb.append("\n  metadata:");
            for (int i = 0; i < merbn6e.VIhQS3(); i++) {
                sb.append("\n    ");
                sb.append(merbn6e.JDp16(i).f6rOkeW);
                sb.append(": ");
                sb.append(pqWKCi4q.ezDzCv6(merbn6e.j8bBm6Bc(i)));
            }
        }
        sb.append("\n  level: ");
        sb.append(pqWKCi4q.ezDzCv6(u44r7.ADIKda));
        sb.append("\n  timestamp (nanos): ");
        sb.append(u44r7.AAWjF6fH);
        sb.append("\n  class: ");
        iXm0KhPt ixm0khpt = u44r7.ETXmI;
        if (ixm0khpt == null) {
            Analytics_xd5R7wH.UgSSdblux("cannot request log site information prior to postProcess()");
            return;
        }
        sb.append(ixm0khpt.f6rOkeW());
        sb.append("\n  method: ");
        iXm0KhPt ixm0khpt2 = u44r7.ETXmI;
        if (ixm0khpt2 == null) {
            Analytics_xd5R7wH.UgSSdblux("cannot request log site information prior to postProcess()");
            return;
        }
        sb.append(ixm0khpt2.ul9uLJUM());
        sb.append("\n  line number: ");
        iXm0KhPt ixm0khpt3 = u44r7.ETXmI;
        if (ixm0khpt3 != null) {
            sb.append(ixm0khpt3.ezDzCv6());
        } else {
            Analytics_xd5R7wH.UgSSdblux("cannot request log site information prior to postProcess()");
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:162:0x0177, code lost:
    
        r19 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x01bd, code lost:
    
        if (r0 > '9') goto L231;
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x01bf, code lost:
    
        r0 = r0 - '0';
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x01c1, code lost:
    
        if (r13 != r15) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x01ca, code lost:
    
        r1 = r13 + 1;
        r4 = r9.charAt(r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x01d2, code lost:
    
        if (r4 != '.') goto L174;
     */
    /* JADX WARN: Code restructure failed: missing block: B:169:0x02f4, code lost:
    
        r5 = r19;
        r4 = (char) (r4 - '0');
        r19 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x0303, code lost:
    
        if (r4 >= '\n') goto L213;
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x0305, code lost:
    
        r4 = r4 + (r19 * 10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x030b, code lost:
    
        if (r4 > 999999) goto L214;
     */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x030d, code lost:
    
        r13 = r1;
        r0 = r4;
        r19 = r5;
        r18 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x031b, code lost:
    
        throw defpackage.FVZOGnye.ezDzCv6("width too large", r10, r9, r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x0322, code lost:
    
        throw defpackage.FVZOGnye.f6rOkeW(r13, "invalid width character", r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:181:0x01d4, code lost:
    
        r10 = new defpackage.DstDaMV(r12, r0, defpackage.DstDaMV.ezDzCv6(r1, r15, r9));
     */
    /* JADX WARN: Code restructure failed: missing block: B:183:0x01c3, code lost:
    
        r10 = new defpackage.DstDaMV(r12, r0, -1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x0327, code lost:
    
        throw defpackage.FVZOGnye.f6rOkeW(r10, "invalid flag", r9);
     */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0238 A[SYNTHETIC] */
    @Override // java.util.logging.LogRecord
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String getMessage() {
        PoseTrack_BwRocq bwRocq;
        TMPE42aQ7 tMPE42aQ7;
        String sb;
        int i;
        DstDaMV dstDaMV;
        int i2;
        PoseTrack_BwRocq bwRocq2;
        TMPE42aQ7 tMPE42aQ72;
        StringBuilder sb2;
        boolean Ads_z;
        IkXwYNXjC ghxmru;
        boolean z2;
        l39ktRBn l39ktrbn;
        H5TLQQfrr h5TLQQfrr = this;
        String message = super.getMessage();
        if (message != null) {
            return message;
        }
        U91sZ.ezDzCv6.getClass();
        Set set = U91sZ.f6rOkeW;
        u44R7 u44r7 = h5TLQQfrr.ADIKda;
        u54skNWn u54sknwn = u44r7.yzolvGg;
        TMPE42aQ7 tMPE42aQ73 = h5TLQQfrr.AAWjF6fH;
        if (u54sknwn == null && tMPE42aQ73.whjgU() <= set.size() && set.containsAll(tMPE42aQ73.ezDzCv6())) {
            sb = pqWKCi4q.ezDzCv6(u44r7.ul9uLJUM());
        } else {
            PoseTrack_BwRocq bwRocq3 = U91sZ.whjgU;
            StringBuilder sb3 = new StringBuilder();
            u54skNWn u54sknwn2 = u44r7.yzolvGg;
            if (u54sknwn2 != null) {
                String str = "cannot get arguments unless a template context exists";
                if (u54sknwn2 == null) {
                    Analytics_xd5R7wH.UgSSdblux("cannot get arguments unless a template context exists");
                    return null;
                }
                GLRender_hcmnrU0q hcmnru0q = new GLRender_hcmnrU0q(u54sknwn2, u44r7.LyrUgTu, sb3);
                StringBuilder sb4 = (StringBuilder) hcmnru0q.UgSSdblux;
                u54skNWn u54sknwn3 = (u54skNWn) hcmnru0q.ul9uLJUM;
                IzuQ5 izuQ5 = u54sknwn3.f6rOkeW;
                String str2 = u54sknwn3.whjgU;
                izuQ5.getClass();
                int f6rOkeW = q3dOwc0uG.f6rOkeW(0, str2);
                int i3 = 0;
                int i4 = -1;
                while (f6rOkeW >= 0) {
                    int i5 = f6rOkeW + 1;
                    int i6 = i5;
                    int i7 = 1;
                    int Ads_i8 = 0;
                    while (i6 < str2.length()) {
                        int UI_i9 = i6 + 1;
                        String str3 = str;
                        char charAt = str2.charAt(i6);
                        int i10 = i6;
                        char c = (char) (charAt - '0');
                        int i11 = i3;
                        if (c >= '\n') {
                            if (charAt == '$') {
                                if (i10 - i5 == 0) {
                                    throw FVZOGnye.ezDzCv6("missing index", f6rOkeW, str2, UI_i9);
                                }
                                if (str2.charAt(i5) == '0') {
                                    throw FVZOGnye.ezDzCv6("index has leading zero", f6rOkeW, str2, UI_i9);
                                }
                                int i12 = Ads_i8 - 1;
                                if (UI_i9 == str2.length()) {
                                    throw new FVZOGnye(FVZOGnye.whjgU("unterminated parameter", f6rOkeW, str2, -1), 4);
                                }
                                str2.charAt(UI_i9);
                                i5 = UI_i9;
                                i4 = i12;
                                i = i11;
                                UI_i9 = i10 + 2;
                            } else if (charAt != '<') {
                                i = i11 + 1;
                                i4 = i11;
                            } else {
                                if (i4 == -1) {
                                    throw FVZOGnye.ezDzCv6("invalid relative parameter", f6rOkeW, str2, UI_i9);
                                }
                                if (UI_i9 == str2.length()) {
                                    throw new FVZOGnye(FVZOGnye.whjgU("unterminated parameter", f6rOkeW, str2, -1), 4);
                                }
                                str2.charAt(UI_i9);
                                i5 = UI_i9;
                                i = i11;
                                UI_i9 = i10 + 2;
                            }
                            int i13 = UI_i9 - 1;
                            while (i13 < str2.length()) {
                                if (((char) ((str2.charAt(i13) & 65503) - 65)) < 26) {
                                    int i14 = i13 + 1;
                                    char charAt2 = str2.charAt(i13);
                                    int i15 = charAt2 & ' ';
                                    int i16 = i15 == 0 ? i7 : 0;
                                    DstDaMV dstDaMV2 = DstDaMV.l844Z;
                                    if (i5 == i13 && i16 == 0) {
                                        dstDaMV = DstDaMV.l844Z;
                                        bwRocq2 = bwRocq3;
                                        tMPE42aQ72 = tMPE42aQ73;
                                        sb2 = sb4;
                                        i2 = i;
                                    } else {
                                        int i17 = i16 != 0 ? Token.CATCH : 0;
                                        while (true) {
                                            if (i5 == i13) {
                                                i2 = i;
                                                dstDaMV = new DstDaMV(i17, -1, -1);
                                                bwRocq2 = bwRocq3;
                                                tMPE42aQ72 = tMPE42aQ73;
                                                sb2 = sb4;
                                                break;
                                            }
                                            i2 = i;
                                            int i18 = i5 + 1;
                                            char charAt3 = str2.charAt(i5);
                                            bwRocq2 = bwRocq3;
                                            tMPE42aQ72 = tMPE42aQ73;
                                            if (charAt3 < ' ' || charAt3 > '0') {
                                                break;
                                            }
                                            sb2 = sb4;
                                            int i19 = ((int) ((DstDaMV.ul9uLJUM >>> ((charAt3 - ' ') * 3)) & 7)) - 1;
                                            if (i19 >= 0) {
                                                int i20 = i7 << i19;
                                                if ((i17 & i20) != 0) {
                                                    throw FVZOGnye.f6rOkeW(i5, "repeated flag", str2);
                                                }
                                                i17 |= i20;
                                                i5 = i18;
                                                sb4 = sb2;
                                                i = i2;
                                                bwRocq3 = bwRocq2;
                                                tMPE42aQ73 = tMPE42aQ72;
                                            } else {
                                                if (charAt3 != '.') {
                                                    throw FVZOGnye.f6rOkeW(i5, "invalid flag", str2);
                                                }
                                                dstDaMV = new DstDaMV(i17, -1, DstDaMV.ezDzCv6(i18, i13, str2));
                                            }
                                        }
                                    }
                                    SHmmHsEMm sHmmHsEMm = SHmmHsEMm.LyrUgTu[(charAt2 | ' ') - 97];
                                    if (i15 == 0 && (sHmmHsEMm == null || (sHmmHsEMm.QVd7WzeM & Token.CATCH) == 0)) {
                                        sHmmHsEMm = null;
                                    }
                                    if (sHmmHsEMm != null) {
                                        dstDaMV.getClass();
                                        int DataModel_i21 = sHmmHsEMm.QVd7WzeM;
                                        int i22 = sHmmHsEMm.AAWjF6fH;
                                        if (i22 != i7) {
                                            if (i22 == 2 || i22 == 3 || i22 == 4) {
                                                z2 = false;
                                                if (dstDaMV.l844Z(DataModel_i21, z2)) {
                                                    throw FVZOGnye.ezDzCv6("invalid format specifier", f6rOkeW, str2, i14);
                                                }
                                                if (i4 < 10) {
                                                    Map map = l39ktRBn.ETXmI;
                                                    if (dstDaMV.whjgU()) {
                                                        l39ktrbn = ((l39ktRBn[]) l39ktRBn.ETXmI.get(sHmmHsEMm))[i4];
                                                        ghxmru = l39ktrbn;
                                                        Ads_z = false;
                                                    }
                                                }
                                                l39ktrbn = new l39ktRBn(i4, sHmmHsEMm, dstDaMV);
                                                ghxmru = l39ktrbn;
                                                Ads_z = false;
                                            } else if (i22 != 5) {
                                                throw null;
                                            }
                                        }
                                        z2 = true;
                                        if (dstDaMV.l844Z(DataModel_i21, z2)) {
                                        }
                                    } else if (charAt2 == 't' || charAt2 == 'T') {
                                        Ads_z = false;
                                        if (!dstDaMV.l844Z(160, false)) {
                                            throw FVZOGnye.ezDzCv6("invalid format specification", f6rOkeW, str2, i14);
                                        }
                                        int i23 = i13 + 2;
                                        if (i23 > str2.length()) {
                                            throw FVZOGnye.f6rOkeW(f6rOkeW, "truncated format specifier", str2);
                                        }
                                        HS7y5DTv9 hS7y5DTv9 = (HS7y5DTv9) HS7y5DTv9.AAWjF6fH.get(Character.valueOf(str2.charAt(i14)));
                                        if (hS7y5DTv9 == null) {
                                            throw FVZOGnye.f6rOkeW(i14, "illegal date/time conversion", str2);
                                        }
                                        ghxmru = new gHXmru(dstDaMV, i4, hS7y5DTv9);
                                        i14 = i23;
                                    } else {
                                        if (charAt2 != 'h' && charAt2 != 'H') {
                                            throw FVZOGnye.ezDzCv6("invalid format specification", f6rOkeW, str2, i14);
                                        }
                                        Ads_z = false;
                                        if (!dstDaMV.l844Z(160, false)) {
                                            throw FVZOGnye.ezDzCv6("invalid format specification", f6rOkeW, str2, i14);
                                        }
                                        ghxmru = new Xh9OoE0(dstDaMV, i4);
                                    }
                                    int i24 = ghxmru.ADIKda;
                                    if (i24 < 32) {
                                        hcmnru0q.f6rOkeW |= 1 << i24;
                                    }
                                    hcmnru0q.whjgU = Math.max(hcmnru0q.whjgU, i24);
                                    sb4 = sb2;
                                    q3dOwc0uG.whjgU(sb4, str2, hcmnru0q.ezDzCv6, f6rOkeW);
                                    Object[] objArr = (Object[]) hcmnru0q.l844Z;
                                    int i25 = ghxmru.ADIKda;
                                    if (i25 < objArr.length) {
                                        Object obj = objArr[i25];
                                        if (obj != null) {
                                            ghxmru.f6rOkeW(hcmnru0q, obj);
                                        } else {
                                            sb4.append("null");
                                        }
                                    } else {
                                        sb4.append("[ERROR: MISSING LOG ARGUMENT]");
                                    }
                                    hcmnru0q.ezDzCv6 = i14;
                                    f6rOkeW = q3dOwc0uG.f6rOkeW(i14, str2);
                                    str = str3;
                                    i3 = i2;
                                    bwRocq3 = bwRocq2;
                                    tMPE42aQ73 = tMPE42aQ72;
                                } else {
                                    i13++;
                                    i7 = 1;
                                }
                            }
                            throw new FVZOGnye(FVZOGnye.whjgU("unterminated parameter", f6rOkeW, str2, -1), 4);
                        }
                        int i26 = (Ads_i8 * 10) + c;
                        if (i26 >= 1000000) {
                            throw FVZOGnye.ezDzCv6("index too large", f6rOkeW, str2, UI_i9);
                        }
                        Ads_i8 = i26;
                        i6 = UI_i9;
                        str = str3;
                        i3 = i11;
                    }
                    throw new FVZOGnye(FVZOGnye.whjgU("unterminated parameter", f6rOkeW, str2, -1), 4);
                }
                bwRocq = bwRocq3;
                tMPE42aQ7 = tMPE42aQ73;
                String str4 = str;
                int i27 = hcmnru0q.f6rOkeW;
                if (((i27 + 1) & i27) != 0 || (hcmnru0q.whjgU > 31 && i27 != -1)) {
                    throw new FVZOGnye(String.format("unreferenced arguments [first missing index=%d]", Integer.valueOf(Integer.numberOfTrailingZeros(~i27))), 4);
                }
                q3dOwc0uG.whjgU(sb4, str2, hcmnru0q.ezDzCv6, str2.length());
                if (u44r7.yzolvGg == null) {
                    Analytics_xd5R7wH.UgSSdblux(str4);
                    return null;
                }
                if (u44r7.LyrUgTu.length > hcmnru0q.whjgU + 1) {
                    sb4.append(" [ERROR: UNUSED LOG ARGUMENTS]");
                }
            } else {
                bwRocq = bwRocq3;
                tMPE42aQ7 = tMPE42aQ73;
                sb3.append(pqWKCi4q.ezDzCv6(u44r7.ul9uLJUM()));
            }
            pEvXpIS1 pevxpis1 = new pEvXpIS1(sb3);
            tMPE42aQ7.ul9uLJUM(bwRocq, pevxpis1);
            if (pevxpis1.whjgU) {
                sb3.append(" ]");
            }
            sb = sb3.toString();
            h5TLQQfrr = this;
        }
        super.setMessage(sb);
        return sb;
    }

    @Override // java.util.logging.LogRecord
    public final void setMessage(String str) {
        if (str == null) {
            str = "";
        }
        super.setMessage(str);
    }

    @Override // java.util.logging.LogRecord
    public final void setParameters(Object[] objArr) {
        getMessage();
        if (objArr == null) {
            objArr = QVd7WzeM;
        }
        super.setParameters(objArr);
    }

    @Override // java.util.logging.LogRecord
    public final void setResourceBundle(ResourceBundle resourceBundle) {
    }

    @Override // java.util.logging.LogRecord
    public final void setResourceBundleName(String str) {
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(H5TLQQfrr.class.getSimpleName());
        sb.append(" {\n  message: ");
        sb.append(getMessage());
        sb.append("\n  arguments: ");
        sb.append(getParameters() != null ? Arrays.asList(getParameters()) : "<none>");
        sb.append('\n');
        whjgU(this.ADIKda, sb);
        sb.append("\n}");
        return sb.toString();
    }
}
