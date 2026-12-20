package defpackage;

import android.util.LongSparseArray;
import android.util.SparseArray;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.Token;

/* loaded from: classes2.dex */
public final class ATyKvngka implements A0HM74MYr {
    public static final UUID Jtx7w0m;
    public static final byte[] K54fJgGL;
    public static final byte[] fOimT;
    public static final Map rhcemTaC;
    public static final byte[] vMWSEP5G;
    public static final byte[] y5Wb1RRUB = {49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};
    public long A05T2PMh;
    public final xi0 AAWjF6fH;
    public long ABtCvv;
    public final xi0 ADIKda;
    public int BeCsUfuE;
    public int CaRhJh1;
    public long DeqBrqJkz;
    public final xi0 ETXmI;
    public int EdgpIq;
    public final RqQtPn HFMOOd6dn;
    public long HyZdy;
    public eDfWaj ICM9sxe;
    public long IexGxNR;
    public byte IlzY9q;
    public final SparseArray JDp16;
    public boolean JYycKj;
    public int Je7HgT;
    public final xi0 K9OlLG;
    public long LjzdkTaiR;
    public final xi0 LyrUgTu;
    public int M2b6zB;
    public boolean NypfFTf;
    public long Nz1TwXGk;
    public long O6GpiiET;
    public boolean OR3ZV9Ue;
    public final xi0 QVd7WzeM;
    public int QsFrG;
    public boolean RJNeFuOXC;
    public final boolean UgSSdblux;
    public boolean UhKhm3qDn;
    public int VIhQS3;
    public final xi0 VqSO4Lt;
    public int WfEYtijf;
    public int YjE2wtb2;
    public boolean bZnQgG;
    public NRj9U efpUr;
    public final LongSparseArray ezDzCv6;
    public final k4sb4Rv f6rOkeW;
    public int j8bBm6Bc;
    public boolean jFnKp;
    public boolean kYyJL6z;
    public int krCyMP;
    public final boolean l844Z;
    public long lfEweIeJ;
    public int nATouEU;
    public int[] nRQYckxJL;
    public w7EZde nccOKIk2y;
    public long nxY6Wnl;
    public boolean oi1me3gJ;
    public final xi0 pCMOplmOO;
    public ByteBuffer qLct9R1Ik;
    public boolean rDKpR1;
    public long rGxYDgGQl;
    public int rinpGNjq6;
    public long rj2oTU;
    public long tGbU5au;
    public final onoHKt04 tbvUv;
    public boolean u7AVZt5;
    public long udFZ2CUi;
    public final boolean ul9uLJUM;
    public long v1apS;
    public int vm8bbaTX;
    public boolean vnhhF08tq;
    public long w1oFEcp8;
    public long wDcZsq;
    public boolean wG8XtF;
    public final xi0 wZgCypW;
    public final SparseArray whjgU;
    public final xi0 yzolvGg;

    static {
        String str = to0.f6rOkeW;
        vMWSEP5G = "Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text".getBytes(StandardCharsets.UTF_8);
        K54fJgGL = new byte[]{68, 105, 97, 108, 111, 103, 117, 101, 58, 32, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44};
        fOimT = new byte[]{87, 69, 66, 86, 84, 84, 10, 10, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 10};
        Jtx7w0m = new UUID(72057594037932032L, -9223371306706625679L);
        HashMap hashMap = new HashMap();
        cJndfciT.v1apS(0, hashMap, "htc_video_rotA-000", 90, "htc_video_rotA-090");
        cJndfciT.v1apS(Context.VERSION_1_8, hashMap, "htc_video_rotA-180", 270, "htc_video_rotA-270");
        rhcemTaC = Collections.unmodifiableMap(hashMap);
    }

    public ATyKvngka(onoHKt04 onohkt04, int i, RqQtPn rqQtPn) {
        this.rGxYDgGQl = -1L;
        this.O6GpiiET = -9223372036854775807L;
        this.v1apS = -9223372036854775807L;
        this.LjzdkTaiR = -9223372036854775807L;
        this.lfEweIeJ = -9223372036854775807L;
        this.j8bBm6Bc = -1;
        this.Nz1TwXGk = -1L;
        this.IexGxNR = -1L;
        this.BeCsUfuE = -1;
        this.HyZdy = -1L;
        this.DeqBrqJkz = -1L;
        this.nxY6Wnl = -1L;
        this.udFZ2CUi = -1L;
        this.w1oFEcp8 = -9223372036854775807L;
        this.tbvUv = onohkt04;
        onohkt04.ul9uLJUM = new UI_uv0(23, this);
        this.HFMOOd6dn = rqQtPn;
        this.JDp16 = new SparseArray();
        this.ul9uLJUM = true;
        this.UgSSdblux = (i & 2) == 0;
        this.l844Z = true;
        this.f6rOkeW = new k4sb4Rv();
        this.ezDzCv6 = new LongSparseArray();
        this.whjgU = new SparseArray();
        this.AAWjF6fH = new xi0(4);
        this.QVd7WzeM = new xi0(ByteBuffer.allocate(4).putInt(-1).array());
        this.ETXmI = new xi0(4);
        this.pCMOplmOO = new xi0(Timeline_vOY1MgJ.wZgCypW);
        this.ADIKda = new xi0(4);
        this.yzolvGg = new xi0();
        this.LyrUgTu = new xi0();
        this.wZgCypW = new xi0(8);
        this.K9OlLG = new xi0();
        this.VqSO4Lt = new xi0();
        this.nRQYckxJL = new int[1];
        this.u7AVZt5 = true;
    }

    public static byte[] rj2oTU(long j, long j2, String str) {
        PoseTrack_ATPsxy9L.IexGxNR(j != -9223372036854775807L);
        Locale locale = Locale.US;
        int i = (int) (j / 3600000000L);
        Integer valueOf = Integer.valueOf(i);
        long j3 = j - (i * 3600000000L);
        int i2 = (int) (j3 / 60000000);
        Integer valueOf2 = Integer.valueOf(i2);
        long j4 = j3 - (i2 * 60000000);
        int i3 = (int) (j4 / 1000000);
        String format = String.format(locale, str, valueOf, valueOf2, Integer.valueOf(i3), Integer.valueOf((int) ((j4 - (i3 * 1000000)) / j2)));
        String str2 = to0.f6rOkeW;
        return format.getBytes(StandardCharsets.UTF_8);
    }

    public final void AAWjF6fH(int i, long j) {
        boolean Ads_z;
        if (i == 136) {
            Ads_z = j == 1;
            ETXmI(i);
            this.efpUr.QsFrG = Ads_z;
            return;
        }
        if (i == 137) {
            QVd7WzeM(i);
            this.nccOKIk2y.l844Z = j;
            return;
        }
        if (i == 145) {
            QVd7WzeM(i);
            this.nccOKIk2y.whjgU = j;
            return;
        }
        if (i == 146) {
            QVd7WzeM(i);
            this.nccOKIk2y.ezDzCv6 = j;
            return;
        }
        if (i == 240) {
            if (this.wG8XtF) {
                return;
            }
            yzolvGg(i);
            if (this.IexGxNR == -1) {
                this.IexGxNR = j;
                return;
            }
            return;
        }
        if (i == 241) {
            if (this.wG8XtF) {
                return;
            }
            yzolvGg(i);
            if (this.Nz1TwXGk == -1) {
                this.Nz1TwXGk = j;
                return;
            }
            return;
        }
        if (i == 20529) {
            if (j == 0) {
                return;
            }
            StringBuilder sb = new StringBuilder(String.valueOf(j).length() + 35);
            sb.append("ContentEncodingOrder ");
            sb.append(j);
            sb.append(" not supported");
            throw y.f6rOkeW(null, sb.toString());
        }
        if (i == 20530) {
            if (j == 1) {
                return;
            }
            StringBuilder sb2 = new StringBuilder(String.valueOf(j).length() + 35);
            sb2.append("ContentEncodingScope ");
            sb2.append(j);
            sb2.append(" not supported");
            throw y.f6rOkeW(null, sb2.toString());
        }
        if (i == 29636) {
            QVd7WzeM(i);
            this.nccOKIk2y.f6rOkeW = j;
            return;
        }
        if (i == 29637) {
            ETXmI(i);
            this.efpUr.l844Z = j;
            return;
        }
        switch (i) {
            case Token.RESERVED /* 131 */:
                int i2 = (int) j;
                if (i2 == 1) {
                    ETXmI(i);
                    this.efpUr.UgSSdblux = 2;
                    return;
                }
                if (i2 == 2) {
                    ETXmI(i);
                    this.efpUr.UgSSdblux = 1;
                    return;
                } else if (i2 == 17) {
                    ETXmI(i);
                    this.efpUr.UgSSdblux = 3;
                    return;
                } else if (i2 != 33) {
                    ETXmI(i);
                    this.efpUr.UgSSdblux = -1;
                    return;
                } else {
                    ETXmI(i);
                    this.efpUr.UgSSdblux = 5;
                    return;
                }
            case Token.XMLEND /* 152 */:
                Ads_z = j == 1;
                QVd7WzeM(i);
                this.nccOKIk2y.ul9uLJUM = Ads_z;
                return;
            case Token.GET /* 155 */:
                this.A05T2PMh = f6rOkeW(j);
                return;
            case Token.SETCONST /* 159 */:
                ETXmI(i);
                this.efpUr.udFZ2CUi = (int) j;
                return;
            case 176:
                ETXmI(i);
                this.efpUr.wZgCypW = (int) j;
                return;
            case 179:
                if (this.wG8XtF) {
                    return;
                }
                yzolvGg(i);
                this.lfEweIeJ = f6rOkeW(j);
                return;
            case 186:
                ETXmI(i);
                this.efpUr.K9OlLG = (int) j;
                return;
            case 215:
                ETXmI(i);
                this.efpUr.ul9uLJUM = (int) j;
                return;
            case 231:
                this.w1oFEcp8 = f6rOkeW(j);
                return;
            case 238:
                this.rinpGNjq6 = (int) j;
                return;
            case 247:
                if (this.wG8XtF) {
                    return;
                }
                yzolvGg(i);
                this.j8bBm6Bc = (int) j;
                return;
            case 251:
                this.oi1me3gJ = true;
                return;
            case 16871:
                ETXmI(i);
                this.efpUr.ADIKda = (int) j;
                return;
            case 16980:
                if (j == 3) {
                    return;
                }
                StringBuilder sb3 = new StringBuilder(String.valueOf(j).length() + 30);
                sb3.append("ContentCompAlgo ");
                sb3.append(j);
                sb3.append(" not supported");
                throw y.f6rOkeW(null, sb3.toString());
            case 17029:
                if (j < 1 || j > 2) {
                    throw y.f6rOkeW(null, v9PYFr2V.wZgCypW(new StringBuilder(String.valueOf(j).length() + 33), "DocTypeReadVersion ", j, " not supported"));
                }
                return;
            case 17143:
                if (j == 1) {
                    return;
                }
                StringBuilder sb4 = new StringBuilder(String.valueOf(j).length() + 30);
                sb4.append("EBMLReadVersion ");
                sb4.append(j);
                sb4.append(" not supported");
                throw y.f6rOkeW(null, sb4.toString());
            case 18401:
                if (j != 5) {
                    throw y.f6rOkeW(null, v9PYFr2V.wZgCypW(new StringBuilder(String.valueOf(j).length() + 29), "ContentEncAlgo ", j, " not supported"));
                }
                return;
            case 18408:
                if (j != 1) {
                    throw y.f6rOkeW(null, v9PYFr2V.wZgCypW(new StringBuilder(String.valueOf(j).length() + 36), "AESSettingsCipherMode ", j, " not supported"));
                }
                return;
            case 21420:
                this.wDcZsq = j + this.rGxYDgGQl;
                return;
            case 21432:
                int i3 = (int) j;
                ETXmI(i);
                if (i3 == 0) {
                    this.efpUr.nccOKIk2y = 0;
                    return;
                }
                if (i3 == 1) {
                    this.efpUr.nccOKIk2y = 2;
                    return;
                } else if (i3 == 3) {
                    this.efpUr.nccOKIk2y = 1;
                    return;
                } else {
                    if (i3 != 15) {
                        return;
                    }
                    this.efpUr.nccOKIk2y = 3;
                    return;
                }
            case 21680:
                ETXmI(i);
                this.efpUr.qLct9R1Ik = (int) j;
                return;
            case 21682:
                ETXmI(i);
                this.efpUr.rGxYDgGQl = (int) j;
                return;
            case 21690:
                ETXmI(i);
                this.efpUr.rj2oTU = (int) j;
                return;
            case 21930:
                Ads_z = j == 1;
                ETXmI(i);
                this.efpUr.vm8bbaTX = Ads_z;
                return;
            case 21938:
                ETXmI(i);
                this.efpUr.VqSO4Lt = (int) j;
                return;
            case 21998:
                ETXmI(i);
                this.efpUr.pCMOplmOO = (int) j;
                return;
            case 22186:
                ETXmI(i);
                this.efpUr.EdgpIq = j;
                return;
            case 22203:
                ETXmI(i);
                this.efpUr.ABtCvv = j;
                return;
            case 25188:
                ETXmI(i);
                this.efpUr.NypfFTf = (int) j;
                return;
            case 30114:
                this.tGbU5au = j;
                return;
            case 30321:
                int i4 = (int) j;
                ETXmI(i);
                if (i4 == 0) {
                    this.efpUr.O6GpiiET = 0;
                    return;
                }
                if (i4 == 1) {
                    this.efpUr.O6GpiiET = 1;
                    return;
                } else if (i4 == 2) {
                    this.efpUr.O6GpiiET = 2;
                    return;
                } else {
                    if (i4 != 3) {
                        return;
                    }
                    this.efpUr.O6GpiiET = 3;
                    return;
                }
            case 2352003:
                ETXmI(i);
                this.efpUr.HFMOOd6dn = (int) j;
                return;
            case 2807729:
                this.O6GpiiET = j;
                return;
            default:
                switch (i) {
                    case 21945:
                        int i5 = (int) j;
                        ETXmI(i);
                        if (i5 == 1) {
                            this.efpUr.YjE2wtb2 = 2;
                            return;
                        } else {
                            if (i5 != 2) {
                                return;
                            }
                            this.efpUr.YjE2wtb2 = 1;
                            return;
                        }
                    case 21946:
                        ETXmI(i);
                        int ezDzCv6 = ak1.ezDzCv6((int) j);
                        if (ezDzCv6 != -1) {
                            this.efpUr.wG8XtF = ezDzCv6;
                            return;
                        }
                        return;
                    case 21947:
                        ETXmI(i);
                        int whjgU = ak1.whjgU((int) j);
                        if (whjgU != -1) {
                            this.efpUr.efpUr = whjgU;
                            return;
                        }
                        return;
                    case 21948:
                        ETXmI(i);
                        this.efpUr.wDcZsq = (int) j;
                        return;
                    case 21949:
                        ETXmI(i);
                        this.efpUr.JDp16 = (int) j;
                        return;
                    default:
                        return;
                }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:59:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r31v4 */
    /* JADX WARN: Type inference failed for: r31v8 */
    /* JADX WARN: Type inference failed for: r31v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void ADIKda(NRj9U nRj9U) {
        long j;
        boolean Ads_z;
        long j2;
        int i;
        int i2;
        long j3;
        long j4;
        long j5;
        ?? r31;
        KQeVqO ezDzCv6;
        long j6 = 0;
        boolean z2 = false;
        if (!nRj9U.Je7HgT) {
            LongSparseArray longSparseArray = this.ezDzCv6;
            if (longSparseArray.size() != 0) {
                ArrayList arrayList = new ArrayList(longSparseArray.size());
                for (int i3 = 0; i3 < longSparseArray.size(); i3++) {
                    w7EZde w7ezde = (w7EZde) longSparseArray.valueAt(i3);
                    long j7 = w7ezde.l844Z;
                    if (j7 == 0 || j7 == nRj9U.l844Z) {
                        long j8 = w7ezde.whjgU;
                        String str = to0.f6rOkeW;
                        if (j8 != -9223372036854775807L && j8 != Long.MIN_VALUE) {
                            j8 /= 1000000;
                        }
                        long j9 = j8;
                        long j10 = w7ezde.ezDzCv6;
                        if (j10 != -9223372036854775807L && j10 != Long.MIN_VALUE) {
                            j10 /= 1000000;
                        }
                        arrayList.add(new EzFBPg6OV(j9, j10, w7ezde.ul9uLJUM, w7ezde.UgSSdblux != null ? new j52(w7ezde.HFMOOd6dn, w7ezde.UgSSdblux) : null));
                    }
                }
                if (!arrayList.isEmpty()) {
                    i42 i42Var = nRj9U.oi1me3gJ;
                    i42Var.getClass();
                    f32 f32Var = new f32(i42Var);
                    KQeVqO kQeVqO = i42Var.ETXmI;
                    f32Var.QVd7WzeM = kQeVqO != null ? kQeVqO.ezDzCv6((b0RV0Gzu[]) arrayList.toArray(new MetAxW[0])) : new KQeVqO(arrayList);
                    nRj9U.oi1me3gJ = new i42(f32Var);
                    nRj9U.Je7HgT = true;
                }
            }
        }
        long j11 = this.LjzdkTaiR;
        long j12 = this.rGxYDgGQl;
        long j13 = this.rj2oTU;
        if (nRj9U.UgSSdblux != 2) {
            return;
        }
        List list = (List) this.JDp16.get(nRj9U.ul9uLJUM);
        if (nRj9U.nRQYckxJL || list == null || list.isEmpty()) {
            return;
        }
        if (list.isEmpty()) {
            j = -9223372036854775807L;
            Ads_z = false;
        } else {
            int min = Math.min(list.size(), 20);
            double d = 0.0d;
            j = -9223372036854775807L;
            int i4 = 0;
            int i5 = -1;
            while (true) {
                if (i4 >= min) {
                    Ads_z = z2;
                    break;
                }
                long j14 = j6;
                K7gFBo k7gFBo = (K7gFBo) list.get(i4);
                boolean z3 = z2;
                long j15 = j11;
                long j16 = k7gFBo.ADIKda;
                Ads_z = z3;
                long j17 = k7gFBo.QVd7WzeM;
                long j18 = j12;
                long j19 = k7gFBo.AAWjF6fH;
                if (j16 > 10000000) {
                    break;
                }
                int i6 = i4 + 1;
                if (i4 < list.size() - 1) {
                    K7gFBo k7gFBo2 = (K7gFBo) list.get(i6);
                    i = min;
                    i2 = i4;
                    j3 = k7gFBo2.AAWjF6fH + k7gFBo2.QVd7WzeM;
                    j4 = j19 + j17;
                    j5 = k7gFBo2.ADIKda - j16;
                } else {
                    i = min;
                    i2 = i4;
                    j3 = j18 + j13;
                    j4 = j19 + j17;
                    j5 = j15 - j16;
                }
                long j20 = j3 - j4;
                if (j5 > j14) {
                    double d2 = j20 / j5;
                    if (d2 > d) {
                        d = d2;
                        i5 = i2;
                    }
                }
                z2 = Ads_z ? 1 : 0;
                i4 = i6;
                min = i;
                j6 = j14;
                j11 = j15;
                j12 = j18;
            }
            if (i5 != -1) {
                j2 = ((K7gFBo) list.get(i5)).ADIKda;
                r31 = Ads_z;
                if (j2 == j) {
                    i42 i42Var2 = nRj9U.oi1me3gJ;
                    i42Var2.getClass();
                    KQeVqO kQeVqO2 = i42Var2.ETXmI;
                    DZeSLU5 dZeSLU5 = new DZeSLU5(j2);
                    if (kQeVqO2 == null) {
                        b0RV0Gzu[] b0rv0gzuArr = new b0RV0Gzu[1];
                        b0rv0gzuArr[r31] = dZeSLU5;
                        ezDzCv6 = new KQeVqO(b0rv0gzuArr);
                    } else {
                        b0RV0Gzu[] b0rv0gzuArr2 = new b0RV0Gzu[1];
                        b0rv0gzuArr2[r31] = dZeSLU5;
                        ezDzCv6 = kQeVqO2.ezDzCv6(b0rv0gzuArr2);
                    }
                    i42 i42Var3 = nRj9U.oi1me3gJ;
                    i42Var3.getClass();
                    f32 f32Var2 = new f32(i42Var3);
                    f32Var2.QVd7WzeM = ezDzCv6;
                    nRj9U.oi1me3gJ = new i42(f32Var2);
                    nRj9U.nRQYckxJL = true;
                    return;
                }
                return;
            }
        }
        j2 = j;
        r31 = Ads_z;
        if (j2 == j) {
        }
    }

    public final void ETXmI(int i) {
        if (this.efpUr != null) {
            return;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 32);
        sb.append("Element ");
        sb.append(i);
        sb.append(" must be in a TrackEntry");
        throw y.f6rOkeW(null, sb.toString());
    }

    /* JADX WARN: Code restructure failed: missing block: B:272:0x090b, code lost:
    
        throw defpackage.y.f6rOkeW(null, "EBML lacing sample size out Ads_of range.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:404:0x04b5, code lost:
    
        r8 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:415:0x0553, code lost:
    
        if (r7 == 1) goto L343;
     */
    /* JADX WARN: Code restructure failed: missing block: B:587:0x02b0, code lost:
    
        if (r5.equals("A_OPUS") != false) goto L270;
     */
    /* JADX WARN: Code restructure failed: missing block: B:588:0x03fc, code lost:
    
        r3.f6rOkeW(r3.ul9uLJUM);
        r3.rinpGNjq6 = r4.ICM9sxe.l844Z(r3.ul9uLJUM, r3.UgSSdblux);
        r7.put(r3.ul9uLJUM, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:590:0x02ba, code lost:
    
        if (r5.equals("A_FLAC") != false) goto L270;
     */
    /* JADX WARN: Code restructure failed: missing block: B:592:0x02c4, code lost:
    
        if (r5.equals("A_EAC3") != false) goto L270;
     */
    /* JADX WARN: Code restructure failed: missing block: B:594:0x02ce, code lost:
    
        if (r5.equals("A_ALAC") != false) goto L270;
     */
    /* JADX WARN: Code restructure failed: missing block: B:596:0x02d8, code lost:
    
        if (r5.equals("V_MPEG2") != false) goto L270;
     */
    /* JADX WARN: Code restructure failed: missing block: B:598:0x02e2, code lost:
    
        if (r5.equals("S_TEXT/UTF8") != false) goto L270;
     */
    /* JADX WARN: Code restructure failed: missing block: B:600:0x02ec, code lost:
    
        if (r5.equals("S_TEXT/WEBVTT") != false) goto L270;
     */
    /* JADX WARN: Code restructure failed: missing block: B:602:0x02f6, code lost:
    
        if (r5.equals("V_MPEGH/ISO/HEVC") != false) goto L270;
     */
    /* JADX WARN: Code restructure failed: missing block: B:604:0x0300, code lost:
    
        if (r5.equals("S_TEXT/SSA") != false) goto L270;
     */
    /* JADX WARN: Code restructure failed: missing block: B:606:0x030a, code lost:
    
        if (r5.equals("S_TEXT/ASS") != false) goto L270;
     */
    /* JADX WARN: Code restructure failed: missing block: B:608:0x0314, code lost:
    
        if (r5.equals("A_PCM/INT/LIT") != false) goto L270;
     */
    /* JADX WARN: Code restructure failed: missing block: B:610:0x031e, code lost:
    
        if (r5.equals("A_PCM/INT/BIG") != false) goto L270;
     */
    /* JADX WARN: Code restructure failed: missing block: B:612:0x0328, code lost:
    
        if (r5.equals("A_PCM/FLOAT/IEEE") != false) goto L270;
     */
    /* JADX WARN: Code restructure failed: missing block: B:614:0x0332, code lost:
    
        if (r5.equals("A_DTS/EXPRESS") != false) goto L270;
     */
    /* JADX WARN: Code restructure failed: missing block: B:616:0x033c, code lost:
    
        if (r5.equals("V_THEORA") != false) goto L270;
     */
    /* JADX WARN: Code restructure failed: missing block: B:618:0x0346, code lost:
    
        if (r5.equals("S_HDMV/PGS") != false) goto L270;
     */
    /* JADX WARN: Code restructure failed: missing block: B:620:0x0350, code lost:
    
        if (r5.equals("V_VP9") != false) goto L270;
     */
    /* JADX WARN: Code restructure failed: missing block: B:622:0x035a, code lost:
    
        if (r5.equals("V_VP8") != false) goto L270;
     */
    /* JADX WARN: Code restructure failed: missing block: B:624:0x0364, code lost:
    
        if (r5.equals("V_AV1") != false) goto L270;
     */
    /* JADX WARN: Code restructure failed: missing block: B:626:0x036e, code lost:
    
        if (r5.equals("A_DTS") != false) goto L270;
     */
    /* JADX WARN: Code restructure failed: missing block: B:628:0x0378, code lost:
    
        if (r5.equals("A_AC3") != false) goto L270;
     */
    /* JADX WARN: Code restructure failed: missing block: B:630:0x0382, code lost:
    
        if (r5.equals("A_AAC") != false) goto L270;
     */
    /* JADX WARN: Code restructure failed: missing block: B:632:0x038c, code lost:
    
        if (r5.equals("A_DTS/LOSSLESS") != false) goto L270;
     */
    /* JADX WARN: Code restructure failed: missing block: B:634:0x0396, code lost:
    
        if (r5.equals("S_VOBSUB") != false) goto L270;
     */
    /* JADX WARN: Code restructure failed: missing block: B:636:0x03a0, code lost:
    
        if (r5.equals("V_MPEG4/ISO/AVC") != false) goto L270;
     */
    /* JADX WARN: Code restructure failed: missing block: B:638:0x03a9, code lost:
    
        if (r5.equals("V_MPEG4/ISO/ASP") != false) goto L270;
     */
    /* JADX WARN: Code restructure failed: missing block: B:640:0x03b2, code lost:
    
        if (r5.equals("S_DVBSUB") != false) goto L270;
     */
    /* JADX WARN: Code restructure failed: missing block: B:642:0x03bb, code lost:
    
        if (r5.equals("V_MS/VFW/FOURCC") != false) goto L270;
     */
    /* JADX WARN: Code restructure failed: missing block: B:644:0x03c4, code lost:
    
        if (r5.equals("A_MPEG/L3") != false) goto L270;
     */
    /* JADX WARN: Code restructure failed: missing block: B:646:0x03cd, code lost:
    
        if (r5.equals("A_MPEG/L2") != false) goto L270;
     */
    /* JADX WARN: Code restructure failed: missing block: B:648:0x03d6, code lost:
    
        if (r5.equals("A_VORBIS") != false) goto L270;
     */
    /* JADX WARN: Code restructure failed: missing block: B:650:0x03df, code lost:
    
        if (r5.equals("A_TRUEHD") != false) goto L270;
     */
    /* JADX WARN: Code restructure failed: missing block: B:652:0x03e8, code lost:
    
        if (r5.equals("A_MS/ACM") != false) goto L270;
     */
    /* JADX WARN: Code restructure failed: missing block: B:654:0x03f1, code lost:
    
        if (r5.equals("V_MPEG4/ISO/SP") != false) goto L270;
     */
    /* JADX WARN: Code restructure failed: missing block: B:656:0x03fa, code lost:
    
        if (r5.equals("V_MPEG4/ISO/AP") != false) goto L270;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x064f, code lost:
    
        r8 = r3;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value Ads_of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" Net_is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0c2c  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0c9c A[LOOP:0: B:2:0x0009->B:96:0x0c9c, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0c77 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r3v147 */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v71 */
    /* JADX WARN: Type inference failed for: r3v74 */
    @Override // defpackage.A0HM74MYr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int HFMOOd6dn(wxsYeFdA7 wxsyefda7, Bds4du bds4du) {
        String str;
        boolean Ads_z;
        boolean z2;
        String str2;
        boolean z3;
        boolean Ads_z4;
        ?? r3;
        String str3;
        onoHKt04 onohkt04;
        int i;
        long j;
        int i2;
        int i3;
        int i4;
        int i5;
        long j2;
        int i6;
        int i7;
        int Ads_i8;
        int UI_i9;
        int i10;
        long j3;
        int i11;
        char c;
        int i12;
        String str4;
        int i13;
        int i14;
        int i15 = 0;
        this.UhKhm3qDn = false;
        while (!this.UhKhm3qDn) {
            onoHKt04 onohkt042 = this.tbvUv;
            k4sb4Rv k4sb4rv = onohkt042.ezDzCv6;
            onohkt042.ul9uLJUM.getClass();
            while (true) {
                ArrayDeque arrayDeque = onohkt042.whjgU;
                GEFKDsIjt gEFKDsIjt = (GEFKDsIjt) arrayDeque.peek();
                int i16 = 8;
                RuntimeException runtimeException = null;
                if (gEFKDsIjt == null) {
                    str = "V_VP9";
                } else if (wxsyefda7.K9OlLG() >= gEFKDsIjt.whjgU) {
                    UI_uv0 uv0Var = onohkt042.ul9uLJUM;
                    int i17 = ((GEFKDsIjt) arrayDeque.pop()).f6rOkeW;
                    ATyKvngka aTyKvngka = (ATyKvngka) uv0Var.AAWjF6fH;
                    SparseArray sparseArray = aTyKvngka.JDp16;
                    SparseArray sparseArray2 = aTyKvngka.whjgU;
                    aTyKvngka.ICM9sxe.getClass();
                    if (i17 == 128) {
                        w7EZde w7ezde = aTyKvngka.nccOKIk2y;
                        w7ezde.getClass();
                        if (w7ezde.UgSSdblux == null && (str4 = w7ezde.pCMOplmOO) != null) {
                            w7ezde.UgSSdblux = str4;
                            String str5 = w7ezde.ADIKda;
                            if (str5 != null) {
                                w7ezde.HFMOOd6dn = str5;
                            }
                        }
                    } else if (i17 != 160) {
                        if (i17 == 174) {
                            NRj9U nRj9U = aTyKvngka.efpUr;
                            nRj9U.getClass();
                            String str6 = nRj9U.ezDzCv6;
                            if (str6 == null) {
                                throw y.f6rOkeW(null, "CodecId Net_is missing in TrackEntry element");
                            }
                            switch (str6.hashCode()) {
                                case -2095576542:
                                    break;
                                case -2095575984:
                                    break;
                                case -1985379776:
                                    break;
                                case -1784763192:
                                    break;
                                case -1730367663:
                                    break;
                                case -1482641358:
                                    break;
                                case -1482641357:
                                    break;
                                case -1373388978:
                                    break;
                                case -933872740:
                                    break;
                                case -538363189:
                                    break;
                                case -538363109:
                                    break;
                                case -425012669:
                                    break;
                                case -356037306:
                                    break;
                                case 62923557:
                                    break;
                                case 62923603:
                                    break;
                                case 62927045:
                                    break;
                                case 82318131:
                                    break;
                                case 82338133:
                                    break;
                                case 82338134:
                                    break;
                                case 99146302:
                                    break;
                                case 444813526:
                                    break;
                                case 542569478:
                                    break;
                                case 635596514:
                                    break;
                                case 725948237:
                                    break;
                                case 725957860:
                                    break;
                                case 738597099:
                                    break;
                                case 738614379:
                                    break;
                                case 855502857:
                                    break;
                                case 1045209816:
                                    break;
                                case 1422270023:
                                    break;
                                case 1809237540:
                                    break;
                                case 1950640843:
                                    break;
                                case 1950749482:
                                    break;
                                case 1950789798:
                                    break;
                                case 1951062397:
                                    break;
                            }
                            aTyKvngka.efpUr = null;
                        } else if (i17 == 17849) {
                            for (int i18 = 0; i18 < sparseArray2.size(); i18++) {
                                aTyKvngka.ADIKda((NRj9U) sparseArray2.valueAt(i18));
                            }
                        } else {
                            if (i17 == 19899) {
                                int i19 = aTyKvngka.YjE2wtb2;
                                if (i19 != -1) {
                                    long j4 = aTyKvngka.wDcZsq;
                                    if (j4 != -1) {
                                        if (i19 == 475249515) {
                                            aTyKvngka.HyZdy = j4;
                                        } else if (i19 == 374648427) {
                                            aTyKvngka.nxY6Wnl = j4;
                                        }
                                    }
                                }
                                throw y.f6rOkeW(null, "Mandatory element SeekID or SeekPosition not found");
                            }
                            if (i17 == 25152) {
                                aTyKvngka.ETXmI(i17);
                                NRj9U nRj9U2 = aTyKvngka.efpUr;
                                if (nRj9U2.AAWjF6fH) {
                                    tBANy tbany = nRj9U2.ETXmI;
                                    if (tbany == null) {
                                        throw y.f6rOkeW(null, "Encrypted Track found but ContentEncKeyID was not found");
                                    }
                                    nRj9U2.LyrUgTu = new g02(null, true, new DataModel_qz1(mt0.f6rOkeW, "video/webm", tbany.whjgU));
                                }
                            } else if (i17 == 28032) {
                                aTyKvngka.ETXmI(i17);
                                NRj9U nRj9U3 = aTyKvngka.efpUr;
                                if (nRj9U3.AAWjF6fH && nRj9U3.QVd7WzeM != null) {
                                    throw y.f6rOkeW(null, "Combining encryption and compression Net_is not supported");
                                }
                            } else if (i17 == 357149030) {
                                if (aTyKvngka.O6GpiiET == -9223372036854775807L) {
                                    aTyKvngka.O6GpiiET = 1000000L;
                                }
                                long j5 = aTyKvngka.v1apS;
                                if (j5 != -9223372036854775807L) {
                                    aTyKvngka.LjzdkTaiR = aTyKvngka.f6rOkeW(j5);
                                }
                            } else if (i17 == 374648427) {
                                if (sparseArray2.size() == 0) {
                                    throw y.f6rOkeW(null, "No valid tracks were found");
                                }
                                boolean z5 = !aTyKvngka.ul9uLJUM || aTyKvngka.HyZdy == -1 || aTyKvngka.wG8XtF;
                                int i20 = -1;
                                int DataModel_i21 = -1;
                                int i22 = -1;
                                int i23 = -1;
                                for (int i24 = 0; i24 < sparseArray2.size(); i24++) {
                                    NRj9U nRj9U4 = (NRj9U) sparseArray2.valueAt(i24);
                                    int i25 = nRj9U4.UgSSdblux;
                                    if (i25 == 2) {
                                        if (nRj9U4.QsFrG) {
                                            i20 = nRj9U4.ul9uLJUM;
                                        }
                                        if (DataModel_i21 == -1) {
                                            DataModel_i21 = nRj9U4.ul9uLJUM;
                                        }
                                    } else if (i25 == 1) {
                                        if (nRj9U4.QsFrG) {
                                            i22 = nRj9U4.ul9uLJUM;
                                        }
                                        if (i23 == -1) {
                                            i23 = nRj9U4.ul9uLJUM;
                                        }
                                    }
                                    if (z5 && !nRj9U4.VIhQS3) {
                                        aTyKvngka.ADIKda(nRj9U4);
                                        nRj9U4.rinpGNjq6.getClass();
                                        Y9v3dfF5 y9v3dfF5 = nRj9U4.rinpGNjq6;
                                        i42 i42Var = nRj9U4.oi1me3gJ;
                                        i42Var.getClass();
                                        y9v3dfF5.l844Z(i42Var);
                                    }
                                }
                                if (i20 != -1) {
                                    aTyKvngka.BeCsUfuE = i20;
                                } else if (DataModel_i21 != -1) {
                                    aTyKvngka.BeCsUfuE = DataModel_i21;
                                } else if (i22 != -1) {
                                    aTyKvngka.BeCsUfuE = i22;
                                } else if (i23 != -1) {
                                    aTyKvngka.BeCsUfuE = i23;
                                } else {
                                    aTyKvngka.BeCsUfuE = sparseArray2.size() > 0 ? ((NRj9U) sparseArray2.valueAt(0)).ul9uLJUM : -1;
                                }
                                aTyKvngka.NypfFTf = true;
                                if (z5) {
                                    aTyKvngka.whjgU();
                                }
                            } else if (i17 != 475249515) {
                                if (i17 == 182) {
                                    w7EZde w7ezde2 = aTyKvngka.nccOKIk2y;
                                    w7ezde2.getClass();
                                    long j6 = w7ezde2.f6rOkeW;
                                    if (j6 != 0) {
                                        aTyKvngka.ezDzCv6.put(j6, w7ezde2);
                                    }
                                    aTyKvngka.nccOKIk2y = null;
                                } else if (i17 == 183 && !aTyKvngka.wG8XtF) {
                                    aTyKvngka.yzolvGg(i17);
                                    if (aTyKvngka.lfEweIeJ != -9223372036854775807L && (i14 = aTyKvngka.j8bBm6Bc) != -1 && aTyKvngka.Nz1TwXGk != -1) {
                                        List list = (List) sparseArray.get(i14);
                                        if (list == null) {
                                            list = new ArrayList();
                                            sparseArray.put(aTyKvngka.j8bBm6Bc, list);
                                        }
                                        list.add(new K7gFBo(aTyKvngka.lfEweIeJ, aTyKvngka.rGxYDgGQl + aTyKvngka.Nz1TwXGk, aTyKvngka.IexGxNR));
                                    }
                                }
                            } else if (!aTyKvngka.wG8XtF) {
                                int i26 = 0;
                                while (true) {
                                    if (i26 < sparseArray.size()) {
                                        if (((List) sparseArray.valueAt(i26)).isEmpty()) {
                                            i26++;
                                        } else if (aTyKvngka.LjzdkTaiR != -9223372036854775807L) {
                                            for (int i27 = 0; i27 < sparseArray.size(); i27++) {
                                                Collections.sort((List) sparseArray.valueAt(i27));
                                            }
                                            aTyKvngka.ICM9sxe.EdgpIq(new zxsLG1i(sparseArray, aTyKvngka.LjzdkTaiR, aTyKvngka.BeCsUfuE, aTyKvngka.rGxYDgGQl, aTyKvngka.rj2oTU));
                                        }
                                    }
                                }
                                aTyKvngka.ICM9sxe.EdgpIq(new jv67WtL(aTyKvngka.LjzdkTaiR, 0L));
                                aTyKvngka.wG8XtF = true;
                                aTyKvngka.rDKpR1 = false;
                                for (int i28 = 0; i28 < sparseArray2.size(); i28++) {
                                    NRj9U nRj9U5 = (NRj9U) sparseArray2.valueAt(i28);
                                    if (!nRj9U5.VIhQS3) {
                                        aTyKvngka.ADIKda(nRj9U5);
                                        nRj9U5.rinpGNjq6.getClass();
                                        Y9v3dfF5 y9v3dfF52 = nRj9U5.rinpGNjq6;
                                        i42 i42Var2 = nRj9U5.oi1me3gJ;
                                        i42Var2.getClass();
                                        y9v3dfF52.l844Z(i42Var2);
                                    }
                                }
                                aTyKvngka.whjgU();
                            }
                        }
                    } else if (aTyKvngka.EdgpIq == 2) {
                        NRj9U nRj9U6 = (NRj9U) sparseArray2.get(aTyKvngka.vm8bbaTX);
                        nRj9U6.rinpGNjq6.getClass();
                        if (aTyKvngka.tGbU5au > 0 && "A_OPUS".equals(nRj9U6.ezDzCv6)) {
                            xi0 xi0Var = aTyKvngka.VqSO4Lt;
                            byte[] array = ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(aTyKvngka.tGbU5au).array();
                            xi0Var.nccOKIk2y(array.length, array);
                        }
                        int i29 = 0;
                        for (int i30 = 0; i30 < aTyKvngka.Je7HgT; i30++) {
                            i29 += aTyKvngka.nRQYckxJL[i30];
                        }
                        int i31 = 0;
                        while (i31 < aTyKvngka.Je7HgT) {
                            long j7 = aTyKvngka.ABtCvv + ((nRj9U6.HFMOOd6dn * i31) / 1000);
                            int i32 = aTyKvngka.CaRhJh1;
                            if (i31 == 0) {
                                if (!aTyKvngka.oi1me3gJ) {
                                    i32 |= 1;
                                }
                                i13 = i32;
                                i31 = 0;
                            } else {
                                i13 = i32;
                            }
                            int i33 = aTyKvngka.nRQYckxJL[i31];
                            int i34 = i29 - i33;
                            aTyKvngka.LyrUgTu(nRj9U6, j7, i13, i33, i34);
                            i31++;
                            i29 = i34;
                        }
                        aTyKvngka.EdgpIq = 0;
                    }
                    Ads_z = true;
                } else {
                    str = "V_VP9";
                }
                int i35 = onohkt042.l844Z;
                if (i35 == 0) {
                    int i36 = 0;
                    long ezDzCv6 = k4sb4rv.ezDzCv6(wxsyefda7, true, false, 4);
                    if (ezDzCv6 == -2) {
                        wxsyefda7.QVd7WzeM();
                        while (true) {
                            byte[] bArr = onohkt042.f6rOkeW;
                            wxsyefda7.kYyJL6z(bArr, i36, 4);
                            byte Ads_b = bArr[i36];
                            int i37 = i16;
                            int i38 = 0;
                            while (true) {
                                if (i38 < i37) {
                                    i11 = i38 + 1;
                                    str2 = str;
                                    if ((k4sb4Rv.ul9uLJUM[i38] & Ads_b) == 0) {
                                        i38 = i11;
                                        str = str2;
                                        i37 = 8;
                                    }
                                } else {
                                    str2 = str;
                                    i11 = -1;
                                }
                            }
                            if (i11 == -1 || i11 > 4) {
                                c = 44651;
                            } else {
                                int ul9uLJUM = (int) k4sb4Rv.ul9uLJUM(bArr, i11, false);
                                Object obj = onohkt042.ul9uLJUM.AAWjF6fH;
                                if (ul9uLJUM != 357149030 && ul9uLJUM != 272869232 && ul9uLJUM != 524531317 && ul9uLJUM != 475249515) {
                                    c = 44651;
                                    if (ul9uLJUM == 374648427) {
                                        i12 = 374648427;
                                    }
                                }
                            }
                            wxsyefda7.v1apS(1);
                            str = str2;
                            i36 = 0;
                            i16 = 8;
                        }
                        wxsyefda7.v1apS(i11);
                        j3 = i12;
                    } else {
                        str2 = str;
                        j3 = ezDzCv6;
                    }
                    z3 = true;
                    if (j3 == -1) {
                        Ads_z = false;
                    } else {
                        onohkt042.UgSSdblux = (int) j3;
                        onohkt042.l844Z = 1;
                    }
                } else {
                    str2 = str;
                    z3 = true;
                }
                onohkt042.HFMOOd6dn = k4sb4rv.ezDzCv6(wxsyefda7, false, z3, 8);
                onohkt042.l844Z = 2;
                UI_uv0 uv0Var2 = onohkt042.ul9uLJUM;
                int i39 = onohkt042.UgSSdblux;
                ATyKvngka aTyKvngka2 = (ATyKvngka) uv0Var2.AAWjF6fH;
                switch (i39) {
                    case Token.CATCH /* 128 */:
                    case Token.SETPROP_OP /* 143 */:
                    case 160:
                    case Token.GENEXPR /* 166 */:
                    case 174:
                    case 182:
                    case 183:
                    case 187:
                    case 224:
                    case 225:
                    case 16868:
                    case 17849:
                    case 18407:
                    case 19899:
                    case 20532:
                    case 20533:
                    case 21936:
                    case 21968:
                    case 25152:
                    case 28032:
                    case 30113:
                    case 30320:
                    case 272869232:
                    case 290298740:
                    case 357149030:
                    case 374648427:
                    case 408125543:
                    case 440786851:
                    case 475249515:
                    case 524531317:
                        long K9OlLG = wxsyefda7.K9OlLG();
                        arrayDeque.push(new GEFKDsIjt(i39, onohkt042.HFMOOd6dn + K9OlLG));
                        UI_uv0 uv0Var3 = onohkt042.ul9uLJUM;
                        int i40 = onohkt042.UgSSdblux;
                        long j8 = onohkt042.HFMOOd6dn;
                        ATyKvngka aTyKvngka3 = (ATyKvngka) uv0Var3.AAWjF6fH;
                        eDfWaj edfwaj = aTyKvngka3.ICM9sxe;
                        edfwaj.getClass();
                        if (i40 == 128) {
                            z2 = false;
                            aTyKvngka3.QVd7WzeM(i40);
                            aTyKvngka3.nccOKIk2y.pCMOplmOO = null;
                            aTyKvngka3.QVd7WzeM(i40);
                            aTyKvngka3.nccOKIk2y.ADIKda = null;
                        } else if (i40 == 160) {
                            z2 = false;
                            aTyKvngka3.oi1me3gJ = false;
                            aTyKvngka3.tGbU5au = 0L;
                        } else if (i40 != 174) {
                            if (i40 != 187) {
                                if (i40 == 19899) {
                                    aTyKvngka3.YjE2wtb2 = -1;
                                    aTyKvngka3.wDcZsq = -1L;
                                } else if (i40 == 20533) {
                                    aTyKvngka3.ETXmI(i40);
                                    aTyKvngka3.efpUr.AAWjF6fH = true;
                                } else if (i40 == 408125543) {
                                    long j9 = aTyKvngka3.rGxYDgGQl;
                                    if (j9 != -1 && j9 != K9OlLG) {
                                        throw y.f6rOkeW(null, "Multiple Segment elements not supported");
                                    }
                                    aTyKvngka3.rGxYDgGQl = K9OlLG;
                                    aTyKvngka3.rj2oTU = j8;
                                } else if (i40 != 475249515) {
                                    if (i40 == 524531317) {
                                        if (aTyKvngka3.nxY6Wnl == -1 || aTyKvngka3.NypfFTf) {
                                            Ads_z4 = true;
                                        } else {
                                            Ads_z4 = true;
                                            aTyKvngka3.vnhhF08tq = true;
                                        }
                                        if (!aTyKvngka3.wG8XtF) {
                                            if (!aTyKvngka3.ul9uLJUM || aTyKvngka3.HyZdy == -1) {
                                                edfwaj.EdgpIq(new jv67WtL(aTyKvngka3.LjzdkTaiR, 0L));
                                                aTyKvngka3.wG8XtF = Ads_z4;
                                            } else {
                                                aTyKvngka3.jFnKp = Ads_z4;
                                            }
                                        }
                                    } else if (i40 == 182) {
                                        w7EZde w7ezde3 = new w7EZde();
                                        w7ezde3.whjgU = -9223372036854775807L;
                                        w7ezde3.ezDzCv6 = -9223372036854775807L;
                                        aTyKvngka3.nccOKIk2y = w7ezde3;
                                    } else if (i40 == 183 && !aTyKvngka3.wG8XtF) {
                                        aTyKvngka3.yzolvGg(i40);
                                        aTyKvngka3.j8bBm6Bc = -1;
                                        aTyKvngka3.Nz1TwXGk = -1L;
                                        aTyKvngka3.IexGxNR = -1L;
                                    }
                                } else if (!aTyKvngka3.wG8XtF) {
                                    aTyKvngka3.rDKpR1 = true;
                                }
                            } else if (!aTyKvngka3.wG8XtF) {
                                aTyKvngka3.yzolvGg(i40);
                                aTyKvngka3.lfEweIeJ = -9223372036854775807L;
                            }
                            z2 = false;
                        } else {
                            NRj9U nRj9U7 = new NRj9U();
                            nRj9U7.wZgCypW = -1;
                            nRj9U7.K9OlLG = -1;
                            nRj9U7.VqSO4Lt = -1;
                            nRj9U7.qLct9R1Ik = -1;
                            nRj9U7.rj2oTU = -1;
                            nRj9U7.rGxYDgGQl = 0;
                            nRj9U7.O6GpiiET = -1;
                            nRj9U7.v1apS = TimelineKeyframeEngine.ezDzCv6;
                            nRj9U7.LjzdkTaiR = TimelineKeyframeEngine.ezDzCv6;
                            nRj9U7.kYyJL6z = TimelineKeyframeEngine.ezDzCv6;
                            nRj9U7.u7AVZt5 = null;
                            nRj9U7.nccOKIk2y = -1;
                            nRj9U7.efpUr = -1;
                            nRj9U7.wG8XtF = -1;
                            nRj9U7.YjE2wtb2 = -1;
                            nRj9U7.wDcZsq = 1000;
                            nRj9U7.JDp16 = Context.VERSION_ES6;
                            nRj9U7.rDKpR1 = -1.0f;
                            nRj9U7.lfEweIeJ = -1.0f;
                            nRj9U7.j8bBm6Bc = -1.0f;
                            nRj9U7.Nz1TwXGk = -1.0f;
                            nRj9U7.IexGxNR = -1.0f;
                            nRj9U7.BeCsUfuE = -1.0f;
                            nRj9U7.jFnKp = -1.0f;
                            nRj9U7.HyZdy = -1.0f;
                            nRj9U7.DeqBrqJkz = -1.0f;
                            nRj9U7.nxY6Wnl = -1.0f;
                            nRj9U7.udFZ2CUi = 1;
                            nRj9U7.NypfFTf = -1;
                            nRj9U7.w1oFEcp8 = -1;
                            nRj9U7.UhKhm3qDn = 8000;
                            nRj9U7.EdgpIq = 0L;
                            nRj9U7.ABtCvv = 0L;
                            z2 = false;
                            nRj9U7.VIhQS3 = false;
                            nRj9U7.QsFrG = true;
                            nRj9U7.CaRhJh1 = "eng";
                            aTyKvngka3.efpUr = nRj9U7;
                            nRj9U7.f6rOkeW = aTyKvngka3.kYyJL6z;
                        }
                        onohkt042.l844Z = z2 ? 1 : 0;
                        break;
                    case Token.RESERVED /* 131 */:
                    case Token.LOOP /* 136 */:
                    case Token.EXPR_VOID /* 137 */:
                    case Token.LOCAL_BLOCK /* 145 */:
                    case Token.SET_REF_OP /* 146 */:
                    case Token.XMLEND /* 152 */:
                    case Token.GET /* 155 */:
                    case Token.SETCONST /* 159 */:
                    case 176:
                    case 179:
                    case 186:
                    case 215:
                    case 231:
                    case 238:
                    case 240:
                    case 241:
                    case 247:
                    case 251:
                    case 16871:
                    case 16980:
                    case 17029:
                    case 17143:
                    case 18401:
                    case 18408:
                    case 20529:
                    case 20530:
                    case 21420:
                    case 21432:
                    case 21680:
                    case 21682:
                    case 21690:
                    case 21930:
                    case 21938:
                    case 21945:
                    case 21946:
                    case 21947:
                    case 21948:
                    case 21949:
                    case 21998:
                    case 22186:
                    case 22203:
                    case 25188:
                    case 29636:
                    case 29637:
                    case 30114:
                    case 30321:
                    case 2352003:
                    case 2807729:
                        long j10 = onohkt042.HFMOOd6dn;
                        if (j10 > 8) {
                            StringBuilder sb = new StringBuilder(String.valueOf(j10).length() + 22);
                            sb.append("Invalid integer size: ");
                            sb.append(j10);
                            throw y.f6rOkeW(null, sb.toString());
                        }
                        aTyKvngka2.AAWjF6fH(i39, onohkt042.f6rOkeW(wxsyefda7, (int) j10));
                        r3 = 0;
                        onohkt042.l844Z = 0;
                        break;
                    case Token.BLOCK /* 133 */:
                    case Token.LABEL /* 134 */:
                    case 17026:
                    case 17276:
                    case 21358:
                    case 2274716:
                        long j11 = onohkt042.HFMOOd6dn;
                        if (j11 > 2147483647L) {
                            StringBuilder sb2 = new StringBuilder(String.valueOf(j11).length() + 21);
                            sb2.append("String element size: ");
                            sb2.append(j11);
                            throw y.f6rOkeW(null, sb2.toString());
                        }
                        int i41 = (int) j11;
                        if (i41 == 0) {
                            str3 = "";
                        } else {
                            byte[] bArr2 = new byte[i41];
                            wxsyefda7.O6GpiiET(bArr2, 0, i41);
                            while (i41 > 0) {
                                int i42 = i41 - 1;
                                if (bArr2[i42] == 0) {
                                    i41 = i42;
                                } else {
                                    str3 = new String(bArr2, 0, i41);
                                }
                            }
                            str3 = new String(bArr2, 0, i41);
                        }
                        aTyKvngka2.getClass();
                        if (i39 == 133) {
                            aTyKvngka2.QVd7WzeM(i39);
                            aTyKvngka2.nccOKIk2y.pCMOplmOO = str3;
                        } else if (i39 == 134) {
                            aTyKvngka2.ETXmI(i39);
                            aTyKvngka2.efpUr.ezDzCv6 = str3;
                        } else if (i39 == 17026) {
                            if (!"webm".equals(str3) && !"matroska".equals(str3)) {
                                StringBuilder sb3 = new StringBuilder(str3.length() + 22);
                                sb3.append("DocType ");
                                sb3.append(str3);
                                sb3.append(" not supported");
                                throw y.f6rOkeW(null, sb3.toString());
                            }
                            aTyKvngka2.kYyJL6z = str3.equals("webm");
                        } else if (i39 == 17276) {
                            aTyKvngka2.QVd7WzeM(i39);
                            aTyKvngka2.nccOKIk2y.ADIKda = str3;
                        } else if (i39 == 21358) {
                            aTyKvngka2.ETXmI(i39);
                            aTyKvngka2.efpUr.whjgU = str3;
                        } else if (i39 == 2274716) {
                            aTyKvngka2.ETXmI(i39);
                            aTyKvngka2.efpUr.CaRhJh1 = str3;
                        }
                        r3 = 0;
                        onohkt042.l844Z = 0;
                        break;
                        break;
                    case Token.ARRAYCOMP /* 161 */:
                    case Token.WITHEXPR /* 163 */:
                    case Token.COMMENT /* 165 */:
                    case 16877:
                    case 16981:
                    case 18402:
                    case 21419:
                    case 25506:
                    case 30322:
                        int i43 = (int) onohkt042.HFMOOd6dn;
                        xi0 xi0Var2 = aTyKvngka2.AAWjF6fH;
                        SparseArray sparseArray3 = aTyKvngka2.whjgU;
                        if (i39 == 161 || i39 == 163) {
                            if (aTyKvngka2.EdgpIq == 0) {
                                k4sb4Rv k4sb4rv2 = aTyKvngka2.f6rOkeW;
                                onohkt04 = onohkt042;
                                i = 0;
                                j = 2147483647L;
                                aTyKvngka2.vm8bbaTX = (int) k4sb4rv2.ezDzCv6(wxsyefda7, false, true, 8);
                                aTyKvngka2.QsFrG = k4sb4rv2.whjgU;
                                aTyKvngka2.A05T2PMh = -9223372036854775807L;
                                aTyKvngka2.EdgpIq = 1;
                                xi0Var2.u7AVZt5(0);
                            } else {
                                onohkt04 = onohkt042;
                                i = 0;
                                j = 2147483647L;
                            }
                            NRj9U nRj9U8 = (NRj9U) sparseArray3.get(aTyKvngka2.vm8bbaTX);
                            if (nRj9U8 != null) {
                                nRj9U8.rinpGNjq6.getClass();
                                if (aTyKvngka2.EdgpIq == 1) {
                                    aTyKvngka2.wZgCypW(wxsyefda7, 3);
                                    int i44 = (xi0Var2.f6rOkeW[2] & 6) >> 1;
                                    byte b2 = 255;
                                    if (i44 == 0) {
                                        aTyKvngka2.Je7HgT = 1;
                                        int[] iArr = aTyKvngka2.nRQYckxJL;
                                        if (iArr == null) {
                                            iArr = new int[1];
                                        } else {
                                            int length = iArr.length;
                                            if (length < 1) {
                                                iArr = new int[Math.max(length + length, 1)];
                                            }
                                        }
                                        aTyKvngka2.nRQYckxJL = iArr;
                                        iArr[0] = (i43 - aTyKvngka2.QsFrG) - 3;
                                    } else {
                                        aTyKvngka2.wZgCypW(wxsyefda7, 4);
                                        int i45 = (xi0Var2.f6rOkeW[3] & 255) + 1;
                                        aTyKvngka2.Je7HgT = i45;
                                        int[] iArr2 = aTyKvngka2.nRQYckxJL;
                                        if (iArr2 == null) {
                                            iArr2 = new int[i45];
                                        } else {
                                            int length2 = iArr2.length;
                                            if (length2 < i45) {
                                                iArr2 = new int[Math.max(length2 + length2, i45)];
                                            }
                                        }
                                        aTyKvngka2.nRQYckxJL = iArr2;
                                        if (i44 == 2) {
                                            int i46 = (i43 - aTyKvngka2.QsFrG) - 4;
                                            int i47 = aTyKvngka2.Je7HgT;
                                            Arrays.fill(iArr2, 0, i47, i46 / i47);
                                        } else {
                                            int i48 = 0;
                                            if (i44 == 1) {
                                                int i49 = 0;
                                                int i50 = 0;
                                                int DataModel_i51 = 4;
                                                while (true) {
                                                    int UI_i52 = aTyKvngka2.Je7HgT - 1;
                                                    int[] iArr3 = aTyKvngka2.nRQYckxJL;
                                                    if (i49 < UI_i52) {
                                                        iArr3[i49] = i48;
                                                        while (true) {
                                                            i6 = DataModel_i51 + 1;
                                                            aTyKvngka2.wZgCypW(wxsyefda7, i6);
                                                            int i53 = xi0Var2.f6rOkeW[DataModel_i51] & 255;
                                                            int[] iArr4 = aTyKvngka2.nRQYckxJL;
                                                            i7 = iArr4[i49] + i53;
                                                            iArr4[i49] = i7;
                                                            if (i53 != 255) {
                                                                break;
                                                            }
                                                            DataModel_i51 = i6;
                                                        }
                                                        i50 += i7;
                                                        i49++;
                                                        DataModel_i51 = i6;
                                                        i48 = 0;
                                                    } else {
                                                        iArr3[UI_i52] = ((i43 - aTyKvngka2.QsFrG) - DataModel_i51) - i50;
                                                    }
                                                }
                                            } else {
                                                if (i44 != 3) {
                                                    throw y.f6rOkeW(null, "Unexpected lacing value: 2");
                                                }
                                                int i54 = 0;
                                                int i55 = 0;
                                                int i56 = 4;
                                                while (true) {
                                                    int i57 = aTyKvngka2.Je7HgT - 1;
                                                    int[] iArr5 = aTyKvngka2.nRQYckxJL;
                                                    if (i54 < i57) {
                                                        iArr5[i54] = 0;
                                                        int i58 = i56 + 1;
                                                        aTyKvngka2.wZgCypW(wxsyefda7, i58);
                                                        if (xi0Var2.f6rOkeW[i56] == 0) {
                                                            throw y.f6rOkeW(runtimeException, "No valid varint length mask found");
                                                        }
                                                        int i59 = 0;
                                                        while (true) {
                                                            if (i59 < 8) {
                                                                int i60 = 1 << (7 - i59);
                                                                if ((xi0Var2.f6rOkeW[i56] & i60) != 0) {
                                                                    int i61 = i58 + i59;
                                                                    aTyKvngka2.wZgCypW(wxsyefda7, i61);
                                                                    int i62 = i59;
                                                                    long j12 = xi0Var2.f6rOkeW[i56] & b2 & (~i60);
                                                                    while (i58 < i61) {
                                                                        j12 = (j12 << 8) | (xi0Var2.f6rOkeW[i58] & 255);
                                                                        i58++;
                                                                        i43 = i43;
                                                                        i54 = i54;
                                                                    }
                                                                    i4 = i54;
                                                                    i5 = i43;
                                                                    j2 = i4 > 0 ? j12 - ((1 << ((i62 * 7) + 6)) - 1) : j12;
                                                                    i56 = i61;
                                                                } else {
                                                                    i59++;
                                                                    b2 = 255;
                                                                }
                                                            } else {
                                                                i4 = i54;
                                                                i5 = i43;
                                                                i56 = i58;
                                                                j2 = 0;
                                                            }
                                                        }
                                                        if (j2 >= -2147483648L && j2 <= j) {
                                                            int[] iArr6 = aTyKvngka2.nRQYckxJL;
                                                            int i63 = (int) j2;
                                                            if (i4 != 0) {
                                                                i63 += iArr6[i4 - 1];
                                                            }
                                                            iArr6[i4] = i63;
                                                            i55 += i63;
                                                            i54 = i4 + 1;
                                                            i43 = i5;
                                                            runtimeException = null;
                                                            b2 = 255;
                                                        }
                                                    } else {
                                                        iArr5[i57] = ((i43 - aTyKvngka2.QsFrG) - i56) - i55;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    byte[] bArr3 = xi0Var2.f6rOkeW;
                                    aTyKvngka2.ABtCvv = aTyKvngka2.f6rOkeW((bArr3[1] & 255) | (bArr3[0] << 8)) + aTyKvngka2.w1oFEcp8;
                                    if (nRj9U8.UgSSdblux == 1) {
                                        Ads_i8 = 2;
                                        UI_i9 = 1;
                                    } else if (i39 == 163) {
                                        Ads_i8 = 2;
                                        UI_i9 = (xi0Var2.f6rOkeW[2] & 128) == 128 ? 1 : 0;
                                        i39 = Token.WITHEXPR;
                                    } else {
                                        Ads_i8 = 2;
                                        UI_i9 = 0;
                                    }
                                    aTyKvngka2.CaRhJh1 = UI_i9;
                                    aTyKvngka2.EdgpIq = Ads_i8;
                                    aTyKvngka2.VIhQS3 = 0;
                                    i2 = Token.WITHEXPR;
                                } else {
                                    i2 = 163;
                                }
                                if (i39 != i2) {
                                    while (true) {
                                        int i64 = aTyKvngka2.VIhQS3;
                                        if (i64 >= aTyKvngka2.Je7HgT) {
                                            onohkt042 = onohkt04;
                                            i10 = 0;
                                            onohkt042.l844Z = i10;
                                            r3 = i10;
                                            break;
                                        } else {
                                            int[] iArr7 = aTyKvngka2.nRQYckxJL;
                                            iArr7[i64] = aTyKvngka2.K9OlLG(wxsyefda7, nRj9U8, iArr7[i64], true);
                                            aTyKvngka2.VIhQS3++;
                                        }
                                    }
                                } else {
                                    while (true) {
                                        int i65 = aTyKvngka2.VIhQS3;
                                        if (i65 < aTyKvngka2.Je7HgT) {
                                            aTyKvngka2.LyrUgTu(nRj9U8, aTyKvngka2.ABtCvv + ((aTyKvngka2.VIhQS3 * nRj9U8.HFMOOd6dn) / 1000), aTyKvngka2.CaRhJh1, aTyKvngka2.K9OlLG(wxsyefda7, nRj9U8, aTyKvngka2.nRQYckxJL[i65], false), 0);
                                            aTyKvngka2.VIhQS3++;
                                        } else {
                                            aTyKvngka2.EdgpIq = 0;
                                            i3 = 0;
                                        }
                                    }
                                }
                            } else {
                                wxsyefda7.v1apS(i43 - aTyKvngka2.QsFrG);
                                aTyKvngka2.EdgpIq = i;
                                i3 = i;
                            }
                            onohkt042 = onohkt04;
                            i10 = i3;
                            onohkt042.l844Z = i10;
                            r3 = i10;
                        } else {
                            if (i39 != 165) {
                                if (i39 == 16877) {
                                    aTyKvngka2.ETXmI(i39);
                                    NRj9U nRj9U9 = aTyKvngka2.efpUr;
                                    int i66 = nRj9U9.ADIKda;
                                    if (i66 == 1685485123 || i66 == 1685480259) {
                                        byte[] bArr4 = new byte[i43];
                                        nRj9U9.vnhhF08tq = bArr4;
                                        i10 = 0;
                                        wxsyefda7.O6GpiiET(bArr4, 0, i43);
                                    } else {
                                        wxsyefda7.v1apS(i43);
                                        i10 = 0;
                                    }
                                } else if (i39 == 16981) {
                                    i10 = 0;
                                    aTyKvngka2.ETXmI(i39);
                                    NRj9U nRj9U10 = aTyKvngka2.efpUr;
                                    byte[] bArr5 = new byte[i43];
                                    nRj9U10.QVd7WzeM = bArr5;
                                    wxsyefda7.O6GpiiET(bArr5, 0, i43);
                                } else if (i39 == 18402) {
                                    i10 = 0;
                                    byte[] bArr6 = new byte[i43];
                                    wxsyefda7.O6GpiiET(bArr6, 0, i43);
                                    aTyKvngka2.ETXmI(i39);
                                    aTyKvngka2.efpUr.ETXmI = new tBANy(1, 0, 0, bArr6);
                                } else if (i39 == 21419) {
                                    i10 = 0;
                                    xi0 xi0Var3 = aTyKvngka2.ETXmI;
                                    Arrays.fill(xi0Var3.f6rOkeW, (byte) 0);
                                    wxsyefda7.O6GpiiET(xi0Var3.f6rOkeW, 4 - i43, i43);
                                    xi0Var3.JDp16(0);
                                    aTyKvngka2.YjE2wtb2 = (int) xi0Var3.vnhhF08tq();
                                } else if (i39 == 25506) {
                                    aTyKvngka2.ETXmI(i39);
                                    byte[] bArr7 = new byte[i43];
                                    aTyKvngka2.efpUr.yzolvGg = bArr7;
                                    i10 = 0;
                                    wxsyefda7.O6GpiiET(bArr7, 0, i43);
                                } else {
                                    if (i39 != 30322) {
                                        StringBuilder sb4 = new StringBuilder(String.valueOf(i39).length() + 15);
                                        sb4.append("Unexpected id: ");
                                        sb4.append(i39);
                                        throw y.f6rOkeW(null, sb4.toString());
                                    }
                                    aTyKvngka2.ETXmI(i39);
                                    byte[] bArr8 = new byte[i43];
                                    aTyKvngka2.efpUr.u7AVZt5 = bArr8;
                                    i10 = 0;
                                    wxsyefda7.O6GpiiET(bArr8, 0, i43);
                                }
                                onohkt042.l844Z = i10;
                                r3 = i10;
                            } else {
                                if (aTyKvngka2.EdgpIq == 2) {
                                    NRj9U nRj9U11 = (NRj9U) sparseArray3.get(aTyKvngka2.vm8bbaTX);
                                    if (aTyKvngka2.rinpGNjq6 == 4) {
                                        if (str2.equals(nRj9U11.ezDzCv6)) {
                                            xi0 xi0Var4 = aTyKvngka2.VqSO4Lt;
                                            xi0Var4.u7AVZt5(i43);
                                            wxsyefda7.O6GpiiET(xi0Var4.f6rOkeW, 0, i43);
                                            if (!aTyKvngka2.l844Z) {
                                                byte[] bArr9 = xi0Var4.f6rOkeW;
                                                byte[] bArr10 = q50.l844Z;
                                                int length3 = bArr10.length;
                                                if (i43 >= 5) {
                                                    for (int i67 = 0; i67 < 5; i67++) {
                                                        if (bArr9[i67] == bArr10[i67]) {
                                                        }
                                                    }
                                                    xi0Var4.u7AVZt5(0);
                                                    i10 = 0;
                                                    onohkt042.l844Z = i10;
                                                    r3 = i10;
                                                }
                                            }
                                        }
                                    }
                                    wxsyefda7.v1apS(i43);
                                    i10 = 0;
                                    onohkt042.l844Z = i10;
                                    r3 = i10;
                                }
                                onohkt04 = onohkt042;
                                onohkt042 = onohkt04;
                                i10 = 0;
                                onohkt042.l844Z = i10;
                                r3 = i10;
                            }
                            if (Ads_z) {
                                long K9OlLG2 = wxsyefda7.K9OlLG();
                                if (this.vnhhF08tq) {
                                    this.udFZ2CUi = K9OlLG2;
                                    bds4du.ADIKda = this.nxY6Wnl;
                                    this.vnhhF08tq = z2;
                                    return 1;
                                }
                                if (this.NypfFTf) {
                                    long j13 = this.udFZ2CUi;
                                    if (j13 != -1) {
                                        bds4du.ADIKda = j13;
                                        this.udFZ2CUi = -1L;
                                        return 1;
                                    }
                                }
                                long K9OlLG3 = wxsyefda7.K9OlLG();
                                if (this.jFnKp) {
                                    this.DeqBrqJkz = K9OlLG3;
                                    bds4du.ADIKda = this.HyZdy;
                                    this.jFnKp = false;
                                    return 1;
                                }
                                if (this.wG8XtF) {
                                    long j14 = this.DeqBrqJkz;
                                    if (j14 != -1) {
                                        bds4du.ADIKda = j14;
                                        this.DeqBrqJkz = -1L;
                                        return 1;
                                    }
                                }
                            }
                            if (Ads_z) {
                                int i68 = 0;
                                while (true) {
                                    SparseArray sparseArray4 = this.whjgU;
                                    if (i68 >= sparseArray4.size()) {
                                        return -1;
                                    }
                                    NRj9U nRj9U12 = (NRj9U) sparseArray4.valueAt(i68);
                                    nRj9U12.rinpGNjq6.getClass();
                                    lof8n lof8nVar = nRj9U12.A05T2PMh;
                                    if (lof8nVar != null) {
                                        lof8nVar.ezDzCv6(nRj9U12.rinpGNjq6, nRj9U12.ETXmI);
                                    }
                                    i68++;
                                }
                            } else {
                                i15 = 0;
                            }
                        }
                        break;
                    case 181:
                    case 17545:
                    case 21969:
                    case 21970:
                    case 21971:
                    case 21972:
                    case 21973:
                    case 21974:
                    case 21975:
                    case 21976:
                    case 21977:
                    case 21978:
                    case 30323:
                    case 30324:
                    case 30325:
                        long j15 = onohkt042.HFMOOd6dn;
                        if (j15 != 4 && j15 != 8) {
                            StringBuilder sb5 = new StringBuilder(String.valueOf(j15).length() + 20);
                            sb5.append("Invalid float size: ");
                            sb5.append(j15);
                            throw y.f6rOkeW(null, sb5.toString());
                        }
                        int i69 = (int) j15;
                        double intBitsToFloat = i69 == 4 ? Float.intBitsToFloat((int) r9) : Double.longBitsToDouble(onohkt042.f6rOkeW(wxsyefda7, i69));
                        if (i39 == 181) {
                            aTyKvngka2.ETXmI(i39);
                            aTyKvngka2.efpUr.UhKhm3qDn = (int) intBitsToFloat;
                        } else if (i39 != 17545) {
                            switch (i39) {
                                case 21969:
                                    aTyKvngka2.ETXmI(i39);
                                    aTyKvngka2.efpUr.rDKpR1 = (float) intBitsToFloat;
                                    break;
                                case 21970:
                                    aTyKvngka2.ETXmI(i39);
                                    aTyKvngka2.efpUr.lfEweIeJ = (float) intBitsToFloat;
                                    break;
                                case 21971:
                                    aTyKvngka2.ETXmI(i39);
                                    aTyKvngka2.efpUr.j8bBm6Bc = (float) intBitsToFloat;
                                    break;
                                case 21972:
                                    aTyKvngka2.ETXmI(i39);
                                    aTyKvngka2.efpUr.Nz1TwXGk = (float) intBitsToFloat;
                                    break;
                                case 21973:
                                    aTyKvngka2.ETXmI(i39);
                                    aTyKvngka2.efpUr.IexGxNR = (float) intBitsToFloat;
                                    break;
                                case 21974:
                                    aTyKvngka2.ETXmI(i39);
                                    aTyKvngka2.efpUr.BeCsUfuE = (float) intBitsToFloat;
                                    break;
                                case 21975:
                                    aTyKvngka2.ETXmI(i39);
                                    aTyKvngka2.efpUr.jFnKp = (float) intBitsToFloat;
                                    break;
                                case 21976:
                                    aTyKvngka2.ETXmI(i39);
                                    aTyKvngka2.efpUr.HyZdy = (float) intBitsToFloat;
                                    break;
                                case 21977:
                                    aTyKvngka2.ETXmI(i39);
                                    aTyKvngka2.efpUr.DeqBrqJkz = (float) intBitsToFloat;
                                    break;
                                case 21978:
                                    aTyKvngka2.ETXmI(i39);
                                    aTyKvngka2.efpUr.nxY6Wnl = (float) intBitsToFloat;
                                    break;
                                default:
                                    switch (i39) {
                                        case 30323:
                                            aTyKvngka2.ETXmI(i39);
                                            aTyKvngka2.efpUr.v1apS = (float) intBitsToFloat;
                                            break;
                                        case 30324:
                                            aTyKvngka2.ETXmI(i39);
                                            aTyKvngka2.efpUr.LjzdkTaiR = (float) intBitsToFloat;
                                            break;
                                        case 30325:
                                            aTyKvngka2.ETXmI(i39);
                                            aTyKvngka2.efpUr.kYyJL6z = (float) intBitsToFloat;
                                            break;
                                        default:
                                            aTyKvngka2.getClass();
                                            break;
                                    }
                            }
                        } else {
                            aTyKvngka2.v1apS = (long) intBitsToFloat;
                        }
                        r3 = 0;
                        onohkt042.l844Z = 0;
                        break;
                    default:
                        wxsyefda7.v1apS((int) onohkt042.HFMOOd6dn);
                        onohkt042.l844Z = 0;
                }
            }
            Ads_z = true;
            if (Ads_z) {
            }
            if (Ads_z) {
            }
        }
        return i15;
    }

    public final int K9OlLG(wxsYeFdA7 wxsyefda7, NRj9U nRj9U, int i, boolean Ads_z) {
        int HFMOOd6dn;
        int HFMOOd6dn2;
        int i2;
        int i3;
        String str = nRj9U.ezDzCv6;
        if ("S_TEXT/UTF8".equals(str)) {
            qLct9R1Ik(wxsyefda7, y5Wb1RRUB, i);
            int i4 = this.WfEYtijf;
            VqSO4Lt();
            return i4;
        }
        if ("S_TEXT/ASS".equals(str) || "S_TEXT/SSA".equals(str)) {
            qLct9R1Ik(wxsyefda7, K54fJgGL, i);
            int i5 = this.WfEYtijf;
            VqSO4Lt();
            return i5;
        }
        if ("S_TEXT/WEBVTT".equals(str)) {
            qLct9R1Ik(wxsyefda7, fOimT, i);
            int i6 = this.WfEYtijf;
            VqSO4Lt();
            return i6;
        }
        if (nRj9U.VIhQS3) {
            i42 i42Var = nRj9U.oi1me3gJ;
            i42Var.getClass();
            i42 JYycKj = EffectDef_AzTh91e.JYycKj(wxsyefda7, i, i42Var);
            nRj9U.oi1me3gJ = JYycKj;
            nRj9U.rinpGNjq6.l844Z(JYycKj);
            nRj9U.VIhQS3 = false;
            whjgU();
        }
        Y9v3dfF5 y9v3dfF5 = nRj9U.rinpGNjq6;
        boolean z2 = this.OR3ZV9Ue;
        xi0 xi0Var = this.yzolvGg;
        int i7 = 2;
        if (!z2) {
            boolean z3 = nRj9U.AAWjF6fH;
            xi0 xi0Var2 = this.AAWjF6fH;
            if (z3) {
                this.CaRhJh1 &= -1073741825;
                boolean Ads_z4 = this.JYycKj;
                int Ads_i8 = Token.CATCH;
                if (!Ads_z4) {
                    wxsyefda7.O6GpiiET(xi0Var2.f6rOkeW, 0, 1);
                    this.M2b6zB++;
                    byte Ads_b = xi0Var2.f6rOkeW[0];
                    if ((Ads_b & 128) == 128) {
                        throw y.f6rOkeW(null, "Extension bit Net_is set in signal byte");
                    }
                    this.IlzY9q = Ads_b;
                    this.JYycKj = true;
                }
                byte b2 = this.IlzY9q;
                if ((b2 & 1) == 1) {
                    int UI_i9 = b2 & 2;
                    this.CaRhJh1 |= 1073741824;
                    if (!this.bZnQgG) {
                        xi0 xi0Var3 = this.wZgCypW;
                        wxsyefda7.O6GpiiET(xi0Var3.f6rOkeW, 0, 8);
                        this.M2b6zB += 8;
                        this.bZnQgG = true;
                        if (UI_i9 != 2) {
                            Ads_i8 = 0;
                        }
                        xi0Var2.f6rOkeW[0] = (byte) (Ads_i8 | 8);
                        xi0Var2.JDp16(0);
                        y9v3dfF5.UgSSdblux(xi0Var2, 1, 1);
                        this.WfEYtijf++;
                        xi0Var3.JDp16(0);
                        y9v3dfF5.UgSSdblux(xi0Var3, 8, 1);
                        this.WfEYtijf += 8;
                    }
                    if (UI_i9 == 2) {
                        if (!this.RJNeFuOXC) {
                            wxsyefda7.O6GpiiET(xi0Var2.f6rOkeW, 0, 1);
                            this.M2b6zB++;
                            xi0Var2.JDp16(0);
                            this.krCyMP = xi0Var2.BeCsUfuE();
                            this.RJNeFuOXC = true;
                        }
                        int i10 = this.krCyMP * 4;
                        xi0Var2.u7AVZt5(i10);
                        wxsyefda7.O6GpiiET(xi0Var2.f6rOkeW, 0, i10);
                        this.M2b6zB += i10;
                        int i11 = (this.krCyMP >> 1) + 1;
                        int i12 = (i11 * 6) + 2;
                        ByteBuffer byteBuffer = this.qLct9R1Ik;
                        if (byteBuffer == null || byteBuffer.capacity() < i12) {
                            this.qLct9R1Ik = ByteBuffer.allocate(i12);
                        }
                        this.qLct9R1Ik.position(0);
                        this.qLct9R1Ik.putShort((short) i11);
                        int i13 = 0;
                        int i14 = 0;
                        while (true) {
                            i3 = this.krCyMP;
                            if (i13 >= i3) {
                                break;
                            }
                            int pCMOplmOO = xi0Var2.pCMOplmOO();
                            int i15 = pCMOplmOO - i14;
                            int i16 = i13 % 2;
                            int i17 = i7;
                            ByteBuffer byteBuffer2 = this.qLct9R1Ik;
                            if (i16 == 0) {
                                byteBuffer2.putShort((short) i15);
                            } else {
                                byteBuffer2.putInt(i15);
                            }
                            i13++;
                            i14 = pCMOplmOO;
                            i7 = i17;
                        }
                        i2 = i7;
                        int i18 = (i - this.M2b6zB) - i14;
                        int i19 = i3 & 1;
                        ByteBuffer byteBuffer3 = this.qLct9R1Ik;
                        if (i19 == 1) {
                            byteBuffer3.putInt(i18);
                        } else {
                            byteBuffer3.putShort((short) i18);
                            this.qLct9R1Ik.putInt(0);
                        }
                        byte[] array = this.qLct9R1Ik.array();
                        xi0 xi0Var4 = this.K9OlLG;
                        xi0Var4.nccOKIk2y(i12, array);
                        y9v3dfF5.UgSSdblux(xi0Var4, i12, 1);
                        this.WfEYtijf += i12;
                    }
                }
                i2 = 2;
            } else {
                i2 = 2;
                byte[] bArr = nRj9U.QVd7WzeM;
                if (bArr != null) {
                    xi0Var.nccOKIk2y(bArr.length, bArr);
                }
            }
            if (!"A_OPUS".equals(nRj9U.ezDzCv6) ? nRj9U.pCMOplmOO > 0 : Ads_z) {
                this.CaRhJh1 |= 268435456;
                this.VqSO4Lt.u7AVZt5(0);
                int i20 = (xi0Var.ezDzCv6 + i) - this.M2b6zB;
                xi0Var2.u7AVZt5(4);
                byte[] bArr2 = xi0Var2.f6rOkeW;
                bArr2[0] = (byte) ((i20 >> 24) & 255);
                bArr2[1] = (byte) ((i20 >> 16) & 255);
                bArr2[i2] = (byte) ((i20 >> 8) & 255);
                bArr2[3] = (byte) (i20 & 255);
                y9v3dfF5.UgSSdblux(xi0Var2, 4, i2);
                this.WfEYtijf += 4;
            }
            this.OR3ZV9Ue = true;
        }
        int DataModel_i21 = i + xi0Var.ezDzCv6;
        String str2 = nRj9U.ezDzCv6;
        if (!"V_MPEG4/ISO/AVC".equals(str2) && !"V_MPEGH/ISO/HEVC".equals(str2)) {
            if (nRj9U.A05T2PMh != null) {
                PoseTrack_ATPsxy9L.QsFrG(xi0Var.ezDzCv6 == 0);
                nRj9U.A05T2PMh.f6rOkeW(wxsyefda7);
            }
            while (true) {
                int i22 = this.M2b6zB;
                if (i22 >= DataModel_i21) {
                    break;
                }
                int i23 = DataModel_i21 - i22;
                int wG8XtF = xi0Var.wG8XtF();
                if (wG8XtF > 0) {
                    HFMOOd6dn2 = Math.min(i23, wG8XtF);
                    y9v3dfF5.whjgU(HFMOOd6dn2, xi0Var);
                } else {
                    HFMOOd6dn2 = y9v3dfF5.HFMOOd6dn(wxsyefda7, i23, false);
                }
                this.M2b6zB += HFMOOd6dn2;
                this.WfEYtijf += HFMOOd6dn2;
            }
        } else {
            xi0 xi0Var5 = this.ADIKda;
            byte[] bArr3 = xi0Var5.f6rOkeW;
            bArr3[0] = 0;
            bArr3[1] = 0;
            bArr3[2] = 0;
            int i24 = nRj9U.tGbU5au;
            int i25 = 4 - i24;
            while (this.M2b6zB < DataModel_i21) {
                int i26 = this.nATouEU;
                if (i26 == 0) {
                    int min = Math.min(i24, xi0Var.wG8XtF());
                    wxsyefda7.O6GpiiET(bArr3, i25 + min, i24 - min);
                    if (min > 0) {
                        xi0Var.j8bBm6Bc(bArr3, i25, min);
                    }
                    this.M2b6zB += i24;
                    xi0Var5.JDp16(0);
                    this.nATouEU = xi0Var5.pCMOplmOO();
                    xi0 xi0Var6 = this.pCMOplmOO;
                    xi0Var6.JDp16(0);
                    y9v3dfF5.whjgU(4, xi0Var6);
                    this.WfEYtijf += 4;
                } else {
                    int wG8XtF2 = xi0Var.wG8XtF();
                    if (wG8XtF2 > 0) {
                        HFMOOd6dn = Math.min(i26, wG8XtF2);
                        y9v3dfF5.whjgU(HFMOOd6dn, xi0Var);
                    } else {
                        HFMOOd6dn = y9v3dfF5.HFMOOd6dn(wxsyefda7, i26, false);
                    }
                    this.M2b6zB += HFMOOd6dn;
                    this.WfEYtijf += HFMOOd6dn;
                    this.nATouEU -= HFMOOd6dn;
                }
            }
        }
        if ("A_VORBIS".equals(nRj9U.ezDzCv6)) {
            xi0 xi0Var7 = this.QVd7WzeM;
            xi0Var7.JDp16(0);
            y9v3dfF5.whjgU(4, xi0Var7);
            this.WfEYtijf += 4;
        }
        int i27 = this.WfEYtijf;
        VqSO4Lt();
        return i27;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x008d, code lost:
    
        if (r2.equals("S_TEXT/SSA") != false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0096, code lost:
    
        r2 = rj2oTU(r10, 10000, "%01d:%02d:%02d:%02d");
        r3 = 21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0094, code lost:
    
        if (r2.equals("S_TEXT/ASS") != false) goto L34;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00b7 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void LyrUgTu(NRj9U nRj9U, long j, int i, int i2, int i3) {
        byte[] rj2oTU;
        int i4;
        int i5;
        int i6;
        lof8n lof8nVar = nRj9U.A05T2PMh;
        if (lof8nVar != null) {
            lof8nVar.whjgU(nRj9U.rinpGNjq6, j, i, i2, i3, nRj9U.ETXmI);
        } else {
            String str = nRj9U.ezDzCv6;
            if ("S_TEXT/UTF8".equals(str) || "S_TEXT/ASS".equals(str) || "S_TEXT/SSA".equals(str) || "S_TEXT/WEBVTT".equals(str)) {
                if (this.Je7HgT > 1) {
                    EffectDef_ZbzY8.EdgpIq("Skipping subtitle sample in laced block.");
                } else {
                    long j2 = this.A05T2PMh;
                    if (j2 != -9223372036854775807L) {
                        xi0 xi0Var = this.LyrUgTu;
                        byte[] bArr = xi0Var.f6rOkeW;
                        switch (str.hashCode()) {
                            case 738597099:
                                break;
                            case 738614379:
                                break;
                            case 1045209816:
                                if (str.equals("S_TEXT/WEBVTT")) {
                                    rj2oTU = rj2oTU(j2, 1000L, "%02d:%02d:%02d.%03d");
                                    i4 = 25;
                                    System.arraycopy(rj2oTU, 0, bArr, i4, rj2oTU.length);
                                    i5 = xi0Var.whjgU;
                                    while (true) {
                                        if (i5 < xi0Var.ezDzCv6) {
                                            if (xi0Var.f6rOkeW[i5] == 0) {
                                                xi0Var.YjE2wtb2(i5);
                                            } else {
                                                i5++;
                                            }
                                        }
                                    }
                                    nRj9U.rinpGNjq6.whjgU(xi0Var.ezDzCv6, xi0Var);
                                    i6 = i2 + xi0Var.ezDzCv6;
                                    if ((i & 268435456) != 0) {
                                        int i7 = this.Je7HgT;
                                        xi0 xi0Var2 = this.VqSO4Lt;
                                        if (i7 > 1) {
                                            xi0Var2.u7AVZt5(0);
                                        } else {
                                            int Ads_i8 = xi0Var2.ezDzCv6;
                                            nRj9U.rinpGNjq6.UgSSdblux(xi0Var2, Ads_i8, 2);
                                            i6 += Ads_i8;
                                        }
                                    }
                                    nRj9U.rinpGNjq6.ul9uLJUM(j, i, i6, i3, nRj9U.ETXmI);
                                    break;
                                }
                                Analytics_hLre3N.whjgU();
                                break;
                            case 1422270023:
                                if (str.equals("S_TEXT/UTF8")) {
                                    rj2oTU = rj2oTU(j2, 1000L, "%02d:%02d:%02d,%03d");
                                    i4 = 19;
                                    System.arraycopy(rj2oTU, 0, bArr, i4, rj2oTU.length);
                                    i5 = xi0Var.whjgU;
                                    while (true) {
                                        if (i5 < xi0Var.ezDzCv6) {
                                        }
                                        i5++;
                                    }
                                    nRj9U.rinpGNjq6.whjgU(xi0Var.ezDzCv6, xi0Var);
                                    i6 = i2 + xi0Var.ezDzCv6;
                                    if ((i & 268435456) != 0) {
                                    }
                                    nRj9U.rinpGNjq6.ul9uLJUM(j, i, i6, i3, nRj9U.ETXmI);
                                    break;
                                }
                                Analytics_hLre3N.whjgU();
                                break;
                            default:
                                Analytics_hLre3N.whjgU();
                                break;
                        }
                    }
                    EffectDef_ZbzY8.EdgpIq("Skipping subtitle sample with Ads_no duration.");
                }
            }
            i6 = i2;
            if ((i & 268435456) != 0) {
            }
            nRj9U.rinpGNjq6.ul9uLJUM(j, i, i6, i3, nRj9U.ETXmI);
        }
        this.UhKhm3qDn = true;
    }

    public final void QVd7WzeM(int i) {
        if (this.nccOKIk2y != null) {
            return;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 35);
        sb.append("Element ");
        sb.append(i);
        sb.append(" must be in an EditionEntry");
        throw y.f6rOkeW(null, sb.toString());
    }

    @Override // defpackage.A0HM74MYr
    public final void UgSSdblux(eDfWaj edfwaj) {
        if (this.UgSSdblux) {
            edfwaj = new dFMsijD(edfwaj, this.HFMOOd6dn);
        }
        this.ICM9sxe = edfwaj;
    }

    public final void VqSO4Lt() {
        this.M2b6zB = 0;
        this.WfEYtijf = 0;
        this.nATouEU = 0;
        this.OR3ZV9Ue = false;
        this.JYycKj = false;
        this.RJNeFuOXC = false;
        this.krCyMP = 0;
        this.IlzY9q = (byte) 0;
        this.bZnQgG = false;
        this.yzolvGg.u7AVZt5(0);
    }

    @Override // defpackage.A0HM74MYr
    public final void ezDzCv6() {
    }

    public final long f6rOkeW(long j) {
        long j2 = this.O6GpiiET;
        if (j2 != -9223372036854775807L) {
            return to0.LjzdkTaiR(j, j2, 1000L, RoundingMode.DOWN);
        }
        throw y.f6rOkeW(null, "Can't scale timecode prior to timecodeScale being set.");
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x008e, code lost:
    
        return false;
     */
    @Override // defpackage.A0HM74MYr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean l844Z(wxsYeFdA7 wxsyefda7) {
        pv pvVar = new pv(6, (byte) 0);
        CRHHlzuh cRHHlzuh = (CRHHlzuh) wxsyefda7;
        long j = cRHHlzuh.QVd7WzeM;
        long j2 = 1024;
        if (j != -1 && j <= 1024) {
            j2 = j;
        }
        xi0 xi0Var = (xi0) pvVar.QVd7WzeM;
        cRHHlzuh.wG8XtF(xi0Var.f6rOkeW, 0, 4, false);
        long vnhhF08tq = xi0Var.vnhhF08tq();
        pvVar.AAWjF6fH = 4;
        while (true) {
            if (vnhhF08tq != 440786851) {
                int i = (int) j2;
                int i2 = pvVar.AAWjF6fH + 1;
                pvVar.AAWjF6fH = i2;
                if (i2 == i) {
                    break;
                }
                cRHHlzuh.wG8XtF(xi0Var.f6rOkeW, 0, 1, false);
                vnhhF08tq = (xi0Var.f6rOkeW[0] & 255) | ((vnhhF08tq << 8) & (-256));
            } else {
                long yzolvGg = pvVar.yzolvGg(cRHHlzuh);
                long j3 = pvVar.AAWjF6fH;
                if (yzolvGg != Long.MIN_VALUE) {
                    long j4 = j3 + yzolvGg;
                    if (j == -1 || j4 < j) {
                        while (true) {
                            long j5 = pvVar.AAWjF6fH;
                            if (j5 < j4) {
                                if (pvVar.yzolvGg(cRHHlzuh) != Long.MIN_VALUE) {
                                    long yzolvGg2 = pvVar.yzolvGg(cRHHlzuh);
                                    if (yzolvGg2 < 0) {
                                        break;
                                    }
                                    if (yzolvGg2 != 0) {
                                        int i3 = (int) yzolvGg2;
                                        cRHHlzuh.f6rOkeW(i3, false);
                                        pvVar.AAWjF6fH += i3;
                                    }
                                } else {
                                    break;
                                }
                            } else if (j5 == j4) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // defpackage.A0HM74MYr
    public final void pCMOplmOO(long j, long j2) {
        this.w1oFEcp8 = -9223372036854775807L;
        this.EdgpIq = 0;
        onoHKt04 onohkt04 = this.tbvUv;
        onohkt04.l844Z = 0;
        onohkt04.whjgU.clear();
        k4sb4Rv k4sb4rv = onohkt04.ezDzCv6;
        k4sb4rv.f6rOkeW = 0;
        k4sb4rv.whjgU = 0;
        k4sb4Rv k4sb4rv2 = this.f6rOkeW;
        k4sb4rv2.f6rOkeW = 0;
        k4sb4rv2.whjgU = 0;
        VqSO4Lt();
        this.rDKpR1 = false;
        this.lfEweIeJ = -9223372036854775807L;
        this.j8bBm6Bc = -1;
        this.Nz1TwXGk = -1L;
        this.IexGxNR = -1L;
        if (!this.wG8XtF) {
            this.JDp16.clear();
        }
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.whjgU;
            if (i >= sparseArray.size()) {
                return;
            }
            lof8n lof8nVar = ((NRj9U) sparseArray.valueAt(i)).A05T2PMh;
            if (lof8nVar != null) {
                lof8nVar.whjgU = false;
                lof8nVar.ezDzCv6 = 0;
            }
            i++;
        }
    }

    public final void qLct9R1Ik(wxsYeFdA7 wxsyefda7, byte[] bArr, int i) {
        int length = bArr.length;
        int i2 = length + i;
        xi0 xi0Var = this.LyrUgTu;
        byte[] bArr2 = xi0Var.f6rOkeW;
        if (bArr2.length < i2) {
            byte[] copyOf = Arrays.copyOf(bArr, i2 + i);
            xi0Var.nccOKIk2y(copyOf.length, copyOf);
        } else {
            System.arraycopy(bArr, 0, bArr2, 0, length);
        }
        wxsyefda7.O6GpiiET(xi0Var.f6rOkeW, length, i);
        xi0Var.JDp16(0);
        xi0Var.YjE2wtb2(i2);
    }

    public final void wZgCypW(wxsYeFdA7 wxsyefda7, int i) {
        xi0 xi0Var = this.AAWjF6fH;
        if (xi0Var.ezDzCv6 >= i) {
            return;
        }
        byte[] bArr = xi0Var.f6rOkeW;
        if (bArr.length < i) {
            int length = bArr.length;
            xi0Var.efpUr(Math.max(length + length, i));
        }
        byte[] bArr2 = xi0Var.f6rOkeW;
        int i2 = xi0Var.ezDzCv6;
        wxsyefda7.O6GpiiET(bArr2, i2, i - i2);
        xi0Var.YjE2wtb2(i);
    }

    public final void whjgU() {
        if (!this.u7AVZt5) {
            return;
        }
        if (this.nxY6Wnl != -1 && !this.NypfFTf) {
            return;
        }
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.whjgU;
            if (i >= sparseArray.size()) {
                eDfWaj edfwaj = this.ICM9sxe;
                edfwaj.getClass();
                edfwaj.UhKhm3qDn();
                this.u7AVZt5 = false;
                return;
            }
            if (((NRj9U) sparseArray.valueAt(i)).VIhQS3) {
                return;
            } else {
                i++;
            }
        }
    }

    public final void yzolvGg(int i) {
        if (this.rDKpR1) {
            return;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 26);
        sb.append("Element ");
        sb.append(i);
        sb.append(" must be in a Cues");
        throw y.f6rOkeW(null, sb.toString());
    }

    public ATyKvngka() {
        this(new onoHKt04(), 2, RqQtPn.HFMOOd6dn);
    }
}
