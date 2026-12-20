package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class w4hUodR9v implements Iterable, ySPXLQfd {
    public static final w4hUodR9v yzolvGg = new w4hUodR9v(0, 0, 0, null);
    public final long AAWjF6fH;
    public final long ADIKda;
    public final long[] ETXmI;
    public final long QVd7WzeM;

    public w4hUodR9v(long j, long j2, long j3, long[] jArr) {
        this.ADIKda = j;
        this.AAWjF6fH = j2;
        this.QVd7WzeM = j3;
        this.ETXmI = jArr;
    }

    public final w4hUodR9v ETXmI(w4hUodR9v w4huodr9v) {
        w4hUodR9v w4huodr9v2;
        long[] jArr;
        w4hUodR9v w4huodr9v3 = this;
        w4hUodR9v w4huodr9v4 = yzolvGg;
        if (w4huodr9v == w4huodr9v4) {
            return w4huodr9v3;
        }
        if (w4huodr9v3 == w4huodr9v4) {
            return w4huodr9v;
        }
        long j = w4huodr9v.QVd7WzeM;
        long j2 = w4huodr9v.QVd7WzeM;
        long[] jArr2 = w4huodr9v.ETXmI;
        long j3 = w4huodr9v.AAWjF6fH;
        long j4 = w4huodr9v.ADIKda;
        long j5 = w4huodr9v3.QVd7WzeM;
        long j6 = w4huodr9v3.AAWjF6fH;
        long j7 = w4huodr9v3.ADIKda;
        if (j == j5 && jArr2 == (jArr = w4huodr9v3.ETXmI)) {
            return new w4hUodR9v(j7 | j4, j6 | j3, j5, jArr);
        }
        int i = 0;
        long[] jArr3 = w4huodr9v3.ETXmI;
        if (jArr3 != null) {
            if (jArr2 != null) {
                for (long j8 : jArr2) {
                    w4huodr9v3 = w4huodr9v3.yzolvGg(j8);
                }
            }
            if (j3 != 0) {
                for (int i2 = 0; i2 < 64; i2++) {
                    if (((1 << i2) & j3) != 0) {
                        w4huodr9v3 = w4huodr9v3.yzolvGg(i2 + j2);
                    }
                }
            }
            if (j4 != 0) {
                while (i < 64) {
                    if (((1 << i) & j4) != 0) {
                        w4huodr9v3 = w4huodr9v3.yzolvGg(i + j2 + 64);
                    }
                    i++;
                }
            }
            return w4huodr9v3;
        }
        if (jArr3 != null) {
            w4huodr9v2 = w4huodr9v;
            for (long j9 : jArr3) {
                w4huodr9v2 = w4huodr9v2.yzolvGg(j9);
            }
        } else {
            w4huodr9v2 = w4huodr9v;
        }
        long j10 = w4huodr9v3.QVd7WzeM;
        if (j6 != 0) {
            for (int i3 = 0; i3 < 64; i3++) {
                if (((1 << i3) & j6) != 0) {
                    w4huodr9v2 = w4huodr9v2.yzolvGg(i3 + j10);
                }
            }
        }
        if (j7 != 0) {
            while (i < 64) {
                if (((1 << i) & j7) != 0) {
                    w4huodr9v2 = w4huodr9v2.yzolvGg(i + j10 + 64);
                }
                i++;
            }
        }
        return w4huodr9v2;
    }

    public final w4hUodR9v UgSSdblux(long j) {
        long[] jArr;
        int nccOKIk2y;
        long[] jArr2;
        long j2 = j - this.QVd7WzeM;
        if (EffectDef_kpF3wsvz.lfEweIeJ(j2, 0L) >= 0 && EffectDef_kpF3wsvz.lfEweIeJ(j2, 64L) < 0) {
            long j3 = 1 << ((int) j2);
            long j4 = this.AAWjF6fH;
            if ((j4 & j3) != 0) {
                return new w4hUodR9v(this.ADIKda, j4 & (~j3), this.QVd7WzeM, this.ETXmI);
            }
        } else if (EffectDef_kpF3wsvz.lfEweIeJ(j2, 64L) >= 0 && EffectDef_kpF3wsvz.lfEweIeJ(j2, 128L) < 0) {
            long j5 = 1 << (((int) j2) - 64);
            long j6 = this.ADIKda;
            if ((j6 & j5) != 0) {
                return new w4hUodR9v(j6 & (~j5), this.AAWjF6fH, this.QVd7WzeM, this.ETXmI);
            }
        } else if (EffectDef_kpF3wsvz.lfEweIeJ(j2, 0L) < 0 && (jArr = this.ETXmI) != null && (nccOKIk2y = EffectDef_p54LN8d.nccOKIk2y(j, jArr)) >= 0) {
            int length = jArr.length;
            int i = length - 1;
            if (i == 0) {
                jArr2 = null;
            } else {
                long[] jArr3 = new long[i];
                if (nccOKIk2y > 0) {
                    vgE25n5N.VIhQS3(jArr, jArr3, 0, 0, nccOKIk2y);
                }
                if (nccOKIk2y < i) {
                    vgE25n5N.VIhQS3(jArr, jArr3, nccOKIk2y, nccOKIk2y + 1, length);
                }
                jArr2 = jArr3;
            }
            return new w4hUodR9v(this.ADIKda, this.AAWjF6fH, this.QVd7WzeM, jArr2);
        }
        return this;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return EffectDef_swMCD5Wa.nccOKIk2y(new F1pewaX(this, null));
    }

    public final w4hUodR9v l844Z(w4hUodR9v w4huodr9v) {
        long[] jArr;
        w4hUodR9v w4huodr9v2 = this;
        w4hUodR9v w4huodr9v3 = yzolvGg;
        if (w4huodr9v == w4huodr9v3) {
            return w4huodr9v2;
        }
        if (w4huodr9v2 == w4huodr9v3) {
            return w4huodr9v3;
        }
        long j = w4huodr9v.QVd7WzeM;
        long j2 = w4huodr9v.QVd7WzeM;
        long[] jArr2 = w4huodr9v.ETXmI;
        long j3 = w4huodr9v.AAWjF6fH;
        long j4 = w4huodr9v.ADIKda;
        long j5 = w4huodr9v2.QVd7WzeM;
        if (j == j5 && jArr2 == (jArr = w4huodr9v2.ETXmI)) {
            return new w4hUodR9v(w4huodr9v2.ADIKda & (~j4), w4huodr9v2.AAWjF6fH & (~j3), j5, jArr);
        }
        if (jArr2 != null) {
            for (long j6 : jArr2) {
                w4huodr9v2 = w4huodr9v2.UgSSdblux(j6);
            }
        }
        if (j3 != 0) {
            for (int i = 0; i < 64; i++) {
                if (((1 << i) & j3) != 0) {
                    w4huodr9v2 = w4huodr9v2.UgSSdblux(i + j2);
                }
            }
        }
        if (j4 != 0) {
            for (int i2 = 0; i2 < 64; i2++) {
                if (((1 << i2) & j4) != 0) {
                    w4huodr9v2 = w4huodr9v2.UgSSdblux(i2 + j2 + 64);
                }
            }
        }
        return w4huodr9v2;
    }

    public final boolean pCMOplmOO(long j) {
        long[] jArr;
        long j2 = j - this.QVd7WzeM;
        return (EffectDef_kpF3wsvz.lfEweIeJ(j2, 0L) < 0 || EffectDef_kpF3wsvz.lfEweIeJ(j2, 64L) >= 0) ? (EffectDef_kpF3wsvz.lfEweIeJ(j2, 64L) < 0 || EffectDef_kpF3wsvz.lfEweIeJ(j2, 128L) >= 0) ? EffectDef_kpF3wsvz.lfEweIeJ(j2, 0L) <= 0 && (jArr = this.ETXmI) != null && EffectDef_p54LN8d.nccOKIk2y(j, jArr) >= 0 : ((1 << (((int) j2) + (-64))) & this.ADIKda) != 0 : ((1 << ((int) j2)) & this.AAWjF6fH) != 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(" [");
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(this, 10));
        Iterator it = iterator();
        while (it.hasNext()) {
            arrayList.add(String.valueOf(((Number) it.next()).longValue()));
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append((CharSequence) "");
        int size = arrayList.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = arrayList.get(i2);
            i++;
            if (i > 1) {
                sb2.append((CharSequence) ", ");
            }
            if (obj != null ? obj instanceof CharSequence : true) {
                sb2.append((CharSequence) obj);
            } else if (obj instanceof Character) {
                sb2.append(((Character) obj).charValue());
            } else {
                sb2.append((CharSequence) obj.toString());
            }
        }
        sb2.append((CharSequence) "");
        sb.append(sb2.toString());
        sb.append(']');
        return sb.toString();
    }

    public final w4hUodR9v yzolvGg(long j) {
        long j2;
        long j3;
        long[] jArr;
        long[] jArr2;
        int i;
        long j4;
        long j5 = this.QVd7WzeM;
        long j6 = j - j5;
        long j7 = 0;
        int lfEweIeJ = EffectDef_kpF3wsvz.lfEweIeJ(j6, 0L);
        long j8 = this.AAWjF6fH;
        if (lfEweIeJ < 0 || EffectDef_kpF3wsvz.lfEweIeJ(j6, 64L) >= 0) {
            int lfEweIeJ2 = EffectDef_kpF3wsvz.lfEweIeJ(j6, 64L);
            long j9 = this.ADIKda;
            int i2 = 64;
            if (lfEweIeJ2 < 0 || EffectDef_kpF3wsvz.lfEweIeJ(j6, 128L) >= 0) {
                int lfEweIeJ3 = EffectDef_kpF3wsvz.lfEweIeJ(j6, 128L);
                long[] jArr3 = this.ETXmI;
                if (lfEweIeJ3 < 0) {
                    if (jArr3 == null) {
                        return new w4hUodR9v(this.ADIKda, this.AAWjF6fH, this.QVd7WzeM, new long[]{j});
                    }
                    int nccOKIk2y = EffectDef_p54LN8d.nccOKIk2y(j, jArr3);
                    if (nccOKIk2y < 0) {
                        int i3 = -(nccOKIk2y + 1);
                        int length = jArr3.length;
                        long[] jArr4 = new long[length + 1];
                        vgE25n5N.VIhQS3(jArr3, jArr4, 0, 0, i3);
                        vgE25n5N.VIhQS3(jArr3, jArr4, i3 + 1, i3, length);
                        jArr4[i3] = j;
                        return new w4hUodR9v(this.ADIKda, this.AAWjF6fH, this.QVd7WzeM, jArr4);
                    }
                } else if (!pCMOplmOO(j)) {
                    long j10 = ((j + 1) / 64) * 64;
                    if (EffectDef_kpF3wsvz.lfEweIeJ(j10, 0L) < 0) {
                        j10 = 9223372036854775680L;
                    }
                    long j11 = j9;
                    UI_uv0 uv0Var = null;
                    while (true) {
                        if (EffectDef_kpF3wsvz.lfEweIeJ(j5, j10) >= 0) {
                            j2 = j5;
                            j3 = j8;
                            break;
                        }
                        if (j8 != j7) {
                            if (uv0Var == null) {
                                uv0Var = new UI_uv0(jArr3);
                            }
                            int i4 = 0;
                            i = i2;
                            while (i4 < i) {
                                if ((j8 & (1 << i4)) != j7) {
                                    j4 = j7;
                                    ((QZ8CF82G) uv0Var.AAWjF6fH).f6rOkeW(i4 + j5);
                                } else {
                                    j4 = j7;
                                }
                                i4++;
                                j7 = j4;
                            }
                        } else {
                            i = i2;
                        }
                        long j12 = j7;
                        if (j11 == j12) {
                            j2 = j10;
                            j3 = j12;
                            break;
                        }
                        j5 += 64;
                        j7 = j12;
                        j8 = j11;
                        i2 = i;
                        j11 = j7;
                    }
                    if (uv0Var != null) {
                        QZ8CF82G qz8cf82g = (QZ8CF82G) uv0Var.AAWjF6fH;
                        int i5 = qz8cf82g.whjgU;
                        if (i5 == 0) {
                            jArr2 = null;
                        } else {
                            long[] jArr5 = new long[i5];
                            long[] jArr6 = qz8cf82g.f6rOkeW;
                            for (int i6 = 0; i6 < i5; i6++) {
                                jArr5[i6] = jArr6[i6];
                            }
                            jArr2 = jArr5;
                        }
                        if (jArr2 != null) {
                            jArr = jArr2;
                            return new w4hUodR9v(j11, j3, j2, jArr).yzolvGg(j);
                        }
                    }
                    jArr = jArr3;
                    return new w4hUodR9v(j11, j3, j2, jArr).yzolvGg(j);
                }
            } else {
                long j13 = 1 << (((int) j6) - 64);
                if ((j9 & j13) == 0) {
                    return new w4hUodR9v(j9 | j13, this.AAWjF6fH, this.QVd7WzeM, this.ETXmI);
                }
            }
        } else {
            long j14 = 1 << ((int) j6);
            if ((j8 & j14) == 0) {
                return new w4hUodR9v(this.ADIKda, j8 | j14, this.QVd7WzeM, this.ETXmI);
            }
        }
        return this;
    }
}
