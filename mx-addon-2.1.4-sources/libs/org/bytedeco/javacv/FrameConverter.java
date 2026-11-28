package org.bytedeco.javacv;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacv-1.5.12.jar:org/bytedeco/javacv/FrameConverter.class */
public abstract class FrameConverter<F> implements AutoCloseable {
    protected Frame frame;

    public abstract Frame convert(F f);

    public abstract F convert(Frame frame);

    @Override // java.lang.AutoCloseable
    public void close() {
        if (this.frame != null) {
            this.frame.close();
            this.frame = null;
        }
    }
}
