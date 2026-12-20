package defpackage;

import android.util.Pair;
import android.util.SparseArray;
import java.math.RoundingMode;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.PriorityQueue;
import java.util.UUID;
import org.mozilla.javascript.Token;

/* loaded from: classes2.dex */
public final class wWhYZlND implements A0HM74MYr {
    public static final byte[] DeqBrqJkz = {-94, 57, 79, 82, 90, -101, 79, 20, -94, 68, 108, 66, 124, 100, -115, -12};
    public static final i42 nxY6Wnl;
    public final xi0 ADIKda;
    public boolean BeCsUfuE;
    public long HyZdy;
    public boolean IexGxNR;
    public boolean JDp16;
    public l51 K9OlLG;
    public int LjzdkTaiR;
    public final Graphics_YAHK1u LyrUgTu;
    public Y9v3dfF5[] Nz1TwXGk;
    public xi0 O6GpiiET;
    public int VqSO4Lt;
    public int YjE2wtb2;
    public vpUzqgda efpUr;
    public final List ezDzCv6;
    public final RqQtPn f6rOkeW;
    public Y9v3dfF5[] j8bBm6Bc;
    public long jFnKp;
    public long kYyJL6z;
    public eDfWaj lfEweIeJ;
    public long nccOKIk2y;
    public final byte[] pCMOplmOO;
    public int qLct9R1Ik;
    public boolean rDKpR1;
    public int rGxYDgGQl;
    public long rj2oTU;
    public long u7AVZt5;
    public long v1apS;
    public int wDcZsq;
    public int wG8XtF;
    public final aL9tOwuD wZgCypW;
    public final int whjgU;
    public final Analytics_xm AAWjF6fH = new Analytics_xm(16);
    public final xi0 QVd7WzeM = new xi0(16);
    public final xi0 l844Z = new xi0(Timeline_vOY1MgJ.wZgCypW);
    public final xi0 UgSSdblux = new xi0(6);
    public final xi0 HFMOOd6dn = new xi0();
    public final ArrayDeque ETXmI = new ArrayDeque();
    public final ArrayDeque yzolvGg = new ArrayDeque();
    public final SparseArray ul9uLJUM = new SparseArray();

    static {
        f32 f32Var = new f32();
        f32Var.l844Z("application/x-emsg");
        nxY6Wnl = new i42(f32Var);
    }

    public wWhYZlND(RqQtPn rqQtPn, int i, l51 l51Var) {
        this.f6rOkeW = rqQtPn;
        this.whjgU = i;
        this.ezDzCv6 = Collections.unmodifiableList(l51Var);
        byte[] bArr = new byte[16];
        this.pCMOplmOO = bArr;
        this.ADIKda = new xi0(bArr);
        d41 d41Var = h41.AAWjF6fH;
        this.K9OlLG = l51.yzolvGg;
        this.u7AVZt5 = -9223372036854775807L;
        this.kYyJL6z = -9223372036854775807L;
        this.nccOKIk2y = -9223372036854775807L;
        this.lfEweIeJ = eDfWaj.UgSSdblux;
        this.j8bBm6Bc = new Y9v3dfF5[0];
        this.Nz1TwXGk = new Y9v3dfF5[0];
        this.LyrUgTu = new Graphics_YAHK1u(new gUgBW1mY(18, this));
        this.wZgCypW = new aL9tOwuD(1);
        this.jFnKp = -1L;
        this.HyZdy = -1L;
    }

    public static void AAWjF6fH(xi0 xi0Var, int i, MhGUy9wy mhGUy9wy) {
        xi0Var.JDp16(i + 8);
        int whjgU = xi0Var.whjgU();
        byte[] bArr = h6UR0pgEo.f6rOkeW;
        if ((whjgU & 1) != 0) {
            throw y.whjgU("Overriding TrackEncryptionBox parameters Net_is unsupported.");
        }
        boolean Ads_z = (whjgU & 2) != 0;
        int pCMOplmOO = xi0Var.pCMOplmOO();
        if (pCMOplmOO == 0) {
            Arrays.fill(mhGUy9wy.ETXmI, 0, mhGUy9wy.l844Z, false);
            return;
        }
        int i2 = mhGUy9wy.l844Z;
        xi0 xi0Var2 = mhGUy9wy.LyrUgTu;
        if (pCMOplmOO != i2) {
            throw y.f6rOkeW(null, x81uH1X.pCMOplmOO(pCMOplmOO, i2, "Senc sample count ", " Net_is different from fragment sample count", new StringBuilder(String.valueOf(pCMOplmOO).length() + 58 + String.valueOf(i2).length())));
        }
        Arrays.fill(mhGUy9wy.ETXmI, 0, pCMOplmOO, Ads_z);
        xi0Var2.u7AVZt5(xi0Var.wG8XtF());
        mhGUy9wy.QVd7WzeM = true;
        mhGUy9wy.wZgCypW = true;
        xi0Var.j8bBm6Bc(xi0Var2.f6rOkeW, 0, xi0Var2.ezDzCv6);
        xi0Var2.JDp16(0);
        mhGUy9wy.wZgCypW = false;
    }

    public static void ADIKda(int i) {
        if (i >= 0) {
            return;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 27);
        sb.append("Unexpected negative value: ");
        sb.append(i);
        throw y.f6rOkeW(null, sb.toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0130  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static g02 ETXmI(List list) {
        int i;
        UUID uuid;
        WorkMgr_ODfsaj oDfsaj;
        UUID uuid2;
        int size = list.size();
        int i2 = 0;
        ArrayList arrayList = null;
        while (i2 < size) {
            cv0 cv0Var = (cv0) list.get(i2);
            if (cv0Var.whjgU == 1886614376) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                byte[] bArr = cv0Var.ezDzCv6.f6rOkeW;
                xi0 xi0Var = new xi0(bArr);
                if (xi0Var.ezDzCv6 >= 32) {
                    xi0Var.JDp16(0);
                    int wG8XtF = xi0Var.wG8XtF();
                    int whjgU = xi0Var.whjgU();
                    if (whjgU != wG8XtF) {
                        StringBuilder sb = new StringBuilder(String.valueOf(whjgU).length() + 52 + String.valueOf(wG8XtF).length());
                        sb.append("Advertised atom size (");
                        sb.append(whjgU);
                        sb.append(") does not match buffer size: ");
                        sb.append(wG8XtF);
                        EffectDef_ZbzY8.EdgpIq(sb.toString());
                    } else {
                        int whjgU2 = xi0Var.whjgU();
                        int i3 = 23;
                        if (whjgU2 != 1886614376) {
                            cJndfciT.u7AVZt5("Atom type Net_is not pssh: ", whjgU2, new StringBuilder(String.valueOf(whjgU2).length() + 23));
                        } else {
                            int whjgU3 = xi0Var.whjgU();
                            byte[] bArr2 = h6UR0pgEo.f6rOkeW;
                            int i4 = (whjgU3 >> 24) & 255;
                            if (i4 > 1) {
                                cJndfciT.u7AVZt5("Unsupported pssh version: ", i4, new StringBuilder(String.valueOf(i4).length() + 26));
                            } else {
                                UUID uuid3 = new UUID(xi0Var.ul9uLJUM(), xi0Var.ul9uLJUM());
                                if (i4 == 1) {
                                    int pCMOplmOO = xi0Var.pCMOplmOO();
                                    UUID[] uuidArr = new UUID[pCMOplmOO];
                                    int i5 = 0;
                                    while (i5 < pCMOplmOO) {
                                        uuidArr[i5] = new UUID(xi0Var.ul9uLJUM(), xi0Var.ul9uLJUM());
                                        i5++;
                                        i2 = i2;
                                    }
                                }
                                i = i2;
                                uuid = null;
                                int pCMOplmOO2 = xi0Var.pCMOplmOO();
                                int wG8XtF2 = xi0Var.wG8XtF();
                                if (pCMOplmOO2 != wG8XtF2) {
                                    StringBuilder sb2 = new StringBuilder(String.valueOf(pCMOplmOO2).length() + 49 + String.valueOf(wG8XtF2).length());
                                    sb2.append("Atom data size (");
                                    sb2.append(pCMOplmOO2);
                                    sb2.append(") does not match the bytes left: ");
                                    sb2.append(wG8XtF2);
                                    EffectDef_ZbzY8.EdgpIq(sb2.toString());
                                    oDfsaj = null;
                                } else {
                                    xi0Var.j8bBm6Bc(new byte[pCMOplmOO2], 0, pCMOplmOO2);
                                    oDfsaj = new WorkMgr_ODfsaj(i3, uuid3);
                                }
                                uuid2 = oDfsaj != null ? uuid : (UUID) oDfsaj.AAWjF6fH;
                                if (uuid2 != null) {
                                    EffectDef_ZbzY8.EdgpIq("Skipped pssh atom (failed to extract uuid)");
                                } else {
                                    arrayList.add(new DataModel_qz1(uuid2, "video/mp4", bArr));
                                }
                            }
                        }
                    }
                }
                i = i2;
                oDfsaj = null;
                uuid = null;
                if (oDfsaj != null) {
                }
                if (uuid2 != null) {
                }
            } else {
                i = i2;
            }
            i2 = i + 1;
        }
        if (arrayList == null) {
            return null;
        }
        return new g02(null, false, (DataModel_qz1[]) arrayList.toArray(new DataModel_qz1[0]));
    }

    public static Pair QVd7WzeM(long j, xi0 xi0Var) {
        long AAWjF6fH;
        long AAWjF6fH2;
        xi0 xi0Var2 = xi0Var;
        xi0Var2.JDp16(8);
        int whjgU = xi0Var2.whjgU();
        byte[] bArr = h6UR0pgEo.f6rOkeW;
        xi0Var2.lfEweIeJ(4);
        int i = (whjgU >> 24) & 255;
        long vnhhF08tq = xi0Var2.vnhhF08tq();
        if (i == 0) {
            AAWjF6fH = xi0Var2.vnhhF08tq();
            AAWjF6fH2 = xi0Var2.vnhhF08tq();
        } else {
            AAWjF6fH = xi0Var2.AAWjF6fH();
            AAWjF6fH2 = xi0Var2.AAWjF6fH();
        }
        long j2 = AAWjF6fH2 + j;
        long LjzdkTaiR = to0.LjzdkTaiR(AAWjF6fH, 1000000L, vnhhF08tq, RoundingMode.DOWN);
        xi0Var2.lfEweIeJ(2);
        int jFnKp = xi0Var2.jFnKp();
        int[] iArr = new int[jFnKp];
        long[] jArr = new long[jFnKp];
        long[] jArr2 = new long[jFnKp];
        long[] jArr3 = new long[jFnKp];
        long j3 = j2;
        long j4 = LjzdkTaiR;
        int i2 = 0;
        while (i2 < jFnKp) {
            int whjgU2 = xi0Var2.whjgU();
            if ((Integer.MIN_VALUE & whjgU2) != 0) {
                throw y.f6rOkeW(null, "Unhandled indirect reference");
            }
            long vnhhF08tq2 = xi0Var2.vnhhF08tq();
            iArr[i2] = whjgU2 & Integer.MAX_VALUE;
            jArr[i2] = j3;
            jArr3[i2] = j4;
            AAWjF6fH += vnhhF08tq2;
            long[] jArr4 = jArr2;
            long[] jArr5 = jArr3;
            long LjzdkTaiR2 = to0.LjzdkTaiR(AAWjF6fH, 1000000L, vnhhF08tq, RoundingMode.DOWN);
            jArr4[i2] = LjzdkTaiR2 - jArr5[i2];
            xi0Var2.lfEweIeJ(4);
            j3 += iArr[i2];
            i2++;
            jFnKp = jFnKp;
            xi0Var2 = xi0Var;
            j4 = LjzdkTaiR2;
            jArr2 = jArr4;
            jArr3 = jArr5;
        }
        return Pair.create(Long.valueOf(LjzdkTaiR), new WUrsnZ(iArr, jArr, jArr2, jArr3));
    }

    /* JADX WARN: Code restructure failed: missing block: B:166:0x08ed, code lost:
    
        throw defpackage.y.whjgU("Atom size less than header length (unsupported).");
     */
    /* JADX WARN: Code restructure failed: missing block: B:407:0x00d2, code lost:
    
        r14 = r3.f6rOkeW;
        r2 = r3.whjgU;
     */
    /* JADX WARN: Code restructure failed: missing block: B:408:0x00dd, code lost:
    
        if (MediaCodec_r42.VqSO4Lt != 3) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:410:0x00e1, code lost:
    
        if (r3.LyrUgTu != false) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:411:0x00e3, code lost:
    
        r4 = r3.ul9uLJUM.ul9uLJUM[r3.UgSSdblux];
     */
    /* JADX WARN: Code restructure failed: missing block: B:412:0x00f2, code lost:
    
        MediaCodec_r42.wG8XtF = r4;
        r4 = r3.ul9uLJUM.f6rOkeW.HFMOOd6dn.wZgCypW;
     */
    /* JADX WARN: Code restructure failed: missing block: B:413:0x0100, code lost:
    
        if (java.util.Objects.equals(r4, "video/avc") == false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:415:0x0104, code lost:
    
        if ((r13 & 64) == 0) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:416:0x0106, code lost:
    
        r4 = r31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:417:0x0117, code lost:
    
        MediaCodec_r42.JDp16 = !r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:418:0x011f, code lost:
    
        if (r3.UgSSdblux >= r3.ADIKda) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:419:0x0121, code lost:
    
        r43.v1apS(MediaCodec_r42.wG8XtF);
        r1 = r3.l844Z();
     */
    /* JADX WARN: Code restructure failed: missing block: B:420:0x012a, code lost:
    
        if (r1 != null) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:421:0x012d, code lost:
    
        r4 = r2.LyrUgTu;
        r1 = r1.ul9uLJUM;
     */
    /* JADX WARN: Code restructure failed: missing block: B:422:0x0131, code lost:
    
        if (r1 == 0) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:423:0x0133, code lost:
    
        r4.lfEweIeJ(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:424:0x0136, code lost:
    
        r1 = r3.UgSSdblux;
     */
    /* JADX WARN: Code restructure failed: missing block: B:425:0x013a, code lost:
    
        if (r2.QVd7WzeM == false) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:427:0x0140, code lost:
    
        if (r2.ETXmI[r1] == false) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:428:0x0142, code lost:
    
        r4.lfEweIeJ(r4.jFnKp() * 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:430:0x014f, code lost:
    
        if (r3.ezDzCv6() != false) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:431:0x0151, code lost:
    
        MediaCodec_r42.efpUr = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:432:0x0154, code lost:
    
        MediaCodec_r42.VqSO4Lt = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:433:0x0157, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:435:0x0160, code lost:
    
        if (r3.ul9uLJUM.f6rOkeW.pCMOplmOO != r31) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:436:0x0162, code lost:
    
        MediaCodec_r42.wG8XtF -= 8;
        r43.v1apS(8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:437:0x016d, code lost:
    
        r4 = "audio/ac4".equals(r3.ul9uLJUM.f6rOkeW.HFMOOd6dn.wZgCypW);
        r8 = MediaCodec_r42.wG8XtF;
     */
    /* JADX WARN: Code restructure failed: missing block: B:438:0x017d, code lost:
    
        if (r4 == false) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:439:0x017f, code lost:
    
        MediaCodec_r42.YjE2wtb2 = r3.ul9uLJUM(r8, 7);
        defpackage.EffectDef_kg2B870dM.w1oFEcp8(MediaCodec_r42.wG8XtF, r5);
        r14.whjgU(7, r5);
        r5 = MediaCodec_r42.YjE2wtb2 + 7;
        MediaCodec_r42.YjE2wtb2 = r5;
        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:440:0x019e, code lost:
    
        MediaCodec_r42.wG8XtF += r5;
        MediaCodec_r42.VqSO4Lt = 4;
        MediaCodec_r42.wDcZsq = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:441:0x0196, code lost:
    
        r4 = 0;
        r5 = r3.ul9uLJUM(r8, 0);
        MediaCodec_r42.YjE2wtb2 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:442:0x0109, code lost:
    
        r4 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:444:0x0110, code lost:
    
        if (java.util.Objects.equals(r4, "video/hevc") == false) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:446:0x0114, code lost:
    
        if ((r13 & org.mozilla.javascript.Token.CATCH) == 0) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:447:0x00ec, code lost:
    
        r4 = r2.pCMOplmOO[r3.UgSSdblux];
     */
    /* JADX WARN: Code restructure failed: missing block: B:448:0x01a8, code lost:
    
        r4 = r3.ul9uLJUM;
        r5 = r4.f6rOkeW;
     */
    /* JADX WARN: Code restructure failed: missing block: B:449:0x01ae, code lost:
    
        if (r3.LyrUgTu != false) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:450:0x01b0, code lost:
    
        r8 = r4.UgSSdblux[r3.UgSSdblux];
     */
    /* JADX WARN: Code restructure failed: missing block: B:451:0x01bd, code lost:
    
        r2 = r5.QVd7WzeM;
        r4 = r5.HFMOOd6dn;
     */
    /* JADX WARN: Code restructure failed: missing block: B:452:0x01c1, code lost:
    
        if (r2 == 0) goto L171;
     */
    /* JADX WARN: Code restructure failed: missing block: B:453:0x01c3, code lost:
    
        r5 = MediaCodec_r42.UgSSdblux;
        r10 = r5.f6rOkeW;
        r10[0] = 0;
        r10[1] = 0;
        r10[2] = 0;
        r13 = 4 - r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:454:0x01d3, code lost:
    
        r16 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:455:0x01d9, code lost:
    
        if (MediaCodec_r42.YjE2wtb2 >= MediaCodec_r42.wG8XtF) goto L631;
     */
    /* JADX WARN: Code restructure failed: missing block: B:456:0x01db, code lost:
    
        r2 = MediaCodec_r42.wDcZsq;
     */
    /* JADX WARN: Code restructure failed: missing block: B:457:0x01dd, code lost:
    
        if (r2 != 0) goto L154;
     */
    /* JADX WARN: Code restructure failed: missing block: B:459:0x01e2, code lost:
    
        if (MediaCodec_r42.Nz1TwXGk.length > 0) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:461:0x01e6, code lost:
    
        if (MediaCodec_r42.JDp16 != false) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:462:0x01e9, code lost:
    
        r2 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:463:0x0200, code lost:
    
        r43.O6GpiiET(r10, r13, r16 + r2);
        r5.JDp16(0);
        r17 = r5.whjgU();
     */
    /* JADX WARN: Code restructure failed: missing block: B:464:0x020d, code lost:
    
        if (r17 < 0) goto L630;
     */
    /* JADX WARN: Code restructure failed: missing block: B:465:0x020f, code lost:
    
        MediaCodec_r42.wDcZsq = r17 - r2;
        r15 = MediaCodec_r42.l844Z;
        r44 = r13;
        r15.JDp16(0);
        r14.whjgU(4, r15);
        MediaCodec_r42.YjE2wtb2 += 4;
        MediaCodec_r42.wG8XtF += r44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:466:0x022d, code lost:
    
        if (MediaCodec_r42.Nz1TwXGk.length <= 0) goto L143;
     */
    /* JADX WARN: Code restructure failed: missing block: B:467:0x022f, code lost:
    
        if (r2 <= 0) goto L143;
     */
    /* JADX WARN: Code restructure failed: missing block: B:468:0x0231, code lost:
    
        r13 = defpackage.Timeline_vOY1MgJ.y5Wb1RRUB(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:469:0x0235, code lost:
    
        if (r13 != null) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:470:0x0238, code lost:
    
        r15 = r13.hashCode();
        r34 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:471:0x0241, code lost:
    
        if (r15 == (-1662541442)) goto L137;
     */
    /* JADX WARN: Code restructure failed: missing block: B:473:0x0246, code lost:
    
        if (r15 == 1331836730) goto L132;
     */
    /* JADX WARN: Code restructure failed: missing block: B:475:0x024b, code lost:
    
        if (r15 == 1331856911) goto L127;
     */
    /* JADX WARN: Code restructure failed: missing block: B:477:0x0254, code lost:
    
        if (r13.equals("video/vvc") == false) goto L142;
     */
    /* JADX WARN: Code restructure failed: missing block: B:479:0x0260, code lost:
    
        if (((r10[r29] & 248) >> 3) != 23) goto L142;
     */
    /* JADX WARN: Code restructure failed: missing block: B:480:0x0288, code lost:
    
        r11 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:481:0x028f, code lost:
    
        MediaCodec_r42.rDKpR1 = r11;
        r14.whjgU(r2, r5);
        MediaCodec_r42.YjE2wtb2 += r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:482:0x0299, code lost:
    
        if (r2 <= 0) goto L633;
     */
    /* JADX WARN: Code restructure failed: missing block: B:484:0x029d, code lost:
    
        if (MediaCodec_r42.JDp16 != false) goto L634;
     */
    /* JADX WARN: Code restructure failed: missing block: B:486:0x02a3, code lost:
    
        if (defpackage.Timeline_vOY1MgJ.WfEYtijf(r10, r2, r4) == false) goto L635;
     */
    /* JADX WARN: Code restructure failed: missing block: B:487:0x02a5, code lost:
    
        MediaCodec_r42.JDp16 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:489:0x02a8, code lost:
    
        r13 = r44;
        r2 = r16;
        r11 = r34;
        r23 = 6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:493:0x028a, code lost:
    
        r11 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:495:0x0269, code lost:
    
        if (r13.equals("video/avc") == false) goto L142;
     */
    /* JADX WARN: Code restructure failed: missing block: B:497:0x0271, code lost:
    
        if ((r10[4] & 31) != r23) goto L142;
     */
    /* JADX WARN: Code restructure failed: missing block: B:499:0x027a, code lost:
    
        if (r13.equals("video/hevc") == false) goto L142;
     */
    /* JADX WARN: Code restructure failed: missing block: B:501:0x0286, code lost:
    
        if (((r10[4] & 126) >> 1) != 39) goto L142;
     */
    /* JADX WARN: Code restructure failed: missing block: B:502:0x028c, code lost:
    
        r34 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:505:0x02b9, code lost:
    
        throw defpackage.y.f6rOkeW(null, "Invalid NAL length");
     */
    /* JADX WARN: Code restructure failed: missing block: B:506:0x01eb, code lost:
    
        r2 = defpackage.Timeline_vOY1MgJ.M2b6zB(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:507:0x01fb, code lost:
    
        if ((r16 + r2) <= (MediaCodec_r42.wG8XtF - MediaCodec_r42.YjE2wtb2)) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:508:0x01fe, code lost:
    
        r2 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:509:0x02ba, code lost:
    
        r34 = r11;
        r44 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:510:0x02c0, code lost:
    
        if (MediaCodec_r42.rDKpR1 == false) goto L168;
     */
    /* JADX WARN: Code restructure failed: missing block: B:511:0x02c2, code lost:
    
        r11 = MediaCodec_r42.HFMOOd6dn;
        r11.u7AVZt5(r2);
        r43.O6GpiiET(r11.f6rOkeW, 0, MediaCodec_r42.wDcZsq);
        r14.whjgU(MediaCodec_r42.wDcZsq, r11);
        r2 = MediaCodec_r42.wDcZsq;
        r2 = defpackage.Timeline_vOY1MgJ.tGbU5au(r11.ezDzCv6, r11.f6rOkeW);
        r11.JDp16(0);
        r11.YjE2wtb2(r2);
        r2 = r4.VqSO4Lt;
     */
    /* JADX WARN: Code restructure failed: missing block: B:512:0x02e9, code lost:
    
        if (r2 != (-1)) goto L161;
     */
    /* JADX WARN: Code restructure failed: missing block: B:514:0x02ed, code lost:
    
        if (r12.f6rOkeW == 0) goto L164;
     */
    /* JADX WARN: Code restructure failed: missing block: B:515:0x02ef, code lost:
    
        r12.rDKpR1(0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:516:0x02fa, code lost:
    
        r12.lfEweIeJ(r8, r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:517:0x0306, code lost:
    
        if ((r3.whjgU() & 4) == 0) goto L167;
     */
    /* JADX WARN: Code restructure failed: missing block: B:518:0x0308, code lost:
    
        r12.j8bBm6Bc(0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:519:0x030b, code lost:
    
        r2 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:520:0x0313, code lost:
    
        MediaCodec_r42.YjE2wtb2 += r2;
        MediaCodec_r42.wDcZsq -= r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:523:0x02f5, code lost:
    
        if (r12.f6rOkeW == r2) goto L164;
     */
    /* JADX WARN: Code restructure failed: missing block: B:524:0x02f7, code lost:
    
        r12.rDKpR1(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:525:0x030e, code lost:
    
        r2 = r14.HFMOOd6dn(r43, r2, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:527:0x031e, code lost:
    
        r34 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:528:0x0363, code lost:
    
        r1 = r3.whjgU();
     */
    /* JADX WARN: Code restructure failed: missing block: B:529:0x0369, code lost:
    
        if (MediaCodec_r42.JDp16 != false) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:530:0x036b, code lost:
    
        r1 = r1 | 67108864;
     */
    /* JADX WARN: Code restructure failed: missing block: B:531:0x036e, code lost:
    
        r17 = r1;
        r1 = r3.l844Z();
     */
    /* JADX WARN: Code restructure failed: missing block: B:532:0x0374, code lost:
    
        if (r1 == null) goto L186;
     */
    /* JADX WARN: Code restructure failed: missing block: B:533:0x0376, code lost:
    
        EffectDef_r20 = r1.ezDzCv6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:534:0x037d, code lost:
    
        r15 = r8;
        r14.ul9uLJUM(r15, r17, MediaCodec_r42.wG8XtF, 0, EffectDef_r20);
     */
    /* JADX WARN: Code restructure failed: missing block: B:536:0x038b, code lost:
    
        if (r34.isEmpty() != false) goto L637;
     */
    /* JADX WARN: Code restructure failed: missing block: B:537:0x038d, code lost:
    
        r1 = (defpackage.V39UPYO) r34.removeFirst();
        r2 = MediaCodec_r42.LjzdkTaiR;
        r8 = r1.ezDzCv6;
        MediaCodec_r42.LjzdkTaiR = r2 - r8;
        r4 = r1.f6rOkeW;
     */
    /* JADX WARN: Code restructure failed: missing block: B:538:0x039e, code lost:
    
        if (r1.whjgU == false) goto L193;
     */
    /* JADX WARN: Code restructure failed: missing block: B:539:0x03a0, code lost:
    
        r4 = r4 + r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:540:0x03a1, code lost:
    
        r5 = r4;
        r1 = MediaCodec_r42.j8bBm6Bc;
        r2 = r1.length;
        r11 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:542:0x03a6, code lost:
    
        if (r11 >= r2) goto L640;
     */
    /* JADX WARN: Code restructure failed: missing block: B:543:0x03a8, code lost:
    
        r1[r11].ul9uLJUM(r5, 1, r8, MediaCodec_r42.LjzdkTaiR, null);
        r11 = r11 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:548:0x03b8, code lost:
    
        if (r3.ezDzCv6() != false) goto L199;
     */
    /* JADX WARN: Code restructure failed: missing block: B:549:0x03ba, code lost:
    
        MediaCodec_r42.efpUr = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:550:0x03bd, code lost:
    
        MediaCodec_r42.VqSO4Lt = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:551:0x03c1, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:552:0x037b, code lost:
    
        EffectDef_r20 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:553:0x0321, code lost:
    
        r34 = r11;
        r2 = r3.ETXmI;
     */
    /* JADX WARN: Code restructure failed: missing block: B:554:0x0325, code lost:
    
        if (r2 != null) goto L174;
     */
    /* JADX WARN: Code restructure failed: missing block: B:556:0x032e, code lost:
    
        if (defpackage.EffectDef_AzTh91e.M2b6zB(r4.wZgCypW) == false) goto L642;
     */
    /* JADX WARN: Code restructure failed: missing block: B:557:0x0330, code lost:
    
        r4 = defpackage.EffectDef_AzTh91e.JYycKj(r43, MediaCodec_r42.wG8XtF, r3.yzolvGg);
        r3.yzolvGg = r4;
        r4.getClass();
        r5 = new defpackage.f32(r4);
        r5.qLct9R1Ik = r2.rj2oTU;
        r14.l844Z(new defpackage.i42(r5));
        r3.ETXmI = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:559:0x0351, code lost:
    
        r2 = MediaCodec_r42.YjE2wtb2;
        r4 = MediaCodec_r42.wG8XtF;
     */
    /* JADX WARN: Code restructure failed: missing block: B:560:0x0355, code lost:
    
        if (r2 >= r4) goto L641;
     */
    /* JADX WARN: Code restructure failed: missing block: B:561:0x0357, code lost:
    
        MediaCodec_r42.YjE2wtb2 += r14.HFMOOd6dn(r43, r4 - r2, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:563:0x01b7, code lost:
    
        r8 = r2.ADIKda[r3.UgSSdblux];
     */
    /* JADX WARN: Code restructure failed: missing block: B:568:0x0675, code lost:
    
        r3 = MediaCodec_r42.rj2oTU - MediaCodec_r42.rGxYDgGQl;
        r5 = MediaCodec_r42.O6GpiiET;
        r3 = (int) r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:569:0x0680, code lost:
    
        if (r5 == null) goto L377;
     */
    /* JADX WARN: Code restructure failed: missing block: B:570:0x0682, code lost:
    
        r43.O6GpiiET(r5.f6rOkeW, 8, r3);
        r4 = MediaCodec_r42.qLct9R1Ik;
        r3 = new defpackage.cv0(r4, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:571:0x0694, code lost:
    
        if (r9.isEmpty() != false) goto L336;
     */
    /* JADX WARN: Code restructure failed: missing block: B:572:0x0696, code lost:
    
        ((defpackage.tu0) r9.peek()).ul9uLJUM.add(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:576:0x06a6, code lost:
    
        if (r4 != 1936286840) goto L345;
     */
    /* JADX WARN: Code restructure failed: missing block: B:577:0x06a8, code lost:
    
        r3 = QVd7WzeM(r43.K9OlLG(), r5);
        r7.f6rOkeW((defpackage.WUrsnZ) r3.second);
        MediaCodec_r42.nccOKIk2y = ((java.lang.Long) r3.first).longValue();
     */
    /* JADX WARN: Code restructure failed: missing block: B:578:0x06c3, code lost:
    
        if (MediaCodec_r42.BeCsUfuE != false) goto L571;
     */
    /* JADX WARN: Code restructure failed: missing block: B:579:0x06c5, code lost:
    
        r4 = MediaCodec_r42.lfEweIeJ;
     */
    /* JADX WARN: Code restructure failed: missing block: B:580:0x06ce, code lost:
    
        if (r7.f6rOkeW.size() != 1) goto L343;
     */
    /* JADX WARN: Code restructure failed: missing block: B:581:0x06d0, code lost:
    
        r3 = (defpackage.q9tsaq) r3.second;
     */
    /* JADX WARN: Code restructure failed: missing block: B:582:0x06d9, code lost:
    
        r4.EdgpIq(r3);
        MediaCodec_r42.IexGxNR = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:584:0x06d5, code lost:
    
        r3 = r7.whjgU();
     */
    /* JADX WARN: Code restructure failed: missing block: B:587:0x06e3, code lost:
    
        if (r4 != 1701671783) goto L573;
     */
    /* JADX WARN: Code restructure failed: missing block: B:589:0x06e8, code lost:
    
        if (MediaCodec_r42.j8bBm6Bc.length == 0) goto L574;
     */
    /* JADX WARN: Code restructure failed: missing block: B:590:0x06ea, code lost:
    
        r5.JDp16(8);
        r3 = r5.whjgU();
        r4 = defpackage.h6UR0pgEo.f6rOkeW;
        r3 = (r3 >> 24) & 255;
     */
    /* JADX WARN: Code restructure failed: missing block: B:591:0x06fe, code lost:
    
        if (r3 == 0) goto L355;
     */
    /* JADX WARN: Code restructure failed: missing block: B:593:0x0701, code lost:
    
        if (r3 == 1) goto L354;
     */
    /* JADX WARN: Code restructure failed: missing block: B:594:0x0703, code lost:
    
        defpackage.cJndfciT.u7AVZt5("Skipping unsupported emsg version: ", r3, new java.lang.StringBuilder(java.lang.String.valueOf(r3).length() + 35));
     */
    /* JADX WARN: Code restructure failed: missing block: B:596:0x0719, code lost:
    
        r12 = r5.vnhhF08tq();
        r8 = r5.AAWjF6fH();
        r14 = java.math.RoundingMode.DOWN;
        r3 = defpackage.to0.LjzdkTaiR(r8, 1000000, r12, r14);
        r8 = defpackage.to0.LjzdkTaiR(r5.vnhhF08tq(), 1000, r12, r14);
        r10 = r5.vnhhF08tq();
        r12 = r5.yzolvGg();
        r12.getClass();
        r13 = r5.yzolvGg();
        r13.getClass();
        r16 = -9223372036854775807L;
        r14 = r10;
        r10 = r8;
        r8 = -9223372036854775807L;
     */
    /* JADX WARN: Code restructure failed: missing block: B:597:0x078a, code lost:
    
        UI_r6 = new byte[r5.wG8XtF()];
        r5.j8bBm6Bc(UI_r6, 0, r5.wG8XtF());
        r5 = MediaCodec_r42.AAWjF6fH;
        r7 = (java.Ads_io.ByteArrayOutputStream) r5.AAWjF6fH;
        r7.reset();
     */
    /* JADX WARN: Code restructure failed: missing block: B:599:0x07a5, code lost:
    
        r5 = (java.Ads_io.DataOutputStream) r5.QVd7WzeM;
        r5.writeBytes(r12);
        r5.writeByte(0);
        r5.writeBytes(r13);
        r5.writeByte(0);
        r5.writeLong(r10);
        r5.writeLong(r14);
        r5.write(UI_r6);
        r5.flush();
     */
    /* JADX WARN: Code restructure failed: missing block: B:600:0x07c6, code lost:
    
        r2 = new defpackage.xi0(r7.toByteArray());
        r5 = r2.wG8XtF();
        UI_r6 = MediaCodec_r42.j8bBm6Bc;
        r7 = UI_r6.length;
        r10 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:601:0x07d1, code lost:
    
        if (r10 >= r7) goto L643;
     */
    /* JADX WARN: Code restructure failed: missing block: B:602:0x07d3, code lost:
    
        r11 = UI_r6[r10];
        r2.JDp16(0);
        r11.whjgU(r5, r2);
        r10 = r10 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:605:0x07e1, code lost:
    
        if (r3 != r16) goto L368;
     */
    /* JADX WARN: Code restructure failed: missing block: B:606:0x07e3, code lost:
    
        r11.addLast(new defpackage.V39UPYO(r8, r5, true));
        MediaCodec_r42.LjzdkTaiR += r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:609:0x07fa, code lost:
    
        if (r11.isEmpty() != false) goto L371;
     */
    /* JADX WARN: Code restructure failed: missing block: B:610:0x07fc, code lost:
    
        r11.addLast(new defpackage.V39UPYO(r3, r5, false));
        MediaCodec_r42.LjzdkTaiR += r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:612:0x080b, code lost:
    
        r2 = MediaCodec_r42.j8bBm6Bc;
        UI_r6 = r2.length;
        r11 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:613:0x080f, code lost:
    
        if (r11 >= UI_r6) goto L578;
     */
    /* JADX WARN: Code restructure failed: missing block: B:614:0x0811, code lost:
    
        r2[r11].ul9uLJUM(r3, 1, r5, 0, null);
        r11 = r11 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:617:0x0823, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:618:0x0824, code lost:
    
        defpackage.MLInfer_w0AmcI.wZgCypW(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:619:0x0829, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:620:0x074d, code lost:
    
        r12 = r5.yzolvGg();
        r12.getClass();
        r13 = r5.yzolvGg();
        r13.getClass();
        r18 = r5.vnhhF08tq();
        r14 = r5.vnhhF08tq();
        EffectDef_r20 = java.math.RoundingMode.DOWN;
        r3 = defpackage.to0.LjzdkTaiR(r14, 1000000, r18, EffectDef_r20);
        r8 = MediaCodec_r42.nccOKIk2y;
     */
    /* JADX WARN: Code restructure failed: missing block: B:621:0x0770, code lost:
    
        if (r8 == (-9223372036854775807L)) goto L358;
     */
    /* JADX WARN: Code restructure failed: missing block: B:622:0x0772, code lost:
    
        r8 = r8 + r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:623:0x0775, code lost:
    
        r10 = defpackage.to0.LjzdkTaiR(r5.vnhhF08tq(), 1000, r18, EffectDef_r20);
        r14 = r5.vnhhF08tq();
        r16 = r8;
        r8 = r3;
        r3 = r16;
        r16 = -9223372036854775807L;
     */
    /* JADX WARN: Code restructure failed: missing block: B:624:0x0774, code lost:
    
        r8 = -9223372036854775807L;
     */
    /* JADX WARN: Code restructure failed: missing block: B:625:0x082d, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:626:0x082d, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:627:0x082a, code lost:
    
        r43.v1apS(r3);
     */
    /* JADX WARN: Removed duplicated region for block: B:168:0x08ee  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x08d6  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x08f6  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0b03  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x05a8 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0933  */
    @Override // defpackage.A0HM74MYr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int HFMOOd6dn(wxsYeFdA7 wxsyefda7, Bds4du bds4du) {
        boolean Ads_z;
        char c;
        char c2;
        int i;
        int i2;
        long j;
        long j2;
        long vnhhF08tq;
        int i3;
        Bds4du bds4du2;
        long j3;
        long j4;
        long j5;
        long j6;
        loop0: while (true) {
            Bds4du bds4du3 = bds4du;
            while (true) {
                int i4 = this.VqSO4Lt;
                aL9tOwuD al9towud = this.wZgCypW;
                ArrayDeque arrayDeque = this.ETXmI;
                Graphics_YAHK1u yAHK1u = this.LyrUgTu;
                int i5 = this.whjgU;
                xi0 xi0Var = this.ADIKda;
                SparseArray sparseArray = this.ul9uLJUM;
                boolean z2 = true;
                if (i4 != 0) {
                    ArrayDeque arrayDeque2 = this.yzolvGg;
                    if (i4 == 1) {
                        break;
                    }
                    long j7 = Long.MAX_VALUE;
                    if (i4 != 2) {
                        int i6 = 2;
                        if (i4 == 5) {
                            xi0Var.u7AVZt5(16);
                            if (wxsyefda7.u7AVZt5(xi0Var.f6rOkeW, 0, 16, true)) {
                                xi0Var.JDp16(0);
                                int whjgU = xi0Var.whjgU();
                                int whjgU2 = xi0Var.whjgU();
                                if (whjgU == 16 && whjgU2 == 1835430511) {
                                    xi0Var.lfEweIeJ(4);
                                    long vnhhF08tq2 = xi0Var.vnhhF08tq();
                                    long qLct9R1Ik = wxsyefda7.qLct9R1Ik() - vnhhF08tq2;
                                    if (vnhhF08tq2 <= 0 || vnhhF08tq2 > 2147483647L || qLct9R1Ik < 0 || qLct9R1Ik < this.HyZdy) {
                                        yzolvGg(new jv67WtL(this.u7AVZt5, this.HyZdy), bds4du3);
                                    } else {
                                        bds4du3.ADIKda = qLct9R1Ik;
                                        this.VqSO4Lt = 6;
                                    }
                                } else {
                                    yzolvGg(new jv67WtL(this.u7AVZt5, this.HyZdy), bds4du3);
                                }
                            } else {
                                yzolvGg(new jv67WtL(this.u7AVZt5, this.HyZdy), bds4du3);
                            }
                            int i7 = this.VqSO4Lt;
                            if (i7 == 6 || i7 == 0) {
                                return 1;
                            }
                        } else if (i4 != 6) {
                            vpUzqgda vpuzqgda = this.efpUr;
                            if (vpuzqgda != null) {
                                Ads_z = true;
                                c = 6;
                                c2 = 5;
                                break loop0;
                            }
                            int size = sparseArray.size();
                            c = 6;
                            c2 = 5;
                            int Ads_i8 = 0;
                            vpUzqgda vpuzqgda2 = null;
                            while (Ads_i8 < size) {
                                vpUzqgda vpuzqgda3 = (vpUzqgda) sparseArray.valueAt(Ads_i8);
                                boolean z3 = vpuzqgda3.LyrUgTu;
                                boolean Ads_z4 = z2;
                                MhGUy9wy mhGUy9wy = vpuzqgda3.whjgU;
                                if ((z3 || vpuzqgda3.UgSSdblux != vpuzqgda3.ul9uLJUM.whjgU) && (!z3 || vpuzqgda3.pCMOplmOO != mhGUy9wy.ul9uLJUM)) {
                                    long j8 = !z3 ? vpuzqgda3.ul9uLJUM.ezDzCv6[vpuzqgda3.UgSSdblux] : mhGUy9wy.UgSSdblux[vpuzqgda3.pCMOplmOO];
                                    if (j8 < j7) {
                                        j7 = j8;
                                        vpuzqgda2 = vpuzqgda3;
                                    }
                                }
                                Ads_i8++;
                                z2 = Ads_z4;
                            }
                            Ads_z = z2;
                            if (vpuzqgda2 == null) {
                                int K9OlLG = (int) (this.v1apS - wxsyefda7.K9OlLG());
                                if (K9OlLG < 0) {
                                    throw y.f6rOkeW(null, "Offset to end Ads_of mdat was negative.");
                                }
                                wxsyefda7.v1apS(K9OlLG);
                                f6rOkeW();
                            } else {
                                int K9OlLG2 = (int) ((!vpuzqgda2.LyrUgTu ? vpuzqgda2.ul9uLJUM.ezDzCv6[vpuzqgda2.UgSSdblux] : vpuzqgda2.whjgU.UgSSdblux[vpuzqgda2.pCMOplmOO]) - wxsyefda7.K9OlLG());
                                if (K9OlLG2 < 0) {
                                    EffectDef_ZbzY8.EdgpIq("Ignoring negative offset to sample data.");
                                    K9OlLG2 = 0;
                                }
                                wxsyefda7.v1apS(K9OlLG2);
                                this.efpUr = vpuzqgda2;
                                vpuzqgda = vpuzqgda2;
                            }
                        } else {
                            long qLct9R1Ik2 = wxsyefda7.qLct9R1Ik() - wxsyefda7.K9OlLG();
                            xi0Var.u7AVZt5(8);
                            if (wxsyefda7.wG8XtF(xi0Var.f6rOkeW, 0, 8, true)) {
                                xi0Var.JDp16(0);
                                int whjgU3 = xi0Var.whjgU();
                                if (xi0Var.whjgU() != 1835430497) {
                                    yzolvGg(new jv67WtL(this.u7AVZt5, this.HyZdy), bds4du3);
                                } else {
                                    int UI_i9 = (int) qLct9R1Ik2;
                                    xi0 xi0Var2 = new xi0(UI_i9);
                                    wxsyefda7.O6GpiiET(xi0Var2.f6rOkeW, 0, UI_i9);
                                    xi0Var2.JDp16(whjgU3 == 1 ? 16 : 8);
                                    SparseArray sparseArray2 = new SparseArray();
                                    SparseArray sparseArray3 = new SparseArray();
                                    while (xi0Var2.wG8XtF() >= 8) {
                                        int i10 = xi0Var2.whjgU;
                                        long vnhhF08tq3 = xi0Var2.vnhhF08tq();
                                        int whjgU4 = xi0Var2.whjgU();
                                        if (vnhhF08tq3 == 1) {
                                            if (xi0Var2.wG8XtF() < 8) {
                                                break;
                                            }
                                            vnhhF08tq3 = xi0Var2.ul9uLJUM();
                                        } else if (vnhhF08tq3 == 0) {
                                            vnhhF08tq3 = xi0Var2.ezDzCv6 - i10;
                                        }
                                        if (vnhhF08tq3 < (vnhhF08tq3 == 1 ? 16 : 8)) {
                                            break;
                                        }
                                        long j9 = i10;
                                        if (vnhhF08tq3 > xi0Var2.ezDzCv6 - j9) {
                                            break;
                                        }
                                        if (whjgU4 != 1952871009) {
                                            j = vnhhF08tq3;
                                            j2 = j9;
                                        } else if (vnhhF08tq3 < r7 + 16) {
                                            xi0Var2.JDp16((int) (j9 + vnhhF08tq3));
                                        } else {
                                            int whjgU5 = xi0Var2.whjgU();
                                            byte[] bArr = h6UR0pgEo.f6rOkeW;
                                            int i11 = whjgU5 >> 24;
                                            int whjgU6 = xi0Var2.whjgU();
                                            vpUzqgda vpuzqgda4 = (vpUzqgda) sparseArray.get(whjgU6);
                                            if (vpuzqgda4 == null) {
                                                xi0Var2.JDp16((int) (j9 + vnhhF08tq3));
                                            } else {
                                                int i12 = i11 & 255;
                                                long j10 = vpuzqgda4.ul9uLJUM.f6rOkeW.ezDzCv6;
                                                int whjgU7 = xi0Var2.whjgU();
                                                int i13 = whjgU7 >> 4;
                                                int i14 = whjgU7 >> 2;
                                                int i15 = whjgU7 & 3;
                                                j = vnhhF08tq3;
                                                long vnhhF08tq4 = xi0Var2.vnhhF08tq();
                                                int i16 = (i13 & 3) + 1;
                                                j2 = j9;
                                                int i17 = (i14 & 3) + 1;
                                                int i18 = i15 + 1;
                                                if (((i12 == 1 ? 16L : 8L) + i16 + i17 + i18) * vnhhF08tq4 > xi0Var2.wG8XtF()) {
                                                    xi0Var2.JDp16((int) (j2 + j));
                                                } else {
                                                    int i19 = (int) vnhhF08tq4;
                                                    long[] jArr = new long[i19];
                                                    long[] jArr2 = new long[i19];
                                                    int i20 = 0;
                                                    while (i20 < i19) {
                                                        int DataModel_i21 = i16;
                                                        if (i12 == 1) {
                                                            vnhhF08tq = xi0Var2.AAWjF6fH();
                                                            i3 = i12;
                                                            i12 = 1;
                                                        } else {
                                                            vnhhF08tq = xi0Var2.vnhhF08tq();
                                                            i3 = i12;
                                                        }
                                                        long j11 = vnhhF08tq;
                                                        long AAWjF6fH = i12 == 1 ? xi0Var2.AAWjF6fH() : xi0Var2.vnhhF08tq();
                                                        xi0Var2.lfEweIeJ(DataModel_i21 + i17 + i18);
                                                        jArr[i20] = to0.LjzdkTaiR(j11, 1000000L, j10, RoundingMode.DOWN);
                                                        jArr2[i20] = AAWjF6fH;
                                                        i20++;
                                                        i16 = DataModel_i21;
                                                        i12 = i3;
                                                    }
                                                    sparseArray2.put(whjgU6, jArr);
                                                    sparseArray3.put(whjgU6, jArr2);
                                                }
                                            }
                                        }
                                        xi0Var2.JDp16((int) (j2 + j));
                                    }
                                    if (sparseArray2.size() == 0) {
                                        yzolvGg(new jv67WtL(this.u7AVZt5, this.HyZdy), bds4du3);
                                    } else {
                                        int i22 = -1;
                                        int i23 = -1;
                                        int i24 = 0;
                                        while (i24 < sparseArray2.size()) {
                                            int keyAt = sparseArray2.keyAt(i24);
                                            vpUzqgda vpuzqgda5 = (vpUzqgda) sparseArray.get(keyAt);
                                            if (vpuzqgda5 != null) {
                                                int i25 = vpuzqgda5.ul9uLJUM.f6rOkeW.whjgU;
                                                if (i22 != -1) {
                                                    i2 = i22;
                                                } else if (i25 == i6) {
                                                    i22 = keyAt;
                                                } else {
                                                    i2 = -1;
                                                }
                                                if (i23 == -1) {
                                                    i23 = i25 == 1 ? keyAt : -1;
                                                }
                                                i22 = i2;
                                            }
                                            i24++;
                                            i6 = 2;
                                        }
                                        if (i22 == -1) {
                                            if (i23 != -1) {
                                                i = i23;
                                                yzolvGg(new NGz6KiA5(sparseArray2, sparseArray3, this.u7AVZt5, this.HyZdy, i), bds4du3);
                                            } else {
                                                i22 = sparseArray2.keyAt(0);
                                            }
                                        }
                                        i = i22;
                                        yzolvGg(new NGz6KiA5(sparseArray2, sparseArray3, this.u7AVZt5, this.HyZdy, i), bds4du3);
                                    }
                                }
                            } else {
                                yzolvGg(new jv67WtL(this.u7AVZt5, this.HyZdy), bds4du3);
                            }
                            if (this.VqSO4Lt == 0) {
                                return 1;
                            }
                        }
                    } else {
                        int size2 = sparseArray.size();
                        vpUzqgda vpuzqgda6 = null;
                        for (int i26 = 0; i26 < size2; i26++) {
                            MhGUy9wy mhGUy9wy2 = ((vpUzqgda) sparseArray.valueAt(i26)).whjgU;
                            if (mhGUy9wy2.wZgCypW) {
                                long j12 = mhGUy9wy2.ezDzCv6;
                                if (j12 < j7) {
                                    vpuzqgda6 = (vpUzqgda) sparseArray.valueAt(i26);
                                    j7 = j12;
                                }
                            }
                        }
                        if (vpuzqgda6 == null) {
                            this.VqSO4Lt = 3;
                        } else {
                            int K9OlLG3 = (int) (j7 - wxsyefda7.K9OlLG());
                            if (K9OlLG3 < 0) {
                                throw y.f6rOkeW(null, "Offset to encryption data was negative.");
                            }
                            wxsyefda7.v1apS(K9OlLG3);
                            MhGUy9wy mhGUy9wy3 = vpuzqgda6.whjgU;
                            xi0 xi0Var3 = mhGUy9wy3.LyrUgTu;
                            wxsyefda7.O6GpiiET(xi0Var3.f6rOkeW, 0, xi0Var3.ezDzCv6);
                            xi0Var3.JDp16(0);
                            mhGUy9wy3.wZgCypW = false;
                        }
                    }
                } else {
                    int i27 = this.rGxYDgGQl;
                    xi0 xi0Var4 = this.QVd7WzeM;
                    if (i27 != 0) {
                        bds4du2 = bds4du;
                    } else {
                        if (!wxsyefda7.u7AVZt5(xi0Var4.f6rOkeW, 0, 8, true)) {
                            long j13 = this.jFnKp;
                            if (j13 == -1) {
                                yAHK1u.j8bBm6Bc(0);
                                return -1;
                            }
                            bds4du.ADIKda = j13;
                            this.jFnKp = -1L;
                            this.lfEweIeJ.EdgpIq(al9towud.whjgU());
                            this.BeCsUfuE = true;
                            return 1;
                        }
                        bds4du2 = bds4du;
                        this.rGxYDgGQl = 8;
                        xi0Var4.JDp16(0);
                        this.rj2oTU = xi0Var4.vnhhF08tq();
                        this.qLct9R1Ik = xi0Var4.whjgU();
                    }
                    long j14 = this.rj2oTU;
                    if (j14 == 1) {
                        wxsyefda7.O6GpiiET(xi0Var4.f6rOkeW, 8, 8);
                        this.rGxYDgGQl += 8;
                        this.rj2oTU = xi0Var4.AAWjF6fH();
                    } else if (j14 == 0) {
                        long qLct9R1Ik3 = wxsyefda7.qLct9R1Ik();
                        if (qLct9R1Ik3 == -1) {
                            qLct9R1Ik3 = !arrayDeque.isEmpty() ? ((tu0) arrayDeque.peek()).ezDzCv6 : -1L;
                        }
                        if (qLct9R1Ik3 != -1) {
                            j3 = -1;
                            this.rj2oTU = (qLct9R1Ik3 - wxsyefda7.K9OlLG()) + this.rGxYDgGQl;
                            j4 = this.rj2oTU;
                            int i28 = this.rGxYDgGQl;
                            j5 = i28;
                            if (j4 < j5) {
                                j6 = j5;
                            } else {
                                if (this.qLct9R1Ik != 1718773093 || i28 != 8) {
                                    break loop0;
                                }
                                this.rj2oTU = j5;
                                j4 = j5;
                                j6 = j4;
                            }
                            if (this.jFnKp == j3) {
                                if (this.qLct9R1Ik == 1936286840) {
                                    xi0Var.u7AVZt5((int) j4);
                                    System.arraycopy(xi0Var4.f6rOkeW, 0, xi0Var.f6rOkeW, 0, 8);
                                    wxsyefda7.O6GpiiET(xi0Var.f6rOkeW, 8, (int) (this.rj2oTU - this.rGxYDgGQl));
                                    al9towud.f6rOkeW((WUrsnZ) QVd7WzeM(wxsyefda7.yzolvGg(), xi0Var).second);
                                } else {
                                    wxsyefda7.LjzdkTaiR((int) (j4 - j6), true);
                                }
                                f6rOkeW();
                            } else {
                                long K9OlLG4 = wxsyefda7.K9OlLG() - j6;
                                int i29 = this.qLct9R1Ik;
                                if ((i29 == 1836019558 || i29 == 1835295092) && !this.IexGxNR) {
                                    if (wxsyefda7.qLct9R1Ik() == j3 || this.HyZdy != j3 || (i5 & 512) == 0) {
                                        this.lfEweIeJ.EdgpIq(new jv67WtL(this.u7AVZt5, K9OlLG4));
                                        this.IexGxNR = true;
                                    } else {
                                        this.HyZdy = K9OlLG4;
                                        bds4du2.ADIKda = wxsyefda7.qLct9R1Ik() - 16;
                                        this.VqSO4Lt = 5;
                                    }
                                }
                                if (this.qLct9R1Ik == 1836019558) {
                                    int size3 = sparseArray.size();
                                    for (int i30 = 0; i30 < size3; i30++) {
                                        MhGUy9wy mhGUy9wy4 = ((vpUzqgda) sparseArray.valueAt(i30)).whjgU;
                                        mhGUy9wy4.ezDzCv6 = K9OlLG4;
                                        mhGUy9wy4.whjgU = K9OlLG4;
                                    }
                                }
                                int i31 = this.qLct9R1Ik;
                                if (i31 == 1835295092) {
                                    this.efpUr = null;
                                    this.v1apS = K9OlLG4 + this.rj2oTU;
                                    this.VqSO4Lt = 2;
                                } else if (i31 == 1836019574 || i31 == 1953653099 || i31 == 1835297121 || i31 == 1835626086 || i31 == 1937007212 || i31 == 1836019558 || i31 == 1953653094 || i31 == 1836475768 || i31 == 1701082227 || i31 == 1835365473) {
                                    long K9OlLG5 = wxsyefda7.K9OlLG();
                                    long j15 = this.rj2oTU;
                                    long j16 = K9OlLG5 + j15;
                                    if (j15 != this.rGxYDgGQl && i31 == 1835365473) {
                                        xi0Var.u7AVZt5(8);
                                        wxsyefda7.kYyJL6z(xi0Var.f6rOkeW, 0, 8);
                                        h6UR0pgEo.l844Z(xi0Var);
                                        wxsyefda7.v1apS(xi0Var.whjgU);
                                        wxsyefda7.QVd7WzeM();
                                    }
                                    long j17 = j16 - 8;
                                    arrayDeque.push(new tu0(this.qLct9R1Ik, j17));
                                    if (this.rj2oTU == this.rGxYDgGQl) {
                                        whjgU(j17);
                                    } else {
                                        f6rOkeW();
                                    }
                                } else if (i31 == 1751411826 || i31 == 1835296868 || i31 == 1836476516 || i31 == 1936286840 || i31 == 1937011556 || i31 == 1937011827 || i31 == 1668576371 || i31 == 1937011555 || i31 == 1937011578 || i31 == 1937013298 || i31 == 1937007471 || i31 == 1668232756 || i31 == 1937011571 || i31 == 1952867444 || i31 == 1952868452 || i31 == 1953196132 || i31 == 1953654136 || i31 == 1953658222 || i31 == 1886614376 || i31 == 1935763834 || i31 == 1935763823 || i31 == 1936027235 || i31 == 1970628964 || i31 == 1935828848 || i31 == 1936158820 || i31 == 1701606260 || i31 == 1835362404 || i31 == 1701671783 || i31 == 1969517665 || i31 == 1801812339 || i31 == 1768715124) {
                                    if (this.rGxYDgGQl != 8) {
                                        throw y.whjgU("Leaf atom defines extended atom size (unsupported).");
                                    }
                                    if (this.rj2oTU > 2147483647L) {
                                        throw y.whjgU("Leaf atom with length > 2147483647 (unsupported).");
                                    }
                                    xi0 xi0Var5 = new xi0((int) this.rj2oTU);
                                    System.arraycopy(xi0Var4.f6rOkeW, 0, xi0Var5.f6rOkeW, 0, 8);
                                    this.O6GpiiET = xi0Var5;
                                    this.VqSO4Lt = 1;
                                } else {
                                    if (this.rj2oTU > 2147483647L) {
                                        throw y.whjgU("Skipping atom with length > 2147483647 (unsupported).");
                                    }
                                    this.O6GpiiET = null;
                                    this.VqSO4Lt = 1;
                                }
                            }
                            if (this.VqSO4Lt != 5) {
                                return 1;
                            }
                            bds4du3 = bds4du2;
                        }
                    }
                    j3 = -1;
                    j4 = this.rj2oTU;
                    int i282 = this.rGxYDgGQl;
                    j5 = i282;
                    if (j4 < j5) {
                    }
                    if (this.jFnKp == j3) {
                    }
                    if (this.VqSO4Lt != 5) {
                    }
                }
            }
            whjgU(wxsyefda7.K9OlLG());
        }
    }

    @Override // defpackage.A0HM74MYr
    public final void UgSSdblux(eDfWaj edfwaj) {
        if ((this.whjgU & 32) == 0) {
            edfwaj = new dFMsijD(edfwaj, this.f6rOkeW);
        }
        this.lfEweIeJ = edfwaj;
        f6rOkeW();
        Y9v3dfF5[] y9v3dfF5Arr = new Y9v3dfF5[2];
        this.j8bBm6Bc = y9v3dfF5Arr;
        int i = 0;
        Y9v3dfF5[] y9v3dfF5Arr2 = (Y9v3dfF5[]) to0.wZgCypW(0, y9v3dfF5Arr);
        this.j8bBm6Bc = y9v3dfF5Arr2;
        for (Y9v3dfF5 y9v3dfF5 : y9v3dfF5Arr2) {
            y9v3dfF5.l844Z(nxY6Wnl);
        }
        List list = this.ezDzCv6;
        this.Nz1TwXGk = new Y9v3dfF5[list.size()];
        int i2 = 100;
        while (i < this.Nz1TwXGk.length) {
            int i3 = i2 + 1;
            Y9v3dfF5 l844Z = this.lfEweIeJ.l844Z(i2, 3);
            l844Z.l844Z((i42) list.get(i));
            this.Nz1TwXGk[i] = l844Z;
            i++;
            i2 = i3;
        }
    }

    @Override // defpackage.A0HM74MYr
    public final void ezDzCv6() {
    }

    public final void f6rOkeW() {
        this.VqSO4Lt = 0;
        this.rGxYDgGQl = 0;
    }

    @Override // defpackage.A0HM74MYr
    public final boolean l844Z(wxsYeFdA7 wxsyefda7) {
        l51 l51Var;
        aPoUV194k fOimT = EffectDef_kpF3wsvz.fOimT(wxsyefda7, true);
        if (fOimT != null) {
            l51Var = h41.VqSO4Lt(fOimT);
        } else {
            d41 d41Var = h41.AAWjF6fH;
            l51Var = l51.yzolvGg;
        }
        this.K9OlLG = l51Var;
        return fOimT == null;
    }

    @Override // defpackage.A0HM74MYr
    public final void pCMOplmOO(long j, long j2) {
        SparseArray sparseArray = this.ul9uLJUM;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            ((vpUzqgda) sparseArray.valueAt(i)).f6rOkeW();
        }
        this.yzolvGg.clear();
        this.LjzdkTaiR = 0;
        ((PriorityQueue) this.LyrUgTu.l844Z).clear();
        this.kYyJL6z = j2;
        this.ETXmI.clear();
        this.HyZdy = -1L;
        f6rOkeW();
    }

    @Override // defpackage.A0HM74MYr
    public final /* synthetic */ List ul9uLJUM() {
        return this.K9OlLG;
    }

    /* JADX WARN: Code restructure failed: missing block: B:405:0x0811, code lost:
    
        f6rOkeW();
     */
    /* JADX WARN: Code restructure failed: missing block: B:406:0x0814, code lost:
    
        return;
     */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0471  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void whjgU(long j) {
        KQeVqO kQeVqO;
        ArrayList arrayList;
        int i;
        String str;
        int i2;
        long j2;
        xaGQjB xagqjb;
        int i3;
        xaGQjB xagqjb2;
        ArrayList arrayList2;
        int i4;
        ArrayList arrayList3;
        int i5;
        int i6;
        byte[] bArr;
        int i7;
        boolean Ads_z;
        int Ads_i8;
        int UI_i9;
        ArrayList arrayList4;
        MhGUy9wy mhGUy9wy;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int[] iArr;
        int i16;
        int i17;
        xaGQjB xagqjb3;
        int i18;
        MhGUy9wy mhGUy9wy2;
        int i19;
        while (true) {
            ArrayDeque arrayDeque = this.ETXmI;
            if (arrayDeque.isEmpty() || ((tu0) arrayDeque.peek()).ezDzCv6 != j) {
                break;
            }
            tu0 tu0Var = (tu0) arrayDeque.pop();
            int i20 = tu0Var.whjgU;
            ArrayList arrayList5 = tu0Var.ul9uLJUM;
            SparseArray sparseArray = this.ul9uLJUM;
            int DataModel_i21 = 12;
            if (i20 == 1836019574) {
                g02 ETXmI = ETXmI(arrayList5);
                tu0 ezDzCv6 = tu0Var.ezDzCv6(1836475768);
                ezDzCv6.getClass();
                SparseArray sparseArray2 = new SparseArray();
                ArrayList arrayList6 = ezDzCv6.ul9uLJUM;
                int size = arrayList6.size();
                long j3 = -9223372036854775807L;
                int i22 = 0;
                while (i22 < size) {
                    cv0 cv0Var = (cv0) arrayList6.get(i22);
                    int i23 = cv0Var.whjgU;
                    xi0 xi0Var = cv0Var.ezDzCv6;
                    if (i23 == 1953654136) {
                        xi0Var.JDp16(DataModel_i21);
                        Pair create = Pair.create(Integer.valueOf(xi0Var.whjgU()), new xaGQjB(xi0Var.whjgU() - 1, xi0Var.whjgU(), xi0Var.whjgU(), xi0Var.whjgU()));
                        sparseArray2.put(((Integer) create.first).intValue(), (xaGQjB) create.second);
                    } else if (i23 == 1835362404) {
                        xi0Var.JDp16(8);
                        int whjgU = xi0Var.whjgU();
                        byte[] bArr2 = h6UR0pgEo.f6rOkeW;
                        j3 = ((whjgU >> 24) & 255) == 0 ? xi0Var.vnhhF08tq() : xi0Var.AAWjF6fH();
                    }
                    i22++;
                    DataModel_i21 = 12;
                }
                int i24 = -1;
                int i25 = 0;
                tu0 ezDzCv62 = tu0Var.ezDzCv6(1835365473);
                KQeVqO ul9uLJUM = ezDzCv62 != null ? h6UR0pgEo.ul9uLJUM(ezDzCv62) : null;
                XeDxT xeDxT = new XeDxT();
                cv0 whjgU2 = tu0Var.whjgU(1969517665);
                if (whjgU2 != null) {
                    KQeVqO whjgU3 = h6UR0pgEo.whjgU(whjgU2);
                    xeDxT.f6rOkeW(whjgU3);
                    kQeVqO = whjgU3;
                } else {
                    kQeVqO = null;
                }
                cv0 whjgU4 = tu0Var.whjgU(1836476516);
                whjgU4.getClass();
                KQeVqO kQeVqO2 = new KQeVqO(h6UR0pgEo.ezDzCv6(whjgU4.ezDzCv6));
                ArrayList f6rOkeW = h6UR0pgEo.f6rOkeW(tu0Var, xeDxT, j3, ETXmI, false, false, new xUr1Qlpx(2));
                int size2 = f6rOkeW.size();
                if (sparseArray.size() == 0) {
                    String u7AVZt5 = EffectDef_sZJ9jWcP.u7AVZt5(f6rOkeW);
                    int i26 = 0;
                    while (i26 < size2) {
                        V23Y3T v23y3t = (V23Y3T) f6rOkeW.get(i26);
                        VlUIBYft vlUIBYft = v23y3t.f6rOkeW;
                        if (vlUIBYft.yzolvGg) {
                            eDfWaj edfwaj = this.lfEweIeJ;
                            int i27 = vlUIBYft.whjgU;
                            Y9v3dfF5 l844Z = edfwaj.l844Z(i26, i27);
                            int i28 = i26;
                            long j4 = vlUIBYft.l844Z;
                            l844Z.getClass();
                            i2 = i28;
                            i42 i42Var = vlUIBYft.HFMOOd6dn;
                            i42Var.getClass();
                            arrayList = f6rOkeW;
                            f32 f32Var = new f32(i42Var);
                            f32Var.ul9uLJUM(u7AVZt5);
                            str = u7AVZt5;
                            if (i27 == 1) {
                                int i29 = xeDxT.f6rOkeW;
                                i = size2;
                                int i30 = i24;
                                j2 = j4;
                                if (i29 != i30 && (i3 = xeDxT.whjgU) != i30) {
                                    f32Var.BeCsUfuE = i29;
                                    f32Var.jFnKp = i3;
                                }
                            } else {
                                i = size2;
                                j2 = j4;
                            }
                            EffectDef_QiFiuoIc.QVd7WzeM(i27, ul9uLJUM, f32Var, i42Var.ETXmI, kQeVqO, kQeVqO2);
                            int i31 = vlUIBYft.f6rOkeW;
                            if (sparseArray2.size() == 1) {
                                xagqjb = (xaGQjB) sparseArray2.valueAt(i25);
                            } else {
                                xagqjb = (xaGQjB) sparseArray2.get(i31);
                                xagqjb.getClass();
                            }
                            sparseArray.put(i31, new vpUzqgda(l844Z, v23y3t, xagqjb, new i42(f32Var)));
                            this.u7AVZt5 = Math.max(this.u7AVZt5, j2);
                        } else {
                            arrayList = f6rOkeW;
                            i = size2;
                            str = u7AVZt5;
                            i2 = i26;
                        }
                        i26 = i2 + 1;
                        f6rOkeW = arrayList;
                        u7AVZt5 = str;
                        size2 = i;
                        i24 = -1;
                        i25 = 0;
                    }
                    this.lfEweIeJ.UhKhm3qDn();
                } else {
                    ArrayList arrayList7 = f6rOkeW;
                    int i32 = 0;
                    int i33 = 0;
                    while (i32 < size2) {
                        ArrayList arrayList8 = arrayList7;
                        if (((V23Y3T) arrayList8.get(i32)).f6rOkeW.yzolvGg) {
                            i33++;
                        }
                        i32++;
                        arrayList7 = arrayList8;
                    }
                    ArrayList arrayList9 = arrayList7;
                    PoseTrack_ATPsxy9L.QsFrG(sparseArray.size() == i33);
                    for (int i34 = 0; i34 < size2; i34++) {
                        V23Y3T v23y3t2 = (V23Y3T) arrayList9.get(i34);
                        VlUIBYft vlUIBYft2 = v23y3t2.f6rOkeW;
                        if (vlUIBYft2.yzolvGg) {
                            int i35 = vlUIBYft2.f6rOkeW;
                            vpUzqgda vpuzqgda = (vpUzqgda) sparseArray.get(i35);
                            if (sparseArray2.size() == 1) {
                                xagqjb2 = (xaGQjB) sparseArray2.valueAt(0);
                            } else {
                                xagqjb2 = (xaGQjB) sparseArray2.get(i35);
                                xagqjb2.getClass();
                            }
                            vpuzqgda.ul9uLJUM = v23y3t2;
                            vpuzqgda.l844Z = xagqjb2;
                            if (vpuzqgda.ETXmI == null) {
                                vpuzqgda.f6rOkeW.l844Z(vpuzqgda.yzolvGg);
                            }
                            vpuzqgda.f6rOkeW();
                        }
                    }
                }
            } else if (i20 == 1836019558) {
                ArrayList arrayList10 = tu0Var.l844Z;
                int size3 = arrayList10.size();
                int i36 = 0;
                while (i36 < size3) {
                    tu0 tu0Var2 = (tu0) arrayList10.get(i36);
                    if (tu0Var2.whjgU == 1953653094) {
                        cv0 whjgU5 = tu0Var2.whjgU(1952868452);
                        whjgU5.getClass();
                        xi0 xi0Var2 = whjgU5.ezDzCv6;
                        xi0Var2.JDp16(8);
                        int whjgU6 = xi0Var2.whjgU();
                        byte[] bArr3 = h6UR0pgEo.f6rOkeW;
                        vpUzqgda vpuzqgda2 = (vpUzqgda) sparseArray.get(xi0Var2.whjgU());
                        if (vpuzqgda2 == null) {
                            vpuzqgda2 = null;
                        } else {
                            MhGUy9wy mhGUy9wy3 = vpuzqgda2.whjgU;
                            if ((whjgU6 & 1) != 0) {
                                long AAWjF6fH = xi0Var2.AAWjF6fH();
                                mhGUy9wy3.whjgU = AAWjF6fH;
                                mhGUy9wy3.ezDzCv6 = AAWjF6fH;
                            }
                            xaGQjB xagqjb4 = vpuzqgda2.l844Z;
                            mhGUy9wy3.f6rOkeW = new xaGQjB((whjgU6 & 2) != 0 ? xi0Var2.whjgU() - 1 : xagqjb4.f6rOkeW, (whjgU6 & 8) != 0 ? xi0Var2.whjgU() : xagqjb4.whjgU, (whjgU6 & 16) != 0 ? xi0Var2.whjgU() : xagqjb4.ezDzCv6, (whjgU6 & 32) != 0 ? xi0Var2.whjgU() : xagqjb4.ul9uLJUM);
                        }
                        if (vpuzqgda2 == null) {
                            arrayList2 = arrayList10;
                            i4 = size3;
                            arrayList3 = arrayList5;
                            i5 = i36;
                        } else {
                            MhGUy9wy mhGUy9wy4 = vpuzqgda2.whjgU;
                            long j5 = mhGUy9wy4.K9OlLG;
                            boolean z2 = mhGUy9wy4.VqSO4Lt;
                            vpuzqgda2.f6rOkeW();
                            vpuzqgda2.LyrUgTu = true;
                            cv0 whjgU7 = tu0Var2.whjgU(1952867444);
                            if (whjgU7 != null) {
                                xi0 xi0Var3 = whjgU7.ezDzCv6;
                                xi0Var3.JDp16(8);
                                mhGUy9wy4.K9OlLG = ((xi0Var3.whjgU() >> 24) & 255) == 1 ? xi0Var3.AAWjF6fH() : xi0Var3.vnhhF08tq();
                                mhGUy9wy4.VqSO4Lt = true;
                            } else {
                                mhGUy9wy4.K9OlLG = j5;
                                mhGUy9wy4.VqSO4Lt = z2;
                            }
                            ArrayList arrayList11 = tu0Var2.ul9uLJUM;
                            int size4 = arrayList11.size();
                            int i37 = 0;
                            int i38 = 0;
                            int i39 = 0;
                            while (true) {
                                i6 = 1953658222;
                                if (i37 >= size4) {
                                    break;
                                }
                                cv0 cv0Var2 = (cv0) arrayList11.get(i37);
                                ArrayList arrayList12 = arrayList10;
                                if (cv0Var2.whjgU == 1953658222) {
                                    xi0 xi0Var4 = cv0Var2.ezDzCv6;
                                    xi0Var4.JDp16(12);
                                    int pCMOplmOO = xi0Var4.pCMOplmOO();
                                    if (pCMOplmOO > 0) {
                                        i39 += pCMOplmOO;
                                        i38++;
                                    }
                                }
                                i37++;
                                arrayList10 = arrayList12;
                            }
                            arrayList2 = arrayList10;
                            vpuzqgda2.pCMOplmOO = 0;
                            vpuzqgda2.HFMOOd6dn = 0;
                            vpuzqgda2.UgSSdblux = 0;
                            mhGUy9wy4.ul9uLJUM = i38;
                            mhGUy9wy4.l844Z = i39;
                            if (mhGUy9wy4.HFMOOd6dn.length < i38) {
                                mhGUy9wy4.UgSSdblux = new long[i38];
                                mhGUy9wy4.HFMOOd6dn = new int[i38];
                            }
                            if (mhGUy9wy4.pCMOplmOO.length < i39) {
                                int i40 = (i39 * Token.CONTINUE) / 100;
                                mhGUy9wy4.pCMOplmOO = new int[i40];
                                mhGUy9wy4.ADIKda = new long[i40];
                                mhGUy9wy4.AAWjF6fH = new boolean[i40];
                                mhGUy9wy4.ETXmI = new boolean[i40];
                            }
                            int i41 = 0;
                            int i42 = 0;
                            int i43 = 0;
                            while (true) {
                                long j6 = 0;
                                if (i41 >= size4) {
                                    break;
                                }
                                cv0 cv0Var3 = (cv0) arrayList11.get(i41);
                                if (cv0Var3.whjgU == i6) {
                                    int i44 = i42 + 1;
                                    xi0 xi0Var5 = cv0Var3.ezDzCv6;
                                    xi0Var5.JDp16(8);
                                    int whjgU8 = xi0Var5.whjgU();
                                    Ads_i8 = i41;
                                    VlUIBYft vlUIBYft3 = vpuzqgda2.ul9uLJUM.f6rOkeW;
                                    UI_i9 = size3;
                                    xaGQjB xagqjb5 = mhGUy9wy4.f6rOkeW;
                                    String str2 = to0.f6rOkeW;
                                    arrayList4 = arrayList5;
                                    mhGUy9wy4.HFMOOd6dn[i42] = xi0Var5.pCMOplmOO();
                                    long[] jArr = mhGUy9wy4.UgSSdblux;
                                    i10 = i36;
                                    i11 = size4;
                                    long j7 = mhGUy9wy4.whjgU;
                                    jArr[i42] = j7;
                                    if ((whjgU8 & 1) != 0) {
                                        jArr[i42] = j7 + xi0Var5.whjgU();
                                    }
                                    boolean z3 = (whjgU8 & 4) != 0;
                                    int i45 = xagqjb5.ul9uLJUM;
                                    int whjgU9 = z3 ? xi0Var5.whjgU() : i45;
                                    boolean Ads_z4 = z3;
                                    int i46 = whjgU8 & 256;
                                    int i47 = whjgU8 & 512;
                                    int i48 = whjgU8 & 1024;
                                    int i49 = whjgU8 & 2048;
                                    DataModel_n61 n61Var = vlUIBYft3.ADIKda;
                                    if (n61Var != null) {
                                        i12 = i45;
                                        i13 = whjgU9;
                                        if (n61Var.AAWjF6fH == 1) {
                                            DataModel_n61 n61Var2 = vlUIBYft3.AAWjF6fH;
                                            if (n61Var2 == null) {
                                                mhGUy9wy = mhGUy9wy4;
                                                i14 = i42;
                                            } else {
                                                if (n61Var.f6rOkeW(0) == 0) {
                                                    mhGUy9wy2 = mhGUy9wy4;
                                                    i14 = i42;
                                                } else {
                                                    long f6rOkeW2 = n61Var.f6rOkeW(0);
                                                    long j8 = vlUIBYft3.ul9uLJUM;
                                                    RoundingMode roundingMode = RoundingMode.DOWN;
                                                    long LjzdkTaiR = to0.LjzdkTaiR(f6rOkeW2, 1000000L, j8, roundingMode);
                                                    i14 = i42;
                                                    mhGUy9wy2 = mhGUy9wy4;
                                                    i19 = LjzdkTaiR + to0.LjzdkTaiR(n61Var2.f6rOkeW(0), 1000000L, vlUIBYft3.ezDzCv6, roundingMode) >= vlUIBYft3.l844Z ? 0 : 0;
                                                    mhGUy9wy = mhGUy9wy2;
                                                }
                                                j6 = n61Var2.f6rOkeW(i19);
                                                mhGUy9wy = mhGUy9wy2;
                                            }
                                            int[] iArr2 = mhGUy9wy.pCMOplmOO;
                                            long[] jArr2 = mhGUy9wy.ADIKda;
                                            boolean[] zArr = mhGUy9wy.AAWjF6fH;
                                            i15 = mhGUy9wy.HFMOOd6dn[i14] + i43;
                                            long j9 = vlUIBYft3.ezDzCv6;
                                            long j10 = mhGUy9wy.K9OlLG;
                                            while (i43 < i15) {
                                                int whjgU10 = i46 != 0 ? xi0Var5.whjgU() : xagqjb5.whjgU;
                                                ADIKda(whjgU10);
                                                if (i47 != 0) {
                                                    iArr = iArr2;
                                                    i16 = xi0Var5.whjgU();
                                                } else {
                                                    iArr = iArr2;
                                                    i16 = xagqjb5.ezDzCv6;
                                                }
                                                ADIKda(i16);
                                                if (i48 != 0) {
                                                    i17 = xi0Var5.whjgU();
                                                } else {
                                                    if (i43 == 0) {
                                                        if (Ads_z4) {
                                                            i17 = i13;
                                                            i43 = 0;
                                                        } else {
                                                            i43 = 0;
                                                        }
                                                    }
                                                    i17 = i12;
                                                }
                                                if (i49 != 0) {
                                                    xagqjb3 = xagqjb5;
                                                    i18 = xi0Var5.whjgU();
                                                } else {
                                                    xagqjb3 = xagqjb5;
                                                    i18 = 0;
                                                }
                                                int i50 = i43;
                                                int DataModel_i51 = i44;
                                                long LjzdkTaiR2 = to0.LjzdkTaiR((i18 + j10) - j6, 1000000L, j9, RoundingMode.DOWN);
                                                jArr2[i50] = LjzdkTaiR2;
                                                if (!mhGUy9wy.VqSO4Lt) {
                                                    jArr2[i50] = LjzdkTaiR2 + vpuzqgda2.ul9uLJUM.ADIKda;
                                                }
                                                iArr[i50] = i16;
                                                zArr[i50] = ((i17 >> 16) & 1) == 0;
                                                j10 += whjgU10;
                                                i43 = i50 + 1;
                                                iArr2 = iArr;
                                                xagqjb5 = xagqjb3;
                                                i44 = DataModel_i51;
                                            }
                                            mhGUy9wy.K9OlLG = j10;
                                            i43 = i15;
                                            i42 = i44;
                                        }
                                    } else {
                                        i12 = i45;
                                        i13 = whjgU9;
                                    }
                                    i14 = i42;
                                    mhGUy9wy = mhGUy9wy4;
                                    int[] iArr22 = mhGUy9wy.pCMOplmOO;
                                    long[] jArr22 = mhGUy9wy.ADIKda;
                                    boolean[] zArr2 = mhGUy9wy.AAWjF6fH;
                                    i15 = mhGUy9wy.HFMOOd6dn[i14] + i43;
                                    long j92 = vlUIBYft3.ezDzCv6;
                                    long j102 = mhGUy9wy.K9OlLG;
                                    while (i43 < i15) {
                                    }
                                    mhGUy9wy.K9OlLG = j102;
                                    i43 = i15;
                                    i42 = i44;
                                } else {
                                    Ads_i8 = i41;
                                    UI_i9 = size3;
                                    arrayList4 = arrayList5;
                                    mhGUy9wy = mhGUy9wy4;
                                    i10 = i36;
                                    i11 = size4;
                                }
                                i41 = Ads_i8 + 1;
                                mhGUy9wy4 = mhGUy9wy;
                                size3 = UI_i9;
                                arrayList5 = arrayList4;
                                i36 = i10;
                                size4 = i11;
                                i6 = 1953658222;
                            }
                            i4 = size3;
                            arrayList3 = arrayList5;
                            MhGUy9wy mhGUy9wy5 = mhGUy9wy4;
                            i5 = i36;
                            VlUIBYft vlUIBYft4 = vpuzqgda2.ul9uLJUM.f6rOkeW;
                            xaGQjB xagqjb6 = mhGUy9wy5.f6rOkeW;
                            xagqjb6.getClass();
                            int UI_i52 = xagqjb6.f6rOkeW;
                            TqOssQTz[] tqOssQTzArr = vlUIBYft4.LyrUgTu;
                            TqOssQTz tqOssQTz = tqOssQTzArr == null ? null : tqOssQTzArr[UI_i52];
                            cv0 whjgU11 = tu0Var2.whjgU(1935763834);
                            if (whjgU11 != null) {
                                tqOssQTz.getClass();
                                int i53 = tqOssQTz.ul9uLJUM;
                                xi0 xi0Var6 = whjgU11.ezDzCv6;
                                xi0Var6.JDp16(8);
                                if ((xi0Var6.whjgU() & 1) == 1) {
                                    xi0Var6.lfEweIeJ(8);
                                }
                                int BeCsUfuE = xi0Var6.BeCsUfuE();
                                int pCMOplmOO2 = xi0Var6.pCMOplmOO();
                                int i54 = mhGUy9wy5.l844Z;
                                if (pCMOplmOO2 > i54) {
                                    throw y.f6rOkeW(null, x81uH1X.pCMOplmOO(pCMOplmOO2, i54, "Saiz sample count ", " Net_is greater than fragment sample count", new StringBuilder(String.valueOf(pCMOplmOO2).length() + 56 + String.valueOf(i54).length())));
                                }
                                if (BeCsUfuE == 0) {
                                    boolean[] zArr3 = mhGUy9wy5.ETXmI;
                                    i7 = 0;
                                    for (int i55 = 0; i55 < pCMOplmOO2; i55++) {
                                        int BeCsUfuE2 = xi0Var6.BeCsUfuE();
                                        i7 += BeCsUfuE2;
                                        zArr3[i55] = BeCsUfuE2 > i53;
                                    }
                                    Ads_z = false;
                                } else {
                                    boolean z5 = BeCsUfuE > i53;
                                    i7 = BeCsUfuE * pCMOplmOO2;
                                    Ads_z = false;
                                    Arrays.fill(mhGUy9wy5.ETXmI, 0, pCMOplmOO2, z5);
                                }
                                Arrays.fill(mhGUy9wy5.ETXmI, pCMOplmOO2, mhGUy9wy5.l844Z, Ads_z);
                                if (i7 > 0) {
                                    mhGUy9wy5.LyrUgTu.u7AVZt5(i7);
                                    mhGUy9wy5.QVd7WzeM = true;
                                    mhGUy9wy5.wZgCypW = true;
                                }
                            }
                            cv0 whjgU12 = tu0Var2.whjgU(1935763823);
                            if (whjgU12 != null) {
                                xi0 xi0Var7 = whjgU12.ezDzCv6;
                                xi0Var7.JDp16(8);
                                int whjgU13 = xi0Var7.whjgU();
                                if ((whjgU13 & 1) == 1) {
                                    xi0Var7.lfEweIeJ(8);
                                }
                                int pCMOplmOO3 = xi0Var7.pCMOplmOO();
                                if (pCMOplmOO3 != 1) {
                                    StringBuilder sb = new StringBuilder(String.valueOf(pCMOplmOO3).length() + 29);
                                    sb.append("Unexpected saio entry count: ");
                                    sb.append(pCMOplmOO3);
                                    throw y.f6rOkeW(null, sb.toString());
                                }
                                mhGUy9wy5.ezDzCv6 += ((whjgU13 >> 24) & 255) == 0 ? xi0Var7.vnhhF08tq() : xi0Var7.AAWjF6fH();
                            }
                            cv0 whjgU14 = tu0Var2.whjgU(1936027235);
                            if (whjgU14 != null) {
                                AAWjF6fH(whjgU14.ezDzCv6, 0, mhGUy9wy5);
                            }
                            String str3 = tqOssQTz != null ? tqOssQTz.whjgU : null;
                            xi0 xi0Var8 = null;
                            xi0 xi0Var9 = null;
                            for (int i56 = 0; i56 < arrayList11.size(); i56++) {
                                cv0 cv0Var4 = (cv0) arrayList11.get(i56);
                                xi0 xi0Var10 = cv0Var4.ezDzCv6;
                                int i57 = cv0Var4.whjgU;
                                if (i57 == 1935828848) {
                                    xi0Var10.JDp16(12);
                                    if (xi0Var10.whjgU() == 1936025959) {
                                        xi0Var8 = xi0Var10;
                                    }
                                } else if (i57 == 1936158820) {
                                    xi0Var10.JDp16(12);
                                    if (xi0Var10.whjgU() == 1936025959) {
                                        xi0Var9 = xi0Var10;
                                    }
                                }
                            }
                            if (xi0Var8 != null && xi0Var9 != null) {
                                xi0Var8.JDp16(8);
                                int whjgU15 = xi0Var8.whjgU() >> 24;
                                xi0Var8.lfEweIeJ(4);
                                if ((whjgU15 & 255) == 1) {
                                    xi0Var8.lfEweIeJ(4);
                                }
                                if (xi0Var8.whjgU() != 1) {
                                    throw y.whjgU("Entry count in sbgp != 1 (unsupported).");
                                }
                                xi0Var9.JDp16(8);
                                int whjgU16 = xi0Var9.whjgU() >> 24;
                                xi0Var9.lfEweIeJ(4);
                                int i58 = whjgU16 & 255;
                                long vnhhF08tq = i58 > 0 ? xi0Var9.vnhhF08tq() : 0L;
                                if (i58 >= 2) {
                                    xi0Var9.lfEweIeJ(4);
                                }
                                if (xi0Var9.vnhhF08tq() != 1) {
                                    throw y.whjgU("Entry count in sgpd != 1 (unsupported).");
                                }
                                if (i58 > 0 && vnhhF08tq == 0) {
                                    xi0Var9.lfEweIeJ(4);
                                }
                                xi0Var9.lfEweIeJ(1);
                                int BeCsUfuE3 = xi0Var9.BeCsUfuE();
                                int i59 = (BeCsUfuE3 & 240) >> 4;
                                int i60 = BeCsUfuE3 & 15;
                                if (xi0Var9.BeCsUfuE() == 1) {
                                    int BeCsUfuE4 = xi0Var9.BeCsUfuE();
                                    byte[] bArr4 = new byte[16];
                                    xi0Var9.j8bBm6Bc(bArr4, 0, 16);
                                    if (BeCsUfuE4 == 0) {
                                        int BeCsUfuE5 = xi0Var9.BeCsUfuE();
                                        byte[] bArr5 = new byte[BeCsUfuE5];
                                        xi0Var9.j8bBm6Bc(bArr5, 0, BeCsUfuE5);
                                        bArr = bArr5;
                                    } else {
                                        bArr = null;
                                    }
                                    mhGUy9wy5.QVd7WzeM = true;
                                    mhGUy9wy5.yzolvGg = new TqOssQTz(true, str3, BeCsUfuE4, bArr4, i59, i60, bArr);
                                }
                            }
                            int size5 = arrayList11.size();
                            for (int i61 = 0; i61 < size5; i61++) {
                                cv0 cv0Var5 = (cv0) arrayList11.get(i61);
                                if (cv0Var5.whjgU == 1970628964) {
                                    xi0 xi0Var11 = cv0Var5.ezDzCv6;
                                    xi0Var11.JDp16(8);
                                    byte[] bArr6 = this.pCMOplmOO;
                                    xi0Var11.j8bBm6Bc(bArr6, 0, 16);
                                    if (Arrays.equals(bArr6, DeqBrqJkz)) {
                                        AAWjF6fH(xi0Var11, 16, mhGUy9wy5);
                                    }
                                }
                            }
                        }
                    } else {
                        arrayList2 = arrayList10;
                        i4 = size3;
                        arrayList3 = arrayList5;
                        i5 = i36;
                    }
                    i36 = i5 + 1;
                    arrayList10 = arrayList2;
                    size3 = i4;
                    arrayList5 = arrayList3;
                }
                g02 ETXmI2 = ETXmI(arrayList5);
                if (ETXmI2 != null) {
                    int size6 = sparseArray.size();
                    for (int i62 = 0; i62 < size6; i62++) {
                        vpUzqgda vpuzqgda3 = (vpUzqgda) sparseArray.valueAt(i62);
                        VlUIBYft vlUIBYft5 = vpuzqgda3.ul9uLJUM.f6rOkeW;
                        xaGQjB xagqjb7 = vpuzqgda3.whjgU.f6rOkeW;
                        String str4 = to0.f6rOkeW;
                        int i63 = xagqjb7.f6rOkeW;
                        TqOssQTz[] tqOssQTzArr2 = vlUIBYft5.LyrUgTu;
                        TqOssQTz tqOssQTz2 = tqOssQTzArr2 == null ? null : tqOssQTzArr2[i63];
                        g02 f6rOkeW3 = ETXmI2.f6rOkeW(tqOssQTz2 != null ? tqOssQTz2.whjgU : null);
                        i42 i42Var2 = vpuzqgda3.yzolvGg;
                        i42Var2.getClass();
                        f32 f32Var2 = new f32(i42Var2);
                        f32Var2.qLct9R1Ik = f6rOkeW3;
                        i42 i42Var3 = new i42(f32Var2);
                        if (vpuzqgda3.ETXmI != null) {
                            vpuzqgda3.ETXmI = i42Var3;
                        } else {
                            vpuzqgda3.f6rOkeW.l844Z(i42Var3);
                        }
                    }
                }
                if (this.kYyJL6z != -9223372036854775807L) {
                    int size7 = sparseArray.size();
                    for (int i64 = 0; i64 < size7; i64++) {
                        vpUzqgda vpuzqgda4 = (vpUzqgda) sparseArray.valueAt(i64);
                        long j11 = this.kYyJL6z;
                        int i65 = vpuzqgda4.UgSSdblux;
                        while (true) {
                            MhGUy9wy mhGUy9wy6 = vpuzqgda4.whjgU;
                            if (i65 < mhGUy9wy6.l844Z && mhGUy9wy6.ADIKda[i65] <= j11) {
                                if (mhGUy9wy6.AAWjF6fH[i65]) {
                                    vpuzqgda4.ADIKda = i65;
                                }
                                i65++;
                            }
                        }
                    }
                    this.kYyJL6z = -9223372036854775807L;
                }
            } else if (!arrayDeque.isEmpty()) {
                ((tu0) arrayDeque.peek()).l844Z.add(tu0Var);
            }
        }
    }

    public final void yzolvGg(q9tsaq q9tsaqVar, Bds4du bds4du) {
        this.lfEweIeJ.EdgpIq(q9tsaqVar);
        this.IexGxNR = true;
        bds4du.ADIKda = this.HyZdy;
        f6rOkeW();
    }
}
