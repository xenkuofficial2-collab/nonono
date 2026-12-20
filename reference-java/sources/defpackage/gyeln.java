package defpackage;

import java.Ads_io.File;
import java.Ads_io.FileInputStream;
import java.Ads_io.FileOutputStream;
import java.Ads_io.IOException;
import java.Ads_io.InputStream;
import java.Ads_io.RandomAccessFile;
import java.util.Properties;

/* loaded from: classes2.dex */
public final class gyeln {
    public static final fa1 pCMOplmOO = new fa1("SliceMetadataManager");
    public final String UgSSdblux;
    public final String ezDzCv6;
    public final long l844Z;
    public final int ul9uLJUM;
    public final l9r0jK whjgU;
    public final byte[] f6rOkeW = new byte[8192];
    public int HFMOOd6dn = -1;

    public gyeln(l9r0jK l9r0jk, String str, int i, long j, String str2) {
        this.whjgU = l9r0jk;
        this.ezDzCv6 = str;
        this.ul9uLJUM = i;
        this.l844Z = j;
        this.UgSSdblux = str2;
    }

    public final void AAWjF6fH(byte[] bArr, InputStream inputStream) {
        byte[] bArr2 = this.f6rOkeW;
        this.HFMOOd6dn++;
        FileOutputStream fileOutputStream = new FileOutputStream(ezDzCv6());
        try {
            fileOutputStream.write(bArr);
            int read = inputStream.read(bArr2);
            while (read > 0) {
                fileOutputStream.write(bArr2, 0, read);
                read = inputStream.read(bArr2);
            }
            fileOutputStream.close();
        } catch (Throwable th) {
            try {
                fileOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public final void ADIKda(byte[] bArr) {
        this.HFMOOd6dn++;
        l9r0jK l9r0jk = this.whjgU;
        l9r0jk.getClass();
        File file = new File(new File(new File(l9r0jk.ezDzCv6(this.ul9uLJUM, this.l844Z, this.ezDzCv6), "_slices"), "_metadata"), this.UgSSdblux);
        if (!file.exists()) {
            file.mkdirs();
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(new File(file, v9PYFr2V.HFMOOd6dn(this.HFMOOd6dn, "-LFH.dat")));
            try {
                fileOutputStream.write(bArr);
                fileOutputStream.close();
            } finally {
            }
        } catch (IOException e) {
            throw new iBvBx(e, "Could not write metadata file.");
        }
    }

    public final File ETXmI() {
        l9r0jK l9r0jk = this.whjgU;
        l9r0jk.getClass();
        File file = new File(new File(new File(new File(l9r0jk.ezDzCv6(this.ul9uLJUM, this.l844Z, this.ezDzCv6), "_slices"), "_metadata"), this.UgSSdblux), "checkpoint.dat");
        file.getParentFile().mkdirs();
        file.createNewFile();
        return file;
    }

    public final void HFMOOd6dn(int i, byte[] bArr) {
        Properties properties = new Properties();
        properties.put("fileStatus", "2");
        properties.put("previousChunk", String.valueOf(i));
        properties.put("metadataFileCounter", String.valueOf(this.HFMOOd6dn));
        FileOutputStream fileOutputStream = new FileOutputStream(ETXmI());
        try {
            properties.store(fileOutputStream, (String) null);
            fileOutputStream.close();
            l9r0jK l9r0jk = this.whjgU;
            l9r0jk.getClass();
            File file = new File(new File(new File(new File(l9r0jk.ezDzCv6(this.ul9uLJUM, this.l844Z, this.ezDzCv6), "_slices"), "_metadata"), this.UgSSdblux), "checkpoint_ext.dat");
            if (file.exists()) {
                file.delete();
            }
            fileOutputStream = new FileOutputStream(file);
            try {
                fileOutputStream.write(bArr);
                fileOutputStream.close();
            } finally {
                try {
                    fileOutputStream.close();
                } catch (Throwable th) {
                    th.addSuppressed(th);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final void QVd7WzeM(int i, byte[] bArr) {
        this.HFMOOd6dn++;
        FileOutputStream fileOutputStream = new FileOutputStream(ezDzCv6());
        try {
            fileOutputStream.write(bArr, 0, i);
            fileOutputStream.close();
        } catch (Throwable th) {
            try {
                fileOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public final void UgSSdblux(String str, long j, long j2, int i) {
        Properties properties = new Properties();
        properties.put("fileStatus", "1");
        properties.put("fileName", str);
        properties.put("fileOffset", String.valueOf(j));
        properties.put("remainingBytes", String.valueOf(j2));
        properties.put("previousChunk", String.valueOf(i));
        properties.put("metadataFileCounter", String.valueOf(this.HFMOOd6dn));
        FileOutputStream fileOutputStream = new FileOutputStream(ETXmI());
        try {
            properties.store(fileOutputStream, (String) null);
            fileOutputStream.close();
        } catch (Throwable th) {
            try {
                fileOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public final File ezDzCv6() {
        l9r0jK l9r0jk = this.whjgU;
        l9r0jk.getClass();
        File file = new File(new File(new File(l9r0jk.ezDzCv6(this.ul9uLJUM, this.l844Z, this.ezDzCv6), "_slices"), "_metadata"), this.UgSSdblux);
        if (!file.exists()) {
            file.mkdirs();
        }
        return new File(file, v9PYFr2V.HFMOOd6dn(this.HFMOOd6dn, "-NAM.dat"));
    }

    public final int f6rOkeW() {
        l9r0jK l9r0jk = this.whjgU;
        l9r0jk.getClass();
        File file = new File(new File(new File(new File(l9r0jk.ezDzCv6(this.ul9uLJUM, this.l844Z, this.ezDzCv6), "_slices"), "_metadata"), this.UgSSdblux), "checkpoint.dat");
        if (!file.exists()) {
            return 0;
        }
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            Properties properties = new Properties();
            properties.load(fileInputStream);
            fileInputStream.close();
            if (Integer.parseInt(properties.getProperty("fileStatus", "-1")) == 4) {
                return -1;
            }
            if (properties.getProperty("previousChunk") != null) {
                return Integer.parseInt(properties.getProperty("previousChunk")) + 1;
            }
            throw new iBvBx("Slice checkpoint file corrupt.");
        } catch (Throwable th) {
            try {
                fileInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public final void l844Z(int i) {
        Properties properties = new Properties();
        properties.put("fileStatus", "3");
        properties.put("fileOffset", String.valueOf(ezDzCv6().length()));
        properties.put("previousChunk", String.valueOf(i));
        properties.put("metadataFileCounter", String.valueOf(this.HFMOOd6dn));
        FileOutputStream fileOutputStream = new FileOutputStream(ETXmI());
        try {
            properties.store(fileOutputStream, (String) null);
            fileOutputStream.close();
        } catch (Throwable th) {
            try {
                fileOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public final void pCMOplmOO(int i) {
        Properties properties = new Properties();
        properties.put("fileStatus", "4");
        properties.put("previousChunk", String.valueOf(i));
        properties.put("metadataFileCounter", String.valueOf(this.HFMOOd6dn));
        FileOutputStream fileOutputStream = new FileOutputStream(ETXmI());
        try {
            properties.store(fileOutputStream, (String) null);
            fileOutputStream.close();
        } catch (Throwable th) {
            try {
                fileOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public final void ul9uLJUM(int i, int i2, long j, byte[] bArr) {
        RandomAccessFile randomAccessFile = new RandomAccessFile(ezDzCv6(), "rw");
        try {
            randomAccessFile.seek(j);
            randomAccessFile.write(bArr, i, i2);
            randomAccessFile.close();
        } catch (Throwable th) {
            try {
                randomAccessFile.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public final uSdxtdz whjgU() {
        l9r0jK l9r0jk = this.whjgU;
        l9r0jk.getClass();
        File file = new File(new File(new File(new File(l9r0jk.ezDzCv6(this.ul9uLJUM, this.l844Z, this.ezDzCv6), "_slices"), "_metadata"), this.UgSSdblux), "checkpoint.dat");
        if (!file.exists()) {
            throw new iBvBx("Slice checkpoint file does not exist.");
        }
        Properties properties = new Properties();
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            properties.load(fileInputStream);
            fileInputStream.close();
            if (properties.getProperty("fileStatus") == null || properties.getProperty("previousChunk") == null) {
                throw new iBvBx("Slice checkpoint file corrupt.");
            }
            try {
                int parseInt = Integer.parseInt(properties.getProperty("fileStatus"));
                String property = properties.getProperty("fileName");
                long parseLong = Long.parseLong(properties.getProperty("fileOffset", "-1"));
                long parseLong2 = Long.parseLong(properties.getProperty("remainingBytes", "-1"));
                int parseInt2 = Integer.parseInt(properties.getProperty("previousChunk"));
                this.HFMOOd6dn = Integer.parseInt(properties.getProperty("metadataFileCounter", "0"));
                return new uSdxtdz(parseInt, property, parseLong, parseLong2, parseInt2);
            } catch (NumberFormatException e) {
                throw new iBvBx(e, "Slice checkpoint file corrupt.");
            }
        } finally {
        }
    }
}
