package defpackage;

import java.Ads_io.EOFException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* loaded from: classes2.dex */
public final class vsJXf implements A0HM74MYr {
    public static final byte[] LyrUgTu;
    public static final byte[] wZgCypW;
    public jv67WtL AAWjF6fH;
    public eDfWaj HFMOOd6dn;
    public boolean QVd7WzeM;
    public long ezDzCv6;
    public int l844Z;
    public Y9v3dfF5 pCMOplmOO;
    public int ul9uLJUM;
    public boolean whjgU;
    public static final int[] ETXmI = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};
    public static final int[] yzolvGg = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};
    public final byte[] f6rOkeW = new byte[1];
    public int UgSSdblux = -1;
    public Y9v3dfF5 ADIKda = new pq0Rv();

    static {
        String str = to0.f6rOkeW;
        Charset charset = StandardCharsets.UTF_8;
        LyrUgTu = "#!AMR\n".getBytes(charset);
        wZgCypW = "#!AMR-WB\n".getBytes(charset);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x013c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x013d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00a1 A[Catch: EOFException -> 0x00fa, TryCatch #0 {EOFException -> 0x00fa, blocks: (B:39:0x006f, B:41:0x007f, B:49:0x00a1, B:50:0x00a6, B:54:0x00a4, B:64:0x00b8, B:65:0x00db, B:66:0x00dc, B:67:0x00f9), top: B:38:0x006f }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00a4 A[Catch: EOFException -> 0x00fa, TryCatch #0 {EOFException -> 0x00fa, blocks: (B:39:0x006f, B:41:0x007f, B:49:0x00a1, B:50:0x00a6, B:54:0x00a4, B:64:0x00b8, B:65:0x00db, B:66:0x00dc, B:67:0x00f9), top: B:38:0x006f }] */
    @Override // defpackage.A0HM74MYr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int HFMOOd6dn(wxsYeFdA7 wxsyefda7, Bds4du bds4du) {
        char c;
        this.pCMOplmOO.getClass();
        String str = to0.f6rOkeW;
        if (wxsyefda7.K9OlLG() == 0 && !f6rOkeW(wxsyefda7)) {
            throw y.f6rOkeW(null, "Could not find AMR header.");
        }
        boolean Ads_z = this.QVd7WzeM;
        int[] iArr = ETXmI;
        int[] iArr2 = yzolvGg;
        if (!Ads_z) {
            this.QVd7WzeM = true;
            boolean z2 = this.whjgU;
            String str2 = true != z2 ? "audio/amr" : "audio/amr-wb";
            String str3 = true != z2 ? "audio/3gpp" : "audio/amr-wb";
            int i = true != z2 ? 8000 : 16000;
            int i2 = z2 ? iArr2[8] : iArr[7];
            Y9v3dfF5 y9v3dfF5 = this.pCMOplmOO;
            f32 f32Var = new f32();
            f32Var.ul9uLJUM(str2);
            f32Var.l844Z(str3);
            f32Var.wZgCypW = i2;
            f32Var.lfEweIeJ = 1;
            f32Var.Nz1TwXGk = i;
            y9v3dfF5.l844Z(new i42(f32Var));
        }
        int i3 = this.l844Z;
        if (i3 == 0) {
            try {
                wxsyefda7.QVd7WzeM();
                byte[] bArr = this.f6rOkeW;
                wxsyefda7.kYyJL6z(bArr, 0, 1);
                byte Ads_b = bArr[0];
                if ((Ads_b & 131) > 0) {
                    StringBuilder sb = new StringBuilder(String.valueOf((int) Ads_b).length() + 38);
                    sb.append("Invalid padding bits for frame header ");
                    sb.append((int) Ads_b);
                    throw y.f6rOkeW(null, sb.toString());
                }
                boolean z3 = this.whjgU;
                int i4 = (Ads_b >> 3) & 15;
                if (z3) {
                    if (i4 >= 10) {
                        if (i4 > 13) {
                        }
                    }
                    i3 = !z3 ? iArr2[i4] : iArr[i4];
                    this.ul9uLJUM = i3;
                    this.l844Z = i3;
                    if (this.UgSSdblux == -1) {
                        this.UgSSdblux = i3;
                    }
                }
                if (!z3) {
                    if (i4 >= 12 && i4 <= 14) {
                    }
                    if (!z3) {
                    }
                    this.ul9uLJUM = i3;
                    this.l844Z = i3;
                    if (this.UgSSdblux == -1) {
                    }
                }
                String str4 = true != z3 ? "NB" : "WB";
                StringBuilder sb2 = new StringBuilder(String.valueOf(i4).length() + 26);
                sb2.append("Illegal AMR ");
                sb2.append(str4);
                sb2.append(" frame type ");
                sb2.append(i4);
                throw y.f6rOkeW(null, sb2.toString());
            } catch (EOFException unused) {
            }
        }
        int HFMOOd6dn = this.ADIKda.HFMOOd6dn(wxsyefda7, i3, true);
        if (HFMOOd6dn != -1) {
            int i5 = this.l844Z - HFMOOd6dn;
            this.l844Z = i5;
            if (i5 <= 0) {
                this.ADIKda.ul9uLJUM(this.ezDzCv6, 1, this.ul9uLJUM, 0, null);
                this.ezDzCv6 += 20000;
            }
            c = 0;
            if (this.AAWjF6fH == null) {
                jv67WtL jv67wtl = new jv67WtL(-9223372036854775807L, 0L);
                this.AAWjF6fH = jv67wtl;
                this.HFMOOd6dn.EdgpIq(jv67wtl);
            }
            return c != 65535 ? -1 : 0;
        }
        c = 65535;
        if (this.AAWjF6fH == null) {
        }
        if (c != 65535) {
        }
    }

    @Override // defpackage.A0HM74MYr
    public final void UgSSdblux(eDfWaj edfwaj) {
        this.HFMOOd6dn = edfwaj;
        Y9v3dfF5 l844Z = edfwaj.l844Z(0, 1);
        this.pCMOplmOO = l844Z;
        this.ADIKda = l844Z;
        edfwaj.UhKhm3qDn();
    }

    @Override // defpackage.A0HM74MYr
    public final void ezDzCv6() {
    }

    public final boolean f6rOkeW(wxsYeFdA7 wxsyefda7) {
        wxsyefda7.QVd7WzeM();
        byte[] bArr = LyrUgTu;
        int length = bArr.length;
        byte[] bArr2 = new byte[length];
        wxsyefda7.kYyJL6z(bArr2, 0, length);
        if (Arrays.equals(bArr2, bArr)) {
            this.whjgU = false;
            wxsyefda7.v1apS(bArr.length);
            return true;
        }
        wxsyefda7.QVd7WzeM();
        byte[] bArr3 = wZgCypW;
        int length2 = bArr3.length;
        byte[] bArr4 = new byte[length2];
        wxsyefda7.kYyJL6z(bArr4, 0, length2);
        if (!Arrays.equals(bArr4, bArr3)) {
            return false;
        }
        this.whjgU = true;
        wxsyefda7.v1apS(bArr3.length);
        return true;
    }

    @Override // defpackage.A0HM74MYr
    public final boolean l844Z(wxsYeFdA7 wxsyefda7) {
        return f6rOkeW(wxsyefda7);
    }

    @Override // defpackage.A0HM74MYr
    public final void pCMOplmOO(long j, long j2) {
        this.ezDzCv6 = 0L;
        this.ul9uLJUM = 0;
        this.l844Z = 0;
    }
}
