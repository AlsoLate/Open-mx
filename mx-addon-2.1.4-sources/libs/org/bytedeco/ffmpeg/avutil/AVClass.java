package org.bytedeco.ffmpeg.avutil;

import org.bytedeco.ffmpeg.presets.avutil;
import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.FunctionPointer;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.PointerPointer;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/avutil/AVClass.class */
@Properties(inherit = {avutil.class})
public class AVClass extends Pointer {
    private native void allocate();

    private native void allocateArray(long j);

    @Cast({"const char*"})
    public native BytePointer class_name();

    public native AVClass class_name(BytePointer bytePointer);

    public native Item_name_Pointer item_name();

    public native AVClass item_name(Item_name_Pointer item_name_Pointer);

    @Const
    public native AVOption option();

    public native AVClass option(AVOption aVOption);

    public native int version();

    public native AVClass version(int i);

    public native int log_level_offset_offset();

    public native AVClass log_level_offset_offset(int i);

    public native int parent_log_context_offset();

    public native AVClass parent_log_context_offset(int i);

    @Cast({"AVClassCategory"})
    public native int category();

    public native AVClass category(int i);

    public native Get_category_Pointer get_category();

    public native AVClass get_category(Get_category_Pointer get_category_Pointer);

    public native Query_ranges_PointerPointer_Pointer_BytePointer_int query_ranges();

    public native AVClass query_ranges(Query_ranges_PointerPointer_Pointer_BytePointer_int query_ranges_PointerPointer_Pointer_BytePointer_int);

    public native Child_next_Pointer_Pointer child_next();

    public native AVClass child_next(Child_next_Pointer_Pointer child_next_Pointer_Pointer);

    public native Child_class_iterate_PointerPointer child_class_iterate();

    public native AVClass child_class_iterate(Child_class_iterate_PointerPointer child_class_iterate_PointerPointer);

    static {
        Loader.load();
    }

    public AVClass() {
        super((Pointer) null);
        allocate();
    }

    public AVClass(long size) {
        super((Pointer) null);
        allocateArray(size);
    }

    public AVClass(Pointer p) {
        super(p);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVClass position(long position) {
        return (AVClass) super.position(position);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AVClass getPointer(long i) {
        return (AVClass) new AVClass(this).offsetAddress(i);
    }

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/avutil/AVClass$Item_name_Pointer.class */
    public static class Item_name_Pointer extends FunctionPointer {
        private native void allocate();

        @Cast({"const char*"})
        public native BytePointer call(Pointer pointer);

        static {
            Loader.load();
        }

        public Item_name_Pointer(Pointer p) {
            super(p);
        }

        protected Item_name_Pointer() {
            allocate();
        }
    }

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/avutil/AVClass$Get_category_Pointer.class */
    public static class Get_category_Pointer extends FunctionPointer {
        private native void allocate();

        @Cast({"AVClassCategory"})
        public native int call(Pointer pointer);

        static {
            Loader.load();
        }

        public Get_category_Pointer(Pointer p) {
            super(p);
        }

        protected Get_category_Pointer() {
            allocate();
        }
    }

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/avutil/AVClass$Query_ranges_PointerPointer_Pointer_BytePointer_int.class */
    public static class Query_ranges_PointerPointer_Pointer_BytePointer_int extends FunctionPointer {
        private native void allocate();

        public native int call(@Cast({"AVOptionRanges**"}) PointerPointer pointerPointer, Pointer pointer, @Cast({"const char*"}) BytePointer bytePointer, int i);

        static {
            Loader.load();
        }

        public Query_ranges_PointerPointer_Pointer_BytePointer_int(Pointer p) {
            super(p);
        }

        protected Query_ranges_PointerPointer_Pointer_BytePointer_int() {
            allocate();
        }
    }

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/avutil/AVClass$Child_next_Pointer_Pointer.class */
    public static class Child_next_Pointer_Pointer extends FunctionPointer {
        private native void allocate();

        public native Pointer call(Pointer pointer, Pointer pointer2);

        static {
            Loader.load();
        }

        public Child_next_Pointer_Pointer(Pointer p) {
            super(p);
        }

        protected Child_next_Pointer_Pointer() {
            allocate();
        }
    }

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/ffmpeg-7.1.1-1.5.12.jar:org/bytedeco/ffmpeg/avutil/AVClass$Child_class_iterate_PointerPointer.class */
    public static class Child_class_iterate_PointerPointer extends FunctionPointer {
        private native void allocate();

        @Const
        public native AVClass call(@Cast({"void**"}) PointerPointer pointerPointer);

        static {
            Loader.load();
        }

        public Child_class_iterate_PointerPointer(Pointer p) {
            super(p);
        }

        protected Child_class_iterate_PointerPointer() {
            allocate();
        }
    }
}
