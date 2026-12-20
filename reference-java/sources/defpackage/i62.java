package defpackage;

import android.util.LongSparseArray;
import java.nio.ByteBuffer;
import java.util.List;

/* loaded from: classes2.dex */
public final class i62 implements u62 {
    public boolean AAWjF6fH;
    public boolean ADIKda;
    public byte[] HFMOOd6dn;
    public final int UgSSdblux;
    public final n62 f6rOkeW;
    public long pCMOplmOO;
    public final n62 whjgU;
    public final ax1 ezDzCv6 = new ax1();
    public final xs1 ul9uLJUM = new xs1(1);
    public final LongSparseArray l844Z = new LongSparseArray();

    public i62(n62 n62Var, n62 n62Var2, i42 i42Var) {
        this.f6rOkeW = n62Var;
        this.whjgU = n62Var2;
        int i = i42Var.VqSO4Lt;
        this.UgSSdblux = i != -1 ? i + 2 : 18;
        this.pCMOplmOO = -9223372036854775807L;
    }

    @Override // defpackage.u62
    public final void ETXmI() {
        this.f6rOkeW.ETXmI();
        if (this.ADIKda) {
            return;
        }
        this.whjgU.ETXmI();
    }

    @Override // defpackage.u62
    public final boolean UgSSdblux() {
        return this.f6rOkeW.UgSSdblux();
    }

    @Override // defpackage.u62
    public final int f6rOkeW(long j) {
        return this.f6rOkeW.f6rOkeW(j);
    }

    @Override // defpackage.u62
    public final int l844Z() {
        return this.f6rOkeW.l844Z();
    }

    @Override // defpackage.u62
    public final int whjgU(ax1 ax1Var, xs1 xs1Var, int i) {
        int i2;
        byte[] bArr;
        int i3;
        int i4;
        int whjgU = this.f6rOkeW.whjgU(ax1Var, xs1Var, i);
        int i5 = -4;
        if (whjgU != -4) {
            return whjgU;
        }
        int i6 = 4;
        if (!xs1Var.ezDzCv6(4) && (i & 4) == 0) {
            boolean Ads_z = true;
            if ((i & 1) == 0 && !this.ADIKda) {
                long j = xs1Var.l844Z;
                boolean z2 = this.AAWjF6fH;
                byte[] bArr2 = null;
                LongSparseArray longSparseArray = this.l844Z;
                if (!z2) {
                    while (true) {
                        xs1 xs1Var2 = this.ul9uLJUM;
                        xs1Var2.f6rOkeW();
                        n62 n62Var = this.whjgU;
                        ax1 ax1Var2 = this.ezDzCv6;
                        int whjgU2 = n62Var.whjgU(ax1Var2, xs1Var2, 0);
                        if (whjgU2 == -3) {
                            break;
                        }
                        if (whjgU2 != -5) {
                            if (xs1Var2.ezDzCv6(i6)) {
                                this.AAWjF6fH = Ads_z;
                                break;
                            }
                            long j2 = xs1Var2.l844Z;
                            i2 = i5;
                            long j3 = this.pCMOplmOO;
                            if (j3 != -9223372036854775807L && j2 < j3) {
                                this.ADIKda = Ads_z;
                                longSparseArray.clear();
                                this.HFMOOd6dn = bArr2;
                            }
                            this.pCMOplmOO = j2;
                            ByteBuffer byteBuffer = xs1Var2.ul9uLJUM;
                            if (!this.ADIKda && byteBuffer != null) {
                                xs1Var2.UgSSdblux();
                                i42 i42Var = ax1Var2.ADIKda;
                                if (i42Var != null) {
                                    int i7 = 0;
                                    i3 = 0;
                                    while (true) {
                                        List list = i42Var.qLct9R1Ik;
                                        if (i7 >= list.size()) {
                                            break;
                                        }
                                        i3 += ((byte[]) list.get(i7)).length;
                                        i7++;
                                    }
                                } else {
                                    i3 = 0;
                                }
                                byte[] bArr3 = new byte[byteBuffer.remaining() + i3];
                                if (i42Var != null) {
                                    int Ads_i8 = 0;
                                    i4 = 0;
                                    while (true) {
                                        List list2 = i42Var.qLct9R1Ik;
                                        if (Ads_i8 >= list2.size()) {
                                            break;
                                        }
                                        byte[] bArr4 = (byte[]) list2.get(Ads_i8);
                                        int length = bArr4.length;
                                        System.arraycopy(bArr4, 0, bArr3, i4, length);
                                        i4 += length;
                                        Ads_i8++;
                                    }
                                } else {
                                    i4 = 0;
                                }
                                byteBuffer.get(bArr3, i4, byteBuffer.remaining());
                                longSparseArray.put(j2, bArr3);
                                while (longSparseArray.size() > this.UgSSdblux) {
                                    longSparseArray.removeAt(0);
                                }
                            }
                            if (j2 > j) {
                                break;
                            }
                            i5 = i2;
                            i6 = 4;
                            Ads_z = true;
                            bArr2 = null;
                        }
                    }
                }
                i2 = i5;
                long j4 = xs1Var.l844Z;
                int size = longSparseArray.size();
                while (true) {
                    size--;
                    if (size < 0) {
                        bArr = null;
                        break;
                    }
                    if (longSparseArray.keyAt(size) <= j4) {
                        bArr = (byte[]) longSparseArray.valueAt(size);
                        break;
                    }
                }
                if (bArr != null) {
                    this.HFMOOd6dn = bArr;
                }
                byte[] bArr5 = this.HFMOOd6dn;
                if (bArr5 == null) {
                    return i2;
                }
                int length2 = bArr5.length;
                ByteBuffer byteBuffer2 = xs1Var.UgSSdblux;
                if (byteBuffer2 == null || byteBuffer2.capacity() < length2) {
                    xs1Var.UgSSdblux = ByteBuffer.allocate(length2);
                } else {
                    xs1Var.UgSSdblux.clear();
                }
                xs1Var.UgSSdblux.put(bArr5);
                xs1Var.f6rOkeW = 268435456 | xs1Var.f6rOkeW;
                return i2;
            }
        }
        return -4;
    }
}
