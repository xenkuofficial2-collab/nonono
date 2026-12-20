package defpackage;

import java.math.RoundingMode;
import org.mozilla.javascript.Token;

/* loaded from: classes2.dex */
public final class q implements r {
    public long AAWjF6fH;
    public int ADIKda;
    public long ETXmI;
    public final int HFMOOd6dn;
    public int QVd7WzeM;
    public final xi0 UgSSdblux;
    public final u ezDzCv6;
    public final eDfWaj f6rOkeW;
    public final byte[] l844Z;
    public final i42 pCMOplmOO;
    public final int ul9uLJUM;
    public final Y9v3dfF5 whjgU;
    public static final int[] yzolvGg = {-1, -1, -1, -1, 2, 4, 6, 8, -1, -1, -1, -1, 2, 4, 6, 8};
    public static final int[] LyrUgTu = {7, 8, 9, 10, 11, 12, 13, 14, 16, 17, 19, 21, 23, 25, 28, 31, 34, 37, 41, 45, 50, 55, 60, 66, 73, 80, 88, 97, Token.COLON, Token.SWITCH, 130, Token.SETPROP_OP, Token.LET, Token.TAGGED_TEMPLATE_LITERAL, 190, 209, 230, 253, 279, 307, 337, 371, 408, 449, 494, 544, 598, 658, 724, 796, 876, 963, 1060, 1166, 1282, 1411, 1552, 1707, 1878, 2066, 2272, 2499, 2749, 3024, 3327, 3660, 4026, 4428, 4871, 5358, 5894, 6484, 7132, 7845, 8630, 9493, 10442, 11487, 12635, 13899, 15289, 16818, 18500, 20350, 22385, 24623, 27086, 29794, 32767};

    public q(eDfWaj edfwaj, Y9v3dfF5 y9v3dfF5, u uVar) {
        this.f6rOkeW = edfwaj;
        this.whjgU = y9v3dfF5;
        this.ezDzCv6 = uVar;
        int i = uVar.whjgU;
        int max = Math.max(1, i / 10);
        this.HFMOOd6dn = max;
        xi0 xi0Var = new xi0((byte[]) uVar.UgSSdblux);
        xi0Var.HyZdy();
        int HyZdy = xi0Var.HyZdy();
        this.ul9uLJUM = HyZdy;
        int i2 = uVar.f6rOkeW;
        int i3 = uVar.ezDzCv6;
        int ezDzCv6 = x81uH1X.ezDzCv6(i3 - (i2 * 4), 8, uVar.ul9uLJUM * i2, 1);
        if (HyZdy != ezDzCv6) {
            throw y.f6rOkeW(null, x81uH1X.pCMOplmOO(ezDzCv6, HyZdy, "Expected frames per block: ", "; got: ", new StringBuilder(String.valueOf(ezDzCv6).length() + 34 + String.valueOf(HyZdy).length())));
        }
        String str = to0.f6rOkeW;
        int i4 = ((max + HyZdy) - 1) / HyZdy;
        this.l844Z = new byte[i4 * i3];
        this.UgSSdblux = new xi0((HyZdy + HyZdy) * i2 * i4);
        int i5 = ((i3 * i) * 8) / HyZdy;
        f32 f32Var = new f32();
        f32Var.l844Z("audio/raw");
        f32Var.pCMOplmOO = i5;
        f32Var.ADIKda = i5;
        f32Var.wZgCypW = (max + max) * i2;
        f32Var.lfEweIeJ = i2;
        int i6 = uVar.l844Z;
        f32Var.j8bBm6Bc = i6 != 0 ? i6 << 2 : -1;
        f32Var.Nz1TwXGk = i;
        f32Var.IexGxNR = 2;
        this.pCMOplmOO = new i42(f32Var);
    }

    @Override // defpackage.r
    public final void HFMOOd6dn(long j) {
        this.ADIKda = 0;
        this.AAWjF6fH = j;
        this.QVd7WzeM = 0;
        this.ETXmI = 0L;
    }

    public final void ezDzCv6(int i) {
        u uVar = this.ezDzCv6;
        long LjzdkTaiR = this.AAWjF6fH + to0.LjzdkTaiR(this.ETXmI, 1000000L, uVar.whjgU, RoundingMode.DOWN);
        int i2 = (i + i) * uVar.f6rOkeW;
        this.whjgU.ul9uLJUM(LjzdkTaiR, 1, i2, this.QVd7WzeM - i2, null);
        this.ETXmI += i;
        this.QVd7WzeM -= i2;
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0045 A[ADDED_TO_REGION, EDGE_INSN: B:49:0x0045->B:14:0x0045 BREAK  A[LOOP:0: B:5:0x0024->B:11:0x003f], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0028  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:9:0x003c -> B:3:0x0021). Please report as a decompilation issue!!! */
    @Override // defpackage.r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean f6rOkeW(defpackage.wxsYeFdA7 r25, long r26) {
        /*
            Method dump skipped, instructions count: 326
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q.f6rOkeW(wxsYeFdA7, long):boolean");
    }

    @Override // defpackage.r
    public final void whjgU(int i, long j) {
        this.f6rOkeW.EdgpIq(new v(this.ezDzCv6, this.ul9uLJUM, i, j));
        this.whjgU.l844Z(this.pCMOplmOO);
    }
}
