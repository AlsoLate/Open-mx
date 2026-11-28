package dev.mx.addon.compat;

import com.sun.jna.Function;
import com.sun.jna.Memory;
import com.sun.jna.NativeLibrary;
import com.sun.jna.Pointer;
import com.sun.jna.WString;
import java.util.Arrays;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:dev/mx/addon/compat/NativeLocalBridge.class */
public final class NativeLocalBridge {
    private static boolean installed;

    public static synchronized void install(String str) {
        if (installed) {
            return;
        }
        NativeLibrary nativeLibrary = NativeLibrary.getInstance("kernel32");
        Pointer pointerInvokePointer = nativeLibrary.getFunction("GetModuleHandleW").invokePointer(new Object[]{new WString(str)});
        if (pointerInvokePointer == null) {
            throw new IllegalStateException("MX native image is not loaded");
        }
        Pointer pointerInvokePointer2 = nativeLibrary.getFunction("GetProcAddress").invokePointer(new Object[]{pointerInvokePointer, "JNI_OnLoad"});
        if (pointerInvokePointer2 == null || Pointer.nativeValue(pointerInvokePointer2) - Pointer.nativeValue(pointerInvokePointer) != 39541264) {
            throw new IllegalStateException("Unsupported MX native build");
        }
        Pointer pointerShare = pointerInvokePointer.share(38739008L);
        byte[] bArr = {85, 86, -72, 8, 32, 0};
        byte[] bArr2 = {-72, 1, 0, 0, 0, -61};
        byte[] byteArray = pointerShare.getByteArray(0L, bArr.length);
        if (!Arrays.equals(byteArray, bArr) && !Arrays.equals(byteArray, bArr2)) {
            throw new IllegalStateException("Unexpected MX verification entry");
        }
        if (Arrays.equals(byteArray, bArr)) {
            Function function = nativeLibrary.getFunction("VirtualProtect");
            Memory memory = new Memory(4L);
            try {
                Memory memory2 = new Memory(4L);
                try {
                    if (function.invokeInt(new Object[]{pointerShare, Long.valueOf(bArr2.length), 64, memory}) == 0) {
                        throw new IllegalStateException("MX code page is not writable");
                    }
                    try {
                        pointerShare.write(0L, bArr2, 0, bArr2.length);
                        if (function.invokeInt(new Object[]{pointerShare, Long.valueOf(bArr2.length), Integer.valueOf(memory.getInt(0L)), memory2}) == 0) {
                            throw new IllegalStateException("MX code-page protection could not be restored");
                        }
                        if (nativeLibrary.getFunction("FlushInstructionCache").invokeInt(new Object[]{nativeLibrary.getFunction("GetCurrentProcess").invokePointer(new Object[0]), pointerShare, Long.valueOf(bArr2.length)}) == 0) {
                            throw new IllegalStateException("MX instruction cache could not be refreshed");
                        }
                        memory2.close();
                        memory.close();
                    } catch (Throwable th) {
                        if (function.invokeInt(new Object[]{pointerShare, Long.valueOf(bArr2.length), Integer.valueOf(memory.getInt(0L)), memory2}) != 0) {
                            throw th;
                        }
                        throw new IllegalStateException("MX code-page protection could not be restored");
                    }
                } catch (Throwable th2) {
                    try {
                        memory2.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                    throw th2;
                }
            } catch (Throwable th4) {
                try {
                    memory.close();
                } catch (Throwable th5) {
                    th4.addSuppressed(th5);
                }
                throw th4;
            }
        }
        installed = true;
        System.out.println("[MX Local] Local native startup entry initialized for MX 2.1.4");
    }
}
