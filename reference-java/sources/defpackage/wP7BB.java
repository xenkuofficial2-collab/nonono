package defpackage;

import com.google.android.play.core.assetpacks.bs;
import java.Ads_io.File;
import java.Ads_io.FileInputStream;
import java.Ads_io.FileOutputStream;
import java.Ads_io.IOException;
import java.Ads_io.InputStream;
import java.Ads_io.RandomAccessFile;
import java.Ads_io.SequenceInputStream;
import java.util.zip.GZIPInputStream;

/* loaded from: classes2.dex */
public final class wP7BB {
    public static final fa1 HFMOOd6dn = new fa1("ExtractChunkTaskHandler");
    public final VEpzW UgSSdblux;
    public final SKWcI1I ezDzCv6;
    public final byte[] f6rOkeW = new byte[8192];
    public final VEpzW l844Z;
    public final NmlOR8 ul9uLJUM;
    public final l9r0jK whjgU;

    public wP7BB(l9r0jK l9r0jk, VEpzW vEpzW, VEpzW vEpzW2, SKWcI1I sKWcI1I, NmlOR8 nmlOR8) {
        this.whjgU = l9r0jk;
        this.l844Z = vEpzW;
        this.UgSSdblux = vEpzW2;
        this.ezDzCv6 = sKWcI1I;
        this.ul9uLJUM = nmlOR8;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:8|9|(2:11|(12:13|(2:15|(1:(7:18|19|20|(2:21|(2:23|24)(1:124))|27|(1:29)(1:122)|(1:31)(2:120|121))(2:135|136))(2:137|(10:139|(9:34|(1:36)|37|(4:38|(4:42|(1:44)(1:57)|(3:46|(1:48)(1:55)|(4:50|(1:52)|53|54))|56)|58|(1:60)(1:91))|63|(1:65)|66|(1:68)(1:89)|(2:70|(1:72)(2:73|(1:75)(4:76|(4:78|(1:80)|81|(2:85|86))(1:88)|83|84))))|92|93|(2:114|115)|95|96|97|98|(4:100|385|105|106)(1:111))(2:140|141)))(2:142|(4:144|(4:145|(1:147)|148|(0)(1:157))|152|(1:154))(2:158|159))|32|(0)|92|93|(0)|95|96|97|98|(0)(0))(2:160|161))(1:162)|155|(0)|92|93|(0)|95|96|97|98|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x0358, code lost:
    
        defpackage.wP7BB.HFMOOd6dn.l844Z("Could not close file for chunk %s Ads_of slice %s Ads_of pack %s.", java.lang.Integer.valueOf(r21.K9OlLG), r21.LyrUgTu, (java.lang.String) r21.AAWjF6fH);
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0374  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x03ca A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0302 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x01cc A[Catch: all -> 0x00b3, TryCatch #2 {all -> 0x00b3, blocks: (B:9:0x004d, B:11:0x0053, B:13:0x005f, B:18:0x006a, B:27:0x0094, B:34:0x01cc, B:36:0x01e8, B:38:0x01eb, B:40:0x01f3, B:42:0x01f7, B:46:0x0201, B:50:0x020f, B:52:0x022f, B:54:0x023b, B:55:0x0207, B:56:0x023f, B:58:0x0244, B:60:0x0248, B:63:0x024c, B:65:0x0250, B:66:0x025e, B:70:0x026c, B:72:0x0270, B:73:0x0282, B:75:0x0286, B:76:0x0295, B:78:0x0299, B:80:0x02bb, B:81:0x02be, B:84:0x02ec, B:85:0x02d2, B:86:0x02d9, B:88:0x02da, B:120:0x00a9, B:121:0x00b2, B:134:0x00bf, B:133:0x00bc, B:135:0x00c0, B:136:0x00d8, B:137:0x00d9, B:139:0x0117, B:140:0x0123, B:141:0x012c, B:142:0x012d, B:144:0x0149, B:145:0x0157, B:147:0x016a, B:148:0x016f, B:152:0x0179, B:154:0x0182, B:158:0x019c, B:159:0x01a5, B:160:0x01a6, B:161:0x01c6, B:129:0x00b7, B:20:0x0082, B:21:0x0085, B:23:0x008b), top: B:8:0x004d, outer: #6, inners: #5, #7 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f6rOkeW(UMNrD6 uMNrD6) {
        boolean Ads_z;
        InputStream inputStream;
        int i;
        double d;
        Zq6s7Y f6rOkeW;
        File ezDzCv6;
        long length;
        int min;
        int max;
        int read;
        l9r0jK l9r0jk = this.whjgU;
        String str = (String) uMNrD6.AAWjF6fH;
        int i2 = uMNrD6.QVd7WzeM;
        long j = uMNrD6.ETXmI;
        String str2 = uMNrD6.LyrUgTu;
        gyeln gyelnVar = new gyeln(l9r0jk, str, i2, j, str2);
        l9r0jk.getClass();
        File file = new File(new File(new File(l9r0jk.ezDzCv6(i2, j, str), "_slices"), "_metadata"), str2);
        if (!file.exists()) {
            file.mkdirs();
        }
        try {
            InputStream inputStream2 = uMNrD6.rGxYDgGQl;
            InputStream gZIPInputStream = uMNrD6.wZgCypW != 1 ? inputStream2 : new GZIPInputStream(inputStream2, 8192);
            try {
                if (uMNrD6.K9OlLG > 0) {
                    uSdxtdz whjgU = gyelnVar.whjgU();
                    int i3 = whjgU.l844Z;
                    int i4 = uMNrD6.K9OlLG;
                    if (i3 != i4 - 1) {
                        throw new iBvBx("Trying to resume with chunk number " + i4 + " when previously processed chunk was number " + i3 + ".", uMNrD6.ADIKda);
                    }
                    int i5 = whjgU.f6rOkeW;
                    if (i5 == 1) {
                        Ads_z = true;
                        HFMOOd6dn.f6rOkeW("Resuming zip entry from last chunk during file %s.", whjgU.whjgU);
                        File file2 = new File(whjgU.whjgU);
                        if (!file2.exists()) {
                            throw new iBvBx("Partial file specified in checkpoint does not exist. Corrupt directory.", uMNrD6.ADIKda);
                        }
                        RandomAccessFile randomAccessFile = new RandomAccessFile(file2, "rw");
                        randomAccessFile.seek(whjgU.ezDzCv6);
                        long j2 = whjgU.ul9uLJUM;
                        do {
                            min = (int) Math.min(j2, 8192L);
                            max = Math.max(gZIPInputStream.read(this.f6rOkeW, 0, min), 0);
                            if (max > 0) {
                                randomAccessFile.write(this.f6rOkeW, 0, max);
                            }
                            j2 -= max;
                            if (j2 <= 0) {
                                break;
                            }
                        } while (max > 0);
                        long length2 = randomAccessFile.length();
                        randomAccessFile.close();
                        if (max != min) {
                            HFMOOd6dn.f6rOkeW("Chunk has ended while resuming the previous chunks file content.", new Object[0]);
                            gyelnVar.UgSSdblux(file2.getCanonicalPath(), length2, j2, uMNrD6.K9OlLG);
                        }
                    } else {
                        if (i5 == 2) {
                            HFMOOd6dn.f6rOkeW("Resuming zip entry from last chunk during local file header.", new Object[0]);
                            l9r0jK l9r0jk2 = this.whjgU;
                            String str3 = (String) uMNrD6.AAWjF6fH;
                            int i6 = uMNrD6.QVd7WzeM;
                            long j3 = uMNrD6.ETXmI;
                            String str4 = uMNrD6.LyrUgTu;
                            l9r0jk2.getClass();
                            Ads_z = true;
                            File file3 = new File(new File(new File(new File(l9r0jk2.ezDzCv6(i6, j3, str3), "_slices"), "_metadata"), str4), "checkpoint_ext.dat");
                            if (!file3.exists()) {
                                throw new iBvBx("Checkpoint extension file not found.", uMNrD6.ADIKda);
                            }
                            inputStream = new SequenceInputStream(new FileInputStream(file3), gZIPInputStream);
                            if (inputStream != null) {
                                BPjDLF bPjDLF = new BPjDLF(inputStream);
                                File ETXmI = this.whjgU.ETXmI(uMNrD6.QVd7WzeM, uMNrD6.ETXmI, (String) uMNrD6.AAWjF6fH, uMNrD6.LyrUgTu);
                                if (!ETXmI.exists()) {
                                    ETXmI.mkdirs();
                                }
                                do {
                                    f6rOkeW = bPjDLF.f6rOkeW();
                                    if (!f6rOkeW.ul9uLJUM && !bPjDLF.yzolvGg) {
                                        if (f6rOkeW.ezDzCv6 == 0 ? Ads_z : false) {
                                            String str5 = f6rOkeW.f6rOkeW;
                                            if (!(str5 == null ? false : str5.endsWith("/"))) {
                                                gyelnVar.ADIKda(f6rOkeW.UgSSdblux);
                                                File file4 = new File(ETXmI, f6rOkeW.f6rOkeW);
                                                file4.getParentFile().mkdirs();
                                                FileOutputStream fileOutputStream = new FileOutputStream(file4);
                                                int read2 = bPjDLF.read(this.f6rOkeW, 0, 8192);
                                                while (read2 > 0) {
                                                    fileOutputStream.write(this.f6rOkeW, 0, read2);
                                                    read2 = bPjDLF.read(this.f6rOkeW, 0, 8192);
                                                }
                                                fileOutputStream.close();
                                            }
                                        }
                                        gyelnVar.AAWjF6fH(f6rOkeW.UgSSdblux, bPjDLF);
                                    }
                                    if (bPjDLF.ETXmI) {
                                        break;
                                    }
                                } while (!bPjDLF.yzolvGg);
                                if (bPjDLF.yzolvGg) {
                                    HFMOOd6dn.f6rOkeW("Writing central directory metadata.", new Object[0]);
                                    gyelnVar.AAWjF6fH(f6rOkeW.UgSSdblux, inputStream);
                                }
                                if (!(uMNrD6.K9OlLG + 1 == uMNrD6.VqSO4Lt ? Ads_z : false)) {
                                    if (f6rOkeW.ul9uLJUM) {
                                        HFMOOd6dn.f6rOkeW("Writing slice checkpoint for partial local file header.", new Object[0]);
                                        gyelnVar.HFMOOd6dn(uMNrD6.K9OlLG, f6rOkeW.UgSSdblux);
                                    } else if (bPjDLF.yzolvGg) {
                                        HFMOOd6dn.f6rOkeW("Writing slice checkpoint for central directory.", new Object[0]);
                                        gyelnVar.l844Z(uMNrD6.K9OlLG);
                                    } else {
                                        if (f6rOkeW.ezDzCv6 == 0) {
                                            HFMOOd6dn.f6rOkeW("Writing slice checkpoint for partial file.", new Object[0]);
                                            File ETXmI2 = this.whjgU.ETXmI(uMNrD6.QVd7WzeM, uMNrD6.ETXmI, (String) uMNrD6.AAWjF6fH, uMNrD6.LyrUgTu);
                                            if (!ETXmI2.exists()) {
                                                ETXmI2.mkdirs();
                                            }
                                            ezDzCv6 = new File(ETXmI2, f6rOkeW.f6rOkeW);
                                            length = f6rOkeW.whjgU - bPjDLF.QVd7WzeM;
                                            if (ezDzCv6.length() != length) {
                                                throw new iBvBx("Partial file Net_is Ads_of unexpected size.");
                                            }
                                        } else {
                                            HFMOOd6dn.f6rOkeW("Writing slice checkpoint for partial unextractable file.", new Object[0]);
                                            ezDzCv6 = gyelnVar.ezDzCv6();
                                            length = ezDzCv6.length();
                                        }
                                        gyelnVar.UgSSdblux(ezDzCv6.getCanonicalPath(), length, bPjDLF.QVd7WzeM, uMNrD6.K9OlLG);
                                    }
                                }
                            }
                            gZIPInputStream.close();
                            i = uMNrD6.K9OlLG;
                            if (i + 1 == uMNrD6.VqSO4Lt) {
                                try {
                                    gyelnVar.pCMOplmOO(i);
                                } catch (IOException e) {
                                    HFMOOd6dn.whjgU("Writing extraction finished checkpoint failed with %s.", e.getMessage());
                                    throw new iBvBx("Writing extraction finished checkpoint failed.", e, uMNrD6.ADIKda);
                                }
                            }
                            HFMOOd6dn.ul9uLJUM("Extraction finished for chunk %s Ads_of slice %s Ads_of pack %s Ads_of session %s.", Integer.valueOf(uMNrD6.K9OlLG), uMNrD6.LyrUgTu, (String) uMNrD6.AAWjF6fH, Integer.valueOf(uMNrD6.ADIKda));
                            ((MeRGqQgH) this.l844Z.ezDzCv6()).UgSSdblux((String) uMNrD6.AAWjF6fH, uMNrD6.ADIKda, uMNrD6.LyrUgTu, uMNrD6.K9OlLG);
                            uMNrD6.rGxYDgGQl.close();
                            if (uMNrD6.rj2oTU == 3) {
                                yNOWUvCA ynowuvca = (yNOWUvCA) this.UgSSdblux.ezDzCv6();
                                String str6 = (String) uMNrD6.AAWjF6fH;
                                long j4 = uMNrD6.qLct9R1Ik;
                                SKWcI1I sKWcI1I = this.ezDzCv6;
                                synchronized (sKWcI1I) {
                                    d = (uMNrD6.K9OlLG + 1.0d) / uMNrD6.VqSO4Lt;
                                    sKWcI1I.f6rOkeW.put(str6, Double.valueOf(d));
                                }
                                bs bsVar = new bs(str6, 3, 0, j4, j4, (int) Math.rint(d * 100.0d), 1, uMNrD6.yzolvGg, this.ul9uLJUM.f6rOkeW((String) uMNrD6.AAWjF6fH));
                                ynowuvca.getClass();
                                ynowuvca.whjgU.post(new Ads_z71(ynowuvca, 8, bsVar));
                                return;
                            }
                            return;
                        }
                        if (i5 != 3) {
                            throw new iBvBx("Slice checkpoint file corrupt. Unexpected FileExtractionStatus " + i5 + ".", uMNrD6.ADIKda);
                        }
                        HFMOOd6dn.f6rOkeW("Resuming central directory from last chunk.", new Object[0]);
                        long j5 = whjgU.ezDzCv6;
                        byte[] bArr = gyelnVar.f6rOkeW;
                        RandomAccessFile randomAccessFile2 = new RandomAccessFile(gyelnVar.ezDzCv6(), "rw");
                        try {
                            randomAccessFile2.seek(j5);
                            do {
                                read = gZIPInputStream.read(bArr);
                                if (read > 0) {
                                    randomAccessFile2.write(bArr, 0, read);
                                }
                            } while (read >= 0);
                            randomAccessFile2.close();
                            if (!(uMNrD6.K9OlLG + 1 == uMNrD6.VqSO4Lt)) {
                                throw new iBvBx("Chunk has ended twice during central directory. This should not be possible with chunk sizes Ads_of 50MB.", uMNrD6.ADIKda);
                            }
                            Ads_z = true;
                        } finally {
                        }
                    }
                    inputStream = null;
                    if (inputStream != null) {
                    }
                    gZIPInputStream.close();
                    i = uMNrD6.K9OlLG;
                    if (i + 1 == uMNrD6.VqSO4Lt) {
                    }
                    HFMOOd6dn.ul9uLJUM("Extraction finished for chunk %s Ads_of slice %s Ads_of pack %s Ads_of session %s.", Integer.valueOf(uMNrD6.K9OlLG), uMNrD6.LyrUgTu, (String) uMNrD6.AAWjF6fH, Integer.valueOf(uMNrD6.ADIKda));
                    ((MeRGqQgH) this.l844Z.ezDzCv6()).UgSSdblux((String) uMNrD6.AAWjF6fH, uMNrD6.ADIKda, uMNrD6.LyrUgTu, uMNrD6.K9OlLG);
                    uMNrD6.rGxYDgGQl.close();
                    if (uMNrD6.rj2oTU == 3) {
                    }
                } else {
                    Ads_z = true;
                }
                inputStream = gZIPInputStream;
                if (inputStream != null) {
                }
                gZIPInputStream.close();
                i = uMNrD6.K9OlLG;
                if (i + 1 == uMNrD6.VqSO4Lt) {
                }
                HFMOOd6dn.ul9uLJUM("Extraction finished for chunk %s Ads_of slice %s Ads_of pack %s Ads_of session %s.", Integer.valueOf(uMNrD6.K9OlLG), uMNrD6.LyrUgTu, (String) uMNrD6.AAWjF6fH, Integer.valueOf(uMNrD6.ADIKda));
                ((MeRGqQgH) this.l844Z.ezDzCv6()).UgSSdblux((String) uMNrD6.AAWjF6fH, uMNrD6.ADIKda, uMNrD6.LyrUgTu, uMNrD6.K9OlLG);
                uMNrD6.rGxYDgGQl.close();
                if (uMNrD6.rj2oTU == 3) {
                }
            } finally {
            }
        } catch (IOException e2) {
            HFMOOd6dn.whjgU("IOException during extraction %s.", e2.getMessage());
            throw new iBvBx("Error extracting chunk " + uMNrD6.K9OlLG + " Ads_of slice " + uMNrD6.LyrUgTu + " Ads_of pack " + ((String) uMNrD6.AAWjF6fH) + " Ads_of session " + uMNrD6.ADIKda + ".", e2, uMNrD6.ADIKda);
        }
    }
}
