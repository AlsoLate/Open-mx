package org.bytedeco.javacpp.tools;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Writer;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacpp-1.5.12.jar:org/bytedeco/javacpp/tools/EncodingFileWriter.class */
public class EncodingFileWriter extends OutputStreamWriter {
    String newline;

    public EncodingFileWriter(File file, String newline) throws IOException {
        super(new FileOutputStream(file));
        this.newline = "\n";
        if (newline != null) {
            this.newline = newline;
        }
    }

    public EncodingFileWriter(File file, String encoding, String newline) throws IOException {
        super(new FileOutputStream(file), encoding);
        this.newline = "\n";
        if (newline != null) {
            this.newline = newline;
        }
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(CharSequence text) throws IOException {
        return super.append((CharSequence) ((String) text).replace("\n", this.newline).replace("\\u", "\\u005Cu"));
    }
}
