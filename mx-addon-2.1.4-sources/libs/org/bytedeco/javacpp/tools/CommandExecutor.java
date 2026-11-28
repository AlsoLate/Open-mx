package org.bytedeco.javacpp.tools;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import okhttp3.HttpUrl;
import org.bytedeco.javacpp.Loader;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacpp-1.5.12.jar:org/bytedeco/javacpp/tools/CommandExecutor.class */
public class CommandExecutor {
    final Logger logger;

    public CommandExecutor(Logger logger) {
        this.logger = logger;
    }

    public int executeCommand(List<String> command, File workingDirectory, Map<String, String> environmentVariables) throws InterruptedException, IOException {
        String platform = Loader.getPlatform();
        boolean windows = platform.startsWith("windows");
        for (int i = 0; i < command.size(); i++) {
            String arg = command.get(i);
            if (arg == null) {
                arg = HttpUrl.FRAGMENT_ENCODE_SET;
            }
            if (arg.trim().isEmpty() && windows) {
                arg = "\"\"";
            }
            command.set(i, arg);
        }
        String text = HttpUrl.FRAGMENT_ENCODE_SET;
        for (String s : command) {
            boolean hasSpaces = s.indexOf(" ") > 0 || s.isEmpty();
            if (hasSpaces) {
                text = text + (windows ? "\"" : "'");
            }
            String text2 = text + s;
            if (hasSpaces) {
                text2 = text2 + (windows ? "\"" : "'");
            }
            text = text2 + " ";
        }
        this.logger.info(text);
        ProcessBuilder pb = new ProcessBuilder(command);
        if (workingDirectory != null) {
            pb.directory(workingDirectory);
        }
        if (environmentVariables != null) {
            for (Map.Entry<String, String> e : environmentVariables.entrySet()) {
                if (e.getKey() != null && e.getValue() != null) {
                    pb.environment().put(e.getKey(), e.getValue());
                }
            }
        }
        return pb.inheritIO().start().waitFor();
    }
}
