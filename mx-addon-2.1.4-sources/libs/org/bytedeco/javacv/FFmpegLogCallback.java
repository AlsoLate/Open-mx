package org.bytedeco.javacv;

import org.bytedeco.ffmpeg.avutil.AVDictionary;
import org.bytedeco.ffmpeg.avutil.AVDictionaryEntry;
import org.bytedeco.ffmpeg.avutil.LogCallback;
import org.bytedeco.ffmpeg.global.avutil;
import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.tools.Logger;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacv-1.5.12.jar:org/bytedeco/javacv/FFmpegLogCallback.class */
public class FFmpegLogCallback extends LogCallback {
    private static final Logger logger;
    static final FFmpegLogCallback instance;
    static final /* synthetic */ boolean $assertionsDisabled;

    static {
        $assertionsDisabled = !FFmpegLogCallback.class.desiredAssertionStatus();
        logger = Logger.create(FFmpegLogCallback.class);
        instance = (FFmpegLogCallback) new FFmpegLogCallback().retainReference();
    }

    public static FFmpegLogCallback getInstance() {
        return instance;
    }

    public static void set() {
        avutil.setLogCallback(getInstance());
    }

    public static int getLevel() {
        return avutil.av_log_get_level();
    }

    public static void setLevel(int level) {
        avutil.av_log_set_level(level);
    }

    public static void logRejectedOptions(AVDictionary options, String command) {
        if (getLevel() >= 32 && avutil.av_dict_count(options) > 0) {
            StringBuilder sb = new StringBuilder(command + " rejected some options:");
            AVDictionaryEntry e = null;
            while (true) {
                AVDictionaryEntry aVDictionaryEntryAv_dict_iterate = avutil.av_dict_iterate(options, e);
                e = aVDictionaryEntryAv_dict_iterate;
                if (aVDictionaryEntryAv_dict_iterate != null) {
                    sb.append("\tOption: ").append(e.key().getString()).append(", value: ").append(e.value().getString());
                } else {
                    logger.info(sb.toString());
                    return;
                }
            }
        }
    }

    @Override // org.bytedeco.ffmpeg.avutil.LogCallback
    public void call(int level, BytePointer msg) {
        switch (level) {
            case 0:
            case 8:
            case 16:
                logger.error(msg.getString());
                return;
            case 24:
                logger.warn(msg.getString());
                return;
            case 32:
                logger.info(msg.getString());
                return;
            case 40:
            case 48:
            case 56:
                logger.debug(msg.getString());
                return;
            default:
                if (!$assertionsDisabled) {
                    throw new AssertionError();
                }
                return;
        }
    }
}
