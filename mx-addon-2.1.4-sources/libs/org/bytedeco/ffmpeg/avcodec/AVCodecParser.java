package org.bytedeco.ffmpeg.avcodec;

import org.bytedeco.ffmpeg.presets.avcodec;
import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.FunctionPointer;
import org.bytedeco.javacpp.IntPointer;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.PointerPointer;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.MemberGetter;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/avcodec/AVCodecParser.class */
@Properties(inherit = {avcodec.class})
public class AVCodecParser extends Pointer {
    private native void allocate();

    private native void allocateArray(long j);

    public native int codec_ids(int i);

    public native AVCodecParser codec_ids(int i, int i2);

    @MemberGetter
    public native IntPointer codec_ids();

    public native int priv_data_size();

    public native AVCodecParser priv_data_size(int i);

    public native Parser_init_AVCodecParserContext parser_init();

    public native AVCodecParser parser_init(Parser_init_AVCodecParserContext parser_init_AVCodecParserContext);

    public native Parser_parse_AVCodecParserContext_AVCodecContext_PointerPointer_IntPointer_BytePointer_int parser_parse();

    public native AVCodecParser parser_parse(Parser_parse_AVCodecParserContext_AVCodecContext_PointerPointer_IntPointer_BytePointer_int parser_parse_AVCodecParserContext_AVCodecContext_PointerPointer_IntPointer_BytePointer_int);

    public native Parser_close_AVCodecParserContext parser_close();

    public native AVCodecParser parser_close(Parser_close_AVCodecParserContext parser_close_AVCodecParserContext);

    public native Split_AVCodecContext_BytePointer_int split();

    public native AVCodecParser split(Split_AVCodecContext_BytePointer_int split_AVCodecContext_BytePointer_int);

    static {
        Loader.load();
    }

    public AVCodecParser() {
        super((Pointer) null);
        allocate();
    }

    public AVCodecParser(long size) {
        super((Pointer) null);
        allocateArray(size);
    }

    public AVCodecParser(Pointer p) {
        super(p);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVCodecParser position(long position) {
        return (AVCodecParser) super.position(position);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVCodecParser getPointer(long i) {
        return (AVCodecParser) new AVCodecParser(this).offsetAddress(i);
    }

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/avcodec/AVCodecParser$Parser_init_AVCodecParserContext.class */
    public static class Parser_init_AVCodecParserContext extends FunctionPointer {
        private native void allocate();

        public native int call(AVCodecParserContext aVCodecParserContext);

        static {
            Loader.load();
        }

        public Parser_init_AVCodecParserContext(Pointer p) {
            super(p);
        }

        protected Parser_init_AVCodecParserContext() {
            allocate();
        }
    }

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/avcodec/AVCodecParser$Parser_parse_AVCodecParserContext_AVCodecContext_PointerPointer_IntPointer_BytePointer_int.class */
    public static class Parser_parse_AVCodecParserContext_AVCodecContext_PointerPointer_IntPointer_BytePointer_int extends FunctionPointer {
        private native void allocate();

        public native int call(AVCodecParserContext aVCodecParserContext, AVCodecContext aVCodecContext, @Cast({"const uint8_t**"}) PointerPointer pointerPointer, IntPointer intPointer, @Cast({"const uint8_t*"}) BytePointer bytePointer, int i);

        static {
            Loader.load();
        }

        public Parser_parse_AVCodecParserContext_AVCodecContext_PointerPointer_IntPointer_BytePointer_int(Pointer p) {
            super(p);
        }

        protected Parser_parse_AVCodecParserContext_AVCodecContext_PointerPointer_IntPointer_BytePointer_int() {
            allocate();
        }
    }

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/avcodec/AVCodecParser$Parser_close_AVCodecParserContext.class */
    public static class Parser_close_AVCodecParserContext extends FunctionPointer {
        private native void allocate();

        public native void call(AVCodecParserContext aVCodecParserContext);

        static {
            Loader.load();
        }

        public Parser_close_AVCodecParserContext(Pointer p) {
            super(p);
        }

        protected Parser_close_AVCodecParserContext() {
            allocate();
        }
    }

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/avcodec/AVCodecParser$Split_AVCodecContext_BytePointer_int.class */
    public static class Split_AVCodecContext_BytePointer_int extends FunctionPointer {
        private native void allocate();

        public native int call(AVCodecContext aVCodecContext, @Cast({"const uint8_t*"}) BytePointer bytePointer, int i);

        static {
            Loader.load();
        }

        public Split_AVCodecContext_BytePointer_int(Pointer p) {
            super(p);
        }

        protected Split_AVCodecContext_BytePointer_int() {
            allocate();
        }
    }
}
