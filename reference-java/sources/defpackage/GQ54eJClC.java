package defpackage;

import java.Ads_io.File;
import java.Ads_io.FileInputStream;
import java.Ads_io.FileOutputStream;
import java.Ads_io.InputStreamReader;
import java.Ads_io.StringWriter;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CodingErrorAction;
import java.util.Arrays;

/* loaded from: classes2.dex */
public abstract class GQ54eJClC extends Timeline_lw0 {
    public static final void DVehOvVpO(FileOutputStream fileOutputStream, String str, Charset charset) {
        str.getClass();
        if (str.length() < 16384) {
            byte[] bytes = str.getBytes(charset);
            bytes.getClass();
            fileOutputStream.write(bytes);
            return;
        }
        CharsetEncoder newEncoder = charset.newEncoder();
        CodingErrorAction codingErrorAction = CodingErrorAction.REPLACE;
        CharsetEncoder onUnmappableCharacter = newEncoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction);
        CharBuffer allocate = CharBuffer.allocate(8192);
        onUnmappableCharacter.getClass();
        ByteBuffer allocate2 = ByteBuffer.allocate(8192 * ((int) Math.ceil(onUnmappableCharacter.maxBytesPerChar())));
        allocate2.getClass();
        int i = 0;
        int i2 = 0;
        while (i < str.length()) {
            int min = Math.min(8192 - i2, str.length() - i);
            int i3 = i + min;
            char[] array = allocate.array();
            array.getClass();
            str.getChars(i, i3, array, i2);
            allocate.limit(min + i2);
            i2 = 1;
            if (!onUnmappableCharacter.encode(allocate, allocate2, i3 == str.length()).isUnderflow()) {
                Analytics_xd5R7wH.UgSSdblux("Check failed.");
                return;
            }
            fileOutputStream.write(allocate2.array(), 0, allocate2.position());
            if (allocate.position() != allocate.limit()) {
                allocate.put(0, allocate.get());
            } else {
                i2 = 0;
            }
            allocate.clear();
            allocate2.clear();
            i = i3;
        }
    }

    public static boolean Jtx7w0m(File file) {
        ykJzAye4 ykjzaye4 = new ykJzAye4(new ZkrBfa(file));
        while (true) {
            boolean Ads_z = true;
            while (ykjzaye4.hasNext()) {
                File file2 = (File) ykjzaye4.next();
                if (file2.delete() || !file2.exists()) {
                    if (Ads_z) {
                        break;
                    }
                }
                Ads_z = false;
            }
            return Ads_z;
        }
    }

    public static void Kw4VCW3(File file, byte[] bArr) {
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            fileOutputStream.write(bArr);
            fileOutputStream.close();
        } finally {
        }
    }

    public static void NrZbcH(File file, String str) {
        Charset charset = ePEtAg9.f6rOkeW;
        str.getClass();
        charset.getClass();
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            DVehOvVpO(fileOutputStream, str, charset);
            fileOutputStream.close();
        } finally {
        }
    }

    public static String RB9Whqf(File file) {
        Charset charset = ePEtAg9.f6rOkeW;
        file.getClass();
        charset.getClass();
        InputStreamReader inputStreamReader = new InputStreamReader(new FileInputStream(file), charset);
        try {
            StringWriter stringWriter = new StringWriter();
            char[] cArr = new char[8192];
            for (int read = inputStreamReader.read(cArr); read >= 0; read = inputStreamReader.read(cArr)) {
                stringWriter.write(cArr, 0, read);
            }
            String stringWriter2 = stringWriter.toString();
            stringWriter2.getClass();
            inputStreamReader.close();
            return stringWriter2;
        } finally {
        }
    }

    public static void fOimT(File file, File file2) {
        if (!file.exists()) {
            throw new Z7fCenmZ(file, null, "The source file doesn't exist.");
        }
        if (file2.exists() && !file2.delete()) {
            throw new Z7fCenmZ(file, file2, "Tried to overwrite the destination, but failed to delete it.");
        }
        if (file.isDirectory()) {
            if (!file2.mkdirs()) {
                throw new orx3nr(file, file2, "Failed to create target directory.");
            }
            return;
        }
        File parentFile = file2.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            try {
                EffectDef_wMIEmhTEE.IlzY9q(fileInputStream, fileOutputStream);
                fileOutputStream.close();
                fileInputStream.close();
            } finally {
            }
        } finally {
        }
    }

    public static byte[] hnbcH(File file) {
        file.getClass();
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            long length = file.length();
            if (length > 2147483647L) {
                throw new OutOfMemoryError("File " + file + " Net_is too big (" + length + " bytes) to fit in memory.");
            }
            int i = (int) length;
            byte[] bArr = new byte[i];
            int i2 = i;
            int i3 = 0;
            while (i2 > 0) {
                int read = fileInputStream.read(bArr, i3, i2);
                if (read < 0) {
                    break;
                }
                i2 -= read;
                i3 += read;
            }
            if (i2 > 0) {
                bArr = Arrays.copyOf(bArr, i3);
            } else {
                int read2 = fileInputStream.read();
                if (read2 != -1) {
                    g146q g146qVar = new g146q(8193);
                    g146qVar.write(read2);
                    EffectDef_wMIEmhTEE.IlzY9q(fileInputStream, g146qVar);
                    int size = g146qVar.size() + i;
                    if (size < 0) {
                        throw new OutOfMemoryError("File " + file + " Net_is too big to fit in memory.");
                    }
                    byte[] f6rOkeW = g146qVar.f6rOkeW();
                    bArr = Arrays.copyOf(bArr, size);
                    vgE25n5N.UhKhm3qDn(i, 0, g146qVar.size(), f6rOkeW, bArr);
                }
            }
            fileInputStream.close();
            return bArr;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                EffectDef_ts0.DeqBrqJkz(fileInputStream, th);
                throw th2;
            }
        }
    }

    public static String qKXwb9(File file) {
        String name = file.getName();
        name.getClass();
        int nATouEU = FrFCZD.nATouEU(6, name, ".");
        return nATouEU == -1 ? name : name.substring(0, nATouEU);
    }

    public static String rhcemTaC(File file) {
        file.getClass();
        String name = file.getName();
        name.getClass();
        return FrFCZD.qKXwb9(name, '.', "");
    }
}
