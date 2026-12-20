package org.mozilla.javascript.tools.shell;

import com.google.mediapipe.framework.AssetCacheDbHelper;
import defpackage.H6OWkXZ5h;
import defpackage.UkNN4wF;
import defpackage.hLre3N;
import defpackage.w0AmcI;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.PrintStream;
import java.io.Reader;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.ContextFactory;
import org.mozilla.javascript.ErrorReporter;
import org.mozilla.javascript.Function;
import org.mozilla.javascript.ImporterTopLevel;
import org.mozilla.javascript.NativeArray;
import org.mozilla.javascript.NativeConsole;
import org.mozilla.javascript.RhinoException;
import org.mozilla.javascript.Script;
import org.mozilla.javascript.ScriptRuntime;
import org.mozilla.javascript.Scriptable;
import org.mozilla.javascript.ScriptableObject;
import org.mozilla.javascript.Synchronizer;
import org.mozilla.javascript.Undefined;
import org.mozilla.javascript.Wrapper;
import org.mozilla.javascript.commonjs.module.Require;
import org.mozilla.javascript.commonjs.module.RequireBuilder;
import org.mozilla.javascript.commonjs.module.provider.SoftCachingModuleScriptProvider;
import org.mozilla.javascript.commonjs.module.provider.UrlModuleSourceProvider;
import org.mozilla.javascript.serialize.ScriptableInputStream;
import org.mozilla.javascript.serialize.ScriptableOutputStream;
import org.mozilla.javascript.tools.ToolErrorReporter;

/* loaded from: classes2.dex */
public class Global extends ImporterTopLevel {
    static final long serialVersionUID = 4029130780977538005L;
    boolean attemptedJLineLoad;
    private ShellConsole console;
    private HashMap<String, String> doctestCanonicalizations;
    private PrintStream errStream;
    NativeArray history;
    private InputStream inStream;
    boolean initialized;
    private PrintStream outStream;
    private QuitAction quitAction;
    private boolean sealedStdLib = false;
    private String[] prompts = {"js> ", "  > "};

    public Global(Context context) {
        init(context);
    }

    public static void defineClass(Context context, Scriptable scriptable, Object[] objArr, Function function) {
        Class<?> cls = getClass(objArr);
        if (!Scriptable.class.isAssignableFrom(cls)) {
            throw reportRuntimeError("msg.must.implement.Scriptable");
        }
        ScriptableObject.defineClass(scriptable, cls);
    }

    public static Object deserialize(Context context, Scriptable scriptable, Object[] objArr, Function function) {
        if (objArr.length < 1) {
            throw Context.reportRuntimeError("Expected a filename to read the serialization from");
        }
        FileInputStream fileInputStream = new FileInputStream(Context.toString(objArr[0]));
        try {
            Scriptable topLevelScope = ScriptableObject.getTopLevelScope(scriptable);
            ScriptableInputStream scriptableInputStream = new ScriptableInputStream(fileInputStream, topLevelScope);
            try {
                Scriptable object = Context.toObject(scriptableInputStream.readObject(), topLevelScope);
                scriptableInputStream.close();
                fileInputStream.close();
                return object;
            } finally {
            }
        } catch (Throwable th) {
            try {
                fileInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    private static Object doPrint(Object[] objArr, Function function, boolean z) {
        PrintStream out = getInstance(function).getOut();
        for (int i = 0; i < objArr.length; i++) {
            if (i > 0) {
                out.print(" ");
            }
            out.print(Context.toString(objArr[i]));
        }
        if (z) {
            out.println();
        }
        return Context.getUndefinedValue();
    }

    public static Object doctest(Context context, Scriptable scriptable, Object[] objArr, Function function) {
        if (objArr.length == 0) {
            return Boolean.FALSE;
        }
        String context2 = Context.toString(objArr[0]);
        Global global = getInstance(function);
        return Integer.valueOf(global.runDoctest(context, global, context2, null, 0));
    }

    private boolean doctestOutputMatches(String str, String str2) {
        String trim = str.trim();
        String replace = str2.trim().replace("\r\n", "\n");
        if (trim.equals(replace)) {
            return true;
        }
        for (Map.Entry<String, String> entry : this.doctestCanonicalizations.entrySet()) {
            trim = trim.replace(entry.getKey(), entry.getValue());
        }
        if (trim.equals(replace)) {
            return true;
        }
        Pattern compile = Pattern.compile("@[0-9a-fA-F]+");
        Matcher matcher = compile.matcher(trim);
        Matcher matcher2 = compile.matcher(replace);
        while (matcher.find() && matcher2.find() && matcher2.start() == matcher.start()) {
            int start = matcher.start();
            if (!trim.substring(0, start).equals(replace.substring(0, start))) {
                return false;
            }
            String group = matcher.group();
            String group2 = matcher2.group();
            String str3 = this.doctestCanonicalizations.get(group);
            if (str3 == null) {
                this.doctestCanonicalizations.put(group, group2);
                trim = trim.replace(group, group2);
            } else if (!group2.equals(str3)) {
                return false;
            }
            if (trim.equals(replace)) {
                return true;
            }
        }
        return false;
    }

    public static void gc(Context context, Scriptable scriptable, Object[] objArr, Function function) {
        System.gc();
    }

    private static String getCharCodingFromType(String str) {
        int indexOf = str.indexOf(59);
        if (indexOf < 0) {
            return null;
        }
        int length = str.length();
        int i = indexOf + 1;
        while (i != length && str.charAt(i) <= ' ') {
            i++;
        }
        if (!"charset".regionMatches(true, 0, str, i, 7)) {
            return null;
        }
        int i2 = i + 7;
        while (i2 != length && str.charAt(i2) <= ' ') {
            i2++;
        }
        if (i2 == length || str.charAt(i2) != '=') {
            return null;
        }
        do {
            i2++;
            if (i2 == length) {
                break;
            }
        } while (str.charAt(i2) <= ' ');
        if (i2 == length) {
            return null;
        }
        while (str.charAt(length - 1) <= ' ') {
            length--;
        }
        return str.substring(i2, length);
    }

    private static Class<?> getClass(Object[] objArr) {
        if (objArr.length == 0) {
            throw reportRuntimeError("msg.expected.string.arg");
        }
        Object obj = objArr[0];
        if (obj instanceof Wrapper) {
            Object unwrap = ((Wrapper) obj).unwrap();
            if (unwrap instanceof Class) {
                return (Class) unwrap;
            }
        }
        String context = Context.toString(objArr[0]);
        try {
            return Class.forName(context);
        } catch (ClassNotFoundException unused) {
            throw reportRuntimeError("msg.class.not.found", context);
        }
    }

    private static Global getInstance(Function function) {
        Scriptable parentScope = function.getParentScope();
        if (parentScope instanceof Global) {
            return (Global) parentScope;
        }
        throw reportRuntimeError("msg.bad.shell.function.scope", String.valueOf(parentScope));
    }

    public static void help(Context context, Scriptable scriptable, Object[] objArr, Function function) {
        getInstance(function).getOut().println(ToolErrorReporter.getMessage("msg.help"));
    }

    public static void load(Context context, Scriptable scriptable, Object[] objArr, Function function) {
        for (Object obj : objArr) {
            String context2 = Context.toString(obj);
            try {
                Main.processFile(context, scriptable, context2);
            } catch (IOException e) {
                throw Context.reportRuntimeError(ToolErrorReporter.getMessage("msg.couldnt.read.source", context2, e.getMessage()));
            } catch (VirtualMachineError e2) {
                throw Context.reportRuntimeError(ToolErrorReporter.getMessage("msg.uncaughtJSException", e2.toString()));
            }
        }
    }

    public static void loadClass(Context context, Scriptable scriptable, Object[] objArr, Function function) {
        Class<?> cls = getClass(objArr);
        if (!Script.class.isAssignableFrom(cls)) {
            throw reportRuntimeError("msg.must.implement.Script");
        }
        ((Script) cls.getDeclaredConstructor(null).newInstance(null)).exec(context, scriptable);
    }

    private boolean loadJLine(Charset charset) {
        if (!this.attemptedJLineLoad) {
            this.attemptedJLineLoad = true;
            this.console = ShellConsole.getConsole(this, charset);
        }
        return this.console != null;
    }

    public static void pipe(boolean z, InputStream inputStream, OutputStream outputStream) {
        try {
            byte[] bArr = new byte[4096];
            while (true) {
                int read = !z ? inputStream.read(bArr, 0, 4096) : inputStream.read(bArr, 0, 4096);
                if (read >= 0) {
                    if (z) {
                        outputStream.write(bArr, 0, read);
                        outputStream.flush();
                    } else {
                        try {
                            outputStream.write(bArr, 0, read);
                            outputStream.flush();
                        } catch (IOException unused) {
                        }
                    }
                }
                try {
                    break;
                } catch (IOException unused2) {
                    return;
                }
            }
        } finally {
            try {
                if (z) {
                    inputStream.close();
                } else {
                    outputStream.close();
                }
            } catch (IOException unused3) {
            }
        }
    }

    public static Object print(Context context, Scriptable scriptable, Object[] objArr, Function function) {
        return doPrint(objArr, function, true);
    }

    public static void quit(Context context, Scriptable scriptable, Object[] objArr, Function function) {
        Global global = getInstance(function);
        if (global.quitAction != null) {
            global.quitAction.quit(context, objArr.length != 0 ? ScriptRuntime.toInt32(objArr[0]) : 0);
        }
    }

    public static Object readFile(Context context, Scriptable scriptable, Object[] objArr, Function function) {
        if (objArr.length != 0) {
            return readUrl(ScriptRuntime.toString(objArr[0]), objArr.length >= 2 ? ScriptRuntime.toString(objArr[1]) : null, true);
        }
        throw reportRuntimeError("msg.shell.readFile.bad.args");
    }

    private static String readReader(Reader reader, int i) {
        char[] cArr = new char[i];
        int i2 = 0;
        while (true) {
            int read = reader.read(cArr, i2, cArr.length - i2);
            if (read < 0) {
                return new String(cArr, 0, i2);
            }
            i2 += read;
            if (i2 == cArr.length) {
                char[] cArr2 = new char[cArr.length * 2];
                System.arraycopy(cArr, 0, cArr2, 0, i2);
                cArr = cArr2;
            }
        }
    }

    private static String readUrl(String str, String str2, boolean z) {
        int i;
        String contentType;
        InputStream inputStream = null;
        try {
            if (z) {
                File file = new File(str);
                if (!file.exists()) {
                    throw new FileNotFoundException("File not found: " + str);
                }
                if (!file.canRead()) {
                    throw new IOException("Cannot read file: " + str);
                }
                long length = file.length();
                int i2 = (int) length;
                if (i2 != length) {
                    throw new IOException("Too big file size: " + length);
                }
                if (i2 == 0) {
                    return "";
                }
                FileInputStream fileInputStream = new FileInputStream(file);
                i = i2;
                inputStream = fileInputStream;
            } else {
                URLConnection openConnection = new URL(str).openConnection();
                inputStream = openConnection.getInputStream();
                i = openConnection.getContentLength();
                if (i <= 0) {
                    i = 1024;
                }
                if (str2 == null && (contentType = openConnection.getContentType()) != null) {
                    str2 = getCharCodingFromType(contentType);
                }
            }
            if (str2 == null) {
                str2 = Charset.defaultCharset().name();
            }
            InputStreamReader inputStreamReader = new InputStreamReader(inputStream, str2);
            try {
                String readReader = readReader(inputStreamReader, i);
                inputStreamReader.close();
                if (inputStream != null) {
                    inputStream.close();
                }
                return readReader;
            } finally {
            }
        } catch (Throwable th) {
            if (inputStream != null) {
                inputStream.close();
            }
            throw th;
        }
    }

    public static Object readline(Context context, Scriptable scriptable, Object[] objArr, Function function) {
        Global global = getInstance(function);
        return objArr.length > 0 ? global.console.readLine(Context.toString(objArr[0])) : global.console.readLine();
    }

    public static RuntimeException reportRuntimeError(String str) {
        return Context.reportRuntimeError(ToolErrorReporter.getMessage(str));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00de  */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r15v12, types: [java.io.OutputStream] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object runCommand(Context context, Scriptable scriptable, Object[] objArr, Function function) {
        Object[] objArr2;
        ByteArrayOutputStream byteArrayOutputStream;
        Object obj;
        Scriptable scriptable2;
        String[] strArr;
        File file;
        InputStream inputStream;
        Object obj2;
        OutputStream outputStream;
        ByteArrayOutputStream byteArrayOutputStream2;
        String[] strArr2;
        OutputStream outputStream2;
        ?? r13;
        OutputStream outputStream3;
        ByteArrayOutputStream byteArrayOutputStream3;
        ByteArrayOutputStream byteArrayOutputStream4;
        Object property;
        String str;
        int length = objArr.length;
        if (length == 0 || (length == 1 && (objArr[0] instanceof Scriptable))) {
            throw reportRuntimeError("msg.runCommand.bad.args");
        }
        Object obj3 = objArr[length - 1];
        OutputStream outputStream4 = null;
        if (obj3 instanceof Scriptable) {
            Scriptable scriptable3 = (Scriptable) obj3;
            length--;
            Object property2 = ScriptableObject.getProperty(scriptable3, "env");
            if (property2 == Scriptable.NOT_FOUND) {
                strArr2 = null;
            } else if (property2 == null) {
                strArr2 = new String[0];
            } else {
                if (!(property2 instanceof Scriptable)) {
                    throw reportRuntimeError("msg.runCommand.bad.env");
                }
                Scriptable scriptable4 = (Scriptable) property2;
                Object[] propertyIds = ScriptableObject.getPropertyIds(scriptable4);
                String[] strArr3 = new String[propertyIds.length];
                for (int i = 0; i != propertyIds.length; i++) {
                    Object obj4 = propertyIds[i];
                    if (obj4 instanceof String) {
                        str = (String) obj4;
                        property = ScriptableObject.getProperty(scriptable4, str);
                    } else {
                        int intValue = ((Number) obj4).intValue();
                        String num = Integer.toString(intValue);
                        property = ScriptableObject.getProperty(scriptable4, intValue);
                        str = num;
                    }
                    if (property == Scriptable.NOT_FOUND) {
                        property = Undefined.instance;
                    }
                    strArr3[i] = str + '=' + ScriptRuntime.toString(property);
                }
                strArr2 = strArr3;
            }
            Object property3 = ScriptableObject.getProperty(scriptable3, "dir");
            Object obj5 = Scriptable.NOT_FOUND;
            file = property3 != obj5 ? new File(ScriptRuntime.toString(property3)) : null;
            Object property4 = ScriptableObject.getProperty(scriptable3, "input");
            InputStream inputStream2 = property4 != obj5 ? toInputStream(property4) : null;
            Object property5 = ScriptableObject.getProperty(scriptable3, "output");
            if (property5 != obj5) {
                OutputStream outputStream5 = toOutputStream(property5);
                if (outputStream5 == null) {
                    outputStream2 = new ByteArrayOutputStream();
                } else {
                    r13 = null;
                    outputStream3 = outputStream5;
                    obj2 = ScriptableObject.getProperty(scriptable3, "err");
                    if (obj2 == obj5) {
                        ?? outputStream6 = toOutputStream(obj2);
                        if (outputStream6 == 0) {
                            byteArrayOutputStream3 = new ByteArrayOutputStream();
                        } else {
                            byteArrayOutputStream2 = null;
                            byteArrayOutputStream4 = outputStream6;
                            Object property6 = ScriptableObject.getProperty(scriptable3, "args");
                            Object[] elements = property6 != obj5 ? context.getElements(Context.toObject(property6, ScriptableObject.getTopLevelScope(scriptable))) : null;
                            strArr = strArr2;
                            objArr2 = elements;
                            obj = property5;
                            outputStream4 = outputStream3;
                            inputStream = inputStream2;
                            scriptable2 = scriptable3;
                            byteArrayOutputStream = r13;
                            outputStream = byteArrayOutputStream4;
                        }
                    } else {
                        byteArrayOutputStream3 = null;
                    }
                    byteArrayOutputStream2 = byteArrayOutputStream3;
                    byteArrayOutputStream4 = byteArrayOutputStream3;
                    Object property62 = ScriptableObject.getProperty(scriptable3, "args");
                    if (property62 != obj5) {
                    }
                    strArr = strArr2;
                    objArr2 = elements;
                    obj = property5;
                    outputStream4 = outputStream3;
                    inputStream = inputStream2;
                    scriptable2 = scriptable3;
                    byteArrayOutputStream = r13;
                    outputStream = byteArrayOutputStream4;
                }
            } else {
                outputStream2 = null;
            }
            r13 = outputStream2;
            outputStream3 = outputStream2;
            obj2 = ScriptableObject.getProperty(scriptable3, "err");
            if (obj2 == obj5) {
            }
            byteArrayOutputStream2 = byteArrayOutputStream3;
            byteArrayOutputStream4 = byteArrayOutputStream3;
            Object property622 = ScriptableObject.getProperty(scriptable3, "args");
            if (property622 != obj5) {
            }
            strArr = strArr2;
            objArr2 = elements;
            obj = property5;
            outputStream4 = outputStream3;
            inputStream = inputStream2;
            scriptable2 = scriptable3;
            byteArrayOutputStream = r13;
            outputStream = byteArrayOutputStream4;
        } else {
            objArr2 = null;
            byteArrayOutputStream = null;
            obj = null;
            scriptable2 = null;
            strArr = null;
            file = null;
            inputStream = null;
            obj2 = null;
            outputStream = null;
            byteArrayOutputStream2 = null;
        }
        Global global = getInstance(function);
        if (outputStream4 == null) {
            outputStream4 = global.getOut();
        }
        if (outputStream == null) {
            outputStream = global.getErr();
        }
        OutputStream outputStream7 = outputStream;
        String[] strArr4 = new String[objArr2 == null ? length : objArr2.length + length];
        for (int i2 = 0; i2 != length; i2++) {
            strArr4[i2] = ScriptRuntime.toString(objArr[i2]);
        }
        if (objArr2 != null) {
            for (int i3 = 0; i3 != objArr2.length; i3++) {
                strArr4[length + i3] = ScriptRuntime.toString(objArr2[i3]);
            }
        }
        OutputStream outputStream8 = outputStream4;
        Scriptable scriptable5 = scriptable2;
        int runProcess = runProcess(strArr4, strArr, file, inputStream, outputStream8, outputStream7);
        if (byteArrayOutputStream != null) {
            ScriptableObject.putProperty(scriptable5, "output", ScriptRuntime.toString(obj) + byteArrayOutputStream.toString());
        }
        if (byteArrayOutputStream2 != null) {
            ScriptableObject.putProperty(scriptable5, "err", ScriptRuntime.toString(obj2) + byteArrayOutputStream2.toString());
        }
        return Integer.valueOf(runProcess);
    }

    private static int runProcess(String[] strArr, String[] strArr2, File file, InputStream inputStream, OutputStream outputStream, OutputStream outputStream2) {
        PipeThread pipeThread;
        PipeThread pipeThread2;
        PipeThread pipeThread3 = null;
        Process exec = strArr2 == null ? Runtime.getRuntime().exec(strArr, (String[]) null, file) : Runtime.getRuntime().exec(strArr, strArr2, file);
        try {
            if (inputStream != null) {
                pipeThread = new PipeThread(false, inputStream, exec.getOutputStream());
                pipeThread.start();
            } else {
                exec.getOutputStream().close();
                pipeThread = null;
            }
            if (outputStream != null) {
                pipeThread2 = new PipeThread(true, exec.getInputStream(), outputStream);
                pipeThread2.start();
            } else {
                exec.getInputStream().close();
                pipeThread2 = null;
            }
            if (outputStream2 != null) {
                pipeThread3 = new PipeThread(true, exec.getErrorStream(), outputStream2);
                pipeThread3.start();
            } else {
                exec.getErrorStream().close();
            }
            while (true) {
                try {
                    exec.waitFor();
                    if (pipeThread2 != null) {
                        pipeThread2.join();
                    }
                    if (pipeThread != null) {
                        pipeThread.join();
                    }
                    if (pipeThread3 == null) {
                        break;
                    }
                    pipeThread3.join();
                    break;
                } catch (InterruptedException unused) {
                }
            }
            int exitValue = exec.exitValue();
            exec.destroy();
            return exitValue;
        } catch (Throwable th) {
            exec.destroy();
            throw th;
        }
    }

    public static void seal(Context context, Scriptable scriptable, Object[] objArr, Function function) {
        for (int i = 0; i != objArr.length; i++) {
            Object obj = objArr[i];
            if (!(obj instanceof ScriptableObject) || obj == Undefined.instance) {
                if ((obj instanceof Scriptable) && obj != Undefined.instance) {
                    throw reportRuntimeError("msg.shell.seal.not.scriptable");
                }
                throw reportRuntimeError("msg.shell.seal.not.object");
            }
        }
        for (int i2 = 0; i2 != objArr.length; i2++) {
            ((ScriptableObject) objArr[i2]).sealObject();
        }
    }

    public static void serialize(Context context, Scriptable scriptable, Object[] objArr, Function function) {
        if (objArr.length < 2) {
            throw Context.reportRuntimeError("Expected an object to serialize and a filename to write the serialization to");
        }
        Object obj = objArr[0];
        ScriptableOutputStream scriptableOutputStream = new ScriptableOutputStream(new FileOutputStream(Context.toString(objArr[1])), ScriptableObject.getTopLevelScope(scriptable));
        try {
            scriptableOutputStream.writeObject(obj);
            scriptableOutputStream.close();
        } catch (Throwable th) {
            try {
                scriptableOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object spawn(Context context, Scriptable scriptable, Object[] objArr, Function function) {
        Runner runner;
        Object[] objArr2;
        Scriptable parentScope = function.getParentScope();
        if (objArr.length == 0 || !(objArr[0] instanceof Function)) {
            if (objArr.length != 0) {
                Object obj = objArr[0];
                if (obj instanceof Script) {
                    runner = new Runner(parentScope, (Script) obj);
                }
            }
            throw reportRuntimeError("msg.spawn.args");
        }
        if (objArr.length > 1) {
            Object obj2 = objArr[1];
            if (obj2 instanceof Scriptable) {
                objArr2 = context.getElements((Scriptable) obj2);
                if (objArr2 == null) {
                    objArr2 = ScriptRuntime.emptyArgs;
                }
                runner = new Runner(parentScope, (Function) objArr[0], objArr2);
            }
        }
        objArr2 = null;
        if (objArr2 == null) {
        }
        runner = new Runner(parentScope, (Function) objArr[0], objArr2);
        runner.factory = context.getFactory();
        Thread thread = new Thread(runner);
        thread.start();
        return thread;
    }

    public static Object sync(Context context, Scriptable scriptable, Object[] objArr, Function function) {
        Object obj;
        if (objArr.length >= 1 && objArr.length <= 2) {
            Object obj2 = objArr[0];
            if (obj2 instanceof Function) {
                if (objArr.length != 2 || (obj = objArr[1]) == Undefined.instance) {
                    obj = null;
                }
                return new Synchronizer((Function) obj2, obj);
            }
        }
        throw reportRuntimeError("msg.sync.args");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static InputStream toInputStream(Object obj) {
        String str;
        InputStream inputStream = null;
        if (obj instanceof Wrapper) {
            Object unwrap = ((Wrapper) obj).unwrap();
            if (unwrap instanceof InputStream) {
                inputStream = (InputStream) unwrap;
                str = null;
            } else if (unwrap instanceof byte[]) {
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream((byte[]) unwrap);
                str = null;
                inputStream = byteArrayInputStream;
            } else if (unwrap instanceof Reader) {
                str = readReader((Reader) unwrap);
            } else if (unwrap instanceof char[]) {
                str = new String((char[]) unwrap);
            }
            if (inputStream == null) {
                return inputStream;
            }
            if (str == null) {
                str = ScriptRuntime.toString(obj);
            }
            return new ByteArrayInputStream(str.getBytes());
        }
        str = null;
        if (inputStream == null) {
        }
    }

    private static OutputStream toOutputStream(Object obj) {
        if (!(obj instanceof Wrapper)) {
            return null;
        }
        Object unwrap = ((Wrapper) obj).unwrap();
        if (unwrap instanceof OutputStream) {
            return (OutputStream) unwrap;
        }
        return null;
    }

    public static Object toint32(Context context, Scriptable scriptable, Object[] objArr, Function function) {
        Object obj = objArr.length != 0 ? objArr[0] : Undefined.instance;
        return obj instanceof Integer ? obj : ScriptRuntime.wrapInt(ScriptRuntime.toInt32(obj));
    }

    public static double version(Context context, Scriptable scriptable, Object[] objArr, Function function) {
        if (objArr.length > 0) {
            context.setLanguageVersion((int) Context.toNumber(objArr[0]));
        }
        return context.getLanguageVersion();
    }

    public static Object write(Context context, Scriptable scriptable, Object[] objArr, Function function) {
        return doPrint(objArr, function, false);
    }

    public ShellConsole getConsole(Charset charset) {
        if (!loadJLine(charset)) {
            this.console = ShellConsole.getConsole(getIn(), getErr(), charset);
        }
        return this.console;
    }

    public PrintStream getErr() {
        PrintStream printStream = this.errStream;
        return printStream == null ? System.err : printStream;
    }

    public InputStream getIn() {
        if (this.inStream == null && !this.attemptedJLineLoad && loadJLine(Charset.defaultCharset())) {
            this.inStream = this.console.getIn();
        }
        InputStream inputStream = this.inStream;
        return inputStream == null ? System.in : inputStream;
    }

    public PrintStream getOut() {
        PrintStream printStream = this.outStream;
        return printStream == null ? System.out : printStream;
    }

    public String[] getPrompts(Context context) {
        if (ScriptableObject.hasProperty(this, "prompts")) {
            Object property = ScriptableObject.getProperty(this, "prompts");
            if (property instanceof Scriptable) {
                Scriptable scriptable = (Scriptable) property;
                if (ScriptableObject.hasProperty(scriptable, 0) && ScriptableObject.hasProperty(scriptable, 1)) {
                    Object property2 = ScriptableObject.getProperty(scriptable, 0);
                    if (property2 instanceof Function) {
                        property2 = ((Function) property2).call(context, this, scriptable, new Object[0]);
                    }
                    this.prompts[0] = Context.toString(property2);
                    Object property3 = ScriptableObject.getProperty(scriptable, 1);
                    if (property3 instanceof Function) {
                        property3 = ((Function) property3).call(context, this, scriptable, new Object[0]);
                    }
                    this.prompts[1] = Context.toString(property3);
                }
            }
        }
        return this.prompts;
    }

    public void init(Context context) {
        initStandardObjects(context, this.sealedStdLib);
        NativeConsole.init(this, this.sealedStdLib, new ShellConsolePrinter());
        defineFunctionProperties(new String[]{"defineClass", "deserialize", "doctest", "gc", "help", "load", "loadClass", "print", "quit", "readline", "readFile", "readUrl", "runCommand", "seal", "serialize", "spawn", "sync", "toint32", AssetCacheDbHelper.AssetCacheEntry.COLUMN_NAME_VERSION, "write"}, Global.class, 2);
        Environment.defineClass(this);
        defineProperty("environment", new Environment(this), 2);
        NativeArray nativeArray = (NativeArray) context.newArray(this, 0);
        this.history = nativeArray;
        defineProperty("history", nativeArray, 2);
        this.initialized = true;
    }

    public void initQuitAction(QuitAction quitAction) {
        if (quitAction == null) {
            hLre3N.wZgCypW("quitAction is null");
        } else if (this.quitAction == null) {
            this.quitAction = quitAction;
        } else {
            hLre3N.wZgCypW("The method is once-call.");
        }
    }

    public Require installRequire(Context context, List<String> list, boolean z) {
        RequireBuilder requireBuilder = new RequireBuilder();
        requireBuilder.setSandboxed(z);
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            for (String str : list) {
                try {
                    URI uri = new URI(str);
                    if (!uri.isAbsolute()) {
                        uri = new File(str).toURI().resolve("");
                    }
                    if (!uri.toString().endsWith("/")) {
                        uri = new URI(uri + "/");
                    }
                    arrayList.add(uri);
                } catch (URISyntaxException e) {
                    w0AmcI.wZgCypW(e);
                    return null;
                }
            }
        }
        requireBuilder.setModuleScriptProvider(new SoftCachingModuleScriptProvider(new UrlModuleSourceProvider(arrayList, null)));
        Require createRequire = requireBuilder.createRequire(context, this);
        createRequire.install(this);
        return createRequire;
    }

    public boolean isInitialized() {
        return this.initialized;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x01c5 A[LOOP:1: B:9:0x003d->B:43:0x01c5, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0194 A[SYNTHETIC] */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int runDoctest(Context context, Scriptable scriptable, String str, String str2, int i) {
        PrintStream printStream;
        ErrorReporter errorReporter;
        PrintStream printStream2;
        ByteArrayOutputStream byteArrayOutputStream;
        StringBuilder sb;
        String[] strArr;
        String str3;
        String str4;
        String sb2;
        Object evaluateString;
        String str5;
        this.doctestCanonicalizations = new HashMap<>();
        String[] split = str.split("\r\n?|\n");
        boolean z = false;
        String trim = this.prompts[0].trim();
        boolean z2 = true;
        String trim2 = this.prompts[1].trim();
        int i2 = 0;
        while (i2 < split.length && !split[i2].trim().startsWith(trim)) {
            i2++;
        }
        int i3 = 0;
        while (i2 < split.length) {
            StringBuilder sb3 = new StringBuilder(split[i2].trim().substring(trim.length()));
            sb3.append('\n');
            while (true) {
                i2++;
                if (i2 >= split.length || !split[i2].trim().startsWith(trim2)) {
                    break;
                }
                sb3.append(split[i2].trim().substring(trim2.length()));
                sb3.append('\n');
            }
            StringBuilder sb4 = new StringBuilder();
            int i4 = i2;
            while (i4 < split.length && !split[i4].trim().startsWith(trim)) {
                sb4.append(split[i4]);
                sb4.append('\n');
                i4++;
            }
            PrintStream out = getOut();
            PrintStream err = getErr();
            boolean z3 = z2;
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            int i5 = i4;
            ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
            setOut(new PrintStream(byteArrayOutputStream2));
            setErr(new PrintStream(byteArrayOutputStream3));
            ErrorReporter errorReporter2 = context.getErrorReporter();
            context.setErrorReporter(new ToolErrorReporter(z, getErr()));
            int i6 = i3 + 1;
            try {
                sb2 = sb3.toString();
                printStream = out;
                sb = sb4;
                strArr = split;
                printStream2 = err;
                str3 = trim;
                errorReporter = errorReporter2;
                byteArrayOutputStream = byteArrayOutputStream3;
                try {
                    try {
                        evaluateString = context.evaluateString(scriptable, sb2, "doctest input", 1, null);
                    } catch (Throwable th) {
                        th = th;
                        setOut(printStream);
                        setErr(printStream2);
                        context.setErrorReporter(errorReporter);
                        byteArrayOutputStream.toString();
                        byteArrayOutputStream2.toString();
                        throw th;
                    }
                } catch (RhinoException e) {
                    e = e;
                    ToolErrorReporter.reportException(context.getErrorReporter(), e);
                    setOut(printStream);
                    setErr(printStream2);
                    context.setErrorReporter(errorReporter);
                    str4 = "" + byteArrayOutputStream.toString() + byteArrayOutputStream2.toString();
                    if (!doctestOutputMatches(sb.toString(), str4)) {
                    }
                }
            } catch (RhinoException e2) {
                e = e2;
                printStream = out;
                sb = sb4;
                strArr = split;
                str3 = trim;
                byteArrayOutputStream = byteArrayOutputStream3;
                errorReporter = errorReporter2;
                printStream2 = err;
            } catch (Throwable th2) {
                th = th2;
                printStream = out;
                errorReporter = errorReporter2;
                printStream2 = err;
                byteArrayOutputStream = byteArrayOutputStream3;
            }
            if (evaluateString == Context.getUndefinedValue() || ((evaluateString instanceof Function) && sb2.trim().startsWith("function"))) {
                str5 = "";
                setOut(printStream);
                setErr(printStream2);
                context.setErrorReporter(errorReporter);
                str4 = str5 + byteArrayOutputStream.toString() + byteArrayOutputStream2.toString();
                if (!doctestOutputMatches(sb.toString(), str4)) {
                    StringBuilder sb5 = new StringBuilder("doctest failure running:\n");
                    sb5.append((Object) sb3);
                    sb5.append("expected: ");
                    sb5.append((Object) sb);
                    sb5.append("actual: ");
                    String rGxYDgGQl = H6OWkXZ5h.rGxYDgGQl(str4, "\n", sb5);
                    if (str2 != null) {
                        throw Context.reportRuntimeError(rGxYDgGQl, str2, (i + i5) - 1, null, 0);
                    }
                    throw Context.reportRuntimeError(rGxYDgGQl);
                }
                z2 = z3;
                i2 = i5;
                i3 = i6;
                split = strArr;
                trim = str3;
                z = false;
            }
            str5 = Context.toString(evaluateString);
            setOut(printStream);
            setErr(printStream2);
            context.setErrorReporter(errorReporter);
            str4 = str5 + byteArrayOutputStream.toString() + byteArrayOutputStream2.toString();
            if (!doctestOutputMatches(sb.toString(), str4)) {
            }
        }
        return i3;
    }

    public void setErr(PrintStream printStream) {
        this.errStream = printStream;
    }

    public void setIn(InputStream inputStream) {
        this.inStream = inputStream;
    }

    public void setOut(PrintStream printStream) {
        this.outStream = printStream;
    }

    public void setSealedStdLib(boolean z) {
        this.sealedStdLib = z;
    }

    public static RuntimeException reportRuntimeError(String str, String str2) {
        return Context.reportRuntimeError(ToolErrorReporter.getMessage(str, str2));
    }

    public Global() {
    }

    private static String readReader(Reader reader) {
        return readReader(reader, 4096);
    }

    public void init(ContextFactory contextFactory) {
        contextFactory.call(new UkNN4wF(9, this));
    }

    public static Object readUrl(Context context, Scriptable scriptable, Object[] objArr, Function function) {
        if (objArr.length != 0) {
            return readUrl(ScriptRuntime.toString(objArr[0]), objArr.length >= 2 ? ScriptRuntime.toString(objArr[1]) : null, false);
        }
        throw reportRuntimeError("msg.shell.readUrl.bad.args");
    }
}
